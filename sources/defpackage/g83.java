package defpackage;
public final class g83 extends oib implements ht4 {
    public final byte a = 1;
    public boolean b;
    public Object c;

    public g83(x83 x83Var, ix2 ix2Var) {
        super(3, ix2Var);
        this.c = x83Var;
    }

    @Override
    public final Object a(Object obj, Object obj2, Object obj3) {
        byte b = this.a;
        xbc xbcVar = xbc.a;
        switch (b) {
            case 0:
                kn4 kn4Var = (kn4) obj;
                Throwable th = (Throwable) obj2;
                return new g83((x83) this.c, (ix2) obj3).invokeSuspend(xbcVar);
            default:
                ((Boolean) obj2).getClass();
                g83 g83Var = new g83(3, (ix2) obj3);
                g83Var.c = (hd4) obj;
                return g83Var.invokeSuspend(xbcVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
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
                    if (((x83) this.c).b(this) == ey2Var) {
                        return ey2Var;
                    }
                }
                return xbc.a;
            default:
                boolean z2 = this.b;
                if (z2) {
                    if (z2) {
                        k0f.b(obj);
                        return obj;
                    }
                    wtb.i("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                k0f.b(obj);
                hd4 hd4Var = (hd4) this.c;
                this.b = true;
                hd4Var.getClass();
                Object a = hd4.a(hd4Var, this);
                if (a == ey2Var) {
                    return ey2Var;
                }
                return a;
        }
    }

    public g83(int i, ix2 ix2Var) {
        super(i, ix2Var);
    }
}
