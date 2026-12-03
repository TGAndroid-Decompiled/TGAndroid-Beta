package defpackage;

import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public final class hcc implements fa4 {
    public final byte a;
    public final int b;
    public final List c;
    public final d38 d;
    public final SparseIntArray e;
    public final md f;
    public final mkb g;
    public final SparseArray h;
    public final SparseBooleanArray i;
    public final SparseBooleanArray j;
    public final a39 k;
    public wm4 l;
    public ha4 m;
    public int n;
    public boolean o;
    public boolean p;
    public boolean q;
    public kcc r;
    public int s;
    public int t;

    public hcc(int i, int i2, mkb mkbVar, ryb rybVar, md mdVar) {
        this.f = mdVar;
        this.a = i;
        this.b = i2;
        this.g = mkbVar;
        if (i != 1 && i != 2) {
            ArrayList arrayList = new ArrayList();
            this.c = arrayList;
            arrayList.add(rybVar);
        } else {
            this.c = Collections.singletonList(rybVar);
        }
        this.d = new d38(0, new byte[9400]);
        SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
        this.i = sparseBooleanArray;
        this.j = new SparseBooleanArray();
        SparseArray sparseArray = new SparseArray();
        this.h = sparseArray;
        this.e = new SparseIntArray();
        this.k = new a39((byte) 1);
        this.m = ha4.v;
        this.t = -1;
        sparseBooleanArray.clear();
        sparseArray.clear();
        SparseArray sparseArray2 = new SparseArray();
        int size = sparseArray2.size();
        for (int i3 = 0; i3 < size; i3++) {
            sparseArray.put(sparseArray2.keyAt(i3), (kcc) sparseArray2.valueAt(i3));
        }
        sparseArray.put(0, new x3a(new qib(this)));
        this.r = null;
    }

    @Override
    public final int b(ga4 ga4Var, u21 u21Var) {
        boolean z;
        byte b;
        ?? r2;
        byte b2;
        byte b3;
        byte b4;
        int i;
        boolean z2;
        byte b5;
        byte b6;
        boolean z3;
        long j;
        long j2 = ((cd3) ga4Var).c;
        byte b7 = this.a;
        if (b7 == 2) {
            z = true;
        } else {
            z = false;
        }
        if (this.o) {
            int i2 = (j2 > (-1L) ? 1 : (j2 == (-1L) ? 0 : -1));
            long j3 = -9223372036854775807L;
            a39 a39Var = this.k;
            if (i2 != 0 && !z && !a39Var.d) {
                int i3 = this.t;
                ryb rybVar = a39Var.b;
                d38 d38Var = a39Var.c;
                if (i3 <= 0) {
                    a39Var.a((cd3) ga4Var);
                    return 0;
                } else if (!a39Var.f) {
                    cd3 cd3Var = (cd3) ga4Var;
                    long j4 = cd3Var.c;
                    int min = (int) Math.min(112800L, j4);
                    long j5 = j4 - min;
                    if (cd3Var.d != j5) {
                        u21Var.a = j5;
                        return 1;
                    }
                    d38Var.K(min);
                    cd3Var.f = 0;
                    cd3Var.d(d38Var.a, 0, min, false);
                    int i4 = d38Var.b;
                    int i5 = d38Var.c;
                    int i6 = i5 - 188;
                    while (true) {
                        if (i6 < i4) {
                            break;
                        }
                        byte[] bArr = d38Var.a;
                        int i7 = -4;
                        int i8 = 0;
                        while (true) {
                            if (i7 > 4) {
                                break;
                            }
                            int i9 = (i7 * 188) + i6;
                            if (i9 >= i4 && i9 < i5 && bArr[i9] == 71) {
                                i8++;
                                if (i8 == 5) {
                                    long a = f8f.a(d38Var, i6, i3);
                                    if (a != -9223372036854775807L) {
                                        j3 = a;
                                        break;
                                    }
                                }
                            } else {
                                i8 = 0;
                            }
                            i7++;
                        }
                        i6--;
                    }
                    a39Var.h = j3;
                    a39Var.f = true;
                    return 0;
                } else if (a39Var.h == -9223372036854775807L) {
                    a39Var.a((cd3) ga4Var);
                    return 0;
                } else if (!a39Var.e) {
                    cd3 cd3Var2 = (cd3) ga4Var;
                    int min2 = (int) Math.min(112800L, cd3Var2.c);
                    if (cd3Var2.d != 0) {
                        u21Var.a = 0L;
                        return 1;
                    }
                    d38Var.K(min2);
                    cd3Var2.f = 0;
                    cd3Var2.d(d38Var.a, 0, min2, false);
                    int i10 = d38Var.b;
                    int i11 = d38Var.c;
                    while (true) {
                        if (i10 < i11) {
                            if (d38Var.a[i10] == 71) {
                                j = f8f.a(d38Var, i10, i3);
                                if (j != -9223372036854775807L) {
                                    break;
                                }
                            }
                            i10++;
                        } else {
                            j = -9223372036854775807L;
                            break;
                        }
                    }
                    a39Var.g = j;
                    a39Var.e = true;
                    return 0;
                } else {
                    long j6 = a39Var.g;
                    if (j6 == -9223372036854775807L) {
                        a39Var.a((cd3) ga4Var);
                        return 0;
                    }
                    a39Var.i = rybVar.c(a39Var.h) - rybVar.b(j6);
                    a39Var.a((cd3) ga4Var);
                    return 0;
                }
            }
            if (!this.p) {
                this.p = true;
                long j7 = a39Var.i;
                if (j7 != -9223372036854775807L) {
                    b = 1;
                    b2 = b7;
                    z3 = false;
                    wm4 wm4Var = new wm4(new Object(), new xp(this.t, a39Var.b), j7, 1 + j7, 0L, j2, 188L, 940);
                    this.l = wm4Var;
                    this.m.m0(wm4Var.a);
                } else {
                    b = 1;
                    z3 = false;
                    b2 = b7;
                    this.m.m0(new od0(j7));
                }
            } else {
                b = 1;
                z3 = false;
                b2 = b7;
            }
            if (this.q) {
                this.q = z3;
                d(0L, 0L);
                if (((cd3) ga4Var).d != 0) {
                    u21Var.a = 0L;
                    return b;
                }
            }
            wm4 wm4Var2 = this.l;
            r2 = z3;
            if (wm4Var2 != null) {
                r2 = z3;
                if (wm4Var2.c != null) {
                    return wm4Var2.a((cd3) ga4Var, u21Var);
                }
            }
        } else {
            b = 1;
            r2 = 0;
            b2 = b7;
        }
        d38 d38Var2 = this.d;
        byte[] bArr2 = d38Var2.a;
        if (9400 - d38Var2.b < 188) {
            int a2 = d38Var2.a();
            if (a2 > 0) {
                System.arraycopy(bArr2, d38Var2.b, bArr2, r2, a2);
            }
            d38Var2.L(a2, bArr2);
        }
        while (true) {
            int a3 = d38Var2.a();
            SparseArray sparseArray = this.h;
            if (a3 < 188) {
                int i12 = d38Var2.c;
                int read = ((cd3) ga4Var).read(bArr2, i12, 9400 - i12);
                if (read == -1) {
                    int i13 = r2;
                    while (i13 < sparseArray.size()) {
                        kcc kccVar = (kcc) sparseArray.valueAt(i13);
                        if (kccVar instanceof dc8) {
                            dc8 dc8Var = (dc8) kccVar;
                            if (z && !dc8Var.e()) {
                                b6 = r2;
                            } else {
                                b6 = b;
                            }
                            byte b8 = dc8Var.c;
                            if (((b8 == 3 && dc8Var.j == -1) || b8 == b) && ((!z || !(dc8Var.a instanceof uh5)) && b6 != 0)) {
                                dc8Var.a(1, new d38());
                            }
                        }
                        i13++;
                        b = 1;
                    }
                    return -1;
                }
                d38Var2.M(i12 + read);
                b = 1;
            } else {
                int i14 = d38Var2.b;
                int i15 = d38Var2.c;
                byte[] bArr3 = d38Var2.a;
                int i16 = i14;
                while (i16 < i15 && bArr3[i16] != 71) {
                    i16++;
                }
                d38Var2.N(i16);
                int i17 = i16 + 188;
                kcc kccVar2 = null;
                if (i17 > i15) {
                    int i18 = (i16 - i14) + this.s;
                    this.s = i18;
                    b3 = b2;
                    b4 = 2;
                    if (b3 == 2 && i18 > 376) {
                        throw g38.a("Cannot find sync byte. Most likely not a Transport Stream.", null);
                    }
                } else {
                    b3 = b2;
                    b4 = 2;
                    this.s = r2;
                }
                int i19 = d38Var2.c;
                if (i17 > i19) {
                    return r2;
                }
                int m = d38Var2.m();
                if ((8388608 & m) != 0) {
                    d38Var2.N(i17);
                    return r2;
                }
                if ((4194304 & m) != 0) {
                    i = 1;
                } else {
                    i = r2;
                }
                int i20 = (2096896 & m) >> 8;
                if ((m & 32) != 0) {
                    z2 = true;
                } else {
                    z2 = r2;
                }
                if ((m & 16) != 0) {
                    kccVar2 = (kcc) sparseArray.get(i20);
                }
                if (kccVar2 == null) {
                    d38Var2.N(i17);
                    return r2;
                }
                if (b3 != b4) {
                    int i21 = m & 15;
                    SparseIntArray sparseIntArray = this.e;
                    int i22 = sparseIntArray.get(i20, i21 - 1);
                    sparseIntArray.put(i20, i21);
                    if (i22 == i21) {
                        d38Var2.N(i17);
                        return r2;
                    } else if (i21 != ((i22 + 1) & 15)) {
                        kccVar2.d();
                    }
                }
                if (z2) {
                    int A = d38Var2.A();
                    if ((d38Var2.A() & 64) != 0) {
                        b5 = b4;
                    } else {
                        b5 = r2;
                    }
                    i |= b5;
                    d38Var2.O(A - 1);
                }
                boolean z4 = this.o;
                if (b3 == b4 || z4 || !this.j.get(i20, r2)) {
                    d38Var2.M(i17);
                    kccVar2.a(i, d38Var2);
                    d38Var2.M(i19);
                }
                if (b3 != b4 && !z4 && this.o && j2 != -1) {
                    this.q = true;
                }
                d38Var2.N(i17);
                return r2;
            }
        }
    }

    @Override
    public final boolean c(defpackage.ga4 r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hcc.c(ga4):boolean");
    }

    @Override
    public final void d(long j, long j2) {
        boolean z;
        wm4 wm4Var;
        boolean z2;
        if (this.a != 2) {
            z = true;
        } else {
            z = false;
        }
        v2f.p(z);
        List list = this.c;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            ryb rybVar = (ryb) list.get(i);
            if (rybVar.e() == -9223372036854775807L) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!z2) {
                long d = rybVar.d();
                if (d != -9223372036854775807L && d != 0 && d != j2) {
                    z2 = true;
                } else {
                    z2 = false;
                }
            }
            if (z2) {
                rybVar.g(j2);
            }
        }
        if (j2 != 0 && (wm4Var = this.l) != null) {
            wm4Var.d(j2);
        }
        this.d.K(0);
        this.e.clear();
        int i2 = 0;
        while (true) {
            SparseArray sparseArray = this.h;
            if (i2 < sparseArray.size()) {
                ((kcc) sparseArray.valueAt(i2)).d();
                i2++;
            } else {
                this.s = 0;
                return;
            }
        }
    }

    @Override
    public final List e() {
        is5 is5Var = ks5.b;
        return te9.e;
    }

    @Override
    public final void f(ha4 ha4Var) {
        if ((this.b & 1) == 0) {
            ha4Var = new qk4(ha4Var, this.g);
        }
        this.m = ha4Var;
    }

    @Override
    public final fa4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
