package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.view.View;
import android.widget.ImageView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class sk3 extends eu9 {
    public boolean T;
    public zl3 U;
    public final tl3 V;
    public final Context W;
    public final am3 a0;

    public sk3(am3 am3Var, Context context, tl3 tl3Var, Context context2) {
        super(context);
        this.a0 = am3Var;
        this.V = tl3Var;
        this.W = context2;
        this.e = 0.0f;
        this.n = new po((int[]) null);
        this.N = true;
    }

    @Override
    public final void d(boolean z) {
        zl3 zl3Var = this.U;
        zl3Var.c.G = true;
        zl3Var.d.N(this.U.a, c());
        zl3 zl3Var2 = this.U;
        zl3Var2.d.H = false;
        zl3Var2.H.H = false;
        am3 am3Var = this.a0;
        am3Var.V4(false, true);
        this.U.a.setClipChildren(true);
        this.U.a.invalidate();
        this.U.d.f();
        this.U.H.f();
        this.U.a.I1(null, 0.0f, z);
        am3Var.E = false;
        this.V.requestLayout();
        if (!c()) {
            am3Var.R = true;
            if (am3Var.O != 0.0f) {
                am3Var.S = true;
            }
            View view = am3Var.fragmentView;
            if (view != null) {
                view.invalidate();
            }
        }
        hl3 hl3Var = am3Var.D0;
        if (hl3Var != null) {
            hl3Var.R();
        }
        am3Var.t5(false, true);
        am3Var.Z2();
        am3Var.r5();
    }

    @Override
    public final void e(boolean z) {
        int i;
        float f;
        y35 y35Var;
        int i2;
        am3 am3Var = this.a0;
        am3Var.E = true;
        am3Var.F = z;
        this.V.requestLayout();
        zl3 zl3Var = am3Var.f0[0];
        this.U = zl3Var;
        if (zl3Var.G == null) {
            zl3Var.G = new ye9(this.W, null);
            y35Var = ((e) am3Var).glassEngine;
            y35Var.b(this.U.G);
            this.U.G.setLayoutManager(new rk3(this, this.U));
            zl3 zl3Var2 = this.U;
            int i3 = this.U.s;
            int i4 = am3Var.Y2;
            boolean z2 = am3Var.n2;
            ArrayList arrayList = am3Var.K2;
            i2 = ((e) am3Var).currentAccount;
            zl3Var2.H = new lm3(am3Var, this.W, i3, i4, z2, arrayList, i2, am3Var.H);
            zl3 zl3Var3 = this.U;
            lm3 lm3Var = zl3Var3.H;
            lm3Var.T = true;
            zl3Var3.G.setAdapter(lm3Var);
            zl3 zl3Var4 = this.U;
            zl3Var4.addView(zl3Var4.G);
        }
        if (!z) {
            am3Var.R = false;
            if (am3Var.y3() && this.U.s == 0) {
                i = 1;
            } else {
                i = 0;
            }
            zf9 M = this.U.a.M(i, false);
            if (M != null && M.a.getTop() >= this.U.a.getPaddingTop()) {
                f = 0.0f;
            } else {
                f = -am3Var.q3();
            }
            am3Var.X4(f);
        }
        this.U.a.G0();
        zl3 zl3Var5 = this.U;
        lm3 lm3Var2 = zl3Var5.H;
        lm3Var2.h = zl3Var5.s;
        lm3Var2.f();
        zl3 zl3Var6 = this.U;
        zl3Var6.d.N(zl3Var6.a, false);
        zl3 zl3Var7 = this.U;
        zl3Var7.d.H = true;
        zl3Var7.H.H = true;
        zl3Var7.c.H = false;
        am3Var.V4(true, true);
        am3Var.B3(this.T);
        this.U.d.f();
        this.U.H.f();
        float f2 = am3Var.O;
        if (z) {
            f2 = -f2;
        }
        zl3 zl3Var8 = this.U;
        zl3Var8.a.I1(zl3Var8.G, f2, false);
        this.U.a.setClipChildren(false);
        this.U.a.G0();
        am3Var.Z2();
        am3Var.r5();
    }

    @Override
    public final boolean getOccupyStatusbar() {
        a aVar;
        a aVar2;
        am3 am3Var = this.a0;
        aVar = ((e) am3Var).actionBar;
        if (aVar != null) {
            aVar2 = ((e) am3Var).actionBar;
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
        wl3 wl3Var;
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
        am3 am3Var = this.a0;
        View view = am3Var.fragmentView;
        if (view != null) {
            view.invalidate();
        }
        aVar = ((e) am3Var).actionBar;
        if (aVar.getTitleTextView() != null) {
            aVar4 = ((e) am3Var).actionBar;
            aVar4.getTitleTextView().setAlpha(1.0f - f);
            aVar5 = ((e) am3Var).actionBar;
            if (aVar5.getTitleTextView().getAlpha() > 0.0f) {
                aVar6 = ((e) am3Var).actionBar;
                aVar6.getTitleTextView().setVisibility(0);
            }
        }
        aVar2 = ((e) am3Var).actionBar;
        if (aVar2.getBackButton() != null) {
            aVar3 = ((e) am3Var).actionBar;
            ImageView backButton = aVar3.getBackButton();
            if (f != 1.0f) {
                f2 = 1.0f;
            }
            backButton.setAlpha(f2);
        }
        if (am3Var.Y2 != 0 || am3Var.a3 != 0) {
            Paint paint = am3Var.h1;
            int i = jwb.d6;
            paint.setColor(vo2.f(f, am3Var.getThemedColor(i), am3Var.getThemedColor(i)));
        }
        zl3 zl3Var = this.U;
        if (zl3Var != null) {
            zl3Var.a.setOpenRightFragmentProgress(f);
        }
        am3Var.Y2();
        am3Var.d3();
        am3Var.Q2();
        am3Var.a3();
        zl3 zl3Var2 = am3Var.f0[0];
        if (zl3Var2 != null && (wl3Var = zl3Var2.a) != null) {
            wl3Var.requestLayout();
        }
        View view2 = am3Var.fragmentView;
        if (view2 != null) {
            view2.invalidate();
        }
    }
}
