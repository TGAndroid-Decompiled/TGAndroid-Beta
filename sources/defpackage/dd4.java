package defpackage;

import android.os.SystemClock;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Random;
public final class dd4 {
    public static final Random g = new Random();
    public final String a;
    public final vc4 b;
    public boolean e;
    public final HashMap c = new HashMap();
    public ArrayList d = new ArrayList();
    public long f = SystemClock.uptimeMillis();

    public dd4(yt3 yt3Var, String str, vc4 vc4Var) {
        this.a = str;
        this.b = vc4Var;
    }

    public final void a(cd4 cd4Var, long j) {
        cd4Var.a(j);
        cd4Var.f = -1L;
        yc4 yc4Var = cd4Var.a;
        this.c.remove(yc4Var.a());
        ad4 ad4Var = null;
        if (!cd4Var.h && cd4Var.d >= 300) {
            ArrayList arrayList = new ArrayList(cd4Var.i);
            arrayList.add(new float[]{cd4Var.l, cd4Var.m});
            float f = cd4Var.j;
            Collections.sort(arrayList, new c23((byte) 16));
            int size = arrayList.size();
            float f2 = 0.0f;
            int i = 0;
            float f3 = 0.0f;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                float[] fArr = (float[]) obj;
                float max = Math.max(fArr[0], f3);
                float min = Math.min(fArr[1], f);
                if (min > max) {
                    f2 = (min - max) + f2;
                }
                f3 = Math.max(f3, min);
            }
            ad4 ad4Var2 = new ad4(yc4Var.c, yc4Var.e, cd4Var.b, (int) Math.min(cd4Var.d, 300000L), (int) Math.min(cd4Var.e, 300000L), Math.round((cd4Var.j / cd4Var.k) * 1000.0f), Math.round((f2 / cd4Var.j) * 1000.0f), yc4Var.j, cd4Var.q.a);
            ad4Var2.a = yc4Var.a;
            ad4Var2.b = yc4Var.b;
            ad4Var = ad4Var2;
        }
        if (ad4Var != null) {
            vc4 vc4Var = this.b;
            ad4Var.l = wc4.g(vc4Var.b);
            ArrayList arrayList2 = vc4Var.d;
            if (arrayList2.isEmpty()) {
                pl.f3(vc4Var.e, 1000L);
            }
            arrayList2.add(ad4Var);
        }
    }

    public final void b(boolean z) {
        if (this.e != z) {
            this.e = z;
            if (!z) {
                long uptimeMillis = SystemClock.uptimeMillis();
                ArrayList arrayList = new ArrayList(this.c.values());
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    a((cd4) obj, uptimeMillis);
                }
                return;
            }
            this.f = SystemClock.uptimeMillis();
            d(this.d);
        }
    }

    public final void c() {
        boolean z;
        boolean z2;
        cd4 cd4Var;
        long uptimeMillis = SystemClock.uptimeMillis();
        HashMap hashMap = this.c;
        ArrayList arrayList = new ArrayList(hashMap.values());
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            cd4 cd4Var2 = (cd4) obj;
            if (!cd4Var2.h && cd4Var2.f >= 0 && uptimeMillis - cd4Var2.c >= 300000) {
                z = true;
            } else {
                z = false;
            }
            if (z || (cd4Var2.f < 0 && uptimeMillis - cd4Var2.g >= 300)) {
                a(cd4Var2, uptimeMillis);
            }
            if (z) {
                ArrayList arrayList2 = this.d;
                int size2 = arrayList2.size();
                int i2 = 0;
                while (i2 < size2) {
                    Object obj2 = arrayList2.get(i2);
                    i2++;
                    yc4 yc4Var = (yc4) obj2;
                    if (yc4Var.a().equals(cd4Var2.a.a())) {
                        if (uptimeMillis - this.f > 15000) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        cd4Var2.h = z2;
                        cd4Var2.f = uptimeMillis;
                        String a = yc4Var.a();
                        if (cd4Var2.h) {
                            cd4Var = cd4Var2;
                        } else {
                            cd4Var = new cd4(this, yc4Var, uptimeMillis);
                        }
                        hashMap.put(a, cd4Var);
                    }
                }
            }
        }
    }

    public final void d(ArrayList arrayList) {
        this.d = arrayList;
        if (this.e) {
            long uptimeMillis = SystemClock.uptimeMillis();
            HashSet hashSet = new HashSet();
            int size = arrayList.size();
            int i = 0;
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                hashSet.add(((yc4) obj).a());
            }
            HashMap hashMap = this.c;
            for (cd4 cd4Var : hashMap.values()) {
                if (cd4Var.f >= 0 && !hashSet.contains(cd4Var.a.a())) {
                    cd4Var.a(uptimeMillis);
                    cd4Var.f = -1L;
                    cd4Var.g = uptimeMillis;
                }
            }
            int size2 = arrayList.size();
            while (i < size2) {
                Object obj2 = arrayList.get(i);
                i++;
                yc4 yc4Var = (yc4) obj2;
                cd4 cd4Var2 = (cd4) hashMap.get(yc4Var.a());
                if (cd4Var2 != null && !Objects.equals(cd4Var2.a.j, yc4Var.j)) {
                    a(cd4Var2, uptimeMillis);
                    cd4Var2 = null;
                }
                if (cd4Var2 == null) {
                    hashMap.put(yc4Var.a(), new cd4(this, yc4Var, uptimeMillis));
                } else {
                    if (cd4Var2.f < 0) {
                        cd4Var2.f = uptimeMillis;
                    }
                    cd4Var2.b(yc4Var, uptimeMillis);
                }
            }
        }
    }

    public final void e() {
        long uptimeMillis = SystemClock.uptimeMillis();
        HashMap hashMap = this.c;
        for (cd4 cd4Var : hashMap.values()) {
            cd4Var.a(uptimeMillis);
        }
        this.f = uptimeMillis;
        if (this.e) {
            ArrayList arrayList = this.d;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                yc4 yc4Var = (yc4) obj;
                if (hashMap.get(yc4Var.a()) != null && ((cd4) hashMap.get(yc4Var.a())).h) {
                    hashMap.put(yc4Var.a(), new cd4(this, yc4Var, uptimeMillis));
                }
            }
        }
    }
}
