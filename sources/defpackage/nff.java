package defpackage;
public abstract class nff {
    public static final void a(g3d g3dVar, pq pqVar, cg6 cg6Var) {
        AutoCloseable autoCloseable;
        pqVar.getClass();
        cg6Var.getClass();
        h3d h3dVar = g3dVar.a;
        synchronized (h3dVar.a) {
            autoCloseable = (AutoCloseable) h3dVar.b.get("androidx.lifecycle.savedstate.vm.tag");
        }
        saa saaVar = (saa) autoCloseable;
        if (saaVar != null && !saaVar.c) {
            saaVar.a(pqVar, cg6Var);
            bg6 bg6Var = ((mg6) cg6Var).b;
            if (bg6Var != bg6.b && bg6Var.compareTo(bg6.d) < 0) {
                cg6Var.a(new th3(cg6Var, pqVar, (byte) 1));
            } else {
                pqVar.g();
            }
        }
    }
}
