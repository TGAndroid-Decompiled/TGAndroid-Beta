package defpackage;

import android.os.SystemClock;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Random;
public final class df4 {
    public static final Random g = new Random();
    public final String a;
    public final ue4 b;
    public boolean e;
    public final HashMap c = new HashMap();
    public ArrayList d = new ArrayList();
    public long f = SystemClock.uptimeMillis();

    public df4(bs3 bs3Var, String str, ue4 ue4Var) {
        this.a = str;
        this.b = ue4Var;
    }

    public final void a(cf4 cf4Var, long j) {
        cf4Var.a(j);
        cf4Var.f = -1L;
        xe4 xe4Var = cf4Var.a;
        this.c.remove(xe4Var.a());
        af4 af4Var = null;
        if (!cf4Var.h && cf4Var.d >= 300) {
            ArrayList arrayList = new ArrayList(cf4Var.i);
            arrayList.add(new float[]{cf4Var.l, cf4Var.m});
            float f = cf4Var.j;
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
            af4 af4Var2 = new af4(xe4Var.c, xe4Var.e, cf4Var.b, (int) Math.min(cf4Var.d, 300000L), (int) Math.min(cf4Var.e, 300000L), Math.round((cf4Var.j / cf4Var.k) * 1000.0f), Math.round((f2 / cf4Var.j) * 1000.0f), xe4Var.j, cf4Var.q.a);
            af4Var2.a = xe4Var.a;
            af4Var2.b = xe4Var.b;
            af4Var = af4Var2;
        }
        if (af4Var != null) {
            ue4 ue4Var = this.b;
            af4Var.l = ve4.g(ue4Var.b);
            ArrayList arrayList2 = ue4Var.d;
            if (arrayList2.isEmpty()) {
                nm.i3(ue4Var.e, 1000L);
            }
            arrayList2.add(af4Var);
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
                    a((cf4) obj, uptimeMillis);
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
        cf4 cf4Var;
        long uptimeMillis = SystemClock.uptimeMillis();
        HashMap hashMap = this.c;
        ArrayList arrayList = new ArrayList(hashMap.values());
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            cf4 cf4Var2 = (cf4) obj;
            if (!cf4Var2.h && cf4Var2.f >= 0 && uptimeMillis - cf4Var2.c >= 300000) {
                z = true;
            } else {
                z = false;
            }
            if (z || (cf4Var2.f < 0 && uptimeMillis - cf4Var2.g >= 300)) {
                a(cf4Var2, uptimeMillis);
            }
            if (z) {
                ArrayList arrayList2 = this.d;
                int size2 = arrayList2.size();
                int i2 = 0;
                while (i2 < size2) {
                    Object obj2 = arrayList2.get(i2);
                    i2++;
                    xe4 xe4Var = (xe4) obj2;
                    if (xe4Var.a().equals(cf4Var2.a.a())) {
                        if (uptimeMillis - this.f > 15000) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        cf4Var2.h = z2;
                        cf4Var2.f = uptimeMillis;
                        String a = xe4Var.a();
                        if (cf4Var2.h) {
                            cf4Var = cf4Var2;
                        } else {
                            cf4Var = new cf4(this, xe4Var, uptimeMillis);
                        }
                        hashMap.put(a, cf4Var);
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
                hashSet.add(((xe4) obj).a());
            }
            HashMap hashMap = this.c;
            for (cf4 cf4Var : hashMap.values()) {
                if (cf4Var.f >= 0 && !hashSet.contains(cf4Var.a.a())) {
                    cf4Var.a(uptimeMillis);
                    cf4Var.f = -1L;
                    cf4Var.g = uptimeMillis;
                }
            }
            int size2 = arrayList.size();
            while (i < size2) {
                Object obj2 = arrayList.get(i);
                i++;
                xe4 xe4Var = (xe4) obj2;
                cf4 cf4Var2 = (cf4) hashMap.get(xe4Var.a());
                if (cf4Var2 != null && !Objects.equals(cf4Var2.a.j, xe4Var.j)) {
                    a(cf4Var2, uptimeMillis);
                    cf4Var2 = null;
                }
                if (cf4Var2 == null) {
                    hashMap.put(xe4Var.a(), new cf4(this, xe4Var, uptimeMillis));
                } else {
                    if (cf4Var2.f < 0) {
                        cf4Var2.f = uptimeMillis;
                    }
                    cf4Var2.b(xe4Var, uptimeMillis);
                }
            }
        }
    }

    public final void e() {
        long uptimeMillis = SystemClock.uptimeMillis();
        HashMap hashMap = this.c;
        for (cf4 cf4Var : hashMap.values()) {
            cf4Var.a(uptimeMillis);
        }
        this.f = uptimeMillis;
        if (this.e) {
            ArrayList arrayList = this.d;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                xe4 xe4Var = (xe4) obj;
                if (hashMap.get(xe4Var.a()) != null && ((cf4) hashMap.get(xe4Var.a())).h) {
                    hashMap.put(xe4Var.a(), new cf4(this, xe4Var, uptimeMillis));
                }
            }
        }
    }
}
