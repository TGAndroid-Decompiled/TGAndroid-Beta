package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MotionEvent;
public final class pw3 extends hw3 {
    public Drawable f2;
    public final int g2;
    public final vw3 h2;

    public pw3(vw3 vw3Var, Context context, ewb ewbVar, int i) {
        super(context, ewbVar);
        this.h2 = vw3Var;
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
        vw3 vw3Var = this.h2;
        if (vw3Var.a()) {
            if (vw3Var.L == 3) {
                z = true;
            } else {
                z = false;
            }
            hw1.F6(menu, null, z, true, true, true);
            return;
        }
        vw3Var.j(actionMode, menu);
    }

    @Override
    public final void onFocusChanged(boolean z, int i, Rect rect) {
        boolean z2;
        super.onFocusChanged(z, i, rect);
        vw3 vw3Var = this.h2;
        uw3 uw3Var = vw3Var.Q;
        if (uw3Var != null) {
            if (z && ((b32) ((xhd) uw3Var).a).G) {
                z2 = true;
            } else {
                z2 = false;
            }
            vw3Var.w = z2;
            if (!z) {
                vw3Var.e();
            }
        }
    }

    @Override
    public final void onSelectionChanged(int i, int i2) {
        boolean z;
        super.onSelectionChanged(i, i2);
        vw3 vw3Var = this.h2;
        si9 si9Var = vw3Var.c;
        if (si9Var != null) {
            boolean z2 = false;
            if (i2 != i) {
                z = true;
            } else {
                z = false;
            }
            if (vw3Var.a() && z) {
                ncf.b();
                z2 = true;
            }
            if (vw3Var.n != z2) {
                vw3Var.n = z2;
                if (z2) {
                    this.f2 = si9Var.d;
                    si9Var.a(2131232126, true);
                    return;
                }
                si9Var.b(this.f2, true);
                this.f2 = null;
            }
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int i;
        qw3 qw3Var;
        vw3 vw3Var = this.h2;
        if (vw3Var.e && motionEvent.getAction() == 0) {
            vw3Var.x();
            if (vw3Var.y && (qw3Var = vw3Var.d) != null) {
                qw3Var.s(false);
                vw3Var.y = false;
                vw3Var.m(true);
                am.H3(this);
            } else {
                if (am.D) {
                    i = 0;
                } else {
                    i = 2;
                }
                vw3Var.B(i);
            }
            vw3Var.z();
        }
        if (motionEvent.getAction() == 0) {
            boolean isFocused = isFocused();
            requestFocus();
            if (!am.H3(this)) {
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
            lf4.g(e, true);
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
