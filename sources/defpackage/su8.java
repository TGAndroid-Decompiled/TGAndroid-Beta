package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class su8 extends eu8 {
    public static su8 J2;
    public final p8 H2;
    public final String I2;

    public su8(e eVar, int i, TLRPC.User user, h25 h25Var, String str, boolean z, yxb yxbVar) {
        super(eVar, i, user, h25Var, null, yxbVar);
        this.I2 = str;
        e41.a((FrameLayout) this.b, new zz((byte) 12));
        if (!z) {
            dg9 dg9Var = this.j1;
            int i2 = this.s0;
            dg9Var.setPadding(i2, 0, i2, bm.M(68.0f));
            p8 p8Var = new p8(getContext(), this.H0);
            this.H2 = p8Var;
            p8Var.setOnClickListener(new pu8(this, (byte) 0));
            p8 p8Var2 = this.H2;
            p8Var2.e = true;
            o61 o61Var = p8Var2.a;
            o61Var.setEnabled(true);
            o61Var.i(hi6.M0(2131749431, null), false, true);
            ezb.h(cyb.b5, p8Var2.c, p8Var2.b);
            this.b.addView(this.H2, h3f.d(-1, 68.0f, 80, 0.0f, 0.0f, 0.0f, 0.0f));
        }
        G();
    }

    @Override
    public final void F() {
        super.F();
        J2 = null;
    }

    @Override
    public final int V0() {
        return 6;
    }

    @Override
    public final void W0(View view) {
        ((bc6) view).setSlug(this.I2);
    }

    @Override
    public final View X0(Context context, int i) {
        if (i == 6) {
            bc6 bc6Var = new bc6(context, this.H0);
            bc6Var.setPadding(0, 0, 0, bm.M(8.0f));
            return bc6Var;
        }
        return null;
    }

    @Override
    public final void Z0(boolean z) {
        super.Z0(z);
        this.G2.setLineSpacing(bm.M(2.0f), 1.0f);
        ((ViewGroup.MarginLayoutParams) this.G2.getLayoutParams()).bottomMargin = bm.M(14.0f);
        ((ViewGroup.MarginLayoutParams) this.G2.getLayoutParams()).topMargin = bm.M(12.0f);
        this.G2.setText(bm.J2(bm.Q2(hi6.M0(2131749435, "GiftPremiumAboutThisLink"), cyb.Rc, 0, new qu8(this, (byte) 0), null), bm.V2(hi6.M0(2131749434, "GiftPremiumAboutThisLinkEnd")), "%1$s"));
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
