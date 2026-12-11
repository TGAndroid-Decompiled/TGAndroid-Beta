package defpackage;

import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public final class rec implements la4 {
    public final byte a;
    public final int b;
    public final List c;
    public final o58 d;
    public final SparseIntArray e;
    public final pd f;
    public final zmb g;
    public final SparseArray h;
    public final SparseBooleanArray i;
    public final SparseBooleanArray j;
    public final q59 k;
    public kn4 l;
    public na4 m;
    public int n;
    public boolean o;
    public boolean p;
    public boolean q;
    public uec r;
    public int s;
    public int t;

    public rec(int i, int i2, zmb zmbVar, d1c d1cVar, pd pdVar) {
        this.f = pdVar;
        this.a = i;
        this.b = i2;
        this.g = zmbVar;
        if (i != 1 && i != 2) {
            ArrayList arrayList = new ArrayList();
            this.c = arrayList;
            arrayList.add(d1cVar);
        } else {
            this.c = Collections.singletonList(d1cVar);
        }
        this.d = new o58(0, new byte[9400]);
        SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
        this.i = sparseBooleanArray;
        this.j = new SparseBooleanArray();
        SparseArray sparseArray = new SparseArray();
        this.h = sparseArray;
        this.e = new SparseIntArray();
        this.k = new q59((byte) 1);
        this.m = na4.v;
        this.t = -1;
        sparseBooleanArray.clear();
        sparseArray.clear();
        SparseArray sparseArray2 = new SparseArray();
        int size = sparseArray2.size();
        for (int i3 = 0; i3 < size; i3++) {
            sparseArray.put(sparseArray2.keyAt(i3), (uec) sparseArray2.valueAt(i3));
        }
        sparseArray.put(0, new b6a(new qec(this)));
        this.r = null;
    }

    @Override
    public final int b(ma4 ma4Var, e31 e31Var) {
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
        long j2 = ((kd3) ma4Var).c;
        byte b7 = this.a;
        if (b7 == 2) {
            z = true;
        } else {
            z = false;
        }
        if (this.o) {
            int i2 = (j2 > (-1L) ? 1 : (j2 == (-1L) ? 0 : -1));
            long j3 = -9223372036854775807L;
            q59 q59Var = this.k;
            if (i2 != 0 && !z && !q59Var.d) {
                int i3 = this.t;
                d1c d1cVar = q59Var.b;
                o58 o58Var = q59Var.c;
                if (i3 <= 0) {
                    q59Var.a((kd3) ma4Var);
                    return 0;
                } else if (!q59Var.f) {
                    kd3 kd3Var = (kd3) ma4Var;
                    long j4 = kd3Var.c;
                    int min = (int) Math.min(112800L, j4);
                    long j5 = j4 - min;
                    if (kd3Var.d != j5) {
                        e31Var.a = j5;
                        return 1;
                    }
                    o58Var.K(min);
                    kd3Var.f = 0;
                    kd3Var.d(o58Var.a, 0, min, false);
                    int i4 = o58Var.b;
                    int i5 = o58Var.c;
                    int i6 = i5 - 188;
                    while (true) {
                        if (i6 < i4) {
                            break;
                        }
                        byte[] bArr = o58Var.a;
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
                                    long a = uaf.a(o58Var, i6, i3);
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
                    q59Var.h = j3;
                    q59Var.f = true;
                    return 0;
                } else if (q59Var.h == -9223372036854775807L) {
                    q59Var.a((kd3) ma4Var);
                    return 0;
                } else if (!q59Var.e) {
                    kd3 kd3Var2 = (kd3) ma4Var;
                    int min2 = (int) Math.min(112800L, kd3Var2.c);
                    if (kd3Var2.d != 0) {
                        e31Var.a = 0L;
                        return 1;
                    }
                    o58Var.K(min2);
                    kd3Var2.f = 0;
                    kd3Var2.d(o58Var.a, 0, min2, false);
                    int i10 = o58Var.b;
                    int i11 = o58Var.c;
                    while (true) {
                        if (i10 < i11) {
                            if (o58Var.a[i10] == 71) {
                                j = uaf.a(o58Var, i10, i3);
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
                    q59Var.g = j;
                    q59Var.e = true;
                    return 0;
                } else {
                    long j6 = q59Var.g;
                    if (j6 == -9223372036854775807L) {
                        q59Var.a((kd3) ma4Var);
                        return 0;
                    }
                    q59Var.i = d1cVar.c(q59Var.h) - d1cVar.b(j6);
                    q59Var.a((kd3) ma4Var);
                    return 0;
                }
            }
            if (!this.p) {
                this.p = true;
                long j7 = q59Var.i;
                if (j7 != -9223372036854775807L) {
                    b = 1;
                    b2 = b7;
                    z3 = false;
                    kn4 kn4Var = new kn4(new Object(), new jq(this.t, q59Var.b), j7, 1 + j7, 0L, j2, 188L, 940);
                    this.l = kn4Var;
                    this.m.Q0(kn4Var.a);
                } else {
                    b = 1;
                    z3 = false;
                    b2 = b7;
                    this.m.Q0(new yd0(j7));
                }
            } else {
                b = 1;
                z3 = false;
                b2 = b7;
            }
            if (this.q) {
                this.q = z3;
                d(0L, 0L);
                if (((kd3) ma4Var).d != 0) {
                    e31Var.a = 0L;
                    return b;
                }
            }
            kn4 kn4Var2 = this.l;
            r2 = z3;
            if (kn4Var2 != null) {
                r2 = z3;
                if (kn4Var2.c != null) {
                    return kn4Var2.a((kd3) ma4Var, e31Var);
                }
            }
        } else {
            b = 1;
            r2 = 0;
            b2 = b7;
        }
        o58 o58Var2 = this.d;
        byte[] bArr2 = o58Var2.a;
        if (9400 - o58Var2.b < 188) {
            int a2 = o58Var2.a();
            if (a2 > 0) {
                System.arraycopy(bArr2, o58Var2.b, bArr2, r2, a2);
            }
            o58Var2.L(a2, bArr2);
        }
        while (true) {
            int a3 = o58Var2.a();
            SparseArray sparseArray = this.h;
            if (a3 < 188) {
                int i12 = o58Var2.c;
                int read = ((kd3) ma4Var).read(bArr2, i12, 9400 - i12);
                if (read == -1) {
                    int i13 = r2;
                    while (i13 < sparseArray.size()) {
                        uec uecVar = (uec) sparseArray.valueAt(i13);
                        if (uecVar instanceof oe8) {
                            oe8 oe8Var = (oe8) uecVar;
                            if (z && !oe8Var.e()) {
                                b6 = r2;
                            } else {
                                b6 = b;
                            }
                            byte b8 = oe8Var.c;
                            if (((b8 == 3 && oe8Var.j == -1) || b8 == b) && ((!z || !(oe8Var.a instanceof lj5)) && b6 != 0)) {
                                oe8Var.a(1, new o58());
                            }
                        }
                        i13++;
                        b = 1;
                    }
                    return -1;
                }
                o58Var2.M(i12 + read);
                b = 1;
            } else {
                int i14 = o58Var2.b;
                int i15 = o58Var2.c;
                byte[] bArr3 = o58Var2.a;
                int i16 = i14;
                while (i16 < i15 && bArr3[i16] != 71) {
                    i16++;
                }
                o58Var2.N(i16);
                int i17 = i16 + 188;
                uec uecVar2 = null;
                if (i17 > i15) {
                    int i18 = (i16 - i14) + this.s;
                    this.s = i18;
                    b3 = b2;
                    b4 = 2;
                    if (b3 == 2 && i18 > 376) {
                        throw r58.a("Cannot find sync byte. Most likely not a Transport Stream.", null);
                    }
                } else {
                    b3 = b2;
                    b4 = 2;
                    this.s = r2;
                }
                int i19 = o58Var2.c;
                if (i17 > i19) {
                    return r2;
                }
                int m = o58Var2.m();
                if ((8388608 & m) != 0) {
                    o58Var2.N(i17);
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
                    uecVar2 = (uec) sparseArray.get(i20);
                }
                if (uecVar2 == null) {
                    o58Var2.N(i17);
                    return r2;
                }
                if (b3 != b4) {
                    int i21 = m & 15;
                    SparseIntArray sparseIntArray = this.e;
                    int i22 = sparseIntArray.get(i20, i21 - 1);
                    sparseIntArray.put(i20, i21);
                    if (i22 == i21) {
                        o58Var2.N(i17);
                        return r2;
                    } else if (i21 != ((i22 + 1) & 15)) {
                        uecVar2.d();
                    }
                }
                if (z2) {
                    int A = o58Var2.A();
                    if ((o58Var2.A() & 64) != 0) {
                        b5 = b4;
                    } else {
                        b5 = r2;
                    }
                    i |= b5;
                    o58Var2.O(A - 1);
                }
                boolean z4 = this.o;
                if (b3 == b4 || z4 || !this.j.get(i20, r2)) {
                    o58Var2.M(i17);
                    uecVar2.a(i, o58Var2);
                    o58Var2.M(i19);
                }
                if (b3 != b4 && !z4 && this.o && j2 != -1) {
                    this.q = true;
                }
                o58Var2.N(i17);
                return r2;
            }
        }
    }

    @Override
    public final boolean c(defpackage.ma4 r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rec.c(ma4):boolean");
    }

    @Override
    public final void d(long j, long j2) {
        boolean z;
        kn4 kn4Var;
        boolean z2;
        if (this.a != 2) {
            z = true;
        } else {
            z = false;
        }
        g5f.p(z);
        List list = this.c;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            d1c d1cVar = (d1c) list.get(i);
            if (d1cVar.e() == -9223372036854775807L) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!z2) {
                long d = d1cVar.d();
                if (d != -9223372036854775807L && d != 0 && d != j2) {
                    z2 = true;
                } else {
                    z2 = false;
                }
            }
            if (z2) {
                d1cVar.g(j2);
            }
        }
        if (j2 != 0 && (kn4Var = this.l) != null) {
            kn4Var.d(j2);
        }
        this.d.K(0);
        this.e.clear();
        int i2 = 0;
        while (true) {
            SparseArray sparseArray = this.h;
            if (i2 < sparseArray.size()) {
                ((uec) sparseArray.valueAt(i2)).d();
                i2++;
            } else {
                this.s = 0;
                return;
            }
        }
    }

    @Override
    public final List e() {
        zt5 zt5Var = bu5.b;
        return dh9.e;
    }

    @Override
    public final void f(na4 na4Var) {
        if ((this.b & 1) == 0) {
            na4Var = new hl4(na4Var, this.g);
        }
        this.m = na4Var;
    }

    @Override
    public final la4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
