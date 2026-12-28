package defpackage;

import android.content.Context;
import android.os.Build;
import android.view.MotionEvent;
public final class n22 extends iv4 {
    public final v22 O;

    public n22(v22 v22Var, wie wieVar, Context context) {
        super(context, wieVar);
        this.O = v22Var;
    }

    public final boolean h() {
        boolean z;
        l7 l7Var = this.r;
        boolean isFocused = l7Var.isFocused();
        v22 v22Var = this.O;
        if (isFocused && v22Var.J) {
            z = true;
        } else {
            z = false;
        }
        if (l7Var.length() == 0 && !z) {
            v22Var.getClass();
            if (!l7Var.hasFocus()) {
                return false;
            }
            if (Build.VERSION.SDK_INT < 28) {
                v22Var.c.requestFocus();
                return false;
            }
            l7Var.clearFocus();
            return false;
        }
        if (l7Var.length() > 0) {
            l7Var.setText("");
        }
        v22Var.j(l7Var);
        if (!l7Var.hasFocus()) {
            return true;
        }
        if (Build.VERSION.SDK_INT < 28) {
            v22Var.c.requestFocus();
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
