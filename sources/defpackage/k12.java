package defpackage;

import android.content.Context;
import android.os.Build;
import android.view.MotionEvent;
public final class k12 extends vs4 {
    public final s12 O;

    public k12(s12 s12Var, wue wueVar, Context context) {
        super(context, wueVar);
        this.O = s12Var;
    }

    public final boolean h() {
        boolean z;
        n7 n7Var = this.r;
        boolean isFocused = n7Var.isFocused();
        s12 s12Var = this.O;
        if (isFocused && s12Var.J) {
            z = true;
        } else {
            z = false;
        }
        if (n7Var.length() == 0 && !z) {
            s12Var.getClass();
            if (!n7Var.hasFocus()) {
                return false;
            }
            if (Build.VERSION.SDK_INT < 28) {
                s12Var.c.requestFocus();
                return false;
            }
            n7Var.clearFocus();
            return false;
        }
        if (n7Var.length() > 0) {
            n7Var.setText("");
        }
        s12Var.j(n7Var);
        if (!n7Var.hasFocus()) {
            return true;
        }
        if (Build.VERSION.SDK_INT < 28) {
            s12Var.c.requestFocus();
            return true;
        }
        n7Var.clearFocus();
        return true;
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        this.O.z0(this.r, true);
        return super.onInterceptTouchEvent(motionEvent);
    }
}
