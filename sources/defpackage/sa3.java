package defpackage;
public final class sa3 extends dqb implements jw4 {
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
        ojc ojcVar = ojc.a;
        switch (b) {
            case 0:
                lq4 lq4Var = (lq4) obj;
                Throwable th = (Throwable) obj2;
                return new sa3((jb3) this.c, (qz2) obj3).invokeSuspend(ojcVar);
            default:
                ((Boolean) obj2).getClass();
                sa3 sa3Var = new sa3(3, (qz2) obj3);
                sa3Var.c = (mg4) obj;
                return sa3Var.invokeSuspend(ojcVar);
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
                        c9f.b(obj);
                    } else {
                        trb.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                } else {
                    c9f.b(obj);
                    this.b = true;
                    if (((jb3) this.c).b(this) == m03Var) {
                        return m03Var;
                    }
                }
                return ojc.a;
            default:
                boolean z2 = this.b;
                if (z2) {
                    if (z2) {
                        c9f.b(obj);
                        return obj;
                    }
                    trb.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                c9f.b(obj);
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
