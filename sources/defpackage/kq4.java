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
public final class kq4 {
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
    public static final kq4 Z = new kq4(new jq4());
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
    public final en2 L;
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
    public final pr5 c;
    public final String d;
    public final int e;
    public final int f;
    public final float g;
    public final int h;
    public final int i;
    public final int j;
    public final int k;
    public final String l;
    public final gj7 m;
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
    public final ps3 x;
    public final long y;
    public final boolean z;

    static {
        String str = jhc.a;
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

    public kq4(jq4 jq4Var) {
        boolean z;
        String str;
        boolean z2;
        boolean z3;
        this.a = jq4Var.a;
        String U = jhc.U(jq4Var.d);
        this.d = U;
        if (jq4Var.c.isEmpty() && jq4Var.b != null) {
            this.c = pr5.u(new a26(U, jq4Var.b));
            this.b = jq4Var.b;
        } else if (!jq4Var.c.isEmpty() && jq4Var.b == null) {
            pr5 pr5Var = jq4Var.c;
            this.c = pr5Var;
            int size = pr5Var.size();
            int i = 0;
            while (true) {
                if (i < size) {
                    Object obj = pr5Var.get(i);
                    i++;
                    a26 a26Var = (a26) obj;
                    if (TextUtils.equals(a26Var.a, U)) {
                        str = a26Var.b;
                        break;
                    }
                } else {
                    str = ((a26) pr5Var.get(0)).b;
                    break;
                }
            }
            this.b = str;
        } else {
            if (!jq4Var.c.isEmpty() || jq4Var.b != null) {
                for (int i2 = 0; i2 < jq4Var.c.size(); i2++) {
                    if (!((a26) jq4Var.c.get(i2)).b.equals(jq4Var.b)) {
                    }
                }
                z = false;
                x1f.p(z);
                this.c = jq4Var.c;
                this.b = jq4Var.b;
            }
            z = true;
            x1f.p(z);
            this.c = jq4Var.c;
            this.b = jq4Var.b;
        }
        this.e = jq4Var.e;
        if (jq4Var.h != 0 && (jq4Var.f & 32768) == 0) {
            z2 = false;
        } else {
            z2 = true;
        }
        x1f.o("Auxiliary track type must only be set to a value other than AUXILIARY_TRACK_TYPE_UNDEFINED only when ROLE_FLAG_AUXILIARY is set", z2);
        this.f = jq4Var.f;
        this.g = jq4Var.g;
        this.h = jq4Var.h;
        int i3 = jq4Var.i;
        this.i = i3;
        int i4 = jq4Var.j;
        this.j = i4;
        this.k = i4 != -1 ? i4 : i3;
        this.l = jq4Var.k;
        this.m = jq4Var.l;
        this.n = jq4Var.m;
        this.o = jq4Var.n;
        this.p = jq4Var.o;
        this.q = jq4Var.q;
        this.r = jq4Var.p;
        this.s = jq4Var.r;
        this.t = jq4Var.s;
        this.u = jq4Var.t;
        this.v = jq4Var.u;
        List list = jq4Var.v;
        this.w = list == null ? Collections.EMPTY_LIST : list;
        ps3 ps3Var = jq4Var.w;
        this.x = ps3Var;
        this.y = jq4Var.x;
        this.z = jq4Var.y;
        this.A = jq4Var.z;
        this.B = jq4Var.A;
        this.C = jq4Var.B;
        this.D = jq4Var.C;
        this.E = jq4Var.D;
        this.F = jq4Var.E;
        int i5 = jq4Var.F;
        this.G = i5 == -1 ? 0 : i5;
        this.H = jq4Var.G;
        float f = jq4Var.H;
        this.I = f == -1.0f ? 1.0f : f;
        this.J = jq4Var.I;
        this.K = jq4Var.J;
        this.L = jq4Var.K;
        this.M = jq4Var.L;
        int i6 = jq4Var.M;
        this.N = i6;
        int i7 = jq4Var.N;
        this.O = i7;
        if (i6 != -1 && i7 != -1) {
            if (Integer.bitCount(i7) == i6) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (!z3) {
                qmb.g(b5f.a("channelCount and channelMask are inconsistent. channelCount=%s, channelMask=%s", Integer.valueOf(i6), Integer.valueOf(i7)));
                throw null;
            }
        }
        this.P = jq4Var.O;
        this.Q = jq4Var.P;
        int i8 = jq4Var.Q;
        this.R = i8 == -1 ? 0 : i8;
        int i9 = jq4Var.R;
        this.S = i9 != -1 ? i9 : 0;
        this.T = jq4Var.S;
        this.U = jq4Var.T;
        this.V = jq4Var.U;
        this.W = jq4Var.V;
        int i10 = jq4Var.W;
        if (i10 == 0 && ps3Var != null) {
            this.X = 1;
        } else {
            this.X = i10;
        }
    }

    public static String c(kq4 kq4Var) {
        float f;
        char c;
        int i;
        String str;
        String str2;
        String str3;
        float f2;
        if (kq4Var == null) {
            return "null";
        }
        int i2 = kq4Var.e;
        pr5 pr5Var = kq4Var.c;
        String str4 = kq4Var.d;
        int i3 = kq4Var.P;
        int i4 = kq4Var.O;
        int i5 = kq4Var.N;
        int i6 = kq4Var.M;
        int i7 = kq4Var.G;
        float f3 = kq4Var.F;
        int i8 = kq4Var.C;
        en2 en2Var = kq4Var.L;
        float f4 = kq4Var.I;
        int i9 = kq4Var.E;
        int i10 = kq4Var.D;
        int i11 = kq4Var.B;
        int i12 = kq4Var.A;
        ps3 ps3Var = kq4Var.x;
        String str5 = kq4Var.l;
        float f5 = kq4Var.g;
        int i13 = kq4Var.k;
        String str6 = kq4Var.n;
        String str7 = kq4Var.s;
        int i14 = kq4Var.f;
        yd3 yd3Var = new yd3(String.valueOf(','), (byte) 1);
        StringBuilder s = of4.s("id=");
        s.append(kq4Var.a);
        s.append(", mimeType=");
        s.append(kq4Var.t);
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
        if (ps3Var != null) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            int i15 = 0;
            while (i15 < ps3Var.d) {
                UUID uuid = ps3Var.a[i15].b;
                if (uuid.equals(a61.c)) {
                    linkedHashSet.add("cenc");
                } else if (uuid.equals(a61.d)) {
                    linkedHashSet.add("clearkey");
                } else if (uuid.equals(a61.f)) {
                    linkedHashSet.add("playready");
                } else if (uuid.equals(a61.e)) {
                    linkedHashSet.add("widevine");
                } else if (uuid.equals(a61.b)) {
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
            yd3Var.a(s, linkedHashSet.iterator());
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
            String str8 = jhc.a;
            s.append(String.format(Locale.US, "%.3f", objArr));
        }
        if (en2Var != null) {
            int i16 = en2Var.f;
            int i17 = en2Var.e;
            if ((i17 != -1 && i16 != -1) || en2Var.d()) {
                s.append(", color=");
                if (en2Var.d()) {
                    String b = en2.b(en2Var.a);
                    String a = en2.a(en2Var.b);
                    String c2 = en2.c(en2Var.c);
                    String str9 = jhc.a;
                    Locale locale = Locale.US;
                    str2 = m00.j(b, "/", a, "/", c2);
                } else {
                    str2 = "NA/NA/NA";
                }
                if (i17 != -1 && i16 != -1) {
                    str3 = of4.n(i17, i16, "/");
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
        if (kq4Var.H) {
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
        if (!pr5Var.isEmpty()) {
            s.append(", labels=[");
            yd3Var.a(s, lye.b(pr5Var, new b41((byte) 7)).iterator());
            s.append("]");
        }
        if (i2 != 0) {
            s.append(", selectionFlags=[");
            String str10 = jhc.a;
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
            yd3Var.a(s, arrayList.iterator());
            s.append("]");
        }
        if (i14 != 0) {
            s.append(", roleFlags=[");
            String str11 = jhc.a;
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
            yd3Var.a(s, arrayList2.iterator());
            s.append("]");
        } else {
            i = i14;
        }
        if ((i & 32768) != 0) {
            s.append(", auxiliaryTrackType=");
            int i18 = kq4Var.h;
            String str12 = jhc.a;
            if (i18 != 0) {
                if (i18 != 1) {
                    if (i18 != 2) {
                        if (i18 != 3) {
                            if (i18 == 4) {
                                str = "depth metadata";
                            } else {
                                qmb.g("Unsupported auxiliary track type");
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

    public final jq4 a() {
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

    public final boolean b(kq4 kq4Var) {
        List list = this.w;
        if (list.size() != kq4Var.w.size()) {
            return false;
        }
        for (int i = 0; i < list.size(); i++) {
            if (!Arrays.equals((byte[]) list.get(i), (byte[]) kq4Var.w.get(i))) {
                return false;
            }
        }
        return true;
    }

    public final kq4 d(kq4 kq4Var) {
        kq4 kq4Var2;
        String str;
        pr5 pr5Var;
        String str2;
        ps3 ps3Var;
        int i;
        float f;
        if (this == kq4Var) {
            return this;
        }
        int h = pj7.h(this.t);
        String str3 = kq4Var.a;
        float f2 = kq4Var.g;
        int i2 = kq4Var.V;
        int i3 = kq4Var.W;
        String str4 = kq4Var.b;
        if (str4 == null) {
            str4 = this.b;
        }
        if (!kq4Var.c.isEmpty()) {
            kq4Var2 = kq4Var;
        } else {
            kq4Var2 = this;
        }
        pr5 pr5Var2 = kq4Var2.c;
        if ((h != 3 && h != 1) || (str = kq4Var.d) == null) {
            str = this.d;
        }
        int i4 = this.i;
        if (i4 == -1) {
            i4 = kq4Var.i;
        }
        int i5 = this.j;
        if (i5 == -1) {
            i5 = kq4Var.j;
        }
        String str5 = this.l;
        if (str5 == null) {
            String w = jhc.w(h, kq4Var.l);
            if (jhc.e0(w).length == 1) {
                str5 = w;
            }
        }
        String str6 = this.n;
        if (str6 == null) {
            str6 = kq4Var.n;
        }
        gj7 gj7Var = kq4Var.m;
        gj7 gj7Var2 = this.m;
        if (gj7Var2 != null) {
            gj7Var = gj7Var2.b(gj7Var);
        }
        float f3 = this.F;
        if (f3 == -1.0f) {
            pr5Var = pr5Var2;
            if (h == 2) {
                f3 = kq4Var.F;
            }
        } else {
            pr5Var = pr5Var2;
        }
        int i6 = this.e | kq4Var.e;
        int i7 = this.f | kq4Var.f;
        ps3 ps3Var2 = kq4Var.x;
        ArrayList arrayList = new ArrayList();
        if (ps3Var2 != null) {
            String str7 = ps3Var2.c;
            os3[] os3VarArr = ps3Var2.a;
            int length = os3VarArr.length;
            int i8 = 0;
            while (i8 < length) {
                int i9 = i8;
                os3 os3Var = os3VarArr[i9];
                int i10 = length;
                if (os3Var.e != null) {
                    arrayList.add(os3Var);
                }
                i8 = i9 + 1;
                length = i10;
            }
            str2 = str7;
        } else {
            str2 = null;
        }
        ps3 ps3Var3 = this.x;
        if (ps3Var3 != null) {
            if (str2 == null) {
                str2 = ps3Var3.c;
            }
            int size = arrayList.size();
            os3[] os3VarArr2 = ps3Var3.a;
            String str8 = str2;
            int length2 = os3VarArr2.length;
            int i11 = 0;
            while (i11 < length2) {
                int i12 = i11;
                os3 os3Var2 = os3VarArr2[i12];
                int i13 = length2;
                if (os3Var2.e != null) {
                    UUID uuid = os3Var2.b;
                    f = f3;
                    int i14 = 0;
                    while (true) {
                        if (i14 < size) {
                            i = size;
                            if (!((os3) arrayList.get(i14)).b.equals(uuid)) {
                                i14++;
                                size = i;
                            }
                        } else {
                            i = size;
                            arrayList.add(os3Var2);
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
            ps3Var = null;
        } else {
            ps3Var = new ps3(str2, arrayList);
        }
        jq4 a = a();
        a.a = str3;
        a.b = str4;
        a.c = pr5.q(pr5Var);
        a.d = str;
        a.e = i6;
        a.f = i7;
        a.g = f2;
        a.i = i4;
        a.j = i5;
        a.k = str5;
        a.l = gj7Var;
        a.m = str6;
        a.w = ps3Var;
        a.a(f4);
        a.U = i2;
        a.V = i3;
        return new kq4(a);
    }

    public final boolean equals(Object obj) {
        int i;
        if (this == obj) {
            return true;
        }
        if (obj != null && kq4.class == obj.getClass()) {
            kq4 kq4Var = (kq4) obj;
            int i2 = this.Y;
            if ((i2 == 0 || (i = kq4Var.Y) == 0 || i2 == i) && this.e == kq4Var.e && this.f == kq4Var.f && this.h == kq4Var.h && this.i == kq4Var.i && this.j == kq4Var.j && this.u == kq4Var.u && this.y == kq4Var.y && this.A == kq4Var.A && this.B == kq4Var.B && this.C == kq4Var.C && this.D == kq4Var.D && this.E == kq4Var.E && this.G == kq4Var.G && this.H == kq4Var.H && this.K == kq4Var.K && this.M == kq4Var.M && this.N == kq4Var.N && this.O == kq4Var.O && this.P == kq4Var.P && this.Q == kq4Var.Q && this.R == kq4Var.R && this.S == kq4Var.S && this.T == kq4Var.T && this.V == kq4Var.V && this.W == kq4Var.W && this.X == kq4Var.X && Float.compare(this.F, kq4Var.F) == 0 && Float.compare(this.g, kq4Var.g) == 0 && Float.compare(this.I, kq4Var.I) == 0 && Objects.equals(this.a, kq4Var.a) && Objects.equals(this.b, kq4Var.b) && this.c.equals(kq4Var.c) && Objects.equals(this.l, kq4Var.l) && Objects.equals(this.n, kq4Var.n) && Objects.equals(this.s, kq4Var.s) && Objects.equals(this.t, kq4Var.t) && Objects.equals(this.d, kq4Var.d) && Arrays.equals(this.J, kq4Var.J) && Objects.equals(this.m, kq4Var.m) && Objects.equals(this.L, kq4Var.L) && Objects.equals(this.x, kq4Var.x) && b(kq4Var)) {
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
            gj7 gj7Var = this.m;
            if (gj7Var == null) {
                hashCode5 = 0;
            } else {
                hashCode5 = gj7Var.hashCode();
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
        return mm9.k(sb, this.P, "])");
    }
}
