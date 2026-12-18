package defpackage;

import android.view.KeyEvent;
import android.view.View;
import androidx.appcompat.widget.SearchView;
import org.telegram.ui.ActionBar.a;
public final class bz3 implements View.OnFocusChangeListener {
    public final byte a;
    public final KeyEvent.Callback b;

    public bz3(KeyEvent.Callback callback, byte b) {
        this.a = b;
        this.b = callback;
    }

    @Override
    public final void onFocusChange(View view, boolean z) {
        byte b = this.a;
        KeyEvent.Callback callback = this.b;
        switch (b) {
            case 0:
                cz3 cz3Var = (cz3) callback;
                cz3Var.n = z;
                if (cz3Var.h) {
                    cz3Var.c();
                    return;
                }
                return;
            case 1:
                nz3 nz3Var = (nz3) callback;
                nz3Var.s = z;
                if (nz3Var.n) {
                    nz3Var.c();
                }
                nz3Var.a(z);
                return;
            case 2:
                SearchView searchView = (SearchView) callback;
                View.OnFocusChangeListener onFocusChangeListener = searchView.h0;
                if (onFocusChangeListener != null) {
                    onFocusChangeListener.onFocusChange(searchView, z);
                    return;
                }
                return;
            default:
                if (z) {
                    mia miaVar = (mia) callback;
                    miaVar.c2 = true;
                    wg6 wg6Var = new wg6(miaVar.getContext(), 2);
                    wg6Var.a = 1;
                    wg6Var.p = (a.getCurrentActionBarHeight() + cm.m) - cm.M(1.0f);
                    ((ug6) miaVar.m1.getLayoutManager()).v0(wg6Var);
                    return;
                }
                return;
        }
    }
}
