package defpackage;

import android.content.Context;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaCryptoException;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.os.Trace;
import j$.util.Objects;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
public abstract class r07 extends qj0 {
    public static final byte[] c1 = {0, 0, 1, 103, 66, -64, 11, -38, 37, -112, 0, 0, 1, 104, -50, 15, 19, 32, 0, 0, 1, 101, -120, -124, 13, -50, 113, 24, -96, 0, 47, -65, 28, 49, -61, 39, 93, 120};
    public boolean A0;
    public boolean B0;
    public boolean C0;
    public boolean D0;
    public byte E0;
    public byte F0;
    public byte G0;
    public boolean H0;
    public boolean I0;
    public boolean J0;
    public long K0;
    public long L0;
    public boolean M0;
    public final Context N;
    public boolean N0;
    public final j07 O;
    public boolean O0;
    public final bf3 P;
    public boolean P0;
    public final bf3 Q;
    public jd4 Q0;
    public final bf3 R;
    public ye3 R0;
    public final vj0 S;
    public q07 S0;
    public final MediaCodec.BufferInfo T;
    public long T0;
    public final ArrayDeque U;
    public boolean U0;
    public final s78 V;
    public boolean V0;
    public final AtomicInteger W;
    public boolean W0;
    public ix4 X;
    public long X0;
    public ix4 Y;
    public long Y0;
    public fy3 Z;
    public gp2 Z0;
    public fy3 a0;
    public gp2 a1;
    public ee4 b0;
    public n16 b1;
    public MediaCrypto c0;
    public float d0;
    public float e0;
    public k07 f0;
    public ix4 g0;
    public MediaFormat h0;
    public boolean i0;
    public float j0;
    public ArrayDeque k0;
    public p07 l0;
    public o07 m0;
    public byte n0;
    public boolean o0;
    public boolean p0;
    public boolean q0;
    public boolean r0;
    public boolean s0;
    public long t0;
    public boolean u0;
    public long v0;
    public int w0;
    public int x0;
    public ByteBuffer y0;
    public boolean z0;

    public r07(Context context, int i, j07 j07Var) {
        super(i);
        this.N = context.getApplicationContext();
        this.O = j07Var;
        this.W = new AtomicInteger();
        this.P = new bf3(0, 0);
        this.Q = new bf3(0, 0);
        this.R = new bf3(2, 0);
        ?? bf3Var = new bf3(2, 0);
        bf3Var.w = (byte) 32;
        this.S = bf3Var;
        this.T = new MediaCodec.BufferInfo();
        this.d0 = 1.0f;
        this.e0 = 1.0f;
        this.U = new ArrayDeque();
        this.S0 = q07.i;
        bf3Var.b(0);
        bf3Var.c.order(ByteOrder.nativeOrder());
        ?? obj = new Object();
        obj.a = h50.a;
        obj.c = 0;
        obj.b = 2;
        this.V = obj;
        this.j0 = -1.0f;
        this.n0 = (byte) 0;
        this.E0 = (byte) 0;
        this.w0 = -1;
        this.x0 = -1;
        this.v0 = -9223372036854775807L;
        this.K0 = -9223372036854775807L;
        this.L0 = -9223372036854775807L;
        this.T0 = -9223372036854775807L;
        this.t0 = -9223372036854775807L;
        this.F0 = (byte) 0;
        this.G0 = (byte) 0;
        this.R0 = new Object();
        this.W0 = false;
        this.X0 = 0L;
        this.Y0 = -9223372036854775807L;
        int i2 = n16.c;
        this.b1 = gr9.s;
        gp2 gp2Var = gp2.b;
        this.Z0 = gp2Var;
        this.a1 = gp2Var;
    }

    public boolean A0(bf3 bf3Var) {
        return false;
    }

