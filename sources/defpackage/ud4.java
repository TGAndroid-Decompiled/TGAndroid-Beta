package defpackage;

import android.os.SystemClock;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Random;
public final class ud4 {
    public static final Random g = new Random();
    public final String a;
    public final md4 b;
    public boolean e;
    public final HashMap c = new HashMap();
    public ArrayList d = new ArrayList();
    public long f = SystemClock.uptimeMillis();

    public ud4(fu3 fu3Var, String str, md4 md4Var) {
        this.a = str;
        this.b = md4Var;
    }

    public final void a(td4 td4Var, long j) {
        td4Var.a(j);
        td4Var.f = -1L;
        pd4 pd4Var = td4Var.a;
        this.c.remove(pd4Var.a());
        rd4 rd4Var = null;
        if (!td4Var.h && td4Var.d >= 300) {
            ArrayList arrayList = new ArrayList(td4Var.i);
            arrayList.add(new float[]{td4Var.l, td4Var.m});
            float f = td4Var.j;
            Collections.sort(arrayList, new j23((byte) 16));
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
            rd4 rd4Var2 = new rd4(pd4Var.c, pd4Var.e, td4Var.b, (int) Math.min(td4Var.d, 300000L), (int) Math.min(td4Var.e, 300000L), Math.round((td4Var.j / td4Var.k) * 1000.0f), Math.round((f2 / td4Var.j) * 1000.0f), pd4Var.j, td4Var.q.a);
            rd4Var2.a = pd4Var.a;
            rd4Var2.b = pd4Var.b;
            rd4Var = rd4Var2;
        }
        if (rd4Var != null) {
            md4 md4Var = this.b;
            rd4Var.l = nd4.g(md4Var.b);
            ArrayList arrayList2 = md4Var.d;
            if (arrayList2.isEmpty()) {
                am.g3(md4Var.e, 1000L);
            }
            arrayList2.add(rd4Var);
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
                    a((td4) obj, uptimeMillis);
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
        td4 td4Var;
        long uptimeMillis = SystemClock.uptimeMillis();
        HashMap hashMap = this.c;
        ArrayList arrayList = new ArrayList(hashMap.values());
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            td4 td4Var2 = (td4) obj;
            if (!td4Var2.h && td4Var2.f >= 0 && uptimeMillis - td4Var2.c >= 300000) {
                z = true;
            } else {
                z = false;
            }
            if (z || (td4Var2.f < 0 && uptimeMillis - td4Var2.g >= 300)) {
                a(td4Var2, uptimeMillis);
            }
            if (z) {
                ArrayList arrayList2 = this.d;
                int size2 = arrayList2.size();
                int i2 = 0;
                while (i2 < size2) {
                    Object obj2 = arrayList2.get(i2);
                    i2++;
                    pd4 pd4Var = (pd4) obj2;
                    if (pd4Var.a().equals(td4Var2.a.a())) {
                        if (uptimeMillis - this.f > 15000) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        td4Var2.h = z2;
                        td4Var2.f = uptimeMillis;
                        String a = pd4Var.a();
                        if (td4Var2.h) {
                            td4Var = td4Var2;
                        } else {
                            td4Var = new td4(this, pd4Var, uptimeMillis);
                        }
                        hashMap.put(a, td4Var);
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
                hashSet.add(((pd4) obj).a());
            }
            HashMap hashMap = this.c;
            for (td4 td4Var : hashMap.values()) {
                if (td4Var.f >= 0 && !hashSet.contains(td4Var.a.a())) {
                    td4Var.a(uptimeMillis);
                    td4Var.f = -1L;
                    td4Var.g = uptimeMillis;
                }
            }
            int size2 = arrayList.size();
            while (i < size2) {
                Object obj2 = arrayList.get(i);
                i++;
                pd4 pd4Var = (pd4) obj2;
                td4 td4Var2 = (td4) hashMap.get(pd4Var.a());
                if (td4Var2 != null && !Objects.equals(td4Var2.a.j, pd4Var.j)) {
                    a(td4Var2, uptimeMillis);
                    td4Var2 = null;
                }
                if (td4Var2 == null) {
                    hashMap.put(pd4Var.a(), new td4(this, pd4Var, uptimeMillis));
                } else {
                    if (td4Var2.f < 0) {
                        td4Var2.f = uptimeMillis;
                    }
                    td4Var2.b(pd4Var, uptimeMillis);
                }
            }
        }
    }

    public final void e() {
        long uptimeMillis = SystemClock.uptimeMillis();
        HashMap hashMap = this.c;
        for (td4 td4Var : hashMap.values()) {
            td4Var.a(uptimeMillis);
        }
        this.f = uptimeMillis;
        if (this.e) {
            ArrayList arrayList = this.d;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                pd4 pd4Var = (pd4) obj;
                if (hashMap.get(pd4Var.a()) != null && ((td4) hashMap.get(pd4Var.a())).h) {
                    hashMap.put(pd4Var.a(), new td4(this, pd4Var, uptimeMillis));
                }
            }
        }
    }
}
