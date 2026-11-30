package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
public final class euc implements TextWatcher {
    public final String[] a;
    public final nnc b;
    public final Runnable[] c;
    public final l84 d;

    public euc(String[] strArr, nnc nncVar, Runnable[] runnableArr, l84 l84Var) {
        this.a = strArr;
        this.b = nncVar;
        this.c = runnableArr;
        this.d = l84Var;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        this.a[0] = editable.toString();
        this.b.run();
        Runnable[] runnableArr = this.c;
        Runnable runnable = runnableArr[0];
        if (runnable != null) {
            runnable.run();
            runnableArr[0] = null;
        }
        l84 l84Var = this.d;
        hl.r(l84Var);
        hl.e3(l84Var, 1000L);
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
