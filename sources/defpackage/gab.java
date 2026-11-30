package defpackage;

import j$.util.DesugarCollections;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.TreeMap;
import org.telegram.ui.Dictation.DictationAsr;
public final class gab {
    public static zm3 A;
    public static final long[] y = {30000, 90000};
    public static String z;
    public final String b;
    public final eab c;
    public final Runnable e;
    public zm3 f;
    public int g;
    public boolean h;
    public long l;
    public long m;
    public cab n;
    public boolean o;
    public boolean p;
    public boolean q;
    public boolean r;
    public bab t;
    public gc1 u;
    public float v;
    public qm1 w;
    public dva x;
    public final Set a = DesugarCollections.synchronizedSet(new HashSet());
    public int d = -1;
    public final TreeMap i = new TreeMap();
    public final HashMap j = new HashMap();
    public long k = Long.MAX_VALUE;
    public final ArrayList s = new ArrayList();

    public gab(eab eabVar, long j, long j2, Runnable runnable) {
        this.c = eabVar;
        this.e = runnable;
        this.l = j;
        this.m = j2;
        String str = eabVar.g() + "|" + j;
        this.b = str;
        if (str.equals(z)) {
            this.f = A;
        } else {
            new Thread(new n30(this, j, j2, eabVar, (byte) 16), "StoryCaptions").start();
        }
    }

    public static int a(long j) {
        return (int) (Math.max(0L, j) / 30000);
    }

    public static long d(int[] iArr, int i) {
        return iArr[((i + 1) << 2) + 2] - iArr[(i << 2) + 3];
    }

    public static int g(int i, int i2, float[] fArr) {
        int max = Math.max(0, i);
        int min = Math.min(fArr.length, i2);
        int max2 = Math.max(0, Math.min(fArr.length, (max + min) / 2));
        double d = Double.MAX_VALUE;
        while (true) {
            int i3 = max + 1600;
            if (i3 <= min) {
                double d2 = 0.0d;
                for (int i4 = max; i4 < i3; i4++) {
                    float f = fArr[i4];
                    d2 += f * f;
                }
                if (d2 < d) {
                    max2 = max + 800;
                    d = d2;
                }
                max += 800;
            } else {
                return max2;
            }
        }
    }

    public static float k(float[] fArr, float[] fArr2, int i, int i2) {
        return (fArr[i2 + 1] - fArr[i]) - fArr2[i];
    }

    public final float[] b(defpackage.eab r37, long r38, long r40, long[] r42) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gab.b(eab, long, long, long[]):float[]");
    }

    public final void c() {
        int i;
        Closeable[] closeableArr;
        this.h = true;
        i();
        synchronized (this.a) {
            closeableArr = (Closeable[]) this.a.toArray(new Closeable[0]);
        }
        for (Closeable closeable : closeableArr) {
            try {
                closeable.close();
            } catch (Throwable unused) {
            }
        }
    }

    public final boolean e(int i) {
        aab aabVar = (aab) this.i.get(Integer.valueOf(i));
        if ((aabVar != null && aabVar.c) || i * 30000 >= this.k) {
            return true;
        }
        return false;
    }

    public final void f() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gab.f():void");
    }

    public final void h(long j, long j2, bab babVar) {
        this.t = babVar;
        if (this.f != null) {
            this.l = j;
            this.m = j2;
            this.o = true;
            this.r = false;
            ArrayList arrayList = this.s;
            if (!arrayList.isEmpty()) {
                babVar.d(arrayList);
            }
            f();
        }
    }

    public final void i() {
        this.g++;
        qm1 qm1Var = this.w;
        if (qm1Var != null) {
            qm1Var.run();
            this.w = null;
        }
        Iterator it = this.i.values().iterator();
        while (it.hasNext()) {
            if (!((aab) it.next()).c) {
                it.remove();
            }
        }
        this.p = false;
        this.o = false;
        j();
        this.t = null;
    }

    public final void j() {
        dva dvaVar = this.x;
        if (dvaVar != null) {
            DictationAsr.V(dvaVar);
            this.x = null;
            bab babVar = this.t;
            if (babVar != null) {
                babVar.e(0L, 0L, false);
            }
        }
    }
}
