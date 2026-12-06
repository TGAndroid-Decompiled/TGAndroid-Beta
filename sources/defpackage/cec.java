package defpackage;

import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public final class cec implements ia4 {
    public final byte a;
    public final int b;
    public final List c;
    public final r48 d;
    public final SparseIntArray e;
    public final rd f;
    public final hmb g;
    public final SparseArray h;
    public final SparseBooleanArray i;
    public final SparseBooleanArray j;
    public final r49 k;
    public hn4 l;
    public ka4 m;
    public int n;
    public boolean o;
    public boolean p;
    public boolean q;
    public fec r;
    public int s;
    public int t;

    public cec(int i, int i2, hmb hmbVar, o0c o0cVar, rd rdVar) {
        this.f = rdVar;
        this.a = i;
        this.b = i2;
        this.g = hmbVar;
        if (i != 1 && i != 2) {
            ArrayList arrayList = new ArrayList();
            this.c = arrayList;
            arrayList.add(o0cVar);
        } else {
            this.c = Collections.singletonList(o0cVar);
        }
        this.d = new r48(0, new byte[9400]);
        SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
        this.i = sparseBooleanArray;
        this.j = new SparseBooleanArray();
        SparseArray sparseArray = new SparseArray();
        this.h = sparseArray;
        this.e = new SparseIntArray();
        this.k = new r49((byte) 1);
        this.m = ka4.v;
        this.t = -1;
        sparseBooleanArray.clear();
        sparseArray.clear();
        SparseArray sparseArray2 = new SparseArray();
        int size = sparseArray2.size();
        for (int i3 = 0; i3 < size; i3++) {
            sparseArray.put(sparseArray2.keyAt(i3), (fec) sparseArray2.valueAt(i3));
        }
        sparseArray.put(0, new p5a(new bec(this)));
        this.r = null;
    }

    @Override
    public final int b(ja4 ja4Var, z21 z21Var) {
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
        long j2 = ((hd3) ja4Var).c;
        byte b7 = this.a;
        if (b7 == 2) {
            z = true;
        } else {
            z = false;
        }
        if (this.o) {
            int i2 = (j2 > (-1L) ? 1 : (j2 == (-1L) ? 0 : -1));
            long j3 = -9223372036854775807L;
            r49 r49Var = this.k;
            if (i2 != 0 && !z && !r49Var.d) {
                int i3 = this.t;
                o0c o0cVar = r49Var.b;
                r48 r48Var = r49Var.c;
                if (i3 <= 0) {
                    r49Var.a((hd3) ja4Var);
                    return 0;
                } else if (!r49Var.f) {
                    hd3 hd3Var = (hd3) ja4Var;
                    long j4 = hd3Var.c;
                    int min = (int) Math.min(112800L, j4);
                    long j5 = j4 - min;
                    if (hd3Var.d != j5) {
                        z21Var.a = j5;
                        return 1;
                    }
                    r48Var.K(min);
                    hd3Var.f = 0;
                    hd3Var.d(r48Var.a, 0, min, false);
                    int i4 = r48Var.b;
                    int i5 = r48Var.c;
                    int i6 = i5 - 188;
                    while (true) {
                        if (i6 < i4) {
                            break;
                        }
                        byte[] bArr = r48Var.a;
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
                                    long a = faf.a(r48Var, i6, i3);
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
                    r49Var.h = j3;
                    r49Var.f = true;
                    return 0;
                } else if (r49Var.h == -9223372036854775807L) {
                    r49Var.a((hd3) ja4Var);
                    return 0;
                } else if (!r49Var.e) {
                    hd3 hd3Var2 = (hd3) ja4Var;
                    int min2 = (int) Math.min(112800L, hd3Var2.c);
                    if (hd3Var2.d != 0) {
                        z21Var.a = 0L;
                        return 1;
                    }
                    r48Var.K(min2);
                    hd3Var2.f = 0;
                    hd3Var2.d(r48Var.a, 0, min2, false);
                    int i10 = r48Var.b;
                    int i11 = r48Var.c;
                    while (true) {
                        if (i10 < i11) {
                            if (r48Var.a[i10] == 71) {
                                j = faf.a(r48Var, i10, i3);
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
                    r49Var.g = j;
                    r49Var.e = true;
                    return 0;
                } else {
                    long j6 = r49Var.g;
                    if (j6 == -9223372036854775807L) {
                        r49Var.a((hd3) ja4Var);
                        return 0;
                    }
                    r49Var.i = o0cVar.c(r49Var.h) - o0cVar.b(j6);
                    r49Var.a((hd3) ja4Var);
                    return 0;
                }
            }
            if (!this.p) {
                this.p = true;
                long j7 = r49Var.i;
                if (j7 != -9223372036854775807L) {
                    b = 1;
                    b2 = b7;
                    z3 = false;
                    hn4 hn4Var = new hn4(new Object(), new cq(this.t, r49Var.b), j7, 1 + j7, 0L, j2, 188L, 940);
                    this.l = hn4Var;
                    this.m.l0(hn4Var.a);
                } else {
                    b = 1;
                    z3 = false;
                    b2 = b7;
                    this.m.l0(new td0(j7));
                }
            } else {
                b = 1;
                z3 = false;
                b2 = b7;
            }
            if (this.q) {
                this.q = z3;
                d(0L, 0L);
                if (((hd3) ja4Var).d != 0) {
                    z21Var.a = 0L;
                    return b;
                }
            }
            hn4 hn4Var2 = this.l;
            r2 = z3;
            if (hn4Var2 != null) {
                r2 = z3;
                if (hn4Var2.c != null) {
                    return hn4Var2.a((hd3) ja4Var, z21Var);
                }
            }
        } else {
            b = 1;
            r2 = 0;
            b2 = b7;
        }
        r48 r48Var2 = this.d;
        byte[] bArr2 = r48Var2.a;
        if (9400 - r48Var2.b < 188) {
            int a2 = r48Var2.a();
            if (a2 > 0) {
                System.arraycopy(bArr2, r48Var2.b, bArr2, r2, a2);
            }
            r48Var2.L(a2, bArr2);
        }
        while (true) {
            int a3 = r48Var2.a();
            SparseArray sparseArray = this.h;
            if (a3 < 188) {
                int i12 = r48Var2.c;
                int read = ((hd3) ja4Var).read(bArr2, i12, 9400 - i12);
                if (read == -1) {
                    int i13 = r2;
                    while (i13 < sparseArray.size()) {
                        fec fecVar = (fec) sparseArray.valueAt(i13);
                        if (fecVar instanceof sd8) {
                            sd8 sd8Var = (sd8) fecVar;
                            if (z && !sd8Var.e()) {
                                b6 = r2;
                            } else {
                                b6 = b;
                            }
                            byte b8 = sd8Var.c;
                            if (((b8 == 3 && sd8Var.j == -1) || b8 == b) && ((!z || !(sd8Var.a instanceof ii5)) && b6 != 0)) {
                                sd8Var.a(1, new r48());
                            }
                        }
                        i13++;
                        b = 1;
                    }
                    return -1;
                }
                r48Var2.M(i12 + read);
                b = 1;
            } else {
                int i14 = r48Var2.b;
                int i15 = r48Var2.c;
                byte[] bArr3 = r48Var2.a;
                int i16 = i14;
                while (i16 < i15 && bArr3[i16] != 71) {
                    i16++;
                }
                r48Var2.N(i16);
                int i17 = i16 + 188;
                fec fecVar2 = null;
                if (i17 > i15) {
                    int i18 = (i16 - i14) + this.s;
                    this.s = i18;
                    b3 = b2;
                    b4 = 2;
                    if (b3 == 2 && i18 > 376) {
                        throw u48.a("Cannot find sync byte. Most likely not a Transport Stream.", null);
                    }
                } else {
                    b3 = b2;
                    b4 = 2;
                    this.s = r2;
                }
                int i19 = r48Var2.c;
                if (i17 > i19) {
                    return r2;
                }
                int m = r48Var2.m();
                if ((8388608 & m) != 0) {
                    r48Var2.N(i17);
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
                    fecVar2 = (fec) sparseArray.get(i20);
                }
                if (fecVar2 == null) {
                    r48Var2.N(i17);
                    return r2;
                }
                if (b3 != b4) {
                    int i21 = m & 15;
                    SparseIntArray sparseIntArray = this.e;
                    int i22 = sparseIntArray.get(i20, i21 - 1);
                    sparseIntArray.put(i20, i21);
                    if (i22 == i21) {
                        r48Var2.N(i17);
                        return r2;
                    } else if (i21 != ((i22 + 1) & 15)) {
                        fecVar2.d();
                    }
                }
                if (z2) {
                    int A = r48Var2.A();
                    if ((r48Var2.A() & 64) != 0) {
                        b5 = b4;
                    } else {
                        b5 = r2;
                    }
                    i |= b5;
                    r48Var2.O(A - 1);
                }
                boolean z4 = this.o;
                if (b3 == b4 || z4 || !this.j.get(i20, r2)) {
                    r48Var2.M(i17);
                    fecVar2.a(i, r48Var2);
                    r48Var2.M(i19);
                }
                if (b3 != b4 && !z4 && this.o && j2 != -1) {
                    this.q = true;
                }
                r48Var2.N(i17);
                return r2;
            }
        }
    }

    @Override
    public final boolean c(defpackage.ja4 r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cec.c(ja4):boolean");
    }

    @Override
    public final void d(long j, long j2) {
        boolean z;
        hn4 hn4Var;
        boolean z2;
        if (this.a != 2) {
            z = true;
        } else {
            z = false;
        }
        u4f.p(z);
        List list = this.c;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            o0c o0cVar = (o0c) list.get(i);
            if (o0cVar.e() == -9223372036854775807L) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!z2) {
                long d = o0cVar.d();
                if (d != -9223372036854775807L && d != 0 && d != j2) {
                    z2 = true;
                } else {
                    z2 = false;
                }
            }
            if (z2) {
                o0cVar.g(j2);
            }
        }
        if (j2 != 0 && (hn4Var = this.l) != null) {
            hn4Var.d(j2);
        }
        this.d.K(0);
        this.e.clear();
        int i2 = 0;
        while (true) {
            SparseArray sparseArray = this.h;
            if (i2 < sparseArray.size()) {
                ((fec) sparseArray.valueAt(i2)).d();
                i2++;
            } else {
                this.s = 0;
                return;
            }
        }
    }

    @Override
    public final List e() {
        ws5 ws5Var = ys5.b;
        return ig9.e;
    }

    @Override
    public final void f(ka4 ka4Var) {
        if ((this.b & 1) == 0) {
            ka4Var = new dl4(ka4Var, this.g);
        }
        this.m = ka4Var;
    }

    @Override
    public final ia4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
