package defpackage;

import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
public final class fz4 implements phc {
    public final byte a;
    public final pz4 b;

    public fz4(pz4 pz4Var, byte b) {
        this.a = b;
        this.b = pz4Var;
    }

    @Override
    public final void a(Object obj) {
        TL_account.TL_birthday tL_birthday;
        byte b = this.a;
        pz4 pz4Var = this.b;
        switch (b) {
            case 0:
                ((Boolean) obj).getClass();
                pz4Var.dismiss();
                return;
            case 1:
                ArrayList arrayList = pz4Var.d2;
                arrayList.clear();
                arrayList.addAll((List) obj);
                return;
            default:
                TL_account.TL_birthday tL_birthday2 = (TL_account.TL_birthday) obj;
                TL_account.updateBirthday updatebirthday = new TL_account.updateBirthday();
                updatebirthday.flags |= 1;
                updatebirthday.birthday = tL_birthday2;
                TLRPC.UserFull Y1 = fg7.s1(pz4Var.a).Y1(yfc.h(pz4Var.a).e());
                if (Y1 != null) {
                    tL_birthday = Y1.birthday;
                    Y1.flags2 |= 32;
                    Y1.birthday = tL_birthday2;
                } else {
                    tL_birthday = null;
                }
                ConnectionsManager.getInstance(pz4Var.a).sendRequest(updatebirthday, new qn0(pz4Var, Y1, tL_birthday, (byte) 27), 1024);
                fg7.s1(pz4Var.a).j2();
                fg7.s1(pz4Var.a).v4(0L, "BIRTHDAY_SETUP");
                kr7.f(pz4Var.a).k(108, new Object[0]);
                pz4Var.e2.O(true);
                return;
        }
    }
}
