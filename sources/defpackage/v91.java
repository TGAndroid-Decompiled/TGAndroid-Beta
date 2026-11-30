package defpackage;

import java.io.Serializable;
public final class v91 {
    public Serializable a;
    public x91 b;
    public cg9 c;
    public boolean d;

    public final void a() {
        this.d = true;
        x91 x91Var = this.b;
        if (x91Var != null && x91Var.b.k(null)) {
            this.a = null;
            this.b = null;
            this.c = null;
        }
    }

    public final void finalize() {
        cg9 cg9Var;
        x91 x91Var = this.b;
        if (x91Var != null) {
            w91 w91Var = x91Var.b;
            if (!w91Var.isDone()) {
                w91Var.l(new j2("The completer object was garbage collected - this future would otherwise never complete. The tag was: " + this.a, (byte) 2));
            }
        }
        if (!this.d && (cg9Var = this.c) != null) {
            cg9Var.k(null);
        }
    }
}
