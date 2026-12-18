package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;
public final class ef7 implements x57, w57 {
    public final x57[] a;
    public final boolean[] b;
    public final IdentityHashMap c;
    public final ArrayList d = new ArrayList();
    public final HashMap e = new HashMap();
    public w57 f;
    public okc h;
    public x57[] n;
    public zu2 r;

    public ef7(en2 en2Var, long[] jArr, x57... x57VarArr) {
        this.a = x57VarArr;
        xu4 xu4Var = uz5.b;
        hp9 hp9Var = hp9.e;
        this.r = new zu2(hp9Var, hp9Var);
        this.c = new IdentityHashMap();
        this.n = new x57[0];
        this.b = new boolean[x57VarArr.length];
        for (int i = 0; i < x57VarArr.length; i++) {
            long j = jArr[i];
            if (j != 0) {
                this.b[i] = true;
                this.a[i] = new kac(x57VarArr[i], j);
            }
        }
    }

    @Override
    public final void V(ipa ipaVar) {
        x57 x57Var = (x57) ipaVar;
        w57 w57Var = this.f;
        w57Var.getClass();
        w57Var.V(this);
    }

    @Override
    public final long c(long j) {
        boolean z;
        x57[] x57VarArr = this.a;
        int length = x57VarArr.length;
        boolean z2 = true;
        for (int i = 0; i < length; i++) {
            if (x57VarArr[i].c(j) == j) {
                z = true;
            } else {
                z = false;
            }
            z2 &= z;
        }
        if (z2) {
            return j;
        }
        return Long.MIN_VALUE;
    }

    @Override
    public final long e(id4[] id4VarArr, boolean[] zArr, o9a[] o9aVarArr, boolean[] zArr2, long j) {
        IdentityHashMap identityHashMap;
        o9a o9aVar;
        int[] iArr;
        Integer num;
        int intValue;
        int[] iArr2 = new int[id4VarArr.length];
        int[] iArr3 = new int[id4VarArr.length];
        int i = 0;
        int i2 = 0;
        while (true) {
            int length = id4VarArr.length;
            identityHashMap = this.c;
            if (i2 >= length) {
                break;
            }
            o9a o9aVar2 = o9aVarArr[i2];
            if (o9aVar2 == null) {
                num = null;
            } else {
                num = (Integer) identityHashMap.get(o9aVar2);
            }
            if (num == null) {
                intValue = -1;
            } else {
                intValue = num.intValue();
            }
            iArr2[i2] = intValue;
            id4 id4Var = id4VarArr[i2];
            if (id4Var != null) {
                String str = id4Var.c().b;
                iArr3[i2] = Integer.parseInt(str.substring(0, str.indexOf(":")));
            } else {
                iArr3[i2] = -1;
            }
            i2++;
        }
        identityHashMap.clear();
        int length2 = id4VarArr.length;
        o9a[] o9aVarArr2 = new o9a[length2];
        o9a[] o9aVarArr3 = new o9a[id4VarArr.length];
        id4[] id4VarArr2 = new id4[id4VarArr.length];
        x57[] x57VarArr = this.a;
        ArrayList arrayList = new ArrayList(x57VarArr.length);
        long j2 = j;
        int i3 = 0;
        while (i3 < x57VarArr.length) {
            int i4 = i;
            while (i4 < id4VarArr.length) {
                if (iArr2[i4] == i3) {
                    o9aVar = o9aVarArr[i4];
                } else {
                    o9aVar = null;
                }
                o9aVarArr3[i4] = o9aVar;
                if (iArr3[i4] == i3) {
                    id4 id4Var2 = id4VarArr[i4];
                    id4Var2.getClass();
                    iArr = iArr2;
                    nkc nkcVar = (nkc) this.e.get(id4Var2.c());
                    nkcVar.getClass();
                    id4VarArr2[i4] = new df7(id4Var2, nkcVar);
                } else {
                    iArr = iArr2;
                    id4VarArr2[i4] = null;
                }
                i4++;
                iArr2 = iArr;
            }
            int[] iArr4 = iArr2;
            x57[] x57VarArr2 = x57VarArr;
            int i5 = i3;
            long e = x57VarArr2[i3].e(id4VarArr2, zArr, o9aVarArr3, zArr2, j2);
            if (i5 == 0) {
                j2 = e;
            } else if (e != j2) {
                wzb.b("Children enabled at different positions.");
                return 0L;
            }
            boolean z = false;
            for (int i6 = 0; i6 < id4VarArr.length; i6++) {
                boolean z2 = true;
                if (iArr3[i6] == i5) {
                    o9a o9aVar3 = o9aVarArr3[i6];
                    o9aVar3.getClass();
                    o9aVarArr2[i6] = o9aVarArr3[i6];
                    identityHashMap.put(o9aVar3, Integer.valueOf(i5));
                    z = true;
                } else if (iArr4[i6] == i5) {
                    if (o9aVarArr3[i6] != null) {
                        z2 = false;
                    }
                    nif.q(z2);
                }
            }
            if (z) {
                arrayList.add(x57VarArr2[i5]);
            }
            i3 = i5 + 1;
            x57VarArr = x57VarArr2;
            iArr2 = iArr4;
            i = 0;
        }
        int i7 = i;
        System.arraycopy(o9aVarArr2, i7, o9aVarArr, i7, length2);
        this.n = (x57[]) arrayList.toArray(new x57[i7]);
        this.r = new zu2(arrayList, pef.b(arrayList, new p51((byte) 16)));
        return j2;
    }

