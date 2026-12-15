package defpackage;

import android.graphics.Bitmap;
import org.telegram.messenger.Utilities;
public final class df0 implements gf0 {
    public final hf0 a;
    public final v3e[] b;
    public final Runnable[] c;
    public final xx5[] d;

    public df0(hf0 hf0Var, v3e[] v3eVarArr, Runnable[] runnableArr, xx5[] xx5VarArr) {
        this.a = hf0Var;
        this.b = v3eVarArr;
        this.c = runnableArr;
        this.d = xx5VarArr;
    }

    @Override
    public final void dispose() {
        hf0 hf0Var = this.a;
        v3e[] v3eVarArr = this.b;
        Runnable[] runnableArr = this.c;
        xx5[] xx5VarArr = this.d;
        v3eVarArr[0] = null;
        if (hf0Var.e.contains(runnableArr)) {
            tr3 tr3Var = Utilities.e;
            tr3Var.getClass();
            for (Runnable runnable : runnableArr) {
                tr3Var.a(runnable);
            }
            hf0Var.e.remove(runnableArr);
        }
        for (xx5 xx5Var : xx5VarArr) {
            Bitmap bitmap = (Bitmap) hf0Var.b.remove(xx5Var);
            hf0Var.c.remove(xx5Var);
            if (bitmap != null) {
                bitmap.recycle();
            }
        }
    }
}
