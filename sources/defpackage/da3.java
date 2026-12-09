package defpackage;
public final class da3 extends lob implements tv4 {
    public final byte a;
    public boolean b;
    public final Object c;

    public da3(Object obj, gz2 gz2Var, byte b) {
        super(2, gz2Var);
        this.a = b;
        this.c = obj;
    }

    @Override
    public final gz2 create(Object obj, gz2 gz2Var) {
        byte b = this.a;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                return new da3((xa3) obj2, gz2Var, (byte) 0);
            default:
                return new da3((r06) obj2, gz2Var, (byte) 1);
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        whc whcVar = whc.a;
        switch (b) {
            case 0:
                return ((da3) create((xp4) obj, (gz2) obj2)).invokeSuspend(whcVar);
            default:
                return ((da3) create((b03) obj, (gz2) obj2)).invokeSuspend(whcVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        Object obj2 = this.c;
        c03 c03Var = c03.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (z) {
                    if (z) {
                        f7f.b(obj);
                    } else {
                        bqb.d("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                } else {
                    f7f.b(obj);
                    this.b = true;
                    if (((xa3) obj2).e(this) == c03Var) {
                        return c03Var;
                    }
                }
                return whc.a;
            default:
                boolean z2 = this.b;
                if (z2) {
                    if (z2) {
                        f7f.b(obj);
                    } else {
                        bqb.d("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                } else {
                    f7f.b(obj);
                    wp4 data = ((r06) obj2).c.a.getData();
                    this.b = true;
                    obj = ewe.b(data, this);
                    if (obj == c03Var) {
                        return c03Var;
                    }
                }
                rp7 rp7Var = (rp7) obj;
                if (rp7Var != null) {
                    return rp7Var.a();
                }
                return k54.a;
        }
    }
}
