package defpackage;

import java.util.ArrayList;
import org.telegram.ui.Wallet.c;
public final class j3d implements jmc {
    public final byte a;
    public final n3d b;
    public final u11 c;
    public final c d;

    public j3d(n3d n3dVar, u11 u11Var, c cVar, byte b) {
        this.a = b;
        this.b = n3dVar;
        this.c = u11Var;
        this.d = cVar;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        String str = "NULL_ERROR";
        c cVar = this.d;
        u11 u11Var = this.c;
        n3d n3dVar = this.b;
        switch (b) {
            case 0:
                w85 w85Var = (w85) obj;
                String str2 = (String) obj2;
                u11Var.c(false);
                if (w85Var == null) {
                    m41 b0 = m41.b0(n3dVar);
                    if (str2 != null) {
                        str = str2;
                    }
                    b0.f0(str, false);
                    return;
                }
                u3d u3dVar = new u3d();
                u3dVar.h = true;
                ArrayList arrayList = u3dVar.a;
                arrayList.clear();
                if (!w85Var.d()) {
                    arrayList.addAll(w85Var.f());
                }
                u3dVar.b0();
                u3dVar.f = new qxc(n3dVar, cVar, (byte) 20);
                n3dVar.presentFragment(u3dVar);
                return;
            default:
                t85 t85Var = (t85) obj;
                String str3 = (String) obj2;
                u11Var.c(false);
                if (t85Var == null) {
                    m41 b02 = m41.b0(n3dVar);
                    if (str3 != null) {
                        str = str3;
                    }
                    b02.f0(str, false);
                    return;
                } else if (n3dVar.f) {
                    t85Var.close();
                    return;
                } else {
                    n3dVar.e.add(t85Var);
                    u3d u3dVar2 = new u3d();
                    w85 w85Var2 = t85Var.b;
                    ArrayList arrayList2 = u3dVar2.a;
                    arrayList2.clear();
                    if (!w85Var2.d()) {
                        arrayList2.addAll(w85Var2.f());
                    }
                    u3dVar2.b0();
                    u3dVar2.f = new szc(n3dVar, cVar, t85Var, (byte) 9);
                    n3dVar.presentFragment(u3dVar2);
                    return;
                }
        }
    }
}
