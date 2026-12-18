package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class vgb extends k01 implements r18 {
    public final FrameLayout R1;
    public ksc S1;
    public boolean T1;

    public vgb(Context context, f6c f6cVar) {
        super(context, null, false, false, f6cVar);
        bn9 bn9Var = this.m1;
        int i = this.v0;
        bn9Var.setPadding(i, 0, i, 0);
        this.m1.setOnItemClickListener(new fj9(this, (byte) 15));
        pg3 pg3Var = new pg3();
        pg3Var.m = false;
        pg3Var.C = false;
        pg3Var.o(i83.h);
        pg3Var.n(350L);
        this.m1.setItemAnimator(pg3Var);
        int i2 = j6c.X5;
        o0(i2);
        G(i2);
        this.n1.setTitle(on6.M0(2131744675, null));
        FrameLayout frameLayout = new FrameLayout(context);
        this.R1 = frameLayout;
        mi6 mi6Var = new mi6(context, f6cVar);
        frameLayout.setPadding(0, cm.M(11.0f), 0, cm.M(11.0f));
        mi6Var.setTextSize(1, 12.0f);
        m7c.X(mi6Var, j6c.v6, f6cVar);
        m7c.G(mi6Var, j6c.Rc, f6cVar);
        mi6Var.setText(cm.Q2(on6.M0(2131744491, null), -1, 0, new ibb(this, (byte) 7), null));
        mi6Var.setGravity(17);
        mi6Var.setMaxWidth(pr5.a(mi6Var.getText(), mi6Var.getPaint()));
        frameLayout.addView(mi6Var, zdf.e(-2, -1, 17));
        m7c.h(j6c.b5, f6cVar, frameLayout);
        this.b.addView(new jr4(getContext()), zdf.c(-1.0f, -1));
        ksc kscVar = this.S1;
        if (kscVar != null) {
            kscVar.O(false);
        }
    }

    @Override
    public final an9 B0(bn9 bn9Var) {
        ksc kscVar = new ksc(this.m1, getContext(), this.a, 0, true, new zx8(this, (byte) 29), this.K0);
        this.S1 = kscVar;
        kscVar.r = false;
        return kscVar;
    }

    @Override
    public final void C() {
        super.C();
        v18.f(this.a).n(this, v18.y3);
        v18.f(this.a).n(this, v18.B3);
    }

    @Override
    public final CharSequence E0() {
        return on6.M0(2131744675, null);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ksc kscVar;
        if ((i == v18.y3 || i == v18.B3) && (kscVar = this.S1) != null) {
            kscVar.O(true);
        }
    }

    @Override
    public final void show() {
        ot1 ot1Var;
        long j = afb.v(this.a, false).m().amount;
        e Q = LaunchActivity.Q();
        if (Q instanceof zw1) {
            zw1 zw1Var = (zw1) Q;
            if (zw1Var.b8() && (ot1Var = zw1Var.d0) != null) {
                ot1Var.V();
            }
        }
        super.show();
        v18.f(this.a).b(this, v18.y3);
        v18.f(this.a).b(this, v18.B3);
    }
}
