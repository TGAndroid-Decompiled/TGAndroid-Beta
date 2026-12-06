package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class r6b extends rz0 implements ut7 {
    public final FrameLayout O1;
    public hhc P1;
    public boolean Q1;

    public r6b(Context context, nvb nvbVar) {
        super(context, null, false, false, nvbVar);
        ce9 ce9Var = this.j1;
        int i = this.s0;
        ce9Var.setPadding(i, 0, i, 0);
        this.j1.setOnItemClickListener(new ua9(this, (byte) 14));
        ee3 ee3Var = new ee3();
        ee3Var.m = false;
        ee3Var.C = false;
        ee3Var.o(n63.h);
        ee3Var.n(350L);
        this.j1.setItemAnimator(ee3Var);
        int i2 = svb.d6;
        p0(i2);
        H(i2);
        this.k1.setTitle(fg6.M0(2131744750, null));
        FrameLayout frameLayout = new FrameLayout(context);
        this.O1 = frameLayout;
        db6 db6Var = new db6(context, nvbVar);
        frameLayout.setPadding(0, ul.M(11.0f), 0, ul.M(11.0f));
        db6Var.setTextSize(1, 12.0f);
        qwb.X(db6Var, svb.B6, nvbVar);
        qwb.G(db6Var, svb.Xc, nvbVar);
        db6Var.setText(ul.P2(fg6.M0(2131744566, null), -1, 0, new kna(this, (byte) 24), null));
        db6Var.setGravity(17);
        db6Var.setMaxWidth(uk5.a(db6Var.getText(), db6Var.getPaint()));
        frameLayout.addView(db6Var, n0f.e(-2, -1, 17));
        qwb.h(svb.h5, nvbVar, frameLayout);
        this.b.addView(new xm4(getContext()), n0f.c(-1.0f, -1));
        hhc hhcVar = this.P1;
        if (hhcVar != null) {
            hhcVar.O(false);
        }
    }

    @Override
    public final be9 B0(ce9 ce9Var) {
        hhc hhcVar = new hhc(this.j1, getContext(), this.a, 0, true, new hp8(this, (byte) 29), this.H0);
        this.P1 = hhcVar;
        hhcVar.r = false;
        return hhcVar;
    }

    @Override
    public final void E() {
        super.E();
        yt7.f(this.a).n(this, yt7.y3);
        yt7.f(this.a).n(this, yt7.B3);
    }

    @Override
    public final CharSequence E0() {
        return fg6.M0(2131744750, null);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        hhc hhcVar;
        if ((i == yt7.y3 || i == yt7.B3) && (hhcVar = this.P1) != null) {
            hhcVar.O(true);
        }
    }

    @Override
    public final void show() {
        ts1 ts1Var;
        long j = x4b.v(this.a, false).m().amount;
        e Q = LaunchActivity.Q();
        if (Q instanceof gw1) {
            gw1 gw1Var = (gw1) Q;
            if (gw1Var.X7() && (ts1Var = gw1Var.a0) != null) {
                ts1Var.V();
            }
        }
        super.show();
        yt7.f(this.a).b(this, yt7.y3);
        yt7.f(this.a).b(this, yt7.B3);
    }
}
