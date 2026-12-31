package defpackage;

import android.net.Uri;
import android.os.SystemClock;
import android.text.TextUtils;
import j$.util.DesugarCollections;
import java.io.Closeable;
import java.io.File;
import java.lang.Character;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.TreeMap;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.Dictation.DictationLid;
import org.telegram.ui.LocalTranslate.LocalTranslate;
public final class qab {
    public static String T;
    public static oh2 U;
    public boolean A;
    public boolean B;
    public boolean C;
    public final ArrayList D;
    public kab E;
    public fd1 F;
    public float G;
    public int H;
    public q8b I;
    public w7b J;
    public final o6a K;
    public String L;
    public boolean M;
    public final HashMap N;
    public zv5 O;
    public int P;
    public boolean Q;
    public long R;
    public final Set a;
    public final String b;
    public final nab c;
    public int d;
    public final Runnable e;
    public oh2 f;
    public go3 g;
    public int h;
    public boolean i;
    public final boolean j;
    public final d82 k;
    public final HashMap l;
    public int m;
    public boolean n;
    public AtomicBoolean o;
    public final AtomicBoolean p;
    public cof q;
    public ArrayList r;
    public boolean s;
    public final TreeMap t;
    public final HashMap u;
    public long v;
    public long w;
    public long x;
    public lab y;
    public boolean z;
    public static final long[] S = {30000, 90000};
    public static final int V = Math.max(1, Math.min(4, Runtime.getRuntime().availableProcessors() / 2));

    public qab(nab nabVar, lab labVar, String str, d82 d82Var, Runnable runnable) {
        Object obj;
        oh2 w0;
        String str2;
        io3 io3Var;
        this.a = DesugarCollections.synchronizedSet(new HashSet());
        this.d = -1;
        this.l = new HashMap();
        this.m = -1;
        this.p = new AtomicBoolean();
        int i = 1;
        this.s = true;
        this.t = new TreeMap();
        this.u = new HashMap();
        this.v = Long.MAX_VALUE;
        this.D = new ArrayList();
        this.H = 1;
        this.K = new o6a(this, (byte) 11);
        this.N = new HashMap();
        this.c = nabVar;
        this.e = runnable;
        this.k = d82Var;
        this.y = labVar;
        this.j = true;
        this.d = 1;
        this.b = nabVar.n().concat("|0");
        if (str != null) {
            io3[] io3VarArr = DictationAsr.a;
            boolean[] zArr = {false};
            oh2 oh2Var = null;
            if (!TextUtils.isEmpty(str) && (w0 = DictationAsr.w0(null)) != null) {
                zArr[0] = true;
                boolean startsWith = str.startsWith("-");
                if (startsWith) {
                    str2 = str.substring(1);
                } else {
                    str2 = str;
                }
                String[] split = str2.split(",");
                oh2 A0 = DictationAsr.A0(split[0], w0, true);
                if (A0 != null && (!startsWith || (!"other".equals(split[0]) && !"nospeech".equals(split[0])))) {
                    StringBuilder sb = new StringBuilder((String) A0.c);
                    while (true) {
                        int length = split.length;
                        io3Var = (io3) A0.b;
                        if (i >= length) {
                            break;
                        }
                        if (io3Var.c(split[i]) && !DictationAsr.K(sb.toString(), split[i])) {
                            sb.append(',');
                            sb.append(split[i]);
                        }
                        i++;
                    }
                    oh2Var = new oh2(io3Var, sb.toString(), (List) w0.d, (byte) 10);
                }
            }
            if (zArr[0]) {
                StringBuilder p = qp8.p("Dictation: captions: heard before, ", str, " → ");
                if (oh2Var != null) {
                    obj = oh2Var;
                } else {
                    obj = "no model";
                }
                p.append(obj);
                qe4.b(p.toString());
                if (oh2Var != null) {
                    pm.h3(new w9b(this, oh2Var, (byte) 0));
                    return;
                }
                return;
            }
        }
        if (this.b.equals(T)) {
            pm.h3(new w9b(this, U, (byte) 0));
        } else {
            g(c(labVar.mo25get()), 0);
        }
    }

    public static float E(float[] fArr, float[] fArr2, int i, int i2) {
        return (fArr[i2 + 1] - fArr[i]) - fArr2[i];
    }

