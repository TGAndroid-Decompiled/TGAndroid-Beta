package defpackage;

import sun.misc.Unsafe;
public abstract class lge {
    public static cj3 a(q13 q13Var, l05 l05Var) {
        ?? b2Var = new b2(l0f.b(q13Var, o84.a), true);
        b2Var.R(t13.a, b2Var, l05Var);
        return b2Var;
    }

    public static h8b b(q13 q13Var, l05 l05Var) {
        ?? b2Var = new b2(l0f.b(q13Var, o84.a), true);
        b2Var.R(t13.a, b2Var, l05Var);
        return b2Var;
    }

    public static final Object c(i13 i13Var, l05 l05Var, v03 v03Var) {
        i13 a;
        Unsafe unsafe;
        long j;
        i13 context = v03Var.getContext();
        if (!((Boolean) i13Var.fold(Boolean.FALSE, new nq2((byte) 2))).booleanValue()) {
            a = context.plus(i13Var);
        } else {
            a = l0f.a(context, i13Var, false);
        }
        ddf.a(a);
        if (a == context) {
            zaa zaaVar = new zaa(v03Var, a);
            return iof.a(zaaVar, zaaVar, l05Var);
        }
        uq5 uq5Var = uq5.a;
        if (j36.a(a.get(uq5Var), context.get(uq5Var))) {
            wrc wrcVar = new wrc(v03Var, a);
            i13 i13Var2 = wrcVar.d;
            Object c = r3e.c(i13Var2, null);
            try {
                return iof.a(wrcVar, wrcVar, l05Var);
            } finally {
                r3e.a(i13Var2, c);
            }
        }
        zaa zaaVar2 = new zaa(v03Var, a);
        try {
            hd8.b(wbf.a(((jh0) l05Var).create(zaaVar2, zaaVar2)), fsc.a);
            do {
                unsafe = ey.a;
                j = ou3.f;
                int intVolatile = unsafe.getIntVolatile(zaaVar2, j);
                if (intVolatile != 0) {
                    if (intVolatile == 2) {
                        Object a2 = q0e.a(zaaVar2.v());
                        if (a2 instanceof ot2) {
                            throw ((ot2) a2).a;
                        }
                        return a2;
                    }
                    wzb.b("Already suspended");
                    return null;
                }
            } while (!unsafe.compareAndSwapInt(zaaVar2, j, 0, 1));
            return r13.a;
        } catch (Throwable th) {
            zaaVar2.resumeWith(new cu9(th));
            throw th;
        }
    }
}
