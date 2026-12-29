package defpackage;

import com.google.android.gms.tasks.TaskCompletionSource;
public abstract class uhe {
    public final tc4[] a;
    public final boolean b;
    public final char c;

    public uhe(tc4[] tc4VarArr, boolean z, int i) {
        this.a = tc4VarArr;
        boolean z2 = false;
        if (tc4VarArr != null && z) {
            z2 = true;
        }
        this.b = z2;
        this.c = i;
    }

    public static the b() {
        ?? obj = new Object();
        obj.b = true;
        obj.d = (char) 0;
        return obj;
    }

    public abstract void c(q75 q75Var, TaskCompletionSource taskCompletionSource);
}