    public static int c(long j) {
        return (int) (Math.max(0L, j) / 30000);
    }

    public static float[] d(nab nabVar, long j, long j2, long[] jArr, qab qabVar, AtomicBoolean atomicBoolean) {
        boolean z;
        long j3;
        long j4 = 600000 + j;
        if (j2 > j) {
            j4 = Math.min(j2, j4);
        }
        fab fabVar = new fab(nabVar, j, j4, qabVar, atomicBoolean);
        try {
            if (fabVar.b != null) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                float[] fArr = new float[480000];
                int i = 0;
                while (i < 9680000) {
                    if (atomicBoolean != null && atomicBoolean.get()) {
                        break;
                    }
                    if (fArr.length - i < 16000) {
                        fArr = Arrays.copyOf(fArr, Math.min(9680000, Math.max(fArr.length << 1, i + 16000)));
                    }
                    int c = fabVar.c(i, Math.min(80000, fArr.length - i), fArr);
                    if (c <= 0) {
                        break;
                    }
                    i += c;
                }
                if ((atomicBoolean == null || !atomicBoolean.get()) && i != 0) {
                    long j5 = fabVar.w;
                    if (j5 >= 0) {
                        j3 = j5 / 1000;
                    } else {
                        j3 = fabVar.x;
                    }
                    jArr[0] = j3;
                    float[] copyOf = Arrays.copyOf(fArr, i);
                    fabVar.close();
                    return copyOf;
                }
            }
            fabVar.close();
            return null;
        } catch (Throwable th) {
            try {
                fabVar.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public static boolean h(CharSequence charSequence) {
        if (charSequence.length() == 0) {
            return false;
        }
        char charAt = charSequence.charAt(charSequence.length() - 1);
        if (charAt != '.' && charAt != '!' && charAt != '?' && charAt != 8230 && charAt != 12290 && charAt != 65281 && charAt != 65311 && charAt != 1748) {
            return false;
        }
        return true;
    }

    public static k49 k(Uri uri) {
        Long B;
        if (uri == null) {
            B = null;
        } else {
            B = Utilities.B(uri.getQueryParameter("size"));
        }
        if (B == null || B.longValue() <= 0) {
            return null;
        }
        return new k49(uri, B, (byte) 12);
    }

    public static long l(int[] iArr, int i) {
        return iArr[((i + 1) << 2) + 2] - iArr[(i << 2) + 3];
    }

    public static int s(int i, int i2, float[] fArr) {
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

    public static String u(gab gabVar, int[] iArr) {
        StringBuilder sb = new StringBuilder();
        sb.append(gabVar.b[(iArr[0] << 2) + 2]);
        sb.append("|");
        String str = gabVar.a;
        int[] iArr2 = gabVar.b;
        sb.append(str.substring(iArr2[iArr[0] << 2], iArr2[(iArr[1] << 2) + 1]));
        return sb.toString();
    }

    public static ArrayList v(gab gabVar) {
        int[] iArr;
        ArrayList arrayList = new ArrayList();
        if (gabVar.a != null && (iArr = gabVar.b) != null) {
            int length = iArr.length / 4;
            int i = 0;
            for (int i2 = 0; i2 < length; i2++) {
                if (i2 != length - 1) {
                    String str = gabVar.a;
                    int i3 = i2 << 2;
                    if (!h(str.subSequence(gabVar.b[i3], Math.min(str.length(), gabVar.b[i3 + 1])))) {
                        int[] iArr2 = gabVar.b;
                        if (iArr2[((i2 + 1) << 2) + 2] - iArr2[i3 + 3] <= 1200 && (i2 - i) + 1 < 40) {
                        }
                    }
                }
                arrayList.add(new int[]{i, i2});
                i = i2 + 1;
            }
        }
        return arrayList;
    }

    public final void A() {
        this.h++;
        this.P++;
        this.Q = false;
        zv5 zv5Var = this.O;
        if (zv5Var != null) {
            zv5Var.run();
            this.O = null;
        }
        q8b q8bVar = this.I;
        if (q8bVar != null) {
            q8bVar.run();
            this.I = null;
        }
        AtomicBoolean atomicBoolean = this.o;
        if (atomicBoolean != null && !this.n) {
            atomicBoolean.set(true);
            this.o = null;
        }
        if (!this.n) {
            this.m = -1;
        }
        Iterator it = this.t.values().iterator();
        while (it.hasNext()) {
            if (!((gab) it.next()).c) {
                it.remove();
            }
        }
        this.A = false;
        this.z = false;
        B();
        this.E = null;
    }

    public final void B() {
        w7b w7bVar = this.J;
        if (w7bVar != null) {
            DictationAsr.t0(w7bVar);
            this.J = null;
            kab kabVar = this.E;
            if (kabVar != null) {
                kabVar.p(0L, 0L, false);
            }
        }
    }

    public final String C() {
        oh2 oh2Var = this.f;
        if (oh2Var == null) {
            return null;
        }
        return LocalTranslate.i(oh2Var.o());
    }

    public final TreeMap D(String str) {
        HashMap hashMap = this.N;
        TreeMap treeMap = (TreeMap) hashMap.get(str);
        if (treeMap == null) {
            TreeMap treeMap2 = new TreeMap();
            hashMap.put(str, treeMap2);
            return treeMap2;
        }
        return treeMap;
    }

    public final void a() {
        if (this.r != null && this.f != null) {
            String p = p();
            ArrayList arrayList = this.r;
            int size = arrayList.size();
            int i = 0;
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                jab jabVar = (jab) obj;
                if (p.equals(jabVar.b)) {
                    if (!jabVar.h) {
                        if (!TextUtils.isEmpty(jabVar.i)) {
                            TreeMap D = D(jabVar.i);
                            if (!D.containsKey(Integer.valueOf(jabVar.a)) || !((pab) D.get(Integer.valueOf(jabVar.a))).d) {
                                pab pabVar = new pab();
                                pabVar.b = jabVar.f;
                                pabVar.c = jabVar.g;
                                pabVar.d = true;
                                D.put(Integer.valueOf(jabVar.a), pabVar);
                                if (jabVar.i.equals(this.L)) {
                                    i++;
                                }
                            }
                        }
                    } else {
                        Integer valueOf = Integer.valueOf(jabVar.a);
                        TreeMap treeMap = this.t;
                        if (!treeMap.containsKey(valueOf)) {
                            this.l.remove(Integer.valueOf(jabVar.a));
                            ?? obj2 = new Object();
                            obj2.a = jabVar.f;
                            obj2.b = jabVar.g;
                            obj2.c = true;
                            treeMap.put(Integer.valueOf(jabVar.a), obj2);
                            int i3 = (jabVar.c > 0L ? 1 : (jabVar.c == 0L ? 0 : -1));
                            HashMap hashMap = this.u;
                            if (i3 >= 0) {
                                hashMap.put(Integer.valueOf(jabVar.a), Long.valueOf(jabVar.c));
                            }
                            if (jabVar.d >= 0) {
                                hashMap.put(Integer.valueOf(jabVar.a + 1), Long.valueOf(jabVar.d));
                            }
                            long j = jabVar.e;
                            if (j >= 0) {
                                this.v = Math.min(this.v, Math.max(j, 1L));
                            }
                            if (jabVar.f != null) {
                                this.B = true;
                            }
                            i++;
                        }
                    }
                }
            }
            this.r = null;
            if (i > 0) {
                t();
            }
            r();
        }
    }

    public final void b(int i, gab gabVar, pab pabVar) {
        String str;
        long j;
        long j2;
        int i2;
        ArrayList arrayList;
        HashMap hashMap;
        StringBuilder sb;
        int i3;
        boolean z = pabVar.d;
        HashMap hashMap2 = pabVar.a;
        if (!z) {
            ArrayList v = v(gabVar);
            StringBuilder sb2 = new StringBuilder();
            ArrayList arrayList2 = new ArrayList();
            int size = v.size();
            int i4 = 0;
            int i5 = 0;
            for (int i6 = 0; i6 < size; i6 = i2) {
                Object obj = v.get(i6);
                i2 = i6 + 1;
                int[] iArr = (int[]) obj;
                String str2 = (String) hashMap2.get(u(gabVar, iArr));
                if (str2 == null) {
                    break;
                }
                int i7 = i5 + 1;
                int[] iArr2 = gabVar.b;
                int i8 = i4;
                long j3 = iArr2[(iArr[i4] << 2) + 2];
                long j4 = iArr2[(iArr[1] << 2) + 3];
                if (str2.isEmpty()) {
                    arrayList = v;
                    hashMap = hashMap2;
                    sb = sb2;
                    i3 = size;
                } else {
                    if (sb2.length() > 0) {
                        sb2.append(' ');
                    }
                    int length = sb2.length();
                    sb2.append(str2);
                    arrayList = v;
                    ArrayList arrayList3 = new ArrayList();
                    hashMap = hashMap2;
                    int length2 = str2.length();
                    sb = sb2;
                    int i9 = i8;
                    while (i9 < length2) {
                        while (i9 < length2) {
                            if (Character.isWhitespace(str2.charAt(i9))) {
                                i9++;
                            } else {
                                int i10 = size;
                                int i11 = i9;
                                while (i9 < length2 && !Character.isWhitespace(str2.charAt(i9))) {
                                    int codePointAt = str2.codePointAt(i9);
                                    int charCount = Character.charCount(codePointAt);
                                    long j5 = j3;
                                    Character.UnicodeBlock of = Character.UnicodeBlock.of(codePointAt);
                                    if ((Character.isIdeographic(codePointAt) || of == Character.UnicodeBlock.HIRAGANA || of == Character.UnicodeBlock.KATAKANA) && i9 > i11) {
                                        arrayList3.add(new int[]{i11, i9});
                                        i11 = i9;
                                    }
                                    i9 += charCount;
                                    Character.UnicodeBlock of2 = Character.UnicodeBlock.of(codePointAt);
                                    if (Character.isIdeographic(codePointAt) || of2 == Character.UnicodeBlock.HIRAGANA || of2 == Character.UnicodeBlock.KATAKANA) {
                                        while (i9 < length2 && !Character.isWhitespace(str2.charAt(i9)) && !Character.isLetterOrDigit(str2.codePointAt(i9))) {
                                            i9 += Character.charCount(str2.codePointAt(i9));
                                        }
                                        arrayList3.add(new int[]{i11, i9});
                                        i11 = i9;
                                    }
                                    j3 = j5;
                                }
                                long j6 = j3;
                                if (i9 > i11) {
                                    arrayList3.add(new int[]{i11, i9});
                                }
                                size = i10;
                                j3 = j6;
                            }
                        }
                        break;
                    }
                    i3 = size;
                    long j7 = j3;
                    int size2 = arrayList3.size();
                    int i12 = i8;
                    int i13 = i12;
                    while (i13 < size2) {
                        Object obj2 = arrayList3.get(i13);
                        i13++;
                        int[] iArr3 = (int[]) obj2;
                        i12 += iArr3[1] - iArr3[i8];
                    }
                    if (i12 > 0) {
                        long j8 = 1;
                        long max = Math.max(1L, j4 - j7);
                        int size3 = arrayList3.size();
                        int i14 = i8;
                        int i15 = i14;
                        while (i15 < size3) {
                            Object obj3 = arrayList3.get(i15);
                            i15++;
                            int[] iArr4 = (int[]) obj3;
                            long j9 = j8;
                            ArrayList arrayList4 = arrayList3;
                            long j10 = i12;
                            long j11 = ((i14 * max) / j10) + j7;
                            int i16 = iArr4[1];
                            int i17 = iArr4[i8];
                            int i18 = (i16 - i17) + i14;
                            int i19 = length + i16;
                            arrayList2.add(new int[]{length + i17, i19, (int) j11, (int) Math.max(j11 + j9, ((i18 * max) / j10) + j7)});
                            i14 = i18;
                            arrayList3 = arrayList4;
                            j8 = j9;
                            size3 = size3;
                            i2 = i2;
                            i12 = i12;
                        }
                    }
                }
                i4 = i8;
                i5 = i7;
                v = arrayList;
                hashMap2 = hashMap;
                sb2 = sb;
                size = i3;
            }
            ArrayList arrayList5 = v;
            HashMap hashMap3 = hashMap2;
            StringBuilder sb3 = sb2;
            int i20 = i4;
            int[] iArr5 = new int[arrayList2.size() << 2];
            int i21 = i20;
            while (i21 < arrayList2.size()) {
                System.arraycopy(arrayList2.get(i21), i20, iArr5, i21 << 2, 4);
                i21++;
                i20 = 0;
            }
            if (i5 > 0) {
                str = sb3.toString();
            } else {
                str = null;
            }
            pabVar.b = str;
            pabVar.c = iArr5;
            if (gabVar.c && i5 == arrayList5.size()) {
                pabVar.d = true;
                hashMap3.clear();
                if (this.q != null && this.L != null) {
                    jab jabVar = new jab();
                    jabVar.a = i;
                    jabVar.b = p();
                    Integer valueOf = Integer.valueOf(i);
                    HashMap hashMap4 = this.u;
                    Long l = (Long) hashMap4.get(valueOf);
                    Long l2 = (Long) hashMap4.get(Integer.valueOf(i + 1));
                    long j12 = -1;
                    if (l != null) {
                        j = l.longValue();
                    } else {
                        j = -1;
                    }
                    jabVar.c = j;
                    if (l2 != null) {
                        j2 = l2.longValue();
                    } else {
                        j2 = -1;
                    }
                    jabVar.d = j2;
                    long j13 = this.v;
                    if (j13 != Long.MAX_VALUE) {
                        j12 = j13;
                    }
                    jabVar.e = j12;
                    jabVar.f = pabVar.b;
                    jabVar.g = pabVar.c;
                    jabVar.h = false;
                    jabVar.i = this.L;
                    cof cofVar = this.q;
                    wi7 wi7Var = cofVar.a;
                    wi7Var.a.b(new tc2(wi7Var, cofVar.b, cofVar.c, jabVar, cofVar.d));
                }
            }
        }
    }

    public final float[] e(nab nabVar, long j, long j2, long[] jArr, AtomicBoolean atomicBoolean) {
        int i;
        int length;
        int i2;
        long j3 = j2 - j;
        int max = (int) Math.max(1L, Math.min(V, j3 / 5000));
        if (max < 2) {
            return d(nabVar, j, j2, jArr, this, atomicBoolean);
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
            Thread thread = new Thread(new cv(this, fArr, i5, nabVar, jArr2, jArr3, atomicBoolean, (byte) 19), "StoryCaptions");
            threadArr[i5] = thread;
            thread.start();
        }
        jArr3[0] = jArr;
        try {
            fArr[0] = d(nabVar, j, jArr2[1], jArr, this, atomicBoolean);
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
                            return d(nabVar, j, j2, jArr, this, atomicBoolean);
                        }
                    }
                }
                length = fArr2.length;
                iArr2[i7] = length;
                i2 = iArr[i7];
                if (i2 < 0) {
                }
                return d(nabVar, j, j2, jArr, this, atomicBoolean);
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
        this.i = true;
        this.q = null;
        AtomicBoolean atomicBoolean = this.o;
        if (atomicBoolean != null) {
            atomicBoolean.set(true);
        }
        this.p.set(true);
        pm.r(this.K);
        this.l.clear();
        A();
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
        AtomicBoolean atomicBoolean;
        this.m = i;
        this.n = true;
        qt2 qt2Var = new qt2(this, i, SystemClock.elapsedRealtime(), i2);
        iab iabVar = (iab) this.l.remove(Integer.valueOf(i));
        AtomicBoolean atomicBoolean2 = new AtomicBoolean();
        if (iabVar != null) {
            atomicBoolean = null;
        } else {
            atomicBoolean = atomicBoolean2;
        }
        this.o = atomicBoolean;
        if (this.j) {
            o6a o6aVar = this.K;
            pm.r(o6aVar);
            pm.i3(o6aVar, 100L);
        }
        long j = i * 30000;
        new Thread(new pd7(this, iabVar, qt2Var, j, 30000 + j, atomicBoolean2, i), "StoryCaptions").start();
    }

