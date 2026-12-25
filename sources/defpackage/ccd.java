package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
public final class ccd implements TextWatcher {
    public final String[] a;
    public final l9d b;
    public final Runnable[] c;
    public final zm0 d;

    public ccd(String[] strArr, l9d l9dVar, Runnable[] runnableArr, zm0 zm0Var) {
        this.a = strArr;
        this.b = l9dVar;
        this.c = runnableArr;
        this.d = zm0Var;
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
        zm0 zm0Var = this.d;
        cn.r(zm0Var);
        cn.h3(zm0Var, 1000L);
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
