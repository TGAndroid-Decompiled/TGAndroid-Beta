package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.view.View;
import android.widget.ImageView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class sj3 extends jp9 {
    public boolean T;
    public al3 U;
    public final uk3 V;
    public final Context W;
    public final bl3 a0;

    public sj3(bl3 bl3Var, Context context, uk3 uk3Var, Context context2) {
        super(context);
        this.a0 = bl3Var;
        this.V = uk3Var;
        this.W = context2;
        this.e = 0.0f;
        this.n = new qo((int[]) null);
        this.N = true;
    }

    @Override
    public final void d(boolean z) {
        al3 al3Var = this.U;
        al3Var.c.G = true;
        al3Var.d.N(this.U.a, c());
        al3 al3Var2 = this.U;
        al3Var2.d.H = false;
        al3Var2.H.H = false;
        bl3 bl3Var = this.a0;
        bl3Var.U4(false, true);
        this.U.a.setClipChildren(true);
        this.U.a.invalidate();
        this.U.d.f();
        this.U.H.f();
        this.U.a.D1(null, 0.0f, z);
        bl3Var.E = false;
        this.V.requestLayout();
        if (!c()) {
            bl3Var.R = true;
            if (bl3Var.O != 0.0f) {
                bl3Var.S = true;
            }
            View view = bl3Var.fragmentView;
            if (view != null) {
                view.invalidate();
            }
        }
        hk3 hk3Var = bl3Var.D0;
        if (hk3Var != null) {
            hk3Var.T();
        }
        bl3Var.s5(false, true);
        bl3Var.Z2();
        bl3Var.q5();
    }

    @Override
    public final void e(boolean z) {
        int i;
        float f;
        o05 o05Var;
        int i2;
        bl3 bl3Var = this.a0;
        bl3Var.E = true;
        bl3Var.F = z;
        this.V.requestLayout();
        al3 al3Var = bl3Var.f0[0];
        this.U = al3Var;
        if (al3Var.G == null) {
            al3Var.G = new u99(this.W, null);
            o05Var = ((e) bl3Var).glassEngine;
            o05Var.b(this.U.G);
            this.U.G.setLayoutManager(new rj3(this, this.U));
            al3 al3Var2 = this.U;
            int i3 = this.U.s;
            int i4 = bl3Var.Y2;
            boolean z2 = bl3Var.n2;
            ArrayList arrayList = bl3Var.K2;
            i2 = ((e) bl3Var).currentAccount;
            al3Var2.H = new ml3(bl3Var, this.W, i3, i4, z2, arrayList, i2, bl3Var.H);
            al3 al3Var3 = this.U;
            ml3 ml3Var = al3Var3.H;
            ml3Var.T = true;
            al3Var3.G.setAdapter(ml3Var);
            al3 al3Var4 = this.U;
            al3Var4.addView(al3Var4.G);
        }
        if (!z) {
            bl3Var.R = false;
            if (bl3Var.y3() && this.U.s == 0) {
                i = 1;
            } else {
                i = 0;
            }
            xa9 M = this.U.a.M(i, false);
            if (M != null && M.a.getTop() >= this.U.a.getPaddingTop()) {
                f = 0.0f;
            } else {
                f = -bl3Var.q3();
            }
            bl3Var.W4(f);
        }
        this.U.a.E0();
        al3 al3Var5 = this.U;
        ml3 ml3Var2 = al3Var5.H;
        ml3Var2.h = al3Var5.s;
        ml3Var2.f();
        al3 al3Var6 = this.U;
        al3Var6.d.N(al3Var6.a, false);
        al3 al3Var7 = this.U;
        al3Var7.d.H = true;
        al3Var7.H.H = true;
        al3Var7.c.H = false;
        bl3Var.U4(true, true);
        bl3Var.B3(this.T);
        this.U.d.f();
        this.U.H.f();
        float f2 = bl3Var.O;
        if (z) {
            f2 = -f2;
        }
        al3 al3Var8 = this.U;
        al3Var8.a.D1(al3Var8.G, f2, false);
        this.U.a.setClipChildren(false);
        this.U.a.E0();
        bl3Var.Z2();
        bl3Var.q5();
    }

    @Override
    public final boolean getOccupyStatusbar() {
        a aVar;
        a aVar2;
        bl3 bl3Var = this.a0;
        aVar = ((e) bl3Var).actionBar;
        if (aVar != null) {
            aVar2 = ((e) bl3Var).actionBar;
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
        xk3 xk3Var;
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
        bl3 bl3Var = this.a0;
        View view = bl3Var.fragmentView;
        if (view != null) {
            view.invalidate();
        }
        aVar = ((e) bl3Var).actionBar;
        if (aVar.getTitleTextView() != null) {
            aVar4 = ((e) bl3Var).actionBar;
            aVar4.getTitleTextView().setAlpha(1.0f - f);
            aVar5 = ((e) bl3Var).actionBar;
            if (aVar5.getTitleTextView().getAlpha() > 0.0f) {
                aVar6 = ((e) bl3Var).actionBar;
                aVar6.getTitleTextView().setVisibility(0);
            }
        }
        aVar2 = ((e) bl3Var).actionBar;
        if (aVar2.getBackButton() != null) {
            aVar3 = ((e) bl3Var).actionBar;
            ImageView backButton = aVar3.getBackButton();
            if (f != 1.0f) {
                f2 = 1.0f;
            }
            backButton.setAlpha(f2);
        }
        if (bl3Var.Y2 != 0 || bl3Var.a3 != 0) {
            Paint paint = bl3Var.h1;
            int i = brb.d6;
            paint.setColor(co2.f(f, bl3Var.getThemedColor(i), bl3Var.getThemedColor(i)));
        }
        al3 al3Var = this.U;
        if (al3Var != null) {
            al3Var.a.setOpenRightFragmentProgress(f);
        }
        bl3Var.Y2();
        bl3Var.d3();
        bl3Var.Q2();
        bl3Var.a3();
        al3 al3Var2 = bl3Var.f0[0];
        if (al3Var2 != null && (xk3Var = al3Var2.a) != null) {
            xk3Var.requestLayout();
        }
        View view2 = bl3Var.fragmentView;
        if (view2 != null) {
            view2.invalidate();
        }
    }
}
