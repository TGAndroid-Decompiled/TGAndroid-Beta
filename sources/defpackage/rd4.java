package defpackage;

import android.os.SystemClock;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Random;
public final class rd4 {
    public static final Random g = new Random();
    public final String a;
    public final jd4 b;
    public boolean e;
    public final HashMap c = new HashMap();
    public ArrayList d = new ArrayList();
    public long f = SystemClock.uptimeMillis();

    public rd4(du3 du3Var, String str, jd4 jd4Var) {
        this.a = str;
        this.b = jd4Var;
    }

    public final void a(qd4 qd4Var, long j) {
        qd4Var.a(j);
        qd4Var.f = -1L;
        md4 md4Var = qd4Var.a;
        this.c.remove(md4Var.a());
        od4 od4Var = null;
        if (!qd4Var.h && qd4Var.d >= 300) {
            ArrayList arrayList = new ArrayList(qd4Var.i);
            arrayList.add(new float[]{qd4Var.l, qd4Var.m});
            float f = qd4Var.j;
            Collections.sort(arrayList, new g23((byte) 16));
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
            od4 od4Var2 = new od4(md4Var.c, md4Var.e, qd4Var.b, (int) Math.min(qd4Var.d, 300000L), (int) Math.min(qd4Var.e, 300000L), Math.round((qd4Var.j / qd4Var.k) * 1000.0f), Math.round((f2 / qd4Var.j) * 1000.0f), md4Var.j, qd4Var.q.a);
            od4Var2.a = md4Var.a;
            od4Var2.b = md4Var.b;
            od4Var = od4Var2;
        }
        if (od4Var != null) {
            jd4 jd4Var = this.b;
            od4Var.l = kd4.g(jd4Var.b);
            ArrayList arrayList2 = jd4Var.d;
            if (arrayList2.isEmpty()) {
                ul.f3(jd4Var.e, 1000L);
            }
            arrayList2.add(od4Var);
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
                    a((qd4) obj, uptimeMillis);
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
        qd4 qd4Var;
        long uptimeMillis = SystemClock.uptimeMillis();
        HashMap hashMap = this.c;
        ArrayList arrayList = new ArrayList(hashMap.values());
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            qd4 qd4Var2 = (qd4) obj;
            if (!qd4Var2.h && qd4Var2.f >= 0 && uptimeMillis - qd4Var2.c >= 300000) {
                z = true;
            } else {
                z = false;
            }
            if (z || (qd4Var2.f < 0 && uptimeMillis - qd4Var2.g >= 300)) {
                a(qd4Var2, uptimeMillis);
            }
            if (z) {
                ArrayList arrayList2 = this.d;
                int size2 = arrayList2.size();
                int i2 = 0;
                while (i2 < size2) {
                    Object obj2 = arrayList2.get(i2);
                    i2++;
                    md4 md4Var = (md4) obj2;
                    if (md4Var.a().equals(qd4Var2.a.a())) {
                        if (uptimeMillis - this.f > 15000) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        qd4Var2.h = z2;
                        qd4Var2.f = uptimeMillis;
                        String a = md4Var.a();
                        if (qd4Var2.h) {
                            qd4Var = qd4Var2;
                        } else {
                            qd4Var = new qd4(this, md4Var, uptimeMillis);
                        }
                        hashMap.put(a, qd4Var);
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
                hashSet.add(((md4) obj).a());
            }
            HashMap hashMap = this.c;
            for (qd4 qd4Var : hashMap.values()) {
                if (qd4Var.f >= 0 && !hashSet.contains(qd4Var.a.a())) {
                    qd4Var.a(uptimeMillis);
                    qd4Var.f = -1L;
                    qd4Var.g = uptimeMillis;
                }
            }
            int size2 = arrayList.size();
            while (i < size2) {
                Object obj2 = arrayList.get(i);
                i++;
                md4 md4Var = (md4) obj2;
                qd4 qd4Var2 = (qd4) hashMap.get(md4Var.a());
                if (qd4Var2 != null && !Objects.equals(qd4Var2.a.j, md4Var.j)) {
                    a(qd4Var2, uptimeMillis);
                    qd4Var2 = null;
                }
                if (qd4Var2 == null) {
                    hashMap.put(md4Var.a(), new qd4(this, md4Var, uptimeMillis));
                } else {
                    if (qd4Var2.f < 0) {
                        qd4Var2.f = uptimeMillis;
                    }
                    qd4Var2.b(md4Var, uptimeMillis);
                }
            }
        }
    }

    public final void e() {
        long uptimeMillis = SystemClock.uptimeMillis();
        HashMap hashMap = this.c;
        for (qd4 qd4Var : hashMap.values()) {
            qd4Var.a(uptimeMillis);
        }
        this.f = uptimeMillis;
        if (this.e) {
            ArrayList arrayList = this.d;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                md4 md4Var = (md4) obj;
                if (hashMap.get(md4Var.a()) != null && ((qd4) hashMap.get(md4Var.a())).h) {
                    hashMap.put(md4Var.a(), new qd4(this, md4Var, uptimeMillis));
                }
            }
        }
    }
}
