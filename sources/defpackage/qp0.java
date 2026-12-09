package defpackage;

import android.app.Activity;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
public final class qp0 extends FrameLayout {
    public final tp0 a;

    public qp0(tp0 tp0Var, Activity activity) {
        super(activity);
        this.a = tp0Var;
        setWillNotDraw(false);
        rp0 rp0Var = new rp0(tp0Var, getContext());
        rp0 rp0Var2 = new rp0(tp0Var, getContext());
        rp0 rp0Var3 = new rp0(tp0Var, getContext());
        rp0Var.b(2131231088, kh6.M0(2131753650, null));
        rp0Var2.b(2131231121, kh6.M0(2131749308, null));
        rp0Var3.b(2131231131, kh6.M0(2131750788, null));
        rp0Var.setOnClickListener(new View.OnClickListener(this) {
            public final qp0 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                iwb iwbVar;
                byte b = r2;
                qp0 qp0Var = this.b;
                switch (b) {
                    case 0:
                        tp0 tp0Var2 = qp0Var.a;
                        long j = tp0Var2.S;
                        hi1 hi1Var = tp0Var2.V;
                        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = tp0Var2.U;
                        int i = fa6.N2;
                        if (hi1Var != null && tL_premium_boostsStatus != null && tp0Var2.getParentActivity() != null) {
                            fa6 fa6Var = new fa6(19, tp0Var2.getCurrentAccount(), tp0Var2.getResourceProvider(), tp0Var2.getParentActivity(), tp0Var2);
                            fa6Var.m1(hi1Var);
                            fa6Var.l1(tL_premium_boostsStatus, true);
                            fa6Var.n1(j);
                            fa6Var.X1 = null;
                            tp0Var2.showDialog(fa6Var);
                            return;
                        }
                        return;
                    case 1:
                        tp0 tp0Var3 = qp0Var.a;
                        tp0Var3.y0(true);
                        long j2 = tp0Var3.S;
                        iwbVar = ((e) tp0Var3).resourceProvider;
                        lo0.y0(tp0Var3, iwbVar, j2, null);
                        lo0.k1.G0 = new o1(qp0Var, (byte) 5);
                        return;
                    default:
                        tp0 tp0Var4 = qp0Var.a;
                        fa6 fa6Var2 = new fa6(31, tp0Var4.T, tp0Var4.getResourceProvider(), qp0Var.getContext(), tp0Var4);
                        fa6Var2.l1(tp0Var4.U, true);
                        fa6Var2.n1(tp0Var4.S);
                        tp0Var4.showDialog(fa6Var2);
                        return;
                }
            }
        });
        rp0Var2.setOnClickListener(new View.OnClickListener(this) {
            public final qp0 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                iwb iwbVar;
                byte b = r2;
                qp0 qp0Var = this.b;
                switch (b) {
                    case 0:
                        tp0 tp0Var2 = qp0Var.a;
                        long j = tp0Var2.S;
                        hi1 hi1Var = tp0Var2.V;
                        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = tp0Var2.U;
                        int i = fa6.N2;
                        if (hi1Var != null && tL_premium_boostsStatus != null && tp0Var2.getParentActivity() != null) {
                            fa6 fa6Var = new fa6(19, tp0Var2.getCurrentAccount(), tp0Var2.getResourceProvider(), tp0Var2.getParentActivity(), tp0Var2);
                            fa6Var.m1(hi1Var);
                            fa6Var.l1(tL_premium_boostsStatus, true);
                            fa6Var.n1(j);
                            fa6Var.X1 = null;
                            tp0Var2.showDialog(fa6Var);
                            return;
                        }
                        return;
                    case 1:
                        tp0 tp0Var3 = qp0Var.a;
                        tp0Var3.y0(true);
                        long j2 = tp0Var3.S;
                        iwbVar = ((e) tp0Var3).resourceProvider;
                        lo0.y0(tp0Var3, iwbVar, j2, null);
                        lo0.k1.G0 = new o1(qp0Var, (byte) 5);
                        return;
                    default:
                        tp0 tp0Var4 = qp0Var.a;
                        fa6 fa6Var2 = new fa6(31, tp0Var4.T, tp0Var4.getResourceProvider(), qp0Var.getContext(), tp0Var4);
                        fa6Var2.l1(tp0Var4.U, true);
                        fa6Var2.n1(tp0Var4.S);
                        tp0Var4.showDialog(fa6Var2);
                        return;
                }
            }
        });
        rp0Var3.setOnClickListener(new View.OnClickListener(this) {
            public final qp0 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                iwb iwbVar;
                byte b = r2;
                qp0 qp0Var = this.b;
                switch (b) {
                    case 0:
                        tp0 tp0Var2 = qp0Var.a;
                        long j = tp0Var2.S;
                        hi1 hi1Var = tp0Var2.V;
                        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = tp0Var2.U;
                        int i = fa6.N2;
                        if (hi1Var != null && tL_premium_boostsStatus != null && tp0Var2.getParentActivity() != null) {
                            fa6 fa6Var = new fa6(19, tp0Var2.getCurrentAccount(), tp0Var2.getResourceProvider(), tp0Var2.getParentActivity(), tp0Var2);
                            fa6Var.m1(hi1Var);
                            fa6Var.l1(tL_premium_boostsStatus, true);
                            fa6Var.n1(j);
                            fa6Var.X1 = null;
                            tp0Var2.showDialog(fa6Var);
                            return;
                        }
                        return;
                    case 1:
                        tp0 tp0Var3 = qp0Var.a;
                        tp0Var3.y0(true);
                        long j2 = tp0Var3.S;
                        iwbVar = ((e) tp0Var3).resourceProvider;
                        lo0.y0(tp0Var3, iwbVar, j2, null);
                        lo0.k1.G0 = new o1(qp0Var, (byte) 5);
                        return;
                    default:
                        tp0 tp0Var4 = qp0Var.a;
                        fa6 fa6Var2 = new fa6(31, tp0Var4.T, tp0Var4.getResourceProvider(), qp0Var.getContext(), tp0Var4);
                        fa6Var2.l1(tp0Var4.U, true);
                        fa6Var2.n1(tp0Var4.S);
                        tp0Var4.showDialog(fa6Var2);
                        return;
                }
            }
        });
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(0);
        linearLayout.addView(rp0Var, k1f.k(6.0f, 0.0f, 6.0f, 0.0f, -2, -2));
        if (xi7.s1(tp0Var.T).n4.Z1.f && we2.N(tp0Var.j0)) {
            linearLayout.addView(rp0Var2, k1f.k(6.0f, 0.0f, 6.0f, 0.0f, -2, -2));
        }
        linearLayout.addView(rp0Var3, k1f.k(6.0f, 0.0f, 6.0f, 0.0f, -2, -2));
        addView(linearLayout, k1f.d(-2, -2.0f, 1, 0.0f, 19.0f, 0.0f, 0.0f));
    }
}
