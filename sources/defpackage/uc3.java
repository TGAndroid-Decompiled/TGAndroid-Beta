package defpackage;
public final class uc3 extends b0c implements m15 {
    public final byte a = 1;
    public boolean b;
    public Object c;

    public uc3(ld3 ld3Var, p13 p13Var) {
        super(3, p13Var);
        this.c = ld3Var;
    }

    @Override
    public final Object a(Object obj, Object obj2, Object obj3) {
        byte b = this.a;
        rde rdeVar = rde.a;
        switch (b) {
            case 0:
                dv4 dv4Var = (dv4) obj;
                Throwable th = (Throwable) obj2;
                return new uc3((ld3) this.c, (p13) obj3).invokeSuspend(rdeVar);
            default:
                ((Boolean) obj2).getClass();
                uc3 uc3Var = new uc3(3, (p13) obj3);
                uc3Var.c = (xk4) obj;
                return uc3Var.invokeSuspend(rdeVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        l23 l23Var = l23.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (z) {
                    if (z) {
                        q5h.b(obj);
                    } else {
                        dld.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                } else {
                    q5h.b(obj);
                    this.b = true;
                    if (((ld3) this.c).b(this) == l23Var) {
                        return l23Var;
                    }
                }
                return rde.a;
            default:
                boolean z2 = this.b;
                if (z2) {
                    if (z2) {
                        q5h.b(obj);
                        return obj;
                    }
                    dld.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                q5h.b(obj);
                xk4 xk4Var = (xk4) this.c;
                this.b = true;
                xk4Var.getClass();
                Object a = xk4.a(xk4Var, this);
                if (a == l23Var) {
                    return l23Var;
                }
                return a;
        }
    }

    public uc3(int i, p13 p13Var) {
        super(i, p13Var);
    }
}
