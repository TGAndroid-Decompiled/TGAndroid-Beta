package defpackage;

import android.graphics.Bitmap;
import org.telegram.messenger.Utilities;
public final class sf0 implements vf0 {
    public final wf0 a;
    public final uug[] b;
    public final Runnable[] c;
    public final my5[] d;

    public sf0(wf0 wf0Var, uug[] uugVarArr, Runnable[] runnableArr, my5[] my5VarArr) {
        this.a = wf0Var;
        this.b = uugVarArr;
        this.c = runnableArr;
        this.d = my5VarArr;
    }

    @Override
    public final void dispose() {
        wf0 wf0Var = this.a;
        uug[] uugVarArr = this.b;
        Runnable[] runnableArr = this.c;
        my5[] my5VarArr = this.d;
        uugVarArr[0] = null;
        if (wf0Var.e.contains(runnableArr)) {
            js3 js3Var = Utilities.e;
            js3Var.getClass();
            for (Runnable runnable : runnableArr) {
                js3Var.a(runnable);
            }
            wf0Var.e.remove(runnableArr);
        }
        for (my5 my5Var : my5VarArr) {
            Bitmap bitmap = (Bitmap) wf0Var.b.remove(my5Var);
            wf0Var.c.remove(my5Var);
            if (bitmap != null) {
                bitmap.recycle();
            }
        }
    }
}
