package defpackage;

import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public final class kpc implements pe4 {
    public final byte a;
    public final int b;
    public final List c;
    public final jd8 d;
    public final SparseIntArray e;
    public final rd f;
    public final wwb g;
    public final SparseArray h;
    public final SparseBooleanArray i;
    public final SparseBooleanArray j;
    public final pd9 k;
    public tr4 l;
    public re4 m;
    public int n;
    public boolean o;
    public boolean p;
    public boolean q;
    public npc r;
    public int s;
    public int t;

    public kpc(int i, int i2, wwb wwbVar, pbc pbcVar, rd rdVar) {
        this.f = rdVar;
        this.a = i;
        this.b = i2;
        this.g = wwbVar;
        if (i != 1 && i != 2) {
            ArrayList arrayList = new ArrayList();
            this.c = arrayList;
            arrayList.add(pbcVar);
        } else {
            this.c = Collections.singletonList(pbcVar);
        }
        this.d = new jd8(0, new byte[9400]);
        SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
        this.i = sparseBooleanArray;
        this.j = new SparseBooleanArray();
        SparseArray sparseArray = new SparseArray();
        this.h = sparseArray;
        this.e = new SparseIntArray();
        this.k = new pd9((byte) 1);
        this.m = re4.v;
        this.t = -1;
        sparseBooleanArray.clear();
        sparseArray.clear();
        SparseArray sparseArray2 = new SparseArray();
        int size = sparseArray2.size();
        for (int i3 = 0; i3 < size; i3++) {
            sparseArray.put(sparseArray2.keyAt(i3), (npc) sparseArray2.valueAt(i3));
        }
        sparseArray.put(0, new bfa(new iga(this)));
        this.r = null;
    }

    @Override
    public final int b(qe4 qe4Var, w31 w31Var) {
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
        long j2 = ((tf3) qe4Var).c;
        byte b7 = this.a;
        if (b7 == 2) {
            z = true;
        } else {
            z = false;
        }
        if (this.o) {
            int i2 = (j2 > (-1L) ? 1 : (j2 == (-1L) ? 0 : -1));
            long j3 = -9223372036854775807L;
            pd9 pd9Var = this.k;
            if (i2 != 0 && !z && !pd9Var.d) {
                int i3 = this.t;
                pbc pbcVar = pd9Var.b;
                jd8 jd8Var = pd9Var.c;
                if (i3 <= 0) {
                    pd9Var.a((tf3) qe4Var);
                    return 0;
                } else if (!pd9Var.f) {
                    tf3 tf3Var = (tf3) qe4Var;
                    long j4 = tf3Var.c;
                    int min = (int) Math.min(112800L, j4);
                    long j5 = j4 - min;
                    if (tf3Var.d != j5) {
                        w31Var.a = j5;
                        return 1;
                    }
                    jd8Var.K(min);
                    tf3Var.f = 0;
                    tf3Var.l(jd8Var.a, 0, min, false);
                    int i4 = jd8Var.b;
                    int i5 = jd8Var.c;
                    int i6 = i5 - 188;
                    while (true) {
                        if (i6 < i4) {
                            break;
                        }
                        byte[] bArr = jd8Var.a;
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
                                    long a = ynf.a(jd8Var, i6, i3);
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
                    pd9Var.h = j3;
                    pd9Var.f = true;
                    return 0;
                } else if (pd9Var.h == -9223372036854775807L) {
                    pd9Var.a((tf3) qe4Var);
                    return 0;
                } else if (!pd9Var.e) {
                    tf3 tf3Var2 = (tf3) qe4Var;
                    int min2 = (int) Math.min(112800L, tf3Var2.c);
                    if (tf3Var2.d != 0) {
                        w31Var.a = 0L;
                        return 1;
                    }
                    jd8Var.K(min2);
                    tf3Var2.f = 0;
                    tf3Var2.l(jd8Var.a, 0, min2, false);
                    int i10 = jd8Var.b;
                    int i11 = jd8Var.c;
                    while (true) {
                        if (i10 < i11) {
                            if (jd8Var.a[i10] == 71) {
                                j = ynf.a(jd8Var, i10, i3);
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
                    pd9Var.g = j;
                    pd9Var.e = true;
                    return 0;
                } else {
                    long j6 = pd9Var.g;
                    if (j6 == -9223372036854775807L) {
                        pd9Var.a((tf3) qe4Var);
                        return 0;
                    }
                    pd9Var.i = pbcVar.c(pd9Var.h) - pbcVar.b(j6);
                    pd9Var.a((tf3) qe4Var);
                    return 0;
                }
            }
            if (!this.p) {
                this.p = true;
                long j7 = pd9Var.i;
                if (j7 != -9223372036854775807L) {
                    b = 1;
                    b2 = b7;
                    z3 = false;
                    tr4 tr4Var = new tr4(new e4g((byte) 14), new lq(this.t, pd9Var.b), j7, 1 + j7, 0L, j2, 188L, 940);
                    this.l = tr4Var;
                    this.m.S1(tr4Var.a);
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
                if (((tf3) qe4Var).d != 0) {
                    w31Var.a = 0L;
                    return b;
                }
            }
            tr4 tr4Var2 = this.l;
            r2 = z3;
            if (tr4Var2 != null) {
                r2 = z3;
                if (tr4Var2.c != null) {
                    return tr4Var2.a((tf3) qe4Var, w31Var);
                }
            }
        } else {
            b = 1;
            r2 = 0;
            b2 = b7;
        }
        jd8 jd8Var2 = this.d;
        byte[] bArr2 = jd8Var2.a;
        if (9400 - jd8Var2.b < 188) {
            int a2 = jd8Var2.a();
            if (a2 > 0) {
                System.arraycopy(bArr2, jd8Var2.b, bArr2, r2, a2);
            }
            jd8Var2.L(a2, bArr2);
        }
        while (true) {
            int a3 = jd8Var2.a();
            SparseArray sparseArray = this.h;
            if (a3 < 188) {
                int i12 = jd8Var2.c;
                int read = ((tf3) qe4Var).read(bArr2, i12, 9400 - i12);
                if (read == -1) {
                    int i13 = r2;
                    while (i13 < sparseArray.size()) {
                        npc npcVar = (npc) sparseArray.valueAt(i13);
                        if (npcVar instanceof mm8) {
                            mm8 mm8Var = (mm8) npcVar;
                            if (z && !mm8Var.e()) {
                                b6 = r2;
                            } else {
                                b6 = b;
                            }
                            byte b8 = mm8Var.c;
                            if (((b8 == 3 && mm8Var.j == -1) || b8 == b) && ((!z || !(mm8Var.a instanceof dp5)) && b6 != 0)) {
                                mm8Var.a(1, new jd8());
                            }
                        }
                        i13++;
                        b = 1;
                    }
                    return -1;
                }
                jd8Var2.M(i12 + read);
                b = 1;
            } else {
                int i14 = jd8Var2.b;
                int i15 = jd8Var2.c;
                byte[] bArr3 = jd8Var2.a;
                int i16 = i14;
                while (i16 < i15 && bArr3[i16] != 71) {
                    i16++;
                }
                jd8Var2.N(i16);
                int i17 = i16 + 188;
                npc npcVar2 = null;
                if (i17 > i15) {
                    int i18 = (i16 - i14) + this.s;
                    this.s = i18;
                    b3 = b2;
                    b4 = 2;
                    if (b3 == 2 && i18 > 376) {
                        throw md8.a("Cannot find sync byte. Most likely not a Transport Stream.", null);
                    }
                } else {
                    b3 = b2;
                    b4 = 2;
                    this.s = r2;
                }
                int i19 = jd8Var2.c;
                if (i17 > i19) {
                    return r2;
                }
                int m = jd8Var2.m();
                if ((8388608 & m) != 0) {
                    jd8Var2.N(i17);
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
                    npcVar2 = (npc) sparseArray.get(i20);
                }
                if (npcVar2 == null) {
                    jd8Var2.N(i17);
                    return r2;
                }
                if (b3 != b4) {
                    int i21 = m & 15;
                    SparseIntArray sparseIntArray = this.e;
                    int i22 = sparseIntArray.get(i20, i21 - 1);
                    sparseIntArray.put(i20, i21);
                    if (i22 == i21) {
                        jd8Var2.N(i17);
                        return r2;
                    } else if (i21 != ((i22 + 1) & 15)) {
                        npcVar2.d();
                    }
                }
                if (z2) {
                    int A = jd8Var2.A();
                    if ((jd8Var2.A() & 64) != 0) {
                        b5 = b4;
                    } else {
                        b5 = r2;
                    }
                    i |= b5;
                    jd8Var2.O(A - 1);
                }
                boolean z4 = this.o;
                if (b3 == b4 || z4 || !this.j.get(i20, r2)) {
                    jd8Var2.M(i17);
                    npcVar2.a(i, jd8Var2);
                    jd8Var2.M(i19);
                }
                if (b3 != b4 && !z4 && this.o && j2 != -1) {
                    this.q = true;
                }
                jd8Var2.N(i17);
                return r2;
            }
        }
    }

    @Override
    public final boolean c(defpackage.qe4 r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kpc.c(qe4):boolean");
    }

    @Override
    public final void d(long j, long j2) {
        boolean z;
        tr4 tr4Var;
        boolean z2;
        if (this.a != 2) {
            z = true;
        } else {
            z = false;
        }
        nif.q(z);
        List list = this.c;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            pbc pbcVar = (pbc) list.get(i);
            if (pbcVar.e() == -9223372036854775807L) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!z2) {
                long d = pbcVar.d();
                if (d != -9223372036854775807L && d != 0 && d != j2) {
                    z2 = true;
                } else {
                    z2 = false;
                }
            }
            if (z2) {
                pbcVar.g(j2);
            }
        }
        if (j2 != 0 && (tr4Var = this.l) != null) {
            tr4Var.d(j2);
        }
        this.d.K(0);
        this.e.clear();
        int i2 = 0;
        while (true) {
            SparseArray sparseArray = this.h;
            if (i2 < sparseArray.size()) {
                ((npc) sparseArray.valueAt(i2)).d();
                i2++;
            } else {
                this.s = 0;
                return;
            }
        }
    }

    @Override
    public final List e() {
        xu4 xu4Var = uz5.b;
        return hp9.e;
    }

    @Override
    public final void f(re4 re4Var) {
        if ((this.b & 1) == 0) {
            re4Var = new pp4(re4Var, this.g);
        }
        this.m = re4Var;
    }

    @Override
    public final pe4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
