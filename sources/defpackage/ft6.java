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
public class ft6 extends lt6 implements ct6 {
    public final Context d1;
    public final v37 e1;
    public final a60 f1;
    public final dp6 g1;
    public final AtomicBoolean h1;
    public int i1;
    public boolean j1;
    public boolean k1;
    public dt4 l1;
    public dt4 m1;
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

    public ft6(Context context, dt6 dt6Var, Handler handler, y94 y94Var, a60 a60Var) {
        super(context.getApplicationContext(), 1, dt6Var);
        dp6 dp6Var;
        if (Build.VERSION.SDK_INT >= 35) {
            dp6Var = new dp6();
        } else {
            dp6Var = null;
        }
        this.d1 = context.getApplicationContext();
        this.f1 = a60Var;
        this.g1 = dp6Var;
        this.s1 = -1000;
        this.e1 = new v37(handler, y94Var);
        this.h1 = new AtomicBoolean();
        this.u1 = -9223372036854775807L;
        this.v1 = -9223372036854775807L;
        this.w1 = false;
    }

    public static oh9 L0(dt4 dt4Var, boolean z, a60 a60Var) {
        it6 it6Var;
        if (dt4Var.t == null) {
            xr4 xr4Var = dv5.b;
            return oh9.e;
        }
        if (((rc3) a60Var).j(dt4Var) != 0) {
            List e = rt6.e("audio/raw", false, false);
            if (e.isEmpty()) {
                it6Var = null;
            } else {
                it6Var = (it6) e.get(0);
            }
            if (it6Var != null) {
                return dv5.u(it6Var);
            }
        }
        return rt6.g(dt4Var, z, false);
    }

    @Override
    public final boolean E0(dt4 dt4Var) {
        vi9 vi9Var = this.d;
        vi9Var.getClass();
        if (vi9Var.a != 0) {
            int J0 = J0(dt4Var);
            if ((J0 & 512) != 0) {
                vi9 vi9Var2 = this.d;
                vi9Var2.getClass();
                if (vi9Var2.a == 2 || (J0 & 1024) != 0 || (dt4Var.R == 0 && dt4Var.S == 0)) {
                    return true;
                }
            }
        }
        if (((rc3) this.f1).j(dt4Var) != 0) {
            return true;
        }
        return false;
    }

    @Override
    public final int F0(defpackage.dt4 r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ft6.F0(dt4):int");
    }

