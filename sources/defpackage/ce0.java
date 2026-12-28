package defpackage;
public final class ce0 implements ov2 {
    public final byte a;
    public final Object b;
    public final Object c;

    public ce0(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void accept(Object obj) {
        byte b = this.a;
        String str = null;
        boolean z = true;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                de0 de0Var = (de0) obj3;
                zd0 zd0Var = (zd0) obj2;
                ee0[] ee0VarArr = zd0Var.i;
                yd0 yd0Var = zd0Var.j;
                if (!de0Var.I) {
                    if (obj instanceof rzc) {
                        de0Var.a(zd0.c((qzc) yd0Var.c, (rzc) obj, ee0VarArr));
                        return;
                    } else if (obj instanceof vub) {
                        de0Var.a(zd0.a((tub) yd0Var.c, (vub) obj, ee0VarArr));
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 1:
                d8f d8fVar = (d8f) obj2;
                fk0 fk0Var = (fk0) obj;
                if (((fk0) obj3).a == 0) {
                    nm.h3(new gp0(d8fVar, (byte) 0));
                    return;
                }
                return;
            case 2:
                rp0 rp0Var = (rp0) obj2;
                fk0 fk0Var2 = (fk0) obj;
                if (((fk0) obj3).a == 0) {
                    nm.h3(new qz(rp0Var, (byte) 19));
                    return;
                }
                return;
            case 3:
                ((bjb) obj3).p0((nf8) obj2, (Integer) obj);
                return;
            case 4:
                a15 a15Var = (a15) obj2;
                fk0 fk0Var3 = (fk0) obj;
                int i = ((fk0) obj3).a;
                if (i != 0) {
                    z = false;
                }
                if (!z) {
                    str = ck0.i(i);
                }
                nm.h3(new dy6(a15Var, z, str, (byte) 28));
                return;
            default:
                jg2 jg2Var = (jg2) obj2;
                fk0 fk0Var4 = (fk0) obj;
                int i2 = ((fk0) obj3).a;
                if (i2 != 0) {
                    z = false;
                }
                if (!z) {
                    str = ck0.i(i2);
                }
                nm.h3(new dy6(jg2Var, z, str, (byte) 29));
                return;
        }
    }
}
