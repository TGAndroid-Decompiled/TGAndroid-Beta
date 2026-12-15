package defpackage;
public abstract class n3f {
    public static final void a(wrc wrcVar, op opVar, p96 p96Var) {
        AutoCloseable autoCloseable;
        opVar.getClass();
        p96Var.getClass();
        xrc xrcVar = wrcVar.a;
        synchronized (xrcVar.a) {
            autoCloseable = (AutoCloseable) xrcVar.b.get("androidx.lifecycle.savedstate.vm.tag");
        }
        m2a m2aVar = (m2a) autoCloseable;
        if (m2aVar != null && !m2aVar.c) {
            m2aVar.a(opVar, p96Var);
            o96 o96Var = ((z96) p96Var).b;
            if (o96Var != o96.b && o96Var.compareTo(o96.d) < 0) {
                p96Var.a(new xe3(p96Var, opVar, (byte) 1));
            } else {
                opVar.g();
            }
        }
    }
}
