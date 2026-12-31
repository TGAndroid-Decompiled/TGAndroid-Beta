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
public class pq6 extends vq6 implements mq6 {
    public final Context d1;
    public final e17 e1;
    public final v50 f1;
    public final hm6 g1;
    public final AtomicBoolean h1;
    public int i1;
    public boolean j1;
    public boolean k1;
    public qq4 l1;
    public qq4 m1;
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

    public pq6(Context context, nq6 nq6Var, Handler handler, y74 y74Var, v50 v50Var) {
        super(context.getApplicationContext(), 1, nq6Var);
        hm6 hm6Var;
        if (Build.VERSION.SDK_INT >= 35) {
            hm6Var = new hm6();
        } else {
            hm6Var = null;
        }
        this.d1 = context.getApplicationContext();
        this.f1 = v50Var;
        this.g1 = hm6Var;
        this.s1 = -1000;
        this.e1 = new e17(handler, y74Var);
        this.h1 = new AtomicBoolean();
        this.u1 = -9223372036854775807L;
        this.v1 = -9223372036854775807L;
        this.w1 = false;
    }

    public static wd9 L0(qq4 qq4Var, boolean z, v50 v50Var) {
        sq6 sq6Var;
        if (qq4Var.t == null) {
            mp4 mp4Var = vr5.b;
            return wd9.e;
        }
        if (((db3) v50Var).j(qq4Var) != 0) {
            List e = br6.e("audio/raw", false, false);
            if (e.isEmpty()) {
                sq6Var = null;
            } else {
                sq6Var = (sq6) e.get(0);
            }
            if (sq6Var != null) {
                return vr5.u(sq6Var);
            }
        }
        return br6.g(qq4Var, z, false);
    }

    @Override
    public final boolean E0(qq4 qq4Var) {
        df9 df9Var = this.d;
        df9Var.getClass();
        if (df9Var.a != 0) {
            int J0 = J0(qq4Var);
            if ((J0 & 512) != 0) {
                df9 df9Var2 = this.d;
                df9Var2.getClass();
                if (df9Var2.a == 2 || (J0 & 1024) != 0 || (qq4Var.R == 0 && qq4Var.S == 0)) {
                    return true;
                }
            }
        }
        if (((db3) this.f1).j(qq4Var) != 0) {
            return true;
        }
        return false;
    }

    @Override
    public final int F0(defpackage.qq4 r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pq6.F0(qq4):int");
    }

