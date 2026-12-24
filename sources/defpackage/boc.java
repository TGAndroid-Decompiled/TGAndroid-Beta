package defpackage;

import android.content.Context;
import android.media.metrics.LogSessionId;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicInteger;
public final class boc implements mz {
    public final int a;
    public final q14 b;
    public final dw2 c;
    public final unc d;
    public final cyf e;
    public final yj3 f;
    public final rq2 g;
    public final LogSessionId h;
    public long i;
    public final coc j;

    public boc(coc cocVar, int i, dw2 dw2Var, unc uncVar, cyf cyfVar, yj3 yj3Var, rq2 rq2Var, LogSessionId logSessionId) {
        this.j = cocVar;
        this.a = i;
        this.b = (q14) ((r14) dw2Var.b.get(i)).a.get(0);
        this.c = dw2Var;
        this.d = uncVar;
        this.e = cyfVar;
        this.f = yj3Var;
        this.g = rq2Var;
        this.h = logSessionId;
    }

    @Override
    public final void a(xe4 xe4Var) {
        this.j.c(xe4Var);
    }

    public final void b(ix4 ix4Var) {
        boolean z;
        boolean z2;
        ix4 ix4Var2;
        long j;
        int i;
        boolean z3;
        boolean z4;
        String str = ix4Var.t;
        int b = kqf.b(str);
        coc cocVar = this.j;
        bb7 bb7Var = cocVar.d;
        qra qraVar = cocVar.l;
        if (((xaa) ((SparseArray) qraVar.c).get(b)) == null) {
            z = true;
        } else {
            z = false;
        }
        alf.q(z);
        SparseArray sparseArray = ((znc) ((ArrayList) qraVar.b).get(this.a)).a;
        String str2 = ayc.a;
        if (sparseArray.indexOfKey(b) >= 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        alf.q(z2);
        ix4 ix4Var3 = (ix4) sparseArray.get(b);
        boolean i2 = zt7.i(str);
        rq2 rq2Var = this.g;
        dw2 dw2Var = this.c;
        if (i2) {
            qraVar.Y(1, new k60(ix4Var3, ix4Var, this.d, this.b, dw2Var.d.a, this.e, bb7Var, cocVar.n, rq2Var, this.h));
            return;
        }
        if (zt7.m(str)) {
            if (this.d.d == 1) {
                z4 = true;
            } else {
                z4 = false;
            }
            tq2 tq2Var = ix4Var3.L;
            if (tq2Var == null || !tq2Var.f()) {
                tq2Var = tq2.h;
            }
            if (z4 && tq2.h(tq2Var)) {
                tq2Var = tq2.h;
            }
            hx4 a = ix4Var3.a();
            a.K = tq2Var;
            ix4Var2 = new ix4(a);
        } else if (zt7.k(str)) {
            hx4 a2 = ix4Var.a();
            tq2 tq2Var2 = ix4Var.L;
            if (tq2Var2 == null || !tq2Var2.f()) {
                tq2Var2 = tq2.h;
            }
            a2.K = tq2Var2;
            ix4Var2 = new ix4(a2);
        } else {
            throw xe4.d(new IllegalArgumentException("assetLoaderOutputFormat has to have a audio, video or image mimetype."));
        }
        Context context = cocVar.a;
        wuf wufVar = dw2Var.c;
        b16 b16Var = dw2Var.d.b;
        by7 by7Var = cocVar.n;
        jzb jzbVar = new jzb(this, (byte) 12);
        ix4 ix4Var4 = ix4Var2;
        long j2 = cocVar.g;
        ArrayList arrayList = (ArrayList) qraVar.b;
        if (arrayList.size() < 2) {
            j = j2;
            i = 2;
        } else {
            int i3 = 0;
            int i4 = 0;
            while (i3 < arrayList.size()) {
                long j3 = j2;
                if (((znc) arrayList.get(i3)).a.indexOfKey(2) >= 0) {
                    i4++;
                }
                i3++;
                j2 = j3;
            }
            j = j2;
            i = 2;
            if (i4 > 1) {
                z3 = true;
                qraVar.Y(i, new z2d(context, ix4Var4, this.d, wufVar, b16Var, this.f, bb7Var, by7Var, jzbVar, rq2Var, j, z3, cocVar.t, this.h));
            }
        }
        z3 = false;
        qraVar.Y(i, new z2d(context, ix4Var4, this.d, wufVar, b16Var, this.f, bb7Var, by7Var, jzbVar, rq2Var, j, z3, cocVar.t, this.h));
    }

    @Override
    public final void c(int i) {
        if (i <= 0) {
            a(xe4.a(1001, new IllegalStateException("AssetLoader instances must provide at least 1 track.")));
            return;
        }
        synchronized (this.j.k) {
            qra qraVar = this.j.l;
            ((znc) ((ArrayList) qraVar.b).get(this.a)).b = i;
        }
    }

    @Override
    public final uaa d(ix4 ix4Var) {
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
            final int b = kqf.b(ix4Var.t);
            SparseBooleanArray sparseBooleanArray = (SparseBooleanArray) this.j.l.d;
            if (sparseBooleanArray.indexOfKey(b) >= 0) {
                z = true;
            } else {
                z = false;
            }
            alf.q(z);
            if (sparseBooleanArray.get(b)) {
                qra qraVar = this.j.l;
                ArrayList arrayList = (ArrayList) qraVar.b;
                alf.p("Primary track can only be queried after all tracks are added.", qraVar.H());
                int i2 = 0;
                while (true) {
                    if (i2 < arrayList.size()) {
                        if (((znc) arrayList.get(i2)).a.indexOfKey(b) >= 0) {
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
                    b(ix4Var);
                }
            } else {
                e(b);
            }
            xaa xaaVar = (xaa) ((SparseArray) this.j.l.c).get(b);
            if (xaaVar == null) {
                return null;
            }
            final uh5 j = xaaVar.j(this.b, ix4Var, this.a);
            p88 p88Var = new p88() {
                @Override
                public final void c(q14 q14Var, long j2, ix4 ix4Var2, boolean z6) {
                    boolean z7;
                    boc bocVar = boc.this;
                    int i3 = b;
                    uh5 uh5Var = j;
                    coc cocVar = bocVar.j;
                    if (cocVar.c) {
                        synchronized (cocVar.k) {
                            boolean z8 = true;
                            if (((znc) ((ArrayList) bocVar.j.l.b).get(bocVar.a)).a.size() <= 1 || i3 != 2) {
                                ((r14) bocVar.c.b.get(bocVar.a)).getClass();
                                if (j2 != -9223372036854775807L) {
                                    z7 = true;
                                } else {
                                    z7 = false;
                                }
                                alf.p("MediaItem duration required for sequence looping could not be extracted.", z7);
                                bocVar.i += j2;
                                synchronized (bocVar.j.p) {
                                    if (z6) {
                                        bocVar.j.x--;
                                    }
                                    coc cocVar2 = bocVar.j;
                                    if (cocVar2.x != 0) {
                                        z8 = false;
                                    }
                                    long j3 = bocVar.i;
                                    long j4 = cocVar2.w;
                                    if (j3 > j4 || z8) {
                                        cocVar2.w = Math.max(j3, j4);
                                        for (int i4 = 0; i4 < bocVar.j.j.size(); i4++) {
                                            ((wqa) bocVar.j.j.get(i4)).getClass();
                                        }
                                    }
                                }
                            }
                        }
                    }
                    uh5Var.c(q14Var, j2, ix4Var2, z6);
                }
            };
            HashMap hashMap = ((wqa) this.j.j.get(this.a)).h;
            if (b != 1 && b != 2) {
                z2 = false;
            } else {
                z2 = true;
            }
            alf.f(z2);
            if (hashMap.get(Integer.valueOf(b)) == null) {
                z3 = true;
            } else {
                z3 = false;
            }
            alf.f(z3);
            hashMap.put(Integer.valueOf(b), p88Var);
            SparseIntArray sparseIntArray = (SparseIntArray) this.j.l.e;
            String str = ayc.a;
            if (sparseIntArray.indexOfKey(b) >= 0) {
                i = sparseIntArray.get(b) + 1;
            } else {
                i = 1;
            }
            sparseIntArray.put(b, i);
            qra qraVar2 = this.j.l;
            ArrayList arrayList2 = (ArrayList) qraVar2.b;
            int i3 = 0;
            for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                if (((znc) arrayList2.get(i4)).a.indexOfKey(b) >= 0) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (z4) {
                    i3++;
                }
            }
            if (((SparseIntArray) qraVar2.e).get(b) == i3) {
                this.j.e();
                this.j.i.c(2, xaaVar).b();
            }
            return j;
        }
    }

    public final void e(int i) {
        boolean z;
        coc cocVar = this.j;
        qra qraVar = cocVar.l;
        boolean z2 = false;
        if (((xaa) ((SparseArray) qraVar.c).get(i)) == null) {
            z = true;
        } else {
            z = false;
        }
        alf.q(z);
        b16 b16Var = this.c.b;
        int i2 = this.a;
        alf.e("Gaps can not be transmuxed.", !((r14) b16Var.get(i2)).a());
        SparseArray sparseArray = ((znc) ((ArrayList) qraVar.b).get(i2)).a;
        String str = ayc.a;
        if (sparseArray.indexOfKey(i) >= 0) {
            z2 = true;
        }
        alf.q(z2);
        qraVar.Y(i, new la4((ix4) sparseArray.get(i), this.d, cocVar.n, this.g, cocVar.g));
    }

    @Override
    public final boolean g(int i, ix4 ix4Var) {
        boolean z;
        boolean h;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        int b = kqf.b(ix4Var.t);
        synchronized (this.j.k) {
            qra qraVar = this.j.l;
            int i2 = this.a;
            qraVar.getClass();
            int b2 = kqf.b(ix4Var.t);
            SparseArray sparseArray = ((znc) ((ArrayList) qraVar.b).get(i2)).a;
            boolean z6 = false;
            if (sparseArray.indexOfKey(b2) >= 0) {
                z = true;
            } else {
                z = false;
            }
            alf.q(!z);
            sparseArray.put(b2, ix4Var);
            if (this.j.l.H()) {
                ArrayList arrayList = (ArrayList) this.j.l.b;
                int i3 = 0;
                int i4 = 0;
                for (int i5 = 0; i5 < arrayList.size(); i5++) {
                    SparseArray sparseArray2 = ((znc) arrayList.get(i5)).a;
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
                by7 by7Var = this.j.n;
                if (by7Var.m != 2) {
                    if (by7Var.d.size() == 0) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    alf.p("The track count cannot be changed after adding track formats.", z4);
                    by7Var.s = i6;
                }
                ((AtomicInteger) this.g.e).set(i6);
            }
            h = h(i, ix4Var);
            if (!h && kqf.b(ix4Var.t) == 2) {
                by7 by7Var2 = this.j.n;
                float c = kqf.c(ix4Var, this.b.f.b);
                if (c == 90.0f || c == 180.0f || c == 270.0f) {
                    int round = 360 - Math.round(c);
                    if (by7Var2.d.size() != 0 && by7Var2.r != round) {
                        z3 = false;
                    } else {
                        z3 = true;
                    }
                    alf.p("The additional rotation cannot be changed after adding track formats.", z3);
                    by7Var2.r = round;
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
                alf.q(z6);
            } else {
                sparseBooleanArray.put(b, h);
            }
        }
        return h;
    }

    public final boolean h(int r10, defpackage.ix4 r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.boc.h(int, ix4):boolean");
    }

    @Override
    public final void f(long j) {
    }
}
