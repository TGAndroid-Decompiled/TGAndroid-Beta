package defpackage;

import android.content.Context;
import android.os.Build;
import android.view.MotionEvent;
public final class s42 extends oz4 {
    public final a52 O;

    public s42(a52 a52Var, h8c h8cVar, Context context) {
        super(context, h8cVar);
        this.O = a52Var;
    }

    public final boolean h() {
        boolean z;
        n7 n7Var = this.r;
        boolean isFocused = n7Var.isFocused();
        a52 a52Var = this.O;
        if (isFocused && a52Var.J) {
            z = true;
        } else {
            z = false;
        }
        if (n7Var.length() == 0 && !z) {
            a52Var.getClass();
            if (!n7Var.hasFocus()) {
                return false;
            }
            if (Build.VERSION.SDK_INT < 28) {
                a52Var.c.requestFocus();
                return false;
            }
            n7Var.clearFocus();
            return false;
        }
        if (n7Var.length() > 0) {
            n7Var.setText("");
        }
        a52Var.j(n7Var);
        if (!n7Var.hasFocus()) {
            return true;
        }
        if (Build.VERSION.SDK_INT < 28) {
            a52Var.c.requestFocus();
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
