package defpackage;

import android.os.SystemClock;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Random;
public final class ie4 {
    public static final Random g = new Random();
    public final String a;
    public final ae4 b;
    public boolean e;
    public final HashMap c = new HashMap();
    public ArrayList d = new ArrayList();
    public long f = SystemClock.uptimeMillis();

    public ie4(tu3 tu3Var, String str, ae4 ae4Var) {
        this.a = str;
        this.b = ae4Var;
    }

    public final void a(he4 he4Var, long j) {
        he4Var.a(j);
        he4Var.f = -1L;
        de4 de4Var = he4Var.a;
        this.c.remove(de4Var.a());
        fe4 fe4Var = null;
        if (!he4Var.h && he4Var.d >= 300) {
            ArrayList arrayList = new ArrayList(he4Var.i);
            arrayList.add(new float[]{he4Var.l, he4Var.m});
            float f = he4Var.j;
            Collections.sort(arrayList, new v23((byte) 16));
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
            fe4 fe4Var2 = new fe4(de4Var.c, de4Var.e, he4Var.b, (int) Math.min(he4Var.d, 300000L), (int) Math.min(he4Var.e, 300000L), Math.round((he4Var.j / he4Var.k) * 1000.0f), Math.round((f2 / he4Var.j) * 1000.0f), de4Var.j, he4Var.q.a);
            fe4Var2.a = de4Var.a;
            fe4Var2.b = de4Var.b;
            fe4Var = fe4Var2;
        }
        if (fe4Var != null) {
            ae4 ae4Var = this.b;
            fe4Var.l = be4.g(ae4Var.b);
            ArrayList arrayList2 = ae4Var.d;
            if (arrayList2.isEmpty()) {
                bm.g3(ae4Var.e, 1000L);
            }
            arrayList2.add(fe4Var);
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
                    a((he4) obj, uptimeMillis);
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
        he4 he4Var;
        long uptimeMillis = SystemClock.uptimeMillis();
        HashMap hashMap = this.c;
        ArrayList arrayList = new ArrayList(hashMap.values());
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            he4 he4Var2 = (he4) obj;
            if (!he4Var2.h && he4Var2.f >= 0 && uptimeMillis - he4Var2.c >= 300000) {
                z = true;
            } else {
                z = false;
            }
            if (z || (he4Var2.f < 0 && uptimeMillis - he4Var2.g >= 300)) {
                a(he4Var2, uptimeMillis);
            }
            if (z) {
                ArrayList arrayList2 = this.d;
                int size2 = arrayList2.size();
                int i2 = 0;
                while (i2 < size2) {
                    Object obj2 = arrayList2.get(i2);
                    i2++;
                    de4 de4Var = (de4) obj2;
                    if (de4Var.a().equals(he4Var2.a.a())) {
                        if (uptimeMillis - this.f > 15000) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        he4Var2.h = z2;
                        he4Var2.f = uptimeMillis;
                        String a = de4Var.a();
                        if (he4Var2.h) {
                            he4Var = he4Var2;
                        } else {
                            he4Var = new he4(this, de4Var, uptimeMillis);
                        }
                        hashMap.put(a, he4Var);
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
                hashSet.add(((de4) obj).a());
            }
            HashMap hashMap = this.c;
            for (he4 he4Var : hashMap.values()) {
                if (he4Var.f >= 0 && !hashSet.contains(he4Var.a.a())) {
                    he4Var.a(uptimeMillis);
                    he4Var.f = -1L;
                    he4Var.g = uptimeMillis;
                }
            }
            int size2 = arrayList.size();
            while (i < size2) {
                Object obj2 = arrayList.get(i);
                i++;
                de4 de4Var = (de4) obj2;
                he4 he4Var2 = (he4) hashMap.get(de4Var.a());
                if (he4Var2 != null && !Objects.equals(he4Var2.a.j, de4Var.j)) {
                    a(he4Var2, uptimeMillis);
                    he4Var2 = null;
                }
                if (he4Var2 == null) {
                    hashMap.put(de4Var.a(), new he4(this, de4Var, uptimeMillis));
                } else {
                    if (he4Var2.f < 0) {
                        he4Var2.f = uptimeMillis;
                    }
                    he4Var2.b(de4Var, uptimeMillis);
                }
            }
        }
    }

    public final void e() {
        long uptimeMillis = SystemClock.uptimeMillis();
        HashMap hashMap = this.c;
        for (he4 he4Var : hashMap.values()) {
            he4Var.a(uptimeMillis);
        }
        this.f = uptimeMillis;
        if (this.e) {
            ArrayList arrayList = this.d;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                de4 de4Var = (de4) obj;
                if (hashMap.get(de4Var.a()) != null && ((he4) hashMap.get(de4Var.a())).h) {
                    hashMap.put(de4Var.a(), new he4(this, de4Var, uptimeMillis));
                }
            }
        }
    }
}
