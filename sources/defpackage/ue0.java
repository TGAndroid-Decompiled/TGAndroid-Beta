package defpackage;

import android.graphics.Bitmap;
import org.telegram.messenger.Utilities;
public final class ue0 implements xe0 {
    public final ye0 a;
    public final vvd[] b;
    public final Runnable[] c;
    public final gt5[] d;

    public ue0(ye0 ye0Var, vvd[] vvdVarArr, Runnable[] runnableArr, gt5[] gt5VarArr) {
        this.a = ye0Var;
        this.b = vvdVarArr;
        this.c = runnableArr;
        this.d = gt5VarArr;
    }

    @Override
    public final void dispose() {
        ye0 ye0Var = this.a;
        vvd[] vvdVarArr = this.b;
        Runnable[] runnableArr = this.c;
        gt5[] gt5VarArr = this.d;
        vvdVarArr[0] = null;
        if (ye0Var.e.contains(runnableArr)) {
            aq3 aq3Var = Utilities.e;
            aq3Var.getClass();
            for (Runnable runnable : runnableArr) {
                aq3Var.a(runnable);
            }
            ye0Var.e.remove(runnableArr);
        }
        for (gt5 gt5Var : gt5VarArr) {
            Bitmap bitmap = (Bitmap) ye0Var.b.remove(gt5Var);
            ye0Var.c.remove(gt5Var);
            if (bitmap != null) {
                bitmap.recycle();
            }
        }
    }
}
