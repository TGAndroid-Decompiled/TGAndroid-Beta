package defpackage;

import android.graphics.Bitmap;
import org.telegram.messenger.Utilities;
public final class og0 implements rg0 {
    public final sg0 a;
    public final vfe[] b;
    public final Runnable[] c;
    public final e46[] d;

    public og0(sg0 sg0Var, vfe[] vfeVarArr, Runnable[] runnableArr, e46[] e46VarArr) {
        this.a = sg0Var;
        this.b = vfeVarArr;
        this.c = runnableArr;
        this.d = e46VarArr;
    }

    @Override
    public final void dispose() {
        sg0 sg0Var = this.a;
        vfe[] vfeVarArr = this.b;
        Runnable[] runnableArr = this.c;
        e46[] e46VarArr = this.d;
        vfeVarArr[0] = null;
        if (sg0Var.e.contains(runnableArr)) {
            nv3 nv3Var = Utilities.e;
            nv3Var.getClass();
            for (Runnable runnable : runnableArr) {
                nv3Var.a(runnable);
            }
            sg0Var.e.remove(runnableArr);
        }
        for (e46 e46Var : e46VarArr) {
            Bitmap bitmap = (Bitmap) sg0Var.b.remove(e46Var);
            sg0Var.c.remove(e46Var);
            if (bitmap != null) {
                bitmap.recycle();
            }
        }
    }
}
