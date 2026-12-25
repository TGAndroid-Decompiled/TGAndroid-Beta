package defpackage;

import android.content.Context;
import android.os.Build;
import android.view.MotionEvent;
public final class q42 extends mz4 {
    public final y42 O;

    public q42(y42 y42Var, z6c z6cVar, Context context) {
        super(context, z6cVar);
        this.O = y42Var;
    }

    public final boolean h() {
        boolean z;
        n7 n7Var = this.r;
        boolean isFocused = n7Var.isFocused();
        y42 y42Var = this.O;
        if (isFocused && y42Var.J) {
            z = true;
        } else {
            z = false;
        }
        if (n7Var.length() == 0 && !z) {
            y42Var.getClass();
            if (!n7Var.hasFocus()) {
                return false;
            }
            if (Build.VERSION.SDK_INT < 28) {
                y42Var.c.requestFocus();
                return false;
            }
            n7Var.clearFocus();
            return false;
        }
        if (n7Var.length() > 0) {
            n7Var.setText("");
        }
        y42Var.j(n7Var);
        if (!n7Var.hasFocus()) {
            return true;
        }
        if (Build.VERSION.SDK_INT < 28) {
            y42Var.c.requestFocus();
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
