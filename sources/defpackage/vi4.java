package defpackage;

import android.os.SystemClock;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Random;
public final class vi4 {
    public static final Random g = new Random();
    public final String a;
    public final mi4 b;
    public boolean e;
    public final HashMap c = new HashMap();
    public ArrayList d = new ArrayList();
    public long f = SystemClock.uptimeMillis();

    public vi4(bv3 bv3Var, String str, mi4 mi4Var) {
        this.a = str;
        this.b = mi4Var;
    }

    public final void a(ui4 ui4Var, long j) {
        ui4Var.a(j);
        ui4Var.f = -1L;
        pi4 pi4Var = ui4Var.a;
        this.c.remove(pi4Var.a());
        ri4 ri4Var = null;
        if (!ui4Var.h && ui4Var.d >= 300) {
            ArrayList arrayList = new ArrayList(ui4Var.i);
            arrayList.add(new float[]{ui4Var.l, ui4Var.m});
            float f = ui4Var.j;
            Collections.sort(arrayList, new v43((byte) 16));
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
            ri4 ri4Var2 = new ri4(pi4Var.c, pi4Var.e, ui4Var.b, (int) Math.min(ui4Var.d, 300000L), (int) Math.min(ui4Var.e, 300000L), Math.round((ui4Var.j / ui4Var.k) * 1000.0f), Math.round((f2 / ui4Var.j) * 1000.0f), pi4Var.j, ui4Var.q.a);
            ri4Var2.a = pi4Var.a;
            ri4Var2.b = pi4Var.b;
            ri4Var = ri4Var2;
        }
        if (ri4Var != null) {
            mi4 mi4Var = this.b;
            ri4Var.l = ni4.g(mi4Var.b);
            ArrayList arrayList2 = mi4Var.d;
            if (arrayList2.isEmpty()) {
                an.i3(mi4Var.e, 1000L);
            }
            arrayList2.add(ri4Var);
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
                    a((ui4) obj, uptimeMillis);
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
        ui4 ui4Var;
        long uptimeMillis = SystemClock.uptimeMillis();
        HashMap hashMap = this.c;
        ArrayList arrayList = new ArrayList(hashMap.values());
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ui4 ui4Var2 = (ui4) obj;
            if (!ui4Var2.h && ui4Var2.f >= 0 && uptimeMillis - ui4Var2.c >= 300000) {
                z = true;
            } else {
                z = false;
            }
            if (z || (ui4Var2.f < 0 && uptimeMillis - ui4Var2.g >= 300)) {
                a(ui4Var2, uptimeMillis);
            }
            if (z) {
                ArrayList arrayList2 = this.d;
                int size2 = arrayList2.size();
                int i2 = 0;
                while (i2 < size2) {
                    Object obj2 = arrayList2.get(i2);
                    i2++;
                    pi4 pi4Var = (pi4) obj2;
                    if (pi4Var.a().equals(ui4Var2.a.a())) {
                        if (uptimeMillis - this.f > 15000) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        ui4Var2.h = z2;
                        ui4Var2.f = uptimeMillis;
                        String a = pi4Var.a();
                        if (ui4Var2.h) {
                            ui4Var = ui4Var2;
                        } else {
                            ui4Var = new ui4(this, pi4Var, uptimeMillis);
                        }
                        hashMap.put(a, ui4Var);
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
                hashSet.add(((pi4) obj).a());
            }
            HashMap hashMap = this.c;
            for (ui4 ui4Var : hashMap.values()) {
                if (ui4Var.f >= 0 && !hashSet.contains(ui4Var.a.a())) {
                    ui4Var.a(uptimeMillis);
                    ui4Var.f = -1L;
                    ui4Var.g = uptimeMillis;
                }
            }
            int size2 = arrayList.size();
            while (i < size2) {
                Object obj2 = arrayList.get(i);
                i++;
                pi4 pi4Var = (pi4) obj2;
                ui4 ui4Var2 = (ui4) hashMap.get(pi4Var.a());
                if (ui4Var2 != null && !Objects.equals(ui4Var2.a.j, pi4Var.j)) {
                    a(ui4Var2, uptimeMillis);
                    ui4Var2 = null;
                }
                if (ui4Var2 == null) {
                    hashMap.put(pi4Var.a(), new ui4(this, pi4Var, uptimeMillis));
                } else {
                    if (ui4Var2.f < 0) {
                        ui4Var2.f = uptimeMillis;
                    }
                    ui4Var2.b(pi4Var, uptimeMillis);
                }
            }
        }
    }

    public final void e() {
        long uptimeMillis = SystemClock.uptimeMillis();
        HashMap hashMap = this.c;
        for (ui4 ui4Var : hashMap.values()) {
            ui4Var.a(uptimeMillis);
        }
        this.f = uptimeMillis;
        if (this.e) {
            ArrayList arrayList = this.d;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                pi4 pi4Var = (pi4) obj;
                if (hashMap.get(pi4Var.a()) != null && ((ui4) hashMap.get(pi4Var.a())).h) {
                    hashMap.put(pi4Var.a(), new ui4(this, pi4Var, uptimeMillis));
                }
            }
        }
    }
}
