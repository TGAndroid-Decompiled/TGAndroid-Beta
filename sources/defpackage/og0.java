package defpackage;

import android.graphics.Bitmap;
import org.telegram.messenger.Utilities;
public final class og0 implements rg0 {
    public final sg0 a;
    public final dhe[] b;
    public final Runnable[] c;
    public final h46[] d;

    public og0(sg0 sg0Var, dhe[] dheVarArr, Runnable[] runnableArr, h46[] h46VarArr) {
        this.a = sg0Var;
        this.b = dheVarArr;
        this.c = runnableArr;
        this.d = h46VarArr;
    }

    @Override
    public final void dispose() {
        sg0 sg0Var = this.a;
        dhe[] dheVarArr = this.b;
        Runnable[] runnableArr = this.c;
        h46[] h46VarArr = this.d;
        dheVarArr[0] = null;
        if (sg0Var.e.contains(runnableArr)) {
            pv3 pv3Var = Utilities.e;
            pv3Var.getClass();
            for (Runnable runnable : runnableArr) {
                pv3Var.a(runnable);
            }
            sg0Var.e.remove(runnableArr);
        }
        for (h46 h46Var : h46VarArr) {
            Bitmap bitmap = (Bitmap) sg0Var.b.remove(h46Var);
            sg0Var.c.remove(h46Var);
            if (bitmap != null) {
                bitmap.recycle();
            }
        }
    }
}
