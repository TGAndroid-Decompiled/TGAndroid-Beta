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
public class kq6 extends qq6 implements hq6 {
    public final Context a1;
    public final bj2 b1;
    public final v40 c1;
    public final hm6 d1;
    public final AtomicBoolean e1;
    public int f1;
    public boolean g1;
    public boolean h1;
    public er4 i1;
    public er4 j1;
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

    public kq6(Context context, iq6 iq6Var, Handler handler, p84 p84Var, v40 v40Var) {
        super(context.getApplicationContext(), 1, iq6Var);
        hm6 hm6Var;
        if (Build.VERSION.SDK_INT >= 35) {
            hm6Var = new hm6();
        } else {
            hm6Var = null;
        }
        this.a1 = context.getApplicationContext();
        this.c1 = v40Var;
        this.d1 = hm6Var;
        this.p1 = -1000;
        this.b1 = new bj2(handler, p84Var);
        this.e1 = new AtomicBoolean();
        this.r1 = -9223372036854775807L;
        this.s1 = -9223372036854775807L;
        this.t1 = false;
    }

    public static te9 L0(er4 er4Var, boolean z, v40 v40Var) {
        nq6 nq6Var;
        if (er4Var.t == null) {
            is5 is5Var = ks5.b;
            return te9.e;
        }
        if (((jc3) v40Var).j(er4Var) != 0) {
            List e = wq6.e("audio/raw", false, false);
            if (e.isEmpty()) {
                nq6Var = null;
            } else {
                nq6Var = (nq6) e.get(0);
            }
            if (nq6Var != null) {
                return ks5.u(nq6Var);
            }
        }
        return wq6.g(er4Var, z, false);
    }

    @Override
    public final boolean E0(er4 er4Var) {
        ag9 ag9Var = this.d;
        ag9Var.getClass();
        if (ag9Var.a != 0) {
            int J0 = J0(er4Var);
            if ((J0 & 512) != 0) {
                ag9 ag9Var2 = this.d;
                ag9Var2.getClass();
                if (ag9Var2.a == 2 || (J0 & 1024) != 0 || (er4Var.R == 0 && er4Var.S == 0)) {
                    return true;
                }
            }
        }
        if (((jc3) this.c1).j(er4Var) != 0) {
            return true;
        }
        return false;
    }

    @Override
    public final int F0(defpackage.er4 r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kq6.F0(er4):int");
    }

