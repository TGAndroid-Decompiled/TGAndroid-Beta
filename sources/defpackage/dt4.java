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
public final class dt4 {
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
    public static final dt4 Z = new dt4(new ct4());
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
    public final wn2 L;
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
    public final dv5 c;
    public final String d;
    public final int e;
    public final int f;
    public final float g;
    public final int h;
    public final int i;
    public final int j;
    public final int k;
    public final String l;
    public final jm7 m;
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
    public final wu3 x;
    public final long y;
    public final boolean z;

    static {
        String str = t7f.a;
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

    public dt4(ct4 ct4Var) {
        boolean z;
        String str;
        boolean z2;
        boolean z3;
        this.a = ct4Var.a;
        String Y = t7f.Y(ct4Var.d);
        this.d = Y;
        if (ct4Var.c.isEmpty() && ct4Var.b != null) {
            this.c = dv5.u(new u56(Y, ct4Var.b));
            this.b = ct4Var.b;
        } else if (!ct4Var.c.isEmpty() && ct4Var.b == null) {
            dv5 dv5Var = ct4Var.c;
            this.c = dv5Var;
            int size = dv5Var.size();
            int i = 0;
            while (true) {
                if (i < size) {
                    Object obj = dv5Var.get(i);
                    i++;
                    u56 u56Var = (u56) obj;
                    if (TextUtils.equals(u56Var.a, Y)) {
                        str = u56Var.b;
                        break;
                    }
                } else {
                    str = ((u56) dv5Var.get(0)).b;
                    break;
                }
            }
            this.b = str;
        } else {
            if (!ct4Var.c.isEmpty() || ct4Var.b != null) {
                for (int i2 = 0; i2 < ct4Var.c.size(); i2++) {
                    if (!((u56) ct4Var.c.get(i2)).b.equals(ct4Var.b)) {
                    }
                }
                z = false;
                evh.q(z);
                this.c = ct4Var.c;
                this.b = ct4Var.b;
            }
            z = true;
            evh.q(z);
            this.c = ct4Var.c;
            this.b = ct4Var.b;
        }
        this.e = ct4Var.e;
        if (ct4Var.h != 0 && (ct4Var.f & 32768) == 0) {
            z2 = false;
        } else {
            z2 = true;
        }
        evh.p("Auxiliary track type must only be set to a value other than AUXILIARY_TRACK_TYPE_UNDEFINED only when ROLE_FLAG_AUXILIARY is set", z2);
        this.f = ct4Var.f;
        this.g = ct4Var.g;
        this.h = ct4Var.h;
        int i3 = ct4Var.i;
        this.i = i3;
        int i4 = ct4Var.j;
        this.j = i4;
        this.k = i4 != -1 ? i4 : i3;
        this.l = ct4Var.k;
        this.m = ct4Var.l;
        this.n = ct4Var.m;
        this.o = ct4Var.n;
        this.p = ct4Var.o;
        this.q = ct4Var.q;
        this.r = ct4Var.p;
        this.s = ct4Var.r;
        this.t = ct4Var.s;
        this.u = ct4Var.t;
        this.v = ct4Var.u;
        List list = ct4Var.v;
        this.w = list == null ? Collections.EMPTY_LIST : list;
        wu3 wu3Var = ct4Var.w;
        this.x = wu3Var;
        this.y = ct4Var.x;
        this.z = ct4Var.y;
        this.A = ct4Var.z;
        this.B = ct4Var.A;
        this.C = ct4Var.B;
        this.D = ct4Var.C;
        this.E = ct4Var.D;
        this.F = ct4Var.E;
        int i5 = ct4Var.F;
        this.G = i5 == -1 ? 0 : i5;
        this.H = ct4Var.G;
        float f = ct4Var.H;
        this.I = f == -1.0f ? 1.0f : f;
        this.J = ct4Var.I;
        this.K = ct4Var.J;
        this.L = ct4Var.K;
        this.M = ct4Var.L;
        int i6 = ct4Var.M;
        this.N = i6;
        int i7 = ct4Var.N;
        this.O = i7;
        if (i6 != -1 && i7 != -1) {
            if (Integer.bitCount(i7) == i6) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (!z3) {
                vce.b(yxh.a("channelCount and channelMask are inconsistent. channelCount=%s, channelMask=%s", Integer.valueOf(i6), Integer.valueOf(i7)));
                throw null;
            }
        }
        this.P = ct4Var.O;
        this.Q = ct4Var.P;
        int i8 = ct4Var.Q;
        this.R = i8 == -1 ? 0 : i8;
        int i9 = ct4Var.R;
        this.S = i9 != -1 ? i9 : 0;
        this.T = ct4Var.S;
        this.U = ct4Var.T;
        this.V = ct4Var.U;
        this.W = ct4Var.V;
        int i10 = ct4Var.W;
        if (i10 == 0 && wu3Var != null) {
            this.X = 1;
        } else {
            this.X = i10;
        }
    }

    public static String d(dt4 dt4Var) {
        float f;
        char c;
        int i;
        String str;
        String str2;
        String str3;
        float f2;
        if (dt4Var == null) {
            return "null";
        }
        int i2 = dt4Var.e;
        dv5 dv5Var = dt4Var.c;
        String str4 = dt4Var.d;
        int i3 = dt4Var.P;
        int i4 = dt4Var.O;
        int i5 = dt4Var.N;
        int i6 = dt4Var.M;
        int i7 = dt4Var.G;
        float f3 = dt4Var.F;
        int i8 = dt4Var.C;
        wn2 wn2Var = dt4Var.L;
        float f4 = dt4Var.I;
        int i9 = dt4Var.E;
        int i10 = dt4Var.D;
        int i11 = dt4Var.B;
        int i12 = dt4Var.A;
        wu3 wu3Var = dt4Var.x;
        String str5 = dt4Var.l;
        float f5 = dt4Var.g;
        int i13 = dt4Var.k;
        String str6 = dt4Var.n;
        String str7 = dt4Var.s;
        int i14 = dt4Var.f;
        gx5 gx5Var = new gx5(String.valueOf(','));
        StringBuilder s = rh4.s("id=");
        s.append(dt4Var.a);
        s.append(", mimeType=");
        s.append(dt4Var.t);
        if (str7 != null) {
            s.append(", container=");
            s.append(str7);
        }
        if (str6 != null) {
            s.append(", primaryGroupId=");
            s.append(str6);
        }
        if (i13 != -1) {
            s.append(", bitrate=");
            s.append(i13);
        }
        float f6 = -1.0f;
        if (f5 != -1.0f) {
            s.append(", selectionPriority=");
            s.append(f5);
        }
        if (str5 != null) {
            s.append(", codecs=");
            s.append(str5);
        }
        if (wu3Var != null) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            int i15 = 0;
            while (i15 < wu3Var.d) {
                UUID uuid = wu3Var.a[i15].b;
                if (uuid.equals(h71.c)) {
                    linkedHashSet.add("cenc");
                } else if (uuid.equals(h71.d)) {
                    linkedHashSet.add("clearkey");
                } else if (uuid.equals(h71.f)) {
                    linkedHashSet.add("playready");
                } else if (uuid.equals(h71.e)) {
                    linkedHashSet.add("widevine");
                } else if (uuid.equals(h71.b)) {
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
            s.append(", drm=[");
            gx5Var.a(s, linkedHashSet.iterator());
            s.append(']');
        } else {
            f = -1.0f;
            c = 0;
        }
        if (i12 != -1 && i11 != -1) {
            s.append(", res=");
            s.append(i12);
            s.append("x");
            s.append(i11);
        }
        if (i10 != -1 && i9 != -1) {
            s.append(", decRes=");
            s.append(i10);
            s.append("x");
            s.append(i9);
        }
        double d = f4;
        if (Math.copySign(d - 1.0d, 1.0d) > 0.001d && d != 1.0d) {
            Double.isNaN(d);
            s.append(", par=");
            Object[] objArr = new Object[1];
            objArr[c] = Float.valueOf(f4);
            String str8 = t7f.a;
            s.append(String.format(Locale.US, "%.3f", objArr));
        }
        if (wn2Var != null) {
            int i16 = wn2Var.f;
            int i17 = wn2Var.e;
            if ((i17 != -1 && i16 != -1) || wn2Var.f()) {
                s.append(", color=");
                if (wn2Var.f()) {
                    String c2 = wn2.c(wn2Var.a);
                    String b = wn2.b(wn2Var.b);
                    String e = wn2.e(wn2Var.c);
                    String str9 = t7f.a;
                    Locale locale = Locale.US;
                    str2 = h50.j(c2, "/", b, "/", e);
                } else {
                    str2 = "NA/NA/NA";
                }
                if (i17 != -1 && i16 != -1) {
                    str3 = rh4.o(i17, i16, "/");
                } else {
                    str3 = "NA/NA";
                }
                s.append(str2 + "/" + str3);
            }
        }
        if (i8 != -1) {
            s.append(", pixelFormat=");
            s.append(i8);
        }
        if (f3 != f) {
            s.append(", fps=");
            s.append(f3);
        }
        if (i7 != 0) {
            s.append(", rotation=");
            s.append(i7);
        }
        if (dt4Var.H) {
            s.append(", mirrorHorizontal");
        }
        if (i6 != -1) {
            s.append(", maxSubLayers=");
            s.append(i6);
        }
        if (i5 != -1) {
            s.append(", channels=");
            s.append(i5);
        }
        if (i4 != -1) {
            s.append(", channel_mask=");
            s.append(i4);
        }
        if (i3 != -1) {
            s.append(", sample_rate=");
            s.append(i3);
        }
        if (str4 != null) {
            s.append(", language=");
            s.append(str4);
        }
        if (!dv5Var.isEmpty()) {
            s.append(", labels=[");
            gx5Var.a(s, zqh.b(dv5Var, new g51((byte) 7)).iterator());
            s.append("]");
        }
        if (i2 != 0) {
            s.append(", selectionFlags=[");
            String str10 = t7f.a;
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
            gx5Var.a(s, arrayList.iterator());
            s.append("]");
        }
        if (i14 != 0) {
            s.append(", roleFlags=[");
            String str11 = t7f.a;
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
            gx5Var.a(s, arrayList2.iterator());
            s.append("]");
        } else {
            i = i14;
        }
        if ((i & 32768) != 0) {
            s.append(", auxiliaryTrackType=");
            int i18 = dt4Var.h;
            String str12 = t7f.a;
            if (i18 != 0) {
                if (i18 != 1) {
                    if (i18 != 2) {
                        if (i18 != 3) {
                            if (i18 == 4) {
                                str = "depth metadata";
                            } else {
                                vce.b("Unsupported auxiliary track type");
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
            s.append(str);
        }
        return s.toString();
    }

    public final ct4 a() {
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

    public final boolean c(dt4 dt4Var) {
        List list = this.w;
        if (list.size() != dt4Var.w.size()) {
            return false;
        }
        for (int i = 0; i < list.size(); i++) {
            if (!Arrays.equals((byte[]) list.get(i), (byte[]) dt4Var.w.get(i))) {
                return false;
            }
        }
        return true;
    }

    public final dt4 e(dt4 dt4Var) {
        dt4 dt4Var2;
        String str;
        dv5 dv5Var;
        String str2;
        wu3 wu3Var;
        int i;
        float f;
        if (this == dt4Var) {
            return this;
        }
        int h = sm7.h(this.t);
        String str3 = dt4Var.a;
        float f2 = dt4Var.g;
        int i2 = dt4Var.V;
        int i3 = dt4Var.W;
        String str4 = dt4Var.b;
        if (str4 == null) {
            str4 = this.b;
        }
        if (!dt4Var.c.isEmpty()) {
            dt4Var2 = dt4Var;
        } else {
            dt4Var2 = this;
        }
        dv5 dv5Var2 = dt4Var2.c;
        if ((h != 3 && h != 1) || (str = dt4Var.d) == null) {
            str = this.d;
        }
        int i4 = this.i;
        if (i4 == -1) {
            i4 = dt4Var.i;
        }
        int i5 = this.j;
        if (i5 == -1) {
            i5 = dt4Var.j;
        }
        String str5 = this.l;
        if (str5 == null) {
            String y = t7f.y(h, dt4Var.l);
            if (t7f.j0(y).length == 1) {
                str5 = y;
            }
        }
        String str6 = this.n;
        if (str6 == null) {
            str6 = dt4Var.n;
        }
        jm7 jm7Var = dt4Var.m;
        jm7 jm7Var2 = this.m;
        if (jm7Var2 != null) {
            jm7Var = jm7Var2.b(jm7Var);
        }
        float f3 = this.F;
        if (f3 == -1.0f) {
            dv5Var = dv5Var2;
            if (h == 2) {
                f3 = dt4Var.F;
            }
        } else {
            dv5Var = dv5Var2;
        }
        int i6 = this.e | dt4Var.e;
        int i7 = this.f | dt4Var.f;
        wu3 wu3Var2 = dt4Var.x;
        ArrayList arrayList = new ArrayList();
        if (wu3Var2 != null) {
            String str7 = wu3Var2.c;
            vu3[] vu3VarArr = wu3Var2.a;
            int length = vu3VarArr.length;
            int i8 = 0;
            while (i8 < length) {
                int i9 = i8;
                vu3 vu3Var = vu3VarArr[i9];
                int i10 = length;
                if (vu3Var.e != null) {
                    arrayList.add(vu3Var);
                }
                i8 = i9 + 1;
                length = i10;
            }
            str2 = str7;
        } else {
            str2 = null;
        }
        wu3 wu3Var3 = this.x;
        if (wu3Var3 != null) {
            if (str2 == null) {
                str2 = wu3Var3.c;
            }
            int size = arrayList.size();
            vu3[] vu3VarArr2 = wu3Var3.a;
            String str8 = str2;
            int length2 = vu3VarArr2.length;
            int i11 = 0;
            while (i11 < length2) {
                int i12 = i11;
                vu3 vu3Var2 = vu3VarArr2[i12];
                int i13 = length2;
                if (vu3Var2.e != null) {
                    UUID uuid = vu3Var2.b;
                    f = f3;
                    int i14 = 0;
                    while (true) {
                        if (i14 < size) {
                            i = size;
                            if (!((vu3) arrayList.get(i14)).b.equals(uuid)) {
                                i14++;
                                size = i;
                            }
                        } else {
                            i = size;
                            arrayList.add(vu3Var2);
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
            wu3Var = null;
        } else {
            wu3Var = new wu3(str2, arrayList);
        }
        ct4 a = a();
        a.a = str3;
        a.b = str4;
        a.c = dv5.q(dv5Var);
        a.d = str;
        a.e = i6;
        a.f = i7;
        a.g = f2;
        a.i = i4;
        a.j = i5;
        a.k = str5;
        a.l = jm7Var;
        a.m = str6;
        a.w = wu3Var;
        a.a(f4);
        a.U = i2;
        a.V = i3;
        return new dt4(a);
    }

    public final boolean equals(Object obj) {
        int i;
        if (this == obj) {
            return true;
        }
        if (obj != null && dt4.class == obj.getClass()) {
            dt4 dt4Var = (dt4) obj;
            int i2 = this.Y;
            if ((i2 == 0 || (i = dt4Var.Y) == 0 || i2 == i) && this.e == dt4Var.e && this.f == dt4Var.f && this.h == dt4Var.h && this.i == dt4Var.i && this.j == dt4Var.j && this.u == dt4Var.u && this.y == dt4Var.y && this.A == dt4Var.A && this.B == dt4Var.B && this.C == dt4Var.C && this.D == dt4Var.D && this.E == dt4Var.E && this.G == dt4Var.G && this.H == dt4Var.H && this.K == dt4Var.K && this.M == dt4Var.M && this.N == dt4Var.N && this.O == dt4Var.O && this.P == dt4Var.P && this.Q == dt4Var.Q && this.R == dt4Var.R && this.S == dt4Var.S && this.T == dt4Var.T && this.V == dt4Var.V && this.W == dt4Var.W && this.X == dt4Var.X && Float.compare(this.F, dt4Var.F) == 0 && Float.compare(this.g, dt4Var.g) == 0 && Float.compare(this.I, dt4Var.I) == 0 && Objects.equals(this.a, dt4Var.a) && Objects.equals(this.b, dt4Var.b) && this.c.equals(dt4Var.c) && Objects.equals(this.l, dt4Var.l) && Objects.equals(this.n, dt4Var.n) && Objects.equals(this.s, dt4Var.s) && Objects.equals(this.t, dt4Var.t) && Objects.equals(this.d, dt4Var.d) && Arrays.equals(this.J, dt4Var.J) && Objects.equals(this.m, dt4Var.m) && Objects.equals(this.L, dt4Var.L) && Objects.equals(this.x, dt4Var.x) && c(dt4Var)) {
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
            jm7 jm7Var = this.m;
            if (jm7Var == null) {
                hashCode5 = 0;
            } else {
                hashCode5 = jm7Var.hashCode();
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
        return emb.k(sb, this.P, "])");
    }
}