    public final int J0(qq4 qq4Var) {
        h20 a;
        int i;
        db3 db3Var = (db3) this.f1;
        if (db3Var.a0) {
            a = h20.d;
        } else {
            l20 b = ((k60) db3Var.r).b(db3Var.i(qq4Var));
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

    public final int K0(sq6 sq6Var, qq4 qq4Var) {
        if ("OMX.google.raw.decoder".equals(sq6Var.a) && Build.VERSION.SDK_INT == 23 && !pjf.T(this.d1)) {
            return -1;
        }
        return qq4Var.u;
    }

    @Override
    public ma3 M(sq6 sq6Var, qq4 qq4Var, qq4 qq4Var2, boolean z) {
        byte b;
        ma3 b2 = sq6Var.b(qq4Var, qq4Var2);
        int i = b2.e;
        if (this.a0 == null && E0(qq4Var2)) {
            i |= 32768;
        }
        if (K0(sq6Var, qq4Var2) > this.i1) {
            i |= 64;
        }
        int i2 = i;
        String str = sq6Var.a;
        if (i2 != 0) {
            b = 0;
        } else {
            b = b2.d;
        }
        return new ma3(str, qq4Var, qq4Var2, b, i2);
    }

    public final void M0() {
        l();
        long h = ((db3) this.f1).h();
        if (h != Long.MIN_VALUE) {
            if (!this.o1) {
                h = Math.max(this.n1, h);
            }
            this.n1 = h;
            this.o1 = false;
        }
    }

    @Override
    public final ArrayList W(qq4 qq4Var, boolean z) {
        wd9 L0 = L0(qq4Var, z, this.f1);
        HashMap hashMap = br6.a;
        ArrayList arrayList = new ArrayList(L0);
        Collections.sort(arrayList, new q01(new wq6(this.d1, qq4Var, (byte) 0), (byte) 7));
        return arrayList;
    }

    @Override
    public final long X(long j, long j2, boolean z) {
        boolean z2;
        float f;
        db3 db3Var = (db3) this.f1;
        if (db3Var.n() && this.u1 != -9223372036854775807L) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!this.t1) {
            if (z2 || this.N0) {
                return 1000000L;
            }
        } else {
            long g = db3Var.g();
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
    public final defpackage.sq Z(defpackage.sq6 r17, defpackage.qq4 r18, android.media.MediaCrypto r19, float r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pq6.Z(sq6, qq4, android.media.MediaCrypto, float):sq");
    }

    @Override
    public final void a0(ia3 ia3Var) {
        qq4 qq4Var;
        xh2 xh2Var;
        if (Build.VERSION.SDK_INT >= 29 && (qq4Var = ia3Var.a) != null && Objects.equals(qq4Var.t, "audio/opus") && this.A0) {
            ByteBuffer byteBuffer = ia3Var.f;
            byteBuffer.getClass();
            qq4 qq4Var2 = ia3Var.a;
            qq4Var2.getClass();
            int i = qq4Var2.R;
            if (byteBuffer.remaining() == 8) {
                int i2 = (int) ((byteBuffer.order(ByteOrder.LITTLE_ENDIAN).getLong() * 48000) / 1000000000);
                db3 db3Var = (db3) this.f1;
                i60 i60Var = db3Var.t;
                if (i60Var != null && i60Var.c() && (xh2Var = db3Var.p) != null && ((o20) xh2Var.e).k) {
                    db3Var.t.d(i, i2);
                }
            }
        }
    }

    @Override
    public final void b(xk8 xk8Var) {
        ((db3) this.f1).C(xk8Var);
    }

    @Override
    public final void d(int i, Object obj) {
        xk8 xk8Var;
        hm6 hm6Var;
        v50 v50Var = this.f1;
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
                                        ((db3) v50Var).y((p20) obj);
                                        return;
                                    }
                                    obj.getClass();
                                    int intValue = ((Integer) obj).intValue();
                                    db3 db3Var = (db3) v50Var;
                                    if (intValue == 0 || intValue == -1) {
                                        intValue = -1;
                                    }
                                    if (db3Var.X != intValue) {
                                        db3Var.X = intValue;
                                        db3Var.v();
                                        return;
                                    }
                                    return;
                                }
                                obj.getClass();
                                int intValue2 = ((Integer) obj).intValue();
                                ((db3) v50Var).z(intValue2);
                                if (Build.VERSION.SDK_INT >= 35 && (hm6Var = this.g1) != null) {
                                    hm6Var.d(intValue2);
                                    return;
                                }
                                return;
                            }
                            obj.getClass();
                            db3 db3Var2 = (db3) v50Var;
                            db3Var2.y = ((Boolean) obj).booleanValue();
                            if (db3Var2.E()) {
                                xk8Var = xk8.d;
                            } else {
                                xk8Var = db3Var2.x;
                            }
                            cb3 cb3Var = new cb3(xk8Var, -9223372036854775807L, -9223372036854775807L);
                            if (db3Var2.p()) {
                                db3Var2.v = cb3Var;
                                return;
                            } else {
                                db3Var2.w = cb3Var;
                                return;
                            }
                        }
                        obj.getClass();
                        this.s1 = ((Integer) obj).intValue();
                        oq6 oq6Var = this.f0;
                        if (oq6Var != null && Build.VERSION.SDK_INT >= 35) {
                            Bundle bundle = new Bundle();
                            bundle.putInt("importance", Math.max(0, -this.s1));
                            oq6Var.setParameters(bundle);
                            return;
                        }
                        return;
                    }
                    AudioDeviceInfo audioDeviceInfo = (AudioDeviceInfo) obj;
                    db3 db3Var3 = (db3) v50Var;
                    db3Var3.W = audioDeviceInfo;
                    i60 i60Var = db3Var3.t;
                    if (i60Var != null) {
                        i60Var.a.setPreferredDevice(audioDeviceInfo);
                        return;
                    }
                    return;
                }
                sc0 sc0Var = (sc0) obj;
                sc0Var.getClass();
                ((db3) v50Var).A(sc0Var);
                return;
            }
            i10 i10Var = (i10) obj;
            i10Var.getClass();
            db3 db3Var4 = (db3) v50Var;
            if (!db3Var4.u.equals(i10Var)) {
                db3Var4.u = i10Var;
                if (!db3Var4.Y) {
                    db3Var4.v();
                    return;
                }
                return;
            }
            return;
        }
        obj.getClass();
        float floatValue = ((Float) obj).floatValue();
        db3 db3Var5 = (db3) v50Var;
        if (db3Var5.K != floatValue) {
            db3Var5.K = floatValue;
            if (db3Var5.p()) {
                db3Var5.t.a.setVolume(db3Var5.K);
            }
        }
    }

    @Override
    public final void g0(Exception exc) {
        log.e("MediaCodecAudioRenderer", "Audio codec error", exc);
        e17 e17Var = this.e1;
        Handler handler = (Handler) e17Var.b;
        if (handler != null) {
            handler.post(new g50(e17Var, exc, (byte) 0));
        }
    }

    @Override
    public final void h0(long j, long j2, String str) {
        e17 e17Var = this.e1;
        Handler handler = (Handler) e17Var.b;
        if (handler != null) {
            handler.post(new k50(e17Var, str, j, j2, (byte) 0));
        }
    }

    @Override
    public final String i() {
        return "MediaCodecAudioRenderer";
    }

    @Override
    public final void i0(xk2 xk2Var) {
        e17 e17Var = this.e1;
        Handler handler = (Handler) e17Var.b;
        if (handler != null) {
            handler.post(new e20(e17Var, xk2Var, (byte) 4));
        }
    }

    @Override
    public final xk8 j() {
        return ((db3) this.f1).x;
    }

    @Override
    public final void j0(String str) {
        e17 e17Var = this.e1;
        Handler handler = (Handler) e17Var.b;
        if (handler != null) {
            handler.post(new e20(e17Var, str, (byte) 3));
        }
    }

    @Override
    public final ma3 k0(oj3 oj3Var) {
        qq4 qq4Var = (qq4) oj3Var.c;
        qq4Var.getClass();
        this.l1 = qq4Var;
        ma3 k0 = super.k0(oj3Var);
        e17 e17Var = this.e1;
        Handler handler = (Handler) e17Var.b;
        if (handler != null) {
            handler.post(new ft6(e17Var, qq4Var, k0, (byte) 13));
        }
        return k0;
    }

    @Override
    public final boolean l() {
        if (this.N0) {
            db3 db3Var = (db3) this.f1;
            if (db3Var.p()) {
                if (db3Var.O && !db3Var.n()) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    @Override
    public final void l0(qq4 qq4Var, MediaFormat mediaFormat) {
        int i;
        boolean z;
        int integer;
        qq4 qq4Var2 = this.m1;
        boolean z2 = true;
        sr5 sr5Var = null;
        if (qq4Var2 != null) {
            qq4Var = qq4Var2;
        } else if (this.f0 != null) {
            mediaFormat.getClass();
            String str = qq4Var.t;
            int i2 = qq4Var.N;
            if ("audio/raw".equals(str)) {
                i = qq4Var.Q;
            } else if (Build.VERSION.SDK_INT >= 24 && mediaFormat.containsKey("pcm-encoding")) {
                i = mediaFormat.getInteger("pcm-encoding");
            } else if (mediaFormat.containsKey("v-bits-per-sample")) {
                i = pjf.H(mediaFormat.getInteger("v-bits-per-sample"), ByteOrder.LITTLE_ENDIAN);
            } else {
                i = 2;
            }
            int integer2 = mediaFormat.getInteger("channel-count");
            int i3 = qq4Var.O;
            if (i3 == -1 || i2 != integer2) {
                i3 = -1;
            }
            if (mediaFormat.containsKey("channel-mask") && (integer = mediaFormat.getInteger("channel-mask")) != 0 && Integer.bitCount(integer) == integer2) {
                i3 = integer;
            }
            pq4 pq4Var = new pq4();
            pq4Var.s = rj7.n("audio/raw");
            pq4Var.P = i;
            pq4Var.Q = qq4Var.R;
            pq4Var.R = qq4Var.S;
            pq4Var.l = qq4Var.m;
            pq4Var.a = qq4Var.a;
            pq4Var.b = qq4Var.b;
            pq4Var.c = vr5.q(qq4Var.c);
            pq4Var.d = qq4Var.d;
            pq4Var.e = qq4Var.e;
            pq4Var.f = qq4Var.f;
            pq4Var.M = integer2;
            pq4Var.N = i3;
            pq4Var.O = mediaFormat.getInteger("sample-rate");
            qq4Var = new qq4(pq4Var);
            boolean z3 = this.j1;
            int i4 = qq4Var.N;
            if (z3 && i4 == 6 && i2 < 6) {
                if (i2 >= 0) {
                    z = true;
                } else {
                    z = false;
                }
                a7i.c(i2, "Invalid initialCapacity: %s", z);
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
                            xi7.j("cannot store more than MAX_VALUE elements");
                            return;
                        }
                    }
                    int[] iArr2 = iArr;
                    iArr[i6] = i5;
                    i5++;
                    i6 = i7;
                    iArr = iArr2;
                }
                sr5Var = i6 == 0 ? sr5.c : new sr5(iArr, i6);
            } else if (this.k1) {
                if (i4 != 3) {
                    if (i4 != 5) {
                        if (i4 != 6) {
                            if (i4 != 7) {
                                if (i4 != 8) {
                                    sr5 sr5Var2 = pxf.a;
                                } else {
                                    sr5Var = pxf.e;
                                }
                            } else {
                                sr5Var = pxf.d;
                            }
                        } else {
                            sr5Var = pxf.c;
                        }
                    } else {
                        sr5Var = pxf.b;
                    }
                } else {
                    sr5Var = pxf.a;
                }
            }
        }
        try {
            int i9 = Build.VERSION.SDK_INT;
            v50 v50Var = this.f1;
            if (i9 >= 29) {
                if (this.A0) {
                    df9 df9Var = this.d;
                    df9Var.getClass();
                    if (df9Var.a != 0) {
                        df9 df9Var2 = this.d;
                        df9Var2.getClass();
                        byte b = df9Var2.a;
                        db3 db3Var = (db3) v50Var;
                        if (i9 < 29) {
                            z2 = false;
                        }
                        a7i.q(z2);
                        db3Var.i = b;
                    }
                }
                db3 db3Var2 = (db3) v50Var;
                if (i9 < 29) {
                    z2 = false;
                }
                a7i.q(z2);
                db3Var2.i = (byte) 0;
            }
            sca scaVar = new sca(qq4Var);
            scaVar.c = sr5Var;
            scaVar.d = this.J;
            scaVar.e = this.K;
            ((db3) v50Var).c(scaVar.e());
            G0(this.g0);
        } catch (q50 e) {
            throw e(e, e.a, false, 5001);
        }
    }

    @Override
    public final boolean m() {
        if (((db3) this.f1).n()) {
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
        ((db3) this.f1).J = j;
    }

    @Override
    public final void o() {
        e17 e17Var = this.e1;
        this.p1 = true;
        this.l1 = null;
        this.u1 = -9223372036854775807L;
        this.r1 = false;
        try {
            ((db3) this.f1).f();
            super.o();
        } finally {
            e17Var.e(this.R0);
        }
    }

    @Override
    public final void o0() {
        ((db3) this.f1).G = true;
    }

    @Override
    public final void p(boolean z, boolean z2) {
        ?? obj = new Object();
        this.R0 = obj;
        e17 e17Var = this.e1;
        Handler handler = (Handler) e17Var.b;
        if (handler != null) {
            handler.post(new h50(e17Var, obj, (byte) 1));
        }
        df9 df9Var = this.d;
        df9Var.getClass();
        boolean z3 = df9Var.b;
        v50 v50Var = this.f1;
        if (z3) {
            db3 db3Var = (db3) v50Var;
            a7i.q(db3Var.S);
            if (!db3Var.Y) {
                db3Var.Y = true;
                db3Var.v();
            }
        } else {
            db3 db3Var2 = (db3) v50Var;
            if (db3Var2.Y) {
                db3Var2.Y = false;
                db3Var2.v();
            }
        }
        sl8 sl8Var = this.f;
        sl8Var.getClass();
        db3 db3Var3 = (db3) v50Var;
        db3Var3.m = sl8Var;
        xjb xjbVar = this.h;
        xjbVar.getClass();
        ((k60) db3Var3.r).f = xjbVar;
        db3Var3.n = new lh3(this, (byte) 22);
    }

    @Override
    public final long q() {
        if (this.n == 2) {
            M0();
        }
        return this.n1;
    }

    @Override
    public final void r(long j, boolean z, boolean z2) {
        super.r(j, z, z2);
        ((db3) this.f1).f();
        this.n1 = j;
        this.u1 = -9223372036854775807L;
        this.v1 = -9223372036854775807L;
        this.w1 = false;
        this.q1 = false;
        this.r1 = false;
        this.o1 = true;
    }

    @Override
    public final boolean r0(long j, long j2, oq6 oq6Var, ByteBuffer byteBuffer, int i, int i2, int i3, long j3, boolean z, boolean z2, qq4 qq4Var) {
        pq6 pq6Var;
        int i4;
        int i5;
        byteBuffer.getClass();
        this.u1 = -9223372036854775807L;
        if (this.m1 != null && (i2 & 2) != 0) {
            oq6Var.getClass();
            oq6Var.c(i);
            return true;
        } else if (z) {
            if (oq6Var != null) {
                oq6Var.c(i);
            }
            this.R0.f += i3;
            ((db3) this.f1).G = true;
            return true;
        } else {
            try {
                try {
                    pq6Var = this;
                    try {
                        zg zgVar = new zg(pq6Var, byteBuffer, j3, i3);
                        if (oq6Var != null) {
                            oq6Var.i(zgVar);
                        } else {
                            zgVar.run();
                        }
                        if (pq6Var.h1.get()) {
                            if (oq6Var != null) {
                                oq6Var.c(i);
                            }
                            pq6Var.R0.e += i3;
                            return true;
                        }
                        pq6Var.u1 = j3;
                        return false;
                    } catch (r50 e) {
                        e = e;
                        r50 r50Var = e;
                        qq4 qq4Var2 = pq6Var.l1;
                        if (pq6Var.A0) {
                            df9 df9Var = pq6Var.d;
                            df9Var.getClass();
                            if (df9Var.a != 0) {
                                i5 = 5004;
                                throw pq6Var.e(r50Var, qq4Var2, r50Var.a, i5);
                            }
                        }
                        i5 = 5001;
                        throw pq6Var.e(r50Var, qq4Var2, r50Var.a, i5);
                    } catch (u50 e2) {
                        e = e2;
                        u50 u50Var = e;
                        if (pq6Var.A0) {
                            df9 df9Var2 = pq6Var.d;
                            df9Var2.getClass();
                            if (df9Var2.a != 0) {
                                i4 = 5003;
                                throw pq6Var.e(u50Var, qq4Var, u50Var.b, i4);
                            }
                        }
                        i4 = 5002;
                        throw pq6Var.e(u50Var, qq4Var, u50Var.b, i4);
                    }
                } catch (RuntimeException e3) {
                    throw e3;
                } catch (Exception e4) {
                    qba.p(e4);
                    return false;
                }
            } catch (r50 e5) {
                e = e5;
                pq6Var = this;
            } catch (u50 e6) {
                e = e6;
                pq6Var = this;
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
        hm6 hm6Var;
        ((k60) ((db3) this.f1).r).d();
        if (Build.VERSION.SDK_INT >= 35 && (hm6Var = this.g1) != null) {
            hm6Var.b();
        }
    }

    @Override
    public final void u0() {
        int i;
        try {
            ((db3) this.f1).t();
            long j = this.S0.h;
            if (j != -9223372036854775807L) {
                this.u1 = j;
            }
        } catch (u50 e) {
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
        v50 v50Var = this.f1;
        this.q1 = false;
        this.r1 = false;
        this.u1 = -9223372036854775807L;
        try {
            this.A0 = false;
            v0();
            t0();
            os2.D(this.a0, null);
            this.a0 = null;
        } finally {
            if (this.p1) {
                this.p1 = false;
                ((db3) v50Var).w();
            }
        }
    }

    @Override
    public final void w() {
        ((db3) this.f1).r();
        this.t1 = true;
    }

    @Override
    public final void x() {
        M0();
        this.t1 = false;
        ((db3) this.f1).q();
        this.r1 = false;
        this.v1 = -9223372036854775807L;
        this.w1 = false;
    }

    @Override
    public final mq6 h() {
        return this;
    }
}
