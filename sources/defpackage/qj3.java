package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.view.View;
import android.widget.ImageView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class qj3 extends hr9 {
    public boolean T;
    public xk3 U;
    public final rk3 V;
    public final Context W;
    public final yk3 a0;

    public qj3(yk3 yk3Var, Context context, rk3 rk3Var, Context context2) {
        super(context);
        this.a0 = yk3Var;
        this.V = rk3Var;
        this.W = context2;
        this.e = 0.0f;
        this.n = new on((int[]) null);
        this.N = true;
    }

    @Override
    public final void d(boolean z) {
        xk3 xk3Var = this.U;
        xk3Var.c.G = true;
        xk3Var.d.N(this.U.a, c());
        xk3 xk3Var2 = this.U;
        xk3Var2.d.H = false;
        xk3Var2.H.H = false;
        yk3 yk3Var = this.a0;
        yk3Var.T4(false, true);
        this.U.a.setClipChildren(true);
        this.U.a.invalidate();
        this.U.d.f();
        this.U.H.f();
        this.U.a.H1(null, 0.0f, z);
        yk3Var.E = false;
        this.V.requestLayout();
        if (!c()) {
            yk3Var.R = true;
            if (yk3Var.O != 0.0f) {
                yk3Var.S = true;
            }
            View view = yk3Var.fragmentView;
            if (view != null) {
                view.invalidate();
            }
        }
        fk3 fk3Var = yk3Var.D0;
        if (fk3Var != null) {
            fk3Var.S();
        }
        yk3Var.r5(false, true);
        yk3Var.Y2();
        yk3Var.p5();
    }

    @Override
    public final void e(boolean z) {
        int i;
        float f;
        j15 j15Var;
        int i2;
        yk3 yk3Var = this.a0;
        yk3Var.E = true;
        yk3Var.F = z;
        this.V.requestLayout();
        xk3 xk3Var = yk3Var.f0[0];
        this.U = xk3Var;
        if (xk3Var.G == null) {
            xk3Var.G = new qb9(this.W, null);
            j15Var = ((e) yk3Var).glassEngine;
            j15Var.b(this.U.G);
            this.U.G.setLayoutManager(new pj3(this, this.U));
            xk3 xk3Var2 = this.U;
            int i3 = this.U.s;
            int i4 = yk3Var.Y2;
            boolean z2 = yk3Var.n2;
            ArrayList arrayList = yk3Var.K2;
            i2 = ((e) yk3Var).currentAccount;
            xk3Var2.H = new jl3(yk3Var, this.W, i3, i4, z2, arrayList, i2, yk3Var.H);
            xk3 xk3Var3 = this.U;
            jl3 jl3Var = xk3Var3.H;
            jl3Var.T = true;
            xk3Var3.G.setAdapter(jl3Var);
            xk3 xk3Var4 = this.U;
            xk3Var4.addView(xk3Var4.G);
        }
        if (!z) {
            yk3Var.R = false;
            if (yk3Var.x3() && this.U.s == 0) {
                i = 1;
            } else {
                i = 0;
            }
            vc9 M = this.U.a.M(i, false);
            if (M != null && M.a.getTop() >= this.U.a.getPaddingTop()) {
                f = 0.0f;
            } else {
                f = -yk3Var.p3();
            }
            yk3Var.V4(f);
        }
        this.U.a.G0();
        xk3 xk3Var5 = this.U;
        jl3 jl3Var2 = xk3Var5.H;
        jl3Var2.h = xk3Var5.s;
        jl3Var2.f();
        xk3 xk3Var6 = this.U;
        xk3Var6.d.N(xk3Var6.a, false);
        xk3 xk3Var7 = this.U;
        xk3Var7.d.H = true;
        xk3Var7.H.H = true;
        xk3Var7.c.H = false;
        yk3Var.T4(true, true);
        yk3Var.A3(this.T);
        this.U.d.f();
        this.U.H.f();
        float f2 = yk3Var.O;
        if (z) {
            f2 = -f2;
        }
        xk3 xk3Var8 = this.U;
        xk3Var8.a.H1(xk3Var8.G, f2, false);
        this.U.a.setClipChildren(false);
        this.U.a.G0();
        yk3Var.Y2();
        yk3Var.p5();
    }

    @Override
    public final boolean getOccupyStatusbar() {
        a aVar;
        a aVar2;
        yk3 yk3Var = this.a0;
        aVar = ((e) yk3Var).actionBar;
        if (aVar != null) {
            aVar2 = ((e) yk3Var).actionBar;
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
        uk3 uk3Var;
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
        yk3 yk3Var = this.a0;
        View view = yk3Var.fragmentView;
        if (view != null) {
            view.invalidate();
        }
        aVar = ((e) yk3Var).actionBar;
        if (aVar.getTitleTextView() != null) {
            aVar4 = ((e) yk3Var).actionBar;
            aVar4.getTitleTextView().setAlpha(1.0f - f);
            aVar5 = ((e) yk3Var).actionBar;
            if (aVar5.getTitleTextView().getAlpha() > 0.0f) {
                aVar6 = ((e) yk3Var).actionBar;
                aVar6.getTitleTextView().setVisibility(0);
            }
        }
        aVar2 = ((e) yk3Var).actionBar;
        if (aVar2.getBackButton() != null) {
            aVar3 = ((e) yk3Var).actionBar;
            ImageView backButton = aVar3.getBackButton();
            if (f != 1.0f) {
                f2 = 1.0f;
            }
            backButton.setAlpha(f2);
        }
        if (yk3Var.Y2 != 0 || yk3Var.a3 != 0) {
            Paint paint = yk3Var.h1;
            int i = zsb.d6;
            paint.setColor(yn2.f(f, yk3Var.getThemedColor(i), yk3Var.getThemedColor(i)));
        }
        xk3 xk3Var = this.U;
        if (xk3Var != null) {
            xk3Var.a.setOpenRightFragmentProgress(f);
        }
        yk3Var.X2();
        yk3Var.c3();
        yk3Var.P2();
        yk3Var.Z2();
        xk3 xk3Var2 = yk3Var.f0[0];
        if (xk3Var2 != null && (uk3Var = xk3Var2.a) != null) {
            uk3Var.requestLayout();
        }
        View view2 = yk3Var.fragmentView;
        if (view2 != null) {
            view2.invalidate();
        }
    }
}
