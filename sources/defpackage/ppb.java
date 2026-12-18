package defpackage;

import android.os.SystemClock;
import android.text.TextUtils;
import j$.util.DesugarCollections;
import java.io.Closeable;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.TreeMap;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.Dictation.DictationLid;
public final class ppb {
    public static String L;
    public static re3 M;
    public boolean A;
    public boolean B;
    public final ArrayList C;
    public kpb D;
    public ie1 E;
    public float F;
    public int G;
    public ro1 H;
    public eza I;
    public final x1b J;
    public final Set a;
    public final String b;
    public final npb c;
    public int d;
    public final Runnable e;
    public re3 f;
    public int g;
    public boolean h;
    public final boolean i;
    public final gg j;
    public final HashMap k;
    public int l;
    public boolean m;
    public AtomicBoolean n;
    public final AtomicBoolean o;
    public c0d p;
    public ArrayList q;
    public boolean r;
    public final TreeMap s;
    public final HashMap t;
    public long u;
    public long v;
    public long w;
    public lpb x;
    public boolean y;
    public boolean z;
    public static final long[] K = {30000, 90000};
    public static final int N = Math.max(1, Math.min(4, Runtime.getRuntime().availableProcessors() / 2));

    public ppb(npb npbVar, t6c t6cVar, String str, gg ggVar, gyc gycVar) {
        Object obj;
        re3 l0;
        String str2;
        yr3 yr3Var;
        this.a = DesugarCollections.synchronizedSet(new HashSet());
        this.d = -1;
        this.k = new HashMap();
        this.l = -1;
        this.o = new AtomicBoolean();
        int i = 1;
        this.r = true;
        this.s = new TreeMap();
        this.t = new HashMap();
        this.u = Long.MAX_VALUE;
        this.C = new ArrayList();
        this.G = 1;
        this.J = new x1b(this, (byte) 7);
        this.c = npbVar;
        this.e = gycVar;
        this.j = ggVar;
        this.x = t6cVar;
        this.i = true;
        this.d = 1;
        this.b = npbVar.l().concat("|0");
        if (str != null) {
            yr3[] yr3VarArr = DictationAsr.a;
            boolean[] zArr = {false};
            re3 re3Var = null;
            if (!TextUtils.isEmpty(str) && (l0 = DictationAsr.l0(null)) != null) {
                zArr[0] = true;
                boolean startsWith = str.startsWith("-");
                if (startsWith) {
                    str2 = str.substring(1);
                } else {
                    str2 = str;
                }
                String[] split = str2.split(",");
                re3 p0 = DictationAsr.p0(split[0], l0, true);
                if (p0 != null && (!startsWith || (!"other".equals(split[0]) && !"nospeech".equals(split[0])))) {
                    StringBuilder sb = new StringBuilder((String) p0.c);
                    while (true) {
                        int length = split.length;
                        yr3Var = (yr3) p0.b;
                        if (i >= length) {
                            break;
                        }
                        if (yr3Var.c(split[i]) && !DictationAsr.A(sb.toString(), split[i])) {
                            sb.append(',');
                            sb.append(split[i]);
                        }
                        i++;
                    }
                    re3Var = new re3(yr3Var, sb.toString(), (List) l0.d, (byte) 4);
                }
            }
            if (zArr[0]) {
                StringBuilder p = wz8.p("Dictation: captions: heard before, ", str, " → ");
                if (re3Var != null) {
                    obj = re3Var;
                } else {
                    obj = "no model";
                }
                p.append(obj);
                pj4.b(p.toString());
                if (re3Var != null) {
                    cm.f3(new apb(this, re3Var, (byte) 0));
                    return;
                }
                return;
            }
        }
        if (this.b.equals(L)) {
            cm.f3(new apb(this, M, (byte) 0));
        } else {
            g(b(t6cVar.get()), 0);
        }
    }

    public static int b(long j) {
        return (int) (Math.max(0L, j) / 30000);
    }

