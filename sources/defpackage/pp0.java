package defpackage;

import android.app.Activity;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
public final class pp0 extends FrameLayout {
    public final sp0 a;

    public pp0(sp0 sp0Var, Activity activity) {
        super(activity);
        this.a = sp0Var;
        setWillNotDraw(false);
        qp0 qp0Var = new qp0(sp0Var, getContext());
        qp0 qp0Var2 = new qp0(sp0Var, getContext());
        qp0 qp0Var3 = new qp0(sp0Var, getContext());
        qp0Var.b(2131231088, wi6.M0(2131753651, null));
        qp0Var2.b(2131231121, wi6.M0(2131749242, null));
        qp0Var3.b(2131231131, wi6.M0(2131750786, null));
        qp0Var.setOnClickListener(new View.OnClickListener(this) {
            public final pp0 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                k0c k0cVar;
                byte b = r2;
                pp0 pp0Var = this.b;
                switch (b) {
                    case 0:
                        sp0 sp0Var2 = pp0Var.a;
                        long j = sp0Var2.S;
                        fi1 fi1Var = sp0Var2.V;
                        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = sp0Var2.U;
                        int i = qb6.N2;
                        if (fi1Var != null && tL_premium_boostsStatus != null && sp0Var2.getParentActivity() != null) {
                            qb6 qb6Var = new qb6(19, sp0Var2.getCurrentAccount(), sp0Var2.getResourceProvider(), sp0Var2.getParentActivity(), sp0Var2);
                            qb6Var.n1(fi1Var);
                            qb6Var.m1(tL_premium_boostsStatus, true);
                            qb6Var.o1(j);
                            qb6Var.X1 = null;
                            sp0Var2.showDialog(qb6Var);
                            return;
                        }
                        return;
                    case 1:
                        sp0 sp0Var3 = pp0Var.a;
                        sp0Var3.z0(true);
                        long j2 = sp0Var3.S;
                        k0cVar = ((e) sp0Var3).resourceProvider;
                        ko0.z0(sp0Var3, k0cVar, j2, null);
                        ko0.k1.G0 = new o1(pp0Var, (byte) 5);
                        return;
                    default:
                        sp0 sp0Var4 = pp0Var.a;
                        qb6 qb6Var2 = new qb6(31, sp0Var4.T, sp0Var4.getResourceProvider(), pp0Var.getContext(), sp0Var4);
                        qb6Var2.m1(sp0Var4.U, true);
                        qb6Var2.o1(sp0Var4.S);
                        sp0Var4.showDialog(qb6Var2);
                        return;
                }
            }
        });
        qp0Var2.setOnClickListener(new View.OnClickListener(this) {
            public final pp0 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                k0c k0cVar;
                byte b = r2;
                pp0 pp0Var = this.b;
                switch (b) {
                    case 0:
                        sp0 sp0Var2 = pp0Var.a;
                        long j = sp0Var2.S;
                        fi1 fi1Var = sp0Var2.V;
                        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = sp0Var2.U;
                        int i = qb6.N2;
                        if (fi1Var != null && tL_premium_boostsStatus != null && sp0Var2.getParentActivity() != null) {
                            qb6 qb6Var = new qb6(19, sp0Var2.getCurrentAccount(), sp0Var2.getResourceProvider(), sp0Var2.getParentActivity(), sp0Var2);
                            qb6Var.n1(fi1Var);
                            qb6Var.m1(tL_premium_boostsStatus, true);
                            qb6Var.o1(j);
                            qb6Var.X1 = null;
                            sp0Var2.showDialog(qb6Var);
                            return;
                        }
                        return;
                    case 1:
                        sp0 sp0Var3 = pp0Var.a;
                        sp0Var3.z0(true);
                        long j2 = sp0Var3.S;
                        k0cVar = ((e) sp0Var3).resourceProvider;
                        ko0.z0(sp0Var3, k0cVar, j2, null);
                        ko0.k1.G0 = new o1(pp0Var, (byte) 5);
                        return;
                    default:
                        sp0 sp0Var4 = pp0Var.a;
                        qb6 qb6Var2 = new qb6(31, sp0Var4.T, sp0Var4.getResourceProvider(), pp0Var.getContext(), sp0Var4);
                        qb6Var2.m1(sp0Var4.U, true);
                        qb6Var2.o1(sp0Var4.S);
                        sp0Var4.showDialog(qb6Var2);
                        return;
                }
            }
        });
        qp0Var3.setOnClickListener(new View.OnClickListener(this) {
            public final pp0 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                k0c k0cVar;
                byte b = r2;
                pp0 pp0Var = this.b;
                switch (b) {
                    case 0:
                        sp0 sp0Var2 = pp0Var.a;
                        long j = sp0Var2.S;
                        fi1 fi1Var = sp0Var2.V;
                        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = sp0Var2.U;
                        int i = qb6.N2;
                        if (fi1Var != null && tL_premium_boostsStatus != null && sp0Var2.getParentActivity() != null) {
                            qb6 qb6Var = new qb6(19, sp0Var2.getCurrentAccount(), sp0Var2.getResourceProvider(), sp0Var2.getParentActivity(), sp0Var2);
                            qb6Var.n1(fi1Var);
                            qb6Var.m1(tL_premium_boostsStatus, true);
                            qb6Var.o1(j);
                            qb6Var.X1 = null;
                            sp0Var2.showDialog(qb6Var);
                            return;
                        }
                        return;
                    case 1:
                        sp0 sp0Var3 = pp0Var.a;
                        sp0Var3.z0(true);
                        long j2 = sp0Var3.S;
                        k0cVar = ((e) sp0Var3).resourceProvider;
                        ko0.z0(sp0Var3, k0cVar, j2, null);
                        ko0.k1.G0 = new o1(pp0Var, (byte) 5);
                        return;
                    default:
                        sp0 sp0Var4 = pp0Var.a;
                        qb6 qb6Var2 = new qb6(31, sp0Var4.T, sp0Var4.getResourceProvider(), pp0Var.getContext(), sp0Var4);
                        qb6Var2.m1(sp0Var4.U, true);
                        qb6Var2.o1(sp0Var4.S);
                        sp0Var4.showDialog(qb6Var2);
                        return;
                }
            }
        });
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(0);
        linearLayout.addView(qp0Var, o6f.k(6.0f, 0.0f, 6.0f, 0.0f, -2, -2));
        if (pk7.u1(sp0Var.T).n4.d2.f && bf2.N(sp0Var.j0)) {
            linearLayout.addView(qp0Var2, o6f.k(6.0f, 0.0f, 6.0f, 0.0f, -2, -2));
        }
        linearLayout.addView(qp0Var3, o6f.k(6.0f, 0.0f, 6.0f, 0.0f, -2, -2));
        addView(linearLayout, o6f.d(-2, -2.0f, 1, 0.0f, 19.0f, 0.0f, 0.0f));
    }
}
