package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MotionEvent;
public final class hw3 extends aw3 {
    public Drawable f2;
    public final int g2;
    public final ow3 h2;

    public hw3(ow3 ow3Var, Context context, stb stbVar, int i) {
        super(context, stbVar);
        this.h2 = ow3Var;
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
        ow3 ow3Var = this.h2;
        if (ow3Var.a()) {
            if (ow3Var.L == 3) {
                z = true;
            } else {
                z = false;
            }
            cw1.E6(menu, null, z, true, true, true);
            return;
        }
        ow3Var.j(actionMode, menu);
    }

    @Override
    public final void onFocusChanged(boolean z, int i, Rect rect) {
        boolean z2;
        super.onFocusChanged(z, i, rect);
        ow3 ow3Var = this.h2;
        nw3 nw3Var = ow3Var.Q;
        if (nw3Var != null) {
            if (z && ((x22) ((rfd) nw3Var).a).G) {
                z2 = true;
            } else {
                z2 = false;
            }
            ow3Var.w = z2;
            if (!z) {
                ow3Var.e();
            }
        }
    }

    @Override
    public final void onSelectionChanged(int i, int i2) {
        boolean z;
        super.onSelectionChanged(i, i2);
        ow3 ow3Var = this.h2;
        ig9 ig9Var = ow3Var.c;
        if (ig9Var != null) {
            boolean z2 = false;
            if (i2 != i) {
                z = true;
            } else {
                z = false;
            }
            if (ow3Var.a() && z) {
                caf.b();
                z2 = true;
            }
            if (ow3Var.n != z2) {
                ow3Var.n = z2;
                if (z2) {
                    this.f2 = ig9Var.d;
                    ig9Var.a(2131232124, true);
                    return;
                }
                ig9Var.b(this.f2, true);
                this.f2 = null;
            }
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int i;
        iw3 iw3Var;
        ow3 ow3Var = this.h2;
        if (ow3Var.e && motionEvent.getAction() == 0) {
            ow3Var.x();
            if (ow3Var.y && (iw3Var = ow3Var.d) != null) {
                iw3Var.r(false);
                ow3Var.y = false;
                ow3Var.m(true);
                pl.G3(this);
            } else {
                if (pl.D) {
                    i = 0;
                } else {
                    i = 2;
                }
                ow3Var.B(i);
            }
            ow3Var.z();
        }
        if (motionEvent.getAction() == 0) {
            boolean isFocused = isFocused();
            requestFocus();
            if (!pl.G3(this)) {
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
            ve4.g(e, true);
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
