package defpackage;

import java.util.ArrayList;
public final class li1 implements st4 {
    public final vx2 a;
    public final int b;
    public final y01 c;
    public final byte d;
    public final Object e;

    public li1(Object obj, vx2 vx2Var, int i, y01 y01Var, byte b) {
        this.d = b;
        this.a = vx2Var;
        this.b = i;
        this.c = y01Var;
        this.e = obj;
    }

    @Override
    public final jn4 D(int i, y01 y01Var) {
        y01 y01Var2;
        vx2 vx2Var = this.a;
        vx2Var.getClass();
        y01 y01Var3 = y01.a;
        y01 y01Var4 = this.c;
        int i2 = this.b;
        if (y01Var != y01Var3) {
            y01Var2 = y01Var;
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
            y01Var2 = y01Var4;
        }
        if (vx2Var.equals(vx2Var) && i == i2 && y01Var2 == y01Var4) {
            return this;
        }
        byte b = this.d;
        Object obj = this.e;
        switch (b) {
            case 0:
                return new li1((j83) obj, vx2Var, i, y01Var2, (byte) 0);
            default:
                return new li1((jn4) obj, vx2Var, i, y01Var2, (byte) 1);
        }
    }

    public final Object a(kn4 kn4Var, ix2 ix2Var) {
        Object b = uge.b(new ji1(kn4Var, this, null, (byte) 0), ix2Var);
        if (b == ey2.a) {
            return b;
        }
        return xbc.a;
    }

    public final String b() {
        ArrayList arrayList = new ArrayList(4);
        d34 d34Var = d34.a;
        vx2 vx2Var = this.a;
        if (vx2Var != d34Var) {
            arrayList.add("context=" + vx2Var);
        }
        int i = this.b;
        if (i != -3) {
            arrayList.add("capacity=" + i);
        }
        y01 y01Var = y01.a;
        y01 y01Var2 = this.c;
        if (y01Var2 != y01Var) {
            arrayList.add("onBufferOverflow=" + y01Var2);
        }
        return getClass().getSimpleName() + '[' + bm2.f(arrayList, ", ", null, null, null, 62) + ']';
    }

    @Override
    public final Object k(kn4 kn4Var, ix2 ix2Var) {
        Object a;
        vx2 a2;
        switch (this.d) {
            case 1:
                int i = this.b;
                ey2 ey2Var = ey2.a;
                xbc xbcVar = xbc.a;
                if (i == -3) {
                    vx2 context = ix2Var.getContext();
                    Boolean bool = Boolean.FALSE;
                    gn2 gn2Var = new gn2((byte) 2);
                    vx2 vx2Var = this.a;
                    if (!((Boolean) vx2Var.fold(bool, gn2Var)).booleanValue()) {
                        a2 = context.plus(vx2Var);
                    } else {
                        a2 = d7e.a(context, vx2Var, false);
                    }
                    if (us5.a(a2, context)) {
                        a = ((jn4) this.e).k(kn4Var, ix2Var);
                        if (a != ey2Var) {
                            a = xbcVar;
                        }
                        if (a != ey2Var) {
                            return xbcVar;
                        }
                    } else {
                        zj2 zj2Var = zj2.b;
                        if (us5.a(a2.get(zj2Var), context.get(zj2Var))) {
                            vx2 context2 = ix2Var.getContext();
                            if (!(kn4Var instanceof qaa)) {
                                kn4Var = new xn4(kn4Var, context2);
                            }
                            a = gyd.a(a2, kn4Var, ukd.b(a2), new ki1(this, null, (byte) 1), ix2Var);
                            if (a != ey2Var) {
                                return xbcVar;
                            }
                        }
                    }
                    return a;
                }
                a = a(kn4Var, ix2Var);
                if (a != ey2Var) {
                    return xbcVar;
                }
                return a;
            default:
                return a(kn4Var, ix2Var);
        }
    }

    public final String toString() {
        byte b = this.d;
        Object obj = this.e;
        switch (b) {
            case 0:
                return "block[" + ((j83) obj) + "] -> " + b();
            default:
                return ((jn4) obj) + " -> " + b();
        }
    }
}
