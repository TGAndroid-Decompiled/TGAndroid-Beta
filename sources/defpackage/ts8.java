package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class ts8 extends gs8 {
    public static ts8 J2;
    public final p8 H2;
    public final String I2;

    public ts8(e eVar, int i, TLRPC.User user, n05 n05Var, String str, boolean z, nvb nvbVar) {
        super(eVar, i, user, n05Var, null, nvbVar);
        this.I2 = str;
        z31.a((FrameLayout) this.b, new tz((byte) 12));
        if (!z) {
            ce9 ce9Var = this.j1;
            int i2 = this.s0;
            ce9Var.setPadding(i2, 0, i2, ul.M(68.0f));
            p8 p8Var = new p8(getContext(), this.H0);
            this.H2 = p8Var;
            p8Var.setOnClickListener(new os7(this, (byte) 27));
            p8 p8Var2 = this.H2;
            p8Var2.e = true;
            g61 g61Var = p8Var2.a;
            g61Var.setEnabled(true);
            g61Var.i(fg6.M0(2131749457, null), false, true);
            qwb.h(svb.h5, p8Var2.c, p8Var2.b);
            this.b.addView(this.H2, n0f.d(-1, 68.0f, 80, 0.0f, 0.0f, 0.0f, 0.0f));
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
        ((y96) view).setSlug(this.I2);
    }

    @Override
    public final View X0(Context context, int i) {
        if (i == 6) {
            y96 y96Var = new y96(context, this.H0);
            y96Var.setPadding(0, 0, 0, ul.M(8.0f));
            return y96Var;
        }
        return null;
    }

    @Override
    public final void Z0(boolean z) {
        super.Z0(z);
        this.G2.setLineSpacing(ul.M(2.0f), 1.0f);
        ((ViewGroup.MarginLayoutParams) this.G2.getLayoutParams()).bottomMargin = ul.M(14.0f);
        ((ViewGroup.MarginLayoutParams) this.G2.getLayoutParams()).topMargin = ul.M(12.0f);
        this.G2.setText(ul.I2(ul.P2(fg6.M0(2131749461, "GiftPremiumAboutThisLink"), svb.Xc, 0, new rs8(this, (byte) 0), null), ul.U2(fg6.M0(2131749460, "GiftPremiumAboutThisLinkEnd")), "%1$s"));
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
