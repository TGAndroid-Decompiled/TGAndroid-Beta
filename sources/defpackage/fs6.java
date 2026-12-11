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
public class fs6 extends ls6 implements cs6 {
    public final Context a1;
    public final jj2 b1;
    public final f50 c1;
    public final bo6 d1;
    public final AtomicBoolean e1;
    public int f1;
    public boolean g1;
    public boolean h1;
    public sr4 i1;
    public sr4 j1;
    public long k1;
    public boolean l1;
    public boolean m1;
    public boolean n1;
    public boolean o1;
    public int p1;
    public boolean q1;
    public long r1;
    public long s1;
    public boolean t1;

    public fs6(Context context, ds6 ds6Var, Handler handler, v84 v84Var, f50 f50Var) {
        super(context.getApplicationContext(), 1, ds6Var);
        bo6 bo6Var;
        if (Build.VERSION.SDK_INT >= 35) {
            bo6Var = new bo6();
        } else {
            bo6Var = null;
        }
        this.a1 = context.getApplicationContext();
        this.c1 = f50Var;
        this.d1 = bo6Var;
        this.p1 = -1000;
        this.b1 = new jj2(handler, v84Var);
        this.e1 = new AtomicBoolean();
        this.r1 = -9223372036854775807L;
        this.s1 = -9223372036854775807L;
        this.t1 = false;
    }

    public static dh9 L0(sr4 sr4Var, boolean z, f50 f50Var) {
        is6 is6Var;
        if (sr4Var.t == null) {
            zt5 zt5Var = bu5.b;
            return dh9.e;
        }
        if (((qc3) f50Var).j(sr4Var) != 0) {
            List e = rs6.e("audio/raw", false, false);
            if (e.isEmpty()) {
                is6Var = null;
            } else {
                is6Var = (is6) e.get(0);
            }
            if (is6Var != null) {
                return bu5.u(is6Var);
            }
        }
        return rs6.g(sr4Var, z, false);
    }

    @Override
    public final boolean E0(sr4 sr4Var) {
        ki9 ki9Var = this.d;
        ki9Var.getClass();
        if (ki9Var.a != 0) {
            int J0 = J0(sr4Var);
            if ((J0 & 512) != 0) {
                ki9 ki9Var2 = this.d;
                ki9Var2.getClass();
                if (ki9Var2.a == 2 || (J0 & 1024) != 0 || (sr4Var.R == 0 && sr4Var.S == 0)) {
                    return true;
                }
            }
        }
        if (((qc3) this.c1).j(sr4Var) != 0) {
            return true;
        }
        return false;
    }

    @Override
    public final int F0(defpackage.sr4 r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fs6.F0(sr4):int");
    }

