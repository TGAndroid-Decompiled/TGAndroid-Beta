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
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.ui.Dictation.DictationAsr;
public final class shb {
    public static String K;
    public static lp3 L;
    public boolean A;
    public final ArrayList B;
    public nhb C;
    public rd1 D;
    public float E;
    public int F;
    public wn1 G;
    public jza H;
    public final aua I;
    public final Set a;
    public final String b;
    public final qhb c;
    public int d;
    public final Runnable e;
    public lp3 f;
    public int g;
    public boolean h;
    public final boolean i;
    public final fg j;
    public final HashMap k;
    public int l;
    public boolean m;
    public AtomicBoolean n;
    public upc o;
    public ArrayList p;
    public boolean q;
    public final TreeMap r;
    public final HashMap s;
    public long t;
    public long u;
    public long v;
    public ohb w;
    public boolean x;
    public boolean y;
    public boolean z;
    public static final long[] J = {30000, 90000};
    public static final int M = Math.max(1, Math.min(4, Runtime.getRuntime().availableProcessors() / 2));

    public shb(qhb qhbVar, d3c d3cVar, String str, fg fgVar, hlc hlcVar) {
        Object obj;
        lp3 k0;
        String str2;
        jp3 jp3Var;
        this.a = DesugarCollections.synchronizedSet(new HashSet());
        this.d = -1;
        this.k = new HashMap();
        this.l = -1;
        int i = 1;
        this.q = true;
        this.r = new TreeMap();
        this.s = new HashMap();
        this.t = Long.MAX_VALUE;
        this.B = new ArrayList();
        this.F = 1;
        this.I = new aua(this, (byte) 7);
        this.c = qhbVar;
        this.e = hlcVar;
        this.j = fgVar;
        this.w = d3cVar;
        this.i = true;
        this.d = 1;
        this.b = qhbVar.c().concat("|0");
        if (str != null) {
            jp3[] jp3VarArr = DictationAsr.a;
            boolean[] zArr = {false};
            lp3 lp3Var = null;
            if (!TextUtils.isEmpty(str) && (k0 = DictationAsr.k0(null)) != null) {
                zArr[0] = true;
                boolean startsWith = str.startsWith("-");
                if (startsWith) {
                    str2 = str.substring(1);
                } else {
                    str2 = str;
                }
                String[] split = str2.split(",");
                lp3 o0 = DictationAsr.o0(split[0], k0, true);
                if (o0 != null && (!startsWith || (!"other".equals(split[0]) && !"nospeech".equals(split[0])))) {
                    StringBuilder sb = new StringBuilder((String) o0.c);
                    while (true) {
                        int length = split.length;
                        jp3Var = (jp3) o0.b;
                        if (i >= length) {
                            break;
                        }
                        if (jp3Var.c(split[i])) {
                            if (!("," + ((Object) sb) + ",").contains("," + split[i] + ",")) {
                                sb.append(',');
                                sb.append(split[i]);
                            }
                        }
                        i++;
                    }
                    lp3Var = new lp3(jp3Var, sb.toString(), (List) k0.d, (byte) 0);
                }
            }
            if (zArr[0]) {
                StringBuilder p = ct8.p("Dictation: captions: heard before, ", str, " → ");
                if (lp3Var != null) {
                    obj = lp3Var;
                } else {
                    obj = "no model";
                }
                p.append(obj);
                bg4.b(p.toString());
                if (lp3Var != null) {
                    bm.f3(new fhb(this, lp3Var, (byte) 0));
                    return;
                }
                return;
            }
        }
        if (this.b.equals(K)) {
            bm.f3(new fhb(this, L, (byte) 0));
        } else {
            g(b(d3cVar.get()), 0);
        }
    }

    public static int b(long j) {
        return (int) (Math.max(0L, j) / 30000);
    }

