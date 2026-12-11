package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;
public final class n87 implements ez6, dz6 {
    public final ez6[] a;
    public final boolean[] b;
    public final IdentityHashMap c;
    public final ArrayList d = new ArrayList();
    public final HashMap e = new HashMap();
    public dz6 f;
    public aac h;
    public ez6[] n;
    public it2 r;

    public n87(hm7 hm7Var, long[] jArr, ez6... ez6VarArr) {
        this.a = ez6VarArr;
        zt5 zt5Var = bu5.b;
        dh9 dh9Var = dh9.e;
        this.r = new it2(dh9Var, dh9Var);
        this.c = new IdentityHashMap();
        this.n = new ez6[0];
        this.b = new boolean[ez6VarArr.length];
        for (int i = 0; i < ez6VarArr.length; i++) {
            long j = jArr[i];
            if (j != 0) {
                this.b[i] = true;
                this.a[i] = new a0c(ez6VarArr[i], j);
            }
        }
    }

    @Override
    public final void a(ez6 ez6Var) {
        ArrayList arrayList = this.d;
        arrayList.remove(ez6Var);
        if (!arrayList.isEmpty()) {
            return;
        }
        ez6[] ez6VarArr = this.a;
        int i = 0;
        for (ez6 ez6Var2 : ez6VarArr) {
            i += ez6Var2.q().a;
        }
        z9c[] z9cVarArr = new z9c[i];
        int i2 = 0;
        for (int i3 = 0; i3 < ez6VarArr.length; i3++) {
            aac q = ez6VarArr[i3].q();
            int i4 = q.a;
            int i5 = 0;
            while (i5 < i4) {
                z9c a = q.a(i5);
                int i6 = a.a;
                sr4[] sr4VarArr = new sr4[i6];
                int i7 = 0;
                while (i7 < i6) {
                    sr4 sr4Var = a.d[i7];
                    rr4 a2 = sr4Var.a();
                    String str = sr4Var.n;
                    ez6[] ez6VarArr2 = ez6VarArr;
                    StringBuilder sb = new StringBuilder();
                    sb.append(i3);
                    sb.append(":");
                    String str2 = sr4Var.a;
                    if (str2 == null) {
                        str2 = "";
                    }
                    sb.append(str2);
                    a2.a = sb.toString();
                    if (str != null) {
                        a2.m = i3 + ":" + str;
                    }
                    sr4VarArr[i7] = new sr4(a2);
                    i7++;
                    ez6VarArr = ez6VarArr2;
                }
                ez6[] ez6VarArr3 = ez6VarArr;
                z9c z9cVar = new z9c(i3 + ":" + a.b, sr4VarArr);
                this.e.put(z9cVar, a);
                z9cVarArr[i2] = z9cVar;
                i5++;
                i2++;
                ez6VarArr = ez6VarArr3;
            }
        }
        this.h = new aac(z9cVarArr);
        dz6 dz6Var = this.f;
        dz6Var.getClass();
        dz6Var.a(this);
    }

    @Override
    public final long c(m94[] m94VarArr, boolean[] zArr, o0a[] o0aVarArr, boolean[] zArr2, long j) {
        IdentityHashMap identityHashMap;
        o0a o0aVar;
        int[] iArr;
        Integer num;
        int intValue;
        int[] iArr2 = new int[m94VarArr.length];
        int[] iArr3 = new int[m94VarArr.length];
        int i = 0;
        int i2 = 0;
        while (true) {
            int length = m94VarArr.length;
            identityHashMap = this.c;
            if (i2 >= length) {
                break;
            }
            o0a o0aVar2 = o0aVarArr[i2];
            if (o0aVar2 == null) {
                num = null;
            } else {
                num = (Integer) identityHashMap.get(o0aVar2);
            }
            if (num == null) {
                intValue = -1;
            } else {
                intValue = num.intValue();
            }
            iArr2[i2] = intValue;
            m94 m94Var = m94VarArr[i2];
            if (m94Var != null) {
                String str = m94Var.c().b;
                iArr3[i2] = Integer.parseInt(str.substring(0, str.indexOf(":")));
            } else {
                iArr3[i2] = -1;
            }
            i2++;
        }
        identityHashMap.clear();
        int length2 = m94VarArr.length;
        o0a[] o0aVarArr2 = new o0a[length2];
        o0a[] o0aVarArr3 = new o0a[m94VarArr.length];
        m94[] m94VarArr2 = new m94[m94VarArr.length];
        ez6[] ez6VarArr = this.a;
        ArrayList arrayList = new ArrayList(ez6VarArr.length);
        long j2 = j;
        int i3 = 0;
        while (i3 < ez6VarArr.length) {
            int i4 = i;
            while (i4 < m94VarArr.length) {
                if (iArr2[i4] == i3) {
                    o0aVar = o0aVarArr[i4];
                } else {
                    o0aVar = null;
                }
                o0aVarArr3[i4] = o0aVar;
                if (iArr3[i4] == i3) {
                    m94 m94Var2 = m94VarArr[i4];
                    m94Var2.getClass();
                    iArr = iArr2;
                    z9c z9cVar = (z9c) this.e.get(m94Var2.c());
                    z9cVar.getClass();
                    m94VarArr2[i4] = new m87(m94Var2, z9cVar);
                } else {
                    iArr = iArr2;
                    m94VarArr2[i4] = null;
                }
                i4++;
                iArr2 = iArr;
            }
            int[] iArr4 = iArr2;
            ez6[] ez6VarArr2 = ez6VarArr;
            int i5 = i3;
            long c = ez6VarArr2[i3].c(m94VarArr2, zArr, o0aVarArr3, zArr2, j2);
            if (i5 == 0) {
                j2 = c;
            } else if (c != j2) {
                xpb.d("Children enabled at different positions.");
                return 0L;
            }
            boolean z = false;
            for (int i6 = 0; i6 < m94VarArr.length; i6++) {
                boolean z2 = true;
                if (iArr3[i6] == i5) {
                    o0a o0aVar3 = o0aVarArr3[i6];
                    o0aVar3.getClass();
                    o0aVarArr2[i6] = o0aVarArr3[i6];
                    identityHashMap.put(o0aVar3, Integer.valueOf(i5));
                    z = true;
                } else if (iArr4[i6] == i5) {
                    if (o0aVarArr3[i6] != null) {
                        z2 = false;
                    }
                    g5f.p(z2);
                }
            }
            if (z) {
                arrayList.add(ez6VarArr2[i5]);
            }
            i3 = i5 + 1;
            ez6VarArr = ez6VarArr2;
            iArr2 = iArr4;
            i = 0;
        }
        int i7 = i;
        System.arraycopy(o0aVarArr2, i7, o0aVarArr, i7, length2);
        this.n = (ez6[]) arrayList.toArray(new ez6[i7]);
        this.r = new it2(arrayList, q1f.b(arrayList, new y41((byte) 16)));
        return j2;
    }

