package defpackage;

import android.view.View;
public final class nb8 implements View.OnLongClickListener {
    public final byte a;
    public final dd8 b;

    public nb8(dd8 dd8Var, byte b) {
        this.a = b;
        this.b = dd8Var;
    }

    @Override
    public final boolean onLongClick(View view) {
        byte b = this.a;
        boolean z = false;
        dd8 dd8Var = this.b;
        switch (b) {
            case 0:
                if (dd8Var.p0(true)) {
                    return false;
                }
                sy5 I = sy5.I(dd8Var.j0.w, dd8Var.b0, view);
                I.b(2131232124, fg6.M0(2131748554, null), new kb8(dd8Var, (byte) 6), false);
                if (dd8Var.k3 > 0) {
                    z = true;
                }
                I.l(2131231793, fg6.M0(2131748553, null), new kb8(dd8Var, (byte) 7), z);
                I.Y(5);
                I.l0 = true;
                I.c0();
                return true;
            default:
                dd8Var.l0.j(dd8Var.p0(false));
                return true;
        }
    }
}
