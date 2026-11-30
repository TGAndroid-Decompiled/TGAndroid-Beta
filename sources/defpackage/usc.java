package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
public final class usc implements TextWatcher {
    public final String[] a;
    public final fmc b;
    public final Runnable[] c;
    public final j84 d;

    public usc(String[] strArr, fmc fmcVar, Runnable[] runnableArr, j84 j84Var) {
        this.a = strArr;
        this.b = fmcVar;
        this.c = runnableArr;
        this.d = j84Var;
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
        j84 j84Var = this.d;
        gl.r(j84Var);
        gl.e3(j84Var, 1000L);
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
