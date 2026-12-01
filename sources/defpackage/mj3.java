package defpackage;

import android.view.View;
public final class mj3 {
    public final byte a;
    public final nj3 b;
    public final View c;

    public mj3(nj3 nj3Var, View view, byte b) {
        this.a = b;
        this.b = nj3Var;
        this.c = view;
    }

    public final void a(boolean z) {
        byte b = this.a;
        View view = this.c;
        nj3 nj3Var = this.b;
        switch (b) {
            case 0:
                if (view instanceof th3) {
                    nj3Var.P0.F0.i((th3) view, false);
                    if (z) {
                        gl.e3(new jc((byte) 28), 500L);
                        return;
                    }
                    return;
                }
                return;
            default:
                if (view instanceof th3) {
                    nj3Var.P0.F0.i((th3) view, false);
                    if (z) {
                        gl.e3(new jc((byte) 28), 500L);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
