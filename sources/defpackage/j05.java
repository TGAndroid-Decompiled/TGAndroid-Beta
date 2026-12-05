package defpackage;

import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
public final class j05 implements fkc {
    public final byte a;
    public final t05 b;

    public j05(t05 t05Var, byte b) {
        this.a = b;
        this.b = t05Var;
    }

    @Override
    public final void a(Object obj) {
        TL_account.TL_birthday tL_birthday;
        byte b = this.a;
        t05 t05Var = this.b;
        switch (b) {
            case 0:
                ((Boolean) obj).getClass();
                t05Var.dismiss();
                return;
            case 1:
                ArrayList arrayList = t05Var.d2;
                arrayList.clear();
                arrayList.addAll((List) obj);
                return;
            default:
                TL_account.TL_birthday tL_birthday2 = (TL_account.TL_birthday) obj;
                TL_account.updateBirthday updatebirthday = new TL_account.updateBirthday();
                updatebirthday.flags |= 1;
                updatebirthday.birthday = tL_birthday2;
                TLRPC.UserFull Y1 = kh7.s1(t05Var.a).Y1(nic.h(t05Var.a).e());
                if (Y1 != null) {
                    tL_birthday = Y1.birthday;
                    Y1.flags2 |= 32;
                    Y1.birthday = tL_birthday2;
                } else {
                    tL_birthday = null;
                }
                ConnectionsManager.getInstance(t05Var.a).sendRequest(updatebirthday, new do0(t05Var, Y1, tL_birthday, (byte) 27), 1024);
                kh7.s1(t05Var.a).j2();
                kh7.s1(t05Var.a).w4(0L, "BIRTHDAY_SETUP");
                rt7.f(t05Var.a).k(110, new Object[0]);
                t05Var.e2.O(true);
                return;
        }
    }
}
