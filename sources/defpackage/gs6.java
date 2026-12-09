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
public class gs6 extends ms6 implements ds6 {
    public final Context a1;
    public final jj2 b1;
    public final f50 c1;
    public final co6 d1;
    public final AtomicBoolean e1;
    public int f1;
    public boolean g1;
    public boolean h1;
    public ur4 i1;
    public ur4 j1;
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

    public gs6(Context context, es6 es6Var, Handler handler, w84 w84Var, f50 f50Var) {
        super(context.getApplicationContext(), 1, es6Var);
        co6 co6Var;
        if (Build.VERSION.SDK_INT >= 35) {
            co6Var = new co6();
        } else {
            co6Var = null;
        }
        this.a1 = context.getApplicationContext();
        this.c1 = f50Var;
        this.d1 = co6Var;
        this.p1 = -1000;
        this.b1 = new jj2(handler, w84Var);
        this.e1 = new AtomicBoolean();
        this.r1 = -9223372036854775807L;
        this.s1 = -9223372036854775807L;
        this.t1 = false;
    }

    public static mh9 L0(ur4 ur4Var, boolean z, f50 f50Var) {
        js6 js6Var;
        if (ur4Var.t == null) {
            au5 au5Var = cu5.b;
            return mh9.e;
        }
        if (((sc3) f50Var).j(ur4Var) != 0) {
            List e = ss6.e("audio/raw", false, false);
            if (e.isEmpty()) {
                js6Var = null;
            } else {
                js6Var = (js6) e.get(0);
            }
            if (js6Var != null) {
                return cu5.u(js6Var);
            }
        }
        return ss6.g(ur4Var, z, false);
    }

    @Override
    public final boolean E0(ur4 ur4Var) {
        ti9 ti9Var = this.d;
        ti9Var.getClass();
        if (ti9Var.a != 0) {
            int J0 = J0(ur4Var);
            if ((J0 & 512) != 0) {
                ti9 ti9Var2 = this.d;
                ti9Var2.getClass();
                if (ti9Var2.a == 2 || (J0 & 1024) != 0 || (ur4Var.R == 0 && ur4Var.S == 0)) {
                    return true;
                }
            }
        }
        if (((sc3) this.c1).j(ur4Var) != 0) {
            return true;
        }
        return false;
    }

    @Override
    public final int F0(defpackage.ur4 r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gs6.F0(ur4):int");
    }

