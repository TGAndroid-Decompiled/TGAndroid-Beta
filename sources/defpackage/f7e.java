package defpackage;

import android.content.Context;
import android.media.metrics.LogSessionId;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicInteger;
public final class f7e implements kz {
    public final int a;
    public final l14 b;
    public final vv2 c;
    public final y6e d;
    public final ihh e;
    public final pj3 f;
    public final jq2 g;
    public final LogSessionId h;
    public long i;
    public final g7e j;

    public f7e(g7e g7eVar, int i, vv2 vv2Var, y6e y6eVar, ihh ihhVar, pj3 pj3Var, jq2 jq2Var, LogSessionId logSessionId) {
        this.j = g7eVar;
        this.a = i;
        this.b = (l14) ((m14) vv2Var.b.get(i)).a.get(0);
        this.c = vv2Var;
        this.d = y6eVar;
        this.e = ihhVar;
        this.f = pj3Var;
        this.g = jq2Var;
        this.h = logSessionId;
    }

    @Override
    public final void a(qe4 qe4Var) {
        this.j.c(qe4Var);
    }

    public final void b(cx4 cx4Var) {
        boolean z;
        boolean z2;
        cx4 cx4Var2;
        long j;
        int i;
        boolean z3;
        boolean z4;
        String str = cx4Var.t;
        int b = x9h.b(str);
        g7e g7eVar = this.j;
        ta7 ta7Var = g7eVar.d;
        t5f t5fVar = g7eVar.l;
        if (((paa) ((SparseArray) t5fVar.c).get(b)) == null) {
            z = true;
        } else {
            z = false;
        }
        i4h.q(z);
        SparseArray sparseArray = ((d7e) ((ArrayList) t5fVar.b).get(this.a)).a;
        String str2 = ghe.a;
        if (sparseArray.indexOfKey(b) >= 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        i4h.q(z2);
        cx4 cx4Var3 = (cx4) sparseArray.get(b);
        boolean i2 = vt7.i(str);
        jq2 jq2Var = this.g;
        vv2 vv2Var = this.c;
        if (i2) {
            t5fVar.M(1, new i60(cx4Var3, cx4Var, this.d, this.b, vv2Var.d.a, this.e, ta7Var, g7eVar.n, jq2Var, this.h));
            return;
        }
        if (vt7.m(str)) {
            if (this.d.d == 1) {
                z4 = true;
            } else {
                z4 = false;
            }
            lq2 lq2Var = cx4Var3.L;
            if (lq2Var == null || !lq2Var.f()) {
                lq2Var = lq2.h;
            }
            if (z4 && lq2.h(lq2Var)) {
                lq2Var = lq2.h;
            }
            bx4 a = cx4Var3.a();
            a.K = lq2Var;
            cx4Var2 = new cx4(a);
        } else if (vt7.k(str)) {
            bx4 a2 = cx4Var.a();
            lq2 lq2Var2 = cx4Var.L;
            if (lq2Var2 == null || !lq2Var2.f()) {
                lq2Var2 = lq2.h;
            }
            a2.K = lq2Var2;
            cx4Var2 = new cx4(a2);
        } else {
            throw qe4.d(new IllegalArgumentException("assetLoaderOutputFormat has to have a audio, video or image mimetype."));
        }
        Context context = g7eVar.a;
        ceh cehVar = vv2Var.c;
        t06 t06Var = vv2Var.d.b;
        xx7 xx7Var = g7eVar.n;
        ryb rybVar = new ryb(this, (byte) 13);
        cx4 cx4Var4 = cx4Var2;
        long j2 = g7eVar.g;
        ArrayList arrayList = (ArrayList) t5fVar.b;
        if (arrayList.size() < 2) {
            j = j2;
            i = 2;
        } else {
            int i3 = 0;
            int i4 = 0;
            while (i3 < arrayList.size()) {
                long j3 = j2;
                if (((d7e) arrayList.get(i3)).a.indexOfKey(2) >= 0) {
                    i4++;
                }
                i3++;
                j2 = j3;
            }
            j = j2;
            i = 2;
            if (i4 > 1) {
                z3 = true;
                t5fVar.M(i, new fme(context, cx4Var4, this.d, cehVar, t06Var, this.f, ta7Var, xx7Var, rybVar, jq2Var, j, z3, g7eVar.t, this.h));
            }
        }
        z3 = false;
        t5fVar.M(i, new fme(context, cx4Var4, this.d, cehVar, t06Var, this.f, ta7Var, xx7Var, rybVar, jq2Var, j, z3, g7eVar.t, this.h));
    }

    @Override
    public final void c(int i) {
        if (i <= 0) {
            a(qe4.a(1001, new IllegalStateException("AssetLoader instances must provide at least 1 track.")));
            return;
        }
        synchronized (this.j.k) {
            t5f t5fVar = this.j.l;
            ((d7e) ((ArrayList) t5fVar.b).get(this.a)).b = i;
        }
    }

    @Override
    public final maa d(cx4 cx4Var) {
        boolean z;
        boolean z2;
        boolean z3;
        int i;
        boolean z4;
        boolean z5;
        synchronized (this.j.k) {
            if (!this.j.l.x()) {
                return null;
            }
            final int b = x9h.b(cx4Var.t);
            SparseBooleanArray sparseBooleanArray = (SparseBooleanArray) this.j.l.d;
            if (sparseBooleanArray.indexOfKey(b) >= 0) {
                z = true;
            } else {
                z = false;
            }
            i4h.q(z);
            if (sparseBooleanArray.get(b)) {
                t5f t5fVar = this.j.l;
                ArrayList arrayList = (ArrayList) t5fVar.b;
                i4h.p("Primary track can only be queried after all tracks are added.", t5fVar.x());
                int i2 = 0;
                while (true) {
                    if (i2 < arrayList.size()) {
                        if (((d7e) arrayList.get(i2)).a.indexOfKey(b) >= 0) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        if (z5) {
                            break;
                        }
                        i2++;
                    } else {
                        i2 = -1;
                        break;
                    }
                }
                if (i2 == this.a) {
                    b(cx4Var);
                }
            } else {
                e(b);
            }
            paa paaVar = (paa) ((SparseArray) this.j.l.c).get(b);
            if (paaVar == null) {
                return null;
            }
            final lh5 j = paaVar.j(this.b, cx4Var, this.a);
            k88 k88Var = new k88() {
                @Override
                public final void c(l14 l14Var, long j2, cx4 cx4Var2, boolean z6) {
                    boolean z7;
                    f7e f7eVar = f7e.this;
                    int i3 = b;
                    lh5 lh5Var = j;
                    g7e g7eVar = f7eVar.j;
                    if (g7eVar.c) {
                        synchronized (g7eVar.k) {
                            boolean z8 = true;
                            if (((d7e) ((ArrayList) f7eVar.j.l.b).get(f7eVar.a)).a.size() <= 1 || i3 != 2) {
                                ((m14) f7eVar.c.b.get(f7eVar.a)).getClass();
                                if (j2 != -9223372036854775807L) {
                                    z7 = true;
                                } else {
                                    z7 = false;
                                }
                                i4h.p("MediaItem duration required for sequence looping could not be extracted.", z7);
                                f7eVar.i += j2;
                                synchronized (f7eVar.j.p) {
                                    if (z6) {
                                        f7eVar.j.x--;
                                    }
                                    g7e g7eVar2 = f7eVar.j;
                                    if (g7eVar2.x != 0) {
                                        z8 = false;
                                    }
                                    long j3 = f7eVar.i;
                                    long j4 = g7eVar2.w;
                                    if (j3 > j4 || z8) {
                                        g7eVar2.w = Math.max(j3, j4);
                                        for (int i4 = 0; i4 < f7eVar.j.j.size(); i4++) {
                                            ((oqa) f7eVar.j.j.get(i4)).getClass();
                                        }
                                    }
                                }
                            }
                        }
                    }
                    lh5Var.c(l14Var, j2, cx4Var2, z6);
                }
            };
            HashMap hashMap = ((oqa) this.j.j.get(this.a)).h;
            if (b != 1 && b != 2) {
                z2 = false;
            } else {
                z2 = true;
            }
            i4h.f(z2);
            if (hashMap.get(Integer.valueOf(b)) == null) {
                z3 = true;
            } else {
                z3 = false;
            }
            i4h.f(z3);
            hashMap.put(Integer.valueOf(b), k88Var);
            SparseIntArray sparseIntArray = (SparseIntArray) this.j.l.e;
            String str = ghe.a;
            if (sparseIntArray.indexOfKey(b) >= 0) {
                i = sparseIntArray.get(b) + 1;
            } else {
                i = 1;
            }
            sparseIntArray.put(b, i);
            t5f t5fVar2 = this.j.l;
            ArrayList arrayList2 = (ArrayList) t5fVar2.b;
            int i3 = 0;
            for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                if (((d7e) arrayList2.get(i4)).a.indexOfKey(b) >= 0) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (z4) {
                    i3++;
                }
            }
            if (((SparseIntArray) t5fVar2.e).get(b) == i3) {
                this.j.e();
                this.j.i.c(2, paaVar).b();
            }
            return j;
        }
    }

