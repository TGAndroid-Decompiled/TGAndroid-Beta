package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public abstract class oi0 extends ma {
    public final boolean d;
    public final boolean e;
    public final ArrayList f = new ArrayList();
    public String h;
    public ni0 n;
    public mi0 r;
    public int s;
    public boolean w;

    public oi0(boolean z, boolean z2) {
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
        js3 js3Var = Utilities.g;
        mi0 mi0Var = new mi0((nk6) this, str, (byte) 0);
        this.r = mi0Var;
        js3Var.c(mi0Var, 400L);
    }
}
