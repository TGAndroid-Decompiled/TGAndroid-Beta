package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
public final class abd implements TextWatcher {
    public final String[] a;
    public final mad b;
    public final Runnable[] c;
    public final zl0 d;

    public abd(String[] strArr, mad madVar, Runnable[] runnableArr, zl0 zl0Var) {
        this.a = strArr;
        this.b = madVar;
        this.c = runnableArr;
        this.d = zl0Var;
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
        zl0 zl0Var = this.d;
        cm.r(zl0Var);
        cm.g3(zl0Var, 1000L);
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