    public final int J0(er4 er4Var) {
        j10 a;
        int i;
        jc3 jc3Var = (jc3) this.c1;
        if (jc3Var.a0) {
            a = j10.d;
        } else {
            n10 b = ((k50) jc3Var.r).b(jc3Var.i(er4Var));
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

    public final int K0(nq6 nq6Var, er4 er4Var) {
        if ("OMX.google.raw.decoder".equals(nq6Var.a) && Build.VERSION.SDK_INT == 23 && !hic.Q(this.a1)) {
            return -1;
        }
        return er4Var.u;
    }

    @Override
    public wb3 M(nq6 nq6Var, er4 er4Var, er4 er4Var2, boolean z) {
        byte b;
        wb3 b2 = nq6Var.b(er4Var, er4Var2);
        int i = b2.e;
        if (this.X == null && E0(er4Var2)) {
            i |= 32768;
        }
        if (K0(nq6Var, er4Var2) > this.f1) {
            i |= 64;
        }
        int i2 = i;
        String str = nq6Var.a;
        if (i2 != 0) {
            b = 0;
        } else {
            b = b2.d;
        }
        return new wb3(str, er4Var, er4Var2, b, i2);
    }

    public final void M0() {
        n();
        long h = ((jc3) this.c1).h();
        if (h != Long.MIN_VALUE) {
            if (!this.l1) {
                h = Math.max(this.k1, h);
            }
            this.k1 = h;
            this.l1 = false;
        }
    }

    @Override
    public final ArrayList W(er4 er4Var, boolean z) {
        te9 L0 = L0(er4Var, z, this.c1);
        HashMap hashMap = wq6.a;
        ArrayList arrayList = new ArrayList(L0);
        Collections.sort(arrayList, new i01(new rq6(this.a1, er4Var, (byte) 0), (byte) 6));
        return arrayList;
    }

    @Override
    public final long X(long j, long j2, boolean z) {
        boolean z2;
        float f;
        jc3 jc3Var = (jc3) this.c1;
        if (jc3Var.n() && this.r1 != -9223372036854775807L) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!this.q1) {
            if (z2 || this.K0) {
                return 1000000L;
            }
        } else {
            long g = jc3Var.g();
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
    public final defpackage.rp Z(defpackage.nq6 r17, defpackage.er4 r18, android.media.MediaCrypto r19, float r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kq6.Z(nq6, er4, android.media.MediaCrypto, float):rp");
    }

    @Override
    public final void a0(sb3 sb3Var) {
        er4 er4Var;
        ej2 ej2Var;
        if (Build.VERSION.SDK_INT >= 29 && (er4Var = sb3Var.a) != null && Objects.equals(er4Var.t, "audio/opus") && this.x0) {
            ByteBuffer byteBuffer = sb3Var.f;
            byteBuffer.getClass();
            er4 er4Var2 = sb3Var.a;
            er4Var2.getClass();
            int i = er4Var2.R;
            if (byteBuffer.remaining() == 8) {
                int i2 = (int) ((byteBuffer.order(ByteOrder.LITTLE_ENDIAN).getLong() * 48000) / 1000000000);
                jc3 jc3Var = (jc3) this.c1;
                i50 i50Var = jc3Var.t;
                if (i50Var != null && i50Var.c() && (ej2Var = jc3Var.p) != null && ((q10) ej2Var.e).k) {
                    jc3Var.t.d(i, i2);
                }
            }
        }
    }

    @Override
    public final void c(uk8 uk8Var) {
        ((jc3) this.c1).C(uk8Var);
    }

    @Override
    public final void d(int i, Object obj) {
        uk8 uk8Var;
        hm6 hm6Var;
        v40 v40Var = this.c1;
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
                                        ((jc3) v40Var).y((r10) obj);
                                        return;
                                    }
                                    obj.getClass();
                                    int intValue = ((Integer) obj).intValue();
                                    jc3 jc3Var = (jc3) v40Var;
                                    if (intValue == 0 || intValue == -1) {
                                        intValue = -1;
                                    }
                                    if (jc3Var.X != intValue) {
                                        jc3Var.X = intValue;
                                        jc3Var.v();
                                        return;
                                    }
                                    return;
                                }
                                obj.getClass();
                                int intValue2 = ((Integer) obj).intValue();
                                ((jc3) v40Var).z(intValue2);
                                if (Build.VERSION.SDK_INT >= 35 && (hm6Var = this.d1) != null) {
                                    hm6Var.d(intValue2);
                                    return;
                                }
                                return;
                            }
                            obj.getClass();
                            jc3 jc3Var2 = (jc3) v40Var;
                            jc3Var2.y = ((Boolean) obj).booleanValue();
                            if (jc3Var2.E()) {
                                uk8Var = uk8.d;
                            } else {
                                uk8Var = jc3Var2.x;
                            }
                            ic3 ic3Var = new ic3(uk8Var, -9223372036854775807L, -9223372036854775807L);
                            if (jc3Var2.p()) {
                                jc3Var2.v = ic3Var;
                                return;
                            } else {
                                jc3Var2.w = ic3Var;
                                return;
                            }
                        }
                        obj.getClass();
                        this.p1 = ((Integer) obj).intValue();
                        jq6 jq6Var = this.c0;
                        if (jq6Var != null && Build.VERSION.SDK_INT >= 35) {
                            Bundle bundle = new Bundle();
                            bundle.putInt("importance", Math.max(0, -this.p1));
                            jq6Var.setParameters(bundle);
                            return;
                        }
                        return;
                    }
                    AudioDeviceInfo audioDeviceInfo = (AudioDeviceInfo) obj;
                    jc3 jc3Var3 = (jc3) v40Var;
                    jc3Var3.W = audioDeviceInfo;
                    i50 i50Var = jc3Var3.t;
                    if (i50Var != null) {
                        i50Var.a.setPreferredDevice(audioDeviceInfo);
                        return;
                    }
                    return;
                }
                tb0 tb0Var = (tb0) obj;
                tb0Var.getClass();
                ((jc3) v40Var).A(tb0Var);
                return;
            }
            o00 o00Var = (o00) obj;
            o00Var.getClass();
            jc3 jc3Var4 = (jc3) v40Var;
            if (!jc3Var4.u.equals(o00Var)) {
                jc3Var4.u = o00Var;
                if (!jc3Var4.Y) {
                    jc3Var4.v();
                    return;
                }
                return;
            }
            return;
        }
        obj.getClass();
        float floatValue = ((Float) obj).floatValue();
        jc3 jc3Var5 = (jc3) v40Var;
        if (jc3Var5.K != floatValue) {
            jc3Var5.K = floatValue;
            if (jc3Var5.p()) {
                jc3Var5.t.a.setVolume(jc3Var5.K);
            }
        }
    }

    @Override
    public final void g0(Exception exc) {
        amd.d("MediaCodecAudioRenderer", "Audio codec error", exc);
        bj2 bj2Var = this.b1;
        Handler handler = (Handler) bj2Var.b;
        if (handler != null) {
            handler.post(new h40(bj2Var, exc, (byte) 0));
        }
    }

    @Override
    public final void h0(long j, long j2, String str) {
        bj2 bj2Var = this.b1;
        Handler handler = (Handler) bj2Var.b;
        if (handler != null) {
            handler.post(new l40(bj2Var, str, j, j2, (byte) 0));
        }
    }

    @Override
    public final uk8 i() {
        return ((jc3) this.c1).x;
    }

    @Override
    public final void i0(hm2 hm2Var) {
        bj2 bj2Var = this.b1;
        Handler handler = (Handler) bj2Var.b;
        if (handler != null) {
            handler.post(new x30(bj2Var, hm2Var, (byte) 2));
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
        bj2 bj2Var = this.b1;
        Handler handler = (Handler) bj2Var.b;
        if (handler != null) {
            handler.post(new x30(bj2Var, str, (byte) 1));
        }
    }

    @Override
    public final boolean k() {
        boolean z = this.n1;
        this.n1 = false;
        return z;
    }

    @Override
    public final wb3 k0(em4 em4Var) {
        er4 er4Var = (er4) em4Var.c;
        er4Var.getClass();
        this.i1 = er4Var;
        wb3 k0 = super.k0(em4Var);
        bj2 bj2Var = this.b1;
        Handler handler = (Handler) bj2Var.b;
        if (handler != null) {
            handler.post(new bw6(bj2Var, er4Var, k0, (byte) 13));
        }
        return k0;
    }

    @Override
    public final String l() {
        return "MediaCodecAudioRenderer";
    }

    @Override
    public final void l0(er4 er4Var, MediaFormat mediaFormat) {
        int i;
        boolean z;
        int integer;
        er4 er4Var2 = this.j1;
        boolean z2 = true;
        gs5 gs5Var = null;
        if (er4Var2 != null) {
            er4Var = er4Var2;
        } else if (this.c0 != null) {
            mediaFormat.getClass();
            String str = er4Var.t;
            int i2 = er4Var.N;
            if ("audio/raw".equals(str)) {
                i = er4Var.Q;
            } else if (Build.VERSION.SDK_INT >= 24 && mediaFormat.containsKey("pcm-encoding")) {
                i = mediaFormat.getInteger("pcm-encoding");
            } else if (mediaFormat.containsKey("v-bits-per-sample")) {
                i = hic.F(mediaFormat.getInteger("v-bits-per-sample"), ByteOrder.LITTLE_ENDIAN);
            } else {
                i = 2;
            }
            int integer2 = mediaFormat.getInteger("channel-count");
            int i3 = er4Var.O;
            if (i3 == -1 || i2 != integer2) {
                i3 = -1;
            }
            if (mediaFormat.containsKey("channel-mask") && (integer = mediaFormat.getInteger("channel-mask")) != 0 && Integer.bitCount(integer) == integer2) {
                i3 = integer;
            }
            dr4 dr4Var = new dr4();
            dr4Var.s = jk7.n("audio/raw");
            dr4Var.P = i;
            dr4Var.Q = er4Var.R;
            dr4Var.R = er4Var.S;
            dr4Var.l = er4Var.m;
            dr4Var.a = er4Var.a;
            dr4Var.b = er4Var.b;
            dr4Var.c = ks5.q(er4Var.c);
            dr4Var.d = er4Var.d;
            dr4Var.e = er4Var.e;
            dr4Var.f = er4Var.f;
            dr4Var.M = integer2;
            dr4Var.N = i3;
            dr4Var.O = mediaFormat.getInteger("sample-rate");
            er4Var = new er4(dr4Var);
            boolean z3 = this.g1;
            int i4 = er4Var.N;
            if (z3 && i4 == 6 && i2 < 6) {
                if (i2 >= 0) {
                    z = true;
                } else {
                    z = false;
                }
                v2f.c(i2, "Invalid initialCapacity: %s", z);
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
                            c37.c("cannot store more than MAX_VALUE elements");
                            return;
                        }
                    }
                    int[] iArr2 = iArr;
                    iArr[i6] = i5;
                    i5++;
                    i6 = i7;
                    iArr = iArr2;
                }
                gs5Var = i6 == 0 ? gs5.c : new gs5(iArr, i6);
            } else if (this.h1) {
                if (i4 != 3) {
                    if (i4 != 5) {
                        if (i4 != 6) {
                            if (i4 != 7) {
                                if (i4 != 8) {
                                    gs5 gs5Var2 = quc.a;
                                } else {
                                    gs5Var = quc.e;
                                }
                            } else {
                                gs5Var = quc.d;
                            }
                        } else {
                            gs5Var = quc.c;
                        }
                    } else {
                        gs5Var = quc.b;
                    }
                } else {
                    gs5Var = quc.a;
                }
            }
        }
        try {
            int i9 = Build.VERSION.SDK_INT;
            v40 v40Var = this.c1;
            if (i9 >= 29) {
                if (this.x0) {
                    ag9 ag9Var = this.d;
                    ag9Var.getClass();
                    if (ag9Var.a != 0) {
                        ag9 ag9Var2 = this.d;
                        ag9Var2.getClass();
                        byte b = ag9Var2.a;
                        jc3 jc3Var = (jc3) v40Var;
                        if (i9 < 29) {
                            z2 = false;
                        }
                        v2f.p(z2);
                        jc3Var.i = b;
                    }
                }
                jc3 jc3Var2 = (jc3) v40Var;
                if (i9 < 29) {
                    z2 = false;
                }
                v2f.p(z2);
                jc3Var2.i = (byte) 0;
            }
            hea heaVar = new hea(er4Var);
            heaVar.b = gs5Var;
            heaVar.c = this.G;
            heaVar.d = this.H;
            ((jc3) v40Var).c(heaVar.h());
            G0(this.d0);
        } catch (q40 e) {
            throw e(e, e.a, false, 5001);
        }
    }

    @Override
    public final void m0(long j) {
        ((jc3) this.c1).J = j;
    }

    @Override
    public final boolean n() {
        if (this.K0) {
            jc3 jc3Var = (jc3) this.c1;
            if (jc3Var.p()) {
                if (jc3Var.O && !jc3Var.n()) {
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
        if (((jc3) this.c1).n()) {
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
        ((jc3) this.c1).G = true;
    }

    @Override
    public final void q() {
        bj2 bj2Var = this.b1;
        this.m1 = true;
        this.i1 = null;
        this.r1 = -9223372036854775807L;
        this.o1 = false;
        try {
            ((jc3) this.c1).f();
            super.q();
        } finally {
            bj2Var.t(this.O0);
        }
    }

    @Override
    public final void r(boolean z, boolean z2) {
        ?? obj = new Object();
        this.O0 = obj;
        bj2 bj2Var = this.b1;
        Handler handler = (Handler) bj2Var.b;
        if (handler != null) {
            handler.post(new i40(bj2Var, obj, (byte) 1));
        }
        ag9 ag9Var = this.d;
        ag9Var.getClass();
        boolean z3 = ag9Var.b;
        v40 v40Var = this.c1;
        if (z3) {
            jc3 jc3Var = (jc3) v40Var;
            v2f.p(jc3Var.S);
            if (!jc3Var.Y) {
                jc3Var.Y = true;
                jc3Var.v();
            }
        } else {
            jc3 jc3Var2 = (jc3) v40Var;
            if (jc3Var2.Y) {
                jc3Var2.Y = false;
                jc3Var2.v();
            }
        }
        ol8 ol8Var = this.f;
        ol8Var.getClass();
        jc3 jc3Var3 = (jc3) v40Var;
        jc3Var3.m = ol8Var;
        rmb rmbVar = this.h;
        rmbVar.getClass();
        ((k50) jc3Var3.r).f = rmbVar;
        jc3Var3.n = new gj4(this, (byte) 15);
    }

    @Override
    public final boolean r0(long j, long j2, jq6 jq6Var, ByteBuffer byteBuffer, int i, int i2, int i3, long j3, boolean z, boolean z2, er4 er4Var) {
        kq6 kq6Var;
        int i4;
        int i5;
        byteBuffer.getClass();
        this.r1 = -9223372036854775807L;
        if (this.j1 != null && (i2 & 2) != 0) {
            jq6Var.getClass();
            jq6Var.c(i);
            return true;
        } else if (z) {
            if (jq6Var != null) {
                jq6Var.c(i);
            }
            this.O0.f += i3;
            ((jc3) this.c1).G = true;
            return true;
        } else {
            try {
                try {
                    kq6Var = this;
                    try {
                        of ofVar = new of(kq6Var, byteBuffer, j3, i3);
                        if (jq6Var != null) {
                            jq6Var.h(ofVar);
                        } else {
                            ofVar.run();
                        }
                        if (kq6Var.e1.get()) {
                            if (jq6Var != null) {
                                jq6Var.c(i);
                            }
                            kq6Var.O0.e += i3;
                            return true;
                        }
                        kq6Var.r1 = j3;
                        return false;
                    } catch (r40 e) {
                        e = e;
                        r40 r40Var = e;
                        er4 er4Var2 = kq6Var.i1;
                        if (kq6Var.x0) {
                            ag9 ag9Var = kq6Var.d;
                            ag9Var.getClass();
                            if (ag9Var.a != 0) {
                                i5 = 5004;
                                throw kq6Var.e(r40Var, er4Var2, r40Var.a, i5);
                            }
                        }
                        i5 = 5001;
                        throw kq6Var.e(r40Var, er4Var2, r40Var.a, i5);
                    } catch (u40 e2) {
                        e = e2;
                        u40 u40Var = e;
                        if (kq6Var.x0) {
                            ag9 ag9Var2 = kq6Var.d;
                            ag9Var2.getClass();
                            if (ag9Var2.a != 0) {
                                i4 = 5003;
                                throw kq6Var.e(u40Var, er4Var, u40Var.b, i4);
                            }
                        }
                        i4 = 5002;
                        throw kq6Var.e(u40Var, er4Var, u40Var.b, i4);
                    }
                } catch (RuntimeException e3) {
                    throw e3;
                } catch (Exception e4) {
                    cqa.k(e4);
                    return false;
                }
            } catch (r40 e5) {
                e = e5;
                kq6Var = this;
            } catch (u40 e6) {
                e = e6;
                kq6Var = this;
            }
        }
    }

    @Override
    public final void s(long j, boolean z, boolean z2) {
        super.s(j, z, z2);
        ((jc3) this.c1).f();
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
        hm6 hm6Var;
        ((k50) ((jc3) this.c1).r).d();
        if (Build.VERSION.SDK_INT >= 35 && (hm6Var = this.d1) != null) {
            hm6Var.b();
        }
    }

    @Override
    public final void u0() {
        int i;
        try {
            ((jc3) this.c1).t();
            long j = this.P0.h;
            if (j != -9223372036854775807L) {
                this.r1 = j;
            }
        } catch (u40 e) {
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
        v40 v40Var = this.c1;
        this.n1 = false;
        this.o1 = false;
        this.r1 = -9223372036854775807L;
        try {
            this.x0 = false;
            v0();
            t0();
            zt2.C(this.X, null);
            this.X = null;
        } finally {
            if (this.m1) {
                this.m1 = false;
                ((jc3) v40Var).w();
            }
        }
    }

    @Override
    public final void w() {
        ((jc3) this.c1).r();
        this.q1 = true;
    }

    @Override
    public final void x() {
        M0();
        this.q1 = false;
        ((jc3) this.c1).q();
        this.o1 = false;
        this.s1 = -9223372036854775807L;
        this.t1 = false;
    }

    @Override
    public final hq6 h() {
        return this;
    }
}
