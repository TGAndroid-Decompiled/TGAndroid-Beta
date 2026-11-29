package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
public final class etc implements TextWatcher {
    public final String[] a;
    public final xmc b;
    public final Runnable[] c;
    public final d94 d;

    public etc(String[] strArr, xmc xmcVar, Runnable[] runnableArr, d94 d94Var) {
        this.a = strArr;
        this.b = xmcVar;
        this.c = runnableArr;
        this.d = d94Var;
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
        d94 d94Var = this.d;
        hm.r(d94Var);
        hm.d3(d94Var, 1000L);
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
