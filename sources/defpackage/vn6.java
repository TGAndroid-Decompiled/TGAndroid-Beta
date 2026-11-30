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
public abstract class vn6 extends vg0 {
    public static final byte[] Z0 = {0, 0, 1, 103, 66, -64, 11, -38, 37, -112, 0, 0, 1, 104, -50, 15, 19, 32, 0, 0, 1, 101, -120, -124, 13, -50, 113, 24, -96, 0, 47, -65, 28, 49, -61, 39, 93, 120};
    public boolean A0;
    public byte B0;
    public byte C0;
    public byte D0;
    public boolean E0;
    public boolean F0;
    public boolean G0;
    public long H0;
    public long I0;
    public boolean J0;
    public final Context K;
    public boolean K0;
    public final nn6 L;
    public boolean L0;
    public final ba3 M;
    public boolean M0;
    public final ba3 N;
    public n64 N0;
    public final ba3 O;
    public y93 O0;
    public final ah0 P;
    public un6 P0;
    public final MediaCodec.BufferInfo Q;
    public long Q0;
    public final ArrayDeque R;
    public boolean R0;
    public final dt7 S;
    public boolean S0;
    public final AtomicInteger T;
    public boolean T0;
    public ip4 U;
    public long U0;
    public ip4 V;
    public long V0;
    public tr3 W;
    public yk2 W0;
    public tr3 X;
    public yk2 X0;
    public f74 Y;
    public aq5 Y0;
    public MediaCrypto Z;
    public float a0;
    public float b0;
    public on6 c0;
    public ip4 d0;
    public MediaFormat e0;
    public boolean f0;
    public float g0;
    public ArrayDeque h0;
    public tn6 i0;
    public sn6 j0;
    public byte k0;
    public boolean l0;
    public boolean m0;
    public boolean n0;
    public boolean o0;
    public boolean p0;
    public long q0;
    public boolean r0;
    public long s0;
    public int t0;
    public int u0;
    public ByteBuffer v0;
    public boolean w0;
    public boolean x0;
    public boolean y0;
    public boolean z0;

    public vn6(Context context, int i, nn6 nn6Var) {
        super(i);
        this.K = context.getApplicationContext();
        this.L = nn6Var;
        this.T = new AtomicInteger();
        this.M = new ba3(0, 0);
        this.N = new ba3(0, 0);
        this.O = new ba3(2, 0);
        ?? ba3Var = new ba3(2, 0);
        ba3Var.w = (byte) 32;
        this.P = ba3Var;
        this.Q = new MediaCodec.BufferInfo();
        this.a0 = 1.0f;
        this.b0 = 1.0f;
        this.R = new ArrayDeque();
        this.P0 = un6.i;
        ba3Var.c(0);
        ba3Var.c.order(ByteOrder.nativeOrder());
        ?? obj = new Object();
        obj.a = p20.a;
        obj.c = 0;
        obj.b = 2;
        this.S = obj;
        this.g0 = -1.0f;
        this.k0 = (byte) 0;
        this.B0 = (byte) 0;
        this.t0 = -1;
        this.u0 = -1;
        this.s0 = -9223372036854775807L;
        this.H0 = -9223372036854775807L;
        this.I0 = -9223372036854775807L;
        this.Q0 = -9223372036854775807L;
        this.q0 = -9223372036854775807L;
        this.C0 = (byte) 0;
        this.D0 = (byte) 0;
        this.O0 = new Object();
        this.T0 = false;
        this.U0 = 0L;
        this.V0 = -9223372036854775807L;
        int i2 = aq5.c;
        this.Y0 = yb9.s;
        yk2 yk2Var = yk2.b;
        this.W0 = yk2Var;
        this.X0 = yk2Var;
    }

    public boolean A0(ba3 ba3Var) {
        return false;
    }

