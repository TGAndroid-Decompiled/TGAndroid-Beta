package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.view.View;
import android.widget.ImageView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class kk3 extends bs9 {
    public boolean T;
    public rl3 U;
    public final ll3 V;
    public final Context W;
    public final sl3 a0;

    public kk3(sl3 sl3Var, Context context, ll3 ll3Var, Context context2) {
        super(context);
        this.a0 = sl3Var;
        this.V = ll3Var;
        this.W = context2;
        this.e = 0.0f;
        this.n = new co((int[]) null);
        this.N = true;
    }

    @Override
    public final void d(boolean z) {
        rl3 rl3Var = this.U;
        rl3Var.c.G = true;
        rl3Var.d.N(this.U.a, c());
        rl3 rl3Var2 = this.U;
        rl3Var2.d.H = false;
        rl3Var2.H.H = false;
        sl3 sl3Var = this.a0;
        sl3Var.U4(false, true);
        this.U.a.setClipChildren(true);
        this.U.a.invalidate();
        this.U.d.f();
        this.U.H.f();
        this.U.a.I1(null, 0.0f, z);
        sl3Var.E = false;
        this.V.requestLayout();
        if (!c()) {
            sl3Var.R = true;
            if (sl3Var.O != 0.0f) {
                sl3Var.S = true;
            }
            View view = sl3Var.fragmentView;
            if (view != null) {
                view.invalidate();
            }
        }
        zk3 zk3Var = sl3Var.D0;
        if (zk3Var != null) {
            zk3Var.R();
        }
        sl3Var.s5(false, true);
        sl3Var.Z2();
        sl3Var.q5();
    }

    @Override
    public final void e(boolean z) {
        int i;
        float f;
        f25 f25Var;
        int i2;
        sl3 sl3Var = this.a0;
        sl3Var.E = true;
        sl3Var.F = z;
        this.V.requestLayout();
        rl3 rl3Var = sl3Var.f0[0];
        this.U = rl3Var;
        if (rl3Var.G == null) {
            rl3Var.G = new mc9(this.W, null);
            f25Var = ((e) sl3Var).glassEngine;
            f25Var.b(this.U.G);
            this.U.G.setLayoutManager(new jk3(this, this.U));
            rl3 rl3Var2 = this.U;
            int i3 = this.U.s;
            int i4 = sl3Var.Y2;
            boolean z2 = sl3Var.n2;
            ArrayList arrayList = sl3Var.K2;
            i2 = ((e) sl3Var).currentAccount;
            rl3Var2.H = new dm3(sl3Var, this.W, i3, i4, z2, arrayList, i2, sl3Var.H);
            rl3 rl3Var3 = this.U;
            dm3 dm3Var = rl3Var3.H;
            dm3Var.T = true;
            rl3Var3.G.setAdapter(dm3Var);
            rl3 rl3Var4 = this.U;
            rl3Var4.addView(rl3Var4.G);
        }
        if (!z) {
            sl3Var.R = false;
            if (sl3Var.y3() && this.U.s == 0) {
                i = 1;
            } else {
                i = 0;
            }
            pd9 M = this.U.a.M(i, false);
            if (M != null && M.a.getTop() >= this.U.a.getPaddingTop()) {
                f = 0.0f;
            } else {
                f = -sl3Var.q3();
            }
            sl3Var.W4(f);
        }
        this.U.a.G0();
        rl3 rl3Var5 = this.U;
        dm3 dm3Var2 = rl3Var5.H;
        dm3Var2.h = rl3Var5.s;
        dm3Var2.f();
        rl3 rl3Var6 = this.U;
        rl3Var6.d.N(rl3Var6.a, false);
        rl3 rl3Var7 = this.U;
        rl3Var7.d.H = true;
        rl3Var7.H.H = true;
        rl3Var7.c.H = false;
        sl3Var.U4(true, true);
        sl3Var.B3(this.T);
        this.U.d.f();
        this.U.H.f();
        float f2 = sl3Var.O;
        if (z) {
            f2 = -f2;
        }
        rl3 rl3Var8 = this.U;
        rl3Var8.a.I1(rl3Var8.G, f2, false);
        this.U.a.setClipChildren(false);
        this.U.a.G0();
        sl3Var.Z2();
        sl3Var.q5();
    }

    @Override
    public final boolean getOccupyStatusbar() {
        a aVar;
        a aVar2;
        sl3 sl3Var = this.a0;
        aVar = ((e) sl3Var).actionBar;
        if (aVar != null) {
            aVar2 = ((e) sl3Var).actionBar;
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
        ol3 ol3Var;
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
        sl3 sl3Var = this.a0;
        View view = sl3Var.fragmentView;
        if (view != null) {
            view.invalidate();
        }
        aVar = ((e) sl3Var).actionBar;
        if (aVar.getTitleTextView() != null) {
            aVar4 = ((e) sl3Var).actionBar;
            aVar4.getTitleTextView().setAlpha(1.0f - f);
            aVar5 = ((e) sl3Var).actionBar;
            if (aVar5.getTitleTextView().getAlpha() > 0.0f) {
                aVar6 = ((e) sl3Var).actionBar;
                aVar6.getTitleTextView().setVisibility(0);
            }
        }
        aVar2 = ((e) sl3Var).actionBar;
        if (aVar2.getBackButton() != null) {
            aVar3 = ((e) sl3Var).actionBar;
            ImageView backButton = aVar3.getBackButton();
            if (f != 1.0f) {
                f2 = 1.0f;
            }
            backButton.setAlpha(f2);
        }
        if (sl3Var.Y2 != 0 || sl3Var.a3 != 0) {
            Paint paint = sl3Var.h1;
            int i = wtb.d6;
            paint.setColor(mo2.f(f, sl3Var.getThemedColor(i), sl3Var.getThemedColor(i)));
        }
        rl3 rl3Var = this.U;
        if (rl3Var != null) {
            rl3Var.a.setOpenRightFragmentProgress(f);
        }
        sl3Var.Y2();
        sl3Var.d3();
        sl3Var.Q2();
        sl3Var.a3();
        rl3 rl3Var2 = sl3Var.f0[0];
        if (rl3Var2 != null && (ol3Var = rl3Var2.a) != null) {
            ol3Var.requestLayout();
        }
        View view2 = sl3Var.fragmentView;
        if (view2 != null) {
            view2.invalidate();
        }
    }
}
