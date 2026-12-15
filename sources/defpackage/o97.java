package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;
public final class o97 implements f07, e07 {
    public final f07[] a;
    public final boolean[] b;
    public final IdentityHashMap c;
    public final ArrayList d = new ArrayList();
    public final HashMap e = new HashMap();
    public e07 f;
    public ecc h;
    public f07[] n;
    public ut2 r;

    public o97(kn7 kn7Var, long[] jArr, f07... f07VarArr) {
        this.a = f07VarArr;
        zu5 zu5Var = bv5.b;
        li9 li9Var = li9.e;
        this.r = new ut2(li9Var, li9Var);
        this.c = new IdentityHashMap();
        this.n = new f07[0];
        this.b = new boolean[f07VarArr.length];
        for (int i = 0; i < f07VarArr.length; i++) {
            long j = jArr[i];
            if (j != 0) {
                this.b[i] = true;
                this.a[i] = new c2c(f07VarArr[i], j);
            }
        }
    }

    @Override
    public final void a(f07 f07Var) {
        ArrayList arrayList = this.d;
        arrayList.remove(f07Var);
        if (!arrayList.isEmpty()) {
            return;
        }
        f07[] f07VarArr = this.a;
        int i = 0;
        for (f07 f07Var2 : f07VarArr) {
            i += f07Var2.s().a;
        }
        dcc[] dccVarArr = new dcc[i];
        int i2 = 0;
        for (int i3 = 0; i3 < f07VarArr.length; i3++) {
            ecc s = f07VarArr[i3].s();
            int i4 = s.a;
            int i5 = 0;
            while (i5 < i4) {
                dcc a = s.a(i5);
                int i6 = a.a;
                is4[] is4VarArr = new is4[i6];
                int i7 = 0;
                while (i7 < i6) {
                    is4 is4Var = a.d[i7];
                    hs4 a2 = is4Var.a();
                    String str = is4Var.n;
                    f07[] f07VarArr2 = f07VarArr;
                    StringBuilder sb = new StringBuilder();
                    sb.append(i3);
                    sb.append(":");
                    String str2 = is4Var.a;
                    if (str2 == null) {
                        str2 = "";
                    }
                    sb.append(str2);
                    a2.a = sb.toString();
                    if (str != null) {
                        a2.m = i3 + ":" + str;
                    }
                    is4VarArr[i7] = new is4(a2);
                    i7++;
                    f07VarArr = f07VarArr2;
                }
                f07[] f07VarArr3 = f07VarArr;
                dcc dccVar = new dcc(i3 + ":" + a.b, is4VarArr);
                this.e.put(dccVar, a);
                dccVarArr[i2] = dccVar;
                i5++;
                i2++;
                f07VarArr = f07VarArr3;
            }
        }
        this.h = new ecc(dccVarArr);
        e07 e07Var = this.f;
        e07Var.getClass();
        e07Var.a(this);
    }

    @Override
    public final void c(lha lhaVar) {
        f07 f07Var = (f07) lhaVar;
        e07 e07Var = this.f;
        e07Var.getClass();
        e07Var.c(this);
    }

    @Override
    public final boolean d() {
        return this.r.d();
    }

    @Override
    public final long e(da4[] da4VarArr, boolean[] zArr, a2a[] a2aVarArr, boolean[] zArr2, long j) {
        IdentityHashMap identityHashMap;
        a2a a2aVar;
        int[] iArr;
        Integer num;
        int intValue;
        int[] iArr2 = new int[da4VarArr.length];
        int[] iArr3 = new int[da4VarArr.length];
        int i = 0;
        int i2 = 0;
        while (true) {
            int length = da4VarArr.length;
            identityHashMap = this.c;
            if (i2 >= length) {
                break;
            }
            a2a a2aVar2 = a2aVarArr[i2];
            if (a2aVar2 == null) {
                num = null;
            } else {
                num = (Integer) identityHashMap.get(a2aVar2);
            }
            if (num == null) {
                intValue = -1;
            } else {
                intValue = num.intValue();
            }
            iArr2[i2] = intValue;
            da4 da4Var = da4VarArr[i2];
            if (da4Var != null) {
                String str = da4Var.c().b;
                iArr3[i2] = Integer.parseInt(str.substring(0, str.indexOf(":")));
            } else {
                iArr3[i2] = -1;
            }
            i2++;
        }
        identityHashMap.clear();
        int length2 = da4VarArr.length;
        a2a[] a2aVarArr2 = new a2a[length2];
        a2a[] a2aVarArr3 = new a2a[da4VarArr.length];
        da4[] da4VarArr2 = new da4[da4VarArr.length];
        f07[] f07VarArr = this.a;
        ArrayList arrayList = new ArrayList(f07VarArr.length);
        long j2 = j;
        int i3 = 0;
        while (i3 < f07VarArr.length) {
            int i4 = i;
            while (i4 < da4VarArr.length) {
                if (iArr2[i4] == i3) {
                    a2aVar = a2aVarArr[i4];
                } else {
                    a2aVar = null;
                }
                a2aVarArr3[i4] = a2aVar;
                if (iArr3[i4] == i3) {
                    da4 da4Var2 = da4VarArr[i4];
                    da4Var2.getClass();
                    iArr = iArr2;
                    dcc dccVar = (dcc) this.e.get(da4Var2.c());
                    dccVar.getClass();
                    da4VarArr2[i4] = new n97(da4Var2, dccVar);
                } else {
                    iArr = iArr2;
                    da4VarArr2[i4] = null;
                }
                i4++;
                iArr2 = iArr;
            }
            int[] iArr4 = iArr2;
            f07[] f07VarArr2 = f07VarArr;
            int i5 = i3;
            long e = f07VarArr2[i3].e(da4VarArr2, zArr, a2aVarArr3, zArr2, j2);
            if (i5 == 0) {
                j2 = e;
            } else if (e != j2) {
                vrb.b("Children enabled at different positions.");
                return 0L;
            }
            boolean z = false;
            for (int i6 = 0; i6 < da4VarArr.length; i6++) {
                boolean z2 = true;
                if (iArr3[i6] == i5) {
                    a2a a2aVar3 = a2aVarArr3[i6];
                    a2aVar3.getClass();
                    a2aVarArr2[i6] = a2aVarArr3[i6];
                    identityHashMap.put(a2aVar3, Integer.valueOf(i5));
                    z = true;
                } else if (iArr4[i6] == i5) {
                    if (a2aVarArr3[i6] != null) {
                        z2 = false;
                    }
                    o7f.p(z2);
                }
            }
            if (z) {
                arrayList.add(f07VarArr2[i5]);
            }
            i3 = i5 + 1;
            f07VarArr = f07VarArr2;
            iArr2 = iArr4;
            i = 0;
        }
        int i7 = i;
        System.arraycopy(a2aVarArr2, i7, a2aVarArr, i7, length2);
        this.n = (f07[]) arrayList.toArray(new f07[i7]);
        this.r = new ut2(arrayList, c4f.b(arrayList, new y41((byte) 16)));
        return j2;
    }

