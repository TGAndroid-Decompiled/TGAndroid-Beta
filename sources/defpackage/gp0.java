package defpackage;

import android.app.Activity;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
public final class gp0 extends FrameLayout {
    public final jp0 a;

    public gp0(jp0 jp0Var, Activity activity) {
        super(activity);
        this.a = jp0Var;
        setWillNotDraw(false);
        hp0 hp0Var = new hp0(jp0Var, getContext());
        hp0 hp0Var2 = new hp0(jp0Var, getContext());
        hp0 hp0Var3 = new hp0(jp0Var, getContext());
        hp0Var.b(2131231088, qf6.M0(2131753649, null));
        hp0Var2.b(2131231121, qf6.M0(2131749316, null));
        hp0Var3.b(2131231131, qf6.M0(2131750787, null));
        hp0Var.setOnClickListener(new View.OnClickListener(this) {
            public final gp0 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                stb stbVar;
                byte b = r2;
                gp0 gp0Var = this.b;
                switch (b) {
                    case 0:
                        jp0 jp0Var2 = gp0Var.a;
                        long j = jp0Var2.S;
                        yh1 yh1Var = jp0Var2.V;
                        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = jp0Var2.U;
                        int i = k86.N2;
                        if (yh1Var != null && tL_premium_boostsStatus != null && jp0Var2.getParentActivity() != null) {
                            k86 k86Var = new k86(19, jp0Var2.getCurrentAccount(), jp0Var2.getResourceProvider(), jp0Var2.getParentActivity(), jp0Var2);
                            k86Var.m1(yh1Var);
                            k86Var.l1(tL_premium_boostsStatus, true);
                            k86Var.n1(j);
                            k86Var.X1 = null;
                            jp0Var2.showDialog(k86Var);
                            return;
                        }
                        return;
                    case 1:
                        jp0 jp0Var3 = gp0Var.a;
                        jp0Var3.y0(true);
                        long j2 = jp0Var3.S;
                        stbVar = ((e) jp0Var3).resourceProvider;
                        bo0.y0(jp0Var3, stbVar, j2, null);
                        bo0.k1.G0 = new o1(gp0Var, (byte) 5);
                        return;
                    default:
                        jp0 jp0Var4 = gp0Var.a;
                        k86 k86Var2 = new k86(31, jp0Var4.T, jp0Var4.getResourceProvider(), gp0Var.getContext(), jp0Var4);
                        k86Var2.l1(jp0Var4.U, true);
                        k86Var2.n1(jp0Var4.S);
                        jp0Var4.showDialog(k86Var2);
                        return;
                }
            }
        });
        hp0Var2.setOnClickListener(new View.OnClickListener(this) {
            public final gp0 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                stb stbVar;
                byte b = r2;
                gp0 gp0Var = this.b;
                switch (b) {
                    case 0:
                        jp0 jp0Var2 = gp0Var.a;
                        long j = jp0Var2.S;
                        yh1 yh1Var = jp0Var2.V;
                        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = jp0Var2.U;
                        int i = k86.N2;
                        if (yh1Var != null && tL_premium_boostsStatus != null && jp0Var2.getParentActivity() != null) {
                            k86 k86Var = new k86(19, jp0Var2.getCurrentAccount(), jp0Var2.getResourceProvider(), jp0Var2.getParentActivity(), jp0Var2);
                            k86Var.m1(yh1Var);
                            k86Var.l1(tL_premium_boostsStatus, true);
                            k86Var.n1(j);
                            k86Var.X1 = null;
                            jp0Var2.showDialog(k86Var);
                            return;
                        }
                        return;
                    case 1:
                        jp0 jp0Var3 = gp0Var.a;
                        jp0Var3.y0(true);
                        long j2 = jp0Var3.S;
                        stbVar = ((e) jp0Var3).resourceProvider;
                        bo0.y0(jp0Var3, stbVar, j2, null);
                        bo0.k1.G0 = new o1(gp0Var, (byte) 5);
                        return;
                    default:
                        jp0 jp0Var4 = gp0Var.a;
                        k86 k86Var2 = new k86(31, jp0Var4.T, jp0Var4.getResourceProvider(), gp0Var.getContext(), jp0Var4);
                        k86Var2.l1(jp0Var4.U, true);
                        k86Var2.n1(jp0Var4.S);
                        jp0Var4.showDialog(k86Var2);
                        return;
                }
            }
        });
        hp0Var3.setOnClickListener(new View.OnClickListener(this) {
            public final gp0 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                stb stbVar;
                byte b = r2;
                gp0 gp0Var = this.b;
                switch (b) {
                    case 0:
                        jp0 jp0Var2 = gp0Var.a;
                        long j = jp0Var2.S;
                        yh1 yh1Var = jp0Var2.V;
                        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = jp0Var2.U;
                        int i = k86.N2;
                        if (yh1Var != null && tL_premium_boostsStatus != null && jp0Var2.getParentActivity() != null) {
                            k86 k86Var = new k86(19, jp0Var2.getCurrentAccount(), jp0Var2.getResourceProvider(), jp0Var2.getParentActivity(), jp0Var2);
                            k86Var.m1(yh1Var);
                            k86Var.l1(tL_premium_boostsStatus, true);
                            k86Var.n1(j);
                            k86Var.X1 = null;
                            jp0Var2.showDialog(k86Var);
                            return;
                        }
                        return;
                    case 1:
                        jp0 jp0Var3 = gp0Var.a;
                        jp0Var3.y0(true);
                        long j2 = jp0Var3.S;
                        stbVar = ((e) jp0Var3).resourceProvider;
                        bo0.y0(jp0Var3, stbVar, j2, null);
                        bo0.k1.G0 = new o1(gp0Var, (byte) 5);
                        return;
                    default:
                        jp0 jp0Var4 = gp0Var.a;
                        k86 k86Var2 = new k86(31, jp0Var4.T, jp0Var4.getResourceProvider(), gp0Var.getContext(), jp0Var4);
                        k86Var2.l1(jp0Var4.U, true);
                        k86Var2.n1(jp0Var4.S);
                        jp0Var4.showDialog(k86Var2);
                        return;
                }
            }
        });
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(0);
        linearLayout.addView(hp0Var, sye.k(6.0f, 0.0f, 6.0f, 0.0f, -2, -2));
        if (ah7.s1(jp0Var.T).n4.Y1.f && oe2.N(jp0Var.j0)) {
            linearLayout.addView(hp0Var2, sye.k(6.0f, 0.0f, 6.0f, 0.0f, -2, -2));
        }
        linearLayout.addView(hp0Var3, sye.k(6.0f, 0.0f, 6.0f, 0.0f, -2, -2));
        addView(linearLayout, sye.d(-2, -2.0f, 1, 0.0f, 19.0f, 0.0f, 0.0f));
    }
}
