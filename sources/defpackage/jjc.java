package defpackage;

import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public final class jjc implements za4 {
    public final byte a;
    public final int b;
    public final List c;
    public final m88 d;
    public final SparseIntArray e;
    public final qd f;
    public final drb g;
    public final SparseArray h;
    public final SparseBooleanArray i;
    public final SparseBooleanArray j;
    public final r89 k;
    public yn4 l;
    public bb4 m;
    public int n;
    public boolean o;
    public boolean p;
    public boolean q;
    public mjc r;
    public int s;
    public int t;

    public jjc(int i, int i2, drb drbVar, w5c w5cVar, qd qdVar) {
        this.f = qdVar;
        this.a = i;
        this.b = i2;
        this.g = drbVar;
        if (i != 1 && i != 2) {
            ArrayList arrayList = new ArrayList();
            this.c = arrayList;
            arrayList.add(w5cVar);
        } else {
            this.c = Collections.singletonList(w5cVar);
        }
        this.d = new m88(0, new byte[9400]);
        SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
        this.i = sparseBooleanArray;
        this.j = new SparseBooleanArray();
        SparseArray sparseArray = new SparseArray();
        this.h = sparseArray;
        this.e = new SparseIntArray();
        this.k = new r89((byte) 1);
        this.m = bb4.v;
        this.t = -1;
        sparseBooleanArray.clear();
        sparseArray.clear();
        SparseArray sparseArray2 = new SparseArray();
        int size = sparseArray2.size();
        for (int i3 = 0; i3 < size; i3++) {
            sparseArray.put(sparseArray2.keyAt(i3), (mjc) sparseArray2.valueAt(i3));
        }
        sparseArray.put(0, new g9a(new zob(this)));
        this.r = null;
    }

    @Override
    public final int b(ab4 ab4Var, b31 b31Var) {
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
        long j2 = ((sd3) ab4Var).c;
        byte b7 = this.a;
        if (b7 == 2) {
            z = true;
        } else {
            z = false;
        }
        if (this.o) {
            int i2 = (j2 > (-1L) ? 1 : (j2 == (-1L) ? 0 : -1));
            long j3 = -9223372036854775807L;
            r89 r89Var = this.k;
            if (i2 != 0 && !z && !r89Var.d) {
                int i3 = this.t;
                w5c w5cVar = r89Var.b;
                m88 m88Var = r89Var.c;
                if (i3 <= 0) {
                    r89Var.a((sd3) ab4Var);
                    return 0;
                } else if (!r89Var.f) {
                    sd3 sd3Var = (sd3) ab4Var;
                    long j4 = sd3Var.c;
                    int min = (int) Math.min(112800L, j4);
                    long j5 = j4 - min;
                    if (sd3Var.d != j5) {
                        b31Var.a = j5;
                        return 1;
                    }
                    m88Var.K(min);
                    sd3Var.f = 0;
                    sd3Var.d(m88Var.a, 0, min, false);
                    int i4 = m88Var.b;
                    int i5 = m88Var.c;
                    int i6 = i5 - 188;
                    while (true) {
                        if (i6 < i4) {
                            break;
                        }
                        byte[] bArr = m88Var.a;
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
                                    long a = fgf.a(m88Var, i6, i3);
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
                    r89Var.h = j3;
                    r89Var.f = true;
                    return 0;
                } else if (r89Var.h == -9223372036854775807L) {
                    r89Var.a((sd3) ab4Var);
                    return 0;
                } else if (!r89Var.e) {
                    sd3 sd3Var2 = (sd3) ab4Var;
                    int min2 = (int) Math.min(112800L, sd3Var2.c);
                    if (sd3Var2.d != 0) {
                        b31Var.a = 0L;
                        return 1;
                    }
                    m88Var.K(min2);
                    sd3Var2.f = 0;
                    sd3Var2.d(m88Var.a, 0, min2, false);
                    int i10 = m88Var.b;
                    int i11 = m88Var.c;
                    while (true) {
                        if (i10 < i11) {
                            if (m88Var.a[i10] == 71) {
                                j = fgf.a(m88Var, i10, i3);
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
                    r89Var.g = j;
                    r89Var.e = true;
                    return 0;
                } else {
                    long j6 = r89Var.g;
                    if (j6 == -9223372036854775807L) {
                        r89Var.a((sd3) ab4Var);
                        return 0;
                    }
                    r89Var.i = w5cVar.c(r89Var.h) - w5cVar.b(j6);
                    r89Var.a((sd3) ab4Var);
                    return 0;
                }
            }
            if (!this.p) {
                this.p = true;
                long j7 = r89Var.i;
                if (j7 != -9223372036854775807L) {
                    b = 1;
                    b2 = b7;
                    z3 = false;
                    yn4 yn4Var = new yn4(new Object(), new kq(this.t, r89Var.b), j7, 1 + j7, 0L, j2, 188L, 940);
                    this.l = yn4Var;
                    this.m.u0(yn4Var.a);
                } else {
                    b = 1;
                    z3 = false;
                    b2 = b7;
                    this.m.u0(new zd0(j7));
                }
            } else {
                b = 1;
                z3 = false;
                b2 = b7;
            }
            if (this.q) {
                this.q = z3;
                d(0L, 0L);
                if (((sd3) ab4Var).d != 0) {
                    b31Var.a = 0L;
                    return b;
                }
            }
            yn4 yn4Var2 = this.l;
            r2 = z3;
            if (yn4Var2 != null) {
                r2 = z3;
                if (yn4Var2.c != null) {
                    return yn4Var2.a((sd3) ab4Var, b31Var);
                }
            }
        } else {
            b = 1;
            r2 = 0;
            b2 = b7;
        }
        m88 m88Var2 = this.d;
        byte[] bArr2 = m88Var2.a;
        if (9400 - m88Var2.b < 188) {
            int a2 = m88Var2.a();
            if (a2 > 0) {
                System.arraycopy(bArr2, m88Var2.b, bArr2, r2, a2);
            }
            m88Var2.L(a2, bArr2);
        }
        while (true) {
            int a3 = m88Var2.a();
            SparseArray sparseArray = this.h;
            if (a3 < 188) {
                int i12 = m88Var2.c;
                int read = ((sd3) ab4Var).read(bArr2, i12, 9400 - i12);
                if (read == -1) {
                    int i13 = r2;
                    while (i13 < sparseArray.size()) {
                        mjc mjcVar = (mjc) sparseArray.valueAt(i13);
                        if (mjcVar instanceof kh8) {
                            kh8 kh8Var = (kh8) mjcVar;
                            if (z && !kh8Var.e()) {
                                b6 = r2;
                            } else {
                                b6 = b;
                            }
                            byte b8 = kh8Var.c;
                            if (((b8 == 3 && kh8Var.j == -1) || b8 == b) && ((!z || !(kh8Var.a instanceof wk5)) && b6 != 0)) {
                                kh8Var.a(1, new m88());
                            }
                        }
                        i13++;
                        b = 1;
                    }
                    return -1;
                }
                m88Var2.M(i12 + read);
                b = 1;
            } else {
                int i14 = m88Var2.b;
                int i15 = m88Var2.c;
                byte[] bArr3 = m88Var2.a;
                int i16 = i14;
                while (i16 < i15 && bArr3[i16] != 71) {
                    i16++;
                }
                m88Var2.N(i16);
                int i17 = i16 + 188;
                mjc mjcVar2 = null;
                if (i17 > i15) {
                    int i18 = (i16 - i14) + this.s;
                    this.s = i18;
                    b3 = b2;
                    b4 = 2;
                    if (b3 == 2 && i18 > 376) {
                        throw p88.a("Cannot find sync byte. Most likely not a Transport Stream.", null);
                    }
                } else {
                    b3 = b2;
                    b4 = 2;
                    this.s = r2;
                }
                int i19 = m88Var2.c;
                if (i17 > i19) {
                    return r2;
                }
                int m = m88Var2.m();
                if ((8388608 & m) != 0) {
                    m88Var2.N(i17);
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
                    mjcVar2 = (mjc) sparseArray.get(i20);
                }
                if (mjcVar2 == null) {
                    m88Var2.N(i17);
                    return r2;
                }
                if (b3 != b4) {
                    int i21 = m & 15;
                    SparseIntArray sparseIntArray = this.e;
                    int i22 = sparseIntArray.get(i20, i21 - 1);
                    sparseIntArray.put(i20, i21);
                    if (i22 == i21) {
                        m88Var2.N(i17);
                        return r2;
                    } else if (i21 != ((i22 + 1) & 15)) {
                        mjcVar2.d();
                    }
                }
                if (z2) {
                    int A = m88Var2.A();
                    if ((m88Var2.A() & 64) != 0) {
                        b5 = b4;
                    } else {
                        b5 = r2;
                    }
                    i |= b5;
                    m88Var2.O(A - 1);
                }
                boolean z4 = this.o;
                if (b3 == b4 || z4 || !this.j.get(i20, r2)) {
                    m88Var2.M(i17);
                    mjcVar2.a(i, m88Var2);
                    m88Var2.M(i19);
                }
                if (b3 != b4 && !z4 && this.o && j2 != -1) {
                    this.q = true;
                }
                m88Var2.N(i17);
                return r2;
            }
        }
    }

    @Override
    public final boolean c(defpackage.ab4 r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jjc.c(ab4):boolean");
    }

    @Override
    public final void d(long j, long j2) {
        boolean z;
        yn4 yn4Var;
        boolean z2;
        if (this.a != 2) {
            z = true;
        } else {
            z = false;
        }
        uaf.p(z);
        List list = this.c;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            w5c w5cVar = (w5c) list.get(i);
            if (w5cVar.e() == -9223372036854775807L) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!z2) {
                long d = w5cVar.d();
                if (d != -9223372036854775807L && d != 0 && d != j2) {
                    z2 = true;
                } else {
                    z2 = false;
                }
            }
            if (z2) {
                w5cVar.g(j2);
            }
        }
        if (j2 != 0 && (yn4Var = this.l) != null) {
            yn4Var.d(j2);
        }
        this.d.K(0);
        this.e.clear();
        int i2 = 0;
        while (true) {
            SparseArray sparseArray = this.h;
            if (i2 < sparseArray.size()) {
                ((mjc) sparseArray.valueAt(i2)).d();
                i2++;
            } else {
                this.s = 0;
                return;
            }
        }
    }

    @Override
    public final List e() {
        jv5 jv5Var = lv5.b;
        return gk9.e;
    }

    @Override
    public final void f(bb4 bb4Var) {
        if ((this.b & 1) == 0) {
            bb4Var = new sl4(bb4Var, this.g);
        }
        this.m = bb4Var;
    }

    @Override
    public final za4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
