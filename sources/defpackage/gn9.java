package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;
public final class gn9 {
    public final xn9 a;

    public gn9(xn9 xn9Var) {
        this.a = xn9Var;
    }

    public final void a(kl0 kl0Var) {
        kl0 kl0Var2;
        xn9 xn9Var = this.a;
        ArrayList arrayList = xn9Var.t3;
        int indexOf = arrayList.indexOf(kl0Var);
        if (indexOf >= 0 && xn9.A3(kl0Var)) {
            int T3 = xn9Var.T3(indexOf);
            if (T3 >= arrayList.size()) {
                T3 = arrayList.size() - 1;
            }
            lm9 lm9Var = xn9Var.R3;
            if (lm9Var != null) {
                lm9Var.d();
            }
            while (T3 >= indexOf) {
                arrayList.remove(T3);
                T3--;
            }
            kl0 kl0Var3 = null;
            if (indexOf > 0) {
                kl0Var2 = (kl0) arrayList.get(indexOf - 1);
            } else {
                kl0Var2 = null;
            }
            if (kl0Var2 != null && !kl0Var2.i && !xn9.A3(kl0Var2) && !xn9.H3(kl0Var2.b)) {
                kl0Var3 = kl0Var2;
            }
            if (arrayList.isEmpty()) {
                kl0Var3 = new kl0(new TL_iv.pageBlockParagraph(), 0, 0);
                arrayList.add(kl0Var3);
            }
            xn9Var.g3.O(false);
            lm9 lm9Var2 = xn9Var.R3;
            if (lm9Var2 != null) {
                lm9Var2.h();
            }
            if (kl0Var3 != null) {
                xn9Var.post(new sm9(xn9Var, kl0Var3, (byte) 23));
            }
        }
    }
}
