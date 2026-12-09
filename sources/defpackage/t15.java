package defpackage;

import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
public final class t15 implements glc {
    public final byte a;
    public final d25 b;

    public t15(d25 d25Var, byte b) {
        this.a = b;
        this.b = d25Var;
    }

    @Override
    public final void a(Object obj) {
        TL_account.TL_birthday tL_birthday;
        byte b = this.a;
        d25 d25Var = this.b;
        switch (b) {
            case 0:
                ((Boolean) obj).getClass();
                d25Var.dismiss();
                return;
            case 1:
                ArrayList arrayList = d25Var.d2;
                arrayList.clear();
                arrayList.addAll((List) obj);
                return;
            default:
                TL_account.TL_birthday tL_birthday2 = (TL_account.TL_birthday) obj;
                TL_account.updateBirthday updatebirthday = new TL_account.updateBirthday();
                updatebirthday.flags |= 1;
                updatebirthday.birthday = tL_birthday2;
                TLRPC.UserFull Y1 = xi7.s1(d25Var.a).Y1(njc.h(d25Var.a).e());
                if (Y1 != null) {
                    tL_birthday = Y1.birthday;
                    Y1.flags2 |= 32;
                    Y1.birthday = tL_birthday2;
                } else {
                    tL_birthday = null;
                }
                ConnectionsManager.getInstance(d25Var.a).sendRequest(updatebirthday, new no0(d25Var, Y1, tL_birthday, (byte) 27), 1024);
                xi7.s1(d25Var.a).j2();
                xi7.s1(d25Var.a).w4(0L, "BIRTHDAY_SETUP");
                dv7.f(d25Var.a).k(110, new Object[0]);
                d25Var.e2.O(true);
                return;
        }
    }
}
