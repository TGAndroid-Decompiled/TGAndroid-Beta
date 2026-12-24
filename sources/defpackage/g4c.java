package defpackage;

import com.google.android.gms.tasks.TaskCompletionSource;
public abstract class g4c {
    public final pg4[] a;
    public final boolean b;
    public final char c;

    public g4c(pg4[] pg4VarArr, boolean z, int i) {
        this.a = pg4VarArr;
        boolean z2 = false;
        if (pg4VarArr != null && z) {
            z2 = true;
        }
        this.b = z2;
        this.c = i;
    }

    public static f4c b() {
        ?? obj = new Object();
        obj.b = true;
        obj.d = (char) 0;
        return obj;
    }

    public abstract void c(yb5 yb5Var, TaskCompletionSource taskCompletionSource);
}
