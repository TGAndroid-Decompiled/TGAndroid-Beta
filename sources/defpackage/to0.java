package defpackage;

import android.app.Activity;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
public final class to0 extends FrameLayout {
    public final wo0 a;

    public to0(wo0 wo0Var, Activity activity) {
        super(activity);
        this.a = wo0Var;
        setWillNotDraw(false);
        uo0 uo0Var = new uo0(wo0Var, getContext());
        uo0 uo0Var2 = new uo0(wo0Var, getContext());
        uo0 uo0Var3 = new uo0(wo0Var, getContext());
        uo0Var.b(2131231088, ue6.M0(2131753649, null));
        uo0Var2.b(2131231121, ue6.M0(2131749316, null));
        uo0Var3.b(2131231131, ue6.M0(2131750787, null));
        uo0Var.setOnClickListener(new View.OnClickListener(this) {
            public final to0 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                atb atbVar;
                byte b = r2;
                to0 to0Var = this.b;
                switch (b) {
                    case 0:
                        wo0 wo0Var2 = to0Var.a;
                        long j = wo0Var2.S;
                        kh1 kh1Var = wo0Var2.V;
                        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = wo0Var2.U;
                        int i = o76.N2;
                        if (kh1Var != null && tL_premium_boostsStatus != null && wo0Var2.getParentActivity() != null) {
                            o76 o76Var = new o76(19, wo0Var2.getCurrentAccount(), wo0Var2.getResourceProvider(), wo0Var2.getParentActivity(), wo0Var2);
                            o76Var.m1(kh1Var);
                            o76Var.l1(tL_premium_boostsStatus, true);
                            o76Var.n1(j);
                            o76Var.X1 = null;
                            wo0Var2.showDialog(o76Var);
                            return;
                        }
                        return;
                    case 1:
                        wo0 wo0Var3 = to0Var.a;
                        wo0Var3.y0(true);
                        long j2 = wo0Var3.S;
                        atbVar = ((e) wo0Var3).resourceProvider;
                        on0.y0(wo0Var3, atbVar, j2, null);
                        on0.k1.G0 = new o1(to0Var, (byte) 5);
                        return;
                    default:
                        wo0 wo0Var4 = to0Var.a;
                        o76 o76Var2 = new o76(31, wo0Var4.T, wo0Var4.getResourceProvider(), to0Var.getContext(), wo0Var4);
                        o76Var2.l1(wo0Var4.U, true);
                        o76Var2.n1(wo0Var4.S);
                        wo0Var4.showDialog(o76Var2);
                        return;
                }
            }
        });
        uo0Var2.setOnClickListener(new View.OnClickListener(this) {
            public final to0 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                atb atbVar;
                byte b = r2;
                to0 to0Var = this.b;
                switch (b) {
                    case 0:
                        wo0 wo0Var2 = to0Var.a;
                        long j = wo0Var2.S;
                        kh1 kh1Var = wo0Var2.V;
                        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = wo0Var2.U;
                        int i = o76.N2;
                        if (kh1Var != null && tL_premium_boostsStatus != null && wo0Var2.getParentActivity() != null) {
                            o76 o76Var = new o76(19, wo0Var2.getCurrentAccount(), wo0Var2.getResourceProvider(), wo0Var2.getParentActivity(), wo0Var2);
                            o76Var.m1(kh1Var);
                            o76Var.l1(tL_premium_boostsStatus, true);
                            o76Var.n1(j);
                            o76Var.X1 = null;
                            wo0Var2.showDialog(o76Var);
                            return;
                        }
                        return;
                    case 1:
                        wo0 wo0Var3 = to0Var.a;
                        wo0Var3.y0(true);
                        long j2 = wo0Var3.S;
                        atbVar = ((e) wo0Var3).resourceProvider;
                        on0.y0(wo0Var3, atbVar, j2, null);
                        on0.k1.G0 = new o1(to0Var, (byte) 5);
                        return;
                    default:
                        wo0 wo0Var4 = to0Var.a;
                        o76 o76Var2 = new o76(31, wo0Var4.T, wo0Var4.getResourceProvider(), to0Var.getContext(), wo0Var4);
                        o76Var2.l1(wo0Var4.U, true);
                        o76Var2.n1(wo0Var4.S);
                        wo0Var4.showDialog(o76Var2);
                        return;
                }
            }
        });
        uo0Var3.setOnClickListener(new View.OnClickListener(this) {
            public final to0 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                atb atbVar;
                byte b = r2;
                to0 to0Var = this.b;
                switch (b) {
                    case 0:
                        wo0 wo0Var2 = to0Var.a;
                        long j = wo0Var2.S;
                        kh1 kh1Var = wo0Var2.V;
                        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = wo0Var2.U;
                        int i = o76.N2;
                        if (kh1Var != null && tL_premium_boostsStatus != null && wo0Var2.getParentActivity() != null) {
                            o76 o76Var = new o76(19, wo0Var2.getCurrentAccount(), wo0Var2.getResourceProvider(), wo0Var2.getParentActivity(), wo0Var2);
                            o76Var.m1(kh1Var);
                            o76Var.l1(tL_premium_boostsStatus, true);
                            o76Var.n1(j);
                            o76Var.X1 = null;
                            wo0Var2.showDialog(o76Var);
                            return;
                        }
                        return;
                    case 1:
                        wo0 wo0Var3 = to0Var.a;
                        wo0Var3.y0(true);
                        long j2 = wo0Var3.S;
                        atbVar = ((e) wo0Var3).resourceProvider;
                        on0.y0(wo0Var3, atbVar, j2, null);
                        on0.k1.G0 = new o1(to0Var, (byte) 5);
                        return;
                    default:
                        wo0 wo0Var4 = to0Var.a;
                        o76 o76Var2 = new o76(31, wo0Var4.T, wo0Var4.getResourceProvider(), to0Var.getContext(), wo0Var4);
                        o76Var2.l1(wo0Var4.U, true);
                        o76Var2.n1(wo0Var4.S);
                        wo0Var4.showDialog(o76Var2);
                        return;
                }
            }
        });
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(0);
        linearLayout.addView(uo0Var, vxe.k(6.0f, 0.0f, 6.0f, 0.0f, -2, -2));
        if (fg7.s1(wo0Var.T).l4.X1.f && ae2.N(wo0Var.j0)) {
            linearLayout.addView(uo0Var2, vxe.k(6.0f, 0.0f, 6.0f, 0.0f, -2, -2));
        }
        linearLayout.addView(uo0Var3, vxe.k(6.0f, 0.0f, 6.0f, 0.0f, -2, -2));
        addView(linearLayout, vxe.d(-2, -2.0f, 1, 0.0f, 19.0f, 0.0f, 0.0f));
    }
}
