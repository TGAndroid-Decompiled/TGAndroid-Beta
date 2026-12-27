package defpackage;

import java.io.Serializable;
public final class rc1 {
    public Serializable a;
    public tc1 b;
    public zu9 c;
    public boolean d;

    public final void a() {
        this.d = true;
        tc1 tc1Var = this.b;
        if (tc1Var != null && tc1Var.b.k(null)) {
            this.a = null;
            this.b = null;
            this.c = null;
        }
    }

    public final void finalize() {
        zu9 zu9Var;
        tc1 tc1Var = this.b;
        if (tc1Var != null) {
            sc1 sc1Var = tc1Var.b;
            if (!sc1Var.isDone()) {
                sc1Var.l(new i2("The completer object was garbage collected - this future would otherwise never complete. The tag was: " + this.a, (byte) 2));
            }
        }
        if (!this.d && (zu9Var = this.c) != null) {
            zu9Var.k(null);
        }
    }
}
