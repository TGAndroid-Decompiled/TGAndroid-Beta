package defpackage;
public final class pa3 extends zpb implements gw4 {
    public final byte a;
    public boolean b;
    public final Object c;

    public pa3(Object obj, qz2 qz2Var, byte b) {
        super(2, qz2Var);
        this.a = b;
        this.c = obj;
    }

    @Override
    public final qz2 create(Object obj, qz2 qz2Var) {
        byte b = this.a;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                return new pa3((jb3) obj2, qz2Var, (byte) 0);
            default:
                return new pa3((n16) obj2, qz2Var, (byte) 1);
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        mjc mjcVar = mjc.a;
        switch (b) {
            case 0:
                return ((pa3) create((kq4) obj, (qz2) obj2)).invokeSuspend(mjcVar);
            default:
                return ((pa3) create((l03) obj, (qz2) obj2)).invokeSuspend(mjcVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        Object obj2 = this.c;
        m03 m03Var = m03.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (z) {
                    if (z) {
                        a9f.b(obj);
                    } else {
                        prb.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                } else {
                    a9f.b(obj);
                    this.b = true;
                    if (((jb3) obj2).e(this) == m03Var) {
                        return m03Var;
                    }
                }
                return mjc.a;
            default:
                boolean z2 = this.b;
                if (z2) {
                    if (z2) {
                        a9f.b(obj);
                    } else {
                        prb.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                } else {
                    a9f.b(obj);
                    jq4 data = ((n16) obj2).c.a.getData();
                    this.b = true;
                    obj = eye.b(data, this);
                    if (obj == m03Var) {
                        return m03Var;
                    }
                }
                dq7 dq7Var = (dq7) obj;
                if (dq7Var != null) {
                    return dq7Var.a();
                }
                return y54.a;
        }
    }
}
