package defpackage;

import com.google.android.gms.tasks.TaskCompletionSource;
public abstract class lnd {
    public final ig4[] a;
    public final boolean b;
    public final char c;

    public lnd(ig4[] ig4VarArr, boolean z, int i) {
        this.a = ig4VarArr;
        boolean z2 = false;
        if (ig4VarArr != null && z) {
            z2 = true;
        }
        this.b = z2;
        this.c = i;
    }

    public static knd b() {
        ?? obj = new Object();
        obj.b = true;
        obj.d = (char) 0;
        return obj;
    }

    public abstract void c(sb5 sb5Var, TaskCompletionSource taskCompletionSource);
}
