package defpackage;
public abstract class d3f {
    public static final void a(orc orcVar, op opVar, n96 n96Var) {
        AutoCloseable autoCloseable;
        opVar.getClass();
        n96Var.getClass();
        prc prcVar = orcVar.a;
        synchronized (prcVar.a) {
            autoCloseable = (AutoCloseable) prcVar.b.get("androidx.lifecycle.savedstate.vm.tag");
        }
        j2a j2aVar = (j2a) autoCloseable;
        if (j2aVar != null && !j2aVar.c) {
            j2aVar.a(opVar, n96Var);
            m96 m96Var = ((x96) n96Var).b;
            if (m96Var != m96.b && m96Var.compareTo(m96.d) < 0) {
                n96Var.a(new xe3(n96Var, opVar, (byte) 1));
            } else {
                opVar.g();
            }
        }
    }
}
