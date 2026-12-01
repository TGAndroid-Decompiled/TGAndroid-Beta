package defpackage;

import android.graphics.Bitmap;
import org.telegram.messenger.Utilities;
public final class ee0 implements he0 {
    public final ie0 a;
    public final kyd[] b;
    public final Runnable[] c;
    public final lu5[] d;

    public ee0(ie0 ie0Var, kyd[] kydVarArr, Runnable[] runnableArr, lu5[] lu5VarArr) {
        this.a = ie0Var;
        this.b = kydVarArr;
        this.c = runnableArr;
        this.d = lu5VarArr;
    }

    @Override
    public final void dispose() {
        ie0 ie0Var = this.a;
        kyd[] kydVarArr = this.b;
        Runnable[] runnableArr = this.c;
        lu5[] lu5VarArr = this.d;
        kydVarArr[0] = null;
        if (ie0Var.e.contains(runnableArr)) {
            zp3 zp3Var = Utilities.e;
            zp3Var.getClass();
            for (Runnable runnable : runnableArr) {
                zp3Var.a(runnable);
            }
            ie0Var.e.remove(runnableArr);
        }
        for (lu5 lu5Var : lu5VarArr) {
            Bitmap bitmap = (Bitmap) ie0Var.b.remove(lu5Var);
            ie0Var.c.remove(lu5Var);
            if (bitmap != null) {
                bitmap.recycle();
            }
        }
    }
}
