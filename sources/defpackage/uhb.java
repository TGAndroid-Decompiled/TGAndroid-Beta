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
public final class uhb {
    public static String T;
    public static cl2 U;
    public boolean A;
    public boolean B;
    public boolean C;
    public final ArrayList D;
    public ohb E;
    public ud1 F;
    public float G;
    public int H;
    public ufb I;
    public bfb J;
    public final oca K;
    public String L;
    public boolean M;
    public final HashMap N;
    public yy5 O;
    public int P;
    public boolean Q;
    public long R;
    public final Set a;
    public final String b;
    public final rhb c;
    public int d;
    public final Runnable e;
    public cl2 f;
    public wp3 g;
    public int h;
    public boolean i;
    public final boolean j;
    public final k92 k;
    public final HashMap l;
    public int m;
    public boolean n;
    public AtomicBoolean o;
    public final AtomicBoolean p;
    public agf q;
    public ArrayList r;
    public boolean s;
    public final TreeMap t;
    public final HashMap u;
    public long v;
    public long w;
    public long x;
    public phb y;
    public boolean z;
    public static final long[] S = {30000, 90000};
    public static final int V = Math.max(1, Math.min(4, Runtime.getRuntime().availableProcessors() / 2));

    public uhb(rhb rhbVar, phb phbVar, String str, k92 k92Var, Runnable runnable) {
        Object obj;
        cl2 w0;
        String str2;
        yp3 yp3Var;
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
        this.K = new oca(this, (byte) 11);
        this.N = new HashMap();
        this.c = rhbVar;
        this.e = runnable;
        this.k = k92Var;
        this.y = phbVar;
        this.j = true;
        this.d = 1;
        this.b = rhbVar.m().concat("|0");
        if (str != null) {
            yp3[] yp3VarArr = DictationAsr.a;
            boolean[] zArr = {false};
            cl2 cl2Var = null;
            if (!TextUtils.isEmpty(str) && (w0 = DictationAsr.w0(null)) != null) {
                zArr[0] = true;
                boolean startsWith = str.startsWith("-");
                if (startsWith) {
                    str2 = str.substring(1);
                } else {
                    str2 = str;
                }
                String[] split = str2.split(",");
                cl2 A0 = DictationAsr.A0(split[0], w0, true);
                if (A0 != null && (!startsWith || (!"other".equals(split[0]) && !"nospeech".equals(split[0])))) {
                    StringBuilder sb = new StringBuilder((String) A0.c);
                    while (true) {
                        int length = split.length;
                        yp3Var = (yp3) A0.b;
                        if (i >= length) {
                            break;
                        }
                        if (yp3Var.c(split[i]) && !DictationAsr.K(sb.toString(), split[i])) {
                            sb.append(',');
                            sb.append(split[i]);
                        }
                        i++;
                    }
                    cl2Var = new cl2(yp3Var, sb.toString(), (List) w0.d, (byte) 8);
                }
            }
            if (zArr[0]) {
                StringBuilder p = nu8.p("Dictation: captions: heard before, ", str, " → ");
                if (cl2Var != null) {
                    obj = cl2Var;
                } else {
                    obj = "no model";
                }
                p.append(obj);
                ug4.b(p.toString());
                if (cl2Var != null) {
                    nm.h3(new ahb(this, cl2Var, (byte) 0));
                    return;
                }
                return;
            }
        }
        if (this.b.equals(T)) {
            nm.h3(new ahb(this, U, (byte) 0));
        } else {
            g(c(phbVar.mo17get()), 0);
        }
    }

    public static float E(float[] fArr, float[] fArr2, int i, int i2) {
        return (fArr[i2 + 1] - fArr[i]) - fArr2[i];
    }

    public static int c(long j) {
        return (int) (Math.max(0L, j) / 30000);
    }

