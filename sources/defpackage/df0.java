package defpackage;

import android.graphics.Bitmap;
import org.telegram.messenger.Utilities;
public final class df0 implements gf0 {
    public final hf0 a;
    public final r3e[] b;
    public final Runnable[] c;
    public final ux5[] d;

    public df0(hf0 hf0Var, r3e[] r3eVarArr, Runnable[] runnableArr, ux5[] ux5VarArr) {
        this.a = hf0Var;
        this.b = r3eVarArr;
        this.c = runnableArr;
        this.d = ux5VarArr;
    }

    @Override
    public final void dispose() {
        hf0 hf0Var = this.a;
        r3e[] r3eVarArr = this.b;
        Runnable[] runnableArr = this.c;
        ux5[] ux5VarArr = this.d;
        r3eVarArr[0] = null;
        if (hf0Var.e.contains(runnableArr)) {
            sr3 sr3Var = Utilities.e;
            sr3Var.getClass();
            for (Runnable runnable : runnableArr) {
                sr3Var.a(runnable);
            }
            hf0Var.e.remove(runnableArr);
        }
        for (ux5 ux5Var : ux5VarArr) {
            Bitmap bitmap = (Bitmap) hf0Var.b.remove(ux5Var);
            hf0Var.c.remove(ux5Var);
            if (bitmap != null) {
                bitmap.recycle();
            }
        }
    }
}
