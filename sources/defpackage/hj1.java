package defpackage;

import java.util.ArrayList;
public final class hj1 implements iv4 {
    public final ux2 a;
    public final int b;
    public final f21 c;
    public final byte d;
    public final Object e;

    public hj1(Object obj, ux2 ux2Var, int i, f21 f21Var, byte b) {
        this.d = b;
        this.a = ux2Var;
        this.b = i;
        this.c = f21Var;
        this.e = obj;
    }

    @Override
    public final to4 A(int i, f21 f21Var) {
        f21 f21Var2;
        ux2 ux2Var = this.a;
        ux2Var.getClass();
        f21 f21Var3 = f21.a;
        f21 f21Var4 = this.c;
        int i2 = this.b;
        if (f21Var != f21Var3) {
            f21Var2 = f21Var;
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
            f21Var2 = f21Var4;
        }
        if (ux2Var.equals(ux2Var) && i == i2 && f21Var2 == f21Var4) {
            return this;
        }
        byte b = this.d;
        Object obj = this.e;
        switch (b) {
            case 0:
                return new hj1((m83) obj, ux2Var, i, f21Var2, (byte) 0);
            default:
                return new hj1((to4) obj, ux2Var, i, f21Var2, (byte) 1);
        }
    }

    public final Object a(uo4 uo4Var, hx2 hx2Var) {
        Object b = arh.b(new fj1(uo4Var, this, null, (byte) 0), hx2Var);
        if (b == dy2.a) {
            return b;
        }
        return fgf.a;
    }

    public final String b() {
        ArrayList arrayList = new ArrayList(4);
        c44 c44Var = c44.a;
        ux2 ux2Var = this.a;
        if (ux2Var != c44Var) {
            arrayList.add("context=" + ux2Var);
        }
        int i = this.b;
        if (i != -3) {
            arrayList.add("capacity=" + i);
        }
        f21 f21Var = f21.a;
        f21 f21Var2 = this.c;
        if (f21Var2 != f21Var) {
            arrayList.add("onBufferOverflow=" + f21Var2);
        }
        return getClass().getSimpleName() + '[' + zl2.f(arrayList, ", ", null, null, null, 62) + ']';
    }

    @Override
    public final Object o(uo4 uo4Var, hx2 hx2Var) {
        Object a;
        ux2 a2;
        switch (this.d) {
            case 1:
                int i = this.b;
                dy2 dy2Var = dy2.a;
                fgf fgfVar = fgf.a;
                if (i == -3) {
                    ux2 context = hx2Var.getContext();
                    Boolean bool = Boolean.FALSE;
                    gn2 gn2Var = new gn2((byte) 2);
                    ux2 ux2Var = this.a;
                    if (!((Boolean) ux2Var.fold(bool, gn2Var)).booleanValue()) {
                        a2 = context.plus(ux2Var);
                    } else {
                        a2 = sqh.a(context, ux2Var, false);
                    }
                    if (lv5.a(a2, context)) {
                        a = ((to4) this.e).o(uo4Var, hx2Var);
                        if (a != dy2Var) {
                            a = fgfVar;
                        }
                        if (a != dy2Var) {
                            return fgfVar;
                        }
                    } else {
                        bj5 bj5Var = bj5.b;
                        if (lv5.a(a2.get(bj5Var), context.get(bj5Var))) {
                            ux2 context2 = hx2Var.getContext();
                            if (!(uo4Var instanceof tba)) {
                                uo4Var = new fp4(uo4Var, context2);
                            }
                            a = w7h.a(a2, uo4Var, hrg.b(a2), new gj1(this, null, (byte) 1), hx2Var);
                            if (a != dy2Var) {
                                return fgfVar;
                            }
                        }
                    }
                    return a;
                }
                a = a(uo4Var, hx2Var);
                if (a != dy2Var) {
                    return fgfVar;
                }
                return a;
            default:
                return a(uo4Var, hx2Var);
        }
    }

    public final String toString() {
        byte b = this.d;
        Object obj = this.e;
        switch (b) {
            case 0:
                return "block[" + ((m83) obj) + "] -> " + b();
            default:
                return ((to4) obj) + " -> " + b();
        }
    }
}
