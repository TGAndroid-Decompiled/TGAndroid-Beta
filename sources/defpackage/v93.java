package defpackage;
public final class v93 extends lqb implements lx4 {
    public final byte a;
    public boolean b;
    public final Object c;

    public v93(Object obj, wy2 wy2Var, byte b) {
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
                return new v93((pa3) obj2, wy2Var, (byte) 0);
            default:
                return new v93((e26) obj2, wy2Var, (byte) 1);
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        a8f a8fVar = a8f.a;
        switch (b) {
            case 0:
                return ((v93) create((gr4) obj, (wy2) obj2)).invokeSuspend(a8fVar);
            default:
                return ((v93) create((rz2) obj, (wy2) obj2)).invokeSuspend(a8fVar);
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
                        wzh.b(obj);
                    } else {
                        rfe.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                } else {
                    wzh.b(obj);
                    this.b = true;
                    if (((pa3) obj2).e(this) == sz2Var) {
                        return sz2Var;
                    }
                }
                return a8f.a;
            default:
                boolean z2 = this.b;
                if (z2) {
                    if (z2) {
                        wzh.b(obj);
                    } else {
                        rfe.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                } else {
                    wzh.b(obj);
                    fr4 data = ((e26) obj2).c.a.getData();
                    this.b = true;
                    obj = lph.b(data, this);
                    if (obj == sz2Var) {
                        return sz2Var;
                    }
                }
                nr7 nr7Var = (nr7) obj;
                if (nr7Var != null) {
                    return nr7Var.a();
                }
                return e64.a;
        }
    }
}
