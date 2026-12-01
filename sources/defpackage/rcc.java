package defpackage;
public abstract class rcc {
    public static final yd3 a = new yd3("UNDEFINED", (byte) 2);
    public static final yd3 b = new yd3("REUSABLE_CLAIMED", (byte) 2);

    public static void a(int i, Object obj) {
        if (obj != null && !b(i, obj)) {
            ClassCastException classCastException = new ClassCastException(rw6.o(obj.getClass().getName(), " cannot be cast to ", jm9.j(i, "kotlin.jvm.functions.Function")));
            uu5.d(classCastException, rcc.class.getName());
            throw classCastException;
        }
    }

    public static boolean b(int i, Object obj) {
        int i2;
        if (obj instanceof hu4) {
            if (obj instanceof qu4) {
                i2 = ((qu4) obj).getArity();
            } else if (obj instanceof qt4) {
                i2 = 0;
            } else if (obj instanceof st4) {
                i2 = 1;
            } else if (obj instanceof gu4) {
                i2 = 2;
            } else if (obj instanceof iu4) {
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
        ydc ydcVar;
        if (dy2Var instanceof eq3) {
            eq3 eq3Var = (eq3) dy2Var;
            ty2 ty2Var = eq3Var.d;
            ey2 ey2Var = eq3Var.e;
            Throwable a2 = zi9.a(obj);
            if (a2 == null) {
                br2Var = obj;
            } else {
                br2Var = new br2(a2, false);
            }
            if (ty2Var.d(ey2Var.getContext())) {
                eq3Var.f = br2Var;
                eq3Var.c = 1;
                ty2Var.c(ey2Var.getContext(), eq3Var);
                return;
            }
            f64 a3 = cwb.a();
            if (a3.c >= 4294967296L) {
                eq3Var.f = br2Var;
                eq3Var.c = 1;
                js jsVar = a3.e;
                if (jsVar == null) {
                    jsVar = new js();
                    a3.e = jsVar;
                }
                jsVar.addLast(eq3Var);
                return;
            }
            a3.g(true);
            try {
                gy5 gy5Var = (gy5) ey2Var.getContext().get(pi5.c);
                if (gy5Var != null && !gy5Var.isActive()) {
                    eq3Var.resumeWith(i3f.a(gy5Var.getCancellationException()));
                } else {
                    Object obj2 = eq3Var.h;
                    qy2 context = ey2Var.getContext();
                    Object c = tnd.c(context, obj2);
                    if (c != tnd.a) {
                        ydcVar = mje.c(ey2Var, context, c);
                    } else {
                        ydcVar = null;
                    }
                    ey2Var.resumeWith(obj);
                    if (ydcVar == null || ydcVar.S()) {
                        tnd.a(context, c);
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
