package defpackage;
public abstract class nfc {
    public static final xu5 a = new xu5("UNDEFINED");
    public static final xu5 b = new xu5("REUSABLE_CLAIMED");

    public static void a(int i, Object obj) {
        if (obj != null && !b(i, obj)) {
            ClassCastException classCastException = new ClassCastException(xg4.y(obj.getClass().getName(), " cannot be cast to ", to9.k(i, "kotlin.jvm.functions.Function")));
            dw5.d(classCastException, nfc.class.getName());
            throw classCastException;
        }
    }

    public static boolean b(int i, Object obj) {
        int i2;
        if (obj instanceof pv4) {
            if (obj instanceof yv4) {
                i2 = ((yv4) obj).getArity();
            } else if (obj instanceof yu4) {
                i2 = 0;
            } else if (obj instanceof av4) {
                i2 = 1;
            } else if (obj instanceof ov4) {
                i2 = 2;
            } else if (obj instanceof qv4) {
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

    public static final void c(bz2 bz2Var, Object obj) {
        Object tr2Var;
        ugc ugcVar;
        if (bz2Var instanceof fr3) {
            fr3 fr3Var = (fr3) bz2Var;
            rz2 rz2Var = fr3Var.d;
            cz2 cz2Var = fr3Var.e;
            Throwable a2 = jl9.a(obj);
            if (a2 == null) {
                tr2Var = obj;
            } else {
                tr2Var = new tr2(a2, false);
            }
            if (rz2Var.d(cz2Var.getContext())) {
                fr3Var.f = tr2Var;
                fr3Var.c = 1;
                rz2Var.c(cz2Var.getContext(), fr3Var);
                return;
            }
            e74 a3 = xyb.a();
            if (a3.c >= 4294967296L) {
                fr3Var.f = tr2Var;
                fr3Var.c = 1;
                ct ctVar = a3.e;
                if (ctVar == null) {
                    ctVar = new ct();
                    a3.e = ctVar;
                }
                ctVar.addLast(fr3Var);
                return;
            }
            a3.g(true);
            try {
                rz5 rz5Var = (rz5) cz2Var.getContext().get(zj5.c);
                if (rz5Var != null && !rz5Var.isActive()) {
                    fr3Var.resumeWith(i6f.a(rz5Var.getCancellationException()));
                } else {
                    Object obj2 = fr3Var.h;
                    oz2 context = cz2Var.getContext();
                    Object c = qqd.c(context, obj2);
                    if (c != qqd.a) {
                        ugcVar = jme.c(cz2Var, context, c);
                    } else {
                        ugcVar = null;
                    }
                    cz2Var.resumeWith(obj);
                    if (ugcVar == null || ugcVar.S()) {
                        qqd.a(context, c);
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
        bz2Var.resumeWith(obj);
    }
}
