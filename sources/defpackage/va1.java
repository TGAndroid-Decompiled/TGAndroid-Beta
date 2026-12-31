package defpackage;

import java.io.Serializable;
public final class va1 {
    public Serializable a;
    public xa1 b;
    public zh9 c;
    public boolean d;

    public final void a() {
        this.d = true;
        xa1 xa1Var = this.b;
        if (xa1Var != null && xa1Var.b.k(null)) {
            this.a = null;
            this.b = null;
            this.c = null;
        }
    }

    public final void finalize() {
        zh9 zh9Var;
        xa1 xa1Var = this.b;
        if (xa1Var != null) {
            wa1 wa1Var = xa1Var.b;
            if (!wa1Var.isDone()) {
                wa1Var.l(new w3("The completer object was garbage collected - this future would otherwise never complete. The tag was: " + this.a, (byte) 1));
            }
        }
        if (!this.d && (zh9Var = this.c) != null) {
            zh9Var.k(null);
        }
    }
}
