package defpackage;

import android.content.Context;
import android.media.metrics.LogSessionId;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicInteger;
public final class u9f implements ry {
    public final int a;
    public final tw3 b;
    public final rr2 c;
    public final n9f d;
    public final hsi e;
    public final ef3 f;
    public final hm2 g;
    public final LogSessionId h;
    public long i;
    public final v9f j;

    public u9f(v9f v9fVar, int i, rr2 rr2Var, n9f n9fVar, hsi hsiVar, ef3 ef3Var, hm2 hm2Var, LogSessionId logSessionId) {
        this.j = v9fVar;
        this.a = i;
        this.b = (tw3) ((uw3) rr2Var.b.get(i)).a.get(0);
        this.c = rr2Var;
        this.d = n9fVar;
        this.e = hsiVar;
        this.f = ef3Var;
        this.g = hm2Var;
        this.h = logSessionId;
    }

    @Override
    public final void a(b94 b94Var) {
        this.j.c(b94Var);
    }

    public final void b(qq4 qq4Var) {
        boolean z;
        boolean z2;
        qq4 qq4Var2;
        long j;
        int i;
        boolean z3;
        boolean z4;
        String str = qq4Var.t;
        int b = qdi.b(str);
        v9f v9fVar = this.j;
        f17 f17Var = v9fVar.d;
        sca scaVar = v9fVar.l;
        if (((vw9) ((SparseArray) scaVar.c).get(b)) == null) {
            z = true;
        } else {
            z = false;
        }
        a7i.q(z);
        SparseArray sparseArray = ((s9f) ((ArrayList) scaVar.b).get(this.a)).a;
        String str2 = pjf.a;
        if (sparseArray.indexOfKey(b) >= 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        a7i.q(z2);
        qq4 qq4Var3 = (qq4) sparseArray.get(b);
        boolean i2 = rj7.i(str);
        hm2 hm2Var = this.g;
        rr2 rr2Var = this.c;
        if (i2) {
            scaVar.E(1, new o50(qq4Var3, qq4Var, this.d, this.b, rr2Var.d.a, this.e, f17Var, v9fVar.n, hm2Var, this.h));
            return;
        }
        if (rj7.m(str)) {
            if (this.d.d == 1) {
                z4 = true;
            } else {
                z4 = false;
            }
            jm2 jm2Var = qq4Var3.L;
            if (jm2Var == null || !jm2Var.f()) {
                jm2Var = jm2.h;
            }
            if (z4 && jm2.h(jm2Var)) {
                jm2Var = jm2.h;
            }
            pq4 a = qq4Var3.a();
            a.K = jm2Var;
            qq4Var2 = new qq4(a);
        } else if (rj7.k(str)) {
            pq4 a2 = qq4Var.a();
            jm2 jm2Var2 = qq4Var.L;
            if (jm2Var2 == null || !jm2Var2.f()) {
                jm2Var2 = jm2.h;
            }
            a2.K = jm2Var2;
            qq4Var2 = new qq4(a2);
        } else {
            throw b94.d(new IllegalArgumentException("assetLoaderOutputFormat has to have a audio, video or image mimetype."));
        }
        Context context = v9fVar.a;
        rfi rfiVar = rr2Var.c;
        vr5 vr5Var = rr2Var.d.b;
        tn7 tn7Var = v9fVar.n;
        i9b i9bVar = new i9b(this, (byte) 15);
        qq4 qq4Var4 = qq4Var2;
        long j2 = v9fVar.g;
        ArrayList arrayList = (ArrayList) scaVar.b;
        if (arrayList.size() < 2) {
            j = j2;
            i = 2;
        } else {
            int i3 = 0;
            int i4 = 0;
            while (i3 < arrayList.size()) {
                long j3 = j2;
                if (((s9f) arrayList.get(i3)).a.indexOfKey(2) >= 0) {
                    i4++;
                }
                i3++;
                j2 = j3;
            }
            j = j2;
            i = 2;
            if (i4 > 1) {
                z3 = true;
                scaVar.E(i, new pof(context, qq4Var4, this.d, rfiVar, vr5Var, this.f, f17Var, tn7Var, i9bVar, hm2Var, j, z3, v9fVar.t, this.h));
            }
        }
        z3 = false;
        scaVar.E(i, new pof(context, qq4Var4, this.d, rfiVar, vr5Var, this.f, f17Var, tn7Var, i9bVar, hm2Var, j, z3, v9fVar.t, this.h));
    }

    @Override
    public final void c(int i) {
        if (i <= 0) {
            a(b94.a(1001, new IllegalStateException("AssetLoader instances must provide at least 1 track.")));
            return;
        }
        synchronized (this.j.k) {
            sca scaVar = this.j.l;
            ((s9f) ((ArrayList) scaVar.b).get(this.a)).b = i;
        }
    }

    @Override
    public final sw9 d(qq4 qq4Var) {
        boolean z;
        boolean z2;
        boolean z3;
        int i;
        boolean z4;
        boolean z5;
        synchronized (this.j.k) {
            if (!this.j.l.r()) {
                return null;
            }
            final int b = qdi.b(qq4Var.t);
            SparseBooleanArray sparseBooleanArray = (SparseBooleanArray) this.j.l.d;
            if (sparseBooleanArray.indexOfKey(b) >= 0) {
                z = true;
            } else {
                z = false;
            }
            a7i.q(z);
            if (sparseBooleanArray.get(b)) {
                sca scaVar = this.j.l;
                ArrayList arrayList = (ArrayList) scaVar.b;
                a7i.p("Primary track can only be queried after all tracks are added.", scaVar.r());
                int i2 = 0;
                while (true) {
                    if (i2 < arrayList.size()) {
                        if (((s9f) arrayList.get(i2)).a.indexOfKey(b) >= 0) {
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
                    b(qq4Var);
                }
            } else {
                e(b);
            }
            vw9 vw9Var = (vw9) ((SparseArray) this.j.l.c).get(b);
            if (vw9Var == null) {
                return null;
            }
            final pa5 j = vw9Var.j(this.b, qq4Var, this.a);
            dy7 dy7Var = new dy7() {
                @Override
                public final void c(tw3 tw3Var, long j2, qq4 qq4Var2, boolean z6) {
                    boolean z7;
                    u9f u9fVar = u9f.this;
                    int i3 = b;
                    pa5 pa5Var = j;
                    v9f v9fVar = u9fVar.j;
                    if (v9fVar.c) {
                        synchronized (v9fVar.k) {
                            boolean z8 = true;
                            if (((s9f) ((ArrayList) u9fVar.j.l.b).get(u9fVar.a)).a.size() <= 1 || i3 != 2) {
                                ((uw3) u9fVar.c.b.get(u9fVar.a)).getClass();
                                if (j2 != -9223372036854775807L) {
                                    z7 = true;
                                } else {
                                    z7 = false;
                                }
                                a7i.p("MediaItem duration required for sequence looping could not be extracted.", z7);
                                u9fVar.i += j2;
                                synchronized (u9fVar.j.p) {
                                    if (z6) {
                                        u9fVar.j.x--;
                                    }
                                    v9f v9fVar2 = u9fVar.j;
                                    if (v9fVar2.x != 0) {
                                        z8 = false;
                                    }
                                    long j3 = u9fVar.i;
                                    long j4 = v9fVar2.w;
                                    if (j3 > j4 || z8) {
                                        v9fVar2.w = Math.max(j3, j4);
                                        for (int i4 = 0; i4 < u9fVar.j.j.size(); i4++) {
                                            ((yba) u9fVar.j.j.get(i4)).getClass();
                                        }
                                    }
                                }
                            }
                        }
                    }
                    pa5Var.c(tw3Var, j2, qq4Var2, z6);
                }
            };
            HashMap hashMap = ((yba) this.j.j.get(this.a)).h;
            if (b != 1 && b != 2) {
                z2 = false;
            } else {
                z2 = true;
            }
            a7i.f(z2);
            if (hashMap.get(Integer.valueOf(b)) == null) {
                z3 = true;
            } else {
                z3 = false;
            }
            a7i.f(z3);
            hashMap.put(Integer.valueOf(b), dy7Var);
            SparseIntArray sparseIntArray = (SparseIntArray) this.j.l.e;
            String str = pjf.a;
            if (sparseIntArray.indexOfKey(b) >= 0) {
                i = sparseIntArray.get(b) + 1;
            } else {
                i = 1;
            }
            sparseIntArray.put(b, i);
            sca scaVar2 = this.j.l;
            ArrayList arrayList2 = (ArrayList) scaVar2.b;
            int i3 = 0;
            for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                if (((s9f) arrayList2.get(i4)).a.indexOfKey(b) >= 0) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (z4) {
                    i3++;
                }
            }
            if (((SparseIntArray) scaVar2.e).get(b) == i3) {
                this.j.e();
                this.j.i.c(2, vw9Var).b();
            }
            return j;
        }
    }

    public final void e(int i) {
        boolean z;
        v9f v9fVar = this.j;
        sca scaVar = v9fVar.l;
        boolean z2 = false;
        if (((vw9) ((SparseArray) scaVar.c).get(i)) == null) {
            z = true;
        } else {
            z = false;
        }
        a7i.q(z);
        vr5 vr5Var = this.c.b;
        int i2 = this.a;
        a7i.e("Gaps can not be transmuxed.", !((uw3) vr5Var.get(i2)).a());
        SparseArray sparseArray = ((s9f) ((ArrayList) scaVar.b).get(i2)).a;
        String str = pjf.a;
        if (sparseArray.indexOfKey(i) >= 0) {
            z2 = true;
        }
        a7i.q(z2);
        scaVar.E(i, new s44((qq4) sparseArray.get(i), this.d, v9fVar.n, this.g, v9fVar.g));
    }

    @Override
    public final boolean g(int i, qq4 qq4Var) {
        boolean z;
        boolean h;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        int b = qdi.b(qq4Var.t);
        synchronized (this.j.k) {
            sca scaVar = this.j.l;
            int i2 = this.a;
            scaVar.getClass();
            int b2 = qdi.b(qq4Var.t);
            SparseArray sparseArray = ((s9f) ((ArrayList) scaVar.b).get(i2)).a;
            boolean z6 = false;
            if (sparseArray.indexOfKey(b2) >= 0) {
                z = true;
            } else {
                z = false;
            }
            a7i.q(!z);
            sparseArray.put(b2, qq4Var);
            if (this.j.l.r()) {
                ArrayList arrayList = (ArrayList) this.j.l.b;
                int i3 = 0;
                int i4 = 0;
                for (int i5 = 0; i5 < arrayList.size(); i5++) {
                    SparseArray sparseArray2 = ((s9f) arrayList.get(i5)).a;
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
                tn7 tn7Var = this.j.n;
                if (tn7Var.m != 2) {
                    if (tn7Var.d.size() == 0) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    a7i.p("The track count cannot be changed after adding track formats.", z4);
                    tn7Var.s = i6;
                }
                ((AtomicInteger) this.g.e).set(i6);
            }
            h = h(i, qq4Var);
            if (!h && qdi.b(qq4Var.t) == 2) {
                tn7 tn7Var2 = this.j.n;
                float c = qdi.c(qq4Var, this.b.f.b);
                if (c == 90.0f || c == 180.0f || c == 270.0f) {
                    int round = 360 - Math.round(c);
                    if (tn7Var2.d.size() != 0 && tn7Var2.r != round) {
                        z3 = false;
                    } else {
                        z3 = true;
                    }
                    a7i.p("The additional rotation cannot be changed after adding track formats.", z3);
                    tn7Var2.r = round;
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
                a7i.q(z6);
            } else {
                sparseBooleanArray.put(b, h);
            }
        }
        return h;
    }

    public final boolean h(int r10, defpackage.qq4 r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u9f.h(int, qq4):boolean");
    }

    @Override
    public final void f(long j) {
    }
}
