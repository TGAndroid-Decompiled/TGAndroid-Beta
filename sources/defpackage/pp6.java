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
public class pp6 extends vp6 implements mp6 {
    public final Context a1;
    public final ni2 b1;
    public final h40 c1;
    public final ll6 d1;
    public final AtomicBoolean e1;
    public int f1;
    public boolean g1;
    public boolean h1;
    public jq4 i1;
    public jq4 j1;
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

    public pp6(Context context, np6 np6Var, Handler handler, t74 t74Var, h40 h40Var) {
        super(context.getApplicationContext(), 1, np6Var);
        ll6 ll6Var;
        if (Build.VERSION.SDK_INT >= 35) {
            ll6Var = new ll6();
        } else {
            ll6Var = null;
        }
        this.a1 = context.getApplicationContext();
        this.c1 = h40Var;
        this.d1 = ll6Var;
        this.p1 = -1000;
        this.b1 = new ni2(handler, t74Var);
        this.e1 = new AtomicBoolean();
        this.r1 = -9223372036854775807L;
        this.s1 = -9223372036854775807L;
        this.t1 = false;
    }

    public static de9 L0(jq4 jq4Var, boolean z, h40 h40Var) {
        sp6 sp6Var;
        if (jq4Var.t == null) {
            mr5 mr5Var = or5.b;
            return de9.e;
        }
        if (((pb3) h40Var).j(jq4Var) != 0) {
            List e = bq6.e("audio/raw", false, false);
            if (e.isEmpty()) {
                sp6Var = null;
            } else {
                sp6Var = (sp6) e.get(0);
            }
            if (sp6Var != null) {
                return or5.u(sp6Var);
            }
        }
        return bq6.g(jq4Var, z, false);
    }

    @Override
    public final boolean E0(jq4 jq4Var) {
        kf9 kf9Var = this.d;
        kf9Var.getClass();
        if (kf9Var.a != 0) {
            int J0 = J0(jq4Var);
            if ((J0 & 512) != 0) {
                kf9 kf9Var2 = this.d;
                kf9Var2.getClass();
                if (kf9Var2.a == 2 || (J0 & 1024) != 0 || (jq4Var.R == 0 && jq4Var.S == 0)) {
                    return true;
                }
            }
        }
        if (((pb3) this.c1).j(jq4Var) != 0) {
            return true;
        }
        return false;
    }

    @Override
    public final int F0(defpackage.jq4 r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pp6.F0(jq4):int");
    }

