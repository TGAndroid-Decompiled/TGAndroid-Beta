package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public abstract class ii0 extends oa {
    public final boolean d;
    public final boolean e;
    public final ArrayList f = new ArrayList();
    public String h;
    public hi0 n;
    public gi0 r;
    public int s;
    public boolean w;

    public ii0(boolean z, boolean z2) {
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
        tq3 tq3Var = Utilities.g;
        gi0 gi0Var = new gi0((u42) this, str, (byte) 0);
        this.r = gi0Var;
        tq3Var.c(gi0Var, 400L);
    }
}
