package defpackage;
public final class a93 extends xkb implements gu4 {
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
                return new a93((cy5) obj2, dy2Var, (byte) 1);
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        gec gecVar = gec.a;
        switch (b) {
            case 0:
                return ((a93) create((mo4) obj, (dy2) obj2)).invokeSuspend(gecVar);
            default:
                return ((a93) create((yy2) obj, (dy2) obj2)).invokeSuspend(gecVar);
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
                        i3f.b(obj);
                    } else {
                        nmb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                } else {
                    i3f.b(obj);
                    this.b = true;
                    if (((u93) obj2).e(this) == zy2Var) {
                        return zy2Var;
                    }
                }
                return gec.a;
            default:
                boolean z2 = this.b;
                if (z2) {
                    if (z2) {
                        i3f.b(obj);
                    } else {
                        nmb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                } else {
                    i3f.b(obj);
                    lo4 data = ((cy5) obj2).c.a.getData();
                    this.b = true;
                    obj = ose.b(data, this);
                    if (obj == zy2Var) {
                        return zy2Var;
                    }
                }
                cn7 cn7Var = (cn7) obj;
                if (cn7Var != null) {
                    return cn7Var.a();
                }
                return g44.a;
        }
    }
}
