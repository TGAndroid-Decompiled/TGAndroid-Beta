package defpackage;

import java.util.ArrayList;
import org.telegram.ui.Wallet.c;
public final class v3d implements smc {
    public final byte a;
    public final z3d b;
    public final u11 c;
    public final c d;

    public v3d(z3d z3dVar, u11 u11Var, c cVar, byte b) {
        this.a = b;
        this.b = z3dVar;
        this.c = u11Var;
        this.d = cVar;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        String str = "NULL_ERROR";
        c cVar = this.d;
        u11 u11Var = this.c;
        z3d z3dVar = this.b;
        switch (b) {
            case 0:
                z85 z85Var = (z85) obj;
                String str2 = (String) obj2;
                u11Var.c(false);
                if (z85Var == null) {
                    m41 b0 = m41.b0(z3dVar);
                    if (str2 != null) {
                        str = str2;
                    }
                    b0.f0(str, false);
                    return;
                }
                g4d g4dVar = new g4d();
                g4dVar.h = true;
                ArrayList arrayList = g4dVar.a;
                arrayList.clear();
                if (!z85Var.d()) {
                    arrayList.addAll(z85Var.f());
                }
                g4dVar.b0();
                g4dVar.f = new iwc(z3dVar, cVar, (byte) 21);
                z3dVar.presentFragment(g4dVar);
                return;
            default:
                w85 w85Var = (w85) obj;
                String str3 = (String) obj2;
                u11Var.c(false);
                if (w85Var == null) {
                    m41 b02 = m41.b0(z3dVar);
                    if (str3 != null) {
                        str = str3;
                    }
                    b02.f0(str, false);
                    return;
                } else if (z3dVar.f) {
                    w85Var.close();
                    return;
                } else {
                    z3dVar.e.add(w85Var);
                    g4d g4dVar2 = new g4d();
                    z85 z85Var2 = w85Var.b;
                    ArrayList arrayList2 = g4dVar2.a;
                    arrayList2.clear();
                    if (!z85Var2.d()) {
                        arrayList2.addAll(z85Var2.f());
                    }
                    g4dVar2.b0();
                    g4dVar2.f = new d0d(z3dVar, cVar, w85Var, (byte) 9);
                    z3dVar.presentFragment(g4dVar2);
                    return;
                }
        }
    }
}
