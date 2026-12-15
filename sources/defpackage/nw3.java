package defpackage;

import android.view.KeyEvent;
import android.view.View;
import androidx.appcompat.widget.SearchView;
import org.telegram.ui.ActionBar.a;
public final class nw3 implements View.OnFocusChangeListener {
    public final byte a;
    public final KeyEvent.Callback b;

    public nw3(KeyEvent.Callback callback, byte b) {
        this.a = b;
        this.b = callback;
    }

    @Override
    public final void onFocusChange(View view, boolean z) {
        byte b = this.a;
        KeyEvent.Callback callback = this.b;
        switch (b) {
            case 0:
                ow3 ow3Var = (ow3) callback;
                ow3Var.n = z;
                if (ow3Var.h) {
                    ow3Var.c();
                    return;
                }
                return;
            case 1:
                zw3 zw3Var = (zw3) callback;
                zw3Var.s = z;
                if (zw3Var.n) {
                    zw3Var.c();
                }
                zw3Var.a(z);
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
                    qaa qaaVar = (qaa) callback;
                    qaaVar.Z1 = true;
                    pb6 pb6Var = new pb6(qaaVar.getContext(), 2);
                    pb6Var.a = 1;
                    pb6Var.p = (a.getCurrentActionBarHeight() + bm.m) - bm.M(1.0f);
                    ((nb6) qaaVar.j1.getLayoutManager()).v0(pb6Var);
                    return;
                }
                return;
        }
    }
}
