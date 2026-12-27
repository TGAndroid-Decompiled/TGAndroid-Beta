package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public abstract class hj0 extends oa {
    public final boolean d;
    public final boolean e;
    public final ArrayList f = new ArrayList();
    public String h;
    public gj0 n;
    public fj0 r;
    public int s;
    public boolean w;

    public hj0(boolean z, boolean z2) {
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
        jv3 jv3Var = Utilities.g;
        fj0 fj0Var = new fj0((zp6) this, str, (byte) 0);
        this.r = fj0Var;
        jv3Var.c(fj0Var, 400L);
    }
}
