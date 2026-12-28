package defpackage;

import android.os.SystemClock;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Random;
public final class cf4 {
    public static final Random g = new Random();
    public final String a;
    public final te4 b;
    public boolean e;
    public final HashMap c = new HashMap();
    public ArrayList d = new ArrayList();
    public long f = SystemClock.uptimeMillis();

    public cf4(as3 as3Var, String str, te4 te4Var) {
        this.a = str;
        this.b = te4Var;
    }

    public final void a(bf4 bf4Var, long j) {
        bf4Var.a(j);
        bf4Var.f = -1L;
        we4 we4Var = bf4Var.a;
        this.c.remove(we4Var.a());
        ze4 ze4Var = null;
        if (!bf4Var.h && bf4Var.d >= 300) {
            ArrayList arrayList = new ArrayList(bf4Var.i);
            arrayList.add(new float[]{bf4Var.l, bf4Var.m});
            float f = bf4Var.j;
            Collections.sort(arrayList, new a23((byte) 16));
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
            ze4 ze4Var2 = new ze4(we4Var.c, we4Var.e, bf4Var.b, (int) Math.min(bf4Var.d, 300000L), (int) Math.min(bf4Var.e, 300000L), Math.round((bf4Var.j / bf4Var.k) * 1000.0f), Math.round((f2 / bf4Var.j) * 1000.0f), we4Var.j, bf4Var.q.a);
            ze4Var2.a = we4Var.a;
            ze4Var2.b = we4Var.b;
            ze4Var = ze4Var2;
        }
        if (ze4Var != null) {
            te4 te4Var = this.b;
            ze4Var.l = ue4.g(te4Var.b);
            ArrayList arrayList2 = te4Var.d;
            if (arrayList2.isEmpty()) {
                nm.i3(te4Var.e, 1000L);
            }
            arrayList2.add(ze4Var);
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
                    a((bf4) obj, uptimeMillis);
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
        bf4 bf4Var;
        long uptimeMillis = SystemClock.uptimeMillis();
        HashMap hashMap = this.c;
        ArrayList arrayList = new ArrayList(hashMap.values());
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            bf4 bf4Var2 = (bf4) obj;
            if (!bf4Var2.h && bf4Var2.f >= 0 && uptimeMillis - bf4Var2.c >= 300000) {
                z = true;
            } else {
                z = false;
            }
            if (z || (bf4Var2.f < 0 && uptimeMillis - bf4Var2.g >= 300)) {
                a(bf4Var2, uptimeMillis);
            }
            if (z) {
                ArrayList arrayList2 = this.d;
                int size2 = arrayList2.size();
                int i2 = 0;
                while (i2 < size2) {
                    Object obj2 = arrayList2.get(i2);
                    i2++;
                    we4 we4Var = (we4) obj2;
                    if (we4Var.a().equals(bf4Var2.a.a())) {
                        if (uptimeMillis - this.f > 15000) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        bf4Var2.h = z2;
                        bf4Var2.f = uptimeMillis;
                        String a = we4Var.a();
                        if (bf4Var2.h) {
                            bf4Var = bf4Var2;
                        } else {
                            bf4Var = new bf4(this, we4Var, uptimeMillis);
                        }
                        hashMap.put(a, bf4Var);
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
                hashSet.add(((we4) obj).a());
            }
            HashMap hashMap = this.c;
            for (bf4 bf4Var : hashMap.values()) {
                if (bf4Var.f >= 0 && !hashSet.contains(bf4Var.a.a())) {
                    bf4Var.a(uptimeMillis);
                    bf4Var.f = -1L;
                    bf4Var.g = uptimeMillis;
                }
            }
            int size2 = arrayList.size();
            while (i < size2) {
                Object obj2 = arrayList.get(i);
                i++;
                we4 we4Var = (we4) obj2;
                bf4 bf4Var2 = (bf4) hashMap.get(we4Var.a());
                if (bf4Var2 != null && !Objects.equals(bf4Var2.a.j, we4Var.j)) {
                    a(bf4Var2, uptimeMillis);
                    bf4Var2 = null;
                }
                if (bf4Var2 == null) {
                    hashMap.put(we4Var.a(), new bf4(this, we4Var, uptimeMillis));
                } else {
                    if (bf4Var2.f < 0) {
                        bf4Var2.f = uptimeMillis;
                    }
                    bf4Var2.b(we4Var, uptimeMillis);
                }
            }
        }
    }

    public final void e() {
        long uptimeMillis = SystemClock.uptimeMillis();
        HashMap hashMap = this.c;
        for (bf4 bf4Var : hashMap.values()) {
            bf4Var.a(uptimeMillis);
        }
        this.f = uptimeMillis;
        if (this.e) {
            ArrayList arrayList = this.d;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                we4 we4Var = (we4) obj;
                if (hashMap.get(we4Var.a()) != null && ((bf4) hashMap.get(we4Var.a())).h) {
                    hashMap.put(we4Var.a(), new bf4(this, we4Var, uptimeMillis));
                }
            }
        }
    }
}
