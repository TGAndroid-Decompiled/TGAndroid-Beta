package defpackage;

import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.EditText;
public final class v72 implements ViewTreeObserver.OnGlobalFocusChangeListener {
    public final byte a;
    public final Object b;

    public v72(Object obj, byte b) {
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
                ((c82) obj).e0();
                return;
            case 1:
                z87 z87Var = (z87) obj;
                if (!z87Var.t0 && (view2 instanceof EditText)) {
                    hl.u1(z87Var.S);
                    hl.e3(new l87(z87Var, (EditText) view2, (byte) 0), 200L);
                    return;
                }
                return;
            case 2:
                ((nk9) obj).A0();
                return;
            case 3:
                em9 em9Var = (em9) obj;
                if (view2 != null && em9Var.G(view2) != null) {
                    z = true;
                }
                em9Var.i3 = z;
                if (view2 instanceof tj9) {
                    em9Var.T3 = (tj9) view2;
                    return;
                }
                return;
            default:
                np9 np9Var = (np9) obj;
                np9Var.z();
                pp9 pp9Var = np9Var.w;
                if (pp9Var != null) {
                    pp9Var.invalidate();
                    return;
                }
                return;
        }
    }
}
