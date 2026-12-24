package defpackage;

import android.view.KeyEvent;
import android.view.View;
import androidx.appcompat.widget.SearchView;
import org.telegram.ui.ActionBar.a;
public final class j04 implements View.OnFocusChangeListener {
    public final byte a;
    public final KeyEvent.Callback b;

    public j04(KeyEvent.Callback callback, byte b) {
        this.a = b;
        this.b = callback;
    }

    @Override
    public final void onFocusChange(View view, boolean z) {
        byte b = this.a;
        KeyEvent.Callback callback = this.b;
        switch (b) {
            case 0:
                k04 k04Var = (k04) callback;
                k04Var.n = z;
                if (k04Var.h) {
                    k04Var.c();
                    return;
                }
                return;
            case 1:
                v04 v04Var = (v04) callback;
                v04Var.s = z;
                if (v04Var.n) {
                    v04Var.c();
                }
                v04Var.a(z);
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
                    cka ckaVar = (cka) callback;
                    ckaVar.c2 = true;
                    fi6 fi6Var = new fi6(ckaVar.getContext(), 2);
                    fi6Var.a = 1;
                    fi6Var.p = (a.getCurrentActionBarHeight() + cn.m) - cn.M(1.0f);
                    ((di6) ckaVar.m1.getLayoutManager()).v0(fi6Var);
                    return;
                }
                return;
        }
    }
}
