package defpackage;

import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.EditText;
public final class na2 implements ViewTreeObserver.OnGlobalFocusChangeListener {
    public final byte a;
    public final Object b;

    public na2(Object obj, byte b) {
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
                ((ta2) obj).w0();
                return;
            case 1:
                ui7 ui7Var = (ui7) obj;
                if (!ui7Var.w0 && (view2 instanceof EditText)) {
                    cm.w1(ui7Var.V);
                    cm.g3(new fi7(ui7Var, (EditText) view2, (byte) 0), 200L);
                    return;
                }
                return;
            case 2:
                ((tw9) obj).J0();
                return;
            case 3:
                ky9 ky9Var = (ky9) obj;
                if (view2 != null && ky9Var.I(view2) != null) {
                    z = true;
                }
                ky9Var.m3 = z;
                if (view2 instanceof yv9) {
                    ky9Var.X3 = (yv9) view2;
                    return;
                }
                return;
            default:
                t1a t1aVar = (t1a) obj;
                t1aVar.z();
                v1a v1aVar = t1aVar.w;
                if (v1aVar != null) {
                    v1aVar.invalidate();
                    return;
                }
                return;
        }
    }
}
