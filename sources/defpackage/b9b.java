package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class b9b extends d01 implements ax7 {
    public final FrameLayout R1;
    public f8f S1;
    public boolean T1;

    public b9b(Context context, ule uleVar) {
        super(context, (e) null, false, false, uleVar);
        ch9 ch9Var = this.m1;
        int i = this.v0;
        ch9Var.setPadding(i, 0, i, 0);
        this.m1.setOnItemClickListener(new c99(this, (byte) 16));
        re3 re3Var = new re3();
        re3Var.m = false;
        re3Var.C = false;
        re3Var.o(i63.h);
        re3Var.n(350L);
        this.m1.setItemAnimator(re3Var);
        int i2 = yle.X5;
        q0(i2);
        F(i2);
        this.n1.setTitle(fj6.M0(2131744571, null));
        FrameLayout frameLayout = new FrameLayout(context);
        this.R1 = frameLayout;
        od6 od6Var = new od6(context, uleVar);
        frameLayout.setPadding(0, nm.M(11.0f), 0, nm.M(11.0f));
        od6Var.setTextSize(1, 12.0f);
        ane.X(od6Var, yle.v6, uleVar);
        ane.G(od6Var, yle.Rc, uleVar);
        od6Var.setText(nm.S2(fj6.M0(2131744387, null), -1, 0, new qwa(this, (byte) 15), null));
        od6Var.setGravity(17);
        od6Var.setMaxWidth(an5.a(od6Var.getText(), od6Var.getPaint()));
        frameLayout.addView(od6Var, euh.e(-2, -1, 17));
        ane.h(yle.b5, uleVar, frameLayout);
        this.b.addView(new mo4(getContext()), euh.c(-1.0f, -1));
        f8f f8fVar = this.S1;
        if (f8fVar != null) {
            f8fVar.O(false);
        }
    }

    @Override
    public final void C() {
        super.C();
        ex7.f(this.a).n(this, ex7.B3);
        ex7.f(this.a).n(this, ex7.E3);
    }

    @Override
    public final bh9 C0(ch9 ch9Var) {
        f8f f8fVar = new f8f(this.m1, getContext(), this.a, 0, true, new ps8(this, (byte) 29), this.K0);
        this.S1 = f8fVar;
        f8fVar.r = false;
        return f8fVar;
    }

    @Override
    public final CharSequence F0() {
        return fj6.M0(2131744571, null);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        f8f f8fVar;
        if ((i == ex7.B3 || i == ex7.E3) && (f8fVar = this.S1) != null) {
            f8fVar.O(true);
        }
    }

    @Override
    public final void show() {
        ts1 ts1Var;
        long j = h7b.v(this.a, false).m().amount;
        e R = LaunchActivity.R();
        if (R instanceof yv1) {
            yv1 yv1Var = (yv1) R;
            if (yv1Var.g8() && (ts1Var = yv1Var.e0) != null) {
                ts1Var.X();
            }
        }
        super.show();
        ex7.f(this.a).b(this, ex7.B3);
        ex7.f(this.a).b(this, ex7.E3);
    }
}
