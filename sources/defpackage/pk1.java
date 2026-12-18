package defpackage;

import java.util.ArrayList;
public final class pk1 implements y05 {
    public final i13 a;
    public final int b;
    public final y21 c;
    public final byte d;
    public final Object e;

    public pk1(Object obj, i13 i13Var, int i, y21 y21Var, byte b) {
        this.d = b;
        this.a = i13Var;
        this.b = i;
        this.c = y21Var;
        this.e = obj;
    }

    public final Object a(eu4 eu4Var, v03 v03Var) {
        Object b = h1f.b(new nk1(eu4Var, this, null, (byte) 0), v03Var);
        if (b == r13.a) {
            return b;
        }
        return fsc.a;
    }

    public final String b() {
        ArrayList arrayList = new ArrayList(4);
        o84 o84Var = o84.a;
        i13 i13Var = this.a;
        if (i13Var != o84Var) {
            arrayList.add("context=" + i13Var);
        }
        int i = this.b;
        if (i != -3) {
            arrayList.add("capacity=" + i);
        }
        y21 y21Var = y21.a;
        y21 y21Var2 = this.c;
        if (y21Var2 != y21Var) {
            arrayList.add("onBufferOverflow=" + y21Var2);
        }
        return getClass().getSimpleName() + '[' + hp2.f(arrayList, ", ", null, null, null, 62) + ']';
    }

    @Override
    public final Object d(eu4 eu4Var, v03 v03Var) {
        Object a;
        i13 a2;
        switch (this.d) {
            case 1:
                int i = this.b;
                r13 r13Var = r13.a;
                fsc fscVar = fsc.a;
                if (i == -3) {
                    i13 context = v03Var.getContext();
                    Boolean bool = Boolean.FALSE;
                    nq2 nq2Var = new nq2((byte) 2);
                    i13 i13Var = this.a;
                    if (!((Boolean) i13Var.fold(bool, nq2Var)).booleanValue()) {
                        a2 = context.plus(i13Var);
                    } else {
                        a2 = l0f.a(context, i13Var, false);
                    }
                    if (j36.a(a2, context)) {
                        a = ((du4) this.e).d(eu4Var, v03Var);
                        if (a != r13Var) {
                            a = fscVar;
                        }
                        if (a != r13Var) {
                            return fscVar;
                        }
                    } else {
                        uq5 uq5Var = uq5.a;
                        if (j36.a(a2.get(uq5Var), context.get(uq5Var))) {
                            i13 context2 = v03Var.getContext();
                            if (!(eu4Var instanceof apa)) {
                                eu4Var = new qu4(eu4Var, context2);
                            }
                            a = qhe.a(a2, eu4Var, r3e.b(a2), new ok1(this, null, (byte) 1), v03Var);
                            if (a != r13Var) {
                                return fscVar;
                            }
                        }
                    }
                    return a;
                }
                a = a(eu4Var, v03Var);
                if (a != r13Var) {
                    return fscVar;
                }
                return a;
            default:
                return a(eu4Var, v03Var);
        }
    }

    @Override
    public final du4 o(int i, y21 y21Var) {
        y21 y21Var2;
        i13 i13Var = this.a;
        i13Var.getClass();
        y21 y21Var3 = y21.a;
        y21 y21Var4 = this.c;
        int i2 = this.b;
        if (y21Var != y21Var3) {
            y21Var2 = y21Var;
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
            y21Var2 = y21Var4;
        }
        if (i13Var.equals(i13Var) && i == i2 && y21Var2 == y21Var4) {
            return this;
        }
        byte b = this.d;
        Object obj = this.e;
        switch (b) {
            case 0:
                return new pk1((bc3) obj, i13Var, i, y21Var2, (byte) 0);
            default:
                return new pk1((du4) obj, i13Var, i, y21Var2, (byte) 1);
        }
    }

    public final String toString() {
        byte b = this.d;
        Object obj = this.e;
        switch (b) {
            case 0:
                return "block[" + ((bc3) obj) + "] -> " + b();
            default:
                return ((du4) obj) + " -> " + b();
        }
    }
}
