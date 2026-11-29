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
public abstract class po6 extends vh0 {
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
    public final go6 L;
    public boolean L0;
    public final ab3 M;
    public boolean M0;
    public final ab3 N;
    public i74 N0;
    public final ab3 O;
    public xa3 O0;
    public final ai0 P;
    public oo6 P0;
    public final MediaCodec.BufferInfo Q;
    public long Q0;
    public final ArrayDeque R;
    public boolean R0;
    public final nt7 S;
    public boolean S0;
    public final AtomicInteger T;
    public boolean T0;
    public np4 U;
    public long U0;
    public np4 V;
    public long V0;
    public rs3 W;
    public wl2 W0;
    public rs3 X;
    public wl2 X0;
    public z74 Y;
    public wq5 Y0;
    public MediaCrypto Z;
    public float a0;
    public float b0;
    public ho6 c0;
    public np4 d0;
    public MediaFormat e0;
    public boolean f0;
    public float g0;
    public ArrayDeque h0;
    public no6 i0;
    public lo6 j0;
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

    public po6(Context context, int i, go6 go6Var) {
        super(i);
        this.K = context.getApplicationContext();
        this.L = go6Var;
        this.T = new AtomicInteger();
        this.M = new ab3(0, 0);
        this.N = new ab3(0, 0);
        this.O = new ab3(2, 0);
        ?? ab3Var = new ab3(2, 0);
        ab3Var.w = (byte) 32;
        this.P = ab3Var;
        this.Q = new MediaCodec.BufferInfo();
        this.a0 = 1.0f;
        this.b0 = 1.0f;
        this.R = new ArrayDeque();
        this.P0 = oo6.i;
        ab3Var.c(0);
        ab3Var.c.order(ByteOrder.nativeOrder());
        ?? obj = new Object();
        obj.a = p30.a;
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
        int i2 = wq5.c;
        this.Y0 = ic9.s;
        wl2 wl2Var = wl2.b;
        this.W0 = wl2Var;
        this.X0 = wl2Var;
    }

