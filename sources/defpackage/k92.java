package defpackage;

import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.EditText;
public final class k92 implements ViewTreeObserver.OnGlobalFocusChangeListener {
    public final byte a;
    public final Object b;

    public k92(Object obj, byte b) {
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
                ((q92) obj).w0();
                return;
            case 1:
                dc7 dc7Var = (dc7) obj;
                if (!dc7Var.t0 && (view2 instanceof EditText)) {
                    am.w1(dc7Var.S);
                    am.g3(new pb7(dc7Var, (EditText) view2, (byte) 0), 200L);
                    return;
                }
                return;
            case 2:
                ((ko9) obj).C0();
                return;
            case 3:
                cq9 cq9Var = (cq9) obj;
                if (view2 != null && cq9Var.G(view2) != null) {
                    z = true;
                }
                cq9Var.j3 = z;
                if (view2 instanceof pn9) {
                    cq9Var.U3 = (pn9) view2;
                    return;
                }
                return;
            default:
                kt9 kt9Var = (kt9) obj;
                kt9Var.z();
                mt9 mt9Var = kt9Var.w;
                if (mt9Var != null) {
                    mt9Var.invalidate();
                    return;
                }
                return;
        }
    }
}
