package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;
public final class nl9 {
    public final em9 a;

    public nl9(em9 em9Var) {
        this.a = em9Var;
    }

    public final void a(mk0 mk0Var) {
        mk0 mk0Var2;
        em9 em9Var = this.a;
        ArrayList arrayList = em9Var.t3;
        int indexOf = arrayList.indexOf(mk0Var);
        if (indexOf >= 0 && em9.w3(mk0Var)) {
            int P3 = em9Var.P3(indexOf);
            if (P3 >= arrayList.size()) {
                P3 = arrayList.size() - 1;
            }
            rk9 rk9Var = em9Var.R3;
            if (rk9Var != null) {
                rk9Var.d();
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
            if (mk0Var2 != null && !mk0Var2.i && !em9.w3(mk0Var2) && !em9.D3(mk0Var2.b)) {
                mk0Var3 = mk0Var2;
            }
            if (arrayList.isEmpty()) {
                mk0Var3 = new mk0(new TL_iv.pageBlockParagraph(), 0, 0);
                arrayList.add(mk0Var3);
            }
            em9Var.g3.O(false);
            rk9 rk9Var2 = em9Var.R3;
            if (rk9Var2 != null) {
                rk9Var2.h();
            }
            if (mk0Var3 != null) {
                em9Var.post(new yk9(em9Var, mk0Var3, (byte) 23));
            }
        }
    }
}
