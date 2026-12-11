package defpackage;

import android.app.Activity;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
public final class rp0 extends FrameLayout {
    public final up0 a;

    public rp0(up0 up0Var, Activity activity) {
        super(activity);
        this.a = up0Var;
        setWillNotDraw(false);
        sp0 sp0Var = new sp0(up0Var, getContext());
        sp0 sp0Var2 = new sp0(up0Var, getContext());
        sp0 sp0Var3 = new sp0(up0Var, getContext());
        sp0Var.b(2131231088, jh6.M0(2131753651, null));
        sp0Var2.b(2131231121, jh6.M0(2131749300, null));
        sp0Var3.b(2131231131, jh6.M0(2131750789, null));
        sp0Var.setOnClickListener(new View.OnClickListener(this) {
            public final rp0 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                ewb ewbVar;
                byte b = r2;
                rp0 rp0Var = this.b;
                switch (b) {
                    case 0:
                        up0 up0Var2 = rp0Var.a;
                        long j = up0Var2.S;
                        fi1 fi1Var = up0Var2.V;
                        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = up0Var2.U;
                        int i = da6.N2;
                        if (fi1Var != null && tL_premium_boostsStatus != null && up0Var2.getParentActivity() != null) {
                            da6 da6Var = new da6(19, up0Var2.getCurrentAccount(), up0Var2.getResourceProvider(), up0Var2.getParentActivity(), up0Var2);
                            da6Var.m1(fi1Var);
                            da6Var.l1(tL_premium_boostsStatus, true);
                            da6Var.n1(j);
                            da6Var.X1 = null;
                            up0Var2.showDialog(da6Var);
                            return;
                        }
                        return;
                    case 1:
                        up0 up0Var3 = rp0Var.a;
                        up0Var3.z0(true);
                        long j2 = up0Var3.S;
                        ewbVar = ((e) up0Var3).resourceProvider;
                        mo0.y0(up0Var3, ewbVar, j2, null);
                        mo0.k1.G0 = new o1(rp0Var, (byte) 5);
                        return;
                    default:
                        up0 up0Var4 = rp0Var.a;
                        da6 da6Var2 = new da6(31, up0Var4.T, up0Var4.getResourceProvider(), rp0Var.getContext(), up0Var4);
                        da6Var2.l1(up0Var4.U, true);
                        da6Var2.n1(up0Var4.S);
                        up0Var4.showDialog(da6Var2);
                        return;
                }
            }
        });
        sp0Var2.setOnClickListener(new View.OnClickListener(this) {
            public final rp0 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                ewb ewbVar;
                byte b = r2;
                rp0 rp0Var = this.b;
                switch (b) {
                    case 0:
                        up0 up0Var2 = rp0Var.a;
                        long j = up0Var2.S;
                        fi1 fi1Var = up0Var2.V;
                        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = up0Var2.U;
                        int i = da6.N2;
                        if (fi1Var != null && tL_premium_boostsStatus != null && up0Var2.getParentActivity() != null) {
                            da6 da6Var = new da6(19, up0Var2.getCurrentAccount(), up0Var2.getResourceProvider(), up0Var2.getParentActivity(), up0Var2);
                            da6Var.m1(fi1Var);
                            da6Var.l1(tL_premium_boostsStatus, true);
                            da6Var.n1(j);
                            da6Var.X1 = null;
                            up0Var2.showDialog(da6Var);
                            return;
                        }
                        return;
                    case 1:
                        up0 up0Var3 = rp0Var.a;
                        up0Var3.z0(true);
                        long j2 = up0Var3.S;
                        ewbVar = ((e) up0Var3).resourceProvider;
                        mo0.y0(up0Var3, ewbVar, j2, null);
                        mo0.k1.G0 = new o1(rp0Var, (byte) 5);
                        return;
                    default:
                        up0 up0Var4 = rp0Var.a;
                        da6 da6Var2 = new da6(31, up0Var4.T, up0Var4.getResourceProvider(), rp0Var.getContext(), up0Var4);
                        da6Var2.l1(up0Var4.U, true);
                        da6Var2.n1(up0Var4.S);
                        up0Var4.showDialog(da6Var2);
                        return;
                }
            }
        });
        sp0Var3.setOnClickListener(new View.OnClickListener(this) {
            public final rp0 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                ewb ewbVar;
                byte b = r2;
                rp0 rp0Var = this.b;
                switch (b) {
                    case 0:
                        up0 up0Var2 = rp0Var.a;
                        long j = up0Var2.S;
                        fi1 fi1Var = up0Var2.V;
                        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = up0Var2.U;
                        int i = da6.N2;
                        if (fi1Var != null && tL_premium_boostsStatus != null && up0Var2.getParentActivity() != null) {
                            da6 da6Var = new da6(19, up0Var2.getCurrentAccount(), up0Var2.getResourceProvider(), up0Var2.getParentActivity(), up0Var2);
                            da6Var.m1(fi1Var);
                            da6Var.l1(tL_premium_boostsStatus, true);
                            da6Var.n1(j);
                            da6Var.X1 = null;
                            up0Var2.showDialog(da6Var);
                            return;
                        }
                        return;
                    case 1:
                        up0 up0Var3 = rp0Var.a;
                        up0Var3.z0(true);
                        long j2 = up0Var3.S;
                        ewbVar = ((e) up0Var3).resourceProvider;
                        mo0.y0(up0Var3, ewbVar, j2, null);
                        mo0.k1.G0 = new o1(rp0Var, (byte) 5);
                        return;
                    default:
                        up0 up0Var4 = rp0Var.a;
                        da6 da6Var2 = new da6(31, up0Var4.T, up0Var4.getResourceProvider(), rp0Var.getContext(), up0Var4);
                        da6Var2.l1(up0Var4.U, true);
                        da6Var2.n1(up0Var4.S);
                        up0Var4.showDialog(da6Var2);
                        return;
                }
            }
        });
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(0);
        linearLayout.addView(sp0Var, b1f.k(6.0f, 0.0f, 6.0f, 0.0f, -2, -2));
        if (li7.s1(up0Var.T).n4.Y1.f && ve2.N(up0Var.j0)) {
            linearLayout.addView(sp0Var2, b1f.k(6.0f, 0.0f, 6.0f, 0.0f, -2, -2));
        }
        linearLayout.addView(sp0Var3, b1f.k(6.0f, 0.0f, 6.0f, 0.0f, -2, -2));
        addView(linearLayout, b1f.d(-2, -2.0f, 1, 0.0f, 19.0f, 0.0f, 0.0f));
    }
}
