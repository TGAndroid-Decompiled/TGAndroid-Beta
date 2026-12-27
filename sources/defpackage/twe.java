package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
public final class twe implements TextWatcher {
    public final String[] a;
    public final lse b;
    public final Runnable[] c;
    public final wm0 d;

    public twe(String[] strArr, lse lseVar, Runnable[] runnableArr, wm0 wm0Var) {
        this.a = strArr;
        this.b = lseVar;
        this.c = runnableArr;
        this.d = wm0Var;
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
        wm0 wm0Var = this.d;
        an.r(wm0Var);
        an.i3(wm0Var, 1000L);
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
