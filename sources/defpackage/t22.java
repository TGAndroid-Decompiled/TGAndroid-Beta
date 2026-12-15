package defpackage;

import android.content.Context;
import android.os.Build;
import android.view.MotionEvent;
public final class t22 extends pu4 {
    public final b32 L;

    public t22(b32 b32Var, cyb cybVar, Context context) {
        super(context, cybVar);
        this.L = b32Var;
    }

    public final boolean h() {
        boolean z;
        n7 n7Var = this.r;
        boolean isFocused = n7Var.isFocused();
        b32 b32Var = this.L;
        if (isFocused && b32Var.G) {
            z = true;
        } else {
            z = false;
        }
        if (n7Var.length() == 0 && !z) {
            b32Var.getClass();
            if (!n7Var.hasFocus()) {
                return false;
            }
            if (Build.VERSION.SDK_INT < 28) {
                b32Var.c.requestFocus();
                return false;
            }
            n7Var.clearFocus();
            return false;
        }
        if (n7Var.length() > 0) {
            n7Var.setText("");
        }
        b32Var.j(n7Var);
        if (!n7Var.hasFocus()) {
            return true;
        }
        if (Build.VERSION.SDK_INT < 28) {
            b32Var.c.requestFocus();
            return true;
        }
        n7Var.clearFocus();
        return true;
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        this.L.A0(this.r, true);
        return super.onInterceptTouchEvent(motionEvent);
    }
}
