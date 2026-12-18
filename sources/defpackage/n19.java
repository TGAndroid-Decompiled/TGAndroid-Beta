package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class n19 extends z09 {
    public static n19 M2;
    public final p8 K2;
    public final String L2;

    public n19(e eVar, int i, TLRPC.User user, m65 m65Var, String str, boolean z, f6c f6cVar) {
        super(eVar, i, user, m65Var, null, f6cVar);
        this.L2 = str;
        w41.a((FrameLayout) this.b, new f00((byte) 12));
        if (!z) {
            bn9 bn9Var = this.m1;
            int i2 = this.v0;
            bn9Var.setPadding(i2, 0, i2, cm.M(68.0f));
            p8 p8Var = new p8(getContext(), this.K0);
            this.K2 = p8Var;
            p8Var.setOnClickListener(new b19(this, (byte) 1));
            p8 p8Var2 = this.K2;
            p8Var2.e = true;
            f71 f71Var = p8Var2.a;
            f71Var.setEnabled(true);
            f71Var.i(on6.M0(2131749407, null), false, true);
            m7c.h(j6c.b5, p8Var2.c, p8Var2.b);
            this.b.addView(this.K2, zdf.d(-1, 68.0f, 80, 0.0f, 0.0f, 0.0f, 0.0f));
        }
        D();
    }

    @Override
    public final void C() {
        super.C();
        M2 = null;
    }

    @Override
    public final int V0() {
        return 6;
    }

    @Override
    public final void W0(View view) {
        ((ih6) view).setSlug(this.L2);
    }

    @Override
    public final View X0(Context context, int i) {
        if (i == 6) {
            ih6 ih6Var = new ih6(context, this.K0);
            ih6Var.setPadding(0, 0, 0, cm.M(8.0f));
            return ih6Var;
        }
        return null;
    }

    @Override
    public final void Z0(boolean z) {
        super.Z0(z);
        this.J2.setLineSpacing(cm.M(2.0f), 1.0f);
        ((ViewGroup.MarginLayoutParams) this.J2.getLayoutParams()).bottomMargin = cm.M(14.0f);
        ((ViewGroup.MarginLayoutParams) this.J2.getLayoutParams()).topMargin = cm.M(12.0f);
        this.J2.setText(cm.J2(cm.Q2(on6.M0(2131749411, "GiftPremiumAboutThisLink"), j6c.Rc, 0, new l19(this, (byte) 0), null), cm.V2(on6.M0(2131749410, "GiftPremiumAboutThisLinkEnd")), "%1$s"));
    }

    @Override
    public final void a1() {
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
