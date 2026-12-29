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
                ((i92) obj).x0();
                return;
            case 1:
                be7 be7Var = (be7) obj;
                if (!be7Var.w0 && (view2 instanceof EditText)) {
                    nm.x1(be7Var.V);
                    nm.i3(new md7(be7Var, (EditText) view2, (byte) 0), 200L);
                    return;
                }
                return;
            case 2:
                ((qq9) obj).J0();
                return;
            case 3:
                fs9 fs9Var = (fs9) obj;
                if (view2 != null && fs9Var.I(view2) != null) {
                    z = true;
                }
                fs9Var.l3 = z;
                if (view2 instanceof wp9) {
                    fs9Var.W3 = (wp9) view2;
                    return;
                }
                return;
            default:
                ov9 ov9Var = (ov9) obj;
                ov9Var.z();
                qv9 qv9Var = ov9Var.w;
                if (qv9Var != null) {
                    qv9Var.invalidate();
                    return;
                }
                return;
        }
    }
}
