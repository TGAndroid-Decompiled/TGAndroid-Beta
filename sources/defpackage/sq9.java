package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;
public final class sq9 {
    public final jr9 a;

    public sq9(jr9 jr9Var) {
        this.a = jr9Var;
    }

    public final void a(wl0 wl0Var) {
        wl0 wl0Var2;
        jr9 jr9Var = this.a;
        ArrayList arrayList = jr9Var.u3;
        int indexOf = arrayList.indexOf(wl0Var);
        if (indexOf >= 0 && jr9.A3(wl0Var)) {
            int T3 = jr9Var.T3(indexOf);
            if (T3 >= arrayList.size()) {
                T3 = arrayList.size() - 1;
            }
            xp9 xp9Var = jr9Var.S3;
            if (xp9Var != null) {
                xp9Var.d();
            }
            while (T3 >= indexOf) {
                arrayList.remove(T3);
                T3--;
            }
            wl0 wl0Var3 = null;
            if (indexOf > 0) {
                wl0Var2 = (wl0) arrayList.get(indexOf - 1);
            } else {
                wl0Var2 = null;
            }
            if (wl0Var2 != null && !wl0Var2.i && !jr9.A3(wl0Var2) && !jr9.H3(wl0Var2.b)) {
                wl0Var3 = wl0Var2;
            }
            if (arrayList.isEmpty()) {
                wl0Var3 = new wl0(new TL_iv.pageBlockParagraph(), 0, 0);
                arrayList.add(wl0Var3);
            }
            jr9Var.h3.O(false);
            xp9 xp9Var2 = jr9Var.S3;
            if (xp9Var2 != null) {
                xp9Var2.h();
            }
            if (wl0Var3 != null) {
                jr9Var.post(new fq9(jr9Var, wl0Var3, (byte) 23));
            }
        }
    }
}
