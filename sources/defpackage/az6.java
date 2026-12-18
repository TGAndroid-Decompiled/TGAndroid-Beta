package defpackage;

import android.content.Context;
import android.media.AudioDeviceInfo;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.SystemClock;
import j$.util.Objects;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
public class az6 extends gz6 implements xy6 {
    public final Context d1;
    public final yk2 e1;
    public final r50 f1;
    public final iu6 g1;
    public final AtomicBoolean h1;
    public int i1;
    public boolean j1;
    public boolean k1;
    public ew4 l1;
    public ew4 m1;
    public long n1;
    public boolean o1;
    public boolean p1;
    public boolean q1;
    public boolean r1;
    public int s1;
    public boolean t1;
    public long u1;
    public long v1;
    public boolean w1;

    public az6(Context context, yy6 yy6Var, Handler handler, pc4 pc4Var, r50 r50Var) {
        super(context.getApplicationContext(), 1, yy6Var);
        iu6 iu6Var;
        if (Build.VERSION.SDK_INT >= 35) {
            iu6Var = new iu6();
        } else {
            iu6Var = null;
        }
        this.d1 = context.getApplicationContext();
        this.f1 = r50Var;
        this.g1 = iu6Var;
        this.s1 = -1000;
        this.e1 = new yk2(handler, pc4Var);
        this.h1 = new AtomicBoolean();
        this.u1 = -9223372036854775807L;
        this.v1 = -9223372036854775807L;
        this.w1 = false;
    }

    public static hp9 L0(ew4 ew4Var, boolean z, r50 r50Var) {
        dz6 dz6Var;
        if (ew4Var.t == null) {
            xu4 xu4Var = uz5.b;
            return hp9.e;
        }
        if (((te3) r50Var).j(ew4Var) != 0) {
            List e = mz6.e("audio/raw", false, false);
            if (e.isEmpty()) {
                dz6Var = null;
            } else {
                dz6Var = (dz6) e.get(0);
            }
            if (dz6Var != null) {
                return uz5.u(dz6Var);
            }
        }
        return mz6.g(ew4Var, z, false);
    }

    @Override
    public final boolean E0(ew4 ew4Var) {
        oq9 oq9Var = this.d;
        oq9Var.getClass();
        if (oq9Var.a != 0) {
            int J0 = J0(ew4Var);
            if ((J0 & 512) != 0) {
                oq9 oq9Var2 = this.d;
                oq9Var2.getClass();
                if (oq9Var2.a == 2 || (J0 & 1024) != 0 || (ew4Var.R == 0 && ew4Var.S == 0)) {
                    return true;
                }
            }
        }
        if (((te3) this.f1).j(ew4Var) != 0) {
            return true;
        }
        return false;
    }

    @Override
    public final int F0(defpackage.ew4 r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.az6.F0(ew4):int");
    }

    public final int J0(ew4 ew4Var) {
        c20 a;
        int i;
        te3 te3Var = (te3) this.f1;
        if (te3Var.a0) {
            a = c20.d;
        } else {
            g20 b = ((g60) te3Var.r).b(te3Var.i(ew4Var));
            ?? obj = new Object();
            obj.a = b.a;
            obj.b = b.b;
            obj.c = b.c;
            a = obj.a();
        }
        if (!a.a) {
            return 0;
        }
        if (a.b) {
            i = 1536;
        } else {
            i = 512;
        }
        if (a.c) {
            return i | 2048;
        }
        return i;
    }

    public final int K0(dz6 dz6Var, ew4 ew4Var) {
        if ("OMX.google.raw.decoder".equals(dz6Var.a) && Build.VERSION.SDK_INT == 23 && !ovc.T(this.d1)) {
            return -1;
        }
        return ew4Var.u;
    }

