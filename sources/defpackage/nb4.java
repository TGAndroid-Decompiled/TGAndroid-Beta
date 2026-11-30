package defpackage;

import android.os.SystemClock;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Random;
public final class nb4 {
    public static final Random g = new Random();
    public final String a;
    public final fb4 b;
    public boolean e;
    public final HashMap c = new HashMap();
    public ArrayList d = new ArrayList();
    public long f = SystemClock.uptimeMillis();

    public nb4(js3 js3Var, String str, fb4 fb4Var) {
        this.a = str;
        this.b = fb4Var;
    }

    public final void a(mb4 mb4Var, long j) {
        mb4Var.a(j);
        mb4Var.f = -1L;
        ib4 ib4Var = mb4Var.a;
        this.c.remove(ib4Var.a());
        kb4 kb4Var = null;
        if (!mb4Var.h && mb4Var.d >= 300) {
            ArrayList arrayList = new ArrayList(mb4Var.i);
            arrayList.add(new float[]{mb4Var.l, mb4Var.m});
            float f = mb4Var.j;
            Collections.sort(arrayList, new p03((byte) 16));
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
            kb4 kb4Var2 = new kb4(ib4Var.c, ib4Var.e, mb4Var.b, (int) Math.min(mb4Var.d, 300000L), (int) Math.min(mb4Var.e, 300000L), Math.round((mb4Var.j / mb4Var.k) * 1000.0f), Math.round((f2 / mb4Var.j) * 1000.0f), ib4Var.j, mb4Var.q.a);
            kb4Var2.a = ib4Var.a;
            kb4Var2.b = ib4Var.b;
            kb4Var = kb4Var2;
        }
        if (kb4Var != null) {
            fb4 fb4Var = this.b;
            kb4Var.l = gb4.g(fb4Var.b);
            ArrayList arrayList2 = fb4Var.d;
            if (arrayList2.isEmpty()) {
                hl.e3(fb4Var.e, 1000L);
            }
            arrayList2.add(kb4Var);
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
                    a((mb4) obj, uptimeMillis);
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
        mb4 mb4Var;
        long uptimeMillis = SystemClock.uptimeMillis();
        HashMap hashMap = this.c;
        ArrayList arrayList = new ArrayList(hashMap.values());
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            mb4 mb4Var2 = (mb4) obj;
            if (!mb4Var2.h && mb4Var2.f >= 0 && uptimeMillis - mb4Var2.c >= 300000) {
                z = true;
            } else {
                z = false;
            }
            if (z || (mb4Var2.f < 0 && uptimeMillis - mb4Var2.g >= 300)) {
                a(mb4Var2, uptimeMillis);
            }
            if (z) {
                ArrayList arrayList2 = this.d;
                int size2 = arrayList2.size();
                int i2 = 0;
                while (i2 < size2) {
                    Object obj2 = arrayList2.get(i2);
                    i2++;
                    ib4 ib4Var = (ib4) obj2;
                    if (ib4Var.a().equals(mb4Var2.a.a())) {
                        if (uptimeMillis - this.f > 15000) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        mb4Var2.h = z2;
                        mb4Var2.f = uptimeMillis;
                        String a = ib4Var.a();
                        if (mb4Var2.h) {
                            mb4Var = mb4Var2;
                        } else {
                            mb4Var = new mb4(this, ib4Var, uptimeMillis);
                        }
                        hashMap.put(a, mb4Var);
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
                hashSet.add(((ib4) obj).a());
            }
            HashMap hashMap = this.c;
            for (mb4 mb4Var : hashMap.values()) {
                if (mb4Var.f >= 0 && !hashSet.contains(mb4Var.a.a())) {
                    mb4Var.a(uptimeMillis);
                    mb4Var.f = -1L;
                    mb4Var.g = uptimeMillis;
                }
            }
            int size2 = arrayList.size();
            while (i < size2) {
                Object obj2 = arrayList.get(i);
                i++;
                ib4 ib4Var = (ib4) obj2;
                mb4 mb4Var2 = (mb4) hashMap.get(ib4Var.a());
                if (mb4Var2 != null && !Objects.equals(mb4Var2.a.j, ib4Var.j)) {
                    a(mb4Var2, uptimeMillis);
                    mb4Var2 = null;
                }
                if (mb4Var2 == null) {
                    hashMap.put(ib4Var.a(), new mb4(this, ib4Var, uptimeMillis));
                } else {
                    if (mb4Var2.f < 0) {
                        mb4Var2.f = uptimeMillis;
                    }
                    mb4Var2.b(ib4Var, uptimeMillis);
                }
            }
        }
    }

    public final void e() {
        long uptimeMillis = SystemClock.uptimeMillis();
        HashMap hashMap = this.c;
        for (mb4 mb4Var : hashMap.values()) {
            mb4Var.a(uptimeMillis);
        }
        this.f = uptimeMillis;
        if (this.e) {
            ArrayList arrayList = this.d;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ib4 ib4Var = (ib4) obj;
                if (hashMap.get(ib4Var.a()) != null && ((mb4) hashMap.get(ib4Var.a())).h) {
                    hashMap.put(ib4Var.a(), new mb4(this, ib4Var, uptimeMillis));
                }
            }
        }
    }
}
