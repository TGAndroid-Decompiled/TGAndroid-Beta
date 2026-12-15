package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.view.View;
import android.widget.ImageView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class gl3 extends ov9 {
    public boolean T;
    public nm3 U;
    public final hm3 V;
    public final Context W;
    public final om3 a0;

    public gl3(om3 om3Var, Context context, hm3 hm3Var, Context context2) {
        super(context);
        this.a0 = om3Var;
        this.V = hm3Var;
        this.W = context2;
        this.e = 0.0f;
        this.n = new qo((int[]) null);
        this.N = true;
    }

    @Override
    public final void d(boolean z) {
        nm3 nm3Var = this.U;
        nm3Var.c.G = true;
        nm3Var.d.N(this.U.a, c());
        nm3 nm3Var2 = this.U;
        nm3Var2.d.H = false;
        nm3Var2.H.H = false;
        om3 om3Var = this.a0;
        om3Var.V4(false, true);
        this.U.a.setClipChildren(true);
        this.U.a.invalidate();
        this.U.d.f();
        this.U.H.f();
        this.U.a.I1(null, 0.0f, z);
        om3Var.E = false;
        this.V.requestLayout();
        if (!c()) {
            om3Var.R = true;
            if (om3Var.O != 0.0f) {
                om3Var.S = true;
            }
            View view = om3Var.fragmentView;
            if (view != null) {
                view.invalidate();
            }
        }
        vl3 vl3Var = om3Var.D0;
        if (vl3Var != null) {
            vl3Var.S();
        }
        om3Var.t5(false, true);
        om3Var.Z2();
        om3Var.r5();
    }

    @Override
    public final void e(boolean z) {
        int i;
        float f;
        m45 m45Var;
        int i2;
        om3 om3Var = this.a0;
        om3Var.E = true;
        om3Var.F = z;
        this.V.requestLayout();
        nm3 nm3Var = om3Var.f0[0];
        this.U = nm3Var;
        if (nm3Var.G == null) {
            nm3Var.G = new eg9(this.W, null);
            m45Var = ((e) om3Var).glassEngine;
            m45Var.b(this.U.G);
            this.U.G.setLayoutManager(new fl3(this, this.U));
            nm3 nm3Var2 = this.U;
            int i3 = this.U.s;
            int i4 = om3Var.Y2;
            boolean z2 = om3Var.n2;
            ArrayList arrayList = om3Var.K2;
            i2 = ((e) om3Var).currentAccount;
            nm3Var2.H = new ym3(om3Var, this.W, i3, i4, z2, arrayList, i2, om3Var.H);
            nm3 nm3Var3 = this.U;
            ym3 ym3Var = nm3Var3.H;
            ym3Var.T = true;
            nm3Var3.G.setAdapter(ym3Var);
            nm3 nm3Var4 = this.U;
            nm3Var4.addView(nm3Var4.G);
        }
        if (!z) {
            om3Var.R = false;
            if (om3Var.y3() && this.U.s == 0) {
                i = 1;
            } else {
                i = 0;
            }
            fh9 N = this.U.a.N(i, false);
            if (N != null && N.a.getTop() >= this.U.a.getPaddingTop()) {
                f = 0.0f;
            } else {
                f = -om3Var.q3();
            }
            om3Var.X4(f);
        }
        this.U.a.H0();
        nm3 nm3Var5 = this.U;
        ym3 ym3Var2 = nm3Var5.H;
        ym3Var2.h = nm3Var5.s;
        ym3Var2.f();
        nm3 nm3Var6 = this.U;
        nm3Var6.d.N(nm3Var6.a, false);
        nm3 nm3Var7 = this.U;
        nm3Var7.d.H = true;
        nm3Var7.H.H = true;
        nm3Var7.c.H = false;
        om3Var.V4(true, true);
        om3Var.B3(this.T);
        this.U.d.f();
        this.U.H.f();
        float f2 = om3Var.O;
        if (z) {
            f2 = -f2;
        }
        nm3 nm3Var8 = this.U;
        nm3Var8.a.I1(nm3Var8.G, f2, false);
        this.U.a.setClipChildren(false);
        this.U.a.H0();
        om3Var.Z2();
        om3Var.r5();
    }

    @Override
    public final boolean getOccupyStatusbar() {
        a aVar;
        a aVar2;
        om3 om3Var = this.a0;
        aVar = ((e) om3Var).actionBar;
        if (aVar != null) {
            aVar2 = ((e) om3Var).actionBar;
            if (aVar2.getOccupyStatusBar()) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void setOpenProgress(float f) {
        boolean z;
        a aVar;
        a aVar2;
        km3 km3Var;
        a aVar3;
        a aVar4;
        a aVar5;
        a aVar6;
        float f2 = 0.0f;
        if (f > 0.0f) {
            z = true;
        } else {
            z = false;
        }
        if (this.T != z) {
            this.T = z;
        }
        om3 om3Var = this.a0;
        View view = om3Var.fragmentView;
        if (view != null) {
            view.invalidate();
        }
        aVar = ((e) om3Var).actionBar;
        if (aVar.getTitleTextView() != null) {
            aVar4 = ((e) om3Var).actionBar;
            aVar4.getTitleTextView().setAlpha(1.0f - f);
            aVar5 = ((e) om3Var).actionBar;
            if (aVar5.getTitleTextView().getAlpha() > 0.0f) {
                aVar6 = ((e) om3Var).actionBar;
                aVar6.getTitleTextView().setVisibility(0);
            }
        }
        aVar2 = ((e) om3Var).actionBar;
        if (aVar2.getBackButton() != null) {
            aVar3 = ((e) om3Var).actionBar;
            ImageView backButton = aVar3.getBackButton();
            if (f != 1.0f) {
                f2 = 1.0f;
            }
            backButton.setAlpha(f2);
        }
        if (om3Var.Y2 != 0 || om3Var.a3 != 0) {
            Paint paint = om3Var.h1;
            int i = eyb.X5;
            paint.setColor(hp2.f(f, om3Var.getThemedColor(i), om3Var.getThemedColor(i)));
        }
        nm3 nm3Var = this.U;
        if (nm3Var != null) {
            nm3Var.a.setOpenRightFragmentProgress(f);
        }
        om3Var.Y2();
        om3Var.d3();
        om3Var.Q2();
        om3Var.a3();
        nm3 nm3Var2 = om3Var.f0[0];
        if (nm3Var2 != null && (km3Var = nm3Var2.a) != null) {
            km3Var.requestLayout();
        }
        View view2 = om3Var.fragmentView;
        if (view2 != null) {
            view2.invalidate();
        }
    }
}
