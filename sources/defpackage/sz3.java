package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MotionEvent;
public final class sz3 extends lz3 {
    public Drawable i2;
    public final int j2;
    public final yz3 k2;

    public sz3(yz3 yz3Var, Context context, f6c f6cVar, int i) {
        super(context, f6cVar);
        this.k2 = yz3Var;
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
        yz3 yz3Var = this.k2;
        if (yz3Var.a()) {
            if (yz3Var.O == 3) {
                z = true;
            } else {
                z = false;
            }
            zw1.K6(menu, null, z, true, true, true);
            return;
        }
        yz3Var.j(actionMode, menu);
    }

    @Override
    public final void onFocusChanged(boolean z, int i, Rect rect) {
        boolean z2;
        super.onFocusChanged(z, i, rect);
        yz3 yz3Var = this.k2;
        xz3 xz3Var = yz3Var.T;
        if (xz3Var != null) {
            if (z && ((d42) ((sud) xz3Var).b).J) {
                z2 = true;
            } else {
                z2 = false;
            }
            yz3Var.w = z2;
            if (!z) {
                yz3Var.e();
            }
        }
    }

    @Override
    public final void onSelectionChanged(int i, int i2) {
        boolean z;
        super.onSelectionChanged(i, i2);
        yz3 yz3Var = this.k2;
        xq9 xq9Var = yz3Var.c;
        if (xq9Var != null) {
            boolean z2 = false;
            if (i2 != i) {
                z = true;
            } else {
                z = false;
            }
            if (yz3Var.a() && z) {
                rpf.b();
                z2 = true;
            }
            if (yz3Var.n != z2) {
                yz3Var.n = z2;
                if (z2) {
                    this.i2 = xq9Var.d;
                    xq9Var.a(2131232130, true);
                    return;
                }
                xq9Var.b(this.i2, true);
                this.i2 = null;
            }
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int i;
        tz3 tz3Var;
        yz3 yz3Var = this.k2;
        if (yz3Var.e && motionEvent.getAction() == 0) {
            yz3Var.x();
            if (yz3Var.y && (tz3Var = yz3Var.d) != null) {
                tz3Var.r(false);
                yz3Var.y = false;
                yz3Var.m(true);
                cm.H3(this);
            } else {
                if (cm.D) {
                    i = 0;
                } else {
                    i = 2;
                }
                yz3Var.B(i);
            }
            yz3Var.z();
        }
        if (motionEvent.getAction() == 0) {
            boolean isFocused = isFocused();
            requestFocus();
            if (!cm.H3(this)) {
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
            pj4.g(e, true);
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
