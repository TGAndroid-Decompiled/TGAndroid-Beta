package defpackage;

import android.graphics.Bitmap;
import org.telegram.messenger.Utilities;
public final class mf0 implements pf0 {
    public final qf0 a;
    public final p2h[] b;
    public final Runnable[] c;
    public final cv5[] d;

    public mf0(qf0 qf0Var, p2h[] p2hVarArr, Runnable[] runnableArr, cv5[] cv5VarArr) {
        this.a = qf0Var;
        this.b = p2hVarArr;
        this.c = runnableArr;
        this.d = cv5VarArr;
    }

    @Override
    public final void dispose() {
        qf0 qf0Var = this.a;
        p2h[] p2hVarArr = this.b;
        Runnable[] runnableArr = this.c;
        cv5[] cv5VarArr = this.d;
        p2hVarArr[0] = null;
        if (qf0Var.e.contains(runnableArr)) {
            tq3 tq3Var = Utilities.e;
            tq3Var.getClass();
            for (Runnable runnable : runnableArr) {
                tq3Var.a(runnable);
            }
            qf0Var.e.remove(runnableArr);
        }
        for (cv5 cv5Var : cv5VarArr) {
            Bitmap bitmap = (Bitmap) qf0Var.b.remove(cv5Var);
            qf0Var.c.remove(cv5Var);
            if (bitmap != null) {
                bitmap.recycle();
            }
        }
    }
}
