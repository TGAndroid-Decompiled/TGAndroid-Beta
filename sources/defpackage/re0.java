package defpackage;

import android.graphics.Bitmap;
import org.telegram.messenger.Utilities;
public final class re0 implements ue0 {
    public final ve0 a;
    public final jzd[] b;
    public final Runnable[] c;
    public final fv5[] d;

    public re0(ve0 ve0Var, jzd[] jzdVarArr, Runnable[] runnableArr, fv5[] fv5VarArr) {
        this.a = ve0Var;
        this.b = jzdVarArr;
        this.c = runnableArr;
        this.d = fv5VarArr;
    }

    @Override
    public final void dispose() {
        ve0 ve0Var = this.a;
        jzd[] jzdVarArr = this.b;
        Runnable[] runnableArr = this.c;
        fv5[] fv5VarArr = this.d;
        jzdVarArr[0] = null;
        if (ve0Var.e.contains(runnableArr)) {
            uq3 uq3Var = Utilities.e;
            uq3Var.getClass();
            for (Runnable runnable : runnableArr) {
                uq3Var.a(runnable);
            }
            ve0Var.e.remove(runnableArr);
        }
        for (fv5 fv5Var : fv5VarArr) {
            Bitmap bitmap = (Bitmap) ve0Var.b.remove(fv5Var);
            ve0Var.c.remove(fv5Var);
            if (bitmap != null) {
                bitmap.recycle();
            }
        }
    }
}