    @Override
    public void B(long j, long j2) {
        int i;
        boolean z = false;
        if (this.P0) {
            this.P0 = false;
            q0();
        }
        jd4 jd4Var = this.Q0;
        if (jd4Var == null) {
            try {
                if (this.N0) {
                    u0();
                    return;
                } else if (this.X == null && !s0(2)) {
                    return;
                } else {
                    d0();
                    if (this.A0) {
                        Trace.beginSection("bypassRender");
                        do {
                        } while (L(j, j2));
                        Trace.endSection();
                    } else if (this.f0 != null) {
                        this.h.getClass();
                        SystemClock.elapsedRealtime();
                        Trace.beginSection("drainAndFeed");
                        do {
                        } while (P(j, j2));
                        do {
                        } while (Q());
                        Trace.endSection();
                    } else {
                        this.R0.d += F(j);
                        s0(1);
                    }
                    synchronized (this.R0) {
                    }
                    return;
                }
            } catch (MediaCodec.CryptoException e) {
                throw e(e, this.X, false, ayc.C(e.getErrorCode()));
            } catch (IllegalStateException e2) {
                boolean z2 = e2 instanceof MediaCodec.CodecException;
                if (!z2) {
                    StackTraceElement[] stackTrace = e2.getStackTrace();
                    if (stackTrace.length <= 0 || !stackTrace[0].getClassName().equals("android.media.MediaCodec")) {
                        throw e2;
                    }
                }
                g0(e2);
                if (z2 && ((MediaCodec.CodecException) e2).isRecoverable()) {
                    z = true;
                }
                if (z) {
                    t0();
                }
                n07 N = N(e2, this.m0);
                if (N.a == 1101) {
                    i = 4006;
                } else {
                    i = 4003;
                }
                throw e(N, this.X, z, i);
            }
        }
        this.Q0 = null;
        throw jd4Var;
    }

    public boolean B0() {
        return this.H0;
    }

    public boolean C0(o07 o07Var) {
        return true;
    }

    public boolean D0() {
        byte b = this.G0;
        if (b == 3 || ((this.o0 && !this.J0) || (this.p0 && (this.I0 || this.F0 == 1)))) {
            return true;
        }
        if (b == 2) {
            try {
                H0();
                return false;
            } catch (jd4 e) {
                j3e.h("MediaCodecRenderer", "Failed to update the DRM session, releasing the codec instead.", e);
                return true;
            }
        }
        return false;
    }

    @Override
    public void E(float f, float f2) {
        this.d0 = f;
        this.e0 = f2;
        G0(this.g0);
    }

    public boolean E0(ix4 ix4Var) {
        return false;
    }

    public abstract int F0(ix4 ix4Var);

    @Override
    public final int G(ix4 ix4Var) {
        try {
            return F0(ix4Var);
        } catch (u07 e) {
            throw this.e(e, ix4Var, false, 4002);
        }
    }

    public final void G0(ix4 ix4Var) {
        if (this.f0 != null && this.G0 != 3 && this.n != 0) {
            float f = this.e0;
            ix4Var.getClass();
            ix4[] ix4VarArr = this.s;
            ix4VarArr.getClass();
            float V = V(f, ix4Var, ix4VarArr);
            float f2 = this.j0;
            if (f2 != V && V != -1.0f) {
                if (f2 != -1.0f || V > 0.0f) {
                    Bundle bundle = new Bundle();
                    bundle.putFloat("operating-rate", V);
                    k07 k07Var = this.f0;
                    k07Var.getClass();
                    k07Var.setParameters(bundle);
                    this.j0 = V;
                }
            }
        }
    }

    @Override
    public final int H() {
        return 8;
    }

    public final void H0() {
        fy3 fy3Var = this.a0;
        fy3Var.getClass();
        v05 h = fy3Var.h();
        if (h != null) {
            try {
                MediaCrypto mediaCrypto = this.c0;
                mediaCrypto.getClass();
                mediaCrypto.setMediaDrmSession(h.b);
            } catch (MediaCryptoException e) {
                throw e(e, this.X, false, 6006);
            }
        }
        y0(this.a0);
        this.F0 = (byte) 0;
        this.G0 = (byte) 0;
    }

    public final void I0(long j) {
        ix4 ix4Var = (ix4) this.S0.d.n(j);
        if (ix4Var == null && this.U0 && this.h0 != null) {
            ix4Var = (ix4) this.S0.d.m();
        }
        if (ix4Var != null) {
            this.Y = ix4Var;
        } else if (!this.i0 || (ix4Var = this.Y) == null) {
            return;
        }
        l0(ix4Var, this.h0);
        this.i0 = false;
        this.U0 = false;
    }

    public final void K(MediaFormat mediaFormat) {
        if (Build.VERSION.SDK_INT >= 29) {
            for (Map.Entry entry : this.Z0.a.entrySet()) {
                String str = (String) entry.getKey();
                Object value = entry.getValue();
                if (value == null) {
                    mediaFormat.setString(str, null);
                } else if (value instanceof Integer) {
                    mediaFormat.setInteger(str, ((Integer) value).intValue());
                } else if (value instanceof Long) {
                    mediaFormat.setLong(str, ((Long) value).longValue());
                } else if (value instanceof Float) {
                    mediaFormat.setFloat(str, ((Float) value).floatValue());
                } else if (value instanceof String) {
                    mediaFormat.setString(str, (String) value);
                } else if (value instanceof ByteBuffer) {
                    mediaFormat.setByteBuffer(str, (ByteBuffer) value);
                }
            }
        }
    }

