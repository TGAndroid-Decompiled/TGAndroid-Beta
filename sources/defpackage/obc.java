package defpackage;

import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public final class obc implements k94 {
    public final byte a;
    public final int b;
    public final List c;
    public final n28 d;
    public final SparseIntArray e;
    public final dd f;
    public final tjb g;
    public final SparseArray h;
    public final SparseBooleanArray i;
    public final SparseBooleanArray j;
    public final j29 k;
    public bm4 l;
    public m94 m;
    public int n;
    public boolean o;
    public boolean p;
    public boolean q;
    public rbc r;
    public int s;
    public int t;

    public obc(int i, int i2, tjb tjbVar, zxb zxbVar, dd ddVar) {
        this.f = ddVar;
        this.a = i;
        this.b = i2;
        this.g = tjbVar;
        if (i != 1 && i != 2) {
            ArrayList arrayList = new ArrayList();
            this.c = arrayList;
            arrayList.add(zxbVar);
        } else {
            this.c = Collections.singletonList(zxbVar);
        }
        this.d = new n28(0, new byte[9400]);
        SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
        this.i = sparseBooleanArray;
        this.j = new SparseBooleanArray();
        SparseArray sparseArray = new SparseArray();
        this.h = sparseArray;
        this.e = new SparseIntArray();
        this.k = new j29((byte) 1);
        this.m = m94.v;
        this.t = -1;
        sparseBooleanArray.clear();
        sparseArray.clear();
        SparseArray sparseArray2 = new SparseArray();
        int size = sparseArray2.size();
        for (int i3 = 0; i3 < size; i3++) {
            sparseArray.put(sparseArray2.keyAt(i3), (rbc) sparseArray2.valueAt(i3));
        }
        sparseArray.put(0, new h3a(new xhb(this)));
        this.r = null;
    }

    @Override
    public final int b(l94 l94Var, h21 h21Var) {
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
        long j2 = ((ic3) l94Var).c;
        byte b7 = this.a;
        if (b7 == 2) {
            z = true;
        } else {
            z = false;
        }
        if (this.o) {
            int i2 = (j2 > (-1L) ? 1 : (j2 == (-1L) ? 0 : -1));
            long j3 = -9223372036854775807L;
            j29 j29Var = this.k;
            if (i2 != 0 && !z && !j29Var.d) {
                int i3 = this.t;
                zxb zxbVar = j29Var.b;
                n28 n28Var = j29Var.c;
                if (i3 <= 0) {
                    j29Var.a((ic3) l94Var);
                    return 0;
                } else if (!j29Var.f) {
                    ic3 ic3Var = (ic3) l94Var;
                    long j4 = ic3Var.c;
                    int min = (int) Math.min(112800L, j4);
                    long j5 = j4 - min;
                    if (ic3Var.d != j5) {
                        h21Var.a = j5;
                        return 1;
                    }
                    n28Var.K(min);
                    ic3Var.f = 0;
                    ic3Var.d(n28Var.a, 0, min, false);
                    int i4 = n28Var.b;
                    int i5 = n28Var.c;
                    int i6 = i5 - 188;
                    while (true) {
                        if (i6 < i4) {
                            break;
                        }
                        byte[] bArr = n28Var.a;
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
                                    long a = h7f.a(n28Var, i6, i3);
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
                    j29Var.h = j3;
                    j29Var.f = true;
                    return 0;
                } else if (j29Var.h == -9223372036854775807L) {
                    j29Var.a((ic3) l94Var);
                    return 0;
                } else if (!j29Var.e) {
                    ic3 ic3Var2 = (ic3) l94Var;
                    int min2 = (int) Math.min(112800L, ic3Var2.c);
                    if (ic3Var2.d != 0) {
                        h21Var.a = 0L;
                        return 1;
                    }
                    n28Var.K(min2);
                    ic3Var2.f = 0;
                    ic3Var2.d(n28Var.a, 0, min2, false);
                    int i10 = n28Var.b;
                    int i11 = n28Var.c;
                    while (true) {
                        if (i10 < i11) {
                            if (n28Var.a[i10] == 71) {
                                j = h7f.a(n28Var, i10, i3);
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
                    j29Var.g = j;
                    j29Var.e = true;
                    return 0;
                } else {
                    long j6 = j29Var.g;
                    if (j6 == -9223372036854775807L) {
                        j29Var.a((ic3) l94Var);
                        return 0;
                    }
                    j29Var.i = zxbVar.c(j29Var.h) - zxbVar.b(j6);
                    j29Var.a((ic3) l94Var);
                    return 0;
                }
            }
            if (!this.p) {
                this.p = true;
                long j7 = j29Var.i;
                if (j7 != -9223372036854775807L) {
                    b = 1;
                    b2 = b7;
                    z3 = false;
                    bm4 bm4Var = new bm4(new Object(), new jp(this.t, j29Var.b), j7, 1 + j7, 0L, j2, 188L, 940);
                    this.l = bm4Var;
                    this.m.f0(bm4Var.a);
                } else {
                    b = 1;
                    z3 = false;
                    b2 = b7;
                    this.m.f0(new ad0(j7));
                }
            } else {
                b = 1;
                z3 = false;
                b2 = b7;
            }
            if (this.q) {
                this.q = z3;
                d(0L, 0L);
                if (((ic3) l94Var).d != 0) {
                    h21Var.a = 0L;
                    return b;
                }
            }
            bm4 bm4Var2 = this.l;
            r2 = z3;
            if (bm4Var2 != null) {
                r2 = z3;
                if (bm4Var2.c != null) {
                    return bm4Var2.a((ic3) l94Var, h21Var);
                }
            }
        } else {
            b = 1;
            r2 = 0;
            b2 = b7;
        }
        n28 n28Var2 = this.d;
        byte[] bArr2 = n28Var2.a;
        if (9400 - n28Var2.b < 188) {
            int a2 = n28Var2.a();
            if (a2 > 0) {
                System.arraycopy(bArr2, n28Var2.b, bArr2, r2, a2);
            }
            n28Var2.L(a2, bArr2);
        }
        while (true) {
            int a3 = n28Var2.a();
            SparseArray sparseArray = this.h;
            if (a3 < 188) {
                int i12 = n28Var2.c;
                int read = ((ic3) l94Var).read(bArr2, i12, 9400 - i12);
                if (read == -1) {
                    int i13 = r2;
                    while (i13 < sparseArray.size()) {
                        rbc rbcVar = (rbc) sparseArray.valueAt(i13);
                        if (rbcVar instanceof nb8) {
                            nb8 nb8Var = (nb8) rbcVar;
                            if (z && !nb8Var.e()) {
                                b6 = r2;
                            } else {
                                b6 = b;
                            }
                            byte b8 = nb8Var.c;
                            if (((b8 == 3 && nb8Var.j == -1) || b8 == b) && ((!z || !(nb8Var.a instanceof yg5)) && b6 != 0)) {
                                nb8Var.a(1, new n28());
                            }
                        }
                        i13++;
                        b = 1;
                    }
                    return -1;
                }
                n28Var2.M(i12 + read);
                b = 1;
            } else {
                int i14 = n28Var2.b;
                int i15 = n28Var2.c;
                byte[] bArr3 = n28Var2.a;
                int i16 = i14;
                while (i16 < i15 && bArr3[i16] != 71) {
                    i16++;
                }
                n28Var2.N(i16);
                int i17 = i16 + 188;
                rbc rbcVar2 = null;
                if (i17 > i15) {
                    int i18 = (i16 - i14) + this.s;
                    this.s = i18;
                    b3 = b2;
                    b4 = 2;
                    if (b3 == 2 && i18 > 376) {
                        throw q28.a("Cannot find sync byte. Most likely not a Transport Stream.", null);
                    }
                } else {
                    b3 = b2;
                    b4 = 2;
                    this.s = r2;
                }
                int i19 = n28Var2.c;
                if (i17 > i19) {
                    return r2;
                }
                int m = n28Var2.m();
                if ((8388608 & m) != 0) {
                    n28Var2.N(i17);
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
                    rbcVar2 = (rbc) sparseArray.get(i20);
                }
                if (rbcVar2 == null) {
                    n28Var2.N(i17);
                    return r2;
                }
                if (b3 != b4) {
                    int i21 = m & 15;
                    SparseIntArray sparseIntArray = this.e;
                    int i22 = sparseIntArray.get(i20, i21 - 1);
                    sparseIntArray.put(i20, i21);
                    if (i22 == i21) {
                        n28Var2.N(i17);
                        return r2;
                    } else if (i21 != ((i22 + 1) & 15)) {
                        rbcVar2.d();
                    }
                }
                if (z2) {
                    int A = n28Var2.A();
                    if ((n28Var2.A() & 64) != 0) {
                        b5 = b4;
                    } else {
                        b5 = r2;
                    }
                    i |= b5;
                    n28Var2.O(A - 1);
                }
                boolean z4 = this.o;
                if (b3 == b4 || z4 || !this.j.get(i20, r2)) {
                    n28Var2.M(i17);
                    rbcVar2.a(i, n28Var2);
                    n28Var2.M(i19);
                }
                if (b3 != b4 && !z4 && this.o && j2 != -1) {
                    this.q = true;
                }
                n28Var2.N(i17);
                return r2;
            }
        }
    }

    @Override
    public final boolean c(defpackage.l94 r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.obc.c(l94):boolean");
    }

    @Override
    public final void d(long j, long j2) {
        boolean z;
        bm4 bm4Var;
        boolean z2;
        if (this.a != 2) {
            z = true;
        } else {
            z = false;
        }
        y1f.p(z);
        List list = this.c;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            zxb zxbVar = (zxb) list.get(i);
            if (zxbVar.e() == -9223372036854775807L) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!z2) {
                long d = zxbVar.d();
                if (d != -9223372036854775807L && d != 0 && d != j2) {
                    z2 = true;
                } else {
                    z2 = false;
                }
            }
            if (z2) {
                zxbVar.g(j2);
            }
        }
        if (j2 != 0 && (bm4Var = this.l) != null) {
            bm4Var.d(j2);
        }
        this.d.K(0);
        this.e.clear();
        int i2 = 0;
        while (true) {
            SparseArray sparseArray = this.h;
            if (i2 < sparseArray.size()) {
                ((rbc) sparseArray.valueAt(i2)).d();
                i2++;
            } else {
                this.s = 0;
                return;
            }
        }
    }

    @Override
    public final List e() {
        mr5 mr5Var = or5.b;
        return de9.e;
    }

    @Override
    public final void f(m94 m94Var) {
        if ((this.b & 1) == 0) {
            m94Var = new wj4(m94Var, this.g);
        }
        this.m = m94Var;
    }

    @Override
    public final k94 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
