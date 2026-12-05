package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;
public final class mo9 {
    public final dp9 a;

    public mo9(dp9 dp9Var) {
        this.a = dp9Var;
    }

    public final void a(kl0 kl0Var) {
        kl0 kl0Var2;
        dp9 dp9Var = this.a;
        ArrayList arrayList = dp9Var.t3;
        int indexOf = arrayList.indexOf(kl0Var);
        if (indexOf >= 0 && dp9.z3(kl0Var)) {
            int S3 = dp9Var.S3(indexOf);
            if (S3 >= arrayList.size()) {
                S3 = arrayList.size() - 1;
            }
            rn9 rn9Var = dp9Var.R3;
            if (rn9Var != null) {
                rn9Var.d();
            }
            while (S3 >= indexOf) {
                arrayList.remove(S3);
                S3--;
            }
            kl0 kl0Var3 = null;
            if (indexOf > 0) {
                kl0Var2 = (kl0) arrayList.get(indexOf - 1);
            } else {
                kl0Var2 = null;
            }
            if (kl0Var2 != null && !kl0Var2.i && !dp9.z3(kl0Var2) && !dp9.G3(kl0Var2.b)) {
                kl0Var3 = kl0Var2;
            }
            if (arrayList.isEmpty()) {
                kl0Var3 = new kl0(new TL_iv.pageBlockParagraph(), 0, 0);
                arrayList.add(kl0Var3);
            }
            dp9Var.g3.O(false);
            rn9 rn9Var2 = dp9Var.R3;
            if (rn9Var2 != null) {
                rn9Var2.h();
            }
            if (kl0Var3 != null) {
                dp9Var.post(new yn9(dp9Var, kl0Var3, (byte) 23));
            }
        }
    }
}
