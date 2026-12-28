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
                ((h92) obj).x0();
                return;
            case 1:
                vc7 vc7Var = (vc7) obj;
                if (!vc7Var.w0 && (view2 instanceof EditText)) {
                    nm.x1(vc7Var.V);
                    nm.i3(new gc7(vc7Var, (EditText) view2, (byte) 0), 200L);
                    return;
                }
                return;
            case 2:
                ((xo9) obj).J0();
                return;
            case 3:
                mq9 mq9Var = (mq9) obj;
                if (view2 != null && mq9Var.I(view2) != null) {
                    z = true;
                }
                mq9Var.l3 = z;
                if (view2 instanceof do9) {
                    mq9Var.W3 = (do9) view2;
                    return;
                }
                return;
            default:
                ut9 ut9Var = (ut9) obj;
                ut9Var.z();
                wt9 wt9Var = ut9Var.w;
                if (wt9Var != null) {
                    wt9Var.invalidate();
                    return;
                }
                return;
        }
    }
}
