package defpackage;

import android.view.KeyEvent;
import android.view.View;
import androidx.appcompat.widget.SearchView;
import org.telegram.ui.ActionBar.a;
public final class qv3 implements View.OnFocusChangeListener {
    public final byte a;
    public final KeyEvent.Callback b;

    public qv3(KeyEvent.Callback callback, byte b) {
        this.a = b;
        this.b = callback;
    }

    @Override
    public final void onFocusChange(View view, boolean z) {
        byte b = this.a;
        KeyEvent.Callback callback = this.b;
        switch (b) {
            case 0:
                rv3 rv3Var = (rv3) callback;
                rv3Var.n = z;
                if (rv3Var.h) {
                    rv3Var.c();
                    return;
                }
                return;
            case 1:
                cw3 cw3Var = (cw3) callback;
                cw3Var.s = z;
                if (cw3Var.n) {
                    cw3Var.c();
                }
                cw3Var.a(z);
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
                    c7a c7aVar = (c7a) callback;
                    c7aVar.Z1 = true;
                    y86 y86Var = new y86(c7aVar.getContext(), 2);
                    y86Var.a = 1;
                    y86Var.p = (a.getCurrentActionBarHeight() + pl.m) - pl.M(1.0f);
                    ((w86) c7aVar.j1.getLayoutManager()).v0(y86Var);
                    return;
                }
                return;
        }
    }
}
