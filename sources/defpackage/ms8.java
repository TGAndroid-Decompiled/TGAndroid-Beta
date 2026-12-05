package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class ms8 extends zr8 {
    public static ms8 J2;
    public final o8 H2;
    public final String I2;

    public ms8(e eVar, int i, TLRPC.User user, h05 h05Var, String str, boolean z, hvb hvbVar) {
        super(eVar, i, user, h05Var, null, hvbVar);
        this.I2 = str;
        u31.a((FrameLayout) this.b, new oz((byte) 12));
        if (!z) {
            td9 td9Var = this.j1;
            int i2 = this.s0;
            td9Var.setPadding(i2, 0, i2, pl.M(68.0f));
            o8 o8Var = new o8(getContext(), this.H0);
            this.H2 = o8Var;
            o8Var.setOnClickListener(new is7(this, (byte) 27));
            o8 o8Var2 = this.H2;
            o8Var2.e = true;
            b61 b61Var = o8Var2.a;
            b61Var.setEnabled(true);
            b61Var.i(ag6.M0(2131749456, null), false, true);
            jwb.h(lvb.h5, o8Var2.c, o8Var2.b);
            this.b.addView(this.H2, j0f.d(-1, 68.0f, 80, 0.0f, 0.0f, 0.0f, 0.0f));
        }
        F();
    }

    @Override
    public final void E() {
        super.E();
        J2 = null;
    }

    @Override
    public final int V0() {
        return 6;
    }

    @Override
    public final void W0(View view) {
        ((t96) view).setSlug(this.I2);
    }

    @Override
    public final View X0(Context context, int i) {
        if (i == 6) {
            t96 t96Var = new t96(context, this.H0);
            t96Var.setPadding(0, 0, 0, pl.M(8.0f));
            return t96Var;
        }
        return null;
    }

    @Override
    public final void Z0(boolean z) {
        super.Z0(z);
        this.G2.setLineSpacing(pl.M(2.0f), 1.0f);
        ((ViewGroup.MarginLayoutParams) this.G2.getLayoutParams()).bottomMargin = pl.M(14.0f);
        ((ViewGroup.MarginLayoutParams) this.G2.getLayoutParams()).topMargin = pl.M(12.0f);
        this.G2.setText(pl.I2(pl.P2(ag6.M0(2131749460, "GiftPremiumAboutThisLink"), lvb.Xc, 0, new ks8(this, (byte) 0), null), pl.U2(ag6.M0(2131749459, "GiftPremiumAboutThisLinkEnd")), "%1$s"));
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
