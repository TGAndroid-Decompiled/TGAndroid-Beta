package defpackage;

import java.io.Serializable;
public final class kb1 {
    public Serializable a;
    public mb1 b;
    public mn9 c;
    public boolean d;

    public final void a() {
        this.d = true;
        mb1 mb1Var = this.b;
        if (mb1Var != null && mb1Var.b.k(null)) {
            this.a = null;
            this.b = null;
            this.c = null;
        }
    }

    public final void finalize() {
        mn9 mn9Var;
        mb1 mb1Var = this.b;
        if (mb1Var != null) {
            lb1 lb1Var = mb1Var.b;
            if (!lb1Var.isDone()) {
                lb1Var.l(new i2("The completer object was garbage collected - this future would otherwise never complete. The tag was: " + this.a, (byte) 2));
            }
        }
        if (!this.d && (mn9Var = this.c) != null) {
            mn9Var.k(null);
        }
    }
}
