package defpackage;

import android.content.Context;
import android.os.Build;
import android.view.MotionEvent;
public final class l42 extends iz4 {
    public final t42 O;

    public l42(t42 t42Var, krd krdVar, Context context) {
        super(context, krdVar);
        this.O = t42Var;
    }

    public final boolean h() {
        boolean z;
        n7 n7Var = this.r;
        boolean isFocused = n7Var.isFocused();
        t42 t42Var = this.O;
        if (isFocused && t42Var.J) {
            z = true;
        } else {
            z = false;
        }
        if (n7Var.length() == 0 && !z) {
            t42Var.getClass();
            if (!n7Var.hasFocus()) {
                return false;
            }
            if (Build.VERSION.SDK_INT < 28) {
                t42Var.c.requestFocus();
                return false;
            }
            n7Var.clearFocus();
            return false;
        }
        if (n7Var.length() > 0) {
            n7Var.setText("");
        }
        t42Var.j(n7Var);
        if (!n7Var.hasFocus()) {
            return true;
        }
        if (Build.VERSION.SDK_INT < 28) {
            t42Var.c.requestFocus();
            return true;
        }
        n7Var.clearFocus();
        return true;
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        this.O.A0(this.r, true);
        return super.onInterceptTouchEvent(motionEvent);
    }
}
