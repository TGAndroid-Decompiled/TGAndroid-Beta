package defpackage;

import android.view.KeyEvent;
import android.view.View;
import androidx.appcompat.widget.SearchView;
import org.telegram.ui.ActionBar.a;
public final class lw3 implements View.OnFocusChangeListener {
    public final byte a;
    public final KeyEvent.Callback b;

    public lw3(KeyEvent.Callback callback, byte b) {
        this.a = b;
        this.b = callback;
    }

    @Override
    public final void onFocusChange(View view, boolean z) {
        byte b = this.a;
        KeyEvent.Callback callback = this.b;
        switch (b) {
            case 0:
                mw3 mw3Var = (mw3) callback;
                mw3Var.n = z;
                if (mw3Var.h) {
                    mw3Var.c();
                    return;
                }
                return;
            case 1:
                xw3 xw3Var = (xw3) callback;
                xw3Var.s = z;
                if (xw3Var.n) {
                    xw3Var.c();
                }
                xw3Var.a(z);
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
                    naa naaVar = (naa) callback;
                    naaVar.Z1 = true;
                    nb6 nb6Var = new nb6(naaVar.getContext(), 2);
                    nb6Var.a = 1;
                    nb6Var.p = (a.getCurrentActionBarHeight() + bm.m) - bm.M(1.0f);
                    ((lb6) naaVar.j1.getLayoutManager()).v0(nb6Var);
                    return;
                }
                return;
        }
    }
}
