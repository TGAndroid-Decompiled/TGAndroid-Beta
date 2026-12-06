package defpackage;

import java.util.ArrayList;
public final class qj1 implements bw4 {
    public final oz2 a;
    public final int b;
    public final b21 c;
    public final byte d;
    public final Object e;

    public qj1(Object obj, oz2 oz2Var, int i, b21 b21Var, byte b) {
        this.d = b;
        this.a = oz2Var;
        this.b = i;
        this.c = b21Var;
        this.e = obj;
    }

    @Override
    public final qp4 D(int i, b21 b21Var) {
        b21 b21Var2;
        oz2 oz2Var = this.a;
        oz2Var.getClass();
        b21 b21Var3 = b21.a;
        b21 b21Var4 = this.c;
        int i2 = this.b;
        if (b21Var != b21Var3) {
            b21Var2 = b21Var;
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
            b21Var2 = b21Var4;
        }
        if (oz2Var.equals(oz2Var) && i == i2 && b21Var2 == b21Var4) {
            return this;
        }
        byte b = this.d;
        Object obj = this.e;
        switch (b) {
            case 0:
                return new qj1((ea3) obj, oz2Var, i, b21Var2, (byte) 0);
            default:
                return new qj1((qp4) obj, oz2Var, i, b21Var2, (byte) 1);
        }
    }

    public final Object a(rp4 rp4Var, bz2 bz2Var) {
        Object b = cne.b(new oj1(rp4Var, this, null, (byte) 0), bz2Var);
        if (b == xz2.a) {
            return b;
        }
        return chc.a;
    }

    public final String b() {
        ArrayList arrayList = new ArrayList(4);
        c54 c54Var = c54.a;
        oz2 oz2Var = this.a;
        if (oz2Var != c54Var) {
            arrayList.add("context=" + oz2Var);
        }
        int i = this.b;
        if (i != -3) {
            arrayList.add("capacity=" + i);
        }
        b21 b21Var = b21.a;
        b21 b21Var2 = this.c;
        if (b21Var2 != b21Var) {
            arrayList.add("onBufferOverflow=" + b21Var2);
        }
        return getClass().getSimpleName() + '[' + nn2.f(arrayList, ", ", null, null, null, 62) + ']';
    }

    @Override
    public final Object j(rp4 rp4Var, bz2 bz2Var) {
        Object a;
        oz2 a2;
        switch (this.d) {
            case 1:
                int i = this.b;
                xz2 xz2Var = xz2.a;
                chc chcVar = chc.a;
                if (i == -3) {
                    oz2 context = bz2Var.getContext();
                    Boolean bool = Boolean.FALSE;
                    so2 so2Var = new so2((byte) 2);
                    oz2 oz2Var = this.a;
                    if (!((Boolean) oz2Var.fold(bool, so2Var)).booleanValue()) {
                        a2 = context.plus(oz2Var);
                    } else {
                        a2 = jme.a(context, oz2Var, false);
                    }
                    if (dw5.a(a2, context)) {
                        a = ((qp4) this.e).j(rp4Var, bz2Var);
                        if (a != xz2Var) {
                            a = chcVar;
                        }
                        if (a != xz2Var) {
                            return chcVar;
                        }
                    } else {
                        ll2 ll2Var = ll2.b;
                        if (dw5.a(a2.get(ll2Var), context.get(ll2Var))) {
                            oz2 context2 = bz2Var.getContext();
                            if (!(rp4Var instanceof ifa)) {
                                rp4Var = new dq4(rp4Var, context2);
                            }
                            a = g4e.a(a2, rp4Var, qqd.b(a2), new pj1(this, null, (byte) 1), bz2Var);
                            if (a != xz2Var) {
                                return chcVar;
                            }
                        }
                    }
                    return a;
                }
                a = a(rp4Var, bz2Var);
                if (a != xz2Var) {
                    return chcVar;
                }
                return a;
            default:
                return a(rp4Var, bz2Var);
        }
    }

    public final String toString() {
        byte b = this.d;
        Object obj = this.e;
        switch (b) {
            case 0:
                return "block[" + ((ea3) obj) + "] -> " + b();
            default:
                return ((qp4) obj) + " -> " + b();
        }
    }
}
