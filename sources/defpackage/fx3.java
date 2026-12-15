package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MotionEvent;
public final class fx3 extends yw3 {
    public Drawable f2;
    public final int g2;
    public final mx3 h2;

    public fx3(mx3 mx3Var, Context context, ayb aybVar, int i) {
        super(context, aybVar);
        this.h2 = mx3Var;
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
        mx3 mx3Var = this.h2;
        if (mx3Var.a()) {
            if (mx3Var.L == 3) {
                z = true;
            } else {
                z = false;
            }
            gw1.D6(menu, null, z, true, true, true);
            return;
        }
        mx3Var.j(actionMode, menu);
    }

    @Override
    public final void onFocusChanged(boolean z, int i, Rect rect) {
        boolean z2;
        super.onFocusChanged(z, i, rect);
        mx3 mx3Var = this.h2;
        lx3 lx3Var = mx3Var.Q;
        if (lx3Var != null) {
            if (z && ((b32) ((ckd) lx3Var).a).G) {
                z2 = true;
            } else {
                z2 = false;
            }
            mx3Var.w = z2;
            if (!z) {
                mx3Var.e();
            }
        }
    }

    @Override
    public final void onSelectionChanged(int i, int i2) {
        boolean z;
        super.onSelectionChanged(i, i2);
        mx3 mx3Var = this.h2;
        yj9 yj9Var = mx3Var.c;
        if (yj9Var != null) {
            boolean z2 = false;
            if (i2 != i) {
                z = true;
            } else {
                z = false;
            }
            if (mx3Var.a() && z) {
                tef.b();
                z2 = true;
            }
            if (mx3Var.n != z2) {
                mx3Var.n = z2;
                if (z2) {
                    this.f2 = yj9Var.d;
                    yj9Var.a(2131232126, true);
                    return;
                }
                yj9Var.b(this.f2, true);
                this.f2 = null;
            }
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int i;
        gx3 gx3Var;
        mx3 mx3Var = this.h2;
        if (mx3Var.e && motionEvent.getAction() == 0) {
            mx3Var.x();
            if (mx3Var.y && (gx3Var = mx3Var.d) != null) {
                gx3Var.r(false);
                mx3Var.y = false;
                mx3Var.m(true);
                bm.H3(this);
            } else {
                if (bm.D) {
                    i = 0;
                } else {
                    i = 2;
                }
                mx3Var.B(i);
            }
            mx3Var.z();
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
            cg4.g(e, true);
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
