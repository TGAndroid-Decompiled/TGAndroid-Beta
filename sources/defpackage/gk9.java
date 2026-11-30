package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;
public final class gk9 {
    public final xk9 a;

    public gk9(xk9 xk9Var) {
        this.a = xk9Var;
    }

    public final void a(mk0 mk0Var) {
        mk0 mk0Var2;
        xk9 xk9Var = this.a;
        ArrayList arrayList = xk9Var.t3;
        int indexOf = arrayList.indexOf(mk0Var);
        if (indexOf >= 0 && xk9.w3(mk0Var)) {
            int P3 = xk9Var.P3(indexOf);
            if (P3 >= arrayList.size()) {
                P3 = arrayList.size() - 1;
            }
            kj9 kj9Var = xk9Var.R3;
            if (kj9Var != null) {
                kj9Var.d();
            }
            while (P3 >= indexOf) {
                arrayList.remove(P3);
                P3--;
            }
            mk0 mk0Var3 = null;
            if (indexOf > 0) {
                mk0Var2 = (mk0) arrayList.get(indexOf - 1);
            } else {
                mk0Var2 = null;
            }
            if (mk0Var2 != null && !mk0Var2.i && !xk9.w3(mk0Var2) && !xk9.D3(mk0Var2.b)) {
                mk0Var3 = mk0Var2;
            }
            if (arrayList.isEmpty()) {
                mk0Var3 = new mk0(new TL_iv.pageBlockParagraph(), 0, 0);
                arrayList.add(mk0Var3);
            }
            xk9Var.g3.O(false);
            kj9 kj9Var2 = xk9Var.R3;
            if (kj9Var2 != null) {
                kj9Var2.h();
            }
            if (mk0Var3 != null) {
                xk9Var.post(new rj9(xk9Var, mk0Var3, (byte) 23));
            }
        }
    }
}
