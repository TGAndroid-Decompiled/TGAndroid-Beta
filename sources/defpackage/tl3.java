package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.view.View;
import android.widget.ImageView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class tl3 extends ou9 {
    public boolean W;
    public ym3 a0;
    public final sm3 b0;
    public final Context c0;
    public final zm3 d0;

    public tl3(zm3 zm3Var, Context context, sm3 sm3Var, Context context2) {
        super(context);
        this.d0 = zm3Var;
        this.b0 = sm3Var;
        this.c0 = context2;
        this.e = 0.0f;
        this.n = new cp((int[]) null);
        this.Q = true;
    }

    @Override
    public final void d(boolean z) {
        ym3 ym3Var = this.a0;
        ym3Var.c.G = true;
        ym3Var.d.N(this.a0.a, c());
        ym3 ym3Var2 = this.a0;
        ym3Var2.d.K = false;
        ym3Var2.K.K = false;
        zm3 zm3Var = this.d0;
        zm3Var.c5(false, true);
        this.a0.a.setClipChildren(true);
        this.a0.a.invalidate();
        this.a0.d.f();
        this.a0.K.f();
        this.a0.a.K1(null, 0.0f, z);
        zm3Var.H = false;
        this.b0.requestLayout();
        if (!c()) {
            zm3Var.U = true;
            if (zm3Var.R != 0.0f) {
                zm3Var.V = true;
            }
            View view = zm3Var.fragmentView;
            if (view != null) {
                view.invalidate();
            }
        }
        hm3 hm3Var = zm3Var.G0;
        if (hm3Var != null) {
            hm3Var.S();
        }
        zm3Var.A5(false, true);
        zm3Var.g3();
        zm3Var.y5();
    }

    @Override
    public final void e(boolean z) {
        int i;
        float f;
        c65 c65Var;
        int i2;
        zm3 zm3Var = this.d0;
        zm3Var.H = true;
        zm3Var.I = z;
        this.b0.requestLayout();
        ym3 ym3Var = zm3Var.i0[0];
        this.a0 = ym3Var;
        if (ym3Var.J == null) {
            ym3Var.J = new kf9(this.c0, null);
            c65Var = ((e) zm3Var).glassEngine;
            c65Var.b(this.a0.J);
            this.a0.J.setLayoutManager(new sl3(this, this.a0));
            ym3 ym3Var2 = this.a0;
            int i3 = this.a0.s;
            int i4 = zm3Var.b3;
            boolean z2 = zm3Var.q2;
            ArrayList arrayList = zm3Var.N2;
            i2 = ((e) zm3Var).currentAccount;
            ym3Var2.K = new kn3(zm3Var, this.c0, i3, i4, z2, arrayList, i2, zm3Var.K);
            ym3 ym3Var3 = this.a0;
            kn3 kn3Var = ym3Var3.K;
            kn3Var.W = true;
            ym3Var3.J.setAdapter(kn3Var);
            ym3 ym3Var4 = this.a0;
            ym3Var4.addView(ym3Var4.J);
        }
        if (!z) {
            zm3Var.U = false;
            if (zm3Var.F3() && this.a0.s == 0) {
                i = 1;
            } else {
                i = 0;
            }
            kg9 O = this.a0.a.O(i, false);
            if (O != null && O.a.getTop() >= this.a0.a.getPaddingTop()) {
                f = 0.0f;
            } else {
                f = -zm3Var.x3();
            }
            zm3Var.e5(f);
        }
        this.a0.a.I0();
        ym3 ym3Var5 = this.a0;
        kn3 kn3Var2 = ym3Var5.K;
        kn3Var2.h = ym3Var5.s;
        kn3Var2.f();
        ym3 ym3Var6 = this.a0;
        ym3Var6.d.N(ym3Var6.a, false);
        ym3 ym3Var7 = this.a0;
        ym3Var7.d.K = true;
        ym3Var7.K.K = true;
        ym3Var7.c.H = false;
        zm3Var.c5(true, true);
        zm3Var.I3(this.W);
        this.a0.d.f();
        this.a0.K.f();
        float f2 = zm3Var.R;
        if (z) {
            f2 = -f2;
        }
        ym3 ym3Var8 = this.a0;
        ym3Var8.a.K1(ym3Var8.J, f2, false);
        this.a0.a.setClipChildren(false);
        this.a0.a.I0();
        zm3Var.g3();
        zm3Var.y5();
    }

    @Override
    public final boolean getOccupyStatusbar() {
        a aVar;
        a aVar2;
        zm3 zm3Var = this.d0;
        aVar = ((e) zm3Var).actionBar;
        if (aVar != null) {
            aVar2 = ((e) zm3Var).actionBar;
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
        vm3 vm3Var;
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
        if (this.W != z) {
            this.W = z;
        }
        zm3 zm3Var = this.d0;
        View view = zm3Var.fragmentView;
        if (view != null) {
            view.invalidate();
        }
        aVar = ((e) zm3Var).actionBar;
        if (aVar.getTitleTextView() != null) {
            aVar4 = ((e) zm3Var).actionBar;
            aVar4.getTitleTextView().setAlpha(1.0f - f);
            aVar5 = ((e) zm3Var).actionBar;
            if (aVar5.getTitleTextView().getAlpha() > 0.0f) {
                aVar6 = ((e) zm3Var).actionBar;
                aVar6.getTitleTextView().setVisibility(0);
            }
        }
        aVar2 = ((e) zm3Var).actionBar;
        if (aVar2.getBackButton() != null) {
            aVar3 = ((e) zm3Var).actionBar;
            ImageView backButton = aVar3.getBackButton();
            if (f != 1.0f) {
                f2 = 1.0f;
            }
            backButton.setAlpha(f2);
        }
        if (zm3Var.b3 != 0 || zm3Var.d3 != 0) {
            Paint paint = zm3Var.k1;
            int i = aje.X5;
            paint.setColor(ro2.f(f, zm3Var.getThemedColor(i), zm3Var.getThemedColor(i)));
        }
        ym3 ym3Var = this.a0;
        if (ym3Var != null) {
            ym3Var.a.setOpenRightFragmentProgress(f);
        }
        zm3Var.f3();
        zm3Var.k3();
        zm3Var.X2();
        zm3Var.h3();
        ym3 ym3Var2 = zm3Var.i0[0];
        if (ym3Var2 != null && (vm3Var = ym3Var2.a) != null) {
            vm3Var.requestLayout();
        }
        View view2 = zm3Var.fragmentView;
        if (view2 != null) {
            view2.invalidate();
        }
    }
}
