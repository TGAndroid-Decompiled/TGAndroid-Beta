package defpackage;

import android.os.SystemClock;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Random;
public final class cd4 {
    public static final Random g = new Random();
    public final String a;
    public final uc4 b;
    public boolean e;
    public final HashMap c = new HashMap();
    public ArrayList d = new ArrayList();
    public long f = SystemClock.uptimeMillis();

    public cd4(xt3 xt3Var, String str, uc4 uc4Var) {
        this.a = str;
        this.b = uc4Var;
    }

    public final void a(bd4 bd4Var, long j) {
        bd4Var.a(j);
        bd4Var.f = -1L;
        xc4 xc4Var = bd4Var.a;
        this.c.remove(xc4Var.a());
        zc4 zc4Var = null;
        if (!bd4Var.h && bd4Var.d >= 300) {
            ArrayList arrayList = new ArrayList(bd4Var.i);
            arrayList.add(new float[]{bd4Var.l, bd4Var.m});
            float f = bd4Var.j;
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
            zc4 zc4Var2 = new zc4(xc4Var.c, xc4Var.e, bd4Var.b, (int) Math.min(bd4Var.d, 300000L), (int) Math.min(bd4Var.e, 300000L), Math.round((bd4Var.j / bd4Var.k) * 1000.0f), Math.round((f2 / bd4Var.j) * 1000.0f), xc4Var.j, bd4Var.q.a);
            zc4Var2.a = xc4Var.a;
            zc4Var2.b = xc4Var.b;
            zc4Var = zc4Var2;
        }
        if (zc4Var != null) {
            uc4 uc4Var = this.b;
            zc4Var.l = vc4.g(uc4Var.b);
            ArrayList arrayList2 = uc4Var.d;
            if (arrayList2.isEmpty()) {
                ol.e3(uc4Var.e, 1000L);
            }
            arrayList2.add(zc4Var);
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
                    a((bd4) obj, uptimeMillis);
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
        bd4 bd4Var;
        long uptimeMillis = SystemClock.uptimeMillis();
        HashMap hashMap = this.c;
        ArrayList arrayList = new ArrayList(hashMap.values());
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            bd4 bd4Var2 = (bd4) obj;
            if (!bd4Var2.h && bd4Var2.f >= 0 && uptimeMillis - bd4Var2.c >= 300000) {
                z = true;
            } else {
                z = false;
            }
            if (z || (bd4Var2.f < 0 && uptimeMillis - bd4Var2.g >= 300)) {
                a(bd4Var2, uptimeMillis);
            }
            if (z) {
                ArrayList arrayList2 = this.d;
                int size2 = arrayList2.size();
                int i2 = 0;
                while (i2 < size2) {
                    Object obj2 = arrayList2.get(i2);
                    i2++;
                    xc4 xc4Var = (xc4) obj2;
                    if (xc4Var.a().equals(bd4Var2.a.a())) {
                        if (uptimeMillis - this.f > 15000) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        bd4Var2.h = z2;
                        bd4Var2.f = uptimeMillis;
                        String a = xc4Var.a();
                        if (bd4Var2.h) {
                            bd4Var = bd4Var2;
                        } else {
                            bd4Var = new bd4(this, xc4Var, uptimeMillis);
                        }
                        hashMap.put(a, bd4Var);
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
                hashSet.add(((xc4) obj).a());
            }
            HashMap hashMap = this.c;
            for (bd4 bd4Var : hashMap.values()) {
                if (bd4Var.f >= 0 && !hashSet.contains(bd4Var.a.a())) {
                    bd4Var.a(uptimeMillis);
                    bd4Var.f = -1L;
                    bd4Var.g = uptimeMillis;
                }
            }
            int size2 = arrayList.size();
            while (i < size2) {
                Object obj2 = arrayList.get(i);
                i++;
                xc4 xc4Var = (xc4) obj2;
                bd4 bd4Var2 = (bd4) hashMap.get(xc4Var.a());
                if (bd4Var2 != null && !Objects.equals(bd4Var2.a.j, xc4Var.j)) {
                    a(bd4Var2, uptimeMillis);
                    bd4Var2 = null;
                }
                if (bd4Var2 == null) {
                    hashMap.put(xc4Var.a(), new bd4(this, xc4Var, uptimeMillis));
                } else {
                    if (bd4Var2.f < 0) {
                        bd4Var2.f = uptimeMillis;
                    }
                    bd4Var2.b(xc4Var, uptimeMillis);
                }
            }
        }
    }

    public final void e() {
        long uptimeMillis = SystemClock.uptimeMillis();
        HashMap hashMap = this.c;
        for (bd4 bd4Var : hashMap.values()) {
            bd4Var.a(uptimeMillis);
        }
        this.f = uptimeMillis;
        if (this.e) {
            ArrayList arrayList = this.d;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                xc4 xc4Var = (xc4) obj;
                if (hashMap.get(xc4Var.a()) != null && ((bd4) hashMap.get(xc4Var.a())).h) {
                    hashMap.put(xc4Var.a(), new bd4(this, xc4Var, uptimeMillis));
                }
            }
        }
    }
}
