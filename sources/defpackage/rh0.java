package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public abstract class rh0 extends na {
    public final boolean d;
    public final boolean e;
    public final ArrayList f = new ArrayList();
    public String h;
    public qh0 n;
    public ph0 r;
    public int s;
    public boolean w;

    public rh0(boolean z, boolean z2) {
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
        ar3 ar3Var = Utilities.g;
        ph0 ph0Var = new ph0((nh6) this, str, (byte) 0);
        this.r = ph0Var;
        ar3Var.c(ph0Var, 400L);
    }
}