    public boolean A0(ab3 ab3Var) {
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
        i74 i74Var = this.N0;
        if (i74Var == null) {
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
                throw e(e, this.U, false, ifc.A(e.getErrorCode()));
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
                ko6 N = N(e2, this.j0);
                if (N.a == 1101) {
                    i = 4006;
                } else {
                    i = 4003;
                }
                throw e(N, this.U, z, i);
            }
        }
        this.N0 = null;
        throw i74Var;
    }

    public boolean B0() {
        return this.E0;
    }

    public boolean C0(lo6 lo6Var) {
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
            } catch (i74 e) {
                rid.g("MediaCodecRenderer", "Failed to update the DRM session, releasing the codec instead.", e);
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

    public boolean E0(np4 np4Var) {
        return false;
    }

    public abstract int F0(np4 np4Var);

    @Override
    public final int G(np4 np4Var) {
        try {
            return F0(np4Var);
        } catch (so6 e) {
            throw this.e(e, np4Var, false, 4002);
        }
    }

    public final void G0(np4 np4Var) {
        if (this.c0 != null && this.D0 != 3 && this.n != 0) {
            float f = this.b0;
            np4Var.getClass();
            np4[] np4VarArr = this.s;
            np4VarArr.getClass();
            float V = V(f, np4Var, np4VarArr);
            float f2 = this.g0;
            if (f2 != V && V != -1.0f) {
                if (f2 != -1.0f || V > 0.0f) {
                    Bundle bundle = new Bundle();
                    bundle.putFloat("operating-rate", V);
                    ho6 ho6Var = this.c0;
                    ho6Var.getClass();
                    ho6Var.setParameters(bundle);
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
        rs3 rs3Var = this.X;
        rs3Var.getClass();
        qs4 h = rs3Var.h();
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
        np4 np4Var = (np4) this.P0.d.j(j);
        if (np4Var == null && this.R0 && this.e0 != null) {
            np4Var = (np4) this.P0.d.i();
        }
        if (np4Var != null) {
            this.V = np4Var;
        } else if (!this.f0 || (np4Var = this.V) == null) {
            return;
        }
        l0(np4Var, this.e0);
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
        ai0 ai0Var;
        int i;
        int i2;
        int i3;
        byte b;
        kze.p(!this.K0);
        ai0 ai0Var2 = this.P;
        if (ai0Var2.f()) {
            ByteBuffer byteBuffer = ai0Var2.c;
            int i4 = this.u0;
            int i5 = ai0Var2.s;
            long j3 = ai0Var2.e;
            boolean c0 = c0(this.x, ai0Var2.r);
            boolean isEndOfStream = ai0Var2.isEndOfStream();
            np4 np4Var = this.V;
            np4Var.getClass();
            ai0Var = ai0Var2;
            if (r0(j, j2, null, byteBuffer, i4, 0, i5, j3, c0, isEndOfStream, np4Var)) {
                n0(ai0Var.r);
                ai0Var.clear();
            }
            return false;
        }
        ai0Var = ai0Var2;
        if (this.J0) {
            this.K0 = true;
            return false;
        }
        ?? r1 = 0;
        boolean z = this.y0;
        ab3 ab3Var = this.O;
        if (z) {
            kze.p(ai0Var.e(ab3Var));
            this.y0 = false;
        }
        if (this.z0) {
            if (!ai0Var.f()) {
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
        kze.p(!this.J0);
        pk4 pk4Var = this.c;
        pk4Var.h();
        ab3Var.clear();
        while (true) {
            ab3Var.clear();
            int A = A(pk4Var, ab3Var, r1);
            if (A != -5) {
                if (A != -4) {
                    if (A == -3) {
                        if (m()) {
                            Y().h = this.H0;
                        }
                    } else {
                        okb.c();
                        return r1;
                    }
                } else if (ab3Var.isEndOfStream()) {
                    this.J0 = true;
                    Y().h = this.H0;
                    break;
                } else {
                    this.H0 = Math.max(this.H0, ab3Var.e);
                    if (m() || this.N.isLastSample()) {
                        Y().h = this.H0;
                    }
                    byte[] bArr = null;
                    if (this.L0) {
                        np4 np4Var2 = this.U;
                        np4Var2.getClass();
                        this.V = np4Var2;
                        if (Objects.equals(np4Var2.t, "audio/opus") && !this.V.w.isEmpty()) {
                            byte[] bArr2 = (byte[]) this.V.w.get(r1);
                            int i6 = ((bArr2[11] & 255) << 8) | (bArr2[10] & 255);
                            mp4 a = this.V.a();
                            a.Q = i6;
                            this.V = new np4(a);
                        }
                        l0(this.V, null);
                        this.L0 = r1;
                    }
                    ab3Var.d();
                    np4 np4Var3 = this.V;
                    if (np4Var3 != null && Objects.equals(np4Var3.t, "audio/opus")) {
                        if (ab3Var.hasSupplementalData()) {
                            ab3Var.a = this.V;
                            a0(ab3Var);
                        }
                        if (this.x - ab3Var.e <= 80000) {
                            List list = this.V.w;
                            ab3Var.c.getClass();
                            if (ab3Var.c.limit() - ab3Var.c.position() != 0) {
                                nt7 nt7Var = this.S;
                                if (nt7Var.b == 2 && (list.size() == 1 || list.size() == 3)) {
                                    bArr = (byte[]) list.get(r1);
                                }
                                ByteBuffer byteBuffer2 = ab3Var.c;
                                int position = byteBuffer2.position();
                                int limit = byteBuffer2.limit();
                                int i7 = limit - position;
                                int i8 = (i7 + 255) / 255;
                                int i9 = i8 + 27 + i7;
                                if (nt7Var.b == 2) {
                                    if (bArr != null) {
                                        i = bArr.length + 28;
                                    } else {
                                        i = 47;
                                    }
                                    i9 = i + 44 + i9;
                                } else {
                                    i = r1;
                                }
                                if (nt7Var.a.capacity() < i9) {
                                    nt7Var.a = ByteBuffer.allocate(i9).order(ByteOrder.LITTLE_ENDIAN);
                                } else {
                                    nt7Var.a.clear();
                                }
                                ByteBuffer byteBuffer3 = nt7Var.a;
                                if (nt7Var.b == 2) {
                                    if (bArr != null) {
                                        nt7.d(byteBuffer3, 0L, 0, 1, true);
                                        i3 = limit;
                                        byteBuffer3.put(m5f.a(bArr.length));
                                        byteBuffer3.put(bArr);
                                        i2 = position;
                                        byteBuffer3.putInt(22, ifc.p(byteBuffer3.arrayOffset(), bArr.length + 28, 0, byteBuffer3.array()));
                                        byteBuffer3.position(bArr.length + 28);
                                    } else {
                                        i2 = position;
                                        i3 = limit;
                                        byteBuffer3.put(nt7.d);
                                    }
                                    byteBuffer3.put(nt7.e);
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
                                int b3 = nt7Var.c + ((int) ((lye.b(b2, b) * 48000) / 1000000));
                                nt7Var.c = b3;
                                nt7.d(byteBuffer3, b3, nt7Var.b, i8, false);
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
                                if (nt7Var.b == 2) {
                                    byteBuffer3.putInt(i + 66, ifc.p(byteBuffer3.arrayOffset() + i + 44, byteBuffer3.limit() - byteBuffer3.position(), 0, byteBuffer3.array()));
                                } else {
                                    byteBuffer3.putInt(22, ifc.p(byteBuffer3.arrayOffset(), byteBuffer3.limit() - byteBuffer3.position(), 0, byteBuffer3.array()));
                                }
                                nt7Var.b++;
                                nt7Var.a = byteBuffer3;
                                ab3Var.clear();
                                ab3Var.c(nt7Var.a.remaining());
                                ab3Var.c.put(nt7Var.a);
                                ab3Var.d();
                            }
                        }
                    }
                    if (ai0Var.f()) {
                        long j4 = this.x;
                        if (c0(j4, ai0Var.r) != c0(j4, ab3Var.e)) {
                            break;
                        }
                    }
                    if (!ai0Var.e(ab3Var)) {
                        break;
                    }
                    r1 = 0;
                }
            } else {
                k0(pk4Var);
                break;
            }
        }
        this.y0 = true;
        if (ai0Var.f()) {
            ai0Var.d();
        }
        if (!ai0Var.f() && !this.J0 && !this.z0) {
            return false;
        }
        return true;
    }

    public abstract eb3 M(lo6 lo6Var, np4 np4Var, np4 np4Var2, boolean z);

    public ko6 N(IllegalStateException illegalStateException, lo6 lo6Var) {
        return new ko6(illegalStateException, lo6Var);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.po6.P(long, long):boolean");
    }

    public final boolean Q() {
        long j;
        long j2;
        long j3;
        oo6 Y = Y();
        tv9 tv9Var = this.r;
        tv9Var.getClass();
        Y.f = tv9Var.a();
        ho6 ho6Var = this.c0;
        if (ho6Var != null && this.C0 != 2 && !this.J0) {
            int i = this.t0;
            ab3 ab3Var = this.N;
            if (i < 0) {
                int f = ho6Var.f();
                this.t0 = f;
                if (f >= 0) {
                    ab3Var.c = ho6Var.getInputBuffer(f);
                    ab3Var.clear();
                }
            }
            if (this.C0 == 1) {
                if (!this.p0) {
                    this.F0 = true;
                    ho6Var.b(this.t0, 0, 4, 0L);
                    this.t0 = -1;
                    ab3Var.c = null;
                }
                this.C0 = (byte) 2;
                return false;
            } else if (this.n0) {
                this.n0 = false;
                ByteBuffer byteBuffer = ab3Var.c;
                byteBuffer.getClass();
                byteBuffer.put(Z0);
                ho6Var.b(this.t0, 38, 0, 0L);
                this.t0 = -1;
                ab3Var.c = null;
                this.E0 = true;
                return true;
            } else {
                if (this.B0 == 1) {
                    int i2 = 0;
                    while (true) {
                        np4 np4Var = this.d0;
                        np4Var.getClass();
                        if (i2 >= np4Var.w.size()) {
                            break;
                        }
                        ByteBuffer byteBuffer2 = ab3Var.c;
                        byteBuffer2.getClass();
                        byteBuffer2.put((byte[]) this.d0.w.get(i2));
                        i2++;
                    }
                    this.B0 = (byte) 2;
                }
                ByteBuffer byteBuffer3 = ab3Var.c;
                byteBuffer3.getClass();
                int position = byteBuffer3.position();
                pk4 pk4Var = this.c;
                pk4Var.h();
                try {
                    ho6Var.i(new z44(this, pk4Var, (byte) 29));
                    int i3 = this.T.get();
                    if (i3 == -3) {
                        if (m()) {
                            oo6 Y2 = Y();
                            oo6 Y3 = Y();
                            oo6 oo6Var = oo6.i;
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
                            ab3Var.clear();
                            this.B0 = (byte) 1;
                        }
                        k0(pk4Var);
                        return true;
                    } else if (ab3Var.isEndOfStream()) {
                        oo6 Y4 = Y();
                        oo6 Y5 = Y();
                        oo6 oo6Var2 = oo6.i;
                        if ((Y5.f & 1) != 0) {
                            j2 = this.I0;
                        } else {
                            j2 = this.H0;
                        }
                        Y4.h = j2;
                        if (this.B0 == 2) {
                            ab3Var.clear();
                            this.B0 = (byte) 1;
                        }
                        this.J0 = true;
                        if (!this.E0) {
                            q0();
                            return false;
                        } else if (!this.p0) {
                            this.F0 = true;
                            ho6Var.b(this.t0, 0, 4, 0L);
                            this.t0 = -1;
                            ab3Var.c = null;
                            return false;
                        }
                    } else {
                        if (!this.E0 && !ab3Var.isKeyFrame()) {
                            ab3Var.clear();
                            this.O0.d++;
                            if (this.B0 == 2) {
                                this.B0 = (byte) 1;
                                return true;
                            }
                        } else {
                            long j4 = ab3Var.e;
                            if (!A0(ab3Var)) {
                                boolean flag = ab3Var.getFlag(1073741824);
                                if (flag) {
                                    n53 n53Var = ab3Var.b;
                                    if (position == 0) {
                                        n53Var.getClass();
                                    } else {
                                        int[] iArr = n53Var.d;
                                        if (iArr == null) {
                                            iArr = new int[1];
                                            n53Var.d = iArr;
                                            n53Var.i.numBytesOfClearData = iArr;
                                        }
                                        iArr[0] = iArr[0] + position;
                                    }
                                }
                                if (this.L0) {
                                    oo6 Y6 = Y();
                                    ir irVar = Y6.d;
                                    np4 np4Var2 = this.U;
                                    np4Var2.getClass();
                                    irVar.a(j4, np4Var2);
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
                                if (m() || ab3Var.isLastSample()) {
                                    oo6 Y7 = Y();
                                    oo6 Y8 = Y();
                                    oo6 oo6Var3 = oo6.i;
                                    if ((Y8.f & 1) != 0) {
                                        j = this.I0;
                                    } else {
                                        j = this.H0;
                                    }
                                    Y7.h = j;
                                }
                                ab3Var.d();
                                if (ab3Var.hasSupplementalData()) {
                                    a0(ab3Var);
                                }
                                p0(ab3Var);
                                int U = U(ab3Var);
                                long j8 = j4 + this.U0;
                                int i4 = this.t0;
                                if (flag) {
                                    ho6Var.a(i4, ab3Var.b, j8, U);
                                } else {
                                    ByteBuffer byteBuffer4 = ab3Var.c;
                                    byteBuffer4.getClass();
                                    ho6Var.b(i4, byteBuffer4.limit(), U, j8);
                                }
                                this.t0 = -1;
                                ab3Var.c = null;
                                this.E0 = true;
                                this.B0 = (byte) 0;
                                this.O0.c++;
                                return true;
                            }
                        }
                        return true;
                    }
                } catch (za3 e) {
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
            ho6 ho6Var = this.c0;
            ho6Var.getClass();
            ho6Var.flush();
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
        np4 np4Var = this.U;
        np4Var.getClass();
        ArrayList W = W(np4Var, z);
        if (W.isEmpty() && z) {
            ArrayList W2 = W(np4Var, false);
            if (!W2.isEmpty()) {
                rid.f("MediaCodecRenderer", "Drm session requires secure decoder for " + np4Var.t + ", but no secure decoder available. Trying to proceed with " + W2 + ".");
            }
            return W2;
        }
        return W;
    }

    public int U(ab3 ab3Var) {
        return 0;
    }

    public float V(float f, np4 np4Var, np4[] np4VarArr) {
        MediaFormat mediaFormat;
        int i = -1;
        for (np4 np4Var2 : np4VarArr) {
            int i2 = np4Var2.P;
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

    public abstract ArrayList W(np4 np4Var, boolean z);

    public long X(long j, long j2, boolean z) {
        return super.j(j, j2);
    }

    public final oo6 Y() {
        ArrayDeque arrayDeque = this.R;
        if (!arrayDeque.isEmpty()) {
            return (oo6) arrayDeque.getLast();
        }
        return this.P0;
    }

    public abstract eq Z(lo6 lo6Var, np4 np4Var, MediaCrypto mediaCrypto, float f);

    public abstract void a0(ab3 ab3Var);

    public final void b0(defpackage.lo6 r13, android.media.MediaCrypto r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.po6.b0(lo6, android.media.MediaCrypto):void");
    }

    public final boolean c0(long j, long j2) {
        if (j2 < j) {
            np4 np4Var = this.V;
            if (np4Var == null || !Objects.equals(np4Var.t, "audio/opus") || j - j2 > 80000) {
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
                    wq5 wq5Var = (wq5) obj;
                    if (!this.Y0.equals(wq5Var)) {
                        if (i2 >= 31) {
                            HashSet hashSet = new HashSet(wq5Var);
                            HashSet hashSet2 = new HashSet();
                            xcc n = this.Y0.n();
                            while (n.hasNext()) {
                                String str = (String) n.next();
                                if (!hashSet.remove(str)) {
                                    hashSet2.add(str);
                                }
                            }
                            ho6 ho6Var = this.c0;
                            if (ho6Var != null) {
                                if (!hashSet2.isEmpty()) {
                                    ho6Var.n(new ArrayList(hashSet2));
                                }
                                if (!hashSet.isEmpty()) {
                                    ho6Var.l(new ArrayList(hashSet));
                                }
                            }
                        }
                        this.Y0 = wq5Var;
                        return;
                    }
                    return;
                }
                return;
            } else if (Build.VERSION.SDK_INT >= 29) {
                obj.getClass();
                wl2 wl2Var = (wl2) obj;
                this.W0 = wl2Var;
                ho6 ho6Var2 = this.c0;
                if (ho6Var2 != null) {
                    Bundle bundle = new Bundle();
                    for (Map.Entry entry : wl2Var.a.entrySet()) {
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
                    ho6Var2.setParameters(bundle);
                    return;
                }
                return;
            } else {
                return;
            }
        }
        z74 z74Var = (z74) obj;
        z74Var.getClass();
        this.Y = z74Var;
    }

    public final void d0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.po6.d0():void");
    }

    public final void e0(MediaCrypto mediaCrypto, boolean z) {
        String str;
        np4 np4Var = this.U;
        np4Var.getClass();
        if (this.h0 == null) {
            try {
                List T = T(z);
                this.h0 = new ArrayDeque();
                ArrayList arrayList = (ArrayList) T;
                if (!arrayList.isEmpty()) {
                    this.h0.add((lo6) arrayList.get(0));
                }
                this.i0 = null;
            } catch (so6 e) {
                throw new no6(np4Var, e, z, -49998);
            }
        }
        if (!this.h0.isEmpty()) {
            ArrayDeque arrayDeque = this.h0;
            arrayDeque.getClass();
            while (this.c0 == null) {
                lo6 lo6Var = (lo6) arrayDeque.peekFirst();
                lo6Var.getClass();
                if (!f0(np4Var) || !C0(lo6Var)) {
                    return;
                }
                try {
                    b0(lo6Var, mediaCrypto);
                } catch (Exception e2) {
                    rid.g("MediaCodecRenderer", "Failed to initialize decoder: " + lo6Var, e2);
                    arrayDeque.removeFirst();
                    String str2 = "Decoder init failed: " + lo6Var.a + ", " + np4Var;
                    String str3 = np4Var.t;
                    if (e2 instanceof MediaCodec.CodecException) {
                        str = ((MediaCodec.CodecException) e2).getDiagnosticInfo();
                    } else {
                        str = null;
                    }
                    no6 no6Var = new no6(str2, e2, str3, z, lo6Var, str);
                    g0(no6Var);
                    no6 no6Var2 = this.i0;
                    if (no6Var2 == null) {
                        this.i0 = no6Var;
                    } else {
                        this.i0 = new no6(no6Var2.getMessage(), no6Var2.getCause(), no6Var2.a, no6Var2.b, no6Var2.c, no6Var2.d);
                    }
                    if (arrayDeque.isEmpty()) {
                        throw this.i0;
                    }
                }
            }
            this.h0 = null;
            return;
        }
        throw new no6(np4Var, null, z, -49999);
    }

    public boolean f0(np4 np4Var) {
        return true;
    }

    public abstract void g0(Exception exc);

    public abstract void h0(long j, long j2, String str);

    public abstract void i0(wl2 wl2Var);

    @Override
    public final long j(long j, long j2) {
        return X(j, j2, this.r0);
    }

    public abstract void j0(String str);

    public defpackage.eb3 k0(defpackage.pk4 r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.po6.k0(pk4):eb3");
    }

    public abstract void l0(np4 np4Var, MediaFormat mediaFormat);

    public void n0(long j) {
        this.Q0 = Math.max(j, this.Q0);
        while (true) {
            ArrayDeque arrayDeque = this.R;
            if (!arrayDeque.isEmpty() && j >= ((oo6) arrayDeque.peek()).a) {
                oo6 oo6Var = (oo6) arrayDeque.poll();
                oo6Var.getClass();
                z0(oo6Var);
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
        z0(oo6.i);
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

    public abstract boolean r0(long j, long j2, ho6 ho6Var, ByteBuffer byteBuffer, int i, int i2, int i3, long j3, boolean z, boolean z2, np4 np4Var);

    @Override
    public void s(long j, boolean z, boolean z2) {
        ArrayDeque arrayDeque = this.R;
        if (!arrayDeque.isEmpty()) {
            this.P0 = (oo6) arrayDeque.getLast();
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
        pk4 pk4Var = this.c;
        pk4Var.h();
        ab3 ab3Var = this.M;
        ab3Var.clear();
        int A = A(pk4Var, ab3Var, i | 4);
        if (A == -5) {
            k0(pk4Var);
            return true;
        } else if (A == -4 && ab3Var.isEndOfStream()) {
            this.J0 = true;
            q0();
            return false;
        } else {
            return false;
        }
    }

    public final void t0() {
        try {
            ho6 ho6Var = this.c0;
            if (ho6Var != null) {
                ho6Var.release();
                this.O0.b++;
                lo6 lo6Var = this.j0;
                lo6Var.getClass();
                j0(lo6Var.a);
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
        ByteBuffer byteBuffer = p30.a;
        nt7 nt7Var = this.S;
        nt7Var.a = byteBuffer;
        nt7Var.c = 0;
        nt7Var.b = 2;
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
    public void y(defpackage.np4[] r13, long r14, long r16, defpackage.s17 r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.po6.y(np4[], long, long, s17):void");
    }

    public final void y0(rs3 rs3Var) {
        ht2.C(this.W, rs3Var);
        this.W = rs3Var;
    }

    @Override
    public final void z() {
        Y().e = this.I;
    }

    public final void z0(oo6 oo6Var) {
        this.P0 = oo6Var;
        long j = oo6Var.c;
        if (j != -9223372036854775807L) {
            this.R0 = true;
            m0(j);
        }
    }

    public void m0(long j) {
    }

    public void p0(ab3 ab3Var) {
    }
}
