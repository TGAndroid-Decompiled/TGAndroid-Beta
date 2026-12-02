package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public abstract class mh0 extends la {
    public final boolean d;
    public final boolean e;
    public final ArrayList f = new ArrayList();
    public String h;
    public lh0 n;
    public kh0 r;
    public int s;
    public boolean w;

    public mh0(boolean z, boolean z2) {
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
        uq3 uq3Var = Utilities.g;
        kh0 kh0Var = new kh0((xg6) this, str, (byte) 0);
        this.r = kh0Var;
        uq3Var.d(kh0Var, 400L);
    }
}
