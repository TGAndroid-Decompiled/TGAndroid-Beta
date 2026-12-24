package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MotionEvent;
public final class a14 extends t04 {
    public Drawable i2;
    public final int j2;
    public final g14 k2;

    public a14(g14 g14Var, Context context, h8c h8cVar, int i) {
        super(context, h8cVar);
        this.k2 = g14Var;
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
        g14 g14Var = this.k2;
        if (g14Var.a()) {
            if (g14Var.O == 3) {
                z = true;
            } else {
                z = false;
            }
            yx1.L6(menu, null, z, true, true, true);
            return;
        }
        g14Var.j(actionMode, menu);
    }

    @Override
    public final void onFocusChanged(boolean z, int i, Rect rect) {
        boolean z2;
        super.onFocusChanged(z, i, rect);
        g14 g14Var = this.k2;
        f14 f14Var = g14Var.T;
        if (f14Var != null) {
            if (z && ((a52) ((fxd) f14Var).b).J) {
                z2 = true;
            } else {
                z2 = false;
            }
            g14Var.w = z2;
            if (!z) {
                g14Var.e();
            }
        }
    }

    @Override
    public final void onSelectionChanged(int i, int i2) {
        boolean z;
        super.onSelectionChanged(i, i2);
        g14 g14Var = this.k2;
        ps9 ps9Var = g14Var.c;
        if (ps9Var != null) {
            boolean z2 = false;
            if (i2 != i) {
                z = true;
            } else {
                z = false;
            }
            if (g14Var.a() && z) {
                esf.b();
                z2 = true;
            }
            if (g14Var.n != z2) {
                g14Var.n = z2;
                if (z2) {
                    this.i2 = ps9Var.d;
                    ps9Var.a(2131232131, true);
                    return;
                }
                ps9Var.b(this.i2, true);
                this.i2 = null;
            }
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int i;
        b14 b14Var;
        g14 g14Var = this.k2;
        if (g14Var.e && motionEvent.getAction() == 0) {
            g14Var.x();
            if (g14Var.y && (b14Var = g14Var.d) != null) {
                b14Var.r(false);
                g14Var.y = false;
                g14Var.m(true);
                cn.I3(this);
            } else {
                if (cn.D) {
                    i = 0;
                } else {
                    i = 2;
                }
                g14Var.B(i);
            }
            g14Var.z();
        }
        if (motionEvent.getAction() == 0) {
            boolean isFocused = isFocused();
            requestFocus();
            if (!cn.I3(this)) {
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
            tk4.g(e, true);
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
