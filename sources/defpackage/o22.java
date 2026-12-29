package defpackage;

import android.content.Context;
import android.os.Build;
import android.view.MotionEvent;
public final class o22 extends jv4 {
    public final w22 O;

    public o22(w22 w22Var, ule uleVar, Context context) {
        super(context, uleVar);
        this.O = w22Var;
    }

    public final boolean h() {
        boolean z;
        l7 l7Var = this.r;
        boolean isFocused = l7Var.isFocused();
        w22 w22Var = this.O;
        if (isFocused && w22Var.J) {
            z = true;
        } else {
            z = false;
        }
        if (l7Var.length() == 0 && !z) {
            w22Var.getClass();
            if (!l7Var.hasFocus()) {
                return false;
            }
            if (Build.VERSION.SDK_INT < 28) {
                w22Var.c.requestFocus();
                return false;
            }
            l7Var.clearFocus();
            return false;
        }
        if (l7Var.length() > 0) {
            l7Var.setText("");
        }
        w22Var.j(l7Var);
        if (!l7Var.hasFocus()) {
            return true;
        }
        if (Build.VERSION.SDK_INT < 28) {
            w22Var.c.requestFocus();
            return true;
        }
        l7Var.clearFocus();
        return true;
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        this.O.A0(this.r, true);
        return super.onInterceptTouchEvent(motionEvent);
    }
}
