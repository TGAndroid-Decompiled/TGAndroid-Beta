package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MotionEvent;
public final class nv3 extends gv3 {
    public Drawable f2;
    public final int g2;
    public final uv3 h2;

    public nv3(uv3 uv3Var, Context context, ysb ysbVar, int i) {
        super(context, ysbVar);
        this.h2 = uv3Var;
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
        uv3 uv3Var = this.h2;
        if (uv3Var.a()) {
            if (uv3Var.L == 3) {
                z = true;
            } else {
                z = false;
            }
            ov1.D6(menu, null, z, true, true, true);
            return;
        }
        uv3Var.j(actionMode, menu);
    }

    @Override
    public final void onFocusChanged(boolean z, int i, Rect rect) {
        boolean z2;
        super.onFocusChanged(z, i, rect);
        uv3 uv3Var = this.h2;
        tv3 tv3Var = uv3Var.Q;
        if (tv3Var != null) {
            if (z && ((j22) ((red) tv3Var).a).G) {
                z2 = true;
            } else {
                z2 = false;
            }
            uv3Var.w = z2;
            if (!z) {
                uv3Var.e();
            }
        }
    }

    @Override
    public final void onSelectionChanged(int i, int i2) {
        boolean z;
        super.onSelectionChanged(i, i2);
        uv3 uv3Var = this.h2;
        rf9 rf9Var = uv3Var.c;
        if (rf9Var != null) {
            boolean z2 = false;
            if (i2 != i) {
                z = true;
            } else {
                z = false;
            }
            if (uv3Var.a() && z) {
                c9f.b();
                z2 = true;
            }
            if (uv3Var.n != z2) {
                uv3Var.n = z2;
                if (z2) {
                    this.f2 = rf9Var.d;
                    rf9Var.a(2131232124, true);
                    return;
                }
                rf9Var.b(this.f2, true);
                this.f2 = null;
            }
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int i;
        ov3 ov3Var;
        uv3 uv3Var = this.h2;
        if (uv3Var.e && motionEvent.getAction() == 0) {
            uv3Var.x();
            if (uv3Var.y && (ov3Var = uv3Var.d) != null) {
                ov3Var.r(false);
                uv3Var.y = false;
                uv3Var.m(true);
                gl.F3(this);
            } else {
                if (gl.D) {
                    i = 0;
                } else {
                    i = 2;
                }
                uv3Var.B(i);
            }
            uv3Var.z();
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
            ae4.g(e, true);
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
