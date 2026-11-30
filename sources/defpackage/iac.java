package defpackage;
public abstract class iac {
    public static final px5 a = new px5("UNDEFINED", (byte) 1);
    public static final px5 b = new px5("REUSABLE_CLAIMED", (byte) 1);

    public static void a(int i, Object obj) {
        if (obj != null && !b(i, obj)) {
            ClassCastException classCastException = new ClassCastException(me4.y(obj.getClass().getName(), " cannot be cast to ", ck9.k(i, "kotlin.jvm.functions.Function")));
            us5.d(classCastException, iac.class.getName());
            throw classCastException;
        }
    }

    public static boolean b(int i, Object obj) {
        int i2;
        if (obj instanceof gt4) {
            if (obj instanceof pt4) {
                i2 = ((pt4) obj).getArity();
            } else if (obj instanceof ps4) {
                i2 = 0;
            } else if (obj instanceof rs4) {
                i2 = 1;
            } else if (obj instanceof ft4) {
                i2 = 2;
            } else if (obj instanceof ht4) {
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

    public static final void c(ix2 ix2Var, Object obj) {
        Object hq2Var;
        pbc pbcVar;
        if (ix2Var instanceof ip3) {
            ip3 ip3Var = (ip3) ix2Var;
            yx2 yx2Var = ip3Var.d;
            jx2 jx2Var = ip3Var.e;
            Throwable a2 = rg9.a(obj);
            if (a2 == null) {
                hq2Var = obj;
            } else {
                hq2Var = new hq2(a2, false);
            }
            if (yx2Var.d(jx2Var.getContext())) {
                ip3Var.f = hq2Var;
                ip3Var.c = 1;
                yx2Var.c(jx2Var.getContext(), ip3Var);
                return;
            }
            i54 a3 = stb.a();
            if (a3.c >= 4294967296L) {
                ip3Var.f = hq2Var;
                ip3Var.c = 1;
                ks ksVar = a3.e;
                if (ksVar == null) {
                    ksVar = new ks();
                    a3.e = ksVar;
                }
                ksVar.addLast(ip3Var);
                return;
            }
            a3.g(true);
            try {
                fw5 fw5Var = (fw5) jx2Var.getContext().get(og5.c);
                if (fw5Var != null && !fw5Var.isActive()) {
                    ip3Var.resumeWith(k0f.a(fw5Var.getCancellationException()));
                } else {
                    Object obj2 = ip3Var.h;
                    vx2 context = jx2Var.getContext();
                    Object c = ukd.c(context, obj2);
                    if (c != ukd.a) {
                        pbcVar = d7e.c(jx2Var, context, c);
                    } else {
                        pbcVar = null;
                    }
                    jx2Var.resumeWith(obj);
                    if (pbcVar == null || pbcVar.S()) {
                        ukd.a(context, c);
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
        ix2Var.resumeWith(obj);
    }
}
