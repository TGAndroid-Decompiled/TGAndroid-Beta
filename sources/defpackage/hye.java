package defpackage;

import android.content.Context;
import android.media.metrics.LogSessionId;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicInteger;
public final class hye implements vy {
    public final int a;
    public final jy3 b;
    public final gt2 c;
    public final aye d;
    public final chi e;
    public final ug3 f;
    public final un2 g;
    public final LogSessionId h;
    public long i;
    public final iye j;

    public hye(iye iyeVar, int i, gt2 gt2Var, aye ayeVar, chi chiVar, ug3 ug3Var, un2 un2Var, LogSessionId logSessionId) {
        this.j = iyeVar;
        this.a = i;
        this.b = (jy3) ((ky3) gt2Var.b.get(i)).a.get(0);
        this.c = gt2Var;
        this.d = ayeVar;
        this.e = chiVar;
        this.f = ug3Var;
        this.g = un2Var;
        this.h = logSessionId;
    }

    @Override
    public final void a(bb4 bb4Var) {
        this.j.c(bb4Var);
    }

    public final void b(dt4 dt4Var) {
        boolean z;
        boolean z2;
        dt4 dt4Var2;
        long j;
        int i;
        boolean z3;
        boolean z4;
        String str = dt4Var.t;
        int b = t0i.b(str);
        iye iyeVar = this.j;
        w37 w37Var = iyeVar.d;
        ewf ewfVar = iyeVar.l;
        if (((a1a) ((SparseArray) ewfVar.c).get(b)) == null) {
            z = true;
        } else {
            z = false;
        }
        evh.q(z);
        SparseArray sparseArray = ((fye) ((ArrayList) ewfVar.b).get(this.a)).a;
        String str2 = t7f.a;
        if (sparseArray.indexOfKey(b) >= 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        evh.q(z2);
        dt4 dt4Var3 = (dt4) sparseArray.get(b);
        boolean i2 = sm7.i(str);
        un2 un2Var = this.g;
        gt2 gt2Var = this.c;
        if (i2) {
            ewfVar.A(1, new t50(dt4Var3, dt4Var, this.d, this.b, gt2Var.d.a, this.e, w37Var, iyeVar.n, un2Var, this.h));
            return;
        }
        if (sm7.m(str)) {
            if (this.d.d == 1) {
                z4 = true;
            } else {
                z4 = false;
            }
            wn2 wn2Var = dt4Var3.L;
            if (wn2Var == null || !wn2Var.f()) {
                wn2Var = wn2.h;
            }
            if (z4 && wn2.h(wn2Var)) {
                wn2Var = wn2.h;
            }
            ct4 a = dt4Var3.a();
            a.K = wn2Var;
            dt4Var2 = new dt4(a);
        } else if (sm7.k(str)) {
            ct4 a2 = dt4Var.a();
            wn2 wn2Var2 = dt4Var.L;
            if (wn2Var2 == null || !wn2Var2.f()) {
                wn2Var2 = wn2.h;
            }
            a2.K = wn2Var2;
            dt4Var2 = new dt4(a2);
        } else {
            throw bb4.d(new IllegalArgumentException("assetLoaderOutputFormat has to have a audio, video or image mimetype."));
        }
        Context context = iyeVar.a;
        k4i k4iVar = gt2Var.c;
        dv5 dv5Var = gt2Var.d.b;
        tq7 tq7Var = iyeVar.n;
        uce uceVar = new uce(this, (byte) 11);
        dt4 dt4Var4 = dt4Var2;
        long j2 = iyeVar.g;
        ArrayList arrayList = (ArrayList) ewfVar.b;
        if (arrayList.size() < 2) {
            j = j2;
            i = 2;
        } else {
            int i3 = 0;
            int i4 = 0;
            while (i3 < arrayList.size()) {
                long j3 = j2;
                if (((fye) arrayList.get(i3)).a.indexOfKey(2) >= 0) {
                    i4++;
                }
                i3++;
                j2 = j3;
            }
            j = j2;
            i = 2;
            if (i4 > 1) {
                z3 = true;
                ewfVar.A(i, new rcf(context, dt4Var4, this.d, k4iVar, dv5Var, this.f, w37Var, tq7Var, uceVar, un2Var, j, z3, iyeVar.t, this.h));
            }
        }
        z3 = false;
        ewfVar.A(i, new rcf(context, dt4Var4, this.d, k4iVar, dv5Var, this.f, w37Var, tq7Var, uceVar, un2Var, j, z3, iyeVar.t, this.h));
    }

    @Override
    public final void c(int i) {
        if (i <= 0) {
            a(bb4.a(1001, new IllegalStateException("AssetLoader instances must provide at least 1 track.")));
            return;
        }
        synchronized (this.j.k) {
            ewf ewfVar = this.j.l;
            ((fye) ((ArrayList) ewfVar.b).get(this.a)).b = i;
        }
    }

    @Override
    public final x0a d(dt4 dt4Var) {
        boolean z;
        boolean z2;
        boolean z3;
        int i;
        boolean z4;
        boolean z5;
        synchronized (this.j.k) {
            if (!this.j.l.t()) {
                return null;
            }
            final int b = t0i.b(dt4Var.t);
            SparseBooleanArray sparseBooleanArray = (SparseBooleanArray) this.j.l.d;
            if (sparseBooleanArray.indexOfKey(b) >= 0) {
                z = true;
            } else {
                z = false;
            }
            evh.q(z);
            if (sparseBooleanArray.get(b)) {
                ewf ewfVar = this.j.l;
                ArrayList arrayList = (ArrayList) ewfVar.b;
                evh.p("Primary track can only be queried after all tracks are added.", ewfVar.t());
                int i2 = 0;
                while (true) {
                    if (i2 < arrayList.size()) {
                        if (((fye) arrayList.get(i2)).a.indexOfKey(b) >= 0) {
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
                    b(dt4Var);
                }
            } else {
                e(b);
            }
            a1a a1aVar = (a1a) ((SparseArray) this.j.l.c).get(b);
            if (a1aVar == null) {
                return null;
            }
            final hd5 j = a1aVar.j(this.b, dt4Var, this.a);
            u08 u08Var = new u08() {
                @Override
                public final void c(jy3 jy3Var, long j2, dt4 dt4Var2, boolean z6) {
                    boolean z7;
                    hye hyeVar = hye.this;
                    int i3 = b;
                    hd5 hd5Var = j;
                    iye iyeVar = hyeVar.j;
                    if (iyeVar.c) {
                        synchronized (iyeVar.k) {
                            boolean z8 = true;
                            if (((fye) ((ArrayList) hyeVar.j.l.b).get(hyeVar.a)).a.size() <= 1 || i3 != 2) {
                                ((ky3) hyeVar.c.b.get(hyeVar.a)).getClass();
                                if (j2 != -9223372036854775807L) {
                                    z7 = true;
                                } else {
                                    z7 = false;
                                }
                                evh.p("MediaItem duration required for sequence looping could not be extracted.", z7);
                                hyeVar.i += j2;
                                synchronized (hyeVar.j.p) {
                                    if (z6) {
                                        hyeVar.j.x--;
                                    }
                                    iye iyeVar2 = hyeVar.j;
                                    if (iyeVar2.x != 0) {
                                        z8 = false;
                                    }
                                    long j3 = hyeVar.i;
                                    long j4 = iyeVar2.w;
                                    if (j3 > j4 || z8) {
                                        iyeVar2.w = Math.max(j3, j4);
                                        for (int i4 = 0; i4 < hyeVar.j.j.size(); i4++) {
                                            ((lga) hyeVar.j.j.get(i4)).getClass();
                                        }
                                    }
                                }
                            }
                        }
                    }
                    hd5Var.c(jy3Var, j2, dt4Var2, z6);
                }
            };
            HashMap hashMap = ((lga) this.j.j.get(this.a)).h;
            if (b != 1 && b != 2) {
                z2 = false;
            } else {
                z2 = true;
            }
            evh.f(z2);
            if (hashMap.get(Integer.valueOf(b)) == null) {
                z3 = true;
            } else {
                z3 = false;
            }
            evh.f(z3);
            hashMap.put(Integer.valueOf(b), u08Var);
            SparseIntArray sparseIntArray = (SparseIntArray) this.j.l.e;
            String str = t7f.a;
            if (sparseIntArray.indexOfKey(b) >= 0) {
                i = sparseIntArray.get(b) + 1;
            } else {
                i = 1;
            }
            sparseIntArray.put(b, i);
            ewf ewfVar2 = this.j.l;
            ArrayList arrayList2 = (ArrayList) ewfVar2.b;
            int i3 = 0;
            for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                if (((fye) arrayList2.get(i4)).a.indexOfKey(b) >= 0) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (z4) {
                    i3++;
                }
            }
            if (((SparseIntArray) ewfVar2.e).get(b) == i3) {
                this.j.e();
                this.j.i.c(2, a1aVar).b();
            }
            return j;
        }
    }

    public final void e(int i) {
        boolean z;
        iye iyeVar = this.j;
        ewf ewfVar = iyeVar.l;
        boolean z2 = false;
        if (((a1a) ((SparseArray) ewfVar.c).get(i)) == null) {
            z = true;
        } else {
            z = false;
        }
        evh.q(z);
        dv5 dv5Var = this.c.b;
        int i2 = this.a;
        evh.e("Gaps can not be transmuxed.", !((ky3) dv5Var.get(i2)).a());
        SparseArray sparseArray = ((fye) ((ArrayList) ewfVar.b).get(i2)).a;
        String str = t7f.a;
        if (sparseArray.indexOfKey(i) >= 0) {
            z2 = true;
        }
        evh.q(z2);
        ewfVar.A(i, new p64((dt4) sparseArray.get(i), this.d, iyeVar.n, this.g, iyeVar.g));
    }

    @Override
    public final boolean g(int i, dt4 dt4Var) {
        boolean z;
        boolean h;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        int b = t0i.b(dt4Var.t);
        synchronized (this.j.k) {
            ewf ewfVar = this.j.l;
            int i2 = this.a;
            ewfVar.getClass();
            int b2 = t0i.b(dt4Var.t);
            SparseArray sparseArray = ((fye) ((ArrayList) ewfVar.b).get(i2)).a;
            boolean z6 = false;
            if (sparseArray.indexOfKey(b2) >= 0) {
                z = true;
            } else {
                z = false;
            }
            evh.q(!z);
            sparseArray.put(b2, dt4Var);
            if (this.j.l.t()) {
                ArrayList arrayList = (ArrayList) this.j.l.b;
                int i3 = 0;
                int i4 = 0;
                for (int i5 = 0; i5 < arrayList.size(); i5++) {
                    SparseArray sparseArray2 = ((fye) arrayList.get(i5)).a;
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
                tq7 tq7Var = this.j.n;
                if (tq7Var.m != 2) {
                    if (tq7Var.d.size() == 0) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    evh.p("The track count cannot be changed after adding track formats.", z4);
                    tq7Var.s = i6;
                }
                ((AtomicInteger) this.g.e).set(i6);
            }
            h = h(i, dt4Var);
            if (!h && t0i.b(dt4Var.t) == 2) {
                tq7 tq7Var2 = this.j.n;
                float c = t0i.c(dt4Var, this.b.f.b);
                if (c == 90.0f || c == 180.0f || c == 270.0f) {
                    int round = 360 - Math.round(c);
                    if (tq7Var2.d.size() != 0 && tq7Var2.r != round) {
                        z3 = false;
                    } else {
                        z3 = true;
                    }
                    evh.p("The additional rotation cannot be changed after adding track formats.", z3);
                    tq7Var2.r = round;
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
                evh.q(z6);
            } else {
                sparseBooleanArray.put(b, h);
            }
        }
        return h;
    }

    public final boolean h(int r10, defpackage.dt4 r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hye.h(int, dt4):boolean");
    }

    @Override
    public final void f(long j) {
    }
}
