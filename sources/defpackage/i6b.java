package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class i6b extends mz0 implements nt7 {
    public final FrameLayout O1;
    public ahc P1;
    public boolean Q1;

    public i6b(Context context, hvb hvbVar) {
        super(context, null, false, false, hvbVar);
        td9 td9Var = this.j1;
        int i = this.s0;
        td9Var.setPadding(i, 0, i, 0);
        this.j1.setOnItemClickListener(new la9(this, (byte) 14));
        yd3 yd3Var = new yd3();
        yd3Var.m = false;
        yd3Var.C = false;
        yd3Var.o(j63.h);
        yd3Var.n(350L);
        this.j1.setItemAnimator(yd3Var);
        int i2 = lvb.d6;
        p0(i2);
        H(i2);
        this.k1.setTitle(ag6.M0(2131744749, null));
        FrameLayout frameLayout = new FrameLayout(context);
        this.O1 = frameLayout;
        ya6 ya6Var = new ya6(context, hvbVar);
        frameLayout.setPadding(0, pl.M(11.0f), 0, pl.M(11.0f));
        ya6Var.setTextSize(1, 12.0f);
        jwb.X(ya6Var, lvb.B6, hvbVar);
        jwb.G(ya6Var, lvb.Xc, hvbVar);
        ya6Var.setText(pl.P2(ag6.M0(2131744565, null), -1, 0, new yma(this, (byte) 24), null));
        ya6Var.setGravity(17);
        ya6Var.setMaxWidth(ok5.a(ya6Var.getText(), ya6Var.getPaint()));
        frameLayout.addView(ya6Var, j0f.e(-2, -1, 17));
        jwb.h(lvb.h5, hvbVar, frameLayout);
        this.b.addView(new vm4(getContext()), j0f.c(-1.0f, -1));
        ahc ahcVar = this.P1;
        if (ahcVar != null) {
            ahcVar.O(false);
        }
    }

    @Override
    public final sd9 B0(td9 td9Var) {
        ahc ahcVar = new ahc(this.j1, getContext(), this.a, 0, true, new zo8(this, (byte) 29), this.H0);
        this.P1 = ahcVar;
        ahcVar.r = false;
        return ahcVar;
    }

    @Override
    public final void E() {
        super.E();
        rt7.f(this.a).n(this, rt7.y3);
        rt7.f(this.a).n(this, rt7.B3);
    }

    @Override
    public final CharSequence E0() {
        return ag6.M0(2131744749, null);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ahc ahcVar;
        if ((i == rt7.y3 || i == rt7.B3) && (ahcVar = this.P1) != null) {
            ahcVar.O(true);
        }
    }

    @Override
    public final void show() {
        ns1 ns1Var;
        long j = o4b.v(this.a, false).m().amount;
        e Q = LaunchActivity.Q();
        if (Q instanceof bw1) {
            bw1 bw1Var = (bw1) Q;
            if (bw1Var.X7() && (ns1Var = bw1Var.a0) != null) {
                ns1Var.V();
            }
        }
        super.show();
        rt7.f(this.a).b(this, rt7.y3);
        rt7.f(this.a).b(this, rt7.B3);
    }
}
