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
                aa7 aa7Var = (aa7) obj;
                if (!aa7Var.t0 && (view2 instanceof EditText)) {
                    gl.u1(aa7Var.S);
                    gl.e3(new m97(aa7Var, (EditText) view2, (byte) 0), 200L);
                    return;
                }
                return;
            case 2:
                ((ql9) obj).A0();
                return;
            case 3:
                hn9 hn9Var = (hn9) obj;
                if (view2 != null && hn9Var.G(view2) != null) {
                    z = true;
                }
                hn9Var.i3 = z;
                if (view2 instanceof wk9) {
                    hn9Var.T3 = (wk9) view2;
                    return;
                }
                return;
            default:
                qq9 qq9Var = (qq9) obj;
                qq9Var.z();
                sq9 sq9Var = qq9Var.w;
                if (sq9Var != null) {
                    sq9Var.invalidate();
                    return;
                }
                return;
        }
    }
}
