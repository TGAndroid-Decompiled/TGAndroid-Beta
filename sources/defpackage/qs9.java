package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;
public final class qs9 {
    public final ht9 a;

    public qs9(ht9 ht9Var) {
        this.a = ht9Var;
    }

    public final void a(vl0 vl0Var) {
        vl0 vl0Var2;
        ht9 ht9Var = this.a;
        ArrayList arrayList = ht9Var.t3;
        int indexOf = arrayList.indexOf(vl0Var);
        if (indexOf >= 0 && ht9.B3(vl0Var)) {
            int U3 = ht9Var.U3(indexOf);
            if (U3 >= arrayList.size()) {
                U3 = arrayList.size() - 1;
            }
            wr9 wr9Var = ht9Var.R3;
            if (wr9Var != null) {
                wr9Var.d();
            }
            while (U3 >= indexOf) {
                arrayList.remove(U3);
                U3--;
            }
            vl0 vl0Var3 = null;
            if (indexOf > 0) {
                vl0Var2 = (vl0) arrayList.get(indexOf - 1);
            } else {
                vl0Var2 = null;
            }
            if (vl0Var2 != null && !vl0Var2.i && !ht9.B3(vl0Var2) && !ht9.I3(vl0Var2.b)) {
                vl0Var3 = vl0Var2;
            }
            if (arrayList.isEmpty()) {
                vl0Var3 = new vl0(new TL_iv.pageBlockParagraph(), 0, 0);
                arrayList.add(vl0Var3);
            }
            ht9Var.g3.O(false);
            wr9 wr9Var2 = ht9Var.R3;
            if (wr9Var2 != null) {
                wr9Var2.h();
            }
            if (vl0Var3 != null) {
                ht9Var.post(new ds9(ht9Var, vl0Var3, (byte) 23));
            }
        }
    }
}
