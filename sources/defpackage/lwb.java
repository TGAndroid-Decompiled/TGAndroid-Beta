package defpackage;

import com.google.android.gms.tasks.TaskCompletionSource;
public abstract class lwb {
    public final vb4[] a;
    public final boolean b;
    public final char c;

    public lwb(vb4[] vb4VarArr, boolean z, int i) {
        this.a = vb4VarArr;
        boolean z2 = false;
        if (vb4VarArr != null && z) {
            z2 = true;
        }
        this.b = z2;
        this.c = i;
    }

    public static kwb b() {
        ?? obj = new Object();
        obj.b = true;
        obj.d = (char) 0;
        return obj;
    }

    public abstract void c(k65 k65Var, TaskCompletionSource taskCompletionSource);
}
