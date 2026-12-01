package defpackage;
public abstract class cye {
    public static final void a(umc umcVar, no noVar, c66 c66Var) {
        AutoCloseable autoCloseable;
        noVar.getClass();
        c66Var.getClass();
        vmc vmcVar = umcVar.a;
        synchronized (vmcVar.a) {
            autoCloseable = (AutoCloseable) vmcVar.b.get("androidx.lifecycle.savedstate.vm.tag");
        }
        jy9 jy9Var = (jy9) autoCloseable;
        if (jy9Var != null && !jy9Var.c) {
            jy9Var.a(noVar, c66Var);
            b66 b66Var = ((m66) c66Var).b;
            if (b66Var != b66.b && b66Var.compareTo(b66.d) < 0) {
                c66Var.a(new hd3(c66Var, noVar, (byte) 1));
            } else {
                noVar.g();
            }
        }
    }
}
