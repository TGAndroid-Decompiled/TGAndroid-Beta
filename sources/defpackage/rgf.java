package defpackage;
public abstract class rgf {
    public static final void a(r4d r4dVar, pq pqVar, fg6 fg6Var) {
        AutoCloseable autoCloseable;
        pqVar.getClass();
        fg6Var.getClass();
        s4d s4dVar = r4dVar.a;
        synchronized (s4dVar.a) {
            autoCloseable = (AutoCloseable) s4dVar.b.get("androidx.lifecycle.savedstate.vm.tag");
        }
        sba sbaVar = (sba) autoCloseable;
        if (sbaVar != null && !sbaVar.c) {
            sbaVar.a(pqVar, fg6Var);
            eg6 eg6Var = ((pg6) fg6Var).b;
            if (eg6Var != eg6.b && eg6Var.compareTo(eg6.d) < 0) {
                fg6Var.a(new vh3(fg6Var, pqVar, (byte) 1));
            } else {
                pqVar.g();
            }
        }
    }
}
