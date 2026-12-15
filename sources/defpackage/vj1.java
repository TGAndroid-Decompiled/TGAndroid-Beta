package defpackage;

import java.util.ArrayList;
public final class vj1 implements rw4 {
    public final d03 a;
    public final int b;
    public final g21 c;
    public final byte d;
    public final Object e;

    public vj1(Object obj, d03 d03Var, int i, g21 g21Var, byte b) {
        this.d = b;
        this.a = d03Var;
        this.b = i;
        this.c = g21Var;
        this.e = obj;
    }

    public final Object a(iq4 iq4Var, qz2 qz2Var) {
        Object b = lpe.b(new tj1(iq4Var, this, null, (byte) 0), qz2Var);
        if (b == m03.a) {
            return b;
        }
        return fjc.a;
    }

    public final String b() {
        ArrayList arrayList = new ArrayList(4);
        s54 s54Var = s54.a;
        d03 d03Var = this.a;
        if (d03Var != s54Var) {
            arrayList.add("context=" + d03Var);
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
        return getClass().getSimpleName() + '[' + eo2.f(arrayList, ", ", null, null, null, 62) + ']';
    }

    @Override
    public final Object g(iq4 iq4Var, qz2 qz2Var) {
        Object a;
        d03 a2;
        switch (this.d) {
            case 1:
                int i = this.b;
                m03 m03Var = m03.a;
                fjc fjcVar = fjc.a;
                if (i == -3) {
                    d03 context = qz2Var.getContext();
                    Boolean bool = Boolean.FALSE;
                    jp2 jp2Var = new jp2((byte) 2);
                    d03 d03Var = this.a;
                    if (!((Boolean) d03Var.fold(bool, jp2Var)).booleanValue()) {
                        a2 = context.plus(d03Var);
                    } else {
                        a2 = toe.a(context, d03Var, false);
                    }
                    if (by5.a(a2, context)) {
                        a = ((hq4) this.e).g(iq4Var, qz2Var);
                        if (a != m03Var) {
                            a = fjcVar;
                        }
                        if (a != m03Var) {
                            return fjcVar;
                        }
                    } else {
                        bm2 bm2Var = bm2.b;
                        if (by5.a(a2.get(bm2Var), context.get(bm2Var))) {
                            d03 context2 = qz2Var.getContext();
                            if (!(iq4Var instanceof aha)) {
                                iq4Var = new uq4(iq4Var, context2);
                            }
                            a = k6e.a(a2, iq4Var, usd.b(a2), new uj1(this, null, (byte) 1), qz2Var);
                            if (a != m03Var) {
                                return fjcVar;
                            }
                        }
                    }
                    return a;
                }
                a = a(iq4Var, qz2Var);
                if (a != m03Var) {
                    return fjcVar;
                }
                return a;
            default:
                return a(iq4Var, qz2Var);
        }
    }

    @Override
    public final hq4 m(int i, g21 g21Var) {
        g21 g21Var2;
        d03 d03Var = this.a;
        d03Var.getClass();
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
        if (d03Var.equals(d03Var) && i == i2 && g21Var2 == g21Var4) {
            return this;
        }
        byte b = this.d;
        Object obj = this.e;
        switch (b) {
            case 0:
                return new vj1((va3) obj, d03Var, i, g21Var2, (byte) 0);
            default:
                return new vj1((hq4) obj, d03Var, i, g21Var2, (byte) 1);
        }
    }

    public final String toString() {
        byte b = this.d;
        Object obj = this.e;
        switch (b) {
            case 0:
                return "block[" + ((va3) obj) + "] -> " + b();
            default:
                return ((hq4) obj) + " -> " + b();
        }
    }
}
