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
public final class sr4 {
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
    public static final sr4 Z = new sr4(new rr4());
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
    public final bo2 L;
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
    public final bu5 c;
    public final String d;
    public final int e;
    public final int f;
    public final float g;
    public final int h;
    public final int i;
    public final int j;
    public final int k;
    public final String l;
    public final kl7 m;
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
    public final qt3 x;
    public final long y;
    public final boolean z;

    static {
        String str = nkc.a;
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

    public sr4(rr4 rr4Var) {
        boolean z;
        String str;
        boolean z2;
        boolean z3;
        this.a = rr4Var.a;
        String U = nkc.U(rr4Var.d);
        this.d = U;
        if (rr4Var.c.isEmpty() && rr4Var.b != null) {
            this.c = bu5.u(new m46(U, rr4Var.b));
            this.b = rr4Var.b;
        } else if (!rr4Var.c.isEmpty() && rr4Var.b == null) {
            bu5 bu5Var = rr4Var.c;
            this.c = bu5Var;
            int size = bu5Var.size();
            int i = 0;
            while (true) {
                if (i < size) {
                    Object obj = bu5Var.get(i);
                    i++;
                    m46 m46Var = (m46) obj;
                    if (TextUtils.equals(m46Var.a, U)) {
                        str = m46Var.b;
                        break;
                    }
                } else {
                    str = ((m46) bu5Var.get(0)).b;
                    break;
                }
            }
            this.b = str;
        } else {
            if (!rr4Var.c.isEmpty() || rr4Var.b != null) {
                for (int i2 = 0; i2 < rr4Var.c.size(); i2++) {
                    if (!((m46) rr4Var.c.get(i2)).b.equals(rr4Var.b)) {
                    }
                }
                z = false;
                g5f.p(z);
                this.c = rr4Var.c;
                this.b = rr4Var.b;
            }
            z = true;
            g5f.p(z);
            this.c = rr4Var.c;
            this.b = rr4Var.b;
        }
        this.e = rr4Var.e;
        if (rr4Var.h != 0 && (rr4Var.f & 32768) == 0) {
            z2 = false;
        } else {
            z2 = true;
        }
        g5f.o("Auxiliary track type must only be set to a value other than AUXILIARY_TRACK_TYPE_UNDEFINED only when ROLE_FLAG_AUXILIARY is set", z2);
        this.f = rr4Var.f;
        this.g = rr4Var.g;
        this.h = rr4Var.h;
        int i3 = rr4Var.i;
        this.i = i3;
        int i4 = rr4Var.j;
        this.j = i4;
        this.k = i4 != -1 ? i4 : i3;
        this.l = rr4Var.k;
        this.m = rr4Var.l;
        this.n = rr4Var.m;
        this.o = rr4Var.n;
        this.p = rr4Var.o;
        this.q = rr4Var.q;
        this.r = rr4Var.p;
        this.s = rr4Var.r;
        this.t = rr4Var.s;
        this.u = rr4Var.t;
        this.v = rr4Var.u;
        List list = rr4Var.v;
        this.w = list == null ? Collections.EMPTY_LIST : list;
        qt3 qt3Var = rr4Var.w;
        this.x = qt3Var;
        this.y = rr4Var.x;
        this.z = rr4Var.y;
        this.A = rr4Var.z;
        this.B = rr4Var.A;
        this.C = rr4Var.B;
        this.D = rr4Var.C;
        this.E = rr4Var.D;
        this.F = rr4Var.E;
        int i5 = rr4Var.F;
        this.G = i5 == -1 ? 0 : i5;
        this.H = rr4Var.G;
        float f = rr4Var.H;
        this.I = f == -1.0f ? 1.0f : f;
        this.J = rr4Var.I;
        this.K = rr4Var.J;
        this.L = rr4Var.K;
        this.M = rr4Var.L;
        int i6 = rr4Var.M;
        this.N = i6;
        int i7 = rr4Var.N;
        this.O = i7;
        if (i6 != -1 && i7 != -1) {
            if (Integer.bitCount(i7) == i6) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (!z3) {
                xpb.d(k8f.a("channelCount and channelMask are inconsistent. channelCount=%s, channelMask=%s", Integer.valueOf(i6), Integer.valueOf(i7)));
                throw null;
            }
        }
        this.P = rr4Var.O;
        this.Q = rr4Var.P;
        int i8 = rr4Var.Q;
        this.R = i8 == -1 ? 0 : i8;
        int i9 = rr4Var.R;
        this.S = i9 != -1 ? i9 : 0;
        this.T = rr4Var.S;
        this.U = rr4Var.T;
        this.V = rr4Var.U;
        this.W = rr4Var.V;
        int i10 = rr4Var.W;
        if (i10 == 0 && qt3Var != null) {
            this.X = 1;
        } else {
            this.X = i10;
        }
    }

    public static String c(sr4 sr4Var) {
        float f;
        char c;
        int i;
        String str;
        String str2;
        String str3;
        float f2;
        if (sr4Var == null) {
            return "null";
        }
        int i2 = sr4Var.e;
        bu5 bu5Var = sr4Var.c;
        String str4 = sr4Var.d;
        int i3 = sr4Var.P;
        int i4 = sr4Var.O;
        int i5 = sr4Var.N;
        int i6 = sr4Var.M;
        int i7 = sr4Var.G;
        float f3 = sr4Var.F;
        int i8 = sr4Var.C;
        bo2 bo2Var = sr4Var.L;
        float f4 = sr4Var.I;
        int i9 = sr4Var.E;
        int i10 = sr4Var.D;
        int i11 = sr4Var.B;
        int i12 = sr4Var.A;
        qt3 qt3Var = sr4Var.x;
        String str5 = sr4Var.l;
        float f5 = sr4Var.g;
        int i13 = sr4Var.k;
        String str6 = sr4Var.n;
        String str7 = sr4Var.s;
        int i14 = sr4Var.f;
        c26 c26Var = new c26(String.valueOf(','));
        StringBuilder r = ah4.r("id=");
        r.append(sr4Var.a);
        r.append(", mimeType=");
        r.append(sr4Var.t);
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
        if (qt3Var != null) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            int i15 = 0;
            while (i15 < qt3Var.d) {
                UUID uuid = qt3Var.a[i15].b;
                if (uuid.equals(x61.c)) {
                    linkedHashSet.add("cenc");
                } else if (uuid.equals(x61.d)) {
                    linkedHashSet.add("clearkey");
                } else if (uuid.equals(x61.f)) {
                    linkedHashSet.add("playready");
                } else if (uuid.equals(x61.e)) {
                    linkedHashSet.add("widevine");
                } else if (uuid.equals(x61.b)) {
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
            c26Var.a(r, linkedHashSet.iterator());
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
            String str8 = nkc.a;
            r.append(String.format(Locale.US, "%.3f", objArr));
        }
        if (bo2Var != null) {
            int i16 = bo2Var.f;
            int i17 = bo2Var.e;
            if ((i17 != -1 && i16 != -1) || bo2Var.d()) {
                r.append(", color=");
                if (bo2Var.d()) {
                    String b = bo2.b(bo2Var.a);
                    String a = bo2.a(bo2Var.b);
                    String c2 = bo2.c(bo2Var.c);
                    String str9 = nkc.a;
                    Locale locale = Locale.US;
                    str2 = j10.j(b, "/", a, "/", c2);
                } else {
                    str2 = "NA/NA/NA";
                }
                if (i17 != -1 && i16 != -1) {
                    str3 = ah4.m(i17, i16, "/");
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
        if (sr4Var.H) {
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
        if (!bu5Var.isEmpty()) {
            r.append(", labels=[");
            c26Var.a(r, q1f.b(bu5Var, new y41((byte) 7)).iterator());
            r.append("]");
        }
        if (i2 != 0) {
            r.append(", selectionFlags=[");
            String str10 = nkc.a;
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
            c26Var.a(r, arrayList.iterator());
            r.append("]");
        }
        if (i14 != 0) {
            r.append(", roleFlags=[");
            String str11 = nkc.a;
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
            c26Var.a(r, arrayList2.iterator());
            r.append("]");
        } else {
            i = i14;
        }
        if ((i & 32768) != 0) {
            r.append(", auxiliaryTrackType=");
            int i18 = sr4Var.h;
            String str12 = nkc.a;
            if (i18 != 0) {
                if (i18 != 1) {
                    if (i18 != 2) {
                        if (i18 != 3) {
                            if (i18 == 4) {
                                str = "depth metadata";
                            } else {
                                xpb.d("Unsupported auxiliary track type");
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

    public final rr4 a() {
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

    public final boolean b(sr4 sr4Var) {
        List list = this.w;
        if (list.size() != sr4Var.w.size()) {
            return false;
        }
        for (int i = 0; i < list.size(); i++) {
            if (!Arrays.equals((byte[]) list.get(i), (byte[]) sr4Var.w.get(i))) {
                return false;
            }
        }
        return true;
    }

    public final sr4 d(sr4 sr4Var) {
        sr4 sr4Var2;
        String str;
        bu5 bu5Var;
        String str2;
        qt3 qt3Var;
        int i;
        float f;
        if (this == sr4Var) {
            return this;
        }
        int h = tl7.h(this.t);
        String str3 = sr4Var.a;
        float f2 = sr4Var.g;
        int i2 = sr4Var.V;
        int i3 = sr4Var.W;
        String str4 = sr4Var.b;
        if (str4 == null) {
            str4 = this.b;
        }
        if (!sr4Var.c.isEmpty()) {
            sr4Var2 = sr4Var;
        } else {
            sr4Var2 = this;
        }
        bu5 bu5Var2 = sr4Var2.c;
        if ((h != 3 && h != 1) || (str = sr4Var.d) == null) {
            str = this.d;
        }
        int i4 = this.i;
        if (i4 == -1) {
            i4 = sr4Var.i;
        }
        int i5 = this.j;
        if (i5 == -1) {
            i5 = sr4Var.j;
        }
        String str5 = this.l;
        if (str5 == null) {
            String w = nkc.w(h, sr4Var.l);
            if (nkc.e0(w).length == 1) {
                str5 = w;
            }
        }
        String str6 = this.n;
        if (str6 == null) {
            str6 = sr4Var.n;
        }
        kl7 kl7Var = sr4Var.m;
        kl7 kl7Var2 = this.m;
        if (kl7Var2 != null) {
            kl7Var = kl7Var2.b(kl7Var);
        }
        float f3 = this.F;
        if (f3 == -1.0f) {
            bu5Var = bu5Var2;
            if (h == 2) {
                f3 = sr4Var.F;
            }
        } else {
            bu5Var = bu5Var2;
        }
        int i6 = this.e | sr4Var.e;
        int i7 = this.f | sr4Var.f;
        qt3 qt3Var2 = sr4Var.x;
        ArrayList arrayList = new ArrayList();
        if (qt3Var2 != null) {
            String str7 = qt3Var2.c;
            pt3[] pt3VarArr = qt3Var2.a;
            int length = pt3VarArr.length;
            int i8 = 0;
            while (i8 < length) {
                int i9 = i8;
                pt3 pt3Var = pt3VarArr[i9];
                int i10 = length;
                if (pt3Var.e != null) {
                    arrayList.add(pt3Var);
                }
                i8 = i9 + 1;
                length = i10;
            }
            str2 = str7;
        } else {
            str2 = null;
        }
        qt3 qt3Var3 = this.x;
        if (qt3Var3 != null) {
            if (str2 == null) {
                str2 = qt3Var3.c;
            }
            int size = arrayList.size();
            pt3[] pt3VarArr2 = qt3Var3.a;
            String str8 = str2;
            int length2 = pt3VarArr2.length;
            int i11 = 0;
            while (i11 < length2) {
                int i12 = i11;
                pt3 pt3Var2 = pt3VarArr2[i12];
                int i13 = length2;
                if (pt3Var2.e != null) {
                    UUID uuid = pt3Var2.b;
                    f = f3;
                    int i14 = 0;
                    while (true) {
                        if (i14 < size) {
                            i = size;
                            if (!((pt3) arrayList.get(i14)).b.equals(uuid)) {
                                i14++;
                                size = i;
                            }
                        } else {
                            i = size;
                            arrayList.add(pt3Var2);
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
            qt3Var = null;
        } else {
            qt3Var = new qt3(str2, arrayList);
        }
        rr4 a = a();
        a.a = str3;
        a.b = str4;
        a.c = bu5.q(bu5Var);
        a.d = str;
        a.e = i6;
        a.f = i7;
        a.g = f2;
        a.i = i4;
        a.j = i5;
        a.k = str5;
        a.l = kl7Var;
        a.m = str6;
        a.w = qt3Var;
        a.a(f4);
        a.U = i2;
        a.V = i3;
        return new sr4(a);
    }

    public final boolean equals(Object obj) {
        int i;
        if (this == obj) {
            return true;
        }
        if (obj != null && sr4.class == obj.getClass()) {
            sr4 sr4Var = (sr4) obj;
            int i2 = this.Y;
            if ((i2 == 0 || (i = sr4Var.Y) == 0 || i2 == i) && this.e == sr4Var.e && this.f == sr4Var.f && this.h == sr4Var.h && this.i == sr4Var.i && this.j == sr4Var.j && this.u == sr4Var.u && this.y == sr4Var.y && this.A == sr4Var.A && this.B == sr4Var.B && this.C == sr4Var.C && this.D == sr4Var.D && this.E == sr4Var.E && this.G == sr4Var.G && this.H == sr4Var.H && this.K == sr4Var.K && this.M == sr4Var.M && this.N == sr4Var.N && this.O == sr4Var.O && this.P == sr4Var.P && this.Q == sr4Var.Q && this.R == sr4Var.R && this.S == sr4Var.S && this.T == sr4Var.T && this.V == sr4Var.V && this.W == sr4Var.W && this.X == sr4Var.X && Float.compare(this.F, sr4Var.F) == 0 && Float.compare(this.g, sr4Var.g) == 0 && Float.compare(this.I, sr4Var.I) == 0 && Objects.equals(this.a, sr4Var.a) && Objects.equals(this.b, sr4Var.b) && this.c.equals(sr4Var.c) && Objects.equals(this.l, sr4Var.l) && Objects.equals(this.n, sr4Var.n) && Objects.equals(this.s, sr4Var.s) && Objects.equals(this.t, sr4Var.t) && Objects.equals(this.d, sr4Var.d) && Arrays.equals(this.J, sr4Var.J) && Objects.equals(this.m, sr4Var.m) && Objects.equals(this.L, sr4Var.L) && Objects.equals(this.x, sr4Var.x) && b(sr4Var)) {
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
            kl7 kl7Var = this.m;
            if (kl7Var == null) {
                hashCode5 = 0;
            } else {
                hashCode5 = kl7Var.hashCode();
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
        return gp9.l(sb, this.P, "])");
    }
}
