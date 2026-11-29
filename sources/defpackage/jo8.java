package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class jo8 extends wn8 {
    public static jo8 N2;
    public final n8 L2;
    public final String M2;

    public jo8(e eVar, int i, TLRPC.User user, iy4 iy4Var, String str, boolean z, wqb wqbVar) {
        super(eVar, i, user, iy4Var, null, wqbVar);
        this.M2 = str;
        v31.a((FrameLayout) this.b, new oz((byte) 11));
        if (!z) {
            u99 u99Var = this.n1;
            int i2 = this.u0;
            u99Var.setPadding(i2, 0, i2, hm.L(68.0f));
            n8 n8Var = new n8(getContext(), this.J0);
            this.L2 = n8Var;
            n8Var.setOnClickListener(new b97(this, (byte) 28));
            n8 n8Var2 = this.L2;
            n8Var2.e = true;
            c61 c61Var = n8Var2.a;
            c61Var.setEnabled(true);
            c61Var.i(nd6.M0(2131749432, null), false, true);
            asb.h(brb.h5, n8Var2.c, n8Var2.b);
            this.b.addView(this.L2, dve.d(-1, 68.0f, 80, 0.0f, 0.0f, 0.0f, 0.0f));
        }
        J();
    }

    @Override
    public final void H() {
        super.H();
        N2 = null;
    }

    @Override
    public final int b1() {
        return 6;
    }

    @Override
    public final void c1(View view) {
        ((i76) view).setSlug(this.M2);
    }

    @Override
    public final View d1(Context context, int i) {
        if (i == 6) {
            i76 i76Var = new i76(context, this.J0);
            i76Var.setPadding(0, 0, 0, hm.L(8.0f));
            return i76Var;
        }
        return null;
    }

    @Override
    public final void f1(boolean z) {
        super.f1(z);
        this.K2.setLineSpacing(hm.L(2.0f), 1.0f);
        ((ViewGroup.MarginLayoutParams) this.K2.getLayoutParams()).bottomMargin = hm.L(14.0f);
        ((ViewGroup.MarginLayoutParams) this.K2.getLayoutParams()).topMargin = hm.L(12.0f);
        this.K2.setText(hm.G2(hm.N2(nd6.M0(2131749436, "GiftPremiumAboutThisLink"), brb.Xc, 0, new ho8(this, (byte) 0), null), hm.S2(nd6.M0(2131749435, "GiftPremiumAboutThisLinkEnd")), "%1$s"));
    }

    @Override
    public final void g1() {
        int i = this.a2;
        this.b2 = i;
        this.c2 = i + 1;
        int i2 = i + 2;
        this.a2 = i2;
        this.d2 = i2;
        this.e2 = i2;
        int size = this.S1.size() + i2;
        this.f2 = size;
        this.a2 = size + 1;
        this.g2 = size;
    }
}
