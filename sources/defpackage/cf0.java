package defpackage;

import android.graphics.Bitmap;
import org.telegram.messenger.Utilities;
public final class cf0 implements ff0 {
    public final gf0 a;
    public final w1e[] b;
    public final Runnable[] c;
    public final yw5[] d;

    public cf0(gf0 gf0Var, w1e[] w1eVarArr, Runnable[] runnableArr, yw5[] yw5VarArr) {
        this.a = gf0Var;
        this.b = w1eVarArr;
        this.c = runnableArr;
        this.d = yw5VarArr;
    }

    @Override
    public final void dispose() {
        gf0 gf0Var = this.a;
        w1e[] w1eVarArr = this.b;
        Runnable[] runnableArr = this.c;
        yw5[] yw5VarArr = this.d;
        w1eVarArr[0] = null;
        if (gf0Var.e.contains(runnableArr)) {
            dr3 dr3Var = Utilities.e;
            dr3Var.getClass();
            for (Runnable runnable : runnableArr) {
                dr3Var.a(runnable);
            }
            gf0Var.e.remove(runnableArr);
        }
        for (yw5 yw5Var : yw5VarArr) {
            Bitmap bitmap = (Bitmap) gf0Var.b.remove(yw5Var);
            gf0Var.c.remove(yw5Var);
            if (bitmap != null) {
                bitmap.recycle();
            }
        }
    }
}
