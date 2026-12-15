package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.view.View;
import android.widget.ImageView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class fl3 extends kv9 {
    public boolean T;
    public mm3 U;
    public final gm3 V;
    public final Context W;
    public final nm3 a0;

    public fl3(nm3 nm3Var, Context context, gm3 gm3Var, Context context2) {
        super(context);
        this.a0 = nm3Var;
        this.V = gm3Var;
        this.W = context2;
        this.e = 0.0f;
        this.n = new qo((int[]) null);
        this.N = true;
    }

    @Override
    public final void d(boolean z) {
        mm3 mm3Var = this.U;
        mm3Var.c.G = true;
        mm3Var.d.N(this.U.a, c());
        mm3 mm3Var2 = this.U;
        mm3Var2.d.H = false;
        mm3Var2.H.H = false;
        nm3 nm3Var = this.a0;
        nm3Var.V4(false, true);
        this.U.a.setClipChildren(true);
        this.U.a.invalidate();
        this.U.d.f();
        this.U.H.f();
        this.U.a.I1(null, 0.0f, z);
        nm3Var.E = false;
        this.V.requestLayout();
        if (!c()) {
            nm3Var.R = true;
            if (nm3Var.O != 0.0f) {
                nm3Var.S = true;
            }
            View view = nm3Var.fragmentView;
            if (view != null) {
                view.invalidate();
            }
        }
        ul3 ul3Var = nm3Var.D0;
        if (ul3Var != null) {
            ul3Var.S();
        }
        nm3Var.t5(false, true);
        nm3Var.Z2();
        nm3Var.r5();
    }

    @Override
    public final void e(boolean z) {
        int i;
        float f;
        j45 j45Var;
        int i2;
        nm3 nm3Var = this.a0;
        nm3Var.E = true;
        nm3Var.F = z;
        this.V.requestLayout();
        mm3 mm3Var = nm3Var.f0[0];
        this.U = mm3Var;
        if (mm3Var.G == null) {
            mm3Var.G = new ag9(this.W, null);
            j45Var = ((e) nm3Var).glassEngine;
            j45Var.b(this.U.G);
            this.U.G.setLayoutManager(new el3(this, this.U));
            mm3 mm3Var2 = this.U;
            int i3 = this.U.s;
            int i4 = nm3Var.Y2;
            boolean z2 = nm3Var.n2;
            ArrayList arrayList = nm3Var.K2;
            i2 = ((e) nm3Var).currentAccount;
            mm3Var2.H = new ym3(nm3Var, this.W, i3, i4, z2, arrayList, i2, nm3Var.H);
            mm3 mm3Var3 = this.U;
            ym3 ym3Var = mm3Var3.H;
            ym3Var.T = true;
            mm3Var3.G.setAdapter(ym3Var);
            mm3 mm3Var4 = this.U;
            mm3Var4.addView(mm3Var4.G);
        }
        if (!z) {
            nm3Var.R = false;
            if (nm3Var.y3() && this.U.s == 0) {
                i = 1;
            } else {
                i = 0;
            }
            bh9 N = this.U.a.N(i, false);
            if (N != null && N.a.getTop() >= this.U.a.getPaddingTop()) {
                f = 0.0f;
            } else {
                f = -nm3Var.q3();
            }
            nm3Var.X4(f);
        }
        this.U.a.H0();
        mm3 mm3Var5 = this.U;
        ym3 ym3Var2 = mm3Var5.H;
        ym3Var2.h = mm3Var5.s;
        ym3Var2.f();
        mm3 mm3Var6 = this.U;
        mm3Var6.d.N(mm3Var6.a, false);
        mm3 mm3Var7 = this.U;
        mm3Var7.d.H = true;
        mm3Var7.H.H = true;
        mm3Var7.c.H = false;
        nm3Var.V4(true, true);
        nm3Var.B3(this.T);
        this.U.d.f();
        this.U.H.f();
        float f2 = nm3Var.O;
        if (z) {
            f2 = -f2;
        }
        mm3 mm3Var8 = this.U;
        mm3Var8.a.I1(mm3Var8.G, f2, false);
        this.U.a.setClipChildren(false);
        this.U.a.H0();
        nm3Var.Z2();
        nm3Var.r5();
    }

    @Override
    public final boolean getOccupyStatusbar() {
        a aVar;
        a aVar2;
        nm3 nm3Var = this.a0;
        aVar = ((e) nm3Var).actionBar;
        if (aVar != null) {
            aVar2 = ((e) nm3Var).actionBar;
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
        jm3 jm3Var;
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
        nm3 nm3Var = this.a0;
        View view = nm3Var.fragmentView;
        if (view != null) {
            view.invalidate();
        }
        aVar = ((e) nm3Var).actionBar;
        if (aVar.getTitleTextView() != null) {
            aVar4 = ((e) nm3Var).actionBar;
            aVar4.getTitleTextView().setAlpha(1.0f - f);
            aVar5 = ((e) nm3Var).actionBar;
            if (aVar5.getTitleTextView().getAlpha() > 0.0f) {
                aVar6 = ((e) nm3Var).actionBar;
                aVar6.getTitleTextView().setVisibility(0);
            }
        }
        aVar2 = ((e) nm3Var).actionBar;
        if (aVar2.getBackButton() != null) {
            aVar3 = ((e) nm3Var).actionBar;
            ImageView backButton = aVar3.getBackButton();
            if (f != 1.0f) {
                f2 = 1.0f;
            }
            backButton.setAlpha(f2);
        }
        if (nm3Var.Y2 != 0 || nm3Var.a3 != 0) {
            Paint paint = nm3Var.h1;
            int i = vxb.X5;
            paint.setColor(hp2.f(f, nm3Var.getThemedColor(i), nm3Var.getThemedColor(i)));
        }
        mm3 mm3Var = this.U;
        if (mm3Var != null) {
            mm3Var.a.setOpenRightFragmentProgress(f);
        }
        nm3Var.Y2();
        nm3Var.d3();
        nm3Var.Q2();
        nm3Var.a3();
        mm3 mm3Var2 = nm3Var.f0[0];
        if (mm3Var2 != null && (jm3Var = mm3Var2.a) != null) {
            jm3Var.requestLayout();
        }
        View view2 = nm3Var.fragmentView;
        if (view2 != null) {
            view2.invalidate();
        }
    }
}
