package defpackage;

import android.view.KeyEvent;
import android.view.View;
import androidx.appcompat.widget.SearchView;
import org.telegram.ui.ActionBar.a;
public final class h04 implements View.OnFocusChangeListener {
    public final byte a;
    public final KeyEvent.Callback b;

    public h04(KeyEvent.Callback callback, byte b) {
        this.a = b;
        this.b = callback;
    }

    @Override
    public final void onFocusChange(View view, boolean z) {
        byte b = this.a;
        KeyEvent.Callback callback = this.b;
        switch (b) {
            case 0:
                i04 i04Var = (i04) callback;
                i04Var.n = z;
                if (i04Var.h) {
                    i04Var.c();
                    return;
                }
                return;
            case 1:
                t04 t04Var = (t04) callback;
                t04Var.s = z;
                if (t04Var.n) {
                    t04Var.c();
                }
                t04Var.a(z);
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
                    cja cjaVar = (cja) callback;
                    cjaVar.c2 = true;
                    di6 di6Var = new di6(cjaVar.getContext(), 2);
                    di6Var.a = 1;
                    di6Var.p = (a.getCurrentActionBarHeight() + cn.m) - cn.M(1.0f);
                    ((bi6) cjaVar.m1.getLayoutManager()).v0(di6Var);
                    return;
                }
                return;
        }
    }
}
