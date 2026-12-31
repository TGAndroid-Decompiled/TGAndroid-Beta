package defpackage;

import android.text.TextUtils;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
public final class qq4 {
    public static final String A0;
    public static final String B0;
    public static final String C0;
    public static final String D0;
    public static final String E0;
    public static final String F0;
    public static final String G0;
    public static final String H0;
    public static final String I0;
    public static final String J0;
    public static final String K0;
    public static final String L0;
    public static final String M0;
    public static final String N0;
    public static final String O0;
    public static final qq4 Z = new qq4(new pq4());
    public static final String a0 = "0";
    public static final String b0 = "1";
    public static final String c0 = "2";
    public static final String d0 = "3";
    public static final String e0 = "4";
    public static final String f0 = "5";
    public static final String g0 = "6";
    public static final String h0 = "7";
    public static final String i0;
    public static final String j0;
    public static final String k0;
    public static final String l0;
    public static final String m0;
    public static final String n0;
    public static final String o0;
    public static final String p0;
    public static final String q0;
    public static final String r0;
    public static final String s0;
    public static final String t0;
    public static final String u0;
    public static final String v0;
    public static final String w0;
    public static final String x0;
    public static final String y0;
    public static final String z0;
    public final int A;
    public final int B;
    public final int C;
    public final int D;
    public final int E;
    public final float F;
    public final int G;
    public final boolean H;
    public final float I;
    public final byte[] J;
    public final int K;
    public final jm2 L;
    public final int M;
    public final int N;
    public final int O;
    public final int P;
    public final int Q;
    public final int R;
    public final int S;
    public final int T;
    public final int U;
    public final int V;
    public final int W;
    public final int X;
    public int Y;
    public final String a;
    public final String b;
    public final vr5 c;
    public final String d;
    public final int e;
    public final int f;
    public final float g;
    public final int h;
    public final int i;
    public final int j;
    public final int k;
    public final String l;
    public final ij7 m;
    public final String n;
    public boolean o;
    public long p;
    public int q;
    public String r;
    public final String s;
    public final String t;
    public final int u;
    public final int v;
    public final List w;
    public final ht3 x;
    public final long y;
    public final boolean z;

    static {
        String str = pjf.a;
        i0 = "9";
        j0 = "a";
        k0 = "b";
        l0 = "c";
        m0 = "d";
        n0 = "e";
        o0 = "f";
        p0 = "g";
        q0 = "h";
        r0 = "i";
        s0 = "j";
        t0 = "k";
        u0 = "l";
        v0 = "m";
        w0 = "n";
        x0 = "o";
        y0 = "p";
        z0 = "q";
        A0 = "r";
        B0 = "s";
        C0 = "t";
        D0 = "u";
        E0 = "v";
        F0 = "w";
        G0 = "x";
        H0 = "y";
        I0 = "z";
        J0 = "10";
        K0 = "11";
        L0 = "12";
        M0 = "13";
        N0 = "14";
        O0 = "15";
    }

