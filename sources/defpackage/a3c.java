package defpackage;

import com.google.android.gms.tasks.TaskCompletionSource;
public abstract class a3c {
    public final ng4[] a;
    public final boolean b;
    public final char c;

    public a3c(ng4[] ng4VarArr, boolean z, int i) {
        this.a = ng4VarArr;
        boolean z2 = false;
        if (ng4VarArr != null && z) {
            z2 = true;
        }
        this.b = z2;
        this.c = i;
    }

    public static z2c b() {
        ?? obj = new Object();
        obj.b = true;
        obj.d = (char) 0;
        return obj;
    }

    public abstract void c(vb5 vb5Var, TaskCompletionSource taskCompletionSource);
}