    public final boolean L(long j, long j2) {
        vj0 vj0Var;
        int i;
        int i2;
        int i3;
        byte b;
        alf.q(!this.N0);
        vj0 vj0Var2 = this.S;
        if (vj0Var2.f()) {
            ByteBuffer byteBuffer = vj0Var2.c;
            int i4 = this.x0;
            int i5 = vj0Var2.s;
            long j3 = vj0Var2.e;
            boolean c0 = c0(this.x, vj0Var2.r);
            boolean isEndOfStream = vj0Var2.isEndOfStream();
            ix4 ix4Var = this.Y;
            ix4Var.getClass();
            vj0Var = vj0Var2;
            if (r0(j, j2, null, byteBuffer, i4, 0, i5, j3, c0, isEndOfStream, ix4Var)) {
                n0(vj0Var.r);
                vj0Var.clear();
            }
            return false;
        }
        vj0Var = vj0Var2;
        if (this.M0) {
            this.N0 = true;
            return false;
        }
        ?? r1 = 0;
        boolean z = this.B0;
        bf3 bf3Var = this.R;
        if (z) {
            alf.q(vj0Var.e(bf3Var));
            this.B0 = false;
        }
        if (this.C0) {
            if (!vj0Var.f()) {
                this.A0 = false;
                v0();
                this.C0 = false;
                d0();
                if (!this.A0) {
                    return false;
                }
            } else {
                return true;
            }
        }
        alf.q(!this.M0);
        aj4 aj4Var = this.c;
        aj4Var.k();
        bf3Var.clear();
        while (true) {
            bf3Var.clear();
            int A = A(aj4Var, bf3Var, r1);
            if (A != -5) {
                if (A != -4) {
                    if (A == -3) {
                        if (k()) {
                            Y().h = this.K0;
                        }
                    } else {
                        w5c.e();
                        return r1;
                    }
                } else if (bf3Var.isEndOfStream()) {
                    this.M0 = true;
                    Y().h = this.K0;
                    break;
                } else {
                    this.K0 = Math.max(this.K0, bf3Var.e);
                    if (k() || this.Q.isLastSample()) {
                        Y().h = this.K0;
                    }
                    byte[] bArr = null;
                    if (this.O0) {
                        ix4 ix4Var2 = this.X;
                        ix4Var2.getClass();
                        this.Y = ix4Var2;
                        if (Objects.equals(ix4Var2.t, "audio/opus") && !this.Y.w.isEmpty()) {
                            byte[] bArr2 = (byte[]) this.Y.w.get(r1);
                            int i6 = ((bArr2[11] & 255) << 8) | (bArr2[10] & 255);
                            hx4 a = this.Y.a();
                            a.Q = i6;
                            this.Y = new ix4(a);
                        }
                        l0(this.Y, null);
                        this.O0 = r1;
                    }
                    bf3Var.c();
                    ix4 ix4Var3 = this.Y;
                    if (ix4Var3 != null && Objects.equals(ix4Var3.t, "audio/opus")) {
                        if (bf3Var.hasSupplementalData()) {
                            bf3Var.a = this.Y;
                            a0(bf3Var);
                        }
                        if (this.x - bf3Var.e <= 80000) {
                            List list = this.Y.w;
                            bf3Var.c.getClass();
                            if (bf3Var.c.limit() - bf3Var.c.position() != 0) {
                                s78 s78Var = this.V;
                                if (s78Var.b == 2 && (list.size() == 1 || list.size() == 3)) {
                                    bArr = (byte[]) list.get(r1);
                                }
                                ByteBuffer byteBuffer2 = bf3Var.c;
                                int position = byteBuffer2.position();
                                int limit = byteBuffer2.limit();
                                int i7 = limit - position;
                                int i8 = (i7 + 255) / 255;
                                int i9 = i8 + 27 + i7;
                                if (s78Var.b == 2) {
                                    if (bArr != null) {
                                        i = bArr.length + 28;
                                    } else {
                                        i = 47;
                                    }
                                    i9 = i + 44 + i9;
                                } else {
                                    i = r1;
                                }
                                if (s78Var.a.capacity() < i9) {
                                    s78Var.a = ByteBuffer.allocate(i9).order(ByteOrder.LITTLE_ENDIAN);
                                } else {
                                    s78Var.a.clear();
                                }
                                ByteBuffer byteBuffer3 = s78Var.a;
                                if (s78Var.b == 2) {
                                    if (bArr != null) {
                                        s78.d(byteBuffer3, 0L, 0, 1, true);
                                        i3 = limit;
                                        byteBuffer3.put(zqf.a(bArr.length));
                                        byteBuffer3.put(bArr);
                                        i2 = position;
                                        byteBuffer3.putInt(22, ayc.q(byteBuffer3.arrayOffset(), bArr.length + 28, 0, byteBuffer3.array()));
                                        byteBuffer3.position(bArr.length + 28);
                                    } else {
                                        i2 = position;
                                        i3 = limit;
                                        byteBuffer3.put(s78.d);
                                    }
                                    byteBuffer3.put(s78.e);
                                } else {
                                    i2 = position;
                                    i3 = limit;
                                }
                                byte b2 = byteBuffer2.get(0);
                                if (byteBuffer2.limit() > 1) {
                                    b = byteBuffer2.get(1);
                                } else {
                                    b = 0;
                                }
                                int b3 = s78Var.c + ((int) ((yjf.b(b2, b) * 48000) / 1000000));
                                s78Var.c = b3;
                                s78.d(byteBuffer3, b3, s78Var.b, i8, false);
                                for (int i10 = 0; i10 < i8; i10++) {
                                    if (i7 >= 255) {
                                        byteBuffer3.put((byte) -1);
                                        i7 -= 255;
                                    } else {
                                        byteBuffer3.put((byte) i7);
                                        i7 = 0;
                                    }
                                }
                                int i11 = i3;
                                for (int i12 = i2; i12 < i11; i12++) {
                                    byteBuffer3.put(byteBuffer2.get(i12));
                                }
                                byteBuffer2.position(byteBuffer2.limit());
                                byteBuffer3.flip();
                                if (s78Var.b == 2) {
                                    byteBuffer3.putInt(i + 66, ayc.q(byteBuffer3.arrayOffset() + i + 44, byteBuffer3.limit() - byteBuffer3.position(), 0, byteBuffer3.array()));
                                } else {
                                    byteBuffer3.putInt(22, ayc.q(byteBuffer3.arrayOffset(), byteBuffer3.limit() - byteBuffer3.position(), 0, byteBuffer3.array()));
                                }
                                s78Var.b++;
                                s78Var.a = byteBuffer3;
                                bf3Var.clear();
                                bf3Var.b(s78Var.a.remaining());
                                bf3Var.c.put(s78Var.a);
                                bf3Var.c();
                            }
                        }
                    }
                    if (vj0Var.f()) {
                        long j4 = this.x;
                        if (c0(j4, vj0Var.r) != c0(j4, bf3Var.e)) {
                            break;
                        }
                    }
                    if (!vj0Var.e(bf3Var)) {
                        break;
                    }
                    r1 = 0;
                }
            } else {
                k0(aj4Var);
                break;
            }
        }
        this.B0 = true;
        if (vj0Var.f()) {
            vj0Var.c();
        }
        if (!vj0Var.f() && !this.M0 && !this.C0) {
            return false;
        }
        return true;
    }

