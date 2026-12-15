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
public class dt6 extends kt6 implements at6 {
    public final Context a1;
    public final vj2 b1;
    public final g50 c1;
    public final ap6 d1;
    public final AtomicBoolean e1;
    public int f1;
    public boolean g1;
    public boolean h1;
    public is4 i1;
    public is4 j1;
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

    public dt6(Context context, bt6 bt6Var, Handler handler, m94 m94Var, g50 g50Var) {
        super(context.getApplicationContext(), 1, bt6Var);
        ap6 ap6Var;
        if (Build.VERSION.SDK_INT >= 35) {
            ap6Var = new ap6();
        } else {
            ap6Var = null;
        }
        this.a1 = context.getApplicationContext();
        this.c1 = g50Var;
        this.d1 = ap6Var;
        this.p1 = -1000;
        this.b1 = new vj2(handler, m94Var);
        this.e1 = new AtomicBoolean();
        this.r1 = -9223372036854775807L;
        this.s1 = -9223372036854775807L;
        this.t1 = false;
    }

    public static ji9 L0(is4 is4Var, boolean z, g50 g50Var) {
        gt6 gt6Var;
        if (is4Var.t == null) {
            xu5 xu5Var = zu5.b;
            return ji9.e;
        }
        if (((ed3) g50Var).j(is4Var) != 0) {
            List e = pt6.e("audio/raw", false, false);
            if (e.isEmpty()) {
                gt6Var = null;
            } else {
                gt6Var = (gt6) e.get(0);
            }
            if (gt6Var != null) {
                return zu5.u(gt6Var);
            }
        }
        return pt6.g(is4Var, z, false);
    }

    @Override
    public final boolean E0(is4 is4Var) {
        qj9 qj9Var = this.d;
        qj9Var.getClass();
        if (qj9Var.a != 0) {
            int J0 = J0(is4Var);
            if ((J0 & 512) != 0) {
                qj9 qj9Var2 = this.d;
                qj9Var2.getClass();
                if (qj9Var2.a == 2 || (J0 & 1024) != 0 || (is4Var.R == 0 && is4Var.S == 0)) {
                    return true;
                }
            }
        }
        if (((ed3) this.c1).j(is4Var) != 0) {
            return true;
        }
        return false;
    }

    @Override
    public final int F0(defpackage.is4 r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dt6.F0(is4):int");
    }

