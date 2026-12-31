package defpackage;

import android.os.SystemClock;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Random;
public final class ad4 {
    public static final Random g = new Random();
    public final String a;
    public final mo6 b;
    public boolean e;
    public final HashMap c = new HashMap();
    public ArrayList d = new ArrayList();
    public long f = SystemClock.uptimeMillis();

    public ad4(lq3 lq3Var, String str, mo6 mo6Var) {
        this.a = str;
        this.b = mo6Var;
    }

    public final void a(zc4 zc4Var, long j) {
        zc4Var.a(j);
        zc4Var.f = -1L;
        uc4 uc4Var = zc4Var.a;
        this.c.remove(uc4Var.a());
        xc4 xc4Var = null;
        if (!zc4Var.h && zc4Var.d >= 300) {
            ArrayList arrayList = new ArrayList(zc4Var.i);
            arrayList.add(new float[]{zc4Var.l, zc4Var.m});
            float f = zc4Var.j;
            Collections.sort(arrayList, new m03((byte) 16));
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
            xc4 xc4Var2 = new xc4(uc4Var.c, uc4Var.e, zc4Var.b, (int) Math.min(zc4Var.d, 300000L), (int) Math.min(zc4Var.e, 300000L), Math.round((zc4Var.j / zc4Var.k) * 1000.0f), Math.round((f2 / zc4Var.j) * 1000.0f), uc4Var.j, zc4Var.q.a);
            xc4Var2.a = uc4Var.a;
            xc4Var2.b = uc4Var.b;
            xc4Var = xc4Var2;
        }
        if (xc4Var != null) {
            mo6 mo6Var = this.b;
            xc4Var.l = sc4.g(mo6Var.b);
            ArrayList arrayList2 = (ArrayList) mo6Var.e;
            if (arrayList2.isEmpty()) {
                pm.i3((xx3) mo6Var.f, 1000L);
            }
            arrayList2.add(xc4Var);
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
                    a((zc4) obj, uptimeMillis);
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
        zc4 zc4Var;
        long uptimeMillis = SystemClock.uptimeMillis();
        HashMap hashMap = this.c;
        ArrayList arrayList = new ArrayList(hashMap.values());
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            zc4 zc4Var2 = (zc4) obj;
            if (!zc4Var2.h && zc4Var2.f >= 0 && uptimeMillis - zc4Var2.c >= 300000) {
                z = true;
            } else {
                z = false;
            }
            if (z || (zc4Var2.f < 0 && uptimeMillis - zc4Var2.g >= 300)) {
                a(zc4Var2, uptimeMillis);
            }
            if (z) {
                ArrayList arrayList2 = this.d;
                int size2 = arrayList2.size();
                int i2 = 0;
                while (i2 < size2) {
                    Object obj2 = arrayList2.get(i2);
                    i2++;
                    uc4 uc4Var = (uc4) obj2;
                    if (uc4Var.a().equals(zc4Var2.a.a())) {
                        if (uptimeMillis - this.f > 15000) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        zc4Var2.h = z2;
                        zc4Var2.f = uptimeMillis;
                        String a = uc4Var.a();
                        if (zc4Var2.h) {
                            zc4Var = zc4Var2;
                        } else {
                            zc4Var = new zc4(this, uc4Var, uptimeMillis);
                        }
                        hashMap.put(a, zc4Var);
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
                hashSet.add(((uc4) obj).a());
            }
            HashMap hashMap = this.c;
            for (zc4 zc4Var : hashMap.values()) {
                if (zc4Var.f >= 0 && !hashSet.contains(zc4Var.a.a())) {
                    zc4Var.a(uptimeMillis);
                    zc4Var.f = -1L;
                    zc4Var.g = uptimeMillis;
                }
            }
            int size2 = arrayList.size();
            while (i < size2) {
                Object obj2 = arrayList.get(i);
                i++;
                uc4 uc4Var = (uc4) obj2;
                zc4 zc4Var2 = (zc4) hashMap.get(uc4Var.a());
                if (zc4Var2 != null && !Objects.equals(zc4Var2.a.j, uc4Var.j)) {
                    a(zc4Var2, uptimeMillis);
                    zc4Var2 = null;
                }
                if (zc4Var2 == null) {
                    hashMap.put(uc4Var.a(), new zc4(this, uc4Var, uptimeMillis));
                } else {
                    if (zc4Var2.f < 0) {
                        zc4Var2.f = uptimeMillis;
                    }
                    zc4Var2.b(uc4Var, uptimeMillis);
                }
            }
        }
    }

    public final void e() {
        long uptimeMillis = SystemClock.uptimeMillis();
        HashMap hashMap = this.c;
        for (zc4 zc4Var : hashMap.values()) {
            zc4Var.a(uptimeMillis);
        }
        this.f = uptimeMillis;
        if (this.e) {
            ArrayList arrayList = this.d;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                uc4 uc4Var = (uc4) obj;
                if (hashMap.get(uc4Var.a()) != null && ((zc4) hashMap.get(uc4Var.a())).h) {
                    hashMap.put(uc4Var.a(), new zc4(this, uc4Var, uptimeMillis));
                }
            }
        }
    }
}
