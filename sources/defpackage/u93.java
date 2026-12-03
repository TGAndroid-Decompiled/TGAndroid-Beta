package defpackage;
public final class u93 extends ulb implements bv4 {
    public final byte a;
    public boolean b;
    public final Object c;

    public u93(Object obj, xy2 xy2Var, byte b) {
        super(2, xy2Var);
        this.a = b;
        this.c = obj;
    }

    @Override
    public final xy2 create(Object obj, xy2 xy2Var) {
        byte b = this.a;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                return new u93((oa3) obj2, xy2Var, (byte) 0);
            default:
                return new u93((yy5) obj2, xy2Var, (byte) 1);
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        gfc gfcVar = gfc.a;
        switch (b) {
            case 0:
                return ((u93) create((hp4) obj, (xy2) obj2)).invokeSuspend(gfcVar);
            default:
                return ((u93) create((sz2) obj, (xy2) obj2)).invokeSuspend(gfcVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        Object obj2 = this.c;
        tz2 tz2Var = tz2.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (z) {
                    if (z) {
                        j4f.b(obj);
                    } else {
                        knb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                } else {
                    j4f.b(obj);
                    this.b = true;
                    if (((oa3) obj2).e(this) == tz2Var) {
                        return tz2Var;
                    }
                }
                return gfc.a;
            default:
                boolean z2 = this.b;
                if (z2) {
                    if (z2) {
                        j4f.b(obj);
                    } else {
                        knb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                } else {
                    j4f.b(obj);
                    gp4 data = ((yy5) obj2).c.a.getData();
                    this.b = true;
                    obj = qte.b(data, this);
                    if (obj == tz2Var) {
                        return tz2Var;
                    }
                }
                tn7 tn7Var = (tn7) obj;
                if (tn7Var != null) {
                    return tn7Var.a();
                }
                return c54.a;
        }
    }
}
