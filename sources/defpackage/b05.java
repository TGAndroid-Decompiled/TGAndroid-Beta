package defpackage;

import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
public final class b05 implements qic {
    public final byte a;
    public final l05 b;

    public b05(l05 l05Var, byte b) {
        this.a = b;
        this.b = l05Var;
    }

    @Override
    public final void a(Object obj) {
        TL_account.TL_birthday tL_birthday;
        byte b = this.a;
        l05 l05Var = this.b;
        switch (b) {
            case 0:
                ((Boolean) obj).getClass();
                l05Var.dismiss();
                return;
            case 1:
                ArrayList arrayList = l05Var.d2;
                arrayList.clear();
                arrayList.addAll((List) obj);
                return;
            default:
                TL_account.TL_birthday tL_birthday2 = (TL_account.TL_birthday) obj;
                TL_account.updateBirthday updatebirthday = new TL_account.updateBirthday();
                updatebirthday.flags |= 1;
                updatebirthday.birthday = tL_birthday2;
                TLRPC.UserFull Y1 = ah7.s1(l05Var.a).Y1(ygc.h(l05Var.a).e());
                if (Y1 != null) {
                    tL_birthday = Y1.birthday;
                    Y1.flags2 |= 32;
                    Y1.birthday = tL_birthday2;
                } else {
                    tL_birthday = null;
                }
                ConnectionsManager.getInstance(l05Var.a).sendRequest(updatebirthday, new do0(l05Var, Y1, tL_birthday, (byte) 27), 1024);
                ah7.s1(l05Var.a).j2();
                ah7.s1(l05Var.a).w4(0L, "BIRTHDAY_SETUP");
                es7.f(l05Var.a).k(108, new Object[0]);
                l05Var.e2.O(true);
                return;
        }
    }
}
