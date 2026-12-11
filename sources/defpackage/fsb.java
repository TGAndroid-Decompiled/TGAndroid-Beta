package defpackage;

import com.google.android.gms.tasks.TaskCompletionSource;
public abstract class fsb {
    public final hb4[] a;
    public final boolean b;
    public final char c;

    public fsb(hb4[] hb4VarArr, boolean z, int i) {
        this.a = hb4VarArr;
        boolean z2 = false;
        if (hb4VarArr != null && z) {
            z2 = true;
        }
        this.b = z2;
        this.c = i;
    }

    public static esb b() {
        ?? obj = new Object();
        obj.b = true;
        obj.d = (char) 0;
        return obj;
    }

    public abstract void c(h55 h55Var, TaskCompletionSource taskCompletionSource);
}
