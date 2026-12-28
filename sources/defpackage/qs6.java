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
public final class qs6 implements wb4 {
    public static final byte[] r0 = {49, 10, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 10};
    public static final byte[] s0;
    public static final byte[] t0;
    public static final byte[] u0;
    public static final UUID v0;
    public static final Map w0;
    public ms6 A;
    public ps6 B;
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
    public final q8f b;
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
    public final vmb h;
    public int h0;
    public final z68 i;
    public int i0;
    public final z68 j;
    public int j0;
    public final z68 k;
    public boolean k0;
    public final z68 l;
    public boolean l0;
    public final z68 m;
    public boolean m0;
    public final z68 n;
    public short n0;
    public final z68 o;
    public byte o0;
    public final z68 p;
    public boolean p0;
    public final z68 q;
    public yb4 q0;
    public final z68 r;
    public ByteBuffer s;
    public long t;
    public long u;
    public long v;
    public long w;
    public long x;
    public boolean y;
    public boolean z;

    static {
        String str = t7f.a;
        s0 = "Format: Start, End, ReadOrder, Layer, Style, Name, MarginL, MarginR, MarginV, Effect, Text".getBytes(StandardCharsets.UTF_8);
        t0 = new byte[]{68, 105, 97, 108, 111, 103, 117, 101, 58, 32, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44};
        u0 = new byte[]{87, 69, 66, 86, 84, 84, 10, 10, 48, 48, 58, 48, 48, 58, 48, 48, 46, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 46, 48, 48, 48, 10};
        v0 = new UUID(72057594037932032L, -9223371306706625679L);
        HashMap hashMap = new HashMap();
        mq1.p(0, hashMap, "htc_video_rotA-000", 90, "htc_video_rotA-090");
        mq1.p(180, hashMap, "htc_video_rotA-180", 270, "htc_video_rotA-270");
        w0 = DesugarCollections.unmodifiableMap(hashMap);
    }

    public qs6(vmb vmbVar, int i) {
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
        id3Var.d = new mk4(this);
        this.h = vmbVar;
        this.F = new SparseArray();
        if ((i & 1) == 0) {
            z = true;
        } else {
            z = false;
        }
        this.e = z;
        this.g = (i & 2) == 0;
        this.f = true;
        this.b = new q8f();
        this.d = new LongSparseArray();
        this.c = new SparseArray();
        this.k = new z68(4);
        this.l = new z68(ByteBuffer.allocate(4).putInt(-1).array());
        this.m = new z68(4);
        this.i = new z68(aeg.a);
        this.j = new z68(4);
        this.n = new z68();
        this.o = new z68();
        this.p = new z68(8);
        this.q = new z68();
        this.r = new z68();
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
        evh.f(z);
        int i = (int) (j / 3600000000L);
        long j3 = j - (i * 3600000000L);
        int i2 = (int) (j3 / 60000000);
        long j4 = j3 - (i2 * 60000000);
        int i3 = (int) (j4 / 1000000);
        String format = String.format(Locale.US, str, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf((int) ((j4 - (i3 * 1000000)) / j2)));
        String str2 = t7f.a;
        return format.getBytes(StandardCharsets.UTF_8);
    }

