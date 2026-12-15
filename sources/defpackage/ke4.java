package defpackage;

import android.os.SystemClock;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Random;
public final class ke4 {
    public static final Random g = new Random();
    public final String a;
    public final ce4 b;
    public boolean e;
    public final HashMap c = new HashMap();
    public ArrayList d = new ArrayList();
    public long f = SystemClock.uptimeMillis();

    public ke4(vu3 vu3Var, String str, ce4 ce4Var) {
        this.a = str;
        this.b = ce4Var;
    }

    public final void a(je4 je4Var, long j) {
        je4Var.a(j);
        je4Var.f = -1L;
        fe4 fe4Var = je4Var.a;
        this.c.remove(fe4Var.a());
        he4 he4Var = null;
        if (!je4Var.h && je4Var.d >= 300) {
            ArrayList arrayList = new ArrayList(je4Var.i);
            arrayList.add(new float[]{je4Var.l, je4Var.m});
            float f = je4Var.j;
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
            he4 he4Var2 = new he4(fe4Var.c, fe4Var.e, je4Var.b, (int) Math.min(je4Var.d, 300000L), (int) Math.min(je4Var.e, 300000L), Math.round((je4Var.j / je4Var.k) * 1000.0f), Math.round((f2 / je4Var.j) * 1000.0f), fe4Var.j, je4Var.q.a);
            he4Var2.a = fe4Var.a;
            he4Var2.b = fe4Var.b;
            he4Var = he4Var2;
        }
        if (he4Var != null) {
            ce4 ce4Var = this.b;
            he4Var.l = de4.g(ce4Var.b);
            ArrayList arrayList2 = ce4Var.d;
            if (arrayList2.isEmpty()) {
                bm.g3(ce4Var.e, 1000L);
            }
            arrayList2.add(he4Var);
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
                    a((je4) obj, uptimeMillis);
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
        je4 je4Var;
        long uptimeMillis = SystemClock.uptimeMillis();
        HashMap hashMap = this.c;
        ArrayList arrayList = new ArrayList(hashMap.values());
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            je4 je4Var2 = (je4) obj;
            if (!je4Var2.h && je4Var2.f >= 0 && uptimeMillis - je4Var2.c >= 300000) {
                z = true;
            } else {
                z = false;
            }
            if (z || (je4Var2.f < 0 && uptimeMillis - je4Var2.g >= 300)) {
                a(je4Var2, uptimeMillis);
            }
            if (z) {
                ArrayList arrayList2 = this.d;
                int size2 = arrayList2.size();
                int i2 = 0;
                while (i2 < size2) {
                    Object obj2 = arrayList2.get(i2);
                    i2++;
                    fe4 fe4Var = (fe4) obj2;
                    if (fe4Var.a().equals(je4Var2.a.a())) {
                        if (uptimeMillis - this.f > 15000) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        je4Var2.h = z2;
                        je4Var2.f = uptimeMillis;
                        String a = fe4Var.a();
                        if (je4Var2.h) {
                            je4Var = je4Var2;
                        } else {
                            je4Var = new je4(this, fe4Var, uptimeMillis);
                        }
                        hashMap.put(a, je4Var);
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
                hashSet.add(((fe4) obj).a());
            }
            HashMap hashMap = this.c;
            for (je4 je4Var : hashMap.values()) {
                if (je4Var.f >= 0 && !hashSet.contains(je4Var.a.a())) {
                    je4Var.a(uptimeMillis);
                    je4Var.f = -1L;
                    je4Var.g = uptimeMillis;
                }
            }
            int size2 = arrayList.size();
            while (i < size2) {
                Object obj2 = arrayList.get(i);
                i++;
                fe4 fe4Var = (fe4) obj2;
                je4 je4Var2 = (je4) hashMap.get(fe4Var.a());
                if (je4Var2 != null && !Objects.equals(je4Var2.a.j, fe4Var.j)) {
                    a(je4Var2, uptimeMillis);
                    je4Var2 = null;
                }
                if (je4Var2 == null) {
                    hashMap.put(fe4Var.a(), new je4(this, fe4Var, uptimeMillis));
                } else {
                    if (je4Var2.f < 0) {
                        je4Var2.f = uptimeMillis;
                    }
                    je4Var2.b(fe4Var, uptimeMillis);
                }
            }
        }
    }

    public final void e() {
        long uptimeMillis = SystemClock.uptimeMillis();
        HashMap hashMap = this.c;
        for (je4 je4Var : hashMap.values()) {
            je4Var.a(uptimeMillis);
        }
        this.f = uptimeMillis;
        if (this.e) {
            ArrayList arrayList = this.d;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                fe4 fe4Var = (fe4) obj;
                if (hashMap.get(fe4Var.a()) != null && ((je4) hashMap.get(fe4Var.a())).h) {
                    hashMap.put(fe4Var.a(), new je4(this, fe4Var, uptimeMillis));
                }
            }
        }
    }
}