    public final int J0(sr4 sr4Var) {
        s10 a;
        int i;
        qc3 qc3Var = (qc3) this.c1;
        if (qc3Var.a0) {
            a = s10.d;
        } else {
            w10 b = ((u50) qc3Var.r).b(qc3Var.i(sr4Var));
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

    public final int K0(is6 is6Var, sr4 sr4Var) {
        if ("OMX.google.raw.decoder".equals(is6Var.a) && Build.VERSION.SDK_INT == 23 && !nkc.Q(this.a1)) {
            return -1;
        }
        return sr4Var.u;
    }

    @Override
    public dc3 M(is6 is6Var, sr4 sr4Var, sr4 sr4Var2, boolean z) {
        byte b;
        dc3 b2 = is6Var.b(sr4Var, sr4Var2);
        int i = b2.e;
        if (this.X == null && E0(sr4Var2)) {
            i |= 32768;
        }
        if (K0(is6Var, sr4Var2) > this.f1) {
            i |= 64;
        }
        int i2 = i;
        String str = is6Var.a;
        if (i2 != 0) {
            b = 0;
        } else {
            b = b2.d;
        }
        return new dc3(str, sr4Var, sr4Var2, b, i2);
    }

    public final void M0() {
        n();
        long h = ((qc3) this.c1).h();
        if (h != Long.MIN_VALUE) {
            if (!this.l1) {
                h = Math.max(this.k1, h);
            }
            this.k1 = h;
            this.l1 = false;
        }
    }

    @Override
    public final ArrayList W(sr4 sr4Var, boolean z) {
        dh9 L0 = L0(sr4Var, z, this.c1);
        HashMap hashMap = rs6.a;
        ArrayList arrayList = new ArrayList(L0);
        Collections.sort(arrayList, new s01(new ms6(this.a1, sr4Var, (byte) 0), (byte) 6));
        return arrayList;
    }

    @Override
    public final long X(long j, long j2, boolean z) {
        boolean z2;
        float f;
        qc3 qc3Var = (qc3) this.c1;
        if (qc3Var.n() && this.r1 != -9223372036854775807L) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!this.q1) {
            if (z2 || this.K0) {
                return 1000000L;
            }
        } else {
            long g = qc3Var.g();
            if (this.o1 && z2 && g != -9223372036854775807L) {
                float min = (float) Math.min(g, this.r1 - j);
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
    public final defpackage.dq Z(defpackage.is6 r17, defpackage.sr4 r18, android.media.MediaCrypto r19, float r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fs6.Z(is6, sr4, android.media.MediaCrypto, float):dq");
    }

    @Override
    public final void a0(zb3 zb3Var) {
        sr4 sr4Var;
        mj2 mj2Var;
        if (Build.VERSION.SDK_INT >= 29 && (sr4Var = zb3Var.a) != null && Objects.equals(sr4Var.t, "audio/opus") && this.x0) {
            ByteBuffer byteBuffer = zb3Var.f;
            byteBuffer.getClass();
            sr4 sr4Var2 = zb3Var.a;
            sr4Var2.getClass();
            int i = sr4Var2.R;
            if (byteBuffer.remaining() == 8) {
                int i2 = (int) ((byteBuffer.order(ByteOrder.LITTLE_ENDIAN).getLong() * 48000) / 1000000000);
                qc3 qc3Var = (qc3) this.c1;
                s50 s50Var = qc3Var.t;
                if (s50Var != null && s50Var.c() && (mj2Var = qc3Var.p) != null && ((z10) mj2Var.e).k) {
                    qc3Var.t.d(i, i2);
                }
            }
        }
    }

    @Override
    public final void c(fn8 fn8Var) {
        ((qc3) this.c1).C(fn8Var);
    }

    @Override
    public final void d(int i, Object obj) {
        fn8 fn8Var;
        bo6 bo6Var;
        f50 f50Var = this.c1;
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
                                        ((qc3) f50Var).y((a20) obj);
                                        return;
                                    }
                                    obj.getClass();
                                    int intValue = ((Integer) obj).intValue();
                                    qc3 qc3Var = (qc3) f50Var;
                                    if (intValue == 0 || intValue == -1) {
                                        intValue = -1;
                                    }
                                    if (qc3Var.X != intValue) {
                                        qc3Var.X = intValue;
                                        qc3Var.v();
                                        return;
                                    }
                                    return;
                                }
                                obj.getClass();
                                int intValue2 = ((Integer) obj).intValue();
                                ((qc3) f50Var).z(intValue2);
                                if (Build.VERSION.SDK_INT >= 35 && (bo6Var = this.d1) != null) {
                                    bo6Var.d(intValue2);
                                    return;
                                }
                                return;
                            }
                            obj.getClass();
                            qc3 qc3Var2 = (qc3) f50Var;
                            qc3Var2.y = ((Boolean) obj).booleanValue();
                            if (qc3Var2.E()) {
                                fn8Var = fn8.d;
                            } else {
                                fn8Var = qc3Var2.x;
                            }
                            pc3 pc3Var = new pc3(fn8Var, -9223372036854775807L, -9223372036854775807L);
                            if (qc3Var2.p()) {
                                qc3Var2.v = pc3Var;
                                return;
                            } else {
                                qc3Var2.w = pc3Var;
                                return;
                            }
                        }
                        obj.getClass();
                        this.p1 = ((Integer) obj).intValue();
                        es6 es6Var = this.c0;
                        if (es6Var != null && Build.VERSION.SDK_INT >= 35) {
                            Bundle bundle = new Bundle();
                            bundle.putInt("importance", Math.max(0, -this.p1));
                            es6Var.setParameters(bundle);
                            return;
                        }
                        return;
                    }
                    AudioDeviceInfo audioDeviceInfo = (AudioDeviceInfo) obj;
                    qc3 qc3Var3 = (qc3) f50Var;
                    qc3Var3.W = audioDeviceInfo;
                    s50 s50Var = qc3Var3.t;
                    if (s50Var != null) {
                        s50Var.a.setPreferredDevice(audioDeviceInfo);
                        return;
                    }
                    return;
                }
                dc0 dc0Var = (dc0) obj;
                dc0Var.getClass();
                ((qc3) f50Var).A(dc0Var);
                return;
            }
            x00 x00Var = (x00) obj;
            x00Var.getClass();
            qc3 qc3Var4 = (qc3) f50Var;
            if (!qc3Var4.u.equals(x00Var)) {
                qc3Var4.u = x00Var;
                if (!qc3Var4.Y) {
                    qc3Var4.v();
                    return;
                }
                return;
            }
            return;
        }
        obj.getClass();
        float floatValue = ((Float) obj).floatValue();
        qc3 qc3Var5 = (qc3) f50Var;
        if (qc3Var5.K != floatValue) {
            qc3Var5.K = floatValue;
            if (qc3Var5.p()) {
                qc3Var5.t.a.setVolume(qc3Var5.K);
            }
        }
    }

    @Override
    public final void g0(Exception exc) {
        hod.d("MediaCodecAudioRenderer", "Audio codec error", exc);
        jj2 jj2Var = this.b1;
        Handler handler = (Handler) jj2Var.b;
        if (handler != null) {
            handler.post(new r40(jj2Var, exc, (byte) 0));
        }
    }

    @Override
    public final void h0(long j, long j2, String str) {
        jj2 jj2Var = this.b1;
        Handler handler = (Handler) jj2Var.b;
        if (handler != null) {
            handler.post(new v40(jj2Var, str, j, j2, (byte) 0));
        }
    }

    @Override
    public final String i() {
        return "MediaCodecAudioRenderer";
    }

    @Override
    public final void i0(pm2 pm2Var) {
        jj2 jj2Var = this.b1;
        Handler handler = (Handler) jj2Var.b;
        if (handler != null) {
            handler.post(new d40(jj2Var, pm2Var, (byte) 3));
        }
    }

    @Override
    public final fn8 j() {
        return ((qc3) this.c1).x;
    }

    @Override
    public final void j0(String str) {
        jj2 jj2Var = this.b1;
        Handler handler = (Handler) jj2Var.b;
        if (handler != null) {
            handler.post(new d40(jj2Var, str, (byte) 2));
        }
    }

    @Override
    public final long k() {
        if (this.n == 2) {
            M0();
        }
        return this.k1;
    }

    @Override
    public final dc3 k0(bq4 bq4Var) {
        sr4 sr4Var = (sr4) bq4Var.c;
        sr4Var.getClass();
        this.i1 = sr4Var;
        dc3 k0 = super.k0(bq4Var);
        jj2 jj2Var = this.b1;
        Handler handler = (Handler) jj2Var.b;
        if (handler != null) {
            handler.post(new kx6(jj2Var, sr4Var, k0, (byte) 12));
        }
        return k0;
    }

    @Override
    public final boolean l() {
        boolean z = this.n1;
        this.n1 = false;
        return z;
    }

    @Override
    public final void l0(sr4 sr4Var, MediaFormat mediaFormat) {
        int i;
        boolean z;
        int integer;
        sr4 sr4Var2 = this.j1;
        boolean z2 = true;
        xt5 xt5Var = null;
        if (sr4Var2 != null) {
            sr4Var = sr4Var2;
        } else if (this.c0 != null) {
            mediaFormat.getClass();
            String str = sr4Var.t;
            int i2 = sr4Var.N;
            if ("audio/raw".equals(str)) {
                i = sr4Var.Q;
            } else if (Build.VERSION.SDK_INT >= 24 && mediaFormat.containsKey("pcm-encoding")) {
                i = mediaFormat.getInteger("pcm-encoding");
            } else if (mediaFormat.containsKey("v-bits-per-sample")) {
                i = nkc.F(mediaFormat.getInteger("v-bits-per-sample"), ByteOrder.LITTLE_ENDIAN);
            } else {
                i = 2;
            }
            int integer2 = mediaFormat.getInteger("channel-count");
            int i3 = sr4Var.O;
            if (i3 == -1 || i2 != integer2) {
                i3 = -1;
            }
            if (mediaFormat.containsKey("channel-mask") && (integer = mediaFormat.getInteger("channel-mask")) != 0 && Integer.bitCount(integer) == integer2) {
                i3 = integer;
            }
            rr4 rr4Var = new rr4();
            rr4Var.s = tl7.n("audio/raw");
            rr4Var.P = i;
            rr4Var.Q = sr4Var.R;
            rr4Var.R = sr4Var.S;
            rr4Var.l = sr4Var.m;
            rr4Var.a = sr4Var.a;
            rr4Var.b = sr4Var.b;
            rr4Var.c = bu5.q(sr4Var.c);
            rr4Var.d = sr4Var.d;
            rr4Var.e = sr4Var.e;
            rr4Var.f = sr4Var.f;
            rr4Var.M = integer2;
            rr4Var.N = i3;
            rr4Var.O = mediaFormat.getInteger("sample-rate");
            sr4Var = new sr4(rr4Var);
            boolean z3 = this.g1;
            int i4 = sr4Var.N;
            if (z3 && i4 == 6 && i2 < 6) {
                if (i2 >= 0) {
                    z = true;
                } else {
                    z = false;
                }
                g5f.c(i2, "Invalid initialCapacity: %s", z);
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
                            k47.b("cannot store more than MAX_VALUE elements");
                            return;
                        }
                    }
                    int[] iArr2 = iArr;
                    iArr[i6] = i5;
                    i5++;
                    i6 = i7;
                    iArr = iArr2;
                }
                xt5Var = i6 == 0 ? xt5.c : new xt5(iArr, i6);
            } else if (this.h1) {
                if (i4 != 3) {
                    if (i4 != 5) {
                        if (i4 != 6) {
                            if (i4 != 7) {
                                if (i4 != 8) {
                                    xt5 xt5Var2 = xwc.a;
                                } else {
                                    xt5Var = xwc.e;
                                }
                            } else {
                                xt5Var = xwc.d;
                            }
                        } else {
                            xt5Var = xwc.c;
                        }
                    } else {
                        xt5Var = xwc.b;
                    }
                } else {
                    xt5Var = xwc.a;
                }
            }
        }
        try {
            int i9 = Build.VERSION.SDK_INT;
            f50 f50Var = this.c1;
            if (i9 >= 29) {
                if (this.x0) {
                    ki9 ki9Var = this.d;
                    ki9Var.getClass();
                    if (ki9Var.a != 0) {
                        ki9 ki9Var2 = this.d;
                        ki9Var2.getClass();
                        byte b = ki9Var2.a;
                        qc3 qc3Var = (qc3) f50Var;
                        if (i9 < 29) {
                            z2 = false;
                        }
                        g5f.p(z2);
                        qc3Var.i = b;
                    }
                }
                qc3 qc3Var2 = (qc3) f50Var;
                if (i9 < 29) {
                    z2 = false;
                }
                g5f.p(z2);
                qc3Var2.i = (byte) 0;
            }
            mga mgaVar = new mga(sr4Var);
            mgaVar.c = xt5Var;
            mgaVar.d = this.G;
            mgaVar.e = this.H;
            ((qc3) f50Var).c(mgaVar.g());
            G0(this.d0);
        } catch (a50 e) {
            throw e(e, e.a, false, 5001);
        }
    }

    @Override
    public final void m0(long j) {
        ((qc3) this.c1).J = j;
    }

    @Override
    public final boolean n() {
        if (this.K0) {
            qc3 qc3Var = (qc3) this.c1;
            if (qc3Var.p()) {
                if (qc3Var.O && !qc3Var.n()) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    @Override
    public final boolean o() {
        if (((qc3) this.c1).n()) {
            this.s1 = -9223372036854775807L;
            this.t1 = true;
            return true;
        } else if (this.t1 && this.q1 && p() && !m()) {
            this.h.getClass();
            long elapsedRealtime = SystemClock.elapsedRealtime();
            long j = this.s1;
            if (j == -9223372036854775807L) {
                this.s1 = elapsedRealtime;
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
    public final void o0() {
        ((qc3) this.c1).G = true;
    }

    @Override
    public final void q() {
        jj2 jj2Var = this.b1;
        this.m1 = true;
        this.i1 = null;
        this.r1 = -9223372036854775807L;
        this.o1 = false;
        try {
            ((qc3) this.c1).f();
            super.q();
        } finally {
            jj2Var.s(this.O0);
        }
    }

    @Override
    public final void r(boolean z, boolean z2) {
        ?? obj = new Object();
        this.O0 = obj;
        jj2 jj2Var = this.b1;
        Handler handler = (Handler) jj2Var.b;
        if (handler != null) {
            handler.post(new s40(jj2Var, obj, (byte) 1));
        }
        ki9 ki9Var = this.d;
        ki9Var.getClass();
        boolean z3 = ki9Var.b;
        f50 f50Var = this.c1;
        if (z3) {
            qc3 qc3Var = (qc3) f50Var;
            g5f.p(qc3Var.S);
            if (!qc3Var.Y) {
                qc3Var.Y = true;
                qc3Var.v();
            }
        } else {
            qc3 qc3Var2 = (qc3) f50Var;
            if (qc3Var2.Y) {
                qc3Var2.Y = false;
                qc3Var2.v();
            }
        }
        zn8 zn8Var = this.f;
        zn8Var.getClass();
        qc3 qc3Var3 = (qc3) f50Var;
        qc3Var3.m = zn8Var;
        epb epbVar = this.h;
        epbVar.getClass();
        ((u50) qc3Var3.r).f = epbVar;
        qc3Var3.n = new fj4(this, (byte) 17);
    }

    @Override
    public final boolean r0(long j, long j2, es6 es6Var, ByteBuffer byteBuffer, int i, int i2, int i3, long j3, boolean z, boolean z2, sr4 sr4Var) {
        fs6 fs6Var;
        int i4;
        int i5;
        byteBuffer.getClass();
        this.r1 = -9223372036854775807L;
        if (this.j1 != null && (i2 & 2) != 0) {
            es6Var.getClass();
            es6Var.d(i);
            return true;
        } else if (z) {
            if (es6Var != null) {
                es6Var.d(i);
            }
            this.O0.f += i3;
            ((qc3) this.c1).G = true;
            return true;
        } else {
            try {
                try {
                    fs6Var = this;
                    try {
                        zf zfVar = new zf(fs6Var, byteBuffer, j3, i3);
                        if (es6Var != null) {
                            es6Var.i(zfVar);
                        } else {
                            zfVar.run();
                        }
                        if (fs6Var.e1.get()) {
                            if (es6Var != null) {
                                es6Var.d(i);
                            }
                            fs6Var.O0.e += i3;
                            return true;
                        }
                        fs6Var.r1 = j3;
                        return false;
                    } catch (b50 e) {
                        e = e;
                        b50 b50Var = e;
                        sr4 sr4Var2 = fs6Var.i1;
                        if (fs6Var.x0) {
                            ki9 ki9Var = fs6Var.d;
                            ki9Var.getClass();
                            if (ki9Var.a != 0) {
                                i5 = 5004;
                                throw fs6Var.e(b50Var, sr4Var2, b50Var.a, i5);
                            }
                        }
                        i5 = 5001;
                        throw fs6Var.e(b50Var, sr4Var2, b50Var.a, i5);
                    } catch (e50 e2) {
                        e = e2;
                        e50 e50Var = e;
                        if (fs6Var.x0) {
                            ki9 ki9Var2 = fs6Var.d;
                            ki9Var2.getClass();
                            if (ki9Var2.a != 0) {
                                i4 = 5003;
                                throw fs6Var.e(e50Var, sr4Var, e50Var.b, i4);
                            }
                        }
                        i4 = 5002;
                        throw fs6Var.e(e50Var, sr4Var, e50Var.b, i4);
                    }
                } catch (RuntimeException e3) {
                    throw e3;
                } catch (Exception e4) {
                    sma.l(e4);
                    return false;
                }
            } catch (b50 e5) {
                e = e5;
                fs6Var = this;
            } catch (e50 e6) {
                e = e6;
                fs6Var = this;
            }
        }
    }

    @Override
    public final void s(long j, boolean z, boolean z2) {
        super.s(j, z, z2);
        ((qc3) this.c1).f();
        this.k1 = j;
        this.r1 = -9223372036854775807L;
        this.s1 = -9223372036854775807L;
        this.t1 = false;
        this.n1 = false;
        this.o1 = false;
        this.l1 = true;
    }

    @Override
    public final void t() {
        bo6 bo6Var;
        ((u50) ((qc3) this.c1).r).d();
        if (Build.VERSION.SDK_INT >= 35 && (bo6Var = this.d1) != null) {
            bo6Var.b();
        }
    }

    @Override
    public final void u0() {
        int i;
        try {
            ((qc3) this.c1).t();
            long j = this.P0.h;
            if (j != -9223372036854775807L) {
                this.r1 = j;
            }
        } catch (e50 e) {
            if (this.x0) {
                i = 5003;
            } else {
                i = 5002;
            }
            throw e(e, e.c, e.b, i);
        }
    }

    @Override
    public final void v() {
        f50 f50Var = this.c1;
        this.n1 = false;
        this.o1 = false;
        this.r1 = -9223372036854775807L;
        try {
            this.x0 = false;
            v0();
            t0();
            ku2.C(this.X, null);
            this.X = null;
        } finally {
            if (this.m1) {
                this.m1 = false;
                ((qc3) f50Var).w();
            }
        }
    }

    @Override
    public final void w() {
        ((qc3) this.c1).r();
        this.q1 = true;
    }

    @Override
    public final void x() {
        M0();
        this.q1 = false;
        ((qc3) this.c1).q();
        this.o1 = false;
        this.s1 = -9223372036854775807L;
        this.t1 = false;
    }

    @Override
    public final cs6 h() {
        return this;
    }
}
