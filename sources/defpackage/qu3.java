package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MotionEvent;
public final class qu3 extends lu3 {
    public Drawable f2;
    public final int g2;
    public final vu3 h2;

    public qu3(vu3 vu3Var, Context context, trb trbVar, int i) {
        super(context, trbVar);
        this.h2 = vu3Var;
        this.g2 = i;
        this.f2 = null;
    }

    @Override
    public final void G(int i, int i2) {
        this.h2.q(i, i2);
    }

    @Override
    public final int e() {
        return this.h2.h();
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
        vu3 vu3Var = this.h2;
        if (vu3Var.a()) {
            if (vu3Var.M == 3) {
                z = true;
            } else {
                z = false;
            }
            cv1.D6(menu, null, z, true, true, true);
            return;
        }
        vu3Var.i(actionMode, menu);
    }

    @Override
    public final void onSelectionChanged(int i, int i2) {
        boolean z;
        super.onSelectionChanged(i, i2);
        vu3 vu3Var = this.h2;
        ne9 ne9Var = vu3Var.c;
        if (ne9Var != null) {
            boolean z2 = false;
            if (i2 != i) {
                z = true;
            } else {
                z = false;
            }
            if (vu3Var.a() && z) {
                x7f.b();
                z2 = true;
            }
            if (vu3Var.n != z2) {
                vu3Var.n = z2;
                if (z2) {
                    this.f2 = ne9Var.d;
                    ne9Var.a(2131232124, true);
                    return;
                }
                ne9Var.b(this.f2, true);
                this.f2 = null;
            }
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int i;
        ru3 ru3Var;
        vu3 vu3Var = this.h2;
        if (vu3Var.e && motionEvent.getAction() == 0) {
            vu3Var.u();
            if (vu3Var.y && (ru3Var = vu3Var.d) != null) {
                ru3Var.r(false);
                vu3Var.y = false;
                vu3Var.k(true);
                hl.F3(this);
            } else {
                if (hl.D) {
                    i = 0;
                } else {
                    i = 2;
                }
                vu3Var.x(i);
            }
            vu3Var.v();
        }
        if (motionEvent.getAction() == 0) {
            boolean isFocused = isFocused();
            requestFocus();
            if (!hl.F3(this)) {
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
            ed4.g(e, true);
            return false;
        }
    }

    @Override
    public final void scrollTo(int i, int i2) {
        if (this.h2.t(i2)) {
            super.scrollTo(i, i2);
        }
    }
}
