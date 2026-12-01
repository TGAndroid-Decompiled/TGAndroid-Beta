package defpackage;

import android.graphics.Bitmap;
import org.telegram.messenger.Utilities;
public final class ee0 implements he0 {
    public final ie0 a;
    public final jyd[] b;
    public final Runnable[] c;
    public final mu5[] d;

    public ee0(ie0 ie0Var, jyd[] jydVarArr, Runnable[] runnableArr, mu5[] mu5VarArr) {
        this.a = ie0Var;
        this.b = jydVarArr;
        this.c = runnableArr;
        this.d = mu5VarArr;
    }

    @Override
    public final void dispose() {
        ie0 ie0Var = this.a;
        jyd[] jydVarArr = this.b;
        Runnable[] runnableArr = this.c;
        mu5[] mu5VarArr = this.d;
        jydVarArr[0] = null;
        if (ie0Var.e.contains(runnableArr)) {
            aq3 aq3Var = Utilities.e;
            aq3Var.getClass();
            for (Runnable runnable : runnableArr) {
                aq3Var.a(runnable);
            }
            ie0Var.e.remove(runnableArr);
        }
        for (mu5 mu5Var : mu5VarArr) {
            Bitmap bitmap = (Bitmap) ie0Var.b.remove(mu5Var);
            ie0Var.c.remove(mu5Var);
            if (bitmap != null) {
                bitmap.recycle();
            }
        }
    }
}
