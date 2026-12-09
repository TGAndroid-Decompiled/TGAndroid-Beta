package defpackage;

import com.google.android.gms.tasks.TaskCompletionSource;
public abstract class jsb {
    public final ib4[] a;
    public final boolean b;
    public final char c;

    public jsb(ib4[] ib4VarArr, boolean z, int i) {
        this.a = ib4VarArr;
        boolean z2 = false;
        if (ib4VarArr != null && z) {
            z2 = true;
        }
        this.b = z2;
        this.c = i;
    }

    public static isb b() {
        ?? obj = new Object();
        obj.b = true;
        obj.d = (char) 0;
        return obj;
    }

    public abstract void c(h55 h55Var, TaskCompletionSource taskCompletionSource);
}
