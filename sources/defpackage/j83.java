package defpackage;
public final class j83 extends vjb implements mt4 {
    public final byte a = 1;
    public boolean b;
    public Object c;

    public j83(a93 a93Var, kx2 kx2Var) {
        super(3, kx2Var);
        this.c = a93Var;
    }

    @Override
    public final Object a(Object obj, Object obj2, Object obj3) {
        byte b = this.a;
        edc edcVar = edc.a;
        switch (b) {
            case 0:
                pn4 pn4Var = (pn4) obj;
                Throwable th = (Throwable) obj2;
                return new j83((a93) this.c, (kx2) obj3).invokeSuspend(edcVar);
            default:
                ((Boolean) obj2).getClass();
                j83 j83Var = new j83(3, (kx2) obj3);
                j83Var.c = (nd4) obj;
                return j83Var.invokeSuspend(edcVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        gy2 gy2Var = gy2.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (z) {
                    if (z) {
                        e2f.b(obj);
                    } else {
                        llb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                } else {
                    e2f.b(obj);
                    this.b = true;
                    if (((a93) this.c).b(this) == gy2Var) {
                        return gy2Var;
                    }
                }
                return edc.a;
            default:
                boolean z2 = this.b;
                if (z2) {
                    if (z2) {
                        e2f.b(obj);
                        return obj;
                    }
                    llb.g("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                e2f.b(obj);
                nd4 nd4Var = (nd4) this.c;
                this.b = true;
                nd4Var.getClass();
                Object a = nd4.a(nd4Var, this);
                if (a == gy2Var) {
                    return gy2Var;
                }
                return a;
        }
    }

    public j83(int i, kx2 kx2Var) {
        super(i, kx2Var);
    }
}
