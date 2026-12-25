package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class uhb extends j11 implements r28 {
    public final FrameLayout R1;
    public jtc S1;
    public boolean T1;

    public uhb(Context context, z6c z6cVar) {
        super(context, (e) null, false, false, z6cVar);
        un9 un9Var = this.m1;
        int i = this.v0;
        un9Var.setPadding(i, 0, i, 0);
        this.m1.setOnItemClickListener(new nf9(this, (byte) 16));
        rh3 rh3Var = new rh3();
        rh3Var.m = false;
        rh3Var.C = false;
        rh3Var.o(k93.h);
        rh3Var.n(350L);
        this.m1.setItemAnimator(rh3Var);
        int i2 = d7c.X5;
        p0(i2);
        H(i2);
        this.n1.setTitle(uo6.M0(2131744604, null));
        FrameLayout frameLayout = new FrameLayout(context);
        this.R1 = frameLayout;
        tj6 tj6Var = new tj6(context, z6cVar);
        frameLayout.setPadding(0, cn.M(11.0f), 0, cn.M(11.0f));
        tj6Var.setTextSize(1, 12.0f);
        f8c.X(tj6Var, d7c.v6, z6cVar);
        f8c.G(tj6Var, d7c.Rc, z6cVar);
        tj6Var.setText(cn.R2(uo6.M0(2131744420, null), -1, 0, new gab(this, (byte) 12), null));
        tj6Var.setGravity(17);
        tj6Var.setMaxWidth(ss5.a(tj6Var.getText(), tj6Var.getPaint()));
        frameLayout.addView(tj6Var, eff.e(-2, -1, 17));
        f8c.h(d7c.b5, z6cVar, frameLayout);
        this.b.addView(new ns4(getContext()), eff.c(-1.0f, -1));
        jtc jtcVar = this.S1;
        if (jtcVar != null) {
            jtcVar.O(false);
        }
    }

    @Override
    public final tn9 C0(un9 un9Var) {
        jtc jtcVar = new jtc(this.m1, getContext(), this.a, 0, true, new my8(this, (byte) 29), this.K0);
        this.S1 = jtcVar;
        jtcVar.r = false;
        return jtcVar;
    }

    @Override
    public final void D() {
        super.D();
        v28.f(this.a).n(this, v28.B3);
        v28.f(this.a).n(this, v28.E3);
    }

    @Override
    public final CharSequence F0() {
        return uo6.M0(2131744604, null);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        jtc jtcVar;
        if ((i == v28.B3 || i == v28.E3) && (jtcVar = this.S1) != null) {
            jtcVar.O(true);
        }
    }

    @Override
    public final void show() {
        ju1 ju1Var;
        long j = zfb.v(this.a, false).m().amount;
        e R = LaunchActivity.R();
        if (R instanceof wx1) {
            wx1 wx1Var = (wx1) R;
            if (wx1Var.d8() && (ju1Var = wx1Var.e0) != null) {
                ju1Var.W();
            }
        }
        super.show();
        v28.f(this.a).b(this, v28.B3);
        v28.f(this.a).b(this, v28.E3);
    }
}
