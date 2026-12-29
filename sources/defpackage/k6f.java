package defpackage;
public abstract class k6f {
    public static final mv2 a = new mv2("UNDEFINED", (byte) 3);
    public static final mv2 b = new mv2("REUSABLE_CLAIMED", (byte) 3);

    public static void a(int i, Object obj) {
        if (obj != null && !b(i, obj)) {
            ClassCastException classCastException = new ClassCastException(zt6.o(obj.getClass().getName(), " cannot be cast to ", mob.j(i, "kotlin.jvm.functions.Function")));
            vy5.e(classCastException, k6f.class.getName());
            throw classCastException;
        }
    }

    public static boolean b(int i, Object obj) {
        int i2;
        if (obj instanceof mx4) {
            if (obj instanceof vx4) {
                i2 = ((vx4) obj).getArity();
            } else if (obj instanceof vw4) {
                i2 = 0;
            } else if (obj instanceof xw4) {
                i2 = 1;
            } else if (obj instanceof lx4) {
                i2 = 2;
            } else if (obj instanceof nx4) {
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
        Object vr2Var;
        r7f r7fVar;
        if (wy2Var instanceof os3) {
            os3 os3Var = (os3) wy2Var;
            mz2 mz2Var = os3Var.d;
            xy2 xy2Var = os3Var.e;
            Throwable a2 = co9.a(obj);
            if (a2 == null) {
                vr2Var = obj;
            } else {
                vr2Var = new vr2(a2, false);
            }
            if (mz2Var.e(xy2Var.getContext())) {
                os3Var.f = vr2Var;
                os3Var.c = 1;
                mz2Var.d(xy2Var.getContext(), os3Var);
                return;
            }
            g84 a3 = cpe.a();
            if (a3.c >= 4294967296L) {
                os3Var.f = vr2Var;
                os3Var.c = 1;
                vt vtVar = a3.e;
                if (vtVar == null) {
                    vtVar = new vt();
                    a3.e = vtVar;
                }
                vtVar.addLast(os3Var);
                return;
            }
            a3.j(true);
            try {
                i26 i26Var = (i26) xy2Var.getContext().get(lo7.b);
                if (i26Var != null && !i26Var.isActive()) {
                    os3Var.resumeWith(wzh.a(i26Var.getCancellationException()));
                } else {
                    Object obj2 = os3Var.h;
                    jz2 context = xy2Var.getContext();
                    Object c = ojg.c(context, obj2);
                    if (c != ojg.a) {
                        r7fVar = qhh.c(xy2Var, context, c);
                    } else {
                        r7fVar = null;
                    }
                    xy2Var.resumeWith(obj);
                    if (r7fVar == null || r7fVar.S()) {
                        ojg.a(context, c);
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
        wy2Var.resumeWith(obj);
    }
}
