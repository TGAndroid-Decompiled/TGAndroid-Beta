package defpackage;

import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
public final class r75 implements qhe {
    public final byte a;
    public final b85 b;

    public r75(b85 b85Var, byte b) {
        this.a = b;
        this.b = b85Var;
    }

    @Override
    public final void a(Object obj) {
        TL_account.TL_birthday tL_birthday;
        byte b = this.a;
        b85 b85Var = this.b;
        switch (b) {
            case 0:
                ((Boolean) obj).getClass();
                b85Var.dismiss();
                return;
            case 1:
                ArrayList arrayList = b85Var.g2;
                arrayList.clear();
                arrayList.addAll((List) obj);
                return;
            default:
                TL_account.TL_birthday tL_birthday2 = (TL_account.TL_birthday) obj;
                ?? tLMethod = new TLMethod();
                tLMethod.birthday = tL_birthday2;
                TLRPC.UserFull c2 = kq7.w1(b85Var.a).c2(mfe.h(b85Var.a).e());
                if (c2 != null) {
                    tL_birthday = c2.birthday;
                    c2.flags2 |= 32;
                    c2.birthday = tL_birthday2;
                } else {
                    tL_birthday = null;
                }
                ConnectionsManager.getInstance(b85Var.a).sendRequest(tLMethod, new aq0(b85Var, c2, tL_birthday, (byte) 27), 1024);
                kq7.w1(b85Var.a).n2();
                kq7.w1(b85Var.a).C4(0L, "BIRTHDAY_SETUP");
                e38.f(b85Var.a).k(110, new Object[0]);
                b85Var.h2.O(true);
                return;
        }
    }
}
