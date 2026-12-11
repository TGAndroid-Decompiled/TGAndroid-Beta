package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
public final class lyc implements TextWatcher {
    public final String[] a;
    public final xvc b;
    public final Runnable[] c;
    public final kl0 d;

    public lyc(String[] strArr, xvc xvcVar, Runnable[] runnableArr, kl0 kl0Var) {
        this.a = strArr;
        this.b = xvcVar;
        this.c = runnableArr;
        this.d = kl0Var;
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
        kl0 kl0Var = this.d;
        am.r(kl0Var);
        am.g3(kl0Var, 1000L);
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
