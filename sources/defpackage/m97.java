package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;
public final class m97 implements d07, c07 {
    public final d07[] a;
    public final boolean[] b;
    public final IdentityHashMap c;
    public final ArrayList d = new ArrayList();
    public final HashMap e = new HashMap();
    public c07 f;
    public ccc h;
    public d07[] n;
    public ut2 r;

    public m97(in7 in7Var, long[] jArr, d07... d07VarArr) {
        this.a = d07VarArr;
        xu5 xu5Var = zu5.b;
        ji9 ji9Var = ji9.e;
        this.r = new ut2(ji9Var, ji9Var);
        this.c = new IdentityHashMap();
        this.n = new d07[0];
        this.b = new boolean[d07VarArr.length];
        for (int i = 0; i < d07VarArr.length; i++) {
            long j = jArr[i];
            if (j != 0) {
                this.b[i] = true;
                this.a[i] = new a2c(d07VarArr[i], j);
            }
        }
    }

    @Override
    public final void a(d07 d07Var) {
        ArrayList arrayList = this.d;
        arrayList.remove(d07Var);
        if (!arrayList.isEmpty()) {
            return;
        }
        d07[] d07VarArr = this.a;
        int i = 0;
        for (d07 d07Var2 : d07VarArr) {
            i += d07Var2.s().a;
        }
        bcc[] bccVarArr = new bcc[i];
        int i2 = 0;
        for (int i3 = 0; i3 < d07VarArr.length; i3++) {
            ccc s = d07VarArr[i3].s();
            int i4 = s.a;
            int i5 = 0;
            while (i5 < i4) {
                bcc a = s.a(i5);
                int i6 = a.a;
                is4[] is4VarArr = new is4[i6];
                int i7 = 0;
                while (i7 < i6) {
                    is4 is4Var = a.d[i7];
                    hs4 a2 = is4Var.a();
                    String str = is4Var.n;
                    d07[] d07VarArr2 = d07VarArr;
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
                    d07VarArr = d07VarArr2;
                }
                d07[] d07VarArr3 = d07VarArr;
                bcc bccVar = new bcc(i3 + ":" + a.b, is4VarArr);
                this.e.put(bccVar, a);
                bccVarArr[i2] = bccVar;
                i5++;
                i2++;
                d07VarArr = d07VarArr3;
            }
        }
        this.h = new ccc(bccVarArr);
        c07 c07Var = this.f;
        c07Var.getClass();
        c07Var.a(this);
    }

    @Override
    public final void c(jha jhaVar) {
        d07 d07Var = (d07) jhaVar;
        c07 c07Var = this.f;
        c07Var.getClass();
        c07Var.c(this);
    }

    @Override
    public final boolean d() {
        return this.r.d();
    }

