package defpackage;
public final class oma extends yib implements mt4 {
    public boolean a;
    public qn4 b;
    public Throwable c;
    public final tma d;

    public oma(tma tmaVar, fy2 fy2Var) {
        super(3, fy2Var);
        this.d = tmaVar;
    }

    @Override
    public final Object a(Object obj, Object obj2, Object obj3) {
        oma omaVar = new oma(this.d, (fy2) obj3);
        omaVar.b = (qn4) obj;
        omaVar.c = (Throwable) obj2;
        return omaVar.invokeSuspend(icc.a);
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        boolean z = this.a;
        if (z) {
            if (z) {
                w0f.b(obj);
            } else {
                okb.g("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
        } else {
            w0f.b(obj);
            qn4 qn4Var = this.b;
            Throwable th = this.c;
            lca a = this.d.b.a(null);
            hca hcaVar = new hca(a, null, null);
            StringBuilder sb = new StringBuilder("Init session datastore failed with exception message: ");
            sb.append(th.getMessage());
            sb.append(". Emit fallback session ");
            ht2.x(sb, a.a, "FirebaseSessions");
            this.b = null;
            this.a = true;
            Object c = qn4Var.c(hcaVar, this);
            bz2 bz2Var = bz2.a;
            if (c == bz2Var) {
                return bz2Var;
            }
        }
        return icc.a;
    }
}
