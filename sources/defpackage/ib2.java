package defpackage;

import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.EditText;
public final class ib2 implements ViewTreeObserver.OnGlobalFocusChangeListener {
    public final byte a;
    public final Object b;

    public ib2(Object obj, byte b) {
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
                ((ob2) obj).x0();
                return;
            case 1:
                qj7 qj7Var = (qj7) obj;
                if (!qj7Var.w0 && (view2 instanceof EditText)) {
                    cn.x1(qj7Var.V);
                    cn.h3(new cj7(qj7Var, (EditText) view2, (byte) 0), 200L);
                    return;
                }
                return;
            case 2:
                ((kx9) obj).J0();
                return;
            case 3:
                az9 az9Var = (az9) obj;
                if (view2 != null && az9Var.I(view2) != null) {
                    z = true;
                }
                az9Var.l3 = z;
                if (view2 instanceof pw9) {
                    az9Var.W3 = (pw9) view2;
                    return;
                }
                return;
            default:
                i2a i2aVar = (i2a) obj;
                i2aVar.z();
                k2a k2aVar = i2aVar.w;
                if (k2aVar != null) {
                    k2aVar.invalidate();
                    return;
                }
                return;
        }
    }
}
