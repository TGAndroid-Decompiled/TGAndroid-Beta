package defpackage;

import android.app.Activity;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
public final class io0 extends FrameLayout {
    public final lo0 a;

    public io0(lo0 lo0Var, Activity activity) {
        super(activity);
        this.a = lo0Var;
        setWillNotDraw(false);
        jo0 jo0Var = new jo0(lo0Var, getContext());
        jo0 jo0Var2 = new jo0(lo0Var, getContext());
        jo0 jo0Var3 = new jo0(lo0Var, getContext());
        jo0Var.b(2131231088, xd6.M0(2131753649, null));
        jo0Var2.b(2131231121, xd6.M0(2131749316, null));
        jo0Var3.b(2131231131, xd6.M0(2131750787, null));
        jo0Var.setOnClickListener(new View.OnClickListener(this) {
            public final io0 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                trb trbVar;
                byte b = r2;
                io0 io0Var = this.b;
                switch (b) {
                    case 0:
                        lo0 lo0Var2 = io0Var.a;
                        long j = lo0Var2.S;
                        yg1 yg1Var = lo0Var2.V;
                        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = lo0Var2.U;
                        int i = s66.R2;
                        if (yg1Var != null && tL_premium_boostsStatus != null && lo0Var2.getParentActivity() != null) {
                            s66 s66Var = new s66(19, lo0Var2.getCurrentAccount(), lo0Var2.getResourceProvider(), lo0Var2.getParentActivity(), lo0Var2);
                            s66Var.s1(yg1Var);
                            s66Var.r1(tL_premium_boostsStatus, true);
                            s66Var.t1(j);
                            s66Var.b2 = null;
                            lo0Var2.showDialog(s66Var);
                            return;
                        }
                        return;
                    case 1:
                        lo0 lo0Var3 = io0Var.a;
                        lo0Var3.x0(true);
                        long j2 = lo0Var3.S;
                        trbVar = ((e) lo0Var3).resourceProvider;
                        dn0.E0(lo0Var3, trbVar, j2, null);
                        dn0.o1.I0 = new o1(io0Var, (byte) 5);
                        return;
                    default:
                        lo0 lo0Var4 = io0Var.a;
                        s66 s66Var2 = new s66(31, lo0Var4.T, lo0Var4.getResourceProvider(), io0Var.getContext(), lo0Var4);
                        s66Var2.r1(lo0Var4.U, true);
                        s66Var2.t1(lo0Var4.S);
                        lo0Var4.showDialog(s66Var2);
                        return;
                }
            }
        });
        jo0Var2.setOnClickListener(new View.OnClickListener(this) {
            public final io0 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                trb trbVar;
                byte b = r2;
                io0 io0Var = this.b;
                switch (b) {
                    case 0:
                        lo0 lo0Var2 = io0Var.a;
                        long j = lo0Var2.S;
                        yg1 yg1Var = lo0Var2.V;
                        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = lo0Var2.U;
                        int i = s66.R2;
                        if (yg1Var != null && tL_premium_boostsStatus != null && lo0Var2.getParentActivity() != null) {
                            s66 s66Var = new s66(19, lo0Var2.getCurrentAccount(), lo0Var2.getResourceProvider(), lo0Var2.getParentActivity(), lo0Var2);
                            s66Var.s1(yg1Var);
                            s66Var.r1(tL_premium_boostsStatus, true);
                            s66Var.t1(j);
                            s66Var.b2 = null;
                            lo0Var2.showDialog(s66Var);
                            return;
                        }
                        return;
                    case 1:
                        lo0 lo0Var3 = io0Var.a;
                        lo0Var3.x0(true);
                        long j2 = lo0Var3.S;
                        trbVar = ((e) lo0Var3).resourceProvider;
                        dn0.E0(lo0Var3, trbVar, j2, null);
                        dn0.o1.I0 = new o1(io0Var, (byte) 5);
                        return;
                    default:
                        lo0 lo0Var4 = io0Var.a;
                        s66 s66Var2 = new s66(31, lo0Var4.T, lo0Var4.getResourceProvider(), io0Var.getContext(), lo0Var4);
                        s66Var2.r1(lo0Var4.U, true);
                        s66Var2.t1(lo0Var4.S);
                        lo0Var4.showDialog(s66Var2);
                        return;
                }
            }
        });
        jo0Var3.setOnClickListener(new View.OnClickListener(this) {
            public final io0 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                trb trbVar;
                byte b = r2;
                io0 io0Var = this.b;
                switch (b) {
                    case 0:
                        lo0 lo0Var2 = io0Var.a;
                        long j = lo0Var2.S;
                        yg1 yg1Var = lo0Var2.V;
                        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = lo0Var2.U;
                        int i = s66.R2;
                        if (yg1Var != null && tL_premium_boostsStatus != null && lo0Var2.getParentActivity() != null) {
                            s66 s66Var = new s66(19, lo0Var2.getCurrentAccount(), lo0Var2.getResourceProvider(), lo0Var2.getParentActivity(), lo0Var2);
                            s66Var.s1(yg1Var);
                            s66Var.r1(tL_premium_boostsStatus, true);
                            s66Var.t1(j);
                            s66Var.b2 = null;
                            lo0Var2.showDialog(s66Var);
                            return;
                        }
                        return;
                    case 1:
                        lo0 lo0Var3 = io0Var.a;
                        lo0Var3.x0(true);
                        long j2 = lo0Var3.S;
                        trbVar = ((e) lo0Var3).resourceProvider;
                        dn0.E0(lo0Var3, trbVar, j2, null);
                        dn0.o1.I0 = new o1(io0Var, (byte) 5);
                        return;
                    default:
                        lo0 lo0Var4 = io0Var.a;
                        s66 s66Var2 = new s66(31, lo0Var4.T, lo0Var4.getResourceProvider(), io0Var.getContext(), lo0Var4);
                        s66Var2.r1(lo0Var4.U, true);
                        s66Var2.t1(lo0Var4.S);
                        lo0Var4.showDialog(s66Var2);
                        return;
                }
            }
        });
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(0);
        linearLayout.addView(jo0Var, rwe.k(6.0f, 0.0f, 6.0f, 0.0f, -2, -2));
        if (ef7.s1(lo0Var.T).l4.X1.f && gd2.N(lo0Var.j0)) {
            linearLayout.addView(jo0Var2, rwe.k(6.0f, 0.0f, 6.0f, 0.0f, -2, -2));
        }
        linearLayout.addView(jo0Var3, rwe.k(6.0f, 0.0f, 6.0f, 0.0f, -2, -2));
        addView(linearLayout, rwe.d(-2, -2.0f, 1, 0.0f, 19.0f, 0.0f, 0.0f));
    }
}
