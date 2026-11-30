package defpackage;

import android.view.View;
public final class qi3 {
    public final byte a;
    public final ri3 b;
    public final View c;

    public qi3(ri3 ri3Var, View view, byte b) {
        this.a = b;
        this.b = ri3Var;
        this.c = view;
    }

    public final void a(boolean z) {
        byte b = this.a;
        View view = this.c;
        ri3 ri3Var = this.b;
        switch (b) {
            case 0:
                if (view instanceof xg3) {
                    ri3Var.P0.F0.i((xg3) view, false);
                    if (z) {
                        gl.e3(new jc((byte) 28), 500L);
                        return;
                    }
                    return;
                }
                return;
            default:
                if (view instanceof xg3) {
                    ri3Var.P0.F0.i((xg3) view, false);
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
