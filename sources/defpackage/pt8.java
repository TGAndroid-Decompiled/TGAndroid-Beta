package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class pt8 extends bt8 {
    public static pt8 J2;
    public final p8 H2;
    public final String I2;

    public pt8(e eVar, int i, TLRPC.User user, r15 r15Var, String str, boolean z, ewb ewbVar) {
        super(eVar, i, user, r15Var, null, ewbVar);
        this.I2 = str;
        e41.a((FrameLayout) this.b, new yz((byte) 12));
        if (!z) {
            ye9 ye9Var = this.j1;
            int i2 = this.s0;
            ye9Var.setPadding(i2, 0, i2, am.M(68.0f));
            p8 p8Var = new p8(getContext(), this.H0);
            this.H2 = p8Var;
            p8Var.setOnClickListener(new mt8(this, (byte) 0));
            p8 p8Var2 = this.H2;
            p8Var2.e = true;
            l61 l61Var = p8Var2.a;
            l61Var.setEnabled(true);
            l61Var.i(jh6.M0(2131749440, null), false, true);
            hxb.h(jwb.h5, p8Var2.c, p8Var2.b);
            this.b.addView(this.H2, b1f.d(-1, 68.0f, 80, 0.0f, 0.0f, 0.0f, 0.0f));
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
        ((db6) view).setSlug(this.I2);
    }

    @Override
    public final View X0(Context context, int i) {
        if (i == 6) {
            db6 db6Var = new db6(context, this.H0);
            db6Var.setPadding(0, 0, 0, am.M(8.0f));
            return db6Var;
        }
        return null;
    }

    @Override
    public final void Z0(boolean z) {
        super.Z0(z);
        this.G2.setLineSpacing(am.M(2.0f), 1.0f);
        ((ViewGroup.MarginLayoutParams) this.G2.getLayoutParams()).bottomMargin = am.M(14.0f);
        ((ViewGroup.MarginLayoutParams) this.G2.getLayoutParams()).topMargin = am.M(12.0f);
        this.G2.setText(am.J2(am.Q2(jh6.M0(2131749444, "GiftPremiumAboutThisLink"), jwb.Xc, 0, new nt8(this, (byte) 0), null), am.V2(jh6.M0(2131749443, "GiftPremiumAboutThisLinkEnd")), "%1$s"));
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
