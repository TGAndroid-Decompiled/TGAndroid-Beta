package defpackage;
public abstract class qdc {
    public static final hu5 a = new hu5("UNDEFINED");
    public static final hu5 b = new hu5("REUSABLE_CLAIMED");

    public static void a(int i, Object obj) {
        if (obj != null && !b(i, obj)) {
            ClassCastException classCastException = new ClassCastException(ig4.y(obj.getClass().getName(), " cannot be cast to ", cn9.k(i, "kotlin.jvm.functions.Function")));
            ov5.d(classCastException, qdc.class.getName());
            throw classCastException;
        }
    }

    public static boolean b(int i, Object obj) {
        int i2;
        if (obj instanceof av4) {
            if (obj instanceof jv4) {
                i2 = ((jv4) obj).getArity();
            } else if (obj instanceof ju4) {
                i2 = 0;
            } else if (obj instanceof lu4) {
                i2 = 1;
            } else if (obj instanceof zu4) {
                i2 = 2;
            } else if (obj instanceof bv4) {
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
        xec xecVar;
        if (wy2Var instanceof zq3) {
            zq3 zq3Var = (zq3) wy2Var;
            mz2 mz2Var = zq3Var.d;
            xy2 xy2Var = zq3Var.e;
            Throwable a2 = rj9.a(obj);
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
            a74 a3 = zwb.a();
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
                az5 az5Var = (az5) xy2Var.getContext().get(jj5.c);
                if (az5Var != null && !az5Var.isActive()) {
                    zq3Var.resumeWith(j4f.a(az5Var.getCancellationException()));
                } else {
                    Object obj2 = zq3Var.h;
                    jz2 context = xy2Var.getContext();
                    Object c = wod.c(context, obj2);
                    if (c != wod.a) {
                        xecVar = oke.c(xy2Var, context, c);
                    } else {
                        xecVar = null;
                    }
                    xy2Var.resumeWith(obj);
                    if (xecVar == null || xecVar.S()) {
                        wod.a(context, c);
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
