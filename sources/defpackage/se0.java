package defpackage;

import android.graphics.Bitmap;
import org.telegram.messenger.Utilities;
public final class se0 implements ve0 {
    public final we0 a;
    public final z0e[] b;
    public final Runnable[] c;
    public final pv5[] d;

    public se0(we0 we0Var, z0e[] z0eVarArr, Runnable[] runnableArr, pv5[] pv5VarArr) {
        this.a = we0Var;
        this.b = z0eVarArr;
        this.c = runnableArr;
        this.d = pv5VarArr;
    }

    @Override
    public final void dispose() {
        we0 we0Var = this.a;
        z0e[] z0eVarArr = this.b;
        Runnable[] runnableArr = this.c;
        pv5[] pv5VarArr = this.d;
        z0eVarArr[0] = null;
        if (we0Var.e.contains(runnableArr)) {
            vq3 vq3Var = Utilities.e;
            vq3Var.getClass();
            for (Runnable runnable : runnableArr) {
                vq3Var.a(runnable);
            }
            we0Var.e.remove(runnableArr);
        }
        for (pv5 pv5Var : pv5VarArr) {
            Bitmap bitmap = (Bitmap) we0Var.b.remove(pv5Var);
            we0Var.c.remove(pv5Var);
            if (bitmap != null) {
                bitmap.recycle();
            }
        }
    }
}
