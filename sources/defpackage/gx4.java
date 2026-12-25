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
public final class gx4 {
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
    public static final gx4 Z = new gx4(new fx4());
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
    public final rq2 L;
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
    public final x06 c;
    public final String d;
    public final int e;
    public final int f;
    public final float g;
    public final int h;
    public final int i;
    public final int j;
    public final int k;
    public final String l;
    public final ct7 m;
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
    public final by3 x;
    public final long y;
    public final boolean z;

    static {
        String str = swc.a;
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

    public gx4(fx4 fx4Var) {
        boolean z;
        String str;
        boolean z2;
        boolean z3;
        this.a = fx4Var.a;
        String Y = swc.Y(fx4Var.d);
        this.d = Y;
        if (fx4Var.c.isEmpty() && fx4Var.b != null) {
            this.c = x06.u(new xb6(Y, fx4Var.b));
            this.b = fx4Var.b;
        } else if (!fx4Var.c.isEmpty() && fx4Var.b == null) {
            x06 x06Var = fx4Var.c;
            this.c = x06Var;
            int size = x06Var.size();
            int i = 0;
            while (true) {
                if (i < size) {
                    Object obj = x06Var.get(i);
                    i++;
                    xb6 xb6Var = (xb6) obj;
                    if (TextUtils.equals(xb6Var.a, Y)) {
                        str = xb6Var.b;
                        break;
                    }
                } else {
                    str = ((xb6) x06Var.get(0)).b;
                    break;
                }
            }
            this.b = str;
        } else {
            if (!fx4Var.c.isEmpty() || fx4Var.b != null) {
                for (int i2 = 0; i2 < fx4Var.c.size(); i2++) {
                    if (!((xb6) fx4Var.c.get(i2)).b.equals(fx4Var.b)) {
                    }
                }
                z = false;
                tjf.q(z);
                this.c = fx4Var.c;
                this.b = fx4Var.b;
            }
            z = true;
            tjf.q(z);
            this.c = fx4Var.c;
            this.b = fx4Var.b;
        }
        this.e = fx4Var.e;
        if (fx4Var.h != 0 && (fx4Var.f & 32768) == 0) {
            z2 = false;
        } else {
            z2 = true;
        }
        tjf.p("Auxiliary track type must only be set to a value other than AUXILIARY_TRACK_TYPE_UNDEFINED only when ROLE_FLAG_AUXILIARY is set", z2);
        this.f = fx4Var.f;
        this.g = fx4Var.g;
        this.h = fx4Var.h;
        int i3 = fx4Var.i;
        this.i = i3;
        int i4 = fx4Var.j;
        this.j = i4;
        this.k = i4 != -1 ? i4 : i3;
        this.l = fx4Var.k;
        this.m = fx4Var.l;
        this.n = fx4Var.m;
        this.o = fx4Var.n;
        this.p = fx4Var.o;
        this.q = fx4Var.q;
        this.r = fx4Var.p;
        this.s = fx4Var.r;
        this.t = fx4Var.s;
        this.u = fx4Var.t;
        this.v = fx4Var.u;
        List list = fx4Var.v;
        this.w = list == null ? Collections.EMPTY_LIST : list;
        by3 by3Var = fx4Var.w;
        this.x = by3Var;
        this.y = fx4Var.x;
        this.z = fx4Var.y;
        this.A = fx4Var.z;
        this.B = fx4Var.A;
        this.C = fx4Var.B;
        this.D = fx4Var.C;
        this.E = fx4Var.D;
        this.F = fx4Var.E;
        int i5 = fx4Var.F;
        this.G = i5 == -1 ? 0 : i5;
        this.H = fx4Var.G;
        float f = fx4Var.H;
        this.I = f == -1.0f ? 1.0f : f;
        this.J = fx4Var.I;
        this.K = fx4Var.J;
        this.L = fx4Var.K;
        this.M = fx4Var.L;
        int i6 = fx4Var.M;
        this.N = i6;
        int i7 = fx4Var.N;
        this.O = i7;
        if (i6 != -1 && i7 != -1) {
            if (Integer.bitCount(i7) == i6) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (!z3) {
                qac.g(omf.a("channelCount and channelMask are inconsistent. channelCount=%s, channelMask=%s", Integer.valueOf(i6), Integer.valueOf(i7)));
                throw null;
            }
        }
        this.P = fx4Var.O;
        this.Q = fx4Var.P;
        int i8 = fx4Var.Q;
        this.R = i8 == -1 ? 0 : i8;
        int i9 = fx4Var.R;
        this.S = i9 != -1 ? i9 : 0;
        this.T = fx4Var.S;
        this.U = fx4Var.T;
        this.V = fx4Var.U;
        this.W = fx4Var.V;
        int i10 = fx4Var.W;
        if (i10 == 0 && by3Var != null) {
            this.X = 1;
        } else {
            this.X = i10;
        }
    }

    public static String d(gx4 gx4Var) {
        float f;
        char c;
        int i;
        String str;
        String str2;
        String str3;
        float f2;
        if (gx4Var == null) {
            return "null";
        }
        int i2 = gx4Var.e;
        x06 x06Var = gx4Var.c;
        String str4 = gx4Var.d;
        int i3 = gx4Var.P;
        int i4 = gx4Var.O;
        int i5 = gx4Var.N;
        int i6 = gx4Var.M;
        int i7 = gx4Var.G;
        float f3 = gx4Var.F;
        int i8 = gx4Var.C;
        rq2 rq2Var = gx4Var.L;
        float f4 = gx4Var.I;
        int i9 = gx4Var.E;
        int i10 = gx4Var.D;
        int i11 = gx4Var.B;
        int i12 = gx4Var.A;
        by3 by3Var = gx4Var.x;
        String str5 = gx4Var.l;
        float f5 = gx4Var.g;
        int i13 = gx4Var.k;
        String str6 = gx4Var.n;
        String str7 = gx4Var.s;
        int i14 = gx4Var.f;
        jy2 jy2Var = new jy2(String.valueOf(','));
        StringBuilder s = pl4.s("id=");
        s.append(gx4Var.a);
        s.append(", mimeType=");
        s.append(gx4Var.t);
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
        if (by3Var != null) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            int i15 = 0;
            while (i15 < by3Var.d) {
                UUID uuid = by3Var.a[i15].b;
                if (uuid.equals(p81.c)) {
                    linkedHashSet.add("cenc");
                } else if (uuid.equals(p81.d)) {
                    linkedHashSet.add("clearkey");
                } else if (uuid.equals(p81.f)) {
                    linkedHashSet.add("playready");
                } else if (uuid.equals(p81.e)) {
                    linkedHashSet.add("widevine");
                } else if (uuid.equals(p81.b)) {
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
            jy2Var.a(s, linkedHashSet.iterator());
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
            String str8 = swc.a;
            s.append(String.format(Locale.US, "%.3f", objArr));
        }
        if (rq2Var != null) {
            int i16 = rq2Var.f;
            int i17 = rq2Var.e;
            if ((i17 != -1 && i16 != -1) || rq2Var.f()) {
                s.append(", color=");
                if (rq2Var.f()) {
                    String c2 = rq2.c(rq2Var.a);
                    String b = rq2.b(rq2Var.b);
                    String e = rq2.e(rq2Var.c);
                    String str9 = swc.a;
                    Locale locale = Locale.US;
                    str2 = y50.j(c2, "/", b, "/", e);
                } else {
                    str2 = "NA/NA/NA";
                }
                if (i17 != -1 && i16 != -1) {
                    str3 = pl4.o(i17, i16, "/");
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
        if (gx4Var.H) {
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
        if (!x06Var.isEmpty()) {
            s.append(", labels=[");
            jy2Var.a(s, uff.b(x06Var, new n61((byte) 7)).iterator());
            s.append("]");
        }
        if (i2 != 0) {
            s.append(", selectionFlags=[");
            String str10 = swc.a;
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
            jy2Var.a(s, arrayList.iterator());
            s.append("]");
        }
        if (i14 != 0) {
            s.append(", roleFlags=[");
            String str11 = swc.a;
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
            jy2Var.a(s, arrayList2.iterator());
            s.append("]");
        } else {
            i = i14;
        }
        if ((i & 32768) != 0) {
            s.append(", auxiliaryTrackType=");
            int i18 = gx4Var.h;
            String str12 = swc.a;
            if (i18 != 0) {
                if (i18 != 1) {
                    if (i18 != 2) {
                        if (i18 != 3) {
                            if (i18 == 4) {
                                str = "depth metadata";
                            } else {
                                qac.g("Unsupported auxiliary track type");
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

    public final fx4 a() {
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

    public final boolean c(gx4 gx4Var) {
        List list = this.w;
        if (list.size() != gx4Var.w.size()) {
            return false;
        }
        for (int i = 0; i < list.size(); i++) {
            if (!Arrays.equals((byte[]) list.get(i), (byte[]) gx4Var.w.get(i))) {
                return false;
            }
        }
        return true;
    }

    public final gx4 e(gx4 gx4Var) {
        gx4 gx4Var2;
        String str;
        x06 x06Var;
        String str2;
        by3 by3Var;
        int i;
        float f;
        if (this == gx4Var) {
            return this;
        }
        int h = lt7.h(this.t);
        String str3 = gx4Var.a;
        float f2 = gx4Var.g;
        int i2 = gx4Var.V;
        int i3 = gx4Var.W;
        String str4 = gx4Var.b;
        if (str4 == null) {
            str4 = this.b;
        }
        if (!gx4Var.c.isEmpty()) {
            gx4Var2 = gx4Var;
        } else {
            gx4Var2 = this;
        }
        x06 x06Var2 = gx4Var2.c;
        if ((h != 3 && h != 1) || (str = gx4Var.d) == null) {
            str = this.d;
        }
        int i4 = this.i;
        if (i4 == -1) {
            i4 = gx4Var.i;
        }
        int i5 = this.j;
        if (i5 == -1) {
            i5 = gx4Var.j;
        }
        String str5 = this.l;
        if (str5 == null) {
            String y = swc.y(h, gx4Var.l);
            if (swc.j0(y).length == 1) {
                str5 = y;
            }
        }
        String str6 = this.n;
        if (str6 == null) {
            str6 = gx4Var.n;
        }
        ct7 ct7Var = gx4Var.m;
        ct7 ct7Var2 = this.m;
        if (ct7Var2 != null) {
            ct7Var = ct7Var2.b(ct7Var);
        }
        float f3 = this.F;
        if (f3 == -1.0f) {
            x06Var = x06Var2;
            if (h == 2) {
                f3 = gx4Var.F;
            }
        } else {
            x06Var = x06Var2;
        }
        int i6 = this.e | gx4Var.e;
        int i7 = this.f | gx4Var.f;
        by3 by3Var2 = gx4Var.x;
        ArrayList arrayList = new ArrayList();
        if (by3Var2 != null) {
            String str7 = by3Var2.c;
            ay3[] ay3VarArr = by3Var2.a;
            int length = ay3VarArr.length;
            int i8 = 0;
            while (i8 < length) {
                int i9 = i8;
                ay3 ay3Var = ay3VarArr[i9];
                int i10 = length;
                if (ay3Var.e != null) {
                    arrayList.add(ay3Var);
                }
                i8 = i9 + 1;
                length = i10;
            }
            str2 = str7;
        } else {
            str2 = null;
        }
        by3 by3Var3 = this.x;
        if (by3Var3 != null) {
            if (str2 == null) {
                str2 = by3Var3.c;
            }
            int size = arrayList.size();
            ay3[] ay3VarArr2 = by3Var3.a;
            String str8 = str2;
            int length2 = ay3VarArr2.length;
            int i11 = 0;
            while (i11 < length2) {
                int i12 = i11;
                ay3 ay3Var2 = ay3VarArr2[i12];
                int i13 = length2;
                if (ay3Var2.e != null) {
                    UUID uuid = ay3Var2.b;
                    f = f3;
                    int i14 = 0;
                    while (true) {
                        if (i14 < size) {
                            i = size;
                            if (!((ay3) arrayList.get(i14)).b.equals(uuid)) {
                                i14++;
                                size = i;
                            }
                        } else {
                            i = size;
                            arrayList.add(ay3Var2);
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
            by3Var = null;
        } else {
            by3Var = new by3(str2, arrayList);
        }
        fx4 a = a();
        a.a = str3;
        a.b = str4;
        a.c = x06.q(x06Var);
        a.d = str;
        a.e = i6;
        a.f = i7;
        a.g = f2;
        a.i = i4;
        a.j = i5;
        a.k = str5;
        a.l = ct7Var;
        a.m = str6;
        a.w = by3Var;
        a.a(f4);
        a.U = i2;
        a.V = i3;
        return new gx4(a);
    }

    public final boolean equals(Object obj) {
        int i;
        if (this == obj) {
            return true;
        }
        if (obj != null && gx4.class == obj.getClass()) {
            gx4 gx4Var = (gx4) obj;
            int i2 = this.Y;
            if ((i2 == 0 || (i = gx4Var.Y) == 0 || i2 == i) && this.e == gx4Var.e && this.f == gx4Var.f && this.h == gx4Var.h && this.i == gx4Var.i && this.j == gx4Var.j && this.u == gx4Var.u && this.y == gx4Var.y && this.A == gx4Var.A && this.B == gx4Var.B && this.C == gx4Var.C && this.D == gx4Var.D && this.E == gx4Var.E && this.G == gx4Var.G && this.H == gx4Var.H && this.K == gx4Var.K && this.M == gx4Var.M && this.N == gx4Var.N && this.O == gx4Var.O && this.P == gx4Var.P && this.Q == gx4Var.Q && this.R == gx4Var.R && this.S == gx4Var.S && this.T == gx4Var.T && this.V == gx4Var.V && this.W == gx4Var.W && this.X == gx4Var.X && Float.compare(this.F, gx4Var.F) == 0 && Float.compare(this.g, gx4Var.g) == 0 && Float.compare(this.I, gx4Var.I) == 0 && Objects.equals(this.a, gx4Var.a) && Objects.equals(this.b, gx4Var.b) && this.c.equals(gx4Var.c) && Objects.equals(this.l, gx4Var.l) && Objects.equals(this.n, gx4Var.n) && Objects.equals(this.s, gx4Var.s) && Objects.equals(this.t, gx4Var.t) && Objects.equals(this.d, gx4Var.d) && Arrays.equals(this.J, gx4Var.J) && Objects.equals(this.m, gx4Var.m) && Objects.equals(this.L, gx4Var.L) && Objects.equals(this.x, gx4Var.x) && c(gx4Var)) {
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
            ct7 ct7Var = this.m;
            if (ct7Var == null) {
                hashCode5 = 0;
            } else {
                hashCode5 = ct7Var.hashCode();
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
        return bxb.j(sb, this.P, "])");
    }
}
