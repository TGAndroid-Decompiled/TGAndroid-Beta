package defpackage;

import com.google.android.gms.tasks.TaskCompletionSource;
public abstract class upb {
    public final bb4[] a;
    public final boolean b;
    public final char c;

    public upb(bb4[] bb4VarArr, boolean z, int i) {
        this.a = bb4VarArr;
        boolean z2 = false;
        if (bb4VarArr != null && z) {
            z2 = true;
        }
        this.b = z2;
        this.c = i;
    }

    public static tpb b() {
        ?? obj = new Object();
        obj.b = true;
        obj.d = (char) 0;
        return obj;
    }

    public abstract void c(o35 o35Var, TaskCompletionSource taskCompletionSource);
}
