package defpackage;
public final class ka3 extends lsb implements ow4 {
    public final byte a;
    public boolean b;
    public final Object c;

    public ka3(Object obj, nz2 nz2Var, byte b) {
        super(2, nz2Var);
        this.a = b;
        this.c = obj;
    }

    @Override
    public final nz2 create(Object obj, nz2 nz2Var) {
        byte b = this.a;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                return new ka3((eb3) obj2, nz2Var, (byte) 0);
            default:
                return new ka3((b26) obj2, nz2Var, (byte) 1);
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        emc emcVar = emc.a;
        switch (b) {
            case 0:
                return ((ka3) create((kq4) obj, (nz2) obj2)).invokeSuspend(emcVar);
            default:
                return ((ka3) create((i03) obj, (nz2) obj2)).invokeSuspend(emcVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        Object obj2 = this.c;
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
                    if (((eb3) obj2).e(this) == j03Var) {
                        return j03Var;
                    }
                }
                return emc.a;
            default:
                boolean z2 = this.b;
                if (z2) {
                    if (z2) {
                        icf.b(obj);
                    } else {
                        cub.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                } else {
                    icf.b(obj);
                    jq4 data = ((b26) obj2).c.a.getData();
                    this.b = true;
                    obj = k1f.b(data, this);
                    if (obj == j03Var) {
                        return j03Var;
                    }
                }
                ir7 ir7Var = (ir7) obj;
                if (ir7Var != null) {
                    return ir7Var.a();
                }
                return x54.a;
        }
    }
}
