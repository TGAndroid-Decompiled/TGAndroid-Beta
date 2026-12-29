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
public abstract class su6 extends ui0 {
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
    public final ku6 O;
    public boolean O0;
    public final xb3 P;
    public boolean P0;
    public final xb3 Q;
    public o94 Q0;
    public final xb3 R;
    public ub3 R0;
    public final zi0 S;
    public ru6 S0;
    public final MediaCodec.BufferInfo T;
    public long T0;
    public final ArrayDeque U;
    public boolean U0;
    public final o18 V;
    public boolean V0;
    public final AtomicInteger W;
    public boolean W0;
    public et4 X;
    public long X0;
    public et4 Y;
    public long Y0;
    public zu3 Z;
    public km2 Z0;
    public zu3 a0;
    public km2 a1;
    public ja4 b0;
    public rv5 b1;
    public MediaCrypto c0;
    public float d0;
    public float e0;
    public lu6 f0;
    public et4 g0;
    public MediaFormat h0;
    public boolean i0;
    public float j0;
    public ArrayDeque k0;
    public qu6 l0;
    public pu6 m0;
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

    public su6(Context context, int i, ku6 ku6Var) {
        super(i);
        this.N = context.getApplicationContext();
        this.O = ku6Var;
        this.W = new AtomicInteger();
        this.P = new xb3(0, 0);
        this.Q = new xb3(0, 0);
        this.R = new xb3(2, 0);
        ?? xb3Var = new xb3(2, 0);
        xb3Var.w = (byte) 32;
        this.S = xb3Var;
        this.T = new MediaCodec.BufferInfo();
        this.d0 = 1.0f;
        this.e0 = 1.0f;
        this.U = new ArrayDeque();
        this.S0 = ru6.i;
        xb3Var.b(0);
        xb3Var.c.order(ByteOrder.nativeOrder());
        ?? obj = new Object();
        obj.a = q40.a;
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
        int i2 = rv5.c;
        this.b1 = nj9.s;
        km2 km2Var = km2.b;
        this.Z0 = km2Var;
        this.a1 = km2Var;
    }