    public final long i(long j, long j2) {
        long j3;
        String str;
        int i;
        long j4;
        qab qabVar = this;
        long j5 = Long.MAX_VALUE;
        if (j2 > j) {
            j3 = j2;
        } else {
            j3 = Long.MAX_VALUE;
        }
        long j6 = 300000;
        if (qabVar.c.j()) {
            j5 = j + 300000;
        }
        long min = Math.min(j3, j5);
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j7 = j;
        int i2 = 0;
        while (j7 < min && !qabVar.i) {
            long[] jArr = {j7};
            long j8 = j6;
            str = " ms";
            final float[] d = d(qabVar.c, j7, Math.min(j7 + 3000, min), jArr, qabVar, qabVar.p);
            i = i2 + 1;
            if (d == null) {
                break;
            }
            final int length = d.length;
            int i3 = -1;
            if (DictationLid.c != 0) {
                try {
                    i3 = ((Integer) DictationLid.a.submit(new Callable() {
                        @Override
                        public final Object call() {
                            return DictationLid.f(length, d);
                        }
                    }).get()).intValue();
                } catch (Exception unused) {
                }
            }
            if (i3 < 0) {
                qe4.b("Dictation: captions: no Silero VAD to look for speech with");
                return -2L;
            }
            long j9 = j7;
            if (i3 >= 1000) {
                qe4.b("Dictation: captions: speech at " + jArr[0] + " ms (" + i3 + " ms of it), found by " + i + " probes from " + j + " ms in " + (SystemClock.elapsedRealtime() - elapsedRealtime) + str);
                return jArr[0];
            }
            if (j9 - j < j8) {
                j4 = 15000;
            } else {
                j4 = 45000;
            }
            qabVar = this;
            j6 = j8;
            j7 = j9 + j4;
            i2 = i;
        }
        str = " ms";
        i = i2;
        qe4.b("Dictation: captions: no speech from " + j + " ms, " + i + " probes in " + (SystemClock.elapsedRealtime() - elapsedRealtime) + str);
        return -1L;
    }

