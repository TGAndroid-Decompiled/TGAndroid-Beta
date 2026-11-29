package defpackage;
public final class c93 extends yib implements kt4 {
    public final byte a;
    public boolean b;
    public final Object c;

    public c93(Object obj, fy2 fy2Var, byte b) {
        super(2, fy2Var);
        this.a = b;
        this.c = obj;
    }

    @Override
    public final fy2 create(Object obj, fy2 fy2Var) {
        byte b = this.a;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                return new c93((w93) obj2, fy2Var, (byte) 0);
            default:
                return new c93((ww5) obj2, fy2Var, (byte) 1);
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        icc iccVar = icc.a;
        switch (b) {
            case 0:
                return ((c93) create((qn4) obj, (fy2) obj2)).invokeSuspend(iccVar);
            default:
                return ((c93) create((az2) obj, (fy2) obj2)).invokeSuspend(iccVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        Object obj2 = this.c;
        bz2 bz2Var = bz2.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (z) {
                    if (z) {
                        w0f.b(obj);
                    } else {
                        okb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                } else {
                    w0f.b(obj);
                    this.b = true;
                    if (((w93) obj2).e(this) == bz2Var) {
                        return bz2Var;
                    }
                }
                return icc.a;
            default:
                boolean z2 = this.b;
                if (z2) {
                    if (z2) {
                        w0f.b(obj);
                    } else {
                        okb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                } else {
                    w0f.b(obj);
                    pn4 data = ((ww5) obj2).c.a.getData();
                    this.b = true;
                    obj = cqe.b(data, this);
                    if (obj == bz2Var) {
                        return bz2Var;
                    }
                }
                wl7 wl7Var = (wl7) obj;
                if (wl7Var != null) {
                    return wl7Var.a();
                }
                return d44.a;
        }
    }
}
