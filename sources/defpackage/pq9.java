package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;
public final class pq9 {
    public final gr9 a;

    public pq9(gr9 gr9Var) {
        this.a = gr9Var;
    }

    public final void a(wl0 wl0Var) {
        wl0 wl0Var2;
        gr9 gr9Var = this.a;
        ArrayList arrayList = gr9Var.u3;
        int indexOf = arrayList.indexOf(wl0Var);
        if (indexOf >= 0 && gr9.A3(wl0Var)) {
            int T3 = gr9Var.T3(indexOf);
            if (T3 >= arrayList.size()) {
                T3 = arrayList.size() - 1;
            }
            tp9 tp9Var = gr9Var.S3;
            if (tp9Var != null) {
                tp9Var.d();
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
            if (wl0Var2 != null && !wl0Var2.i && !gr9.A3(wl0Var2) && !gr9.H3(wl0Var2.b)) {
                wl0Var3 = wl0Var2;
            }
            if (arrayList.isEmpty()) {
                wl0Var3 = new wl0(new TL_iv.pageBlockParagraph(), 0, 0);
                arrayList.add(wl0Var3);
            }
            gr9Var.h3.O(false);
            tp9 tp9Var2 = gr9Var.S3;
            if (tp9Var2 != null) {
                tp9Var2.h();
            }
            if (wl0Var3 != null) {
                gr9Var.post(new bq9(gr9Var, wl0Var3, (byte) 23));
            }
        }
    }
}
