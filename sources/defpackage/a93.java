package defpackage;
public final class a93 extends alb implements hu4 {
    public final byte a;
    public boolean b;
    public final Object c;

    public a93(Object obj, dy2 dy2Var, byte b) {
        super(2, dy2Var);
        this.a = b;
        this.c = obj;
    }

    @Override
    public final dy2 create(Object obj, dy2 dy2Var) {
        byte b = this.a;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                return new a93((u93) obj2, dy2Var, (byte) 0);
            default:
                return new a93((dy5) obj2, dy2Var, (byte) 1);
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        jec jecVar = jec.a;
        switch (b) {
            case 0:
                return ((a93) create((no4) obj, (dy2) obj2)).invokeSuspend(jecVar);
            default:
                return ((a93) create((yy2) obj, (dy2) obj2)).invokeSuspend(jecVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        Object obj2 = this.c;
        zy2 zy2Var = zy2.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (z) {
                    if (z) {
                        l3f.b(obj);
                    } else {
                        qmb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                } else {
                    l3f.b(obj);
                    this.b = true;
                    if (((u93) obj2).e(this) == zy2Var) {
                        return zy2Var;
                    }
                }
                return jec.a;
            default:
                boolean z2 = this.b;
                if (z2) {
                    if (z2) {
                        l3f.b(obj);
                    } else {
                        qmb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                } else {
                    l3f.b(obj);
                    mo4 data = ((dy5) obj2).c.a.getData();
                    this.b = true;
                    obj = rse.b(data, this);
                    if (obj == zy2Var) {
                        return zy2Var;
                    }
                }
                dn7 dn7Var = (dn7) obj;
                if (dn7Var != null) {
                    return dn7Var.a();
                }
                return h44.a;
        }
    }
}
