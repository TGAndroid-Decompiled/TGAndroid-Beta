package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;
public final class cg7 implements u67, t67 {
    public final u67[] a;
    public final boolean[] b;
    public final IdentityHashMap c;
    public final ArrayList d = new ArrayList();
    public final HashMap e = new HashMap();
    public t67 f;
    public ilc h;
    public u67[] n;
    public aw2 r;

    public cg7(fo2 fo2Var, long[] jArr, u67... u67VarArr) {
        this.a = u67VarArr;
        zv4 zv4Var = x06.b;
        zp9 zp9Var = zp9.e;
        this.r = new aw2(zp9Var, zp9Var);
        this.c = new IdentityHashMap();
        this.n = new u67[0];
        this.b = new boolean[u67VarArr.length];
        for (int i = 0; i < u67VarArr.length; i++) {
            long j = jArr[i];
            if (j != 0) {
                this.b[i] = true;
                this.a[i] = new bbc(u67VarArr[i], j);
            }
        }
    }

    @Override
    public final void R(zpa zpaVar) {
        u67 u67Var = (u67) zpaVar;
        t67 t67Var = this.f;
        t67Var.getClass();
        t67Var.R(this);
    }

    @Override
    public final long b(long j) {
        boolean z;
        u67[] u67VarArr = this.a;
        int length = u67VarArr.length;
        boolean z2 = true;
        for (int i = 0; i < length; i++) {
            if (u67VarArr[i].b(j) == j) {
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
    public final long d(le4[] le4VarArr, boolean[] zArr, caa[] caaVarArr, boolean[] zArr2, long j) {
        IdentityHashMap identityHashMap;
        caa caaVar;
        int[] iArr;
        Integer num;
        int intValue;
        int[] iArr2 = new int[le4VarArr.length];
        int[] iArr3 = new int[le4VarArr.length];
        int i = 0;
        int i2 = 0;
        while (true) {
            int length = le4VarArr.length;
            identityHashMap = this.c;
            if (i2 >= length) {
                break;
            }
            caa caaVar2 = caaVarArr[i2];
            if (caaVar2 == null) {
                num = null;
            } else {
                num = (Integer) identityHashMap.get(caaVar2);
            }
            if (num == null) {
                intValue = -1;
            } else {
                intValue = num.intValue();
            }
            iArr2[i2] = intValue;
            le4 le4Var = le4VarArr[i2];
            if (le4Var != null) {
                String str = le4Var.c().b;
                iArr3[i2] = Integer.parseInt(str.substring(0, str.indexOf(":")));
            } else {
                iArr3[i2] = -1;
            }
            i2++;
        }
        identityHashMap.clear();
        int length2 = le4VarArr.length;
        caa[] caaVarArr2 = new caa[length2];
        caa[] caaVarArr3 = new caa[le4VarArr.length];
        le4[] le4VarArr2 = new le4[le4VarArr.length];
        u67[] u67VarArr = this.a;
        ArrayList arrayList = new ArrayList(u67VarArr.length);
        long j2 = j;
        int i3 = 0;
        while (i3 < u67VarArr.length) {
            int i4 = i;
            while (i4 < le4VarArr.length) {
                if (iArr2[i4] == i3) {
                    caaVar = caaVarArr[i4];
                } else {
                    caaVar = null;
                }
                caaVarArr3[i4] = caaVar;
                if (iArr3[i4] == i3) {
                    le4 le4Var2 = le4VarArr[i4];
                    le4Var2.getClass();
                    iArr = iArr2;
                    hlc hlcVar = (hlc) this.e.get(le4Var2.c());
                    hlcVar.getClass();
                    le4VarArr2[i4] = new bg7(le4Var2, hlcVar);
                } else {
                    iArr = iArr2;
                    le4VarArr2[i4] = null;
                }
                i4++;
                iArr2 = iArr;
            }
            int[] iArr4 = iArr2;
            u67[] u67VarArr2 = u67VarArr;
            int i5 = i3;
            long d = u67VarArr2[i3].d(le4VarArr2, zArr, caaVarArr3, zArr2, j2);
            if (i5 == 0) {
                j2 = d;
            } else if (d != j2) {
                qac.g("Children enabled at different positions.");
                return 0L;
            }
            boolean z = false;
            for (int i6 = 0; i6 < le4VarArr.length; i6++) {
                boolean z2 = true;
                if (iArr3[i6] == i5) {
                    caa caaVar3 = caaVarArr3[i6];
                    caaVar3.getClass();
                    caaVarArr2[i6] = caaVarArr3[i6];
                    identityHashMap.put(caaVar3, Integer.valueOf(i5));
                    z = true;
                } else if (iArr4[i6] == i5) {
                    if (caaVarArr3[i6] != null) {
                        z2 = false;
                    }
                    tjf.q(z2);
                }
            }
            if (z) {
                arrayList.add(u67VarArr2[i5]);
            }
            i3 = i5 + 1;
            u67VarArr = u67VarArr2;
            iArr2 = iArr4;
            i = 0;
        }
        int i7 = i;
        System.arraycopy(caaVarArr2, i7, caaVarArr, i7, length2);
        this.n = (u67[]) arrayList.toArray(new u67[i7]);
        this.r = new aw2(arrayList, uff.b(arrayList, new n61((byte) 16)));
        return j2;
    }

    @Override
    public final void e() {
        for (u67 u67Var : this.a) {
            u67Var.e();
        }
    }

    @Override
    public final boolean f() {
        return this.r.f();
    }

    @Override
    public final long h() {
        return this.r.h();
    }

    @Override
    public final long i(long j, jga jgaVar) {
        u67 u67Var;
        u67[] u67VarArr = this.n;
        if (u67VarArr.length > 0) {
            u67Var = u67VarArr[0];
        } else {
            u67Var = this.a[0];
        }
        return u67Var.i(j, jgaVar);
    }

    @Override
    public final void k() {
        for (u67 u67Var : this.a) {
            u67Var.k();
        }
    }

    @Override
    public final long m(long j) {
        long m = this.n[0].m(j);
        int i = 1;
        while (true) {
            u67[] u67VarArr = this.n;
            if (i < u67VarArr.length) {
                if (u67VarArr[i].m(m) == m) {
                    i++;
                } else {
                    qac.g("Unexpected child seekToUs result.");
                    return 0L;
                }
            } else {
                return m;
            }
        }
    }

    @Override
    public final void n(long j) {
        for (u67 u67Var : this.n) {
            u67Var.n(j);
        }
    }

    @Override
    public final long p() {
        long j;
        u67 u67Var;
        u67[] u67VarArr = this.n;
        int length = u67VarArr.length;
        long j2 = -9223372036854775807L;
        long j3 = -9223372036854775807L;
        int i = 0;
        while (i < length) {
            u67 u67Var2 = u67VarArr[i];
            long p = u67Var2.p();
            if (p != j2) {
                if (j3 == j2) {
                    u67[] u67VarArr2 = this.n;
                    int length2 = u67VarArr2.length;
                    int i2 = 0;
                    while (true) {
                        j = j2;
                        if (i2 >= length2 || (u67Var = u67VarArr2[i2]) == u67Var2) {
                            break;
                        } else if (u67Var.m(p) == p) {
                            i2++;
                            j2 = j;
                        } else {
                            qac.g("Unexpected child seekToUs result.");
                            return 0L;
                        }
                    }
                    j3 = p;
                } else {
                    j = j2;
                    if (p != j3) {
                        qac.g("Conflicting discontinuities.");
                        return 0L;
                    }
                }
            } else {
                j = j2;
                if (j3 != j && u67Var2.m(j3) != j3) {
                    qac.g("Unexpected child seekToUs result.");
                    return 0L;
                }
            }
            i++;
            j2 = j;
        }
        return j3;
    }

    @Override
    public final void q(t67 t67Var, long j) {
        this.f = t67Var;
        ArrayList arrayList = this.d;
        u67[] u67VarArr = this.a;
        Collections.addAll(arrayList, u67VarArr);
        for (u67 u67Var : u67VarArr) {
            u67Var.q(this, j);
        }
    }

    @Override
    public final void r(u67 u67Var) {
        ArrayList arrayList = this.d;
        arrayList.remove(u67Var);
        if (!arrayList.isEmpty()) {
            return;
        }
        u67[] u67VarArr = this.a;
        int i = 0;
        for (u67 u67Var2 : u67VarArr) {
            i += u67Var2.s().a;
        }
        hlc[] hlcVarArr = new hlc[i];
        int i2 = 0;
        for (int i3 = 0; i3 < u67VarArr.length; i3++) {
            ilc s = u67VarArr[i3].s();
            int i4 = s.a;
            int i5 = 0;
            while (i5 < i4) {
                hlc a = s.a(i5);
                int i6 = a.a;
                gx4[] gx4VarArr = new gx4[i6];
                int i7 = 0;
                while (i7 < i6) {
                    gx4 gx4Var = a.d[i7];
                    fx4 a2 = gx4Var.a();
                    String str = gx4Var.n;
                    u67[] u67VarArr2 = u67VarArr;
                    StringBuilder sb = new StringBuilder();
                    sb.append(i3);
                    sb.append(":");
                    String str2 = gx4Var.a;
                    if (str2 == null) {
                        str2 = "";
                    }
                    sb.append(str2);
                    a2.a = sb.toString();
                    if (str != null) {
                        a2.m = i3 + ":" + str;
                    }
                    gx4VarArr[i7] = new gx4(a2);
                    i7++;
                    u67VarArr = u67VarArr2;
                }
                u67[] u67VarArr3 = u67VarArr;
                hlc hlcVar = new hlc(i3 + ":" + a.b, gx4VarArr);
                this.e.put(hlcVar, a);
                hlcVarArr[i2] = hlcVar;
                i5++;
                i2++;
                u67VarArr = u67VarArr3;
            }
        }
        this.h = new ilc(hlcVarArr);
        t67 t67Var = this.f;
        t67Var.getClass();
        t67Var.r(this);
    }

    @Override
    public final ilc s() {
        ilc ilcVar = this.h;
        ilcVar.getClass();
        return ilcVar;
    }

    @Override
    public final boolean t(co6 co6Var) {
        ArrayList arrayList = this.d;
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                ((u67) arrayList.get(i)).t(co6Var);
            }
            return false;
        }
        return this.r.t(co6Var);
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
