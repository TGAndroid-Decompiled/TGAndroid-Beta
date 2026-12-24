package defpackage;
public final class na3 extends lsb implements qw4 {
    public final byte a = 1;
    public boolean b;
    public Object c;

    public na3(eb3 eb3Var, nz2 nz2Var) {
        super(3, nz2Var);
        this.c = eb3Var;
    }

    @Override
    public final Object a(Object obj, Object obj2, Object obj3) {
        byte b = this.a;
        emc emcVar = emc.a;
        switch (b) {
            case 0:
                kq4 kq4Var = (kq4) obj;
                Throwable th = (Throwable) obj2;
                return new na3((eb3) this.c, (nz2) obj3).invokeSuspend(emcVar);
            default:
                ((Boolean) obj2).getClass();
                na3 na3Var = new na3(3, (nz2) obj3);
                na3Var.c = (jg4) obj;
                return na3Var.invokeSuspend(emcVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        j03 j03Var = j03.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (z) {
                    if (z) {
                        icf.b(obj);
                    } else {
                        cub.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                } else {
                    icf.b(obj);
                    this.b = true;
                    if (((eb3) this.c).b(this) == j03Var) {
                        return j03Var;
                    }
                }
                return emc.a;
            default:
                boolean z2 = this.b;
                if (z2) {
                    if (z2) {
                        icf.b(obj);
                        return obj;
                    }
                    cub.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                icf.b(obj);
                jg4 jg4Var = (jg4) this.c;
                this.b = true;
                jg4Var.getClass();
                Object a = jg4.a(jg4Var, this);
                if (a == j03Var) {
                    return j03Var;
                }
                return a;
        }
    }

    public na3(int i, nz2 nz2Var) {
        super(i, nz2Var);
    }
}
