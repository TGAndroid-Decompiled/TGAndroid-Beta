package defpackage;

import android.graphics.Bitmap;
import org.telegram.messenger.Utilities;
public final class lg0 implements og0 {
    public final pg0 a;
    public final k0g[] b;
    public final Runnable[] c;
    public final z36[] d;

    public lg0(pg0 pg0Var, k0g[] k0gVarArr, Runnable[] runnableArr, z36[] z36VarArr) {
        this.a = pg0Var;
        this.b = k0gVarArr;
        this.c = runnableArr;
        this.d = z36VarArr;
    }

    @Override
    public final void dispose() {
        pg0 pg0Var = this.a;
        k0g[] k0gVarArr = this.b;
        Runnable[] runnableArr = this.c;
        z36[] z36VarArr = this.d;
        k0gVarArr[0] = null;
        if (pg0Var.e.contains(runnableArr)) {
            jv3 jv3Var = Utilities.e;
            jv3Var.getClass();
            for (Runnable runnable : runnableArr) {
                jv3Var.a(runnable);
            }
            pg0Var.e.remove(runnableArr);
        }
        for (z36 z36Var : z36VarArr) {
            Bitmap bitmap = (Bitmap) pg0Var.b.remove(z36Var);
            pg0Var.c.remove(z36Var);
            if (bitmap != null) {
                bitmap.recycle();
            }
        }
    }
}
