package defpackage;

import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.EditText;
public final class q82 implements ViewTreeObserver.OnGlobalFocusChangeListener {
    public final byte a;
    public final Object b;

    public q82(Object obj, byte b) {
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
                ((w82) obj).w0();
                return;
            case 1:
                z97 z97Var = (z97) obj;
                if (!z97Var.t0 && (view2 instanceof EditText)) {
                    gl.u1(z97Var.S);
                    gl.e3(new l97(z97Var, (EditText) view2, (byte) 0), 200L);
                    return;
                }
                return;
            case 2:
                ((rl9) obj).B0();
                return;
            case 3:
                in9 in9Var = (in9) obj;
                if (view2 != null && in9Var.G(view2) != null) {
                    z = true;
                }
                in9Var.i3 = z;
                if (view2 instanceof xk9) {
                    in9Var.T3 = (xk9) view2;
                    return;
                }
                return;
            default:
                rq9 rq9Var = (rq9) obj;
                rq9Var.z();
                tq9 tq9Var = rq9Var.w;
                if (tq9Var != null) {
                    tq9Var.invalidate();
                    return;
                }
                return;
        }
    }
}
