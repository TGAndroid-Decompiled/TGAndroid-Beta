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
public final class np4 {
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
    public static final np4 Z = new np4(new mp4());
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
    public final lm2 L;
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
    public final sq5 c;
    public final String d;
    public final int e;
    public final int f;
    public final float g;
    public final int h;
    public final int i;
    public final int j;
    public final int k;
    public final String l;
    public final fi7 m;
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
    public final ur3 x;
    public final long y;
    public final boolean z;

    static {
        String str = egc.a;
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

    public np4(mp4 mp4Var) {
        boolean z;
        String str;
        boolean z2;
        boolean z3;
        this.a = mp4Var.a;
        String U = egc.U(mp4Var.d);
        this.d = U;
        if (mp4Var.c.isEmpty() && mp4Var.b != null) {
            this.c = sq5.u(new c16(U, mp4Var.b));
            this.b = mp4Var.b;
        } else if (!mp4Var.c.isEmpty() && mp4Var.b == null) {
            sq5 sq5Var = mp4Var.c;
            this.c = sq5Var;
            int size = sq5Var.size();
            int i = 0;
            while (true) {
                if (i < size) {
                    Object obj = sq5Var.get(i);
                    i++;
                    c16 c16Var = (c16) obj;
                    if (TextUtils.equals(c16Var.a, U)) {
                        str = c16Var.b;
                        break;
                    }
                } else {
                    str = ((c16) sq5Var.get(0)).b;
                    break;
                }
            }
            this.b = str;
        } else {
            if (!mp4Var.c.isEmpty() || mp4Var.b != null) {
                for (int i2 = 0; i2 < mp4Var.c.size(); i2++) {
                    if (!((c16) mp4Var.c.get(i2)).b.equals(mp4Var.b)) {
                    }
                }
                z = false;
                u0f.p(z);
                this.c = mp4Var.c;
                this.b = mp4Var.b;
            }
            z = true;
            u0f.p(z);
            this.c = mp4Var.c;
            this.b = mp4Var.b;
        }
        this.e = mp4Var.e;
        if (mp4Var.h != 0 && (mp4Var.f & 32768) == 0) {
            z2 = false;
        } else {
            z2 = true;
        }
        u0f.o("Auxiliary track type must only be set to a value other than AUXILIARY_TRACK_TYPE_UNDEFINED only when ROLE_FLAG_AUXILIARY is set", z2);
        this.f = mp4Var.f;
        this.g = mp4Var.g;
        this.h = mp4Var.h;
        int i3 = mp4Var.i;
        this.i = i3;
        int i4 = mp4Var.j;
        this.j = i4;
        this.k = i4 != -1 ? i4 : i3;
        this.l = mp4Var.k;
        this.m = mp4Var.l;
        this.n = mp4Var.m;
        this.o = mp4Var.n;
        this.p = mp4Var.o;
        this.q = mp4Var.q;
        this.r = mp4Var.p;
        this.s = mp4Var.r;
        this.t = mp4Var.s;
        this.u = mp4Var.t;
        this.v = mp4Var.u;
        List list = mp4Var.v;
        this.w = list == null ? Collections.EMPTY_LIST : list;
        ur3 ur3Var = mp4Var.w;
        this.x = ur3Var;
        this.y = mp4Var.x;
        this.z = mp4Var.y;
        this.A = mp4Var.z;
        this.B = mp4Var.A;
        this.C = mp4Var.B;
        this.D = mp4Var.C;
        this.E = mp4Var.D;
        this.F = mp4Var.E;
        int i5 = mp4Var.F;
        this.G = i5 == -1 ? 0 : i5;
        this.H = mp4Var.G;
        float f = mp4Var.H;
        this.I = f == -1.0f ? 1.0f : f;
        this.J = mp4Var.I;
        this.K = mp4Var.J;
        this.L = mp4Var.K;
        this.M = mp4Var.L;
        int i6 = mp4Var.M;
        this.N = i6;
        int i7 = mp4Var.N;
        this.O = i7;
        if (i6 != -1 && i7 != -1) {
            if (Integer.bitCount(i7) == i6) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (!z3) {
                llb.g(y3f.a("channelCount and channelMask are inconsistent. channelCount=%s, channelMask=%s", Integer.valueOf(i6), Integer.valueOf(i7)));
                throw null;
            }
        }
        this.P = mp4Var.O;
        this.Q = mp4Var.P;
        int i8 = mp4Var.Q;
        this.R = i8 == -1 ? 0 : i8;
        int i9 = mp4Var.R;
        this.S = i9 != -1 ? i9 : 0;
        this.T = mp4Var.S;
        this.U = mp4Var.T;
        this.V = mp4Var.U;
        this.W = mp4Var.V;
        int i10 = mp4Var.W;
        if (i10 == 0 && ur3Var != null) {
            this.X = 1;
        } else {
            this.X = i10;
        }
    }

    public static String c(np4 np4Var) {
        float f;
        int i;
        String str;
        String str2;
        String str3;
        float f2;
        if (np4Var == null) {
            return "null";
        }
        int i2 = np4Var.e;
        sq5 sq5Var = np4Var.c;
        String str4 = np4Var.d;
        int i3 = np4Var.P;
        int i4 = np4Var.O;
        int i5 = np4Var.N;
        int i6 = np4Var.M;
        int i7 = np4Var.G;
        float f3 = np4Var.F;
        int i8 = np4Var.C;
        lm2 lm2Var = np4Var.L;
        float f4 = np4Var.I;
        int i9 = np4Var.E;
        int i10 = np4Var.D;
        int i11 = np4Var.B;
        int i12 = np4Var.A;
        ur3 ur3Var = np4Var.x;
        String str5 = np4Var.l;
        float f5 = np4Var.g;
        int i13 = np4Var.k;
        String str6 = np4Var.n;
        String str7 = np4Var.s;
        int i14 = np4Var.f;
        sy5 sy5Var = new sy5(String.valueOf(','), (byte) 0);
        StringBuilder s = se4.s("id=");
        s.append(np4Var.a);
        s.append(", mimeType=");
        s.append(np4Var.t);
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
        if (ur3Var != null) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            int i15 = 0;
            while (i15 < ur3Var.d) {
                UUID uuid = ur3Var.a[i15].b;
                if (uuid.equals(p51.c)) {
                    linkedHashSet.add("cenc");
                } else if (uuid.equals(p51.d)) {
                    linkedHashSet.add("clearkey");
                } else if (uuid.equals(p51.f)) {
                    linkedHashSet.add("playready");
                } else if (uuid.equals(p51.e)) {
                    linkedHashSet.add("widevine");
                } else if (uuid.equals(p51.b)) {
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
            s.append(", drm=[");
            sy5Var.a(s, linkedHashSet.iterator());
            s.append(']');
        } else {
            f = -1.0f;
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
            Object[] objArr = {Float.valueOf(f4)};
            String str8 = egc.a;
            s.append(String.format(Locale.US, "%.3f", objArr));
        }
        if (lm2Var != null) {
            int i16 = lm2Var.f;
            int i17 = lm2Var.e;
            if ((i17 != -1 && i16 != -1) || lm2Var.d()) {
                s.append(", color=");
                if (lm2Var.d()) {
                    String b = lm2.b(lm2Var.a);
                    String a = lm2.a(lm2Var.b);
                    String c = lm2.c(lm2Var.c);
                    String str9 = egc.a;
                    Locale locale = Locale.US;
                    str2 = b00.j(b, "/", a, "/", c);
                } else {
                    str2 = "NA/NA/NA";
                }
                if (i17 != -1 && i16 != -1) {
                    str3 = se4.n(i17, i16, "/");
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
        if (np4Var.H) {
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
        if (!sq5Var.isEmpty()) {
            s.append(", labels=[");
            sy5Var.a(s, gxe.b(sq5Var, new q31((byte) 7)).iterator());
            s.append("]");
        }
        if (i2 != 0) {
            s.append(", selectionFlags=[");
            String str10 = egc.a;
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
            sy5Var.a(s, arrayList.iterator());
            s.append("]");
        }
        if (i14 != 0) {
            s.append(", roleFlags=[");
            String str11 = egc.a;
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
            sy5Var.a(s, arrayList2.iterator());
            s.append("]");
        } else {
            i = i14;
        }
        if ((i & 32768) != 0) {
            s.append(", auxiliaryTrackType=");
            int i18 = np4Var.h;
            String str12 = egc.a;
            if (i18 != 0) {
                if (i18 != 1) {
                    if (i18 != 2) {
                        if (i18 != 3) {
                            if (i18 == 4) {
                                str = "depth metadata";
                            } else {
                                llb.g("Unsupported auxiliary track type");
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

    public final mp4 a() {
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

    public final boolean b(np4 np4Var) {
        List list = this.w;
        if (list.size() != np4Var.w.size()) {
            return false;
        }
        for (int i = 0; i < list.size(); i++) {
            if (!Arrays.equals((byte[]) list.get(i), (byte[]) np4Var.w.get(i))) {
                return false;
            }
        }
        return true;
    }

    public final np4 d(np4 np4Var) {
        np4 np4Var2;
        String str;
        sq5 sq5Var;
        String str2;
        ur3 ur3Var;
        int i;
        float f;
        if (this == np4Var) {
            return this;
        }
        int h = oi7.h(this.t);
        String str3 = np4Var.a;
        float f2 = np4Var.g;
        int i2 = np4Var.V;
        int i3 = np4Var.W;
        String str4 = np4Var.b;
        if (str4 == null) {
            str4 = this.b;
        }
        if (!np4Var.c.isEmpty()) {
            np4Var2 = np4Var;
        } else {
            np4Var2 = this;
        }
        sq5 sq5Var2 = np4Var2.c;
        if ((h != 3 && h != 1) || (str = np4Var.d) == null) {
            str = this.d;
        }
        int i4 = this.i;
        if (i4 == -1) {
            i4 = np4Var.i;
        }
        int i5 = this.j;
        if (i5 == -1) {
            i5 = np4Var.j;
        }
        String str5 = this.l;
        if (str5 == null) {
            String w = egc.w(h, np4Var.l);
            if (egc.e0(w).length == 1) {
                str5 = w;
            }
        }
        String str6 = this.n;
        if (str6 == null) {
            str6 = np4Var.n;
        }
        fi7 fi7Var = np4Var.m;
        fi7 fi7Var2 = this.m;
        if (fi7Var2 != null) {
            fi7Var = fi7Var2.b(fi7Var);
        }
        float f3 = this.F;
        if (f3 == -1.0f) {
            sq5Var = sq5Var2;
            if (h == 2) {
                f3 = np4Var.F;
            }
        } else {
            sq5Var = sq5Var2;
        }
        int i6 = this.e | np4Var.e;
        int i7 = this.f | np4Var.f;
        ur3 ur3Var2 = np4Var.x;
        ArrayList arrayList = new ArrayList();
        if (ur3Var2 != null) {
            String str7 = ur3Var2.c;
            tr3[] tr3VarArr = ur3Var2.a;
            int length = tr3VarArr.length;
            int i8 = 0;
            while (i8 < length) {
                int i9 = i8;
                tr3 tr3Var = tr3VarArr[i9];
                int i10 = length;
                if (tr3Var.e != null) {
                    arrayList.add(tr3Var);
                }
                i8 = i9 + 1;
                length = i10;
            }
            str2 = str7;
        } else {
            str2 = null;
        }
        ur3 ur3Var3 = this.x;
        if (ur3Var3 != null) {
            if (str2 == null) {
                str2 = ur3Var3.c;
            }
            int size = arrayList.size();
            tr3[] tr3VarArr2 = ur3Var3.a;
            String str8 = str2;
            int length2 = tr3VarArr2.length;
            int i11 = 0;
            while (i11 < length2) {
                int i12 = i11;
                tr3 tr3Var2 = tr3VarArr2[i12];
                int i13 = length2;
                if (tr3Var2.e != null) {
                    UUID uuid = tr3Var2.b;
                    f = f3;
                    int i14 = 0;
                    while (true) {
                        if (i14 < size) {
                            i = size;
                            if (!((tr3) arrayList.get(i14)).b.equals(uuid)) {
                                i14++;
                                size = i;
                            }
                        } else {
                            i = size;
                            arrayList.add(tr3Var2);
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
            ur3Var = null;
        } else {
            ur3Var = new ur3(str2, arrayList);
        }
        mp4 a = a();
        a.a = str3;
        a.b = str4;
        a.c = sq5.q(sq5Var);
        a.d = str;
        a.e = i6;
        a.f = i7;
        a.g = f2;
        a.i = i4;
        a.j = i5;
        a.k = str5;
        a.l = fi7Var;
        a.m = str6;
        a.w = ur3Var;
        a.a(f4);
        a.U = i2;
        a.V = i3;
        return new np4(a);
    }

    public final boolean equals(Object obj) {
        int i;
        if (this == obj) {
            return true;
        }
        if (obj != null && np4.class == obj.getClass()) {
            np4 np4Var = (np4) obj;
            int i2 = this.Y;
            if ((i2 == 0 || (i = np4Var.Y) == 0 || i2 == i) && this.e == np4Var.e && this.f == np4Var.f && this.h == np4Var.h && this.i == np4Var.i && this.j == np4Var.j && this.u == np4Var.u && this.y == np4Var.y && this.A == np4Var.A && this.B == np4Var.B && this.C == np4Var.C && this.D == np4Var.D && this.E == np4Var.E && this.G == np4Var.G && this.H == np4Var.H && this.K == np4Var.K && this.M == np4Var.M && this.N == np4Var.N && this.O == np4Var.O && this.P == np4Var.P && this.Q == np4Var.Q && this.R == np4Var.R && this.S == np4Var.S && this.T == np4Var.T && this.V == np4Var.V && this.W == np4Var.W && this.X == np4Var.X && Float.compare(this.F, np4Var.F) == 0 && Float.compare(this.g, np4Var.g) == 0 && Float.compare(this.I, np4Var.I) == 0 && Objects.equals(this.a, np4Var.a) && Objects.equals(this.b, np4Var.b) && this.c.equals(np4Var.c) && Objects.equals(this.l, np4Var.l) && Objects.equals(this.n, np4Var.n) && Objects.equals(this.s, np4Var.s) && Objects.equals(this.t, np4Var.t) && Objects.equals(this.d, np4Var.d) && Arrays.equals(this.J, np4Var.J) && Objects.equals(this.m, np4Var.m) && Objects.equals(this.L, np4Var.L) && Objects.equals(this.x, np4Var.x) && b(np4Var)) {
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
            fi7 fi7Var = this.m;
            if (fi7Var == null) {
                hashCode5 = 0;
            } else {
                hashCode5 = fi7Var.hashCode();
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
        return jl9.k(sb, this.P, "])");
    }
}
