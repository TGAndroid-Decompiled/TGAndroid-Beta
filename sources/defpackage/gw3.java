package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MotionEvent;
public final class gw3 extends zv3 {
    public Drawable f2;
    public final int g2;
    public final nw3 h2;

    public gw3(nw3 nw3Var, Context context, rtb rtbVar, int i) {
        super(context, rtbVar);
        this.h2 = nw3Var;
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
        nw3 nw3Var = this.h2;
        if (nw3Var.a()) {
            if (nw3Var.L == 3) {
                z = true;
            } else {
                z = false;
            }
            bw1.E6(menu, null, z, true, true, true);
            return;
        }
        nw3Var.j(actionMode, menu);
    }

    @Override
    public final void onFocusChanged(boolean z, int i, Rect rect) {
        boolean z2;
        super.onFocusChanged(z, i, rect);
        nw3 nw3Var = this.h2;
        mw3 mw3Var = nw3Var.Q;
        if (mw3Var != null) {
            if (z && ((w22) ((rfd) mw3Var).a).G) {
                z2 = true;
            } else {
                z2 = false;
            }
            nw3Var.w = z2;
            if (!z) {
                nw3Var.e();
            }
        }
    }

    @Override
    public final void onSelectionChanged(int i, int i2) {
        boolean z;
        super.onSelectionChanged(i, i2);
        nw3 nw3Var = this.h2;
        hg9 hg9Var = nw3Var.c;
        if (hg9Var != null) {
            boolean z2 = false;
            if (i2 != i) {
                z = true;
            } else {
                z = false;
            }
            if (nw3Var.a() && z) {
                caf.b();
                z2 = true;
            }
            if (nw3Var.n != z2) {
                nw3Var.n = z2;
                if (z2) {
                    this.f2 = hg9Var.d;
                    hg9Var.a(2131232124, true);
                    return;
                }
                hg9Var.b(this.f2, true);
                this.f2 = null;
            }
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int i;
        hw3 hw3Var;
        nw3 nw3Var = this.h2;
        if (nw3Var.e && motionEvent.getAction() == 0) {
            nw3Var.x();
            if (nw3Var.y && (hw3Var = nw3Var.d) != null) {
                hw3Var.r(false);
                nw3Var.y = false;
                nw3Var.m(true);
                ol.F3(this);
            } else {
                if (ol.D) {
                    i = 0;
                } else {
                    i = 2;
                }
                nw3Var.B(i);
            }
            nw3Var.z();
        }
        if (motionEvent.getAction() == 0) {
            boolean isFocused = isFocused();
            requestFocus();
            if (!ol.F3(this)) {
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
            ue4.g(e, true);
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
