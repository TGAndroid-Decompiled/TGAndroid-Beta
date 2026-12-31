package defpackage;
public abstract class pef {
    public static final xt2 a = new xt2("UNDEFINED", (byte) 4);
    public static final xt2 b = new xt2("REUSABLE_CLAIMED", (byte) 4);

    public static void a(int i, Object obj) {
        if (obj != null && !b(i, obj)) {
            ClassCastException classCastException = new ClassCastException(zo6.o(obj.getClass().getName(), " cannot be cast to ", loa.k(i, "kotlin.jvm.functions.Function")));
            lv5.e(classCastException, pef.class.getName());
            throw classCastException;
        }
    }

    public static boolean b(int i, Object obj) {
        int i2;
        if (obj instanceof wu4) {
            if (obj instanceof fv4) {
                i2 = ((fv4) obj).getArity();
            } else if (obj instanceof fu4) {
                i2 = 0;
            } else if (obj instanceof hu4) {
                i2 = 1;
            } else if (obj instanceof vu4) {
                i2 = 2;
            } else if (obj instanceof xu4) {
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

    public static final void c(hx2 hx2Var, Object obj) {
        Object fq2Var;
        wff wffVar;
        if (hx2Var instanceof yq3) {
            yq3 yq3Var = (yq3) hx2Var;
            xx2 xx2Var = yq3Var.d;
            ix2 ix2Var = yq3Var.e;
            Throwable a2 = pi9.a(obj);
            if (a2 == null) {
                fq2Var = obj;
            } else {
                fq2Var = new fq2(a2, false);
            }
            if (xx2Var.e(ix2Var.getContext())) {
                yq3Var.f = fq2Var;
                yq3Var.c = 1;
                xx2Var.d(ix2Var.getContext(), yq3Var);
                return;
            }
            f64 a3 = yxe.a();
            if (a3.c >= 4294967296L) {
                yq3Var.f = fq2Var;
                yq3Var.c = 1;
                wt wtVar = a3.e;
                if (wtVar == null) {
                    wtVar = new wt();
                    a3.e = wtVar;
                }
                wtVar.addLast(yq3Var);
                return;
            }
            a3.j(true);
            try {
                xy5 xy5Var = (xy5) ix2Var.getContext().get(fk7.c);
                if (xy5Var != null && !xy5Var.isActive()) {
                    yq3Var.resumeWith(x7i.a(xy5Var.getCancellationException()));
                } else {
                    Object obj2 = yq3Var.h;
                    ux2 context = ix2Var.getContext();
                    Object c = hrg.c(context, obj2);
                    if (c != hrg.a) {
                        wffVar = sqh.c(ix2Var, context, c);
                    } else {
                        wffVar = null;
                    }
                    ix2Var.resumeWith(obj);
                    if (wffVar == null || wffVar.S()) {
                        hrg.a(context, c);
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
        hx2Var.resumeWith(obj);
    }
}
