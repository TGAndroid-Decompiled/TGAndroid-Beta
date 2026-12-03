package defpackage;
public final class vb1 implements dv4 {
    public final byte a;
    public final Object b;

    public vb1(zn7 zn7Var, yn7 yn7Var) {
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
                kz2 kz2Var = (kz2) obj3;
                ((a2) obj4).invoke((Throwable) obj);
                return gfcVar;
            case 1:
                zn7 zn7Var = (zn7) obj4;
                Throwable th = (Throwable) obj;
                gfc gfcVar2 = (gfc) obj2;
                kz2 kz2Var2 = (kz2) obj3;
                zn7.h.set(zn7Var, null);
                zn7Var.f(null);
                return gfcVar;
            default:
                Throwable th2 = (Throwable) obj;
                gfc gfcVar3 = (gfc) obj2;
                kz2 kz2Var3 = (kz2) obj3;
                ((v9a) obj4).b();
                return gfcVar;
        }
    }

    public vb1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