    public abstract ff3 M(o07 o07Var, ix4 ix4Var, ix4 ix4Var2, boolean z);

    public n07 N(IllegalStateException illegalStateException, o07 o07Var) {
        return new n07(illegalStateException, o07Var);
    }

    public final boolean O() {
        if (this.H0) {
            this.F0 = (byte) 1;
            if (D0()) {
                this.G0 = (byte) 3;
                return false;
            }
            this.G0 = (byte) 2;
            return true;
        }
        H0();
        return true;
    }

    public final boolean P(long r19, long r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r07.P(long, long):boolean");
    }

    public final boolean Q() {
        long j;
        long j2;
        long j3;
        q07 Y = Y();
        cba cbaVar = this.r;
        cbaVar.getClass();
        Y.f = cbaVar.a();
        k07 k07Var = this.f0;
        if (k07Var != null && this.F0 != 2 && !this.M0) {
            int i = this.w0;
            bf3 bf3Var = this.Q;
            if (i < 0) {
                int j4 = k07Var.j();
                this.w0 = j4;
                if (j4 >= 0) {
                    bf3Var.c = k07Var.getInputBuffer(j4);
                    bf3Var.clear();
                }
            }
            if (this.F0 == 1) {
                if (!this.s0) {
                    this.I0 = true;
                    k07Var.e(this.w0, 0, 4, 0L);
                    this.w0 = -1;
                    bf3Var.c = null;
                }
                this.F0 = (byte) 2;
                return false;
            } else if (this.q0) {
                this.q0 = false;
                ByteBuffer byteBuffer = bf3Var.c;
                byteBuffer.getClass();
                byteBuffer.put(c1);
                k07Var.e(this.w0, 38, 0, 0L);
                this.w0 = -1;
                bf3Var.c = null;
                this.H0 = true;
                return true;
            } else {
                if (this.E0 == 1) {
                    int i2 = 0;
                    while (true) {
                        ix4 ix4Var = this.g0;
                        ix4Var.getClass();
                        if (i2 >= ix4Var.w.size()) {
                            break;
                        }
                        ByteBuffer byteBuffer2 = bf3Var.c;
                        byteBuffer2.getClass();
                        byteBuffer2.put((byte[]) this.g0.w.get(i2));
                        i2++;
                    }
                    this.E0 = (byte) 2;
                }
                ByteBuffer byteBuffer3 = bf3Var.c;
                byteBuffer3.getClass();
                int position = byteBuffer3.position();
                aj4 aj4Var = this.c;
                aj4Var.k();
                try {
                    k07Var.l(new wu6(this, aj4Var, (byte) 3));
                    int i3 = this.W.get();
                    if (i3 == -3) {
                        if (k()) {
                            q07 Y2 = Y();
                            q07 Y3 = Y();
                            q07 q07Var = q07.i;
                            if ((Y3.f & 1) != 0) {
                                j3 = this.L0;
                            } else {
                                j3 = this.K0;
                            }
                            Y2.h = j3;
                            return false;
                        }
                    } else if (i3 == -5) {
                        if (this.E0 == 2) {
                            bf3Var.clear();
                            this.E0 = (byte) 1;
                        }
                        k0(aj4Var);
                        return true;
                    } else if (bf3Var.isEndOfStream()) {
                        q07 Y4 = Y();
                        q07 Y5 = Y();
                        q07 q07Var2 = q07.i;
                        if ((Y5.f & 1) != 0) {
                            j2 = this.L0;
                        } else {
                            j2 = this.K0;
                        }
                        Y4.h = j2;
                        if (this.E0 == 2) {
                            bf3Var.clear();
                            this.E0 = (byte) 1;
                        }
                        this.M0 = true;
                        if (!this.H0) {
                            q0();
                            return false;
                        } else if (!this.s0) {
                            this.I0 = true;
                            k07Var.e(this.w0, 0, 4, 0L);
                            this.w0 = -1;
                            bf3Var.c = null;
                            return false;
                        }
                    } else {
                        if (!this.H0 && !bf3Var.isKeyFrame()) {
                            bf3Var.clear();
                            this.R0.d++;
                            if (this.E0 == 2) {
                                this.E0 = (byte) 1;
                                return true;
                            }
                        } else {
                            long j5 = bf3Var.e;
                            if (!A0(bf3Var)) {
                                boolean flag = bf3Var.getFlag(1073741824);
                                if (flag) {
                                    i93 i93Var = bf3Var.b;
                                    if (position == 0) {
                                        i93Var.getClass();
                                    } else {
                                        int[] iArr = i93Var.d;
                                        if (iArr == null) {
                                            iArr = new int[1];
                                            i93Var.d = iArr;
                                            i93Var.i.numBytesOfClearData = iArr;
                                        }
                                        iArr[0] = iArr[0] + position;
                                    }
                                }
                                if (this.O0) {
                                    q07 Y6 = Y();
                                    js jsVar = Y6.d;
                                    ix4 ix4Var2 = this.X;
                                    ix4Var2.getClass();
                                    jsVar.b(j5, ix4Var2);
                                    Y6.g = true;
                                    this.O0 = false;
                                }
                                if (this.W0) {
                                    long j6 = this.K0;
                                    long j7 = this.X0;
                                    this.Y0 = j6 + j7;
                                    if (j5 <= j6) {
                                        this.X0 = (j6 - j5) + 1 + j7;
                                    }
                                    this.K0 = j5;
                                    this.L0 = j5;
                                    this.W0 = false;
                                }
                                this.K0 = Math.max(this.K0, j5);
                                long j8 = this.L;
                                if (j8 == -9223372036854775807L || j5 - Y().c < j8) {
                                    this.L0 = Math.max(this.L0, j5);
                                }
                                if (k() || bf3Var.isLastSample()) {
                                    q07 Y7 = Y();
                                    q07 Y8 = Y();
                                    q07 q07Var3 = q07.i;
                                    if ((Y8.f & 1) != 0) {
                                        j = this.L0;
                                    } else {
                                        j = this.K0;
                                    }
                                    Y7.h = j;
                                }
                                bf3Var.c();
                                if (bf3Var.hasSupplementalData()) {
                                    a0(bf3Var);
                                }
                                p0(bf3Var);
                                int U = U(bf3Var);
                                long j9 = j5 + this.X0;
                                int i4 = this.w0;
                                if (flag) {
                                    k07Var.c(i4, bf3Var.b, j9, U);
                                } else {
                                    ByteBuffer byteBuffer4 = bf3Var.c;
                                    byteBuffer4.getClass();
                                    k07Var.e(i4, byteBuffer4.limit(), U, j9);
                                }
                                this.w0 = -1;
                                bf3Var.c = null;
                                this.H0 = true;
                                this.E0 = (byte) 0;
                                this.R0.c++;
                                return true;
                            }
                        }
                        return true;
                    }
                } catch (af3 e) {
                    g0(e);
                    s0(0);
                    R();
                    return true;
                }
            }
        }
        return false;
    }

