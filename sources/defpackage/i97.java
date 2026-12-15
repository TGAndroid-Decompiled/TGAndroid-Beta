package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;
public final class i97 implements zz6, yz6 {
    public final zz6[] a;
    public final boolean[] b;
    public final IdentityHashMap c;
    public final ArrayList d = new ArrayList();
    public final HashMap e = new HashMap();
    public yz6 f;
    public tbc h;
    public zz6[] n;
    public ut2 r;

    public i97(en7 en7Var, long[] jArr, zz6... zz6VarArr) {
        this.a = zz6VarArr;
        uu5 uu5Var = wu5.b;
        fi9 fi9Var = fi9.e;
        this.r = new ut2(fi9Var, fi9Var);
        this.c = new IdentityHashMap();
        this.n = new zz6[0];
        this.b = new boolean[zz6VarArr.length];
        for (int i = 0; i < zz6VarArr.length; i++) {
            long j = jArr[i];
            if (j != 0) {
                this.b[i] = true;
                this.a[i] = new r1c(zz6VarArr[i], j);
            }
        }
    }

    @Override
    public final void a(zz6 zz6Var) {
        ArrayList arrayList = this.d;
        arrayList.remove(zz6Var);
        if (!arrayList.isEmpty()) {
            return;
        }
        zz6[] zz6VarArr = this.a;
        int i = 0;
        for (zz6 zz6Var2 : zz6VarArr) {
            i += zz6Var2.s().a;
        }
        sbc[] sbcVarArr = new sbc[i];
        int i2 = 0;
        for (int i3 = 0; i3 < zz6VarArr.length; i3++) {
            tbc s = zz6VarArr[i3].s();
            int i4 = s.a;
            int i5 = 0;
            while (i5 < i4) {
                sbc a = s.a(i5);
                int i6 = a.a;
                fs4[] fs4VarArr = new fs4[i6];
                int i7 = 0;
                while (i7 < i6) {
                    fs4 fs4Var = a.d[i7];
                    es4 a2 = fs4Var.a();
                    String str = fs4Var.n;
                    zz6[] zz6VarArr2 = zz6VarArr;
                    StringBuilder sb = new StringBuilder();
                    sb.append(i3);
                    sb.append(":");
                    String str2 = fs4Var.a;
                    if (str2 == null) {
                        str2 = "";
                    }
                    sb.append(str2);
                    a2.a = sb.toString();
                    if (str != null) {
                        a2.m = i3 + ":" + str;
                    }
                    fs4VarArr[i7] = new fs4(a2);
                    i7++;
                    zz6VarArr = zz6VarArr2;
                }
                zz6[] zz6VarArr3 = zz6VarArr;
                sbc sbcVar = new sbc(i3 + ":" + a.b, fs4VarArr);
                this.e.put(sbcVar, a);
                sbcVarArr[i2] = sbcVar;
                i5++;
                i2++;
                zz6VarArr = zz6VarArr3;
            }
        }
        this.h = new tbc(sbcVarArr);
        yz6 yz6Var = this.f;
        yz6Var.getClass();
        yz6Var.a(this);
    }

    @Override
    public final void c(fha fhaVar) {
        zz6 zz6Var = (zz6) fhaVar;
        yz6 yz6Var = this.f;
        yz6Var.getClass();
        yz6Var.c(this);
    }

    @Override
    public final boolean d() {
        return this.r.d();
    }

