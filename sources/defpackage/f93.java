package defpackage;
public final class f93 extends yib implements mt4 {
    public final byte a = 1;
    public boolean b;
    public Object c;

    public f93(w93 w93Var, fy2 fy2Var) {
        super(3, fy2Var);
        this.c = w93Var;
    }

    @Override
    public final Object a(Object obj, Object obj2, Object obj3) {
        byte b = this.a;
        icc iccVar = icc.a;
        switch (b) {
            case 0:
                qn4 qn4Var = (qn4) obj;
                Throwable th = (Throwable) obj2;
                return new f93((w93) this.c, (fy2) obj3).invokeSuspend(iccVar);
            default:
                ((Boolean) obj2).getClass();
                f93 f93Var = new f93(3, (fy2) obj3);
                f93Var.c = (od4) obj;
                return f93Var.invokeSuspend(iccVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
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
                    if (((w93) this.c).b(this) == bz2Var) {
                        return bz2Var;
                    }
                }
                return icc.a;
            default:
                boolean z2 = this.b;
                if (z2) {
                    if (z2) {
                        w0f.b(obj);
                        return obj;
                    }
                    okb.g("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                w0f.b(obj);
                od4 od4Var = (od4) this.c;
                this.b = true;
                od4Var.getClass();
                Object a = od4.a(od4Var, this);
                if (a == bz2Var) {
                    return bz2Var;
                }
                return a;
        }
    }

    public f93(int i, fy2 fy2Var) {
        super(i, fy2Var);
    }
}
