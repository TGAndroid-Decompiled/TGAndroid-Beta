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
public class pn6 extends vn6 implements mn6 {
    public final Context a1;
    public final th2 b1;
    public final x30 c1;
    public final kj6 d1;
    public final AtomicBoolean e1;
    public int f1;
    public boolean g1;
    public boolean h1;
    public ip4 i1;
    public ip4 j1;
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

    public pn6(Context context, nn6 nn6Var, Handler handler, w64 w64Var, x30 x30Var) {
        super(context.getApplicationContext(), 1, nn6Var);
        kj6 kj6Var;
        if (Build.VERSION.SDK_INT >= 35) {
            kj6Var = new kj6();
        } else {
            kj6Var = null;
        }
        this.a1 = context.getApplicationContext();
        this.c1 = x30Var;
        this.d1 = kj6Var;
        this.p1 = -1000;
        this.b1 = new th2(handler, w64Var);
        this.e1 = new AtomicBoolean();
        this.r1 = -9223372036854775807L;
        this.s1 = -9223372036854775807L;
        this.t1 = false;
    }

    public static rb9 L0(ip4 ip4Var, boolean z, x30 x30Var) {
        sn6 sn6Var;
        if (ip4Var.t == null) {
            mp5 mp5Var = op5.b;
            return rb9.e;
        }
        if (((sa3) x30Var).j(ip4Var) != 0) {
            List e = bo6.e("audio/raw", false, false);
            if (e.isEmpty()) {
                sn6Var = null;
            } else {
                sn6Var = (sn6) e.get(0);
            }
            if (sn6Var != null) {
                return op5.u(sn6Var);
            }
        }
        return bo6.g(ip4Var, z, false);
    }

    @Override
    public final boolean E0(ip4 ip4Var) {
        yc9 yc9Var = this.d;
        yc9Var.getClass();
        if (yc9Var.a != 0) {
            int J0 = J0(ip4Var);
            if ((J0 & 512) != 0) {
                yc9 yc9Var2 = this.d;
                yc9Var2.getClass();
                if (yc9Var2.a == 2 || (J0 & 1024) != 0 || (ip4Var.R == 0 && ip4Var.S == 0)) {
                    return true;
                }
            }
        }
        if (((sa3) this.c1).j(ip4Var) != 0) {
            return true;
        }
        return false;
    }

    @Override
    public final int F0(defpackage.ip4 r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pn6.F0(ip4):int");
    }

