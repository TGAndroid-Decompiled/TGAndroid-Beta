package defpackage;

import android.os.SystemClock;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Random;
public final class cj4 {
    public static final Random g = new Random();
    public final String a;
    public final ti4 b;
    public boolean e;
    public final HashMap c = new HashMap();
    public ArrayList d = new ArrayList();
    public long f = SystemClock.uptimeMillis();

    public cj4(hv3 hv3Var, String str, ti4 ti4Var) {
        this.a = str;
        this.b = ti4Var;
    }

    public final void a(bj4 bj4Var, long j) {
        bj4Var.a(j);
        bj4Var.f = -1L;
        wi4 wi4Var = bj4Var.a;
        this.c.remove(wi4Var.a());
        yi4 yi4Var = null;
        if (!bj4Var.h && bj4Var.d >= 300) {
            ArrayList arrayList = new ArrayList(bj4Var.i);
            arrayList.add(new float[]{bj4Var.l, bj4Var.m});
            float f = bj4Var.j;
            Collections.sort(arrayList, new d53((byte) 16));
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
            yi4 yi4Var2 = new yi4(wi4Var.c, wi4Var.e, bj4Var.b, (int) Math.min(bj4Var.d, 300000L), (int) Math.min(bj4Var.e, 300000L), Math.round((bj4Var.j / bj4Var.k) * 1000.0f), Math.round((f2 / bj4Var.j) * 1000.0f), wi4Var.j, bj4Var.q.a);
            yi4Var2.a = wi4Var.a;
            yi4Var2.b = wi4Var.b;
            yi4Var = yi4Var2;
        }
        if (yi4Var != null) {
            ti4 ti4Var = this.b;
            yi4Var.l = ui4.g(ti4Var.b);
            ArrayList arrayList2 = ti4Var.d;
            if (arrayList2.isEmpty()) {
                cn.h3(ti4Var.e, 1000L);
            }
            arrayList2.add(yi4Var);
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
                    a((bj4) obj, uptimeMillis);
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
        bj4 bj4Var;
        long uptimeMillis = SystemClock.uptimeMillis();
        HashMap hashMap = this.c;
        ArrayList arrayList = new ArrayList(hashMap.values());
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            bj4 bj4Var2 = (bj4) obj;
            if (!bj4Var2.h && bj4Var2.f >= 0 && uptimeMillis - bj4Var2.c >= 300000) {
                z = true;
            } else {
                z = false;
            }
            if (z || (bj4Var2.f < 0 && uptimeMillis - bj4Var2.g >= 300)) {
                a(bj4Var2, uptimeMillis);
            }
            if (z) {
                ArrayList arrayList2 = this.d;
                int size2 = arrayList2.size();
                int i2 = 0;
                while (i2 < size2) {
                    Object obj2 = arrayList2.get(i2);
                    i2++;
                    wi4 wi4Var = (wi4) obj2;
                    if (wi4Var.a().equals(bj4Var2.a.a())) {
                        if (uptimeMillis - this.f > 15000) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        bj4Var2.h = z2;
                        bj4Var2.f = uptimeMillis;
                        String a = wi4Var.a();
                        if (bj4Var2.h) {
                            bj4Var = bj4Var2;
                        } else {
                            bj4Var = new bj4(this, wi4Var, uptimeMillis);
                        }
                        hashMap.put(a, bj4Var);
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
                hashSet.add(((wi4) obj).a());
            }
            HashMap hashMap = this.c;
            for (bj4 bj4Var : hashMap.values()) {
                if (bj4Var.f >= 0 && !hashSet.contains(bj4Var.a.a())) {
                    bj4Var.a(uptimeMillis);
                    bj4Var.f = -1L;
                    bj4Var.g = uptimeMillis;
                }
            }
            int size2 = arrayList.size();
            while (i < size2) {
                Object obj2 = arrayList.get(i);
                i++;
                wi4 wi4Var = (wi4) obj2;
                bj4 bj4Var2 = (bj4) hashMap.get(wi4Var.a());
                if (bj4Var2 != null && !Objects.equals(bj4Var2.a.j, wi4Var.j)) {
                    a(bj4Var2, uptimeMillis);
                    bj4Var2 = null;
                }
                if (bj4Var2 == null) {
                    hashMap.put(wi4Var.a(), new bj4(this, wi4Var, uptimeMillis));
                } else {
                    if (bj4Var2.f < 0) {
                        bj4Var2.f = uptimeMillis;
                    }
                    bj4Var2.b(wi4Var, uptimeMillis);
                }
            }
        }
    }

    public final void e() {
        long uptimeMillis = SystemClock.uptimeMillis();
        HashMap hashMap = this.c;
        for (bj4 bj4Var : hashMap.values()) {
            bj4Var.a(uptimeMillis);
        }
        this.f = uptimeMillis;
        if (this.e) {
            ArrayList arrayList = this.d;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                wi4 wi4Var = (wi4) obj;
                if (hashMap.get(wi4Var.a()) != null && ((bj4) hashMap.get(wi4Var.a())).h) {
                    hashMap.put(wi4Var.a(), new bj4(this, wi4Var, uptimeMillis));
                }
            }
        }
    }
}
