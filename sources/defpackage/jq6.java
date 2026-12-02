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
public class jq6 extends pq6 implements gq6 {
    public final Context a1;
    public final aj2 b1;
    public final u40 c1;
    public final gm6 d1;
    public final AtomicBoolean e1;
    public int f1;
    public boolean g1;
    public boolean h1;
    public dr4 i1;
    public dr4 j1;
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

    public jq6(Context context, hq6 hq6Var, Handler handler, o84 o84Var, u40 u40Var) {
        super(context.getApplicationContext(), 1, hq6Var);
        gm6 gm6Var;
        if (Build.VERSION.SDK_INT >= 35) {
            gm6Var = new gm6();
        } else {
            gm6Var = null;
        }
        this.a1 = context.getApplicationContext();
        this.c1 = u40Var;
        this.d1 = gm6Var;
        this.p1 = -1000;
        this.b1 = new aj2(handler, o84Var);
        this.e1 = new AtomicBoolean();
        this.r1 = -9223372036854775807L;
        this.s1 = -9223372036854775807L;
        this.t1 = false;
    }

    public static te9 L0(dr4 dr4Var, boolean z, u40 u40Var) {
        mq6 mq6Var;
        if (dr4Var.t == null) {
            hs5 hs5Var = js5.b;
            return te9.e;
        }
        if (((ic3) u40Var).j(dr4Var) != 0) {
            List e = vq6.e("audio/raw", false, false);
            if (e.isEmpty()) {
                mq6Var = null;
            } else {
                mq6Var = (mq6) e.get(0);
            }
            if (mq6Var != null) {
                return js5.u(mq6Var);
            }
        }
        return vq6.g(dr4Var, z, false);
    }

    @Override
    public final boolean E0(dr4 dr4Var) {
        ag9 ag9Var = this.d;
        ag9Var.getClass();
        if (ag9Var.a != 0) {
            int J0 = J0(dr4Var);
            if ((J0 & 512) != 0) {
                ag9 ag9Var2 = this.d;
                ag9Var2.getClass();
                if (ag9Var2.a == 2 || (J0 & 1024) != 0 || (dr4Var.R == 0 && dr4Var.S == 0)) {
                    return true;
                }
            }
        }
        if (((ic3) this.c1).j(dr4Var) != 0) {
            return true;
        }
        return false;
    }

    @Override
    public final int F0(defpackage.dr4 r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jq6.F0(dr4):int");
    }

