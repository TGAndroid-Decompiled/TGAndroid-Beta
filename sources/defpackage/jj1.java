package defpackage;

import java.util.ArrayList;
public final class jj1 implements xt4 {
    public final sy2 a;
    public final int b;
    public final x11 c;
    public final byte d;
    public final Object e;

    public jj1(Object obj, sy2 sy2Var, int i, x11 x11Var, byte b) {
        this.d = b;
        this.a = sy2Var;
        this.b = i;
        this.c = x11Var;
        this.e = obj;
    }

    @Override
    public final pn4 D(int i, x11 x11Var) {
        x11 x11Var2;
        sy2 sy2Var = this.a;
        sy2Var.getClass();
        x11 x11Var3 = x11.a;
        x11 x11Var4 = this.c;
        int i2 = this.b;
        if (x11Var != x11Var3) {
            x11Var2 = x11Var;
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
            x11Var2 = x11Var4;
        }
        if (sy2Var.equals(sy2Var) && i == i2 && x11Var2 == x11Var4) {
            return this;
        }
        byte b = this.d;
        Object obj = this.e;
        switch (b) {
            case 0:
                return new jj1((i93) obj, sy2Var, i, x11Var2, (byte) 0);
            default:
                return new jj1((pn4) obj, sy2Var, i, x11Var2, (byte) 1);
        }
    }

    public final Object a(qn4 qn4Var, fy2 fy2Var) {
        Object b = nhe.b(new hj1(qn4Var, this, null, (byte) 0), fy2Var);
        if (b == bz2.a) {
            return b;
        }
        return icc.a;
    }

    public final String b() {
        ArrayList arrayList = new ArrayList(4);
        z34 z34Var = z34.a;
        sy2 sy2Var = this.a;
        if (sy2Var != z34Var) {
            arrayList.add("context=" + sy2Var);
        }
        int i = this.b;
        if (i != -3) {
            arrayList.add("capacity=" + i);
        }
        x11 x11Var = x11.a;
        x11 x11Var2 = this.c;
        if (x11Var2 != x11Var) {
            arrayList.add("onBufferOverflow=" + x11Var2);
        }
        return getClass().getSimpleName() + '[' + zm2.f(arrayList, ", ", null, null, null, 62) + ']';
    }

    @Override
    public final Object j(qn4 qn4Var, fy2 fy2Var) {
        Object a;
        sy2 a2;
        switch (this.d) {
            case 1:
                int i = this.b;
                bz2 bz2Var = bz2.a;
                icc iccVar = icc.a;
                if (i == -3) {
                    sy2 context = fy2Var.getContext();
                    Boolean bool = Boolean.FALSE;
                    eo2 eo2Var = new eo2((byte) 2);
                    sy2 sy2Var = this.a;
                    if (!((Boolean) sy2Var.fold(bool, eo2Var)).booleanValue()) {
                        a2 = context.plus(sy2Var);
                    } else {
                        a2 = wge.a(context, sy2Var, false);
                    }
                    if (pt5.a(a2, context)) {
                        a = ((pn4) this.e).j(qn4Var, fy2Var);
                        if (a != bz2Var) {
                            a = iccVar;
                        }
                        if (a != bz2Var) {
                            return iccVar;
                        }
                    } else {
                        yk2 yk2Var = yk2.b;
                        if (pt5.a(a2.get(yk2Var), context.get(yk2Var))) {
                            sy2 context2 = fy2Var.getContext();
                            if (!(qn4Var instanceof waa)) {
                                qn4Var = new bo4(qn4Var, context2);
                            }
                            a = wyd.a(a2, qn4Var, lld.b(a2), new ij1(this, null, (byte) 1), fy2Var);
                            if (a != bz2Var) {
                                return iccVar;
                            }
                        }
                    }
                    return a;
                }
                a = a(qn4Var, fy2Var);
                if (a != bz2Var) {
                    return iccVar;
                }
                return a;
            default:
                return a(qn4Var, fy2Var);
        }
    }

    public final String toString() {
        byte b = this.d;
        Object obj = this.e;
        switch (b) {
            case 0:
                return "block[" + ((i93) obj) + "] -> " + b();
            default:
                return ((pn4) obj) + " -> " + b();
        }
    }
}
