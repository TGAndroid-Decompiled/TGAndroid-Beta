package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
public final class ndd implements TextWatcher {
    public final String[] a;
    public final a9d b;
    public final Runnable[] c;
    public final an0 d;

    public ndd(String[] strArr, a9d a9dVar, Runnable[] runnableArr, an0 an0Var) {
        this.a = strArr;
        this.b = a9dVar;
        this.c = runnableArr;
        this.d = an0Var;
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
        an0 an0Var = this.d;
        cn.r(an0Var);
        cn.h3(an0Var, 1000L);
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
