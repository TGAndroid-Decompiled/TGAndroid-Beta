package defpackage;

import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.EditText;
public final class d92 implements ViewTreeObserver.OnGlobalFocusChangeListener {
    public final byte a;
    public final Object b;

    public d92(Object obj, byte b) {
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
                ((j92) obj).w0();
                return;
            case 1:
                sa7 sa7Var = (sa7) obj;
                if (!sa7Var.t0 && (view2 instanceof EditText)) {
                    ol.u1(sa7Var.S);
                    ol.e3(new ea7(sa7Var, (EditText) view2, (byte) 0), 200L);
                    return;
                }
                return;
            case 2:
                ((gm9) obj).B0();
                return;
            case 3:
                xn9 xn9Var = (xn9) obj;
                if (view2 != null && xn9Var.G(view2) != null) {
                    z = true;
                }
                xn9Var.i3 = z;
                if (view2 instanceof ml9) {
                    xn9Var.T3 = (ml9) view2;
                    return;
                }
                return;
            default:
                gr9 gr9Var = (gr9) obj;
                gr9Var.z();
                ir9 ir9Var = gr9Var.w;
                if (ir9Var != null) {
                    ir9Var.invalidate();
                    return;
                }
                return;
        }
    }
}
