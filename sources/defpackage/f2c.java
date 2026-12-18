package defpackage;

import com.google.android.gms.tasks.TaskCompletionSource;
public abstract class f2c {
    public final lf4[] a;
    public final boolean b;
    public final char c;

    public f2c(lf4[] lf4VarArr, boolean z, int i) {
        this.a = lf4VarArr;
        boolean z2 = false;
        if (lf4VarArr != null && z) {
            z2 = true;
        }
        this.b = z2;
        this.c = i;
    }

    public static e2c b() {
        ?? obj = new Object();
        obj.b = true;
        obj.d = (char) 0;
        return obj;
    }

    public abstract void c(oa5 oa5Var, TaskCompletionSource taskCompletionSource);
}
