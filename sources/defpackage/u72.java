package defpackage;

import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.EditText;
public final class u72 implements ViewTreeObserver.OnGlobalFocusChangeListener {
    public final byte a;
    public final Object b;

    public u72(Object obj, byte b) {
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
                ((b82) obj).d0();
                return;
            case 1:
                x77 x77Var = (x77) obj;
                if (!x77Var.t0 && (view2 instanceof EditText)) {
                    gl.u1(x77Var.S);
                    gl.e3(new j77(x77Var, (EditText) view2, (byte) 0), 200L);
                    return;
                }
                return;
            case 2:
                ((gj9) obj).A0();
                return;
            case 3:
                xk9 xk9Var = (xk9) obj;
                if (view2 != null && xk9Var.G(view2) != null) {
                    z = true;
                }
                xk9Var.i3 = z;
                if (view2 instanceof mi9) {
                    xk9Var.T3 = (mi9) view2;
                    return;
                }
                return;
            default:
                fo9 fo9Var = (fo9) obj;
                fo9Var.z();
                ho9 ho9Var = fo9Var.w;
                if (ho9Var != null) {
                    ho9Var.invalidate();
                    return;
                }
                return;
        }
    }
}