    public qq4(pq4 pq4Var) {
        boolean z;
        String str;
        boolean z2;
        boolean z3;
        this.a = pq4Var.a;
        String Y = pjf.Y(pq4Var.d);
        this.d = Y;
        if (pq4Var.c.isEmpty() && pq4Var.b != null) {
            this.c = vr5.u(new k26(Y, pq4Var.b));
            this.b = pq4Var.b;
        } else if (!pq4Var.c.isEmpty() && pq4Var.b == null) {
            vr5 vr5Var = pq4Var.c;
            this.c = vr5Var;
            int size = vr5Var.size();
            int i = 0;
            while (true) {
                if (i < size) {
                    Object obj = vr5Var.get(i);
                    i++;
                    k26 k26Var = (k26) obj;
                    if (TextUtils.equals(k26Var.a, Y)) {
                        str = k26Var.b;
                        break;
                    }
                } else {
                    str = ((k26) vr5Var.get(0)).b;
                    break;
                }
            }
            this.b = str;
        } else {
            if (!pq4Var.c.isEmpty() || pq4Var.b != null) {
                for (int i2 = 0; i2 < pq4Var.c.size(); i2++) {
                    if (!((k26) pq4Var.c.get(i2)).b.equals(pq4Var.b)) {
                    }
                }
                z = false;
                a7i.q(z);
                this.c = pq4Var.c;
                this.b = pq4Var.b;
            }
            z = true;
            a7i.q(z);
            this.c = pq4Var.c;
            this.b = pq4Var.b;
        }
        this.e = pq4Var.e;
        if (pq4Var.h != 0 && (pq4Var.f & 32768) == 0) {
            z2 = false;
        } else {
            z2 = true;
        }
        a7i.p("Auxiliary track type must only be set to a value other than AUXILIARY_TRACK_TYPE_UNDEFINED only when ROLE_FLAG_AUXILIARY is set", z2);
        this.f = pq4Var.f;
        this.g = pq4Var.g;
        this.h = pq4Var.h;
        int i3 = pq4Var.i;
        this.i = i3;
        int i4 = pq4Var.j;
        this.j = i4;
        this.k = i4 != -1 ? i4 : i3;
        this.l = pq4Var.k;
        this.m = pq4Var.l;
        this.n = pq4Var.m;
        this.o = pq4Var.n;
        this.p = pq4Var.o;
        this.q = pq4Var.q;
        this.r = pq4Var.p;
        this.s = pq4Var.r;
        this.t = pq4Var.s;
        this.u = pq4Var.t;
        this.v = pq4Var.u;
        List list = pq4Var.v;
        this.w = list == null ? Collections.EMPTY_LIST : list;
        ht3 ht3Var = pq4Var.w;
        this.x = ht3Var;
        this.y = pq4Var.x;
        this.z = pq4Var.y;
        this.A = pq4Var.z;
        this.B = pq4Var.A;
        this.C = pq4Var.B;
        this.D = pq4Var.C;
        this.E = pq4Var.D;
        this.F = pq4Var.E;
        int i5 = pq4Var.F;
        this.G = i5 == -1 ? 0 : i5;
        this.H = pq4Var.G;
        float f = pq4Var.H;
        this.I = f == -1.0f ? 1.0f : f;
        this.J = pq4Var.I;
        this.K = pq4Var.J;
        this.L = pq4Var.K;
        this.M = pq4Var.L;
        int i6 = pq4Var.M;
        this.N = i6;
        int i7 = pq4Var.N;
        this.O = i7;
        if (i6 != -1 && i7 != -1) {
            if (Integer.bitCount(i7) == i6) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (!z3) {
                une.b(pai.a("channelCount and channelMask are inconsistent. channelCount=%s, channelMask=%s", Integer.valueOf(i6), Integer.valueOf(i7)));
                throw null;
            }
        }
        this.P = pq4Var.O;
        this.Q = pq4Var.P;
        int i8 = pq4Var.Q;
        this.R = i8 == -1 ? 0 : i8;
        int i9 = pq4Var.R;
        this.S = i9 != -1 ? i9 : 0;
        this.T = pq4Var.S;
        this.U = pq4Var.T;
        this.V = pq4Var.U;
        this.W = pq4Var.V;
        int i10 = pq4Var.W;
        if (i10 == 0 && ht3Var != null) {
            this.X = 1;
        } else {
            this.X = i10;
        }
    }