    @Override
    public final long e(aa4[] aa4VarArr, boolean[] zArr, u1a[] u1aVarArr, boolean[] zArr2, long j) {
        IdentityHashMap identityHashMap;
        u1a u1aVar;
        int[] iArr;
        Integer num;
        int intValue;
        int[] iArr2 = new int[aa4VarArr.length];
        int[] iArr3 = new int[aa4VarArr.length];
        int i = 0;
        int i2 = 0;
        while (true) {
            int length = aa4VarArr.length;
            identityHashMap = this.c;
            if (i2 >= length) {
                break;
            }
            u1a u1aVar2 = u1aVarArr[i2];
            if (u1aVar2 == null) {
                num = null;
            } else {
                num = (Integer) identityHashMap.get(u1aVar2);
            }
            if (num == null) {
                intValue = -1;
            } else {
                intValue = num.intValue();
            }
            iArr2[i2] = intValue;
            aa4 aa4Var = aa4VarArr[i2];
            if (aa4Var != null) {
                String str = aa4Var.c().b;
                iArr3[i2] = Integer.parseInt(str.substring(0, str.indexOf(":")));
            } else {
                iArr3[i2] = -1;
            }
            i2++;
        }
        identityHashMap.clear();
        int length2 = aa4VarArr.length;
        u1a[] u1aVarArr2 = new u1a[length2];
        u1a[] u1aVarArr3 = new u1a[aa4VarArr.length];
        aa4[] aa4VarArr2 = new aa4[aa4VarArr.length];
        zz6[] zz6VarArr = this.a;
        ArrayList arrayList = new ArrayList(zz6VarArr.length);
        long j2 = j;
        int i3 = 0;
        while (i3 < zz6VarArr.length) {
            int i4 = i;
            while (i4 < aa4VarArr.length) {
                if (iArr2[i4] == i3) {
                    u1aVar = u1aVarArr[i4];
                } else {
                    u1aVar = null;
                }
                u1aVarArr3[i4] = u1aVar;
                if (iArr3[i4] == i3) {
                    aa4 aa4Var2 = aa4VarArr[i4];
                    aa4Var2.getClass();
                    iArr = iArr2;
                    sbc sbcVar = (sbc) this.e.get(aa4Var2.c());
                    sbcVar.getClass();
                    aa4VarArr2[i4] = new h97(aa4Var2, sbcVar);
                } else {
                    iArr = iArr2;
                    aa4VarArr2[i4] = null;
                }
                i4++;
                iArr2 = iArr;
            }
            int[] iArr4 = iArr2;
            zz6[] zz6VarArr2 = zz6VarArr;
            int i5 = i3;
            long e = zz6VarArr2[i3].e(aa4VarArr2, zArr, u1aVarArr3, zArr2, j2);
            if (i5 == 0) {
                j2 = e;
            } else if (e != j2) {
                irb.b("Children enabled at different positions.");
                return 0L;
            }
            boolean z = false;
            for (int i6 = 0; i6 < aa4VarArr.length; i6++) {
                boolean z2 = true;
                if (iArr3[i6] == i5) {
                    u1a u1aVar3 = u1aVarArr3[i6];
                    u1aVar3.getClass();
                    u1aVarArr2[i6] = u1aVarArr3[i6];
                    identityHashMap.put(u1aVar3, Integer.valueOf(i5));
                    z = true;
                } else if (iArr4[i6] == i5) {
                    if (u1aVarArr3[i6] != null) {
                        z2 = false;
                    }
                    a7f.p(z2);
                }
            }
            if (z) {
                arrayList.add(zz6VarArr2[i5]);
            }
            i3 = i5 + 1;
            zz6VarArr = zz6VarArr2;
            iArr2 = iArr4;
            i = 0;
        }
        int i7 = i;
        System.arraycopy(u1aVarArr2, i7, u1aVarArr, i7, length2);
        this.n = (zz6[]) arrayList.toArray(new zz6[i7]);
        this.r = new ut2(arrayList, o3f.b(arrayList, new y41((byte) 16)));
        return j2;
    }

    @Override
    public final void f() {
        for (zz6 zz6Var : this.a) {
            zz6Var.f();
        }
    }

    @Override
    public final long g() {
        return this.r.g();
    }

    @Override
    public final long h(long j, v7a v7aVar) {
        zz6 zz6Var;
        zz6[] zz6VarArr = this.n;
        if (zz6VarArr.length > 0) {
            zz6Var = zz6VarArr[0];
        } else {
            zz6Var = this.a[0];
        }
        return zz6Var.h(j, v7aVar);
    }

    @Override
    public final void k() {
        for (zz6 zz6Var : this.a) {
            zz6Var.k();
        }
    }

    @Override
    public final long m(long j) {
        long m = this.n[0].m(j);
        int i = 1;
        while (true) {
            zz6[] zz6VarArr = this.n;
            if (i < zz6VarArr.length) {
                if (zz6VarArr[i].m(m) == m) {
                    i++;
                } else {
                    irb.b("Unexpected child seekToUs result.");
                    return 0L;
                }
            } else {
                return m;
            }
        }
    }

    @Override
    public final void n(long j) {
        for (zz6 zz6Var : this.n) {
            zz6Var.n(j);
        }
    }

    @Override
    public final long p() {
        long j;
        zz6 zz6Var;
        zz6[] zz6VarArr = this.n;
        int length = zz6VarArr.length;
        long j2 = -9223372036854775807L;
        long j3 = -9223372036854775807L;
        int i = 0;
        while (i < length) {
            zz6 zz6Var2 = zz6VarArr[i];
            long p = zz6Var2.p();
            if (p != j2) {
                if (j3 == j2) {
                    zz6[] zz6VarArr2 = this.n;
                    int length2 = zz6VarArr2.length;
                    int i2 = 0;
                    while (true) {
                        j = j2;
                        if (i2 >= length2 || (zz6Var = zz6VarArr2[i2]) == zz6Var2) {
                            break;
                        } else if (zz6Var.m(p) == p) {
                            i2++;
                            j2 = j;
                        } else {
                            irb.b("Unexpected child seekToUs result.");
                            return 0L;
                        }
                    }
                    j3 = p;
                } else {
                    j = j2;
                    if (p != j3) {
                        irb.b("Conflicting discontinuities.");
                        return 0L;
                    }
                }
            } else {
                j = j2;
                if (j3 != j && zz6Var2.m(j3) != j3) {
                    irb.b("Unexpected child seekToUs result.");
                    return 0L;
                }
            }
            i++;
            j2 = j;
        }
        return j3;
    }

    @Override
    public final void q(yz6 yz6Var, long j) {
        this.f = yz6Var;
        ArrayList arrayList = this.d;
        zz6[] zz6VarArr = this.a;
        Collections.addAll(arrayList, zz6VarArr);
        for (zz6 zz6Var : zz6VarArr) {
            zz6Var.q(this, j);
        }
    }

    @Override
    public final tbc s() {
        tbc tbcVar = this.h;
        tbcVar.getClass();
        return tbcVar;
    }

    @Override
    public final boolean u(nh6 nh6Var) {
        ArrayList arrayList = this.d;
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                ((zz6) arrayList.get(i)).u(nh6Var);
            }
            return false;
        }
        return this.r.u(nh6Var);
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
