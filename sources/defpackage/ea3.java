package defpackage;
public final class ea3 extends hob implements tv4 {
    public final byte a = 1;
    public boolean b;
    public Object c;

    public ea3(va3 va3Var, dz2 dz2Var) {
        super(3, dz2Var);
        this.c = va3Var;
    }

    @Override
    public final Object a(Object obj, Object obj2, Object obj3) {
        byte b = this.a;
        mhc mhcVar = mhc.a;
        switch (b) {
            case 0:
                vp4 vp4Var = (vp4) obj;
                Throwable th = (Throwable) obj2;
                return new ea3((va3) this.c, (dz2) obj3).invokeSuspend(mhcVar);
            default:
                ((Boolean) obj2).getClass();
                ea3 ea3Var = new ea3(3, (dz2) obj3);
                ea3Var.c = (vf4) obj;
                return ea3Var.invokeSuspend(mhcVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        zz2 zz2Var = zz2.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (z) {
                    if (z) {
                        w6f.b(obj);
                    } else {
                        xpb.d("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                } else {
                    w6f.b(obj);
                    this.b = true;
                    if (((va3) this.c).b(this) == zz2Var) {
                        return zz2Var;
                    }
                }
                return mhc.a;
            default:
                boolean z2 = this.b;
                if (z2) {
                    if (z2) {
                        w6f.b(obj);
                        return obj;
                    }
                    xpb.d("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                w6f.b(obj);
                vf4 vf4Var = (vf4) this.c;
                this.b = true;
                vf4Var.getClass();
                Object a = vf4.a(vf4Var, this);
                if (a == zz2Var) {
                    return zz2Var;
                }
                return a;
        }
    }

    public ea3(int i, dz2 dz2Var) {
        super(i, dz2Var);
    }
}
