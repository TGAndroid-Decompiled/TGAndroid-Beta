package defpackage;

import java.io.Serializable;
public final class ha1 {
    public Serializable a;
    public ja1 b;
    public ki9 c;
    public boolean d;

    public final void a() {
        this.d = true;
        ja1 ja1Var = this.b;
        if (ja1Var != null && ja1Var.b.k(null)) {
            this.a = null;
            this.b = null;
            this.c = null;
        }
    }

    public final void finalize() {
        ki9 ki9Var;
        ja1 ja1Var = this.b;
        if (ja1Var != null) {
            ia1 ia1Var = ja1Var.b;
            if (!ia1Var.isDone()) {
                ia1Var.l(new j2("The completer object was garbage collected - this future would otherwise never complete. The tag was: " + this.a, (byte) 2));
            }
        }
        if (!this.d && (ki9Var = this.c) != null) {
            ki9Var.k(null);
        }
    }
}
