package defpackage;

import android.app.Activity;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
public final class lp0 extends FrameLayout {
    public final op0 a;

    public lp0(op0 op0Var, Activity activity) {
        super(activity);
        this.a = op0Var;
        setWillNotDraw(false);
        mp0 mp0Var = new mp0(op0Var, getContext());
        mp0 mp0Var2 = new mp0(op0Var, getContext());
        mp0 mp0Var3 = new mp0(op0Var, getContext());
        mp0Var.b(2131231088, fg6.M0(2131753650, null));
        mp0Var2.b(2131231121, fg6.M0(2131749317, null));
        mp0Var3.b(2131231131, fg6.M0(2131750788, null));
        mp0Var.setOnClickListener(new View.OnClickListener(this) {
            public final lp0 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                nvb nvbVar;
                byte b = r2;
                lp0 lp0Var = this.b;
                switch (b) {
                    case 0:
                        op0 op0Var2 = lp0Var.a;
                        long j = op0Var2.S;
                        di1 di1Var = op0Var2.V;
                        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = op0Var2.U;
                        int i = z86.N2;
                        if (di1Var != null && tL_premium_boostsStatus != null && op0Var2.getParentActivity() != null) {
                            z86 z86Var = new z86(19, op0Var2.getCurrentAccount(), op0Var2.getResourceProvider(), op0Var2.getParentActivity(), op0Var2);
                            z86Var.m1(di1Var);
                            z86Var.l1(tL_premium_boostsStatus, true);
                            z86Var.n1(j);
                            z86Var.X1 = null;
                            op0Var2.showDialog(z86Var);
                            return;
                        }
                        return;
                    case 1:
                        op0 op0Var3 = lp0Var.a;
                        op0Var3.y0(true);
                        long j2 = op0Var3.S;
                        nvbVar = ((e) op0Var3).resourceProvider;
                        go0.y0(op0Var3, nvbVar, j2, null);
                        go0.k1.G0 = new o1(lp0Var, (byte) 5);
                        return;
                    default:
                        op0 op0Var4 = lp0Var.a;
                        z86 z86Var2 = new z86(31, op0Var4.T, op0Var4.getResourceProvider(), lp0Var.getContext(), op0Var4);
                        z86Var2.l1(op0Var4.U, true);
                        z86Var2.n1(op0Var4.S);
                        op0Var4.showDialog(z86Var2);
                        return;
                }
            }
        });
        mp0Var2.setOnClickListener(new View.OnClickListener(this) {
            public final lp0 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                nvb nvbVar;
                byte b = r2;
                lp0 lp0Var = this.b;
                switch (b) {
                    case 0:
                        op0 op0Var2 = lp0Var.a;
                        long j = op0Var2.S;
                        di1 di1Var = op0Var2.V;
                        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = op0Var2.U;
                        int i = z86.N2;
                        if (di1Var != null && tL_premium_boostsStatus != null && op0Var2.getParentActivity() != null) {
                            z86 z86Var = new z86(19, op0Var2.getCurrentAccount(), op0Var2.getResourceProvider(), op0Var2.getParentActivity(), op0Var2);
                            z86Var.m1(di1Var);
                            z86Var.l1(tL_premium_boostsStatus, true);
                            z86Var.n1(j);
                            z86Var.X1 = null;
                            op0Var2.showDialog(z86Var);
                            return;
                        }
                        return;
                    case 1:
                        op0 op0Var3 = lp0Var.a;
                        op0Var3.y0(true);
                        long j2 = op0Var3.S;
                        nvbVar = ((e) op0Var3).resourceProvider;
                        go0.y0(op0Var3, nvbVar, j2, null);
                        go0.k1.G0 = new o1(lp0Var, (byte) 5);
                        return;
                    default:
                        op0 op0Var4 = lp0Var.a;
                        z86 z86Var2 = new z86(31, op0Var4.T, op0Var4.getResourceProvider(), lp0Var.getContext(), op0Var4);
                        z86Var2.l1(op0Var4.U, true);
                        z86Var2.n1(op0Var4.S);
                        op0Var4.showDialog(z86Var2);
                        return;
                }
            }
        });
        mp0Var3.setOnClickListener(new View.OnClickListener(this) {
            public final lp0 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                nvb nvbVar;
                byte b = r2;
                lp0 lp0Var = this.b;
                switch (b) {
                    case 0:
                        op0 op0Var2 = lp0Var.a;
                        long j = op0Var2.S;
                        di1 di1Var = op0Var2.V;
                        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = op0Var2.U;
                        int i = z86.N2;
                        if (di1Var != null && tL_premium_boostsStatus != null && op0Var2.getParentActivity() != null) {
                            z86 z86Var = new z86(19, op0Var2.getCurrentAccount(), op0Var2.getResourceProvider(), op0Var2.getParentActivity(), op0Var2);
                            z86Var.m1(di1Var);
                            z86Var.l1(tL_premium_boostsStatus, true);
                            z86Var.n1(j);
                            z86Var.X1 = null;
                            op0Var2.showDialog(z86Var);
                            return;
                        }
                        return;
                    case 1:
                        op0 op0Var3 = lp0Var.a;
                        op0Var3.y0(true);
                        long j2 = op0Var3.S;
                        nvbVar = ((e) op0Var3).resourceProvider;
                        go0.y0(op0Var3, nvbVar, j2, null);
                        go0.k1.G0 = new o1(lp0Var, (byte) 5);
                        return;
                    default:
                        op0 op0Var4 = lp0Var.a;
                        z86 z86Var2 = new z86(31, op0Var4.T, op0Var4.getResourceProvider(), lp0Var.getContext(), op0Var4);
                        z86Var2.l1(op0Var4.U, true);
                        z86Var2.n1(op0Var4.S);
                        op0Var4.showDialog(z86Var2);
                        return;
                }
            }
        });
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(0);
        linearLayout.addView(mp0Var, n0f.k(6.0f, 0.0f, 6.0f, 0.0f, -2, -2));
        if (qh7.s1(op0Var.T).n4.Z1.f && se2.N(op0Var.j0)) {
            linearLayout.addView(mp0Var2, n0f.k(6.0f, 0.0f, 6.0f, 0.0f, -2, -2));
        }
        linearLayout.addView(mp0Var3, n0f.k(6.0f, 0.0f, 6.0f, 0.0f, -2, -2));
        addView(linearLayout, n0f.d(-2, -2.0f, 1, 0.0f, 19.0f, 0.0f, 0.0f));
    }
}
