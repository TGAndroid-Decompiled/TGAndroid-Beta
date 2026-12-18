package defpackage;

import android.content.Context;
import android.os.Build;
import android.view.MotionEvent;
public final class v32 extends ky4 {
    public final d42 O;

    public v32(d42 d42Var, f6c f6cVar, Context context) {
        super(context, f6cVar);
        this.O = d42Var;
    }

    public final boolean h() {
        boolean z;
        n7 n7Var = this.r;
        boolean isFocused = n7Var.isFocused();
        d42 d42Var = this.O;
        if (isFocused && d42Var.J) {
            z = true;
        } else {
            z = false;
        }
        if (n7Var.length() == 0 && !z) {
            d42Var.getClass();
            if (!n7Var.hasFocus()) {
                return false;
            }
            if (Build.VERSION.SDK_INT < 28) {
                d42Var.c.requestFocus();
                return false;
            }
            n7Var.clearFocus();
            return false;
        }
        if (n7Var.length() > 0) {
            n7Var.setText("");
        }
        d42Var.j(n7Var);
        if (!n7Var.hasFocus()) {
            return true;
        }
        if (Build.VERSION.SDK_INT < 28) {
            d42Var.c.requestFocus();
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