    public final int J0(dt4 dt4Var) {
        m20 a;
        int i;
        rc3 rc3Var = (rc3) this.f1;
        if (rc3Var.a0) {
            a = m20.d;
        } else {
            q20 b = ((p60) rc3Var.r).b(rc3Var.i(dt4Var));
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

    public final int K0(it6 it6Var, dt4 dt4Var) {
        if ("OMX.google.raw.decoder".equals(it6Var.a) && Build.VERSION.SDK_INT == 23 && !t7f.T(this.d1)) {
            return -1;
        }
        return dt4Var.u;
    }

    @Override
    public ac3 M(it6 it6Var, dt4 dt4Var, dt4 dt4Var2, boolean z) {
        byte b;
        ac3 b2 = it6Var.b(dt4Var, dt4Var2);
        int i = b2.e;
        if (this.a0 == null && E0(dt4Var2)) {
            i |= 32768;
        }
        if (K0(it6Var, dt4Var2) > this.i1) {
            i |= 64;
        }
        int i2 = i;
        String str = it6Var.a;
        if (i2 != 0) {
            b = 0;
        } else {
            b = b2.d;
        }
        return new ac3(str, dt4Var, dt4Var2, b, i2);
    }

    public final void M0() {
        l();
        long h = ((rc3) this.f1).h();
        if (h != Long.MIN_VALUE) {
            if (!this.o1) {
                h = Math.max(this.n1, h);
            }
            this.n1 = h;
            this.o1 = false;
        }
    }

    @Override
    public final ArrayList W(dt4 dt4Var, boolean z) {
        oh9 L0 = L0(dt4Var, z, this.f1);
        HashMap hashMap = rt6.a;
        ArrayList arrayList = new ArrayList(L0);
        Collections.sort(arrayList, new a11(new mt6(this.d1, dt4Var, (byte) 0), (byte) 7));
        return arrayList;
    }

    @Override
    public final long X(long j, long j2, boolean z) {
        boolean z2;
        float f;
        rc3 rc3Var = (rc3) this.f1;
        if (rc3Var.n() && this.u1 != -9223372036854775807L) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!this.t1) {
            if (z2 || this.N0) {
                return 1000000L;
            }
        } else {
            long g = rc3Var.g();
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
    public final defpackage.qq Z(defpackage.it6 r17, defpackage.dt4 r18, android.media.MediaCrypto r19, float r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ft6.Z(it6, dt4, android.media.MediaCrypto, float):qq");
    }

    @Override
    public final void a0(wb3 wb3Var) {
        dt4 dt4Var;
        ij2 ij2Var;
        if (Build.VERSION.SDK_INT >= 29 && (dt4Var = wb3Var.a) != null && Objects.equals(dt4Var.t, "audio/opus") && this.A0) {
            ByteBuffer byteBuffer = wb3Var.f;
            byteBuffer.getClass();
            dt4 dt4Var2 = wb3Var.a;
            dt4Var2.getClass();
            int i = dt4Var2.R;
            if (byteBuffer.remaining() == 8) {
                int i2 = (int) ((byteBuffer.order(ByteOrder.LITTLE_ENDIAN).getLong() * 48000) / 1000000000);
                rc3 rc3Var = (rc3) this.f1;
                n60 n60Var = rc3Var.t;
                if (n60Var != null && n60Var.c() && (ij2Var = rc3Var.p) != null && ((t20) ij2Var.e).k) {
                    rc3Var.t.d(i, i2);
                }
            }
        }
    }

    @Override
    public final void c(zn8 zn8Var) {
        ((rc3) this.f1).C(zn8Var);
    }

    @Override
    public final void d(int i, Object obj) {
        zn8 zn8Var;
        dp6 dp6Var;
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
                                        ((rc3) a60Var).y((u20) obj);
                                        return;
                                    }
                                    obj.getClass();
                                    int intValue = ((Integer) obj).intValue();
                                    rc3 rc3Var = (rc3) a60Var;
                                    if (intValue == 0 || intValue == -1) {
                                        intValue = -1;
                                    }
                                    if (rc3Var.X != intValue) {
                                        rc3Var.X = intValue;
                                        rc3Var.v();
                                        return;
                                    }
                                    return;
                                }
                                obj.getClass();
                                int intValue2 = ((Integer) obj).intValue();
                                ((rc3) a60Var).z(intValue2);
                                if (Build.VERSION.SDK_INT >= 35 && (dp6Var = this.g1) != null) {
                                    dp6Var.d(intValue2);
                                    return;
                                }
                                return;
                            }
                            obj.getClass();
                            rc3 rc3Var2 = (rc3) a60Var;
                            rc3Var2.y = ((Boolean) obj).booleanValue();
                            if (rc3Var2.E()) {
                                zn8Var = zn8.d;
                            } else {
                                zn8Var = rc3Var2.x;
                            }
                            qc3 qc3Var = new qc3(zn8Var, -9223372036854775807L, -9223372036854775807L);
                            if (rc3Var2.p()) {
                                rc3Var2.v = qc3Var;
                                return;
                            } else {
                                rc3Var2.w = qc3Var;
                                return;
                            }
                        }
                        obj.getClass();
                        this.s1 = ((Integer) obj).intValue();
                        et6 et6Var = this.f0;
                        if (et6Var != null && Build.VERSION.SDK_INT >= 35) {
                            Bundle bundle = new Bundle();
                            bundle.putInt("importance", Math.max(0, -this.s1));
                            et6Var.setParameters(bundle);
                            return;
                        }
                        return;
                    }
                    AudioDeviceInfo audioDeviceInfo = (AudioDeviceInfo) obj;
                    rc3 rc3Var3 = (rc3) a60Var;
                    rc3Var3.W = audioDeviceInfo;
                    n60 n60Var = rc3Var3.t;
                    if (n60Var != null) {
                        n60Var.a.setPreferredDevice(audioDeviceInfo);
                        return;
                    }
                    return;
                }
                xc0 xc0Var = (xc0) obj;
                xc0Var.getClass();
                ((rc3) a60Var).A(xc0Var);
                return;
            }
            n10 n10Var = (n10) obj;
            n10Var.getClass();
            rc3 rc3Var4 = (rc3) a60Var;
            if (!rc3Var4.u.equals(n10Var)) {
                rc3Var4.u = n10Var;
                if (!rc3Var4.Y) {
                    rc3Var4.v();
                    return;
                }
                return;
            }
            return;
        }
        obj.getClass();
        float floatValue = ((Float) obj).floatValue();
        rc3 rc3Var5 = (rc3) a60Var;
        if (rc3Var5.K != floatValue) {
            rc3Var5.K = floatValue;
            if (rc3Var5.p()) {
                rc3Var5.t.a.setVolume(rc3Var5.K);
            }
        }
    }

    @Override
    public final void g0(Exception exc) {
        cdg.e("MediaCodecAudioRenderer", "Audio codec error", exc);
        v37 v37Var = this.e1;
        Handler handler = (Handler) v37Var.b;
        if (handler != null) {
            handler.post(new l50(v37Var, exc, (byte) 0));
        }
    }

    @Override
    public final void h0(long j, long j2, String str) {
        v37 v37Var = this.e1;
        Handler handler = (Handler) v37Var.b;
        if (handler != null) {
            handler.post(new p50(v37Var, str, j, j2, (byte) 0));
        }
    }

    @Override
    public final String i() {
        return "MediaCodecAudioRenderer";
    }

    @Override
    public final void i0(jm2 jm2Var) {
        v37 v37Var = this.e1;
        Handler handler = (Handler) v37Var.b;
        if (handler != null) {
            handler.post(new j20(v37Var, jm2Var, (byte) 4));
        }
    }

    @Override
    public final zn8 j() {
        return ((rc3) this.f1).x;
    }

    @Override
    public final void j0(String str) {
        v37 v37Var = this.e1;
        Handler handler = (Handler) v37Var.b;
        if (handler != null) {
            handler.post(new j20(v37Var, str, (byte) 3));
        }
    }

    @Override
    public final ac3 k0(dy3 dy3Var) {
        dt4 dt4Var = (dt4) dy3Var.c;
        dt4Var.getClass();
        this.l1 = dt4Var;
        ac3 k0 = super.k0(dy3Var);
        v37 v37Var = this.e1;
        Handler handler = (Handler) v37Var.b;
        if (handler != null) {
            handler.post(new jy6(v37Var, dt4Var, k0, (byte) 12));
        }
        return k0;
    }

    @Override
    public final boolean l() {
        if (this.N0) {
            rc3 rc3Var = (rc3) this.f1;
            if (rc3Var.p()) {
                if (rc3Var.O && !rc3Var.n()) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    @Override
    public final void l0(dt4 dt4Var, MediaFormat mediaFormat) {
        int i;
        boolean z;
        int integer;
        dt4 dt4Var2 = this.m1;
        boolean z2 = true;
        av5 av5Var = null;
        if (dt4Var2 != null) {
            dt4Var = dt4Var2;
        } else if (this.f0 != null) {
            mediaFormat.getClass();
            String str = dt4Var.t;
            int i2 = dt4Var.N;
            if ("audio/raw".equals(str)) {
                i = dt4Var.Q;
            } else if (Build.VERSION.SDK_INT >= 24 && mediaFormat.containsKey("pcm-encoding")) {
                i = mediaFormat.getInteger("pcm-encoding");
            } else if (mediaFormat.containsKey("v-bits-per-sample")) {
                i = t7f.H(mediaFormat.getInteger("v-bits-per-sample"), ByteOrder.LITTLE_ENDIAN);
            } else {
                i = 2;
            }
            int integer2 = mediaFormat.getInteger("channel-count");
            int i3 = dt4Var.O;
            if (i3 == -1 || i2 != integer2) {
                i3 = -1;
            }
            if (mediaFormat.containsKey("channel-mask") && (integer = mediaFormat.getInteger("channel-mask")) != 0 && Integer.bitCount(integer) == integer2) {
                i3 = integer;
            }
            ct4 ct4Var = new ct4();
            ct4Var.s = sm7.n("audio/raw");
            ct4Var.P = i;
            ct4Var.Q = dt4Var.R;
            ct4Var.R = dt4Var.S;
            ct4Var.l = dt4Var.m;
            ct4Var.a = dt4Var.a;
            ct4Var.b = dt4Var.b;
            ct4Var.c = dv5.q(dt4Var.c);
            ct4Var.d = dt4Var.d;
            ct4Var.e = dt4Var.e;
            ct4Var.f = dt4Var.f;
            ct4Var.M = integer2;
            ct4Var.N = i3;
            ct4Var.O = mediaFormat.getInteger("sample-rate");
            dt4Var = new dt4(ct4Var);
            boolean z3 = this.j1;
            int i4 = dt4Var.N;
            if (z3 && i4 == 6 && i2 < 6) {
                if (i2 >= 0) {
                    z = true;
                } else {
                    z = false;
                }
                evh.c(i2, "Invalid initialCapacity: %s", z);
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
                            yl7.j("cannot store more than MAX_VALUE elements");
                            return;
                        }
                    }
                    int[] iArr2 = iArr;
                    iArr[i6] = i5;
                    i5++;
                    i6 = i7;
                    iArr = iArr2;
                }
                av5Var = i6 == 0 ? av5.c : new av5(iArr, i6);
            } else if (this.k1) {
                if (i4 != 3) {
                    if (i4 != 5) {
                        if (i4 != 6) {
                            if (i4 != 7) {
                                if (i4 != 8) {
                                    av5 av5Var2 = slf.a;
                                } else {
                                    av5Var = slf.e;
                                }
                            } else {
                                av5Var = slf.d;
                            }
                        } else {
                            av5Var = slf.c;
                        }
                    } else {
                        av5Var = slf.b;
                    }
                } else {
                    av5Var = slf.a;
                }
            }
        }
        try {
            int i9 = Build.VERSION.SDK_INT;
            a60 a60Var = this.f1;
            if (i9 >= 29) {
                if (this.A0) {
                    vi9 vi9Var = this.d;
                    vi9Var.getClass();
                    if (vi9Var.a != 0) {
                        vi9 vi9Var2 = this.d;
                        vi9Var2.getClass();
                        byte b = vi9Var2.a;
                        rc3 rc3Var = (rc3) a60Var;
                        if (i9 < 29) {
                            z2 = false;
                        }
                        evh.q(z2);
                        rc3Var.i = b;
                    }
                }
                rc3 rc3Var2 = (rc3) a60Var;
                if (i9 < 29) {
                    z2 = false;
                }
                evh.q(z2);
                rc3Var2.i = (byte) 0;
            }
            fha fhaVar = new fha(dt4Var);
            fhaVar.c = av5Var;
            fhaVar.d = this.J;
            fhaVar.e = this.K;
            ((rc3) a60Var).c(fhaVar.g());
            G0(this.g0);
        } catch (v50 e) {
            throw e(e, e.a, false, 5001);
        }
    }

    @Override
    public final boolean m() {
        if (((rc3) this.f1).n()) {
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
        ((rc3) this.f1).J = j;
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
        ((rc3) this.f1).G = true;
    }

    @Override
    public final void p() {
        v37 v37Var = this.e1;
        this.p1 = true;
        this.l1 = null;
        this.u1 = -9223372036854775807L;
        this.r1 = false;
        try {
            ((rc3) this.f1).f();
            super.p();
        } finally {
            v37Var.u(this.R0);
        }
    }

    @Override
    public final void q(boolean z, boolean z2) {
        ?? obj = new Object();
        this.R0 = obj;
        v37 v37Var = this.e1;
        Handler handler = (Handler) v37Var.b;
        if (handler != null) {
            handler.post(new m50(v37Var, obj, (byte) 1));
        }
        vi9 vi9Var = this.d;
        vi9Var.getClass();
        boolean z3 = vi9Var.b;
        a60 a60Var = this.f1;
        if (z3) {
            rc3 rc3Var = (rc3) a60Var;
            evh.q(rc3Var.S);
            if (!rc3Var.Y) {
                rc3Var.Y = true;
                rc3Var.v();
            }
        } else {
            rc3 rc3Var2 = (rc3) a60Var;
            if (rc3Var2.Y) {
                rc3Var2.Y = false;
                rc3Var2.v();
            }
        }
        uo8 uo8Var = this.f;
        uo8Var.getClass();
        rc3 rc3Var3 = (rc3) a60Var;
        rc3Var3.m = uo8Var;
        apb apbVar = this.h;
        apbVar.getClass();
        ((p60) rc3Var3.r).f = apbVar;
        rc3Var3.n = new yd3(this, (byte) 27);
    }

    @Override
    public final void r(long j, boolean z, boolean z2) {
        super.r(j, z, z2);
        ((rc3) this.f1).f();
        this.n1 = j;
        this.u1 = -9223372036854775807L;
        this.v1 = -9223372036854775807L;
        this.w1 = false;
        this.q1 = false;
        this.r1 = false;
        this.o1 = true;
    }

    @Override
    public final boolean r0(long j, long j2, et6 et6Var, ByteBuffer byteBuffer, int i, int i2, int i3, long j3, boolean z, boolean z2, dt4 dt4Var) {
        ft6 ft6Var;
        int i4;
        int i5;
        byteBuffer.getClass();
        this.u1 = -9223372036854775807L;
        if (this.m1 != null && (i2 & 2) != 0) {
            et6Var.getClass();
            et6Var.f(i);
            return true;
        } else if (z) {
            if (et6Var != null) {
                et6Var.f(i);
            }
            this.R0.f += i3;
            ((rc3) this.f1).G = true;
            return true;
        } else {
            try {
                try {
                    ft6Var = this;
                } catch (RuntimeException e) {
                    throw e;
                } catch (Exception e2) {
                    t6a.q(e2);
                    return false;
                }
            } catch (w50 e3) {
                e = e3;
                ft6Var = this;
            } catch (z50 e4) {
                e = e4;
                ft6Var = this;
            }
            try {
                xg xgVar = new xg(ft6Var, byteBuffer, j3, i3);
                if (et6Var != null) {
                    et6Var.l(xgVar);
                } else {
                    xgVar.run();
                }
                if (ft6Var.h1.get()) {
                    if (et6Var != null) {
                        et6Var.f(i);
                    }
                    ft6Var.R0.e += i3;
                    return true;
                }
                ft6Var.u1 = j3;
                return false;
            } catch (w50 e5) {
                e = e5;
                w50 w50Var = e;
                dt4 dt4Var2 = ft6Var.l1;
                if (ft6Var.A0) {
                    vi9 vi9Var = ft6Var.d;
                    vi9Var.getClass();
                    if (vi9Var.a != 0) {
                        i5 = 5004;
                        throw ft6Var.e(w50Var, dt4Var2, w50Var.a, i5);
                    }
                }
                i5 = 5001;
                throw ft6Var.e(w50Var, dt4Var2, w50Var.a, i5);
            } catch (z50 e6) {
                e = e6;
                z50 z50Var = e;
                if (ft6Var.A0) {
                    vi9 vi9Var2 = ft6Var.d;
                    vi9Var2.getClass();
                    if (vi9Var2.a != 0) {
                        i4 = 5003;
                        throw ft6Var.e(z50Var, dt4Var, z50Var.b, i4);
                    }
                }
                i4 = 5002;
                throw ft6Var.e(z50Var, dt4Var, z50Var.b, i4);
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
        dp6 dp6Var;
        ((p60) ((rc3) this.f1).r).d();
        if (Build.VERSION.SDK_INT >= 35 && (dp6Var = this.g1) != null) {
            dp6Var.b();
        }
    }

    @Override
    public final void u0() {
        int i;
        try {
            ((rc3) this.f1).t();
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
            du2.D(this.a0, null);
            this.a0 = null;
        } finally {
            if (this.p1) {
                this.p1 = false;
                ((rc3) a60Var).w();
            }
        }
    }

    @Override
    public final void w() {
        ((rc3) this.f1).r();
        this.t1 = true;
    }

    @Override
    public final void x() {
        M0();
        this.t1 = false;
        ((rc3) this.f1).q();
        this.r1 = false;
        this.v1 = -9223372036854775807L;
        this.w1 = false;
    }

    @Override
    public final ct6 h() {
        return this;
    }
}
