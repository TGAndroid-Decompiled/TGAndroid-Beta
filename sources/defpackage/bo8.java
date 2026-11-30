package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class bo8 extends on8 {
    public static bo8 N2;
    public final n8 L2;
    public final String M2;

    public bo8(e eVar, int i, TLRPC.User user, mx4 mx4Var, String str, boolean z, kqb kqbVar) {
        super(eVar, i, user, mx4Var, null, kqbVar);
        this.M2 = str;
        w21.a((FrameLayout) this.b, new oy((byte) 11));
        if (!z) {
            l99 l99Var = this.n1;
            int i2 = this.u0;
            l99Var.setPadding(i2, 0, i2, gl.M(68.0f));
            n8 n8Var = new n8(getContext(), this.J0);
            this.L2 = n8Var;
            n8Var.setOnClickListener(new ls7(this, (byte) 26));
            n8 n8Var2 = this.L2;
            n8Var2.e = true;
            d51 d51Var = n8Var2.a;
            d51Var.setEnabled(true);
            d51Var.i(sc6.M0(2131749456, null), false, true);
            nrb.h(pqb.h5, n8Var2.c, n8Var2.b);
            this.b.addView(this.L2, que.d(-1, 68.0f, 80, 0.0f, 0.0f, 0.0f, 0.0f));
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
        ((n66) view).setSlug(this.M2);
    }

    @Override
    public final View d1(Context context, int i) {
        if (i == 6) {
            n66 n66Var = new n66(context, this.J0);
            n66Var.setPadding(0, 0, 0, gl.M(8.0f));
            return n66Var;
        }
        return null;
    }

    @Override
    public final void f1(boolean z) {
        super.f1(z);
        this.K2.setLineSpacing(gl.M(2.0f), 1.0f);
        ((ViewGroup.MarginLayoutParams) this.K2.getLayoutParams()).bottomMargin = gl.M(14.0f);
        ((ViewGroup.MarginLayoutParams) this.K2.getLayoutParams()).topMargin = gl.M(12.0f);
        this.K2.setText(gl.H2(gl.O2(sc6.M0(2131749460, "GiftPremiumAboutThisLink"), pqb.Xc, 0, new zn8(this, (byte) 0), null), gl.T2(sc6.M0(2131749459, "GiftPremiumAboutThisLinkEnd")), "%1$s"));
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