    public boolean A0(xb3 xb3Var) {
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
        o94 o94Var = this.Q0;
        if (o94Var == null) {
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
                throw e(e, this.X, false, lbf.C(e.getErrorCode()));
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
                ou6 N = N(e2, this.m0);
                if (N.a == 1101) {
                    i = 4006;
                } else {
                    i = 4003;
                }
                throw e(N, this.X, z, i);
            }
        }
        this.Q0 = null;
        throw o94Var;
    }

    public boolean B0() {
        return this.H0;
    }

    public boolean C0(pu6 pu6Var) {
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
            } catch (o94 e) {
                tgg.h("MediaCodecRenderer", "Failed to update the DRM session, releasing the codec instead.", e);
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

    public boolean E0(et4 et4Var) {
        return false;
    }

    public abstract int F0(et4 et4Var);

    @Override
    public final int G(et4 et4Var) {
        try {
            return F0(et4Var);
        } catch (vu6 e) {
            throw this.e(e, et4Var, false, 4002);
        }
    }

    public final void G0(et4 et4Var) {
        if (this.f0 != null && this.G0 != 3 && this.n != 0) {
            float f = this.e0;
            et4Var.getClass();
            et4[] et4VarArr = this.s;
            et4VarArr.getClass();
            float V = V(f, et4Var, et4VarArr);
            float f2 = this.j0;
            if (f2 != V && V != -1.0f) {
                if (f2 != -1.0f || V > 0.0f) {
                    Bundle bundle = new Bundle();
                    bundle.putFloat("operating-rate", V);
                    lu6 lu6Var = this.f0;
                    lu6Var.getClass();
                    lu6Var.setParameters(bundle);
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
        zu3 zu3Var = this.a0;
        zu3Var.getClass();
        qw4 h = zu3Var.h();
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
        et4 et4Var = (et4) this.S0.d.n(j);
        if (et4Var == null && this.U0 && this.h0 != null) {
            et4Var = (et4) this.S0.d.m();
        }
        if (et4Var != null) {
            this.Y = et4Var;
        } else if (!this.i0 || (et4Var = this.Y) == null) {
            return;
        }
        l0(et4Var, this.h0);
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
        zi0 zi0Var;
        int i;
        int i2;
        int i3;
        byte b;
        wyh.q(!this.N0);
        zi0 zi0Var2 = this.S;
        if (zi0Var2.e()) {
            ByteBuffer byteBuffer = zi0Var2.c;
            int i4 = this.x0;
            int i5 = zi0Var2.s;
            long j3 = zi0Var2.e;
            boolean c0 = c0(this.x, zi0Var2.r);
            boolean isEndOfStream = zi0Var2.isEndOfStream();
            et4 et4Var = this.Y;
            et4Var.getClass();
            zi0Var = zi0Var2;
            if (r0(j, j2, null, byteBuffer, i4, 0, i5, j3, c0, isEndOfStream, et4Var)) {
                n0(zi0Var.r);
                zi0Var.clear();
            }
            return false;
        }
        zi0Var = zi0Var2;
        if (this.M0) {
            this.N0 = true;
            return false;
        }
        ?? r1 = 0;
        boolean z = this.B0;
        xb3 xb3Var = this.R;
        if (z) {
            wyh.q(zi0Var.d(xb3Var));
            this.B0 = false;
        }
        if (this.C0) {
            if (!zi0Var.e()) {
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
        wyh.q(!this.M0);
        ey3 ey3Var = this.c;
        ey3Var.b();
        xb3Var.clear();
        while (true) {
            xb3Var.clear();
            int A = A(ey3Var, xb3Var, r1);
            if (A != -5) {
                if (A != -4) {
                    if (A == -3) {
                        if (k()) {
                            Y().h = this.K0;
                        }
                    } else {
                        rfe.a();
                        return r1;
                    }
                } else if (xb3Var.isEndOfStream()) {
                    this.M0 = true;
                    Y().h = this.K0;
                    break;
                } else {
                    this.K0 = Math.max(this.K0, xb3Var.e);
                    if (k() || this.Q.isLastSample()) {
                        Y().h = this.K0;
                    }
                    byte[] bArr = null;
                    if (this.O0) {
                        et4 et4Var2 = this.X;
                        et4Var2.getClass();
                        this.Y = et4Var2;
                        if (Objects.equals(et4Var2.t, "audio/opus") && !this.Y.w.isEmpty()) {
                            byte[] bArr2 = (byte[]) this.Y.w.get(r1);
                            int i6 = ((bArr2[11] & 255) << 8) | (bArr2[10] & 255);
                            dt4 a = this.Y.a();
                            a.Q = i6;
                            this.Y = new et4(a);
                        }
                        l0(this.Y, null);
                        this.O0 = r1;
                    }
                    xb3Var.c();
                    et4 et4Var3 = this.Y;
                    if (et4Var3 != null && Objects.equals(et4Var3.t, "audio/opus")) {
                        if (xb3Var.hasSupplementalData()) {
                            xb3Var.a = this.Y;
                            a0(xb3Var);
                        }
                        if (this.x - xb3Var.e <= 80000) {
                            List list = this.Y.w;
                            xb3Var.c.getClass();
                            if (xb3Var.c.limit() - xb3Var.c.position() != 0) {
                                o18 o18Var = this.V;
                                if (o18Var.b == 2 && (list.size() == 1 || list.size() == 3)) {
                                    bArr = (byte[]) list.get(r1);
                                }
                                ByteBuffer byteBuffer2 = xb3Var.c;
                                int position = byteBuffer2.position();
                                int limit = byteBuffer2.limit();
                                int i7 = limit - position;
                                int i8 = (i7 + 255) / 255;
                                int i9 = i8 + 27 + i7;
                                if (o18Var.b == 2) {
                                    if (bArr != null) {
                                        i = bArr.length + 28;
                                    } else {
                                        i = 47;
                                    }
                                    i9 = i + 44 + i9;
                                } else {
                                    i = r1;
                                }
                                if (o18Var.a.capacity() < i9) {
                                    o18Var.a = ByteBuffer.allocate(i9).order(ByteOrder.LITTLE_ENDIAN);
                                } else {
                                    o18Var.a.clear();
                                }
                                ByteBuffer byteBuffer3 = o18Var.a;
                                if (o18Var.b == 2) {
                                    if (bArr != null) {
                                        o18.d(byteBuffer3, 0L, 0, 1, true);
                                        i3 = limit;
                                        byteBuffer3.put(a5i.a(bArr.length));
                                        byteBuffer3.put(bArr);
                                        i2 = position;
                                        byteBuffer3.putInt(22, lbf.q(byteBuffer3.arrayOffset(), bArr.length + 28, 0, byteBuffer3.array()));
                                        byteBuffer3.position(bArr.length + 28);
                                    } else {
                                        i2 = position;
                                        i3 = limit;
                                        byteBuffer3.put(o18.d);
                                    }
                                    byteBuffer3.put(o18.e);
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
                                int b3 = o18Var.c + ((int) ((pxh.b(b2, b) * 48000) / 1000000));
                                o18Var.c = b3;
                                o18.d(byteBuffer3, b3, o18Var.b, i8, false);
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
                                if (o18Var.b == 2) {
                                    byteBuffer3.putInt(i + 66, lbf.q(byteBuffer3.arrayOffset() + i + 44, byteBuffer3.limit() - byteBuffer3.position(), 0, byteBuffer3.array()));
                                } else {
                                    byteBuffer3.putInt(22, lbf.q(byteBuffer3.arrayOffset(), byteBuffer3.limit() - byteBuffer3.position(), 0, byteBuffer3.array()));
                                }
                                o18Var.b++;
                                o18Var.a = byteBuffer3;
                                xb3Var.clear();
                                xb3Var.b(o18Var.a.remaining());
                                xb3Var.c.put(o18Var.a);
                                xb3Var.c();
                            }
                        }
                    }
                    if (zi0Var.e()) {
                        long j4 = this.x;
                        if (c0(j4, zi0Var.r) != c0(j4, xb3Var.e)) {
                            break;
                        }
                    }
                    if (!zi0Var.d(xb3Var)) {
                        break;
                    }
                    r1 = 0;
                }
            } else {
                k0(ey3Var);
                break;
            }
        }
        this.B0 = true;
        if (zi0Var.e()) {
            zi0Var.c();
        }
        if (!zi0Var.e() && !this.M0 && !this.C0) {
            return false;
        }
        return true;
    }

    public abstract bc3 M(pu6 pu6Var, et4 et4Var, et4 et4Var2, boolean z);

    public ou6 N(IllegalStateException illegalStateException, pu6 pu6Var) {
        return new ou6(illegalStateException, pu6Var);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.su6.P(long, long):boolean");
    }

    public final boolean Q() {
        long j;
        long j2;
        long j3;
        ru6 Y = Y();
        y2a y2aVar = this.r;
        y2aVar.getClass();
        Y.f = y2aVar.a();
        lu6 lu6Var = this.f0;
        if (lu6Var != null && this.F0 != 2 && !this.M0) {
            int i = this.w0;
            xb3 xb3Var = this.Q;
            if (i < 0) {
                int j4 = lu6Var.j();
                this.w0 = j4;
                if (j4 >= 0) {
                    xb3Var.c = lu6Var.getInputBuffer(j4);
                    xb3Var.clear();
                }
            }
            if (this.F0 == 1) {
                if (!this.s0) {
                    this.I0 = true;
                    lu6Var.e(this.w0, 0, 4, 0L);
                    this.w0 = -1;
                    xb3Var.c = null;
                }
                this.F0 = (byte) 2;
                return false;
            } else if (this.q0) {
                this.q0 = false;
                ByteBuffer byteBuffer = xb3Var.c;
                byteBuffer.getClass();
                byteBuffer.put(c1);
                lu6Var.e(this.w0, 38, 0, 0L);
                this.w0 = -1;
                xb3Var.c = null;
                this.H0 = true;
                return true;
            } else {
                if (this.E0 == 1) {
                    int i2 = 0;
                    while (true) {
                        et4 et4Var = this.g0;
                        et4Var.getClass();
                        if (i2 >= et4Var.w.size()) {
                            break;
                        }
                        ByteBuffer byteBuffer2 = xb3Var.c;
                        byteBuffer2.getClass();
                        byteBuffer2.put((byte[]) this.g0.w.get(i2));
                        i2++;
                    }
                    this.E0 = (byte) 2;
                }
                ByteBuffer byteBuffer3 = xb3Var.c;
                byteBuffer3.getClass();
                int position = byteBuffer3.position();
                ey3 ey3Var = this.c;
                ey3Var.b();
                try {
                    lu6Var.l(new ao6(this, ey3Var, (byte) 5));
                    int i3 = this.W.get();
                    if (i3 == -3) {
                        if (k()) {
                            ru6 Y2 = Y();
                            ru6 Y3 = Y();
                            ru6 ru6Var = ru6.i;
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
                            xb3Var.clear();
                            this.E0 = (byte) 1;
                        }
                        k0(ey3Var);
                        return true;
                    } else if (xb3Var.isEndOfStream()) {
                        ru6 Y4 = Y();
                        ru6 Y5 = Y();
                        ru6 ru6Var2 = ru6.i;
                        if ((Y5.f & 1) != 0) {
                            j2 = this.L0;
                        } else {
                            j2 = this.K0;
                        }
                        Y4.h = j2;
                        if (this.E0 == 2) {
                            xb3Var.clear();
                            this.E0 = (byte) 1;
                        }
                        this.M0 = true;
                        if (!this.H0) {
                            q0();
                            return false;
                        } else if (!this.s0) {
                            this.I0 = true;
                            lu6Var.e(this.w0, 0, 4, 0L);
                            this.w0 = -1;
                            xb3Var.c = null;
                            return false;
                        }
                    } else {
                        if (!this.H0 && !xb3Var.isKeyFrame()) {
                            xb3Var.clear();
                            this.R0.d++;
                            if (this.E0 == 2) {
                                this.E0 = (byte) 1;
                                return true;
                            }
                        } else {
                            long j5 = xb3Var.e;
                            if (!A0(xb3Var)) {
                                boolean flag = xb3Var.getFlag(1073741824);
                                if (flag) {
                                    e63 e63Var = xb3Var.b;
                                    if (position == 0) {
                                        e63Var.getClass();
                                    } else {
                                        int[] iArr = e63Var.d;
                                        if (iArr == null) {
                                            iArr = new int[1];
                                            e63Var.d = iArr;
                                            e63Var.i.numBytesOfClearData = iArr;
                                        }
                                        iArr[0] = iArr[0] + position;
                                    }
                                }
                                if (this.O0) {
                                    ru6 Y6 = Y();
                                    ur urVar = Y6.d;
                                    et4 et4Var2 = this.X;
                                    et4Var2.getClass();
                                    urVar.b(j5, et4Var2);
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
                                if (k() || xb3Var.isLastSample()) {
                                    ru6 Y7 = Y();
                                    ru6 Y8 = Y();
                                    ru6 ru6Var3 = ru6.i;
                                    if ((Y8.f & 1) != 0) {
                                        j = this.L0;
                                    } else {
                                        j = this.K0;
                                    }
                                    Y7.h = j;
                                }
                                xb3Var.c();
                                if (xb3Var.hasSupplementalData()) {
                                    a0(xb3Var);
                                }
                                p0(xb3Var);
                                int U = U(xb3Var);
                                long j9 = j5 + this.X0;
                                int i4 = this.w0;
                                if (flag) {
                                    lu6Var.d(i4, xb3Var.b, j9, U);
                                } else {
                                    ByteBuffer byteBuffer4 = xb3Var.c;
                                    byteBuffer4.getClass();
                                    lu6Var.e(i4, byteBuffer4.limit(), U, j9);
                                }
                                this.w0 = -1;
                                xb3Var.c = null;
                                this.H0 = true;
                                this.E0 = (byte) 0;
                                this.R0.c++;
                                return true;
                            }
                        }
                        return true;
                    }
                } catch (wb3 e) {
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
            lu6 lu6Var = this.f0;
            lu6Var.getClass();
            lu6Var.flush();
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
        et4 et4Var = this.X;
        et4Var.getClass();
        ArrayList W = W(et4Var, z);
        if (W.isEmpty() && z) {
            ArrayList W2 = W(et4Var, false);
            if (!W2.isEmpty()) {
                tgg.g("MediaCodecRenderer", "Drm session requires secure decoder for " + et4Var.t + ", but no secure decoder available. Trying to proceed with " + W2 + ".");
            }
            return W2;
        }
        return W;
    }

    public int U(xb3 xb3Var) {
        return 0;
    }

    public float V(float f, et4 et4Var, et4[] et4VarArr) {
        MediaFormat mediaFormat;
        int i = -1;
        for (et4 et4Var2 : et4VarArr) {
            int i2 = et4Var2.P;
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

    public abstract ArrayList W(et4 et4Var, boolean z);

    public long X(long j, long j2, boolean z) {
        return super.g(j, j2);
    }

    public final ru6 Y() {
        ArrayDeque arrayDeque = this.U;
        if (!arrayDeque.isEmpty()) {
            return (ru6) arrayDeque.getLast();
        }
        return this.S0;
    }

    public abstract qq Z(pu6 pu6Var, et4 et4Var, MediaCrypto mediaCrypto, float f);

    public abstract void a0(xb3 xb3Var);

    public final void b0(defpackage.pu6 r13, android.media.MediaCrypto r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.su6.b0(pu6, android.media.MediaCrypto):void");
    }

    public final boolean c0(long j, long j2) {
        if (j2 < j) {
            et4 et4Var = this.Y;
            if (et4Var == null || !Objects.equals(et4Var.t, "audio/opus") || j - j2 > 80000) {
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
                    rv5 rv5Var = (rv5) obj;
                    if (!this.b1.equals(rv5Var)) {
                        if (i2 >= 31) {
                            HashSet hashSet = new HashSet(rv5Var);
                            HashSet hashSet2 = new HashSet();
                            s8f n = this.b1.n();
                            while (n.hasNext()) {
                                String str = (String) n.next();
                                if (!hashSet.remove(str)) {
                                    hashSet2.add(str);
                                }
                            }
                            lu6 lu6Var = this.f0;
                            if (lu6Var != null) {
                                if (!hashSet2.isEmpty()) {
                                    lu6Var.q(new ArrayList(hashSet2));
                                }
                                if (!hashSet.isEmpty()) {
                                    lu6Var.o(new ArrayList(hashSet));
                                }
                            }
                        }
                        this.b1 = rv5Var;
                        return;
                    }
                    return;
                }
                return;
            } else if (Build.VERSION.SDK_INT >= 29) {
                obj.getClass();
                km2 km2Var = (km2) obj;
                this.Z0 = km2Var;
                lu6 lu6Var2 = this.f0;
                if (lu6Var2 != null) {
                    Bundle bundle = new Bundle();
                    for (Map.Entry entry : km2Var.a.entrySet()) {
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
                    lu6Var2.setParameters(bundle);
                    return;
                }
                return;
            } else {
                return;
            }
        }
        ja4 ja4Var = (ja4) obj;
        ja4Var.getClass();
        this.b0 = ja4Var;
    }

    public final void d0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.su6.d0():void");
    }

    public final void e0(MediaCrypto mediaCrypto, boolean z) {
        String str;
        et4 et4Var = this.X;
        et4Var.getClass();
        if (this.k0 == null) {
            try {
                List T = T(z);
                this.k0 = new ArrayDeque();
                ArrayList arrayList = (ArrayList) T;
                if (!arrayList.isEmpty()) {
                    this.k0.add((pu6) arrayList.get(0));
                }
                this.l0 = null;
            } catch (vu6 e) {
                throw new qu6(et4Var, e, z, -49998);
            }
        }
        if (!this.k0.isEmpty()) {
            ArrayDeque arrayDeque = this.k0;
            arrayDeque.getClass();
            while (this.f0 == null) {
                pu6 pu6Var = (pu6) arrayDeque.peekFirst();
                pu6Var.getClass();
                if (!f0(et4Var) || !C0(pu6Var)) {
                    return;
                }
                try {
                    b0(pu6Var, mediaCrypto);
                } catch (Exception e2) {
                    tgg.h("MediaCodecRenderer", "Failed to initialize decoder: " + pu6Var, e2);
                    arrayDeque.removeFirst();
                    String str2 = "Decoder init failed: " + pu6Var.a + ", " + et4Var;
                    String str3 = et4Var.t;
                    if (e2 instanceof MediaCodec.CodecException) {
                        str = ((MediaCodec.CodecException) e2).getDiagnosticInfo();
                    } else {
                        str = null;
                    }
                    qu6 qu6Var = new qu6(str2, e2, str3, z, pu6Var, str);
                    g0(qu6Var);
                    qu6 qu6Var2 = this.l0;
                    if (qu6Var2 == null) {
                        this.l0 = qu6Var;
                    } else {
                        this.l0 = new qu6(qu6Var2.getMessage(), qu6Var2.getCause(), qu6Var2.a, qu6Var2.b, qu6Var2.c, qu6Var2.d);
                    }
                    if (arrayDeque.isEmpty()) {
                        throw this.l0;
                    }
                }
            }
            this.k0 = null;
            return;
        }
        throw new qu6(et4Var, null, z, -49999);
    }

    public boolean f0(et4 et4Var) {
        return true;
    }

    @Override
    public final long g(long j, long j2) {
        return X(j, j2, this.u0);
    }

    public abstract void g0(Exception exc);

    public abstract void h0(long j, long j2, String str);

    public abstract void i0(km2 km2Var);

    public abstract void j0(String str);

    public defpackage.bc3 k0(defpackage.ey3 r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.su6.k0(ey3):bc3");
    }

    public abstract void l0(et4 et4Var, MediaFormat mediaFormat);

    public void n0(long j) {
        this.T0 = Math.max(j, this.T0);
        while (true) {
            ArrayDeque arrayDeque = this.U;
            if (!arrayDeque.isEmpty() && j >= ((ru6) arrayDeque.peek()).a) {
                ru6 ru6Var = (ru6) arrayDeque.poll();
                ru6Var.getClass();
                z0(ru6Var);
                o0();
            } else {
                return;
            }
        }
    }

    public abstract void o0();

    @Override
    public void p() {
        this.X = null;
        z0(ru6.i);
        this.U.clear();
        if (this.A0) {
            this.A0 = false;
            v0();
            return;
        }
        S();
    }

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
            this.S0 = (ru6) arrayDeque.getLast();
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

    public abstract boolean r0(long j, long j2, lu6 lu6Var, ByteBuffer byteBuffer, int i, int i2, int i3, long j3, boolean z, boolean z2, et4 et4Var);

    public final boolean s0(int i) {
        ey3 ey3Var = this.c;
        ey3Var.b();
        xb3 xb3Var = this.P;
        xb3Var.clear();
        int A = A(ey3Var, xb3Var, i | 4);
        if (A == -5) {
            k0(ey3Var);
            return true;
        } else if (A == -4 && xb3Var.isEndOfStream()) {
            this.M0 = true;
            q0();
            return false;
        } else {
            return false;
        }
    }

    public final void t0() {
        try {
            lu6 lu6Var = this.f0;
            if (lu6Var != null) {
                lu6Var.release();
                this.R0.b++;
                pu6 pu6Var = this.m0;
                pu6Var.getClass();
                j0(pu6Var.a);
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
        ByteBuffer byteBuffer = q40.a;
        o18 o18Var = this.V;
        o18Var.a = byteBuffer;
        o18Var.c = 0;
        o18Var.b = 2;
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
    public void y(defpackage.et4[] r13, long r14, long r16, defpackage.h77 r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.su6.y(et4[], long, long, h77):void");
    }

    public final void y0(zu3 zu3Var) {
        eu2.D(this.Z, zu3Var);
        this.Z = zu3Var;
    }

    @Override
    public final void z() {
        Y().e = this.L;
    }

    public final void z0(ru6 ru6Var) {
        this.S0 = ru6Var;
        long j = ru6Var.c;
        if (j != -9223372036854775807L) {
            this.U0 = true;
            m0(j);
        }
    }

    public void m0(long j) {
    }

    public void p0(xb3 xb3Var) {
    }
}