    public final void e(int i) {
        boolean z;
        g7e g7eVar = this.j;
        t5f t5fVar = g7eVar.l;
        boolean z2 = false;
        if (((paa) ((SparseArray) t5fVar.c).get(i)) == null) {
            z = true;
        } else {
            z = false;
        }
        i4h.q(z);
        t06 t06Var = this.c.b;
        int i2 = this.a;
        i4h.e("Gaps can not be transmuxed.", !((m14) t06Var.get(i2)).a());
        SparseArray sparseArray = ((d7e) ((ArrayList) t5fVar.b).get(i2)).a;
        String str = ghe.a;
        if (sparseArray.indexOfKey(i) >= 0) {
            z2 = true;
        }
        i4h.q(z2);
        t5fVar.M(i, new fa4((cx4) sparseArray.get(i), this.d, g7eVar.n, this.g, g7eVar.g));
    }

    @Override
    public final boolean g(int i, cx4 cx4Var) {
        boolean z;
        boolean h;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        int b = x9h.b(cx4Var.t);
        synchronized (this.j.k) {
            t5f t5fVar = this.j.l;
            int i2 = this.a;
            t5fVar.getClass();
            int b2 = x9h.b(cx4Var.t);
            SparseArray sparseArray = ((d7e) ((ArrayList) t5fVar.b).get(i2)).a;
            boolean z6 = false;
            if (sparseArray.indexOfKey(b2) >= 0) {
                z = true;
            } else {
                z = false;
            }
            i4h.q(!z);
            sparseArray.put(b2, cx4Var);
            if (this.j.l.x()) {
                ArrayList arrayList = (ArrayList) this.j.l.b;
                int i3 = 0;
                int i4 = 0;
                for (int i5 = 0; i5 < arrayList.size(); i5++) {
                    SparseArray sparseArray2 = ((d7e) arrayList.get(i5)).a;
                    if (sparseArray2.indexOfKey(1) >= 0) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if (z5) {
                        i3 = 1;
                    }
                    if (sparseArray2.indexOfKey(2) >= 0) {
                        i4 = 1;
                    }
                }
                int i6 = i3 + i4;
                xx7 xx7Var = this.j.n;
                if (xx7Var.m != 2) {
                    if (xx7Var.d.size() == 0) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    i4h.p("The track count cannot be changed after adding track formats.", z4);
                    xx7Var.s = i6;
                }
                ((AtomicInteger) this.g.e).set(i6);
            }
            h = h(i, cx4Var);
            if (!h && x9h.b(cx4Var.t) == 2) {
                xx7 xx7Var2 = this.j.n;
                float c = x9h.c(cx4Var, this.b.f.b);
                if (c == 90.0f || c == 180.0f || c == 270.0f) {
                    int round = 360 - Math.round(c);
                    if (xx7Var2.d.size() != 0 && xx7Var2.r != round) {
                        z3 = false;
                    } else {
                        z3 = true;
                    }
                    i4h.p("The additional rotation cannot be changed after adding track formats.", z3);
                    xx7Var2.r = round;
                }
            }
            SparseBooleanArray sparseBooleanArray = (SparseBooleanArray) this.j.l.d;
            if (sparseBooleanArray.indexOfKey(b) >= 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                if (h == sparseBooleanArray.get(b)) {
                    z6 = true;
                }
                i4h.q(z6);
            } else {
                sparseBooleanArray.put(b, h);
            }
        }
        return h;
    }

    public final boolean h(int r10, defpackage.cx4 r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f7e.h(int, cx4):boolean");
    }

    @Override
    public final void f(long j) {
    }
}
