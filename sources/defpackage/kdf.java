package defpackage;

import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public final class kdf implements w94 {
    public final byte a;
    public final int b;
    public final List c;
    public final h48 d;
    public final SparseIntArray e;
    public final pe f;
    public final shb g;
    public final SparseArray h;
    public final SparseBooleanArray i;
    public final SparseBooleanArray j;
    public final o29 k;
    public jm4 l;
    public y94 m;
    public int n;
    public boolean o;
    public boolean p;
    public boolean q;
    public ndf r;
    public int s;
    public int t;

    public kdf(int i, int i2, shb shbVar, yze yzeVar, pe peVar) {
        this.f = peVar;
        this.a = i;
        this.b = i2;
        this.g = shbVar;
        if (i != 1 && i != 2) {
            ArrayList arrayList = new ArrayList();
            this.c = arrayList;
            arrayList.add(yzeVar);
        } else {
            this.c = Collections.singletonList(yzeVar);
        }
        this.d = new h48(0, new byte[9400]);
        SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
        this.i = sparseBooleanArray;
        this.j = new SparseBooleanArray();
        SparseArray sparseArray = new SparseArray();
        this.h = sparseArray;
        this.e = new SparseIntArray();
        this.k = new o29((byte) 1);
        this.m = y94.v;
        this.t = -1;
        sparseBooleanArray.clear();
        sparseArray.clear();
        SparseArray sparseArray2 = new SparseArray();
        int size = sparseArray2.size();
        for (int i3 = 0; i3 < size; i3++) {
            sparseArray.put(sparseArray2.keyAt(i3), (ndf) sparseArray2.valueAt(i3));
        }
        sparseArray.put(0, new k2a(new xc9(this)));
        this.r = null;
    }

    @Override
    public final int b(x94 x94Var, d31 d31Var) {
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
        long j2 = ((ec3) x94Var).c;
        byte b7 = this.a;
        if (b7 == 2) {
            z = true;
        } else {
            z = false;
        }
        if (this.o) {
            int i2 = (j2 > (-1L) ? 1 : (j2 == (-1L) ? 0 : -1));
            long j3 = -9223372036854775807L;
            o29 o29Var = this.k;
            if (i2 != 0 && !z && !o29Var.d) {
                int i3 = this.t;
                yze yzeVar = o29Var.b;
                h48 h48Var = o29Var.c;
                if (i3 <= 0) {
                    o29Var.a((ec3) x94Var);
                    return 0;
                } else if (!o29Var.f) {
                    ec3 ec3Var = (ec3) x94Var;
                    long j4 = ec3Var.c;
                    int min = (int) Math.min(112800L, j4);
                    long j5 = j4 - min;
                    if (ec3Var.d != j5) {
                        d31Var.a = j5;
                        return 1;
                    }
                    h48Var.K(min);
                    ec3Var.f = 0;
                    ec3Var.f(h48Var.a, 0, min, false);
                    int i4 = h48Var.b;
                    int i5 = h48Var.c;
                    int i6 = i5 - 188;
                    while (true) {
                        if (i6 < i4) {
                            break;
                        }
                        byte[] bArr = h48Var.a;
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
                                    long a = tdi.a(h48Var, i6, i3);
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
                    o29Var.h = j3;
                    o29Var.f = true;
                    return 0;
                } else if (o29Var.h == -9223372036854775807L) {
                    o29Var.a((ec3) x94Var);
                    return 0;
                } else if (!o29Var.e) {
                    ec3 ec3Var2 = (ec3) x94Var;
                    int min2 = (int) Math.min(112800L, ec3Var2.c);
                    if (ec3Var2.d != 0) {
                        d31Var.a = 0L;
                        return 1;
                    }
                    h48Var.K(min2);
                    ec3Var2.f = 0;
                    ec3Var2.f(h48Var.a, 0, min2, false);
                    int i10 = h48Var.b;
                    int i11 = h48Var.c;
                    while (true) {
                        if (i10 < i11) {
                            if (h48Var.a[i10] == 71) {
                                j = tdi.a(h48Var, i10, i3);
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
                    o29Var.g = j;
                    o29Var.e = true;
                    return 0;
                } else {
                    long j6 = o29Var.g;
                    if (j6 == -9223372036854775807L) {
                        o29Var.a((ec3) x94Var);
                        return 0;
                    }
                    o29Var.i = yzeVar.c(o29Var.h) - yzeVar.b(j6);
                    o29Var.a((ec3) x94Var);
                    return 0;
                }
            }
            if (!this.p) {
                this.p = true;
                long j7 = o29Var.i;
                if (j7 != -9223372036854775807L) {
                    b = 1;
                    b2 = b7;
                    z3 = false;
                    jm4 jm4Var = new jm4(new jri((byte) 14), new yq(this.t, o29Var.b), j7, 1 + j7, 0L, j2, 188L, 940);
                    this.l = jm4Var;
                    this.m.S1(jm4Var.a);
                } else {
                    b = 1;
                    z3 = false;
                    b2 = b7;
                    this.m.S1(new ke0(j7));
                }
            } else {
                b = 1;
                z3 = false;
                b2 = b7;
            }
            if (this.q) {
                this.q = z3;
                d(0L, 0L);
                if (((ec3) x94Var).d != 0) {
                    d31Var.a = 0L;
                    return b;
                }
            }
            jm4 jm4Var2 = this.l;
            r2 = z3;
            if (jm4Var2 != null) {
                r2 = z3;
                if (jm4Var2.c != null) {
                    return jm4Var2.a((ec3) x94Var, d31Var);
                }
            }
        } else {
            b = 1;
            r2 = 0;
            b2 = b7;
        }
        h48 h48Var2 = this.d;
        byte[] bArr2 = h48Var2.a;
        if (9400 - h48Var2.b < 188) {
            int a2 = h48Var2.a();
            if (a2 > 0) {
                System.arraycopy(bArr2, h48Var2.b, bArr2, r2, a2);
            }
            h48Var2.L(a2, bArr2);
        }
        while (true) {
            int a3 = h48Var2.a();
            SparseArray sparseArray = this.h;
            if (a3 < 188) {
                int i12 = h48Var2.c;
                int read = ((ec3) x94Var).read(bArr2, i12, 9400 - i12);
                if (read == -1) {
                    int i13 = r2;
                    while (i13 < sparseArray.size()) {
                        ndf ndfVar = (ndf) sparseArray.valueAt(i13);
                        if (ndfVar instanceof mc8) {
                            mc8 mc8Var = (mc8) ndfVar;
                            if (z && !mc8Var.c()) {
                                b6 = r2;
                            } else {
                                b6 = b;
                            }
                            byte b8 = mc8Var.c;
                            if (((b8 == 3 && mc8Var.j == -1) || b8 == b) && ((!z || !(mc8Var.a instanceof nh5)) && b6 != 0)) {
                                mc8Var.a(1, new h48());
                            }
                        }
                        i13++;
                        b = 1;
                    }
                    return -1;
                }
                h48Var2.M(i12 + read);
                b = 1;
            } else {
                int i14 = h48Var2.b;
                int i15 = h48Var2.c;
                byte[] bArr3 = h48Var2.a;
                int i16 = i14;
                while (i16 < i15 && bArr3[i16] != 71) {
                    i16++;
                }
                h48Var2.N(i16);
                int i17 = i16 + 188;
                ndf ndfVar2 = null;
                if (i17 > i15) {
                    int i18 = (i16 - i14) + this.s;
                    this.s = i18;
                    b3 = b2;
                    b4 = 2;
                    if (b3 == 2 && i18 > 376) {
                        throw k48.a("Cannot find sync byte. Most likely not a Transport Stream.", null);
                    }
                } else {
                    b3 = b2;
                    b4 = 2;
                    this.s = r2;
                }
                int i19 = h48Var2.c;
                if (i17 > i19) {
                    return r2;
                }
                int m = h48Var2.m();
                if ((8388608 & m) != 0) {
                    h48Var2.N(i17);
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
                    ndfVar2 = (ndf) sparseArray.get(i20);
                }
                if (ndfVar2 == null) {
                    h48Var2.N(i17);
                    return r2;
                }
                if (b3 != b4) {
                    int i21 = m & 15;
                    SparseIntArray sparseIntArray = this.e;
                    int i22 = sparseIntArray.get(i20, i21 - 1);
                    sparseIntArray.put(i20, i21);
                    if (i22 == i21) {
                        h48Var2.N(i17);
                        return r2;
                    } else if (i21 != ((i22 + 1) & 15)) {
                        ndfVar2.d();
                    }
                }
                if (z2) {
                    int A = h48Var2.A();
                    if ((h48Var2.A() & 64) != 0) {
                        b5 = b4;
                    } else {
                        b5 = r2;
                    }
                    i |= b5;
                    h48Var2.O(A - 1);
                }
                boolean z4 = this.o;
                if (b3 == b4 || z4 || !this.j.get(i20, r2)) {
                    h48Var2.M(i17);
                    ndfVar2.a(i, h48Var2);
                    h48Var2.M(i19);
                }
                if (b3 != b4 && !z4 && this.o && j2 != -1) {
                    this.q = true;
                }
                h48Var2.N(i17);
                return r2;
            }
        }
    }

    @Override
    public final boolean c(defpackage.x94 r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kdf.c(x94):boolean");
    }

    @Override
    public final void d(long j, long j2) {
        boolean z;
        jm4 jm4Var;
        boolean z2;
        if (this.a != 2) {
            z = true;
        } else {
            z = false;
        }
        a7i.q(z);
        List list = this.c;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            yze yzeVar = (yze) list.get(i);
            if (yzeVar.e() == -9223372036854775807L) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!z2) {
                long d = yzeVar.d();
                if (d != -9223372036854775807L && d != 0 && d != j2) {
                    z2 = true;
                } else {
                    z2 = false;
                }
            }
            if (z2) {
                yzeVar.g(j2);
            }
        }
        if (j2 != 0 && (jm4Var = this.l) != null) {
            jm4Var.d(j2);
        }
        this.d.K(0);
        this.e.clear();
        int i2 = 0;
        while (true) {
            SparseArray sparseArray = this.h;
            if (i2 < sparseArray.size()) {
                ((ndf) sparseArray.valueAt(i2)).d();
                i2++;
            } else {
                this.s = 0;
                return;
            }
        }
    }

    @Override
    public final List e() {
        mp4 mp4Var = vr5.b;
        return wd9.e;
    }

    @Override
    public final void f(y94 y94Var) {
        if ((this.b & 1) == 0) {
            y94Var = new gk4(y94Var, this.g);
        }
        this.m = y94Var;
    }

    @Override
    public final w94 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
