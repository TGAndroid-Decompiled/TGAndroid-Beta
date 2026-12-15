package defpackage;

import java.io.Serializable;
public final class hb1 {
    public Serializable a;
    public jb1 b;
    public mm9 c;
    public boolean d;

    public final void a() {
        this.d = true;
        jb1 jb1Var = this.b;
        if (jb1Var != null && jb1Var.b.k(null)) {
            this.a = null;
            this.b = null;
            this.c = null;
        }
    }

    public final void finalize() {
        mm9 mm9Var;
        jb1 jb1Var = this.b;
        if (jb1Var != null) {
            ib1 ib1Var = jb1Var.b;
            if (!ib1Var.isDone()) {
                ib1Var.l(new j2("The completer object was garbage collected - this future would otherwise never complete. The tag was: " + this.a, (byte) 2));
            }
        }
        if (!this.d && (mm9Var = this.c) != null) {
            mm9Var.k(null);
        }
    }
}
