package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public abstract class nh0 extends la {
    public final boolean d;
    public final boolean e;
    public final ArrayList f = new ArrayList();
    public String h;
    public mh0 n;
    public lh0 r;
    public int s;
    public boolean w;

    public nh0(boolean z, boolean z2) {
        this.d = z;
        this.e = z2;
    }

    public final void F() {
        if (this.r != null) {
            Utilities.g.a(this.r);
            this.r = null;
        }
        this.s++;
    }

    public final void G(String str) {
        F();
        if (TextUtils.isEmpty(str)) {
            this.f.clear();
            this.w = false;
            f();
            return;
        }
        this.w = true;
        vq3 vq3Var = Utilities.g;
        lh0 lh0Var = new lh0((ih6) this, str, (byte) 0);
        this.r = lh0Var;
        vq3Var.c(lh0Var, 400L);
    }
}