    public static float[] c(defpackage.npb r39, long r40, long r42, long[] r44, defpackage.ppb r45, java.util.concurrent.atomic.AtomicBoolean r46) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ppb.c(npb, long, long, long[], ppb, java.util.concurrent.atomic.AtomicBoolean):float[]");
    }

    public static long i(int[] iArr, int i) {
        return iArr[((i + 1) << 2) + 2] - iArr[(i << 2) + 3];
    }

    public static int n(int i, int i2, float[] fArr) {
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

    public static float t(float[] fArr, float[] fArr2, int i, int i2) {
        return (fArr[i2 + 1] - fArr[i]) - fArr2[i];
    }

    public final void a() {
        if (this.q != null && this.f != null) {
            String l = l();
            ArrayList arrayList = this.q;
            int size = arrayList.size();
            int i = 0;
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                jpb jpbVar = (jpb) obj;
                if (l.equals(jpbVar.b)) {
                    Integer valueOf = Integer.valueOf(jpbVar.a);
                    TreeMap treeMap = this.s;
                    if (!treeMap.containsKey(valueOf)) {
                        this.k.remove(Integer.valueOf(jpbVar.a));
                        ?? obj2 = new Object();
                        obj2.a = jpbVar.f;
                        obj2.b = jpbVar.g;
                        obj2.c = true;
                        treeMap.put(Integer.valueOf(jpbVar.a), obj2);
                        int i3 = (jpbVar.c > 0L ? 1 : (jpbVar.c == 0L ? 0 : -1));
                        HashMap hashMap = this.t;
                        if (i3 >= 0) {
                            hashMap.put(Integer.valueOf(jpbVar.a), Long.valueOf(jpbVar.c));
                        }
                        if (jpbVar.d >= 0) {
                            hashMap.put(Integer.valueOf(jpbVar.a + 1), Long.valueOf(jpbVar.d));
                        }
                        long j = jpbVar.e;
                        if (j >= 0) {
                            this.u = Math.min(this.u, Math.max(j, 1L));
                        }
                        if (jpbVar.f != null) {
                            this.A = true;
                        }
                        i++;
                    }
                }
            }
            this.q = null;
            if (i > 0) {
                o();
            }
        }
    }

    public final void d(int i, ipb ipbVar) {
        AtomicBoolean atomicBoolean;
        hpb hpbVar = (hpb) this.k.remove(Integer.valueOf(i));
        AtomicBoolean atomicBoolean2 = new AtomicBoolean();
        if (hpbVar != null) {
            atomicBoolean = null;
        } else {
            atomicBoolean = atomicBoolean2;
        }
        this.n = atomicBoolean;
        if (this.i) {
            x1b x1bVar = this.J;
            cm.r(x1bVar);
            cm.g3(x1bVar, 100L);
        }
        long j = i * 30000;
        new Thread(new mm7(this, hpbVar, ipbVar, j, j + 30000, atomicBoolean2, i), "StoryCaptions").start();
    }

    public final float[] e(npb npbVar, long j, long j2, long[] jArr, AtomicBoolean atomicBoolean) {
        int i;
        int length;
        int i2;
        long j3 = j2 - j;
        int max = (int) Math.max(1L, Math.min(N, j3 / 5000));
        if (max < 2) {
            return c(npbVar, j, j2, jArr, this, atomicBoolean);
        }
        long[] jArr2 = new long[max + 1];
        for (int i3 = 0; i3 <= max; i3++) {
            jArr2[i3] = ((i3 * j3) / max) + j;
        }
        float[][] fArr = new float[max];
        long[][] jArr3 = new long[max];
        Thread[] threadArr = new Thread[max];
        int i4 = 1;
        for (int i5 = 1; i5 < max; i5++) {
            long[] jArr4 = new long[1];
            jArr4[0] = jArr2[i5];
            jArr3[i5] = jArr4;
            Thread thread = new Thread(new ru(this, fArr, i5, npbVar, jArr2, jArr3, atomicBoolean, (byte) 19), "StoryCaptions");
            threadArr[i5] = thread;
            thread.start();
        }
        jArr3[0] = jArr;
        try {
            fArr[0] = c(npbVar, j, jArr2[1], jArr, this, atomicBoolean);
            if (fArr[0] == null) {
                return null;
            }
            int[] iArr = new int[max];
            int[] iArr2 = new int[max];
            int i6 = 0;
            for (int i7 = 0; i7 < max; i7++) {
                float[] fArr2 = fArr[i7];
                if (fArr2 == null) {
                    break;
                }
                if (i7 == 0) {
                    i = 0;
                } else {
                    i = (int) ((jArr2[i7] - jArr3[i7][0]) << 4);
                }
                iArr[i7] = i;
                int i8 = max - 1;
                if (i7 != i8) {
                    int i9 = i7 + 1;
                    if (fArr[i9] != null) {
                        length = (int) ((jArr2[i9] - jArr3[i7][0]) << 4);
                        iArr2[i7] = length;
                        i2 = iArr[i7];
                        if (i2 < 0 && i2 <= fArr2.length && length >= i2 && (length <= fArr2.length || i7 >= i8 || fArr[i7 + 1] == null)) {
                            int min = Math.min(length, fArr2.length);
                            iArr2[i7] = min;
                            i6 += min - iArr[i7];
                        } else {
                            return c(npbVar, j, j2, jArr, this, atomicBoolean);
                        }
                    }
                }
                length = fArr2.length;
                iArr2[i7] = length;
                i2 = iArr[i7];
                if (i2 < 0) {
                }
                return c(npbVar, j, j2, jArr, this, atomicBoolean);
            }
            float[] fArr3 = new float[i6];
            int i10 = 0;
            for (int i11 = 0; i11 < max; i11++) {
                float[] fArr4 = fArr[i11];
                if (fArr4 == null) {
                    break;
                }
                int i12 = iArr[i11];
                System.arraycopy(fArr4, i12, fArr3, i10, iArr2[i11] - i12);
                i10 += iArr2[i11] - iArr[i11];
            }
            return fArr3;
        } finally {
            while (i4 < max) {
                threadArr[i4].join();
                i4++;
            }
        }
    }

    public final void f() {
        int i;
        Closeable[] closeableArr;
        this.h = true;
        this.p = null;
        AtomicBoolean atomicBoolean = this.n;
        if (atomicBoolean != null) {
            atomicBoolean.set(true);
        }
        this.o.set(true);
        cm.r(this.J);
        this.k.clear();
        r();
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

    public final void g(int i, int i2) {
        this.l = i;
        this.m = true;
        d(i, new bx2(this, i, SystemClock.elapsedRealtime(), i2));
    }

    public final long h(long j, long j2) {
        long j3;
        String str;
        int i;
        long j4;
        ppb ppbVar = this;
        long j5 = Long.MAX_VALUE;
        if (j2 > j) {
            j3 = j2;
        } else {
            j3 = Long.MAX_VALUE;
        }
        long j6 = 300000;
        if (ppbVar.c.d()) {
            j5 = j + 300000;
        }
        long min = Math.min(j3, j5);
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j7 = j;
        int i2 = 0;
        while (j7 < min && !ppbVar.h) {
            long[] jArr = {j7};
            long j8 = j6;
            str = " ms";
            final float[] c = c(ppbVar.c, j7, Math.min(j7 + 3000, min), jArr, ppbVar, ppbVar.o);
            i = i2 + 1;
            if (c == null) {
                break;
            }
            final int length = c.length;
            int i3 = -1;
            if (DictationLid.c != 0) {
                try {
                    i3 = ((Integer) DictationLid.a.submit(new Callable() {
                        @Override
                        public final Object call() {
                            return DictationLid.f(length, c);
                        }
                    }).get()).intValue();
                } catch (Exception unused) {
                }
            }
            if (i3 < 0) {
                pj4.b("Dictation: captions: no Silero VAD to look for speech with");
                return -2L;
            }
            long j9 = j7;
            if (i3 >= 1000) {
                pj4.b("Dictation: captions: speech at " + jArr[0] + " ms (" + i3 + " ms of it), found by " + i + " probes from " + j + " ms in " + (SystemClock.elapsedRealtime() - elapsedRealtime) + str);
                return jArr[0];
            }
            if (j9 - j < j8) {
                j4 = 15000;
            } else {
                j4 = 45000;
            }
            ppbVar = this;
            j6 = j8;
            j7 = j9 + j4;
            i2 = i;
        }
        str = " ms";
        i = i2;
        pj4.b("Dictation: captions: no speech from " + j + " ms, " + i + " probes in " + (SystemClock.elapsedRealtime() - elapsedRealtime) + str);
        return -1L;
    }

    public final void j(int i, hpb hpbVar, re3 re3Var, String str) {
        if (!this.h && this.f == null) {
            gg ggVar = this.j;
            if (re3Var != null) {
                if (str != null) {
                    L = this.b;
                    M = re3Var;
                }
                this.f = re3Var;
                a();
                if (hpbVar != null && hpbVar.a != null && !k(i)) {
                    this.k.put(Integer.valueOf(i), hpbVar);
                }
                if (str != null && ggVar != null) {
                    ggVar.b(str);
                }
                Runnable runnable = this.e;
                if (runnable != null) {
                    runnable.run();
                }
            } else if (str != null && ggVar != null) {
                ggVar.b(str);
            }
        }
    }

    public final boolean k(int i) {
        gpb gpbVar = (gpb) this.s.get(Integer.valueOf(i));
        if ((gpbVar != null && gpbVar.c) || i * 30000 >= this.u) {
            return true;
        }
        return false;
    }

    public final String l() {
        re3 re3Var = this.f;
        StringBuilder sb = new StringBuilder();
        yr3 yr3Var = (yr3) re3Var.b;
        sb.append(yr3Var.a);
        sb.append(":");
        sb.append(yr3Var.a((String) re3Var.c));
        return "1/30000/1500/".concat(sb.toString());
    }

    public final void m() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ppb.m():void");
    }

    public final void o() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ppb.o():void");
    }

    public final void p(ie1 ie1Var, float f, int i) {
        boolean z;
        if (this.E != null && (f != this.F || i != this.G)) {
            z = true;
        } else {
            z = false;
        }
        this.E = ie1Var;
        this.F = f;
        this.G = Math.max(1, i);
        if (z && !this.s.isEmpty()) {
            o();
        }
    }

    public final void q(long j, long j2, kpb kpbVar) {
        this.D = kpbVar;
        if (this.f != null) {
            this.v = j;
            this.w = j2;
            this.y = true;
            this.B = false;
            ArrayList arrayList = this.C;
            if (!arrayList.isEmpty()) {
                kpbVar.m(arrayList);
            }
            m();
        }
    }

    public final void r() {
        this.g++;
        ro1 ro1Var = this.H;
        if (ro1Var != null) {
            ro1Var.run();
            this.H = null;
        }
        AtomicBoolean atomicBoolean = this.n;
        if (atomicBoolean != null && !this.m) {
            atomicBoolean.set(true);
            this.n = null;
        }
        if (!this.m) {
            this.l = -1;
        }
        Iterator it = this.s.values().iterator();
        while (it.hasNext()) {
            if (!((gpb) it.next()).c) {
                it.remove();
            }
        }
        this.z = false;
        this.y = false;
        s();
        this.D = null;
    }

    public final void s() {
        eza ezaVar = this.I;
        if (ezaVar != null) {
            DictationAsr.i0(ezaVar);
            this.I = null;
            kpb kpbVar = this.D;
            if (kpbVar != null) {
                kpbVar.p(0L, 0L, false);
            }
        }
    }

    public ppb(File file, long j, long j2, rt0 rt0Var) {
        iga igaVar = new iga(file.getAbsolutePath(), file, (byte) 4);
        this.a = DesugarCollections.synchronizedSet(new HashSet());
        this.d = -1;
        this.k = new HashMap();
        this.l = -1;
        this.o = new AtomicBoolean();
        this.r = true;
        this.s = new TreeMap();
        this.t = new HashMap();
        this.u = Long.MAX_VALUE;
        this.C = new ArrayList();
        this.G = 1;
        this.J = new x1b(this, (byte) 7);
        this.i = false;
        this.c = igaVar;
        this.e = rt0Var;
        this.v = j;
        this.w = j2;
        String str = igaVar.l() + "|" + j;
        this.b = str;
        if (str.equals(L)) {
            this.f = M;
        } else {
            new Thread(new g50(this, j, j2, igaVar, (byte) 16), "StoryCaptions").start();
        }
    }
}
