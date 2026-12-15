package defpackage;

import android.graphics.Bitmap;
import org.telegram.messenger.Utilities;
public final class df0 implements gf0 {
    public final hf0 a;
    public final h3e[] b;
    public final Runnable[] c;
    public final sx5[] d;

    public df0(hf0 hf0Var, h3e[] h3eVarArr, Runnable[] runnableArr, sx5[] sx5VarArr) {
        this.a = hf0Var;
        this.b = h3eVarArr;
        this.c = runnableArr;
        this.d = sx5VarArr;
    }

    @Override
    public final void dispose() {
        hf0 hf0Var = this.a;
        h3e[] h3eVarArr = this.b;
        Runnable[] runnableArr = this.c;
        sx5[] sx5VarArr = this.d;
        h3eVarArr[0] = null;
        if (hf0Var.e.contains(runnableArr)) {
            qr3 qr3Var = Utilities.e;
            qr3Var.getClass();
            for (Runnable runnable : runnableArr) {
                qr3Var.a(runnable);
            }
            hf0Var.e.remove(runnableArr);
        }
        for (sx5 sx5Var : sx5VarArr) {
            Bitmap bitmap = (Bitmap) hf0Var.b.remove(sx5Var);
            hf0Var.c.remove(sx5Var);
            if (bitmap != null) {
                bitmap.recycle();
            }
        }
    }
}
