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
public final class or4 {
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
    public static final or4 Z = new or4(new nr4());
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
    public final ys5 c;
    public final String d;
    public final int e;
    public final int f;
    public final float g;
    public final int h;
    public final int i;
    public final int j;
    public final int k;
    public final String l;
    public final rk7 m;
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
    public final ot3 x;
    public final long y;
    public final boolean z;

    static {
        String str = dkc.a;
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

    public or4(nr4 nr4Var) {
        boolean z;
        String str;
        boolean z2;
        boolean z3;
        this.a = nr4Var.a;
        String U = dkc.U(nr4Var.d);
        this.d = U;
        if (nr4Var.c.isEmpty() && nr4Var.b != null) {
            this.c = ys5.u(new j36(U, nr4Var.b));
            this.b = nr4Var.b;
        } else if (!nr4Var.c.isEmpty() && nr4Var.b == null) {
            ys5 ys5Var = nr4Var.c;
            this.c = ys5Var;
            int size = ys5Var.size();
            int i = 0;
            while (true) {
                if (i < size) {
                    Object obj = ys5Var.get(i);
                    i++;
                    j36 j36Var = (j36) obj;
                    if (TextUtils.equals(j36Var.a, U)) {
                        str = j36Var.b;
                        break;
                    }
                } else {
                    str = ((j36) ys5Var.get(0)).b;
                    break;
                }
            }
            this.b = str;
        } else {
            if (!nr4Var.c.isEmpty() || nr4Var.b != null) {
                for (int i2 = 0; i2 < nr4Var.c.size(); i2++) {
                    if (!((j36) nr4Var.c.get(i2)).b.equals(nr4Var.b)) {
                    }
                }
                z = false;
                u4f.p(z);
                this.c = nr4Var.c;
                this.b = nr4Var.b;
            }
            z = true;
            u4f.p(z);
            this.c = nr4Var.c;
            this.b = nr4Var.b;
        }
        this.e = nr4Var.e;
        if (nr4Var.h != 0 && (nr4Var.f & 32768) == 0) {
            z2 = false;
        } else {
            z2 = true;
        }
        u4f.o("Auxiliary track type must only be set to a value other than AUXILIARY_TRACK_TYPE_UNDEFINED only when ROLE_FLAG_AUXILIARY is set", z2);
        this.f = nr4Var.f;
        this.g = nr4Var.g;
        this.h = nr4Var.h;
        int i3 = nr4Var.i;
        this.i = i3;
        int i4 = nr4Var.j;
        this.j = i4;
        this.k = i4 != -1 ? i4 : i3;
        this.l = nr4Var.k;
        this.m = nr4Var.l;
        this.n = nr4Var.m;
        this.o = nr4Var.n;
        this.p = nr4Var.o;
        this.q = nr4Var.q;
        this.r = nr4Var.p;
        this.s = nr4Var.r;
        this.t = nr4Var.s;
        this.u = nr4Var.t;
        this.v = nr4Var.u;
        List list = nr4Var.v;
        this.w = list == null ? Collections.EMPTY_LIST : list;
        ot3 ot3Var = nr4Var.w;
        this.x = ot3Var;
        this.y = nr4Var.x;
        this.z = nr4Var.y;
        this.A = nr4Var.z;
        this.B = nr4Var.A;
        this.C = nr4Var.B;
        this.D = nr4Var.C;
        this.E = nr4Var.D;
        this.F = nr4Var.E;
        int i5 = nr4Var.F;
        this.G = i5 == -1 ? 0 : i5;
        this.H = nr4Var.G;
        float f = nr4Var.H;
        this.I = f == -1.0f ? 1.0f : f;
        this.J = nr4Var.I;
        this.K = nr4Var.J;
        this.L = nr4Var.K;
        this.M = nr4Var.L;
        int i6 = nr4Var.M;
        this.N = i6;
        int i7 = nr4Var.N;
        this.O = i7;
        if (i6 != -1 && i7 != -1) {
            if (Integer.bitCount(i7) == i6) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (!z3) {
                fpb.c(y7f.a("channelCount and channelMask are inconsistent. channelCount=%s, channelMask=%s", Integer.valueOf(i6), Integer.valueOf(i7)));
                throw null;
            }
        }
        this.P = nr4Var.O;
        this.Q = nr4Var.P;
        int i8 = nr4Var.Q;
        this.R = i8 == -1 ? 0 : i8;
        int i9 = nr4Var.R;
        this.S = i9 != -1 ? i9 : 0;
        this.T = nr4Var.S;
        this.U = nr4Var.T;
        this.V = nr4Var.U;
        this.W = nr4Var.V;
        int i10 = nr4Var.W;
        if (i10 == 0 && ot3Var != null) {
            this.X = 1;
        } else {
            this.X = i10;
        }
    }

    public static String c(or4 or4Var) {
        float f;
        char c;
        int i;
        String str;
        String str2;
        String str3;
        float f2;
        if (or4Var == null) {
            return "null";
        }
        int i2 = or4Var.e;
        ys5 ys5Var = or4Var.c;
        String str4 = or4Var.d;
        int i3 = or4Var.P;
        int i4 = or4Var.O;
        int i5 = or4Var.N;
        int i6 = or4Var.M;
        int i7 = or4Var.G;
        float f3 = or4Var.F;
        int i8 = or4Var.C;
        wn2 wn2Var = or4Var.L;
        float f4 = or4Var.I;
        int i9 = or4Var.E;
        int i10 = or4Var.D;
        int i11 = or4Var.B;
        int i12 = or4Var.A;
        ot3 ot3Var = or4Var.x;
        String str5 = or4Var.l;
        float f5 = or4Var.g;
        int i13 = or4Var.k;
        String str6 = or4Var.n;
        String str7 = or4Var.s;
        int i14 = or4Var.f;
        xe3 xe3Var = new xe3(String.valueOf(','));
        StringBuilder r = xg4.r("id=");
        r.append(or4Var.a);
        r.append(", mimeType=");
        r.append(or4Var.t);
        if (str7 != null) {
            r.append(", container=");
            r.append(str7);
        }
        if (str6 != null) {
            r.append(", primaryGroupId=");
            r.append(str6);
        }
        if (i13 != -1) {
            r.append(", bitrate=");
            r.append(i13);
        }
        float f6 = -1.0f;
        if (f5 != -1.0f) {
            r.append(", selectionPriority=");
            r.append(f5);
        }
        if (str5 != null) {
            r.append(", codecs=");
            r.append(str5);
        }
        if (ot3Var != null) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            int i15 = 0;
            while (i15 < ot3Var.d) {
                UUID uuid = ot3Var.a[i15].b;
                if (uuid.equals(s61.c)) {
                    linkedHashSet.add("cenc");
                } else if (uuid.equals(s61.d)) {
                    linkedHashSet.add("clearkey");
                } else if (uuid.equals(s61.f)) {
                    linkedHashSet.add("playready");
                } else if (uuid.equals(s61.e)) {
                    linkedHashSet.add("widevine");
                } else if (uuid.equals(s61.b)) {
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
            r.append(", drm=[");
            xe3Var.a(r, linkedHashSet.iterator());
            r.append(']');
        } else {
            f = -1.0f;
            c = 0;
        }
        if (i12 != -1 && i11 != -1) {
            r.append(", res=");
            r.append(i12);
            r.append("x");
            r.append(i11);
        }
        if (i10 != -1 && i9 != -1) {
            r.append(", decRes=");
            r.append(i10);
            r.append("x");
            r.append(i9);
        }
        double d = f4;
        if (Math.copySign(d - 1.0d, 1.0d) > 0.001d && d != 1.0d) {
            Double.isNaN(d);
            r.append(", par=");
            Object[] objArr = new Object[1];
            objArr[c] = Float.valueOf(f4);
            String str8 = dkc.a;
            r.append(String.format(Locale.US, "%.3f", objArr));
        }
        if (wn2Var != null) {
            int i16 = wn2Var.f;
            int i17 = wn2Var.e;
            if ((i17 != -1 && i16 != -1) || wn2Var.d()) {
                r.append(", color=");
                if (wn2Var.d()) {
                    String b = wn2.b(wn2Var.a);
                    String a = wn2.a(wn2Var.b);
                    String c2 = wn2.c(wn2Var.c);
                    String str9 = dkc.a;
                    Locale locale = Locale.US;
                    str2 = f10.j(b, "/", a, "/", c2);
                } else {
                    str2 = "NA/NA/NA";
                }
                if (i17 != -1 && i16 != -1) {
                    str3 = xg4.m(i17, i16, "/");
                } else {
                    str3 = "NA/NA";
                }
                r.append(str2 + "/" + str3);
            }
        }
        if (i8 != -1) {
            r.append(", pixelFormat=");
            r.append(i8);
        }
        if (f3 != f) {
            r.append(", fps=");
            r.append(f3);
        }
        if (i7 != 0) {
            r.append(", rotation=");
            r.append(i7);
        }
        if (or4Var.H) {
            r.append(", mirrorHorizontal");
        }
        if (i6 != -1) {
            r.append(", maxSubLayers=");
            r.append(i6);
        }
        if (i5 != -1) {
            r.append(", channels=");
            r.append(i5);
        }
        if (i4 != -1) {
            r.append(", channel_mask=");
            r.append(i4);
        }
        if (i3 != -1) {
            r.append(", sample_rate=");
            r.append(i3);
        }
        if (str4 != null) {
            r.append(", language=");
            r.append(str4);
        }
        if (!ys5Var.isEmpty()) {
            r.append(", labels=[");
            xe3Var.a(r, e1f.b(ys5Var, new t41((byte) 7)).iterator());
            r.append("]");
        }
        if (i2 != 0) {
            r.append(", selectionFlags=[");
            String str10 = dkc.a;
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
            xe3Var.a(r, arrayList.iterator());
            r.append("]");
        }
        if (i14 != 0) {
            r.append(", roleFlags=[");
            String str11 = dkc.a;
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
            xe3Var.a(r, arrayList2.iterator());
            r.append("]");
        } else {
            i = i14;
        }
        if ((i & 32768) != 0) {
            r.append(", auxiliaryTrackType=");
            int i18 = or4Var.h;
            String str12 = dkc.a;
            if (i18 != 0) {
                if (i18 != 1) {
                    if (i18 != 2) {
                        if (i18 != 3) {
                            if (i18 == 4) {
                                str = "depth metadata";
                            } else {
                                fpb.c("Unsupported auxiliary track type");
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
            r.append(str);
        }
        return r.toString();
    }

    public final nr4 a() {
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

    public final boolean b(or4 or4Var) {
        List list = this.w;
        if (list.size() != or4Var.w.size()) {
            return false;
        }
        for (int i = 0; i < list.size(); i++) {
            if (!Arrays.equals((byte[]) list.get(i), (byte[]) or4Var.w.get(i))) {
                return false;
            }
        }
        return true;
    }

    public final or4 d(or4 or4Var) {
        or4 or4Var2;
        String str;
        ys5 ys5Var;
        String str2;
        ot3 ot3Var;
        int i;
        float f;
        if (this == or4Var) {
            return this;
        }
        int h = al7.h(this.t);
        String str3 = or4Var.a;
        float f2 = or4Var.g;
        int i2 = or4Var.V;
        int i3 = or4Var.W;
        String str4 = or4Var.b;
        if (str4 == null) {
            str4 = this.b;
        }
        if (!or4Var.c.isEmpty()) {
            or4Var2 = or4Var;
        } else {
            or4Var2 = this;
        }
        ys5 ys5Var2 = or4Var2.c;
        if ((h != 3 && h != 1) || (str = or4Var.d) == null) {
            str = this.d;
        }
        int i4 = this.i;
        if (i4 == -1) {
            i4 = or4Var.i;
        }
        int i5 = this.j;
        if (i5 == -1) {
            i5 = or4Var.j;
        }
        String str5 = this.l;
        if (str5 == null) {
            String w = dkc.w(h, or4Var.l);
            if (dkc.e0(w).length == 1) {
                str5 = w;
            }
        }
        String str6 = this.n;
        if (str6 == null) {
            str6 = or4Var.n;
        }
        rk7 rk7Var = or4Var.m;
        rk7 rk7Var2 = this.m;
        if (rk7Var2 != null) {
            rk7Var = rk7Var2.b(rk7Var);
        }
        float f3 = this.F;
        if (f3 == -1.0f) {
            ys5Var = ys5Var2;
            if (h == 2) {
                f3 = or4Var.F;
            }
        } else {
            ys5Var = ys5Var2;
        }
        int i6 = this.e | or4Var.e;
        int i7 = this.f | or4Var.f;
        ot3 ot3Var2 = or4Var.x;
        ArrayList arrayList = new ArrayList();
        if (ot3Var2 != null) {
            String str7 = ot3Var2.c;
            nt3[] nt3VarArr = ot3Var2.a;
            int length = nt3VarArr.length;
            int i8 = 0;
            while (i8 < length) {
                int i9 = i8;
                nt3 nt3Var = nt3VarArr[i9];
                int i10 = length;
                if (nt3Var.e != null) {
                    arrayList.add(nt3Var);
                }
                i8 = i9 + 1;
                length = i10;
            }
            str2 = str7;
        } else {
            str2 = null;
        }
        ot3 ot3Var3 = this.x;
        if (ot3Var3 != null) {
            if (str2 == null) {
                str2 = ot3Var3.c;
            }
            int size = arrayList.size();
            nt3[] nt3VarArr2 = ot3Var3.a;
            String str8 = str2;
            int length2 = nt3VarArr2.length;
            int i11 = 0;
            while (i11 < length2) {
                int i12 = i11;
                nt3 nt3Var2 = nt3VarArr2[i12];
                int i13 = length2;
                if (nt3Var2.e != null) {
                    UUID uuid = nt3Var2.b;
                    f = f3;
                    int i14 = 0;
                    while (true) {
                        if (i14 < size) {
                            i = size;
                            if (!((nt3) arrayList.get(i14)).b.equals(uuid)) {
                                i14++;
                                size = i;
                            }
                        } else {
                            i = size;
                            arrayList.add(nt3Var2);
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
            ot3Var = null;
        } else {
            ot3Var = new ot3(str2, arrayList);
        }
        nr4 a = a();
        a.a = str3;
        a.b = str4;
        a.c = ys5.q(ys5Var);
        a.d = str;
        a.e = i6;
        a.f = i7;
        a.g = f2;
        a.i = i4;
        a.j = i5;
        a.k = str5;
        a.l = rk7Var;
        a.m = str6;
        a.w = ot3Var;
        a.a(f4);
        a.U = i2;
        a.V = i3;
        return new or4(a);
    }

    public final boolean equals(Object obj) {
        int i;
        if (this == obj) {
            return true;
        }
        if (obj != null && or4.class == obj.getClass()) {
            or4 or4Var = (or4) obj;
            int i2 = this.Y;
            if ((i2 == 0 || (i = or4Var.Y) == 0 || i2 == i) && this.e == or4Var.e && this.f == or4Var.f && this.h == or4Var.h && this.i == or4Var.i && this.j == or4Var.j && this.u == or4Var.u && this.y == or4Var.y && this.A == or4Var.A && this.B == or4Var.B && this.C == or4Var.C && this.D == or4Var.D && this.E == or4Var.E && this.G == or4Var.G && this.H == or4Var.H && this.K == or4Var.K && this.M == or4Var.M && this.N == or4Var.N && this.O == or4Var.O && this.P == or4Var.P && this.Q == or4Var.Q && this.R == or4Var.R && this.S == or4Var.S && this.T == or4Var.T && this.V == or4Var.V && this.W == or4Var.W && this.X == or4Var.X && Float.compare(this.F, or4Var.F) == 0 && Float.compare(this.g, or4Var.g) == 0 && Float.compare(this.I, or4Var.I) == 0 && Objects.equals(this.a, or4Var.a) && Objects.equals(this.b, or4Var.b) && this.c.equals(or4Var.c) && Objects.equals(this.l, or4Var.l) && Objects.equals(this.n, or4Var.n) && Objects.equals(this.s, or4Var.s) && Objects.equals(this.t, or4Var.t) && Objects.equals(this.d, or4Var.d) && Arrays.equals(this.J, or4Var.J) && Objects.equals(this.m, or4Var.m) && Objects.equals(this.L, or4Var.L) && Objects.equals(this.x, or4Var.x) && b(or4Var)) {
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
            rk7 rk7Var = this.m;
            if (rk7Var == null) {
                hashCode5 = 0;
            } else {
                hashCode5 = rk7Var.hashCode();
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
        return to9.l(sb, this.P, "])");
    }
}
