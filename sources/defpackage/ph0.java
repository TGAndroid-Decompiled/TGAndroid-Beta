package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public abstract class ph0 extends la {
    public final boolean d;
    public final boolean e;
    public final ArrayList f = new ArrayList();
    public String h;
    public oh0 n;
    public nh0 r;
    public int s;
    public boolean w;

    public ph0(boolean z, boolean z2) {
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
        aq3 aq3Var = Utilities.g;
        nh0 nh0Var = new nh0((ve6) this, str, (byte) 0);
        this.r = nh0Var;
        aq3Var.d(nh0Var, 400L);
    }
}
