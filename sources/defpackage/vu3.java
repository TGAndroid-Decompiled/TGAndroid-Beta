package defpackage;

import android.view.KeyEvent;
import android.view.View;
import androidx.appcompat.widget.SearchView;
import org.telegram.ui.ActionBar.a;
public final class vu3 implements View.OnFocusChangeListener {
    public final byte a;
    public final KeyEvent.Callback b;

    public vu3(KeyEvent.Callback callback, byte b) {
        this.a = b;
        this.b = callback;
    }

    @Override
    public final void onFocusChange(View view, boolean z) {
        byte b = this.a;
        KeyEvent.Callback callback = this.b;
        switch (b) {
            case 0:
                wu3 wu3Var = (wu3) callback;
                wu3Var.n = z;
                if (wu3Var.h) {
                    wu3Var.c();
                    return;
                }
                return;
            case 1:
                hv3 hv3Var = (hv3) callback;
                hv3Var.s = z;
                if (hv3Var.n) {
                    hv3Var.c();
                }
                hv3Var.a(z);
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
                    i6a i6aVar = (i6a) callback;
                    i6aVar.Z1 = true;
                    c86 c86Var = new c86(i6aVar.getContext(), 2);
                    c86Var.a = 1;
                    c86Var.p = (a.getCurrentActionBarHeight() + gl.m) - gl.M(1.0f);
                    ((a86) i6aVar.j1.getLayoutManager()).v0(c86Var);
                    return;
                }
                return;
        }
    }
}
