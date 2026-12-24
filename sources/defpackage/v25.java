package defpackage;

import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tlgen.TLMethod_account_updateBirthday;
public final class v25 implements cqc {
    public final byte a;
    public final e35 b;

    public v25(e35 e35Var, byte b) {
        this.a = b;
        this.b = e35Var;
    }

    @Override
    public final void a(Object obj) {
        TL_account.TL_birthday tL_birthday;
        byte b = this.a;
        e35 e35Var = this.b;
        switch (b) {
            case 0:
                ((Boolean) obj).getClass();
                e35Var.dismiss();
                return;
            case 1:
                ArrayList arrayList = e35Var.d2;
                arrayList.clear();
                arrayList.addAll((List) obj);
                return;
            default:
                TL_account.TL_birthday tL_birthday2 = (TL_account.TL_birthday) obj;
                TLMethod_account_updateBirthday tLMethod_account_updateBirthday = new TLMethod_account_updateBirthday();
                tLMethod_account_updateBirthday.birthday = tL_birthday2;
                TLRPC.UserFull a2 = pk7.u1(e35Var.a).a2(znc.h(e35Var.a).e());
                if (a2 != null) {
                    tL_birthday = a2.birthday;
                    a2.flags2 |= 32;
                    a2.birthday = tL_birthday2;
                } else {
                    tL_birthday = null;
                }
                ConnectionsManager.getInstance(e35Var.a).sendRequest(tLMethod_account_updateBirthday, new mo0(e35Var, a2, tL_birthday, (byte) 27), 1024);
                pk7.u1(e35Var.a).l2();
                pk7.u1(e35Var.a).y4(0L, "BIRTHDAY_SETUP");
                xw7.f(e35Var.a).k(110, new Object[0]);
                e35Var.e2.O(true);
                return;
        }
    }
}
