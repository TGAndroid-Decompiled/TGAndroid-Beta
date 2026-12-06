package defpackage;

import com.google.android.gms.tasks.TaskCompletionSource;
public abstract class orb {
    public final eb4[] a;
    public final boolean b;
    public final char c;

    public orb(eb4[] eb4VarArr, boolean z, int i) {
        this.a = eb4VarArr;
        boolean z2 = false;
        if (eb4VarArr != null && z) {
            z2 = true;
        }
        this.b = z2;
        this.c = i;
    }

    public static nrb b() {
        ?? obj = new Object();
        obj.b = true;
        obj.d = (char) 0;
        return obj;
    }

    public abstract void c(c45 c45Var, TaskCompletionSource taskCompletionSource);
}