    public final int J0(is4 is4Var) {
        s10 a;
        int i;
        ed3 ed3Var = (ed3) this.c1;
        if (ed3Var.a0) {
            a = s10.d;
        } else {
            w10 b = ((v50) ed3Var.r).b(ed3Var.i(is4Var));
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

    public final int K0(gt6 gt6Var, is4 is4Var) {
        if ("OMX.google.raw.decoder".equals(gt6Var.a) && Build.VERSION.SDK_INT == 23 && !pmc.Q(this.a1)) {
            return -1;
        }
        return is4Var.u;
    }

    @Override
    public rc3 M(gt6 gt6Var, is4 is4Var, is4 is4Var2, boolean z) {
        byte b;
        rc3 b2 = gt6Var.b(is4Var, is4Var2);
        int i = b2.e;
        if (this.X == null && E0(is4Var2)) {
            i |= 32768;
        }
        if (K0(gt6Var, is4Var2) > this.f1) {
            i |= 64;
        }
        int i2 = i;
        String str = gt6Var.a;
        if (i2 != 0) {
            b = 0;
        } else {
            b = b2.d;
        }
        return new rc3(str, is4Var, is4Var2, b, i2);
    }

    public final void M0() {
        n();
        long h = ((ed3) this.c1).h();
        if (h != Long.MIN_VALUE) {
            if (!this.l1) {
                h = Math.max(this.k1, h);
            }
            this.k1 = h;
            this.l1 = false;
        }
    }

    @Override
    public final ArrayList W(is4 is4Var, boolean z) {
        ji9 L0 = L0(is4Var, z, this.c1);
        HashMap hashMap = pt6.a;
        ArrayList arrayList = new ArrayList(L0);
        Collections.sort(arrayList, new s01(new ht6(this.a1, is4Var, (byte) 1), (byte) 6));
        return arrayList;
    }

    @Override
    public final long X(long j, long j2, boolean z) {
        boolean z2;
        float f;
        ed3 ed3Var = (ed3) this.c1;
        if (ed3Var.n() && this.r1 != -9223372036854775807L) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!this.q1) {
            if (z2 || this.K0) {
                return 1000000L;
            }
        } else {
            long g = ed3Var.g();
            if (this.o1 && z2 && g != -9223372036854775807L) {
                float min = (float) Math.min(g, this.r1 - j);
                if (e() != null) {
                    f = e().a;
                } else {
                    f = 1.0f;
                }
                return Math.max(10000L, (min / f) / 2.0f);
            }
        }
        return 10000L;
    }

    @Override
    public final defpackage.eq Z(defpackage.gt6 r17, defpackage.is4 r18, android.media.MediaCrypto r19, float r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dt6.Z(gt6, is4, android.media.MediaCrypto, float):eq");
    }

    @Override
    public final void a0(nc3 nc3Var) {
        is4 is4Var;
        yj2 yj2Var;
        if (Build.VERSION.SDK_INT >= 29 && (is4Var = nc3Var.a) != null && Objects.equals(is4Var.t, "audio/opus") && this.x0) {
            ByteBuffer byteBuffer = nc3Var.f;
            byteBuffer.getClass();
            is4 is4Var2 = nc3Var.a;
            is4Var2.getClass();
            int i = is4Var2.R;
            if (byteBuffer.remaining() == 8) {
                int i2 = (int) ((byteBuffer.order(ByteOrder.LITTLE_ENDIAN).getLong() * 48000) / 1000000000);
                ed3 ed3Var = (ed3) this.c1;
                t50 t50Var = ed3Var.t;
                if (t50Var != null && t50Var.c() && (yj2Var = ed3Var.p) != null && ((z10) yj2Var.e).k) {
                    ed3Var.t.d(i, i2);
                }
            }
        }
    }

    @Override
    public final void b(jo8 jo8Var) {
        ((ed3) this.c1).C(jo8Var);
    }

    @Override
    public final void d(int i, Object obj) {
        jo8 jo8Var;
        ap6 ap6Var;
        g50 g50Var = this.c1;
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
                                        ((ed3) g50Var).y((a20) obj);
                                        return;
                                    }
                                    obj.getClass();
                                    int intValue = ((Integer) obj).intValue();
                                    ed3 ed3Var = (ed3) g50Var;
                                    if (intValue == 0 || intValue == -1) {
                                        intValue = -1;
                                    }
                                    if (ed3Var.X != intValue) {
                                        ed3Var.X = intValue;
                                        ed3Var.v();
                                        return;
                                    }
                                    return;
                                }
                                obj.getClass();
                                int intValue2 = ((Integer) obj).intValue();
                                ((ed3) g50Var).z(intValue2);
                                if (Build.VERSION.SDK_INT >= 35 && (ap6Var = this.d1) != null) {
                                    ap6Var.d(intValue2);
                                    return;
                                }
                                return;
                            }
                            obj.getClass();
                            ed3 ed3Var2 = (ed3) g50Var;
                            ed3Var2.y = ((Boolean) obj).booleanValue();
                            if (ed3Var2.E()) {
                                jo8Var = jo8.d;
                            } else {
                                jo8Var = ed3Var2.x;
                            }
                            dd3 dd3Var = new dd3(jo8Var, -9223372036854775807L, -9223372036854775807L);
                            if (ed3Var2.p()) {
                                ed3Var2.v = dd3Var;
                                return;
                            } else {
                                ed3Var2.w = dd3Var;
                                return;
                            }
                        }
                        obj.getClass();
                        this.p1 = ((Integer) obj).intValue();
                        ct6 ct6Var = this.c0;
                        if (ct6Var != null && Build.VERSION.SDK_INT >= 35) {
                            Bundle bundle = new Bundle();
                            bundle.putInt("importance", Math.max(0, -this.p1));
                            ct6Var.setParameters(bundle);
                            return;
                        }
                        return;
                    }
                    AudioDeviceInfo audioDeviceInfo = (AudioDeviceInfo) obj;
                    ed3 ed3Var3 = (ed3) g50Var;
                    ed3Var3.W = audioDeviceInfo;
                    t50 t50Var = ed3Var3.t;
                    if (t50Var != null) {
                        t50Var.a.setPreferredDevice(audioDeviceInfo);
                        return;
                    }
                    return;
                }
                ec0 ec0Var = (ec0) obj;
                ec0Var.getClass();
                ((ed3) g50Var).A(ec0Var);
                return;
            }
            y00 y00Var = (y00) obj;
            y00Var.getClass();
            ed3 ed3Var4 = (ed3) g50Var;
            if (!ed3Var4.u.equals(y00Var)) {
                ed3Var4.u = y00Var;
                if (!ed3Var4.Y) {
                    ed3Var4.v();
                    return;
                }
                return;
            }
            return;
        }
        obj.getClass();
        float floatValue = ((Float) obj).floatValue();
        ed3 ed3Var5 = (ed3) g50Var;
        if (ed3Var5.K != floatValue) {
            ed3Var5.K = floatValue;
            if (ed3Var5.p()) {
                ed3Var5.t.a.setVolume(ed3Var5.K);
            }
        }
    }

    @Override
    public final jo8 e() {
        return ((ed3) this.c1).x;
    }

    @Override
    public final long f() {
        if (this.n == 2) {
            M0();
        }
        return this.k1;
    }

    @Override
    public final boolean g() {
        boolean z = this.n1;
        this.n1 = false;
        return z;
    }

    @Override
    public final void g0(Exception exc) {
        lqd.d("MediaCodecAudioRenderer", "Audio codec error", exc);
        vj2 vj2Var = this.b1;
        Handler handler = (Handler) vj2Var.b;
        if (handler != null) {
            handler.post(new s40(vj2Var, exc, (byte) 0));
        }
    }

    @Override
    public final void h0(long j, long j2, String str) {
        vj2 vj2Var = this.b1;
        Handler handler = (Handler) vj2Var.b;
        if (handler != null) {
            handler.post(new w40(vj2Var, str, j, j2, (byte) 0));
        }
    }

    @Override
    public final void i0(bn2 bn2Var) {
        vj2 vj2Var = this.b1;
        Handler handler = (Handler) vj2Var.b;
        if (handler != null) {
            handler.post(new d40(vj2Var, bn2Var, (byte) 3));
        }
    }

    @Override
    public final void j0(String str) {
        vj2 vj2Var = this.b1;
        Handler handler = (Handler) vj2Var.b;
        if (handler != null) {
            handler.post(new d40(vj2Var, str, (byte) 2));
        }
    }

    @Override
    public final rc3 k0(rq4 rq4Var) {
        is4 is4Var = (is4) rq4Var.c;
        is4Var.getClass();
        this.i1 = is4Var;
        rc3 k0 = super.k0(rq4Var);
        vj2 vj2Var = this.b1;
        Handler handler = (Handler) vj2Var.b;
        if (handler != null) {
            handler.post(new jy6(vj2Var, is4Var, k0, (byte) 12));
        }
        return k0;
    }

    @Override
    public final String l() {
        return "MediaCodecAudioRenderer";
    }

    @Override
    public final void l0(is4 is4Var, MediaFormat mediaFormat) {
        int i;
        boolean z;
        int integer;
        is4 is4Var2 = this.j1;
        boolean z2 = true;
        vu5 vu5Var = null;
        if (is4Var2 != null) {
            is4Var = is4Var2;
        } else if (this.c0 != null) {
            mediaFormat.getClass();
            String str = is4Var.t;
            int i2 = is4Var.N;
            if ("audio/raw".equals(str)) {
                i = is4Var.Q;
            } else if (Build.VERSION.SDK_INT >= 24 && mediaFormat.containsKey("pcm-encoding")) {
                i = mediaFormat.getInteger("pcm-encoding");
            } else if (mediaFormat.containsKey("v-bits-per-sample")) {
                i = pmc.F(mediaFormat.getInteger("v-bits-per-sample"), ByteOrder.LITTLE_ENDIAN);
            } else {
                i = 2;
            }
            int integer2 = mediaFormat.getInteger("channel-count");
            int i3 = is4Var.O;
            if (i3 == -1 || i2 != integer2) {
                i3 = -1;
            }
            if (mediaFormat.containsKey("channel-mask") && (integer = mediaFormat.getInteger("channel-mask")) != 0 && Integer.bitCount(integer) == integer2) {
                i3 = integer;
            }
            hs4 hs4Var = new hs4();
            hs4Var.s = um7.n("audio/raw");
            hs4Var.P = i;
            hs4Var.Q = is4Var.R;
            hs4Var.R = is4Var.S;
            hs4Var.l = is4Var.m;
            hs4Var.a = is4Var.a;
            hs4Var.b = is4Var.b;
            hs4Var.c = zu5.q(is4Var.c);
            hs4Var.d = is4Var.d;
            hs4Var.e = is4Var.e;
            hs4Var.f = is4Var.f;
            hs4Var.M = integer2;
            hs4Var.N = i3;
            hs4Var.O = mediaFormat.getInteger("sample-rate");
            is4Var = new is4(hs4Var);
            boolean z3 = this.g1;
            int i4 = is4Var.N;
            if (z3 && i4 == 6 && i2 < 6) {
                if (i2 >= 0) {
                    z = true;
                } else {
                    z = false;
                }
                m7f.c(i2, "Invalid initialCapacity: %s", z);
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
                            j57.a("cannot store more than MAX_VALUE elements");
                            return;
                        }
                    }
                    int[] iArr2 = iArr;
                    iArr[i6] = i5;
                    i5++;
                    i6 = i7;
                    iArr = iArr2;
                }
                vu5Var = i6 == 0 ? vu5.c : new vu5(iArr, i6);
            } else if (this.h1) {
                if (i4 != 3) {
                    if (i4 != 5) {
                        if (i4 != 6) {
                            if (i4 != 7) {
                                if (i4 != 8) {
                                    vu5 vu5Var2 = bzc.a;
                                } else {
                                    vu5Var = bzc.e;
                                }
                            } else {
                                vu5Var = bzc.d;
                            }
                        } else {
                            vu5Var = bzc.c;
                        }
                    } else {
                        vu5Var = bzc.b;
                    }
                } else {
                    vu5Var = bzc.a;
                }
            }
        }
        try {
            int i9 = Build.VERSION.SDK_INT;
            g50 g50Var = this.c1;
            if (i9 >= 29) {
                if (this.x0) {
                    qj9 qj9Var = this.d;
                    qj9Var.getClass();
                    if (qj9Var.a != 0) {
                        qj9 qj9Var2 = this.d;
                        qj9Var2.getClass();
                        byte b = qj9Var2.a;
                        ed3 ed3Var = (ed3) g50Var;
                        if (i9 < 29) {
                            z2 = false;
                        }
                        m7f.p(z2);
                        ed3Var.i = b;
                    }
                }
                ed3 ed3Var2 = (ed3) g50Var;
                if (i9 < 29) {
                    z2 = false;
                }
                m7f.p(z2);
                ed3Var2.i = (byte) 0;
            }
            aia aiaVar = new aia(is4Var);
            aiaVar.c = vu5Var;
            aiaVar.d = this.G;
            aiaVar.e = this.H;
            ((ed3) g50Var).c(aiaVar.f());
            G0(this.d0);
        } catch (b50 e) {
            throw h(e, e.a, false, 5001);
        }
    }

    @Override
    public final void m0(long j) {
        ((ed3) this.c1).J = j;
    }

    @Override
    public final boolean n() {
        if (this.K0) {
            ed3 ed3Var = (ed3) this.c1;
            if (ed3Var.p()) {
                if (ed3Var.O && !ed3Var.n()) {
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
        if (((ed3) this.c1).n()) {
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
        ((ed3) this.c1).G = true;
    }

    @Override
    public final void q() {
        vj2 vj2Var = this.b1;
        this.m1 = true;
        this.i1 = null;
        this.r1 = -9223372036854775807L;
        this.o1 = false;
        try {
            ((ed3) this.c1).f();
            super.q();
        } finally {
            vj2Var.k(this.O0);
        }
    }

    @Override
    public final void r(boolean z, boolean z2) {
        ?? obj = new Object();
        this.O0 = obj;
        vj2 vj2Var = this.b1;
        Handler handler = (Handler) vj2Var.b;
        if (handler != null) {
            handler.post(new t40(vj2Var, obj, (byte) 1));
        }
        qj9 qj9Var = this.d;
        qj9Var.getClass();
        boolean z3 = qj9Var.b;
        g50 g50Var = this.c1;
        if (z3) {
            ed3 ed3Var = (ed3) g50Var;
            m7f.p(ed3Var.S);
            if (!ed3Var.Y) {
                ed3Var.Y = true;
                ed3Var.v();
            }
        } else {
            ed3 ed3Var2 = (ed3) g50Var;
            if (ed3Var2.Y) {
                ed3Var2.Y = false;
                ed3Var2.v();
            }
        }
        dp8 dp8Var = this.f;
        dp8Var.getClass();
        ed3 ed3Var3 = (ed3) g50Var;
        ed3Var3.m = dp8Var;
        arb arbVar = this.h;
        arbVar.getClass();
        ((v50) ed3Var3.r).f = arbVar;
        ed3Var3.n = new yl4(this, (byte) 16);
    }

    @Override
    public final boolean r0(long j, long j2, ct6 ct6Var, ByteBuffer byteBuffer, int i, int i2, int i3, long j3, boolean z, boolean z2, is4 is4Var) {
        dt6 dt6Var;
        int i4;
        int i5;
        byteBuffer.getClass();
        this.r1 = -9223372036854775807L;
        if (this.j1 != null && (i2 & 2) != 0) {
            ct6Var.getClass();
            ct6Var.k(i);
            return true;
        } else if (z) {
            if (ct6Var != null) {
                ct6Var.k(i);
            }
            this.O0.f += i3;
            ((ed3) this.c1).G = true;
            return true;
        } else {
            try {
                try {
                    dt6Var = this;
                    try {
                        ag agVar = new ag(dt6Var, byteBuffer, j3, i3);
                        if (ct6Var != null) {
                            ct6Var.q(agVar);
                        } else {
                            agVar.run();
                        }
                        if (dt6Var.e1.get()) {
                            if (ct6Var != null) {
                                ct6Var.k(i);
                            }
                            dt6Var.O0.e += i3;
                            return true;
                        }
                        dt6Var.r1 = j3;
                        return false;
                    } catch (c50 e) {
                        e = e;
                        c50 c50Var = e;
                        is4 is4Var2 = dt6Var.i1;
                        if (dt6Var.x0) {
                            qj9 qj9Var = dt6Var.d;
                            qj9Var.getClass();
                            if (qj9Var.a != 0) {
                                i5 = 5004;
                                throw dt6Var.h(c50Var, is4Var2, c50Var.a, i5);
                            }
                        }
                        i5 = 5001;
                        throw dt6Var.h(c50Var, is4Var2, c50Var.a, i5);
                    } catch (f50 e2) {
                        e = e2;
                        f50 f50Var = e;
                        if (dt6Var.x0) {
                            qj9 qj9Var2 = dt6Var.d;
                            qj9Var2.getClass();
                            if (qj9Var2.a != 0) {
                                i4 = 5003;
                                throw dt6Var.h(f50Var, is4Var, f50Var.b, i4);
                            }
                        }
                        i4 = 5002;
                        throw dt6Var.h(f50Var, is4Var, f50Var.b, i4);
                    }
                } catch (RuntimeException e3) {
                    throw e3;
                } catch (Exception e4) {
                    kja.l(e4);
                    return false;
                }
            } catch (c50 e5) {
                e = e5;
                dt6Var = this;
            } catch (f50 e6) {
                e = e6;
                dt6Var = this;
            }
        }
    }

    @Override
    public final void s(long j, boolean z, boolean z2) {
        super.s(j, z, z2);
        ((ed3) this.c1).f();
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
        ap6 ap6Var;
        ((v50) ((ed3) this.c1).r).d();
        if (Build.VERSION.SDK_INT >= 35 && (ap6Var = this.d1) != null) {
            ap6Var.b();
        }
    }

    @Override
    public final void u0() {
        int i;
        try {
            ((ed3) this.c1).t();
            long j = this.P0.h;
            if (j != -9223372036854775807L) {
                this.r1 = j;
            }
        } catch (f50 e) {
            if (this.x0) {
                i = 5003;
            } else {
                i = 5002;
            }
            throw h(e, e.c, e.b, i);
        }
    }

    @Override
    public final void v() {
        g50 g50Var = this.c1;
        this.n1 = false;
        this.o1 = false;
        this.r1 = -9223372036854775807L;
        try {
            this.x0 = false;
            v0();
            t0();
            zu2.C(this.X, null);
            this.X = null;
        } finally {
            if (this.m1) {
                this.m1 = false;
                ((ed3) g50Var).w();
            }
        }
    }

    @Override
    public final void w() {
        ((ed3) this.c1).r();
        this.q1 = true;
    }

    @Override
    public final void x() {
        M0();
        this.q1 = false;
        ((ed3) this.c1).q();
        this.o1 = false;
        this.s1 = -9223372036854775807L;
        this.t1 = false;
    }

    @Override
    public final at6 k() {
        return this;
    }
}
