package defpackage;

import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
public final class r35 implements ubf {
    public final byte a;
    public final a45 b;

    public r35(a45 a45Var, byte b) {
        this.a = b;
        this.b = a45Var;
    }

    @Override
    public final void a(Object obj) {
        osb osbVar;
        byte b = this.a;
        a45 a45Var = this.b;
        switch (b) {
            case 0:
                osb osbVar2 = (osb) obj;
                ?? tLMethod = new TLMethod();
                tLMethod.birthday = osbVar2;
                l2d c2 = mk7.w1(a45Var.a).c2(t9f.h(a45Var.a).e());
                if (c2 != null) {
                    osbVar = c2.birthday;
                    c2.flags2 |= 32;
                    c2.birthday = osbVar2;
                } else {
                    osbVar = null;
                }
                ConnectionsManager.getInstance(a45Var.a).sendRequest(tLMethod, new dp0(a45Var, c2, osbVar, (byte) 27), 1024);
                mk7.w1(a45Var.a).n2();
                mk7.w1(a45Var.a).A4(0L, "BIRTHDAY_SETUP");
                ex7.f(a45Var.a).k(110, new Object[0]);
                a45Var.h2.O(true);
                return;
            case 1:
                ArrayList arrayList = a45Var.g2;
                arrayList.clear();
                arrayList.addAll((List) obj);
                return;
            default:
                ((Boolean) obj).getClass();
                a45Var.dismiss();
                return;
        }
    }
}
