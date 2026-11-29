package defpackage;

import android.os.SystemClock;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Random;
public final class ob4 {
    public static final Random g = new Random();
    public final String a;
    public final gb4 b;
    public boolean e;
    public final HashMap c = new HashMap();
    public ArrayList d = new ArrayList();
    public long f = SystemClock.uptimeMillis();

    public ob4(et3 et3Var, String str, gb4 gb4Var) {
        this.a = str;
        this.b = gb4Var;
    }

    public final void a(nb4 nb4Var, long j) {
        nb4Var.a(j);
        nb4Var.f = -1L;
        jb4 jb4Var = nb4Var.a;
        this.c.remove(jb4Var.a());
        lb4 lb4Var = null;
        if (!nb4Var.h && nb4Var.d >= 300) {
            ArrayList arrayList = new ArrayList(nb4Var.i);
            arrayList.add(new float[]{nb4Var.l, nb4Var.m});
            float f = nb4Var.j;
            Collections.sort(arrayList, new k13((byte) 16));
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
            lb4 lb4Var2 = new lb4(jb4Var.c, jb4Var.e, nb4Var.b, (int) Math.min(nb4Var.d, 300000L), (int) Math.min(nb4Var.e, 300000L), Math.round((nb4Var.j / nb4Var.k) * 1000.0f), Math.round((f2 / nb4Var.j) * 1000.0f), jb4Var.j, nb4Var.q.a);
            lb4Var2.a = jb4Var.a;
            lb4Var2.b = jb4Var.b;
            lb4Var = lb4Var2;
        }
        if (lb4Var != null) {
            gb4 gb4Var = this.b;
            lb4Var.l = hb4.g(gb4Var.b);
            ArrayList arrayList2 = gb4Var.d;
            if (arrayList2.isEmpty()) {
                hm.d3(gb4Var.e, 1000L);
            }
            arrayList2.add(lb4Var);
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
                    a((nb4) obj, uptimeMillis);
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
        nb4 nb4Var;
        long uptimeMillis = SystemClock.uptimeMillis();
        HashMap hashMap = this.c;
        ArrayList arrayList = new ArrayList(hashMap.values());
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            nb4 nb4Var2 = (nb4) obj;
            if (!nb4Var2.h && nb4Var2.f >= 0 && uptimeMillis - nb4Var2.c >= 300000) {
                z = true;
            } else {
                z = false;
            }
            if (z || (nb4Var2.f < 0 && uptimeMillis - nb4Var2.g >= 300)) {
                a(nb4Var2, uptimeMillis);
            }
            if (z) {
                ArrayList arrayList2 = this.d;
                int size2 = arrayList2.size();
                int i2 = 0;
                while (i2 < size2) {
                    Object obj2 = arrayList2.get(i2);
                    i2++;
                    jb4 jb4Var = (jb4) obj2;
                    if (jb4Var.a().equals(nb4Var2.a.a())) {
                        if (uptimeMillis - this.f > 15000) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        nb4Var2.h = z2;
                        nb4Var2.f = uptimeMillis;
                        String a = jb4Var.a();
                        if (nb4Var2.h) {
                            nb4Var = nb4Var2;
                        } else {
                            nb4Var = new nb4(this, jb4Var, uptimeMillis);
                        }
                        hashMap.put(a, nb4Var);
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
                hashSet.add(((jb4) obj).a());
            }
            HashMap hashMap = this.c;
            for (nb4 nb4Var : hashMap.values()) {
                if (nb4Var.f >= 0 && !hashSet.contains(nb4Var.a.a())) {
                    nb4Var.a(uptimeMillis);
                    nb4Var.f = -1L;
                    nb4Var.g = uptimeMillis;
                }
            }
            int size2 = arrayList.size();
            while (i < size2) {
                Object obj2 = arrayList.get(i);
                i++;
                jb4 jb4Var = (jb4) obj2;
                nb4 nb4Var2 = (nb4) hashMap.get(jb4Var.a());
                if (nb4Var2 != null && !Objects.equals(nb4Var2.a.j, jb4Var.j)) {
                    a(nb4Var2, uptimeMillis);
                    nb4Var2 = null;
                }
                if (nb4Var2 == null) {
                    hashMap.put(jb4Var.a(), new nb4(this, jb4Var, uptimeMillis));
                } else {
                    if (nb4Var2.f < 0) {
                        nb4Var2.f = uptimeMillis;
                    }
                    nb4Var2.b(jb4Var, uptimeMillis);
                }
            }
        }
    }

    public final void e() {
        long uptimeMillis = SystemClock.uptimeMillis();
        HashMap hashMap = this.c;
        for (nb4 nb4Var : hashMap.values()) {
            nb4Var.a(uptimeMillis);
        }
        this.f = uptimeMillis;
        if (this.e) {
            ArrayList arrayList = this.d;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                jb4 jb4Var = (jb4) obj;
                if (hashMap.get(jb4Var.a()) != null && ((nb4) hashMap.get(jb4Var.a())).h) {
                    hashMap.put(jb4Var.a(), new nb4(this, jb4Var, uptimeMillis));
                }
            }
        }
    }
}
