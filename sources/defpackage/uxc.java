package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
public final class uxc implements TextWatcher {
    public final String[] a;
    public final umc b;
    public final Runnable[] c;
    public final yk0 d;

    public uxc(String[] strArr, umc umcVar, Runnable[] runnableArr, yk0 yk0Var) {
        this.a = strArr;
        this.b = umcVar;
        this.c = runnableArr;
        this.d = yk0Var;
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
        yk0 yk0Var = this.d;
        pl.r(yk0Var);
        pl.f3(yk0Var, 1000L);
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
