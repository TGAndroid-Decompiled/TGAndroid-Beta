package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;
public final class nm9 {
    public final en9 a;

    public nm9(en9 en9Var) {
        this.a = en9Var;
    }

    public final void a(xk0 xk0Var) {
        xk0 xk0Var2;
        en9 en9Var = this.a;
        ArrayList arrayList = en9Var.t3;
        int indexOf = arrayList.indexOf(xk0Var);
        if (indexOf >= 0 && en9.z3(xk0Var)) {
            int S3 = en9Var.S3(indexOf);
            if (S3 >= arrayList.size()) {
                S3 = arrayList.size() - 1;
            }
            rl9 rl9Var = en9Var.R3;
            if (rl9Var != null) {
                rl9Var.d();
            }
            while (S3 >= indexOf) {
                arrayList.remove(S3);
                S3--;
            }
            xk0 xk0Var3 = null;
            if (indexOf > 0) {
                xk0Var2 = (xk0) arrayList.get(indexOf - 1);
            } else {
                xk0Var2 = null;
            }
            if (xk0Var2 != null && !xk0Var2.i && !en9.z3(xk0Var2) && !en9.G3(xk0Var2.b)) {
                xk0Var3 = xk0Var2;
            }
            if (arrayList.isEmpty()) {
                xk0Var3 = new xk0(new TL_iv.pageBlockParagraph(), 0, 0);
                arrayList.add(xk0Var3);
            }
            en9Var.g3.O(false);
            rl9 rl9Var2 = en9Var.R3;
            if (rl9Var2 != null) {
                rl9Var2.h();
            }
            if (xk0Var3 != null) {
                en9Var.post(new yl9(en9Var, xk0Var3, (byte) 23));
            }
        }
    }
}
