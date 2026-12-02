package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
public final class dwc implements TextWatcher {
    public final String[] a;
    public final jmc b;
    public final Runnable[] c;
    public final ba4 d;

    public dwc(String[] strArr, jmc jmcVar, Runnable[] runnableArr, ba4 ba4Var) {
        this.a = strArr;
        this.b = jmcVar;
        this.c = runnableArr;
        this.d = ba4Var;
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
        ba4 ba4Var = this.d;
        ol.r(ba4Var);
        ol.e3(ba4Var, 1000L);
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
