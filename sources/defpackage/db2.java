package defpackage;

import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.EditText;
public final class db2 implements ViewTreeObserver.OnGlobalFocusChangeListener {
    public final byte a;
    public final Object b;

    public db2(Object obj, byte b) {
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
                ((ib2) obj).x0();
                return;
            case 1:
                vj7 vj7Var = (vj7) obj;
                if (!vj7Var.w0 && (view2 instanceof EditText)) {
                    an.x1(vj7Var.V);
                    an.i3(new hj7(vj7Var, (EditText) view2, (byte) 0), 200L);
                    return;
                }
                return;
            case 2:
                ((ey9) obj).J0();
                return;
            case 3:
                uz9 uz9Var = (uz9) obj;
                if (view2 != null && uz9Var.I(view2) != null) {
                    z = true;
                }
                uz9Var.l3 = z;
                if (view2 instanceof ix9) {
                    uz9Var.W3 = (ix9) view2;
                    return;
                }
                return;
            default:
                c3a c3aVar = (c3a) obj;
                c3aVar.z();
                e3a e3aVar = c3aVar.w;
                if (e3aVar != null) {
                    e3aVar.invalidate();
                    return;
                }
                return;
        }
    }
}
