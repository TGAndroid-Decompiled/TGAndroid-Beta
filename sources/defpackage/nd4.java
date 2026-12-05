package defpackage;

import android.os.SystemClock;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Random;
public final class nd4 {
    public static final Random g = new Random();
    public final String a;
    public final fd4 b;
    public boolean e;
    public final HashMap c = new HashMap();
    public ArrayList d = new ArrayList();
    public long f = SystemClock.uptimeMillis();

    public nd4(zt3 zt3Var, String str, fd4 fd4Var) {
        this.a = str;
        this.b = fd4Var;
    }

    public final void a(md4 md4Var, long j) {
        md4Var.a(j);
        md4Var.f = -1L;
        id4 id4Var = md4Var.a;
        this.c.remove(id4Var.a());
        kd4 kd4Var = null;
        if (!md4Var.h && md4Var.d >= 300) {
            ArrayList arrayList = new ArrayList(md4Var.i);
            arrayList.add(new float[]{md4Var.l, md4Var.m});
            float f = md4Var.j;
            Collections.sort(arrayList, new b23((byte) 16));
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
            kd4 kd4Var2 = new kd4(id4Var.c, id4Var.e, md4Var.b, (int) Math.min(md4Var.d, 300000L), (int) Math.min(md4Var.e, 300000L), Math.round((md4Var.j / md4Var.k) * 1000.0f), Math.round((f2 / md4Var.j) * 1000.0f), id4Var.j, md4Var.q.a);
            kd4Var2.a = id4Var.a;
            kd4Var2.b = id4Var.b;
            kd4Var = kd4Var2;
        }
        if (kd4Var != null) {
            fd4 fd4Var = this.b;
            kd4Var.l = gd4.g(fd4Var.b);
            ArrayList arrayList2 = fd4Var.d;
            if (arrayList2.isEmpty()) {
                pl.f3(fd4Var.e, 1000L);
            }
            arrayList2.add(kd4Var);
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
                    a((md4) obj, uptimeMillis);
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
        md4 md4Var;
        long uptimeMillis = SystemClock.uptimeMillis();
        HashMap hashMap = this.c;
        ArrayList arrayList = new ArrayList(hashMap.values());
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            md4 md4Var2 = (md4) obj;
            if (!md4Var2.h && md4Var2.f >= 0 && uptimeMillis - md4Var2.c >= 300000) {
                z = true;
            } else {
                z = false;
            }
            if (z || (md4Var2.f < 0 && uptimeMillis - md4Var2.g >= 300)) {
                a(md4Var2, uptimeMillis);
            }
            if (z) {
                ArrayList arrayList2 = this.d;
                int size2 = arrayList2.size();
                int i2 = 0;
                while (i2 < size2) {
                    Object obj2 = arrayList2.get(i2);
                    i2++;
                    id4 id4Var = (id4) obj2;
                    if (id4Var.a().equals(md4Var2.a.a())) {
                        if (uptimeMillis - this.f > 15000) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        md4Var2.h = z2;
                        md4Var2.f = uptimeMillis;
                        String a = id4Var.a();
                        if (md4Var2.h) {
                            md4Var = md4Var2;
                        } else {
                            md4Var = new md4(this, id4Var, uptimeMillis);
                        }
                        hashMap.put(a, md4Var);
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
                hashSet.add(((id4) obj).a());
            }
            HashMap hashMap = this.c;
            for (md4 md4Var : hashMap.values()) {
                if (md4Var.f >= 0 && !hashSet.contains(md4Var.a.a())) {
                    md4Var.a(uptimeMillis);
                    md4Var.f = -1L;
                    md4Var.g = uptimeMillis;
                }
            }
            int size2 = arrayList.size();
            while (i < size2) {
                Object obj2 = arrayList.get(i);
                i++;
                id4 id4Var = (id4) obj2;
                md4 md4Var2 = (md4) hashMap.get(id4Var.a());
                if (md4Var2 != null && !Objects.equals(md4Var2.a.j, id4Var.j)) {
                    a(md4Var2, uptimeMillis);
                    md4Var2 = null;
                }
                if (md4Var2 == null) {
                    hashMap.put(id4Var.a(), new md4(this, id4Var, uptimeMillis));
                } else {
                    if (md4Var2.f < 0) {
                        md4Var2.f = uptimeMillis;
                    }
                    md4Var2.b(id4Var, uptimeMillis);
                }
            }
        }
    }

    public final void e() {
        long uptimeMillis = SystemClock.uptimeMillis();
        HashMap hashMap = this.c;
        for (md4 md4Var : hashMap.values()) {
            md4Var.a(uptimeMillis);
        }
        this.f = uptimeMillis;
        if (this.e) {
            ArrayList arrayList = this.d;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                id4 id4Var = (id4) obj;
                if (hashMap.get(id4Var.a()) != null && ((md4) hashMap.get(id4Var.a())).h) {
                    hashMap.put(id4Var.a(), new md4(this, id4Var, uptimeMillis));
                }
            }
        }
    }
}
