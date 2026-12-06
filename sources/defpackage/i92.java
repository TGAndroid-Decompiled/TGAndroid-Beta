package defpackage;

import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.EditText;
public final class i92 implements ViewTreeObserver.OnGlobalFocusChangeListener {
    public final byte a;
    public final Object b;

    public i92(Object obj, byte b) {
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
                ((o92) obj).w0();
                return;
            case 1:
                kb7 kb7Var = (kb7) obj;
                if (!kb7Var.t0 && (view2 instanceof EditText)) {
                    ul.v1(kb7Var.S);
                    ul.f3(new wa7(kb7Var, (EditText) view2, (byte) 0), 200L);
                    return;
                }
                return;
            case 2:
                ((yn9) obj).B0();
                return;
            case 3:
                op9 op9Var = (op9) obj;
                if (view2 != null && op9Var.G(view2) != null) {
                    z = true;
                }
                op9Var.j3 = z;
                if (view2 instanceof en9) {
                    op9Var.U3 = (en9) view2;
                    return;
                }
                return;
            default:
                ws9 ws9Var = (ws9) obj;
                ws9Var.z();
                ys9 ys9Var = ws9Var.w;
                if (ys9Var != null) {
                    ys9Var.invalidate();
                    return;
                }
                return;
        }
    }
}
