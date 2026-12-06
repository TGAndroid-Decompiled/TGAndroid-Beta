package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
public final class byc implements TextWatcher {
    public final String[] a;
    public final bnc b;
    public final Runnable[] c;
    public final el0 d;

    public byc(String[] strArr, bnc bncVar, Runnable[] runnableArr, el0 el0Var) {
        this.a = strArr;
        this.b = bncVar;
        this.c = runnableArr;
        this.d = el0Var;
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
        el0 el0Var = this.d;
        ul.r(el0Var);
        ul.f3(el0Var, 1000L);
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