    @Override
    public final void d() {
        for (ez6 ez6Var : this.a) {
            ez6Var.d();
        }
    }

    @Override
    public final long e() {
        return this.r.e();
    }

    @Override
    public final void f(aga agaVar) {
        ez6 ez6Var = (ez6) agaVar;
        dz6 dz6Var = this.f;
        dz6Var.getClass();
        dz6Var.f(this);
    }

    @Override
    public final boolean g() {
        return this.r.g();
    }

    @Override
    public final long i(long j, r6a r6aVar) {
        ez6 ez6Var;
        ez6[] ez6VarArr = this.n;
        if (ez6VarArr.length > 0) {
            ez6Var = ez6VarArr[0];
        } else {
            ez6Var = this.a[0];
        }
        return ez6Var.i(j, r6aVar);
    }

    @Override
    public final void k() {
        for (ez6 ez6Var : this.a) {
            ez6Var.k();
        }
    }

    @Override
    public final long l(long j) {
        long l = this.n[0].l(j);
        int i = 1;
        while (true) {
            ez6[] ez6VarArr = this.n;
            if (i < ez6VarArr.length) {
                if (ez6VarArr[i].l(l) == l) {
                    i++;
                } else {
                    xpb.d("Unexpected child seekToUs result.");
                    return 0L;
                }
            } else {
                return l;
            }
        }
    }

    @Override
    public final void m(long j) {
        for (ez6 ez6Var : this.n) {
            ez6Var.m(j);
        }
    }

    @Override
    public final long o() {
        long j;
        ez6 ez6Var;
        ez6[] ez6VarArr = this.n;
        int length = ez6VarArr.length;
        long j2 = -9223372036854775807L;
        long j3 = -9223372036854775807L;
        int i = 0;
        while (i < length) {
            ez6 ez6Var2 = ez6VarArr[i];
            long o = ez6Var2.o();
            if (o != j2) {
                if (j3 == j2) {
                    ez6[] ez6VarArr2 = this.n;
                    int length2 = ez6VarArr2.length;
                    int i2 = 0;
                    while (true) {
                        j = j2;
                        if (i2 >= length2 || (ez6Var = ez6VarArr2[i2]) == ez6Var2) {
                            break;
                        } else if (ez6Var.l(o) == o) {
                            i2++;
                            j2 = j;
                        } else {
                            xpb.d("Unexpected child seekToUs result.");
                            return 0L;
                        }
                    }
                    j3 = o;
                } else {
                    j = j2;
                    if (o != j3) {
                        xpb.d("Conflicting discontinuities.");
                        return 0L;
                    }
                }
            } else {
                j = j2;
                if (j3 != j && ez6Var2.l(j3) != j3) {
                    xpb.d("Unexpected child seekToUs result.");
                    return 0L;
                }
            }
            i++;
            j2 = j;
        }
        return j3;
    }

    @Override
    public final void p(dz6 dz6Var, long j) {
        this.f = dz6Var;
        ArrayList arrayList = this.d;
        ez6[] ez6VarArr = this.a;
        Collections.addAll(arrayList, ez6VarArr);
        for (ez6 ez6Var : ez6VarArr) {
            ez6Var.p(this, j);
        }
    }

    @Override
    public final aac q() {
        aac aacVar = this.h;
        aacVar.getClass();
        return aacVar;
    }

    @Override
    public final boolean s(rg6 rg6Var) {
        ArrayList arrayList = this.d;
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                ((ez6) arrayList.get(i)).s(rg6Var);
            }
            return false;
        }
        return this.r.s(rg6Var);
    }

    @Override
    public final long t() {
        return this.r.t();
    }

    @Override
    public final void u(long j) {
        this.r.u(j);
    }
}
