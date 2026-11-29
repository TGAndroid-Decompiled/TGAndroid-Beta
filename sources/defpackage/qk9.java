package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;
public final class qk9 {
    public final hl9 a;

    public qk9(hl9 hl9Var) {
        this.a = hl9Var;
    }

    public final void a(ml0 ml0Var) {
        ml0 ml0Var2;
        hl9 hl9Var = this.a;
        ArrayList arrayList = hl9Var.t3;
        int indexOf = arrayList.indexOf(ml0Var);
        if (indexOf >= 0 && hl9.v3(ml0Var)) {
            int O3 = hl9Var.O3(indexOf);
            if (O3 >= arrayList.size()) {
                O3 = arrayList.size() - 1;
            }
            uj9 uj9Var = hl9Var.R3;
            if (uj9Var != null) {
                uj9Var.d();
            }
            while (O3 >= indexOf) {
                arrayList.remove(O3);
                O3--;
            }
            ml0 ml0Var3 = null;
            if (indexOf > 0) {
                ml0Var2 = (ml0) arrayList.get(indexOf - 1);
            } else {
                ml0Var2 = null;
            }
            if (ml0Var2 != null && !ml0Var2.i && !hl9.v3(ml0Var2) && !hl9.C3(ml0Var2.b)) {
                ml0Var3 = ml0Var2;
            }
            if (arrayList.isEmpty()) {
                ml0Var3 = new ml0(new TL_iv.pageBlockParagraph(), 0, 0);
                arrayList.add(ml0Var3);
            }
            hl9Var.g3.O(false);
            uj9 uj9Var2 = hl9Var.R3;
            if (uj9Var2 != null) {
                uj9Var2.h();
            }
            if (ml0Var3 != null) {
                hl9Var.post(new bk9(hl9Var, ml0Var3, (byte) 23));
            }
        }
    }
}
