package defpackage;
public abstract class p1f {
    public static final void a(fqc fqcVar, np npVar, t86 t86Var) {
        AutoCloseable autoCloseable;
        npVar.getClass();
        t86Var.getClass();
        gqc gqcVar = fqcVar.a;
        synchronized (gqcVar.a) {
            autoCloseable = (AutoCloseable) gqcVar.b.get("androidx.lifecycle.savedstate.vm.tag");
        }
        m1a m1aVar = (m1a) autoCloseable;
        if (m1aVar != null && !m1aVar.c) {
            m1aVar.a(npVar, t86Var);
            s86 s86Var = ((d96) t86Var).b;
            if (s86Var != s86.b && s86Var.compareTo(s86.d) < 0) {
                t86Var.a(new le3(t86Var, npVar, (byte) 1));
            } else {
                npVar.g();
            }
        }
    }
}
