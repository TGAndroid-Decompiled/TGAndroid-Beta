package defpackage;
public abstract class nrc {
    public static final a36 a = new a36("UNDEFINED", (byte) 2);
    public static final a36 b = new a36("REUSABLE_CLAIMED", (byte) 2);

    public static void a(int i, Object obj) {
        if (obj != null && !b(i, obj)) {
            ClassCastException classCastException = new ClassCastException(jz6.n(obj.getClass().getName(), " cannot be cast to ", bxb.i(i, "kotlin.jvm.functions.Function")));
            n46.d(classCastException, nrc.class.getName());
            throw classCastException;
        }
    }

    public static boolean b(int i, Object obj) {
        int i2;
        if (obj instanceof p15) {
            if (obj instanceof y15) {
                i2 = ((y15) obj).getArity();
            } else if (obj instanceof y05) {
                i2 = 0;
            } else if (obj instanceof a15) {
                i2 = 1;
            } else if (obj instanceof o15) {
                i2 = 2;
            } else if (obj instanceof q15) {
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

    public static final void c(v13 v13Var, Object obj) {
        Object pu2Var;
        vsc vscVar;
        if (v13Var instanceof sv3) {
            sv3 sv3Var = (sv3) v13Var;
            l23 l23Var = sv3Var.d;
            w13 w13Var = sv3Var.e;
            Throwable a2 = uu9.a(obj);
            if (a2 == null) {
                pu2Var = obj;
            } else {
                pu2Var = new pu2(a2, false);
            }
            if (l23Var.e(w13Var.getContext())) {
                sv3Var.f = pu2Var;
                sv3Var.c = 1;
                l23Var.d(w13Var.getContext(), sv3Var);
                return;
            }
            zb4 a3 = mac.a();
            if (a3.c >= 4294967296L) {
                sv3Var.f = pu2Var;
                sv3Var.c = 1;
                lu luVar = a3.e;
                if (luVar == null) {
                    luVar = new lu();
                    a3.e = luVar;
                }
                luVar.addLast(sv3Var);
                return;
            }
            a3.j(true);
            try {
                e86 e86Var = (e86) w13Var.getContext().get(zt7.b);
                if (e86Var != null && !e86Var.isActive()) {
                    sv3Var.resumeWith(blf.a(e86Var.getCancellationException()));
                } else {
                    Object obj2 = sv3Var.h;
                    i23 context = w13Var.getContext();
                    Object c = y4e.c(context, obj2);
                    if (c != y4e.a) {
                        vscVar = w1f.c(w13Var, context, c);
                    } else {
                        vscVar = null;
                    }
                    w13Var.resumeWith(obj);
                    if (vscVar == null || vscVar.S()) {
                        y4e.a(context, c);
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
        v13Var.resumeWith(obj);
    }
}
