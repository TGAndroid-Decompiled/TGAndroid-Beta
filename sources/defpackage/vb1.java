package defpackage;
public final class vb1 implements lv4 {
    public final byte a;
    public final Object b;

    public vb1(ko7 ko7Var, jo7 jo7Var) {
        this.a = (byte) 1;
        this.b = ko7Var;
    }

    @Override
    public final Object a(Object obj, Object obj2, Object obj3) {
        byte b = this.a;
        vgc vgcVar = vgc.a;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                jz2 jz2Var = (jz2) obj3;
                ((a2) obj4).invoke((Throwable) obj);
                return vgcVar;
            case 1:
                ko7 ko7Var = (ko7) obj4;
                Throwable th = (Throwable) obj;
                vgc vgcVar2 = (vgc) obj2;
                jz2 jz2Var2 = (jz2) obj3;
                ko7.h.set(ko7Var, null);
                ko7Var.f(null);
                return vgcVar;
            default:
                Throwable th2 = (Throwable) obj;
                vgc vgcVar3 = (vgc) obj2;
                jz2 jz2Var3 = (jz2) obj3;
                ((dba) obj4).b();
                return vgcVar;
        }
    }

    public vb1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
