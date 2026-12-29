package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;
public final class or9 {
    public final fs9 a;

    public or9(fs9 fs9Var) {
        this.a = fs9Var;
    }

    public final void a(nm0 nm0Var) {
        nm0 nm0Var2;
        fs9 fs9Var = this.a;
        ArrayList arrayList = fs9Var.w3;
        int indexOf = arrayList.indexOf(nm0Var);
        if (indexOf >= 0 && fs9.C3(nm0Var)) {
            int V3 = fs9Var.V3(indexOf);
            if (V3 >= arrayList.size()) {
                V3 = arrayList.size() - 1;
            }
            uq9 uq9Var = fs9Var.U3;
            if (uq9Var != null) {
                uq9Var.d();
            }
            while (V3 >= indexOf) {
                arrayList.remove(V3);
                V3--;
            }
            nm0 nm0Var3 = null;
            if (indexOf > 0) {
                nm0Var2 = (nm0) arrayList.get(indexOf - 1);
            } else {
                nm0Var2 = null;
            }
            if (nm0Var2 != null && !nm0Var2.i && !fs9.C3(nm0Var2) && !fs9.J3(nm0Var2.b)) {
                nm0Var3 = nm0Var2;
            }
            if (arrayList.isEmpty()) {
                nm0Var3 = new nm0(new TL_iv.pageBlockParagraph(), 0, 0);
                arrayList.add(nm0Var3);
            }
            fs9Var.j3.O(false);
            uq9 uq9Var2 = fs9Var.U3;
            if (uq9Var2 != null) {
                uq9Var2.h();
            }
            if (nm0Var3 != null) {
                fs9Var.post(new br9(fs9Var, nm0Var3, (byte) 23));
            }
        }
    }
}
