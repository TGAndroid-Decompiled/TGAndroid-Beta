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
public abstract class gz6 extends qi0 {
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
    public final yy6 O;
    public boolean O0;
    public final xd3 P;
    public boolean P0;
    public final xd3 Q;
    public dc4 Q0;
    public final xd3 R;
    public ud3 R0;
    public final vi0 S;
    public fz6 S0;
    public final MediaCodec.BufferInfo T;
    public long T0;
    public final ArrayDeque U;
    public boolean U0;
    public final d68 V;
    public boolean V0;
    public final AtomicInteger W;
    public boolean W0;
    public ew4 X;
    public long X0;
    public ew4 Y;
    public long Y0;
    public xw3 Z;
    public eo2 Z0;
    public xw3 a0;
    public eo2 a1;
    public zc4 b0;
    public g06 b1;
    public MediaCrypto c0;
    public float d0;
    public float e0;
    public zy6 f0;
    public ew4 g0;
    public MediaFormat h0;
    public boolean i0;
    public float j0;
    public ArrayDeque k0;
    public ez6 l0;
    public dz6 m0;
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

    public gz6(Context context, int i, yy6 yy6Var) {
        super(i);
        this.N = context.getApplicationContext();
        this.O = yy6Var;
        this.W = new AtomicInteger();
        this.P = new xd3(0, 0);
        this.Q = new xd3(0, 0);
        this.R = new xd3(2, 0);
        ?? xd3Var = new xd3(2, 0);
        xd3Var.w = (byte) 32;
        this.S = xd3Var;
        this.T = new MediaCodec.BufferInfo();
        this.d0 = 1.0f;
        this.e0 = 1.0f;
        this.U = new ArrayDeque();
        this.S0 = fz6.i;
        xd3Var.c(0);
        xd3Var.c.order(ByteOrder.nativeOrder());
        ?? obj = new Object();
        obj.a = g40.a;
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
        int i2 = g06.c;
        this.b1 = op9.s;
        eo2 eo2Var = eo2.b;
        this.Z0 = eo2Var;
        this.a1 = eo2Var;
    }

