package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;
public final class sx9 {
    public final ky9 a;

    public sx9(ky9 ky9Var) {
        this.a = ky9Var;
    }

    public final void a(mm0 mm0Var) {
        mm0 mm0Var2;
        ky9 ky9Var = this.a;
        ArrayList arrayList = ky9Var.x3;
        int indexOf = arrayList.indexOf(mm0Var);
        if (indexOf >= 0 && ky9.A3(mm0Var)) {
            int T3 = ky9Var.T3(indexOf);
            if (T3 >= arrayList.size()) {
                T3 = arrayList.size() - 1;
            }
            xw9 xw9Var = ky9Var.V3;
            if (xw9Var != null) {
                xw9Var.d();
            }
            while (T3 >= indexOf) {
                arrayList.remove(T3);
                T3--;
            }
            mm0 mm0Var3 = null;
            if (indexOf > 0) {
                mm0Var2 = (mm0) arrayList.get(indexOf - 1);
            } else {
                mm0Var2 = null;
            }
            if (mm0Var2 != null && !mm0Var2.i && !ky9.A3(mm0Var2) && !ky9.H3(mm0Var2.b)) {
                mm0Var3 = mm0Var2;
            }
            if (arrayList.isEmpty()) {
                mm0Var3 = new mm0(new TL_iv.pageBlockParagraph(), 0, 0);
                arrayList.add(mm0Var3);
            }
            ky9Var.k3.O(false);
            xw9 xw9Var2 = ky9Var.V3;
            if (xw9Var2 != null) {
                xw9Var2.h();
            }
            if (mm0Var3 != null) {
                ky9Var.post(new ex9(ky9Var, mm0Var3, (byte) 23));
            }
        }
    }
}
