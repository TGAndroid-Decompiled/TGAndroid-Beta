package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class a29 extends n19 {
    public static a29 M2;
    public final p8 K2;
    public final String L2;

    public a29(e eVar, int i, TLRPC.User user, s75 s75Var, String str, boolean z, z6c z6cVar) {
        super(eVar, i, user, s75Var, null, z6cVar);
        this.L2 = str;
        u51.a((FrameLayout) this.b, new f10((byte) 11));
        if (!z) {
            un9 un9Var = this.m1;
            int i2 = this.v0;
            un9Var.setPadding(i2, 0, i2, cn.M(68.0f));
            p8 p8Var = new p8(getContext(), this.K0);
            this.K2 = p8Var;
            p8Var.setOnClickListener(new uy8(this, (byte) 3));
            p8 p8Var2 = this.K2;
            p8Var2.e = true;
            d81 d81Var = p8Var2.a;
            d81Var.setEnabled(true);
            d81Var.i(uo6.M0(2131749364, null), false, true);
            f8c.h(d7c.b5, p8Var2.c, p8Var2.b);
            this.b.addView(this.K2, eff.d(-1, 68.0f, 80, 0.0f, 0.0f, 0.0f, 0.0f));
        }
        E();
    }

    @Override
    public final void D() {
        super.D();
        M2 = null;
    }

    @Override
    public final int W0() {
        return 6;
    }

    @Override
    public final void X0(View view) {
        ((pi6) view).setSlug(this.L2);
    }

    @Override
    public final View Y0(Context context, int i) {
        if (i == 6) {
            pi6 pi6Var = new pi6(context, this.K0);
            pi6Var.setPadding(0, 0, 0, cn.M(8.0f));
            return pi6Var;
        }
        return null;
    }

    @Override
    public final void a1(boolean z) {
        super.a1(z);
        this.J2.setLineSpacing(cn.M(2.0f), 1.0f);
        ((ViewGroup.MarginLayoutParams) this.J2.getLayoutParams()).bottomMargin = cn.M(14.0f);
        ((ViewGroup.MarginLayoutParams) this.J2.getLayoutParams()).topMargin = cn.M(12.0f);
        this.J2.setText(cn.K2(cn.R2(uo6.M0(2131749368, "GiftPremiumAboutThisLink"), d7c.Rc, 0, new y19(this, (byte) 0), null), cn.W2(uo6.M0(2131749367, "GiftPremiumAboutThisLinkEnd")), "%1$s"));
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
