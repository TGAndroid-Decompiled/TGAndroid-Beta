package defpackage;
public abstract class gfc {
    public static final ct8 a = new ct8("UNDEFINED", (byte) 19);
    public static final ct8 b = new ct8("REUSABLE_CLAIMED", (byte) 19);

    public static void a(int i, Object obj) {
        if (obj != null && !b(i, obj)) {
            ClassCastException classCastException = new ClassCastException(wx6.o(obj.getClass().getName(), " cannot be cast to ", io9.j(i, "kotlin.jvm.functions.Function")));
            yv5.d(classCastException, gfc.class.getName());
            throw classCastException;
        }
    }

    public static boolean b(int i, Object obj) {
        int i2;
        if (obj instanceof kv4) {
            if (obj instanceof tv4) {
                i2 = ((tv4) obj).getArity();
            } else if (obj instanceof tu4) {
                i2 = 0;
            } else if (obj instanceof vu4) {
                i2 = 1;
            } else if (obj instanceof jv4) {
                i2 = 2;
            } else if (obj instanceof lv4) {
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
        Object pr2Var;
        ngc ngcVar;
        if (wy2Var instanceof ar3) {
            ar3 ar3Var = (ar3) wy2Var;
            mz2 mz2Var = ar3Var.d;
            xy2 xy2Var = ar3Var.e;
            Throwable a2 = yk9.a(obj);
            if (a2 == null) {
                pr2Var = obj;
            } else {
                pr2Var = new pr2(a2, false);
            }
            if (mz2Var.d(xy2Var.getContext())) {
                ar3Var.f = pr2Var;
                ar3Var.c = 1;
                mz2Var.c(xy2Var.getContext(), ar3Var);
                return;
            }
            a74 a3 = qyb.a();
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
                mz5 mz5Var = (mz5) xy2Var.getContext().get(tj5.c);
                if (mz5Var != null && !mz5Var.isActive()) {
                    ar3Var.resumeWith(e6f.a(mz5Var.getCancellationException()));
                } else {
                    Object obj2 = ar3Var.h;
                    jz2 context = xy2Var.getContext();
                    Object c = mqd.c(context, obj2);
                    if (c != mqd.a) {
                        ngcVar = dme.c(xy2Var, context, c);
                    } else {
                        ngcVar = null;
                    }
                    xy2Var.resumeWith(obj);
                    if (ngcVar == null || ngcVar.S()) {
                        mqd.a(context, c);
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
