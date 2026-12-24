package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class tib extends k11 implements f38 {
    public final FrameLayout R1;
    public suc S1;
    public boolean T1;

    public tib(Context context, h8c h8cVar) {
        super(context, (e) null, false, false, h8cVar);
        uo9 uo9Var = this.m1;
        int i = this.v0;
        uo9Var.setPadding(i, 0, i, 0);
        this.m1.setOnItemClickListener(new ng9(this, (byte) 16));
        th3 th3Var = new th3();
        th3Var.m = false;
        th3Var.C = false;
        th3Var.o(m93.h);
        th3Var.n(350L);
        this.m1.setItemAnimator(th3Var);
        int i2 = l8c.X5;
        p0(i2);
        H(i2);
        this.n1.setTitle(xo6.M0(2131744601, null));
        FrameLayout frameLayout = new FrameLayout(context);
        this.R1 = frameLayout;
        vj6 vj6Var = new vj6(context, h8cVar);
        frameLayout.setPadding(0, cn.M(11.0f), 0, cn.M(11.0f));
        vj6Var.setTextSize(1, 12.0f);
        n9c.X(vj6Var, l8c.v6, h8cVar);
        n9c.G(vj6Var, l8c.Rc, h8cVar);
        vj6Var.setText(cn.R2(xo6.M0(2131744417, null), -1, 0, new adb(this, (byte) 10), null));
        vj6Var.setGravity(17);
        vj6Var.setMaxWidth(ws5.a(vj6Var.getText(), vj6Var.getPaint()));
        frameLayout.addView(vj6Var, mgf.e(-2, -1, 17));
        n9c.h(l8c.b5, h8cVar, frameLayout);
        this.b.addView(new ps4(getContext()), mgf.c(-1.0f, -1));
        suc sucVar = this.S1;
        if (sucVar != null) {
            sucVar.O(false);
        }
    }

    @Override
    public final to9 C0(uo9 uo9Var) {
        suc sucVar = new suc(this.m1, getContext(), this.a, 0, true, new mz8(this, (byte) 29), this.K0);
        this.S1 = sucVar;
        sucVar.r = false;
        return sucVar;
    }

    @Override
    public final void D() {
        super.D();
        j38.f(this.a).n(this, j38.B3);
        j38.f(this.a).n(this, j38.E3);
    }

    @Override
    public final CharSequence F0() {
        return xo6.M0(2131744601, null);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        suc sucVar;
        if ((i == j38.B3 || i == j38.E3) && (sucVar = this.S1) != null) {
            sucVar.O(true);
        }
    }

    @Override
    public final void show() {
        lu1 lu1Var;
        long j = ygb.v(this.a, false).m().amount;
        e R = LaunchActivity.R();
        if (R instanceof yx1) {
            yx1 yx1Var = (yx1) R;
            if (yx1Var.c8() && (lu1Var = yx1Var.e0) != null) {
                lu1Var.W();
            }
        }
        super.show();
        j38.f(this.a).b(this, j38.B3);
        j38.f(this.a).b(this, j38.E3);
    }
}
