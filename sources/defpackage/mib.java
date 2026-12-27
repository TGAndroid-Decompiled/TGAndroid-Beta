package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class mib extends e11 implements a38 {
    public final FrameLayout R1;
    public wde S1;
    public boolean T1;

    public mib(Context context, krd krdVar) {
        super(context, (e) null, false, false, krdVar);
        oo9 oo9Var = this.m1;
        int i = this.v0;
        oo9Var.setPadding(i, 0, i, 0);
        this.m1.setOnItemClickListener(new ig9(this, (byte) 16));
        lh3 lh3Var = new lh3();
        lh3Var.m = false;
        lh3Var.C = false;
        lh3Var.o(d93.h);
        lh3Var.n(350L);
        this.m1.setItemAnimator(lh3Var);
        int i2 = ord.X5;
        q0(i2);
        G(i2);
        this.n1.setTitle(qo6.M0(2131744604, null));
        FrameLayout frameLayout = new FrameLayout(context);
        this.R1 = frameLayout;
        pj6 pj6Var = new pj6(context, krdVar);
        frameLayout.setPadding(0, an.M(11.0f), 0, an.M(11.0f));
        pj6Var.setTextSize(1, 12.0f);
        qsd.X(pj6Var, ord.v6, krdVar);
        qsd.G(pj6Var, ord.Rc, krdVar);
        pj6Var.setText(an.S2(qo6.M0(2131744420, null), -1, 0, new tcb(this, (byte) 10), null));
        pj6Var.setGravity(17);
        pj6Var.setMaxWidth(ns5.a(pj6Var.getText(), pj6Var.getPaint()));
        frameLayout.addView(pj6Var, tzg.e(-2, -1, 17));
        qsd.h(ord.b5, krdVar, frameLayout);
        this.b.addView(new hs4(getContext()), tzg.c(-1.0f, -1));
        wde wdeVar = this.S1;
        if (wdeVar != null) {
            wdeVar.O(false);
        }
    }

    @Override
    public final void C() {
        super.C();
        e38.f(this.a).n(this, e38.B3);
        e38.f(this.a).n(this, e38.E3);
    }

    @Override
    public final no9 C0(oo9 oo9Var) {
        wde wdeVar = new wde(this.m1, getContext(), this.a, 0, true, new hz8(this, (byte) 29), this.K0);
        this.S1 = wdeVar;
        wdeVar.r = false;
        return wdeVar;
    }

    @Override
    public final CharSequence F0() {
        return qo6.M0(2131744604, null);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        wde wdeVar;
        if ((i == e38.B3 || i == e38.E3) && (wdeVar = this.S1) != null) {
            wdeVar.O(true);
        }
    }

    @Override
    public final void show() {
        eu1 eu1Var;
        long j = sgb.v(this.a, false).m().amount;
        e R = LaunchActivity.R();
        if (R instanceof rx1) {
            rx1 rx1Var = (rx1) R;
            if (rx1Var.g8() && (eu1Var = rx1Var.e0) != null) {
                eu1Var.W();
            }
        }
        super.show();
        e38.f(this.a).b(this, e38.B3);
        e38.f(this.a).b(this, e38.E3);
    }
}
