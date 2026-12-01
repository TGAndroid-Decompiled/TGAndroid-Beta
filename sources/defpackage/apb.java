package defpackage;

import com.google.android.gms.tasks.TaskCompletionSource;
public abstract class apb {
    public final ha4[] a;
    public final boolean b;
    public final char c;

    public apb(ha4[] ha4VarArr, boolean z, int i) {
        this.a = ha4VarArr;
        boolean z2 = false;
        if (ha4VarArr != null && z) {
            z2 = true;
        }
        this.b = z2;
        this.c = i;
    }

    public static zob b() {
        ?? obj = new Object();
        obj.b = true;
        obj.d = (char) 0;
        return obj;
    }

    public abstract void c(t25 t25Var, TaskCompletionSource taskCompletionSource);
}
