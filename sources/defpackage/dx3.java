package defpackage;

import android.view.KeyEvent;
import android.view.View;
import androidx.appcompat.widget.SearchView;
import org.telegram.ui.ActionBar.a;
public final class dx3 implements View.OnFocusChangeListener {
    public final byte a;
    public final KeyEvent.Callback b;

    public dx3(KeyEvent.Callback callback, byte b) {
        this.a = b;
        this.b = callback;
    }

    @Override
    public final void onFocusChange(View view, boolean z) {
        byte b = this.a;
        KeyEvent.Callback callback = this.b;
        switch (b) {
            case 0:
                ex3 ex3Var = (ex3) callback;
                ex3Var.n = z;
                if (ex3Var.h) {
                    ex3Var.c();
                    return;
                }
                return;
            case 1:
                qx3 qx3Var = (qx3) callback;
                qx3Var.s = z;
                if (qx3Var.n) {
                    qx3Var.c();
                }
                qx3Var.a(z);
                return;
            case 2:
                u54 u54Var = (u54) callback;
                if (z) {
                    u54Var.a1 = nm.H0();
                    zz6.e0(u54Var.g1).P(u54Var.a1, false);
                    return;
                }
                return;
            case 3:
                SearchView searchView = (SearchView) callback;
                View.OnFocusChangeListener onFocusChangeListener = searchView.h0;
                if (onFocusChangeListener != null) {
                    onFocusChangeListener.onFocusChange(searchView, z);
                    return;
                }
                return;
            default:
                if (z) {
                    uba ubaVar = (uba) callback;
                    ubaVar.c2 = true;
                    zb6 zb6Var = new zb6(ubaVar.getContext(), 2);
                    zb6Var.a = 1;
                    zb6Var.p = (a.getCurrentActionBarHeight() + nm.m) - nm.M(1.0f);
                    ((xb6) ubaVar.m1.getLayoutManager()).v0(zb6Var);
                    return;
                }
                return;
        }
    }
}
