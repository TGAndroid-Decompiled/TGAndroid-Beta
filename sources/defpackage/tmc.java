package defpackage;

import android.content.Context;
import android.media.metrics.LogSessionId;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicInteger;
public final class tmc implements mz {
    public final int a;
    public final o14 b;
    public final bw2 c;
    public final mmc d;
    public final twf e;
    public final wj3 f;
    public final pq2 g;
    public final LogSessionId h;
    public long i;
    public final umc j;

    public tmc(umc umcVar, int i, bw2 bw2Var, mmc mmcVar, twf twfVar, wj3 wj3Var, pq2 pq2Var, LogSessionId logSessionId) {
        this.j = umcVar;
        this.a = i;
        this.b = (o14) ((p14) bw2Var.b.get(i)).a.get(0);
        this.c = bw2Var;
        this.d = mmcVar;
        this.e = twfVar;
        this.f = wj3Var;
        this.g = pq2Var;
        this.h = logSessionId;
    }

    @Override
    public final void a(ve4 ve4Var) {
        this.j.c(ve4Var);
    }

    public final void b(gx4 gx4Var) {
        boolean z;
        boolean z2;
        gx4 gx4Var2;
        long j;
        int i;
        boolean z3;
        boolean z4;
        String str = gx4Var.t;
        int b = cpf.b(str);
        umc umcVar = this.j;
        ma7 ma7Var = umcVar.d;
        qqa qqaVar = umcVar.l;
        if (((x9a) ((SparseArray) qqaVar.c).get(b)) == null) {
            z = true;
        } else {
            z = false;
        }
        tjf.q(z);
        SparseArray sparseArray = ((rmc) ((ArrayList) qqaVar.b).get(this.a)).a;
        String str2 = swc.a;
        if (sparseArray.indexOfKey(b) >= 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        tjf.q(z2);
        gx4 gx4Var3 = (gx4) sparseArray.get(b);
        boolean i2 = lt7.i(str);
        pq2 pq2Var = this.g;
        bw2 bw2Var = this.c;
        if (i2) {
            qqaVar.Y(1, new k60(gx4Var3, gx4Var, this.d, this.b, bw2Var.d.a, this.e, ma7Var, umcVar.n, pq2Var, this.h));
            return;
        }
        if (lt7.m(str)) {
            if (this.d.d == 1) {
                z4 = true;
            } else {
                z4 = false;
            }
            rq2 rq2Var = gx4Var3.L;
            if (rq2Var == null || !rq2Var.f()) {
                rq2Var = rq2.h;
            }
            if (z4 && rq2.h(rq2Var)) {
                rq2Var = rq2.h;
            }
            fx4 a = gx4Var3.a();
            a.K = rq2Var;
            gx4Var2 = new gx4(a);
        } else if (lt7.k(str)) {
            fx4 a2 = gx4Var.a();
            rq2 rq2Var2 = gx4Var.L;
            if (rq2Var2 == null || !rq2Var2.f()) {
                rq2Var2 = rq2.h;
            }
            a2.K = rq2Var2;
            gx4Var2 = new gx4(a2);
        } else {
            throw ve4.d(new IllegalArgumentException("assetLoaderOutputFormat has to have a audio, video or image mimetype."));
        }
        Context context = umcVar.a;
        ntf ntfVar = bw2Var.c;
        x06 x06Var = bw2Var.d.b;
        nx7 nx7Var = umcVar.n;
        p0c p0cVar = new p0c(this, (byte) 11);
        gx4 gx4Var4 = gx4Var2;
        long j2 = umcVar.g;
        ArrayList arrayList = (ArrayList) qqaVar.b;
        if (arrayList.size() < 2) {
            j = j2;
            i = 2;
        } else {
            int i3 = 0;
            int i4 = 0;
            while (i3 < arrayList.size()) {
                long j3 = j2;
                if (((rmc) arrayList.get(i3)).a.indexOfKey(2) >= 0) {
                    i4++;
                }
                i3++;
                j2 = j3;
            }
            j = j2;
            i = 2;
            if (i4 > 1) {
                z3 = true;
                qqaVar.Y(i, new o1d(context, gx4Var4, this.d, ntfVar, x06Var, this.f, ma7Var, nx7Var, p0cVar, pq2Var, j, z3, umcVar.t, this.h));
            }
        }
        z3 = false;
        qqaVar.Y(i, new o1d(context, gx4Var4, this.d, ntfVar, x06Var, this.f, ma7Var, nx7Var, p0cVar, pq2Var, j, z3, umcVar.t, this.h));
    }

    @Override
    public final void c(int i) {
        if (i <= 0) {
            a(ve4.a(1001, new IllegalStateException("AssetLoader instances must provide at least 1 track.")));
            return;
        }
        synchronized (this.j.k) {
            qqa qqaVar = this.j.l;
            ((rmc) ((ArrayList) qqaVar.b).get(this.a)).b = i;
        }
    }

    @Override
    public final u9a d(gx4 gx4Var) {
        boolean z;
        boolean z2;
        boolean z3;
        int i;
        boolean z4;
        boolean z5;
        synchronized (this.j.k) {
            if (!this.j.l.H()) {
                return null;
            }
            final int b = cpf.b(gx4Var.t);
            SparseBooleanArray sparseBooleanArray = (SparseBooleanArray) this.j.l.d;
            if (sparseBooleanArray.indexOfKey(b) >= 0) {
                z = true;
            } else {
                z = false;
            }
            tjf.q(z);
            if (sparseBooleanArray.get(b)) {
                qqa qqaVar = this.j.l;
                ArrayList arrayList = (ArrayList) qqaVar.b;
                tjf.p("Primary track can only be queried after all tracks are added.", qqaVar.H());
                int i2 = 0;
                while (true) {
                    if (i2 < arrayList.size()) {
                        if (((rmc) arrayList.get(i2)).a.indexOfKey(b) >= 0) {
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
                    b(gx4Var);
                }
            } else {
                e(b);
            }
            x9a x9aVar = (x9a) ((SparseArray) this.j.l.c).get(b);
            if (x9aVar == null) {
                return null;
            }
            final qh5 j = x9aVar.j(this.b, gx4Var, this.a);
            s78 s78Var = new s78() {
                @Override
                public final void c(o14 o14Var, long j2, gx4 gx4Var2, boolean z6) {
                    boolean z7;
                    tmc tmcVar = tmc.this;
                    int i3 = b;
                    qh5 qh5Var = j;
                    umc umcVar = tmcVar.j;
                    if (umcVar.c) {
                        synchronized (umcVar.k) {
                            boolean z8 = true;
                            if (((rmc) ((ArrayList) tmcVar.j.l.b).get(tmcVar.a)).a.size() <= 1 || i3 != 2) {
                                ((p14) tmcVar.c.b.get(tmcVar.a)).getClass();
                                if (j2 != -9223372036854775807L) {
                                    z7 = true;
                                } else {
                                    z7 = false;
                                }
                                tjf.p("MediaItem duration required for sequence looping could not be extracted.", z7);
                                tmcVar.i += j2;
                                synchronized (tmcVar.j.p) {
                                    if (z6) {
                                        tmcVar.j.x--;
                                    }
                                    umc umcVar2 = tmcVar.j;
                                    if (umcVar2.x != 0) {
                                        z8 = false;
                                    }
                                    long j3 = tmcVar.i;
                                    long j4 = umcVar2.w;
                                    if (j3 > j4 || z8) {
                                        umcVar2.w = Math.max(j3, j4);
                                        for (int i4 = 0; i4 < tmcVar.j.j.size(); i4++) {
                                            ((wpa) tmcVar.j.j.get(i4)).getClass();
                                        }
                                    }
                                }
                            }
                        }
                    }
                    qh5Var.c(o14Var, j2, gx4Var2, z6);
                }
            };
            HashMap hashMap = ((wpa) this.j.j.get(this.a)).h;
            if (b != 1 && b != 2) {
                z2 = false;
            } else {
                z2 = true;
            }
            tjf.f(z2);
            if (hashMap.get(Integer.valueOf(b)) == null) {
                z3 = true;
            } else {
                z3 = false;
            }
            tjf.f(z3);
            hashMap.put(Integer.valueOf(b), s78Var);
            SparseIntArray sparseIntArray = (SparseIntArray) this.j.l.e;
            String str = swc.a;
            if (sparseIntArray.indexOfKey(b) >= 0) {
                i = sparseIntArray.get(b) + 1;
            } else {
                i = 1;
            }
            sparseIntArray.put(b, i);
            qqa qqaVar2 = this.j.l;
            ArrayList arrayList2 = (ArrayList) qqaVar2.b;
            int i3 = 0;
            for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                if (((rmc) arrayList2.get(i4)).a.indexOfKey(b) >= 0) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (z4) {
                    i3++;
                }
            }
            if (((SparseIntArray) qqaVar2.e).get(b) == i3) {
                this.j.e();
                this.j.i.c(2, x9aVar).b();
            }
            return j;
        }
    }

    public final void e(int i) {
        boolean z;
        umc umcVar = this.j;
        qqa qqaVar = umcVar.l;
        boolean z2 = false;
        if (((x9a) ((SparseArray) qqaVar.c).get(i)) == null) {
            z = true;
        } else {
            z = false;
        }
        tjf.q(z);
        x06 x06Var = this.c.b;
        int i2 = this.a;
        tjf.e("Gaps can not be transmuxed.", !((p14) x06Var.get(i2)).a());
        SparseArray sparseArray = ((rmc) ((ArrayList) qqaVar.b).get(i2)).a;
        String str = swc.a;
        if (sparseArray.indexOfKey(i) >= 0) {
            z2 = true;
        }
        tjf.q(z2);
        qqaVar.Y(i, new ja4((gx4) sparseArray.get(i), this.d, umcVar.n, this.g, umcVar.g));
    }

    @Override
    public final boolean g(int i, gx4 gx4Var) {
        boolean z;
        boolean h;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        int b = cpf.b(gx4Var.t);
        synchronized (this.j.k) {
            qqa qqaVar = this.j.l;
            int i2 = this.a;
            qqaVar.getClass();
            int b2 = cpf.b(gx4Var.t);
            SparseArray sparseArray = ((rmc) ((ArrayList) qqaVar.b).get(i2)).a;
            boolean z6 = false;
            if (sparseArray.indexOfKey(b2) >= 0) {
                z = true;
            } else {
                z = false;
            }
            tjf.q(!z);
            sparseArray.put(b2, gx4Var);
            if (this.j.l.H()) {
                ArrayList arrayList = (ArrayList) this.j.l.b;
                int i3 = 0;
                int i4 = 0;
                for (int i5 = 0; i5 < arrayList.size(); i5++) {
                    SparseArray sparseArray2 = ((rmc) arrayList.get(i5)).a;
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
                nx7 nx7Var = this.j.n;
                if (nx7Var.m != 2) {
                    if (nx7Var.d.size() == 0) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    tjf.p("The track count cannot be changed after adding track formats.", z4);
                    nx7Var.s = i6;
                }
                ((AtomicInteger) this.g.e).set(i6);
            }
            h = h(i, gx4Var);
            if (!h && cpf.b(gx4Var.t) == 2) {
                nx7 nx7Var2 = this.j.n;
                float c = cpf.c(gx4Var, this.b.f.b);
                if (c == 90.0f || c == 180.0f || c == 270.0f) {
                    int round = 360 - Math.round(c);
                    if (nx7Var2.d.size() != 0 && nx7Var2.r != round) {
                        z3 = false;
                    } else {
                        z3 = true;
                    }
                    tjf.p("The additional rotation cannot be changed after adding track formats.", z3);
                    nx7Var2.r = round;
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
                tjf.q(z6);
            } else {
                sparseBooleanArray.put(b, h);
            }
        }
        return h;
    }

    public final boolean h(int r10, defpackage.gx4 r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tmc.h(int, gx4):boolean");
    }

    @Override
    public final void f(long j) {
    }
}
