package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
public final class czf implements TextWatcher {
    public final String[] a;
    public final psf b;
    public final Runnable[] c;
    public final ul0 d;

    public czf(String[] strArr, psf psfVar, Runnable[] runnableArr, ul0 ul0Var) {
        this.a = strArr;
        this.b = psfVar;
        this.c = runnableArr;
        this.d = ul0Var;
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
        ul0 ul0Var = this.d;
        pm.r(ul0Var);
        pm.i3(ul0Var, 1000L);
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