    public final void j(int i, float[] fArr, final hab habVar, long j, long[] jArr, long[] jArr2, long j2, AtomicBoolean atomicBoolean, int i2) {
        long j3;
        an1 an1Var;
        kab kabVar;
        HashMap hashMap = this.u;
        this.o = null;
        long j4 = jArr2[0];
        if (j4 != Long.MAX_VALUE) {
            this.v = Math.min(this.v, Math.max(j4, 1L));
        }
        ?? obj = new Object();
        this.t.put(Integer.valueOf(i), obj);
        if (fArr == null && habVar == null) {
            obj.c = true;
            this.A = false;
            if (this.m == i) {
                this.m = -1;
            }
            if (i == 0 && this.v <= 1 && !this.B && (kabVar = this.E) != null) {
                this.z = false;
                kabVar.q();
                return;
            }
            q();
            return;
        }
        hashMap.put(Integer.valueOf(i), Long.valueOf(j));
        if (habVar == null && jArr[0] < this.v) {
            hashMap.put(Integer.valueOf(i + 1), Long.valueOf(jArr[0]));
        }
        if (i == 0) {
            j3 = Long.MIN_VALUE;
        } else {
            j3 = j;
        }
        io3 io3Var = (io3) this.f.b;
        if (this.E != null && this.J == null && !DictationAsr.S(io3Var) && !DictationAsr.N(io3Var)) {
            w7b w7bVar = new w7b(this, io3Var, new long[2], (byte) 3);
            this.J = w7bVar;
            DictationAsr.p(w7bVar);
        }
        w7b w7bVar2 = this.J;
        final x9b x9bVar = new x9b(this, i2, jArr2, obj, jArr, j2, j3, i);
        final oh2 oh2Var = this.f;
        final go3 go3Var = this.g;
        if (habVar != null) {
            io3[] io3VarArr = DictationAsr.a;
            final boolean[] zArr = {false};
            DictationAsr.O0((io3) oh2Var.b, true, new jo3() {
                @Override
                public final void a(boolean z) {
                    boolean[] zArr2 = zArr;
                    hab habVar2 = habVar;
                    x9b x9bVar2 = x9bVar;
                    ArrayList arrayList = r4;
                    oh2 oh2Var2 = oh2Var;
                    go3 go3Var2 = go3Var;
                    io3[] io3VarArr2 = DictationAsr.a;
                    if (zArr2[0]) {
                        if (habVar2 != null) {
                            habVar2.close();
                        }
                    } else if (!z) {
                        if (habVar2 != null) {
                            habVar2.close();
                        }
                        x9bVar2.a(null, null, true);
                    } else {
                        new Thread(new vb7(arrayList, habVar2, oh2Var2, go3Var2, x9bVar2, zArr2, (byte) 10), "DictationAsrFile").start();
                    }
                }
            });
            an1Var = new an1(zArr, (byte) 1);
        } else {
            io3[] io3VarArr2 = DictationAsr.a;
            final ArrayList arrayList = new ArrayList(1);
            if (fArr != null && fArr.length > 0) {
                arrayList.add(fArr);
            }
            final boolean[] zArr2 = {false};
            DictationAsr.O0((io3) oh2Var.b, true, new jo3() {
                @Override
                public final void a(boolean z) {
                    boolean[] zArr22 = zArr2;
                    hab habVar2 = habVar;
                    x9b x9bVar2 = x9bVar;
                    ArrayList arrayList2 = arrayList;
                    oh2 oh2Var2 = oh2Var;
                    go3 go3Var2 = go3Var;
                    io3[] io3VarArr22 = DictationAsr.a;
                    if (zArr22[0]) {
                        if (habVar2 != null) {
                            habVar2.close();
                        }
                    } else if (!z) {
                        if (habVar2 != null) {
                            habVar2.close();
                        }
                        x9bVar2.a(null, null, true);
                    } else {
                        new Thread(new vb7(arrayList2, habVar2, oh2Var2, go3Var2, x9bVar2, zArr22, (byte) 10), "DictationAsrFile").start();
                    }
                }
            });
            an1Var = new an1(zArr2, (byte) 1);
        }
        this.I = new q8b(atomicBoolean, an1Var, (byte) 13);
        if (w7bVar2 != null && w7bVar2 == this.J) {
            w7bVar2.run();
        }
    }

