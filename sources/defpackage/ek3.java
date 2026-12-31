package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.view.View;
import android.widget.ImageView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class ek3 extends jq9 {
    public boolean W;
    public il3 a0;
    public final cl3 b0;
    public final Context c0;
    public final jl3 d0;

    public ek3(jl3 jl3Var, Context context, cl3 cl3Var, Context context2) {
        super(context);
        this.d0 = jl3Var;
        this.b0 = cl3Var;
        this.c0 = context2;
        this.e = 0.0f;
        this.n = new ep((int[]) null);
        this.Q = true;
    }

    @Override
    public final void d(boolean z) {
        il3 il3Var = this.a0;
        il3Var.c.G = true;
        il3Var.d.N(this.a0.a, c());
        il3 il3Var2 = this.a0;
        il3Var2.d.K = false;
        il3Var2.K.K = false;
        jl3 jl3Var = this.d0;
        jl3Var.c5(false, true);
        this.a0.a.setClipChildren(true);
        this.a0.a.invalidate();
        this.a0.d.f();
        this.a0.K.f();
        this.a0.a.K1(null, 0.0f, z);
        jl3Var.H = false;
        this.b0.requestLayout();
        if (!c()) {
            jl3Var.U = true;
            if (jl3Var.R != 0.0f) {
                jl3Var.V = true;
            }
            View view = jl3Var.fragmentView;
            if (view != null) {
                view.invalidate();
            }
        }
        sk3 sk3Var = jl3Var.G0;
        if (sk3Var != null) {
            sk3Var.S();
        }
        jl3Var.C5(false, true);
        jl3Var.g3();
        jl3Var.A5();
    }

    @Override
    public final void e(boolean z) {
        int i;
        float f;
        j35 j35Var;
        int i2;
        jl3 jl3Var = this.d0;
        jl3Var.H = true;
        jl3Var.I = z;
        this.b0.requestLayout();
        il3 il3Var = jl3Var.i0[0];
        this.a0 = il3Var;
        if (il3Var.J == null) {
            il3Var.J = new rb9(this.c0, null);
            j35Var = ((e) jl3Var).glassEngine;
            j35Var.b(this.a0.J);
            this.a0.J.setLayoutManager(new dk3(this, this.a0));
            il3 il3Var2 = this.a0;
            int i3 = this.a0.s;
            int i4 = jl3Var.b3;
            boolean z2 = jl3Var.q2;
            ArrayList arrayList = jl3Var.N2;
            i2 = ((e) jl3Var).currentAccount;
            il3Var2.K = new ul3(jl3Var, this.c0, i3, i4, z2, arrayList, i2, jl3Var.K);
            il3 il3Var3 = this.a0;
            ul3 ul3Var = il3Var3.K;
            ul3Var.W = true;
            il3Var3.J.setAdapter(ul3Var);
            il3 il3Var4 = this.a0;
            il3Var4.addView(il3Var4.J);
        }
        if (!z) {
            jl3Var.U = false;
            if (jl3Var.F3() && this.a0.s == 0) {
                i = 1;
            } else {
                i = 0;
            }
            rc9 O = this.a0.a.O(i, false);
            if (O != null && O.a.getTop() >= this.a0.a.getPaddingTop()) {
                f = 0.0f;
            } else {
                f = -jl3Var.x3();
            }
            jl3Var.f5(f);
        }
        this.a0.a.I0();
        il3 il3Var5 = this.a0;
        ul3 ul3Var2 = il3Var5.K;
        ul3Var2.h = il3Var5.s;
        ul3Var2.f();
        il3 il3Var6 = this.a0;
        il3Var6.d.N(il3Var6.a, false);
        il3 il3Var7 = this.a0;
        il3Var7.d.K = true;
        il3Var7.K.K = true;
        il3Var7.c.H = false;
        jl3Var.c5(true, true);
        jl3Var.I3(this.W);
        this.a0.d.f();
        this.a0.K.f();
        float f2 = jl3Var.R;
        if (z) {
            f2 = -f2;
        }
        il3 il3Var8 = this.a0;
        il3Var8.a.K1(il3Var8.J, f2, false);
        this.a0.a.setClipChildren(false);
        this.a0.a.I0();
        jl3Var.g3();
        jl3Var.A5();
    }

    @Override
    public final boolean getOccupyStatusbar() {
        a aVar;
        a aVar2;
        jl3 jl3Var = this.d0;
        aVar = ((e) jl3Var).actionBar;
        if (aVar != null) {
            aVar2 = ((e) jl3Var).actionBar;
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
        fl3 fl3Var;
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
        jl3 jl3Var = this.d0;
        View view = jl3Var.fragmentView;
        if (view != null) {
            view.invalidate();
        }
        aVar = ((e) jl3Var).actionBar;
        if (aVar.getTitleTextView() != null) {
            aVar4 = ((e) jl3Var).actionBar;
            aVar4.getTitleTextView().setAlpha(1.0f - f);
            aVar5 = ((e) jl3Var).actionBar;
            if (aVar5.getTitleTextView().getAlpha() > 0.0f) {
                aVar6 = ((e) jl3Var).actionBar;
                aVar6.getTitleTextView().setVisibility(0);
            }
        }
        aVar2 = ((e) jl3Var).actionBar;
        if (aVar2.getBackButton() != null) {
            aVar3 = ((e) jl3Var).actionBar;
            ImageView backButton = aVar3.getBackButton();
            if (f != 1.0f) {
                f2 = 1.0f;
            }
            backButton.setAlpha(f2);
        }
        if (jl3Var.b3 != 0 || jl3Var.d3 != 0) {
            Paint paint = jl3Var.k1;
            int i = ave.X5;
            paint.setColor(en2.f(f, jl3Var.getThemedColor(i), jl3Var.getThemedColor(i)));
        }
        il3 il3Var = this.a0;
        if (il3Var != null) {
            il3Var.a.setOpenRightFragmentProgress(f);
        }
        jl3Var.f3();
        jl3Var.k3();
        jl3Var.X2();
        jl3Var.h3();
        il3 il3Var2 = jl3Var.i0[0];
        if (il3Var2 != null && (fl3Var = il3Var2.a) != null) {
            fl3Var.requestLayout();
        }
        View view2 = jl3Var.fragmentView;
        if (view2 != null) {
            view2.invalidate();
        }
    }
}
