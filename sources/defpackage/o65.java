package defpackage;

import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
public final class o65 implements yvc {
    public final byte a;
    public final y65 b;

    public o65(y65 y65Var, byte b) {
        this.a = b;
        this.b = y65Var;
    }

    @Override
    public final void a(Object obj) {
        TL_account.TL_birthday tL_birthday;
        byte b = this.a;
        y65 y65Var = this.b;
        switch (b) {
            case 0:
                ((Boolean) obj).getClass();
                y65Var.dismiss();
                return;
            case 1:
                ArrayList arrayList = y65Var.g2;
                arrayList.clear();
                arrayList.addAll((List) obj);
                return;
            default:
                TL_account.TL_birthday tL_birthday2 = (TL_account.TL_birthday) obj;
                TL_account.updateBirthday updatebirthday = new TL_account.updateBirthday();
                updatebirthday.flags |= 1;
                updatebirthday.birthday = tL_birthday2;
                TLRPC.UserFull Y1 = ep7.s1(y65Var.a).Y1(ztc.h(y65Var.a).e());
                if (Y1 != null) {
                    tL_birthday = Y1.birthday;
                    Y1.flags2 |= 32;
                    Y1.birthday = tL_birthday2;
                } else {
                    tL_birthday = null;
                }
                ConnectionsManager.getInstance(y65Var.a).sendRequest(updatebirthday, new ep0(y65Var, Y1, tL_birthday, (byte) 27), 1024);
                ep7.s1(y65Var.a).j2();
                ep7.s1(y65Var.a).w4(0L, "BIRTHDAY_SETUP");
                v18.f(y65Var.a).k(110, new Object[0]);
                y65Var.h2.O(true);
                return;
        }
    }
}
