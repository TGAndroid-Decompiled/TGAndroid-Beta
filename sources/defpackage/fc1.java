package defpackage;
public final class fc1 implements tv4 {
    public final byte a;
    public final Object b;

    public fc1(kp7 kp7Var, jp7 jp7Var) {
        this.a = (byte) 1;
        this.b = kp7Var;
    }

    @Override
    public final Object a(Object obj, Object obj2, Object obj3) {
        byte b = this.a;
        mhc mhcVar = mhc.a;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                qz2 qz2Var = (qz2) obj3;
                ((a2) obj4).invoke((Throwable) obj);
                return mhcVar;
            case 1:
                kp7 kp7Var = (kp7) obj4;
                Throwable th = (Throwable) obj;
                mhc mhcVar2 = (mhc) obj2;
                qz2 qz2Var2 = (qz2) obj3;
                kp7.h.set(kp7Var, null);
                kp7Var.f(null);
                return mhcVar;
            default:
                Throwable th2 = (Throwable) obj;
                mhc mhcVar3 = (mhc) obj2;
                qz2 qz2Var3 = (qz2) obj3;
                ((bca) obj4).b();
                return mhcVar;
        }
    }

    public fc1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