    public static float[] d(rhb rhbVar, long j, long j2, long[] jArr, uhb uhbVar, AtomicBoolean atomicBoolean) {
        boolean z;
        long j3;
        long j4 = 600000 + j;
        if (j2 > j) {
            j4 = Math.min(j2, j4);
        }
        jhb jhbVar = new jhb(rhbVar, j, j4, uhbVar, atomicBoolean);
        try {
            if (jhbVar.b != null) {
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
                    int c = jhbVar.c(i, Math.min(80000, fArr.length - i), fArr);
                    if (c <= 0) {
                        break;
                    }
                    i += c;
                }
                if ((atomicBoolean == null || !atomicBoolean.get()) && i != 0) {
                    long j5 = jhbVar.w;
                    if (j5 >= 0) {
                        j3 = j5 / 1000;
                    } else {
                        j3 = jhbVar.x;
                    }
                    jArr[0] = j3;
                    float[] copyOf = Arrays.copyOf(fArr, i);
                    jhbVar.close();
                    return copyOf;
                }
            }
            jhbVar.close();
            return null;
        } catch (Throwable th) {
            try {
                jhbVar.close();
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

    public static uk9 k(Uri uri) {
        Long B;
        if (uri == null) {
            B = null;
        } else {
            B = Utilities.B(uri.getQueryParameter("size"));
        }
        if (B == null || B.longValue() <= 0) {
            return null;
        }
        return new uk9(uri, B, false, (byte) 8);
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

    public static String u(khb khbVar, int[] iArr) {
        StringBuilder sb = new StringBuilder();
        sb.append(khbVar.b[(iArr[0] << 2) + 2]);
        sb.append("|");
        String str = khbVar.a;
        int[] iArr2 = khbVar.b;
        sb.append(str.substring(iArr2[iArr[0] << 2], iArr2[(iArr[1] << 2) + 1]));
        return sb.toString();
    }

    public static ArrayList v(khb khbVar) {
        int[] iArr;
        ArrayList arrayList = new ArrayList();
        if (khbVar.a != null && (iArr = khbVar.b) != null) {
            int length = iArr.length / 4;
            int i = 0;
            for (int i2 = 0; i2 < length; i2++) {
                if (i2 != length - 1) {
                    String str = khbVar.a;
                    int i3 = i2 << 2;
                    if (!h(str.subSequence(khbVar.b[i3], Math.min(str.length(), khbVar.b[i3 + 1])))) {
                        int[] iArr2 = khbVar.b;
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
        yy5 yy5Var = this.O;
        if (yy5Var != null) {
            yy5Var.run();
            this.O = null;
        }
        ufb ufbVar = this.I;
        if (ufbVar != null) {
            ufbVar.run();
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
            if (!((khb) it.next()).c) {
                it.remove();
            }
        }
        this.A = false;
        this.z = false;
        B();
        this.E = null;
    }

    public final void B() {
        bfb bfbVar = this.J;
        if (bfbVar != null) {
            DictationAsr.t0(bfbVar);
            this.J = null;
            ohb ohbVar = this.E;
            if (ohbVar != null) {
                ohbVar.p(0L, 0L, false);
            }
        }
    }

    public final String C() {
        cl2 cl2Var = this.f;
        if (cl2Var == null) {
            return null;
        }
        return LocalTranslate.i(cl2Var.o());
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
                nhb nhbVar = (nhb) obj;
                if (p.equals(nhbVar.b)) {
                    if (!nhbVar.h) {
                        if (!TextUtils.isEmpty(nhbVar.i)) {
                            TreeMap D = D(nhbVar.i);
                            if (!D.containsKey(Integer.valueOf(nhbVar.a)) || !((thb) D.get(Integer.valueOf(nhbVar.a))).d) {
                                thb thbVar = new thb();
                                thbVar.b = nhbVar.f;
                                thbVar.c = nhbVar.g;
                                thbVar.d = true;
                                D.put(Integer.valueOf(nhbVar.a), thbVar);
                                if (nhbVar.i.equals(this.L)) {
                                    i++;
                                }
                            }
                        }
                    } else {
                        Integer valueOf = Integer.valueOf(nhbVar.a);
                        TreeMap treeMap = this.t;
                        if (!treeMap.containsKey(valueOf)) {
                            this.l.remove(Integer.valueOf(nhbVar.a));
                            ?? obj2 = new Object();
                            obj2.a = nhbVar.f;
                            obj2.b = nhbVar.g;
                            obj2.c = true;
                            treeMap.put(Integer.valueOf(nhbVar.a), obj2);
                            int i3 = (nhbVar.c > 0L ? 1 : (nhbVar.c == 0L ? 0 : -1));
                            HashMap hashMap = this.u;
                            if (i3 >= 0) {
                                hashMap.put(Integer.valueOf(nhbVar.a), Long.valueOf(nhbVar.c));
                            }
                            if (nhbVar.d >= 0) {
                                hashMap.put(Integer.valueOf(nhbVar.a + 1), Long.valueOf(nhbVar.d));
                            }
                            long j = nhbVar.e;
                            if (j >= 0) {
                                this.v = Math.min(this.v, Math.max(j, 1L));
                            }
                            if (nhbVar.f != null) {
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

    public final void b(int i, khb khbVar, thb thbVar) {
        String str;
        long j;
        long j2;
        int i2;
        ArrayList arrayList;
        HashMap hashMap;
        StringBuilder sb;
        int i3;
        boolean z = thbVar.d;
        HashMap hashMap2 = thbVar.a;
        if (!z) {
            ArrayList v = v(khbVar);
            StringBuilder sb2 = new StringBuilder();
            ArrayList arrayList2 = new ArrayList();
            int size = v.size();
            int i4 = 0;
            int i5 = 0;
            for (int i6 = 0; i6 < size; i6 = i2) {
                Object obj = v.get(i6);
                i2 = i6 + 1;
                int[] iArr = (int[]) obj;
                String str2 = (String) hashMap2.get(u(khbVar, iArr));
                if (str2 == null) {
                    break;
                }
                int i7 = i5 + 1;
                int[] iArr2 = khbVar.b;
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
            thbVar.b = str;
            thbVar.c = iArr5;
            if (khbVar.c && i5 == arrayList5.size()) {
                thbVar.d = true;
                hashMap3.clear();
                if (this.q != null && this.L != null) {
                    nhb nhbVar = new nhb();
                    nhbVar.a = i;
                    nhbVar.b = p();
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
                    nhbVar.c = j;
                    if (l2 != null) {
                        j2 = l2.longValue();
                    } else {
                        j2 = -1;
                    }
                    nhbVar.d = j2;
                    long j13 = this.v;
                    if (j13 != Long.MAX_VALUE) {
                        j12 = j13;
                    }
                    nhbVar.e = j12;
                    nhbVar.f = thbVar.b;
                    nhbVar.g = thbVar.c;
                    nhbVar.h = false;
                    nhbVar.i = this.L;
                    agf agfVar = this.q;
                    cn7 cn7Var = agfVar.a;
                    cn7Var.a.b(new de2(cn7Var, agfVar.b, agfVar.c, nhbVar, agfVar.d));
                }
            }
        }
    }

    public final float[] e(rhb rhbVar, long j, long j2, long[] jArr, AtomicBoolean atomicBoolean) {
        int i;
        int length;
        int i2;
        long j3 = j2 - j;
        int max = (int) Math.max(1L, Math.min(V, j3 / 5000));
        if (max < 2) {
            return d(rhbVar, j, j2, jArr, this, atomicBoolean);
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
            Thread thread = new Thread(new bv(this, fArr, i5, rhbVar, jArr2, jArr3, atomicBoolean, (byte) 19), "StoryCaptions");
            threadArr[i5] = thread;
            thread.start();
        }
        jArr3[0] = jArr;
        try {
            fArr[0] = d(rhbVar, j, jArr2[1], jArr, this, atomicBoolean);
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
                            return d(rhbVar, j, j2, jArr, this, atomicBoolean);
                        }
                    }
                }
                length = fArr2.length;
                iArr2[i7] = length;
                i2 = iArr[i7];
                if (i2 < 0) {
                }
                return d(rhbVar, j, j2, jArr, this, atomicBoolean);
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
        nm.r(this.K);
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
        fv2 fv2Var = new fv2(this, i, SystemClock.elapsedRealtime(), i2);
        mhb mhbVar = (mhb) this.l.remove(Integer.valueOf(i));
        AtomicBoolean atomicBoolean2 = new AtomicBoolean();
        if (mhbVar != null) {
            atomicBoolean = null;
        } else {
            atomicBoolean = atomicBoolean2;
        }
        this.o = atomicBoolean;
        if (this.j) {
            oca ocaVar = this.K;
            nm.r(ocaVar);
            nm.i3(ocaVar, 100L);
        }
        long j = i * 30000;
        new Thread(new uh7(this, mhbVar, fv2Var, j, 30000 + j, atomicBoolean2, i), "StoryCaptions").start();
    }

    public final long i(long j, long j2) {
        long j3;
        String str;
        int i;
        long j4;
        uhb uhbVar = this;
        long j5 = Long.MAX_VALUE;
        if (j2 > j) {
            j3 = j2;
        } else {
            j3 = Long.MAX_VALUE;
        }
        long j6 = 300000;
        if (uhbVar.c.d()) {
            j5 = j + 300000;
        }
        long min = Math.min(j3, j5);
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j7 = j;
        int i2 = 0;
        while (j7 < min && !uhbVar.i) {
            long[] jArr = {j7};
            long j8 = j6;
            str = " ms";
            final float[] d = d(uhbVar.c, j7, Math.min(j7 + 3000, min), jArr, uhbVar, uhbVar.p);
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
                ug4.b("Dictation: captions: no Silero VAD to look for speech with");
                return -2L;
            }
            long j9 = j7;
            if (i3 >= 1000) {
                ug4.b("Dictation: captions: speech at " + jArr[0] + " ms (" + i3 + " ms of it), found by " + i + " probes from " + j + " ms in " + (SystemClock.elapsedRealtime() - elapsedRealtime) + str);
                return jArr[0];
            }
            if (j9 - j < j8) {
                j4 = 15000;
            } else {
                j4 = 45000;
            }
            uhbVar = this;
            j6 = j8;
            j7 = j9 + j4;
            i2 = i;
        }
        str = " ms";
        i = i2;
        ug4.b("Dictation: captions: no speech from " + j + " ms, " + i + " probes in " + (SystemClock.elapsedRealtime() - elapsedRealtime) + str);
        return -1L;
    }

    public final void j(int i, float[] fArr, final lhb lhbVar, long j, long[] jArr, long[] jArr2, long j2, AtomicBoolean atomicBoolean, int i2) {
        long j3;
        zn1 zn1Var;
        ohb ohbVar;
        HashMap hashMap = this.u;
        this.o = null;
        long j4 = jArr2[0];
        if (j4 != Long.MAX_VALUE) {
            this.v = Math.min(this.v, Math.max(j4, 1L));
        }
        ?? obj = new Object();
        this.t.put(Integer.valueOf(i), obj);
        if (fArr == null && lhbVar == null) {
            obj.c = true;
            this.A = false;
            if (this.m == i) {
                this.m = -1;
            }
            if (i == 0 && this.v <= 1 && !this.B && (ohbVar = this.E) != null) {
                this.z = false;
                ohbVar.t();
                return;
            }
            q();
            return;
        }
        hashMap.put(Integer.valueOf(i), Long.valueOf(j));
        if (lhbVar == null && jArr[0] < this.v) {
            hashMap.put(Integer.valueOf(i + 1), Long.valueOf(jArr[0]));
        }
        if (i == 0) {
            j3 = Long.MIN_VALUE;
        } else {
            j3 = j;
        }
        yp3 yp3Var = (yp3) this.f.b;
        if (this.E != null && this.J == null && !DictationAsr.S(yp3Var) && !DictationAsr.N(yp3Var)) {
            bfb bfbVar = new bfb(this, yp3Var, new long[2], (byte) 3);
            this.J = bfbVar;
            DictationAsr.p(bfbVar);
        }
        bfb bfbVar2 = this.J;
        final bhb bhbVar = new bhb(this, i2, jArr2, obj, jArr, j2, j3, i);
        final cl2 cl2Var = this.f;
        final wp3 wp3Var = this.g;
        if (lhbVar != null) {
            yp3[] yp3VarArr = DictationAsr.a;
            final boolean[] zArr = {false};
            DictationAsr.O0((yp3) cl2Var.b, true, new zp3() {
                @Override
                public final void a(boolean z) {
                    boolean[] zArr2 = zArr;
                    lhb lhbVar2 = lhbVar;
                    bhb bhbVar2 = bhbVar;
                    ArrayList arrayList = r4;
                    cl2 cl2Var2 = cl2Var;
                    wp3 wp3Var2 = wp3Var;
                    yp3[] yp3VarArr2 = DictationAsr.a;
                    if (zArr2[0]) {
                        if (lhbVar2 != null) {
                            lhbVar2.close();
                        }
                    } else if (!z) {
                        if (lhbVar2 != null) {
                            lhbVar2.close();
                        }
                        bhbVar2.a(null, null, true);
                    } else {
                        new Thread(new qg7(arrayList, lhbVar2, cl2Var2, wp3Var2, bhbVar2, zArr2, (byte) 10), "DictationAsrFile").start();
                    }
                }
            });
            zn1Var = new zn1(zArr, (byte) 1);
        } else {
            yp3[] yp3VarArr2 = DictationAsr.a;
            final ArrayList arrayList = new ArrayList(1);
            if (fArr != null && fArr.length > 0) {
                arrayList.add(fArr);
            }
            final boolean[] zArr2 = {false};
            DictationAsr.O0((yp3) cl2Var.b, true, new zp3() {
                @Override
                public final void a(boolean z) {
                    boolean[] zArr22 = zArr2;
                    lhb lhbVar2 = lhbVar;
                    bhb bhbVar2 = bhbVar;
                    ArrayList arrayList2 = arrayList;
                    cl2 cl2Var2 = cl2Var;
                    wp3 wp3Var2 = wp3Var;
                    yp3[] yp3VarArr22 = DictationAsr.a;
                    if (zArr22[0]) {
                        if (lhbVar2 != null) {
                            lhbVar2.close();
                        }
                    } else if (!z) {
                        if (lhbVar2 != null) {
                            lhbVar2.close();
                        }
                        bhbVar2.a(null, null, true);
                    } else {
                        new Thread(new qg7(arrayList2, lhbVar2, cl2Var2, wp3Var2, bhbVar2, zArr22, (byte) 10), "DictationAsrFile").start();
                    }
                }
            });
            zn1Var = new zn1(zArr2, (byte) 1);
        }
        this.I = new ufb(atomicBoolean, zn1Var, (byte) 13);
        if (bfbVar2 != null && bfbVar2 == this.J) {
            bfbVar2.run();
        }
    }

    public final void m(int i, mhb mhbVar, cl2 cl2Var, String str) {
        if (!this.i && this.f == null) {
            k92 k92Var = this.k;
            if (cl2Var != null) {
                if (str != null) {
                    T = this.b;
                    U = cl2Var;
                }
                this.f = cl2Var;
                a();
                if (mhbVar != null && mhbVar.a != null && !n(i)) {
                    this.l.put(Integer.valueOf(i), mhbVar);
                }
                if (str != null && k92Var != null) {
                    k92Var.a(str);
                }
                Runnable runnable = this.e;
                if (runnable != null) {
                    runnable.run();
                }
            } else if (str != null && k92Var != null) {
                k92Var.a(str);
            }
        }
    }

    public final boolean n(int i) {
        khb khbVar = (khb) this.t.get(Integer.valueOf(i));
        if ((khbVar != null && khbVar.c) || i * 30000 >= this.v) {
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
        cl2 cl2Var = this.f;
        StringBuilder sb = new StringBuilder();
        yp3 yp3Var = (yp3) cl2Var.b;
        sb.append(yp3Var.a);
        sb.append(":");
        sb.append(yp3Var.a((String) cl2Var.c));
        return "1/30000/1500/".concat(sb.toString());
    }

    public final void q() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uhb.q():void");
    }

    public final void r() {
        String C;
        long j;
        int i;
        if (this.L != null && !this.Q && !this.i && this.f != null && this.s && (C = C()) != null) {
            TreeMap D = D(this.L);
            phb phbVar = this.y;
            if (phbVar != null) {
                j = phbVar.mo17get();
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
                khb khbVar = (khb) treeMap.get(num2);
                if (khbVar != null && khbVar.a != null && khbVar.b != null) {
                    thb thbVar = (thb) D.get(num2);
                    if (thbVar != null) {
                        if (thbVar.d) {
                            continue;
                        }
                    } else {
                        thbVar = new thb();
                        D.put(num2, thbVar);
                    }
                    ArrayList v = v(khbVar);
                    for (int i4 = 0; i4 < v.size() && (khbVar.c || i4 != v.size() - 1); i4++) {
                        String u = u(khbVar, (int[]) v.get(i4));
                        if (!thbVar.a.containsKey(u)) {
                            int[] iArr = (int[]) v.get(i4);
                            String str = khbVar.a;
                            int[] iArr2 = khbVar.b;
                            String substring = str.substring(iArr2[iArr[0] << 2], iArr2[(iArr[1] << 2) + 1]);
                            this.Q = true;
                            int i5 = this.P + 1;
                            this.P = i5;
                            String str2 = this.L;
                            this.O = LocalTranslate.l(C, str2, mi6.n(substring, null, null), this.M, new ihb(this, i5, substring, thbVar, u, intValue, str2));
                            return;
                        }
                    }
                    if (khbVar.c) {
                        b(intValue, khbVar, thbVar);
                    }
                }
            }
        }
    }

    public final void t() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uhb.t():void");
    }

    public final void w(ud1 ud1Var, float f, int i) {
        boolean z;
        if (this.F != null && (f != this.G || i != this.H)) {
            z = true;
        } else {
            z = false;
        }
        this.F = ud1Var;
        this.G = f;
        this.H = Math.max(1, i);
        if (z && !this.t.isEmpty()) {
            t();
        }
    }

    public final void x(agf agfVar) {
        this.q = agfVar;
        this.s = false;
        i3f i3fVar = new i3f(this, agfVar, SystemClock.elapsedRealtime(), (byte) 9);
        cn7 cn7Var = agfVar.a;
        cn7Var.a.b(new de2(cn7Var, agfVar.b, agfVar.c, agfVar.d, i3fVar));
    }

    public final void y(String str, boolean z) {
        String str2;
        String i = LocalTranslate.i(str);
        String C = C();
        if (i != null && (C == null || i.equals(C) || !qi6.b(qi6.o(C, i)))) {
            i = null;
        }
        this.M = z;
        if (TextUtils.equals(i, this.L)) {
            return;
        }
        this.P++;
        this.Q = false;
        yy5 yy5Var = this.O;
        if (yy5Var != null) {
            yy5Var.run();
            this.O = null;
        }
        this.L = i;
        if (i != null) {
            str2 = zt6.p("translated ", C, " → ", i);
        } else {
            str2 = "as heard";
        }
        ug4.b("Dictation: captions: ".concat(str2));
        if (this.f != null) {
            t();
        }
        r();
    }

    public final void z(long j, long j2, ohb ohbVar) {
        this.E = ohbVar;
        if (this.f != null) {
            this.w = j;
            this.x = j2;
            this.z = true;
            this.C = false;
            ArrayList arrayList = this.D;
            if (!arrayList.isEmpty()) {
                ohbVar.o(arrayList);
            }
            q();
            r();
        }
    }

    public uhb(File file, long j, long j2, nt0 nt0Var) {
        ul9 ul9Var = new ul9(file.getAbsolutePath(), file, false, (byte) 7);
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
        this.K = new oca(this, (byte) 11);
        this.N = new HashMap();
        this.j = false;
        this.c = ul9Var;
        this.e = nt0Var;
        this.w = j;
        this.x = j2;
        String str = ul9Var.m() + "|" + j;
        this.b = str;
        if (str.equals(T)) {
            this.f = U;
        } else {
            new Thread(new p50(this, j, j2, ul9Var, (byte) 17), "StoryCaptions").start();
        }
    }
}