    public final int J0(ur4 ur4Var) {
        t10 a;
        int i;
        sc3 sc3Var = (sc3) this.c1;
        if (sc3Var.a0) {
            a = t10.d;
        } else {
            x10 b = ((u50) sc3Var.r).b(sc3Var.i(ur4Var));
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

    public final int K0(js6 js6Var, ur4 ur4Var) {
        if ("OMX.google.raw.decoder".equals(js6Var.a) && Build.VERSION.SDK_INT == 23 && !wkc.Q(this.a1)) {
            return -1;
        }
        return ur4Var.u;
    }

    @Override
    public fc3 M(js6 js6Var, ur4 ur4Var, ur4 ur4Var2, boolean z) {
        byte b;
        fc3 b2 = js6Var.b(ur4Var, ur4Var2);
        int i = b2.e;
        if (this.X == null && E0(ur4Var2)) {
            i |= 32768;
        }
        if (K0(js6Var, ur4Var2) > this.f1) {
            i |= 64;
        }
        int i2 = i;
        String str = js6Var.a;
        if (i2 != 0) {
            b = 0;
        } else {
            b = b2.d;
        }
        return new fc3(str, ur4Var, ur4Var2, b, i2);
    }

    public final void M0() {
        n();
        long h = ((sc3) this.c1).h();
        if (h != Long.MIN_VALUE) {
            if (!this.l1) {
                h = Math.max(this.k1, h);
            }
            this.k1 = h;
            this.l1 = false;
        }
    }

    @Override
    public final ArrayList W(ur4 ur4Var, boolean z) {
        mh9 L0 = L0(ur4Var, z, this.c1);
        HashMap hashMap = ss6.a;
        ArrayList arrayList = new ArrayList(L0);
        Collections.sort(arrayList, new s01(new ns6(this.a1, ur4Var, (byte) 0), (byte) 7));
        return arrayList;
    }

    @Override
    public final long X(long j, long j2, boolean z) {
        boolean z2;
        float f;
        sc3 sc3Var = (sc3) this.c1;
        if (sc3Var.n() && this.r1 != -9223372036854775807L) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!this.q1) {
            if (z2 || this.K0) {
                return 1000000L;
            }
        } else {
            long g = sc3Var.g();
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
    public final defpackage.dq Z(defpackage.js6 r17, defpackage.ur4 r18, android.media.MediaCrypto r19, float r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gs6.Z(js6, ur4, android.media.MediaCrypto, float):dq");
    }

    @Override
    public final void a0(bc3 bc3Var) {
        ur4 ur4Var;
        mj2 mj2Var;
        if (Build.VERSION.SDK_INT >= 29 && (ur4Var = bc3Var.a) != null && Objects.equals(ur4Var.t, "audio/opus") && this.x0) {
            ByteBuffer byteBuffer = bc3Var.f;
            byteBuffer.getClass();
            ur4 ur4Var2 = bc3Var.a;
            ur4Var2.getClass();
            int i = ur4Var2.R;
            if (byteBuffer.remaining() == 8) {
                int i2 = (int) ((byteBuffer.order(ByteOrder.LITTLE_ENDIAN).getLong() * 48000) / 1000000000);
                sc3 sc3Var = (sc3) this.c1;
                s50 s50Var = sc3Var.t;
                if (s50Var != null && s50Var.c() && (mj2Var = sc3Var.p) != null && ((a20) mj2Var.e).k) {
                    sc3Var.t.d(i, i2);
                }
            }
        }
    }

    @Override
    public final void c(pn8 pn8Var) {
        ((sc3) this.c1).C(pn8Var);
    }

    @Override
    public final void d(int i, Object obj) {
        pn8 pn8Var;
        co6 co6Var;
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
                                        ((sc3) f50Var).y((b20) obj);
                                        return;
                                    }
                                    obj.getClass();
                                    int intValue = ((Integer) obj).intValue();
                                    sc3 sc3Var = (sc3) f50Var;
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
                                ((sc3) f50Var).z(intValue2);
                                if (Build.VERSION.SDK_INT >= 35 && (co6Var = this.d1) != null) {
                                    co6Var.d(intValue2);
                                    return;
                                }
                                return;
                            }
                            obj.getClass();
                            sc3 sc3Var2 = (sc3) f50Var;
                            sc3Var2.y = ((Boolean) obj).booleanValue();
                            if (sc3Var2.E()) {
                                pn8Var = pn8.d;
                            } else {
                                pn8Var = sc3Var2.x;
                            }
                            rc3 rc3Var = new rc3(pn8Var, -9223372036854775807L, -9223372036854775807L);
                            if (sc3Var2.p()) {
                                sc3Var2.v = rc3Var;
                                return;
                            } else {
                                sc3Var2.w = rc3Var;
                                return;
                            }
                        }
                        obj.getClass();
                        this.p1 = ((Integer) obj).intValue();
                        fs6 fs6Var = this.c0;
                        if (fs6Var != null && Build.VERSION.SDK_INT >= 35) {
                            Bundle bundle = new Bundle();
                            bundle.putInt("importance", Math.max(0, -this.p1));
                            fs6Var.setParameters(bundle);
                            return;
                        }
                        return;
                    }
                    AudioDeviceInfo audioDeviceInfo = (AudioDeviceInfo) obj;
                    sc3 sc3Var3 = (sc3) f50Var;
                    sc3Var3.W = audioDeviceInfo;
                    s50 s50Var = sc3Var3.t;
                    if (s50Var != null) {
                        s50Var.a.setPreferredDevice(audioDeviceInfo);
                        return;
                    }
                    return;
                }
                dc0 dc0Var = (dc0) obj;
                dc0Var.getClass();
                ((sc3) f50Var).A(dc0Var);
                return;
            }
            y00 y00Var = (y00) obj;
            y00Var.getClass();
            sc3 sc3Var4 = (sc3) f50Var;
            if (!sc3Var4.u.equals(y00Var)) {
                sc3Var4.u = y00Var;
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
        sc3 sc3Var5 = (sc3) f50Var;
        if (sc3Var5.K != floatValue) {
            sc3Var5.K = floatValue;
            if (sc3Var5.p()) {
                sc3Var5.t.a.setVolume(sc3Var5.K);
            }
        }
    }

    @Override
    public final void g0(Exception exc) {
        ood.d("MediaCodecAudioRenderer", "Audio codec error", exc);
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
            handler.post(new f40(jj2Var, pm2Var, (byte) 3));
        }
    }

    @Override
    public final pn8 j() {
        return ((sc3) this.c1).x;
    }

    @Override
    public final void j0(String str) {
        jj2 jj2Var = this.b1;
        Handler handler = (Handler) jj2Var.b;
        if (handler != null) {
            handler.post(new f40(jj2Var, str, (byte) 2));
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
    public final fc3 k0(dq4 dq4Var) {
        ur4 ur4Var = (ur4) dq4Var.c;
        ur4Var.getClass();
        this.i1 = ur4Var;
        fc3 k0 = super.k0(dq4Var);
        jj2 jj2Var = this.b1;
        Handler handler = (Handler) jj2Var.b;
        if (handler != null) {
            handler.post(new wx6(jj2Var, ur4Var, k0, (byte) 13));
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
    public final void l0(ur4 ur4Var, MediaFormat mediaFormat) {
        int i;
        boolean z;
        int integer;
        ur4 ur4Var2 = this.j1;
        boolean z2 = true;
        yt5 yt5Var = null;
        if (ur4Var2 != null) {
            ur4Var = ur4Var2;
        } else if (this.c0 != null) {
            mediaFormat.getClass();
            String str = ur4Var.t;
            int i2 = ur4Var.N;
            if ("audio/raw".equals(str)) {
                i = ur4Var.Q;
            } else if (Build.VERSION.SDK_INT >= 24 && mediaFormat.containsKey("pcm-encoding")) {
                i = mediaFormat.getInteger("pcm-encoding");
            } else if (mediaFormat.containsKey("v-bits-per-sample")) {
                i = wkc.F(mediaFormat.getInteger("v-bits-per-sample"), ByteOrder.LITTLE_ENDIAN);
            } else {
                i = 2;
            }
            int integer2 = mediaFormat.getInteger("channel-count");
            int i3 = ur4Var.O;
            if (i3 == -1 || i2 != integer2) {
                i3 = -1;
            }
            if (mediaFormat.containsKey("channel-mask") && (integer = mediaFormat.getInteger("channel-mask")) != 0 && Integer.bitCount(integer) == integer2) {
                i3 = integer;
            }
            tr4 tr4Var = new tr4();
            tr4Var.s = gm7.n("audio/raw");
            tr4Var.P = i;
            tr4Var.Q = ur4Var.R;
            tr4Var.R = ur4Var.S;
            tr4Var.l = ur4Var.m;
            tr4Var.a = ur4Var.a;
            tr4Var.b = ur4Var.b;
            tr4Var.c = cu5.q(ur4Var.c);
            tr4Var.d = ur4Var.d;
            tr4Var.e = ur4Var.e;
            tr4Var.f = ur4Var.f;
            tr4Var.M = integer2;
            tr4Var.N = i3;
            tr4Var.O = mediaFormat.getInteger("sample-rate");
            ur4Var = new ur4(tr4Var);
            boolean z3 = this.g1;
            int i4 = ur4Var.N;
            if (z3 && i4 == 6 && i2 < 6) {
                if (i2 >= 0) {
                    z = true;
                } else {
                    z = false;
                }
                p5f.c(i2, "Invalid initialCapacity: %s", z);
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
                            w47.b("cannot store more than MAX_VALUE elements");
                            return;
                        }
                    }
                    int[] iArr2 = iArr;
                    iArr[i6] = i5;
                    i5++;
                    i6 = i7;
                    iArr = iArr2;
                }
                yt5Var = i6 == 0 ? yt5.c : new yt5(iArr, i6);
            } else if (this.h1) {
                if (i4 != 3) {
                    if (i4 != 5) {
                        if (i4 != 6) {
                            if (i4 != 7) {
                                if (i4 != 8) {
                                    yt5 yt5Var2 = gxc.a;
                                } else {
                                    yt5Var = gxc.e;
                                }
                            } else {
                                yt5Var = gxc.d;
                            }
                        } else {
                            yt5Var = gxc.c;
                        }
                    } else {
                        yt5Var = gxc.b;
                    }
                } else {
                    yt5Var = gxc.a;
                }
            }
        }
        try {
            int i9 = Build.VERSION.SDK_INT;
            f50 f50Var = this.c1;
            if (i9 >= 29) {
                if (this.x0) {
                    ti9 ti9Var = this.d;
                    ti9Var.getClass();
                    if (ti9Var.a != 0) {
                        ti9 ti9Var2 = this.d;
                        ti9Var2.getClass();
                        byte b = ti9Var2.a;
                        sc3 sc3Var = (sc3) f50Var;
                        if (i9 < 29) {
                            z2 = false;
                        }
                        p5f.p(z2);
                        sc3Var.i = b;
                    }
                }
                sc3 sc3Var2 = (sc3) f50Var;
                if (i9 < 29) {
                    z2 = false;
                }
                p5f.p(z2);
                sc3Var2.i = (byte) 0;
            }
            uga ugaVar = new uga(ur4Var);
            ugaVar.c = yt5Var;
            ugaVar.d = this.G;
            ugaVar.e = this.H;
            ((sc3) f50Var).c(ugaVar.g());
            G0(this.d0);
        } catch (a50 e) {
            throw e(e, e.a, false, 5001);
        }
    }

    @Override
    public final void m0(long j) {
        ((sc3) this.c1).J = j;
    }

    @Override
    public final boolean n() {
        if (this.K0) {
            sc3 sc3Var = (sc3) this.c1;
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
    public final boolean o() {
        if (((sc3) this.c1).n()) {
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
        ((sc3) this.c1).G = true;
    }

    @Override
    public final void q() {
        jj2 jj2Var = this.b1;
        this.m1 = true;
        this.i1 = null;
        this.r1 = -9223372036854775807L;
        this.o1 = false;
        try {
            ((sc3) this.c1).f();
            super.q();
        } finally {
            jj2Var.h(this.O0);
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
        ti9 ti9Var = this.d;
        ti9Var.getClass();
        boolean z3 = ti9Var.b;
        f50 f50Var = this.c1;
        if (z3) {
            sc3 sc3Var = (sc3) f50Var;
            p5f.p(sc3Var.S);
            if (!sc3Var.Y) {
                sc3Var.Y = true;
                sc3Var.v();
            }
        } else {
            sc3 sc3Var2 = (sc3) f50Var;
            if (sc3Var2.Y) {
                sc3Var2.Y = false;
                sc3Var2.v();
            }
        }
        jo8 jo8Var = this.f;
        jo8Var.getClass();
        sc3 sc3Var3 = (sc3) f50Var;
        sc3Var3.m = jo8Var;
        ipb ipbVar = this.h;
        ipbVar.getClass();
        ((u50) sc3Var3.r).f = ipbVar;
        sc3Var3.n = new so4(this, (byte) 15);
    }

    @Override
    public final boolean r0(long j, long j2, fs6 fs6Var, ByteBuffer byteBuffer, int i, int i2, int i3, long j3, boolean z, boolean z2, ur4 ur4Var) {
        gs6 gs6Var;
        int i4;
        int i5;
        byteBuffer.getClass();
        this.r1 = -9223372036854775807L;
        if (this.j1 != null && (i2 & 2) != 0) {
            fs6Var.getClass();
            fs6Var.d(i);
            return true;
        } else if (z) {
            if (fs6Var != null) {
                fs6Var.d(i);
            }
            this.O0.f += i3;
            ((sc3) this.c1).G = true;
            return true;
        } else {
            try {
                try {
                    gs6Var = this;
                    try {
                        ag agVar = new ag(gs6Var, byteBuffer, j3, i3);
                        if (fs6Var != null) {
                            fs6Var.i(agVar);
                        } else {
                            agVar.run();
                        }
                        if (gs6Var.e1.get()) {
                            if (fs6Var != null) {
                                fs6Var.d(i);
                            }
                            gs6Var.O0.e += i3;
                            return true;
                        }
                        gs6Var.r1 = j3;
                        return false;
                    } catch (b50 e) {
                        e = e;
                        b50 b50Var = e;
                        ur4 ur4Var2 = gs6Var.i1;
                        if (gs6Var.x0) {
                            ti9 ti9Var = gs6Var.d;
                            ti9Var.getClass();
                            if (ti9Var.a != 0) {
                                i5 = 5004;
                                throw gs6Var.e(b50Var, ur4Var2, b50Var.a, i5);
                            }
                        }
                        i5 = 5001;
                        throw gs6Var.e(b50Var, ur4Var2, b50Var.a, i5);
                    } catch (e50 e2) {
                        e = e2;
                        e50 e50Var = e;
                        if (gs6Var.x0) {
                            ti9 ti9Var2 = gs6Var.d;
                            ti9Var2.getClass();
                            if (ti9Var2.a != 0) {
                                i4 = 5003;
                                throw gs6Var.e(e50Var, ur4Var, e50Var.b, i4);
                            }
                        }
                        i4 = 5002;
                        throw gs6Var.e(e50Var, ur4Var, e50Var.b, i4);
                    }
                } catch (RuntimeException e3) {
                    throw e3;
                } catch (Exception e4) {
                    zma.k(e4);
                    return false;
                }
            } catch (b50 e5) {
                e = e5;
                gs6Var = this;
            } catch (e50 e6) {
                e = e6;
                gs6Var = this;
            }
        }
    }

    @Override
    public final void s(long j, boolean z, boolean z2) {
        super.s(j, z, z2);
        ((sc3) this.c1).f();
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
        co6 co6Var;
        ((u50) ((sc3) this.c1).r).d();
        if (Build.VERSION.SDK_INT >= 35 && (co6Var = this.d1) != null) {
            co6Var.b();
        }
    }

    @Override
    public final void u0() {
        int i;
        try {
            ((sc3) this.c1).t();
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
            lu2.C(this.X, null);
            this.X = null;
        } finally {
            if (this.m1) {
                this.m1 = false;
                ((sc3) f50Var).w();
            }
        }
    }

    @Override
    public final void w() {
        ((sc3) this.c1).r();
        this.q1 = true;
    }

    @Override
    public final void x() {
        M0();
        this.q1 = false;
        ((sc3) this.c1).q();
        this.o1 = false;
        this.s1 = -9223372036854775807L;
        this.t1 = false;
    }

    @Override
    public final ds6 h() {
        return this;
    }
}
