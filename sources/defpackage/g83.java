package defpackage;
public final class g83 extends vjb implements kt4 {
    public final byte a;
    public boolean b;
    public final Object c;

    public g83(Object obj, kx2 kx2Var, byte b) {
        super(2, kx2Var);
        this.a = b;
        this.c = obj;
    }

    @Override
    public final kx2 create(Object obj, kx2 kx2Var) {
        byte b = this.a;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                return new g83((a93) obj2, kx2Var, (byte) 0);
            default:
                return new g83((ex5) obj2, kx2Var, (byte) 1);
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        edc edcVar = edc.a;
        switch (b) {
            case 0:
                return ((g83) create((pn4) obj, (kx2) obj2)).invokeSuspend(edcVar);
            default:
                return ((g83) create((fy2) obj, (kx2) obj2)).invokeSuspend(edcVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        Object obj2 = this.c;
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
                    if (((a93) obj2).e(this) == gy2Var) {
                        return gy2Var;
                    }
                }
                return edc.a;
            default:
                boolean z2 = this.b;
                if (z2) {
                    if (z2) {
                        e2f.b(obj);
                    } else {
                        llb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                } else {
                    e2f.b(obj);
                    on4 data = ((ex5) obj2).c.a.getData();
                    this.b = true;
                    obj = ore.b(data, this);
                    if (obj == gy2Var) {
                        return gy2Var;
                    }
                }
                dm7 dm7Var = (dm7) obj;
                if (dm7Var != null) {
                    return dm7Var.a();
                }
                return k34.a;
        }
    }
}
