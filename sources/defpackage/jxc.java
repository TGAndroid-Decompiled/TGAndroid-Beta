package defpackage;

import java.util.ArrayList;
import org.telegram.ui.Wallet.c;
public final class jxc implements ggc {
    public final byte a;
    public final nxc b;
    public final m01 c;
    public final c d;

    public jxc(nxc nxcVar, m01 m01Var, c cVar, byte b) {
        this.a = b;
        this.b = nxcVar;
        this.c = m01Var;
        this.d = cVar;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        String str = "NULL_ERROR";
        c cVar = this.d;
        m01 m01Var = this.c;
        nxc nxcVar = this.b;
        switch (b) {
            case 0:
                u45 u45Var = (u45) obj;
                String str2 = (String) obj2;
                m01Var.c(false);
                if (u45Var == null) {
                    e31 b0 = e31.b0(nxcVar);
                    if (str2 != null) {
                        str = str2;
                    }
                    b0.f0(str, false);
                    return;
                }
                uxc uxcVar = new uxc();
                uxcVar.h = true;
                ArrayList arrayList = uxcVar.a;
                arrayList.clear();
                if (!u45Var.d()) {
                    arrayList.addAll(u45Var.f());
                }
                uxcVar.Z();
                uxcVar.f = new nnc(nxcVar, cVar, (byte) 28);
                nxcVar.presentFragment(uxcVar);
                return;
            default:
                r45 r45Var = (r45) obj;
                String str3 = (String) obj2;
                m01Var.c(false);
                if (r45Var == null) {
                    e31 b02 = e31.b0(nxcVar);
                    if (str3 != null) {
                        str = str3;
                    }
                    b02.f0(str, false);
                    return;
                } else if (nxcVar.f) {
                    r45Var.close();
                    return;
                } else {
                    nxcVar.e.add(r45Var);
                    uxc uxcVar2 = new uxc();
                    u45 u45Var2 = r45Var.b;
                    ArrayList arrayList2 = uxcVar2.a;
                    arrayList2.clear();
                    if (!u45Var2.d()) {
                        arrayList2.addAll(u45Var2.f());
                    }
                    uxcVar2.Z();
                    uxcVar2.f = new kwc(nxcVar, cVar, r45Var, (byte) 4);
                    nxcVar.presentFragment(uxcVar2);
                    return;
                }
        }
    }
}
