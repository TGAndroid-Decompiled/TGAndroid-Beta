package defpackage;

import android.content.Context;
import android.media.metrics.LogSessionId;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicInteger;
public final class k1f implements vy {
    public final int a;
    public final ky3 b;
    public final ht2 c;
    public final d1f d;
    public final wki e;
    public final vg3 f;
    public final vn2 g;
    public final LogSessionId h;
    public long i;
    public final l1f j;

    public k1f(l1f l1fVar, int i, ht2 ht2Var, d1f d1fVar, wki wkiVar, vg3 vg3Var, vn2 vn2Var, LogSessionId logSessionId) {
        this.j = l1fVar;
        this.a = i;
        this.b = (ky3) ((ly3) ht2Var.b.get(i)).a.get(0);
        this.c = ht2Var;
        this.d = d1fVar;
        this.e = wkiVar;
        this.f = vg3Var;
        this.g = vn2Var;
        this.h = logSessionId;
    }

    @Override
    public final void a(cb4 cb4Var) {
        this.j.c(cb4Var);
    }

    public final void b(et4 et4Var) {
        boolean z;
        boolean z2;
        et4 et4Var2;
        long j;
        int i;
        boolean z3;
        boolean z4;
        String str = et4Var.t;
        int b = l4i.b(str);
        l1f l1fVar = this.j;
        d57 d57Var = l1fVar.d;
        zzf zzfVar = l1fVar.l;
        if (((t2a) ((SparseArray) zzfVar.c).get(b)) == null) {
            z = true;
        } else {
            z = false;
        }
        wyh.q(z);
        SparseArray sparseArray = ((i1f) ((ArrayList) zzfVar.b).get(this.a)).a;
        String str2 = lbf.a;
        if (sparseArray.indexOfKey(b) >= 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        wyh.q(z2);
        et4 et4Var3 = (et4) sparseArray.get(b);
        boolean i2 = xn7.i(str);
        vn2 vn2Var = this.g;
        ht2 ht2Var = this.c;
        if (i2) {
            zzfVar.A(1, new t50(et4Var3, et4Var, this.d, this.b, ht2Var.d.a, this.e, d57Var, l1fVar.n, vn2Var, this.h));
            return;
        }
        if (xn7.m(str)) {
            if (this.d.d == 1) {
                z4 = true;
            } else {
                z4 = false;
            }
            xn2 xn2Var = et4Var3.L;
            if (xn2Var == null || !xn2Var.f()) {
                xn2Var = xn2.h;
            }
            if (z4 && xn2.h(xn2Var)) {
                xn2Var = xn2.h;
            }
            dt4 a = et4Var3.a();
            a.K = xn2Var;
            et4Var2 = new et4(a);
        } else if (xn7.k(str)) {
            dt4 a2 = et4Var.a();
            xn2 xn2Var2 = et4Var.L;
            if (xn2Var2 == null || !xn2Var2.f()) {
                xn2Var2 = xn2.h;
            }
            a2.K = xn2Var2;
            et4Var2 = new et4(a2);
        } else {
            throw cb4.d(new IllegalArgumentException("assetLoaderOutputFormat has to have a audio, video or image mimetype."));
        }
        Context context = l1fVar.a;
        d8i d8iVar = ht2Var.c;
        fv5 fv5Var = ht2Var.d.b;
        yr7 yr7Var = l1fVar.n;
        tlb tlbVar = new tlb(this, (byte) 14);
        et4 et4Var4 = et4Var2;
        long j2 = l1fVar.g;
        ArrayList arrayList = (ArrayList) zzfVar.b;
        if (arrayList.size() < 2) {
            j = j2;
            i = 2;
        } else {
            int i3 = 0;
            int i4 = 0;
            while (i3 < arrayList.size()) {
                long j3 = j2;
                if (((i1f) arrayList.get(i3)).a.indexOfKey(2) >= 0) {
                    i4++;
                }
                i3++;
                j2 = j3;
            }
            j = j2;
            i = 2;
            if (i4 > 1) {
                z3 = true;
                zzfVar.A(i, new ngf(context, et4Var4, this.d, d8iVar, fv5Var, this.f, d57Var, yr7Var, tlbVar, vn2Var, j, z3, l1fVar.t, this.h));
            }
        }
        z3 = false;
        zzfVar.A(i, new ngf(context, et4Var4, this.d, d8iVar, fv5Var, this.f, d57Var, yr7Var, tlbVar, vn2Var, j, z3, l1fVar.t, this.h));
    }

    @Override
    public final void c(int i) {
        if (i <= 0) {
            a(cb4.a(1001, new IllegalStateException("AssetLoader instances must provide at least 1 track.")));
            return;
        }
        synchronized (this.j.k) {
            zzf zzfVar = this.j.l;
            ((i1f) ((ArrayList) zzfVar.b).get(this.a)).b = i;
        }
    }

    @Override
    public final q2a d(et4 et4Var) {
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
            final int b = l4i.b(et4Var.t);
            SparseBooleanArray sparseBooleanArray = (SparseBooleanArray) this.j.l.d;
            if (sparseBooleanArray.indexOfKey(b) >= 0) {
                z = true;
            } else {
                z = false;
            }
            wyh.q(z);
            if (sparseBooleanArray.get(b)) {
                zzf zzfVar = this.j.l;
                ArrayList arrayList = (ArrayList) zzfVar.b;
                wyh.p("Primary track can only be queried after all tracks are added.", zzfVar.t());
                int i2 = 0;
                while (true) {
                    if (i2 < arrayList.size()) {
                        if (((i1f) arrayList.get(i2)).a.indexOfKey(b) >= 0) {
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
                    b(et4Var);
                }
            } else {
                e(b);
            }
            t2a t2aVar = (t2a) ((SparseArray) this.j.l.c).get(b);
            if (t2aVar == null) {
                return null;
            }
            final jd5 j = t2aVar.j(this.b, et4Var, this.a);
            l28 l28Var = new l28() {
                @Override
                public final void c(ky3 ky3Var, long j2, et4 et4Var2, boolean z6) {
                    boolean z7;
                    k1f k1fVar = k1f.this;
                    int i3 = b;
                    jd5 jd5Var = j;
                    l1f l1fVar = k1fVar.j;
                    if (l1fVar.c) {
                        synchronized (l1fVar.k) {
                            boolean z8 = true;
                            if (((i1f) ((ArrayList) k1fVar.j.l.b).get(k1fVar.a)).a.size() <= 1 || i3 != 2) {
                                ((ly3) k1fVar.c.b.get(k1fVar.a)).getClass();
                                if (j2 != -9223372036854775807L) {
                                    z7 = true;
                                } else {
                                    z7 = false;
                                }
                                wyh.p("MediaItem duration required for sequence looping could not be extracted.", z7);
                                k1fVar.i += j2;
                                synchronized (k1fVar.j.p) {
                                    if (z6) {
                                        k1fVar.j.x--;
                                    }
                                    l1f l1fVar2 = k1fVar.j;
                                    if (l1fVar2.x != 0) {
                                        z8 = false;
                                    }
                                    long j3 = k1fVar.i;
                                    long j4 = l1fVar2.w;
                                    if (j3 > j4 || z8) {
                                        l1fVar2.w = Math.max(j3, j4);
                                        for (int i4 = 0; i4 < k1fVar.j.j.size(); i4++) {
                                            ((fia) k1fVar.j.j.get(i4)).getClass();
                                        }
                                    }
                                }
                            }
                        }
                    }
                    jd5Var.c(ky3Var, j2, et4Var2, z6);
                }
            };
            HashMap hashMap = ((fia) this.j.j.get(this.a)).h;
            if (b != 1 && b != 2) {
                z2 = false;
            } else {
                z2 = true;
            }
            wyh.f(z2);
            if (hashMap.get(Integer.valueOf(b)) == null) {
                z3 = true;
            } else {
                z3 = false;
            }
            wyh.f(z3);
            hashMap.put(Integer.valueOf(b), l28Var);
            SparseIntArray sparseIntArray = (SparseIntArray) this.j.l.e;
            String str = lbf.a;
            if (sparseIntArray.indexOfKey(b) >= 0) {
                i = sparseIntArray.get(b) + 1;
            } else {
                i = 1;
            }
            sparseIntArray.put(b, i);
            zzf zzfVar2 = this.j.l;
            ArrayList arrayList2 = (ArrayList) zzfVar2.b;
            int i3 = 0;
            for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                if (((i1f) arrayList2.get(i4)).a.indexOfKey(b) >= 0) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (z4) {
                    i3++;
                }
            }
            if (((SparseIntArray) zzfVar2.e).get(b) == i3) {
                this.j.e();
                this.j.i.c(2, t2aVar).b();
            }
            return j;
        }
    }

    public final void e(int i) {
        boolean z;
        l1f l1fVar = this.j;
        zzf zzfVar = l1fVar.l;
        boolean z2 = false;
        if (((t2a) ((SparseArray) zzfVar.c).get(i)) == null) {
            z = true;
        } else {
            z = false;
        }
        wyh.q(z);
        fv5 fv5Var = this.c.b;
        int i2 = this.a;
        wyh.e("Gaps can not be transmuxed.", !((ly3) fv5Var.get(i2)).a());
        SparseArray sparseArray = ((i1f) ((ArrayList) zzfVar.b).get(i2)).a;
        String str = lbf.a;
        if (sparseArray.indexOfKey(i) >= 0) {
            z2 = true;
        }
        wyh.q(z2);
        zzfVar.A(i, new q64((et4) sparseArray.get(i), this.d, l1fVar.n, this.g, l1fVar.g));
    }

    @Override
    public final boolean g(int i, et4 et4Var) {
        boolean z;
        boolean h;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        int b = l4i.b(et4Var.t);
        synchronized (this.j.k) {
            zzf zzfVar = this.j.l;
            int i2 = this.a;
            zzfVar.getClass();
            int b2 = l4i.b(et4Var.t);
            SparseArray sparseArray = ((i1f) ((ArrayList) zzfVar.b).get(i2)).a;
            boolean z6 = false;
            if (sparseArray.indexOfKey(b2) >= 0) {
                z = true;
            } else {
                z = false;
            }
            wyh.q(!z);
            sparseArray.put(b2, et4Var);
            if (this.j.l.t()) {
                ArrayList arrayList = (ArrayList) this.j.l.b;
                int i3 = 0;
                int i4 = 0;
                for (int i5 = 0; i5 < arrayList.size(); i5++) {
                    SparseArray sparseArray2 = ((i1f) arrayList.get(i5)).a;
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
                yr7 yr7Var = this.j.n;
                if (yr7Var.m != 2) {
                    if (yr7Var.d.size() == 0) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    wyh.p("The track count cannot be changed after adding track formats.", z4);
                    yr7Var.s = i6;
                }
                ((AtomicInteger) this.g.e).set(i6);
            }
            h = h(i, et4Var);
            if (!h && l4i.b(et4Var.t) == 2) {
                yr7 yr7Var2 = this.j.n;
                float c = l4i.c(et4Var, this.b.f.b);
                if (c == 90.0f || c == 180.0f || c == 270.0f) {
                    int round = 360 - Math.round(c);
                    if (yr7Var2.d.size() != 0 && yr7Var2.r != round) {
                        z3 = false;
                    } else {
                        z3 = true;
                    }
                    wyh.p("The additional rotation cannot be changed after adding track formats.", z3);
                    yr7Var2.r = round;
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
                wyh.q(z6);
            } else {
                sparseBooleanArray.put(b, h);
            }
        }
        return h;
    }

    public final boolean h(int r10, defpackage.et4 r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k1f.h(int, et4):boolean");
    }

    @Override
    public final void f(long j) {
    }
}
