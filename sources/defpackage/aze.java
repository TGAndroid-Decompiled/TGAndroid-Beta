package defpackage;
public abstract class aze {
    public static final void a(pnc pncVar, ap apVar, x66 x66Var) {
        AutoCloseable autoCloseable;
        apVar.getClass();
        x66Var.getClass();
        qnc qncVar = pncVar.a;
        synchronized (qncVar.a) {
            autoCloseable = (AutoCloseable) qncVar.b.get("androidx.lifecycle.savedstate.vm.tag");
        }
        zy9 zy9Var = (zy9) autoCloseable;
        if (zy9Var != null && !zy9Var.c) {
            zy9Var.a(apVar, x66Var);
            w66 w66Var = ((h76) x66Var).b;
            if (w66Var != w66.b && w66Var.compareTo(w66.d) < 0) {
                x66Var.a(new ae3(x66Var, apVar, (byte) 1));
            } else {
                apVar.g();
            }
        }
    }
}
