package defpackage;

import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public final class rgc implements bb4 {
    public final byte a;
    public final int b;
    public final List c;
    public final s68 d;
    public final SparseIntArray e;
    public final qd f;
    public final rob g;
    public final SparseArray h;
    public final SparseBooleanArray i;
    public final SparseBooleanArray j;
    public final u69 k;
    public ao4 l;
    public db4 m;
    public int n;
    public boolean o;
    public boolean p;
    public boolean q;
    public ugc r;
    public int s;
    public int t;

    public rgc(int i, int i2, rob robVar, c3c c3cVar, qd qdVar) {
        this.f = qdVar;
        this.a = i;
        this.b = i2;
        this.g = robVar;
        if (i != 1 && i != 2) {
            ArrayList arrayList = new ArrayList();
            this.c = arrayList;
            arrayList.add(c3cVar);
        } else {
            this.c = Collections.singletonList(c3cVar);
        }
        this.d = new s68(0, new byte[9400]);
        SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
        this.i = sparseBooleanArray;
        this.j = new SparseBooleanArray();
        SparseArray sparseArray = new SparseArray();
        this.h = sparseArray;
        this.e = new SparseIntArray();
        this.k = new u69((byte) 1);
        this.m = db4.v;
        this.t = -1;
        sparseBooleanArray.clear();
        sparseArray.clear();
        SparseArray sparseArray2 = new SparseArray();
        int size = sparseArray2.size();
        for (int i3 = 0; i3 < size; i3++) {
            sparseArray.put(sparseArray2.keyAt(i3), (ugc) sparseArray2.valueAt(i3));
        }
        sparseArray.put(0, new i7a(new qgc(this)));
        this.r = null;
    }

    @Override
    public final int b(cb4 cb4Var, e31 e31Var) {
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
        long j2 = ((yd3) cb4Var).c;
        byte b7 = this.a;
        if (b7 == 2) {
            z = true;
        } else {
            z = false;
        }
        if (this.o) {
            int i2 = (j2 > (-1L) ? 1 : (j2 == (-1L) ? 0 : -1));
            long j3 = -9223372036854775807L;
            u69 u69Var = this.k;
            if (i2 != 0 && !z && !u69Var.d) {
                int i3 = this.t;
                c3c c3cVar = u69Var.b;
                s68 s68Var = u69Var.c;
                if (i3 <= 0) {
                    u69Var.a((yd3) cb4Var);
                    return 0;
                } else if (!u69Var.f) {
                    yd3 yd3Var = (yd3) cb4Var;
                    long j4 = yd3Var.c;
                    int min = (int) Math.min(112800L, j4);
                    long j5 = j4 - min;
                    if (yd3Var.d != j5) {
                        e31Var.a = j5;
                        return 1;
                    }
                    s68Var.K(min);
                    yd3Var.f = 0;
                    yd3Var.f(s68Var.a, 0, min, false);
                    int i4 = s68Var.b;
                    int i5 = s68Var.c;
                    int i6 = i5 - 188;
                    while (true) {
                        if (i6 < i4) {
                            break;
                        }
                        byte[] bArr = s68Var.a;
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
                                    long a = zcf.a(s68Var, i6, i3);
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
                    u69Var.h = j3;
                    u69Var.f = true;
                    return 0;
                } else if (u69Var.h == -9223372036854775807L) {
                    u69Var.a((yd3) cb4Var);
                    return 0;
                } else if (!u69Var.e) {
                    yd3 yd3Var2 = (yd3) cb4Var;
                    int min2 = (int) Math.min(112800L, yd3Var2.c);
                    if (yd3Var2.d != 0) {
                        e31Var.a = 0L;
                        return 1;
                    }
                    s68Var.K(min2);
                    yd3Var2.f = 0;
                    yd3Var2.f(s68Var.a, 0, min2, false);
                    int i10 = s68Var.b;
                    int i11 = s68Var.c;
                    while (true) {
                        if (i10 < i11) {
                            if (s68Var.a[i10] == 71) {
                                j = zcf.a(s68Var, i10, i3);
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
                    u69Var.g = j;
                    u69Var.e = true;
                    return 0;
                } else {
                    long j6 = u69Var.g;
                    if (j6 == -9223372036854775807L) {
                        u69Var.a((yd3) cb4Var);
                        return 0;
                    }
                    u69Var.i = c3cVar.c(u69Var.h) - c3cVar.b(j6);
                    u69Var.a((yd3) cb4Var);
                    return 0;
                }
            }
            if (!this.p) {
                this.p = true;
                long j7 = u69Var.i;
                if (j7 != -9223372036854775807L) {
                    b = 1;
                    b2 = b7;
                    z3 = false;
                    ao4 ao4Var = new ao4(new Object(), new kq(this.t, u69Var.b), j7, 1 + j7, 0L, j2, 188L, 940);
                    this.l = ao4Var;
                    this.m.w0(ao4Var.a);
                } else {
                    b = 1;
                    z3 = false;
                    b2 = b7;
                    this.m.w0(new zd0(j7));
                }
            } else {
                b = 1;
                z3 = false;
                b2 = b7;
            }
            if (this.q) {
                this.q = z3;
                d(0L, 0L);
                if (((yd3) cb4Var).d != 0) {
                    e31Var.a = 0L;
                    return b;
                }
            }
            ao4 ao4Var2 = this.l;
            r2 = z3;
            if (ao4Var2 != null) {
                r2 = z3;
                if (ao4Var2.c != null) {
                    return ao4Var2.a((yd3) cb4Var, e31Var);
                }
            }
        } else {
            b = 1;
            r2 = 0;
            b2 = b7;
        }
        s68 s68Var2 = this.d;
        byte[] bArr2 = s68Var2.a;
        if (9400 - s68Var2.b < 188) {
            int a2 = s68Var2.a();
            if (a2 > 0) {
                System.arraycopy(bArr2, s68Var2.b, bArr2, r2, a2);
            }
            s68Var2.L(a2, bArr2);
        }
        while (true) {
            int a3 = s68Var2.a();
            SparseArray sparseArray = this.h;
            if (a3 < 188) {
                int i12 = s68Var2.c;
                int read = ((yd3) cb4Var).read(bArr2, i12, 9400 - i12);
                if (read == -1) {
                    int i13 = r2;
                    while (i13 < sparseArray.size()) {
                        ugc ugcVar = (ugc) sparseArray.valueAt(i13);
                        if (ugcVar instanceof tf8) {
                            tf8 tf8Var = (tf8) ugcVar;
                            if (z && !tf8Var.e()) {
                                b6 = r2;
                            } else {
                                b6 = b;
                            }
                            byte b8 = tf8Var.c;
                            if (((b8 == 3 && tf8Var.j == -1) || b8 == b) && ((!z || !(tf8Var.a instanceof ik5)) && b6 != 0)) {
                                tf8Var.a(1, new s68());
                            }
                        }
                        i13++;
                        b = 1;
                    }
                    return -1;
                }
                s68Var2.M(i12 + read);
                b = 1;
            } else {
                int i14 = s68Var2.b;
                int i15 = s68Var2.c;
                byte[] bArr3 = s68Var2.a;
                int i16 = i14;
                while (i16 < i15 && bArr3[i16] != 71) {
                    i16++;
                }
                s68Var2.N(i16);
                int i17 = i16 + 188;
                ugc ugcVar2 = null;
                if (i17 > i15) {
                    int i18 = (i16 - i14) + this.s;
                    this.s = i18;
                    b3 = b2;
                    b4 = 2;
                    if (b3 == 2 && i18 > 376) {
                        throw v68.a("Cannot find sync byte. Most likely not a Transport Stream.", null);
                    }
                } else {
                    b3 = b2;
                    b4 = 2;
                    this.s = r2;
                }
                int i19 = s68Var2.c;
                if (i17 > i19) {
                    return r2;
                }
                int m = s68Var2.m();
                if ((8388608 & m) != 0) {
                    s68Var2.N(i17);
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
                    ugcVar2 = (ugc) sparseArray.get(i20);
                }
                if (ugcVar2 == null) {
                    s68Var2.N(i17);
                    return r2;
                }
                if (b3 != b4) {
                    int i21 = m & 15;
                    SparseIntArray sparseIntArray = this.e;
                    int i22 = sparseIntArray.get(i20, i21 - 1);
                    sparseIntArray.put(i20, i21);
                    if (i22 == i21) {
                        s68Var2.N(i17);
                        return r2;
                    } else if (i21 != ((i22 + 1) & 15)) {
                        ugcVar2.d();
                    }
                }
                if (z2) {
                    int A = s68Var2.A();
                    if ((s68Var2.A() & 64) != 0) {
                        b5 = b4;
                    } else {
                        b5 = r2;
                    }
                    i |= b5;
                    s68Var2.O(A - 1);
                }
                boolean z4 = this.o;
                if (b3 == b4 || z4 || !this.j.get(i20, r2)) {
                    s68Var2.M(i17);
                    ugcVar2.a(i, s68Var2);
                    s68Var2.M(i19);
                }
                if (b3 != b4 && !z4 && this.o && j2 != -1) {
                    this.q = true;
                }
                s68Var2.N(i17);
                return r2;
            }
        }
    }

    @Override
    public final boolean c(defpackage.cb4 r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rgc.c(cb4):boolean");
    }

    @Override
    public final void d(long j, long j2) {
        boolean z;
        ao4 ao4Var;
        boolean z2;
        if (this.a != 2) {
            z = true;
        } else {
            z = false;
        }
        k7f.p(z);
        List list = this.c;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            c3c c3cVar = (c3c) list.get(i);
            if (c3cVar.e() == -9223372036854775807L) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!z2) {
                long d = c3cVar.d();
                if (d != -9223372036854775807L && d != 0 && d != j2) {
                    z2 = true;
                } else {
                    z2 = false;
                }
            }
            if (z2) {
                c3cVar.g(j2);
            }
        }
        if (j2 != 0 && (ao4Var = this.l) != null) {
            ao4Var.d(j2);
        }
        this.d.K(0);
        this.e.clear();
        int i2 = 0;
        while (true) {
            SparseArray sparseArray = this.h;
            if (i2 < sparseArray.size()) {
                ((ugc) sparseArray.valueAt(i2)).d();
                i2++;
            } else {
                this.s = 0;
                return;
            }
        }
    }

    @Override
    public final List e() {
        wu5 wu5Var = yu5.b;
        return ii9.e;
    }

    @Override
    public final void f(db4 db4Var) {
        if ((this.b & 1) == 0) {
            db4Var = new vl4(db4Var, this.g);
        }
        this.m = db4Var;
    }

    @Override
    public final bb4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
