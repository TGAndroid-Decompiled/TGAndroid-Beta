package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.view.View;
import android.widget.ImageView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class pk3 extends rt9 {
    public boolean T;
    public wl3 U;
    public final ql3 V;
    public final Context W;
    public final xl3 a0;

    public pk3(xl3 xl3Var, Context context, ql3 ql3Var, Context context2) {
        super(context);
        this.a0 = xl3Var;
        this.V = ql3Var;
        this.W = context2;
        this.e = 0.0f;
        this.n = new io((int[]) null);
        this.N = true;
    }

    @Override
    public final void d(boolean z) {
        wl3 wl3Var = this.U;
        wl3Var.c.G = true;
        wl3Var.d.N(this.U.a, c());
        wl3 wl3Var2 = this.U;
        wl3Var2.d.H = false;
        wl3Var2.H.H = false;
        xl3 xl3Var = this.a0;
        xl3Var.U4(false, true);
        this.U.a.setClipChildren(true);
        this.U.a.invalidate();
        this.U.d.f();
        this.U.H.f();
        this.U.a.I1(null, 0.0f, z);
        xl3Var.E = false;
        this.V.requestLayout();
        if (!c()) {
            xl3Var.R = true;
            if (xl3Var.O != 0.0f) {
                xl3Var.S = true;
            }
            View view = xl3Var.fragmentView;
            if (view != null) {
                view.invalidate();
            }
        }
        el3 el3Var = xl3Var.D0;
        if (el3Var != null) {
            el3Var.S();
        }
        xl3Var.s5(false, true);
        xl3Var.Y2();
        xl3Var.q5();
    }

    @Override
    public final void e(boolean z) {
        int i;
        float f;
        t25 t25Var;
        int i2;
        xl3 xl3Var = this.a0;
        xl3Var.E = true;
        xl3Var.F = z;
        this.V.requestLayout();
        wl3 wl3Var = xl3Var.f0[0];
        this.U = wl3Var;
        if (wl3Var.G == null) {
            wl3Var.G = new ce9(this.W, null);
            t25Var = ((e) xl3Var).glassEngine;
            t25Var.b(this.U.G);
            this.U.G.setLayoutManager(new ok3(this, this.U));
            wl3 wl3Var2 = this.U;
            int i3 = this.U.s;
            int i4 = xl3Var.Y2;
            boolean z2 = xl3Var.n2;
            ArrayList arrayList = xl3Var.K2;
            i2 = ((e) xl3Var).currentAccount;
            wl3Var2.H = new im3(xl3Var, this.W, i3, i4, z2, arrayList, i2, xl3Var.H);
            wl3 wl3Var3 = this.U;
            im3 im3Var = wl3Var3.H;
            im3Var.T = true;
            wl3Var3.G.setAdapter(im3Var);
            wl3 wl3Var4 = this.U;
            wl3Var4.addView(wl3Var4.G);
        }
        if (!z) {
            xl3Var.R = false;
            if (xl3Var.x3() && this.U.s == 0) {
                i = 1;
            } else {
                i = 0;
            }
            ef9 M = this.U.a.M(i, false);
            if (M != null && M.a.getTop() >= this.U.a.getPaddingTop()) {
                f = 0.0f;
            } else {
                f = -xl3Var.p3();
            }
            xl3Var.W4(f);
        }
        this.U.a.G0();
        wl3 wl3Var5 = this.U;
        im3 im3Var2 = wl3Var5.H;
        im3Var2.h = wl3Var5.s;
        im3Var2.f();
        wl3 wl3Var6 = this.U;
        wl3Var6.d.N(wl3Var6.a, false);
        wl3 wl3Var7 = this.U;
        wl3Var7.d.H = true;
        wl3Var7.H.H = true;
        wl3Var7.c.H = false;
        xl3Var.U4(true, true);
        xl3Var.A3(this.T);
        this.U.d.f();
        this.U.H.f();
        float f2 = xl3Var.O;
        if (z) {
            f2 = -f2;
        }
        wl3 wl3Var8 = this.U;
        wl3Var8.a.I1(wl3Var8.G, f2, false);
        this.U.a.setClipChildren(false);
        this.U.a.G0();
        xl3Var.Y2();
        xl3Var.q5();
    }

    @Override
    public final boolean getOccupyStatusbar() {
        a aVar;
        a aVar2;
        xl3 xl3Var = this.a0;
        aVar = ((e) xl3Var).actionBar;
        if (aVar != null) {
            aVar2 = ((e) xl3Var).actionBar;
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
        tl3 tl3Var;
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
        xl3 xl3Var = this.a0;
        View view = xl3Var.fragmentView;
        if (view != null) {
            view.invalidate();
        }
        aVar = ((e) xl3Var).actionBar;
        if (aVar.getTitleTextView() != null) {
            aVar4 = ((e) xl3Var).actionBar;
            aVar4.getTitleTextView().setAlpha(1.0f - f);
            aVar5 = ((e) xl3Var).actionBar;
            if (aVar5.getTitleTextView().getAlpha() > 0.0f) {
                aVar6 = ((e) xl3Var).actionBar;
                aVar6.getTitleTextView().setVisibility(0);
            }
        }
        aVar2 = ((e) xl3Var).actionBar;
        if (aVar2.getBackButton() != null) {
            aVar3 = ((e) xl3Var).actionBar;
            ImageView backButton = aVar3.getBackButton();
            if (f != 1.0f) {
                f2 = 1.0f;
            }
            backButton.setAlpha(f2);
        }
        if (xl3Var.Y2 != 0 || xl3Var.a3 != 0) {
            Paint paint = xl3Var.h1;
            int i = svb.d6;
            paint.setColor(qo2.f(f, xl3Var.getThemedColor(i), xl3Var.getThemedColor(i)));
        }
        wl3 wl3Var = this.U;
        if (wl3Var != null) {
            wl3Var.a.setOpenRightFragmentProgress(f);
        }
        xl3Var.X2();
        xl3Var.c3();
        xl3Var.P2();
        xl3Var.Z2();
        wl3 wl3Var2 = xl3Var.f0[0];
        if (wl3Var2 != null && (tl3Var = wl3Var2.a) != null) {
            tl3Var.requestLayout();
        }
        View view2 = xl3Var.fragmentView;
        if (view2 != null) {
            view2.invalidate();
        }
    }
}
