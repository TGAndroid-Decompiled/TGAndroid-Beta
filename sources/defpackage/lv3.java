package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MotionEvent;
public final class lv3 extends gv3 {
    public Drawable f2;
    public final int g2;
    public final qv3 h2;

    public lv3(qv3 qv3Var, Context context, wqb wqbVar, int i) {
        super(context, wqbVar);
        this.h2 = qv3Var;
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
        qv3 qv3Var = this.h2;
        if (qv3Var.a()) {
            if (qv3Var.M == 3) {
                z = true;
            } else {
                z = false;
            }
            zv1.E6(menu, null, z, true, true, true);
            return;
        }
        qv3Var.i(actionMode, menu);
    }

    @Override
    public final void onSelectionChanged(int i, int i2) {
        boolean z;
        super.onSelectionChanged(i, i2);
        qv3 qv3Var = this.h2;
        qd9 qd9Var = qv3Var.c;
        if (qd9Var != null) {
            boolean z2 = false;
            if (i2 != i) {
                z = true;
            } else {
                z = false;
            }
            if (qv3Var.a() && z) {
                q6f.b();
                z2 = true;
            }
            if (qv3Var.n != z2) {
                qv3Var.n = z2;
                if (z2) {
                    this.f2 = qd9Var.d;
                    qd9Var.a(2131232122, true);
                    return;
                }
                qd9Var.b(this.f2, true);
                this.f2 = null;
            }
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int i;
        mv3 mv3Var;
        qv3 qv3Var = this.h2;
        if (qv3Var.e && motionEvent.getAction() == 0) {
            qv3Var.u();
            if (qv3Var.y && (mv3Var = qv3Var.d) != null) {
                mv3Var.r(false);
                qv3Var.y = false;
                qv3Var.k(true);
                hm.E3(this);
            } else {
                if (hm.D) {
                    i = 0;
                } else {
                    i = 2;
                }
                qv3Var.x(i);
            }
            qv3Var.v();
        }
        if (motionEvent.getAction() == 0) {
            boolean isFocused = isFocused();
            requestFocus();
            if (!hm.E3(this)) {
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
            fd4.g(e, true);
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