    @Override
    public final int b(xb4 xb4Var, o31 o31Var) {
        int i = 0;
        this.U = false;
        boolean z = true;
        while (z) {
            if (this.U) {
                return 0;
            }
            sd3 sd3Var = (sd3) xb4Var;
            boolean a = this.a.a(sd3Var);
            if (a) {
                long j = sd3Var.d;
                if (this.Q) {
                    this.R = j;
                    o31Var.a = this.P;
                    this.Q = false;
                    return 1;
                }
                if (this.S) {
                    long j2 = this.R;
                    if (j2 != -1) {
                        o31Var.a = j2;
                        this.R = -1L;
                        return 1;
                    }
                }
                long j3 = ((sd3) xb4Var).d;
                if (this.M) {
                    this.O = j3;
                    o31Var.a = this.N;
                    this.M = false;
                    return 1;
                } else if (this.C) {
                    long j4 = this.O;
                    if (j4 != -1) {
                        o31Var.a = j4;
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
                ps6 ps6Var = (ps6) sparseArray.valueAt(i);
                ps6Var.d0.getClass();
                j1f j1fVar = ps6Var.W;
                if (j1fVar != null) {
                    j1fVar.a(ps6Var.d0, ps6Var.l);
                }
                i++;
            } else {
                return -1;
            }
        }
    }

    @Override
    public final boolean c(xb4 xb4Var) {
        long R;
        int i;
        ne neVar = new ne((byte) 15);
        z68 z68Var = (z68) neVar.c;
        sd3 sd3Var = (sd3) xb4Var;
        long j = sd3Var.c;
        int i2 = (j > (-1L) ? 1 : (j == (-1L) ? 0 : -1));
        long j2 = 1024;
        if (i2 != 0 && j <= 1024) {
            j2 = j;
        }
        int i3 = (int) j2;
        sd3Var.i(z68Var.a, 0, 4, false);
        long C = z68Var.C();
        neVar.b = 4;
        while (true) {
            if (C != 440786851) {
                int i4 = neVar.b + 1;
                neVar.b = i4;
                if (i4 == i3) {
                    break;
                }
                sd3Var.i(z68Var.a, 0, 1, false);
                C = ((C << 8) & (-256)) | (z68Var.a[0] & 255);
            } else {
                long R2 = neVar.R(sd3Var);
                long j3 = neVar.b;
                if (R2 != Long.MIN_VALUE && (i2 == 0 || j3 + R2 < j)) {
                    while (true) {
                        int i5 = (neVar.b > (j3 + R2) ? 1 : (neVar.b == (j3 + R2) ? 0 : -1));
                        if (i5 < 0) {
                            if (neVar.R(sd3Var) == Long.MIN_VALUE || (R = neVar.R(sd3Var)) < 0 || R > 2147483647L) {
                                break;
                            } else if (i != 0) {
                                int i6 = (int) R;
                                sd3Var.a(i6, false);
                                neVar.b += i6;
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
        q8f q8fVar = id3Var.c;
        q8fVar.a = false;
        q8fVar.b = 0;
        q8f q8fVar2 = this.b;
        q8fVar2.a = false;
        q8fVar2.b = 0;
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
                j1f j1fVar = ((ps6) sparseArray.valueAt(i)).W;
                if (j1fVar != null) {
                    j1fVar.b = false;
                    j1fVar.c = 0;
                }
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final List e() {
        xr4 xr4Var = dv5.b;
        return oh9.e;
    }

    @Override
    public final void f(yb4 yb4Var) {
        if (this.g) {
            yb4Var = new sm4(yb4Var, this.h);
        }
        this.q0 = yb4Var;
    }

    public final void g(int i) {
        if (this.G) {
            return;
        }
        throw c78.a("Element " + i + " must be in a Cues", null);
    }

    public final void h(int i) {
        if (this.B != null) {
            return;
        }
        throw c78.a("Element " + i + " must be in a TrackEntry", null);
    }

    public final void i(defpackage.ps6 r18, long r19, int r21, int r22, int r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qs6.i(ps6, long, int, int, int):void");
    }

    public final ms6 k(int i) {
        ms6 ms6Var = this.A;
        if (ms6Var != null) {
            return ms6Var;
        }
        throw c78.a("Element " + i + " must be in an EditionEntry", null);
    }

    public final void l() {
        if (this.z) {
            if (this.P == -1 || this.S) {
                int i = 0;
                while (true) {
                    SparseArray sparseArray = this.c;
                    if (i < sparseArray.size()) {
                        if (((ps6) sparseArray.valueAt(i)).X) {
                            return;
                        }
                        i++;
                    } else {
                        yb4 yb4Var = this.q0;
                        yb4Var.getClass();
                        yb4Var.n0();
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
        yb4 yb4Var = this.q0;
        yb4Var.getClass();
        yb4Var.Z0(new pe0(this.x));
        this.C = true;
    }

    public final void n(sd3 sd3Var, int i) {
        z68 z68Var = this.k;
        if (z68Var.c >= i) {
            return;
        }
        byte[] bArr = z68Var.a;
        if (bArr.length < i) {
            z68Var.c(Math.max(bArr.length << 1, i));
        }
        byte[] bArr2 = z68Var.a;
        int i2 = z68Var.c;
        sd3Var.g(bArr2, i2, i - i2, false);
        z68Var.M(i);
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
            String str = t7f.a;
            return t7f.g0(j, j2, 1000L, RoundingMode.DOWN);
        }
        throw c78.a("Can't scale timecode prior to timecodeScale being set.", null);
    }

    public final void q(defpackage.ps6 r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qs6.q(ps6):void");
    }

    public final int r(sd3 sd3Var, ps6 ps6Var, int i, boolean z) {
        int f;
        int f2;
        int i2;
        boolean z2;
        boolean z3;
        short s;
        if ("S_TEXT/UTF8".equals(ps6Var.c)) {
            s(sd3Var, r0, i);
            int i3 = this.i0;
            o();
            return i3;
        } else if (!"S_TEXT/ASS".equals(ps6Var.c) && !"S_TEXT/SSA".equals(ps6Var.c)) {
            if ("S_TEXT/WEBVTT".equals(ps6Var.c)) {
                s(sd3Var, u0, i);
                int i4 = this.i0;
                o();
                return i4;
            }
            if (ps6Var.X) {
                ps6Var.e0.getClass();
                dt4 h = bbg.h(sd3Var, i, ps6Var.e0);
                ps6Var.e0 = h;
                ps6Var.d0.g(h);
                ps6Var.X = false;
                l();
            }
            axe axeVar = ps6Var.d0;
            boolean z4 = this.k0;
            z68 z68Var = this.n;
            int i5 = 2;
            boolean z5 = true;
            if (!z4) {
                boolean z6 = ps6Var.j;
                z68 z68Var2 = this.k;
                if (z6) {
                    this.d0 &= -1073741825;
                    int i6 = 128;
                    if (!this.l0) {
                        sd3Var.g(z68Var2.a, 0, 1, false);
                        this.h0++;
                        byte b = z68Var2.a[0];
                        if ((b & 128) != 128) {
                            this.o0 = b;
                            this.l0 = true;
                        } else {
                            throw c78.a("Extension bit is set in signal byte", null);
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
                            z68 z68Var3 = this.p;
                            sd3Var.g(z68Var3.a, 0, 8, false);
                            this.h0 += 8;
                            this.p0 = true;
                            byte[] bArr = z68Var2.a;
                            if (!z3) {
                                i6 = 0;
                            }
                            bArr[0] = (byte) (i6 | 8);
                            z68Var2.N(0);
                            axeVar.b(z68Var2, 1, 1);
                            this.i0++;
                            z68Var3.N(0);
                            axeVar.b(z68Var3, 8, 1);
                            this.i0 += 8;
                        }
                        if (z3) {
                            if (!this.m0) {
                                sd3Var.g(z68Var2.a, 0, 1, false);
                                this.h0++;
                                z68Var2.N(0);
                                this.n0 = z68Var2.A();
                                this.m0 = true;
                            }
                            int i7 = this.n0 << 2;
                            z68Var2.K(i7);
                            sd3Var.g(z68Var2.a, 0, i7, false);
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
                                int E = z68Var2.E();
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
                            z68 z68Var4 = this.q;
                            z68Var4.L(i8, array);
                            axeVar.b(z68Var4, i8, 1);
                            this.i0 += i8;
                        }
                    }
                    i2 = 2;
                } else {
                    i2 = 2;
                    byte[] bArr2 = ps6Var.k;
                    if (bArr2 != null) {
                        z68Var.L(bArr2.length, bArr2);
                    }
                }
                if ("A_OPUS".equals(ps6Var.c)) {
                    z2 = z;
                } else if (ps6Var.h > 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    this.d0 |= 268435456;
                    this.r.K(0);
                    int i16 = (z68Var.c + i) - this.h0;
                    z68Var2.K(4);
                    byte[] bArr3 = z68Var2.a;
                    bArr3[0] = (byte) ((i16 >> 24) & 255);
                    bArr3[1] = (byte) ((i16 >> 16) & 255);
                    bArr3[i2] = (byte) ((i16 >> 8) & 255);
                    bArr3[3] = (byte) (i16 & 255);
                    axeVar.b(z68Var2, 4, i2);
                    this.i0 += 4;
                }
                this.k0 = true;
            }
            int i17 = i + z68Var.c;
            if (!"V_MPEG4/ISO/AVC".equals(ps6Var.c) && !"V_MPEGH/ISO/HEVC".equals(ps6Var.c)) {
                if (ps6Var.W != null) {
                    if (z68Var.c != 0) {
                        z5 = false;
                    }
                    evh.q(z5);
                    ps6Var.W.c(sd3Var);
                }
                while (true) {
                    int i18 = this.h0;
                    if (i18 >= i17) {
                        break;
                    }
                    int i19 = i17 - i18;
                    int a = z68Var.a();
                    if (a > 0) {
                        f2 = Math.min(i19, a);
                        axeVar.e(f2, z68Var);
                    } else {
                        f2 = axeVar.f(sd3Var, i19, false);
                    }
                    this.h0 += f2;
                    this.i0 += f2;
                }
            } else {
                z68 z68Var5 = this.j;
                byte[] bArr4 = z68Var5.a;
                bArr4[0] = 0;
                bArr4[1] = 0;
                bArr4[2] = 0;
                int i20 = ps6Var.f0;
                int i21 = 4 - i20;
                while (this.h0 < i17) {
                    int i22 = this.j0;
                    if (i22 == 0) {
                        int min = Math.min(i20, z68Var.a());
                        sd3Var.g(bArr4, i21 + min, i20 - min, false);
                        if (min > 0) {
                            z68Var.k(i21, min, bArr4);
                        }
                        this.h0 += i20;
                        z68Var5.N(0);
                        this.j0 = z68Var5.E();
                        z68 z68Var6 = this.i;
                        z68Var6.N(0);
                        axeVar.e(4, z68Var6);
                        this.i0 += 4;
                    } else {
                        int a2 = z68Var.a();
                        if (a2 > 0) {
                            f = Math.min(i22, a2);
                            axeVar.e(f, z68Var);
                        } else {
                            f = axeVar.f(sd3Var, i22, false);
                        }
                        this.h0 += f;
                        this.i0 += f;
                        this.j0 -= f;
                    }
                }
            }
            if ("A_VORBIS".equals(ps6Var.c)) {
                z68 z68Var7 = this.l;
                z68Var7.N(0);
                axeVar.e(4, z68Var7);
                this.i0 += 4;
            }
            int i23 = this.i0;
            o();
            return i23;
        } else {
            s(sd3Var, t0, i);
            int i24 = this.i0;
            o();
            return i24;
        }
    }

    public final void s(sd3 sd3Var, byte[] bArr, int i) {
        int length = bArr.length + i;
        z68 z68Var = this.o;
        byte[] bArr2 = z68Var.a;
        if (bArr2.length < length) {
            byte[] copyOf = Arrays.copyOf(bArr, length + i);
            z68Var.L(copyOf.length, copyOf);
        } else {
            System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        }
        sd3Var.g(z68Var.a, bArr.length, i, false);
        z68Var.N(0);
        z68Var.M(length);
    }

    @Override
    public final wb4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