    @Override
    public void B(long j, long j2) {
        int i;
        boolean z = false;
        if (this.M0) {
            this.M0 = false;
            q0();
        }
        n64 n64Var = this.N0;
        if (n64Var == null) {
            try {
                if (this.K0) {
                    u0();
                    return;
                } else if (this.U == null && !s0(2)) {
                    return;
                } else {
                    d0();
                    if (this.x0) {
                        Trace.beginSection("bypassRender");
                        do {
                        } while (L(j, j2));
                        Trace.endSection();
                    } else if (this.c0 != null) {
                        this.h.getClass();
                        SystemClock.elapsedRealtime();
                        Trace.beginSection("drainAndFeed");
                        do {
                        } while (P(j, j2));
                        do {
                        } while (Q());
                        Trace.endSection();
                    } else {
                        this.O0.d += F(j);
                        s0(1);
                    }
                    synchronized (this.O0) {
                    }
                    return;
                }
            } catch (MediaCodec.CryptoException e) {
                throw e(e, this.U, false, xec.A(e.getErrorCode()));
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
                rn6 N = N(e2, this.j0);
                if (N.a == 1101) {
                    i = 4006;
                } else {
                    i = 4003;
                }
                throw e(N, this.U, z, i);
            }
        }
        this.N0 = null;
        throw n64Var;
    }

    public boolean B0() {
        return this.E0;
    }

    public boolean C0(sn6 sn6Var) {
        return true;
    }

    public boolean D0() {
        byte b = this.D0;
        if (b == 3 || ((this.l0 && !this.G0) || (this.m0 && (this.F0 || this.C0 == 1)))) {
            return true;
        }
        if (b == 2) {
            try {
                H0();
                return false;
            } catch (n64 e) {
                bid.g("MediaCodecRenderer", "Failed to update the DRM session, releasing the codec instead.", e);
                return true;
            }
        }
        return false;
    }

    @Override
    public void E(float f, float f2) {
        this.a0 = f;
        this.b0 = f2;
        G0(this.d0);
    }

    public boolean E0(ip4 ip4Var) {
        return false;
    }

    public abstract int F0(ip4 ip4Var);

    @Override
    public final int G(ip4 ip4Var) {
        try {
            return F0(ip4Var);
        } catch (yn6 e) {
            throw this.e(e, ip4Var, false, 4002);
        }
    }

    public final void G0(ip4 ip4Var) {
        if (this.c0 != null && this.D0 != 3 && this.n != 0) {
            float f = this.b0;
            ip4Var.getClass();
            ip4[] ip4VarArr = this.s;
            ip4VarArr.getClass();
            float V = V(f, ip4Var, ip4VarArr);
            float f2 = this.g0;
            if (f2 != V && V != -1.0f) {
                if (f2 != -1.0f || V > 0.0f) {
                    Bundle bundle = new Bundle();
                    bundle.putFloat("operating-rate", V);
                    on6 on6Var = this.c0;
                    on6Var.getClass();
                    on6Var.setParameters(bundle);
                    this.g0 = V;
                }
            }
        }
    }

    @Override
    public final int H() {
        return 8;
    }

    public final void H0() {
        tr3 tr3Var = this.X;
        tr3Var.getClass();
        ls4 h = tr3Var.h();
        if (h != null) {
            try {
                MediaCrypto mediaCrypto = this.Z;
                mediaCrypto.getClass();
                mediaCrypto.setMediaDrmSession(h.b);
            } catch (MediaCryptoException e) {
                throw e(e, this.U, false, 6006);
            }
        }
        y0(this.X);
        this.C0 = (byte) 0;
        this.D0 = (byte) 0;
    }

    public final void I0(long j) {
        ip4 ip4Var = (ip4) this.P0.d.j(j);
        if (ip4Var == null && this.R0 && this.e0 != null) {
            ip4Var = (ip4) this.P0.d.i();
        }
        if (ip4Var != null) {
            this.V = ip4Var;
        } else if (!this.f0 || (ip4Var = this.V) == null) {
            return;
        }
        l0(ip4Var, this.e0);
        this.f0 = false;
        this.R0 = false;
    }