    public static float[] c(defpackage.qhb r39, long r40, long r42, long[] r44, defpackage.shb r45, java.util.concurrent.atomic.AtomicBoolean r46) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.shb.c(qhb, long, long, long[], shb, java.util.concurrent.atomic.AtomicBoolean):float[]");
    }

    public static long h(int[] iArr, int i) {
        return iArr[((i + 1) << 2) + 2] - iArr[(i << 2) + 3];
    }

    public static int k(int i, int i2, float[] fArr) {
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

    public static float q(float[] fArr, float[] fArr2, int i, int i2) {
        return (fArr[i2 + 1] - fArr[i]) - fArr2[i];
    }

    public final void a() {
        if (this.p != null && this.f != null) {
            String str = "1/30000/1500/" + this.f;
            ArrayList arrayList = this.p;
            int size = arrayList.size();
            int i = 0;
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                mhb mhbVar = (mhb) obj;
                if (str.equals(mhbVar.b)) {
                    Integer valueOf = Integer.valueOf(mhbVar.a);
                    TreeMap treeMap = this.r;
                    if (!treeMap.containsKey(valueOf)) {
                        this.k.remove(Integer.valueOf(mhbVar.a));
                        ?? obj2 = new Object();
                        obj2.a = mhbVar.f;
                        obj2.b = mhbVar.g;
                        obj2.c = true;
                        treeMap.put(Integer.valueOf(mhbVar.a), obj2);
                        int i3 = (mhbVar.c > 0L ? 1 : (mhbVar.c == 0L ? 0 : -1));
                        HashMap hashMap = this.s;
                        if (i3 >= 0) {
                            hashMap.put(Integer.valueOf(mhbVar.a), Long.valueOf(mhbVar.c));
                        }
                        if (mhbVar.d >= 0) {
                            hashMap.put(Integer.valueOf(mhbVar.a + 1), Long.valueOf(mhbVar.d));
                        }
                        long j = mhbVar.e;
                        if (j >= 0) {
                            this.t = Math.min(this.t, Math.max(j, 1L));
                        }
                        if (mhbVar.f != null) {
                            this.z = true;
                        }
                        i++;
                    }
                }
            }
            this.p = null;
            if (i > 0) {
                l();
            }
        }
    }

    public final void d(int i, lhb lhbVar) {
        AtomicBoolean atomicBoolean;
        khb khbVar = (khb) this.k.remove(Integer.valueOf(i));
        AtomicBoolean atomicBoolean2 = new AtomicBoolean();
        if (khbVar != null) {
            atomicBoolean = null;
        } else {
            atomicBoolean = atomicBoolean2;
        }
        this.n = atomicBoolean;
        if (this.i) {
            aua auaVar = this.I;
            bm.r(auaVar);
            bm.g3(auaVar, 100L);
        }
        long j = i * 30000;
        new Thread(new ug7(this, khbVar, lhbVar, j, j + 30000, atomicBoolean2, i), "StoryCaptions").start();
    }

    public final float[] e(qhb qhbVar, long j, long j2, long[] jArr, AtomicBoolean atomicBoolean) {
        int i;
        int length;
        int i2;
        long j3 = j2 - j;
        int max = (int) Math.max(1L, Math.min(M, j3 / 5000));
        if (max < 2) {
            return c(qhbVar, j, j2, jArr, this, atomicBoolean);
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
            Thread thread = new Thread(new pu(this, fArr, i5, qhbVar, jArr2, jArr3, atomicBoolean, (byte) 19), "StoryCaptions");
            threadArr[i5] = thread;
            thread.start();
        }
        jArr3[0] = jArr;
        try {
            fArr[0] = c(qhbVar, j, jArr2[1], jArr, this, atomicBoolean);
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
                            return c(qhbVar, j, j2, jArr, this, atomicBoolean);
                        }
                    }
                }
                length = fArr2.length;
                iArr2[i7] = length;
                i2 = iArr[i7];
                if (i2 < 0) {
                }
                return c(qhbVar, j, j2, jArr, this, atomicBoolean);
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
        this.o = null;
        AtomicBoolean atomicBoolean = this.n;
        if (atomicBoolean != null) {
            atomicBoolean.set(true);
        }
        bm.r(this.I);
        this.k.clear();
        o();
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
        d(i, new wv2(this, i, SystemClock.elapsedRealtime(), i2));
    }

    public final boolean i(int i) {
        jhb jhbVar = (jhb) this.r.get(Integer.valueOf(i));
        if ((jhbVar != null && jhbVar.c) || i * 30000 >= this.t) {
            return true;
        }
        return false;
    }

    public final void j() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.shb.j():void");
    }

    public final void l() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.shb.l():void");
    }

    public final void m(rd1 rd1Var, float f, int i) {
        boolean z;
        if (this.D != null && (f != this.E || i != this.F)) {
            z = true;
        } else {
            z = false;
        }
        this.D = rd1Var;
        this.E = f;
        this.F = Math.max(1, i);
        if (z && !this.r.isEmpty()) {
            l();
        }
    }

    public final void n(long j, long j2, nhb nhbVar) {
        this.C = nhbVar;
        if (this.f != null) {
            this.u = j;
            this.v = j2;
            this.x = true;
            this.A = false;
            ArrayList arrayList = this.B;
            if (!arrayList.isEmpty()) {
                nhbVar.a(arrayList);
            }
            j();
        }
    }

    public final void o() {
        this.g++;
        wn1 wn1Var = this.G;
        if (wn1Var != null) {
            wn1Var.run();
            this.G = null;
        }
        AtomicBoolean atomicBoolean = this.n;
        if (atomicBoolean != null && !this.m) {
            atomicBoolean.set(true);
            this.n = null;
        }
        if (!this.m) {
            this.l = -1;
        }
        Iterator it = this.r.values().iterator();
        while (it.hasNext()) {
            if (!((jhb) it.next()).c) {
                it.remove();
            }
        }
        this.y = false;
        this.x = false;
        p();
        this.C = null;
    }

    public final void p() {
        jza jzaVar = this.H;
        if (jzaVar != null) {
            DictationAsr.h0(jzaVar);
            this.H = null;
            nhb nhbVar = this.C;
            if (nhbVar != null) {
                nhbVar.c(0L, 0L, false);
            }
        }
    }

    public shb(File file, long j, long j2, ct0 ct0Var) {
        qq4 qq4Var = new qq4(file.getAbsolutePath(), file, (byte) 27);
        this.a = DesugarCollections.synchronizedSet(new HashSet());
        this.d = -1;
        this.k = new HashMap();
        this.l = -1;
        this.q = true;
        this.r = new TreeMap();
        this.s = new HashMap();
        this.t = Long.MAX_VALUE;
        this.B = new ArrayList();
        this.F = 1;
        this.I = new aua(this, (byte) 7);
        this.i = false;
        this.c = qq4Var;
        this.e = ct0Var;
        this.u = j;
        this.v = j2;
        String str = qq4Var.c() + "|" + j;
        this.b = str;
        if (str.equals(K)) {
            this.f = L;
        } else {
            new Thread(new w40(this, j, j2, qq4Var, (byte) 16), "StoryCaptions").start();
        }
    }
}
