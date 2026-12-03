package defpackage;

import java.util.ArrayList;
public final class lj1 implements ov4 {
    public final kz2 a;
    public final int b;
    public final w11 c;
    public final byte d;
    public final Object e;

    public lj1(Object obj, kz2 kz2Var, int i, w11 w11Var, byte b) {
        this.d = b;
        this.a = kz2Var;
        this.b = i;
        this.c = w11Var;
        this.e = obj;
    }

    @Override
    public final gp4 D(int i, w11 w11Var) {
        w11 w11Var2;
        kz2 kz2Var = this.a;
        kz2Var.getClass();
        w11 w11Var3 = w11.a;
        w11 w11Var4 = this.c;
        int i2 = this.b;
        if (w11Var != w11Var3) {
            w11Var2 = w11Var;
        } else {
            if (i2 != -3) {
                if (i != -3) {
                    if (i2 != -2) {
                        if (i != -2) {
                            i += i2;
                            if (i < 0) {
                                i = Integer.MAX_VALUE;
                            }
                        }
                    }
                }
                i = i2;
            }
            w11Var2 = w11Var4;
        }
        if (kz2Var.equals(kz2Var) && i == i2 && w11Var2 == w11Var4) {
            return this;
        }
        byte b = this.d;
        Object obj = this.e;
        switch (b) {
            case 0:
                return new lj1((aa3) obj, kz2Var, i, w11Var2, (byte) 0);
            default:
                return new lj1((gp4) obj, kz2Var, i, w11Var2, (byte) 1);
        }
    }

    public final Object a(hp4 hp4Var, xy2 xy2Var) {
        Object b = hle.b(new jj1(hp4Var, this, null, (byte) 0), xy2Var);
        if (b == tz2.a) {
            return b;
        }
        return gfc.a;
    }

    public final String b() {
        ArrayList arrayList = new ArrayList(4);
        y44 y44Var = y44.a;
        kz2 kz2Var = this.a;
        if (kz2Var != y44Var) {
            arrayList.add("context=" + kz2Var);
        }
        int i = this.b;
        if (i != -3) {
            arrayList.add("capacity=" + i);
        }
        w11 w11Var = w11.a;
        w11 w11Var2 = this.c;
        if (w11Var2 != w11Var) {
            arrayList.add("onBufferOverflow=" + w11Var2);
        }
        return getClass().getSimpleName() + '[' + kn2.f(arrayList, ", ", null, null, null, 62) + ']';
    }

    @Override
    public final Object k(hp4 hp4Var, xy2 xy2Var) {
        Object a;
        kz2 a2;
        switch (this.d) {
            case 1:
                int i = this.b;
                tz2 tz2Var = tz2.a;
                gfc gfcVar = gfc.a;
                if (i == -3) {
                    kz2 context = xy2Var.getContext();
                    Boolean bool = Boolean.FALSE;
                    oo2 oo2Var = new oo2((byte) 2);
                    kz2 kz2Var = this.a;
                    if (!((Boolean) kz2Var.fold(bool, oo2Var)).booleanValue()) {
                        a2 = context.plus(kz2Var);
                    } else {
                        a2 = oke.a(context, kz2Var, false);
                    }
                    if (qv5.a(a2, context)) {
                        a = ((gp4) this.e).k(hp4Var, xy2Var);
                        if (a != tz2Var) {
                            a = gfcVar;
                        }
                        if (a != tz2Var) {
                            return gfcVar;
                        }
                    } else {
                        hl2 hl2Var = hl2.b;
                        if (qv5.a(a2.get(hl2Var), context.get(hl2Var))) {
                            kz2 context2 = xy2Var.getContext();
                            if (!(hp4Var instanceof qda)) {
                                hp4Var = new sp4(hp4Var, context2);
                            }
                            a = l2e.a(a2, hp4Var, wod.b(a2), new kj1(this, null, (byte) 1), xy2Var);
                            if (a != tz2Var) {
                                return gfcVar;
                            }
                        }
                    }
                    return a;
                }
                a = a(hp4Var, xy2Var);
                if (a != tz2Var) {
                    return gfcVar;
                }
                return a;
            default:
                return a(hp4Var, xy2Var);
        }
    }

    public final String toString() {
        byte b = this.d;
        Object obj = this.e;
        switch (b) {
            case 0:
                return "block[" + ((aa3) obj) + "] -> " + b();
            default:
                return ((gp4) obj) + " -> " + b();
        }
    }
}