    public final void R() {
        try {
            k07 k07Var = this.f0;
            k07Var.getClass();
            k07Var.flush();
        } finally {
            w0();
        }
    }

    public final boolean S() {
        if (this.f0 != null) {
            if (D0()) {
                t0();
                return true;
            } else if (B0()) {
                R();
                return false;
            } else if (this.H0) {
                this.W0 = true;
            }
        }
        return false;
    }

    public final List T(boolean z) {
        ix4 ix4Var = this.X;
        ix4Var.getClass();
        ArrayList W = W(ix4Var, z);
        if (W.isEmpty() && z) {
            ArrayList W2 = W(ix4Var, false);
            if (!W2.isEmpty()) {
                j3e.g("MediaCodecRenderer", "Drm session requires secure decoder for " + ix4Var.t + ", but no secure decoder available. Trying to proceed with " + W2 + ".");
            }
            return W2;
        }
        return W;
    }

    public int U(bf3 bf3Var) {
        return 0;
    }

    public float V(float f, ix4 ix4Var, ix4[] ix4VarArr) {
        MediaFormat mediaFormat;
        int i = -1;
        for (ix4 ix4Var2 : ix4VarArr) {
            int i2 = ix4Var2.P;
            if (i2 != -1) {
                i = Math.max(i, i2);
            }
        }
        if (i == -1 && (mediaFormat = this.h0) != null && mediaFormat.containsKey("sample-rate")) {
            i = mediaFormat.getInteger("sample-rate");
        }
        if (i == -1) {
            return -1.0f;
        }
        return i * f;
    }

