package defpackage;
public abstract class eef {
    public static final void a(h2d h2dVar, pp ppVar, we6 we6Var) {
        AutoCloseable autoCloseable;
        ppVar.getClass();
        we6Var.getClass();
        i2d i2dVar = h2dVar.a;
        synchronized (i2dVar.a) {
            autoCloseable = (AutoCloseable) i2dVar.b.get("androidx.lifecycle.savedstate.vm.tag");
        }
        eaa eaaVar = (eaa) autoCloseable;
        if (eaaVar != null && !eaaVar.c) {
            eaaVar.a(ppVar, we6Var);
            ve6 ve6Var = ((gf6) we6Var).b;
            if (ve6Var != ve6.b && ve6Var.compareTo(ve6.d) < 0) {
                we6Var.a(new rg3(we6Var, ppVar, (byte) 1));
            } else {
                ppVar.g();
            }
        }
    }
}
