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
public class iq6 extends oq6 implements fq6 {
    public final Context a1;
    public final aj2 b1;
    public final u40 c1;
    public final fm6 d1;
    public final AtomicBoolean e1;
    public int f1;
    public boolean g1;
    public boolean h1;
    public cr4 i1;
    public cr4 j1;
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

    public iq6(Context context, gq6 gq6Var, Handler handler, o84 o84Var, u40 u40Var) {
        super(context.getApplicationContext(), 1, gq6Var);
        fm6 fm6Var;
        if (Build.VERSION.SDK_INT >= 35) {
            fm6Var = new fm6();
        } else {
            fm6Var = null;
        }
        this.a1 = context.getApplicationContext();
        this.c1 = u40Var;
        this.d1 = fm6Var;
        this.p1 = -1000;
        this.b1 = new aj2(handler, o84Var);
        this.e1 = new AtomicBoolean();
        this.r1 = -9223372036854775807L;
        this.s1 = -9223372036854775807L;
        this.t1 = false;
    }

    public static se9 L0(cr4 cr4Var, boolean z, u40 u40Var) {
        lq6 lq6Var;
        if (cr4Var.t == null) {
            gs5 gs5Var = is5.b;
            return se9.e;
        }
        if (((ic3) u40Var).j(cr4Var) != 0) {
            List e = uq6.e("audio/raw", false, false);
            if (e.isEmpty()) {
                lq6Var = null;
            } else {
                lq6Var = (lq6) e.get(0);
            }
            if (lq6Var != null) {
                return is5.u(lq6Var);
            }
        }
        return uq6.g(cr4Var, z, false);
    }

    @Override
    public final boolean E0(cr4 cr4Var) {
        zf9 zf9Var = this.d;
        zf9Var.getClass();
        if (zf9Var.a != 0) {
            int J0 = J0(cr4Var);
            if ((J0 & 512) != 0) {
                zf9 zf9Var2 = this.d;
                zf9Var2.getClass();
                if (zf9Var2.a == 2 || (J0 & 1024) != 0 || (cr4Var.R == 0 && cr4Var.S == 0)) {
                    return true;
                }
            }
        }
        if (((ic3) this.c1).j(cr4Var) != 0) {
            return true;
        }
        return false;
    }

    @Override
    public final int F0(defpackage.cr4 r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.iq6.F0(cr4):int");
    }

