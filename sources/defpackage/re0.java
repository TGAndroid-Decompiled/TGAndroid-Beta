package defpackage;

import android.graphics.Bitmap;
import org.telegram.messenger.Utilities;
public final class re0 implements ue0 {
    public final ve0 a;
    public final kzd[] b;
    public final Runnable[] c;
    public final gv5[] d;

    public re0(ve0 ve0Var, kzd[] kzdVarArr, Runnable[] runnableArr, gv5[] gv5VarArr) {
        this.a = ve0Var;
        this.b = kzdVarArr;
        this.c = runnableArr;
        this.d = gv5VarArr;
    }

    @Override
    public final void dispose() {
        ve0 ve0Var = this.a;
        kzd[] kzdVarArr = this.b;
        Runnable[] runnableArr = this.c;
        gv5[] gv5VarArr = this.d;
        kzdVarArr[0] = null;
        if (ve0Var.e.contains(runnableArr)) {
            uq3 uq3Var = Utilities.e;
            uq3Var.getClass();
            for (Runnable runnable : runnableArr) {
                uq3Var.a(runnable);
            }
            ve0Var.e.remove(runnableArr);
        }
        for (gv5 gv5Var : gv5VarArr) {
            Bitmap bitmap = (Bitmap) ve0Var.b.remove(gv5Var);
            ve0Var.c.remove(gv5Var);
            if (bitmap != null) {
                bitmap.recycle();
            }
        }
    }
}
