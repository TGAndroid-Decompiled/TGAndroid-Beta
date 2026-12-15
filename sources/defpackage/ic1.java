package defpackage;
public final class ic1 implements lw4 {
    public final byte a;
    public final Object b;

    public ic1(mq7 mq7Var, lq7 lq7Var) {
        this.a = (byte) 1;
        this.b = mq7Var;
    }

    @Override
    public final Object a(Object obj, Object obj2, Object obj3) {
        byte b = this.a;
        qjc qjcVar = qjc.a;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                d03 d03Var = (d03) obj3;
                ((a2) obj4).invoke((Throwable) obj);
                return qjcVar;
            case 1:
                mq7 mq7Var = (mq7) obj4;
                Throwable th = (Throwable) obj;
                qjc qjcVar2 = (qjc) obj2;
                d03 d03Var2 = (d03) obj3;
                mq7.h.set(mq7Var, null);
                mq7Var.f(null);
                return qjcVar;
            default:
                Throwable th2 = (Throwable) obj;
                qjc qjcVar3 = (qjc) obj2;
                d03 d03Var3 = (d03) obj3;
                ((lda) obj4).b();
                return qjcVar;
        }
    }

    public ic1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
