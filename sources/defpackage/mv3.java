package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MotionEvent;
public final class mv3 extends fv3 {
    public Drawable f2;
    public final int g2;
    public final tv3 h2;

    public mv3(tv3 tv3Var, Context context, vsb vsbVar, int i) {
        super(context, vsbVar);
        this.h2 = tv3Var;
        this.g2 = i;
        this.f2 = null;
    }

    @Override
    public final void G(int i, int i2) {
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
        tv3 tv3Var = this.h2;
        if (tv3Var.a()) {
            if (tv3Var.L == 3) {
                z = true;
            } else {
                z = false;
            }
            ov1.D6(menu, null, z, true, true, true);
            return;
        }
        tv3Var.j(actionMode, menu);
    }

    @Override
    public final void onFocusChanged(boolean z, int i, Rect rect) {
        boolean z2;
        super.onFocusChanged(z, i, rect);
        tv3 tv3Var = this.h2;
        sv3 sv3Var = tv3Var.Q;
        if (sv3Var != null) {
            if (z && ((j22) ((oed) sv3Var).a).G) {
                z2 = true;
            } else {
                z2 = false;
            }
            tv3Var.w = z2;
            if (!z) {
                tv3Var.e();
            }
        }
    }

    @Override
    public final void onSelectionChanged(int i, int i2) {
        boolean z;
        super.onSelectionChanged(i, i2);
        tv3 tv3Var = this.h2;
        of9 of9Var = tv3Var.c;
        if (of9Var != null) {
            boolean z2 = false;
            if (i2 != i) {
                z = true;
            } else {
                z = false;
            }
            if (tv3Var.a() && z) {
                z8f.b();
                z2 = true;
            }
            if (tv3Var.n != z2) {
                tv3Var.n = z2;
                if (z2) {
                    this.f2 = of9Var.d;
                    of9Var.a(2131232124, true);
                    return;
                }
                of9Var.b(this.f2, true);
                this.f2 = null;
            }
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int i;
        nv3 nv3Var;
        tv3 tv3Var = this.h2;
        if (tv3Var.e && motionEvent.getAction() == 0) {
            tv3Var.x();
            if (tv3Var.y && (nv3Var = tv3Var.d) != null) {
                nv3Var.r(false);
                tv3Var.y = false;
                tv3Var.m(true);
                gl.F3(this);
            } else {
                if (gl.D) {
                    i = 0;
                } else {
                    i = 2;
                }
                tv3Var.B(i);
            }
            tv3Var.z();
        }
        if (motionEvent.getAction() == 0) {
            boolean isFocused = isFocused();
            requestFocus();
            if (!gl.F3(this)) {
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
            zd4.g(e, true);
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