    public final int J0(cr4 cr4Var) {
        i10 a;
        int i;
        ic3 ic3Var = (ic3) this.c1;
        if (ic3Var.a0) {
            a = i10.d;
        } else {
            m10 b = ((j50) ic3Var.r).b(ic3Var.i(cr4Var));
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

    public final int K0(lq6 lq6Var, cr4 cr4Var) {
        if ("OMX.google.raw.decoder".equals(lq6Var.a) && Build.VERSION.SDK_INT == 23 && !gic.Q(this.a1)) {
            return -1;
        }
        return cr4Var.u;
    }

    @Override
    public vb3 M(lq6 lq6Var, cr4 cr4Var, cr4 cr4Var2, boolean z) {
        byte b;
        vb3 b2 = lq6Var.b(cr4Var, cr4Var2);
        int i = b2.e;
        if (this.X == null && E0(cr4Var2)) {
            i |= 32768;
        }
        if (K0(lq6Var, cr4Var2) > this.f1) {
            i |= 64;
        }
        int i2 = i;
        String str = lq6Var.a;
        if (i2 != 0) {
            b = 0;
        } else {
            b = b2.d;
        }
        return new vb3(str, cr4Var, cr4Var2, b, i2);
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
    public final ArrayList W(cr4 cr4Var, boolean z) {
        se9 L0 = L0(cr4Var, z, this.c1);
        HashMap hashMap = uq6.a;
        ArrayList arrayList = new ArrayList(L0);
        Collections.sort(arrayList, new h01(new pq6(this.a1, cr4Var, (byte) 0), (byte) 6));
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
    public final defpackage.qp Z(defpackage.lq6 r17, defpackage.cr4 r18, android.media.MediaCrypto r19, float r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.iq6.Z(lq6, cr4, android.media.MediaCrypto, float):qp");
    }

    @Override
    public final void a0(rb3 rb3Var) {
        cr4 cr4Var;
        dj2 dj2Var;
        if (Build.VERSION.SDK_INT >= 29 && (cr4Var = rb3Var.a) != null && Objects.equals(cr4Var.t, "audio/opus") && this.x0) {
            ByteBuffer byteBuffer = rb3Var.f;
            byteBuffer.getClass();
            cr4 cr4Var2 = rb3Var.a;
            cr4Var2.getClass();
            int i = cr4Var2.R;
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
    public final void c(tk8 tk8Var) {
        ((ic3) this.c1).C(tk8Var);
    }

    @Override
    public final void d(int i, Object obj) {
        tk8 tk8Var;
        fm6 fm6Var;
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
                                if (Build.VERSION.SDK_INT >= 35 && (fm6Var = this.d1) != null) {
                                    fm6Var.d(intValue2);
                                    return;
                                }
                                return;
                            }
                            obj.getClass();
                            ic3 ic3Var2 = (ic3) u40Var;
                            ic3Var2.y = ((Boolean) obj).booleanValue();
                            if (ic3Var2.E()) {
                                tk8Var = tk8.d;
                            } else {
                                tk8Var = ic3Var2.x;
                            }
                            hc3 hc3Var = new hc3(tk8Var, -9223372036854775807L, -9223372036854775807L);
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
                        hq6 hq6Var = this.c0;
                        if (hq6Var != null && Build.VERSION.SDK_INT >= 35) {
                            Bundle bundle = new Bundle();
                            bundle.putInt("importance", Math.max(0, -this.p1));
                            hq6Var.setParameters(bundle);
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
        amd.d("MediaCodecAudioRenderer", "Audio codec error", exc);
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
    public final tk8 i() {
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
    public final vb3 k0(dm4 dm4Var) {
        cr4 cr4Var = (cr4) dm4Var.c;
        cr4Var.getClass();
        this.i1 = cr4Var;
        vb3 k0 = super.k0(dm4Var);
        aj2 aj2Var = this.b1;
        Handler handler = (Handler) aj2Var.b;
        if (handler != null) {
            handler.post(new zv6(aj2Var, cr4Var, k0, (byte) 13));
        }
        return k0;
    }

    @Override
    public final String l() {
        return "MediaCodecAudioRenderer";
    }

    @Override
    public final void l0(cr4 cr4Var, MediaFormat mediaFormat) {
        int i;
        boolean z;
        int integer;
        cr4 cr4Var2 = this.j1;
        boolean z2 = true;
        es5 es5Var = null;
        if (cr4Var2 != null) {
            cr4Var = cr4Var2;
        } else if (this.c0 != null) {
            mediaFormat.getClass();
            String str = cr4Var.t;
            int i2 = cr4Var.N;
            if ("audio/raw".equals(str)) {
                i = cr4Var.Q;
            } else if (Build.VERSION.SDK_INT >= 24 && mediaFormat.containsKey("pcm-encoding")) {
                i = mediaFormat.getInteger("pcm-encoding");
            } else if (mediaFormat.containsKey("v-bits-per-sample")) {
                i = gic.F(mediaFormat.getInteger("v-bits-per-sample"), ByteOrder.LITTLE_ENDIAN);
            } else {
                i = 2;
            }
            int integer2 = mediaFormat.getInteger("channel-count");
            int i3 = cr4Var.O;
            if (i3 == -1 || i2 != integer2) {
                i3 = -1;
            }
            if (mediaFormat.containsKey("channel-mask") && (integer = mediaFormat.getInteger("channel-mask")) != 0 && Integer.bitCount(integer) == integer2) {
                i3 = integer;
            }
            br4 br4Var = new br4();
            br4Var.s = ik7.n("audio/raw");
            br4Var.P = i;
            br4Var.Q = cr4Var.R;
            br4Var.R = cr4Var.S;
            br4Var.l = cr4Var.m;
            br4Var.a = cr4Var.a;
            br4Var.b = cr4Var.b;
            br4Var.c = is5.q(cr4Var.c);
            br4Var.d = cr4Var.d;
            br4Var.e = cr4Var.e;
            br4Var.f = cr4Var.f;
            br4Var.M = integer2;
            br4Var.N = i3;
            br4Var.O = mediaFormat.getInteger("sample-rate");
            cr4Var = new cr4(br4Var);
            boolean z3 = this.g1;
            int i4 = cr4Var.N;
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
                            a37.c("cannot store more than MAX_VALUE elements");
                            return;
                        }
                    }
                    int[] iArr2 = iArr;
                    iArr[i6] = i5;
                    i5++;
                    i6 = i7;
                    iArr = iArr2;
                }
                es5Var = i6 == 0 ? es5.c : new es5(iArr, i6);
            } else if (this.h1) {
                if (i4 != 3) {
                    if (i4 != 5) {
                        if (i4 != 6) {
                            if (i4 != 7) {
                                if (i4 != 8) {
                                    es5 es5Var2 = puc.a;
                                } else {
                                    es5Var = puc.e;
                                }
                            } else {
                                es5Var = puc.d;
                            }
                        } else {
                            es5Var = puc.c;
                        }
                    } else {
                        es5Var = puc.b;
                    }
                } else {
                    es5Var = puc.a;
                }
            }
        }
        try {
            int i9 = Build.VERSION.SDK_INT;
            u40 u40Var = this.c1;
            if (i9 >= 29) {
                if (this.x0) {
                    zf9 zf9Var = this.d;
                    zf9Var.getClass();
                    if (zf9Var.a != 0) {
                        zf9 zf9Var2 = this.d;
                        zf9Var2.getClass();
                        byte b = zf9Var2.a;
                        ic3 ic3Var = (ic3) u40Var;
                        if (i9 < 29) {
                            z2 = false;
                        }
                        v2f.p(z2);
                        ic3Var.i = b;
                    }
                }
                ic3 ic3Var2 = (ic3) u40Var;
                if (i9 < 29) {
                    z2 = false;
                }
                v2f.p(z2);
                ic3Var2.i = (byte) 0;
            }
            gea geaVar = new gea(cr4Var);
            geaVar.b = es5Var;
            geaVar.c = this.G;
            geaVar.d = this.H;
            ((ic3) u40Var).c(geaVar.h());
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
        zf9 zf9Var = this.d;
        zf9Var.getClass();
        boolean z3 = zf9Var.b;
        u40 u40Var = this.c1;
        if (z3) {
            ic3 ic3Var = (ic3) u40Var;
            v2f.p(ic3Var.S);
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
        nl8 nl8Var = this.f;
        nl8Var.getClass();
        ic3 ic3Var3 = (ic3) u40Var;
        ic3Var3.m = nl8Var;
        qmb qmbVar = this.h;
        qmbVar.getClass();
        ((j50) ic3Var3.r).f = qmbVar;
        ic3Var3.n = new fj4(this, (byte) 15);
    }

    @Override
    public final boolean r0(long j, long j2, hq6 hq6Var, ByteBuffer byteBuffer, int i, int i2, int i3, long j3, boolean z, boolean z2, cr4 cr4Var) {
        iq6 iq6Var;
        int i4;
        int i5;
        byteBuffer.getClass();
        this.r1 = -9223372036854775807L;
        if (this.j1 != null && (i2 & 2) != 0) {
            hq6Var.getClass();
            hq6Var.c(i);
            return true;
        } else if (z) {
            if (hq6Var != null) {
                hq6Var.c(i);
            }
            this.O0.f += i3;
            ((ic3) this.c1).G = true;
            return true;
        } else {
            try {
                try {
                    iq6Var = this;
                    try {
                        nf nfVar = new nf(iq6Var, byteBuffer, j3, i3);
                        if (hq6Var != null) {
                            hq6Var.h(nfVar);
                        } else {
                            nfVar.run();
                        }
                        if (iq6Var.e1.get()) {
                            if (hq6Var != null) {
                                hq6Var.c(i);
                            }
                            iq6Var.O0.e += i3;
                            return true;
                        }
                        iq6Var.r1 = j3;
                        return false;
                    } catch (q40 e) {
                        e = e;
                        q40 q40Var = e;
                        cr4 cr4Var2 = iq6Var.i1;
                        if (iq6Var.x0) {
                            zf9 zf9Var = iq6Var.d;
                            zf9Var.getClass();
                            if (zf9Var.a != 0) {
                                i5 = 5004;
                                throw iq6Var.e(q40Var, cr4Var2, q40Var.a, i5);
                            }
                        }
                        i5 = 5001;
                        throw iq6Var.e(q40Var, cr4Var2, q40Var.a, i5);
                    } catch (t40 e2) {
                        e = e2;
                        t40 t40Var = e;
                        if (iq6Var.x0) {
                            zf9 zf9Var2 = iq6Var.d;
                            zf9Var2.getClass();
                            if (zf9Var2.a != 0) {
                                i4 = 5003;
                                throw iq6Var.e(t40Var, cr4Var, t40Var.b, i4);
                            }
                        }
                        i4 = 5002;
                        throw iq6Var.e(t40Var, cr4Var, t40Var.b, i4);
                    }
                } catch (RuntimeException e3) {
                    throw e3;
                } catch (Exception e4) {
                    bqa.k(e4);
                    return false;
                }
            } catch (q40 e5) {
                e = e5;
                iq6Var = this;
            } catch (t40 e6) {
                e = e6;
                iq6Var = this;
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
        fm6 fm6Var;
        ((j50) ((ic3) this.c1).r).d();
        if (Build.VERSION.SDK_INT >= 35 && (fm6Var = this.d1) != null) {
            fm6Var.b();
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
    public final fq6 h() {
        return this;
    }
}
