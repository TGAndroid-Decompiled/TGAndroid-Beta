package defpackage;

import java.io.Serializable;
public final class jb1 {
    public Serializable a;
    public lb1 b;
    public tl9 c;
    public boolean d;

    public final void a() {
        this.d = true;
        lb1 lb1Var = this.b;
        if (lb1Var != null && lb1Var.b.k(null)) {
            this.a = null;
            this.b = null;
            this.c = null;
        }
    }

    public final void finalize() {
        tl9 tl9Var;
        lb1 lb1Var = this.b;
        if (lb1Var != null) {
            kb1 kb1Var = lb1Var.b;
            if (!kb1Var.isDone()) {
                kb1Var.l(new i2("The completer object was garbage collected - this future would otherwise never complete. The tag was: " + this.a, (byte) 2));
            }
        }
        if (!this.d && (tl9Var = this.c) != null) {
            tl9Var.k(null);
        }
    }
}
