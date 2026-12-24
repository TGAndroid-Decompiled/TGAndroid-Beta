package defpackage;

import android.content.Context;
import android.os.Build;
import android.view.MotionEvent;
public final class m22 extends ou4 {
    public final u22 L;

    public m22(u22 u22Var, k0c k0cVar, Context context) {
        super(context, k0cVar);
        this.L = u22Var;
    }

    public final boolean h() {
        boolean z;
        n7 n7Var = this.r;
        boolean isFocused = n7Var.isFocused();
        u22 u22Var = this.L;
        if (isFocused && u22Var.G) {
            z = true;
        } else {
            z = false;
        }
        if (n7Var.length() == 0 && !z) {
            u22Var.getClass();
            if (!n7Var.hasFocus()) {
                return false;
            }
            if (Build.VERSION.SDK_INT < 28) {
                u22Var.c.requestFocus();
                return false;
            }
            n7Var.clearFocus();
            return false;
        }
        if (n7Var.length() > 0) {
            n7Var.setText("");
        }
        u22Var.j(n7Var);
        if (!n7Var.hasFocus()) {
            return true;
        }
        if (Build.VERSION.SDK_INT < 28) {
            u22Var.c.requestFocus();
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
