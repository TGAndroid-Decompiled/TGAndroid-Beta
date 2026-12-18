package defpackage;

import android.graphics.Bitmap;
import org.telegram.messenger.Utilities;
public final class of0 implements rf0 {
    public final sf0 a;
    public final nee[] b;
    public final Runnable[] c;
    public final a36[] d;

    public of0(sf0 sf0Var, nee[] neeVarArr, Runnable[] runnableArr, a36[] a36VarArr) {
        this.a = sf0Var;
        this.b = neeVarArr;
        this.c = runnableArr;
        this.d = a36VarArr;
    }

    @Override
    public final void dispose() {
        sf0 sf0Var = this.a;
        nee[] neeVarArr = this.b;
        Runnable[] runnableArr = this.c;
        a36[] a36VarArr = this.d;
        neeVarArr[0] = null;
        if (sf0Var.e.contains(runnableArr)) {
            iu3 iu3Var = Utilities.e;
            iu3Var.getClass();
            for (Runnable runnable : runnableArr) {
                iu3Var.a(runnable);
            }
            sf0Var.e.remove(runnableArr);
        }
        for (a36 a36Var : a36VarArr) {
            Bitmap bitmap = (Bitmap) sf0Var.b.remove(a36Var);
            sf0Var.c.remove(a36Var);
            if (bitmap != null) {
                bitmap.recycle();
            }
        }
    }
}
