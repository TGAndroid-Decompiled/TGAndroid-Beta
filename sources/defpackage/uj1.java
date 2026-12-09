package defpackage;

import java.util.ArrayList;
public final class uj1 implements gw4 {
    public final tz2 a;
    public final int b;
    public final g21 c;
    public final byte d;
    public final Object e;

    public uj1(Object obj, tz2 tz2Var, int i, g21 g21Var, byte b) {
        this.d = b;
        this.a = tz2Var;
        this.b = i;
        this.c = g21Var;
        this.e = obj;
    }

    @Override
    public final wp4 C(int i, g21 g21Var) {
        g21 g21Var2;
        tz2 tz2Var = this.a;
        tz2Var.getClass();
        g21 g21Var3 = g21.a;
        g21 g21Var4 = this.c;
        int i2 = this.b;
        if (g21Var != g21Var3) {
            g21Var2 = g21Var;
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
            g21Var2 = g21Var4;
        }
        if (tz2Var.equals(tz2Var) && i == i2 && g21Var2 == g21Var4) {
            return this;
        }
        byte b = this.d;
        Object obj = this.e;
        switch (b) {
            case 0:
                return new uj1((ja3) obj, tz2Var, i, g21Var2, (byte) 0);
            default:
                return new uj1((wp4) obj, tz2Var, i, g21Var2, (byte) 1);
        }
    }

    public final Object a(xp4 xp4Var, gz2 gz2Var) {
        Object b = vne.b(new sj1(xp4Var, this, null, (byte) 0), gz2Var);
        if (b == c03.a) {
            return b;
        }
        return whc.a;
    }

    public final String b() {
        ArrayList arrayList = new ArrayList(4);
        g54 g54Var = g54.a;
        tz2 tz2Var = this.a;
        if (tz2Var != g54Var) {
            arrayList.add("context=" + tz2Var);
        }
        int i = this.b;
        if (i != -3) {
            arrayList.add("capacity=" + i);
        }
        g21 g21Var = g21.a;
        g21 g21Var2 = this.c;
        if (g21Var2 != g21Var) {
            arrayList.add("onBufferOverflow=" + g21Var2);
        }
        return getClass().getSimpleName() + '[' + sn2.f(arrayList, ", ", null, null, null, 62) + ']';
    }

    @Override
    public final Object i(xp4 xp4Var, gz2 gz2Var) {
        Object a;
        tz2 a2;
        switch (this.d) {
            case 1:
                int i = this.b;
                c03 c03Var = c03.a;
                whc whcVar = whc.a;
                if (i == -3) {
                    tz2 context = gz2Var.getContext();
                    Boolean bool = Boolean.FALSE;
                    xo2 xo2Var = new xo2((byte) 2);
                    tz2 tz2Var = this.a;
                    if (!((Boolean) tz2Var.fold(bool, xo2Var)).booleanValue()) {
                        a2 = context.plus(tz2Var);
                    } else {
                        a2 = cne.a(context, tz2Var, false);
                    }
                    if (hx5.a(a2, context)) {
                        a = ((wp4) this.e).i(xp4Var, gz2Var);
                        if (a != c03Var) {
                            a = whcVar;
                        }
                        if (a != c03Var) {
                            return whcVar;
                        }
                    } else {
                        pl2 pl2Var = pl2.b;
                        if (hx5.a(a2.get(pl2Var), context.get(pl2Var))) {
                            tz2 context2 = gz2Var.getContext();
                            if (!(xp4Var instanceof dga)) {
                                xp4Var = new jq4(xp4Var, context2);
                            }
                            a = z4e.a(a2, xp4Var, jrd.b(a2), new tj1(this, null, (byte) 1), gz2Var);
                            if (a != c03Var) {
                                return whcVar;
                            }
                        }
                    }
                    return a;
                }
                a = a(xp4Var, gz2Var);
                if (a != c03Var) {
                    return whcVar;
                }
                return a;
            default:
                return a(xp4Var, gz2Var);
        }
    }

    public final String toString() {
        byte b = this.d;
        Object obj = this.e;
        switch (b) {
            case 0:
                return "block[" + ((ja3) obj) + "] -> " + b();
            default:
                return ((wp4) obj) + " -> " + b();
        }
    }
}
