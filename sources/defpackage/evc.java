package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
public final class evc implements TextWatcher {
    public final String[] a;
    public final ooc b;
    public final Runnable[] c;
    public final g94 d;

    public evc(String[] strArr, ooc oocVar, Runnable[] runnableArr, g94 g94Var) {
        this.a = strArr;
        this.b = oocVar;
        this.c = runnableArr;
        this.d = g94Var;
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
        g94 g94Var = this.d;
        gl.r(g94Var);
        gl.e3(g94Var, 1000L);
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
