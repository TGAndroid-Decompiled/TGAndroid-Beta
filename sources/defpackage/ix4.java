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
public final class ix4 {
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
    public static final ix4 Z = new ix4(new hx4());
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
    public final tq2 L;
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
    public final b16 c;
    public final String d;
    public final int e;
    public final int f;
    public final float g;
    public final int h;
    public final int i;
    public final int j;
    public final int k;
    public final String l;
    public final qt7 m;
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
    public final dy3 x;
    public final long y;
    public final boolean z;

    static {
        String str = ayc.a;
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

    public ix4(hx4 hx4Var) {
        boolean z;
        String str;
        boolean z2;
        boolean z3;
        this.a = hx4Var.a;
        String Y = ayc.Y(hx4Var.d);
        this.d = Y;
        if (hx4Var.c.isEmpty() && hx4Var.b != null) {
            this.c = b16.u(new ac6(Y, hx4Var.b));
            this.b = hx4Var.b;
        } else if (!hx4Var.c.isEmpty() && hx4Var.b == null) {
            b16 b16Var = hx4Var.c;
            this.c = b16Var;
            int size = b16Var.size();
            int i = 0;
            while (true) {
                if (i < size) {
                    Object obj = b16Var.get(i);
                    i++;
                    ac6 ac6Var = (ac6) obj;
                    if (TextUtils.equals(ac6Var.a, Y)) {
                        str = ac6Var.b;
                        break;
                    }
                } else {
                    str = ((ac6) b16Var.get(0)).b;
                    break;
                }
            }
            this.b = str;
        } else {
            if (!hx4Var.c.isEmpty() || hx4Var.b != null) {
                for (int i2 = 0; i2 < hx4Var.c.size(); i2++) {
                    if (!((ac6) hx4Var.c.get(i2)).b.equals(hx4Var.b)) {
                    }
                }
                z = false;
                alf.q(z);
                this.c = hx4Var.c;
                this.b = hx4Var.b;
            }
            z = true;
            alf.q(z);
            this.c = hx4Var.c;
            this.b = hx4Var.b;
        }
        this.e = hx4Var.e;
        if (hx4Var.h != 0 && (hx4Var.f & 32768) == 0) {
            z2 = false;
        } else {
            z2 = true;
        }
        alf.p("Auxiliary track type must only be set to a value other than AUXILIARY_TRACK_TYPE_UNDEFINED only when ROLE_FLAG_AUXILIARY is set", z2);
        this.f = hx4Var.f;
        this.g = hx4Var.g;
        this.h = hx4Var.h;
        int i3 = hx4Var.i;
        this.i = i3;
        int i4 = hx4Var.j;
        this.j = i4;
        this.k = i4 != -1 ? i4 : i3;
        this.l = hx4Var.k;
        this.m = hx4Var.l;
        this.n = hx4Var.m;
        this.o = hx4Var.n;
        this.p = hx4Var.o;
        this.q = hx4Var.q;
        this.r = hx4Var.p;
        this.s = hx4Var.r;
        this.t = hx4Var.s;
        this.u = hx4Var.t;
        this.v = hx4Var.u;
        List list = hx4Var.v;
        this.w = list == null ? Collections.EMPTY_LIST : list;
        dy3 dy3Var = hx4Var.w;
        this.x = dy3Var;
        this.y = hx4Var.x;
        this.z = hx4Var.y;
        this.A = hx4Var.z;
        this.B = hx4Var.A;
        this.C = hx4Var.B;
        this.D = hx4Var.C;
        this.E = hx4Var.D;
        this.F = hx4Var.E;
        int i5 = hx4Var.F;
        this.G = i5 == -1 ? 0 : i5;
        this.H = hx4Var.G;
        float f = hx4Var.H;
        this.I = f == -1.0f ? 1.0f : f;
        this.J = hx4Var.I;
        this.K = hx4Var.J;
        this.L = hx4Var.K;
        this.M = hx4Var.L;
        int i6 = hx4Var.M;
        this.N = i6;
        int i7 = hx4Var.N;
        this.O = i7;
        if (i6 != -1 && i7 != -1) {
            if (Integer.bitCount(i7) == i6) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (!z3) {
                w5c.h(wnf.a("channelCount and channelMask are inconsistent. channelCount=%s, channelMask=%s", Integer.valueOf(i6), Integer.valueOf(i7)));
                throw null;
            }
        }
        this.P = hx4Var.O;
        this.Q = hx4Var.P;
        int i8 = hx4Var.Q;
        this.R = i8 == -1 ? 0 : i8;
        int i9 = hx4Var.R;
        this.S = i9 != -1 ? i9 : 0;
        this.T = hx4Var.S;
        this.U = hx4Var.T;
        this.V = hx4Var.U;
        this.W = hx4Var.V;
        int i10 = hx4Var.W;
        if (i10 == 0 && dy3Var != null) {
            this.X = 1;
        } else {
            this.X = i10;
        }
    }

    public static String d(ix4 ix4Var) {
        float f;
        char c;
        int i;
        String str;
        String str2;
        String str3;
        float f2;
        if (ix4Var == null) {
            return "null";
        }
        int i2 = ix4Var.e;
        b16 b16Var = ix4Var.c;
        String str4 = ix4Var.d;
        int i3 = ix4Var.P;
        int i4 = ix4Var.O;
        int i5 = ix4Var.N;
        int i6 = ix4Var.M;
        int i7 = ix4Var.G;
        float f3 = ix4Var.F;
        int i8 = ix4Var.C;
        tq2 tq2Var = ix4Var.L;
        float f4 = ix4Var.I;
        int i9 = ix4Var.E;
        int i10 = ix4Var.D;
        int i11 = ix4Var.B;
        int i12 = ix4Var.A;
        dy3 dy3Var = ix4Var.x;
        String str5 = ix4Var.l;
        float f5 = ix4Var.g;
        int i13 = ix4Var.k;
        String str6 = ix4Var.n;
        String str7 = ix4Var.s;
        int i14 = ix4Var.f;
        ly2 ly2Var = new ly2(String.valueOf(','));
        StringBuilder s = rl4.s("id=");
        s.append(ix4Var.a);
        s.append(", mimeType=");
        s.append(ix4Var.t);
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
        if (dy3Var != null) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            int i15 = 0;
            while (i15 < dy3Var.d) {
                UUID uuid = dy3Var.a[i15].b;
                if (uuid.equals(r81.c)) {
                    linkedHashSet.add("cenc");
                } else if (uuid.equals(r81.d)) {
                    linkedHashSet.add("clearkey");
                } else if (uuid.equals(r81.f)) {
                    linkedHashSet.add("playready");
                } else if (uuid.equals(r81.e)) {
                    linkedHashSet.add("widevine");
                } else if (uuid.equals(r81.b)) {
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
            ly2Var.a(s, linkedHashSet.iterator());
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
            String str8 = ayc.a;
            s.append(String.format(Locale.US, "%.3f", objArr));
        }
        if (tq2Var != null) {
            int i16 = tq2Var.f;
            int i17 = tq2Var.e;
            if ((i17 != -1 && i16 != -1) || tq2Var.f()) {
                s.append(", color=");
                if (tq2Var.f()) {
                    String c2 = tq2.c(tq2Var.a);
                    String b = tq2.b(tq2Var.b);
                    String e = tq2.e(tq2Var.c);
                    String str9 = ayc.a;
                    Locale locale = Locale.US;
                    str2 = y50.j(c2, "/", b, "/", e);
                } else {
                    str2 = "NA/NA/NA";
                }
                if (i17 != -1 && i16 != -1) {
                    str3 = rl4.o(i17, i16, "/");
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
        if (ix4Var.H) {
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
        if (!b16Var.isEmpty()) {
            s.append(", labels=[");
            ly2Var.a(s, chf.b(b16Var, new p61((byte) 7)).iterator());
            s.append("]");
        }
        if (i2 != 0) {
            s.append(", selectionFlags=[");
            String str10 = ayc.a;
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
            ly2Var.a(s, arrayList.iterator());
            s.append("]");
        }
        if (i14 != 0) {
            s.append(", roleFlags=[");
            String str11 = ayc.a;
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
            ly2Var.a(s, arrayList2.iterator());
            s.append("]");
        } else {
            i = i14;
        }
        if ((i & 32768) != 0) {
            s.append(", auxiliaryTrackType=");
            int i18 = ix4Var.h;
            String str12 = ayc.a;
            if (i18 != 0) {
                if (i18 != 1) {
                    if (i18 != 2) {
                        if (i18 != 3) {
                            if (i18 == 4) {
                                str = "depth metadata";
                            } else {
                                w5c.h("Unsupported auxiliary track type");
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

    public final hx4 a() {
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

    public final boolean c(ix4 ix4Var) {
        List list = this.w;
        if (list.size() != ix4Var.w.size()) {
            return false;
        }
        for (int i = 0; i < list.size(); i++) {
            if (!Arrays.equals((byte[]) list.get(i), (byte[]) ix4Var.w.get(i))) {
                return false;
            }
        }
        return true;
    }

    public final ix4 e(ix4 ix4Var) {
        ix4 ix4Var2;
        String str;
        b16 b16Var;
        String str2;
        dy3 dy3Var;
        int i;
        float f;
        if (this == ix4Var) {
            return this;
        }
        int h = zt7.h(this.t);
        String str3 = ix4Var.a;
        float f2 = ix4Var.g;
        int i2 = ix4Var.V;
        int i3 = ix4Var.W;
        String str4 = ix4Var.b;
        if (str4 == null) {
            str4 = this.b;
        }
        if (!ix4Var.c.isEmpty()) {
            ix4Var2 = ix4Var;
        } else {
            ix4Var2 = this;
        }
        b16 b16Var2 = ix4Var2.c;
        if ((h != 3 && h != 1) || (str = ix4Var.d) == null) {
            str = this.d;
        }
        int i4 = this.i;
        if (i4 == -1) {
            i4 = ix4Var.i;
        }
        int i5 = this.j;
        if (i5 == -1) {
            i5 = ix4Var.j;
        }
        String str5 = this.l;
        if (str5 == null) {
            String y = ayc.y(h, ix4Var.l);
            if (ayc.j0(y).length == 1) {
                str5 = y;
            }
        }
        String str6 = this.n;
        if (str6 == null) {
            str6 = ix4Var.n;
        }
        qt7 qt7Var = ix4Var.m;
        qt7 qt7Var2 = this.m;
        if (qt7Var2 != null) {
            qt7Var = qt7Var2.b(qt7Var);
        }
        float f3 = this.F;
        if (f3 == -1.0f) {
            b16Var = b16Var2;
            if (h == 2) {
                f3 = ix4Var.F;
            }
        } else {
            b16Var = b16Var2;
        }
        int i6 = this.e | ix4Var.e;
        int i7 = this.f | ix4Var.f;
        dy3 dy3Var2 = ix4Var.x;
        ArrayList arrayList = new ArrayList();
        if (dy3Var2 != null) {
            String str7 = dy3Var2.c;
            cy3[] cy3VarArr = dy3Var2.a;
            int length = cy3VarArr.length;
            int i8 = 0;
            while (i8 < length) {
                int i9 = i8;
                cy3 cy3Var = cy3VarArr[i9];
                int i10 = length;
                if (cy3Var.e != null) {
                    arrayList.add(cy3Var);
                }
                i8 = i9 + 1;
                length = i10;
            }
            str2 = str7;
        } else {
            str2 = null;
        }
        dy3 dy3Var3 = this.x;
        if (dy3Var3 != null) {
            if (str2 == null) {
                str2 = dy3Var3.c;
            }
            int size = arrayList.size();
            cy3[] cy3VarArr2 = dy3Var3.a;
            String str8 = str2;
            int length2 = cy3VarArr2.length;
            int i11 = 0;
            while (i11 < length2) {
                int i12 = i11;
                cy3 cy3Var2 = cy3VarArr2[i12];
                int i13 = length2;
                if (cy3Var2.e != null) {
                    UUID uuid = cy3Var2.b;
                    f = f3;
                    int i14 = 0;
                    while (true) {
                        if (i14 < size) {
                            i = size;
                            if (!((cy3) arrayList.get(i14)).b.equals(uuid)) {
                                i14++;
                                size = i;
                            }
                        } else {
                            i = size;
                            arrayList.add(cy3Var2);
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
            dy3Var = null;
        } else {
            dy3Var = new dy3(str2, arrayList);
        }
        hx4 a = a();
        a.a = str3;
        a.b = str4;
        a.c = b16.q(b16Var);
        a.d = str;
        a.e = i6;
        a.f = i7;
        a.g = f2;
        a.i = i4;
        a.j = i5;
        a.k = str5;
        a.l = qt7Var;
        a.m = str6;
        a.w = dy3Var;
        a.a(f4);
        a.U = i2;
        a.V = i3;
        return new ix4(a);
    }

    public final boolean equals(Object obj) {
        int i;
        if (this == obj) {
            return true;
        }
        if (obj != null && ix4.class == obj.getClass()) {
            ix4 ix4Var = (ix4) obj;
            int i2 = this.Y;
            if ((i2 == 0 || (i = ix4Var.Y) == 0 || i2 == i) && this.e == ix4Var.e && this.f == ix4Var.f && this.h == ix4Var.h && this.i == ix4Var.i && this.j == ix4Var.j && this.u == ix4Var.u && this.y == ix4Var.y && this.A == ix4Var.A && this.B == ix4Var.B && this.C == ix4Var.C && this.D == ix4Var.D && this.E == ix4Var.E && this.G == ix4Var.G && this.H == ix4Var.H && this.K == ix4Var.K && this.M == ix4Var.M && this.N == ix4Var.N && this.O == ix4Var.O && this.P == ix4Var.P && this.Q == ix4Var.Q && this.R == ix4Var.R && this.S == ix4Var.S && this.T == ix4Var.T && this.V == ix4Var.V && this.W == ix4Var.W && this.X == ix4Var.X && Float.compare(this.F, ix4Var.F) == 0 && Float.compare(this.g, ix4Var.g) == 0 && Float.compare(this.I, ix4Var.I) == 0 && Objects.equals(this.a, ix4Var.a) && Objects.equals(this.b, ix4Var.b) && this.c.equals(ix4Var.c) && Objects.equals(this.l, ix4Var.l) && Objects.equals(this.n, ix4Var.n) && Objects.equals(this.s, ix4Var.s) && Objects.equals(this.t, ix4Var.t) && Objects.equals(this.d, ix4Var.d) && Arrays.equals(this.J, ix4Var.J) && Objects.equals(this.m, ix4Var.m) && Objects.equals(this.L, ix4Var.L) && Objects.equals(this.x, ix4Var.x) && c(ix4Var)) {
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
            qt7 qt7Var = this.m;
            if (qt7Var == null) {
                hashCode5 = 0;
            } else {
                hashCode5 = qt7Var.hashCode();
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
        return xyb.i(sb, this.P, "])");
    }
}
