package defpackage;

import android.view.KeyEvent;
import android.view.View;
import androidx.appcompat.widget.SearchView;
import org.telegram.ui.ActionBar.a;
public final class ow3 implements View.OnFocusChangeListener {
    public final byte a;
    public final KeyEvent.Callback b;

    public ow3(KeyEvent.Callback callback, byte b) {
        this.a = b;
        this.b = callback;
    }

    @Override
    public final void onFocusChange(View view, boolean z) {
        byte b = this.a;
        KeyEvent.Callback callback = this.b;
        switch (b) {
            case 0:
                pw3 pw3Var = (pw3) callback;
                pw3Var.n = z;
                if (pw3Var.h) {
                    pw3Var.c();
                    return;
                }
                return;
            case 1:
                ax3 ax3Var = (ax3) callback;
                ax3Var.s = z;
                if (ax3Var.n) {
                    ax3Var.c();
                }
                ax3Var.a(z);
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
                    raa raaVar = (raa) callback;
                    raaVar.Z1 = true;
                    qb6 qb6Var = new qb6(raaVar.getContext(), 2);
                    qb6Var.a = 1;
                    qb6Var.p = (a.getCurrentActionBarHeight() + bm.m) - bm.M(1.0f);
                    ((ob6) raaVar.j1.getLayoutManager()).v0(qb6Var);
                    return;
                }
                return;
        }
    }
}
