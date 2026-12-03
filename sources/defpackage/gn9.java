package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;
public final class gn9 {
    public final xn9 a;

    public gn9(xn9 xn9Var) {
        this.a = xn9Var;
    }

    public final void a(jl0 jl0Var) {
        jl0 jl0Var2;
        xn9 xn9Var = this.a;
        ArrayList arrayList = xn9Var.t3;
        int indexOf = arrayList.indexOf(jl0Var);
        if (indexOf >= 0 && xn9.A3(jl0Var)) {
            int T3 = xn9Var.T3(indexOf);
            if (T3 >= arrayList.size()) {
                T3 = arrayList.size() - 1;
            }
            km9 km9Var = xn9Var.R3;
            if (km9Var != null) {
                km9Var.d();
            }
            while (T3 >= indexOf) {
                arrayList.remove(T3);
                T3--;
            }
            jl0 jl0Var3 = null;
            if (indexOf > 0) {
                jl0Var2 = (jl0) arrayList.get(indexOf - 1);
            } else {
                jl0Var2 = null;
            }
            if (jl0Var2 != null && !jl0Var2.i && !xn9.A3(jl0Var2) && !xn9.H3(jl0Var2.b)) {
                jl0Var3 = jl0Var2;
            }
            if (arrayList.isEmpty()) {
                jl0Var3 = new jl0(new TL_iv.pageBlockParagraph(), 0, 0);
                arrayList.add(jl0Var3);
            }
            xn9Var.g3.O(false);
            km9 km9Var2 = xn9Var.R3;
            if (km9Var2 != null) {
                km9Var2.h();
            }
            if (jl0Var3 != null) {
                xn9Var.post(new rm9(xn9Var, jl0Var3, (byte) 23));
            }
        }
    }
}