    public final void K(MediaFormat mediaFormat) {
        if (Build.VERSION.SDK_INT >= 29) {
            for (Map.Entry entry : this.W0.a.entrySet()) {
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
        ah0 ah0Var;
        int i;
        int i2;
        int i3;
        byte b;
        yye.p(!this.K0);
        ah0 ah0Var2 = this.P;
        if (ah0Var2.f()) {
            ByteBuffer byteBuffer = ah0Var2.c;
            int i4 = this.u0;
            int i5 = ah0Var2.s;
            long j3 = ah0Var2.e;
            boolean c0 = c0(this.x, ah0Var2.r);
            boolean isEndOfStream = ah0Var2.isEndOfStream();
            ip4 ip4Var = this.V;
            ip4Var.getClass();
            ah0Var = ah0Var2;
            if (r0(j, j2, null, byteBuffer, i4, 0, i5, j3, c0, isEndOfStream, ip4Var)) {
                n0(ah0Var.r);
                ah0Var.clear();
            }
            return false;
        }
        ah0Var = ah0Var2;
        if (this.J0) {
            this.K0 = true;
            return false;
        }
        ?? r1 = 0;
        boolean z = this.y0;
        ba3 ba3Var = this.O;
        if (z) {
            yye.p(ah0Var.e(ba3Var));
            this.y0 = false;
        }
        if (this.z0) {
            if (!ah0Var.f()) {
                this.x0 = false;
                v0();
                this.z0 = false;
                d0();
                if (!this.x0) {
                    return false;
                }
            } else {
                return true;
            }
        }
        yye.p(!this.J0);
        vn4 vn4Var = this.c;
        vn4Var.t();
        ba3Var.clear();
        while (true) {
            ba3Var.clear();
            int A = A(vn4Var, ba3Var, r1);
            if (A != -5) {
                if (A != -4) {
                    if (A == -3) {
                        if (m()) {
                            Y().h = this.H0;
                        }
                    } else {
                        wtb.g();
                        return r1;
                    }
                } else if (ba3Var.isEndOfStream()) {
                    this.J0 = true;
                    Y().h = this.H0;
                    break;
                } else {
                    this.H0 = Math.max(this.H0, ba3Var.e);
                    if (m() || this.N.isLastSample()) {
                        Y().h = this.H0;
                    }
                    byte[] bArr = null;
                    if (this.L0) {
                        ip4 ip4Var2 = this.U;
                        ip4Var2.getClass();
                        this.V = ip4Var2;
                        if (Objects.equals(ip4Var2.t, "audio/opus") && !this.V.w.isEmpty()) {
                            byte[] bArr2 = (byte[]) this.V.w.get(r1);
                            int i6 = ((bArr2[11] & 255) << 8) | (bArr2[10] & 255);
                            hp4 a = this.V.a();
                            a.Q = i6;
                            this.V = new ip4(a);
                        }
                        l0(this.V, null);
                        this.L0 = r1;
                    }
                    ba3Var.d();
                    ip4 ip4Var3 = this.V;
                    if (ip4Var3 != null && Objects.equals(ip4Var3.t, "audio/opus")) {
                        if (ba3Var.hasSupplementalData()) {
                            ba3Var.a = this.V;
                            a0(ba3Var);
                        }
                        if (this.x - ba3Var.e <= 80000) {
                            List list = this.V.w;
                            ba3Var.c.getClass();
                            if (ba3Var.c.limit() - ba3Var.c.position() != 0) {
                                dt7 dt7Var = this.S;
                                if (dt7Var.b == 2 && (list.size() == 1 || list.size() == 3)) {
                                    bArr = (byte[]) list.get(r1);
                                }
                                ByteBuffer byteBuffer2 = ba3Var.c;
                                int position = byteBuffer2.position();
                                int limit = byteBuffer2.limit();
                                int i7 = limit - position;
                                int i8 = (i7 + 255) / 255;
                                int i9 = i8 + 27 + i7;
                                if (dt7Var.b == 2) {
                                    if (bArr != null) {
                                        i = bArr.length + 28;
                                    } else {
                                        i = 47;
                                    }
                                    i9 = i + 44 + i9;
                                } else {
                                    i = r1;
                                }
                                if (dt7Var.a.capacity() < i9) {
                                    dt7Var.a = ByteBuffer.allocate(i9).order(ByteOrder.LITTLE_ENDIAN);
                                } else {
                                    dt7Var.a.clear();
                                }
                                ByteBuffer byteBuffer3 = dt7Var.a;
                                if (dt7Var.b == 2) {
                                    if (bArr != null) {
                                        dt7.d(byteBuffer3, 0L, 0, 1, true);
                                        i3 = limit;
                                        byteBuffer3.put(a5f.a(bArr.length));
                                        byteBuffer3.put(bArr);
                                        i2 = position;
                                        byteBuffer3.putInt(22, xec.p(byteBuffer3.arrayOffset(), bArr.length + 28, 0, byteBuffer3.array()));
                                        byteBuffer3.position(bArr.length + 28);
                                    } else {
                                        i2 = position;
                                        i3 = limit;
                                        byteBuffer3.put(dt7.d);
                                    }
                                    byteBuffer3.put(dt7.e);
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
                                int b3 = dt7Var.c + ((int) ((zxe.b(b2, b) * 48000) / 1000000));
                                dt7Var.c = b3;
                                dt7.d(byteBuffer3, b3, dt7Var.b, i8, false);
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
                                if (dt7Var.b == 2) {
                                    byteBuffer3.putInt(i + 66, xec.p(byteBuffer3.arrayOffset() + i + 44, byteBuffer3.limit() - byteBuffer3.position(), 0, byteBuffer3.array()));
                                } else {
                                    byteBuffer3.putInt(22, xec.p(byteBuffer3.arrayOffset(), byteBuffer3.limit() - byteBuffer3.position(), 0, byteBuffer3.array()));
                                }
                                dt7Var.b++;
                                dt7Var.a = byteBuffer3;
                                ba3Var.clear();
                                ba3Var.c(dt7Var.a.remaining());
                                ba3Var.c.put(dt7Var.a);
                                ba3Var.d();
                            }
                        }
                    }
                    if (ah0Var.f()) {
                        long j4 = this.x;
                        if (c0(j4, ah0Var.r) != c0(j4, ba3Var.e)) {
                            break;
                        }
                    }
                    if (!ah0Var.e(ba3Var)) {
                        break;
                    }
                    r1 = 0;
                }
            } else {
                k0(vn4Var);
                break;
            }
        }
        this.y0 = true;
        if (ah0Var.f()) {
            ah0Var.d();
        }
        if (!ah0Var.f() && !this.J0 && !this.z0) {
            return false;
        }
        return true;
    }

    public abstract fa3 M(sn6 sn6Var, ip4 ip4Var, ip4 ip4Var2, boolean z);

    public rn6 N(IllegalStateException illegalStateException, sn6 sn6Var) {
        return new rn6(illegalStateException, sn6Var);
    }

    public final boolean O() {
        if (this.E0) {
            this.C0 = (byte) 1;
            if (D0()) {
                this.D0 = (byte) 3;
                return false;
            }
            this.D0 = (byte) 2;
            return true;
        }
        H0();
        return true;
    }

    public final boolean P(long r19, long r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vn6.P(long, long):boolean");
    }

    public final boolean Q() {
        long j;
        long j2;
        long j3;
        un6 Y = Y();
        jv9 jv9Var = this.r;
        jv9Var.getClass();
        Y.f = jv9Var.a();
        on6 on6Var = this.c0;
        if (on6Var != null && this.C0 != 2 && !this.J0) {
            int i = this.t0;
            ba3 ba3Var = this.N;
            if (i < 0) {
                int g = on6Var.g();
                this.t0 = g;
                if (g >= 0) {
                    ba3Var.c = on6Var.getInputBuffer(g);
                    ba3Var.clear();
                }
            }
            if (this.C0 == 1) {
                if (!this.p0) {
                    this.F0 = true;
                    on6Var.b(this.t0, 0, 4, 0L);
                    this.t0 = -1;
                    ba3Var.c = null;
                }
                this.C0 = (byte) 2;
                return false;
            } else if (this.n0) {
                this.n0 = false;
                ByteBuffer byteBuffer = ba3Var.c;
                byteBuffer.getClass();
                byteBuffer.put(Z0);
                on6Var.b(this.t0, 38, 0, 0L);
                this.t0 = -1;
                ba3Var.c = null;
                this.E0 = true;
                return true;
            } else {
                if (this.B0 == 1) {
                    int i2 = 0;
                    while (true) {
                        ip4 ip4Var = this.d0;
                        ip4Var.getClass();
                        if (i2 >= ip4Var.w.size()) {
                            break;
                        }
                        ByteBuffer byteBuffer2 = ba3Var.c;
                        byteBuffer2.getClass();
                        byteBuffer2.put((byte[]) this.d0.w.get(i2));
                        i2++;
                    }
                    this.B0 = (byte) 2;
                }
                ByteBuffer byteBuffer3 = ba3Var.c;
                byteBuffer3.getClass();
                int position = byteBuffer3.position();
                vn4 vn4Var = this.c;
                vn4Var.t();
                try {
                    on6Var.i(new d44(this, vn4Var, (byte) 29));
                    int i3 = this.T.get();
                    if (i3 == -3) {
                        if (m()) {
                            un6 Y2 = Y();
                            un6 Y3 = Y();
                            un6 un6Var = un6.i;
                            if ((Y3.f & 1) != 0) {
                                j3 = this.I0;
                            } else {
                                j3 = this.H0;
                            }
                            Y2.h = j3;
                            return false;
                        }
                    } else if (i3 == -5) {
                        if (this.B0 == 2) {
                            ba3Var.clear();
                            this.B0 = (byte) 1;
                        }
                        k0(vn4Var);
                        return true;
                    } else if (ba3Var.isEndOfStream()) {
                        un6 Y4 = Y();
                        un6 Y5 = Y();
                        un6 un6Var2 = un6.i;
                        if ((Y5.f & 1) != 0) {
                            j2 = this.I0;
                        } else {
                            j2 = this.H0;
                        }
                        Y4.h = j2;
                        if (this.B0 == 2) {
                            ba3Var.clear();
                            this.B0 = (byte) 1;
                        }
                        this.J0 = true;
                        if (!this.E0) {
                            q0();
                            return false;
                        } else if (!this.p0) {
                            this.F0 = true;
                            on6Var.b(this.t0, 0, 4, 0L);
                            this.t0 = -1;
                            ba3Var.c = null;
                            return false;
                        }
                    } else {
                        if (!this.E0 && !ba3Var.isKeyFrame()) {
                            ba3Var.clear();
                            this.O0.d++;
                            if (this.B0 == 2) {
                                this.B0 = (byte) 1;
                                return true;
                            }
                        } else {
                            long j4 = ba3Var.e;
                            if (!A0(ba3Var)) {
                                boolean flag = ba3Var.getFlag(1073741824);
                                if (flag) {
                                    p43 p43Var = ba3Var.b;
                                    if (position == 0) {
                                        p43Var.getClass();
                                    } else {
                                        int[] iArr = p43Var.d;
                                        if (iArr == null) {
                                            iArr = new int[1];
                                            p43Var.d = iArr;
                                            p43Var.i.numBytesOfClearData = iArr;
                                        }
                                        iArr[0] = iArr[0] + position;
                                    }
                                }
                                if (this.L0) {
                                    un6 Y6 = Y();
                                    iq iqVar = Y6.d;
                                    ip4 ip4Var2 = this.U;
                                    ip4Var2.getClass();
                                    iqVar.a(j4, ip4Var2);
                                    Y6.g = true;
                                    this.L0 = false;
                                }
                                if (this.T0) {
                                    long j5 = this.H0;
                                    long j6 = this.U0;
                                    this.V0 = j5 + j6;
                                    if (j4 <= j5) {
                                        this.U0 = (j5 - j4) + 1 + j6;
                                    }
                                    this.H0 = j4;
                                    this.I0 = j4;
                                    this.T0 = false;
                                }
                                this.H0 = Math.max(this.H0, j4);
                                long j7 = this.I;
                                if (j7 == -9223372036854775807L || j4 - Y().c < j7) {
                                    this.I0 = Math.max(this.I0, j4);
                                }
                                if (m() || ba3Var.isLastSample()) {
                                    un6 Y7 = Y();
                                    un6 Y8 = Y();
                                    un6 un6Var3 = un6.i;
                                    if ((Y8.f & 1) != 0) {
                                        j = this.I0;
                                    } else {
                                        j = this.H0;
                                    }
                                    Y7.h = j;
                                }
                                ba3Var.d();
                                if (ba3Var.hasSupplementalData()) {
                                    a0(ba3Var);
                                }
                                p0(ba3Var);
                                int U = U(ba3Var);
                                long j8 = j4 + this.U0;
                                int i4 = this.t0;
                                if (flag) {
                                    on6Var.a(i4, ba3Var.b, j8, U);
                                } else {
                                    ByteBuffer byteBuffer4 = ba3Var.c;
                                    byteBuffer4.getClass();
                                    on6Var.b(i4, byteBuffer4.limit(), U, j8);
                                }
                                this.t0 = -1;
                                ba3Var.c = null;
                                this.E0 = true;
                                this.B0 = (byte) 0;
                                this.O0.c++;
                                return true;
                            }
                        }
                        return true;
                    }
                } catch (aa3 e) {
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
            on6 on6Var = this.c0;
            on6Var.getClass();
            on6Var.flush();
        } finally {
            w0();
        }
    }

    public final boolean S() {
        if (this.c0 != null) {
            if (D0()) {
                t0();
                return true;
            } else if (B0()) {
                R();
                return false;
            } else if (this.E0) {
                this.T0 = true;
            }
        }
        return false;
    }

    public final List T(boolean z) {
        ip4 ip4Var = this.U;
        ip4Var.getClass();
        ArrayList W = W(ip4Var, z);
        if (W.isEmpty() && z) {
            ArrayList W2 = W(ip4Var, false);
            if (!W2.isEmpty()) {
                bid.f("MediaCodecRenderer", "Drm session requires secure decoder for " + ip4Var.t + ", but no secure decoder available. Trying to proceed with " + W2 + ".");
            }
            return W2;
        }
        return W;
    }

    public int U(ba3 ba3Var) {
        return 0;
    }

    public float V(float f, ip4 ip4Var, ip4[] ip4VarArr) {
        MediaFormat mediaFormat;
        int i = -1;
        for (ip4 ip4Var2 : ip4VarArr) {
            int i2 = ip4Var2.P;
            if (i2 != -1) {
                i = Math.max(i, i2);
            }
        }
        if (i == -1 && (mediaFormat = this.e0) != null && mediaFormat.containsKey("sample-rate")) {
            i = mediaFormat.getInteger("sample-rate");
        }
        if (i == -1) {
            return -1.0f;
        }
        return i * f;
    }

    public abstract ArrayList W(ip4 ip4Var, boolean z);

    public long X(long j, long j2, boolean z) {
        return super.j(j, j2);
    }

    public final un6 Y() {
        ArrayDeque arrayDeque = this.R;
        if (!arrayDeque.isEmpty()) {
            return (un6) arrayDeque.getLast();
        }
        return this.P0;
    }

    public abstract ep Z(sn6 sn6Var, ip4 ip4Var, MediaCrypto mediaCrypto, float f);

    public abstract void a0(ba3 ba3Var);

    public final void b0(defpackage.sn6 r13, android.media.MediaCrypto r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vn6.b0(sn6, android.media.MediaCrypto):void");
    }

    public final boolean c0(long j, long j2) {
        if (j2 < j) {
            ip4 ip4Var = this.V;
            if (ip4Var == null || !Objects.equals(ip4Var.t, "audio/opus") || j - j2 > 80000) {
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
                    aq5 aq5Var = (aq5) obj;
                    if (!this.Y0.equals(aq5Var)) {
                        if (i2 >= 31) {
                            HashSet hashSet = new HashSet(aq5Var);
                            HashSet hashSet2 = new HashSet();
                            mcc n = this.Y0.n();
                            while (n.hasNext()) {
                                String str = (String) n.next();
                                if (!hashSet.remove(str)) {
                                    hashSet2.add(str);
                                }
                            }
                            on6 on6Var = this.c0;
                            if (on6Var != null) {
                                if (!hashSet2.isEmpty()) {
                                    on6Var.n(new ArrayList(hashSet2));
                                }
                                if (!hashSet.isEmpty()) {
                                    on6Var.l(new ArrayList(hashSet));
                                }
                            }
                        }
                        this.Y0 = aq5Var;
                        return;
                    }
                    return;
                }
                return;
            } else if (Build.VERSION.SDK_INT >= 29) {
                obj.getClass();
                yk2 yk2Var = (yk2) obj;
                this.W0 = yk2Var;
                on6 on6Var2 = this.c0;
                if (on6Var2 != null) {
                    Bundle bundle = new Bundle();
                    for (Map.Entry entry : yk2Var.a.entrySet()) {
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
                    on6Var2.setParameters(bundle);
                    return;
                }
                return;
            } else {
                return;
            }
        }
        f74 f74Var = (f74) obj;
        f74Var.getClass();
        this.Y = f74Var;
    }

    public final void d0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vn6.d0():void");
    }

    public final void e0(MediaCrypto mediaCrypto, boolean z) {
        String str;
        ip4 ip4Var = this.U;
        ip4Var.getClass();
        if (this.h0 == null) {
            try {
                List T = T(z);
                this.h0 = new ArrayDeque();
                ArrayList arrayList = (ArrayList) T;
                if (!arrayList.isEmpty()) {
                    this.h0.add((sn6) arrayList.get(0));
                }
                this.i0 = null;
            } catch (yn6 e) {
                throw new tn6(ip4Var, e, z, -49998);
            }
        }
        if (!this.h0.isEmpty()) {
            ArrayDeque arrayDeque = this.h0;
            arrayDeque.getClass();
            while (this.c0 == null) {
                sn6 sn6Var = (sn6) arrayDeque.peekFirst();
                sn6Var.getClass();
                if (!f0(ip4Var) || !C0(sn6Var)) {
                    return;
                }
                try {
                    b0(sn6Var, mediaCrypto);
                } catch (Exception e2) {
                    bid.g("MediaCodecRenderer", "Failed to initialize decoder: " + sn6Var, e2);
                    arrayDeque.removeFirst();
                    String str2 = "Decoder init failed: " + sn6Var.a + ", " + ip4Var;
                    String str3 = ip4Var.t;
                    if (e2 instanceof MediaCodec.CodecException) {
                        str = ((MediaCodec.CodecException) e2).getDiagnosticInfo();
                    } else {
                        str = null;
                    }
                    tn6 tn6Var = new tn6(str2, e2, str3, z, sn6Var, str);
                    g0(tn6Var);
                    tn6 tn6Var2 = this.i0;
                    if (tn6Var2 == null) {
                        this.i0 = tn6Var;
                    } else {
                        this.i0 = new tn6(tn6Var2.getMessage(), tn6Var2.getCause(), tn6Var2.a, tn6Var2.b, tn6Var2.c, tn6Var2.d);
                    }
                    if (arrayDeque.isEmpty()) {
                        throw this.i0;
                    }
                }
            }
            this.h0 = null;
            return;
        }
        throw new tn6(ip4Var, null, z, -49999);
    }

    public boolean f0(ip4 ip4Var) {
        return true;
    }

    public abstract void g0(Exception exc);

    public abstract void h0(long j, long j2, String str);

    public abstract void i0(yk2 yk2Var);

    @Override
    public final long j(long j, long j2) {
        return X(j, j2, this.r0);
    }

    public abstract void j0(String str);

    public defpackage.fa3 k0(defpackage.vn4 r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vn6.k0(vn4):fa3");
    }

    public abstract void l0(ip4 ip4Var, MediaFormat mediaFormat);

    public void n0(long j) {
        this.Q0 = Math.max(j, this.Q0);
        while (true) {
            ArrayDeque arrayDeque = this.R;
            if (!arrayDeque.isEmpty() && j >= ((un6) arrayDeque.peek()).a) {
                un6 un6Var = (un6) arrayDeque.poll();
                un6Var.getClass();
                z0(un6Var);
                o0();
            } else {
                return;
            }
        }
    }

    public abstract void o0();

    @Override
    public void q() {
        this.U = null;
        z0(un6.i);
        this.R.clear();
        if (this.x0) {
            this.x0 = false;
            v0();
            return;
        }
        S();
    }

    public final void q0() {
        byte b = this.D0;
        if (b != 1) {
            if (b != 2) {
                if (b != 3) {
                    this.K0 = true;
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

    public abstract boolean r0(long j, long j2, on6 on6Var, ByteBuffer byteBuffer, int i, int i2, int i3, long j3, boolean z, boolean z2, ip4 ip4Var);

    @Override
    public void s(long j, boolean z, boolean z2) {
        ArrayDeque arrayDeque = this.R;
        if (!arrayDeque.isEmpty()) {
            this.P0 = (un6) arrayDeque.getLast();
        }
        arrayDeque.clear();
        if (!z2) {
            return;
        }
        this.J0 = false;
        this.K0 = false;
        this.M0 = false;
        if (this.x0) {
            v0();
        } else if (S()) {
            d0();
        }
        if (this.P0.d.p() > 0) {
            this.L0 = true;
        }
        this.P0.d.c();
        this.P0.g = false;
    }

    public final boolean s0(int i) {
        vn4 vn4Var = this.c;
        vn4Var.t();
        ba3 ba3Var = this.M;
        ba3Var.clear();
        int A = A(vn4Var, ba3Var, i | 4);
        if (A == -5) {
            k0(vn4Var);
            return true;
        } else if (A == -4 && ba3Var.isEndOfStream()) {
            this.J0 = true;
            q0();
            return false;
        } else {
            return false;
        }
    }

    public final void t0() {
        try {
            on6 on6Var = this.c0;
            if (on6Var != null) {
                on6Var.release();
                this.O0.b++;
                sn6 sn6Var = this.j0;
                sn6Var.getClass();
                j0(sn6Var.a);
            }
            this.c0 = null;
            MediaCrypto mediaCrypto = this.Z;
            if (mediaCrypto != null) {
                mediaCrypto.release();
            }
        } finally {
            this.Z = null;
            y0(null);
            x0();
        }
    }

    public abstract void u0();

    public final void v0() {
        this.H0 = -9223372036854775807L;
        this.I0 = -9223372036854775807L;
        Y().h = -9223372036854775807L;
        this.Q0 = -9223372036854775807L;
        this.z0 = false;
        this.P.clear();
        this.O.clear();
        this.y0 = false;
        ByteBuffer byteBuffer = p20.a;
        dt7 dt7Var = this.S;
        dt7Var.a = byteBuffer;
        dt7Var.c = 0;
        dt7Var.b = 2;
    }

    public void w0() {
        this.t0 = -1;
        this.N.c = null;
        this.u0 = -1;
        this.v0 = null;
        this.H0 = -9223372036854775807L;
        this.I0 = -9223372036854775807L;
        Y().h = -9223372036854775807L;
        this.Q0 = -9223372036854775807L;
        this.s0 = -9223372036854775807L;
        this.F0 = false;
        this.q0 = -9223372036854775807L;
        this.E0 = false;
        this.n0 = false;
        this.o0 = false;
        this.w0 = false;
        this.C0 = (byte) 0;
        this.D0 = (byte) 0;
        this.B0 = this.A0 ? (byte) 1 : (byte) 0;
        this.T0 = false;
        this.U0 = 0L;
        this.V0 = -9223372036854775807L;
    }

    public final void x0() {
        w0();
        this.N0 = null;
        this.h0 = null;
        this.j0 = null;
        this.d0 = null;
        this.e0 = null;
        this.f0 = false;
        this.G0 = false;
        this.g0 = -1.0f;
        this.k0 = (byte) 0;
        this.l0 = false;
        this.m0 = false;
        this.p0 = false;
        this.r0 = false;
        this.A0 = false;
        this.B0 = (byte) 0;
    }

    @Override
    public void y(defpackage.ip4[] r13, long r14, long r16, defpackage.z07 r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vn6.y(ip4[], long, long, z07):void");
    }

    public final void y0(tr3 tr3Var) {
        ks2.C(this.W, tr3Var);
        this.W = tr3Var;
    }

    @Override
    public final void z() {
        Y().e = this.I;
    }

    public final void z0(un6 un6Var) {
        this.P0 = un6Var;
        long j = un6Var.c;
        if (j != -9223372036854775807L) {
            this.R0 = true;
            m0(j);
        }
    }

    public void m0(long j) {
    }

    public void p0(ba3 ba3Var) {
    }
}