    @Override
    public final boolean f() {
        return this.r.f();
    }

    @Override
    public final void h() {
        for (x57 x57Var : this.a) {
            x57Var.h();
        }
    }

    @Override
    public final long i() {
        return this.r.i();
    }

    @Override
    public final long j(long j, tfa tfaVar) {
        x57 x57Var;
        x57[] x57VarArr = this.n;
        if (x57VarArr.length > 0) {
            x57Var = x57VarArr[0];
        } else {
            x57Var = this.a[0];
        }
        return x57Var.j(j, tfaVar);
    }

    @Override
    public final void l() {
        for (x57 x57Var : this.a) {
            x57Var.l();
        }
    }

    @Override
    public final long m(long j) {
        long m = this.n[0].m(j);
        int i = 1;
        while (true) {
            x57[] x57VarArr = this.n;
            if (i < x57VarArr.length) {
                if (x57VarArr[i].m(m) == m) {
                    i++;
                } else {
                    wzb.b("Unexpected child seekToUs result.");
                    return 0L;
                }
            } else {
                return m;
            }
        }
    }

    @Override
    public final void n(long j) {
        for (x57 x57Var : this.n) {
            x57Var.n(j);
        }
    }

    @Override
    public final long q() {
        long j;
        x57 x57Var;
        x57[] x57VarArr = this.n;
        int length = x57VarArr.length;
        long j2 = -9223372036854775807L;
        long j3 = -9223372036854775807L;
        int i = 0;
        while (i < length) {
            x57 x57Var2 = x57VarArr[i];
            long q = x57Var2.q();
            if (q != j2) {
                if (j3 == j2) {
                    x57[] x57VarArr2 = this.n;
                    int length2 = x57VarArr2.length;
                    int i2 = 0;
                    while (true) {
                        j = j2;
                        if (i2 >= length2 || (x57Var = x57VarArr2[i2]) == x57Var2) {
                            break;
                        } else if (x57Var.m(q) == q) {
                            i2++;
                            j2 = j;
                        } else {
                            wzb.b("Unexpected child seekToUs result.");
                            return 0L;
                        }
                    }
                    j3 = q;
                } else {
                    j = j2;
                    if (q != j3) {
                        wzb.b("Conflicting discontinuities.");
                        return 0L;
                    }
                }
            } else {
                j = j2;
                if (j3 != j && x57Var2.m(j3) != j3) {
                    wzb.b("Unexpected child seekToUs result.");
                    return 0L;
                }
            }
            i++;
            j2 = j;
        }
        return j3;
    }

    @Override
    public final void r(x57 x57Var) {
        ArrayList arrayList = this.d;
        arrayList.remove(x57Var);
        if (!arrayList.isEmpty()) {
            return;
        }
        x57[] x57VarArr = this.a;
        int i = 0;
        for (x57 x57Var2 : x57VarArr) {
            i += x57Var2.t().a;
        }
        nkc[] nkcVarArr = new nkc[i];
        int i2 = 0;
        for (int i3 = 0; i3 < x57VarArr.length; i3++) {
            okc t = x57VarArr[i3].t();
            int i4 = t.a;
            int i5 = 0;
            while (i5 < i4) {
                nkc a = t.a(i5);
                int i6 = a.a;
                ew4[] ew4VarArr = new ew4[i6];
                int i7 = 0;
                while (i7 < i6) {
                    ew4 ew4Var = a.d[i7];
                    dw4 a2 = ew4Var.a();
                    String str = ew4Var.n;
                    x57[] x57VarArr2 = x57VarArr;
                    StringBuilder sb = new StringBuilder();
                    sb.append(i3);
                    sb.append(":");
                    String str2 = ew4Var.a;
                    if (str2 == null) {
                        str2 = "";
                    }
                    sb.append(str2);
                    a2.a = sb.toString();
                    if (str != null) {
                        a2.m = i3 + ":" + str;
                    }
                    ew4VarArr[i7] = new ew4(a2);
                    i7++;
                    x57VarArr = x57VarArr2;
                }
                x57[] x57VarArr3 = x57VarArr;
                nkc nkcVar = new nkc(i3 + ":" + a.b, ew4VarArr);
                this.e.put(nkcVar, a);
                nkcVarArr[i2] = nkcVar;
                i5++;
                i2++;
                x57VarArr = x57VarArr3;
            }
        }
        this.h = new okc(nkcVarArr);
        w57 w57Var = this.f;
        w57Var.getClass();
        w57Var.r(this);
    }

    @Override
    public final void s(w57 w57Var, long j) {
        this.f = w57Var;
        ArrayList arrayList = this.d;
        x57[] x57VarArr = this.a;
        Collections.addAll(arrayList, x57VarArr);
        for (x57 x57Var : x57VarArr) {
            x57Var.s(this, j);
        }
    }

    @Override
    public final okc t() {
        okc okcVar = this.h;
        okcVar.getClass();
        return okcVar;
    }

    @Override
    public final boolean u(wm6 wm6Var) {
        ArrayList arrayList = this.d;
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                ((x57) arrayList.get(i)).u(wm6Var);
            }
            return false;
        }
        return this.r.u(wm6Var);
    }

    @Override
    public final long v() {
        return this.r.v();
    }

    @Override
    public final void w(long j) {
        this.r.w(j);
    }
}
