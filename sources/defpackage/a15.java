package defpackage;

import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
public final class a15 implements yjf {
    public final byte a;
    public final i15 b;

    public a15(i15 i15Var, byte b) {
        this.a = b;
        this.b = i15Var;
    }

    @Override
    public final void a(Object obj) {
        elb elbVar;
        byte b = this.a;
        i15 i15Var = this.b;
        switch (b) {
            case 0:
                elb elbVar2 = (elb) obj;
                ?? tLMethod = new TLMethod();
                tLMethod.birthday = elbVar2;
                t8d c2 = gg7.w1(i15Var.a).c2(zhf.h(i15Var.a).e());
                if (c2 != null) {
                    elbVar = c2.birthday;
                    c2.flags2 |= 32;
                    c2.birthday = elbVar2;
                } else {
                    elbVar = null;
                }
                ConnectionsManager.getInstance(i15Var.a).sendRequest(tLMethod, new wo0(i15Var, c2, elbVar, (byte) 27), 1024);
                gg7.w1(i15Var.a).n2();
                gg7.w1(i15Var.a).A4(0L, "BIRTHDAY_SETUP");
                ws7.f(i15Var.a).k(110, new Object[0]);
                i15Var.h2.O(true);
                return;
            case 1:
                ArrayList arrayList = i15Var.g2;
                arrayList.clear();
                arrayList.addAll((List) obj);
                return;
            default:
                ((Boolean) obj).getClass();
                i15Var.dismiss();
                return;
        }
    }
}
