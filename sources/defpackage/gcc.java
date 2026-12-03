package defpackage;

import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public final class gcc implements ea4 {
    public final byte a;
    public final int b;
    public final List c;
    public final c38 d;
    public final SparseIntArray e;
    public final ld f;
    public final lkb g;
    public final SparseArray h;
    public final SparseBooleanArray i;
    public final SparseBooleanArray j;
    public final z29 k;
    public vm4 l;
    public ga4 m;
    public int n;
    public boolean o;
    public boolean p;
    public boolean q;
    public jcc r;
    public int s;
    public int t;

    public gcc(int i, int i2, lkb lkbVar, ryb rybVar, ld ldVar) {
        this.f = ldVar;
        this.a = i;
        this.b = i2;
        this.g = lkbVar;
        if (i != 1 && i != 2) {
            ArrayList arrayList = new ArrayList();
            this.c = arrayList;
            arrayList.add(rybVar);
        } else {
            this.c = Collections.singletonList(rybVar);
        }
        this.d = new c38(0, new byte[9400]);
        SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
        this.i = sparseBooleanArray;
        this.j = new SparseBooleanArray();
        SparseArray sparseArray = new SparseArray();
        this.h = sparseArray;
        this.e = new SparseIntArray();
        this.k = new z29((byte) 1);
        this.m = ga4.v;
        this.t = -1;
        sparseBooleanArray.clear();
        sparseArray.clear();
        SparseArray sparseArray2 = new SparseArray();
        int size = sparseArray2.size();
        for (int i3 = 0; i3 < size; i3++) {
            sparseArray.put(sparseArray2.keyAt(i3), (jcc) sparseArray2.valueAt(i3));
        }
        sparseArray.put(0, new w3a(new pib(this)));
        this.r = null;
    }

    @Override
    public final int b(fa4 fa4Var, t21 t21Var) {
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
        long j2 = ((bd3) fa4Var).c;
        byte b7 = this.a;
        if (b7 == 2) {
            z = true;
        } else {
            z = false;
        }
        if (this.o) {
            int i2 = (j2 > (-1L) ? 1 : (j2 == (-1L) ? 0 : -1));
            long j3 = -9223372036854775807L;
            z29 z29Var = this.k;
            if (i2 != 0 && !z && !z29Var.d) {
                int i3 = this.t;
                ryb rybVar = z29Var.b;
                c38 c38Var = z29Var.c;
                if (i3 <= 0) {
                    z29Var.a((bd3) fa4Var);
                    return 0;
                } else if (!z29Var.f) {
                    bd3 bd3Var = (bd3) fa4Var;
                    long j4 = bd3Var.c;
                    int min = (int) Math.min(112800L, j4);
                    long j5 = j4 - min;
                    if (bd3Var.d != j5) {
                        t21Var.a = j5;
                        return 1;
                    }
                    c38Var.K(min);
                    bd3Var.f = 0;
                    bd3Var.d(c38Var.a, 0, min, false);
                    int i4 = c38Var.b;
                    int i5 = c38Var.c;
                    int i6 = i5 - 188;
                    while (true) {
                        if (i6 < i4) {
                            break;
                        }
                        byte[] bArr = c38Var.a;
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
                                    long a = f8f.a(c38Var, i6, i3);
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
                    z29Var.h = j3;
                    z29Var.f = true;
                    return 0;
                } else if (z29Var.h == -9223372036854775807L) {
                    z29Var.a((bd3) fa4Var);
                    return 0;
                } else if (!z29Var.e) {
                    bd3 bd3Var2 = (bd3) fa4Var;
                    int min2 = (int) Math.min(112800L, bd3Var2.c);
                    if (bd3Var2.d != 0) {
                        t21Var.a = 0L;
                        return 1;
                    }
                    c38Var.K(min2);
                    bd3Var2.f = 0;
                    bd3Var2.d(c38Var.a, 0, min2, false);
                    int i10 = c38Var.b;
                    int i11 = c38Var.c;
                    while (true) {
                        if (i10 < i11) {
                            if (c38Var.a[i10] == 71) {
                                j = f8f.a(c38Var, i10, i3);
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
                    z29Var.g = j;
                    z29Var.e = true;
                    return 0;
                } else {
                    long j6 = z29Var.g;
                    if (j6 == -9223372036854775807L) {
                        z29Var.a((bd3) fa4Var);
                        return 0;
                    }
                    z29Var.i = rybVar.c(z29Var.h) - rybVar.b(j6);
                    z29Var.a((bd3) fa4Var);
                    return 0;
                }
            }
            if (!this.p) {
                this.p = true;
                long j7 = z29Var.i;
                if (j7 != -9223372036854775807L) {
                    b = 1;
                    b2 = b7;
                    z3 = false;
                    vm4 vm4Var = new vm4(new Object(), new wp(this.t, z29Var.b), j7, 1 + j7, 0L, j2, 188L, 940);
                    this.l = vm4Var;
                    this.m.m0(vm4Var.a);
                } else {
                    b = 1;
                    z3 = false;
                    b2 = b7;
                    this.m.m0(new nd0(j7));
                }
            } else {
                b = 1;
                z3 = false;
                b2 = b7;
            }
            if (this.q) {
                this.q = z3;
                d(0L, 0L);
                if (((bd3) fa4Var).d != 0) {
                    t21Var.a = 0L;
                    return b;
                }
            }
            vm4 vm4Var2 = this.l;
            r2 = z3;
            if (vm4Var2 != null) {
                r2 = z3;
                if (vm4Var2.c != null) {
                    return vm4Var2.a((bd3) fa4Var, t21Var);
                }
            }
        } else {
            b = 1;
            r2 = 0;
            b2 = b7;
        }
        c38 c38Var2 = this.d;
        byte[] bArr2 = c38Var2.a;
        if (9400 - c38Var2.b < 188) {
            int a2 = c38Var2.a();
            if (a2 > 0) {
                System.arraycopy(bArr2, c38Var2.b, bArr2, r2, a2);
            }
            c38Var2.L(a2, bArr2);
        }
        while (true) {
            int a3 = c38Var2.a();
            SparseArray sparseArray = this.h;
            if (a3 < 188) {
                int i12 = c38Var2.c;
                int read = ((bd3) fa4Var).read(bArr2, i12, 9400 - i12);
                if (read == -1) {
                    int i13 = r2;
                    while (i13 < sparseArray.size()) {
                        jcc jccVar = (jcc) sparseArray.valueAt(i13);
                        if (jccVar instanceof cc8) {
                            cc8 cc8Var = (cc8) jccVar;
                            if (z && !cc8Var.e()) {
                                b6 = r2;
                            } else {
                                b6 = b;
                            }
                            byte b8 = cc8Var.c;
                            if (((b8 == 3 && cc8Var.j == -1) || b8 == b) && ((!z || !(cc8Var.a instanceof sh5)) && b6 != 0)) {
                                cc8Var.a(1, new c38());
                            }
                        }
                        i13++;
                        b = 1;
                    }
                    return -1;
                }
                c38Var2.M(i12 + read);
                b = 1;
            } else {
                int i14 = c38Var2.b;
                int i15 = c38Var2.c;
                byte[] bArr3 = c38Var2.a;
                int i16 = i14;
                while (i16 < i15 && bArr3[i16] != 71) {
                    i16++;
                }
                c38Var2.N(i16);
                int i17 = i16 + 188;
                jcc jccVar2 = null;
                if (i17 > i15) {
                    int i18 = (i16 - i14) + this.s;
                    this.s = i18;
                    b3 = b2;
                    b4 = 2;
                    if (b3 == 2 && i18 > 376) {
                        throw f38.a("Cannot find sync byte. Most likely not a Transport Stream.", null);
                    }
                } else {
                    b3 = b2;
                    b4 = 2;
                    this.s = r2;
                }
                int i19 = c38Var2.c;
                if (i17 > i19) {
                    return r2;
                }
                int m = c38Var2.m();
                if ((8388608 & m) != 0) {
                    c38Var2.N(i17);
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
                    jccVar2 = (jcc) sparseArray.get(i20);
                }
                if (jccVar2 == null) {
                    c38Var2.N(i17);
                    return r2;
                }
                if (b3 != b4) {
                    int i21 = m & 15;
                    SparseIntArray sparseIntArray = this.e;
                    int i22 = sparseIntArray.get(i20, i21 - 1);
                    sparseIntArray.put(i20, i21);
                    if (i22 == i21) {
                        c38Var2.N(i17);
                        return r2;
                    } else if (i21 != ((i22 + 1) & 15)) {
                        jccVar2.d();
                    }
                }
                if (z2) {
                    int A = c38Var2.A();
                    if ((c38Var2.A() & 64) != 0) {
                        b5 = b4;
                    } else {
                        b5 = r2;
                    }
                    i |= b5;
                    c38Var2.O(A - 1);
                }
                boolean z4 = this.o;
                if (b3 == b4 || z4 || !this.j.get(i20, r2)) {
                    c38Var2.M(i17);
                    jccVar2.a(i, c38Var2);
                    c38Var2.M(i19);
                }
                if (b3 != b4 && !z4 && this.o && j2 != -1) {
                    this.q = true;
                }
                c38Var2.N(i17);
                return r2;
            }
        }
    }

    @Override
    public final boolean c(defpackage.fa4 r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gcc.c(fa4):boolean");
    }

    @Override
    public final void d(long j, long j2) {
        boolean z;
        vm4 vm4Var;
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
        if (j2 != 0 && (vm4Var = this.l) != null) {
            vm4Var.d(j2);
        }
        this.d.K(0);
        this.e.clear();
        int i2 = 0;
        while (true) {
            SparseArray sparseArray = this.h;
            if (i2 < sparseArray.size()) {
                ((jcc) sparseArray.valueAt(i2)).d();
                i2++;
            } else {
                this.s = 0;
                return;
            }
        }
    }

    @Override
    public final List e() {
        gs5 gs5Var = is5.b;
        return se9.e;
    }

    @Override
    public final void f(ga4 ga4Var) {
        if ((this.b & 1) == 0) {
            ga4Var = new pk4(ga4Var, this.g);
        }
        this.m = ga4Var;
    }

    @Override
    public final ea4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
