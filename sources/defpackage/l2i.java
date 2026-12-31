package defpackage;
public abstract class l2i {
    public static final void a(kqf kqfVar, cq cqVar, o66 o66Var) {
        AutoCloseable autoCloseable;
        cqVar.getClass();
        o66Var.getClass();
        lqf lqfVar = kqfVar.a;
        synchronized (lqfVar.a) {
            autoCloseable = (AutoCloseable) lqfVar.b.get("androidx.lifecycle.savedstate.vm.tag");
        }
        rx9 rx9Var = (rx9) autoCloseable;
        if (rx9Var != null && !rx9Var.c) {
            rx9Var.a(cqVar, o66Var);
            n66 n66Var = ((y66) o66Var).b;
            if (n66Var != n66.b && n66Var.compareTo(n66.d) < 0) {
                o66Var.a(new cd3(o66Var, cqVar, (byte) 1));
            } else {
                cqVar.g();
            }
        }
    }
}
