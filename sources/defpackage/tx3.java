package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MotionEvent;
public final class tx3 extends nx3 {
    public Drawable i2;
    public final int j2;
    public final zx3 k2;

    public tx3(zx3 zx3Var, Context context, wie wieVar, int i) {
        super(context, wieVar);
        this.k2 = zx3Var;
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
        zx3 zx3Var = this.k2;
        if (zx3Var.a()) {
            if (zx3Var.O == 3) {
                z = true;
            } else {
                z = false;
            }
            yv1.M6(menu, null, z, true, true, true);
            return;
        }
        zx3Var.j(actionMode, menu);
    }

    @Override
    public final void onFocusChanged(boolean z, int i, Rect rect) {
        boolean z2;
        super.onFocusChanged(z, i, rect);
        zx3 zx3Var = this.k2;
        yx3 yx3Var = zx3Var.T;
        if (yx3Var != null) {
            if (z && ((v22) ((pp6) yx3Var).b).J) {
                z2 = true;
            } else {
                z2 = false;
            }
            zx3Var.w = z2;
            if (!z) {
                zx3Var.e();
            }
        }
    }

    @Override
    public final void onSelectionChanged(int i, int i2) {
        boolean z;
        super.onSelectionChanged(i, i2);
        zx3 zx3Var = this.k2;
        fj9 fj9Var = zx3Var.c;
        if (fj9Var != null) {
            boolean z2 = false;
            if (i2 != i) {
                z = true;
            } else {
                z = false;
            }
            if (zx3Var.a() && z) {
                v2i.b();
                z2 = true;
            }
            if (zx3Var.n != z2) {
                zx3Var.n = z2;
                if (z2) {
                    this.i2 = fj9Var.d;
                    fj9Var.a(2131232131, true);
                    return;
                }
                fj9Var.b(this.i2, true);
                this.i2 = null;
            }
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int i;
        ux3 ux3Var;
        zx3 zx3Var = this.k2;
        if (zx3Var.e && motionEvent.getAction() == 0) {
            zx3Var.x();
            if (zx3Var.y && (ux3Var = zx3Var.d) != null) {
                ux3Var.r(false);
                zx3Var.y = false;
                zx3Var.m(true);
                nm.J3(this);
            } else {
                if (nm.D) {
                    i = 0;
                } else {
                    i = 2;
                }
                zx3Var.B(i);
            }
            zx3Var.z();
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
            tg4.g(e, true);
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
