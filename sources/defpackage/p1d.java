package defpackage;

import java.util.ArrayList;
import org.telegram.ui.Wallet.c;
public final class p1d implements qkc {
    public final byte a;
    public final t1d b;
    public final u11 c;
    public final c d;

    public p1d(t1d t1dVar, u11 u11Var, c cVar, byte b) {
        this.a = b;
        this.b = t1dVar;
        this.c = u11Var;
        this.d = cVar;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        String str = "NULL_ERROR";
        c cVar = this.d;
        u11 u11Var = this.c;
        t1d t1dVar = this.b;
        switch (b) {
            case 0:
                g85 g85Var = (g85) obj;
                String str2 = (String) obj2;
                u11Var.c(false);
                if (g85Var == null) {
                    m41 b0 = m41.b0(t1dVar);
                    if (str2 != null) {
                        str = str2;
                    }
                    b0.f0(str, false);
                    return;
                }
                a2d a2dVar = new a2d();
                a2dVar.h = true;
                ArrayList arrayList = a2dVar.a;
                arrayList.clear();
                if (!g85Var.d()) {
                    arrayList.addAll(g85Var.f());
                }
                a2dVar.b0();
                a2dVar.f = new xvc(t1dVar, cVar, (byte) 20);
                t1dVar.presentFragment(a2dVar);
                return;
            default:
                d85 d85Var = (d85) obj;
                String str3 = (String) obj2;
                u11Var.c(false);
                if (d85Var == null) {
                    m41 b02 = m41.b0(t1dVar);
                    if (str3 != null) {
                        str = str3;
                    }
                    b02.f0(str, false);
                    return;
                } else if (t1dVar.f) {
                    d85Var.close();
                    return;
                } else {
                    t1dVar.e.add(d85Var);
                    a2d a2dVar2 = new a2d();
                    g85 g85Var2 = d85Var.b;
                    ArrayList arrayList2 = a2dVar2.a;
                    arrayList2.clear();
                    if (!g85Var2.d()) {
                        arrayList2.addAll(g85Var2.f());
                    }
                    a2dVar2.b0();
                    a2dVar2.f = new nyc(t1dVar, cVar, d85Var, (byte) 7);
                    t1dVar.presentFragment(a2dVar2);
                    return;
                }
        }
    }
}
