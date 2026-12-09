package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;
public final class sp9 {
    public final jq9 a;

    public sp9(jq9 jq9Var) {
        this.a = jq9Var;
    }

    public final void a(vl0 vl0Var) {
        vl0 vl0Var2;
        jq9 jq9Var = this.a;
        ArrayList arrayList = jq9Var.u3;
        int indexOf = arrayList.indexOf(vl0Var);
        if (indexOf >= 0 && jq9.A3(vl0Var)) {
            int T3 = jq9Var.T3(indexOf);
            if (T3 >= arrayList.size()) {
                T3 = arrayList.size() - 1;
            }
            wo9 wo9Var = jq9Var.S3;
            if (wo9Var != null) {
                wo9Var.d();
            }
            while (T3 >= indexOf) {
                arrayList.remove(T3);
                T3--;
            }
            vl0 vl0Var3 = null;
            if (indexOf > 0) {
                vl0Var2 = (vl0) arrayList.get(indexOf - 1);
            } else {
                vl0Var2 = null;
            }
            if (vl0Var2 != null && !vl0Var2.i && !jq9.A3(vl0Var2) && !jq9.H3(vl0Var2.b)) {
                vl0Var3 = vl0Var2;
            }
            if (arrayList.isEmpty()) {
                vl0Var3 = new vl0(new TL_iv.pageBlockParagraph(), 0, 0);
                arrayList.add(vl0Var3);
            }
            jq9Var.h3.O(false);
            wo9 wo9Var2 = jq9Var.S3;
            if (wo9Var2 != null) {
                wo9Var2.h();
            }
            if (vl0Var3 != null) {
                jq9Var.post(new dp9(jq9Var, vl0Var3, (byte) 23));
            }
        }
    }
}
