package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class d2b extends sz0 implements ss7 {
    public final FrameLayout R1;
    public kgf S1;
    public boolean T1;

    public d2b(Context context, wue wueVar) {
        super(context, (e) null, false, false, wueVar);
        rb9 rb9Var = this.m1;
        int i = this.v0;
        rb9Var.setPadding(i, 0, i, 0);
        this.m1.setOnItemClickListener(new t39(this, (byte) 16));
        ad3 ad3Var = new ad3();
        ad3Var.m = false;
        ad3Var.C = false;
        ad3Var.o(t43.h);
        ad3Var.n(350L);
        this.m1.setItemAnimator(ad3Var);
        int i2 = ave.X5;
        p0(i2);
        F(i2);
        this.n1.setTitle(rf6.M0(2131744569, null));
        FrameLayout frameLayout = new FrameLayout(context);
        this.R1 = frameLayout;
        aa6 aa6Var = new aa6(context, wueVar);
        frameLayout.setPadding(0, pm.M(11.0f), 0, pm.M(11.0f));
        aa6Var.setTextSize(1, 12.0f);
        bwe.X(aa6Var, ave.v6, wueVar);
        bwe.G(aa6Var, ave.Rc, wueVar);
        aa6Var.setText(pm.S2(rf6.M0(2131744385, null), -1, 0, new jva(this, (byte) 12), null));
        aa6Var.setGravity(17);
        aa6Var.setMaxWidth(wj5.a(aa6Var.getText(), aa6Var.getPaint()));
        frameLayout.addView(aa6Var, g2i.e(-2, -1, 17));
        bwe.h(ave.b5, wueVar, frameLayout);
        this.b.addView(new zl4(getContext()), g2i.c(-1.0f, -1));
        kgf kgfVar = this.S1;
        if (kgfVar != null) {
            kgfVar.O(false);
        }
    }

    @Override
    public final qb9 B0(rb9 rb9Var) {
        kgf kgfVar = new kgf(this.m1, getContext(), this.a, 0, true, new un8(this, (byte) 29), this.K0);
        this.S1 = kgfVar;
        kgfVar.r = false;
        return kgfVar;
    }

    @Override
    public final void C() {
        super.C();
        ws7.f(this.a).n(this, ws7.B3);
        ws7.f(this.a).n(this, ws7.E3);
    }

    @Override
    public final CharSequence E0() {
        return rf6.M0(2131744569, null);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        kgf kgfVar;
        if ((i == ws7.B3 || i == ws7.E3) && (kgfVar = this.S1) != null) {
            kgfVar.O(true);
        }
    }

    @Override
    public final void show() {
        xr1 xr1Var;
        long j = l0b.v(this.a, false).m().amount;
        e R = LaunchActivity.R();
        if (R instanceof wu1) {
            wu1 wu1Var = (wu1) R;
            if (wu1Var.g8() && (xr1Var = wu1Var.e0) != null) {
                xr1Var.W();
            }
        }
        super.show();
        ws7.f(this.a).b(this, ws7.B3);
        ws7.f(this.a).b(this, ws7.E3);
    }
}
