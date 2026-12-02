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
                ta7 ta7Var = (ta7) obj;
                if (!ta7Var.t0 && (view2 instanceof EditText)) {
                    ol.u1(ta7Var.S);
                    ol.e3(new fa7(ta7Var, (EditText) view2, (byte) 0), 200L);
                    return;
                }
                return;
            case 2:
                ((hm9) obj).B0();
                return;
            case 3:
                yn9 yn9Var = (yn9) obj;
                if (view2 != null && yn9Var.G(view2) != null) {
                    z = true;
                }
                yn9Var.i3 = z;
                if (view2 instanceof nl9) {
                    yn9Var.T3 = (nl9) view2;
                    return;
                }
                return;
            default:
                hr9 hr9Var = (hr9) obj;
                hr9Var.z();
                jr9 jr9Var = hr9Var.w;
                if (jr9Var != null) {
                    jr9Var.invalidate();
                    return;
                }
                return;
        }
    }
}
