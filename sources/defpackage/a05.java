package defpackage;

import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
public final class a05 implements qic {
    public final byte a;
    public final k05 b;

    public a05(k05 k05Var, byte b) {
        this.a = b;
        this.b = k05Var;
    }

    @Override
    public final void a(Object obj) {
        TL_account.TL_birthday tL_birthday;
        byte b = this.a;
        k05 k05Var = this.b;
        switch (b) {
            case 0:
                ((Boolean) obj).getClass();
                k05Var.dismiss();
                return;
            case 1:
                ArrayList arrayList = k05Var.d2;
                arrayList.clear();
                arrayList.addAll((List) obj);
                return;
            default:
                TL_account.TL_birthday tL_birthday2 = (TL_account.TL_birthday) obj;
                TL_account.updateBirthday updatebirthday = new TL_account.updateBirthday();
                updatebirthday.flags |= 1;
                updatebirthday.birthday = tL_birthday2;
                TLRPC.UserFull Y1 = zg7.s1(k05Var.a).Y1(ygc.h(k05Var.a).e());
                if (Y1 != null) {
                    tL_birthday = Y1.birthday;
                    Y1.flags2 |= 32;
                    Y1.birthday = tL_birthday2;
                } else {
                    tL_birthday = null;
                }
                ConnectionsManager.getInstance(k05Var.a).sendRequest(updatebirthday, new co0(k05Var, Y1, tL_birthday, (byte) 27), 1024);
                zg7.s1(k05Var.a).j2();
                zg7.s1(k05Var.a).u4(0L, "BIRTHDAY_SETUP");
                es7.f(k05Var.a).k(108, new Object[0]);
                k05Var.e2.O(true);
                return;
        }
    }
}
