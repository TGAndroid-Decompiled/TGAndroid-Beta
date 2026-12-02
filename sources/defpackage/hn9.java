package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;
public final class hn9 {
    public final yn9 a;

    public hn9(yn9 yn9Var) {
        this.a = yn9Var;
    }

    public final void a(jl0 jl0Var) {
        jl0 jl0Var2;
        yn9 yn9Var = this.a;
        ArrayList arrayList = yn9Var.t3;
        int indexOf = arrayList.indexOf(jl0Var);
        if (indexOf >= 0 && yn9.A3(jl0Var)) {
            int T3 = yn9Var.T3(indexOf);
            if (T3 >= arrayList.size()) {
                T3 = arrayList.size() - 1;
            }
            lm9 lm9Var = yn9Var.R3;
            if (lm9Var != null) {
                lm9Var.d();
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
            if (jl0Var2 != null && !jl0Var2.i && !yn9.A3(jl0Var2) && !yn9.H3(jl0Var2.b)) {
                jl0Var3 = jl0Var2;
            }
            if (arrayList.isEmpty()) {
                jl0Var3 = new jl0(new TL_iv.pageBlockParagraph(), 0, 0);
                arrayList.add(jl0Var3);
            }
            yn9Var.g3.O(false);
            lm9 lm9Var2 = yn9Var.R3;
            if (lm9Var2 != null) {
                lm9Var2.h();
            }
            if (jl0Var3 != null) {
                yn9Var.post(new sm9(yn9Var, jl0Var3, (byte) 23));
            }
        }
    }
}
