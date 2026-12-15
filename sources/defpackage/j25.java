package defpackage;

import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
public final class j25 implements xmc {
    public final byte a;
    public final t25 b;

    public j25(t25 t25Var, byte b) {
        this.a = b;
        this.b = t25Var;
    }

    @Override
    public final void a(Object obj) {
        TL_account.TL_birthday tL_birthday;
        byte b = this.a;
        t25 t25Var = this.b;
        switch (b) {
            case 0:
                ((Boolean) obj).getClass();
                t25Var.dismiss();
                return;
            case 1:
                ArrayList arrayList = t25Var.d2;
                arrayList.clear();
                arrayList.addAll((List) obj);
                return;
            default:
                TL_account.TL_birthday tL_birthday2 = (TL_account.TL_birthday) obj;
                TL_account.updateBirthday updatebirthday = new TL_account.updateBirthday();
                updatebirthday.flags |= 1;
                updatebirthday.birthday = tL_birthday2;
                TLRPC.UserFull Y1 = lj7.s1(t25Var.a).Y1(dlc.h(t25Var.a).e());
                if (Y1 != null) {
                    tL_birthday = Y1.birthday;
                    Y1.flags2 |= 32;
                    Y1.birthday = tL_birthday2;
                } else {
                    tL_birthday = null;
                }
                ConnectionsManager.getInstance(t25Var.a).sendRequest(updatebirthday, new oo0(t25Var, Y1, tL_birthday, (byte) 27), 1024);
                lj7.s1(t25Var.a).j2();
                lj7.s1(t25Var.a).w4(0L, "BIRTHDAY_SETUP");
                rv7.f(t25Var.a).k(110, new Object[0]);
                t25Var.e2.O(true);
                return;
        }
    }
}
