package defpackage;

import android.os.SystemClock;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Random;
public final class vd4 {
    public static final Random g = new Random();
    public final String a;
    public final nd4 b;
    public boolean e;
    public final HashMap c = new HashMap();
    public ArrayList d = new ArrayList();
    public long f = SystemClock.uptimeMillis();

    public vd4(hu3 hu3Var, String str, nd4 nd4Var) {
        this.a = str;
        this.b = nd4Var;
    }

    public final void a(ud4 ud4Var, long j) {
        ud4Var.a(j);
        ud4Var.f = -1L;
        qd4 qd4Var = ud4Var.a;
        this.c.remove(qd4Var.a());
        sd4 sd4Var = null;
        if (!ud4Var.h && ud4Var.d >= 300) {
            ArrayList arrayList = new ArrayList(ud4Var.i);
            arrayList.add(new float[]{ud4Var.l, ud4Var.m});
            float f = ud4Var.j;
            Collections.sort(arrayList, new l23((byte) 16));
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
            sd4 sd4Var2 = new sd4(qd4Var.c, qd4Var.e, ud4Var.b, (int) Math.min(ud4Var.d, 300000L), (int) Math.min(ud4Var.e, 300000L), Math.round((ud4Var.j / ud4Var.k) * 1000.0f), Math.round((f2 / ud4Var.j) * 1000.0f), qd4Var.j, ud4Var.q.a);
            sd4Var2.a = qd4Var.a;
            sd4Var2.b = qd4Var.b;
            sd4Var = sd4Var2;
        }
        if (sd4Var != null) {
            nd4 nd4Var = this.b;
            sd4Var.l = od4.g(nd4Var.b);
            ArrayList arrayList2 = nd4Var.d;
            if (arrayList2.isEmpty()) {
                bm.g3(nd4Var.e, 1000L);
            }
            arrayList2.add(sd4Var);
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
                    a((ud4) obj, uptimeMillis);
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
        ud4 ud4Var;
        long uptimeMillis = SystemClock.uptimeMillis();
        HashMap hashMap = this.c;
        ArrayList arrayList = new ArrayList(hashMap.values());
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ud4 ud4Var2 = (ud4) obj;
            if (!ud4Var2.h && ud4Var2.f >= 0 && uptimeMillis - ud4Var2.c >= 300000) {
                z = true;
            } else {
                z = false;
            }
            if (z || (ud4Var2.f < 0 && uptimeMillis - ud4Var2.g >= 300)) {
                a(ud4Var2, uptimeMillis);
            }
            if (z) {
                ArrayList arrayList2 = this.d;
                int size2 = arrayList2.size();
                int i2 = 0;
                while (i2 < size2) {
                    Object obj2 = arrayList2.get(i2);
                    i2++;
                    qd4 qd4Var = (qd4) obj2;
                    if (qd4Var.a().equals(ud4Var2.a.a())) {
                        if (uptimeMillis - this.f > 15000) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        ud4Var2.h = z2;
                        ud4Var2.f = uptimeMillis;
                        String a = qd4Var.a();
                        if (ud4Var2.h) {
                            ud4Var = ud4Var2;
                        } else {
                            ud4Var = new ud4(this, qd4Var, uptimeMillis);
                        }
                        hashMap.put(a, ud4Var);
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
                hashSet.add(((qd4) obj).a());
            }
            HashMap hashMap = this.c;
            for (ud4 ud4Var : hashMap.values()) {
                if (ud4Var.f >= 0 && !hashSet.contains(ud4Var.a.a())) {
                    ud4Var.a(uptimeMillis);
                    ud4Var.f = -1L;
                    ud4Var.g = uptimeMillis;
                }
            }
            int size2 = arrayList.size();
            while (i < size2) {
                Object obj2 = arrayList.get(i);
                i++;
                qd4 qd4Var = (qd4) obj2;
                ud4 ud4Var2 = (ud4) hashMap.get(qd4Var.a());
                if (ud4Var2 != null && !Objects.equals(ud4Var2.a.j, qd4Var.j)) {
                    a(ud4Var2, uptimeMillis);
                    ud4Var2 = null;
                }
                if (ud4Var2 == null) {
                    hashMap.put(qd4Var.a(), new ud4(this, qd4Var, uptimeMillis));
                } else {
                    if (ud4Var2.f < 0) {
                        ud4Var2.f = uptimeMillis;
                    }
                    ud4Var2.b(qd4Var, uptimeMillis);
                }
            }
        }
    }

    public final void e() {
        long uptimeMillis = SystemClock.uptimeMillis();
        HashMap hashMap = this.c;
        for (ud4 ud4Var : hashMap.values()) {
            ud4Var.a(uptimeMillis);
        }
        this.f = uptimeMillis;
        if (this.e) {
            ArrayList arrayList = this.d;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                qd4 qd4Var = (qd4) obj;
                if (hashMap.get(qd4Var.a()) != null && ((ud4) hashMap.get(qd4Var.a())).h) {
                    hashMap.put(qd4Var.a(), new ud4(this, qd4Var, uptimeMillis));
                }
            }
        }
    }
}
