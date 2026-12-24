package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public abstract class kj0 extends oa {
    public final boolean d;
    public final boolean e;
    public final ArrayList f = new ArrayList();
    public String h;
    public jj0 n;
    public ij0 r;
    public int s;
    public boolean w;

    public kj0(boolean z, boolean z2) {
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
        pv3 pv3Var = Utilities.g;
        ij0 ij0Var = new ij0((gq6) this, str, (byte) 0);
        this.r = ij0Var;
        pv3Var.c(ij0Var, 400L);
    }
}
