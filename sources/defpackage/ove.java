package defpackage;
public abstract class ove {
    public static final void a(qkc qkcVar, op opVar, x46 x46Var) {
        AutoCloseable autoCloseable;
        opVar.getClass();
        x46Var.getClass();
        rkc rkcVar = qkcVar.a;
        synchronized (rkcVar.a) {
            autoCloseable = (AutoCloseable) rkcVar.b.get("androidx.lifecycle.savedstate.vm.tag");
        }
        iw9 iw9Var = (iw9) autoCloseable;
        if (iw9Var != null && !iw9Var.c) {
            iw9Var.a(opVar, x46Var);
            w46 w46Var = ((h56) x46Var).b;
            if (w46Var != w46.b && w46Var.compareTo(w46.d) < 0) {
                x46Var.a(new jd3(x46Var, opVar, (byte) 1));
            } else {
                opVar.g();
            }
        }
    }
}
