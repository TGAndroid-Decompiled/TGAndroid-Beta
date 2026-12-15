package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MotionEvent;
public final class ex3 extends xw3 {
    public Drawable f2;
    public final int g2;
    public final lx3 h2;

    public ex3(lx3 lx3Var, Context context, yxb yxbVar, int i) {
        super(context, yxbVar);
        this.h2 = lx3Var;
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
        lx3 lx3Var = this.h2;
        if (lx3Var.a()) {
            if (lx3Var.L == 3) {
                z = true;
            } else {
                z = false;
            }
            gw1.D6(menu, null, z, true, true, true);
            return;
        }
        lx3Var.j(actionMode, menu);
    }

    @Override
    public final void onFocusChanged(boolean z, int i, Rect rect) {
        boolean z2;
        super.onFocusChanged(z, i, rect);
        lx3 lx3Var = this.h2;
        kx3 kx3Var = lx3Var.Q;
        if (kx3Var != null) {
            if (z && ((b32) ((akd) kx3Var).a).G) {
                z2 = true;
            } else {
                z2 = false;
            }
            lx3Var.w = z2;
            if (!z) {
                lx3Var.e();
            }
        }
    }

    @Override
    public final void onSelectionChanged(int i, int i2) {
        boolean z;
        super.onSelectionChanged(i, i2);
        lx3 lx3Var = this.h2;
        xj9 xj9Var = lx3Var.c;
        if (xj9Var != null) {
            boolean z2 = false;
            if (i2 != i) {
                z = true;
            } else {
                z = false;
            }
            if (lx3Var.a() && z) {
                ref.b();
                z2 = true;
            }
            if (lx3Var.n != z2) {
                lx3Var.n = z2;
                if (z2) {
                    this.f2 = xj9Var.d;
                    xj9Var.a(2131232126, true);
                    return;
                }
                xj9Var.b(this.f2, true);
                this.f2 = null;
            }
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int i;
        fx3 fx3Var;
        lx3 lx3Var = this.h2;
        if (lx3Var.e && motionEvent.getAction() == 0) {
            lx3Var.x();
            if (lx3Var.y && (fx3Var = lx3Var.d) != null) {
                fx3Var.r(false);
                lx3Var.y = false;
                lx3Var.m(true);
                bm.H3(this);
            } else {
                if (bm.D) {
                    i = 0;
                } else {
                    i = 2;
                }
                lx3Var.B(i);
            }
            lx3Var.z();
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
            bg4.g(e, true);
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
