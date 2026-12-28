package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
public final class gnf implements TextWatcher {
    public final String[] a;
    public final qkf b;
    public final Runnable[] c;
    public final am0 d;

    public gnf(String[] strArr, qkf qkfVar, Runnable[] runnableArr, am0 am0Var) {
        this.a = strArr;
        this.b = qkfVar;
        this.c = runnableArr;
        this.d = am0Var;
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
        am0 am0Var = this.d;
        nm.r(am0Var);
        nm.i3(am0Var, 1000L);
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
