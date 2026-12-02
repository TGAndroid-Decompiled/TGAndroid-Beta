package defpackage;

import android.view.KeyEvent;
import android.view.View;
import androidx.appcompat.widget.SearchView;
import org.telegram.ui.ActionBar.a;
public final class pv3 implements View.OnFocusChangeListener {
    public final byte a;
    public final KeyEvent.Callback b;

    public pv3(KeyEvent.Callback callback, byte b) {
        this.a = b;
        this.b = callback;
    }

    @Override
    public final void onFocusChange(View view, boolean z) {
        byte b = this.a;
        KeyEvent.Callback callback = this.b;
        switch (b) {
            case 0:
                qv3 qv3Var = (qv3) callback;
                qv3Var.n = z;
                if (qv3Var.h) {
                    qv3Var.c();
                    return;
                }
                return;
            case 1:
                bw3 bw3Var = (bw3) callback;
                bw3Var.s = z;
                if (bw3Var.n) {
                    bw3Var.c();
                }
                bw3Var.a(z);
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
                    x86 x86Var = new x86(c7aVar.getContext(), 2);
                    x86Var.a = 1;
                    x86Var.p = (a.getCurrentActionBarHeight() + ol.m) - ol.M(1.0f);
                    ((v86) c7aVar.j1.getLayoutManager()).v0(x86Var);
                    return;
                }
                return;
        }
    }
}
