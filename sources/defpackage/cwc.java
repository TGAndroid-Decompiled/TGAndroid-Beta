package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
public final class cwc implements TextWatcher {
    public final String[] a;
    public final imc b;
    public final Runnable[] c;
    public final xk0 d;

    public cwc(String[] strArr, imc imcVar, Runnable[] runnableArr, xk0 xk0Var) {
        this.a = strArr;
        this.b = imcVar;
        this.c = runnableArr;
        this.d = xk0Var;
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
        xk0 xk0Var = this.d;
        ol.r(xk0Var);
        ol.e3(xk0Var, 1000L);
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
