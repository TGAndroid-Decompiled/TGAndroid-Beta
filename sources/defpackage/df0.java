package defpackage;

import android.graphics.Bitmap;
import org.telegram.messenger.Utilities;
public final class df0 implements gf0 {
    public final hf0 a;
    public final z6e[] b;
    public final Runnable[] c;
    public final iy5[] d;

    public df0(hf0 hf0Var, z6e[] z6eVarArr, Runnable[] runnableArr, iy5[] iy5VarArr) {
        this.a = hf0Var;
        this.b = z6eVarArr;
        this.c = runnableArr;
        this.d = iy5VarArr;
    }

    @Override
    public final void dispose() {
        hf0 hf0Var = this.a;
        z6e[] z6eVarArr = this.b;
        Runnable[] runnableArr = this.c;
        iy5[] iy5VarArr = this.d;
        z6eVarArr[0] = null;
        if (hf0Var.e.contains(runnableArr)) {
            wr3 wr3Var = Utilities.e;
            wr3Var.getClass();
            for (Runnable runnable : runnableArr) {
                wr3Var.a(runnable);
            }
            hf0Var.e.remove(runnableArr);
        }
        for (iy5 iy5Var : iy5VarArr) {
            Bitmap bitmap = (Bitmap) hf0Var.b.remove(iy5Var);
            hf0Var.c.remove(iy5Var);
            if (bitmap != null) {
                bitmap.recycle();
            }
        }
    }
}
