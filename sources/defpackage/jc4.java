package defpackage;

import android.os.SystemClock;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Random;
public final class jc4 {
    public static final Random g = new Random();
    public final String a;
    public final bc4 b;
    public boolean e;
    public final HashMap c = new HashMap();
    public ArrayList d = new ArrayList();
    public long f = SystemClock.uptimeMillis();

    public jc4(et3 et3Var, String str, bc4 bc4Var) {
        this.a = str;
        this.b = bc4Var;
    }

    public final void a(ic4 ic4Var, long j) {
        ic4Var.a(j);
        ic4Var.f = -1L;
        ec4 ec4Var = ic4Var.a;
        this.c.remove(ec4Var.a());
        gc4 gc4Var = null;
        if (!ic4Var.h && ic4Var.d >= 300) {
            ArrayList arrayList = new ArrayList(ic4Var.i);
            arrayList.add(new float[]{ic4Var.l, ic4Var.m});
            float f = ic4Var.j;
            Collections.sort(arrayList, new i13((byte) 16));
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
            gc4 gc4Var2 = new gc4(ec4Var.c, ec4Var.e, ic4Var.b, (int) Math.min(ic4Var.d, 300000L), (int) Math.min(ic4Var.e, 300000L), Math.round((ic4Var.j / ic4Var.k) * 1000.0f), Math.round((f2 / ic4Var.j) * 1000.0f), ec4Var.j, ic4Var.q.a);
            gc4Var2.a = ec4Var.a;
            gc4Var2.b = ec4Var.b;
            gc4Var = gc4Var2;
        }
        if (gc4Var != null) {
            bc4 bc4Var = this.b;
            gc4Var.l = cc4.g(bc4Var.b);
            ArrayList arrayList2 = bc4Var.d;
            if (arrayList2.isEmpty()) {
                gl.e3(bc4Var.e, 1000L);
            }
            arrayList2.add(gc4Var);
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
                    a((ic4) obj, uptimeMillis);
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
        ic4 ic4Var;
        long uptimeMillis = SystemClock.uptimeMillis();
        HashMap hashMap = this.c;
        ArrayList arrayList = new ArrayList(hashMap.values());
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ic4 ic4Var2 = (ic4) obj;
            if (!ic4Var2.h && ic4Var2.f >= 0 && uptimeMillis - ic4Var2.c >= 300000) {
                z = true;
            } else {
                z = false;
            }
            if (z || (ic4Var2.f < 0 && uptimeMillis - ic4Var2.g >= 300)) {
                a(ic4Var2, uptimeMillis);
            }
            if (z) {
                ArrayList arrayList2 = this.d;
                int size2 = arrayList2.size();
                int i2 = 0;
                while (i2 < size2) {
                    Object obj2 = arrayList2.get(i2);
                    i2++;
                    ec4 ec4Var = (ec4) obj2;
                    if (ec4Var.a().equals(ic4Var2.a.a())) {
                        if (uptimeMillis - this.f > 15000) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        ic4Var2.h = z2;
                        ic4Var2.f = uptimeMillis;
                        String a = ec4Var.a();
                        if (ic4Var2.h) {
                            ic4Var = ic4Var2;
                        } else {
                            ic4Var = new ic4(this, ec4Var, uptimeMillis);
                        }
                        hashMap.put(a, ic4Var);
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
                hashSet.add(((ec4) obj).a());
            }
            HashMap hashMap = this.c;
            for (ic4 ic4Var : hashMap.values()) {
                if (ic4Var.f >= 0 && !hashSet.contains(ic4Var.a.a())) {
                    ic4Var.a(uptimeMillis);
                    ic4Var.f = -1L;
                    ic4Var.g = uptimeMillis;
                }
            }
            int size2 = arrayList.size();
            while (i < size2) {
                Object obj2 = arrayList.get(i);
                i++;
                ec4 ec4Var = (ec4) obj2;
                ic4 ic4Var2 = (ic4) hashMap.get(ec4Var.a());
                if (ic4Var2 != null && !Objects.equals(ic4Var2.a.j, ec4Var.j)) {
                    a(ic4Var2, uptimeMillis);
                    ic4Var2 = null;
                }
                if (ic4Var2 == null) {
                    hashMap.put(ec4Var.a(), new ic4(this, ec4Var, uptimeMillis));
                } else {
                    if (ic4Var2.f < 0) {
                        ic4Var2.f = uptimeMillis;
                    }
                    ic4Var2.b(ec4Var, uptimeMillis);
                }
            }
        }
    }

    public final void e() {
        long uptimeMillis = SystemClock.uptimeMillis();
        HashMap hashMap = this.c;
        for (ic4 ic4Var : hashMap.values()) {
            ic4Var.a(uptimeMillis);
        }
        this.f = uptimeMillis;
        if (this.e) {
            ArrayList arrayList = this.d;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ec4 ec4Var = (ec4) obj;
                if (hashMap.get(ec4Var.a()) != null && ((ic4) hashMap.get(ec4Var.a())).h) {
                    hashMap.put(ec4Var.a(), new ic4(this, ec4Var, uptimeMillis));
                }
            }
        }
    }
}
