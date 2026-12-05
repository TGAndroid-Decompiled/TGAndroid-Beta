package defpackage;

import java.io.Serializable;
public final class ua1 {
    public Serializable a;
    public wa1 b;
    public jk9 c;
    public boolean d;

    public final void a() {
        this.d = true;
        wa1 wa1Var = this.b;
        if (wa1Var != null && wa1Var.b.k(null)) {
            this.a = null;
            this.b = null;
            this.c = null;
        }
    }

    public final void finalize() {
        jk9 jk9Var;
        wa1 wa1Var = this.b;
        if (wa1Var != null) {
            va1 va1Var = wa1Var.b;
            if (!va1Var.isDone()) {
                va1Var.l(new j2("The completer object was garbage collected - this future would otherwise never complete. The tag was: " + this.a, (byte) 2));
            }
        }
        if (!this.d && (jk9Var = this.c) != null) {
            jk9Var.k(null);
        }
    }
}
