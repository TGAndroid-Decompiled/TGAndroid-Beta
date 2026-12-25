package defpackage;
public final class ad3 extends bzb implements q15 {
    public final byte a = 1;
    public boolean b;
    public Object c;

    public ad3(rd3 rd3Var, v13 v13Var) {
        super(3, v13Var);
        this.c = rd3Var;
    }

    @Override
    public final Object a(Object obj, Object obj2, Object obj3) {
        byte b = this.a;
        etc etcVar = etc.a;
        switch (b) {
            case 0:
                hv4 hv4Var = (hv4) obj;
                Throwable th = (Throwable) obj2;
                return new ad3((rd3) this.c, (v13) obj3).invokeSuspend(etcVar);
            default:
                ((Boolean) obj2).getClass();
                ad3 ad3Var = new ad3(3, (v13) obj3);
                ad3Var.c = (cl4) obj;
                return ad3Var.invokeSuspend(etcVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        r23 r23Var = r23.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (z) {
                    if (z) {
                        blf.b(obj);
                    } else {
                        qac.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                } else {
                    blf.b(obj);
                    this.b = true;
                    if (((rd3) this.c).b(this) == r23Var) {
                        return r23Var;
                    }
                }
                return etc.a;
            default:
                boolean z2 = this.b;
                if (z2) {
                    if (z2) {
                        blf.b(obj);
                        return obj;
                    }
                    qac.g("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                blf.b(obj);
                cl4 cl4Var = (cl4) this.c;
                this.b = true;
                cl4Var.getClass();
                Object a = cl4.a(cl4Var, this);
                if (a == r23Var) {
                    return r23Var;
                }
                return a;
        }
    }

    public ad3(int i, v13 v13Var) {
        super(i, v13Var);
    }
}
