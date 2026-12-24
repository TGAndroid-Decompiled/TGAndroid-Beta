package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class mw8 extends yv8 {
    public static mw8 J2;
    public final p8 H2;
    public final String I2;

    public mw8(e eVar, int i, TLRPC.User user, t25 t25Var, String str, boolean z, k0c k0cVar) {
        super(eVar, i, user, t25Var, null, k0cVar);
        this.I2 = str;
        b41.a((FrameLayout) this.b, new a00((byte) 11));
        if (!z) {
            bi9 bi9Var = this.j1;
            int i2 = this.s0;
            bi9Var.setPadding(i2, 0, i2, bm.M(68.0f));
            p8 p8Var = new p8(getContext(), this.H0);
            this.H2 = p8Var;
            p8Var.setOnClickListener(new aw8(this, (byte) 1));
            p8 p8Var2 = this.H2;
            p8Var2.e = true;
            l61 l61Var = p8Var2.a;
            l61Var.setEnabled(true);
            l61Var.i(wi6.M0(2131749394, null), false, true);
            r1c.h(p0c.b5, p8Var2.c, p8Var2.b);
            this.b.addView(this.H2, o6f.d(-1, 68.0f, 80, 0.0f, 0.0f, 0.0f, 0.0f));
        }
        F();
    }

    @Override
    public final void E() {
        super.E();
        J2 = null;
    }

    @Override
    public final int W0() {
        return 6;
    }

    @Override
    public final void X0(View view) {
        ((qc6) view).setSlug(this.I2);
    }

    @Override
    public final View Y0(Context context, int i) {
        if (i == 6) {
            qc6 qc6Var = new qc6(context, this.H0);
            qc6Var.setPadding(0, 0, 0, bm.M(8.0f));
            return qc6Var;
        }
        return null;
    }

    @Override
    public final void a1(boolean z) {
        super.a1(z);
        this.G2.setLineSpacing(bm.M(2.0f), 1.0f);
        ((ViewGroup.MarginLayoutParams) this.G2.getLayoutParams()).bottomMargin = bm.M(14.0f);
        ((ViewGroup.MarginLayoutParams) this.G2.getLayoutParams()).topMargin = bm.M(12.0f);
        this.G2.setText(bm.K2(bm.R2(wi6.M0(2131749398, "GiftPremiumAboutThisLink"), p0c.Rc, 0, new kw8(this, (byte) 0), null), bm.W2(wi6.M0(2131749397, "GiftPremiumAboutThisLinkEnd")), "%1$s"));
    }

    @Override
    public final void b1() {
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
