package defpackage;
public final class ub1 implements cv4 {
    public final byte a;
    public final Object b;

    public ub1(zn7 zn7Var, yn7 yn7Var) {
        this.a = (byte) 1;
        this.b = zn7Var;
    }

    @Override
    public final Object a(Object obj, Object obj2, Object obj3) {
        byte b = this.a;
        gfc gfcVar = gfc.a;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                jz2 jz2Var = (jz2) obj3;
                ((a2) obj4).invoke((Throwable) obj);
                return gfcVar;
            case 1:
                zn7 zn7Var = (zn7) obj4;
                Throwable th = (Throwable) obj;
                gfc gfcVar2 = (gfc) obj2;
                jz2 jz2Var2 = (jz2) obj3;
                zn7.h.set(zn7Var, null);
                zn7Var.f(null);
                return gfcVar;
            default:
                Throwable th2 = (Throwable) obj;
                gfc gfcVar3 = (gfc) obj2;
                jz2 jz2Var3 = (jz2) obj3;
                ((v9a) obj4).b();
                return gfcVar;
        }
    }

    public ub1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
