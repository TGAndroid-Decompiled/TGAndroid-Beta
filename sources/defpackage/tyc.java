package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
public final class tyc implements TextWatcher {
    public final String[] a;
    public final gwc b;
    public final Runnable[] c;
    public final jl0 d;

    public tyc(String[] strArr, gwc gwcVar, Runnable[] runnableArr, jl0 jl0Var) {
        this.a = strArr;
        this.b = gwcVar;
        this.c = runnableArr;
        this.d = jl0Var;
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
        jl0 jl0Var = this.d;
        bm.r(jl0Var);
        bm.g3(jl0Var, 1000L);
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
