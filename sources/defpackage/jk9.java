package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class jk9 implements glc {
    public final byte a;
    public final jl9 b;

    public jk9(jl9 jl9Var, byte b) {
        this.a = b;
        this.b = jl9Var;
    }

    @Override
    public final void a(Object obj) {
        int d0;
        bic bicVar;
        byte b = this.a;
        int i = 0;
        jl9 jl9Var = this.b;
        switch (b) {
            case 0:
                HashSet hashSet = (HashSet) obj;
                al9 al9Var = jl9Var.d;
                if (!hashSet.equals(jl9Var.q0())) {
                    jl9Var.M = null;
                    al9Var.k.clear();
                    if (!hashSet.isEmpty()) {
                        ArrayList arrayList = al9Var.g;
                        int size = arrayList.size();
                        while (i < size) {
                            Object obj2 = arrayList.get(i);
                            i++;
                            TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj2;
                            TLRPC.Document document = stargiftattributemodel.document;
                            if (document != null && !hashSet.contains(Long.valueOf(document.id))) {
                                al9Var.k.add(Long.valueOf(stargiftattributemodel.document.id));
                            }
                        }
                    }
                    al9Var.s();
                    jl9Var.w0();
                    return;
                }
                return;
            case 1:
                jl9Var.j0((HashSet) obj);
                return;
            default:
                boolean booleanValue = ((Boolean) obj).booleanValue();
                al9 al9Var2 = jl9Var.d;
                if (!jl9Var.O) {
                    TL_stars.StarGiftAttribute starGiftAttribute = jl9Var.M;
                    if (starGiftAttribute != null && !al9Var2.z) {
                        jl9Var.M = null;
                        if (!al9Var2.n() && al9Var2.k(jl9Var.N) && jl9Var.Z(starGiftAttribute)) {
                            jl9Var.w0();
                            return;
                        }
                    }
                    za zaVar = jl9Var.f;
                    if (zaVar != null && (bicVar = zaVar.h3) != null) {
                        bicVar.O(true);
                        if (booleanValue) {
                            jl9Var.f.z0(0);
                        }
                    }
                    jl9Var.w0();
                    if (jl9Var.H != null && (d0 = jl9Var.d0()) != jl9Var.I) {
                        jl9Var.I = d0;
                        jl9Var.H.run();
                    }
                    if (jl9Var.f != null && jl9Var.g0()) {
                        al9Var2.r(false);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
