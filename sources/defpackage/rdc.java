package defpackage;
public abstract class rdc {
    public static final ju5 a = new ju5("UNDEFINED");
    public static final ju5 b = new ju5("REUSABLE_CLAIMED");

    public static void a(int i, Object obj) {
        if (obj != null && !b(i, obj)) {
            ClassCastException classCastException = new ClassCastException(en4.x(obj.getClass().getName(), " cannot be cast to ", ep9.j(i, "kotlin.jvm.functions.Function")));
            qv5.d(classCastException, rdc.class.getName());
            throw classCastException;
        }
    }

    public static boolean b(int i, Object obj) {
        int i2;
        if (obj instanceof cv4) {
            if (obj instanceof lv4) {
                i2 = ((lv4) obj).getArity();
            } else if (obj instanceof lu4) {
                i2 = 0;
            } else if (obj instanceof nu4) {
                i2 = 1;
            } else if (obj instanceof bv4) {
                i2 = 2;
            } else if (obj instanceof dv4) {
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

    public static final void c(xy2 xy2Var, Object obj) {
        Object pr2Var;
        yec yecVar;
        if (xy2Var instanceof ar3) {
            ar3 ar3Var = (ar3) xy2Var;
            nz2 nz2Var = ar3Var.d;
            yy2 yy2Var = ar3Var.e;
            Throwable a2 = sj9.a(obj);
            if (a2 == null) {
                pr2Var = obj;
            } else {
                pr2Var = new pr2(a2, false);
            }
            if (nz2Var.d(yy2Var.getContext())) {
                ar3Var.f = pr2Var;
                ar3Var.c = 1;
                nz2Var.c(yy2Var.getContext(), ar3Var);
                return;
            }
            b74 a3 = zwb.a();
            if (a3.c >= 4294967296L) {
                ar3Var.f = pr2Var;
                ar3Var.c = 1;
                xs xsVar = a3.e;
                if (xsVar == null) {
                    xsVar = new xs();
                    a3.e = xsVar;
                }
                xsVar.addLast(ar3Var);
                return;
            }
            a3.g(true);
            try {
                cz5 cz5Var = (cz5) yy2Var.getContext().get(lj5.c);
                if (cz5Var != null && !cz5Var.isActive()) {
                    ar3Var.resumeWith(j4f.a(cz5Var.getCancellationException()));
                } else {
                    Object obj2 = ar3Var.h;
                    kz2 context = yy2Var.getContext();
                    Object c = wod.c(context, obj2);
                    if (c != wod.a) {
                        yecVar = oke.c(yy2Var, context, c);
                    } else {
                        yecVar = null;
                    }
                    yy2Var.resumeWith(obj);
                    if (yecVar == null || yecVar.S()) {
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
        xy2Var.resumeWith(obj);
    }
}