    @Override
    public final long e(da4[] da4VarArr, boolean[] zArr, y1a[] y1aVarArr, boolean[] zArr2, long j) {
        IdentityHashMap identityHashMap;
        y1a y1aVar;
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
            y1a y1aVar2 = y1aVarArr[i2];
            if (y1aVar2 == null) {
                num = null;
            } else {
                num = (Integer) identityHashMap.get(y1aVar2);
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
        y1a[] y1aVarArr2 = new y1a[length2];
        y1a[] y1aVarArr3 = new y1a[da4VarArr.length];
        da4[] da4VarArr2 = new da4[da4VarArr.length];
        d07[] d07VarArr = this.a;
        ArrayList arrayList = new ArrayList(d07VarArr.length);
        long j2 = j;
        int i3 = 0;
        while (i3 < d07VarArr.length) {
            int i4 = i;
            while (i4 < da4VarArr.length) {
                if (iArr2[i4] == i3) {
                    y1aVar = y1aVarArr[i4];
                } else {
                    y1aVar = null;
                }
                y1aVarArr3[i4] = y1aVar;
                if (iArr3[i4] == i3) {
                    da4 da4Var2 = da4VarArr[i4];
                    da4Var2.getClass();
                    iArr = iArr2;
                    bcc bccVar = (bcc) this.e.get(da4Var2.c());
                    bccVar.getClass();
                    da4VarArr2[i4] = new l97(da4Var2, bccVar);
                } else {
                    iArr = iArr2;
                    da4VarArr2[i4] = null;
                }
                i4++;
                iArr2 = iArr;
            }
            int[] iArr4 = iArr2;
            d07[] d07VarArr2 = d07VarArr;
            int i5 = i3;
            long e = d07VarArr2[i3].e(da4VarArr2, zArr, y1aVarArr3, zArr2, j2);
            if (i5 == 0) {
                j2 = e;
            } else if (e != j2) {
                trb.b("Children enabled at different positions.");
                return 0L;
            }
            boolean z = false;
            for (int i6 = 0; i6 < da4VarArr.length; i6++) {
                boolean z2 = true;
                if (iArr3[i6] == i5) {
                    y1a y1aVar3 = y1aVarArr3[i6];
                    y1aVar3.getClass();
                    y1aVarArr2[i6] = y1aVarArr3[i6];
                    identityHashMap.put(y1aVar3, Integer.valueOf(i5));
                    z = true;
                } else if (iArr4[i6] == i5) {
                    if (y1aVarArr3[i6] != null) {
                        z2 = false;
                    }
                    m7f.p(z2);
                }
            }
            if (z) {
                arrayList.add(d07VarArr2[i5]);
            }
            i3 = i5 + 1;
            d07VarArr = d07VarArr2;
            iArr2 = iArr4;
            i = 0;
        }
        int i7 = i;
        System.arraycopy(y1aVarArr2, i7, y1aVarArr, i7, length2);
        this.n = (d07[]) arrayList.toArray(new d07[i7]);
        this.r = new ut2(arrayList, a4f.b(arrayList, new y41((byte) 16)));
        return j2;
    }

    @Override
    public final void f() {
        for (d07 d07Var : this.a) {
            d07Var.f();
        }
    }

    @Override
    public final long g() {
        return this.r.g();
    }

    @Override
    public final long h(long j, z7a z7aVar) {
        d07 d07Var;
        d07[] d07VarArr = this.n;
        if (d07VarArr.length > 0) {
            d07Var = d07VarArr[0];
        } else {
            d07Var = this.a[0];
        }
        return d07Var.h(j, z7aVar);
    }

    @Override
    public final void k() {
        for (d07 d07Var : this.a) {
            d07Var.k();
        }
    }

    @Override
    public final long m(long j) {
        long m = this.n[0].m(j);
        int i = 1;
        while (true) {
            d07[] d07VarArr = this.n;
            if (i < d07VarArr.length) {
                if (d07VarArr[i].m(m) == m) {
                    i++;
                } else {
                    trb.b("Unexpected child seekToUs result.");
                    return 0L;
                }
            } else {
                return m;
            }
        }
    }

    @Override
    public final void n(long j) {
        for (d07 d07Var : this.n) {
            d07Var.n(j);
        }
    }

    @Override
    public final long p() {
        long j;
        d07 d07Var;
        d07[] d07VarArr = this.n;
        int length = d07VarArr.length;
        long j2 = -9223372036854775807L;
        long j3 = -9223372036854775807L;
        int i = 0;
        while (i < length) {
            d07 d07Var2 = d07VarArr[i];
            long p = d07Var2.p();
            if (p != j2) {
                if (j3 == j2) {
                    d07[] d07VarArr2 = this.n;
                    int length2 = d07VarArr2.length;
                    int i2 = 0;
                    while (true) {
                        j = j2;
                        if (i2 >= length2 || (d07Var = d07VarArr2[i2]) == d07Var2) {
                            break;
                        } else if (d07Var.m(p) == p) {
                            i2++;
                            j2 = j;
                        } else {
                            trb.b("Unexpected child seekToUs result.");
                            return 0L;
                        }
                    }
                    j3 = p;
                } else {
                    j = j2;
                    if (p != j3) {
                        trb.b("Conflicting discontinuities.");
                        return 0L;
                    }
                }
            } else {
                j = j2;
                if (j3 != j && d07Var2.m(j3) != j3) {
                    trb.b("Unexpected child seekToUs result.");
                    return 0L;
                }
            }
            i++;
            j2 = j;
        }
        return j3;
    }

    @Override
    public final void q(c07 c07Var, long j) {
        this.f = c07Var;
        ArrayList arrayList = this.d;
        d07[] d07VarArr = this.a;
        Collections.addAll(arrayList, d07VarArr);
        for (d07 d07Var : d07VarArr) {
            d07Var.q(this, j);
        }
    }

    @Override
    public final ccc s() {
        ccc cccVar = this.h;
        cccVar.getClass();
        return cccVar;
    }

    @Override
    public final boolean u(qh6 qh6Var) {
        ArrayList arrayList = this.d;
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                ((d07) arrayList.get(i)).u(qh6Var);
            }
            return false;
        }
        return this.r.u(qh6Var);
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
