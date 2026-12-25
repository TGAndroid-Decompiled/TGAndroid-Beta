package defpackage;

import sun.misc.Unsafe;
public abstract class the {
    public static fk3 a(q23 q23Var, o15 o15Var) {
        ?? b2Var = new b2(w1f.b(q23Var, t94.a), true);
        b2Var.R(t23.a, b2Var, o15Var);
        return b2Var;
    }

    public static e9b b(q23 q23Var, o15 o15Var) {
        ?? b2Var = new b2(w1f.b(q23Var, t94.a), true);
        b2Var.R(t23.a, b2Var, o15Var);
        return b2Var;
    }

    public static final Object c(i23 i23Var, o15 o15Var, v13 v13Var) {
        i23 a;
        Unsafe unsafe;
        long j;
        i23 context = v13Var.getContext();
        if (!((Boolean) i23Var.fold(Boolean.FALSE, new or2((byte) 2))).booleanValue()) {
            a = context.plus(i23Var);
        } else {
            a = w1f.a(context, i23Var, false);
        }
        ief.a(a);
        if (a == context) {
            nba nbaVar = new nba(v13Var, a);
            return ppf.a(nbaVar, nbaVar, o15Var);
        }
        xr5 xr5Var = xr5.a;
        if (n46.a(a.get(xr5Var), context.get(xr5Var))) {
            vsc vscVar = new vsc(v13Var, a);
            i23 i23Var2 = vscVar.d;
            Object c = y4e.c(i23Var2, null);
            try {
                return ppf.a(vscVar, vscVar, o15Var);
            } finally {
                y4e.a(i23Var2, c);
            }
        }
        nba nbaVar2 = new nba(v13Var, a);
        try {
            nrc.c(fdf.a(((ki0) o15Var).create(nbaVar2, nbaVar2)), etc.a);
            do {
                unsafe = ez.a;
                j = tv3.f;
                int intVolatile = unsafe.getIntVolatile(nbaVar2, j);
                if (intVolatile != 0) {
                    if (intVolatile == 2) {
                        Object a2 = w1e.a(nbaVar2.v());
                        if (a2 instanceof pu2) {
                            throw ((pu2) a2).a;
                        }
                        return a2;
                    }
                    qac.g("Already suspended");
                    return null;
                }
            } while (!unsafe.compareAndSwapInt(nbaVar2, j, 0, 1));
            return r23.a;
        } catch (Throwable th) {
            nbaVar2.resumeWith(new tu9(th));
            throw th;
        }
    }
}