    public final int J0(ip4 ip4Var) {
        k00 a;
        int i;
        sa3 sa3Var = (sa3) this.c1;
        if (sa3Var.a0) {
            a = k00.d;
        } else {
            o00 b = ((m40) sa3Var.r).b(sa3Var.i(ip4Var));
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

    public final int K0(sn6 sn6Var, ip4 ip4Var) {
        if ("OMX.google.raw.decoder".equals(sn6Var.a) && Build.VERSION.SDK_INT == 23 && !xec.Q(this.a1)) {
            return -1;
        }
        return ip4Var.u;
    }

    @Override
    public fa3 M(sn6 sn6Var, ip4 ip4Var, ip4 ip4Var2, boolean z) {
        byte b;
        fa3 b2 = sn6Var.b(ip4Var, ip4Var2);
        int i = b2.e;
        if (this.X == null && E0(ip4Var2)) {
            i |= 32768;
        }
        if (K0(sn6Var, ip4Var2) > this.f1) {
            i |= 64;
        }
        int i2 = i;
        String str = sn6Var.a;
        if (i2 != 0) {
            b = 0;
        } else {
            b = b2.d;
        }
        return new fa3(str, ip4Var, ip4Var2, b, i2);
    }

    public final void M0() {
        n();
        long h = ((sa3) this.c1).h();
        if (h != Long.MIN_VALUE) {
            if (!this.l1) {
                h = Math.max(this.k1, h);
            }
            this.k1 = h;
            this.l1 = false;
        }
    }

    @Override
    public final ArrayList W(ip4 ip4Var, boolean z) {
        rb9 L0 = L0(ip4Var, z, this.c1);
        HashMap hashMap = bo6.a;
        ArrayList arrayList = new ArrayList(L0);
        Collections.sort(arrayList, new kz0(new wn6(this.a1, ip4Var, (byte) 0), (byte) 4));
        return arrayList;
    }

    @Override
    public final long X(long j, long j2, boolean z) {
        boolean z2;
        float f;
        sa3 sa3Var = (sa3) this.c1;
        if (sa3Var.n() && this.r1 != -9223372036854775807L) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!this.q1) {
            if (z2 || this.K0) {
                return 1000000L;
            }
        } else {
            long g = sa3Var.g();
            if (this.o1 && z2 && g != -9223372036854775807L) {
                float min = (float) Math.min(g, this.r1 - j);
                if (f() != null) {
                    f = f().a;
                } else {
                    f = 1.0f;
                }
                return Math.max(10000L, (min / f) / 2.0f);
            }
        }
        return 10000L;
    }

    @Override
    public final defpackage.ep Z(defpackage.sn6 r17, defpackage.ip4 r18, android.media.MediaCrypto r19, float r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pn6.Z(sn6, ip4, android.media.MediaCrypto, float):ep");
    }

    @Override
    public final void a0(ba3 ba3Var) {
        ip4 ip4Var;
        wh2 wh2Var;
        if (Build.VERSION.SDK_INT >= 29 && (ip4Var = ba3Var.a) != null && Objects.equals(ip4Var.t, "audio/opus") && this.x0) {
            ByteBuffer byteBuffer = ba3Var.f;
            byteBuffer.getClass();
            ip4 ip4Var2 = ba3Var.a;
            ip4Var2.getClass();
            int i = ip4Var2.R;
            if (byteBuffer.remaining() == 8) {
                int i2 = (int) ((byteBuffer.order(ByteOrder.LITTLE_ENDIAN).getLong() * 48000) / 1000000000);
                sa3 sa3Var = (sa3) this.c1;
                k40 k40Var = sa3Var.t;
                if (k40Var != null && k40Var.c() && (wh2Var = sa3Var.p) != null && ((r00) wh2Var.e).k) {
                    sa3Var.t.d(i, i2);
                }
            }
        }
    }

    @Override
    public final void c(qh8 qh8Var) {
        ((sa3) this.c1).C(qh8Var);
    }

    @Override
    public final void d(int i, Object obj) {
        qh8 qh8Var;
        kj6 kj6Var;
        x30 x30Var = this.c1;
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
                                        ((sa3) x30Var).y((s00) obj);
                                        return;
                                    }
                                    obj.getClass();
                                    int intValue = ((Integer) obj).intValue();
                                    sa3 sa3Var = (sa3) x30Var;
                                    if (intValue == 0 || intValue == -1) {
                                        intValue = -1;
                                    }
                                    if (sa3Var.X != intValue) {
                                        sa3Var.X = intValue;
                                        sa3Var.v();
                                        return;
                                    }
                                    return;
                                }
                                obj.getClass();
                                int intValue2 = ((Integer) obj).intValue();
                                ((sa3) x30Var).z(intValue2);
                                if (Build.VERSION.SDK_INT >= 35 && (kj6Var = this.d1) != null) {
                                    kj6Var.d(intValue2);
                                    return;
                                }
                                return;
                            }
                            obj.getClass();
                            sa3 sa3Var2 = (sa3) x30Var;
                            sa3Var2.y = ((Boolean) obj).booleanValue();
                            if (sa3Var2.E()) {
                                qh8Var = qh8.d;
                            } else {
                                qh8Var = sa3Var2.x;
                            }
                            ra3 ra3Var = new ra3(qh8Var, -9223372036854775807L, -9223372036854775807L);
                            if (sa3Var2.p()) {
                                sa3Var2.v = ra3Var;
                                return;
                            } else {
                                sa3Var2.w = ra3Var;
                                return;
                            }
                        }
                        obj.getClass();
                        this.p1 = ((Integer) obj).intValue();
                        on6 on6Var = this.c0;
                        if (on6Var != null && Build.VERSION.SDK_INT >= 35) {
                            Bundle bundle = new Bundle();
                            bundle.putInt("importance", Math.max(0, -this.p1));
                            on6Var.setParameters(bundle);
                            return;
                        }
                        return;
                    }
                    AudioDeviceInfo audioDeviceInfo = (AudioDeviceInfo) obj;
                    sa3 sa3Var3 = (sa3) x30Var;
                    sa3Var3.W = audioDeviceInfo;
                    k40 k40Var = sa3Var3.t;
                    if (k40Var != null) {
                        k40Var.a.setPreferredDevice(audioDeviceInfo);
                        return;
                    }
                    return;
                }
                va0 va0Var = (va0) obj;
                va0Var.getClass();
                ((sa3) x30Var).A(va0Var);
                return;
            }
            nz nzVar = (nz) obj;
            nzVar.getClass();
            sa3 sa3Var4 = (sa3) x30Var;
            if (!sa3Var4.u.equals(nzVar)) {
                sa3Var4.u = nzVar;
                if (!sa3Var4.Y) {
                    sa3Var4.v();
                    return;
                }
                return;
            }
            return;
        }
        obj.getClass();
        float floatValue = ((Float) obj).floatValue();
        sa3 sa3Var5 = (sa3) x30Var;
        if (sa3Var5.K != floatValue) {
            sa3Var5.K = floatValue;
            if (sa3Var5.p()) {
                sa3Var5.t.a.setVolume(sa3Var5.K);
            }
        }
    }

    @Override
    public final qh8 f() {
        return ((sa3) this.c1).x;
    }

    @Override
    public final long g() {
        if (this.n == 2) {
            M0();
        }
        return this.k1;
    }

    @Override
    public final void g0(Exception exc) {
        bid.d("MediaCodecAudioRenderer", "Audio codec error", exc);
        th2 th2Var = this.b1;
        Handler handler = (Handler) th2Var.b;
        if (handler != null) {
            handler.post(new j30(th2Var, exc, (byte) 0));
        }
    }

    @Override
    public final boolean h() {
        boolean z = this.n1;
        this.n1 = false;
        return z;
    }

    @Override
    public final void h0(long j, long j2, String str) {
        th2 th2Var = this.b1;
        Handler handler = (Handler) th2Var.b;
        if (handler != null) {
            handler.post(new n30(th2Var, str, j, j2, (byte) 0));
        }
    }

    @Override
    public final void i0(yk2 yk2Var) {
        th2 th2Var = this.b1;
        Handler handler = (Handler) th2Var.b;
        if (handler != null) {
            handler.post(new z20(th2Var, yk2Var, (byte) 2));
        }
    }

    @Override
    public final void j0(String str) {
        th2 th2Var = this.b1;
        Handler handler = (Handler) th2Var.b;
        if (handler != null) {
            handler.post(new z20(th2Var, str, (byte) 1));
        }
    }

    @Override
    public final fa3 k0(vn4 vn4Var) {
        ip4 ip4Var = (ip4) vn4Var.c;
        ip4Var.getClass();
        this.i1 = ip4Var;
        fa3 k0 = super.k0(vn4Var);
        th2 th2Var = this.b1;
        Handler handler = (Handler) th2Var.b;
        if (handler != null) {
            handler.post(new ht6(th2Var, ip4Var, k0, (byte) 13));
        }
        return k0;
    }

    @Override
    public final String l() {
        return "MediaCodecAudioRenderer";
    }

    @Override
    public final void l0(ip4 ip4Var, MediaFormat mediaFormat) {
        int i;
        boolean z;
        int integer;
        ip4 ip4Var2 = this.j1;
        boolean z2 = true;
        kp5 kp5Var = null;
        if (ip4Var2 != null) {
            ip4Var = ip4Var2;
        } else if (this.c0 != null) {
            mediaFormat.getClass();
            String str = ip4Var.t;
            int i2 = ip4Var.N;
            if ("audio/raw".equals(str)) {
                i = ip4Var.Q;
            } else if (Build.VERSION.SDK_INT >= 24 && mediaFormat.containsKey("pcm-encoding")) {
                i = mediaFormat.getInteger("pcm-encoding");
            } else if (mediaFormat.containsKey("v-bits-per-sample")) {
                i = xec.F(mediaFormat.getInteger("v-bits-per-sample"), ByteOrder.LITTLE_ENDIAN);
            } else {
                i = 2;
            }
            int integer2 = mediaFormat.getInteger("channel-count");
            int i3 = ip4Var.O;
            if (i3 == -1 || i2 != integer2) {
                i3 = -1;
            }
            if (mediaFormat.containsKey("channel-mask") && (integer = mediaFormat.getInteger("channel-mask")) != 0 && Integer.bitCount(integer) == integer2) {
                i3 = integer;
            }
            hp4 hp4Var = new hp4();
            hp4Var.s = lh7.n("audio/raw");
            hp4Var.P = i;
            hp4Var.Q = ip4Var.R;
            hp4Var.R = ip4Var.S;
            hp4Var.l = ip4Var.m;
            hp4Var.a = ip4Var.a;
            hp4Var.b = ip4Var.b;
            hp4Var.c = op5.q(ip4Var.c);
            hp4Var.d = ip4Var.d;
            hp4Var.e = ip4Var.e;
            hp4Var.f = ip4Var.f;
            hp4Var.M = integer2;
            hp4Var.N = i3;
            hp4Var.O = mediaFormat.getInteger("sample-rate");
            ip4Var = new ip4(hp4Var);
            boolean z3 = this.g1;
            int i4 = ip4Var.N;
            if (z3 && i4 == 6 && i2 < 6) {
                if (i2 >= 0) {
                    z = true;
                } else {
                    z = false;
                }
                yye.c(i2, "Invalid initialCapacity: %s", z);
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
                            l07.e("cannot store more than MAX_VALUE elements");
                            return;
                        }
                    }
                    int[] iArr2 = iArr;
                    iArr[i6] = i5;
                    i5++;
                    i6 = i7;
                    iArr = iArr2;
                }
                kp5Var = i6 == 0 ? kp5.c : new kp5(iArr, i6);
            } else if (this.h1) {
                if (i4 != 3) {
                    if (i4 != 5) {
                        if (i4 != 6) {
                            if (i4 != 7) {
                                if (i4 != 8) {
                                    kp5 kp5Var2 = grc.a;
                                } else {
                                    kp5Var = grc.e;
                                }
                            } else {
                                kp5Var = grc.d;
                            }
                        } else {
                            kp5Var = grc.c;
                        }
                    } else {
                        kp5Var = grc.b;
                    }
                } else {
                    kp5Var = grc.a;
                }
            }
        }
        try {
            int i9 = Build.VERSION.SDK_INT;
            x30 x30Var = this.c1;
            if (i9 >= 29) {
                if (this.x0) {
                    yc9 yc9Var = this.d;
                    yc9Var.getClass();
                    if (yc9Var.a != 0) {
                        yc9 yc9Var2 = this.d;
                        yc9Var2.getClass();
                        byte b = yc9Var2.a;
                        sa3 sa3Var = (sa3) x30Var;
                        if (i9 < 29) {
                            z2 = false;
                        }
                        yye.p(z2);
                        sa3Var.i = b;
                    }
                }
                sa3 sa3Var2 = (sa3) x30Var;
                if (i9 < 29) {
                    z2 = false;
                }
                yye.p(z2);
                sa3Var2.i = (byte) 0;
            }
            hba hbaVar = new hba(ip4Var);
            hbaVar.b = kp5Var;
            hbaVar.c = this.G;
            hbaVar.d = this.H;
            ((sa3) x30Var).c(hbaVar.h());
            G0(this.d0);
        } catch (s30 e) {
            throw e(e, e.a, false, 5001);
        }
    }

    @Override
    public final void m0(long j) {
        ((sa3) this.c1).J = j;
    }

    @Override
    public final boolean n() {
        if (this.K0) {
            sa3 sa3Var = (sa3) this.c1;
            if (sa3Var.p()) {
                if (sa3Var.O && !sa3Var.n()) {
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
        if (((sa3) this.c1).n()) {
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
        ((sa3) this.c1).G = true;
    }

    @Override
    public final void q() {
        th2 th2Var = this.b1;
        this.m1 = true;
        this.i1 = null;
        this.r1 = -9223372036854775807L;
        this.o1 = false;
        try {
            ((sa3) this.c1).f();
            super.q();
        } finally {
            th2Var.l(this.O0);
        }
    }

    @Override
    public final void r(boolean z, boolean z2) {
        ?? obj = new Object();
        this.O0 = obj;
        th2 th2Var = this.b1;
        Handler handler = (Handler) th2Var.b;
        if (handler != null) {
            handler.post(new k30(th2Var, obj, (byte) 1));
        }
        yc9 yc9Var = this.d;
        yc9Var.getClass();
        boolean z3 = yc9Var.b;
        x30 x30Var = this.c1;
        if (z3) {
            sa3 sa3Var = (sa3) x30Var;
            yye.p(sa3Var.S);
            if (!sa3Var.Y) {
                sa3Var.Y = true;
                sa3Var.v();
            }
        } else {
            sa3 sa3Var2 = (sa3) x30Var;
            if (sa3Var2.Y) {
                sa3Var2.Y = false;
                sa3Var2.v();
            }
        }
        ki8 ki8Var = this.f;
        ki8Var.getClass();
        sa3 sa3Var3 = (sa3) x30Var;
        sa3Var3.m = ki8Var;
        ljb ljbVar = this.h;
        ljbVar.getClass();
        ((m40) sa3Var3.r).f = ljbVar;
        sa3Var3.n = new ui4(this, (byte) 13);
    }

    @Override
    public final boolean r0(long j, long j2, on6 on6Var, ByteBuffer byteBuffer, int i, int i2, int i3, long j3, boolean z, boolean z2, ip4 ip4Var) {
        pn6 pn6Var;
        int i4;
        int i5;
        byteBuffer.getClass();
        this.r1 = -9223372036854775807L;
        if (this.j1 != null && (i2 & 2) != 0) {
            on6Var.getClass();
            on6Var.c(i);
            return true;
        } else if (z) {
            if (on6Var != null) {
                on6Var.c(i);
            }
            this.O0.f += i3;
            ((sa3) this.c1).G = true;
            return true;
        } else {
            try {
                try {
                    pn6Var = this;
                } catch (RuntimeException e) {
                    throw e;
                } catch (Exception e2) {
                    eu9.l(e2);
                    return false;
                }
            } catch (t30 e3) {
                e = e3;
                pn6Var = this;
            } catch (w30 e4) {
                e = e4;
                pn6Var = this;
            }
            try {
                ef efVar = new ef(pn6Var, byteBuffer, j3, i3);
                if (on6Var != null) {
                    on6Var.i(efVar);
                } else {
                    efVar.run();
                }
                if (pn6Var.e1.get()) {
                    if (on6Var != null) {
                        on6Var.c(i);
                    }
                    pn6Var.O0.e += i3;
                    return true;
                }
                pn6Var.r1 = j3;
                return false;
            } catch (t30 e5) {
                e = e5;
                t30 t30Var = e;
                ip4 ip4Var2 = pn6Var.i1;
                if (pn6Var.x0) {
                    yc9 yc9Var = pn6Var.d;
                    yc9Var.getClass();
                    if (yc9Var.a != 0) {
                        i5 = 5004;
                        throw pn6Var.e(t30Var, ip4Var2, t30Var.a, i5);
                    }
                }
                i5 = 5001;
                throw pn6Var.e(t30Var, ip4Var2, t30Var.a, i5);
            } catch (w30 e6) {
                e = e6;
                w30 w30Var = e;
                if (pn6Var.x0) {
                    yc9 yc9Var2 = pn6Var.d;
                    yc9Var2.getClass();
                    if (yc9Var2.a != 0) {
                        i4 = 5003;
                        throw pn6Var.e(w30Var, ip4Var, w30Var.b, i4);
                    }
                }
                i4 = 5002;
                throw pn6Var.e(w30Var, ip4Var, w30Var.b, i4);
            }
        }
    }

    @Override
    public final void s(long j, boolean z, boolean z2) {
        super.s(j, z, z2);
        ((sa3) this.c1).f();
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
        kj6 kj6Var;
        ((m40) ((sa3) this.c1).r).d();
        if (Build.VERSION.SDK_INT >= 35 && (kj6Var = this.d1) != null) {
            kj6Var.b();
        }
    }

    @Override
    public final void u0() {
        int i;
        try {
            ((sa3) this.c1).t();
            long j = this.P0.h;
            if (j != -9223372036854775807L) {
                this.r1 = j;
            }
        } catch (w30 e) {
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
        x30 x30Var = this.c1;
        this.n1 = false;
        this.o1 = false;
        this.r1 = -9223372036854775807L;
        try {
            this.x0 = false;
            v0();
            t0();
            ks2.C(this.X, null);
            this.X = null;
        } finally {
            if (this.m1) {
                this.m1 = false;
                ((sa3) x30Var).w();
            }
        }
    }

    @Override
    public final void w() {
        ((sa3) this.c1).r();
        this.q1 = true;
    }

    @Override
    public final void x() {
        M0();
        this.q1 = false;
        ((sa3) this.c1).q();
        this.o1 = false;
        this.s1 = -9223372036854775807L;
        this.t1 = false;
    }

    @Override
    public final mn6 k() {
        return this;
    }
}