    @Override
    public be3 M(dz6 dz6Var, ew4 ew4Var, ew4 ew4Var2, boolean z) {
        byte b;
        be3 b2 = dz6Var.b(ew4Var, ew4Var2);
        int i = b2.e;
        if (this.a0 == null && E0(ew4Var2)) {
            i |= 32768;
        }
        if (K0(dz6Var, ew4Var2) > this.i1) {
            i |= 64;
        }
        int i2 = i;
        String str = dz6Var.a;
        if (i2 != 0) {
            b = 0;
        } else {
            b = b2.d;
        }
        return new be3(str, ew4Var, ew4Var2, b, i2);
    }

    public final void M0() {
        l();
        long h = ((te3) this.f1).h();
        if (h != Long.MIN_VALUE) {
            if (!this.o1) {
                h = Math.max(this.n1, h);
            }
            this.n1 = h;
            this.o1 = false;
        }
    }

    @Override
    public final ArrayList W(ew4 ew4Var, boolean z) {
        hp9 L0 = L0(ew4Var, z, this.f1);
        HashMap hashMap = mz6.a;
        ArrayList arrayList = new ArrayList(L0);
        Collections.sort(arrayList, new i11(new hz6(this.d1, ew4Var, (byte) 0), (byte) 6));
        return arrayList;
    }

