package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MotionEvent;
public final class hx3 extends zw3 {
    public Drawable f2;
    public final int g2;
    public final nx3 h2;

    public hx3(nx3 nx3Var, Context context, k0c k0cVar, int i) {
        super(context, k0cVar);
        this.h2 = nx3Var;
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
        nx3 nx3Var = this.h2;
        if (nx3Var.a()) {
            if (nx3Var.L == 3) {
                z = true;
            } else {
                z = false;
            }
            zv1.D6(menu, null, z, true, true, true);
            return;
        }
        nx3Var.j(actionMode, menu);
    }

    @Override
    public final void onFocusChanged(boolean z, int i, Rect rect) {
        boolean z2;
        super.onFocusChanged(z, i, rect);
        nx3 nx3Var = this.h2;
        mx3 mx3Var = nx3Var.Q;
        if (mx3Var != null) {
            if (z && ((u22) ((mnd) mx3Var).b).G) {
                z2 = true;
            } else {
                z2 = false;
            }
            nx3Var.w = z2;
            if (!z) {
                nx3Var.e();
            }
        }
    }

    @Override
    public final void onSelectionChanged(int i, int i2) {
        boolean z;
        super.onSelectionChanged(i, i2);
        nx3 nx3Var = this.h2;
        vl9 vl9Var = nx3Var.c;
        if (vl9Var != null) {
            boolean z2 = false;
            if (i2 != i) {
                z = true;
            } else {
                z = false;
            }
            if (nx3Var.a() && z) {
                aif.b();
                z2 = true;
            }
            if (nx3Var.n != z2) {
                nx3Var.n = z2;
                if (z2) {
                    this.f2 = vl9Var.d;
                    vl9Var.a(2131232130, true);
                    return;
                }
                vl9Var.b(this.f2, true);
                this.f2 = null;
            }
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int i;
        ix3 ix3Var;
        nx3 nx3Var = this.h2;
        if (nx3Var.e && motionEvent.getAction() == 0) {
            nx3Var.x();
            if (nx3Var.y && (ix3Var = nx3Var.d) != null) {
                ix3Var.r(false);
                nx3Var.y = false;
                nx3Var.m(true);
                bm.I3(this);
            } else {
                if (bm.D) {
                    i = 0;
                } else {
                    i = 2;
                }
                nx3Var.B(i);
            }
            nx3Var.z();
        }
        if (motionEvent.getAction() == 0) {
            boolean isFocused = isFocused();
            requestFocus();
            if (!bm.I3(this)) {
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
            zf4.g(e, true);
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
