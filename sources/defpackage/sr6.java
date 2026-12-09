package defpackage;

import android.util.LongSparseArray;
import android.util.SparseArray;
import j$.util.DesugarCollections;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
public final class sr6 implements ma4 {
    public static final byte[] r0 = {49, 10, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 10};
    public static final byte[] s0;
    public static final byte[] t0;
    public static final byte[] u0;
    public static final UUID v0;
    public static final Map w0;
    public or6 A;
    public rr6 B;
    public boolean C;
    public int D;
    public long E;
    public final SparseArray F;
    public boolean G;
    public long H;
    public int I;
    public long J;
    public long K;
    public int L;
    public boolean M;
    public long N;
    public long O;
    public long P;
    public boolean Q;
    public long R;
    public boolean S;
    public long T;
    public boolean U;
    public byte V;
    public long W;
    public long X;
    public int Y;
    public int Z;
    public final id3 a;
    public int[] a0;
    public final tlc b;
    public int b0;
    public final SparseArray c;
    public int c0;
    public final LongSparseArray d;
    public int d0;
    public final boolean e;
    public int e0;
    public final boolean f;
    public boolean f0;
    public final boolean g;
    public long g0;
    public final dnb h;
    public int h0;
    public final z58 i;
    public int i0;
    public final z58 j;
    public int j0;
    public final z58 k;
    public boolean k0;
    public final z58 l;
    public boolean l0;
    public final z58 m;
    public boolean m0;
    public final z58 n;
    public short n0;
    public final z58 o;
    public byte o0;
    public final z58 p;
    public boolean p0;
    public final z58 q;
    public oa4 q0;
    public final z58 r;
    public ByteBuffer s;
    public long t;
    public long u;
    public long v;
    public long w;
    public long x;
    public boolean y;
    public boolean z;

    static {
        String str = wkc.a;
        s0 = "Format: Start, End, ReadOrder, Layer, Style, Name, MarginL, MarginR, MarginV, Effect, Text".getBytes(StandardCharsets.UTF_8);
        t0 = new byte[]{68, 105, 97, 108, 111, 103, 117, 101, 58, 32, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44};
        u0 = new byte[]{87, 69, 66, 86, 84, 84, 10, 10, 48, 48, 58, 48, 48, 58, 48, 48, 46, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 46, 48, 48, 48, 10};
        v0 = new UUID(72057594037932032L, -9223371306706625679L);
        HashMap hashMap = new HashMap();
        nq1.r(0, hashMap, "htc_video_rotA-000", 90, "htc_video_rotA-090");
        nq1.r(180, hashMap, "htc_video_rotA-180", 270, "htc_video_rotA-270");
        w0 = DesugarCollections.unmodifiableMap(hashMap);
    }

    public sr6(dnb dnbVar, int i) {
        boolean z;
        id3 id3Var = new id3();
        this.u = -1L;
        this.v = -9223372036854775807L;
        this.w = -9223372036854775807L;
        this.x = -9223372036854775807L;
        this.H = -9223372036854775807L;
        this.I = -1;
        this.J = -1L;
        this.K = -1L;
        this.L = -1;
        this.N = -1L;
        this.O = -1L;
        this.P = -1L;
        this.R = -1L;
        this.T = -9223372036854775807L;
        this.a = id3Var;
        id3Var.d = new tm4(this, (byte) 14);
        this.h = dnbVar;
        this.F = new SparseArray();
        if ((i & 1) == 0) {
            z = true;
        } else {
            z = false;
        }
        this.e = z;
        this.g = (i & 2) == 0;
        this.f = true;
        this.b = new tlc();
        this.d = new LongSparseArray();
        this.c = new SparseArray();
        this.k = new z58(4);
        this.l = new z58(ByteBuffer.allocate(4).putInt(-1).array());
        this.m = new z58(4);
        this.i = new z58(yod.a);
        this.j = new z58(4);
        this.n = new z58();
        this.o = new z58();
        this.p = new z58(8);
        this.q = new z58();
        this.r = new z58();
        this.a0 = new int[1];
        this.z = true;
    }

