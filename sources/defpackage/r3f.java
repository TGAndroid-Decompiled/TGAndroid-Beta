package defpackage;
public abstract class r3f {
    public static final void a(asc ascVar, op opVar, s96 s96Var) {
        AutoCloseable autoCloseable;
        opVar.getClass();
        s96Var.getClass();
        bsc bscVar = ascVar.a;
        synchronized (bscVar.a) {
            autoCloseable = (AutoCloseable) bscVar.b.get("androidx.lifecycle.savedstate.vm.tag");
        }
        p2a p2aVar = (p2a) autoCloseable;
        if (p2aVar != null && !p2aVar.c) {
            p2aVar.a(opVar, s96Var);
            r96 r96Var = ((ca6) s96Var).b;
            if (r96Var != r96.b && r96Var.compareTo(r96.d) < 0) {
                s96Var.a(new xe3(s96Var, opVar, (byte) 1));
            } else {
                opVar.g();
            }
        }
    }
}
