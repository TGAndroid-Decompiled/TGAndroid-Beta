package defpackage;

import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.EditText;
public final class e92 implements ViewTreeObserver.OnGlobalFocusChangeListener {
    public final byte a;
    public final Object b;

    public e92(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onGlobalFocusChanged(View view, View view2) {
        byte b = this.a;
        boolean z = false;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((k92) obj).w0();
                return;
            case 1:
                ua7 ua7Var = (ua7) obj;
                if (!ua7Var.t0 && (view2 instanceof EditText)) {
                    pl.v1(ua7Var.S);
                    pl.f3(new ga7(ua7Var, (EditText) view2, (byte) 0), 200L);
                    return;
                }
                return;
            case 2:
                ((hm9) obj).B0();
                return;
            case 3:
                xn9 xn9Var = (xn9) obj;
                if (view2 != null && xn9Var.G(view2) != null) {
                    z = true;
                }
                xn9Var.i3 = z;
                if (view2 instanceof nl9) {
                    xn9Var.T3 = (nl9) view2;
                    return;
                }
                return;
            default:
                hr9 hr9Var = (hr9) obj;
                hr9Var.z();
                jr9 jr9Var = hr9Var.w;
                if (jr9Var != null) {
                    jr9Var.invalidate();
                    return;
                }
                return;
        }
    }
}
