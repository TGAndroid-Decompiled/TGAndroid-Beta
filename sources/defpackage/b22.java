package defpackage;

import android.content.Context;
import android.os.Build;
import android.view.MotionEvent;
public final class b22 extends qs4 {
    public final j22 L;

    public b22(j22 j22Var, ysb ysbVar, Context context) {
        super(context, ysbVar);
        this.L = j22Var;
    }

    public final boolean h() {
        boolean z;
        l7 l7Var = this.r;
        boolean isFocused = l7Var.isFocused();
        j22 j22Var = this.L;
        if (isFocused && j22Var.G) {
            z = true;
        } else {
            z = false;
        }
        if (l7Var.length() == 0 && !z) {
            j22Var.getClass();
            if (!l7Var.hasFocus()) {
                return false;
            }
            if (Build.VERSION.SDK_INT < 28) {
                j22Var.c.requestFocus();
                return false;
            }
            l7Var.clearFocus();
            return false;
        }
        if (l7Var.length() > 0) {
            l7Var.setText("");
        }
        j22Var.j(l7Var);
        if (!l7Var.hasFocus()) {
            return true;
        }
        if (Build.VERSION.SDK_INT < 28) {
            j22Var.c.requestFocus();
            return true;
        }
        l7Var.clearFocus();
        return true;
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        this.L.A0(this.r, true);
        return super.onInterceptTouchEvent(motionEvent);
    }
}
