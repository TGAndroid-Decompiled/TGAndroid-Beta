package defpackage;

import java.util.ArrayList;
public final class il1 implements x15 {
    public final c23 a;
    public final int b;
    public final s31 c;
    public final byte d;
    public final Object e;

    public il1(Object obj, c23 c23Var, int i, s31 s31Var, byte b) {
        this.d = b;
        this.a = c23Var;
        this.b = i;
        this.c = s31Var;
        this.e = obj;
    }

    public final Object a(dv4 dv4Var, p13 p13Var) {
        Object b = fng.b(new gl1(dv4Var, this, null, (byte) 0), p13Var);
        if (b == l23.a) {
            return b;
        }
        return rde.a;
    }

    public final String b() {
        ArrayList arrayList = new ArrayList(4);
        p94 p94Var = p94.a;
        c23 c23Var = this.a;
        if (c23Var != p94Var) {
            arrayList.add("context=" + c23Var);
        }
        int i = this.b;
        if (i != -3) {
            arrayList.add("capacity=" + i);
        }
        s31 s31Var = s31.a;
        s31 s31Var2 = this.c;
        if (s31Var2 != s31Var) {
            arrayList.add("onBufferOverflow=" + s31Var2);
        }
        return getClass().getSimpleName() + '[' + bq2.f(arrayList, ", ", null, null, null, 62) + ']';
    }

    @Override
    public final Object f(dv4 dv4Var, p13 p13Var) {
        Object a;
        c23 a2;
        switch (this.d) {
            case 1:
                int i = this.b;
                l23 l23Var = l23.a;
                rde rdeVar = rde.a;
                if (i == -3) {
                    c23 context = p13Var.getContext();
                    Boolean bool = Boolean.FALSE;
                    ir2 ir2Var = new ir2((byte) 2);
                    c23 c23Var = this.a;
                    if (!((Boolean) c23Var.fold(bool, ir2Var)).booleanValue()) {
                        a2 = context.plus(c23Var);
                    } else {
                        a2 = lmg.a(context, c23Var, false);
                    }
                    if (i46.a(a2, context)) {
                        a = ((cv4) this.e).f(dv4Var, p13Var);
                        if (a != l23Var) {
                            a = rdeVar;
                        }
                        if (a != l23Var) {
                            return rdeVar;
                        }
                    } else {
                        sr5 sr5Var = sr5.a;
                        if (i46.a(a2.get(sr5Var), context.get(sr5Var))) {
                            c23 context2 = p13Var.getContext();
                            if (!(dv4Var instanceof jqa)) {
                                dv4Var = new ov4(dv4Var, context2);
                            }
                            a = n3g.a(a2, dv4Var, opf.b(a2), new hl1(this, null, (byte) 1), p13Var);
                            if (a != l23Var) {
                                return rdeVar;
                            }
                        }
                    }
                    return a;
                }
                a = a(dv4Var, p13Var);
                if (a != l23Var) {
                    return rdeVar;
                }
                return a;
            default:
                return a(dv4Var, p13Var);
        }
    }

    @Override
    public final cv4 n(int i, s31 s31Var) {
        s31 s31Var2;
        c23 c23Var = this.a;
        c23Var.getClass();
        s31 s31Var3 = s31.a;
        s31 s31Var4 = this.c;
        int i2 = this.b;
        if (s31Var != s31Var3) {
            s31Var2 = s31Var;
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
            s31Var2 = s31Var4;
        }
        if (c23Var.equals(c23Var) && i == i2 && s31Var2 == s31Var4) {
            return this;
        }
        byte b = this.d;
        Object obj = this.e;
        switch (b) {
            case 0:
                return new il1((xc3) obj, c23Var, i, s31Var2, (byte) 0);
            default:
                return new il1((cv4) obj, c23Var, i, s31Var2, (byte) 1);
        }
    }

    public final String toString() {
        byte b = this.d;
        Object obj = this.e;
        switch (b) {
            case 0:
                return "block[" + ((xc3) obj) + "] -> " + b();
            default:
                return ((cv4) obj) + " -> " + b();
        }
    }
}
