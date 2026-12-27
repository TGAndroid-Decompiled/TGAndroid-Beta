package defpackage;
public abstract class ace {
    public static final dy2 a = new dy2("UNDEFINED", (byte) 3);
    public static final dy2 b = new dy2("REUSABLE_CLAIMED", (byte) 3);

    public static void a(int i, Object obj) {
        if (obj != null && !b(i, obj)) {
            ClassCastException classCastException = new ClassCastException(qz6.n(obj.getClass().getName(), " cannot be cast to ", ayb.i(i, "kotlin.jvm.functions.Function")));
            i46.e(classCastException, ace.class.getName());
            throw classCastException;
        }
    }

    public static boolean b(int i, Object obj) {
        int i2;
        if (obj instanceof l15) {
            if (obj instanceof u15) {
                i2 = ((u15) obj).getArity();
            } else if (obj instanceof u05) {
                i2 = 0;
            } else if (obj instanceof w05) {
                i2 = 1;
            } else if (obj instanceof k15) {
                i2 = 2;
            } else if (obj instanceof m15) {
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

    public static final void c(p13 p13Var, Object obj) {
        Object ju2Var;
        ide ideVar;
        if (p13Var instanceof ov3) {
            ov3 ov3Var = (ov3) p13Var;
            f23 f23Var = ov3Var.d;
            q13 q13Var = ov3Var.e;
            Throwable a2 = pv9.a(obj);
            if (a2 == null) {
                ju2Var = obj;
            } else {
                ju2Var = new ju2(a2, false);
            }
            if (f23Var.e(q13Var.getContext())) {
                ov3Var.f = ju2Var;
                ov3Var.c = 1;
                f23Var.d(q13Var.getContext(), ov3Var);
                return;
            }
            ub4 a3 = zud.a();
            if (a3.c >= 4294967296L) {
                ov3Var.f = ju2Var;
                ov3Var.c = 1;
                ju juVar = a3.e;
                if (juVar == null) {
                    juVar = new ju();
                    a3.e = juVar;
                }
                juVar.addLast(ov3Var);
                return;
            }
            a3.j(true);
            try {
                z76 z76Var = (z76) q13Var.getContext().get(ju7.b);
                if (z76Var != null && !z76Var.isActive()) {
                    ov3Var.resumeWith(q5h.a(z76Var.getCancellationException()));
                } else {
                    Object obj2 = ov3Var.h;
                    c23 context = q13Var.getContext();
                    Object c = opf.c(context, obj2);
                    if (c != opf.a) {
                        ideVar = lmg.c(q13Var, context, c);
                    } else {
                        ideVar = null;
                    }
                    q13Var.resumeWith(obj);
                    if (ideVar == null || ideVar.S()) {
                        opf.a(context, c);
                    }
                }
                do {
                } while (a3.m());
            } finally {
                try {
                    return;
                } finally {
                }
            }
            return;
        }
        p13Var.resumeWith(obj);
    }
}