    public boolean A0(xd3 xd3Var) {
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
        dc4 dc4Var = this.Q0;
        if (dc4Var == null) {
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
                throw e(e, this.X, false, ovc.C(e.getErrorCode()));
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
                cz6 N = N(e2, this.m0);
                if (N.a == 1101) {
                    i = 4006;
                } else {
                    i = 4003;
                }
                throw e(N, this.X, z, i);
            }
        }
        this.Q0 = null;
        throw dc4Var;
    }

    public boolean B0() {
        return this.H0;
    }

    public boolean C0(dz6 dz6Var) {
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
            } catch (dc4 e) {
                v0e.h("MediaCodecRenderer", "Failed to update the DRM session, releasing the codec instead.", e);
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

    public boolean E0(ew4 ew4Var) {
        return false;
    }

    public abstract int F0(ew4 ew4Var);

    @Override
    public final int G(ew4 ew4Var) {
        try {
            return F0(ew4Var);
        } catch (jz6 e) {
            throw this.e(e, ew4Var, false, 4002);
        }
    }

    public final void G0(ew4 ew4Var) {
        if (this.f0 != null && this.G0 != 3 && this.n != 0) {
            float f = this.e0;
            ew4Var.getClass();
            ew4[] ew4VarArr = this.s;
            ew4VarArr.getClass();
            float V = V(f, ew4Var, ew4VarArr);
            float f2 = this.j0;
            if (f2 != V && V != -1.0f) {
                if (f2 != -1.0f || V > 0.0f) {
                    Bundle bundle = new Bundle();
                    bundle.putFloat("operating-rate", V);
                    zy6 zy6Var = this.f0;
                    zy6Var.getClass();
                    zy6Var.setParameters(bundle);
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
        xw3 xw3Var = this.a0;
        xw3Var.getClass();
        qz4 h = xw3Var.h();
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
        ew4 ew4Var = (ew4) this.S0.d.n(j);
        if (ew4Var == null && this.U0 && this.h0 != null) {
            ew4Var = (ew4) this.S0.d.m();
        }
        if (ew4Var != null) {
            this.Y = ew4Var;
        } else if (!this.i0 || (ew4Var = this.Y) == null) {
            return;
        }
        l0(ew4Var, this.h0);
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
        vi0 vi0Var;
        int i;
        int i2;
        int i3;
        byte b;
        nif.q(!this.N0);
        vi0 vi0Var2 = this.S;
        if (vi0Var2.g()) {
            ByteBuffer byteBuffer = vi0Var2.c;
            int i4 = this.x0;
            int i5 = vi0Var2.s;
            long j3 = vi0Var2.e;
            boolean c0 = c0(this.x, vi0Var2.r);
            boolean isEndOfStream = vi0Var2.isEndOfStream();
            ew4 ew4Var = this.Y;
            ew4Var.getClass();
            vi0Var = vi0Var2;
            if (r0(j, j2, null, byteBuffer, i4, 0, i5, j3, c0, isEndOfStream, ew4Var)) {
                n0(vi0Var.r);
                vi0Var.clear();
            }
            return false;
        }
        vi0Var = vi0Var2;
        if (this.M0) {
            this.N0 = true;
            return false;
        }
        ?? r1 = 0;
        boolean z = this.B0;
        xd3 xd3Var = this.R;
        if (z) {
            nif.q(vi0Var.f(xd3Var));
            this.B0 = false;
        }
        if (this.C0) {
            if (!vi0Var.g()) {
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
        nif.q(!this.M0);
        bb4 bb4Var = this.c;
        bb4Var.b();
        xd3Var.clear();
        while (true) {
            xd3Var.clear();
            int A = A(bb4Var, xd3Var, r1);
            if (A != -5) {
                if (A != -4) {
                    if (A == -3) {
                        if (k()) {
                            Y().h = this.K0;
                        }
                    } else {
                        wzb.a();
                        return r1;
                    }
                } else if (xd3Var.isEndOfStream()) {
                    this.M0 = true;
                    Y().h = this.K0;
                    break;
                } else {
                    this.K0 = Math.max(this.K0, xd3Var.e);
                    if (k() || this.Q.isLastSample()) {
                        Y().h = this.K0;
                    }
                    byte[] bArr = null;
                    if (this.O0) {
                        ew4 ew4Var2 = this.X;
                        ew4Var2.getClass();
                        this.Y = ew4Var2;
                        if (Objects.equals(ew4Var2.t, "audio/opus") && !this.Y.w.isEmpty()) {
                            byte[] bArr2 = (byte[]) this.Y.w.get(r1);
                            int i6 = ((bArr2[11] & 255) << 8) | (bArr2[10] & 255);
                            dw4 a = this.Y.a();
                            a.Q = i6;
                            this.Y = new ew4(a);
                        }
                        l0(this.Y, null);
                        this.O0 = r1;
                    }
                    xd3Var.e();
                    ew4 ew4Var3 = this.Y;
                    if (ew4Var3 != null && Objects.equals(ew4Var3.t, "audio/opus")) {
                        if (xd3Var.hasSupplementalData()) {
                            xd3Var.a = this.Y;
                            a0(xd3Var);
                        }
                        if (this.x - xd3Var.e <= 80000) {
                            List list = this.Y.w;
                            xd3Var.c.getClass();
                            if (xd3Var.c.limit() - xd3Var.c.position() != 0) {
                                d68 d68Var = this.V;
                                if (d68Var.b == 2 && (list.size() == 1 || list.size() == 3)) {
                                    bArr = (byte[]) list.get(r1);
                                }
                                ByteBuffer byteBuffer2 = xd3Var.c;
                                int position = byteBuffer2.position();
                                int limit = byteBuffer2.limit();
                                int i7 = limit - position;
                                int i8 = (i7 + 255) / 255;
                                int i9 = i8 + 27 + i7;
                                if (d68Var.b == 2) {
                                    if (bArr != null) {
                                        i = bArr.length + 28;
                                    } else {
                                        i = 47;
                                    }
                                    i9 = i + 44 + i9;
                                } else {
                                    i = r1;
                                }
                                if (d68Var.a.capacity() < i9) {
                                    d68Var.a = ByteBuffer.allocate(i9).order(ByteOrder.LITTLE_ENDIAN);
                                } else {
                                    d68Var.a.clear();
                                }
                                ByteBuffer byteBuffer3 = d68Var.a;
                                if (d68Var.b == 2) {
                                    if (bArr != null) {
                                        d68.d(byteBuffer3, 0L, 0, 1, true);
                                        i3 = limit;
                                        byteBuffer3.put(mof.a(bArr.length));
                                        byteBuffer3.put(bArr);
                                        i2 = position;
                                        byteBuffer3.putInt(22, ovc.q(byteBuffer3.arrayOffset(), bArr.length + 28, 0, byteBuffer3.array()));
                                        byteBuffer3.position(bArr.length + 28);
                                    } else {
                                        i2 = position;
                                        i3 = limit;
                                        byteBuffer3.put(d68.d);
                                    }
                                    byteBuffer3.put(d68.e);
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
                                int b3 = d68Var.c + ((int) ((lhf.b(b2, b) * 48000) / 1000000));
                                d68Var.c = b3;
                                d68.d(byteBuffer3, b3, d68Var.b, i8, false);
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
                                if (d68Var.b == 2) {
                                    byteBuffer3.putInt(i + 66, ovc.q(byteBuffer3.arrayOffset() + i + 44, byteBuffer3.limit() - byteBuffer3.position(), 0, byteBuffer3.array()));
                                } else {
                                    byteBuffer3.putInt(22, ovc.q(byteBuffer3.arrayOffset(), byteBuffer3.limit() - byteBuffer3.position(), 0, byteBuffer3.array()));
                                }
                                d68Var.b++;
                                d68Var.a = byteBuffer3;
                                xd3Var.clear();
                                xd3Var.c(d68Var.a.remaining());
                                xd3Var.c.put(d68Var.a);
                                xd3Var.e();
                            }
                        }
                    }
                    if (vi0Var.g()) {
                        long j4 = this.x;
                        if (c0(j4, vi0Var.r) != c0(j4, xd3Var.e)) {
                            break;
                        }
                    }
                    if (!vi0Var.f(xd3Var)) {
                        break;
                    }
                    r1 = 0;
                }
            } else {
                k0(bb4Var);
                break;
            }
        }
        this.B0 = true;
        if (vi0Var.g()) {
            vi0Var.e();
        }
        if (!vi0Var.g() && !this.M0 && !this.C0) {
            return false;
        }
        return true;
    }

    public abstract be3 M(dz6 dz6Var, ew4 ew4Var, ew4 ew4Var2, boolean z);

    public cz6 N(IllegalStateException illegalStateException, dz6 dz6Var) {
        return new cz6(illegalStateException, dz6Var);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gz6.P(long, long):boolean");
    }

    public final boolean Q() {
        long j;
        long j2;
        long j3;
        fz6 Y = Y();
        o9a o9aVar = this.r;
        o9aVar.getClass();
        Y.f = o9aVar.a();
        zy6 zy6Var = this.f0;
        if (zy6Var != null && this.F0 != 2 && !this.M0) {
            int i = this.w0;
            xd3 xd3Var = this.Q;
            if (i < 0) {
                int k = zy6Var.k();
                this.w0 = k;
                if (k >= 0) {
                    xd3Var.c = zy6Var.getInputBuffer(k);
                    xd3Var.clear();
                }
            }
            if (this.F0 == 1) {
                if (!this.s0) {
                    this.I0 = true;
                    zy6Var.f(this.w0, 0, 4, 0L);
                    this.w0 = -1;
                    xd3Var.c = null;
                }
                this.F0 = (byte) 2;
                return false;
            } else if (this.q0) {
                this.q0 = false;
                ByteBuffer byteBuffer = xd3Var.c;
                byteBuffer.getClass();
                byteBuffer.put(c1);
                zy6Var.f(this.w0, 38, 0, 0L);
                this.w0 = -1;
                xd3Var.c = null;
                this.H0 = true;
                return true;
            } else {
                if (this.E0 == 1) {
                    int i2 = 0;
                    while (true) {
                        ew4 ew4Var = this.g0;
                        ew4Var.getClass();
                        if (i2 >= ew4Var.w.size()) {
                            break;
                        }
                        ByteBuffer byteBuffer2 = xd3Var.c;
                        byteBuffer2.getClass();
                        byteBuffer2.put((byte[]) this.g0.w.get(i2));
                        i2++;
                    }
                    this.E0 = (byte) 2;
                }
                ByteBuffer byteBuffer3 = xd3Var.c;
                byteBuffer3.getClass();
                int position = byteBuffer3.position();
                bb4 bb4Var = this.c;
                bb4Var.b();
                try {
                    zy6Var.m(new mt6(this, bb4Var, (byte) 2));
                    int i3 = this.W.get();
                    if (i3 == -3) {
                        if (k()) {
                            fz6 Y2 = Y();
                            fz6 Y3 = Y();
                            fz6 fz6Var = fz6.i;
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
                            xd3Var.clear();
                            this.E0 = (byte) 1;
                        }
                        k0(bb4Var);
                        return true;
                    } else if (xd3Var.isEndOfStream()) {
                        fz6 Y4 = Y();
                        fz6 Y5 = Y();
                        fz6 fz6Var2 = fz6.i;
                        if ((Y5.f & 1) != 0) {
                            j2 = this.L0;
                        } else {
                            j2 = this.K0;
                        }
                        Y4.h = j2;
                        if (this.E0 == 2) {
                            xd3Var.clear();
                            this.E0 = (byte) 1;
                        }
                        this.M0 = true;
                        if (!this.H0) {
                            q0();
                            return false;
                        } else if (!this.s0) {
                            this.I0 = true;
                            zy6Var.f(this.w0, 0, 4, 0L);
                            this.w0 = -1;
                            xd3Var.c = null;
                            return false;
                        }
                    } else {
                        if (!this.H0 && !xd3Var.isKeyFrame()) {
                            xd3Var.clear();
                            this.R0.d++;
                            if (this.E0 == 2) {
                                this.E0 = (byte) 1;
                                return true;
                            }
                        } else {
                            long j4 = xd3Var.e;
                            if (!A0(xd3Var)) {
                                boolean flag = xd3Var.getFlag(1073741824);
                                if (flag) {
                                    e83 e83Var = xd3Var.b;
                                    if (position == 0) {
                                        e83Var.getClass();
                                    } else {
                                        int[] iArr = e83Var.d;
                                        if (iArr == null) {
                                            iArr = new int[1];
                                            e83Var.d = iArr;
                                            e83Var.i.numBytesOfClearData = iArr;
                                        }
                                        iArr[0] = iArr[0] + position;
                                    }
                                }
                                if (this.O0) {
                                    fz6 Y6 = Y();
                                    jr jrVar = Y6.d;
                                    ew4 ew4Var2 = this.X;
                                    ew4Var2.getClass();
                                    jrVar.b(j4, ew4Var2);
                                    Y6.g = true;
                                    this.O0 = false;
                                }
                                if (this.W0) {
                                    long j5 = this.K0;
                                    long j6 = this.X0;
                                    this.Y0 = j5 + j6;
                                    if (j4 <= j5) {
                                        this.X0 = (j5 - j4) + 1 + j6;
                                    }
                                    this.K0 = j4;
                                    this.L0 = j4;
                                    this.W0 = false;
                                }
                                this.K0 = Math.max(this.K0, j4);
                                long j7 = this.L;
                                if (j7 == -9223372036854775807L || j4 - Y().c < j7) {
                                    this.L0 = Math.max(this.L0, j4);
                                }
                                if (k() || xd3Var.isLastSample()) {
                                    fz6 Y7 = Y();
                                    fz6 Y8 = Y();
                                    fz6 fz6Var3 = fz6.i;
                                    if ((Y8.f & 1) != 0) {
                                        j = this.L0;
                                    } else {
                                        j = this.K0;
                                    }
                                    Y7.h = j;
                                }
                                xd3Var.e();
                                if (xd3Var.hasSupplementalData()) {
                                    a0(xd3Var);
                                }
                                p0(xd3Var);
                                int U = U(xd3Var);
                                long j8 = j4 + this.X0;
                                int i4 = this.w0;
                                if (flag) {
                                    zy6Var.c(i4, xd3Var.b, j8, U);
                                } else {
                                    ByteBuffer byteBuffer4 = xd3Var.c;
                                    byteBuffer4.getClass();
                                    zy6Var.f(i4, byteBuffer4.limit(), U, j8);
                                }
                                this.w0 = -1;
                                xd3Var.c = null;
                                this.H0 = true;
                                this.E0 = (byte) 0;
                                this.R0.c++;
                                return true;
                            }
                        }
                        return true;
                    }
                } catch (wd3 e) {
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
            zy6 zy6Var = this.f0;
            zy6Var.getClass();
            zy6Var.flush();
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
        ew4 ew4Var = this.X;
        ew4Var.getClass();
        ArrayList W = W(ew4Var, z);
        if (W.isEmpty() && z) {
            ArrayList W2 = W(ew4Var, false);
            if (!W2.isEmpty()) {
                v0e.g("MediaCodecRenderer", "Drm session requires secure decoder for " + ew4Var.t + ", but no secure decoder available. Trying to proceed with " + W2 + ".");
            }
            return W2;
        }
        return W;
    }

    public int U(xd3 xd3Var) {
        return 0;
    }

    public float V(float f, ew4 ew4Var, ew4[] ew4VarArr) {
        MediaFormat mediaFormat;
        int i = -1;
        for (ew4 ew4Var2 : ew4VarArr) {
            int i2 = ew4Var2.P;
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

    public abstract ArrayList W(ew4 ew4Var, boolean z);

    public long X(long j, long j2, boolean z) {
        return super.g(j, j2);
    }

    public final fz6 Y() {
        ArrayDeque arrayDeque = this.U;
        if (!arrayDeque.isEmpty()) {
            return (fz6) arrayDeque.getLast();
        }
        return this.S0;
    }

    public abstract fq Z(dz6 dz6Var, ew4 ew4Var, MediaCrypto mediaCrypto, float f);

    public abstract void a0(xd3 xd3Var);

    public final void b0(defpackage.dz6 r13, android.media.MediaCrypto r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gz6.b0(dz6, android.media.MediaCrypto):void");
    }

    public final boolean c0(long j, long j2) {
        if (j2 < j) {
            ew4 ew4Var = this.Y;
            if (ew4Var == null || !Objects.equals(ew4Var.t, "audio/opus") || j - j2 > 80000) {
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
                    g06 g06Var = (g06) obj;
                    if (!this.b1.equals(g06Var)) {
                        if (i2 >= 31) {
                            HashSet hashSet = new HashSet(g06Var);
                            HashSet hashSet2 = new HashSet();
                            xsc n = this.b1.n();
                            while (n.hasNext()) {
                                String str = (String) n.next();
                                if (!hashSet.remove(str)) {
                                    hashSet2.add(str);
                                }
                            }
                            zy6 zy6Var = this.f0;
                            if (zy6Var != null) {
                                if (!hashSet2.isEmpty()) {
                                    zy6Var.r(new ArrayList(hashSet2));
                                }
                                if (!hashSet.isEmpty()) {
                                    zy6Var.p(new ArrayList(hashSet));
                                }
                            }
                        }
                        this.b1 = g06Var;
                        return;
                    }
                    return;
                }
                return;
            } else if (Build.VERSION.SDK_INT >= 29) {
                obj.getClass();
                eo2 eo2Var = (eo2) obj;
                this.Z0 = eo2Var;
                zy6 zy6Var2 = this.f0;
                if (zy6Var2 != null) {
                    Bundle bundle = new Bundle();
                    for (Map.Entry entry : eo2Var.a.entrySet()) {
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
                    zy6Var2.setParameters(bundle);
                    return;
                }
                return;
            } else {
                return;
            }
        }
        zc4 zc4Var = (zc4) obj;
        zc4Var.getClass();
        this.b0 = zc4Var;
    }

    public final void d0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gz6.d0():void");
    }

    public final void e0(MediaCrypto mediaCrypto, boolean z) {
        String str;
        ew4 ew4Var = this.X;
        ew4Var.getClass();
        if (this.k0 == null) {
            try {
                List T = T(z);
                this.k0 = new ArrayDeque();
                ArrayList arrayList = (ArrayList) T;
                if (!arrayList.isEmpty()) {
                    this.k0.add((dz6) arrayList.get(0));
                }
                this.l0 = null;
            } catch (jz6 e) {
                throw new ez6(ew4Var, e, z, -49998);
            }
        }
        if (!this.k0.isEmpty()) {
            ArrayDeque arrayDeque = this.k0;
            arrayDeque.getClass();
            while (this.f0 == null) {
                dz6 dz6Var = (dz6) arrayDeque.peekFirst();
                dz6Var.getClass();
                if (!f0(ew4Var) || !C0(dz6Var)) {
                    return;
                }
                try {
                    b0(dz6Var, mediaCrypto);
                } catch (Exception e2) {
                    v0e.h("MediaCodecRenderer", "Failed to initialize decoder: " + dz6Var, e2);
                    arrayDeque.removeFirst();
                    String str2 = "Decoder init failed: " + dz6Var.a + ", " + ew4Var;
                    String str3 = ew4Var.t;
                    if (e2 instanceof MediaCodec.CodecException) {
                        str = ((MediaCodec.CodecException) e2).getDiagnosticInfo();
                    } else {
                        str = null;
                    }
                    ez6 ez6Var = new ez6(str2, e2, str3, z, dz6Var, str);
                    g0(ez6Var);
                    ez6 ez6Var2 = this.l0;
                    if (ez6Var2 == null) {
                        this.l0 = ez6Var;
                    } else {
                        this.l0 = new ez6(ez6Var2.getMessage(), ez6Var2.getCause(), ez6Var2.a, ez6Var2.b, ez6Var2.c, ez6Var2.d);
                    }
                    if (arrayDeque.isEmpty()) {
                        throw this.l0;
                    }
                }
            }
            this.k0 = null;
            return;
        }
        throw new ez6(ew4Var, null, z, -49999);
    }

    public boolean f0(ew4 ew4Var) {
        return true;
    }

    @Override
    public final long g(long j, long j2) {
        return X(j, j2, this.u0);
    }

    public abstract void g0(Exception exc);

    public abstract void h0(long j, long j2, String str);

    public abstract void i0(eo2 eo2Var);

    public abstract void j0(String str);

    public defpackage.be3 k0(defpackage.bb4 r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gz6.k0(bb4):be3");
    }

    public abstract void l0(ew4 ew4Var, MediaFormat mediaFormat);

    public void n0(long j) {
        this.T0 = Math.max(j, this.T0);
        while (true) {
            ArrayDeque arrayDeque = this.U;
            if (!arrayDeque.isEmpty() && j >= ((fz6) arrayDeque.peek()).a) {
                fz6 fz6Var = (fz6) arrayDeque.poll();
                fz6Var.getClass();
                z0(fz6Var);
                o0();
            } else {
                return;
            }
        }
    }

    @Override
    public void o() {
        this.X = null;
        z0(fz6.i);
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

    public abstract boolean r0(long j, long j2, zy6 zy6Var, ByteBuffer byteBuffer, int i, int i2, int i3, long j3, boolean z, boolean z2, ew4 ew4Var);

    @Override
    public void s(long j, boolean z, boolean z2) {
        ArrayDeque arrayDeque = this.U;
        if (!arrayDeque.isEmpty()) {
            this.S0 = (fz6) arrayDeque.getLast();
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

    public final boolean s0(int i) {
        bb4 bb4Var = this.c;
        bb4Var.b();
        xd3 xd3Var = this.P;
        xd3Var.clear();
        int A = A(bb4Var, xd3Var, i | 4);
        if (A == -5) {
            k0(bb4Var);
            return true;
        } else if (A == -4 && xd3Var.isEndOfStream()) {
            this.M0 = true;
            q0();
            return false;
        } else {
            return false;
        }
    }

    public final void t0() {
        try {
            zy6 zy6Var = this.f0;
            if (zy6Var != null) {
                zy6Var.release();
                this.R0.b++;
                dz6 dz6Var = this.m0;
                dz6Var.getClass();
                j0(dz6Var.a);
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
        ByteBuffer byteBuffer = g40.a;
        d68 d68Var = this.V;
        d68Var.a = byteBuffer;
        d68Var.c = 0;
        d68Var.b = 2;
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
    public void y(defpackage.ew4[] r13, long r14, long r16, defpackage.sb7 r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gz6.y(ew4[], long, long, sb7):void");
    }

    public final void y0(xw3 xw3Var) {
        xv2.D(this.Z, xw3Var);
        this.Z = xw3Var;
    }

    @Override
    public final void z() {
        Y().e = this.L;
    }

    public final void z0(fz6 fz6Var) {
        this.S0 = fz6Var;
        long j = fz6Var.c;
        if (j != -9223372036854775807L) {
            this.U0 = true;
            m0(j);
        }
    }

    public void m0(long j) {
    }

    public void p0(xd3 xd3Var) {
    }
}
