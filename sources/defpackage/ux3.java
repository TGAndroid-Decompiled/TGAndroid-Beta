package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MotionEvent;
public final class ux3 extends ox3 {
    public Drawable i2;
    public final int j2;
    public final ay3 k2;

    public ux3(ay3 ay3Var, Context context, ule uleVar, int i) {
        super(context, uleVar);
        this.k2 = ay3Var;
        this.j2 = i;
        this.i2 = null;
    }

    @Override
    public final void H(int i, int i2) {
        this.k2.t(i, i2);
    }

    @Override
    public final int e() {
        return this.k2.i();
    }

    @Override
    public final int getActionModeStyle() {
        int i = this.j2;
        if (i == 2 || i == 3) {
            return 2;
        }
        return super.getActionModeStyle();
    }

    @Override
    public final void o(ActionMode actionMode, Menu menu) {
        boolean z;
        ay3 ay3Var = this.k2;
        if (ay3Var.a()) {
            if (ay3Var.O == 3) {
                z = true;
            } else {
                z = false;
            }
            yv1.M6(menu, null, z, true, true, true);
            return;
        }
        ay3Var.j(actionMode, menu);
    }

    @Override
    public final void onFocusChanged(boolean z, int i, Rect rect) {
        boolean z2;
        super.onFocusChanged(z, i, rect);
        ay3 ay3Var = this.k2;
        zx3 zx3Var = ay3Var.T;
        if (zx3Var != null) {
            if (z && ((w22) ((kq6) zx3Var).b).J) {
                z2 = true;
            } else {
                z2 = false;
            }
            ay3Var.w = z2;
            if (!z) {
                ay3Var.e();
            }
        }
    }

    @Override
    public final void onSelectionChanged(int i, int i2) {
        boolean z;
        super.onSelectionChanged(i, i2);
        ay3 ay3Var = this.k2;
        xk9 xk9Var = ay3Var.c;
        if (xk9Var != null) {
            boolean z2 = false;
            if (i2 != i) {
                z = true;
            } else {
                z = false;
            }
            if (ay3Var.a() && z) {
                n6i.b();
                z2 = true;
            }
            if (ay3Var.n != z2) {
                ay3Var.n = z2;
                if (z2) {
                    this.i2 = xk9Var.d;
                    xk9Var.a(2131232131, true);
                    return;
                }
                xk9Var.b(this.i2, true);
                this.i2 = null;
            }
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int i;
        vx3 vx3Var;
        ay3 ay3Var = this.k2;
        if (ay3Var.e && motionEvent.getAction() == 0) {
            ay3Var.x();
            if (ay3Var.y && (vx3Var = ay3Var.d) != null) {
                vx3Var.r(false);
                ay3Var.y = false;
                ay3Var.m(true);
                nm.J3(this);
            } else {
                if (nm.D) {
                    i = 0;
                } else {
                    i = 2;
                }
                ay3Var.B(i);
            }
            ay3Var.z();
        }
        if (motionEvent.getAction() == 0) {
            boolean isFocused = isFocused();
            requestFocus();
            if (!nm.J3(this)) {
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
            ug4.g(e, true);
            return false;
        }
    }

    @Override
    public final void scrollTo(int i, int i2) {
        if (this.k2.w(i2)) {
            super.scrollTo(i, i2);
        }
    }
}
