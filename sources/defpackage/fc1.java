package defpackage;
public final class fc1 implements qw4 {
    public final byte a;
    public final Object b;

    public fc1(or7 or7Var, nr7 nr7Var) {
        this.a = (byte) 1;
        this.b = or7Var;
    }

    @Override
    public final Object a(Object obj, Object obj2, Object obj3) {
        byte b = this.a;
        emc emcVar = emc.a;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                a03 a03Var = (a03) obj3;
                ((a2) obj4).invoke((Throwable) obj);
                return emcVar;
            case 1:
                or7 or7Var = (or7) obj4;
                Throwable th = (Throwable) obj;
                emc emcVar2 = (emc) obj2;
                a03 a03Var2 = (a03) obj3;
                or7.h.set(or7Var, null);
                or7Var.f(null);
                return emcVar;
            default:
                Throwable th2 = (Throwable) obj;
                emc emcVar3 = (emc) obj2;
                a03 a03Var3 = (a03) obj3;
                ((hfa) obj4).b();
                return emcVar;
        }
    }

    public fc1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
