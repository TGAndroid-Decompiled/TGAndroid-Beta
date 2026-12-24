package defpackage;

import java.util.ArrayList;
public final class ol1 implements d25 {
    public final k23 a;
    public final int b;
    public final y31 c;
    public final byte d;
    public final Object e;

    public ol1(Object obj, k23 k23Var, int i, y31 y31Var, byte b) {
        this.d = b;
        this.a = k23Var;
        this.b = i;
        this.c = y31Var;
        this.e = obj;
    }

    public final Object a(jv4 jv4Var, x13 x13Var) {
        Object b = v3f.b(new ml1(jv4Var, this, null, (byte) 0), x13Var);
        if (b == t23.a) {
            return b;
        }
        return nuc.a;
    }

    public final String b() {
        ArrayList arrayList = new ArrayList(4);
        v94 v94Var = v94.a;
        k23 k23Var = this.a;
        if (k23Var != v94Var) {
            arrayList.add("context=" + k23Var);
        }
        int i = this.b;
        if (i != -3) {
            arrayList.add("capacity=" + i);
        }
        y31 y31Var = y31.a;
        y31 y31Var2 = this.c;
        if (y31Var2 != y31Var) {
            arrayList.add("onBufferOverflow=" + y31Var2);
        }
        return getClass().getSimpleName() + '[' + jq2.f(arrayList, ", ", null, null, null, 62) + ']';
    }

    @Override
    public final Object e(jv4 jv4Var, x13 x13Var) {
        Object a;
        k23 a2;
        switch (this.d) {
            case 1:
                int i = this.b;
                t23 t23Var = t23.a;
                nuc nucVar = nuc.a;
                if (i == -3) {
                    k23 context = x13Var.getContext();
                    Boolean bool = Boolean.FALSE;
                    qr2 qr2Var = new qr2((byte) 2);
                    k23 k23Var = this.a;
                    if (!((Boolean) k23Var.fold(bool, qr2Var)).booleanValue()) {
                        a2 = context.plus(k23Var);
                    } else {
                        a2 = z2f.a(context, k23Var, false);
                    }
                    if (q46.a(a2, context)) {
                        a = ((iv4) this.e).e(jv4Var, x13Var);
                        if (a != t23Var) {
                            a = nucVar;
                        }
                        if (a != t23Var) {
                            return nucVar;
                        }
                    } else {
                        bs5 bs5Var = bs5.a;
                        if (q46.a(a2.get(bs5Var), context.get(bs5Var))) {
                            k23 context2 = x13Var.getContext();
                            if (!(jv4Var instanceof rqa)) {
                                jv4Var = new uv4(jv4Var, context2);
                            }
                            a = gke.a(a2, jv4Var, g6e.b(a2), new nl1(this, null, (byte) 1), x13Var);
                            if (a != t23Var) {
                                return nucVar;
                            }
                        }
                    }
                    return a;
                }
                a = a(jv4Var, x13Var);
                if (a != t23Var) {
                    return nucVar;
                }
                return a;
            default:
                return a(jv4Var, x13Var);
        }
    }

    @Override
    public final iv4 l(int i, y31 y31Var) {
        y31 y31Var2;
        k23 k23Var = this.a;
        k23Var.getClass();
        y31 y31Var3 = y31.a;
        y31 y31Var4 = this.c;
        int i2 = this.b;
        if (y31Var != y31Var3) {
            y31Var2 = y31Var;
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
            y31Var2 = y31Var4;
        }
        if (k23Var.equals(k23Var) && i == i2 && y31Var2 == y31Var4) {
            return this;
        }
        byte b = this.d;
        Object obj = this.e;
        switch (b) {
            case 0:
                return new ol1((fd3) obj, k23Var, i, y31Var2, (byte) 0);
            default:
                return new ol1((iv4) obj, k23Var, i, y31Var2, (byte) 1);
        }
    }

    public final String toString() {
        byte b = this.d;
        Object obj = this.e;
        switch (b) {
            case 0:
                return "block[" + ((fd3) obj) + "] -> " + b();
            default:
                return ((iv4) obj) + " -> " + b();
        }
    }
}
