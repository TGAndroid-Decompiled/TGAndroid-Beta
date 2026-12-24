package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;
public final class qa7 implements h17, g17 {
    public final h17[] a;
    public final boolean[] b;
    public final IdentityHashMap c;
    public final ArrayList d = new ArrayList();
    public final HashMap e = new HashMap();
    public g17 f;
    public tec h;
    public h17[] n;
    public st2 r;

    public qa7(mo7 mo7Var, long[] jArr, h17... h17VarArr) {
        this.a = h17VarArr;
        jv5 jv5Var = lv5.b;
        gk9 gk9Var = gk9.e;
        this.r = new st2(gk9Var, gk9Var);
        this.c = new IdentityHashMap();
        this.n = new h17[0];
        this.b = new boolean[h17VarArr.length];
        for (int i = 0; i < h17VarArr.length; i++) {
            long j = jArr[i];
            if (j != 0) {
                this.b[i] = true;
                this.a[i] = new p4c(h17VarArr[i], j);
            }
        }
    }

    @Override
    public final void a(h17 h17Var) {
        ArrayList arrayList = this.d;
        arrayList.remove(h17Var);
        if (!arrayList.isEmpty()) {
            return;
        }
        h17[] h17VarArr = this.a;
        int i = 0;
        for (h17 h17Var2 : h17VarArr) {
            i += h17Var2.s().a;
        }
        sec[] secVarArr = new sec[i];
        int i2 = 0;
        for (int i3 = 0; i3 < h17VarArr.length; i3++) {
            tec s = h17VarArr[i3].s();
            int i4 = s.a;
            int i5 = 0;
            while (i5 < i4) {
                sec a = s.a(i5);
                int i6 = a.a;
                is4[] is4VarArr = new is4[i6];
                int i7 = 0;
                while (i7 < i6) {
                    is4 is4Var = a.d[i7];
                    hs4 a2 = is4Var.a();
                    String str = is4Var.n;
                    h17[] h17VarArr2 = h17VarArr;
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
                    h17VarArr = h17VarArr2;
                }
                h17[] h17VarArr3 = h17VarArr;
                sec secVar = new sec(i3 + ":" + a.b, is4VarArr);
                this.e.put(secVar, a);
                secVarArr[i2] = secVar;
                i5++;
                i2++;
                h17VarArr = h17VarArr3;
            }
        }
        this.h = new tec(secVarArr);
        g17 g17Var = this.f;
        g17Var.getClass();
        g17Var.a(this);
    }

