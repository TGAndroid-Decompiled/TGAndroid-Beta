package defpackage;

import java.util.ArrayList;
public final class sj1 implements bx4 {
    public final a03 a;
    public final int b;
    public final d21 c;
    public final byte d;
    public final Object e;

    public sj1(Object obj, a03 a03Var, int i, d21 d21Var, byte b) {
        this.d = b;
        this.a = a03Var;
        this.b = i;
        this.c = d21Var;
        this.e = obj;
    }

    public final Object a(kq4 kq4Var, nz2 nz2Var) {
        Object b = use.b(new qj1(kq4Var, this, null, (byte) 0), nz2Var);
        if (b == j03.a) {
            return b;
        }
        return emc.a;
    }

    public final String b() {
        ArrayList arrayList = new ArrayList(4);
        t54 t54Var = t54.a;
        a03 a03Var = this.a;
        if (a03Var != t54Var) {
            arrayList.add("context=" + a03Var);
        }
        int i = this.b;
        if (i != -3) {
            arrayList.add("capacity=" + i);
        }
        d21 d21Var = d21.a;
        d21 d21Var2 = this.c;
        if (d21Var2 != d21Var) {
            arrayList.add("onBufferOverflow=" + d21Var2);
        }
        return getClass().getSimpleName() + '[' + co2.f(arrayList, ", ", null, null, null, 62) + ']';
    }

    @Override
    public final Object e(kq4 kq4Var, nz2 nz2Var) {
        Object a;
        a03 a2;
        switch (this.d) {
            case 1:
                int i = this.b;
                j03 j03Var = j03.a;
                emc emcVar = emc.a;
                if (i == -3) {
                    a03 context = nz2Var.getContext();
                    Boolean bool = Boolean.FALSE;
                    hp2 hp2Var = new hp2((byte) 2);
                    a03 a03Var = this.a;
                    if (!((Boolean) a03Var.fold(bool, hp2Var)).booleanValue()) {
                        a2 = context.plus(a03Var);
                    } else {
                        a2 = ese.a(context, a03Var, false);
                    }
                    if (ry5.a(a2, context)) {
                        a = ((jq4) this.e).e(kq4Var, nz2Var);
                        if (a != j03Var) {
                            a = emcVar;
                        }
                        if (a != j03Var) {
                            return emcVar;
                        }
                    } else {
                        bm2 bm2Var = bm2.b;
                        if (ry5.a(a2.get(bm2Var), context.get(bm2Var))) {
                            a03 context2 = nz2Var.getContext();
                            if (!(kq4Var instanceof cja)) {
                                kq4Var = new vq4(kq4Var, context2);
                            }
                            a = z9e.a(a2, kq4Var, qwd.b(a2), new rj1(this, null, (byte) 1), nz2Var);
                            if (a != j03Var) {
                                return emcVar;
                            }
                        }
                    }
                    return a;
                }
                a = a(kq4Var, nz2Var);
                if (a != j03Var) {
                    return emcVar;
                }
                return a;
            default:
                return a(kq4Var, nz2Var);
        }
    }

    @Override
    public final jq4 q(int i, d21 d21Var) {
        d21 d21Var2;
        a03 a03Var = this.a;
        a03Var.getClass();
        d21 d21Var3 = d21.a;
        d21 d21Var4 = this.c;
        int i2 = this.b;
        if (d21Var != d21Var3) {
            d21Var2 = d21Var;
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
            d21Var2 = d21Var4;
        }
        if (a03Var.equals(a03Var) && i == i2 && d21Var2 == d21Var4) {
            return this;
        }
        byte b = this.d;
        Object obj = this.e;
        switch (b) {
            case 0:
                return new sj1((qa3) obj, a03Var, i, d21Var2, (byte) 0);
            default:
                return new sj1((jq4) obj, a03Var, i, d21Var2, (byte) 1);
        }
    }

    public final String toString() {
        byte b = this.d;
        Object obj = this.e;
        switch (b) {
            case 0:
                return "block[" + ((qa3) obj) + "] -> " + b();
            default:
                return ((jq4) obj) + " -> " + b();
        }
    }
}
