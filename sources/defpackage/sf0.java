package defpackage;

import android.graphics.Bitmap;
import org.telegram.messenger.Utilities;
public final class sf0 implements vf0 {
    public final wf0 a;
    public final crg[] b;
    public final Runnable[] c;
    public final ly5[] d;

    public sf0(wf0 wf0Var, crg[] crgVarArr, Runnable[] runnableArr, ly5[] ly5VarArr) {
        this.a = wf0Var;
        this.b = crgVarArr;
        this.c = runnableArr;
        this.d = ly5VarArr;
    }

    @Override
    public final void dispose() {
        wf0 wf0Var = this.a;
        crg[] crgVarArr = this.b;
        Runnable[] runnableArr = this.c;
        ly5[] ly5VarArr = this.d;
        crgVarArr[0] = null;
        if (wf0Var.e.contains(runnableArr)) {
            is3 is3Var = Utilities.e;
            is3Var.getClass();
            for (Runnable runnable : runnableArr) {
                is3Var.a(runnable);
            }
            wf0Var.e.remove(runnableArr);
        }
        for (ly5 ly5Var : ly5VarArr) {
            Bitmap bitmap = (Bitmap) wf0Var.b.remove(ly5Var);
            wf0Var.c.remove(ly5Var);
            if (bitmap != null) {
                bitmap.recycle();
            }
        }
    }
}
