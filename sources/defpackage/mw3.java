package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MotionEvent;
public final class mw3 extends fw3 {
    public Drawable f2;
    public final int g2;
    public final tw3 h2;

    public mw3(tw3 tw3Var, Context context, nvb nvbVar, int i) {
        super(context, nvbVar);
        this.h2 = tw3Var;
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
        tw3 tw3Var = this.h2;
        if (tw3Var.a()) {
            if (tw3Var.L == 3) {
                z = true;
            } else {
                z = false;
            }
            gw1.E6(menu, null, z, true, true, true);
            return;
        }
        tw3Var.j(actionMode, menu);
    }

    @Override
    public final void onFocusChanged(boolean z, int i, Rect rect) {
        boolean z2;
        super.onFocusChanged(z, i, rect);
        tw3 tw3Var = this.h2;
        sw3 sw3Var = tw3Var.Q;
        if (sw3Var != null) {
            if (z && ((b32) ((in6) sw3Var).a).G) {
                z2 = true;
            } else {
                z2 = false;
            }
            tw3Var.w = z2;
            if (!z) {
                tw3Var.e();
            }
        }
    }

    @Override
    public final void onSelectionChanged(int i, int i2) {
        boolean z;
        super.onSelectionChanged(i, i2);
        tw3 tw3Var = this.h2;
        yh9 yh9Var = tw3Var.c;
        if (yh9Var != null) {
            boolean z2 = false;
            if (i2 != i) {
                z = true;
            } else {
                z = false;
            }
            if (tw3Var.a() && z) {
                bcf.b();
                z2 = true;
            }
            if (tw3Var.n != z2) {
                tw3Var.n = z2;
                if (z2) {
                    this.f2 = yh9Var.d;
                    yh9Var.a(2131232124, true);
                    return;
                }
                yh9Var.b(this.f2, true);
                this.f2 = null;
            }
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int i;
        nw3 nw3Var;
        tw3 tw3Var = this.h2;
        if (tw3Var.e && motionEvent.getAction() == 0) {
            tw3Var.x();
            if (tw3Var.y && (nw3Var = tw3Var.d) != null) {
                nw3Var.s(false);
                tw3Var.y = false;
                tw3Var.m(true);
                ul.G3(this);
            } else {
                if (ul.D) {
                    i = 0;
                } else {
                    i = 2;
                }
                tw3Var.B(i);
            }
            tw3Var.z();
        }
        if (motionEvent.getAction() == 0) {
            boolean isFocused = isFocused();
            requestFocus();
            if (!ul.G3(this)) {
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
            if4.g(e, true);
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
