package defpackage;
public abstract class tac {
    public static final ky5 a = new ky5("UNDEFINED", (byte) 1);
    public static final ky5 b = new ky5("REUSABLE_CLAIMED", (byte) 1);

    public static void a(int i, Object obj) {
        if (obj != null && !b(i, obj)) {
            ClassCastException classCastException = new ClassCastException(te4.y(obj.getClass().getName(), " cannot be cast to ", mk9.k(i, "kotlin.jvm.functions.Function")));
            pt5.d(classCastException, tac.class.getName());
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

    public static final void c(fy2 fy2Var, Object obj) {
        Object er2Var;
        acc accVar;
        if (fy2Var instanceof fq3) {
            fq3 fq3Var = (fq3) fy2Var;
            vy2 vy2Var = fq3Var.d;
            gy2 gy2Var = fq3Var.e;
            Throwable a2 = bh9.a(obj);
            if (a2 == null) {
                er2Var = obj;
            } else {
                er2Var = new er2(a2, false);
            }
            if (vy2Var.d(gy2Var.getContext())) {
                fq3Var.f = er2Var;
                fq3Var.c = 1;
                vy2Var.c(gy2Var.getContext(), fq3Var);
                return;
            }
            d64 a3 = fub.a();
            if (a3.c >= 4294967296L) {
                fq3Var.f = er2Var;
                fq3Var.c = 1;
                lt ltVar = a3.e;
                if (ltVar == null) {
                    ltVar = new lt();
                    a3.e = ltVar;
                }
                ltVar.addLast(fq3Var);
                return;
            }
            a3.g(true);
            try {
                ax5 ax5Var = (ax5) gy2Var.getContext().get(jh5.c);
                if (ax5Var != null && !ax5Var.isActive()) {
                    fq3Var.resumeWith(w0f.a(ax5Var.getCancellationException()));
                } else {
                    Object obj2 = fq3Var.h;
                    sy2 context = gy2Var.getContext();
                    Object c = lld.c(context, obj2);
                    if (c != lld.a) {
                        accVar = wge.c(gy2Var, context, c);
                    } else {
                        accVar = null;
                    }
                    gy2Var.resumeWith(obj);
                    if (accVar == null || accVar.S()) {
                        lld.a(context, c);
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
        fy2Var.resumeWith(obj);
    }
}
