package defpackage;

import com.google.android.gms.tasks.TaskCompletionSource;
public abstract class tpb {
    public final ab4[] a;
    public final boolean b;
    public final char c;

    public tpb(ab4[] ab4VarArr, boolean z, int i) {
        this.a = ab4VarArr;
        boolean z2 = false;
        if (ab4VarArr != null && z) {
            z2 = true;
        }
        this.b = z2;
        this.c = i;
    }

    public static spb b() {
        ?? obj = new Object();
        obj.b = true;
        obj.d = (char) 0;
        return obj;
    }

    public abstract void c(m35 m35Var, TaskCompletionSource taskCompletionSource);
}
