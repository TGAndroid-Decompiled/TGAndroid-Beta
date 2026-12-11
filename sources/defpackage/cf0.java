package defpackage;

import android.graphics.Bitmap;
import org.telegram.messenger.Utilities;
public final class cf0 implements ff0 {
    public final gf0 a;
    public final p1e[] b;
    public final Runnable[] c;
    public final ww5[] d;

    public cf0(gf0 gf0Var, p1e[] p1eVarArr, Runnable[] runnableArr, ww5[] ww5VarArr) {
        this.a = gf0Var;
        this.b = p1eVarArr;
        this.c = runnableArr;
        this.d = ww5VarArr;
    }

    @Override
    public final void dispose() {
        gf0 gf0Var = this.a;
        p1e[] p1eVarArr = this.b;
        Runnable[] runnableArr = this.c;
        ww5[] ww5VarArr = this.d;
        p1eVarArr[0] = null;
        if (gf0Var.e.contains(runnableArr)) {
            cr3 cr3Var = Utilities.e;
            cr3Var.getClass();
            for (Runnable runnable : runnableArr) {
                cr3Var.a(runnable);
            }
            gf0Var.e.remove(runnableArr);
        }
        for (ww5 ww5Var : ww5VarArr) {
            Bitmap bitmap = (Bitmap) gf0Var.b.remove(ww5Var);
            gf0Var.c.remove(ww5Var);
            if (bitmap != null) {
                bitmap.recycle();
            }
        }
    }
}
