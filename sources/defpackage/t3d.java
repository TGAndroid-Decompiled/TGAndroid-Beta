package defpackage;

import java.util.ArrayList;
import org.telegram.ui.Wallet.c;
public final class t3d implements qmc {
    public final byte a;
    public final x3d b;
    public final u11 c;
    public final c d;

    public t3d(x3d x3dVar, u11 u11Var, c cVar, byte b) {
        this.a = b;
        this.b = x3dVar;
        this.c = u11Var;
        this.d = cVar;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        String str = "NULL_ERROR";
        c cVar = this.d;
        u11 u11Var = this.c;
        x3d x3dVar = this.b;
        switch (b) {
            case 0:
                y85 y85Var = (y85) obj;
                String str2 = (String) obj2;
                u11Var.c(false);
                if (y85Var == null) {
                    m41 b0 = m41.b0(x3dVar);
                    if (str2 != null) {
                        str = str2;
                    }
                    b0.f0(str, false);
                    return;
                }
                e4d e4dVar = new e4d();
                e4dVar.h = true;
                ArrayList arrayList = e4dVar.a;
                arrayList.clear();
                if (!y85Var.d()) {
                    arrayList.addAll(y85Var.f());
                }
                e4dVar.b0();
                e4dVar.f = new xxc(x3dVar, cVar, (byte) 20);
                x3dVar.presentFragment(e4dVar);
                return;
            default:
                v85 v85Var = (v85) obj;
                String str3 = (String) obj2;
                u11Var.c(false);
                if (v85Var == null) {
                    m41 b02 = m41.b0(x3dVar);
                    if (str3 != null) {
                        str = str3;
                    }
                    b02.f0(str, false);
                    return;
                } else if (x3dVar.f) {
                    v85Var.close();
                    return;
                } else {
                    x3dVar.e.add(v85Var);
                    e4d e4dVar2 = new e4d();
                    y85 y85Var2 = v85Var.b;
                    ArrayList arrayList2 = e4dVar2.a;
                    arrayList2.clear();
                    if (!y85Var2.d()) {
                        arrayList2.addAll(y85Var2.f());
                    }
                    e4dVar2.b0();
                    e4dVar2.f = new b0d(x3dVar, cVar, v85Var, (byte) 9);
                    x3dVar.presentFragment(e4dVar2);
                    return;
                }
        }
    }
}
