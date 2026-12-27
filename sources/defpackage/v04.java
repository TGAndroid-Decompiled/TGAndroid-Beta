package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MotionEvent;
public final class v04 extends o04 {
    public Drawable i2;
    public final int j2;
    public final b14 k2;

    public v04(b14 b14Var, Context context, krd krdVar, int i) {
        super(context, krdVar);
        this.k2 = b14Var;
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
        b14 b14Var = this.k2;
        if (b14Var.a()) {
            if (b14Var.O == 3) {
                z = true;
            } else {
                z = false;
            }
            rx1.M6(menu, null, z, true, true, true);
            return;
        }
        b14Var.j(actionMode, menu);
    }

    @Override
    public final void onFocusChanged(boolean z, int i, Rect rect) {
        boolean z2;
        super.onFocusChanged(z, i, rect);
        b14 b14Var = this.k2;
        a14 a14Var = b14Var.T;
        if (a14Var != null) {
            if (z && ((t42) ((mgf) a14Var).b).J) {
                z2 = true;
            } else {
                z2 = false;
            }
            b14Var.w = z2;
            if (!z) {
                b14Var.e();
            }
        }
    }

    @Override
    public final void onSelectionChanged(int i, int i2) {
        boolean z;
        super.onSelectionChanged(i, i2);
        b14 b14Var = this.k2;
        js9 js9Var = b14Var.c;
        if (js9Var != null) {
            boolean z2 = false;
            if (i2 != i) {
                z = true;
            } else {
                z = false;
            }
            if (b14Var.a() && z) {
                ach.b();
                z2 = true;
            }
            if (b14Var.n != z2) {
                b14Var.n = z2;
                if (z2) {
                    this.i2 = js9Var.d;
                    js9Var.a(2131232131, true);
                    return;
                }
                js9Var.b(this.i2, true);
                this.i2 = null;
            }
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int i;
        w04 w04Var;
        b14 b14Var = this.k2;
        if (b14Var.e && motionEvent.getAction() == 0) {
            b14Var.x();
            if (b14Var.y && (w04Var = b14Var.d) != null) {
                w04Var.r(false);
                b14Var.y = false;
                b14Var.m(true);
                an.J3(this);
            } else {
                if (an.D) {
                    i = 0;
                } else {
                    i = 2;
                }
                b14Var.B(i);
            }
            b14Var.z();
        }
        if (motionEvent.getAction() == 0) {
            boolean isFocused = isFocused();
            requestFocus();
            if (!an.J3(this)) {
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
            mk4.g(e, true);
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
