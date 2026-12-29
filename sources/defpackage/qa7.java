package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;
public final class qa7 implements m17, l17 {
    public final m17[] a;
    public final boolean[] b;
    public final IdentityHashMap c;
    public final ArrayList d = new ArrayList();
    public final HashMap e = new HashMap();
    public l17 f;
    public b0f h;
    public m17[] n;
    public gt2 r;

    public qa7(lo7 lo7Var, long[] jArr, m17... m17VarArr) {
        this.a = m17VarArr;
        yr4 yr4Var = fv5.b;
        gj9 gj9Var = gj9.e;
        this.r = new gt2(gj9Var, gj9Var);
        this.c = new IdentityHashMap();
        this.n = new m17[0];
        this.b = new boolean[m17VarArr.length];
        for (int i = 0; i < m17VarArr.length; i++) {
            long j = jArr[i];
            if (j != 0) {
                this.b[i] = true;
                this.a[i] = new tpe(m17VarArr[i], j);
            }
        }
    }

    @Override
    public final long b(long j) {
        boolean z;
        m17[] m17VarArr = this.a;
        int length = m17VarArr.length;
        boolean z2 = true;
        for (int i = 0; i < length; i++) {
            if (m17VarArr[i].b(j) == j) {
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
    public final void d(m17 m17Var) {
        ArrayList arrayList = this.d;
        arrayList.remove(m17Var);
        if (!arrayList.isEmpty()) {
            return;
        }
        m17[] m17VarArr = this.a;
        int i = 0;
        for (m17 m17Var2 : m17VarArr) {
            i += m17Var2.s().a;
        }
        a0f[] a0fVarArr = new a0f[i];
        int i2 = 0;
        for (int i3 = 0; i3 < m17VarArr.length; i3++) {
            b0f s = m17VarArr[i3].s();
            int i4 = s.a;
            int i5 = 0;
            while (i5 < i4) {
                a0f a = s.a(i5);
                int i6 = a.a;
                et4[] et4VarArr = new et4[i6];
                int i7 = 0;
                while (i7 < i6) {
                    et4 et4Var = a.d[i7];
                    dt4 a2 = et4Var.a();
                    String str = et4Var.n;
                    m17[] m17VarArr2 = m17VarArr;
                    StringBuilder sb = new StringBuilder();
                    sb.append(i3);
                    sb.append(":");
                    String str2 = et4Var.a;
                    if (str2 == null) {
                        str2 = "";
                    }
                    sb.append(str2);
                    a2.a = sb.toString();
                    if (str != null) {
                        a2.m = i3 + ":" + str;
                    }
                    et4VarArr[i7] = new et4(a2);
                    i7++;
                    m17VarArr = m17VarArr2;
                }
                m17[] m17VarArr3 = m17VarArr;
                a0f a0fVar = new a0f(i3 + ":" + a.b, et4VarArr);
                this.e.put(a0fVar, a);
                a0fVarArr[i2] = a0fVar;
                i5++;
                i2++;
                m17VarArr = m17VarArr3;
            }
        }
        this.h = new b0f(a0fVarArr);
        l17 l17Var = this.f;
        l17Var.getClass();
        l17Var.d(this);
    }

    @Override
    public final boolean f() {
        return this.r.f();
    }

    @Override
    public final long g(sa4[] sa4VarArr, boolean[] zArr, y2a[] y2aVarArr, boolean[] zArr2, long j) {
        IdentityHashMap identityHashMap;
        y2a y2aVar;
        int[] iArr;
        Integer num;
        int intValue;
        int[] iArr2 = new int[sa4VarArr.length];
        int[] iArr3 = new int[sa4VarArr.length];
        int i = 0;
        int i2 = 0;
        while (true) {
            int length = sa4VarArr.length;
            identityHashMap = this.c;
            if (i2 >= length) {
                break;
            }
            y2a y2aVar2 = y2aVarArr[i2];
            if (y2aVar2 == null) {
                num = null;
            } else {
                num = (Integer) identityHashMap.get(y2aVar2);
            }
            if (num == null) {
                intValue = -1;
            } else {
                intValue = num.intValue();
            }
            iArr2[i2] = intValue;
            sa4 sa4Var = sa4VarArr[i2];
            if (sa4Var != null) {
                String str = sa4Var.c().b;
                iArr3[i2] = Integer.parseInt(str.substring(0, str.indexOf(":")));
            } else {
                iArr3[i2] = -1;
            }
            i2++;
        }
        identityHashMap.clear();
        int length2 = sa4VarArr.length;
        y2a[] y2aVarArr2 = new y2a[length2];
        y2a[] y2aVarArr3 = new y2a[sa4VarArr.length];
        sa4[] sa4VarArr2 = new sa4[sa4VarArr.length];
        m17[] m17VarArr = this.a;
        ArrayList arrayList = new ArrayList(m17VarArr.length);
        long j2 = j;
        int i3 = 0;
        while (i3 < m17VarArr.length) {
            int i4 = i;
            while (i4 < sa4VarArr.length) {
                if (iArr2[i4] == i3) {
                    y2aVar = y2aVarArr[i4];
                } else {
                    y2aVar = null;
                }
                y2aVarArr3[i4] = y2aVar;
                if (iArr3[i4] == i3) {
                    sa4 sa4Var2 = sa4VarArr[i4];
                    sa4Var2.getClass();
                    iArr = iArr2;
                    a0f a0fVar = (a0f) this.e.get(sa4Var2.c());
                    a0fVar.getClass();
                    sa4VarArr2[i4] = new pa7(sa4Var2, a0fVar);
                } else {
                    iArr = iArr2;
                    sa4VarArr2[i4] = null;
                }
                i4++;
                iArr2 = iArr;
            }
            int[] iArr4 = iArr2;
            m17[] m17VarArr2 = m17VarArr;
            int i5 = i3;
            long g = m17VarArr2[i3].g(sa4VarArr2, zArr, y2aVarArr3, zArr2, j2);
            if (i5 == 0) {
                j2 = g;
            } else if (g != j2) {
                rfe.b("Children enabled at different positions.");
                return 0L;
            }
            boolean z = false;
            for (int i6 = 0; i6 < sa4VarArr.length; i6++) {
                boolean z2 = true;
                if (iArr3[i6] == i5) {
                    y2a y2aVar3 = y2aVarArr3[i6];
                    y2aVar3.getClass();
                    y2aVarArr2[i6] = y2aVarArr3[i6];
                    identityHashMap.put(y2aVar3, Integer.valueOf(i5));
                    z = true;
                } else if (iArr4[i6] == i5) {
                    if (y2aVarArr3[i6] != null) {
                        z2 = false;
                    }
                    wyh.q(z2);
                }
            }
            if (z) {
                arrayList.add(m17VarArr2[i5]);
            }
            i3 = i5 + 1;
            m17VarArr = m17VarArr2;
            iArr2 = iArr4;
            i = 0;
        }
        int i7 = i;
        System.arraycopy(y2aVarArr2, i7, y2aVarArr, i7, length2);
        this.n = (m17[]) arrayList.toArray(new m17[i7]);
        this.r = new gt2(arrayList, suh.b(arrayList, new h51((byte) 16)));
        return j2;
    }

    @Override
    public final void h() {
        for (m17 m17Var : this.a) {
            m17Var.h();
        }
    }

    @Override
    public final long j() {
        return this.r.j();
    }

    @Override
    public final long k(long j, c9a c9aVar) {
        m17 m17Var;
        m17[] m17VarArr = this.n;
        if (m17VarArr.length > 0) {
            m17Var = m17VarArr[0];
        } else {
            m17Var = this.a[0];
        }
        return m17Var.k(j, c9aVar);
    }

    @Override
    public final void l() {
        for (m17 m17Var : this.a) {
            m17Var.l();
        }
    }

    @Override
    public final long m(long j) {
        long m = this.n[0].m(j);
        int i = 1;
        while (true) {
            m17[] m17VarArr = this.n;
            if (i < m17VarArr.length) {
                if (m17VarArr[i].m(m) == m) {
                    i++;
                } else {
                    rfe.b("Unexpected child seekToUs result.");
                    return 0L;
                }
            } else {
                return m;
            }
        }
    }

    @Override
    public final void n(long j) {
        for (m17 m17Var : this.n) {
            m17Var.n(j);
        }
    }

    @Override
    public final void p(iia iiaVar) {
        m17 m17Var = (m17) iiaVar;
        l17 l17Var = this.f;
        l17Var.getClass();
        l17Var.p(this);
    }

    @Override
    public final long q() {
        long j;
        m17 m17Var;
        m17[] m17VarArr = this.n;
        int length = m17VarArr.length;
        long j2 = -9223372036854775807L;
        long j3 = -9223372036854775807L;
        int i = 0;
        while (i < length) {
            m17 m17Var2 = m17VarArr[i];
            long q = m17Var2.q();
            if (q != j2) {
                if (j3 == j2) {
                    m17[] m17VarArr2 = this.n;
                    int length2 = m17VarArr2.length;
                    int i2 = 0;
                    while (true) {
                        j = j2;
                        if (i2 >= length2 || (m17Var = m17VarArr2[i2]) == m17Var2) {
                            break;
                        } else if (m17Var.m(q) == q) {
                            i2++;
                            j2 = j;
                        } else {
                            rfe.b("Unexpected child seekToUs result.");
                            return 0L;
                        }
                    }
                    j3 = q;
                } else {
                    j = j2;
                    if (q != j3) {
                        rfe.b("Conflicting discontinuities.");
                        return 0L;
                    }
                }
            } else {
                j = j2;
                if (j3 != j && m17Var2.m(j3) != j3) {
                    rfe.b("Unexpected child seekToUs result.");
                    return 0L;
                }
            }
            i++;
            j2 = j;
        }
        return j3;
    }

    @Override
    public final void r(l17 l17Var, long j) {
        this.f = l17Var;
        ArrayList arrayList = this.d;
        m17[] m17VarArr = this.a;
        Collections.addAll(arrayList, m17VarArr);
        for (m17 m17Var : m17VarArr) {
            m17Var.r(this, j);
        }
    }

    @Override
    public final b0f s() {
        b0f b0fVar = this.h;
        b0fVar.getClass();
        return b0fVar;
    }

    @Override
    public final boolean t(wh6 wh6Var) {
        ArrayList arrayList = this.d;
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                ((m17) arrayList.get(i)).t(wh6Var);
            }
            return false;
        }
        return this.r.t(wh6Var);
    }

    @Override
    public final long u() {
        return this.r.u();
    }

    @Override
    public final void v(long j) {
        this.r.v(j);
    }
}
