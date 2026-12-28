package defpackage;
public abstract class qqh {
    public static final void a(kef kefVar, aq aqVar, v96 v96Var) {
        AutoCloseable autoCloseable;
        aqVar.getClass();
        v96Var.getClass();
        lef lefVar = kefVar.a;
        synchronized (lefVar.a) {
            autoCloseable = (AutoCloseable) lefVar.b.get("androidx.lifecycle.savedstate.vm.tag");
        }
        u1a u1aVar = (u1a) autoCloseable;
        if (u1aVar != null && !u1aVar.c) {
            u1aVar.a(aqVar, v96Var);
            u96 u96Var = ((fa6) v96Var).b;
            if (u96Var != u96.b && u96Var.compareTo(u96.d) < 0) {
                v96Var.a(new se3(v96Var, aqVar, (byte) 1));
            } else {
                aqVar.g();
            }
        }
    }
}
