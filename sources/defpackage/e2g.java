package defpackage;

import java.util.ArrayList;
import org.telegram.ui.Wallet.c;
public final class e2g implements rjf {
    public final byte a;
    public final j2g b;
    public final t11 c;
    public final c d;

    public e2g(j2g j2gVar, t11 t11Var, c cVar, byte b) {
        this.a = b;
        this.b = j2gVar;
        this.c = t11Var;
        this.d = cVar;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        String str = "NULL_ERROR";
        c cVar = this.d;
        t11 t11Var = this.c;
        j2g j2gVar = this.b;
        switch (b) {
            case 0:
                v75 v75Var = (v75) obj;
                String str2 = (String) obj2;
                t11Var.c(false);
                if (v75Var == null) {
                    j41 b0 = j41.b0(j2gVar);
                    if (str2 != null) {
                        str = str2;
                    }
                    b0.g0(str, false);
                    return;
                }
                q2g q2gVar = new q2g();
                q2gVar.h = true;
                ArrayList arrayList = q2gVar.a;
                arrayList.clear();
                if (!v75Var.e()) {
                    arrayList.addAll(v75Var.i());
                }
                q2gVar.f0();
                q2gVar.f = new psf(j2gVar, cVar, (byte) 27);
                j2gVar.presentFragment(q2gVar);
                return;
            default:
                s75 s75Var = (s75) obj;
                String str3 = (String) obj2;
                t11Var.c(false);
                if (s75Var == null) {
                    j41 b02 = j41.b0(j2gVar);
                    if (str3 != null) {
                        str = str3;
                    }
                    b02.g0(str, false);
                    return;
                } else if (j2gVar.f) {
                    s75Var.close();
                    return;
                } else {
                    j2gVar.e.add(s75Var);
                    q2g q2gVar2 = new q2g();
                    v75 v75Var2 = s75Var.b;
                    ArrayList arrayList2 = q2gVar2.a;
                    arrayList2.clear();
                    if (!v75Var2.e()) {
                        arrayList2.addAll(v75Var2.i());
                    }
                    q2gVar2.f0();
                    q2gVar2.f = new gmf(j2gVar, cVar, s75Var, (byte) 21);
                    j2gVar.presentFragment(q2gVar2);
                    return;
                }
        }
    }
}
