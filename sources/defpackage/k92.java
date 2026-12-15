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
                ((q92) obj).x0();
                return;
            case 1:
                ed7 ed7Var = (ed7) obj;
                if (!ed7Var.t0 && (view2 instanceof EditText)) {
                    bm.w1(ed7Var.S);
                    bm.g3(new qc7(ed7Var, (EditText) view2, (byte) 0), 200L);
                    return;
                }
                return;
            case 2:
                ((wp9) obj).C0();
                return;
            case 3:
                mr9 mr9Var = (mr9) obj;
                if (view2 != null && mr9Var.H(view2) != null) {
                    z = true;
                }
                mr9Var.j3 = z;
                if (view2 instanceof bp9) {
                    mr9Var.U3 = (bp9) view2;
                    return;
                }
                return;
            default:
                wu9 wu9Var = (wu9) obj;
                wu9Var.z();
                yu9 yu9Var = wu9Var.w;
                if (yu9Var != null) {
                    yu9Var.invalidate();
                    return;
                }
                return;
        }
    }
}
