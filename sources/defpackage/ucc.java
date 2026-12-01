package defpackage;
public abstract class ucc {
    public static final yd3 a = new yd3("UNDEFINED", (byte) 2);
    public static final yd3 b = new yd3("REUSABLE_CLAIMED", (byte) 2);

    public static void a(int i, Object obj) {
        if (obj != null && !b(i, obj)) {
            ClassCastException classCastException = new ClassCastException(sw6.o(obj.getClass().getName(), " cannot be cast to ", mm9.j(i, "kotlin.jvm.functions.Function")));
            vu5.d(classCastException, ucc.class.getName());
            throw classCastException;
        }
    }

    public static boolean b(int i, Object obj) {
        int i2;
        if (obj instanceof iu4) {
            if (obj instanceof ru4) {
                i2 = ((ru4) obj).getArity();
            } else if (obj instanceof rt4) {
                i2 = 0;
            } else if (obj instanceof tt4) {
                i2 = 1;
            } else if (obj instanceof hu4) {
                i2 = 2;
            } else if (obj instanceof ju4) {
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

    public static final void c(dy2 dy2Var, Object obj) {
        Object br2Var;
        bec becVar;
        if (dy2Var instanceof fq3) {
            fq3 fq3Var = (fq3) dy2Var;
            ty2 ty2Var = fq3Var.d;
            ey2 ey2Var = fq3Var.e;
            Throwable a2 = cj9.a(obj);
            if (a2 == null) {
                br2Var = obj;
            } else {
                br2Var = new br2(a2, false);
            }
            if (ty2Var.d(ey2Var.getContext())) {
                fq3Var.f = br2Var;
                fq3Var.c = 1;
                ty2Var.c(ey2Var.getContext(), fq3Var);
                return;
            }
            g64 a3 = fwb.a();
            if (a3.c >= 4294967296L) {
                fq3Var.f = br2Var;
                fq3Var.c = 1;
                js jsVar = a3.e;
                if (jsVar == null) {
                    jsVar = new js();
                    a3.e = jsVar;
                }
                jsVar.addLast(fq3Var);
                return;
            }
            a3.g(true);
            try {
                hy5 hy5Var = (hy5) ey2Var.getContext().get(qi5.c);
                if (hy5Var != null && !hy5Var.isActive()) {
                    fq3Var.resumeWith(l3f.a(hy5Var.getCancellationException()));
                } else {
                    Object obj2 = fq3Var.h;
                    qy2 context = ey2Var.getContext();
                    Object c = wnd.c(context, obj2);
                    if (c != wnd.a) {
                        becVar = pje.c(ey2Var, context, c);
                    } else {
                        becVar = null;
                    }
                    ey2Var.resumeWith(obj);
                    if (becVar == null || becVar.S()) {
                        wnd.a(context, c);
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
        dy2Var.resumeWith(obj);
    }
}
