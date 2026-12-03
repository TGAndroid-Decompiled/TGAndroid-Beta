package defpackage;

import android.graphics.Bitmap;
import org.telegram.messenger.Utilities;
public final class se0 implements ve0 {
    public final we0 a;
    public final jzd[] b;
    public final Runnable[] c;
    public final hv5[] d;

    public se0(we0 we0Var, jzd[] jzdVarArr, Runnable[] runnableArr, hv5[] hv5VarArr) {
        this.a = we0Var;
        this.b = jzdVarArr;
        this.c = runnableArr;
        this.d = hv5VarArr;
    }

    @Override
    public final void dispose() {
        we0 we0Var = this.a;
        jzd[] jzdVarArr = this.b;
        Runnable[] runnableArr = this.c;
        hv5[] hv5VarArr = this.d;
        jzdVarArr[0] = null;
        if (we0Var.e.contains(runnableArr)) {
            vq3 vq3Var = Utilities.e;
            vq3Var.getClass();
            for (Runnable runnable : runnableArr) {
                vq3Var.a(runnable);
            }
            we0Var.e.remove(runnableArr);
        }
        for (hv5 hv5Var : hv5VarArr) {
            Bitmap bitmap = (Bitmap) we0Var.b.remove(hv5Var);
            we0Var.c.remove(hv5Var);
            if (bitmap != null) {
                bitmap.recycle();
            }
        }
    }
}
