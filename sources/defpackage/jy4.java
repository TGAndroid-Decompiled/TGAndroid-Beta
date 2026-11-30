package defpackage;

import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
public final class jy4 implements ngc {
    public final byte a;
    public final ty4 b;

    public jy4(ty4 ty4Var, byte b) {
        this.a = b;
        this.b = ty4Var;
    }

    @Override
    public final void a(Object obj) {
        TL_account.TL_birthday tL_birthday;
        byte b = this.a;
        ty4 ty4Var = this.b;
        switch (b) {
            case 0:
                ((Boolean) obj).getClass();
                ty4Var.dismiss();
                return;
            case 1:
                ArrayList arrayList = ty4Var.h2;
                arrayList.clear();
                arrayList.addAll((List) obj);
                return;
            default:
                TL_account.TL_birthday tL_birthday2 = (TL_account.TL_birthday) obj;
                TL_account.updateBirthday updatebirthday = new TL_account.updateBirthday();
                updatebirthday.flags |= 1;
                updatebirthday.birthday = tL_birthday2;
                TLRPC.UserFull Y1 = ef7.s1(ty4Var.a).Y1(wec.h(ty4Var.a).e());
                if (Y1 != null) {
                    tL_birthday = Y1.birthday;
                    Y1.flags2 |= 32;
                    Y1.birthday = tL_birthday2;
                } else {
                    tL_birthday = null;
                }
                ConnectionsManager.getInstance(ty4Var.a).sendRequest(updatebirthday, new fn0(ty4Var, Y1, tL_birthday, (byte) 27), 1024);
                ef7.s1(ty4Var.a).j2();
                ef7.s1(ty4Var.a).v4(0L, "BIRTHDAY_SETUP");
                lq7.f(ty4Var.a).k(108, new Object[0]);
                ty4Var.i2.O(true);
                return;
        }
    }
}
