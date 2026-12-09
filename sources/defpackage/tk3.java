package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.view.View;
import android.widget.ImageView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class tk3 extends nu9 {
    public boolean T;
    public am3 U;
    public final ul3 V;
    public final Context W;
    public final bm3 a0;

    public tk3(bm3 bm3Var, Context context, ul3 ul3Var, Context context2) {
        super(context);
        this.a0 = bm3Var;
        this.V = ul3Var;
        this.W = context2;
        this.e = 0.0f;
        this.n = new po((int[]) null);
        this.N = true;
    }

    @Override
    public final void d(boolean z) {
        am3 am3Var = this.U;
        am3Var.c.G = true;
        am3Var.d.N(this.U.a, c());
        am3 am3Var2 = this.U;
        am3Var2.d.H = false;
        am3Var2.H.H = false;
        bm3 bm3Var = this.a0;
        bm3Var.U4(false, true);
        this.U.a.setClipChildren(true);
        this.U.a.invalidate();
        this.U.d.f();
        this.U.H.f();
        this.U.a.I1(null, 0.0f, z);
        bm3Var.E = false;
        this.V.requestLayout();
        if (!c()) {
            bm3Var.R = true;
            if (bm3Var.O != 0.0f) {
                bm3Var.S = true;
            }
            View view = bm3Var.fragmentView;
            if (view != null) {
                view.invalidate();
            }
        }
        il3 il3Var = bm3Var.D0;
        if (il3Var != null) {
            il3Var.S();
        }
        bm3Var.s5(false, true);
        bm3Var.Y2();
        bm3Var.q5();
    }

    @Override
    public final void e(boolean z) {
        int i;
        float f;
        y35 y35Var;
        int i2;
        bm3 bm3Var = this.a0;
        bm3Var.E = true;
        bm3Var.F = z;
        this.V.requestLayout();
        am3 am3Var = bm3Var.f0[0];
        this.U = am3Var;
        if (am3Var.G == null) {
            am3Var.G = new hf9(this.W, null);
            y35Var = ((e) bm3Var).glassEngine;
            y35Var.b(this.U.G);
            this.U.G.setLayoutManager(new sk3(this, this.U));
            am3 am3Var2 = this.U;
            int i3 = this.U.s;
            int i4 = bm3Var.Y2;
            boolean z2 = bm3Var.n2;
            ArrayList arrayList = bm3Var.K2;
            i2 = ((e) bm3Var).currentAccount;
            am3Var2.H = new mm3(bm3Var, this.W, i3, i4, z2, arrayList, i2, bm3Var.H);
            am3 am3Var3 = this.U;
            mm3 mm3Var = am3Var3.H;
            mm3Var.T = true;
            am3Var3.G.setAdapter(mm3Var);
            am3 am3Var4 = this.U;
            am3Var4.addView(am3Var4.G);
        }
        if (!z) {
            bm3Var.R = false;
            if (bm3Var.x3() && this.U.s == 0) {
                i = 1;
            } else {
                i = 0;
            }
            ig9 M = this.U.a.M(i, false);
            if (M != null && M.a.getTop() >= this.U.a.getPaddingTop()) {
                f = 0.0f;
            } else {
                f = -bm3Var.p3();
            }
            bm3Var.W4(f);
        }
        this.U.a.G0();
        am3 am3Var5 = this.U;
        mm3 mm3Var2 = am3Var5.H;
        mm3Var2.h = am3Var5.s;
        mm3Var2.f();
        am3 am3Var6 = this.U;
        am3Var6.d.N(am3Var6.a, false);
        am3 am3Var7 = this.U;
        am3Var7.d.H = true;
        am3Var7.H.H = true;
        am3Var7.c.H = false;
        bm3Var.U4(true, true);
        bm3Var.A3(this.T);
        this.U.d.f();
        this.U.H.f();
        float f2 = bm3Var.O;
        if (z) {
            f2 = -f2;
        }
        am3 am3Var8 = this.U;
        am3Var8.a.I1(am3Var8.G, f2, false);
        this.U.a.setClipChildren(false);
        this.U.a.G0();
        bm3Var.Y2();
        bm3Var.q5();
    }

    @Override
    public final boolean getOccupyStatusbar() {
        a aVar;
        a aVar2;
        bm3 bm3Var = this.a0;
        aVar = ((e) bm3Var).actionBar;
        if (aVar != null) {
            aVar2 = ((e) bm3Var).actionBar;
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
        xl3 xl3Var;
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
        bm3 bm3Var = this.a0;
        View view = bm3Var.fragmentView;
        if (view != null) {
            view.invalidate();
        }
        aVar = ((e) bm3Var).actionBar;
        if (aVar.getTitleTextView() != null) {
            aVar4 = ((e) bm3Var).actionBar;
            aVar4.getTitleTextView().setAlpha(1.0f - f);
            aVar5 = ((e) bm3Var).actionBar;
            if (aVar5.getTitleTextView().getAlpha() > 0.0f) {
                aVar6 = ((e) bm3Var).actionBar;
                aVar6.getTitleTextView().setVisibility(0);
            }
        }
        aVar2 = ((e) bm3Var).actionBar;
        if (aVar2.getBackButton() != null) {
            aVar3 = ((e) bm3Var).actionBar;
            ImageView backButton = aVar3.getBackButton();
            if (f != 1.0f) {
                f2 = 1.0f;
            }
            backButton.setAlpha(f2);
        }
        if (bm3Var.Y2 != 0 || bm3Var.a3 != 0) {
            Paint paint = bm3Var.h1;
            int i = nwb.d6;
            paint.setColor(vo2.f(f, bm3Var.getThemedColor(i), bm3Var.getThemedColor(i)));
        }
        am3 am3Var = this.U;
        if (am3Var != null) {
            am3Var.a.setOpenRightFragmentProgress(f);
        }
        bm3Var.X2();
        bm3Var.c3();
        bm3Var.P2();
        bm3Var.Z2();
        am3 am3Var2 = bm3Var.f0[0];
        if (am3Var2 != null && (xl3Var = am3Var2.a) != null) {
            xl3Var.requestLayout();
        }
        View view2 = bm3Var.fragmentView;
        if (view2 != null) {
            view2.invalidate();
        }
    }
}