    @Override
    public final long c(aa4[] aa4VarArr, boolean[] zArr, t3a[] t3aVarArr, boolean[] zArr2, long j) {
        IdentityHashMap identityHashMap;
        t3a t3aVar;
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
            t3a t3aVar2 = t3aVarArr[i2];
            if (t3aVar2 == null) {
                num = null;
            } else {
                num = (Integer) identityHashMap.get(t3aVar2);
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
        t3a[] t3aVarArr2 = new t3a[length2];
        t3a[] t3aVarArr3 = new t3a[aa4VarArr.length];
        aa4[] aa4VarArr2 = new aa4[aa4VarArr.length];
        h17[] h17VarArr = this.a;
        ArrayList arrayList = new ArrayList(h17VarArr.length);
        long j2 = j;
        int i3 = 0;
        while (i3 < h17VarArr.length) {
            int i4 = i;
            while (i4 < aa4VarArr.length) {
                if (iArr2[i4] == i3) {
                    t3aVar = t3aVarArr[i4];
                } else {
                    t3aVar = null;
                }
                t3aVarArr3[i4] = t3aVar;
                if (iArr3[i4] == i3) {
                    aa4 aa4Var2 = aa4VarArr[i4];
                    aa4Var2.getClass();
                    iArr = iArr2;
                    sec secVar = (sec) this.e.get(aa4Var2.c());
                    secVar.getClass();
                    aa4VarArr2[i4] = new pa7(aa4Var2, secVar);
                } else {
                    iArr = iArr2;
                    aa4VarArr2[i4] = null;
                }
                i4++;
                iArr2 = iArr;
            }
            int[] iArr4 = iArr2;
            h17[] h17VarArr2 = h17VarArr;
            int i5 = i3;
            long c = h17VarArr2[i3].c(aa4VarArr2, zArr, t3aVarArr3, zArr2, j2);
            if (i5 == 0) {
                j2 = c;
            } else if (c != j2) {
                cub.b("Children enabled at different positions.");
                return 0L;
            }
            boolean z = false;
            for (int i6 = 0; i6 < aa4VarArr.length; i6++) {
                boolean z2 = true;
                if (iArr3[i6] == i5) {
                    t3a t3aVar3 = t3aVarArr3[i6];
                    t3aVar3.getClass();
                    t3aVarArr2[i6] = t3aVarArr3[i6];
                    identityHashMap.put(t3aVar3, Integer.valueOf(i5));
                    z = true;
                } else if (iArr4[i6] == i5) {
                    if (t3aVarArr3[i6] != null) {
                        z2 = false;
                    }
                    vaf.p(z2);
                }
            }
            if (z) {
                arrayList.add(h17VarArr2[i5]);
            }
            i3 = i5 + 1;
            h17VarArr = h17VarArr2;
            iArr2 = iArr4;
            i = 0;
        }
        int i7 = i;
        System.arraycopy(t3aVarArr2, i7, t3aVarArr, i7, length2);
        this.n = (h17[]) arrayList.toArray(new h17[i7]);
        this.r = new st2(arrayList, f7f.b(arrayList, new v41((byte) 16)));
        return j2;
    }

    @Override
    public final void e() {
        for (h17 h17Var : this.a) {
            h17Var.e();
        }
    }

    @Override
    public final void f(hja hjaVar) {
        h17 h17Var = (h17) hjaVar;
        g17 g17Var = this.f;
        g17Var.getClass();
        g17Var.f(this);
    }

    @Override
    public final boolean g() {
        return this.r.g();
    }

    @Override
    public final long h() {
        return this.r.h();
    }

    @Override
    public final long i(long j, w9a w9aVar) {
        h17 h17Var;
        h17[] h17VarArr = this.n;
        if (h17VarArr.length > 0) {
            h17Var = h17VarArr[0];
        } else {
            h17Var = this.a[0];
        }
        return h17Var.i(j, w9aVar);
    }

    @Override
    public final void k() {
        for (h17 h17Var : this.a) {
            h17Var.k();
        }
    }

    @Override
    public final long l(long j) {
        long l = this.n[0].l(j);
        int i = 1;
        while (true) {
            h17[] h17VarArr = this.n;
            if (i < h17VarArr.length) {
                if (h17VarArr[i].l(l) == l) {
                    i++;
                } else {
                    cub.b("Unexpected child seekToUs result.");
                    return 0L;
                }
            } else {
                return l;
            }
        }
    }

    @Override
    public final void n(long j) {
        for (h17 h17Var : this.n) {
            h17Var.n(j);
        }
    }

    @Override
    public final long p() {
        long j;
        h17 h17Var;
        h17[] h17VarArr = this.n;
        int length = h17VarArr.length;
        long j2 = -9223372036854775807L;
        long j3 = -9223372036854775807L;
        int i = 0;
        while (i < length) {
            h17 h17Var2 = h17VarArr[i];
            long p = h17Var2.p();
            if (p != j2) {
                if (j3 == j2) {
                    h17[] h17VarArr2 = this.n;
                    int length2 = h17VarArr2.length;
                    int i2 = 0;
                    while (true) {
                        j = j2;
                        if (i2 >= length2 || (h17Var = h17VarArr2[i2]) == h17Var2) {
                            break;
                        } else if (h17Var.l(p) == p) {
                            i2++;
                            j2 = j;
                        } else {
                            cub.b("Unexpected child seekToUs result.");
                            return 0L;
                        }
                    }
                    j3 = p;
                } else {
                    j = j2;
                    if (p != j3) {
                        cub.b("Conflicting discontinuities.");
                        return 0L;
                    }
                }
            } else {
                j = j2;
                if (j3 != j && h17Var2.l(j3) != j3) {
                    cub.b("Unexpected child seekToUs result.");
                    return 0L;
                }
            }
            i++;
            j2 = j;
        }
        return j3;
    }

    @Override
    public final void q(g17 g17Var, long j) {
        this.f = g17Var;
        ArrayList arrayList = this.d;
        h17[] h17VarArr = this.a;
        Collections.addAll(arrayList, h17VarArr);
        for (h17 h17Var : h17VarArr) {
            h17Var.q(this, j);
        }
    }

    @Override
    public final tec s() {
        tec tecVar = this.h;
        tecVar.getClass();
        return tecVar;
    }

    @Override
    public final boolean t(ei6 ei6Var) {
        ArrayList arrayList = this.d;
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                ((h17) arrayList.get(i)).t(ei6Var);
            }
            return false;
        }
        return this.r.t(ei6Var);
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
