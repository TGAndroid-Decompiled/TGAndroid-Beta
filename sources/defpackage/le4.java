package defpackage;

import android.os.SystemClock;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Random;
public final class le4 {
    public static final Random g = new Random();
    public final String a;
    public final de4 b;
    public boolean e;
    public final HashMap c = new HashMap();
    public ArrayList d = new ArrayList();
    public long f = SystemClock.uptimeMillis();

    public le4(wu3 wu3Var, String str, de4 de4Var) {
        this.a = str;
        this.b = de4Var;
    }

    public final void a(ke4 ke4Var, long j) {
        ke4Var.a(j);
        ke4Var.f = -1L;
        ge4 ge4Var = ke4Var.a;
        this.c.remove(ge4Var.a());
        ie4 ie4Var = null;
        if (!ke4Var.h && ke4Var.d >= 300) {
            ArrayList arrayList = new ArrayList(ke4Var.i);
            arrayList.add(new float[]{ke4Var.l, ke4Var.m});
            float f = ke4Var.j;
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
            ie4 ie4Var2 = new ie4(ge4Var.c, ge4Var.e, ke4Var.b, (int) Math.min(ke4Var.d, 300000L), (int) Math.min(ke4Var.e, 300000L), Math.round((ke4Var.j / ke4Var.k) * 1000.0f), Math.round((f2 / ke4Var.j) * 1000.0f), ge4Var.j, ke4Var.q.a);
            ie4Var2.a = ge4Var.a;
            ie4Var2.b = ge4Var.b;
            ie4Var = ie4Var2;
        }
        if (ie4Var != null) {
            de4 de4Var = this.b;
            ie4Var.l = ee4.g(de4Var.b);
            ArrayList arrayList2 = de4Var.d;
            if (arrayList2.isEmpty()) {
                bm.g3(de4Var.e, 1000L);
            }
            arrayList2.add(ie4Var);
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
                    a((ke4) obj, uptimeMillis);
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
        ke4 ke4Var;
        long uptimeMillis = SystemClock.uptimeMillis();
        HashMap hashMap = this.c;
        ArrayList arrayList = new ArrayList(hashMap.values());
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ke4 ke4Var2 = (ke4) obj;
            if (!ke4Var2.h && ke4Var2.f >= 0 && uptimeMillis - ke4Var2.c >= 300000) {
                z = true;
            } else {
                z = false;
            }
            if (z || (ke4Var2.f < 0 && uptimeMillis - ke4Var2.g >= 300)) {
                a(ke4Var2, uptimeMillis);
            }
            if (z) {
                ArrayList arrayList2 = this.d;
                int size2 = arrayList2.size();
                int i2 = 0;
                while (i2 < size2) {
                    Object obj2 = arrayList2.get(i2);
                    i2++;
                    ge4 ge4Var = (ge4) obj2;
                    if (ge4Var.a().equals(ke4Var2.a.a())) {
                        if (uptimeMillis - this.f > 15000) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        ke4Var2.h = z2;
                        ke4Var2.f = uptimeMillis;
                        String a = ge4Var.a();
                        if (ke4Var2.h) {
                            ke4Var = ke4Var2;
                        } else {
                            ke4Var = new ke4(this, ge4Var, uptimeMillis);
                        }
                        hashMap.put(a, ke4Var);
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
                hashSet.add(((ge4) obj).a());
            }
            HashMap hashMap = this.c;
            for (ke4 ke4Var : hashMap.values()) {
                if (ke4Var.f >= 0 && !hashSet.contains(ke4Var.a.a())) {
                    ke4Var.a(uptimeMillis);
                    ke4Var.f = -1L;
                    ke4Var.g = uptimeMillis;
                }
            }
            int size2 = arrayList.size();
            while (i < size2) {
                Object obj2 = arrayList.get(i);
                i++;
                ge4 ge4Var = (ge4) obj2;
                ke4 ke4Var2 = (ke4) hashMap.get(ge4Var.a());
                if (ke4Var2 != null && !Objects.equals(ke4Var2.a.j, ge4Var.j)) {
                    a(ke4Var2, uptimeMillis);
                    ke4Var2 = null;
                }
                if (ke4Var2 == null) {
                    hashMap.put(ge4Var.a(), new ke4(this, ge4Var, uptimeMillis));
                } else {
                    if (ke4Var2.f < 0) {
                        ke4Var2.f = uptimeMillis;
                    }
                    ke4Var2.b(ge4Var, uptimeMillis);
                }
            }
        }
    }

    public final void e() {
        long uptimeMillis = SystemClock.uptimeMillis();
        HashMap hashMap = this.c;
        for (ke4 ke4Var : hashMap.values()) {
            ke4Var.a(uptimeMillis);
        }
        this.f = uptimeMillis;
        if (this.e) {
            ArrayList arrayList = this.d;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ge4 ge4Var = (ge4) obj;
                if (hashMap.get(ge4Var.a()) != null && ((ke4) hashMap.get(ge4Var.a())).h) {
                    hashMap.put(ge4Var.a(), new ke4(this, ge4Var, uptimeMillis));
                }
            }
        }
    }
}
