package defpackage;

import java.io.Serializable;
public final class vc1 {
    public Serializable a;
    public xc1 b;
    public eu9 c;
    public boolean d;

    public final void a() {
        this.d = true;
        xc1 xc1Var = this.b;
        if (xc1Var != null && xc1Var.b.k(null)) {
            this.a = null;
            this.b = null;
            this.c = null;
        }
    }

    public final void finalize() {
        eu9 eu9Var;
        xc1 xc1Var = this.b;
        if (xc1Var != null) {
            wc1 wc1Var = xc1Var.b;
            if (!wc1Var.isDone()) {
                wc1Var.l(new i2("The completer object was garbage collected - this future would otherwise never complete. The tag was: " + this.a, (byte) 2));
            }
        }
        if (!this.d && (eu9Var = this.c) != null) {
            eu9Var.k(null);
        }
    }
}
