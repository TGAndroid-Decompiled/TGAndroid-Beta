package defpackage;

import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
public final class ky4 implements rfc {
    public final byte a;
    public final uy4 b;

    public ky4(uy4 uy4Var, byte b) {
        this.a = b;
        this.b = uy4Var;
    }

    @Override
    public final void a(Object obj) {
        TL_account.TL_birthday tL_birthday;
        byte b = this.a;
        uy4 uy4Var = this.b;
        switch (b) {
            case 0:
                ((Boolean) obj).getClass();
                uy4Var.dismiss();
                return;
            case 1:
                ArrayList arrayList = uy4Var.h2;
                arrayList.clear();
                arrayList.addAll((List) obj);
                return;
            default:
                TL_account.TL_birthday tL_birthday2 = (TL_account.TL_birthday) obj;
                TL_account.updateBirthday updatebirthday = new TL_account.updateBirthday();
                updatebirthday.flags |= 1;
                updatebirthday.birthday = tL_birthday2;
                TLRPC.UserFull Z1 = ye7.t1(uy4Var.a).Z1(aec.h(uy4Var.a).e());
                if (Z1 != null) {
                    tL_birthday = Z1.birthday;
                    Z1.flags2 |= 32;
                    Z1.birthday = tL_birthday2;
                } else {
                    tL_birthday = null;
                }
                ConnectionsManager.getInstance(uy4Var.a).sendRequest(updatebirthday, new fo0(uy4Var, Z1, tL_birthday, (byte) 27), 1024);
                ye7.t1(uy4Var.a).k2();
                ye7.t1(uy4Var.a).w4(0L, "BIRTHDAY_SETUP");
                op7.f(uy4Var.a).k(108, new Object[0]);
                uy4Var.i2.O(true);
                return;
        }
    }
}