    public static String d(qq4 qq4Var) {
        float f;
        char c;
        int i;
        String str;
        String str2;
        String str3;
        float f2;
        if (qq4Var == null) {
            return "null";
        }
        int i2 = qq4Var.e;
        vr5 vr5Var = qq4Var.c;
        String str4 = qq4Var.d;
        int i3 = qq4Var.P;
        int i4 = qq4Var.O;
        int i5 = qq4Var.N;
        int i6 = qq4Var.M;
        int i7 = qq4Var.G;
        float f3 = qq4Var.F;
        int i8 = qq4Var.C;
        jm2 jm2Var = qq4Var.L;
        float f4 = qq4Var.I;
        int i9 = qq4Var.E;
        int i10 = qq4Var.D;
        int i11 = qq4Var.B;
        int i12 = qq4Var.A;
        ht3 ht3Var = qq4Var.x;
        String str5 = qq4Var.l;
        float f5 = qq4Var.g;
        int i13 = qq4Var.k;
        String str6 = qq4Var.n;
        String str7 = qq4Var.s;
        int i14 = qq4Var.f;
        xt2 xt2Var = new xt2(String.valueOf(','));
        StringBuilder t = of4.t("id=");
        t.append(qq4Var.a);
        t.append(", mimeType=");
        t.append(qq4Var.t);
        if (str7 != null) {
            t.append(", container=");
            t.append(str7);
        }
        if (str6 != null) {
            t.append(", primaryGroupId=");
            t.append(str6);
        }
        if (i13 != -1) {
            t.append(", bitrate=");
            t.append(i13);
        }
        float f6 = -1.0f;
        if (f5 != -1.0f) {
            t.append(", selectionPriority=");
            t.append(f5);
        }
        if (str5 != null) {
            t.append(", codecs=");
            t.append(str5);
        }
        if (ht3Var != null) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            int i15 = 0;
            while (i15 < ht3Var.d) {
                UUID uuid = ht3Var.a[i15].b;
                if (uuid.equals(w61.c)) {
                    linkedHashSet.add("cenc");
                } else if (uuid.equals(w61.d)) {
                    linkedHashSet.add("clearkey");
                } else if (uuid.equals(w61.f)) {
                    linkedHashSet.add("playready");
                } else if (uuid.equals(w61.e)) {
                    linkedHashSet.add("widevine");
                } else if (uuid.equals(w61.b)) {
                    linkedHashSet.add("universal");
                } else {
                    f2 = f6;
                    linkedHashSet.add("unknown (" + uuid + ")");
                    i15++;
                    f6 = f2;
                }
                f2 = f6;
                i15++;
                f6 = f2;
            }
            f = f6;
            c = 0;
            t.append(", drm=[");
            xt2Var.c(t, linkedHashSet.iterator());
            t.append(']');
        } else {
            f = -1.0f;
            c = 0;
        }
        if (i12 != -1 && i11 != -1) {
            t.append(", res=");
            t.append(i12);
            t.append("x");
            t.append(i11);
        }
        if (i10 != -1 && i9 != -1) {
            t.append(", decRes=");
            t.append(i10);
            t.append("x");
            t.append(i9);
        }
        double d = f4;
        if (Math.copySign(d - 1.0d, 1.0d) > 0.001d && d != 1.0d) {
            Double.isNaN(d);
            t.append(", par=");
            Object[] objArr = new Object[1];
            objArr[c] = Float.valueOf(f4);
            String str8 = pjf.a;
            t.append(String.format(Locale.US, "%.3f", objArr));
        }
        if (jm2Var != null) {
            int i16 = jm2Var.f;
            int i17 = jm2Var.e;
            if ((i17 != -1 && i16 != -1) || jm2Var.f()) {
                t.append(", color=");
                if (jm2Var.f()) {
                    String c2 = jm2.c(jm2Var.a);
                    String b = jm2.b(jm2Var.b);
                    String e = jm2.e(jm2Var.c);
                    String str9 = pjf.a;
                    Locale locale = Locale.US;
                    str2 = c50.j(c2, "/", b, "/", e);
                } else {
                    str2 = "NA/NA/NA";
                }
                if (i17 != -1 && i16 != -1) {
                    str3 = of4.p(i17, i16, "/");
                } else {
                    str3 = "NA/NA";
                }
                t.append(str2 + "/" + str3);
            }
        }
        if (i8 != -1) {
            t.append(", pixelFormat=");
            t.append(i8);
        }
        if (f3 != f) {
            t.append(", fps=");
            t.append(f3);
        }
        if (i7 != 0) {
            t.append(", rotation=");
            t.append(i7);
        }
        if (qq4Var.H) {
            t.append(", mirrorHorizontal");
        }
        if (i6 != -1) {
            t.append(", maxSubLayers=");
            t.append(i6);
        }
        if (i5 != -1) {
            t.append(", channels=");
            t.append(i5);
        }
        if (i4 != -1) {
            t.append(", channel_mask=");
            t.append(i4);
        }
        if (i3 != -1) {
            t.append(", sample_rate=");
            t.append(i3);
        }
        if (str4 != null) {
            t.append(", language=");
            t.append(str4);
        }
        if (!vr5Var.isEmpty()) {
            t.append(", labels=[");
            xt2Var.c(t, w2i.b(vr5Var, new v41((byte) 7)).iterator());
            t.append("]");
        }
        if (i2 != 0) {
            t.append(", selectionFlags=[");
            String str10 = pjf.a;
            ArrayList arrayList = new ArrayList();
            if ((i2 & 4) != 0) {
                arrayList.add("auto");
            }
            if ((i2 & 1) != 0) {
                arrayList.add("default");
            }
            if ((i2 & 2) != 0) {
                arrayList.add("forced");
            }
            xt2Var.c(t, arrayList.iterator());
            t.append("]");
        }
        if (i14 != 0) {
            t.append(", roleFlags=[");
            String str11 = pjf.a;
            ArrayList arrayList2 = new ArrayList();
            if ((i14 & 1) != 0) {
                arrayList2.add("main");
            }
            if ((i14 & 2) != 0) {
                arrayList2.add("alt");
            }
            if ((i14 & 4) != 0) {
                arrayList2.add("supplementary");
            }
            if ((i14 & 8) != 0) {
                arrayList2.add("commentary");
            }
            if ((i14 & 16) != 0) {
                arrayList2.add("dub");
            }
            if ((i14 & 32) != 0) {
                arrayList2.add("emergency");
            }
            if ((i14 & 64) != 0) {
                arrayList2.add("caption");
            }
            i = i14;
            if ((i & 128) != 0) {
                arrayList2.add("subtitle");
            }
            if ((i & 256) != 0) {
                arrayList2.add("sign");
            }
            if ((i & 512) != 0) {
                arrayList2.add("describes-video");
            }
            if ((i & 1024) != 0) {
                arrayList2.add("describes-music");
            }
            if ((i & 2048) != 0) {
                arrayList2.add("enhanced-intelligibility");
            }
            if ((i & 4096) != 0) {
                arrayList2.add("transcribes-dialog");
            }
            if ((i & 8192) != 0) {
                arrayList2.add("easy-read");
            }
            if ((i & 16384) != 0) {
                arrayList2.add("trick-play");
            }
            if ((i & 32768) != 0) {
                arrayList2.add("auxiliary");
            }
            xt2Var.c(t, arrayList2.iterator());
            t.append("]");
        } else {
            i = i14;
        }
        if ((i & 32768) != 0) {
            t.append(", auxiliaryTrackType=");
            int i18 = qq4Var.h;
            String str12 = pjf.a;
            if (i18 != 0) {
                if (i18 != 1) {
                    if (i18 != 2) {
                        if (i18 != 3) {
                            if (i18 == 4) {
                                str = "depth metadata";
                            } else {
                                une.b("Unsupported auxiliary track type");
                                return null;
                            }
                        } else {
                            str = "depth-inverse";
                        }
                    } else {
                        str = "depth-linear";
                    }
                } else {
                    str = "original";
                }
            } else {
                str = "undefined";
            }
            t.append(str);
        }
        return t.toString();
    }

    public final pq4 a() {
        ?? obj = new Object();
        obj.a = this.a;
        obj.b = this.b;
        obj.c = this.c;
        obj.d = this.d;
        obj.e = this.e;
        obj.f = this.f;
        obj.g = this.g;
        obj.i = this.i;
        obj.j = this.j;
        obj.k = this.l;
        obj.l = this.m;
        obj.m = this.n;
        obj.r = this.s;
        obj.s = this.t;
        obj.t = this.u;
        obj.u = this.v;
        obj.v = this.w;
        obj.w = this.x;
        obj.x = this.y;
        obj.y = this.z;
        obj.z = this.A;
        obj.A = this.B;
        obj.B = this.C;
        obj.C = this.D;
        obj.D = this.E;
        obj.E = this.F;
        obj.F = this.G;
        obj.G = this.H;
        obj.H = this.I;
        obj.I = this.J;
        obj.J = this.K;
        obj.K = this.L;
        obj.L = this.M;
        obj.M = this.N;
        obj.N = this.O;
        obj.O = this.P;
        obj.P = this.Q;
        obj.Q = this.R;
        obj.R = this.S;
        obj.S = this.T;
        obj.T = this.U;
        obj.U = this.V;
        obj.V = this.W;
        obj.W = this.X;
        obj.n = this.o;
        obj.o = this.p;
        obj.q = this.q;
        obj.p = this.r;
        return obj;
    }

    public final int b() {
        int i;
        int i2 = this.A;
        if (i2 == -1 || (i = this.B) == -1) {
            return -1;
        }
        return i2 * i;
    }

    public final boolean c(qq4 qq4Var) {
        List list = this.w;
        if (list.size() != qq4Var.w.size()) {
            return false;
        }
        for (int i = 0; i < list.size(); i++) {
            if (!Arrays.equals((byte[]) list.get(i), (byte[]) qq4Var.w.get(i))) {
                return false;
            }
        }
        return true;
    }

    public final qq4 e(qq4 qq4Var) {
        qq4 qq4Var2;
        String str;
        vr5 vr5Var;
        String str2;
        ht3 ht3Var;
        int i;
        float f;
        if (this == qq4Var) {
            return this;
        }
        int h = rj7.h(this.t);
        String str3 = qq4Var.a;
        float f2 = qq4Var.g;
        int i2 = qq4Var.V;
        int i3 = qq4Var.W;
        String str4 = qq4Var.b;
        if (str4 == null) {
            str4 = this.b;
        }
        if (!qq4Var.c.isEmpty()) {
            qq4Var2 = qq4Var;
        } else {
            qq4Var2 = this;
        }
        vr5 vr5Var2 = qq4Var2.c;
        if ((h != 3 && h != 1) || (str = qq4Var.d) == null) {
            str = this.d;
        }
        int i4 = this.i;
        if (i4 == -1) {
            i4 = qq4Var.i;
        }
        int i5 = this.j;
        if (i5 == -1) {
            i5 = qq4Var.j;
        }
        String str5 = this.l;
        if (str5 == null) {
            String y = pjf.y(h, qq4Var.l);
            if (pjf.j0(y).length == 1) {
                str5 = y;
            }
        }
        String str6 = this.n;
        if (str6 == null) {
            str6 = qq4Var.n;
        }
        ij7 ij7Var = qq4Var.m;
        ij7 ij7Var2 = this.m;
        if (ij7Var2 != null) {
            ij7Var = ij7Var2.b(ij7Var);
        }
        float f3 = this.F;
        if (f3 == -1.0f) {
            vr5Var = vr5Var2;
            if (h == 2) {
                f3 = qq4Var.F;
            }
        } else {
            vr5Var = vr5Var2;
        }
        int i6 = this.e | qq4Var.e;
        int i7 = this.f | qq4Var.f;
        ht3 ht3Var2 = qq4Var.x;
        ArrayList arrayList = new ArrayList();
        if (ht3Var2 != null) {
            String str7 = ht3Var2.c;
            gt3[] gt3VarArr = ht3Var2.a;
            int length = gt3VarArr.length;
            int i8 = 0;
            while (i8 < length) {
                int i9 = i8;
                gt3 gt3Var = gt3VarArr[i9];
                int i10 = length;
                if (gt3Var.e != null) {
                    arrayList.add(gt3Var);
                }
                i8 = i9 + 1;
                length = i10;
            }
            str2 = str7;
        } else {
            str2 = null;
        }
        ht3 ht3Var3 = this.x;
        if (ht3Var3 != null) {
            if (str2 == null) {
                str2 = ht3Var3.c;
            }
            int size = arrayList.size();
            gt3[] gt3VarArr2 = ht3Var3.a;
            String str8 = str2;
            int length2 = gt3VarArr2.length;
            int i11 = 0;
            while (i11 < length2) {
                int i12 = i11;
                gt3 gt3Var2 = gt3VarArr2[i12];
                int i13 = length2;
                if (gt3Var2.e != null) {
                    UUID uuid = gt3Var2.b;
                    f = f3;
                    int i14 = 0;
                    while (true) {
                        if (i14 < size) {
                            i = size;
                            if (!((gt3) arrayList.get(i14)).b.equals(uuid)) {
                                i14++;
                                size = i;
                            }
                        } else {
                            i = size;
                            arrayList.add(gt3Var2);
                            break;
                        }
                    }
                } else {
                    i = size;
                    f = f3;
                }
                i11 = i12 + 1;
                length2 = i13;
                f3 = f;
                size = i;
            }
            str2 = str8;
        }
        float f4 = f3;
        if (arrayList.isEmpty()) {
            ht3Var = null;
        } else {
            ht3Var = new ht3(str2, arrayList);
        }
        pq4 a = a();
        a.a = str3;
        a.b = str4;
        a.c = vr5.q(vr5Var);
        a.d = str;
        a.e = i6;
        a.f = i7;
        a.g = f2;
        a.i = i4;
        a.j = i5;
        a.k = str5;
        a.l = ij7Var;
        a.m = str6;
        a.w = ht3Var;
        a.a(f4);
        a.U = i2;
        a.V = i3;
        return new qq4(a);
    }

    public final boolean equals(Object obj) {
        int i;
        if (this == obj) {
            return true;
        }
        if (obj != null && qq4.class == obj.getClass()) {
            qq4 qq4Var = (qq4) obj;
            int i2 = this.Y;
            if ((i2 == 0 || (i = qq4Var.Y) == 0 || i2 == i) && this.e == qq4Var.e && this.f == qq4Var.f && this.h == qq4Var.h && this.i == qq4Var.i && this.j == qq4Var.j && this.u == qq4Var.u && this.y == qq4Var.y && this.A == qq4Var.A && this.B == qq4Var.B && this.C == qq4Var.C && this.D == qq4Var.D && this.E == qq4Var.E && this.G == qq4Var.G && this.H == qq4Var.H && this.K == qq4Var.K && this.M == qq4Var.M && this.N == qq4Var.N && this.O == qq4Var.O && this.P == qq4Var.P && this.Q == qq4Var.Q && this.R == qq4Var.R && this.S == qq4Var.S && this.T == qq4Var.T && this.V == qq4Var.V && this.W == qq4Var.W && this.X == qq4Var.X && Float.compare(this.F, qq4Var.F) == 0 && Float.compare(this.g, qq4Var.g) == 0 && Float.compare(this.I, qq4Var.I) == 0 && Objects.equals(this.a, qq4Var.a) && Objects.equals(this.b, qq4Var.b) && this.c.equals(qq4Var.c) && Objects.equals(this.l, qq4Var.l) && Objects.equals(this.n, qq4Var.n) && Objects.equals(this.s, qq4Var.s) && Objects.equals(this.t, qq4Var.t) && Objects.equals(this.d, qq4Var.d) && Arrays.equals(this.J, qq4Var.J) && Objects.equals(this.m, qq4Var.m) && Objects.equals(this.L, qq4Var.L) && Objects.equals(this.x, qq4Var.x) && c(qq4Var)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        int hashCode4;
        int hashCode5;
        int hashCode6;
        int hashCode7;
        int i = this.Y;
        if (i == 0) {
            int i2 = 0;
            String str = this.a;
            if (str == null) {
                hashCode = 0;
            } else {
                hashCode = str.hashCode();
            }
            int i3 = (527 + hashCode) * 31;
            String str2 = this.b;
            if (str2 == null) {
                hashCode2 = 0;
            } else {
                hashCode2 = str2.hashCode();
            }
            int hashCode8 = (this.c.hashCode() + ((i3 + hashCode2) * 31)) * 31;
            String str3 = this.d;
            if (str3 == null) {
                hashCode3 = 0;
            } else {
                hashCode3 = str3.hashCode();
            }
            int floatToIntBits = (((((((Float.floatToIntBits(this.g) + ((((((hashCode8 + hashCode3) * 31) + this.e) * 31) + this.f) * 31)) * 31) + this.h) * 31) + this.i) * 31) + this.j) * 31;
            String str4 = this.l;
            if (str4 == null) {
                hashCode4 = 0;
            } else {
                hashCode4 = str4.hashCode();
            }
            int i4 = (floatToIntBits + hashCode4) * 31;
            ij7 ij7Var = this.m;
            if (ij7Var == null) {
                hashCode5 = 0;
            } else {
                hashCode5 = ij7Var.hashCode();
            }
            int i5 = (i4 + hashCode5) * 961;
            String str5 = this.n;
            if (str5 == null) {
                hashCode6 = 0;
            } else {
                hashCode6 = str5.hashCode();
            }
            int i6 = (i5 + hashCode6) * 31;
            String str6 = this.s;
            if (str6 == null) {
                hashCode7 = 0;
            } else {
                hashCode7 = str6.hashCode();
            }
            int i7 = (i6 + hashCode7) * 31;
            String str7 = this.t;
            if (str7 != null) {
                i2 = str7.hashCode();
            }
            int floatToIntBits2 = ((((((((((((((((((((((((Float.floatToIntBits(this.I) + ((((((Float.floatToIntBits(this.F) + ((((((((((((((((i7 + i2) * 31) + this.u) * 31) + ((int) this.y)) * 31) + this.A) * 31) + this.B) * 31) + this.C) * 31) + this.D) * 31) + this.E) * 31)) * 31) + this.G) * 31) + (this.H ? 1 : 0)) * 31)) * 31) + this.K) * 31) + this.M) * 31) + this.N) * 31) + this.O) * 31) + this.P) * 31) + this.Q) * 31) + this.R) * 31) + this.S) * 31) + this.T) * 31) + this.V) * 31) + this.W) * 31) + this.X;
            this.Y = floatToIntBits2;
            return floatToIntBits2;
        }
        return i;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Format(");
        sb.append(this.a);
        sb.append(", ");
        sb.append(this.b);
        sb.append(", ");
        sb.append(this.s);
        sb.append(", ");
        sb.append(this.t);
        sb.append(", ");
        sb.append(this.l);
        sb.append(", ");
        sb.append(this.k);
        sb.append(", ");
        sb.append(this.d);
        sb.append(", [");
        sb.append(this.A);
        sb.append(", ");
        sb.append(this.B);
        sb.append(", ");
        sb.append(this.F);
        sb.append(", ");
        sb.append(this.L);
        sb.append("], [");
        sb.append(this.N);
        sb.append(", ");
        sb.append(this.O);
        sb.append(", ");
        return loa.l(sb, this.P, "])");
    }
}
