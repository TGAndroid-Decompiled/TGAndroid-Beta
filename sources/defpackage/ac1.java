package defpackage;
public final class ac1 implements qv4 {
    public final byte a;
    public final Object b;

    public ac1(qo7 qo7Var, po7 po7Var) {
        this.a = (byte) 1;
        this.b = qo7Var;
    }

    @Override
    public final Object a(Object obj, Object obj2, Object obj3) {
        byte b = this.a;
        chc chcVar = chc.a;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                oz2 oz2Var = (oz2) obj3;
                ((a2) obj4).invoke((Throwable) obj);
                return chcVar;
            case 1:
                qo7 qo7Var = (qo7) obj4;
                Throwable th = (Throwable) obj;
                chc chcVar2 = (chc) obj2;
                oz2 oz2Var2 = (oz2) obj3;
                qo7.h.set(qo7Var, null);
                qo7Var.f(null);
                return chcVar;
            default:
                Throwable th2 = (Throwable) obj;
                chc chcVar3 = (chc) obj2;
                oz2 oz2Var3 = (oz2) obj3;
                ((oba) obj4).b();
                return chcVar;
        }
    }

    public ac1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
