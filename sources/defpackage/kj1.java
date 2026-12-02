package defpackage;

import java.util.ArrayList;
public final class kj1 implements nv4 {
    public final jz2 a;
    public final int b;
    public final v11 c;
    public final byte d;
    public final Object e;

    public kj1(Object obj, jz2 jz2Var, int i, v11 v11Var, byte b) {
        this.d = b;
        this.a = jz2Var;
        this.b = i;
        this.c = v11Var;
        this.e = obj;
    }

    @Override
    public final fp4 D(int i, v11 v11Var) {
        v11 v11Var2;
        jz2 jz2Var = this.a;
        jz2Var.getClass();
        v11 v11Var3 = v11.a;
        v11 v11Var4 = this.c;
        int i2 = this.b;
        if (v11Var != v11Var3) {
            v11Var2 = v11Var;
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
            v11Var2 = v11Var4;
        }
        if (jz2Var.equals(jz2Var) && i == i2 && v11Var2 == v11Var4) {
            return this;
        }
        byte b = this.d;
        Object obj = this.e;
        switch (b) {
            case 0:
                return new kj1((z93) obj, jz2Var, i, v11Var2, (byte) 0);
            default:
                return new kj1((fp4) obj, jz2Var, i, v11Var2, (byte) 1);
        }
    }

    public final Object a(gp4 gp4Var, wy2 wy2Var) {
        Object b = ile.b(new ij1(gp4Var, this, null, (byte) 0), wy2Var);
        if (b == sz2.a) {
            return b;
        }
        return gfc.a;
    }

    public final String b() {
        ArrayList arrayList = new ArrayList(4);
        x44 x44Var = x44.a;
        jz2 jz2Var = this.a;
        if (jz2Var != x44Var) {
            arrayList.add("context=" + jz2Var);
        }
        int i = this.b;
        if (i != -3) {
            arrayList.add("capacity=" + i);
        }
        v11 v11Var = v11.a;
        v11 v11Var2 = this.c;
        if (v11Var2 != v11Var) {
            arrayList.add("onBufferOverflow=" + v11Var2);
        }
        return getClass().getSimpleName() + '[' + jn2.f(arrayList, ", ", null, null, null, 62) + ']';
    }

    @Override
    public final Object k(gp4 gp4Var, wy2 wy2Var) {
        Object a;
        jz2 a2;
        switch (this.d) {
            case 1:
                int i = this.b;
                sz2 sz2Var = sz2.a;
                gfc gfcVar = gfc.a;
                if (i == -3) {
                    jz2 context = wy2Var.getContext();
                    Boolean bool = Boolean.FALSE;
                    no2 no2Var = new no2((byte) 2);
                    jz2 jz2Var = this.a;
                    if (!((Boolean) jz2Var.fold(bool, no2Var)).booleanValue()) {
                        a2 = context.plus(jz2Var);
                    } else {
                        a2 = pke.a(context, jz2Var, false);
                    }
                    if (pv5.a(a2, context)) {
                        a = ((fp4) this.e).k(gp4Var, wy2Var);
                        if (a != sz2Var) {
                            a = gfcVar;
                        }
                        if (a != sz2Var) {
                            return gfcVar;
                        }
                    } else {
                        gl2 gl2Var = gl2.b;
                        if (pv5.a(a2.get(gl2Var), context.get(gl2Var))) {
                            jz2 context2 = wy2Var.getContext();
                            if (!(gp4Var instanceof qda)) {
                                gp4Var = new rp4(gp4Var, context2);
                            }
                            a = m2e.a(a2, gp4Var, xod.b(a2), new jj1(this, null, (byte) 1), wy2Var);
                            if (a != sz2Var) {
                                return gfcVar;
                            }
                        }
                    }
                    return a;
                }
                a = a(gp4Var, wy2Var);
                if (a != sz2Var) {
                    return gfcVar;
                }
                return a;
            default:
                return a(gp4Var, wy2Var);
        }
    }

    public final String toString() {
        byte b = this.d;
        Object obj = this.e;
        switch (b) {
            case 0:
                return "block[" + ((z93) obj) + "] -> " + b();
            default:
                return ((fp4) obj) + " -> " + b();
        }
    }
}