    public abstract ArrayList W(ix4 ix4Var, boolean z);

    public long X(long j, long j2, boolean z) {
        return super.g(j, j2);
    }

    public final q07 Y() {
        ArrayDeque arrayDeque = this.U;
        if (!arrayDeque.isEmpty()) {
            return (q07) arrayDeque.getLast();
        }
        return this.S0;
    }

    public abstract fr Z(o07 o07Var, ix4 ix4Var, MediaCrypto mediaCrypto, float f);

    public abstract void a0(bf3 bf3Var);

    public final void b0(defpackage.o07 r13, android.media.MediaCrypto r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r07.b0(o07, android.media.MediaCrypto):void");
    }

    public final boolean c0(long j, long j2) {
        if (j2 < j) {
            ix4 ix4Var = this.Y;
            if (ix4Var == null || !Objects.equals(ix4Var.t, "audio/opus") || j - j2 > 80000) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public void d(int i, Object obj) {
        int i2;
        if (i != 11) {
            if (i != 21) {
                if (i == 22 && (i2 = Build.VERSION.SDK_INT) >= 29) {
                    obj.getClass();
                    n16 n16Var = (n16) obj;
                    if (!this.b1.equals(n16Var)) {
                        if (i2 >= 31) {
                            HashSet hashSet = new HashSet(n16Var);
                            HashSet hashSet2 = new HashSet();
                            fvc n = this.b1.n();
                            while (n.hasNext()) {
                                String str = (String) n.next();
                                if (!hashSet.remove(str)) {
                                    hashSet2.add(str);
                                }
                            }
                            k07 k07Var = this.f0;
                            if (k07Var != null) {
                                if (!hashSet2.isEmpty()) {
                                    k07Var.q(new ArrayList(hashSet2));
                                }
                                if (!hashSet.isEmpty()) {
                                    k07Var.o(new ArrayList(hashSet));
                                }
                            }
                        }
                        this.b1 = n16Var;
                        return;
                    }
                    return;
                }
                return;
            } else if (Build.VERSION.SDK_INT >= 29) {
                obj.getClass();
                gp2 gp2Var = (gp2) obj;
                this.Z0 = gp2Var;
                k07 k07Var2 = this.f0;
                if (k07Var2 != null) {
                    Bundle bundle = new Bundle();
                    for (Map.Entry entry : gp2Var.a.entrySet()) {
                        String str2 = (String) entry.getKey();
                        Object value = entry.getValue();
                        if (value != null) {
                            if (value instanceof Integer) {
                                bundle.putInt(str2, ((Integer) value).intValue());
                            } else if (value instanceof Long) {
                                bundle.putLong(str2, ((Long) value).longValue());
                            } else if (value instanceof Float) {
                                bundle.putFloat(str2, ((Float) value).floatValue());
                            } else if (value instanceof String) {
                                bundle.putString(str2, (String) value);
                            } else if (value instanceof ByteBuffer) {
                                ByteBuffer byteBuffer = (ByteBuffer) value;
                                byte[] bArr = new byte[byteBuffer.remaining()];
                                byteBuffer.duplicate().get(bArr);
                                bundle.putByteArray(str2, bArr);
                            }
                        }
                    }
                    k07Var2.setParameters(bundle);
                    return;
                }
                return;
            } else {
                return;
            }
        }
        ee4 ee4Var = (ee4) obj;
        ee4Var.getClass();
        this.b0 = ee4Var;
    }

    public final void d0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r07.d0():void");
    }

    public final void e0(MediaCrypto mediaCrypto, boolean z) {
        String str;
        ix4 ix4Var = this.X;
        ix4Var.getClass();
        if (this.k0 == null) {
            try {
                List T = T(z);
                this.k0 = new ArrayDeque();
                ArrayList arrayList = (ArrayList) T;
                if (!arrayList.isEmpty()) {
                    this.k0.add((o07) arrayList.get(0));
                }
                this.l0 = null;
            } catch (u07 e) {
                throw new p07(ix4Var, e, z, -49998);
            }
        }
        if (!this.k0.isEmpty()) {
            ArrayDeque arrayDeque = this.k0;
            arrayDeque.getClass();
            while (this.f0 == null) {
                o07 o07Var = (o07) arrayDeque.peekFirst();
                o07Var.getClass();
                if (!f0(ix4Var) || !C0(o07Var)) {
                    return;
                }
                try {
                    b0(o07Var, mediaCrypto);
                } catch (Exception e2) {
                    j3e.h("MediaCodecRenderer", "Failed to initialize decoder: " + o07Var, e2);
                    arrayDeque.removeFirst();
                    String str2 = "Decoder init failed: " + o07Var.a + ", " + ix4Var;
                    String str3 = ix4Var.t;
                    if (e2 instanceof MediaCodec.CodecException) {
                        str = ((MediaCodec.CodecException) e2).getDiagnosticInfo();
                    } else {
                        str = null;
                    }
                    p07 p07Var = new p07(str2, e2, str3, z, o07Var, str);
                    g0(p07Var);
                    p07 p07Var2 = this.l0;
                    if (p07Var2 == null) {
                        this.l0 = p07Var;
                    } else {
                        this.l0 = new p07(p07Var2.getMessage(), p07Var2.getCause(), p07Var2.a, p07Var2.b, p07Var2.c, p07Var2.d);
                    }
                    if (arrayDeque.isEmpty()) {
                        throw this.l0;
                    }
                }
            }
            this.k0 = null;
            return;
        }
        throw new p07(ix4Var, null, z, -49999);
    }

    public boolean f0(ix4 ix4Var) {
        return true;
    }

    @Override
    public final long g(long j, long j2) {
        return X(j, j2, this.u0);
    }

    public abstract void g0(Exception exc);

    public abstract void h0(long j, long j2, String str);

    public abstract void i0(gp2 gp2Var);

    public abstract void j0(String str);

    public defpackage.ff3 k0(defpackage.aj4 r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r07.k0(aj4):ff3");
    }

    public abstract void l0(ix4 ix4Var, MediaFormat mediaFormat);

    public void n0(long j) {
        this.T0 = Math.max(j, this.T0);
        while (true) {
            ArrayDeque arrayDeque = this.U;
            if (!arrayDeque.isEmpty() && j >= ((q07) arrayDeque.peek()).a) {
                q07 q07Var = (q07) arrayDeque.poll();
                q07Var.getClass();
                z0(q07Var);
                o0();
            } else {
                return;
            }
        }
    }

    @Override
    public void o() {
        this.X = null;
        z0(q07.i);
        this.U.clear();
        if (this.A0) {
            this.A0 = false;
            v0();
            return;
        }
        S();
    }

    public abstract void o0();

    public final void q0() {
        byte b = this.G0;
        if (b != 1) {
            if (b != 2) {
                if (b != 3) {
                    this.N0 = true;
                    u0();
                    return;
                }
                t0();
                d0();
                return;
            }
            R();
            H0();
            return;
        }
        R();
    }

    @Override
    public void r(long j, boolean z, boolean z2) {
        ArrayDeque arrayDeque = this.U;
        if (!arrayDeque.isEmpty()) {
            this.S0 = (q07) arrayDeque.getLast();
        }
        arrayDeque.clear();
        if (!z2) {
            return;
        }
        this.M0 = false;
        this.N0 = false;
        this.P0 = false;
        if (this.A0) {
            v0();
        } else if (S()) {
            d0();
        }
        if (this.S0.d.u() > 0) {
            this.O0 = true;
        }
        this.S0.d.g();
        this.S0.g = false;
    }

    public abstract boolean r0(long j, long j2, k07 k07Var, ByteBuffer byteBuffer, int i, int i2, int i3, long j3, boolean z, boolean z2, ix4 ix4Var);

    public final boolean s0(int i) {
        aj4 aj4Var = this.c;
        aj4Var.k();
        bf3 bf3Var = this.P;
        bf3Var.clear();
        int A = A(aj4Var, bf3Var, i | 4);
        if (A == -5) {
            k0(aj4Var);
            return true;
        } else if (A == -4 && bf3Var.isEndOfStream()) {
            this.M0 = true;
            q0();
            return false;
        } else {
            return false;
        }
    }

    public final void t0() {
        try {
            k07 k07Var = this.f0;
            if (k07Var != null) {
                k07Var.release();
                this.R0.b++;
                o07 o07Var = this.m0;
                o07Var.getClass();
                j0(o07Var.a);
            }
            this.f0 = null;
            MediaCrypto mediaCrypto = this.c0;
            if (mediaCrypto != null) {
                mediaCrypto.release();
            }
        } finally {
            this.c0 = null;
            y0(null);
            x0();
        }
    }

    public abstract void u0();

    public final void v0() {
        this.K0 = -9223372036854775807L;
        this.L0 = -9223372036854775807L;
        Y().h = -9223372036854775807L;
        this.T0 = -9223372036854775807L;
        this.C0 = false;
        this.S.clear();
        this.R.clear();
        this.B0 = false;
        ByteBuffer byteBuffer = h50.a;
        s78 s78Var = this.V;
        s78Var.a = byteBuffer;
        s78Var.c = 0;
        s78Var.b = 2;
    }

    public void w0() {
        this.w0 = -1;
        this.Q.c = null;
        this.x0 = -1;
        this.y0 = null;
        this.K0 = -9223372036854775807L;
        this.L0 = -9223372036854775807L;
        Y().h = -9223372036854775807L;
        this.T0 = -9223372036854775807L;
        this.v0 = -9223372036854775807L;
        this.I0 = false;
        this.t0 = -9223372036854775807L;
        this.H0 = false;
        this.q0 = false;
        this.r0 = false;
        this.z0 = false;
        this.F0 = (byte) 0;
        this.G0 = (byte) 0;
        this.E0 = this.D0 ? (byte) 1 : (byte) 0;
        this.W0 = false;
        this.X0 = 0L;
        this.Y0 = -9223372036854775807L;
    }

    public final void x0() {
        w0();
        this.Q0 = null;
        this.k0 = null;
        this.m0 = null;
        this.g0 = null;
        this.h0 = null;
        this.i0 = false;
        this.J0 = false;
        this.j0 = -1.0f;
        this.n0 = (byte) 0;
        this.o0 = false;
        this.p0 = false;
        this.s0 = false;
        this.u0 = false;
        this.D0 = false;
        this.E0 = (byte) 0;
    }

    @Override
    public void y(defpackage.ix4[] r13, long r14, long r16, defpackage.fd7 r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r07.y(ix4[], long, long, fd7):void");
    }

    public final void y0(fy3 fy3Var) {
        ax2.D(this.Z, fy3Var);
        this.Z = fy3Var;
    }

    @Override
    public final void z() {
        Y().e = this.L;
    }

    public final void z0(q07 q07Var) {
        this.S0 = q07Var;
        long j = q07Var.c;
        if (j != -9223372036854775807L) {
            this.U0 = true;
            m0(j);
        }
    }

    public void m0(long j) {
    }

    public void p0(bf3 bf3Var) {
    }
}
