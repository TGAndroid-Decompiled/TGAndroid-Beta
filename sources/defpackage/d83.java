package defpackage;
public final class d83 extends oib implements ft4 {
    public final byte a;
    public boolean b;
    public final Object c;

    public d83(Object obj, ix2 ix2Var, byte b) {
        super(2, ix2Var);
        this.a = b;
        this.c = obj;
    }

    @Override
    public final ix2 create(Object obj, ix2 ix2Var) {
        byte b = this.a;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                return new d83((x83) obj2, ix2Var, (byte) 0);
            default:
                return new d83((bw5) obj2, ix2Var, (byte) 1);
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        xbc xbcVar = xbc.a;
        switch (b) {
            case 0:
                return ((d83) create((kn4) obj, (ix2) obj2)).invokeSuspend(xbcVar);
            default:
                return ((d83) create((dy2) obj, (ix2) obj2)).invokeSuspend(xbcVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        Object obj2 = this.c;
        ey2 ey2Var = ey2.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (z) {
                    if (z) {
                        k0f.b(obj);
                    } else {
                        wtb.i("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                } else {
                    k0f.b(obj);
                    this.b = true;
                    if (((x83) obj2).e(this) == ey2Var) {
                        return ey2Var;
                    }
                }
                return xbc.a;
            default:
                boolean z2 = this.b;
                if (z2) {
                    if (z2) {
                        k0f.b(obj);
                    } else {
                        wtb.i("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                } else {
                    k0f.b(obj);
                    jn4 data = ((bw5) obj2).c.a.getData();
                    this.b = true;
                    obj = npe.b(data, this);
                    if (obj == ey2Var) {
                        return ey2Var;
                    }
                }
                bl7 bl7Var = (bl7) obj;
                if (bl7Var != null) {
                    return bl7Var.a();
                }
                return h34.a;
        }
    }
}
