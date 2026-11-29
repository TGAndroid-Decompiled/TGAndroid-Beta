package defpackage;

import android.view.View;
public final class f78 implements View.OnLongClickListener {
    public final byte a;
    public final x88 b;

    public f78(x88 x88Var, byte b) {
        this.a = b;
        this.b = x88Var;
    }

    @Override
    public final boolean onLongClick(View view) {
        byte b = this.a;
        boolean z = false;
        x88 x88Var = this.b;
        switch (b) {
            case 0:
                if (x88Var.v0(true)) {
                    return false;
                }
                bw5 G = bw5.G(x88Var.z0.w, x88Var.r0, view);
                G.b(2131232122, nd6.M0(2131748532, null), new c78(x88Var, (byte) 6), false);
                if (x88Var.A3 > 0) {
                    z = true;
                }
                G.k(2131231791, nd6.M0(2131748531, null), new c78(x88Var, (byte) 7), z);
                G.W(5);
                G.a0 = true;
                G.a0();
                return true;
            default:
                x88Var.B0.j(x88Var.v0(false));
                return true;
        }
    }
}
