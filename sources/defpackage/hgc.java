package defpackage;
public abstract class hgc {
    public static final sv2 a = new sv2("UNDEFINED", (byte) 3);
    public static final sv2 b = new sv2("REUSABLE_CLAIMED", (byte) 3);

    public static void a(int i, Object obj) {
        if (obj != null && !b(i, obj)) {
            ClassCastException classCastException = new ClassCastException(bh4.y(obj.getClass().getName(), " cannot be cast to ", op9.k(i, "kotlin.jvm.functions.Function")));
            hx5.d(classCastException, hgc.class.getName());
            throw classCastException;
        }
    }

    public static boolean b(int i, Object obj) {
        int i2;
        if (obj instanceof uv4) {
            if (obj instanceof dw4) {
                i2 = ((dw4) obj).getArity();
            } else if (obj instanceof dv4) {
                i2 = 0;
            } else if (obj instanceof fv4) {
                i2 = 1;
            } else if (obj instanceof tv4) {
                i2 = 2;
            } else if (obj instanceof vv4) {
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

    public static final void c(gz2 gz2Var, Object obj) {
        Object yr2Var;
        ohc ohcVar;
        if (gz2Var instanceof ir3) {
            ir3 ir3Var = (ir3) gz2Var;
            wz2 wz2Var = ir3Var.d;
            hz2 hz2Var = ir3Var.e;
            Throwable a2 = dm9.a(obj);
            if (a2 == null) {
                yr2Var = obj;
            } else {
                yr2Var = new yr2(a2, false);
            }
            if (wz2Var.d(hz2Var.getContext())) {
                ir3Var.f = yr2Var;
                ir3Var.c = 1;
                wz2Var.c(hz2Var.getContext(), ir3Var);
                return;
            }
            i74 a3 = rzb.a();
            if (a3.c >= 4294967296L) {
                ir3Var.f = yr2Var;
                ir3Var.c = 1;
                jt jtVar = a3.e;
                if (jtVar == null) {
                    jtVar = new jt();
                    a3.e = jtVar;
                }
                jtVar.addLast(ir3Var);
                return;
            }
            a3.g(true);
            try {
                v06 v06Var = (v06) hz2Var.getContext().get(dl5.c);
                if (v06Var != null && !v06Var.isActive()) {
                    ir3Var.resumeWith(f7f.a(v06Var.getCancellationException()));
                } else {
                    Object obj2 = ir3Var.h;
                    tz2 context = hz2Var.getContext();
                    Object c = jrd.c(context, obj2);
                    if (c != jrd.a) {
                        ohcVar = cne.c(hz2Var, context, c);
                    } else {
                        ohcVar = null;
                    }
                    hz2Var.resumeWith(obj);
                    if (ohcVar == null || ohcVar.S()) {
                        jrd.a(context, c);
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
        gz2Var.resumeWith(obj);
    }
}
