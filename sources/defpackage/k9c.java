package defpackage;

import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public final class k9c implements h94 {
    public final byte a;
    public final int b;
    public final List c;
    public final n08 d;
    public final SparseIntArray e;
    public final ee f;
    public final qhb g;
    public final SparseArray h;
    public final SparseBooleanArray i;
    public final SparseBooleanArray j;
    public final e09 k;
    public hl4 l;
    public j94 m;
    public int n;
    public boolean o;
    public boolean p;
    public boolean q;
    public n9c r;
    public int s;
    public int t;

    public k9c(int i, int i2, qhb qhbVar, wvb wvbVar, ee eeVar) {
        this.f = eeVar;
        this.a = i;
        this.b = i2;
        this.g = qhbVar;
        if (i != 1 && i != 2) {
            ArrayList arrayList = new ArrayList();
            this.c = arrayList;
            arrayList.add(wvbVar);
        } else {
            this.c = Collections.singletonList(wvbVar);
        }
        this.d = new n08(0, new byte[9400]);
        SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
        this.i = sparseBooleanArray;
        this.j = new SparseBooleanArray();
        SparseArray sparseArray = new SparseArray();
        this.h = sparseArray;
        this.e = new SparseIntArray();
        this.k = new e09((byte) 1);
        this.m = j94.v;
        this.t = -1;
        sparseBooleanArray.clear();
        sparseArray.clear();
        SparseArray sparseArray2 = new SparseArray();
        int size = sparseArray2.size();
        for (int i3 = 0; i3 < size; i3++) {
            sparseArray.put(sparseArray2.keyAt(i3), (n9c) sparseArray2.valueAt(i3));
        }
        sparseArray.put(0, new f1a(new ufb(this)));
        this.r = null;
    }

    @Override
    public final int b(i94 i94Var, v21 v21Var) {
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
        long j2 = ((kc3) i94Var).c;
        byte b7 = this.a;
        if (b7 == 2) {
            z = true;
        } else {
            z = false;
        }
        if (this.o) {
            int i2 = (j2 > (-1L) ? 1 : (j2 == (-1L) ? 0 : -1));
            long j3 = -9223372036854775807L;
            e09 e09Var = this.k;
            if (i2 != 0 && !z && !e09Var.d) {
                int i3 = this.t;
                wvb wvbVar = e09Var.b;
                n08 n08Var = e09Var.c;
                if (i3 <= 0) {
                    e09Var.a((kc3) i94Var);
                    return 0;
                } else if (!e09Var.f) {
                    kc3 kc3Var = (kc3) i94Var;
                    long j4 = kc3Var.c;
                    int min = (int) Math.min(112800L, j4);
                    long j5 = j4 - min;
                    if (kc3Var.d != j5) {
                        v21Var.a = j5;
                        return 1;
                    }
                    n08Var.K(min);
                    kc3Var.f = 0;
                    kc3Var.d(n08Var.a, 0, min, false);
                    int i4 = n08Var.b;
                    int i5 = n08Var.c;
                    int i6 = i5 - 188;
                    while (true) {
                        if (i6 < i4) {
                            break;
                        }
                        byte[] bArr = n08Var.a;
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
                                    long a = b4f.a(n08Var, i6, i3);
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
                    e09Var.h = j3;
                    e09Var.f = true;
                    return 0;
                } else if (e09Var.h == -9223372036854775807L) {
                    e09Var.a((kc3) i94Var);
                    return 0;
                } else if (!e09Var.e) {
                    kc3 kc3Var2 = (kc3) i94Var;
                    int min2 = (int) Math.min(112800L, kc3Var2.c);
                    if (kc3Var2.d != 0) {
                        v21Var.a = 0L;
                        return 1;
                    }
                    n08Var.K(min2);
                    kc3Var2.f = 0;
                    kc3Var2.d(n08Var.a, 0, min2, false);
                    int i10 = n08Var.b;
                    int i11 = n08Var.c;
                    while (true) {
                        if (i10 < i11) {
                            if (n08Var.a[i10] == 71) {
                                j = b4f.a(n08Var, i10, i3);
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
                    e09Var.g = j;
                    e09Var.e = true;
                    return 0;
                } else {
                    long j6 = e09Var.g;
                    if (j6 == -9223372036854775807L) {
                        e09Var.a((kc3) i94Var);
                        return 0;
                    }
                    e09Var.i = wvbVar.c(e09Var.h) - wvbVar.b(j6);
                    e09Var.a((kc3) i94Var);
                    return 0;
                }
            }
            if (!this.p) {
                this.p = true;
                long j7 = e09Var.i;
                if (j7 != -9223372036854775807L) {
                    b = 1;
                    b2 = b7;
                    z3 = false;
                    hl4 hl4Var = new hl4(new Object(), new kq(this.t, e09Var.b), j7, 1 + j7, 0L, j2, 188L, 940);
                    this.l = hl4Var;
                    this.m.m0(hl4Var.a);
                } else {
                    b = 1;
                    z3 = false;
                    b2 = b7;
                    this.m.m0(new qd0(j7));
                }
            } else {
                b = 1;
                z3 = false;
                b2 = b7;
            }
            if (this.q) {
                this.q = z3;
                d(0L, 0L);
                if (((kc3) i94Var).d != 0) {
                    v21Var.a = 0L;
                    return b;
                }
            }
            hl4 hl4Var2 = this.l;
            r2 = z3;
            if (hl4Var2 != null) {
                r2 = z3;
                if (hl4Var2.c != null) {
                    return hl4Var2.a((kc3) i94Var, v21Var);
                }
            }
        } else {
            b = 1;
            r2 = 0;
            b2 = b7;
        }
        n08 n08Var2 = this.d;
        byte[] bArr2 = n08Var2.a;
        if (9400 - n08Var2.b < 188) {
            int a2 = n08Var2.a();
            if (a2 > 0) {
                System.arraycopy(bArr2, n08Var2.b, bArr2, r2, a2);
            }
            n08Var2.L(a2, bArr2);
        }
        while (true) {
            int a3 = n08Var2.a();
            SparseArray sparseArray = this.h;
            if (a3 < 188) {
                int i12 = n08Var2.c;
                int read = ((kc3) i94Var).read(bArr2, i12, 9400 - i12);
                if (read == -1) {
                    int i13 = r2;
                    while (i13 < sparseArray.size()) {
                        n9c n9cVar = (n9c) sparseArray.valueAt(i13);
                        if (n9cVar instanceof m98) {
                            m98 m98Var = (m98) n9cVar;
                            if (z && !m98Var.e()) {
                                b6 = r2;
                            } else {
                                b6 = b;
                            }
                            byte b8 = m98Var.c;
                            if (((b8 == 3 && m98Var.j == -1) || b8 == b) && ((!z || !(m98Var.a instanceof sf5)) && b6 != 0)) {
                                m98Var.a(1, new n08());
                            }
                        }
                        i13++;
                        b = 1;
                    }
                    return -1;
                }
                n08Var2.M(i12 + read);
                b = 1;
            } else {
                int i14 = n08Var2.b;
                int i15 = n08Var2.c;
                byte[] bArr3 = n08Var2.a;
                int i16 = i14;
                while (i16 < i15 && bArr3[i16] != 71) {
                    i16++;
                }
                n08Var2.N(i16);
                int i17 = i16 + 188;
                n9c n9cVar2 = null;
                if (i17 > i15) {
                    int i18 = (i16 - i14) + this.s;
                    this.s = i18;
                    b3 = b2;
                    b4 = 2;
                    if (b3 == 2 && i18 > 376) {
                        throw q08.a("Cannot find sync byte. Most likely not a Transport Stream.", null);
                    }
                } else {
                    b3 = b2;
                    b4 = 2;
                    this.s = r2;
                }
                int i19 = n08Var2.c;
                if (i17 > i19) {
                    return r2;
                }
                int m = n08Var2.m();
                if ((8388608 & m) != 0) {
                    n08Var2.N(i17);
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
                    n9cVar2 = (n9c) sparseArray.get(i20);
                }
                if (n9cVar2 == null) {
                    n08Var2.N(i17);
                    return r2;
                }
                if (b3 != b4) {
                    int i21 = m & 15;
                    SparseIntArray sparseIntArray = this.e;
                    int i22 = sparseIntArray.get(i20, i21 - 1);
                    sparseIntArray.put(i20, i21);
                    if (i22 == i21) {
                        n08Var2.N(i17);
                        return r2;
                    } else if (i21 != ((i22 + 1) & 15)) {
                        n9cVar2.d();
                    }
                }
                if (z2) {
                    int A = n08Var2.A();
                    if ((n08Var2.A() & 64) != 0) {
                        b5 = b4;
                    } else {
                        b5 = r2;
                    }
                    i |= b5;
                    n08Var2.O(A - 1);
                }
                boolean z4 = this.o;
                if (b3 == b4 || z4 || !this.j.get(i20, r2)) {
                    n08Var2.M(i17);
                    n9cVar2.a(i, n08Var2);
                    n08Var2.M(i19);
                }
                if (b3 != b4 && !z4 && this.o && j2 != -1) {
                    this.q = true;
                }
                n08Var2.N(i17);
                return r2;
            }
        }
    }

    @Override
    public final boolean c(defpackage.i94 r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k9c.c(i94):boolean");
    }

    @Override
    public final void d(long j, long j2) {
        boolean z;
        hl4 hl4Var;
        boolean z2;
        if (this.a != 2) {
            z = true;
        } else {
            z = false;
        }
        kze.p(z);
        List list = this.c;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            wvb wvbVar = (wvb) list.get(i);
            if (wvbVar.e() == -9223372036854775807L) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!z2) {
                long d = wvbVar.d();
                if (d != -9223372036854775807L && d != 0 && d != j2) {
                    z2 = true;
                } else {
                    z2 = false;
                }
            }
            if (z2) {
                wvbVar.g(j2);
            }
        }
        if (j2 != 0 && (hl4Var = this.l) != null) {
            hl4Var.d(j2);
        }
        this.d.K(0);
        this.e.clear();
        int i2 = 0;
        while (true) {
            SparseArray sparseArray = this.h;
            if (i2 < sparseArray.size()) {
                ((n9c) sparseArray.valueAt(i2)).d();
                i2++;
            } else {
                this.s = 0;
                return;
            }
        }
    }

    @Override
    public final List e() {
        iq5 iq5Var = kq5.b;
        return bc9.e;
    }

    @Override
    public final void f(j94 j94Var) {
        if ((this.b & 1) == 0) {
            j94Var = new bj4(j94Var, this.g);
        }
        this.m = j94Var;
    }

    @Override
    public final h94 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