    @Override
    public final long X(long j, long j2, boolean z) {
        boolean z2;
        float f;
        te3 te3Var = (te3) this.f1;
        if (te3Var.n() && this.u1 != -9223372036854775807L) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!this.t1) {
            if (z2 || this.N0) {
                return 1000000L;
            }
        } else {
            long g = te3Var.g();
            if (this.r1 && z2 && g != -9223372036854775807L) {
                float min = (float) Math.min(g, this.u1 - j);
                if (j() != null) {
                    f = j().a;
                } else {
                    f = 1.0f;
                }
                return Math.max(10000L, (min / f) / 2.0f);
            }
        }
        return 10000L;
    }

    @Override
    public final defpackage.fq Z(defpackage.dz6 r17, defpackage.ew4 r18, android.media.MediaCrypto r19, float r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.az6.Z(dz6, ew4, android.media.MediaCrypto, float):fq");
    }

    @Override
    public final void a0(xd3 xd3Var) {
        ew4 ew4Var;
        bl2 bl2Var;
        if (Build.VERSION.SDK_INT >= 29 && (ew4Var = xd3Var.a) != null && Objects.equals(ew4Var.t, "audio/opus") && this.A0) {
            ByteBuffer byteBuffer = xd3Var.f;
            byteBuffer.getClass();
            ew4 ew4Var2 = xd3Var.a;
            ew4Var2.getClass();
            int i = ew4Var2.R;
            if (byteBuffer.remaining() == 8) {
                int i2 = (int) ((byteBuffer.order(ByteOrder.LITTLE_ENDIAN).getLong() * 48000) / 1000000000);
                te3 te3Var = (te3) this.f1;
                e60 e60Var = te3Var.t;
                if (e60Var != null && e60Var.c() && (bl2Var = te3Var.p) != null && ((j20) bl2Var.e).k) {
                    te3Var.t.d(i, i2);
                }
            }
        }
    }

    @Override
    public final void b(bv8 bv8Var) {
        ((te3) this.f1).C(bv8Var);
    }

    @Override
    public final void d(int i, Object obj) {
        bv8 bv8Var;
        iu6 iu6Var;
        r50 r50Var = this.f1;
        if (i != 2) {
            if (i != 3) {
                if (i != 6) {
                    if (i != 12) {
                        if (i != 16) {
                            if (i != 9) {
                                if (i != 10) {
                                    if (i != 19) {
                                        if (i != 20) {
                                            super.d(i, obj);
                                            return;
                                        }
                                        obj.getClass();
                                        ((te3) r50Var).y((k20) obj);
                                        return;
                                    }
                                    obj.getClass();
                                    int intValue = ((Integer) obj).intValue();
                                    te3 te3Var = (te3) r50Var;
                                    if (intValue == 0 || intValue == -1) {
                                        intValue = -1;
                                    }
                                    if (te3Var.X != intValue) {
                                        te3Var.X = intValue;
                                        te3Var.v();
                                        return;
                                    }
                                    return;
                                }
                                obj.getClass();
                                int intValue2 = ((Integer) obj).intValue();
                                ((te3) r50Var).z(intValue2);
                                if (Build.VERSION.SDK_INT >= 35 && (iu6Var = this.g1) != null) {
                                    iu6Var.d(intValue2);
                                    return;
                                }
                                return;
                            }
                            obj.getClass();
                            te3 te3Var2 = (te3) r50Var;
                            te3Var2.y = ((Boolean) obj).booleanValue();
                            if (te3Var2.E()) {
                                bv8Var = bv8.d;
                            } else {
                                bv8Var = te3Var2.x;
                            }
                            se3 se3Var = new se3(bv8Var, -9223372036854775807L, -9223372036854775807L);
                            if (te3Var2.p()) {
                                te3Var2.v = se3Var;
                                return;
                            } else {
                                te3Var2.w = se3Var;
                                return;
                            }
                        }
                        obj.getClass();
                        this.s1 = ((Integer) obj).intValue();
                        zy6 zy6Var = this.f0;
                        if (zy6Var != null && Build.VERSION.SDK_INT >= 35) {
                            Bundle bundle = new Bundle();
                            bundle.putInt("importance", Math.max(0, -this.s1));
                            zy6Var.setParameters(bundle);
                            return;
                        }
                        return;
                    }
                    AudioDeviceInfo audioDeviceInfo = (AudioDeviceInfo) obj;
                    te3 te3Var3 = (te3) r50Var;
                    te3Var3.W = audioDeviceInfo;
                    e60 e60Var = te3Var3.t;
                    if (e60Var != null) {
                        e60Var.a.setPreferredDevice(audioDeviceInfo);
                        return;
                    }
                    return;
                }
                pc0 pc0Var = (pc0) obj;
                pc0Var.getClass();
                ((te3) r50Var).A(pc0Var);
                return;
            }
            e10 e10Var = (e10) obj;
            e10Var.getClass();
            te3 te3Var4 = (te3) r50Var;
            if (!te3Var4.u.equals(e10Var)) {
                te3Var4.u = e10Var;
                if (!te3Var4.Y) {
                    te3Var4.v();
                    return;
                }
                return;
            }
            return;
        }
        obj.getClass();
        float floatValue = ((Float) obj).floatValue();
        te3 te3Var5 = (te3) r50Var;
        if (te3Var5.K != floatValue) {
            te3Var5.K = floatValue;
            if (te3Var5.p()) {
                te3Var5.t.a.setVolume(te3Var5.K);
            }
        }
    }

    @Override
    public final void g0(Exception exc) {
        v0e.e("MediaCodecAudioRenderer", "Audio codec error", exc);
        yk2 yk2Var = this.e1;
        Handler handler = (Handler) yk2Var.b;
        if (handler != null) {
            handler.post(new c50(yk2Var, exc, (byte) 0));
        }
    }

    @Override
    public final void h0(long j, long j2, String str) {
        yk2 yk2Var = this.e1;
        Handler handler = (Handler) yk2Var.b;
        if (handler != null) {
            handler.post(new g50(yk2Var, str, j, j2, (byte) 0));
        }
    }

    @Override
    public final String i() {
        return "MediaCodecAudioRenderer";
    }

    @Override
    public final void i0(eo2 eo2Var) {
        yk2 yk2Var = this.e1;
        Handler handler = (Handler) yk2Var.b;
        if (handler != null) {
            handler.post(new n40(yk2Var, eo2Var, (byte) 3));
        }
    }

    @Override
    public final bv8 j() {
        return ((te3) this.f1).x;
    }

    @Override
    public final void j0(String str) {
        yk2 yk2Var = this.e1;
        Handler handler = (Handler) yk2Var.b;
        if (handler != null) {
            handler.post(new n40(yk2Var, str, (byte) 2));
        }
    }

    @Override
    public final be3 k0(bb4 bb4Var) {
        ew4 ew4Var = (ew4) bb4Var.c;
        ew4Var.getClass();
        this.l1 = ew4Var;
        be3 k0 = super.k0(bb4Var);
        yk2 yk2Var = this.e1;
        Handler handler = (Handler) yk2Var.b;
        if (handler != null) {
            handler.post(new e47(yk2Var, ew4Var, k0, (byte) 12));
        }
        return k0;
    }

    @Override
    public final boolean l() {
        if (this.N0) {
            te3 te3Var = (te3) this.f1;
            if (te3Var.p()) {
                if (te3Var.O && !te3Var.n()) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    @Override
    public final void l0(ew4 ew4Var, MediaFormat mediaFormat) {
        int i;
        boolean z;
        int integer;
        ew4 ew4Var2 = this.m1;
        boolean z2 = true;
        rz5 rz5Var = null;
        if (ew4Var2 != null) {
            ew4Var = ew4Var2;
        } else if (this.f0 != null) {
            mediaFormat.getClass();
            String str = ew4Var.t;
            int i2 = ew4Var.N;
            if ("audio/raw".equals(str)) {
                i = ew4Var.Q;
            } else if (Build.VERSION.SDK_INT >= 24 && mediaFormat.containsKey("pcm-encoding")) {
                i = mediaFormat.getInteger("pcm-encoding");
            } else if (mediaFormat.containsKey("v-bits-per-sample")) {
                i = ovc.H(mediaFormat.getInteger("v-bits-per-sample"), ByteOrder.LITTLE_ENDIAN);
            } else {
                i = 2;
            }
            int integer2 = mediaFormat.getInteger("channel-count");
            int i3 = ew4Var.O;
            if (i3 == -1 || i2 != integer2) {
                i3 = -1;
            }
            if (mediaFormat.containsKey("channel-mask") && (integer = mediaFormat.getInteger("channel-mask")) != 0 && Integer.bitCount(integer) == integer2) {
                i3 = integer;
            }
            dw4 dw4Var = new dw4();
            dw4Var.s = ns7.n("audio/raw");
            dw4Var.P = i;
            dw4Var.Q = ew4Var.R;
            dw4Var.R = ew4Var.S;
            dw4Var.l = ew4Var.m;
            dw4Var.a = ew4Var.a;
            dw4Var.b = ew4Var.b;
            dw4Var.c = uz5.q(ew4Var.c);
            dw4Var.d = ew4Var.d;
            dw4Var.e = ew4Var.e;
            dw4Var.f = ew4Var.f;
            dw4Var.M = integer2;
            dw4Var.N = i3;
            dw4Var.O = mediaFormat.getInteger("sample-rate");
            ew4Var = new ew4(dw4Var);
            boolean z3 = this.j1;
            int i4 = ew4Var.N;
            if (z3 && i4 == 6 && i2 < 6) {
                if (i2 >= 0) {
                    z = true;
                } else {
                    z = false;
                }
                nif.c(i2, "Invalid initialCapacity: %s", z);
                int[] iArr = new int[i2];
                int i5 = 0;
                int i6 = 0;
                while (i5 < i2) {
                    int i7 = i6 + 1;
                    if (i7 > iArr.length) {
                        int length = iArr.length;
                        if (i7 >= 0) {
                            int i8 = length + (length >> 1) + 1;
                            if (i8 < i7) {
                                i8 = Integer.highestOneBit(i6) << 1;
                            }
                            if (i8 < 0) {
                                i8 = Integer.MAX_VALUE;
                            }
                            iArr = Arrays.copyOf(iArr, i8);
                        } else {
                            tr7.i("cannot store more than MAX_VALUE elements");
                            return;
                        }
                    }
                    int[] iArr2 = iArr;
                    iArr[i6] = i5;
                    i5++;
                    i6 = i7;
                    iArr = iArr2;
                }
                rz5Var = i6 == 0 ? rz5.c : new rz5(iArr, i6);
            } else if (this.k1) {
                if (i4 != 3) {
                    if (i4 != 5) {
                        if (i4 != 6) {
                            if (i4 != 7) {
                                if (i4 != 8) {
                                    rz5 rz5Var2 = m9d.a;
                                } else {
                                    rz5Var = m9d.e;
                                }
                            } else {
                                rz5Var = m9d.d;
                            }
                        } else {
                            rz5Var = m9d.c;
                        }
                    } else {
                        rz5Var = m9d.b;
                    }
                } else {
                    rz5Var = m9d.a;
                }
            }
        }
        try {
            int i9 = Build.VERSION.SDK_INT;
            r50 r50Var = this.f1;
            if (i9 >= 29) {
                if (this.A0) {
                    oq9 oq9Var = this.d;
                    oq9Var.getClass();
                    if (oq9Var.a != 0) {
                        oq9 oq9Var2 = this.d;
                        oq9Var2.getClass();
                        byte b = oq9Var2.a;
                        te3 te3Var = (te3) r50Var;
                        if (i9 < 29) {
                            z2 = false;
                        }
                        nif.q(z2);
                        te3Var.i = b;
                    }
                }
                te3 te3Var2 = (te3) r50Var;
                if (i9 < 29) {
                    z2 = false;
                }
                nif.q(z2);
                te3Var2.i = (byte) 0;
            }
            zpa zpaVar = new zpa(ew4Var);
            zpaVar.c = rz5Var;
            zpaVar.d = this.J;
            zpaVar.e = this.K;
            ((te3) r50Var).c(zpaVar.i());
            G0(this.g0);
        } catch (m50 e) {
            throw e(e, e.a, false, 5001);
        }
    }

    @Override
    public final boolean m() {
        if (((te3) this.f1).n()) {
            this.v1 = -9223372036854775807L;
            this.w1 = true;
            return true;
        } else if (this.w1 && this.t1 && n() && !k()) {
            this.h.getClass();
            long elapsedRealtime = SystemClock.elapsedRealtime();
            long j = this.v1;
            if (j == -9223372036854775807L) {
                this.v1 = elapsedRealtime;
                return true;
            } else if (elapsedRealtime - j < 100) {
                return true;
            } else {
                return false;
            }
        } else {
            return false;
        }
    }

    @Override
    public final void m0(long j) {
        ((te3) this.f1).J = j;
    }

    @Override
    public final void o() {
        yk2 yk2Var = this.e1;
        this.p1 = true;
        this.l1 = null;
        this.u1 = -9223372036854775807L;
        this.r1 = false;
        try {
            ((te3) this.f1).f();
            super.o();
        } finally {
            yk2Var.o(this.R0);
        }
    }

    @Override
    public final void o0() {
        ((te3) this.f1).G = true;
    }

    @Override
    public final long p() {
        if (this.n == 2) {
            M0();
        }
        return this.n1;
    }

    @Override
    public final void q(boolean z, boolean z2) {
        ?? obj = new Object();
        this.R0 = obj;
        yk2 yk2Var = this.e1;
        Handler handler = (Handler) yk2Var.b;
        if (handler != null) {
            handler.post(new d50(yk2Var, obj, (byte) 1));
        }
        oq9 oq9Var = this.d;
        oq9Var.getClass();
        boolean z3 = oq9Var.b;
        r50 r50Var = this.f1;
        if (z3) {
            te3 te3Var = (te3) r50Var;
            nif.q(te3Var.S);
            if (!te3Var.Y) {
                te3Var.Y = true;
                te3Var.v();
            }
        } else {
            te3 te3Var2 = (te3) r50Var;
            if (te3Var2.Y) {
                te3Var2.Y = false;
                te3Var2.v();
            }
        }
        wv8 wv8Var = this.f;
        wv8Var.getClass();
        te3 te3Var3 = (te3) r50Var;
        te3Var3.m = wv8Var;
        dzb dzbVar = this.h;
        dzbVar.getClass();
        ((g60) te3Var3.r).f = dzbVar;
        te3Var3.n = new hn4(this, (byte) 16);
    }

    @Override
    public final boolean r() {
        boolean z = this.q1;
        this.q1 = false;
        return z;
    }

    @Override
    public final boolean r0(long j, long j2, zy6 zy6Var, ByteBuffer byteBuffer, int i, int i2, int i3, long j3, boolean z, boolean z2, ew4 ew4Var) {
        az6 az6Var;
        int i4;
        int i5;
        byteBuffer.getClass();
        this.u1 = -9223372036854775807L;
        if (this.m1 != null && (i2 & 2) != 0) {
            zy6Var.getClass();
            zy6Var.g(i);
            return true;
        } else if (z) {
            if (zy6Var != null) {
                zy6Var.g(i);
            }
            this.R0.f += i3;
            ((te3) this.f1).G = true;
            return true;
        } else {
            try {
                try {
                    az6Var = this;
                    try {
                        bg bgVar = new bg(az6Var, byteBuffer, j3, i3);
                        if (zy6Var != null) {
                            zy6Var.m(bgVar);
                        } else {
                            bgVar.run();
                        }
                        if (az6Var.h1.get()) {
                            if (zy6Var != null) {
                                zy6Var.g(i);
                            }
                            az6Var.R0.e += i3;
                            return true;
                        }
                        az6Var.u1 = j3;
                        return false;
                    } catch (n50 e) {
                        e = e;
                        n50 n50Var = e;
                        ew4 ew4Var2 = az6Var.l1;
                        if (az6Var.A0) {
                            oq9 oq9Var = az6Var.d;
                            oq9Var.getClass();
                            if (oq9Var.a != 0) {
                                i5 = 5004;
                                throw az6Var.e(n50Var, ew4Var2, n50Var.a, i5);
                            }
                        }
                        i5 = 5001;
                        throw az6Var.e(n50Var, ew4Var2, n50Var.a, i5);
                    } catch (q50 e2) {
                        e = e2;
                        q50 q50Var = e;
                        if (az6Var.A0) {
                            oq9 oq9Var2 = az6Var.d;
                            oq9Var2.getClass();
                            if (oq9Var2.a != 0) {
                                i4 = 5003;
                                throw az6Var.e(q50Var, ew4Var, q50Var.b, i4);
                            }
                        }
                        i4 = 5002;
                        throw az6Var.e(q50Var, ew4Var, q50Var.b, i4);
                    }
                } catch (RuntimeException e3) {
                    throw e3;
                } catch (Exception e4) {
                    ffa.o(e4);
                    return false;
                }
            } catch (n50 e5) {
                e = e5;
                az6Var = this;
            } catch (q50 e6) {
                e = e6;
                az6Var = this;
            }
        }
    }

    @Override
    public final void s(long j, boolean z, boolean z2) {
        super.s(j, z, z2);
        ((te3) this.f1).f();
        this.n1 = j;
        this.u1 = -9223372036854775807L;
        this.v1 = -9223372036854775807L;
        this.w1 = false;
        this.q1 = false;
        this.r1 = false;
        this.o1 = true;
    }

    @Override
    public final void t() {
        iu6 iu6Var;
        ((g60) ((te3) this.f1).r).d();
        if (Build.VERSION.SDK_INT >= 35 && (iu6Var = this.g1) != null) {
            iu6Var.b();
        }
    }

    @Override
    public final void u0() {
        int i;
        try {
            ((te3) this.f1).t();
            long j = this.S0.h;
            if (j != -9223372036854775807L) {
                this.u1 = j;
            }
        } catch (q50 e) {
            if (this.A0) {
                i = 5003;
            } else {
                i = 5002;
            }
            throw e(e, e.c, e.b, i);
        }
    }

    @Override
    public final void v() {
        r50 r50Var = this.f1;
        this.q1 = false;
        this.r1 = false;
        this.u1 = -9223372036854775807L;
        try {
            this.A0 = false;
            v0();
            t0();
            xv2.D(this.a0, null);
            this.a0 = null;
        } finally {
            if (this.p1) {
                this.p1 = false;
                ((te3) r50Var).w();
            }
        }
    }

    @Override
    public final void w() {
        ((te3) this.f1).r();
        this.t1 = true;
    }

    @Override
    public final void x() {
        M0();
        this.t1 = false;
        ((te3) this.f1).q();
        this.r1 = false;
        this.v1 = -9223372036854775807L;
        this.w1 = false;
    }

    @Override
    public final xy6 h() {
        return this;
    }
}
