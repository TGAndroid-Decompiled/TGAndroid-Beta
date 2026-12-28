package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
public final class ku8 extends xt8 {
    public static ku8 M2;
    public final n8 K2;
    public final String L2;

    public ku8(e eVar, int i, qzc qzcVar, o35 o35Var, String str, boolean z, wie wieVar) {
        super(eVar, i, qzcVar, o35Var, null, wieVar);
        this.L2 = str;
        n41.a((FrameLayout) this.b, new o00((byte) 11));
        if (!z) {
            kf9 kf9Var = this.m1;
            int i2 = this.v0;
            kf9Var.setPadding(i2, 0, i2, nm.M(68.0f));
            n8 n8Var = new n8(getContext(), this.K0);
            this.K2 = n8Var;
            n8Var.setOnClickListener(new fr8(this, (byte) 3));
            n8 n8Var2 = this.K2;
            n8Var2.e = true;
            v61 v61Var = n8Var2.a;
            v61Var.setEnabled(true);
            v61Var.i(ki6.M0(2131749364, null), false, true);
            cke.h(aje.b5, n8Var2.c, n8Var2.b);
            this.b.addView(this.K2, nqh.d(-1, 68.0f, 80, 0.0f, 0.0f, 0.0f, 0.0f));
        }
        D();
    }

    @Override
    public final void C() {
        super.C();
        M2 = null;
    }

    @Override
    public final int W0() {
        return 6;
    }

    @Override
    public final void X0(View view) {
        ((hc6) view).setSlug(this.L2);
    }

    @Override
    public final View Y0(Context context, int i) {
        if (i == 6) {
            hc6 hc6Var = new hc6(context, this.K0);
            hc6Var.setPadding(0, 0, 0, nm.M(8.0f));
            return hc6Var;
        }
        return null;
    }

    @Override
    public final void a1(boolean z) {
        super.a1(z);
        this.J2.setLineSpacing(nm.M(2.0f), 1.0f);
        ((ViewGroup.MarginLayoutParams) this.J2.getLayoutParams()).bottomMargin = nm.M(14.0f);
        ((ViewGroup.MarginLayoutParams) this.J2.getLayoutParams()).topMargin = nm.M(12.0f);
        this.J2.setText(nm.L2(nm.S2(ki6.M0(2131749368, "GiftPremiumAboutThisLink"), aje.Rc, 0, new iu8(this, (byte) 0), null), nm.X2(ki6.M0(2131749367, "GiftPremiumAboutThisLinkEnd")), "%1$s"));
    }

    @Override
    public final void b1() {
        int i = this.Z1;
        this.a2 = i;
        this.b2 = i + 1;
        int i2 = i + 2;
        this.Z1 = i2;
        this.c2 = i2;
        this.d2 = i2;
        int size = this.R1.size() + i2;
        this.e2 = size;
        this.Z1 = size + 1;
        this.f2 = size;
    }
}
