package defpackage;

import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
public final class h25 implements qmc {
    public final byte a;
    public final r25 b;

    public h25(r25 r25Var, byte b) {
        this.a = b;
        this.b = r25Var;
    }

    @Override
    public final void a(Object obj) {
        TL_account.TL_birthday tL_birthday;
        byte b = this.a;
        r25 r25Var = this.b;
        switch (b) {
            case 0:
                ((Boolean) obj).getClass();
                r25Var.dismiss();
                return;
            case 1:
                ArrayList arrayList = r25Var.d2;
                arrayList.clear();
                arrayList.addAll((List) obj);
                return;
            default:
                TL_account.TL_birthday tL_birthday2 = (TL_account.TL_birthday) obj;
                TL_account.updateBirthday updatebirthday = new TL_account.updateBirthday();
                updatebirthday.flags |= 1;
                updatebirthday.birthday = tL_birthday2;
                TLRPC.UserFull Y1 = ij7.s1(r25Var.a).Y1(wkc.h(r25Var.a).e());
                if (Y1 != null) {
                    tL_birthday = Y1.birthday;
                    Y1.flags2 |= 32;
                    Y1.birthday = tL_birthday2;
                } else {
                    tL_birthday = null;
                }
                ConnectionsManager.getInstance(r25Var.a).sendRequest(updatebirthday, new oo0(r25Var, Y1, tL_birthday, (byte) 27), 1024);
                ij7.s1(r25Var.a).j2();
                ij7.s1(r25Var.a).w4(0L, "BIRTHDAY_SETUP");
                ov7.f(r25Var.a).k(110, new Object[0]);
                r25Var.e2.O(true);
                return;
        }
    }
}
