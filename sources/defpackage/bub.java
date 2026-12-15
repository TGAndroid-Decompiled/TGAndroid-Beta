package defpackage;

import com.google.android.gms.tasks.TaskCompletionSource;
public abstract class bub {
    public final yb4[] a;
    public final boolean b;
    public final char c;

    public bub(yb4[] yb4VarArr, boolean z, int i) {
        this.a = yb4VarArr;
        boolean z2 = false;
        if (yb4VarArr != null && z) {
            z2 = true;
        }
        this.b = z2;
        this.c = i;
    }

    public static aub b() {
        ?? obj = new Object();
        obj.b = true;
        obj.d = (char) 0;
        return obj;
    }

    public abstract void c(z55 z55Var, TaskCompletionSource taskCompletionSource);
}
