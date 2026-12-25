package defpackage;

import android.app.Activity;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
public final class gr0 extends FrameLayout {
    public final jr0 a;

    public gr0(jr0 jr0Var, Activity activity) {
        super(activity);
        this.a = jr0Var;
        setWillNotDraw(false);
        hr0 hr0Var = new hr0(jr0Var, getContext());
        hr0 hr0Var2 = new hr0(jr0Var, getContext());
        hr0 hr0Var3 = new hr0(jr0Var, getContext());
        hr0Var.b(2131231089, uo6.M0(2131753619, null));
        hr0Var2.b(2131231122, uo6.M0(2131749212, null));
        hr0Var3.b(2131231132, uo6.M0(2131750753, null));
        hr0Var.setOnClickListener(new View.OnClickListener(this) {
            public final gr0 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                z6c z6cVar;
                byte b = r2;
                gr0 gr0Var = this.b;
                switch (b) {
                    case 0:
                        jr0 jr0Var2 = gr0Var.a;
                        long j = jr0Var2.V;
                        yj1 yj1Var = jr0Var2.Y;
                        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = jr0Var2.X;
                        int i = ph6.Q2;
                        if (yj1Var != null && tL_premium_boostsStatus != null && jr0Var2.getParentActivity() != null) {
                            ph6 ph6Var = new ph6(19, jr0Var2.getCurrentAccount(), jr0Var2.getResourceProvider(), jr0Var2.getParentActivity(), jr0Var2);
                            ph6Var.n1(yj1Var);
                            ph6Var.m1(tL_premium_boostsStatus, true);
                            ph6Var.o1(j);
                            ph6Var.a2 = null;
                            jr0Var2.showDialog(ph6Var);
                            return;
                        }
                        return;
                    case 1:
                        jr0 jr0Var3 = gr0Var.a;
                        jr0Var3.G0(true);
                        long j2 = jr0Var3.V;
                        z6cVar = ((e) jr0Var3).resourceProvider;
                        bq0.z0(jr0Var3, z6cVar, j2, null);
                        bq0.n1.J0 = new n1(gr0Var, (byte) 5);
                        return;
                    default:
                        jr0 jr0Var4 = gr0Var.a;
                        ph6 ph6Var2 = new ph6(31, jr0Var4.W, jr0Var4.getResourceProvider(), gr0Var.getContext(), jr0Var4);
                        ph6Var2.m1(jr0Var4.X, true);
                        ph6Var2.o1(jr0Var4.V);
                        jr0Var4.showDialog(ph6Var2);
                        return;
                }
            }
        });
        hr0Var2.setOnClickListener(new View.OnClickListener(this) {
            public final gr0 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                z6c z6cVar;
                byte b = r2;
                gr0 gr0Var = this.b;
                switch (b) {
                    case 0:
                        jr0 jr0Var2 = gr0Var.a;
                        long j = jr0Var2.V;
                        yj1 yj1Var = jr0Var2.Y;
                        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = jr0Var2.X;
                        int i = ph6.Q2;
                        if (yj1Var != null && tL_premium_boostsStatus != null && jr0Var2.getParentActivity() != null) {
                            ph6 ph6Var = new ph6(19, jr0Var2.getCurrentAccount(), jr0Var2.getResourceProvider(), jr0Var2.getParentActivity(), jr0Var2);
                            ph6Var.n1(yj1Var);
                            ph6Var.m1(tL_premium_boostsStatus, true);
                            ph6Var.o1(j);
                            ph6Var.a2 = null;
                            jr0Var2.showDialog(ph6Var);
                            return;
                        }
                        return;
                    case 1:
                        jr0 jr0Var3 = gr0Var.a;
                        jr0Var3.G0(true);
                        long j2 = jr0Var3.V;
                        z6cVar = ((e) jr0Var3).resourceProvider;
                        bq0.z0(jr0Var3, z6cVar, j2, null);
                        bq0.n1.J0 = new n1(gr0Var, (byte) 5);
                        return;
                    default:
                        jr0 jr0Var4 = gr0Var.a;
                        ph6 ph6Var2 = new ph6(31, jr0Var4.W, jr0Var4.getResourceProvider(), gr0Var.getContext(), jr0Var4);
                        ph6Var2.m1(jr0Var4.X, true);
                        ph6Var2.o1(jr0Var4.V);
                        jr0Var4.showDialog(ph6Var2);
                        return;
                }
            }
        });
        hr0Var3.setOnClickListener(new View.OnClickListener(this) {
            public final gr0 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                z6c z6cVar;
                byte b = r2;
                gr0 gr0Var = this.b;
                switch (b) {
                    case 0:
                        jr0 jr0Var2 = gr0Var.a;
                        long j = jr0Var2.V;
                        yj1 yj1Var = jr0Var2.Y;
                        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = jr0Var2.X;
                        int i = ph6.Q2;
                        if (yj1Var != null && tL_premium_boostsStatus != null && jr0Var2.getParentActivity() != null) {
                            ph6 ph6Var = new ph6(19, jr0Var2.getCurrentAccount(), jr0Var2.getResourceProvider(), jr0Var2.getParentActivity(), jr0Var2);
                            ph6Var.n1(yj1Var);
                            ph6Var.m1(tL_premium_boostsStatus, true);
                            ph6Var.o1(j);
                            ph6Var.a2 = null;
                            jr0Var2.showDialog(ph6Var);
                            return;
                        }
                        return;
                    case 1:
                        jr0 jr0Var3 = gr0Var.a;
                        jr0Var3.G0(true);
                        long j2 = jr0Var3.V;
                        z6cVar = ((e) jr0Var3).resourceProvider;
                        bq0.z0(jr0Var3, z6cVar, j2, null);
                        bq0.n1.J0 = new n1(gr0Var, (byte) 5);
                        return;
                    default:
                        jr0 jr0Var4 = gr0Var.a;
                        ph6 ph6Var2 = new ph6(31, jr0Var4.W, jr0Var4.getResourceProvider(), gr0Var.getContext(), jr0Var4);
                        ph6Var2.m1(jr0Var4.X, true);
                        ph6Var2.o1(jr0Var4.V);
                        jr0Var4.showDialog(ph6Var2);
                        return;
                }
            }
        });
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(0);
        linearLayout.addView(hr0Var, eff.k(6.0f, 0.0f, 6.0f, 0.0f, -2, -2));
        if (cq7.w1(jr0Var.W).r4.d2.f && fh2.N(jr0Var.m0)) {
            linearLayout.addView(hr0Var2, eff.k(6.0f, 0.0f, 6.0f, 0.0f, -2, -2));
        }
        linearLayout.addView(hr0Var3, eff.k(6.0f, 0.0f, 6.0f, 0.0f, -2, -2));
        addView(linearLayout, eff.d(-2, -2.0f, 1, 0.0f, 19.0f, 0.0f, 0.0f));
    }
}
