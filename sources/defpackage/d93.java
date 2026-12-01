package defpackage;
public final class d93 extends alb implements ju4 {
    public final byte a = 1;
    public boolean b;
    public Object c;

    public d93(u93 u93Var, dy2 dy2Var) {
        super(3, dy2Var);
        this.c = u93Var;
    }

    @Override
    public final Object a(Object obj, Object obj2, Object obj3) {
        byte b = this.a;
        jec jecVar = jec.a;
        switch (b) {
            case 0:
                no4 no4Var = (no4) obj;
                Throwable th = (Throwable) obj2;
                return new d93((u93) this.c, (dy2) obj3).invokeSuspend(jecVar);
            default:
                ((Boolean) obj2).getClass();
                d93 d93Var = new d93(3, (dy2) obj3);
                d93Var.c = (je4) obj;
                return d93Var.invokeSuspend(jecVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        zy2 zy2Var = zy2.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (z) {
                    if (z) {
                        l3f.b(obj);
                    } else {
                        qmb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                } else {
                    l3f.b(obj);
                    this.b = true;
                    if (((u93) this.c).b(this) == zy2Var) {
                        return zy2Var;
                    }
                }
                return jec.a;
            default:
                boolean z2 = this.b;
                if (z2) {
                    if (z2) {
                        l3f.b(obj);
                        return obj;
                    }
                    qmb.g("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l3f.b(obj);
                je4 je4Var = (je4) this.c;
                this.b = true;
                je4Var.getClass();
                Object a = je4.a(je4Var, this);
                if (a == zy2Var) {
                    return zy2Var;
                }
                return a;
        }
    }

    public d93(int i, dy2 dy2Var) {
        super(i, dy2Var);
    }
}
