package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MotionEvent;
public final class mu3 extends hu3 {
    public Drawable f2;
    public final int g2;
    public final su3 h2;

    public mu3(su3 su3Var, Context context, kqb kqbVar, int i) {
        super(context, kqbVar);
        this.h2 = su3Var;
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
        su3 su3Var = this.h2;
        if (su3Var.a()) {
            if (su3Var.M == 3) {
                z = true;
            } else {
                z = false;
            }
            cv1.D6(menu, null, z, true, true, true);
            return;
        }
        su3Var.i(actionMode, menu);
    }

    @Override
    public final void onSelectionChanged(int i, int i2) {
        boolean z;
        super.onSelectionChanged(i, i2);
        su3 su3Var = this.h2;
        gd9 gd9Var = su3Var.c;
        if (gd9Var != null) {
            boolean z2 = false;
            if (i2 != i) {
                z = true;
            } else {
                z = false;
            }
            if (su3Var.a() && z) {
                e6f.b();
                z2 = true;
            }
            if (su3Var.n != z2) {
                su3Var.n = z2;
                if (z2) {
                    this.f2 = gd9Var.d;
                    gd9Var.a(2131232124, true);
                    return;
                }
                gd9Var.b(this.f2, true);
                this.f2 = null;
            }
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int i;
        nu3 nu3Var;
        su3 su3Var = this.h2;
        if (su3Var.e && motionEvent.getAction() == 0) {
            su3Var.u();
            if (su3Var.y && (nu3Var = su3Var.d) != null) {
                nu3Var.r(false);
                su3Var.y = false;
                su3Var.k(true);
                gl.F3(this);
            } else {
                if (gl.D) {
                    i = 0;
                } else {
                    i = 2;
                }
                su3Var.x(i);
            }
            su3Var.v();
        }
        if (motionEvent.getAction() == 0) {
            boolean isFocused = isFocused();
            requestFocus();
            if (!gl.F3(this)) {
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
            yc4.g(e, true);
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