    public final int J0(jq4 jq4Var) {
        v00 a;
        int i;
        pb3 pb3Var = (pb3) this.c1;
        if (pb3Var.a0) {
            a = v00.d;
        } else {
            z00 b = ((w40) pb3Var.r).b(pb3Var.i(jq4Var));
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

    public final int K0(sp6 sp6Var, jq4 jq4Var) {
        if ("OMX.google.raw.decoder".equals(sp6Var.a) && Build.VERSION.SDK_INT == 23 && !mhc.Q(this.a1)) {
            return -1;
        }
        return jq4Var.u;
    }

    @Override
    public cb3 M(sp6 sp6Var, jq4 jq4Var, jq4 jq4Var2, boolean z) {
        byte b;
        cb3 b2 = sp6Var.b(jq4Var, jq4Var2);
        int i = b2.e;
        if (this.X == null && E0(jq4Var2)) {
            i |= 32768;
        }
        if (K0(sp6Var, jq4Var2) > this.f1) {
            i |= 64;
        }
        int i2 = i;
        String str = sp6Var.a;
        if (i2 != 0) {
            b = 0;
        } else {
            b = b2.d;
        }
        return new cb3(str, jq4Var, jq4Var2, b, i2);
    }

    public final void M0() {
        n();
        long h = ((pb3) this.c1).h();
        if (h != Long.MIN_VALUE) {
            if (!this.l1) {
                h = Math.max(this.k1, h);
            }
            this.k1 = h;
            this.l1 = false;
        }
    }

    @Override
    public final ArrayList W(jq4 jq4Var, boolean z) {
        de9 L0 = L0(jq4Var, z, this.c1);
        HashMap hashMap = bq6.a;
        ArrayList arrayList = new ArrayList(L0);
        Collections.sort(arrayList, new vz0(new wp6(this.a1, jq4Var, (byte) 0), (byte) 5));
        return arrayList;
    }

    @Override
    public final long X(long j, long j2, boolean z) {
        boolean z2;
        float f;
        pb3 pb3Var = (pb3) this.c1;
        if (pb3Var.n() && this.r1 != -9223372036854775807L) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!this.q1) {
            if (z2 || this.K0) {
                return 1000000L;
            }
        } else {
            long g = pb3Var.g();
            if (this.o1 && z2 && g != -9223372036854775807L) {
                float min = (float) Math.min(g, this.r1 - j);
                if (i() != null) {
                    f = i().a;
                } else {
                    f = 1.0f;
                }
                return Math.max(10000L, (min / f) / 2.0f);
            }
        }
        return 10000L;
    }

    @Override
    public final defpackage.dp Z(defpackage.sp6 r17, defpackage.jq4 r18, android.media.MediaCrypto r19, float r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pp6.Z(sp6, jq4, android.media.MediaCrypto, float):dp");
    }

    @Override
    public final void a0(ya3 ya3Var) {
        jq4 jq4Var;
        qi2 qi2Var;
        if (Build.VERSION.SDK_INT >= 29 && (jq4Var = ya3Var.a) != null && Objects.equals(jq4Var.t, "audio/opus") && this.x0) {
            ByteBuffer byteBuffer = ya3Var.f;
            byteBuffer.getClass();
            jq4 jq4Var2 = ya3Var.a;
            jq4Var2.getClass();
            int i = jq4Var2.R;
            if (byteBuffer.remaining() == 8) {
                int i2 = (int) ((byteBuffer.order(ByteOrder.LITTLE_ENDIAN).getLong() * 48000) / 1000000000);
                pb3 pb3Var = (pb3) this.c1;
                u40 u40Var = pb3Var.t;
                if (u40Var != null && u40Var.c() && (qi2Var = pb3Var.p) != null && ((c10) qi2Var.e).k) {
                    pb3Var.t.d(i, i2);
                }
            }
        }
    }

    @Override
    public final void c(ek8 ek8Var) {
        ((pb3) this.c1).C(ek8Var);
    }

    @Override
    public final void d(int i, Object obj) {
        ek8 ek8Var;
        ll6 ll6Var;
        h40 h40Var = this.c1;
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
                                        ((pb3) h40Var).y((d10) obj);
                                        return;
                                    }
                                    obj.getClass();
                                    int intValue = ((Integer) obj).intValue();
                                    pb3 pb3Var = (pb3) h40Var;
                                    if (intValue == 0 || intValue == -1) {
                                        intValue = -1;
                                    }
                                    if (pb3Var.X != intValue) {
                                        pb3Var.X = intValue;
                                        pb3Var.v();
                                        return;
                                    }
                                    return;
                                }
                                obj.getClass();
                                int intValue2 = ((Integer) obj).intValue();
                                ((pb3) h40Var).z(intValue2);
                                if (Build.VERSION.SDK_INT >= 35 && (ll6Var = this.d1) != null) {
                                    ll6Var.d(intValue2);
                                    return;
                                }
                                return;
                            }
                            obj.getClass();
                            pb3 pb3Var2 = (pb3) h40Var;
                            pb3Var2.y = ((Boolean) obj).booleanValue();
                            if (pb3Var2.E()) {
                                ek8Var = ek8.d;
                            } else {
                                ek8Var = pb3Var2.x;
                            }
                            ob3 ob3Var = new ob3(ek8Var, -9223372036854775807L, -9223372036854775807L);
                            if (pb3Var2.p()) {
                                pb3Var2.v = ob3Var;
                                return;
                            } else {
                                pb3Var2.w = ob3Var;
                                return;
                            }
                        }
                        obj.getClass();
                        this.p1 = ((Integer) obj).intValue();
                        op6 op6Var = this.c0;
                        if (op6Var != null && Build.VERSION.SDK_INT >= 35) {
                            Bundle bundle = new Bundle();
                            bundle.putInt("importance", Math.max(0, -this.p1));
                            op6Var.setParameters(bundle);
                            return;
                        }
                        return;
                    }
                    AudioDeviceInfo audioDeviceInfo = (AudioDeviceInfo) obj;
                    pb3 pb3Var3 = (pb3) h40Var;
                    pb3Var3.W = audioDeviceInfo;
                    u40 u40Var = pb3Var3.t;
                    if (u40Var != null) {
                        u40Var.a.setPreferredDevice(audioDeviceInfo);
                        return;
                    }
                    return;
                }
                fb0 fb0Var = (fb0) obj;
                fb0Var.getClass();
                ((pb3) h40Var).A(fb0Var);
                return;
            }
            a00 a00Var = (a00) obj;
            a00Var.getClass();
            pb3 pb3Var4 = (pb3) h40Var;
            if (!pb3Var4.u.equals(a00Var)) {
                pb3Var4.u = a00Var;
                if (!pb3Var4.Y) {
                    pb3Var4.v();
                    return;
                }
                return;
            }
            return;
        }
        obj.getClass();
        float floatValue = ((Float) obj).floatValue();
        pb3 pb3Var5 = (pb3) h40Var;
        if (pb3Var5.K != floatValue) {
            pb3Var5.K = floatValue;
            if (pb3Var5.p()) {
                pb3Var5.t.a.setVolume(pb3Var5.K);
            }
        }
    }

    @Override
    public final void g0(Exception exc) {
        bld.d("MediaCodecAudioRenderer", "Audio codec error", exc);
        ni2 ni2Var = this.b1;
        Handler handler = (Handler) ni2Var.b;
        if (handler != null) {
            handler.post(new t30(ni2Var, exc, (byte) 0));
        }
    }

    @Override
    public final void h0(long j, long j2, String str) {
        ni2 ni2Var = this.b1;
        Handler handler = (Handler) ni2Var.b;
        if (handler != null) {
            handler.post(new x30(ni2Var, str, j, j2, (byte) 0));
        }
    }

    @Override
    public final ek8 i() {
        return ((pb3) this.c1).x;
    }

    @Override
    public final void i0(sl2 sl2Var) {
        ni2 ni2Var = this.b1;
        Handler handler = (Handler) ni2Var.b;
        if (handler != null) {
            handler.post(new j30(ni2Var, sl2Var, (byte) 2));
        }
    }

    @Override
    public final long j() {
        if (this.n == 2) {
            M0();
        }
        return this.k1;
    }

    @Override
    public final void j0(String str) {
        ni2 ni2Var = this.b1;
        Handler handler = (Handler) ni2Var.b;
        if (handler != null) {
            handler.post(new j30(ni2Var, str, (byte) 1));
        }
    }

    @Override
    public final boolean k() {
        boolean z = this.n1;
        this.n1 = false;
        return z;
    }

    @Override
    public final cb3 k0(jl4 jl4Var) {
        jq4 jq4Var = (jq4) jl4Var.c;
        jq4Var.getClass();
        this.i1 = jq4Var;
        cb3 k0 = super.k0(jl4Var);
        ni2 ni2Var = this.b1;
        Handler handler = (Handler) ni2Var.b;
        if (handler != null) {
            handler.post(new gv6(ni2Var, jq4Var, k0, (byte) 13));
        }
        return k0;
    }

    @Override
    public final String l() {
        return "MediaCodecAudioRenderer";
    }

    @Override
    public final void l0(jq4 jq4Var, MediaFormat mediaFormat) {
        int i;
        boolean z;
        int integer;
        jq4 jq4Var2 = this.j1;
        boolean z2 = true;
        kr5 kr5Var = null;
        if (jq4Var2 != null) {
            jq4Var = jq4Var2;
        } else if (this.c0 != null) {
            mediaFormat.getClass();
            String str = jq4Var.t;
            int i2 = jq4Var.N;
            if ("audio/raw".equals(str)) {
                i = jq4Var.Q;
            } else if (Build.VERSION.SDK_INT >= 24 && mediaFormat.containsKey("pcm-encoding")) {
                i = mediaFormat.getInteger("pcm-encoding");
            } else if (mediaFormat.containsKey("v-bits-per-sample")) {
                i = mhc.F(mediaFormat.getInteger("v-bits-per-sample"), ByteOrder.LITTLE_ENDIAN);
            } else {
                i = 2;
            }
            int integer2 = mediaFormat.getInteger("channel-count");
            int i3 = jq4Var.O;
            if (i3 == -1 || i2 != integer2) {
                i3 = -1;
            }
            if (mediaFormat.containsKey("channel-mask") && (integer = mediaFormat.getInteger("channel-mask")) != 0 && Integer.bitCount(integer) == integer2) {
                i3 = integer;
            }
            iq4 iq4Var = new iq4();
            iq4Var.s = pj7.n("audio/raw");
            iq4Var.P = i;
            iq4Var.Q = jq4Var.R;
            iq4Var.R = jq4Var.S;
            iq4Var.l = jq4Var.m;
            iq4Var.a = jq4Var.a;
            iq4Var.b = jq4Var.b;
            iq4Var.c = or5.q(jq4Var.c);
            iq4Var.d = jq4Var.d;
            iq4Var.e = jq4Var.e;
            iq4Var.f = jq4Var.f;
            iq4Var.M = integer2;
            iq4Var.N = i3;
            iq4Var.O = mediaFormat.getInteger("sample-rate");
            jq4Var = new jq4(iq4Var);
            boolean z3 = this.g1;
            int i4 = jq4Var.N;
            if (z3 && i4 == 6 && i2 < 6) {
                if (i2 >= 0) {
                    z = true;
                } else {
                    z = false;
                }
                y1f.c(i2, "Invalid initialCapacity: %s", z);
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
                            h27.c("cannot store more than MAX_VALUE elements");
                            return;
                        }
                    }
                    int[] iArr2 = iArr;
                    iArr[i6] = i5;
                    i5++;
                    i6 = i7;
                    iArr = iArr2;
                }
                kr5Var = i6 == 0 ? kr5.c : new kr5(iArr, i6);
            } else if (this.h1) {
                if (i4 != 3) {
                    if (i4 != 5) {
                        if (i4 != 6) {
                            if (i4 != 7) {
                                if (i4 != 8) {
                                    kr5 kr5Var2 = vtc.a;
                                } else {
                                    kr5Var = vtc.e;
                                }
                            } else {
                                kr5Var = vtc.d;
                            }
                        } else {
                            kr5Var = vtc.c;
                        }
                    } else {
                        kr5Var = vtc.b;
                    }
                } else {
                    kr5Var = vtc.a;
                }
            }
        }
        try {
            int i9 = Build.VERSION.SDK_INT;
            h40 h40Var = this.c1;
            if (i9 >= 29) {
                if (this.x0) {
                    kf9 kf9Var = this.d;
                    kf9Var.getClass();
                    if (kf9Var.a != 0) {
                        kf9 kf9Var2 = this.d;
                        kf9Var2.getClass();
                        byte b = kf9Var2.a;
                        pb3 pb3Var = (pb3) h40Var;
                        if (i9 < 29) {
                            z2 = false;
                        }
                        y1f.p(z2);
                        pb3Var.i = b;
                    }
                }
                pb3 pb3Var2 = (pb3) h40Var;
                if (i9 < 29) {
                    z2 = false;
                }
                y1f.p(z2);
                pb3Var2.i = (byte) 0;
            }
            sda sdaVar = new sda(jq4Var);
            sdaVar.b = kr5Var;
            sdaVar.c = this.G;
            sdaVar.d = this.H;
            ((pb3) h40Var).c(sdaVar.h());
            G0(this.d0);
        } catch (c40 e) {
            throw e(e, e.a, false, 5001);
        }
    }

    @Override
    public final void m0(long j) {
        ((pb3) this.c1).J = j;
    }

    @Override
    public final boolean n() {
        if (this.K0) {
            pb3 pb3Var = (pb3) this.c1;
            if (pb3Var.p()) {
                if (pb3Var.O && !pb3Var.n()) {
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
        if (((pb3) this.c1).n()) {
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
        ((pb3) this.c1).G = true;
    }

    @Override
    public final void q() {
        ni2 ni2Var = this.b1;
        this.m1 = true;
        this.i1 = null;
        this.r1 = -9223372036854775807L;
        this.o1 = false;
        try {
            ((pb3) this.c1).f();
            super.q();
        } finally {
            ni2Var.k(this.O0);
        }
    }

    @Override
    public final void r(boolean z, boolean z2) {
        ?? obj = new Object();
        this.O0 = obj;
        ni2 ni2Var = this.b1;
        Handler handler = (Handler) ni2Var.b;
        if (handler != null) {
            handler.post(new u30(ni2Var, obj, (byte) 1));
        }
        kf9 kf9Var = this.d;
        kf9Var.getClass();
        boolean z3 = kf9Var.b;
        h40 h40Var = this.c1;
        if (z3) {
            pb3 pb3Var = (pb3) h40Var;
            y1f.p(pb3Var.S);
            if (!pb3Var.Y) {
                pb3Var.Y = true;
                pb3Var.v();
            }
        } else {
            pb3 pb3Var2 = (pb3) h40Var;
            if (pb3Var2.Y) {
                pb3Var2.Y = false;
                pb3Var2.v();
            }
        }
        yk8 yk8Var = this.f;
        yk8Var.getClass();
        pb3 pb3Var3 = (pb3) h40Var;
        pb3Var3.m = yk8Var;
        ylb ylbVar = this.h;
        ylbVar.getClass();
        ((w40) pb3Var3.r).f = ylbVar;
        pb3Var3.n = new li4(this, (byte) 15);
    }

    @Override
    public final boolean r0(long j, long j2, op6 op6Var, ByteBuffer byteBuffer, int i, int i2, int i3, long j3, boolean z, boolean z2, jq4 jq4Var) {
        pp6 pp6Var;
        int i4;
        int i5;
        byteBuffer.getClass();
        this.r1 = -9223372036854775807L;
        if (this.j1 != null && (i2 & 2) != 0) {
            op6Var.getClass();
            op6Var.c(i);
            return true;
        } else if (z) {
            if (op6Var != null) {
                op6Var.c(i);
            }
            this.O0.f += i3;
            ((pb3) this.c1).G = true;
            return true;
        } else {
            try {
                try {
                    pp6Var = this;
                    try {
                        ef efVar = new ef(pp6Var, byteBuffer, j3, i3);
                        if (op6Var != null) {
                            op6Var.h(efVar);
                        } else {
                            efVar.run();
                        }
                        if (pp6Var.e1.get()) {
                            if (op6Var != null) {
                                op6Var.c(i);
                            }
                            pp6Var.O0.e += i3;
                            return true;
                        }
                        pp6Var.r1 = j3;
                        return false;
                    } catch (d40 e) {
                        e = e;
                        d40 d40Var = e;
                        jq4 jq4Var2 = pp6Var.i1;
                        if (pp6Var.x0) {
                            kf9 kf9Var = pp6Var.d;
                            kf9Var.getClass();
                            if (kf9Var.a != 0) {
                                i5 = 5004;
                                throw pp6Var.e(d40Var, jq4Var2, d40Var.a, i5);
                            }
                        }
                        i5 = 5001;
                        throw pp6Var.e(d40Var, jq4Var2, d40Var.a, i5);
                    } catch (g40 e2) {
                        e = e2;
                        g40 g40Var = e;
                        if (pp6Var.x0) {
                            kf9 kf9Var2 = pp6Var.d;
                            kf9Var2.getClass();
                            if (kf9Var2.a != 0) {
                                i4 = 5003;
                                throw pp6Var.e(g40Var, jq4Var, g40Var.b, i4);
                            }
                        }
                        i4 = 5002;
                        throw pp6Var.e(g40Var, jq4Var, g40Var.b, i4);
                    }
                } catch (RuntimeException e3) {
                    throw e3;
                } catch (Exception e4) {
                    wka.k(e4);
                    return false;
                }
            } catch (d40 e5) {
                e = e5;
                pp6Var = this;
            } catch (g40 e6) {
                e = e6;
                pp6Var = this;
            }
        }
    }

    @Override
    public final void s(long j, boolean z, boolean z2) {
        super.s(j, z, z2);
        ((pb3) this.c1).f();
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
        ll6 ll6Var;
        ((w40) ((pb3) this.c1).r).d();
        if (Build.VERSION.SDK_INT >= 35 && (ll6Var = this.d1) != null) {
            ll6Var.b();
        }
    }

    @Override
    public final void u0() {
        int i;
        try {
            ((pb3) this.c1).t();
            long j = this.P0.h;
            if (j != -9223372036854775807L) {
                this.r1 = j;
            }
        } catch (g40 e) {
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
        h40 h40Var = this.c1;
        this.n1 = false;
        this.o1 = false;
        this.r1 = -9223372036854775807L;
        try {
            this.x0 = false;
            v0();
            t0();
            et2.C(this.X, null);
            this.X = null;
        } finally {
            if (this.m1) {
                this.m1 = false;
                ((pb3) h40Var).w();
            }
        }
    }

    @Override
    public final void w() {
        ((pb3) this.c1).r();
        this.q1 = true;
    }

    @Override
    public final void x() {
        M0();
        this.q1 = false;
        ((pb3) this.c1).q();
        this.o1 = false;
        this.s1 = -9223372036854775807L;
        this.t1 = false;
    }

    @Override
    public final mp6 h() {
        return this;
    }
}
