package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public abstract class ki0 extends oa {
    public final boolean d;
    public final boolean e;
    public final ArrayList f = new ArrayList();
    public String h;
    public ji0 n;
    public ii0 r;
    public int s;
    public boolean w;

    public ki0(boolean z, boolean z2) {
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
        iu3 iu3Var = Utilities.g;
        ii0 ii0Var = new ii0((xo6) this, str, (byte) 0);
        this.r = ii0Var;
        iu3Var.c(ii0Var, 400L);
    }
}
