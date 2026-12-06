package defpackage;
public final class ba3 extends pnb implements qv4 {
    public final byte a = 1;
    public boolean b;
    public Object c;

    public ba3(sa3 sa3Var, bz2 bz2Var) {
        super(3, bz2Var);
        this.c = sa3Var;
    }

    @Override
    public final Object a(Object obj, Object obj2, Object obj3) {
        byte b = this.a;
        chc chcVar = chc.a;
        switch (b) {
            case 0:
                rp4 rp4Var = (rp4) obj;
                Throwable th = (Throwable) obj2;
                return new ba3((sa3) this.c, (bz2) obj3).invokeSuspend(chcVar);
            default:
                ((Boolean) obj2).getClass();
                ba3 ba3Var = new ba3(3, (bz2) obj3);
                ba3Var.c = (sf4) obj;
                return ba3Var.invokeSuspend(chcVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        xz2 xz2Var = xz2.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (z) {
                    if (z) {
                        i6f.b(obj);
                    } else {
                        fpb.c("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                } else {
                    i6f.b(obj);
                    this.b = true;
                    if (((sa3) this.c).b(this) == xz2Var) {
                        return xz2Var;
                    }
                }
                return chc.a;
            default:
                boolean z2 = this.b;
                if (z2) {
                    if (z2) {
                        i6f.b(obj);
                        return obj;
                    }
                    fpb.c("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                i6f.b(obj);
                sf4 sf4Var = (sf4) this.c;
                this.b = true;
                sf4Var.getClass();
                Object a = sf4.a(sf4Var, this);
                if (a == xz2Var) {
                    return xz2Var;
                }
                return a;
        }
    }

    public ba3(int i, bz2 bz2Var) {
        super(i, bz2Var);
    }
}