    public final int J0(dr4 dr4Var) {
        i10 a;
        int i;
        ic3 ic3Var = (ic3) this.c1;
        if (ic3Var.a0) {
            a = i10.d;
        } else {
            m10 b = ((j50) ic3Var.r).b(ic3Var.i(dr4Var));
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

    public final int K0(mq6 mq6Var, dr4 dr4Var) {
        if ("OMX.google.raw.decoder".equals(mq6Var.a) && Build.VERSION.SDK_INT == 23 && !hic.Q(this.a1)) {
            return -1;
        }
        return dr4Var.u;
    }

    @Override
    public vb3 M(mq6 mq6Var, dr4 dr4Var, dr4 dr4Var2, boolean z) {
        byte b;
        vb3 b2 = mq6Var.b(dr4Var, dr4Var2);
        int i = b2.e;
        if (this.X == null && E0(dr4Var2)) {
            i |= 32768;
        }
        if (K0(mq6Var, dr4Var2) > this.f1) {
            i |= 64;
        }
        int i2 = i;
        String str = mq6Var.a;
        if (i2 != 0) {
            b = 0;
        } else {
            b = b2.d;
        }
        return new vb3(str, dr4Var, dr4Var2, b, i2);
    }

    public final void M0() {
        n();
        long h = ((ic3) this.c1).h();
        if (h != Long.MIN_VALUE) {
            if (!this.l1) {
                h = Math.max(this.k1, h);
            }
            this.k1 = h;
            this.l1 = false;
        }
    }

    @Override
    public final ArrayList W(dr4 dr4Var, boolean z) {
        te9 L0 = L0(dr4Var, z, this.c1);
        HashMap hashMap = vq6.a;
        ArrayList arrayList = new ArrayList(L0);
        Collections.sort(arrayList, new h01(new qq6(this.a1, dr4Var, (byte) 0), (byte) 6));
        return arrayList;
    }

    @Override
    public final long X(long j, long j2, boolean z) {
        boolean z2;
        float f;
        ic3 ic3Var = (ic3) this.c1;
        if (ic3Var.n() && this.r1 != -9223372036854775807L) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!this.q1) {
            if (z2 || this.K0) {
                return 1000000L;
            }
        } else {
            long g = ic3Var.g();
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
    public final defpackage.qp Z(defpackage.mq6 r17, defpackage.dr4 r18, android.media.MediaCrypto r19, float r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jq6.Z(mq6, dr4, android.media.MediaCrypto, float):qp");
    }

    @Override
    public final void a0(rb3 rb3Var) {
        dr4 dr4Var;
        dj2 dj2Var;
        if (Build.VERSION.SDK_INT >= 29 && (dr4Var = rb3Var.a) != null && Objects.equals(dr4Var.t, "audio/opus") && this.x0) {
            ByteBuffer byteBuffer = rb3Var.f;
            byteBuffer.getClass();
            dr4 dr4Var2 = rb3Var.a;
            dr4Var2.getClass();
            int i = dr4Var2.R;
            if (byteBuffer.remaining() == 8) {
                int i2 = (int) ((byteBuffer.order(ByteOrder.LITTLE_ENDIAN).getLong() * 48000) / 1000000000);
                ic3 ic3Var = (ic3) this.c1;
                h50 h50Var = ic3Var.t;
                if (h50Var != null && h50Var.c() && (dj2Var = ic3Var.p) != null && ((p10) dj2Var.e).k) {
                    ic3Var.t.d(i, i2);
                }
            }
        }
    }

    @Override
    public final void c(uk8 uk8Var) {
        ((ic3) this.c1).C(uk8Var);
    }

    @Override
    public final void d(int i, Object obj) {
        uk8 uk8Var;
        gm6 gm6Var;
        u40 u40Var = this.c1;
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
                                        ((ic3) u40Var).y((q10) obj);
                                        return;
                                    }
                                    obj.getClass();
                                    int intValue = ((Integer) obj).intValue();
                                    ic3 ic3Var = (ic3) u40Var;
                                    if (intValue == 0 || intValue == -1) {
                                        intValue = -1;
                                    }
                                    if (ic3Var.X != intValue) {
                                        ic3Var.X = intValue;
                                        ic3Var.v();
                                        return;
                                    }
                                    return;
                                }
                                obj.getClass();
                                int intValue2 = ((Integer) obj).intValue();
                                ((ic3) u40Var).z(intValue2);
                                if (Build.VERSION.SDK_INT >= 35 && (gm6Var = this.d1) != null) {
                                    gm6Var.d(intValue2);
                                    return;
                                }
                                return;
                            }
                            obj.getClass();
                            ic3 ic3Var2 = (ic3) u40Var;
                            ic3Var2.y = ((Boolean) obj).booleanValue();
                            if (ic3Var2.E()) {
                                uk8Var = uk8.d;
                            } else {
                                uk8Var = ic3Var2.x;
                            }
                            hc3 hc3Var = new hc3(uk8Var, -9223372036854775807L, -9223372036854775807L);
                            if (ic3Var2.p()) {
                                ic3Var2.v = hc3Var;
                                return;
                            } else {
                                ic3Var2.w = hc3Var;
                                return;
                            }
                        }
                        obj.getClass();
                        this.p1 = ((Integer) obj).intValue();
                        iq6 iq6Var = this.c0;
                        if (iq6Var != null && Build.VERSION.SDK_INT >= 35) {
                            Bundle bundle = new Bundle();
                            bundle.putInt("importance", Math.max(0, -this.p1));
                            iq6Var.setParameters(bundle);
                            return;
                        }
                        return;
                    }
                    AudioDeviceInfo audioDeviceInfo = (AudioDeviceInfo) obj;
                    ic3 ic3Var3 = (ic3) u40Var;
                    ic3Var3.W = audioDeviceInfo;
                    h50 h50Var = ic3Var3.t;
                    if (h50Var != null) {
                        h50Var.a.setPreferredDevice(audioDeviceInfo);
                        return;
                    }
                    return;
                }
                sb0 sb0Var = (sb0) obj;
                sb0Var.getClass();
                ((ic3) u40Var).A(sb0Var);
                return;
            }
            n00 n00Var = (n00) obj;
            n00Var.getClass();
            ic3 ic3Var4 = (ic3) u40Var;
            if (!ic3Var4.u.equals(n00Var)) {
                ic3Var4.u = n00Var;
                if (!ic3Var4.Y) {
                    ic3Var4.v();
                    return;
                }
                return;
            }
            return;
        }
        obj.getClass();
        float floatValue = ((Float) obj).floatValue();
        ic3 ic3Var5 = (ic3) u40Var;
        if (ic3Var5.K != floatValue) {
            ic3Var5.K = floatValue;
            if (ic3Var5.p()) {
                ic3Var5.t.a.setVolume(ic3Var5.K);
            }
        }
    }

    @Override
    public final void g0(Exception exc) {
        bmd.d("MediaCodecAudioRenderer", "Audio codec error", exc);
        aj2 aj2Var = this.b1;
        Handler handler = (Handler) aj2Var.b;
        if (handler != null) {
            handler.post(new g40(aj2Var, exc, (byte) 0));
        }
    }

    @Override
    public final void h0(long j, long j2, String str) {
        aj2 aj2Var = this.b1;
        Handler handler = (Handler) aj2Var.b;
        if (handler != null) {
            handler.post(new k40(aj2Var, str, j, j2, (byte) 0));
        }
    }

    @Override
    public final uk8 i() {
        return ((ic3) this.c1).x;
    }

    @Override
    public final void i0(gm2 gm2Var) {
        aj2 aj2Var = this.b1;
        Handler handler = (Handler) aj2Var.b;
        if (handler != null) {
            handler.post(new w30(aj2Var, gm2Var, (byte) 2));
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
        aj2 aj2Var = this.b1;
        Handler handler = (Handler) aj2Var.b;
        if (handler != null) {
            handler.post(new w30(aj2Var, str, (byte) 1));
        }
    }

    @Override
    public final boolean k() {
        boolean z = this.n1;
        this.n1 = false;
        return z;
    }

    @Override
    public final vb3 k0(em4 em4Var) {
        dr4 dr4Var = (dr4) em4Var.c;
        dr4Var.getClass();
        this.i1 = dr4Var;
        vb3 k0 = super.k0(em4Var);
        aj2 aj2Var = this.b1;
        Handler handler = (Handler) aj2Var.b;
        if (handler != null) {
            handler.post(new aw6(aj2Var, dr4Var, k0, (byte) 13));
        }
        return k0;
    }

    @Override
    public final String l() {
        return "MediaCodecAudioRenderer";
    }

    @Override
    public final void l0(dr4 dr4Var, MediaFormat mediaFormat) {
        int i;
        boolean z;
        int integer;
        dr4 dr4Var2 = this.j1;
        boolean z2 = true;
        fs5 fs5Var = null;
        if (dr4Var2 != null) {
            dr4Var = dr4Var2;
        } else if (this.c0 != null) {
            mediaFormat.getClass();
            String str = dr4Var.t;
            int i2 = dr4Var.N;
            if ("audio/raw".equals(str)) {
                i = dr4Var.Q;
            } else if (Build.VERSION.SDK_INT >= 24 && mediaFormat.containsKey("pcm-encoding")) {
                i = mediaFormat.getInteger("pcm-encoding");
            } else if (mediaFormat.containsKey("v-bits-per-sample")) {
                i = hic.F(mediaFormat.getInteger("v-bits-per-sample"), ByteOrder.LITTLE_ENDIAN);
            } else {
                i = 2;
            }
            int integer2 = mediaFormat.getInteger("channel-count");
            int i3 = dr4Var.O;
            if (i3 == -1 || i2 != integer2) {
                i3 = -1;
            }
            if (mediaFormat.containsKey("channel-mask") && (integer = mediaFormat.getInteger("channel-mask")) != 0 && Integer.bitCount(integer) == integer2) {
                i3 = integer;
            }
            cr4 cr4Var = new cr4();
            cr4Var.s = jk7.n("audio/raw");
            cr4Var.P = i;
            cr4Var.Q = dr4Var.R;
            cr4Var.R = dr4Var.S;
            cr4Var.l = dr4Var.m;
            cr4Var.a = dr4Var.a;
            cr4Var.b = dr4Var.b;
            cr4Var.c = js5.q(dr4Var.c);
            cr4Var.d = dr4Var.d;
            cr4Var.e = dr4Var.e;
            cr4Var.f = dr4Var.f;
            cr4Var.M = integer2;
            cr4Var.N = i3;
            cr4Var.O = mediaFormat.getInteger("sample-rate");
            dr4Var = new dr4(cr4Var);
            boolean z3 = this.g1;
            int i4 = dr4Var.N;
            if (z3 && i4 == 6 && i2 < 6) {
                if (i2 >= 0) {
                    z = true;
                } else {
                    z = false;
                }
                w2f.c(i2, "Invalid initialCapacity: %s", z);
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
                            b37.c("cannot store more than MAX_VALUE elements");
                            return;
                        }
                    }
                    int[] iArr2 = iArr;
                    iArr[i6] = i5;
                    i5++;
                    i6 = i7;
                    iArr = iArr2;
                }
                fs5Var = i6 == 0 ? fs5.c : new fs5(iArr, i6);
            } else if (this.h1) {
                if (i4 != 3) {
                    if (i4 != 5) {
                        if (i4 != 6) {
                            if (i4 != 7) {
                                if (i4 != 8) {
                                    fs5 fs5Var2 = quc.a;
                                } else {
                                    fs5Var = quc.e;
                                }
                            } else {
                                fs5Var = quc.d;
                            }
                        } else {
                            fs5Var = quc.c;
                        }
                    } else {
                        fs5Var = quc.b;
                    }
                } else {
                    fs5Var = quc.a;
                }
            }
        }
        try {
            int i9 = Build.VERSION.SDK_INT;
            u40 u40Var = this.c1;
            if (i9 >= 29) {
                if (this.x0) {
                    ag9 ag9Var = this.d;
                    ag9Var.getClass();
                    if (ag9Var.a != 0) {
                        ag9 ag9Var2 = this.d;
                        ag9Var2.getClass();
                        byte b = ag9Var2.a;
                        ic3 ic3Var = (ic3) u40Var;
                        if (i9 < 29) {
                            z2 = false;
                        }
                        w2f.p(z2);
                        ic3Var.i = b;
                    }
                }
                ic3 ic3Var2 = (ic3) u40Var;
                if (i9 < 29) {
                    z2 = false;
                }
                w2f.p(z2);
                ic3Var2.i = (byte) 0;
            }
            hea heaVar = new hea(dr4Var);
            heaVar.b = fs5Var;
            heaVar.c = this.G;
            heaVar.d = this.H;
            ((ic3) u40Var).c(heaVar.h());
            G0(this.d0);
        } catch (p40 e) {
            throw e(e, e.a, false, 5001);
        }
    }

    @Override
    public final void m0(long j) {
        ((ic3) this.c1).J = j;
    }

    @Override
    public final boolean n() {
        if (this.K0) {
            ic3 ic3Var = (ic3) this.c1;
            if (ic3Var.p()) {
                if (ic3Var.O && !ic3Var.n()) {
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
        if (((ic3) this.c1).n()) {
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
        ((ic3) this.c1).G = true;
    }

    @Override
    public final void q() {
        aj2 aj2Var = this.b1;
        this.m1 = true;
        this.i1 = null;
        this.r1 = -9223372036854775807L;
        this.o1 = false;
        try {
            ((ic3) this.c1).f();
            super.q();
        } finally {
            aj2Var.t(this.O0);
        }
    }

    @Override
    public final void r(boolean z, boolean z2) {
        ?? obj = new Object();
        this.O0 = obj;
        aj2 aj2Var = this.b1;
        Handler handler = (Handler) aj2Var.b;
        if (handler != null) {
            handler.post(new h40(aj2Var, obj, (byte) 1));
        }
        ag9 ag9Var = this.d;
        ag9Var.getClass();
        boolean z3 = ag9Var.b;
        u40 u40Var = this.c1;
        if (z3) {
            ic3 ic3Var = (ic3) u40Var;
            w2f.p(ic3Var.S);
            if (!ic3Var.Y) {
                ic3Var.Y = true;
                ic3Var.v();
            }
        } else {
            ic3 ic3Var2 = (ic3) u40Var;
            if (ic3Var2.Y) {
                ic3Var2.Y = false;
                ic3Var2.v();
            }
        }
        ol8 ol8Var = this.f;
        ol8Var.getClass();
        ic3 ic3Var3 = (ic3) u40Var;
        ic3Var3.m = ol8Var;
        rmb rmbVar = this.h;
        rmbVar.getClass();
        ((j50) ic3Var3.r).f = rmbVar;
        ic3Var3.n = new gj4(this, (byte) 15);
    }

    @Override
    public final boolean r0(long j, long j2, iq6 iq6Var, ByteBuffer byteBuffer, int i, int i2, int i3, long j3, boolean z, boolean z2, dr4 dr4Var) {
        jq6 jq6Var;
        int i4;
        int i5;
        byteBuffer.getClass();
        this.r1 = -9223372036854775807L;
        if (this.j1 != null && (i2 & 2) != 0) {
            iq6Var.getClass();
            iq6Var.c(i);
            return true;
        } else if (z) {
            if (iq6Var != null) {
                iq6Var.c(i);
            }
            this.O0.f += i3;
            ((ic3) this.c1).G = true;
            return true;
        } else {
            try {
                try {
                    jq6Var = this;
                    try {
                        nf nfVar = new nf(jq6Var, byteBuffer, j3, i3);
                        if (iq6Var != null) {
                            iq6Var.h(nfVar);
                        } else {
                            nfVar.run();
                        }
                        if (jq6Var.e1.get()) {
                            if (iq6Var != null) {
                                iq6Var.c(i);
                            }
                            jq6Var.O0.e += i3;
                            return true;
                        }
                        jq6Var.r1 = j3;
                        return false;
                    } catch (q40 e) {
                        e = e;
                        q40 q40Var = e;
                        dr4 dr4Var2 = jq6Var.i1;
                        if (jq6Var.x0) {
                            ag9 ag9Var = jq6Var.d;
                            ag9Var.getClass();
                            if (ag9Var.a != 0) {
                                i5 = 5004;
                                throw jq6Var.e(q40Var, dr4Var2, q40Var.a, i5);
                            }
                        }
                        i5 = 5001;
                        throw jq6Var.e(q40Var, dr4Var2, q40Var.a, i5);
                    } catch (t40 e2) {
                        e = e2;
                        t40 t40Var = e;
                        if (jq6Var.x0) {
                            ag9 ag9Var2 = jq6Var.d;
                            ag9Var2.getClass();
                            if (ag9Var2.a != 0) {
                                i4 = 5003;
                                throw jq6Var.e(t40Var, dr4Var, t40Var.b, i4);
                            }
                        }
                        i4 = 5002;
                        throw jq6Var.e(t40Var, dr4Var, t40Var.b, i4);
                    }
                } catch (RuntimeException e3) {
                    throw e3;
                } catch (Exception e4) {
                    cqa.k(e4);
                    return false;
                }
            } catch (q40 e5) {
                e = e5;
                jq6Var = this;
            } catch (t40 e6) {
                e = e6;
                jq6Var = this;
            }
        }
    }

    @Override
    public final void s(long j, boolean z, boolean z2) {
        super.s(j, z, z2);
        ((ic3) this.c1).f();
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
        gm6 gm6Var;
        ((j50) ((ic3) this.c1).r).d();
        if (Build.VERSION.SDK_INT >= 35 && (gm6Var = this.d1) != null) {
            gm6Var.b();
        }
    }

    @Override
    public final void u0() {
        int i;
        try {
            ((ic3) this.c1).t();
            long j = this.P0.h;
            if (j != -9223372036854775807L) {
                this.r1 = j;
            }
        } catch (t40 e) {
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
        u40 u40Var = this.c1;
        this.n1 = false;
        this.o1 = false;
        this.r1 = -9223372036854775807L;
        try {
            this.x0 = false;
            v0();
            t0();
            wt2.C(this.X, null);
            this.X = null;
        } finally {
            if (this.m1) {
                this.m1 = false;
                ((ic3) u40Var).w();
            }
        }
    }

    @Override
    public final void w() {
        ((ic3) this.c1).r();
        this.q1 = true;
    }

    @Override
    public final void x() {
        M0();
        this.q1 = false;
        ((ic3) this.c1).q();
        this.o1 = false;
        this.s1 = -9223372036854775807L;
        this.t1 = false;
    }

    @Override
    public final gq6 h() {
        return this;
    }
}
