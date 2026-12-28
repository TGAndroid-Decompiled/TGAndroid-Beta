package defpackage;
public abstract class g1i {
    public static z0i a;

    public static final Object a(n2a n2aVar, n2a n2aVar2, kx4 kx4Var) {
        Object ur2Var;
        Object C;
        try {
            s2f.a(2, kx4Var);
            ur2Var = kx4Var.invoke(n2aVar2, n2aVar);
        } catch (Throwable th) {
            ur2Var = new ur2(th, false);
        }
        qz2 qz2Var = qz2.a;
        if (ur2Var != qz2Var && (C = n2aVar.C(ur2Var)) != ycg.b) {
            if (!(C instanceof ur2)) {
                return ycg.a(C);
            }
            throw ((ur2) C).a;
        }
        return qz2Var;
    }

    public static synchronized uzh b(iyh iyhVar) {
        uzh uzhVar;
        synchronized (g1i.class) {
            z0i z0iVar = a;
            if (z0iVar == null) {
                z0iVar = new z0i((byte) 0);
                a = z0iVar;
            }
            uzhVar = (uzh) z0iVar.c(iyhVar);
        }
        return uzhVar;
    }
}
