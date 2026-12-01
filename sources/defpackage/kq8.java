package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class kq8 extends xp8 {
    public static kq8 J2;
    public final n8 H2;
    public final String I2;

    public kq8(e eVar, int i, TLRPC.User user, dz4 dz4Var, String str, boolean z, vsb vsbVar) {
        super(eVar, i, user, dz4Var, null, vsbVar);
        this.I2 = str;
        h31.a((FrameLayout) this.b, new az((byte) 12));
        if (!z) {
            qb9 qb9Var = this.j1;
            int i2 = this.s0;
            qb9Var.setPadding(i2, 0, i2, gl.M(68.0f));
            n8 n8Var = new n8(getContext(), this.H0);
            this.H2 = n8Var;
            n8Var.setOnClickListener(new uu7(this, (byte) 26));
            n8 n8Var2 = this.H2;
            n8Var2.e = true;
            o51 o51Var = n8Var2.a;
            o51Var.setEnabled(true);
            o51Var.i(ue6.M0(2131749456, null), false, true);
            xtb.h(zsb.h5, n8Var2.c, n8Var2.b);
            this.b.addView(this.H2, rxe.d(-1, 68.0f, 80, 0.0f, 0.0f, 0.0f, 0.0f));
        }
        G();
    }

    @Override
    public final void F() {
        super.F();
        J2 = null;
    }

    @Override
    public final int V0() {
        return 6;
    }

    @Override
    public final void W0(View view) {
        ((n86) view).setSlug(this.I2);
    }

    @Override
    public final View X0(Context context, int i) {
        if (i == 6) {
            n86 n86Var = new n86(context, this.H0);
            n86Var.setPadding(0, 0, 0, gl.M(8.0f));
            return n86Var;
        }
        return null;
    }

    @Override
    public final void Z0(boolean z) {
        super.Z0(z);
        this.G2.setLineSpacing(gl.M(2.0f), 1.0f);
        ((ViewGroup.MarginLayoutParams) this.G2.getLayoutParams()).bottomMargin = gl.M(14.0f);
        ((ViewGroup.MarginLayoutParams) this.G2.getLayoutParams()).topMargin = gl.M(12.0f);
        this.G2.setText(gl.H2(gl.O2(ue6.M0(2131749460, "GiftPremiumAboutThisLink"), zsb.Xc, 0, new iq8(this, (byte) 0), null), gl.T2(ue6.M0(2131749459, "GiftPremiumAboutThisLinkEnd")), "%1$s"));
    }

    @Override
    public final void a1() {
        int i = this.W1;
        this.X1 = i;
        this.Y1 = i + 1;
        int i2 = i + 2;
        this.W1 = i2;
        this.Z1 = i2;
        this.a2 = i2;
        int size = this.O1.size() + i2;
        this.b2 = size;
        this.W1 = size + 1;
        this.c2 = size;
    }
}
