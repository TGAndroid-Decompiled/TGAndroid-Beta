package defpackage;
public final class cd3 extends i0c implements s15 {
    public final byte a = 1;
    public boolean b;
    public Object c;

    public cd3(td3 td3Var, x13 x13Var) {
        super(3, x13Var);
        this.c = td3Var;
    }

    @Override
    public final Object a(Object obj, Object obj2, Object obj3) {
        byte b = this.a;
        nuc nucVar = nuc.a;
        switch (b) {
            case 0:
                jv4 jv4Var = (jv4) obj;
                Throwable th = (Throwable) obj2;
                return new cd3((td3) this.c, (x13) obj3).invokeSuspend(nucVar);
            default:
                ((Boolean) obj2).getClass();
                cd3 cd3Var = new cd3(3, (x13) obj3);
                cd3Var.c = (el4) obj;
                return cd3Var.invokeSuspend(nucVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        t23 t23Var = t23.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (z) {
                    if (z) {
                        jmf.b(obj);
                    } else {
                        w5c.h("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                } else {
                    jmf.b(obj);
                    this.b = true;
                    if (((td3) this.c).b(this) == t23Var) {
                        return t23Var;
                    }
                }
                return nuc.a;
            default:
                boolean z2 = this.b;
                if (z2) {
                    if (z2) {
                        jmf.b(obj);
                        return obj;
                    }
                    w5c.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                jmf.b(obj);
                el4 el4Var = (el4) this.c;
                this.b = true;
                el4Var.getClass();
                Object a = el4.a(el4Var, this);
                if (a == t23Var) {
                    return t23Var;
                }
                return a;
        }
    }

    public cd3(int i, x13 x13Var) {
        super(i, x13Var);
    }
}
