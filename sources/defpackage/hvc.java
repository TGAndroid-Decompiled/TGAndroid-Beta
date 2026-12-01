package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
public final class hvc implements TextWatcher {
    public final String[] a;
    public final roc b;
    public final Runnable[] c;
    public final h94 d;

    public hvc(String[] strArr, roc rocVar, Runnable[] runnableArr, h94 h94Var) {
        this.a = strArr;
        this.b = rocVar;
        this.c = runnableArr;
        this.d = h94Var;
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
        h94 h94Var = this.d;
        gl.r(h94Var);
        gl.e3(h94Var, 1000L);
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
