package defpackage;

import java.io.Serializable;
public final class eb1 {
    public Serializable a;
    public gb1 b;
    public ol9 c;
    public boolean d;

    public final void a() {
        this.d = true;
        gb1 gb1Var = this.b;
        if (gb1Var != null && gb1Var.b.k(null)) {
            this.a = null;
            this.b = null;
            this.c = null;
        }
    }

    public final void finalize() {
        ol9 ol9Var;
        gb1 gb1Var = this.b;
        if (gb1Var != null) {
            fb1 fb1Var = gb1Var.b;
            if (!fb1Var.isDone()) {
                fb1Var.l(new j2("The completer object was garbage collected - this future would otherwise never complete. The tag was: " + this.a, (byte) 2));
            }
        }
        if (!this.d && (ol9Var = this.c) != null) {
            ol9Var.k(null);
        }
    }
}
