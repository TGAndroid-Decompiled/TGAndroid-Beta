package defpackage;

import android.graphics.Bitmap;
import org.telegram.messenger.Utilities;
public final class df0 implements gf0 {
    public final hf0 a;
    public final t3e[] b;
    public final Runnable[] c;
    public final vx5[] d;

    public df0(hf0 hf0Var, t3e[] t3eVarArr, Runnable[] runnableArr, vx5[] vx5VarArr) {
        this.a = hf0Var;
        this.b = t3eVarArr;
        this.c = runnableArr;
        this.d = vx5VarArr;
    }

    @Override
    public final void dispose() {
        hf0 hf0Var = this.a;
        t3e[] t3eVarArr = this.b;
        Runnable[] runnableArr = this.c;
        vx5[] vx5VarArr = this.d;
        t3eVarArr[0] = null;
        if (hf0Var.e.contains(runnableArr)) {
            tr3 tr3Var = Utilities.e;
            tr3Var.getClass();
            for (Runnable runnable : runnableArr) {
                tr3Var.a(runnable);
            }
            hf0Var.e.remove(runnableArr);
        }
        for (vx5 vx5Var : vx5VarArr) {
            Bitmap bitmap = (Bitmap) hf0Var.b.remove(vx5Var);
            hf0Var.c.remove(vx5Var);
            if (bitmap != null) {
                bitmap.recycle();
            }
        }
    }
}
