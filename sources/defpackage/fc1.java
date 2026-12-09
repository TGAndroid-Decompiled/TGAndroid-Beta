package defpackage;
public final class fc1 implements vv4 {
    public final byte a;
    public final Object b;

    public fc1(xp7 xp7Var, wp7 wp7Var) {
        this.a = (byte) 1;
        this.b = xp7Var;
    }

    @Override
    public final Object a(Object obj, Object obj2, Object obj3) {
        byte b = this.a;
        whc whcVar = whc.a;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                tz2 tz2Var = (tz2) obj3;
                ((a2) obj4).invoke((Throwable) obj);
                return whcVar;
            case 1:
                xp7 xp7Var = (xp7) obj4;
                Throwable th = (Throwable) obj;
                whc whcVar2 = (whc) obj2;
                tz2 tz2Var2 = (tz2) obj3;
                xp7.h.set(xp7Var, null);
                xp7Var.f(null);
                return whcVar;
            default:
                Throwable th2 = (Throwable) obj;
                whc whcVar3 = (whc) obj2;
                tz2 tz2Var3 = (tz2) obj3;
                ((ica) obj4).b();
                return whcVar;
        }
    }

    public fc1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
