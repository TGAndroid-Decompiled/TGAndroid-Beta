package defpackage;

import android.view.KeyEvent;
import android.view.View;
import androidx.appcompat.widget.SearchView;
import org.telegram.ui.ActionBar.a;
public final class rv3 implements View.OnFocusChangeListener {
    public final byte a;
    public final KeyEvent.Callback b;

    public rv3(KeyEvent.Callback callback, byte b) {
        this.a = b;
        this.b = callback;
    }

    @Override
    public final void onFocusChange(View view, boolean z) {
        byte b = this.a;
        KeyEvent.Callback callback = this.b;
        switch (b) {
            case 0:
                sv3 sv3Var = (sv3) callback;
                sv3Var.n = z;
                if (sv3Var.h) {
                    sv3Var.c();
                    return;
                }
                return;
            case 1:
                dw3 dw3Var = (dw3) callback;
                dw3Var.s = z;
                if (dw3Var.n) {
                    dw3Var.c();
                }
                dw3Var.a(z);
                return;
            case 2:
                SearchView searchView = (SearchView) callback;
                View.OnFocusChangeListener onFocusChangeListener = searchView.e0;
                if (onFocusChangeListener != null) {
                    onFocusChangeListener.onFocusChange(searchView, z);
                    return;
                }
                return;
            default:
                if (z) {
                    k8a k8aVar = (k8a) callback;
                    k8aVar.Z1 = true;
                    i96 i96Var = new i96(k8aVar.getContext(), 2);
                    i96Var.a = 1;
                    i96Var.p = (a.getCurrentActionBarHeight() + pl.m) - pl.M(1.0f);
                    ((g96) k8aVar.j1.getLayoutManager()).v0(i96Var);
                    return;
                }
                return;
        }
    }
}
