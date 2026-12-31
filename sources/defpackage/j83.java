package defpackage;
public final class j83 extends ajb implements xu4 {
    public final byte a = 1;
    public boolean b;
    public Object c;

    public j83(a93 a93Var, hx2 hx2Var) {
        super(3, hx2Var);
        this.c = a93Var;
    }

    @Override
    public final Object a(Object obj, Object obj2, Object obj3) {
        byte b = this.a;
        fgf fgfVar = fgf.a;
        switch (b) {
            case 0:
                uo4 uo4Var = (uo4) obj;
                Throwable th = (Throwable) obj2;
                return new j83((a93) this.c, (hx2) obj3).invokeSuspend(fgfVar);
            default:
                ((Boolean) obj2).getClass();
                j83 j83Var = new j83(3, (hx2) obj3);
                j83Var.c = (bf4) obj;
                return j83Var.invokeSuspend(fgfVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        dy2 dy2Var = dy2.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (z) {
                    if (z) {
                        x7i.b(obj);
                    } else {
                        une.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                } else {
                    x7i.b(obj);
                    this.b = true;
                    if (((a93) this.c).b(this) == dy2Var) {
                        return dy2Var;
                    }
                }
                return fgf.a;
            default:
                boolean z2 = this.b;
                if (z2) {
                    if (z2) {
                        x7i.b(obj);
                        return obj;
                    }
                    une.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x7i.b(obj);
                bf4 bf4Var = (bf4) this.c;
                this.b = true;
                bf4Var.getClass();
                Object a = bf4.a(bf4Var, this);
                if (a == dy2Var) {
                    return dy2Var;
                }
                return a;
        }
    }

    public j83(int i, hx2 hx2Var) {
        super(i, hx2Var);
    }
}
