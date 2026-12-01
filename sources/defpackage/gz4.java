package defpackage;

import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
public final class gz4 implements shc {
    public final byte a;
    public final qz4 b;

    public gz4(qz4 qz4Var, byte b) {
        this.a = b;
        this.b = qz4Var;
    }

    @Override
    public final void a(Object obj) {
        TL_account.TL_birthday tL_birthday;
        byte b = this.a;
        qz4 qz4Var = this.b;
        switch (b) {
            case 0:
                ((Boolean) obj).getClass();
                qz4Var.dismiss();
                return;
            case 1:
                ArrayList arrayList = qz4Var.d2;
                arrayList.clear();
                arrayList.addAll((List) obj);
                return;
            default:
                TL_account.TL_birthday tL_birthday2 = (TL_account.TL_birthday) obj;
                TL_account.updateBirthday updatebirthday = new TL_account.updateBirthday();
                updatebirthday.flags |= 1;
                updatebirthday.birthday = tL_birthday2;
                TLRPC.UserFull Y1 = fg7.s1(qz4Var.a).Y1(bgc.h(qz4Var.a).e());
                if (Y1 != null) {
                    tL_birthday = Y1.birthday;
                    Y1.flags2 |= 32;
                    Y1.birthday = tL_birthday2;
                } else {
                    tL_birthday = null;
                }
                ConnectionsManager.getInstance(qz4Var.a).sendRequest(updatebirthday, new qn0(qz4Var, Y1, tL_birthday, (byte) 27), 1024);
                fg7.s1(qz4Var.a).j2();
                fg7.s1(qz4Var.a).v4(0L, "BIRTHDAY_SETUP");
                nr7.f(qz4Var.a).k(108, new Object[0]);
                qz4Var.e2.O(true);
                return;
        }
    }
}
