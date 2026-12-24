package defpackage;

import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public final class prc implements tf4 {
    public final byte a;
    public final int b;
    public final List c;
    public final ye8 d;
    public final SparseIntArray e;
    public final re f;
    public final yyb g;
    public final SparseArray h;
    public final SparseBooleanArray i;
    public final SparseBooleanArray j;
    public final hf9 k;
    public zs4 l;
    public vf4 m;
    public int n;
    public boolean o;
    public boolean p;
    public boolean q;
    public src r;
    public int s;
    public int t;

    public prc(int i, int i2, yyb yybVar, udc udcVar, re reVar) {
        this.f = reVar;
        this.a = i;
        this.b = i2;
        this.g = yybVar;
        if (i != 1 && i != 2) {
            ArrayList arrayList = new ArrayList();
            this.c = arrayList;
            arrayList.add(udcVar);
        } else {
            this.c = Collections.singletonList(udcVar);
        }
        this.d = new ye8(0, new byte[9400]);
        SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
        this.i = sparseBooleanArray;
        this.j = new SparseBooleanArray();
        SparseArray sparseArray = new SparseArray();
        this.h = sparseArray;
        this.e = new SparseIntArray();
        this.k = new hf9((byte) 1);
        this.m = vf4.v;
        this.t = -1;
        sparseBooleanArray.clear();
        sparseArray.clear();
        SparseArray sparseArray2 = new SparseArray();
        int size = sparseArray2.size();
        for (int i3 = 0; i3 < size; i3++) {
            sparseArray.put(sparseArray2.keyAt(i3), (src) sparseArray2.valueAt(i3));
        }
        sparseArray.put(0, new rga(new s8b(this)));
        this.r = null;
    }

    @Override
    public final int b(uf4 uf4Var, w41 w41Var) {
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
        long j2 = ((xg3) uf4Var).c;
        byte b7 = this.a;
        if (b7 == 2) {
            z = true;
        } else {
            z = false;
        }
        if (this.o) {
            int i2 = (j2 > (-1L) ? 1 : (j2 == (-1L) ? 0 : -1));
            long j3 = -9223372036854775807L;
            hf9 hf9Var = this.k;
            if (i2 != 0 && !z && !hf9Var.d) {
                int i3 = this.t;
                udc udcVar = hf9Var.b;
                ye8 ye8Var = hf9Var.c;
                if (i3 <= 0) {
                    hf9Var.a((xg3) uf4Var);
                    return 0;
                } else if (!hf9Var.f) {
                    xg3 xg3Var = (xg3) uf4Var;
                    long j4 = xg3Var.c;
                    int min = (int) Math.min(112800L, j4);
                    long j5 = j4 - min;
                    if (xg3Var.d != j5) {
                        w41Var.a = j5;
                        return 1;
                    }
                    ye8Var.K(min);
                    xg3Var.f = 0;
                    xg3Var.h(ye8Var.a, 0, min, false);
                    int i4 = ye8Var.b;
                    int i5 = ye8Var.c;
                    int i6 = i5 - 188;
                    while (true) {
                        if (i6 < i4) {
                            break;
                        }
                        byte[] bArr = ye8Var.a;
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
                                    long a = lqf.a(ye8Var, i6, i3);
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
                    hf9Var.h = j3;
                    hf9Var.f = true;
                    return 0;
                } else if (hf9Var.h == -9223372036854775807L) {
                    hf9Var.a((xg3) uf4Var);
                    return 0;
                } else if (!hf9Var.e) {
                    xg3 xg3Var2 = (xg3) uf4Var;
                    int min2 = (int) Math.min(112800L, xg3Var2.c);
                    if (xg3Var2.d != 0) {
                        w41Var.a = 0L;
                        return 1;
                    }
                    ye8Var.K(min2);
                    xg3Var2.f = 0;
                    xg3Var2.h(ye8Var.a, 0, min2, false);
                    int i10 = ye8Var.b;
                    int i11 = ye8Var.c;
                    while (true) {
                        if (i10 < i11) {
                            if (ye8Var.a[i10] == 71) {
                                j = lqf.a(ye8Var, i10, i3);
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
                    hf9Var.g = j;
                    hf9Var.e = true;
                    return 0;
                } else {
                    long j6 = hf9Var.g;
                    if (j6 == -9223372036854775807L) {
                        hf9Var.a((xg3) uf4Var);
                        return 0;
                    }
                    hf9Var.i = udcVar.c(hf9Var.h) - udcVar.b(j6);
                    hf9Var.a((xg3) uf4Var);
                    return 0;
                }
            }
            if (!this.p) {
                this.p = true;
                long j7 = hf9Var.i;
                if (j7 != -9223372036854775807L) {
                    b = 1;
                    b2 = b7;
                    z3 = false;
                    zs4 zs4Var = new zs4(new q6g((byte) 14), new lr(this.t, hf9Var.b), j7, 1 + j7, 0L, j2, 188L, 940);
                    this.l = zs4Var;
                    this.m.A1(zs4Var.a);
                } else {
                    b = 1;
                    z3 = false;
                    b2 = b7;
                    this.m.A1(new kf0(j7));
                }
            } else {
                b = 1;
                z3 = false;
                b2 = b7;
            }
            if (this.q) {
                this.q = z3;
                d(0L, 0L);
                if (((xg3) uf4Var).d != 0) {
                    w41Var.a = 0L;
                    return b;
                }
            }
            zs4 zs4Var2 = this.l;
            r2 = z3;
            if (zs4Var2 != null) {
                r2 = z3;
                if (zs4Var2.c != null) {
                    return zs4Var2.a((xg3) uf4Var, w41Var);
                }
            }
        } else {
            b = 1;
            r2 = 0;
            b2 = b7;
        }
        ye8 ye8Var2 = this.d;
        byte[] bArr2 = ye8Var2.a;
        if (9400 - ye8Var2.b < 188) {
            int a2 = ye8Var2.a();
            if (a2 > 0) {
                System.arraycopy(bArr2, ye8Var2.b, bArr2, r2, a2);
            }
            ye8Var2.L(a2, bArr2);
        }
        while (true) {
            int a3 = ye8Var2.a();
            SparseArray sparseArray = this.h;
            if (a3 < 188) {
                int i12 = ye8Var2.c;
                int read = ((xg3) uf4Var).read(bArr2, i12, 9400 - i12);
                if (read == -1) {
                    int i13 = r2;
                    while (i13 < sparseArray.size()) {
                        src srcVar = (src) sparseArray.valueAt(i13);
                        if (srcVar instanceof yn8) {
                            yn8 yn8Var = (yn8) srcVar;
                            if (z && !yn8Var.e()) {
                                b6 = r2;
                            } else {
                                b6 = b;
                            }
                            byte b8 = yn8Var.c;
                            if (((b8 == 3 && yn8Var.j == -1) || b8 == b) && ((!z || !(yn8Var.a instanceof kq5)) && b6 != 0)) {
                                yn8Var.a(1, new ye8());
                            }
                        }
                        i13++;
                        b = 1;
                    }
                    return -1;
                }
                ye8Var2.M(i12 + read);
                b = 1;
            } else {
                int i14 = ye8Var2.b;
                int i15 = ye8Var2.c;
                byte[] bArr3 = ye8Var2.a;
                int i16 = i14;
                while (i16 < i15 && bArr3[i16] != 71) {
                    i16++;
                }
                ye8Var2.N(i16);
                int i17 = i16 + 188;
                src srcVar2 = null;
                if (i17 > i15) {
                    int i18 = (i16 - i14) + this.s;
                    this.s = i18;
                    b3 = b2;
                    b4 = 2;
                    if (b3 == 2 && i18 > 376) {
                        throw bf8.a("Cannot find sync byte. Most likely not a Transport Stream.", null);
                    }
                } else {
                    b3 = b2;
                    b4 = 2;
                    this.s = r2;
                }
                int i19 = ye8Var2.c;
                if (i17 > i19) {
                    return r2;
                }
                int m = ye8Var2.m();
                if ((8388608 & m) != 0) {
                    ye8Var2.N(i17);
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
                    srcVar2 = (src) sparseArray.get(i20);
                }
                if (srcVar2 == null) {
                    ye8Var2.N(i17);
                    return r2;
                }
                if (b3 != b4) {
                    int i21 = m & 15;
                    SparseIntArray sparseIntArray = this.e;
                    int i22 = sparseIntArray.get(i20, i21 - 1);
                    sparseIntArray.put(i20, i21);
                    if (i22 == i21) {
                        ye8Var2.N(i17);
                        return r2;
                    } else if (i21 != ((i22 + 1) & 15)) {
                        srcVar2.c();
                    }
                }
                if (z2) {
                    int A = ye8Var2.A();
                    if ((ye8Var2.A() & 64) != 0) {
                        b5 = b4;
                    } else {
                        b5 = r2;
                    }
                    i |= b5;
                    ye8Var2.O(A - 1);
                }
                boolean z4 = this.o;
                if (b3 == b4 || z4 || !this.j.get(i20, r2)) {
                    ye8Var2.M(i17);
                    srcVar2.a(i, ye8Var2);
                    ye8Var2.M(i19);
                }
                if (b3 != b4 && !z4 && this.o && j2 != -1) {
                    this.q = true;
                }
                ye8Var2.N(i17);
                return r2;
            }
        }
    }

    @Override
    public final boolean c(defpackage.uf4 r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.prc.c(uf4):boolean");
    }

    @Override
    public final void d(long j, long j2) {
        boolean z;
        zs4 zs4Var;
        boolean z2;
        if (this.a != 2) {
            z = true;
        } else {
            z = false;
        }
        alf.q(z);
        List list = this.c;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            udc udcVar = (udc) list.get(i);
            if (udcVar.e() == -9223372036854775807L) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!z2) {
                long d = udcVar.d();
                if (d != -9223372036854775807L && d != 0 && d != j2) {
                    z2 = true;
                } else {
                    z2 = false;
                }
            }
            if (z2) {
                udcVar.g(j2);
            }
        }
        if (j2 != 0 && (zs4Var = this.l) != null) {
            zs4Var.d(j2);
        }
        this.d.K(0);
        this.e.clear();
        int i2 = 0;
        while (true) {
            SparseArray sparseArray = this.h;
            if (i2 < sparseArray.size()) {
                ((src) sparseArray.valueAt(i2)).c();
                i2++;
            } else {
                this.s = 0;
                return;
            }
        }
    }

    @Override
    public final List e() {
        bw4 bw4Var = b16.b;
        return zq9.e;
    }

    @Override
    public final void f(vf4 vf4Var) {
        if ((this.b & 1) == 0) {
            vf4Var = new vq4(vf4Var, this.g);
        }
        this.m = vf4Var;
    }

    @Override
    public final tf4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
