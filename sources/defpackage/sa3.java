package defpackage;
public final class sa3 extends fqb implements lw4 {
    public final byte a = 1;
    public boolean b;
    public Object c;

    public sa3(jb3 jb3Var, qz2 qz2Var) {
        super(3, qz2Var);
        this.c = jb3Var;
    }

    @Override
    public final Object a(Object obj, Object obj2, Object obj3) {
        byte b = this.a;
        qjc qjcVar = qjc.a;
        switch (b) {
            case 0:
                lq4 lq4Var = (lq4) obj;
                Throwable th = (Throwable) obj2;
                return new sa3((jb3) this.c, (qz2) obj3).invokeSuspend(qjcVar);
            default:
                ((Boolean) obj2).getClass();
                sa3 sa3Var = new sa3(3, (qz2) obj3);
                sa3Var.c = (mg4) obj;
                return sa3Var.invokeSuspend(qjcVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        m03 m03Var = m03.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (z) {
                    if (z) {
                        e9f.b(obj);
                    } else {
                        vrb.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                } else {
                    e9f.b(obj);
                    this.b = true;
                    if (((jb3) this.c).b(this) == m03Var) {
                        return m03Var;
                    }
                }
                return qjc.a;
            default:
                boolean z2 = this.b;
                if (z2) {
                    if (z2) {
                        e9f.b(obj);
                        return obj;
                    }
                    vrb.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                e9f.b(obj);
                mg4 mg4Var = (mg4) this.c;
                this.b = true;
                mg4Var.getClass();
                Object a = mg4.a(mg4Var, this);
                if (a == m03Var) {
                    return m03Var;
                }
                return a;
        }
    }

    public sa3(int i, qz2 qz2Var) {
        super(i, qz2Var);
    }
}