    public static byte[] j(long j, long j2, String str) {
        boolean z;
        if (j != -9223372036854775807L) {
            z = true;
        } else {
            z = false;
        }
        p5f.f(z);
        int i = (int) (j / 3600000000L);
        long j3 = j - (i * 3600000000L);
        int i2 = (int) (j3 / 60000000);
        long j4 = j3 - (i2 * 60000000);
        int i3 = (int) (j4 / 1000000);
        String format = String.format(Locale.US, str, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf((int) ((j4 - (i3 * 1000000)) / j2)));
        String str2 = wkc.a;
        return format.getBytes(StandardCharsets.UTF_8);
    }

    @Override
    public final int b(na4 na4Var, e31 e31Var) {
        int i = 0;
        this.U = false;
        boolean z = true;
        while (z) {
            if (this.U) {
                return 0;
            }
            md3 md3Var = (md3) na4Var;
            boolean a = this.a.a(md3Var);
            if (a) {
                long j = md3Var.d;
                if (this.Q) {
                    this.R = j;
                    e31Var.a = this.P;
                    this.Q = false;
                    return 1;
                }
                if (this.S) {
                    long j2 = this.R;
                    if (j2 != -1) {
                        e31Var.a = j2;
                        this.R = -1L;
                        return 1;
                    }
                }
                long j3 = ((md3) na4Var).d;
                if (this.M) {
                    this.O = j3;
                    e31Var.a = this.N;
                    this.M = false;
                    return 1;
                } else if (this.C) {
                    long j4 = this.O;
                    if (j4 != -1) {
                        e31Var.a = j4;
                        this.O = -1L;
                        return 1;
                    }
                } else {
                    continue;
                }
            }
            z = a;
        }
        while (true) {
            SparseArray sparseArray = this.c;
            if (i < sparseArray.size()) {
                rr6 rr6Var = (rr6) sparseArray.valueAt(i);
                rr6Var.d0.getClass();
                sec secVar = rr6Var.W;
                if (secVar != null) {
                    secVar.a(rr6Var.d0, rr6Var.l);
                }
                i++;
            } else {
                return -1;
            }
        }
    }

