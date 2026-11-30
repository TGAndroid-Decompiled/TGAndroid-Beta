package defpackage;

import android.graphics.Bitmap;
import org.telegram.messenger.Utilities;
public final class ud0 implements xd0 {
    public final yd0 a;
    public final gxd[] b;
    public final Runnable[] c;
    public final ot5[] d;

    public ud0(yd0 yd0Var, gxd[] gxdVarArr, Runnable[] runnableArr, ot5[] ot5VarArr) {
        this.a = yd0Var;
        this.b = gxdVarArr;
        this.c = runnableArr;
        this.d = ot5VarArr;
    }

    @Override
    public final void dispose() {
        yd0 yd0Var = this.a;
        gxd[] gxdVarArr = this.b;
        Runnable[] runnableArr = this.c;
        ot5[] ot5VarArr = this.d;
        gxdVarArr[0] = null;
        if (yd0Var.e.contains(runnableArr)) {
            gp3 gp3Var = Utilities.e;
            gp3Var.getClass();
            for (Runnable runnable : runnableArr) {
                gp3Var.a(runnable);
            }
            yd0Var.e.remove(runnableArr);
        }
        for (ot5 ot5Var : ot5VarArr) {
            Bitmap bitmap = (Bitmap) yd0Var.b.remove(ot5Var);
            yd0Var.c.remove(ot5Var);
            if (bitmap != null) {
                bitmap.recycle();
            }
        }
    }
}
