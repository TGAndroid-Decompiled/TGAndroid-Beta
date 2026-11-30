package defpackage;

import com.google.android.gms.tasks.TaskCompletionSource;
public abstract class unb {
    public final l94[] a;
    public final boolean b;
    public final char c;

    public unb(l94[] l94VarArr, boolean z, int i) {
        this.a = l94VarArr;
        boolean z2 = false;
        if (l94VarArr != null && z) {
            z2 = true;
        }
        this.b = z2;
        this.c = i;
    }

    public static tnb b() {
        ?? obj = new Object();
        obj.b = true;
        obj.d = (char) 0;
        return obj;
    }

    public abstract void c(v15 v15Var, TaskCompletionSource taskCompletionSource);
}
