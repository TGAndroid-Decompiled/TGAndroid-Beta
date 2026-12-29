package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
public final class dw8 extends pv8 {
    public static dw8 M2;
    public final n8 K2;
    public final String L2;

    public dw8(e eVar, int i, k2d k2dVar, p35 p35Var, String str, boolean z, ule uleVar) {
        super(eVar, i, k2dVar, p35Var, null, uleVar);
        this.L2 = str;
        o41.a((FrameLayout) this.b, new o00((byte) 11));
        if (!z) {
            ch9 ch9Var = this.m1;
            int i2 = this.v0;
            ch9Var.setPadding(i2, 0, i2, nm.M(68.0f));
            n8 n8Var = new n8(getContext(), this.K0);
            this.K2 = n8Var;
            n8Var.setOnClickListener(new xs8(this, (byte) 3));
            n8 n8Var2 = this.K2;
            n8Var2.e = true;
            w61 w61Var = n8Var2.a;
            w61Var.setEnabled(true);
            w61Var.i(fj6.M0(2131749364, null), false, true);
            ane.h(yle.b5, n8Var2.c, n8Var2.b);
            this.b.addView(this.K2, euh.d(-1, 68.0f, 80, 0.0f, 0.0f, 0.0f, 0.0f));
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
        ((lc6) view).setSlug(this.L2);
    }

    @Override
    public final View Y0(Context context, int i) {
        if (i == 6) {
            lc6 lc6Var = new lc6(context, this.K0);
            lc6Var.setPadding(0, 0, 0, nm.M(8.0f));
            return lc6Var;
        }
        return null;
    }

    @Override
    public final void a1(boolean z) {
        super.a1(z);
        this.J2.setLineSpacing(nm.M(2.0f), 1.0f);
        ((ViewGroup.MarginLayoutParams) this.J2.getLayoutParams()).bottomMargin = nm.M(14.0f);
        ((ViewGroup.MarginLayoutParams) this.J2.getLayoutParams()).topMargin = nm.M(12.0f);
        this.J2.setText(nm.L2(nm.S2(fj6.M0(2131749368, "GiftPremiumAboutThisLink"), yle.Rc, 0, new bw8(this, (byte) 0), null), nm.X2(fj6.M0(2131749367, "GiftPremiumAboutThisLinkEnd")), "%1$s"));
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
