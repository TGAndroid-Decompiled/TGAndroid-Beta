package defpackage;
public abstract class vfc {
    public static final qv2 a = new qv2("UNDEFINED", (byte) 3);
    public static final qv2 b = new qv2("REUSABLE_CLAIMED", (byte) 3);

    public static void a(int i, Object obj) {
        if (obj != null && !b(i, obj)) {
            ClassCastException classCastException = new ClassCastException(ah4.y(obj.getClass().getName(), " cannot be cast to ", gp9.k(i, "kotlin.jvm.functions.Function")));
            fx5.d(classCastException, vfc.class.getName());
            throw classCastException;
        }
    }

    public static boolean b(int i, Object obj) {
        int i2;
        if (obj instanceof sv4) {
            if (obj instanceof bw4) {
                i2 = ((bw4) obj).getArity();
            } else if (obj instanceof bv4) {
                i2 = 0;
            } else if (obj instanceof dv4) {
                i2 = 1;
            } else if (obj instanceof rv4) {
                i2 = 2;
            } else if (obj instanceof tv4) {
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

    public static final void c(dz2 dz2Var, Object obj) {
        Object xr2Var;
        dhc dhcVar;
        if (dz2Var instanceof hr3) {
            hr3 hr3Var = (hr3) dz2Var;
            tz2 tz2Var = hr3Var.d;
            ez2 ez2Var = hr3Var.e;
            Throwable a2 = vl9.a(obj);
            if (a2 == null) {
                xr2Var = obj;
            } else {
                xr2Var = new xr2(a2, false);
            }
            if (tz2Var.d(ez2Var.getContext())) {
                hr3Var.f = xr2Var;
                hr3Var.c = 1;
                tz2Var.c(ez2Var.getContext(), hr3Var);
                return;
            }
            h74 a3 = mzb.a();
            if (a3.c >= 4294967296L) {
                hr3Var.f = xr2Var;
                hr3Var.c = 1;
                jt jtVar = a3.e;
                if (jtVar == null) {
                    jtVar = new jt();
                    a3.e = jtVar;
                }
                jtVar.addLast(hr3Var);
                return;
            }
            a3.g(true);
            try {
                t06 t06Var = (t06) ez2Var.getContext().get(cl5.c);
                if (t06Var != null && !t06Var.isActive()) {
                    hr3Var.resumeWith(w6f.a(t06Var.getCancellationException()));
                } else {
                    Object obj2 = hr3Var.h;
                    qz2 context = ez2Var.getContext();
                    Object c = crd.c(context, obj2);
                    if (c != crd.a) {
                        dhcVar = ume.c(ez2Var, context, c);
                    } else {
                        dhcVar = null;
                    }
                    ez2Var.resumeWith(obj);
                    if (dhcVar == null || dhcVar.S()) {
                        crd.a(context, c);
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
        dz2Var.resumeWith(obj);
    }
}
