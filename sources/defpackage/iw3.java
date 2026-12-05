package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MotionEvent;
public final class iw3 extends bw3 {
    public Drawable f2;
    public final int g2;
    public final pw3 h2;

    public iw3(pw3 pw3Var, Context context, hvb hvbVar, int i) {
        super(context, hvbVar);
        this.h2 = pw3Var;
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
        pw3 pw3Var = this.h2;
        if (pw3Var.a()) {
            if (pw3Var.L == 3) {
                z = true;
            } else {
                z = false;
            }
            bw1.E6(menu, null, z, true, true, true);
            return;
        }
        pw3Var.j(actionMode, menu);
    }

    @Override
    public final void onFocusChanged(boolean z, int i, Rect rect) {
        boolean z2;
        super.onFocusChanged(z, i, rect);
        pw3 pw3Var = this.h2;
        ow3 ow3Var = pw3Var.Q;
        if (ow3Var != null) {
            if (z && ((w22) ((ghd) ow3Var).a).G) {
                z2 = true;
            } else {
                z2 = false;
            }
            pw3Var.w = z2;
            if (!z) {
                pw3Var.e();
            }
        }
    }

    @Override
    public final void onSelectionChanged(int i, int i2) {
        boolean z;
        super.onSelectionChanged(i, i2);
        pw3 pw3Var = this.h2;
        nh9 nh9Var = pw3Var.c;
        if (nh9Var != null) {
            boolean z2 = false;
            if (i2 != i) {
                z = true;
            } else {
                z = false;
            }
            if (pw3Var.a() && z) {
                vbf.b();
                z2 = true;
            }
            if (pw3Var.n != z2) {
                pw3Var.n = z2;
                if (z2) {
                    this.f2 = nh9Var.d;
                    nh9Var.a(2131232124, true);
                    return;
                }
                nh9Var.b(this.f2, true);
                this.f2 = null;
            }
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int i;
        jw3 jw3Var;
        pw3 pw3Var = this.h2;
        if (pw3Var.e && motionEvent.getAction() == 0) {
            pw3Var.x();
            if (pw3Var.y && (jw3Var = pw3Var.d) != null) {
                jw3Var.r(false);
                pw3Var.y = false;
                pw3Var.m(true);
                pl.G3(this);
            } else {
                if (pl.D) {
                    i = 0;
                } else {
                    i = 2;
                }
                pw3Var.B(i);
            }
            pw3Var.z();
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
            ef4.g(e, true);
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
