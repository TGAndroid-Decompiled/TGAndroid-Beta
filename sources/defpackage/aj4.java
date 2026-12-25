package defpackage;

import android.os.SystemClock;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Random;
public final class aj4 {
    public static final Random g = new Random();
    public final String a;
    public final ri4 b;
    public boolean e;
    public final HashMap c = new HashMap();
    public ArrayList d = new ArrayList();
    public long f = SystemClock.uptimeMillis();

    public aj4(fv3 fv3Var, String str, ri4 ri4Var) {
        this.a = str;
        this.b = ri4Var;
    }

    public final void a(zi4 zi4Var, long j) {
        zi4Var.a(j);
        zi4Var.f = -1L;
        ui4 ui4Var = zi4Var.a;
        this.c.remove(ui4Var.a());
        wi4 wi4Var = null;
        if (!zi4Var.h && zi4Var.d >= 300) {
            ArrayList arrayList = new ArrayList(zi4Var.i);
            arrayList.add(new float[]{zi4Var.l, zi4Var.m});
            float f = zi4Var.j;
            Collections.sort(arrayList, new b53((byte) 16));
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
            wi4 wi4Var2 = new wi4(ui4Var.c, ui4Var.e, zi4Var.b, (int) Math.min(zi4Var.d, 300000L), (int) Math.min(zi4Var.e, 300000L), Math.round((zi4Var.j / zi4Var.k) * 1000.0f), Math.round((f2 / zi4Var.j) * 1000.0f), ui4Var.j, zi4Var.q.a);
            wi4Var2.a = ui4Var.a;
            wi4Var2.b = ui4Var.b;
            wi4Var = wi4Var2;
        }
        if (wi4Var != null) {
            ri4 ri4Var = this.b;
            wi4Var.l = si4.g(ri4Var.b);
            ArrayList arrayList2 = ri4Var.d;
            if (arrayList2.isEmpty()) {
                cn.h3(ri4Var.e, 1000L);
            }
            arrayList2.add(wi4Var);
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
                    a((zi4) obj, uptimeMillis);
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
        zi4 zi4Var;
        long uptimeMillis = SystemClock.uptimeMillis();
        HashMap hashMap = this.c;
        ArrayList arrayList = new ArrayList(hashMap.values());
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            zi4 zi4Var2 = (zi4) obj;
            if (!zi4Var2.h && zi4Var2.f >= 0 && uptimeMillis - zi4Var2.c >= 300000) {
                z = true;
            } else {
                z = false;
            }
            if (z || (zi4Var2.f < 0 && uptimeMillis - zi4Var2.g >= 300)) {
                a(zi4Var2, uptimeMillis);
            }
            if (z) {
                ArrayList arrayList2 = this.d;
                int size2 = arrayList2.size();
                int i2 = 0;
                while (i2 < size2) {
                    Object obj2 = arrayList2.get(i2);
                    i2++;
                    ui4 ui4Var = (ui4) obj2;
                    if (ui4Var.a().equals(zi4Var2.a.a())) {
                        if (uptimeMillis - this.f > 15000) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        zi4Var2.h = z2;
                        zi4Var2.f = uptimeMillis;
                        String a = ui4Var.a();
                        if (zi4Var2.h) {
                            zi4Var = zi4Var2;
                        } else {
                            zi4Var = new zi4(this, ui4Var, uptimeMillis);
                        }
                        hashMap.put(a, zi4Var);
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
                hashSet.add(((ui4) obj).a());
            }
            HashMap hashMap = this.c;
            for (zi4 zi4Var : hashMap.values()) {
                if (zi4Var.f >= 0 && !hashSet.contains(zi4Var.a.a())) {
                    zi4Var.a(uptimeMillis);
                    zi4Var.f = -1L;
                    zi4Var.g = uptimeMillis;
                }
            }
            int size2 = arrayList.size();
            while (i < size2) {
                Object obj2 = arrayList.get(i);
                i++;
                ui4 ui4Var = (ui4) obj2;
                zi4 zi4Var2 = (zi4) hashMap.get(ui4Var.a());
                if (zi4Var2 != null && !Objects.equals(zi4Var2.a.j, ui4Var.j)) {
                    a(zi4Var2, uptimeMillis);
                    zi4Var2 = null;
                }
                if (zi4Var2 == null) {
                    hashMap.put(ui4Var.a(), new zi4(this, ui4Var, uptimeMillis));
                } else {
                    if (zi4Var2.f < 0) {
                        zi4Var2.f = uptimeMillis;
                    }
                    zi4Var2.b(ui4Var, uptimeMillis);
                }
            }
        }
    }

    public final void e() {
        long uptimeMillis = SystemClock.uptimeMillis();
        HashMap hashMap = this.c;
        for (zi4 zi4Var : hashMap.values()) {
            zi4Var.a(uptimeMillis);
        }
        this.f = uptimeMillis;
        if (this.e) {
            ArrayList arrayList = this.d;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ui4 ui4Var = (ui4) obj;
                if (hashMap.get(ui4Var.a()) != null && ((zi4) hashMap.get(ui4Var.a())).h) {
                    hashMap.put(ui4Var.a(), new zi4(this, ui4Var, uptimeMillis));
                }
            }
        }
    }
}
