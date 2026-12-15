package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MotionEvent;
public final class cx3 extends vw3 {
    public Drawable f2;
    public final int g2;
    public final jx3 h2;

    public cx3(jx3 jx3Var, Context context, rxb rxbVar, int i) {
        super(context, rxbVar);
        this.h2 = jx3Var;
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
        jx3 jx3Var = this.h2;
        if (jx3Var.a()) {
            if (jx3Var.L == 3) {
                z = true;
            } else {
                z = false;
            }
            gw1.D6(menu, null, z, true, true, true);
            return;
        }
        jx3Var.j(actionMode, menu);
    }

    @Override
    public final void onFocusChanged(boolean z, int i, Rect rect) {
        boolean z2;
        super.onFocusChanged(z, i, rect);
        jx3 jx3Var = this.h2;
        ix3 ix3Var = jx3Var.Q;
        if (ix3Var != null) {
            if (z && ((b32) ((rjd) ix3Var).a).G) {
                z2 = true;
            } else {
                z2 = false;
            }
            jx3Var.w = z2;
            if (!z) {
                jx3Var.e();
            }
        }
    }

    @Override
    public final void onSelectionChanged(int i, int i2) {
        boolean z;
        super.onSelectionChanged(i, i2);
        jx3 jx3Var = this.h2;
        uj9 uj9Var = jx3Var.c;
        if (uj9Var != null) {
            boolean z2 = false;
            if (i2 != i) {
                z = true;
            } else {
                z = false;
            }
            if (jx3Var.a() && z) {
                hef.b();
                z2 = true;
            }
            if (jx3Var.n != z2) {
                jx3Var.n = z2;
                if (z2) {
                    this.f2 = uj9Var.d;
                    uj9Var.a(2131232126, true);
                    return;
                }
                uj9Var.b(this.f2, true);
                this.f2 = null;
            }
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int i;
        dx3 dx3Var;
        jx3 jx3Var = this.h2;
        if (jx3Var.e && motionEvent.getAction() == 0) {
            jx3Var.x();
            if (jx3Var.y && (dx3Var = jx3Var.d) != null) {
                dx3Var.r(false);
                jx3Var.y = false;
                jx3Var.m(true);
                bm.H3(this);
            } else {
                if (bm.D) {
                    i = 0;
                } else {
                    i = 2;
                }
                jx3Var.B(i);
            }
            jx3Var.z();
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
