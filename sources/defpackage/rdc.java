package defpackage;
public abstract class rdc {
    public static final iu5 a = new iu5("UNDEFINED");
    public static final iu5 b = new iu5("REUSABLE_CLAIMED");

    public static void a(int i, Object obj) {
        if (obj != null && !b(i, obj)) {
            ClassCastException classCastException = new ClassCastException(jg4.y(obj.getClass().getName(), " cannot be cast to ", dn9.k(i, "kotlin.jvm.functions.Function")));
            pv5.d(classCastException, rdc.class.getName());
            throw classCastException;
        }
    }

    public static boolean b(int i, Object obj) {
        int i2;
        if (obj instanceof bv4) {
            if (obj instanceof kv4) {
                i2 = ((kv4) obj).getArity();
            } else if (obj instanceof ku4) {
                i2 = 0;
            } else if (obj instanceof mu4) {
                i2 = 1;
            } else if (obj instanceof av4) {
                i2 = 2;
            } else if (obj instanceof cv4) {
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

    public static final void c(wy2 wy2Var, Object obj) {
        Object or2Var;
        yec yecVar;
        if (wy2Var instanceof zq3) {
            zq3 zq3Var = (zq3) wy2Var;
            mz2 mz2Var = zq3Var.d;
            xy2 xy2Var = zq3Var.e;
            Throwable a2 = sj9.a(obj);
            if (a2 == null) {
                or2Var = obj;
            } else {
                or2Var = new or2(a2, false);
            }
            if (mz2Var.d(xy2Var.getContext())) {
                zq3Var.f = or2Var;
                zq3Var.c = 1;
                mz2Var.c(xy2Var.getContext(), zq3Var);
                return;
            }
            a74 a3 = axb.a();
            if (a3.c >= 4294967296L) {
                zq3Var.f = or2Var;
                zq3Var.c = 1;
                ws wsVar = a3.e;
                if (wsVar == null) {
                    wsVar = new ws();
                    a3.e = wsVar;
                }
                wsVar.addLast(zq3Var);
                return;
            }
            a3.g(true);
            try {
                bz5 bz5Var = (bz5) xy2Var.getContext().get(kj5.c);
                if (bz5Var != null && !bz5Var.isActive()) {
                    zq3Var.resumeWith(k4f.a(bz5Var.getCancellationException()));
                } else {
                    Object obj2 = zq3Var.h;
                    jz2 context = xy2Var.getContext();
                    Object c = xod.c(context, obj2);
                    if (c != xod.a) {
                        yecVar = pke.c(xy2Var, context, c);
                    } else {
                        yecVar = null;
                    }
                    xy2Var.resumeWith(obj);
                    if (yecVar == null || yecVar.S()) {
                        xod.a(context, c);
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
        wy2Var.resumeWith(obj);
    }
}
