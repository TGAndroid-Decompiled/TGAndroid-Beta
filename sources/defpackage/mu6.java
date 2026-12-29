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
public class mu6 extends su6 implements ju6 {
    public final Context d1;
    public final c57 e1;
    public final a60 f1;
    public final yp6 g1;
    public final AtomicBoolean h1;
    public int i1;
    public boolean j1;
    public boolean k1;
    public et4 l1;
    public et4 m1;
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

    public mu6(Context context, ku6 ku6Var, Handler handler, z94 z94Var, a60 a60Var) {
        super(context.getApplicationContext(), 1, ku6Var);
        yp6 yp6Var;
        if (Build.VERSION.SDK_INT >= 35) {
            yp6Var = new yp6();
        } else {
            yp6Var = null;
        }
        this.d1 = context.getApplicationContext();
        this.f1 = a60Var;
        this.g1 = yp6Var;
        this.s1 = -1000;
        this.e1 = new c57(handler, z94Var);
        this.h1 = new AtomicBoolean();
        this.u1 = -9223372036854775807L;
        this.v1 = -9223372036854775807L;
        this.w1 = false;
    }

    public static gj9 L0(et4 et4Var, boolean z, a60 a60Var) {
        pu6 pu6Var;
        if (et4Var.t == null) {
            yr4 yr4Var = fv5.b;
            return gj9.e;
        }
        if (((sc3) a60Var).j(et4Var) != 0) {
            List e = yu6.e("audio/raw", false, false);
            if (e.isEmpty()) {
                pu6Var = null;
            } else {
                pu6Var = (pu6) e.get(0);
            }
            if (pu6Var != null) {
                return fv5.u(pu6Var);
            }
        }
        return yu6.g(et4Var, z, false);
    }

    @Override
    public final boolean E0(et4 et4Var) {
        nk9 nk9Var = this.d;
        nk9Var.getClass();
        if (nk9Var.a != 0) {
            int J0 = J0(et4Var);
            if ((J0 & 512) != 0) {
                nk9 nk9Var2 = this.d;
                nk9Var2.getClass();
                if (nk9Var2.a == 2 || (J0 & 1024) != 0 || (et4Var.R == 0 && et4Var.S == 0)) {
                    return true;
                }
            }
        }
        if (((sc3) this.f1).j(et4Var) != 0) {
            return true;
        }
        return false;
    }

    @Override
    public final int F0(defpackage.et4 r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mu6.F0(et4):int");
    }

