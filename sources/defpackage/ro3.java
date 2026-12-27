package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.view.View;
import android.widget.ImageView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class ro3 extends w3a {
    public boolean W;
    public yp3 a0;
    public final sp3 b0;
    public final Context c0;
    public final zp3 d0;

    public ro3(zp3 zp3Var, Context context, sp3 sp3Var, Context context2) {
        super(context);
        this.d0 = zp3Var;
        this.b0 = sp3Var;
        this.c0 = context2;
        this.e = 0.0f;
        this.n = new pp((int[]) null);
        this.Q = true;
    }

    @Override
    public final void d(boolean z) {
        yp3 yp3Var = this.a0;
        yp3Var.c.G = true;
        yp3Var.d.N(this.a0.a, c());
        yp3 yp3Var2 = this.a0;
        yp3Var2.d.K = false;
        yp3Var2.K.K = false;
        zp3 zp3Var = this.d0;
        zp3Var.c5(false, true);
        this.a0.a.setClipChildren(true);
        this.a0.a.invalidate();
        this.a0.d.f();
        this.a0.K.f();
        this.a0.a.K1(null, 0.0f, z);
        zp3Var.H = false;
        this.b0.requestLayout();
        if (!c()) {
            zp3Var.U = true;
            if (zp3Var.R != 0.0f) {
                zp3Var.V = true;
            }
            View view = zp3Var.fragmentView;
            if (view != null) {
                view.invalidate();
            }
        }
        gp3 gp3Var = zp3Var.G0;
        if (gp3Var != null) {
            gp3Var.S();
        }
        zp3Var.A5(false, true);
        zp3Var.g3();
        zp3Var.y5();
    }

    @Override
    public final void e(boolean z) {
        int i;
        float f;
        ea5 ea5Var;
        int i2;
        zp3 zp3Var = this.d0;
        zp3Var.H = true;
        zp3Var.I = z;
        this.b0.requestLayout();
        yp3 yp3Var = zp3Var.i0[0];
        this.a0 = yp3Var;
        if (yp3Var.J == null) {
            yp3Var.J = new oo9(this.c0, null);
            ea5Var = ((e) zp3Var).glassEngine;
            ea5Var.b(this.a0.J);
            this.a0.J.setLayoutManager(new qo3(this, this.a0));
            yp3 yp3Var2 = this.a0;
            int i3 = this.a0.s;
            int i4 = zp3Var.b3;
            boolean z2 = zp3Var.q2;
            ArrayList arrayList = zp3Var.N2;
            i2 = ((e) zp3Var).currentAccount;
            yp3Var2.K = new kq3(zp3Var, this.c0, i3, i4, z2, arrayList, i2, zp3Var.K);
            yp3 yp3Var3 = this.a0;
            kq3 kq3Var = yp3Var3.K;
            kq3Var.W = true;
            yp3Var3.J.setAdapter(kq3Var);
            yp3 yp3Var4 = this.a0;
            yp3Var4.addView(yp3Var4.J);
        }
        if (!z) {
            zp3Var.U = false;
            if (zp3Var.F3() && this.a0.s == 0) {
                i = 1;
            } else {
                i = 0;
            }
            pp9 O = this.a0.a.O(i, false);
            if (O != null && O.a.getTop() >= this.a0.a.getPaddingTop()) {
                f = 0.0f;
            } else {
                f = -zp3Var.x3();
            }
            zp3Var.e5(f);
        }
        this.a0.a.I0();
        yp3 yp3Var5 = this.a0;
        kq3 kq3Var2 = yp3Var5.K;
        kq3Var2.h = yp3Var5.s;
        kq3Var2.f();
        yp3 yp3Var6 = this.a0;
        yp3Var6.d.N(yp3Var6.a, false);
        yp3 yp3Var7 = this.a0;
        yp3Var7.d.K = true;
        yp3Var7.K.K = true;
        yp3Var7.c.H = false;
        zp3Var.c5(true, true);
        zp3Var.I3(this.W);
        this.a0.d.f();
        this.a0.K.f();
        float f2 = zp3Var.R;
        if (z) {
            f2 = -f2;
        }
        yp3 yp3Var8 = this.a0;
        yp3Var8.a.K1(yp3Var8.J, f2, false);
        this.a0.a.setClipChildren(false);
        this.a0.a.I0();
        zp3Var.g3();
        zp3Var.y5();
    }

    @Override
    public final boolean getOccupyStatusbar() {
        a aVar;
        a aVar2;
        zp3 zp3Var = this.d0;
        aVar = ((e) zp3Var).actionBar;
        if (aVar != null) {
            aVar2 = ((e) zp3Var).actionBar;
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
        vp3 vp3Var;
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
        zp3 zp3Var = this.d0;
        View view = zp3Var.fragmentView;
        if (view != null) {
            view.invalidate();
        }
        aVar = ((e) zp3Var).actionBar;
        if (aVar.getTitleTextView() != null) {
            aVar4 = ((e) zp3Var).actionBar;
            aVar4.getTitleTextView().setAlpha(1.0f - f);
            aVar5 = ((e) zp3Var).actionBar;
            if (aVar5.getTitleTextView().getAlpha() > 0.0f) {
                aVar6 = ((e) zp3Var).actionBar;
                aVar6.getTitleTextView().setVisibility(0);
            }
        }
        aVar2 = ((e) zp3Var).actionBar;
        if (aVar2.getBackButton() != null) {
            aVar3 = ((e) zp3Var).actionBar;
            ImageView backButton = aVar3.getBackButton();
            if (f != 1.0f) {
                f2 = 1.0f;
            }
            backButton.setAlpha(f2);
        }
        if (zp3Var.b3 != 0 || zp3Var.d3 != 0) {
            Paint paint = zp3Var.k1;
            int i = ord.X5;
            paint.setColor(gr2.f(f, zp3Var.getThemedColor(i), zp3Var.getThemedColor(i)));
        }
        yp3 yp3Var = this.a0;
        if (yp3Var != null) {
            yp3Var.a.setOpenRightFragmentProgress(f);
        }
        zp3Var.f3();
        zp3Var.k3();
        zp3Var.X2();
        zp3Var.h3();
        yp3 yp3Var2 = zp3Var.i0[0];
        if (yp3Var2 != null && (vp3Var = yp3Var2.a) != null) {
            vp3Var.requestLayout();
        }
        View view2 = zp3Var.fragmentView;
        if (view2 != null) {
            view2.invalidate();
        }
    }
}
