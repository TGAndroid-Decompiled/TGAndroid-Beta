package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class i7b extends d01 implements uv7 {
    public final FrameLayout R1;
    public o4f S1;
    public boolean T1;

    public i7b(Context context, wie wieVar) {
        super(context, (e) null, false, false, wieVar);
        kf9 kf9Var = this.m1;
        int i = this.v0;
        kf9Var.setPadding(i, 0, i, 0);
        this.m1.setOnItemClickListener(new i79(this, (byte) 16));
        qe3 qe3Var = new qe3();
        qe3Var.m = false;
        qe3Var.C = false;
        qe3Var.o(h63.h);
        qe3Var.n(350L);
        this.m1.setItemAnimator(qe3Var);
        int i2 = aje.X5;
        q0(i2);
        F(i2);
        this.n1.setTitle(ki6.M0(2131744604, null));
        FrameLayout frameLayout = new FrameLayout(context);
        this.R1 = frameLayout;
        kd6 kd6Var = new kd6(context, wieVar);
        frameLayout.setPadding(0, nm.M(11.0f), 0, nm.M(11.0f));
        kd6Var.setTextSize(1, 12.0f);
        cke.X(kd6Var, aje.v6, wieVar);
        cke.G(kd6Var, aje.Rc, wieVar);
        kd6Var.setText(nm.S2(ki6.M0(2131744420, null), -1, 0, new zya(this, (byte) 13), null));
        kd6Var.setGravity(17);
        kd6Var.setMaxWidth(ym5.a(kd6Var.getText(), kd6Var.getPaint()));
        frameLayout.addView(kd6Var, nqh.e(-2, -1, 17));
        cke.h(aje.b5, wieVar, frameLayout);
        this.b.addView(new lo4(getContext()), nqh.c(-1.0f, -1));
        o4f o4fVar = this.S1;
        if (o4fVar != null) {
            o4fVar.O(false);
        }
    }

    @Override
    public final void C() {
        super.C();
        yv7.f(this.a).n(this, yv7.B3);
        yv7.f(this.a).n(this, yv7.E3);
    }

    @Override
    public final jf9 C0(kf9 kf9Var) {
        o4f o4fVar = new o4f(this.m1, getContext(), this.a, 0, true, new xq8(this, (byte) 29), this.K0);
        this.S1 = o4fVar;
        o4fVar.r = false;
        return o4fVar;
    }

    @Override
    public final CharSequence F0() {
        return ki6.M0(2131744604, null);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        o4f o4fVar;
        if ((i == yv7.B3 || i == yv7.E3) && (o4fVar = this.S1) != null) {
            o4fVar.O(true);
        }
    }

    @Override
    public final void show() {
        rs1 rs1Var;
        long j = o5b.v(this.a, false).m().amount;
        e R = LaunchActivity.R();
        if (R instanceof yv1) {
            yv1 yv1Var = (yv1) R;
            if (yv1Var.g8() && (rs1Var = yv1Var.e0) != null) {
                rs1Var.W();
            }
        }
        super.show();
        yv7.f(this.a).b(this, yv7.B3);
        yv7.f(this.a).b(this, yv7.E3);
    }
}
