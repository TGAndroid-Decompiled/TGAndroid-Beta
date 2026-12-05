package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.view.View;
import android.widget.ImageView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class jk3 extends gt9 {
    public boolean T;
    public ql3 U;
    public final kl3 V;
    public final Context W;
    public final rl3 a0;

    public jk3(rl3 rl3Var, Context context, kl3 kl3Var, Context context2) {
        super(context);
        this.a0 = rl3Var;
        this.V = kl3Var;
        this.W = context2;
        this.e = 0.0f;
        this.n = new co((int[]) null);
        this.N = true;
    }

    @Override
    public final void d(boolean z) {
        ql3 ql3Var = this.U;
        ql3Var.c.G = true;
        ql3Var.d.N(this.U.a, c());
        ql3 ql3Var2 = this.U;
        ql3Var2.d.H = false;
        ql3Var2.H.H = false;
        rl3 rl3Var = this.a0;
        rl3Var.U4(false, true);
        this.U.a.setClipChildren(true);
        this.U.a.invalidate();
        this.U.d.f();
        this.U.H.f();
        this.U.a.H1(null, 0.0f, z);
        rl3Var.E = false;
        this.V.requestLayout();
        if (!c()) {
            rl3Var.R = true;
            if (rl3Var.O != 0.0f) {
                rl3Var.S = true;
            }
            View view = rl3Var.fragmentView;
            if (view != null) {
                view.invalidate();
            }
        }
        yk3 yk3Var = rl3Var.D0;
        if (yk3Var != null) {
            yk3Var.R();
        }
        rl3Var.s5(false, true);
        rl3Var.Z2();
        rl3Var.q5();
    }

    @Override
    public final void e(boolean z) {
        int i;
        float f;
        n25 n25Var;
        int i2;
        rl3 rl3Var = this.a0;
        rl3Var.E = true;
        rl3Var.F = z;
        this.V.requestLayout();
        ql3 ql3Var = rl3Var.f0[0];
        this.U = ql3Var;
        if (ql3Var.G == null) {
            ql3Var.G = new td9(this.W, null);
            n25Var = ((e) rl3Var).glassEngine;
            n25Var.b(this.U.G);
            this.U.G.setLayoutManager(new ik3(this, this.U));
            ql3 ql3Var2 = this.U;
            int i3 = this.U.s;
            int i4 = rl3Var.Y2;
            boolean z2 = rl3Var.n2;
            ArrayList arrayList = rl3Var.K2;
            i2 = ((e) rl3Var).currentAccount;
            ql3Var2.H = new cm3(rl3Var, this.W, i3, i4, z2, arrayList, i2, rl3Var.H);
            ql3 ql3Var3 = this.U;
            cm3 cm3Var = ql3Var3.H;
            cm3Var.T = true;
            ql3Var3.G.setAdapter(cm3Var);
            ql3 ql3Var4 = this.U;
            ql3Var4.addView(ql3Var4.G);
        }
        if (!z) {
            rl3Var.R = false;
            if (rl3Var.y3() && this.U.s == 0) {
                i = 1;
            } else {
                i = 0;
            }
            ue9 M = this.U.a.M(i, false);
            if (M != null && M.a.getTop() >= this.U.a.getPaddingTop()) {
                f = 0.0f;
            } else {
                f = -rl3Var.q3();
            }
            rl3Var.W4(f);
        }
        this.U.a.G0();
        ql3 ql3Var5 = this.U;
        cm3 cm3Var2 = ql3Var5.H;
        cm3Var2.h = ql3Var5.s;
        cm3Var2.f();
        ql3 ql3Var6 = this.U;
        ql3Var6.d.N(ql3Var6.a, false);
        ql3 ql3Var7 = this.U;
        ql3Var7.d.H = true;
        ql3Var7.H.H = true;
        ql3Var7.c.H = false;
        rl3Var.U4(true, true);
        rl3Var.B3(this.T);
        this.U.d.f();
        this.U.H.f();
        float f2 = rl3Var.O;
        if (z) {
            f2 = -f2;
        }
        ql3 ql3Var8 = this.U;
        ql3Var8.a.H1(ql3Var8.G, f2, false);
        this.U.a.setClipChildren(false);
        this.U.a.G0();
        rl3Var.Z2();
        rl3Var.q5();
    }

    @Override
    public final boolean getOccupyStatusbar() {
        a aVar;
        a aVar2;
        rl3 rl3Var = this.a0;
        aVar = ((e) rl3Var).actionBar;
        if (aVar != null) {
            aVar2 = ((e) rl3Var).actionBar;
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
        nl3 nl3Var;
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
        rl3 rl3Var = this.a0;
        View view = rl3Var.fragmentView;
        if (view != null) {
            view.invalidate();
        }
        aVar = ((e) rl3Var).actionBar;
        if (aVar.getTitleTextView() != null) {
            aVar4 = ((e) rl3Var).actionBar;
            aVar4.getTitleTextView().setAlpha(1.0f - f);
            aVar5 = ((e) rl3Var).actionBar;
            if (aVar5.getTitleTextView().getAlpha() > 0.0f) {
                aVar6 = ((e) rl3Var).actionBar;
                aVar6.getTitleTextView().setVisibility(0);
            }
        }
        aVar2 = ((e) rl3Var).actionBar;
        if (aVar2.getBackButton() != null) {
            aVar3 = ((e) rl3Var).actionBar;
            ImageView backButton = aVar3.getBackButton();
            if (f != 1.0f) {
                f2 = 1.0f;
            }
            backButton.setAlpha(f2);
        }
        if (rl3Var.Y2 != 0 || rl3Var.a3 != 0) {
            Paint paint = rl3Var.h1;
            int i = lvb.d6;
            paint.setColor(mo2.f(f, rl3Var.getThemedColor(i), rl3Var.getThemedColor(i)));
        }
        ql3 ql3Var = this.U;
        if (ql3Var != null) {
            ql3Var.a.setOpenRightFragmentProgress(f);
        }
        rl3Var.Y2();
        rl3Var.d3();
        rl3Var.Q2();
        rl3Var.a3();
        ql3 ql3Var2 = rl3Var.f0[0];
        if (ql3Var2 != null && (nl3Var = ql3Var2.a) != null) {
            nl3Var.requestLayout();
        }
        View view2 = rl3Var.fragmentView;
        if (view2 != null) {
            view2.invalidate();
        }
    }
}