    @Override
    public final void f() {
        for (f07 f07Var : this.a) {
            f07Var.f();
        }
    }

    @Override
    public final long g() {
        return this.r.g();
    }

    @Override
    public final long h(long j, b8a b8aVar) {
        f07 f07Var;
        f07[] f07VarArr = this.n;
        if (f07VarArr.length > 0) {
            f07Var = f07VarArr[0];
        } else {
            f07Var = this.a[0];
        }
        return f07Var.h(j, b8aVar);
    }

    @Override
    public final void k() {
        for (f07 f07Var : this.a) {
            f07Var.k();
        }
    }

    @Override
    public final long m(long j) {
        long m = this.n[0].m(j);
        int i = 1;
        while (true) {
            f07[] f07VarArr = this.n;
            if (i < f07VarArr.length) {
                if (f07VarArr[i].m(m) == m) {
                    i++;
                } else {
                    vrb.b("Unexpected child seekToUs result.");
                    return 0L;
                }
            } else {
                return m;
            }
        }
    }

    @Override
    public final void n(long j) {
        for (f07 f07Var : this.n) {
            f07Var.n(j);
        }
    }

    @Override
    public final long p() {
        long j;
        f07 f07Var;
        f07[] f07VarArr = this.n;
        int length = f07VarArr.length;
        long j2 = -9223372036854775807L;
        long j3 = -9223372036854775807L;
        int i = 0;
        while (i < length) {
            f07 f07Var2 = f07VarArr[i];
            long p = f07Var2.p();
            if (p != j2) {
                if (j3 == j2) {
                    f07[] f07VarArr2 = this.n;
                    int length2 = f07VarArr2.length;
                    int i2 = 0;
                    while (true) {
                        j = j2;
                        if (i2 >= length2 || (f07Var = f07VarArr2[i2]) == f07Var2) {
                            break;
                        } else if (f07Var.m(p) == p) {
                            i2++;
                            j2 = j;
                        } else {
                            vrb.b("Unexpected child seekToUs result.");
                            return 0L;
                        }
                    }
                    j3 = p;
                } else {
                    j = j2;
                    if (p != j3) {
                        vrb.b("Conflicting discontinuities.");
                        return 0L;
                    }
                }
            } else {
                j = j2;
                if (j3 != j && f07Var2.m(j3) != j3) {
                    vrb.b("Unexpected child seekToUs result.");
                    return 0L;
                }
            }
            i++;
            j2 = j;
        }
        return j3;
    }

    @Override
    public final void q(e07 e07Var, long j) {
        this.f = e07Var;
        ArrayList arrayList = this.d;
        f07[] f07VarArr = this.a;
        Collections.addAll(arrayList, f07VarArr);
        for (f07 f07Var : f07VarArr) {
            f07Var.q(this, j);
        }
    }

    @Override
    public final ecc s() {
        ecc eccVar = this.h;
        eccVar.getClass();
        return eccVar;
    }

    @Override
    public final boolean u(sh6 sh6Var) {
        ArrayList arrayList = this.d;
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                ((f07) arrayList.get(i)).u(sh6Var);
            }
            return false;
        }
        return this.r.u(sh6Var);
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
