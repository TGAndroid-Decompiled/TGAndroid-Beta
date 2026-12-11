package defpackage;
public abstract class g1f {
    public static final void a(vpc vpcVar, np npVar, r86 r86Var) {
        AutoCloseable autoCloseable;
        npVar.getClass();
        r86Var.getClass();
        wpc wpcVar = vpcVar.a;
        synchronized (wpcVar.a) {
            autoCloseable = (AutoCloseable) wpcVar.b.get("androidx.lifecycle.savedstate.vm.tag");
        }
        d1a d1aVar = (d1a) autoCloseable;
        if (d1aVar != null && !d1aVar.c) {
            d1aVar.a(npVar, r86Var);
            q86 q86Var = ((b96) r86Var).b;
            if (q86Var != q86.b && q86Var.compareTo(q86.d) < 0) {
                r86Var.a(new je3(r86Var, npVar, (byte) 1));
            } else {
                npVar.g();
            }
        }
    }
}
