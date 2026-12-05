package defpackage;
public final class t93 extends hnb implements jv4 {
    public final byte a;
    public boolean b;
    public final Object c;

    public t93(Object obj, wy2 wy2Var, byte b) {
        super(2, wy2Var);
        this.a = b;
        this.c = obj;
    }

    @Override
    public final wy2 create(Object obj, wy2 wy2Var) {
        byte b = this.a;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                return new t93((na3) obj2, wy2Var, (byte) 0);
            default:
                return new t93((iz5) obj2, wy2Var, (byte) 1);
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        vgc vgcVar = vgc.a;
        switch (b) {
            case 0:
                return ((t93) create((pp4) obj, (wy2) obj2)).invokeSuspend(vgcVar);
            default:
                return ((t93) create((rz2) obj, (wy2) obj2)).invokeSuspend(vgcVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        Object obj2 = this.c;
        sz2 sz2Var = sz2.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (z) {
                    if (z) {
                        e6f.b(obj);
                    } else {
                        xob.c("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                } else {
                    e6f.b(obj);
                    this.b = true;
                    if (((na3) obj2).e(this) == sz2Var) {
                        return sz2Var;
                    }
                }
                return vgc.a;
            default:
                boolean z2 = this.b;
                if (z2) {
                    if (z2) {
                        e6f.b(obj);
                    } else {
                        xob.c("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                } else {
                    e6f.b(obj);
                    op4 data = ((iz5) obj2).c.a.getData();
                    this.b = true;
                    obj = gve.b(data, this);
                    if (obj == sz2Var) {
                        return sz2Var;
                    }
                }
                eo7 eo7Var = (eo7) obj;
                if (eo7Var != null) {
                    return eo7Var.a();
                }
                return c54.a;
        }
    }
}
