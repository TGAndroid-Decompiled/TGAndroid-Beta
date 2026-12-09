package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MotionEvent;
public final class rw3 extends jw3 {
    public Drawable f2;
    public final int g2;
    public final xw3 h2;

    public rw3(xw3 xw3Var, Context context, iwb iwbVar, int i) {
        super(context, iwbVar);
        this.h2 = xw3Var;
        this.g2 = i;
        this.f2 = null;
    }

    @Override
    public final void H(int i, int i2) {
        this.h2.t(i, i2);
    }

    @Override
    public final int e() {
        return this.h2.i();
    }

    @Override
    public final int getActionModeStyle() {
        int i = this.g2;
        if (i == 2 || i == 3) {
            return 2;
        }
        return super.getActionModeStyle();
    }

    @Override
    public final void o(ActionMode actionMode, Menu menu) {
        boolean z;
        xw3 xw3Var = this.h2;
        if (xw3Var.a()) {
            if (xw3Var.L == 3) {
                z = true;
            } else {
                z = false;
            }
            kw1.E6(menu, null, z, true, true, true);
            return;
        }
        xw3Var.j(actionMode, menu);
    }

    @Override
    public final void onFocusChanged(boolean z, int i, Rect rect) {
        boolean z2;
        super.onFocusChanged(z, i, rect);
        xw3 xw3Var = this.h2;
        ww3 ww3Var = xw3Var.Q;
        if (ww3Var != null) {
            if (z && ((f32) ((oo6) ww3Var).a).G) {
                z2 = true;
            } else {
                z2 = false;
            }
            xw3Var.w = z2;
            if (!z) {
                xw3Var.e();
            }
        }
    }

    @Override
    public final void onSelectionChanged(int i, int i2) {
        boolean z;
        super.onSelectionChanged(i, i2);
        xw3 xw3Var = this.h2;
        bj9 bj9Var = xw3Var.c;
        if (bj9Var != null) {
            boolean z2 = false;
            if (i2 != i) {
                z = true;
            } else {
                z = false;
            }
            if (xw3Var.a() && z) {
                vcf.b();
                z2 = true;
            }
            if (xw3Var.n != z2) {
                xw3Var.n = z2;
                if (z2) {
                    this.f2 = bj9Var.d;
                    bj9Var.a(2131232126, true);
                    return;
                }
                bj9Var.b(this.f2, true);
                this.f2 = null;
            }
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int i;
        sw3 sw3Var;
        xw3 xw3Var = this.h2;
        if (xw3Var.e && motionEvent.getAction() == 0) {
            xw3Var.x();
            if (xw3Var.y && (sw3Var = xw3Var.d) != null) {
                sw3Var.r(false);
                xw3Var.y = false;
                xw3Var.m(true);
                bm.H3(this);
            } else {
                if (bm.D) {
                    i = 0;
                } else {
                    i = 2;
                }
                xw3Var.B(i);
            }
            xw3Var.z();
        }
        if (motionEvent.getAction() == 0) {
            boolean isFocused = isFocused();
            requestFocus();
            if (!bm.H3(this)) {
                clearFocus();
                requestFocus();
            }
            if (!isFocused) {
                setSelection(getText().length());
            }
        }
        try {
            return super.onTouchEvent(motionEvent);
        } catch (Exception e) {
            mf4.g(e, true);
            return false;
        }
    }

    @Override
    public final void scrollTo(int i, int i2) {
        if (this.h2.w(i2)) {
            super.scrollTo(i, i2);
        }
    }
}
