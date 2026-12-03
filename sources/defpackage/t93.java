package defpackage;
public final class t93 extends tlb implements zu4 {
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
                return new t93((wy5) obj2, wy2Var, (byte) 1);
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        ffc ffcVar = ffc.a;
        switch (b) {
            case 0:
                return ((t93) create((fp4) obj, (wy2) obj2)).invokeSuspend(ffcVar);
            default:
                return ((t93) create((rz2) obj, (wy2) obj2)).invokeSuspend(ffcVar);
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
                        j4f.b(obj);
                    } else {
                        jnb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                } else {
                    j4f.b(obj);
                    this.b = true;
                    if (((na3) obj2).e(this) == sz2Var) {
                        return sz2Var;
                    }
                }
                return ffc.a;
            default:
                boolean z2 = this.b;
                if (z2) {
                    if (z2) {
                        j4f.b(obj);
                    } else {
                        jnb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                } else {
                    j4f.b(obj);
                    ep4 data = ((wy5) obj2).c.a.getData();
                    this.b = true;
                    obj = qte.b(data, this);
                    if (obj == sz2Var) {
                        return sz2Var;
                    }
                }
                sn7 sn7Var = (sn7) obj;
                if (sn7Var != null) {
                    return sn7Var.a();
                }
                return b54.a;
        }
    }
}
