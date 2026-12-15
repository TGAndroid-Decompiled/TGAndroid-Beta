package defpackage;
public abstract class vhc {
    public static final yk9 a = new yk9("UNDEFINED", (byte) 1);
    public static final yk9 b = new yk9("REUSABLE_CLAIMED", (byte) 1);

    public static void a(int i, Object obj) {
        if (obj != null && !b(i, obj)) {
            ClassCastException classCastException = new ClassCastException(io4.x(obj.getClass().getName(), " cannot be cast to ", ps9.j(i, "kotlin.jvm.functions.Function")));
            dy5.d(classCastException, vhc.class.getName());
            throw classCastException;
        }
    }

    public static boolean b(int i, Object obj) {
        int i2;
        if (obj instanceof hw4) {
            if (obj instanceof qw4) {
                i2 = ((qw4) obj).getArity();
            } else if (obj instanceof qv4) {
                i2 = 0;
            } else if (obj instanceof sv4) {
                i2 = 1;
            } else if (obj instanceof gw4) {
                i2 = 2;
            } else if (obj instanceof iw4) {
                i2 = 3;
            } else {
                i2 = -1;
            }
            if (i2 == i) {
                return true;
            }
        }
        return false;
    }

    public static final void c(qz2 qz2Var, Object obj) {
        Object js2Var;
        djc djcVar;
        if (qz2Var instanceof xr3) {
            xr3 xr3Var = (xr3) qz2Var;
            g03 g03Var = xr3Var.d;
            rz2 rz2Var = xr3Var.e;
            Throwable a2 = cn9.a(obj);
            if (a2 == null) {
                js2Var = obj;
            } else {
                js2Var = new js2(a2, false);
            }
            if (g03Var.d(rz2Var.getContext())) {
                xr3Var.f = js2Var;
                xr3Var.c = 1;
                g03Var.c(rz2Var.getContext(), xr3Var);
                return;
            }
            x74 a3 = k1c.a();
            if (a3.c >= 4294967296L) {
                xr3Var.f = js2Var;
                xr3Var.c = 1;
                kt ktVar = a3.e;
                if (ktVar == null) {
                    ktVar = new kt();
                    a3.e = ktVar;
                }
                ktVar.addLast(xr3Var);
                return;
            }
            a3.g(true);
            try {
                r16 r16Var = (r16) rz2Var.getContext().get(zl5.c);
                if (r16Var != null && !r16Var.isActive()) {
                    xr3Var.resumeWith(a9f.a(r16Var.getCancellationException()));
                } else {
                    Object obj2 = xr3Var.h;
                    d03 context = rz2Var.getContext();
                    Object c = etd.c(context, obj2);
                    if (c != etd.a) {
                        djcVar = dpe.c(rz2Var, context, c);
                    } else {
                        djcVar = null;
                    }
                    rz2Var.resumeWith(obj);
                    if (djcVar == null || djcVar.S()) {
                        etd.a(context, c);
                    }
                }
                do {
                } while (a3.i());
            } finally {
                try {
                    return;
                } finally {
                }
            }
            return;
        }
        qz2Var.resumeWith(obj);
    }
}
