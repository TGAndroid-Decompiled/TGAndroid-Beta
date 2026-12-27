package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;
public final class dz9 {
    public final uz9 a;

    public dz9(uz9 uz9Var) {
        this.a = uz9Var;
    }

    public final void a(jn0 jn0Var) {
        jn0 jn0Var2;
        uz9 uz9Var = this.a;
        ArrayList arrayList = uz9Var.w3;
        int indexOf = arrayList.indexOf(jn0Var);
        if (indexOf >= 0 && uz9.C3(jn0Var)) {
            int V3 = uz9Var.V3(indexOf);
            if (V3 >= arrayList.size()) {
                V3 = arrayList.size() - 1;
            }
            iy9 iy9Var = uz9Var.U3;
            if (iy9Var != null) {
                iy9Var.d();
            }
            while (V3 >= indexOf) {
                arrayList.remove(V3);
                V3--;
            }
            jn0 jn0Var3 = null;
            if (indexOf > 0) {
                jn0Var2 = (jn0) arrayList.get(indexOf - 1);
            } else {
                jn0Var2 = null;
            }
            if (jn0Var2 != null && !jn0Var2.i && !uz9.C3(jn0Var2) && !uz9.J3(jn0Var2.b)) {
                jn0Var3 = jn0Var2;
            }
            if (arrayList.isEmpty()) {
                jn0Var3 = new jn0(new TL_iv.pageBlockParagraph(), 0, 0);
                arrayList.add(jn0Var3);
            }
            uz9Var.j3.O(false);
            iy9 iy9Var2 = uz9Var.U3;
            if (iy9Var2 != null) {
                iy9Var2.h();
            }
            if (jn0Var3 != null) {
                uz9Var.post(new py9(uz9Var, jn0Var3, (byte) 23));
            }
        }
    }
}
