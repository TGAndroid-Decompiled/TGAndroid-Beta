package defpackage;

import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public final class tgc implements cb4 {
    public final byte a;
    public final int b;
    public final List c;
    public final t68 d;
    public final SparseIntArray e;
    public final qd f;
    public final uob g;
    public final SparseArray h;
    public final SparseBooleanArray i;
    public final SparseBooleanArray j;
    public final v69 k;
    public bo4 l;
    public eb4 m;
    public int n;
    public boolean o;
    public boolean p;
    public boolean q;
    public wgc r;
    public int s;
    public int t;

    public tgc(int i, int i2, uob uobVar, e3c e3cVar, qd qdVar) {
        this.f = qdVar;
        this.a = i;
        this.b = i2;
        this.g = uobVar;
        if (i != 1 && i != 2) {
            ArrayList arrayList = new ArrayList();
            this.c = arrayList;
            arrayList.add(e3cVar);
        } else {
            this.c = Collections.singletonList(e3cVar);
        }
        this.d = new t68(0, new byte[9400]);
        SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
        this.i = sparseBooleanArray;
        this.j = new SparseBooleanArray();
        SparseArray sparseArray = new SparseArray();
        this.h = sparseArray;
        this.e = new SparseIntArray();
        this.k = new v69((byte) 1);
        this.m = eb4.v;
        this.t = -1;
        sparseBooleanArray.clear();
        sparseArray.clear();
        SparseArray sparseArray2 = new SparseArray();
        int size = sparseArray2.size();
        for (int i3 = 0; i3 < size; i3++) {
            sparseArray.put(sparseArray2.keyAt(i3), (wgc) sparseArray2.valueAt(i3));
        }
        sparseArray.put(0, new j7a(new sgc(this)));
        this.r = null;
    }

    @Override
    public final int b(db4 db4Var, e31 e31Var) {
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
        long j2 = ((yd3) db4Var).c;
        byte b7 = this.a;
        if (b7 == 2) {
            z = true;
        } else {
            z = false;
        }
        if (this.o) {
            int i2 = (j2 > (-1L) ? 1 : (j2 == (-1L) ? 0 : -1));
            long j3 = -9223372036854775807L;
            v69 v69Var = this.k;
            if (i2 != 0 && !z && !v69Var.d) {
                int i3 = this.t;
                e3c e3cVar = v69Var.b;
                t68 t68Var = v69Var.c;
                if (i3 <= 0) {
                    v69Var.a((yd3) db4Var);
                    return 0;
                } else if (!v69Var.f) {
                    yd3 yd3Var = (yd3) db4Var;
                    long j4 = yd3Var.c;
                    int min = (int) Math.min(112800L, j4);
                    long j5 = j4 - min;
                    if (yd3Var.d != j5) {
                        e31Var.a = j5;
                        return 1;
                    }
                    t68Var.K(min);
                    yd3Var.f = 0;
                    yd3Var.f(t68Var.a, 0, min, false);
                    int i4 = t68Var.b;
                    int i5 = t68Var.c;
                    int i6 = i5 - 188;
                    while (true) {
                        if (i6 < i4) {
                            break;
                        }
                        byte[] bArr = t68Var.a;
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
                                    long a = bdf.a(t68Var, i6, i3);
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
                    v69Var.h = j3;
                    v69Var.f = true;
                    return 0;
                } else if (v69Var.h == -9223372036854775807L) {
                    v69Var.a((yd3) db4Var);
                    return 0;
                } else if (!v69Var.e) {
                    yd3 yd3Var2 = (yd3) db4Var;
                    int min2 = (int) Math.min(112800L, yd3Var2.c);
                    if (yd3Var2.d != 0) {
                        e31Var.a = 0L;
                        return 1;
                    }
                    t68Var.K(min2);
                    yd3Var2.f = 0;
                    yd3Var2.f(t68Var.a, 0, min2, false);
                    int i10 = t68Var.b;
                    int i11 = t68Var.c;
                    while (true) {
                        if (i10 < i11) {
                            if (t68Var.a[i10] == 71) {
                                j = bdf.a(t68Var, i10, i3);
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
                    v69Var.g = j;
                    v69Var.e = true;
                    return 0;
                } else {
                    long j6 = v69Var.g;
                    if (j6 == -9223372036854775807L) {
                        v69Var.a((yd3) db4Var);
                        return 0;
                    }
                    v69Var.i = e3cVar.c(v69Var.h) - e3cVar.b(j6);
                    v69Var.a((yd3) db4Var);
                    return 0;
                }
            }
            if (!this.p) {
                this.p = true;
                long j7 = v69Var.i;
                if (j7 != -9223372036854775807L) {
                    b = 1;
                    b2 = b7;
                    z3 = false;
                    bo4 bo4Var = new bo4(new Object(), new kq(this.t, v69Var.b), j7, 1 + j7, 0L, j2, 188L, 940);
                    this.l = bo4Var;
                    this.m.w0(bo4Var.a);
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
                if (((yd3) db4Var).d != 0) {
                    e31Var.a = 0L;
                    return b;
                }
            }
            bo4 bo4Var2 = this.l;
            r2 = z3;
            if (bo4Var2 != null) {
                r2 = z3;
                if (bo4Var2.c != null) {
                    return bo4Var2.a((yd3) db4Var, e31Var);
                }
            }
        } else {
            b = 1;
            r2 = 0;
            b2 = b7;
        }
        t68 t68Var2 = this.d;
        byte[] bArr2 = t68Var2.a;
        if (9400 - t68Var2.b < 188) {
            int a2 = t68Var2.a();
            if (a2 > 0) {
                System.arraycopy(bArr2, t68Var2.b, bArr2, r2, a2);
            }
            t68Var2.L(a2, bArr2);
        }
        while (true) {
            int a3 = t68Var2.a();
            SparseArray sparseArray = this.h;
            if (a3 < 188) {
                int i12 = t68Var2.c;
                int read = ((yd3) db4Var).read(bArr2, i12, 9400 - i12);
                if (read == -1) {
                    int i13 = r2;
                    while (i13 < sparseArray.size()) {
                        wgc wgcVar = (wgc) sparseArray.valueAt(i13);
                        if (wgcVar instanceof uf8) {
                            uf8 uf8Var = (uf8) wgcVar;
                            if (z && !uf8Var.e()) {
                                b6 = r2;
                            } else {
                                b6 = b;
                            }
                            byte b8 = uf8Var.c;
                            if (((b8 == 3 && uf8Var.j == -1) || b8 == b) && ((!z || !(uf8Var.a instanceof jk5)) && b6 != 0)) {
                                uf8Var.a(1, new t68());
                            }
                        }
                        i13++;
                        b = 1;
                    }
                    return -1;
                }
                t68Var2.M(i12 + read);
                b = 1;
            } else {
                int i14 = t68Var2.b;
                int i15 = t68Var2.c;
                byte[] bArr3 = t68Var2.a;
                int i16 = i14;
                while (i16 < i15 && bArr3[i16] != 71) {
                    i16++;
                }
                t68Var2.N(i16);
                int i17 = i16 + 188;
                wgc wgcVar2 = null;
                if (i17 > i15) {
                    int i18 = (i16 - i14) + this.s;
                    this.s = i18;
                    b3 = b2;
                    b4 = 2;
                    if (b3 == 2 && i18 > 376) {
                        throw w68.a("Cannot find sync byte. Most likely not a Transport Stream.", null);
                    }
                } else {
                    b3 = b2;
                    b4 = 2;
                    this.s = r2;
                }
                int i19 = t68Var2.c;
                if (i17 > i19) {
                    return r2;
                }
                int m = t68Var2.m();
                if ((8388608 & m) != 0) {
                    t68Var2.N(i17);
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
                    wgcVar2 = (wgc) sparseArray.get(i20);
                }
                if (wgcVar2 == null) {
                    t68Var2.N(i17);
                    return r2;
                }
                if (b3 != b4) {
                    int i21 = m & 15;
                    SparseIntArray sparseIntArray = this.e;
                    int i22 = sparseIntArray.get(i20, i21 - 1);
                    sparseIntArray.put(i20, i21);
                    if (i22 == i21) {
                        t68Var2.N(i17);
                        return r2;
                    } else if (i21 != ((i22 + 1) & 15)) {
                        wgcVar2.d();
                    }
                }
                if (z2) {
                    int A = t68Var2.A();
                    if ((t68Var2.A() & 64) != 0) {
                        b5 = b4;
                    } else {
                        b5 = r2;
                    }
                    i |= b5;
                    t68Var2.O(A - 1);
                }
                boolean z4 = this.o;
                if (b3 == b4 || z4 || !this.j.get(i20, r2)) {
                    t68Var2.M(i17);
                    wgcVar2.a(i, t68Var2);
                    t68Var2.M(i19);
                }
                if (b3 != b4 && !z4 && this.o && j2 != -1) {
                    this.q = true;
                }
                t68Var2.N(i17);
                return r2;
            }
        }
    }

    @Override
    public final boolean c(defpackage.db4 r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tgc.c(db4):boolean");
    }

    @Override
    public final void d(long j, long j2) {
        boolean z;
        bo4 bo4Var;
        boolean z2;
        if (this.a != 2) {
            z = true;
        } else {
            z = false;
        }
        m7f.p(z);
        List list = this.c;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            e3c e3cVar = (e3c) list.get(i);
            if (e3cVar.e() == -9223372036854775807L) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!z2) {
                long d = e3cVar.d();
                if (d != -9223372036854775807L && d != 0 && d != j2) {
                    z2 = true;
                } else {
                    z2 = false;
                }
            }
            if (z2) {
                e3cVar.g(j2);
            }
        }
        if (j2 != 0 && (bo4Var = this.l) != null) {
            bo4Var.d(j2);
        }
        this.d.K(0);
        this.e.clear();
        int i2 = 0;
        while (true) {
            SparseArray sparseArray = this.h;
            if (i2 < sparseArray.size()) {
                ((wgc) sparseArray.valueAt(i2)).d();
                i2++;
            } else {
                this.s = 0;
                return;
            }
        }
    }

    @Override
    public final List e() {
        xu5 xu5Var = zu5.b;
        return ji9.e;
    }

    @Override
    public final void f(eb4 eb4Var) {
        if ((this.b & 1) == 0) {
            eb4Var = new wl4(eb4Var, this.g);
        }
        this.m = eb4Var;
    }

    @Override
    public final cb4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
