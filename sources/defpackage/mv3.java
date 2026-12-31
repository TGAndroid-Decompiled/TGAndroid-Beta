package defpackage;

import android.view.KeyEvent;
import android.view.View;
import androidx.appcompat.widget.SearchView;
import org.telegram.ui.ActionBar.a;
public final class mv3 implements View.OnFocusChangeListener {
    public final byte a;
    public final KeyEvent.Callback b;

    public mv3(KeyEvent.Callback callback, byte b) {
        this.a = b;
        this.b = callback;
    }

    @Override
    public final void onFocusChange(View view, boolean z) {
        byte b = this.a;
        KeyEvent.Callback callback = this.b;
        switch (b) {
            case 0:
                nv3 nv3Var = (nv3) callback;
                nv3Var.n = z;
                if (nv3Var.h) {
                    nv3Var.c();
                    return;
                }
                return;
            case 1:
                zv3 zv3Var = (zv3) callback;
                zv3Var.s = z;
                if (zv3Var.n) {
                    zv3Var.c();
                }
                zv3Var.a(z);
                return;
            case 2:
                w34 w34Var = (w34) callback;
                if (z) {
                    w34Var.a1 = pm.H0();
                    cw6.e0(w34Var.g1).P(w34Var.a1, false);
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
                    u5a u5aVar = (u5a) callback;
                    u5aVar.c2 = true;
                    n86 n86Var = new n86(u5aVar.getContext(), 2);
                    n86Var.a = 1;
                    n86Var.p = (a.getCurrentActionBarHeight() + pm.m) - pm.M(1.0f);
                    ((l86) u5aVar.m1.getLayoutManager()).v0(n86Var);
                    return;
                }
                return;
        }
    }
}