    @Override
    public final boolean c(na4 na4Var) {
        long q0;
        int i;
        qd qdVar = new qd((byte) 15);
        z58 z58Var = (z58) qdVar.c;
        md3 md3Var = (md3) na4Var;
        long j = md3Var.c;
        int i2 = (j > (-1L) ? 1 : (j == (-1L) ? 0 : -1));
        long j2 = 1024;
        if (i2 != 0 && j <= 1024) {
            j2 = j;
        }
        int i3 = (int) j2;
        md3Var.d(z58Var.a, 0, 4, false);
        long C = z58Var.C();
        qdVar.b = 4;
        while (true) {
            if (C != 440786851) {
                int i4 = qdVar.b + 1;
                qdVar.b = i4;
                if (i4 == i3) {
                    break;
                }
                md3Var.d(z58Var.a, 0, 1, false);
                C = ((C << 8) & (-256)) | (z58Var.a[0] & 255);
            } else {
                long q02 = qdVar.q0(md3Var);
                long j3 = qdVar.b;
                if (q02 != Long.MIN_VALUE && (i2 == 0 || j3 + q02 < j)) {
                    while (true) {
                        int i5 = (qdVar.b > (j3 + q02) ? 1 : (qdVar.b == (j3 + q02) ? 0 : -1));
                        if (i5 < 0) {
                            if (qdVar.q0(md3Var) == Long.MIN_VALUE || (q0 = qdVar.q0(md3Var)) < 0 || q0 > 2147483647L) {
                                break;
                            } else if (i != 0) {
                                int i6 = (int) q0;
                                md3Var.a(i6, false);
                                qdVar.b += i6;
                            }
                        } else if (i5 == 0) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override
    public final void d(long j, long j2) {
        this.T = -9223372036854775807L;
        this.V = (byte) 0;
        id3 id3Var = this.a;
        id3Var.e = (byte) 0;
        id3Var.b.clear();
        tlc tlcVar = id3Var.c;
        tlcVar.a = false;
        tlcVar.b = 0;
        tlc tlcVar2 = this.b;
        tlcVar2.a = false;
        tlcVar2.b = 0;
        o();
        this.G = false;
        this.H = -9223372036854775807L;
        this.I = -1;
        this.J = -1L;
        this.K = -1L;
        if (!this.C) {
            this.F.clear();
        }
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.c;
            if (i < sparseArray.size()) {
                sec secVar = ((rr6) sparseArray.valueAt(i)).W;
                if (secVar != null) {
                    secVar.b = false;
                    secVar.c = 0;
                }
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final List e() {
        au5 au5Var = cu5.b;
        return mh9.e;
    }

    @Override
    public final void f(oa4 oa4Var) {
        if (this.g) {
            oa4Var = new hl4(oa4Var, this.h);
        }
        this.q0 = oa4Var;
    }

    public final void g(int i) {
        if (this.G) {
            return;
        }
        throw c68.a("Element " + i + " must be in a Cues", null);
    }

    public final void h(int i) {
        if (this.B != null) {
            return;
        }
        throw c68.a("Element " + i + " must be in a TrackEntry", null);
    }

    public final void i(defpackage.rr6 r18, long r19, int r21, int r22, int r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sr6.i(rr6, long, int, int, int):void");
    }

    public final or6 k(int i) {
        or6 or6Var = this.A;
        if (or6Var != null) {
            return or6Var;
        }
        throw c68.a("Element " + i + " must be in an EditionEntry", null);
    }

    public final void l() {
        if (this.z) {
            if (this.P == -1 || this.S) {
                int i = 0;
                while (true) {
                    SparseArray sparseArray = this.c;
                    if (i < sparseArray.size()) {
                        if (((rr6) sparseArray.valueAt(i)).X) {
                            return;
                        }
                        i++;
                    } else {
                        oa4 oa4Var = this.q0;
                        oa4Var.getClass();
                        oa4Var.A();
                        this.z = false;
                        return;
                    }
                }
            }
        }
    }

    public final void m() {
        if (this.C) {
            return;
        }
        if (this.e && this.N != -1) {
            this.M = true;
            return;
        }
        oa4 oa4Var = this.q0;
        oa4Var.getClass();
        oa4Var.x0(new yd0(this.x));
        this.C = true;
    }

    public final void n(md3 md3Var, int i) {
        z58 z58Var = this.k;
        if (z58Var.c >= i) {
            return;
        }
        byte[] bArr = z58Var.a;
        if (bArr.length < i) {
            z58Var.c(Math.max(bArr.length << 1, i));
        }
        byte[] bArr2 = z58Var.a;
        int i2 = z58Var.c;
        md3Var.c(bArr2, i2, i - i2, false);
        z58Var.M(i);
    }

    public final void o() {
        this.h0 = 0;
        this.i0 = 0;
        this.j0 = 0;
        this.k0 = false;
        this.l0 = false;
        this.m0 = false;
        this.n0 = (short) 0;
        this.o0 = (byte) 0;
        this.p0 = false;
        this.n.K(0);
    }

    public final long p(long j) {
        long j2 = this.v;
        if (j2 != -9223372036854775807L) {
            String str = wkc.a;
            return wkc.b0(j, j2, 1000L, RoundingMode.DOWN);
        }
        throw c68.a("Can't scale timecode prior to timecodeScale being set.", null);
    }

    public final void q(defpackage.rr6 r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sr6.q(rr6):void");
    }

    public final int r(md3 md3Var, rr6 rr6Var, int i, boolean z) {
        int f;
        int f2;
        int i2;
        boolean z2;
        boolean z3;
        short s;
        if ("S_TEXT/UTF8".equals(rr6Var.c)) {
            s(md3Var, r0, i);
            int i3 = this.i0;
            o();
            return i3;
        } else if (!"S_TEXT/ASS".equals(rr6Var.c) && !"S_TEXT/SSA".equals(rr6Var.c)) {
            if ("S_TEXT/WEBVTT".equals(rr6Var.c)) {
                s(md3Var, u0, i);
                int i4 = this.i0;
                o();
                return i4;
            }
            if (rr6Var.X) {
                rr6Var.e0.getClass();
                ur4 h = xcd.h(md3Var, i, rr6Var.e0);
                rr6Var.e0 = h;
                rr6Var.d0.g(h);
                rr6Var.X = false;
                l();
            }
            jac jacVar = rr6Var.d0;
            boolean z4 = this.k0;
            z58 z58Var = this.n;
            int i5 = 2;
            boolean z5 = true;
            if (!z4) {
                boolean z6 = rr6Var.j;
                z58 z58Var2 = this.k;
                if (z6) {
                    this.d0 &= -1073741825;
                    int i6 = 128;
                    if (!this.l0) {
                        md3Var.c(z58Var2.a, 0, 1, false);
                        this.h0++;
                        byte b = z58Var2.a[0];
                        if ((b & 128) != 128) {
                            this.o0 = b;
                            this.l0 = true;
                        } else {
                            throw c68.a("Extension bit is set in signal byte", null);
                        }
                    }
                    byte b2 = this.o0;
                    if ((b2 & 1) == 1) {
                        if ((b2 & 2) == 2) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        this.d0 |= 1073741824;
                        if (!this.p0) {
                            z58 z58Var3 = this.p;
                            md3Var.c(z58Var3.a, 0, 8, false);
                            this.h0 += 8;
                            this.p0 = true;
                            byte[] bArr = z58Var2.a;
                            if (!z3) {
                                i6 = 0;
                            }
                            bArr[0] = (byte) (i6 | 8);
                            z58Var2.N(0);
                            jacVar.b(z58Var2, 1, 1);
                            this.i0++;
                            z58Var3.N(0);
                            jacVar.b(z58Var3, 8, 1);
                            this.i0 += 8;
                        }
                        if (z3) {
                            if (!this.m0) {
                                md3Var.c(z58Var2.a, 0, 1, false);
                                this.h0++;
                                z58Var2.N(0);
                                this.n0 = z58Var2.A();
                                this.m0 = true;
                            }
                            int i7 = this.n0 << 2;
                            z58Var2.K(i7);
                            md3Var.c(z58Var2.a, 0, i7, false);
                            this.h0 += i7;
                            short s2 = (short) ((this.n0 / 2) + 1);
                            int i8 = (s2 * 6) + 2;
                            ByteBuffer byteBuffer = this.s;
                            if (byteBuffer == null || byteBuffer.capacity() < i8) {
                                this.s = ByteBuffer.allocate(i8);
                            }
                            this.s.position(0);
                            this.s.putShort(s2);
                            int i9 = 0;
                            int i10 = 0;
                            while (true) {
                                s = this.n0;
                                if (i9 >= s) {
                                    break;
                                }
                                int E = z58Var2.E();
                                int i11 = i9 % 2;
                                int i12 = i5;
                                ByteBuffer byteBuffer2 = this.s;
                                int i13 = E - i10;
                                if (i11 == 0) {
                                    byteBuffer2.putShort((short) i13);
                                } else {
                                    byteBuffer2.putInt(i13);
                                }
                                i9++;
                                i10 = E;
                                i5 = i12;
                            }
                            i2 = i5;
                            int i14 = (i - this.h0) - i10;
                            int i15 = s % 2;
                            ByteBuffer byteBuffer3 = this.s;
                            if (i15 == 1) {
                                byteBuffer3.putInt(i14);
                            } else {
                                byteBuffer3.putShort((short) i14);
                                this.s.putInt(0);
                            }
                            byte[] array = this.s.array();
                            z58 z58Var4 = this.q;
                            z58Var4.L(i8, array);
                            jacVar.b(z58Var4, i8, 1);
                            this.i0 += i8;
                        }
                    }
                    i2 = 2;
                } else {
                    i2 = 2;
                    byte[] bArr2 = rr6Var.k;
                    if (bArr2 != null) {
                        z58Var.L(bArr2.length, bArr2);
                    }
                }
                if ("A_OPUS".equals(rr6Var.c)) {
                    z2 = z;
                } else if (rr6Var.h > 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    this.d0 |= 268435456;
                    this.r.K(0);
                    int i16 = (z58Var.c + i) - this.h0;
                    z58Var2.K(4);
                    byte[] bArr3 = z58Var2.a;
                    bArr3[0] = (byte) ((i16 >> 24) & 255);
                    bArr3[1] = (byte) ((i16 >> 16) & 255);
                    bArr3[i2] = (byte) ((i16 >> 8) & 255);
                    bArr3[3] = (byte) (i16 & 255);
                    jacVar.b(z58Var2, 4, i2);
                    this.i0 += 4;
                }
                this.k0 = true;
            }
            int i17 = i + z58Var.c;
            if (!"V_MPEG4/ISO/AVC".equals(rr6Var.c) && !"V_MPEGH/ISO/HEVC".equals(rr6Var.c)) {
                if (rr6Var.W != null) {
                    if (z58Var.c != 0) {
                        z5 = false;
                    }
                    p5f.p(z5);
                    rr6Var.W.c(md3Var);
                }
                while (true) {
                    int i18 = this.h0;
                    if (i18 >= i17) {
                        break;
                    }
                    int i19 = i17 - i18;
                    int a = z58Var.a();
                    if (a > 0) {
                        f2 = Math.min(i19, a);
                        jacVar.e(f2, z58Var);
                    } else {
                        f2 = jacVar.f(md3Var, i19, false);
                    }
                    this.h0 += f2;
                    this.i0 += f2;
                }
            } else {
                z58 z58Var5 = this.j;
                byte[] bArr4 = z58Var5.a;
                bArr4[0] = 0;
                bArr4[1] = 0;
                bArr4[2] = 0;
                int i20 = rr6Var.f0;
                int i21 = 4 - i20;
                while (this.h0 < i17) {
                    int i22 = this.j0;
                    if (i22 == 0) {
                        int min = Math.min(i20, z58Var.a());
                        md3Var.c(bArr4, i21 + min, i20 - min, false);
                        if (min > 0) {
                            z58Var.k(i21, min, bArr4);
                        }
                        this.h0 += i20;
                        z58Var5.N(0);
                        this.j0 = z58Var5.E();
                        z58 z58Var6 = this.i;
                        z58Var6.N(0);
                        jacVar.e(4, z58Var6);
                        this.i0 += 4;
                    } else {
                        int a2 = z58Var.a();
                        if (a2 > 0) {
                            f = Math.min(i22, a2);
                            jacVar.e(f, z58Var);
                        } else {
                            f = jacVar.f(md3Var, i22, false);
                        }
                        this.h0 += f;
                        this.i0 += f;
                        this.j0 -= f;
                    }
                }
            }
            if ("A_VORBIS".equals(rr6Var.c)) {
                z58 z58Var7 = this.l;
                z58Var7.N(0);
                jacVar.e(4, z58Var7);
                this.i0 += 4;
            }
            int i23 = this.i0;
            o();
            return i23;
        } else {
            s(md3Var, t0, i);
            int i24 = this.i0;
            o();
            return i24;
        }
    }

    public final void s(md3 md3Var, byte[] bArr, int i) {
        int length = bArr.length + i;
        z58 z58Var = this.o;
        byte[] bArr2 = z58Var.a;
        if (bArr2.length < length) {
            byte[] copyOf = Arrays.copyOf(bArr, length + i);
            z58Var.L(copyOf.length, copyOf);
        } else {
            System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        }
        md3Var.c(z58Var.a, bArr.length, i, false);
        z58Var.N(0);
        z58Var.M(length);
    }

    @Override
    public final ma4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
