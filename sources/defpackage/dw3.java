package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MotionEvent;
public final class dw3 extends xv3 {
    public Drawable i2;
    public final int j2;
    public final jw3 k2;

    public dw3(jw3 jw3Var, Context context, wue wueVar, int i) {
        super(context, wueVar);
        this.k2 = jw3Var;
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
        jw3 jw3Var = this.k2;
        if (jw3Var.a()) {
            if (jw3Var.O == 3) {
                z = true;
            } else {
                z = false;
            }
            wu1.M6(menu, null, z, true, true, true);
            return;
        }
        jw3Var.j(actionMode, menu);
    }

    @Override
    public final void onFocusChanged(boolean z, int i, Rect rect) {
        boolean z2;
        super.onFocusChanged(z, i, rect);
        jw3 jw3Var = this.k2;
        iw3 iw3Var = jw3Var.T;
        if (iw3Var != null) {
            if (z && ((s12) ((jt2) iw3Var).b).J) {
                z2 = true;
            } else {
                z2 = false;
            }
            jw3Var.w = z2;
            if (!z) {
                jw3Var.e();
            }
        }
    }

    @Override
    public final void onSelectionChanged(int i, int i2) {
        boolean z;
        super.onSelectionChanged(i, i2);
        jw3 jw3Var = this.k2;
        mf9 mf9Var = jw3Var.c;
        if (mf9Var != null) {
            boolean z2 = false;
            if (i2 != i) {
                z = true;
            } else {
                z = false;
            }
            if (jw3Var.a() && z) {
                efi.b();
                z2 = true;
            }
            if (jw3Var.n != z2) {
                jw3Var.n = z2;
                if (z2) {
                    this.i2 = mf9Var.d;
                    mf9Var.a(2131232131, true);
                    return;
                }
                mf9Var.b(this.i2, true);
                this.i2 = null;
            }
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int i;
        ew3 ew3Var;
        jw3 jw3Var = this.k2;
        if (jw3Var.e && motionEvent.getAction() == 0) {
            jw3Var.x();
            if (jw3Var.y && (ew3Var = jw3Var.d) != null) {
                ew3Var.r(false);
                jw3Var.y = false;
                jw3Var.m(true);
                pm.J3(this);
            } else {
                if (pm.D) {
                    i = 0;
                } else {
                    i = 2;
                }
                jw3Var.B(i);
            }
            jw3Var.z();
        }
        if (motionEvent.getAction() == 0) {
            boolean isFocused = isFocused();
            requestFocus();
            if (!pm.J3(this)) {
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
            qe4.g(e, true);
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