    public final int J0(et4 et4Var) {
        m20 a;
        int i;
        sc3 sc3Var = (sc3) this.f1;
        if (sc3Var.a0) {
            a = m20.d;
        } else {
            q20 b = ((p60) sc3Var.r).b(sc3Var.i(et4Var));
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

    public final int K0(pu6 pu6Var, et4 et4Var) {
        if ("OMX.google.raw.decoder".equals(pu6Var.a) && Build.VERSION.SDK_INT == 23 && !lbf.T(this.d1)) {
            return -1;
        }
        return et4Var.u;
    }

    @Override
    public bc3 M(pu6 pu6Var, et4 et4Var, et4 et4Var2, boolean z) {
        byte b;
        bc3 b2 = pu6Var.b(et4Var, et4Var2);
        int i = b2.e;
        if (this.a0 == null && E0(et4Var2)) {
            i |= 32768;
        }
        if (K0(pu6Var, et4Var2) > this.i1) {
            i |= 64;
        }
        int i2 = i;
        String str = pu6Var.a;
        if (i2 != 0) {
            b = 0;
        } else {
            b = b2.d;
        }
        return new bc3(str, et4Var, et4Var2, b, i2);
    }

    public final void M0() {
        l();
        long h = ((sc3) this.f1).h();
        if (h != Long.MIN_VALUE) {
            if (!this.o1) {
                h = Math.max(this.n1, h);
            }
            this.n1 = h;
            this.o1 = false;
        }
    }

    @Override
    public final ArrayList W(et4 et4Var, boolean z) {
        gj9 L0 = L0(et4Var, z, this.f1);
        HashMap hashMap = yu6.a;
        ArrayList arrayList = new ArrayList(L0);
        Collections.sort(arrayList, new b11(new tu6(this.d1, et4Var, (byte) 0), (byte) 7));
        return arrayList;
    }

    @Override
    public final long X(long j, long j2, boolean z) {
        boolean z2;
        float f;
        sc3 sc3Var = (sc3) this.f1;
        if (sc3Var.n() && this.u1 != -9223372036854775807L) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!this.t1) {
            if (z2 || this.N0) {
                return 1000000L;
            }
        } else {
            long g = sc3Var.g();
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
    public final defpackage.qq Z(defpackage.pu6 r17, defpackage.et4 r18, android.media.MediaCrypto r19, float r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mu6.Z(pu6, et4, android.media.MediaCrypto, float):qq");
    }

    @Override
    public final void a0(xb3 xb3Var) {
        et4 et4Var;
        jj2 jj2Var;
        if (Build.VERSION.SDK_INT >= 29 && (et4Var = xb3Var.a) != null && Objects.equals(et4Var.t, "audio/opus") && this.A0) {
            ByteBuffer byteBuffer = xb3Var.f;
            byteBuffer.getClass();
            et4 et4Var2 = xb3Var.a;
            et4Var2.getClass();
            int i = et4Var2.R;
            if (byteBuffer.remaining() == 8) {
                int i2 = (int) ((byteBuffer.order(ByteOrder.LITTLE_ENDIAN).getLong() * 48000) / 1000000000);
                sc3 sc3Var = (sc3) this.f1;
                n60 n60Var = sc3Var.t;
                if (n60Var != null && n60Var.c() && (jj2Var = sc3Var.p) != null && ((t20) jj2Var.e).k) {
                    sc3Var.t.d(i, i2);
                }
            }
        }
    }

    @Override
    public final void c(rp8 rp8Var) {
        ((sc3) this.f1).C(rp8Var);
    }

    @Override
    public final void d(int i, Object obj) {
        rp8 rp8Var;
        yp6 yp6Var;
        a60 a60Var = this.f1;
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
                                        ((sc3) a60Var).y((u20) obj);
                                        return;
                                    }
                                    obj.getClass();
                                    int intValue = ((Integer) obj).intValue();
                                    sc3 sc3Var = (sc3) a60Var;
                                    if (intValue == 0 || intValue == -1) {
                                        intValue = -1;
                                    }
                                    if (sc3Var.X != intValue) {
                                        sc3Var.X = intValue;
                                        sc3Var.v();
                                        return;
                                    }
                                    return;
                                }
                                obj.getClass();
                                int intValue2 = ((Integer) obj).intValue();
                                ((sc3) a60Var).z(intValue2);
                                if (Build.VERSION.SDK_INT >= 35 && (yp6Var = this.g1) != null) {
                                    yp6Var.d(intValue2);
                                    return;
                                }
                                return;
                            }
                            obj.getClass();
                            sc3 sc3Var2 = (sc3) a60Var;
                            sc3Var2.y = ((Boolean) obj).booleanValue();
                            if (sc3Var2.E()) {
                                rp8Var = rp8.d;
                            } else {
                                rp8Var = sc3Var2.x;
                            }
                            rc3 rc3Var = new rc3(rp8Var, -9223372036854775807L, -9223372036854775807L);
                            if (sc3Var2.p()) {
                                sc3Var2.v = rc3Var;
                                return;
                            } else {
                                sc3Var2.w = rc3Var;
                                return;
                            }
                        }
                        obj.getClass();
                        this.s1 = ((Integer) obj).intValue();
                        lu6 lu6Var = this.f0;
                        if (lu6Var != null && Build.VERSION.SDK_INT >= 35) {
                            Bundle bundle = new Bundle();
                            bundle.putInt("importance", Math.max(0, -this.s1));
                            lu6Var.setParameters(bundle);
                            return;
                        }
                        return;
                    }
                    AudioDeviceInfo audioDeviceInfo = (AudioDeviceInfo) obj;
                    sc3 sc3Var3 = (sc3) a60Var;
                    sc3Var3.W = audioDeviceInfo;
                    n60 n60Var = sc3Var3.t;
                    if (n60Var != null) {
                        n60Var.a.setPreferredDevice(audioDeviceInfo);
                        return;
                    }
                    return;
                }
                xc0 xc0Var = (xc0) obj;
                xc0Var.getClass();
                ((sc3) a60Var).A(xc0Var);
                return;
            }
            n10 n10Var = (n10) obj;
            n10Var.getClass();
            sc3 sc3Var4 = (sc3) a60Var;
            if (!sc3Var4.u.equals(n10Var)) {
                sc3Var4.u = n10Var;
                if (!sc3Var4.Y) {
                    sc3Var4.v();
                    return;
                }
                return;
            }
            return;
        }
        obj.getClass();
        float floatValue = ((Float) obj).floatValue();
        sc3 sc3Var5 = (sc3) a60Var;
        if (sc3Var5.K != floatValue) {
            sc3Var5.K = floatValue;
            if (sc3Var5.p()) {
                sc3Var5.t.a.setVolume(sc3Var5.K);
            }
        }
    }

    @Override
    public final void g0(Exception exc) {
        tgg.e("MediaCodecAudioRenderer", "Audio codec error", exc);
        c57 c57Var = this.e1;
        Handler handler = (Handler) c57Var.b;
        if (handler != null) {
            handler.post(new l50(c57Var, exc, (byte) 0));
        }
    }

    @Override
    public final void h0(long j, long j2, String str) {
        c57 c57Var = this.e1;
        Handler handler = (Handler) c57Var.b;
        if (handler != null) {
            handler.post(new p50(c57Var, str, j, j2, (byte) 0));
        }
    }

    @Override
    public final String i() {
        return "MediaCodecAudioRenderer";
    }

    @Override
    public final void i0(km2 km2Var) {
        c57 c57Var = this.e1;
        Handler handler = (Handler) c57Var.b;
        if (handler != null) {
            handler.post(new j20(c57Var, km2Var, (byte) 4));
        }
    }

    @Override
    public final rp8 j() {
        return ((sc3) this.f1).x;
    }

    @Override
    public final void j0(String str) {
        c57 c57Var = this.e1;
        Handler handler = (Handler) c57Var.b;
        if (handler != null) {
            handler.post(new j20(c57Var, str, (byte) 3));
        }
    }

    @Override
    public final bc3 k0(ey3 ey3Var) {
        et4 et4Var = (et4) ey3Var.c;
        et4Var.getClass();
        this.l1 = et4Var;
        bc3 k0 = super.k0(ey3Var);
        c57 c57Var = this.e1;
        Handler handler = (Handler) c57Var.b;
        if (handler != null) {
            handler.post(new qz6(c57Var, et4Var, k0, (byte) 13));
        }
        return k0;
    }

    @Override
    public final boolean l() {
        if (this.N0) {
            sc3 sc3Var = (sc3) this.f1;
            if (sc3Var.p()) {
                if (sc3Var.O && !sc3Var.n()) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    @Override
    public final void l0(et4 et4Var, MediaFormat mediaFormat) {
        int i;
        boolean z;
        int integer;
        et4 et4Var2 = this.m1;
        boolean z2 = true;
        cv5 cv5Var = null;
        if (et4Var2 != null) {
            et4Var = et4Var2;
        } else if (this.f0 != null) {
            mediaFormat.getClass();
            String str = et4Var.t;
            int i2 = et4Var.N;
            if ("audio/raw".equals(str)) {
                i = et4Var.Q;
            } else if (Build.VERSION.SDK_INT >= 24 && mediaFormat.containsKey("pcm-encoding")) {
                i = mediaFormat.getInteger("pcm-encoding");
            } else if (mediaFormat.containsKey("v-bits-per-sample")) {
                i = lbf.H(mediaFormat.getInteger("v-bits-per-sample"), ByteOrder.LITTLE_ENDIAN);
            } else {
                i = 2;
            }
            int integer2 = mediaFormat.getInteger("channel-count");
            int i3 = et4Var.O;
            if (i3 == -1 || i2 != integer2) {
                i3 = -1;
            }
            if (mediaFormat.containsKey("channel-mask") && (integer = mediaFormat.getInteger("channel-mask")) != 0 && Integer.bitCount(integer) == integer2) {
                i3 = integer;
            }
            dt4 dt4Var = new dt4();
            dt4Var.s = xn7.n("audio/raw");
            dt4Var.P = i;
            dt4Var.Q = et4Var.R;
            dt4Var.R = et4Var.S;
            dt4Var.l = et4Var.m;
            dt4Var.a = et4Var.a;
            dt4Var.b = et4Var.b;
            dt4Var.c = fv5.q(et4Var.c);
            dt4Var.d = et4Var.d;
            dt4Var.e = et4Var.e;
            dt4Var.f = et4Var.f;
            dt4Var.M = integer2;
            dt4Var.N = i3;
            dt4Var.O = mediaFormat.getInteger("sample-rate");
            et4Var = new et4(dt4Var);
            boolean z3 = this.j1;
            int i4 = et4Var.N;
            if (z3 && i4 == 6 && i2 < 6) {
                if (i2 >= 0) {
                    z = true;
                } else {
                    z = false;
                }
                wyh.c(i2, "Invalid initialCapacity: %s", z);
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
                            dn7.j("cannot store more than MAX_VALUE elements");
                            return;
                        }
                    }
                    int[] iArr2 = iArr;
                    iArr[i6] = i5;
                    i5++;
                    i6 = i7;
                    iArr = iArr2;
                }
                cv5Var = i6 == 0 ? cv5.c : new cv5(iArr, i6);
            } else if (this.k1) {
                if (i4 != 3) {
                    if (i4 != 5) {
                        if (i4 != 6) {
                            if (i4 != 7) {
                                if (i4 != 8) {
                                    cv5 cv5Var2 = mpf.a;
                                } else {
                                    cv5Var = mpf.e;
                                }
                            } else {
                                cv5Var = mpf.d;
                            }
                        } else {
                            cv5Var = mpf.c;
                        }
                    } else {
                        cv5Var = mpf.b;
                    }
                } else {
                    cv5Var = mpf.a;
                }
            }
        }
        try {
            int i9 = Build.VERSION.SDK_INT;
            a60 a60Var = this.f1;
            if (i9 >= 29) {
                if (this.A0) {
                    nk9 nk9Var = this.d;
                    nk9Var.getClass();
                    if (nk9Var.a != 0) {
                        nk9 nk9Var2 = this.d;
                        nk9Var2.getClass();
                        byte b = nk9Var2.a;
                        sc3 sc3Var = (sc3) a60Var;
                        if (i9 < 29) {
                            z2 = false;
                        }
                        wyh.q(z2);
                        sc3Var.i = b;
                    }
                }
                sc3 sc3Var2 = (sc3) a60Var;
                if (i9 < 29) {
                    z2 = false;
                }
                wyh.q(z2);
                sc3Var2.i = (byte) 0;
            }
            zia ziaVar = new zia(et4Var);
            ziaVar.c = cv5Var;
            ziaVar.d = this.J;
            ziaVar.e = this.K;
            ((sc3) a60Var).c(ziaVar.g());
            G0(this.g0);
        } catch (v50 e) {
            throw e(e, e.a, false, 5001);
        }
    }

    @Override
    public final boolean m() {
        if (((sc3) this.f1).n()) {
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
        ((sc3) this.f1).J = j;
    }

    @Override
    public final long o() {
        if (this.n == 2) {
            M0();
        }
        return this.n1;
    }

    @Override
    public final void o0() {
        ((sc3) this.f1).G = true;
    }

    @Override
    public final void p() {
        c57 c57Var = this.e1;
        this.p1 = true;
        this.l1 = null;
        this.u1 = -9223372036854775807L;
        this.r1 = false;
        try {
            ((sc3) this.f1).f();
            super.p();
        } finally {
            c57Var.u(this.R0);
        }
    }

    @Override
    public final void q(boolean z, boolean z2) {
        ?? obj = new Object();
        this.R0 = obj;
        c57 c57Var = this.e1;
        Handler handler = (Handler) c57Var.b;
        if (handler != null) {
            handler.post(new m50(c57Var, obj, (byte) 1));
        }
        nk9 nk9Var = this.d;
        nk9Var.getClass();
        boolean z3 = nk9Var.b;
        a60 a60Var = this.f1;
        if (z3) {
            sc3 sc3Var = (sc3) a60Var;
            wyh.q(sc3Var.S);
            if (!sc3Var.Y) {
                sc3Var.Y = true;
                sc3Var.v();
            }
        } else {
            sc3 sc3Var2 = (sc3) a60Var;
            if (sc3Var2.Y) {
                sc3Var2.Y = false;
                sc3Var2.v();
            }
        }
        mq8 mq8Var = this.f;
        mq8Var.getClass();
        sc3 sc3Var3 = (sc3) a60Var;
        sc3Var3.m = mq8Var;
        irb irbVar = this.h;
        irbVar.getClass();
        ((p60) sc3Var3.r).f = irbVar;
        sc3Var3.n = new zd3(this, (byte) 27);
    }

    @Override
    public final void r(long j, boolean z, boolean z2) {
        super.r(j, z, z2);
        ((sc3) this.f1).f();
        this.n1 = j;
        this.u1 = -9223372036854775807L;
        this.v1 = -9223372036854775807L;
        this.w1 = false;
        this.q1 = false;
        this.r1 = false;
        this.o1 = true;
    }

    @Override
    public final boolean r0(long j, long j2, lu6 lu6Var, ByteBuffer byteBuffer, int i, int i2, int i3, long j3, boolean z, boolean z2, et4 et4Var) {
        mu6 mu6Var;
        int i4;
        int i5;
        byteBuffer.getClass();
        this.u1 = -9223372036854775807L;
        if (this.m1 != null && (i2 & 2) != 0) {
            lu6Var.getClass();
            lu6Var.f(i);
            return true;
        } else if (z) {
            if (lu6Var != null) {
                lu6Var.f(i);
            }
            this.R0.f += i3;
            ((sc3) this.f1).G = true;
            return true;
        } else {
            try {
                try {
                    mu6Var = this;
                } catch (RuntimeException e) {
                    throw e;
                } catch (Exception e2) {
                    xha.p(e2);
                    return false;
                }
            } catch (w50 e3) {
                e = e3;
                mu6Var = this;
            } catch (z50 e4) {
                e = e4;
                mu6Var = this;
            }
            try {
                xg xgVar = new xg(mu6Var, byteBuffer, j3, i3);
                if (lu6Var != null) {
                    lu6Var.l(xgVar);
                } else {
                    xgVar.run();
                }
                if (mu6Var.h1.get()) {
                    if (lu6Var != null) {
                        lu6Var.f(i);
                    }
                    mu6Var.R0.e += i3;
                    return true;
                }
                mu6Var.u1 = j3;
                return false;
            } catch (w50 e5) {
                e = e5;
                w50 w50Var = e;
                et4 et4Var2 = mu6Var.l1;
                if (mu6Var.A0) {
                    nk9 nk9Var = mu6Var.d;
                    nk9Var.getClass();
                    if (nk9Var.a != 0) {
                        i5 = 5004;
                        throw mu6Var.e(w50Var, et4Var2, w50Var.a, i5);
                    }
                }
                i5 = 5001;
                throw mu6Var.e(w50Var, et4Var2, w50Var.a, i5);
            } catch (z50 e6) {
                e = e6;
                z50 z50Var = e;
                if (mu6Var.A0) {
                    nk9 nk9Var2 = mu6Var.d;
                    nk9Var2.getClass();
                    if (nk9Var2.a != 0) {
                        i4 = 5003;
                        throw mu6Var.e(z50Var, et4Var, z50Var.b, i4);
                    }
                }
                i4 = 5002;
                throw mu6Var.e(z50Var, et4Var, z50Var.b, i4);
            }
        }
    }

    @Override
    public final boolean s() {
        boolean z = this.q1;
        this.q1 = false;
        return z;
    }

    @Override
    public final void t() {
        yp6 yp6Var;
        ((p60) ((sc3) this.f1).r).d();
        if (Build.VERSION.SDK_INT >= 35 && (yp6Var = this.g1) != null) {
            yp6Var.b();
        }
    }

    @Override
    public final void u0() {
        int i;
        try {
            ((sc3) this.f1).t();
            long j = this.S0.h;
            if (j != -9223372036854775807L) {
                this.u1 = j;
            }
        } catch (z50 e) {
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
        a60 a60Var = this.f1;
        this.q1 = false;
        this.r1 = false;
        this.u1 = -9223372036854775807L;
        try {
            this.A0 = false;
            v0();
            t0();
            eu2.D(this.a0, null);
            this.a0 = null;
        } finally {
            if (this.p1) {
                this.p1 = false;
                ((sc3) a60Var).w();
            }
        }
    }

    @Override
    public final void w() {
        ((sc3) this.f1).r();
        this.t1 = true;
    }

    @Override
    public final void x() {
        M0();
        this.t1 = false;
        ((sc3) this.f1).q();
        this.r1 = false;
        this.v1 = -9223372036854775807L;
        this.w1 = false;
    }

    @Override
    public final ju6 h() {
        return this;
    }
}
