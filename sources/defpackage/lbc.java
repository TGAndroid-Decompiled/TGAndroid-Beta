package defpackage;

import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public final class lbc implements l94 {
    public final byte a;
    public final int b;
    public final List c;
    public final m28 d;
    public final SparseIntArray e;
    public final dd f;
    public final sjb g;
    public final SparseArray h;
    public final SparseBooleanArray i;
    public final SparseBooleanArray j;
    public final i29 k;
    public cm4 l;
    public n94 m;
    public int n;
    public boolean o;
    public boolean p;
    public boolean q;
    public obc r;
    public int s;
    public int t;

    public lbc(int i, int i2, sjb sjbVar, xxb xxbVar, dd ddVar) {
        this.f = ddVar;
        this.a = i;
        this.b = i2;
        this.g = sjbVar;
        if (i != 1 && i != 2) {
            ArrayList arrayList = new ArrayList();
            this.c = arrayList;
            arrayList.add(xxbVar);
        } else {
            this.c = Collections.singletonList(xxbVar);
        }
        this.d = new m28(0, new byte[9400]);
        SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
        this.i = sparseBooleanArray;
        this.j = new SparseBooleanArray();
        SparseArray sparseArray = new SparseArray();
        this.h = sparseArray;
        this.e = new SparseIntArray();
        this.k = new i29((byte) 1);
        this.m = n94.v;
        this.t = -1;
        sparseBooleanArray.clear();
        sparseArray.clear();
        SparseArray sparseArray2 = new SparseArray();
        int size = sparseArray2.size();
        for (int i3 = 0; i3 < size; i3++) {
            sparseArray.put(sparseArray2.keyAt(i3), (obc) sparseArray2.valueAt(i3));
        }
        sparseArray.put(0, new g3a(new whb(this)));
        this.r = null;
    }

    @Override
    public final int b(m94 m94Var, h21 h21Var) {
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
        long j2 = ((ic3) m94Var).c;
        byte b7 = this.a;
        if (b7 == 2) {
            z = true;
        } else {
            z = false;
        }
        if (this.o) {
            int i2 = (j2 > (-1L) ? 1 : (j2 == (-1L) ? 0 : -1));
            long j3 = -9223372036854775807L;
            i29 i29Var = this.k;
            if (i2 != 0 && !z && !i29Var.d) {
                int i3 = this.t;
                xxb xxbVar = i29Var.b;
                m28 m28Var = i29Var.c;
                if (i3 <= 0) {
                    i29Var.a((ic3) m94Var);
                    return 0;
                } else if (!i29Var.f) {
                    ic3 ic3Var = (ic3) m94Var;
                    long j4 = ic3Var.c;
                    int min = (int) Math.min(112800L, j4);
                    long j5 = j4 - min;
                    if (ic3Var.d != j5) {
                        h21Var.a = j5;
                        return 1;
                    }
                    m28Var.K(min);
                    ic3Var.f = 0;
                    ic3Var.d(m28Var.a, 0, min, false);
                    int i4 = m28Var.b;
                    int i5 = m28Var.c;
                    int i6 = i5 - 188;
                    while (true) {
                        if (i6 < i4) {
                            break;
                        }
                        byte[] bArr = m28Var.a;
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
                                    long a = g7f.a(m28Var, i6, i3);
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
                    i29Var.h = j3;
                    i29Var.f = true;
                    return 0;
                } else if (i29Var.h == -9223372036854775807L) {
                    i29Var.a((ic3) m94Var);
                    return 0;
                } else if (!i29Var.e) {
                    ic3 ic3Var2 = (ic3) m94Var;
                    int min2 = (int) Math.min(112800L, ic3Var2.c);
                    if (ic3Var2.d != 0) {
                        h21Var.a = 0L;
                        return 1;
                    }
                    m28Var.K(min2);
                    ic3Var2.f = 0;
                    ic3Var2.d(m28Var.a, 0, min2, false);
                    int i10 = m28Var.b;
                    int i11 = m28Var.c;
                    while (true) {
                        if (i10 < i11) {
                            if (m28Var.a[i10] == 71) {
                                j = g7f.a(m28Var, i10, i3);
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
                    i29Var.g = j;
                    i29Var.e = true;
                    return 0;
                } else {
                    long j6 = i29Var.g;
                    if (j6 == -9223372036854775807L) {
                        i29Var.a((ic3) m94Var);
                        return 0;
                    }
                    i29Var.i = xxbVar.c(i29Var.h) - xxbVar.b(j6);
                    i29Var.a((ic3) m94Var);
                    return 0;
                }
            }
            if (!this.p) {
                this.p = true;
                long j7 = i29Var.i;
                if (j7 != -9223372036854775807L) {
                    b = 1;
                    b2 = b7;
                    z3 = false;
                    cm4 cm4Var = new cm4(new Object(), new jp(this.t, i29Var.b), j7, 1 + j7, 0L, j2, 188L, 940);
                    this.l = cm4Var;
                    this.m.f0(cm4Var.a);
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
                if (((ic3) m94Var).d != 0) {
                    h21Var.a = 0L;
                    return b;
                }
            }
            cm4 cm4Var2 = this.l;
            r2 = z3;
            if (cm4Var2 != null) {
                r2 = z3;
                if (cm4Var2.c != null) {
                    return cm4Var2.a((ic3) m94Var, h21Var);
                }
            }
        } else {
            b = 1;
            r2 = 0;
            b2 = b7;
        }
        m28 m28Var2 = this.d;
        byte[] bArr2 = m28Var2.a;
        if (9400 - m28Var2.b < 188) {
            int a2 = m28Var2.a();
            if (a2 > 0) {
                System.arraycopy(bArr2, m28Var2.b, bArr2, r2, a2);
            }
            m28Var2.L(a2, bArr2);
        }
        while (true) {
            int a3 = m28Var2.a();
            SparseArray sparseArray = this.h;
            if (a3 < 188) {
                int i12 = m28Var2.c;
                int read = ((ic3) m94Var).read(bArr2, i12, 9400 - i12);
                if (read == -1) {
                    int i13 = r2;
                    while (i13 < sparseArray.size()) {
                        obc obcVar = (obc) sparseArray.valueAt(i13);
                        if (obcVar instanceof mb8) {
                            mb8 mb8Var = (mb8) obcVar;
                            if (z && !mb8Var.e()) {
                                b6 = r2;
                            } else {
                                b6 = b;
                            }
                            byte b8 = mb8Var.c;
                            if (((b8 == 3 && mb8Var.j == -1) || b8 == b) && ((!z || !(mb8Var.a instanceof zg5)) && b6 != 0)) {
                                mb8Var.a(1, new m28());
                            }
                        }
                        i13++;
                        b = 1;
                    }
                    return -1;
                }
                m28Var2.M(i12 + read);
                b = 1;
            } else {
                int i14 = m28Var2.b;
                int i15 = m28Var2.c;
                byte[] bArr3 = m28Var2.a;
                int i16 = i14;
                while (i16 < i15 && bArr3[i16] != 71) {
                    i16++;
                }
                m28Var2.N(i16);
                int i17 = i16 + 188;
                obc obcVar2 = null;
                if (i17 > i15) {
                    int i18 = (i16 - i14) + this.s;
                    this.s = i18;
                    b3 = b2;
                    b4 = 2;
                    if (b3 == 2 && i18 > 376) {
                        throw p28.a("Cannot find sync byte. Most likely not a Transport Stream.", null);
                    }
                } else {
                    b3 = b2;
                    b4 = 2;
                    this.s = r2;
                }
                int i19 = m28Var2.c;
                if (i17 > i19) {
                    return r2;
                }
                int m = m28Var2.m();
                if ((8388608 & m) != 0) {
                    m28Var2.N(i17);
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
                    obcVar2 = (obc) sparseArray.get(i20);
                }
                if (obcVar2 == null) {
                    m28Var2.N(i17);
                    return r2;
                }
                if (b3 != b4) {
                    int i21 = m & 15;
                    SparseIntArray sparseIntArray = this.e;
                    int i22 = sparseIntArray.get(i20, i21 - 1);
                    sparseIntArray.put(i20, i21);
                    if (i22 == i21) {
                        m28Var2.N(i17);
                        return r2;
                    } else if (i21 != ((i22 + 1) & 15)) {
                        obcVar2.d();
                    }
                }
                if (z2) {
                    int A = m28Var2.A();
                    if ((m28Var2.A() & 64) != 0) {
                        b5 = b4;
                    } else {
                        b5 = r2;
                    }
                    i |= b5;
                    m28Var2.O(A - 1);
                }
                boolean z4 = this.o;
                if (b3 == b4 || z4 || !this.j.get(i20, r2)) {
                    m28Var2.M(i17);
                    obcVar2.a(i, m28Var2);
                    m28Var2.M(i19);
                }
                if (b3 != b4 && !z4 && this.o && j2 != -1) {
                    this.q = true;
                }
                m28Var2.N(i17);
                return r2;
            }
        }
    }

    @Override
    public final boolean c(defpackage.m94 r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lbc.c(m94):boolean");
    }

    @Override
    public final void d(long j, long j2) {
        boolean z;
        cm4 cm4Var;
        boolean z2;
        if (this.a != 2) {
            z = true;
        } else {
            z = false;
        }
        x1f.p(z);
        List list = this.c;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            xxb xxbVar = (xxb) list.get(i);
            if (xxbVar.e() == -9223372036854775807L) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!z2) {
                long d = xxbVar.d();
                if (d != -9223372036854775807L && d != 0 && d != j2) {
                    z2 = true;
                } else {
                    z2 = false;
                }
            }
            if (z2) {
                xxbVar.g(j2);
            }
        }
        if (j2 != 0 && (cm4Var = this.l) != null) {
            cm4Var.d(j2);
        }
        this.d.K(0);
        this.e.clear();
        int i2 = 0;
        while (true) {
            SparseArray sparseArray = this.h;
            if (i2 < sparseArray.size()) {
                ((obc) sparseArray.valueAt(i2)).d();
                i2++;
            } else {
                this.s = 0;
                return;
            }
        }
    }

    @Override
    public final List e() {
        nr5 nr5Var = pr5.b;
        return ce9.e;
    }

    @Override
    public final void f(n94 n94Var) {
        if ((this.b & 1) == 0) {
            n94Var = new wj4(n94Var, this.g);
        }
        this.m = n94Var;
    }

    @Override
    public final l94 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
