package defpackage;
public final class u93 extends dob implements kx4 {
    public final byte a;
    public boolean b;
    public final Object c;

    public u93(Object obj, uy2 uy2Var, byte b) {
        super(2, uy2Var);
        this.a = b;
        this.c = obj;
    }

    @Override
    public final uy2 create(Object obj, uy2 uy2Var) {
        byte b = this.a;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                return new u93((oa3) obj2, uy2Var, (byte) 0);
            default:
                return new u93((d26) obj2, uy2Var, (byte) 1);
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        j4f j4fVar = j4f.a;
        switch (b) {
            case 0:
                return ((u93) create((fr4) obj, (uy2) obj2)).invokeSuspend(j4fVar);
            default:
                return ((u93) create((pz2) obj, (uy2) obj2)).invokeSuspend(j4fVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        Object obj2 = this.c;
        qz2 qz2Var = qz2.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (z) {
                    if (z) {
                        gwh.b(obj);
                    } else {
                        vce.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                } else {
                    gwh.b(obj);
                    this.b = true;
                    if (((oa3) obj2).e(this) == qz2Var) {
                        return qz2Var;
                    }
                }
                return j4f.a;
            default:
                boolean z2 = this.b;
                if (z2) {
                    if (z2) {
                        gwh.b(obj);
                    } else {
                        vce.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                } else {
                    gwh.b(obj);
                    er4 data = ((d26) obj2).c.a.getData();
                    this.b = true;
                    obj = slh.b(data, this);
                    if (obj == qz2Var) {
                        return qz2Var;
                    }
                }
                iq7 iq7Var = (iq7) obj;
                if (iq7Var != null) {
                    return iq7Var.a();
                }
                return d64.a;
        }
    }
}