    public final void m(int i, iab iabVar, oh2 oh2Var, String str) {
        if (!this.i && this.f == null) {
            d82 d82Var = this.k;
            if (oh2Var != null) {
                if (str != null) {
                    T = this.b;
                    U = oh2Var;
                }
                this.f = oh2Var;
                a();
                if (iabVar != null && iabVar.a != null && !n(i)) {
                    this.l.put(Integer.valueOf(i), iabVar);
                }
                if (str != null && d82Var != null) {
                    d82Var.a(str);
                }
                Runnable runnable = this.e;
                if (runnable != null) {
                    runnable.run();
                }
            } else if (str != null && d82Var != null) {
                d82Var.a(str);
            }
        }
    }

    public final boolean n(int i) {
        gab gabVar = (gab) this.t.get(Integer.valueOf(i));
        if ((gabVar != null && gabVar.c) || i * 30000 >= this.v) {
            return true;
        }
        return false;
    }

    public final boolean o(long j) {
        if (this.z && !this.i && this.L != null) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            if (elapsedRealtime - this.R >= 250) {
                this.R = elapsedRealtime;
                r();
            }
        }
        if (this.z && !this.i && !n(c(j))) {
            q();
            return true;
        }
        return false;
    }

    public final String p() {
        oh2 oh2Var = this.f;
        StringBuilder sb = new StringBuilder();
        io3 io3Var = (io3) oh2Var.b;
        sb.append(io3Var.a);
        sb.append(":");
        sb.append(io3Var.a((String) oh2Var.c));
        return "1/30000/1500/".concat(sb.toString());
    }

    public final void q() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qab.q():void");
    }

    public final void r() {
        String C;
        long j;
        int i;
        if (this.L != null && !this.Q && !this.i && this.f != null && this.s && (C = C()) != null) {
            TreeMap D = D(this.L);
            lab labVar = this.y;
            if (labVar != null) {
                j = labVar.mo25get();
            } else {
                j = this.w;
            }
            int c = c(j);
            int i2 = this.d;
            if (i2 >= 0) {
                i = i2 + c;
            } else {
                i = Integer.MAX_VALUE;
            }
            ArrayList arrayList = new ArrayList();
            Integer valueOf = Integer.valueOf(c);
            TreeMap treeMap = this.t;
            for (Integer num : treeMap.tailMap(valueOf, true).keySet()) {
                if (num.intValue() > i) {
                    break;
                }
                arrayList.add(num);
            }
            if (this.d < 0) {
                arrayList.addAll(treeMap.headMap(Integer.valueOf(c), false).keySet());
            }
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                Integer num2 = (Integer) obj;
                int intValue = num2.intValue();
                gab gabVar = (gab) treeMap.get(num2);
                if (gabVar != null && gabVar.a != null && gabVar.b != null) {
                    pab pabVar = (pab) D.get(num2);
                    if (pabVar != null) {
                        if (pabVar.d) {
                            continue;
                        }
                    } else {
                        pabVar = new pab();
                        D.put(num2, pabVar);
                    }
                    ArrayList v = v(gabVar);
                    for (int i4 = 0; i4 < v.size() && (gabVar.c || i4 != v.size() - 1); i4++) {
                        String u = u(gabVar, (int[]) v.get(i4));
                        if (!pabVar.a.containsKey(u)) {
                            int[] iArr = (int[]) v.get(i4);
                            String str = gabVar.a;
                            int[] iArr2 = gabVar.b;
                            String substring = str.substring(iArr2[iArr[0] << 2], iArr2[(iArr[1] << 2) + 1]);
                            this.Q = true;
                            int i5 = this.P + 1;
                            this.P = i5;
                            String str2 = this.L;
                            this.O = LocalTranslate.l(C, str2, ye6.n(substring, null, null), this.M, new eab(this, i5, substring, pabVar, u, intValue, str2));
                            return;
                        }
                    }
                    if (gabVar.c) {
                        b(intValue, gabVar, pabVar);
                    }
                }
            }
        }
    }

    public final void t() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qab.t():void");
    }

    public final void w(fd1 fd1Var, float f, int i) {
        boolean z;
        if (this.F != null && (f != this.G || i != this.H)) {
            z = true;
        } else {
            z = false;
        }
        this.F = fd1Var;
        this.G = f;
        this.H = Math.max(1, i);
        if (z && !this.t.isEmpty()) {
            t();
        }
    }

    public final void x(cof cofVar) {
        this.q = cofVar;
        this.s = false;
        qbf qbfVar = new qbf(this, cofVar, SystemClock.elapsedRealtime(), (byte) 9);
        wi7 wi7Var = cofVar.a;
        wi7Var.a.b(new tc2(wi7Var, cofVar.b, cofVar.c, cofVar.d, qbfVar));
    }

    public final void y(String str, boolean z) {
        String str2;
        String i = LocalTranslate.i(str);
        String C = C();
        if (i != null && (C == null || i.equals(C) || !cf6.b(cf6.o(C, i)))) {
            i = null;
        }
        this.M = z;
        if (TextUtils.equals(i, this.L)) {
            return;
        }
        this.P++;
        this.Q = false;
        zv5 zv5Var = this.O;
        if (zv5Var != null) {
            zv5Var.run();
            this.O = null;
        }
        this.L = i;
        if (i != null) {
            str2 = zo6.p("translated ", C, " → ", i);
        } else {
            str2 = "as heard";
        }
        qe4.b("Dictation: captions: ".concat(str2));
        if (this.f != null) {
            t();
        }
        r();
    }

    public final void z(long j, long j2, kab kabVar) {
        this.E = kabVar;
        if (this.f != null) {
            this.w = j;
            this.x = j2;
            this.z = true;
            this.C = false;
            ArrayList arrayList = this.D;
            if (!arrayList.isEmpty()) {
                kabVar.m(arrayList);
            }
            q();
            r();
        }
    }

    public qab(File file, long j, long j2, ct0 ct0Var) {
        xc9 xc9Var = new xc9(file.getAbsolutePath(), file, (byte) 11);
        this.a = DesugarCollections.synchronizedSet(new HashSet());
        this.d = -1;
        this.l = new HashMap();
        this.m = -1;
        this.p = new AtomicBoolean();
        this.s = true;
        this.t = new TreeMap();
        this.u = new HashMap();
        this.v = Long.MAX_VALUE;
        this.D = new ArrayList();
        this.H = 1;
        this.K = new o6a(this, (byte) 11);
        this.N = new HashMap();
        this.j = false;
        this.c = xc9Var;
        this.e = ct0Var;
        this.w = j;
        this.x = j2;
        String str = xc9Var.n() + "|" + j;
        this.b = str;
        if (str.equals(T)) {
            this.f = U;
        } else {
            new Thread(new k50(this, j, j2, xc9Var, (byte) 17), "StoryCaptions").start();
        }
    }
}
