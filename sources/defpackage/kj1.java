package defpackage;

import java.util.ArrayList;
public final class kj1 implements wv4 {
    public final jz2 a;
    public final int b;
    public final w11 c;
    public final byte d;
    public final Object e;

    public kj1(Object obj, jz2 jz2Var, int i, w11 w11Var, byte b) {
        this.d = b;
        this.a = jz2Var;
        this.b = i;
        this.c = w11Var;
        this.e = obj;
    }

    @Override
    public final op4 D(int i, w11 w11Var) {
        w11 w11Var2;
        jz2 jz2Var = this.a;
        jz2Var.getClass();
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
        if (jz2Var.equals(jz2Var) && i == i2 && w11Var2 == w11Var4) {
            return this;
        }
        byte b = this.d;
        Object obj = this.e;
        switch (b) {
            case 0:
                return new kj1((z93) obj, jz2Var, i, w11Var2, (byte) 0);
            default:
                return new kj1((op4) obj, jz2Var, i, w11Var2, (byte) 1);
        }
    }

    public final Object a(pp4 pp4Var, wy2 wy2Var) {
        Object b = wme.b(new ij1(pp4Var, this, null, (byte) 0), wy2Var);
        if (b == sz2.a) {
            return b;
        }
        return vgc.a;
    }

    public final String b() {
        ArrayList arrayList = new ArrayList(4);
        y44 y44Var = y44.a;
        jz2 jz2Var = this.a;
        if (jz2Var != y44Var) {
            arrayList.add("context=" + jz2Var);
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
        return getClass().getSimpleName() + '[' + jn2.f(arrayList, ", ", null, null, null, 62) + ']';
    }

    @Override
    public final Object k(pp4 pp4Var, wy2 wy2Var) {
        Object a;
        jz2 a2;
        switch (this.d) {
            case 1:
                int i = this.b;
                sz2 sz2Var = sz2.a;
                vgc vgcVar = vgc.a;
                if (i == -3) {
                    jz2 context = wy2Var.getContext();
                    Boolean bool = Boolean.FALSE;
                    oo2 oo2Var = new oo2((byte) 2);
                    jz2 jz2Var = this.a;
                    if (!((Boolean) jz2Var.fold(bool, oo2Var)).booleanValue()) {
                        a2 = context.plus(jz2Var);
                    } else {
                        a2 = dme.a(context, jz2Var, false);
                    }
                    if (yv5.a(a2, context)) {
                        a = ((op4) this.e).k(pp4Var, wy2Var);
                        if (a != sz2Var) {
                            a = vgcVar;
                        }
                        if (a != sz2Var) {
                            return vgcVar;
                        }
                    } else {
                        gl2 gl2Var = gl2.b;
                        if (yv5.a(a2.get(gl2Var), context.get(gl2Var))) {
                            jz2 context2 = wy2Var.getContext();
                            if (!(pp4Var instanceof xea)) {
                                pp4Var = new aq4(pp4Var, context2);
                            }
                            a = b4e.a(a2, pp4Var, mqd.b(a2), new jj1(this, null, (byte) 1), wy2Var);
                            if (a != sz2Var) {
                                return vgcVar;
                            }
                        }
                    }
                    return a;
                }
                a = a(pp4Var, wy2Var);
                if (a != sz2Var) {
                    return vgcVar;
                }
                return a;
            default:
                return a(pp4Var, wy2Var);
        }
    }

    public final String toString() {
        byte b = this.d;
        Object obj = this.e;
        switch (b) {
            case 0:
                return "block[" + ((z93) obj) + "] -> " + b();
            default:
                return ((op4) obj) + " -> " + b();
        }
    }
}
