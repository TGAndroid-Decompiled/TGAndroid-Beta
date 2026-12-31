package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
public final class er8 extends sq8 {
    public static er8 M2;
    public final p8 K2;
    public final String L2;

    public er8(e eVar, int i, s8d s8dVar, y05 y05Var, String str, boolean z, wue wueVar) {
        super(eVar, i, s8dVar, y05Var, null, wueVar);
        this.L2 = str;
        c41.a((FrameLayout) this.b, new k00((byte) 11));
        if (!z) {
            rb9 rb9Var = this.m1;
            int i2 = this.v0;
            rb9Var.setPadding(i2, 0, i2, pm.M(68.0f));
            p8 p8Var = new p8(getContext(), this.K0);
            this.K2 = p8Var;
            p8Var.setOnClickListener(new bo8(this, (byte) 3));
            p8 p8Var2 = this.K2;
            p8Var2.e = true;
            k61 k61Var = p8Var2.a;
            k61Var.setEnabled(true);
            k61Var.i(rf6.M0(2131749364, null), false, true);
            bwe.h(ave.b5, p8Var2.c, p8Var2.b);
            this.b.addView(this.K2, g2i.d(-1, 68.0f, 80, 0.0f, 0.0f, 0.0f, 0.0f));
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
        ((y86) view).setSlug(this.L2);
    }

    @Override
    public final View Y0(Context context, int i) {
        if (i == 6) {
            y86 y86Var = new y86(context, this.K0);
            y86Var.setPadding(0, 0, 0, pm.M(8.0f));
            return y86Var;
        }
        return null;
    }

    @Override
    public final void a1(boolean z) {
        super.a1(z);
        this.J2.setLineSpacing(pm.M(2.0f), 1.0f);
        ((ViewGroup.MarginLayoutParams) this.J2.getLayoutParams()).bottomMargin = pm.M(14.0f);
        ((ViewGroup.MarginLayoutParams) this.J2.getLayoutParams()).topMargin = pm.M(12.0f);
        this.J2.setText(pm.L2(pm.S2(rf6.M0(2131749368, "GiftPremiumAboutThisLink"), ave.Rc, 0, new cr8(this, (byte) 0), null), pm.X2(rf6.M0(2131749367, "GiftPremiumAboutThisLinkEnd")), "%1$s"));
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
