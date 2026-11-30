package defpackage;
public abstract class pbc {
    public static final sy5 a = new sy5("UNDEFINED", (byte) 1);
    public static final sy5 b = new sy5("REUSABLE_CLAIMED", (byte) 1);

    public static void a(int i, Object obj) {
        if (obj != null && !b(i, obj)) {
            ClassCastException classCastException = new ClassCastException(uv6.o(obj.getClass().getName(), " cannot be cast to ", jl9.j(i, "kotlin.jvm.functions.Function")));
            xt5.d(classCastException, pbc.class.getName());
            throw classCastException;
        }
    }

    public static boolean b(int i, Object obj) {
        int i2;
        if (obj instanceof lt4) {
            if (obj instanceof ut4) {
                i2 = ((ut4) obj).getArity();
            } else if (obj instanceof us4) {
                i2 = 0;
            } else if (obj instanceof ws4) {
                i2 = 1;
            } else if (obj instanceof kt4) {
                i2 = 2;
            } else if (obj instanceof mt4) {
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

    public static final void c(kx2 kx2Var, Object obj) {
        Object iq2Var;
        wcc wccVar;
        if (kx2Var instanceof lp3) {
            lp3 lp3Var = (lp3) kx2Var;
            ay2 ay2Var = lp3Var.d;
            lx2 lx2Var = lp3Var.e;
            Throwable a2 = yh9.a(obj);
            if (a2 == null) {
                iq2Var = obj;
            } else {
                iq2Var = new iq2(a2, false);
            }
            if (ay2Var.d(lx2Var.getContext())) {
                lp3Var.f = iq2Var;
                lp3Var.c = 1;
                ay2Var.c(lx2Var.getContext(), lp3Var);
                return;
            }
            k54 a3 = avb.a();
            if (a3.c >= 4294967296L) {
                lp3Var.f = iq2Var;
                lp3Var.c = 1;
                ks ksVar = a3.e;
                if (ksVar == null) {
                    ksVar = new ks();
                    a3.e = ksVar;
                }
                ksVar.addLast(lp3Var);
                return;
            }
            a3.g(true);
            try {
                ix5 ix5Var = (ix5) lx2Var.getContext().get(sh5.c);
                if (ix5Var != null && !ix5Var.isActive()) {
                    lp3Var.resumeWith(e2f.a(ix5Var.getCancellationException()));
                } else {
                    Object obj2 = lp3Var.h;
                    xx2 context = lx2Var.getContext();
                    Object c = smd.c(context, obj2);
                    if (c != smd.a) {
                        wccVar = iie.c(lx2Var, context, c);
                    } else {
                        wccVar = null;
                    }
                    lx2Var.resumeWith(obj);
                    if (wccVar == null || wccVar.S()) {
                        smd.a(context, c);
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
        kx2Var.resumeWith(obj);
    }
}
