package defpackage;

import android.os.SystemClock;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Random;
public final class hb4 {
    public static final Random g = new Random();
    public final String a;
    public final za4 b;
    public boolean e;
    public final HashMap c = new HashMap();
    public ArrayList d = new ArrayList();
    public long f = SystemClock.uptimeMillis();

    public hb4(bv3 bv3Var, String str, za4 za4Var) {
        this.a = str;
        this.b = za4Var;
    }

    public final void a(gb4 gb4Var, long j) {
        gb4Var.a(j);
        gb4Var.f = -1L;
        cb4 cb4Var = gb4Var.a;
        this.c.remove(cb4Var.a());
        eb4 eb4Var = null;
        if (!gb4Var.h && gb4Var.d >= 300) {
            ArrayList arrayList = new ArrayList(gb4Var.i);
            arrayList.add(new float[]{gb4Var.l, gb4Var.m});
            float f = gb4Var.j;
            Collections.sort(arrayList, new o03((byte) 16));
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
            eb4 eb4Var2 = new eb4(cb4Var.c, cb4Var.e, gb4Var.b, (int) Math.min(gb4Var.d, 300000L), (int) Math.min(gb4Var.e, 300000L), Math.round((gb4Var.j / gb4Var.k) * 1000.0f), Math.round((f2 / gb4Var.j) * 1000.0f), cb4Var.j, gb4Var.q.a);
            eb4Var2.a = cb4Var.a;
            eb4Var2.b = cb4Var.b;
            eb4Var = eb4Var2;
        }
        if (eb4Var != null) {
            za4 za4Var = this.b;
            eb4Var.l = ab4.g(za4Var.b);
            ArrayList arrayList2 = za4Var.d;
            if (arrayList2.isEmpty()) {
                gl.e3(za4Var.e, 1000L);
            }
            arrayList2.add(eb4Var);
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
                    a((gb4) obj, uptimeMillis);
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
        gb4 gb4Var;
        long uptimeMillis = SystemClock.uptimeMillis();
        HashMap hashMap = this.c;
        ArrayList arrayList = new ArrayList(hashMap.values());
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            gb4 gb4Var2 = (gb4) obj;
            if (!gb4Var2.h && gb4Var2.f >= 0 && uptimeMillis - gb4Var2.c >= 300000) {
                z = true;
            } else {
                z = false;
            }
            if (z || (gb4Var2.f < 0 && uptimeMillis - gb4Var2.g >= 300)) {
                a(gb4Var2, uptimeMillis);
            }
            if (z) {
                ArrayList arrayList2 = this.d;
                int size2 = arrayList2.size();
                int i2 = 0;
                while (i2 < size2) {
                    Object obj2 = arrayList2.get(i2);
                    i2++;
                    cb4 cb4Var = (cb4) obj2;
                    if (cb4Var.a().equals(gb4Var2.a.a())) {
                        if (uptimeMillis - this.f > 15000) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        gb4Var2.h = z2;
                        gb4Var2.f = uptimeMillis;
                        String a = cb4Var.a();
                        if (gb4Var2.h) {
                            gb4Var = gb4Var2;
                        } else {
                            gb4Var = new gb4(this, cb4Var, uptimeMillis);
                        }
                        hashMap.put(a, gb4Var);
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
                hashSet.add(((cb4) obj).a());
            }
            HashMap hashMap = this.c;
            for (gb4 gb4Var : hashMap.values()) {
                if (gb4Var.f >= 0 && !hashSet.contains(gb4Var.a.a())) {
                    gb4Var.a(uptimeMillis);
                    gb4Var.f = -1L;
                    gb4Var.g = uptimeMillis;
                }
            }
            int size2 = arrayList.size();
            while (i < size2) {
                Object obj2 = arrayList.get(i);
                i++;
                cb4 cb4Var = (cb4) obj2;
                gb4 gb4Var2 = (gb4) hashMap.get(cb4Var.a());
                if (gb4Var2 != null && !Objects.equals(gb4Var2.a.j, cb4Var.j)) {
                    a(gb4Var2, uptimeMillis);
                    gb4Var2 = null;
                }
                if (gb4Var2 == null) {
                    hashMap.put(cb4Var.a(), new gb4(this, cb4Var, uptimeMillis));
                } else {
                    if (gb4Var2.f < 0) {
                        gb4Var2.f = uptimeMillis;
                    }
                    gb4Var2.b(cb4Var, uptimeMillis);
                }
            }
        }
    }

    public final void e() {
        long uptimeMillis = SystemClock.uptimeMillis();
        HashMap hashMap = this.c;
        for (gb4 gb4Var : hashMap.values()) {
            gb4Var.a(uptimeMillis);
        }
        this.f = uptimeMillis;
        if (this.e) {
            ArrayList arrayList = this.d;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                cb4 cb4Var = (cb4) obj;
                if (hashMap.get(cb4Var.a()) != null && ((gb4) hashMap.get(cb4Var.a())).h) {
                    hashMap.put(cb4Var.a(), new gb4(this, cb4Var, uptimeMillis));
                }
            }
        }
    }
}
