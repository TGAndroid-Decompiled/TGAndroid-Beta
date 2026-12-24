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
public class l07 extends r07 implements i07 {
    public final Context d1;
    public final ab7 e1;
    public final r60 f1;
    public final sv6 g1;
    public final AtomicBoolean h1;
    public int i1;
    public boolean j1;
    public boolean k1;
    public ix4 l1;
    public ix4 m1;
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

    public l07(Context context, j07 j07Var, Handler handler, ud4 ud4Var, r60 r60Var) {
        super(context.getApplicationContext(), 1, j07Var);
        sv6 sv6Var;
        if (Build.VERSION.SDK_INT >= 35) {
            sv6Var = new sv6();
        } else {
            sv6Var = null;
        }
        this.d1 = context.getApplicationContext();
        this.f1 = r60Var;
        this.g1 = sv6Var;
        this.s1 = -1000;
        this.e1 = new ab7(handler, ud4Var);
        this.h1 = new AtomicBoolean();
        this.u1 = -9223372036854775807L;
        this.v1 = -9223372036854775807L;
        this.w1 = false;
    }

    public static zq9 L0(ix4 ix4Var, boolean z, r60 r60Var) {
        o07 o07Var;
        if (ix4Var.t == null) {
            bw4 bw4Var = b16.b;
            return zq9.e;
        }
        if (((wf3) r60Var).j(ix4Var) != 0) {
            List e = x07.e("audio/raw", false, false);
            if (e.isEmpty()) {
                o07Var = null;
            } else {
                o07Var = (o07) e.get(0);
            }
            if (o07Var != null) {
                return b16.u(o07Var);
            }
        }
        return x07.g(ix4Var, z, false);
    }

    @Override
    public final boolean E0(ix4 ix4Var) {
        gs9 gs9Var = this.d;
        gs9Var.getClass();
        if (gs9Var.a != 0) {
            int J0 = J0(ix4Var);
            if ((J0 & 512) != 0) {
                gs9 gs9Var2 = this.d;
                gs9Var2.getClass();
                if (gs9Var2.a == 2 || (J0 & 1024) != 0 || (ix4Var.R == 0 && ix4Var.S == 0)) {
                    return true;
                }
            }
        }
        if (((wf3) this.f1).j(ix4Var) != 0) {
            return true;
        }
        return false;
    }

    @Override
    public final int F0(defpackage.ix4 r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l07.F0(ix4):int");
    }

    public final int J0(ix4 ix4Var) {
        d30 a;
        int i;
        wf3 wf3Var = (wf3) this.f1;
        if (wf3Var.a0) {
            a = d30.d;
        } else {
            h30 b = ((g70) wf3Var.r).b(wf3Var.i(ix4Var));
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

    public final int K0(o07 o07Var, ix4 ix4Var) {
        if ("OMX.google.raw.decoder".equals(o07Var.a) && Build.VERSION.SDK_INT == 23 && !ayc.T(this.d1)) {
            return -1;
        }
        return ix4Var.u;
    }

    @Override
    public ff3 M(o07 o07Var, ix4 ix4Var, ix4 ix4Var2, boolean z) {
        byte b;
        ff3 b2 = o07Var.b(ix4Var, ix4Var2);
        int i = b2.e;
        if (this.a0 == null && E0(ix4Var2)) {
            i |= 32768;
        }
        if (K0(o07Var, ix4Var2) > this.i1) {
            i |= 64;
        }
        int i2 = i;
        String str = o07Var.a;
        if (i2 != 0) {
            b = 0;
        } else {
            b = b2.d;
        }
        return new ff3(str, ix4Var, ix4Var2, b, i2);
    }

    public final void M0() {
        l();
        long h = ((wf3) this.f1).h();
        if (h != Long.MIN_VALUE) {
            if (!this.o1) {
                h = Math.max(this.n1, h);
            }
            this.n1 = h;
            this.o1 = false;
        }
    }

    @Override
    public final ArrayList W(ix4 ix4Var, boolean z) {
        zq9 L0 = L0(ix4Var, z, this.f1);
        HashMap hashMap = x07.a;
        ArrayList arrayList = new ArrayList(L0);
        Collections.sort(arrayList, new i21(new s07(this.d1, ix4Var, (byte) 0), (byte) 6));
        return arrayList;
    }

    @Override
    public final long X(long j, long j2, boolean z) {
        boolean z2;
        float f;
        wf3 wf3Var = (wf3) this.f1;
        if (wf3Var.n() && this.u1 != -9223372036854775807L) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!this.t1) {
            if (z2 || this.N0) {
                return 1000000L;
            }
        } else {
            long g = wf3Var.g();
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
    public final defpackage.fr Z(defpackage.o07 r17, defpackage.ix4 r18, android.media.MediaCrypto r19, float r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l07.Z(o07, ix4, android.media.MediaCrypto, float):fr");
    }

    @Override
    public final void a0(bf3 bf3Var) {
        ix4 ix4Var;
        em2 em2Var;
        if (Build.VERSION.SDK_INT >= 29 && (ix4Var = bf3Var.a) != null && Objects.equals(ix4Var.t, "audio/opus") && this.A0) {
            ByteBuffer byteBuffer = bf3Var.f;
            byteBuffer.getClass();
            ix4 ix4Var2 = bf3Var.a;
            ix4Var2.getClass();
            int i = ix4Var2.R;
            if (byteBuffer.remaining() == 8) {
                int i2 = (int) ((byteBuffer.order(ByteOrder.LITTLE_ENDIAN).getLong() * 48000) / 1000000000);
                wf3 wf3Var = (wf3) this.f1;
                e70 e70Var = wf3Var.t;
                if (e70Var != null && e70Var.c() && (em2Var = wf3Var.p) != null && ((k30) em2Var.e).k) {
                    wf3Var.t.d(i, i2);
                }
            }
        }
    }

    @Override
    public final void b(ow8 ow8Var) {
        ((wf3) this.f1).C(ow8Var);
    }

    @Override
    public final void d(int i, Object obj) {
        ow8 ow8Var;
        sv6 sv6Var;
        r60 r60Var = this.f1;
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
                                        ((wf3) r60Var).y((l30) obj);
                                        return;
                                    }
                                    obj.getClass();
                                    int intValue = ((Integer) obj).intValue();
                                    wf3 wf3Var = (wf3) r60Var;
                                    if (intValue == 0 || intValue == -1) {
                                        intValue = -1;
                                    }
                                    if (wf3Var.X != intValue) {
                                        wf3Var.X = intValue;
                                        wf3Var.v();
                                        return;
                                    }
                                    return;
                                }
                                obj.getClass();
                                int intValue2 = ((Integer) obj).intValue();
                                ((wf3) r60Var).z(intValue2);
                                if (Build.VERSION.SDK_INT >= 35 && (sv6Var = this.g1) != null) {
                                    sv6Var.d(intValue2);
                                    return;
                                }
                                return;
                            }
                            obj.getClass();
                            wf3 wf3Var2 = (wf3) r60Var;
                            wf3Var2.y = ((Boolean) obj).booleanValue();
                            if (wf3Var2.E()) {
                                ow8Var = ow8.d;
                            } else {
                                ow8Var = wf3Var2.x;
                            }
                            vf3 vf3Var = new vf3(ow8Var, -9223372036854775807L, -9223372036854775807L);
                            if (wf3Var2.p()) {
                                wf3Var2.v = vf3Var;
                                return;
                            } else {
                                wf3Var2.w = vf3Var;
                                return;
                            }
                        }
                        obj.getClass();
                        this.s1 = ((Integer) obj).intValue();
                        k07 k07Var = this.f0;
                        if (k07Var != null && Build.VERSION.SDK_INT >= 35) {
                            Bundle bundle = new Bundle();
                            bundle.putInt("importance", Math.max(0, -this.s1));
                            k07Var.setParameters(bundle);
                            return;
                        }
                        return;
                    }
                    AudioDeviceInfo audioDeviceInfo = (AudioDeviceInfo) obj;
                    wf3 wf3Var3 = (wf3) r60Var;
                    wf3Var3.W = audioDeviceInfo;
                    e70 e70Var = wf3Var3.t;
                    if (e70Var != null) {
                        e70Var.a.setPreferredDevice(audioDeviceInfo);
                        return;
                    }
                    return;
                }
                pd0 pd0Var = (pd0) obj;
                pd0Var.getClass();
                ((wf3) r60Var).A(pd0Var);
                return;
            }
            e20 e20Var = (e20) obj;
            e20Var.getClass();
            wf3 wf3Var4 = (wf3) r60Var;
            if (!wf3Var4.u.equals(e20Var)) {
                wf3Var4.u = e20Var;
                if (!wf3Var4.Y) {
                    wf3Var4.v();
                    return;
                }
                return;
            }
            return;
        }
        obj.getClass();
        float floatValue = ((Float) obj).floatValue();
        wf3 wf3Var5 = (wf3) r60Var;
        if (wf3Var5.K != floatValue) {
            wf3Var5.K = floatValue;
            if (wf3Var5.p()) {
                wf3Var5.t.a.setVolume(wf3Var5.K);
            }
        }
    }

    @Override
    public final void g0(Exception exc) {
        j3e.e("MediaCodecAudioRenderer", "Audio codec error", exc);
        ab7 ab7Var = this.e1;
        Handler handler = (Handler) ab7Var.b;
        if (handler != null) {
            handler.post(new c60(ab7Var, exc, (byte) 0));
        }
    }

    @Override
    public final void h0(long j, long j2, String str) {
        ab7 ab7Var = this.e1;
        Handler handler = (Handler) ab7Var.b;
        if (handler != null) {
            handler.post(new g60(ab7Var, str, j, j2, (byte) 0));
        }
    }

    @Override
    public final String i() {
        return "MediaCodecAudioRenderer";
    }

    @Override
    public final void i0(gp2 gp2Var) {
        ab7 ab7Var = this.e1;
        Handler handler = (Handler) ab7Var.b;
        if (handler != null) {
            handler.post(new a30(ab7Var, gp2Var, (byte) 4));
        }
    }

    @Override
    public final ow8 j() {
        return ((wf3) this.f1).x;
    }

    @Override
    public final void j0(String str) {
        ab7 ab7Var = this.e1;
        Handler handler = (Handler) ab7Var.b;
        if (handler != null) {
            handler.post(new a30(ab7Var, str, (byte) 3));
        }
    }

    @Override
    public final ff3 k0(aj4 aj4Var) {
        ix4 ix4Var = (ix4) aj4Var.c;
        ix4Var.getClass();
        this.l1 = ix4Var;
        ff3 k0 = super.k0(aj4Var);
        ab7 ab7Var = this.e1;
        Handler handler = (Handler) ab7Var.b;
        if (handler != null) {
            handler.post(new o57(ab7Var, ix4Var, k0, (byte) 12));
        }
        return k0;
    }

    @Override
    public final boolean l() {
        if (this.N0) {
            wf3 wf3Var = (wf3) this.f1;
            if (wf3Var.p()) {
                if (wf3Var.O && !wf3Var.n()) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    @Override
    public final void l0(ix4 ix4Var, MediaFormat mediaFormat) {
        int i;
        boolean z;
        int integer;
        ix4 ix4Var2 = this.m1;
        boolean z2 = true;
        y06 y06Var = null;
        if (ix4Var2 != null) {
            ix4Var = ix4Var2;
        } else if (this.f0 != null) {
            mediaFormat.getClass();
            String str = ix4Var.t;
            int i2 = ix4Var.N;
            if ("audio/raw".equals(str)) {
                i = ix4Var.Q;
            } else if (Build.VERSION.SDK_INT >= 24 && mediaFormat.containsKey("pcm-encoding")) {
                i = mediaFormat.getInteger("pcm-encoding");
            } else if (mediaFormat.containsKey("v-bits-per-sample")) {
                i = ayc.H(mediaFormat.getInteger("v-bits-per-sample"), ByteOrder.LITTLE_ENDIAN);
            } else {
                i = 2;
            }
            int integer2 = mediaFormat.getInteger("channel-count");
            int i3 = ix4Var.O;
            if (i3 == -1 || i2 != integer2) {
                i3 = -1;
            }
            if (mediaFormat.containsKey("channel-mask") && (integer = mediaFormat.getInteger("channel-mask")) != 0 && Integer.bitCount(integer) == integer2) {
                i3 = integer;
            }
            hx4 hx4Var = new hx4();
            hx4Var.s = zt7.n("audio/raw");
            hx4Var.P = i;
            hx4Var.Q = ix4Var.R;
            hx4Var.R = ix4Var.S;
            hx4Var.l = ix4Var.m;
            hx4Var.a = ix4Var.a;
            hx4Var.b = ix4Var.b;
            hx4Var.c = b16.q(ix4Var.c);
            hx4Var.d = ix4Var.d;
            hx4Var.e = ix4Var.e;
            hx4Var.f = ix4Var.f;
            hx4Var.M = integer2;
            hx4Var.N = i3;
            hx4Var.O = mediaFormat.getInteger("sample-rate");
            ix4Var = new ix4(hx4Var);
            boolean z3 = this.j1;
            int i4 = ix4Var.N;
            if (z3 && i4 == 6 && i2 < 6) {
                if (i2 >= 0) {
                    z = true;
                } else {
                    z = false;
                }
                alf.c(i2, "Invalid initialCapacity: %s", z);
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
                            ft7.h("cannot store more than MAX_VALUE elements");
                            return;
                        }
                    }
                    int[] iArr2 = iArr;
                    iArr[i6] = i5;
                    i5++;
                    i6 = i7;
                    iArr = iArr2;
                }
                y06Var = i6 == 0 ? y06.c : new y06(iArr, i6);
            } else if (this.k1) {
                if (i4 != 3) {
                    if (i4 != 5) {
                        if (i4 != 6) {
                            if (i4 != 7) {
                                if (i4 != 8) {
                                    y06 y06Var2 = ybd.a;
                                } else {
                                    y06Var = ybd.e;
                                }
                            } else {
                                y06Var = ybd.d;
                            }
                        } else {
                            y06Var = ybd.c;
                        }
                    } else {
                        y06Var = ybd.b;
                    }
                } else {
                    y06Var = ybd.a;
                }
            }
        }
        try {
            int i9 = Build.VERSION.SDK_INT;
            r60 r60Var = this.f1;
            if (i9 >= 29) {
                if (this.A0) {
                    gs9 gs9Var = this.d;
                    gs9Var.getClass();
                    if (gs9Var.a != 0) {
                        gs9 gs9Var2 = this.d;
                        gs9Var2.getClass();
                        byte b = gs9Var2.a;
                        wf3 wf3Var = (wf3) r60Var;
                        if (i9 < 29) {
                            z2 = false;
                        }
                        alf.q(z2);
                        wf3Var.i = b;
                    }
                }
                wf3 wf3Var2 = (wf3) r60Var;
                if (i9 < 29) {
                    z2 = false;
                }
                alf.q(z2);
                wf3Var2.i = (byte) 0;
            }
            qra qraVar = new qra(ix4Var);
            qraVar.c = y06Var;
            qraVar.d = this.J;
            qraVar.e = this.K;
            ((wf3) r60Var).c(qraVar.i());
            G0(this.g0);
        } catch (m60 e) {
            throw e(e, e.a, false, 5001);
        }
    }

    @Override
    public final boolean m() {
        if (((wf3) this.f1).n()) {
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
        ((wf3) this.f1).J = j;
    }

    @Override
    public final void o() {
        ab7 ab7Var = this.e1;
        this.p1 = true;
        this.l1 = null;
        this.u1 = -9223372036854775807L;
        this.r1 = false;
        try {
            ((wf3) this.f1).f();
            super.o();
        } finally {
            ab7Var.l(this.R0);
        }
    }

    @Override
    public final void o0() {
        ((wf3) this.f1).G = true;
    }

    @Override
    public final long p() {
        if (this.n == 2) {
            M0();
        }
        return this.n1;
    }

    @Override
    public final void q(boolean z, boolean z2) {
        ?? obj = new Object();
        this.R0 = obj;
        ab7 ab7Var = this.e1;
        Handler handler = (Handler) ab7Var.b;
        if (handler != null) {
            handler.post(new d60(ab7Var, obj, (byte) 1));
        }
        gs9 gs9Var = this.d;
        gs9Var.getClass();
        boolean z3 = gs9Var.b;
        r60 r60Var = this.f1;
        if (z3) {
            wf3 wf3Var = (wf3) r60Var;
            alf.q(wf3Var.S);
            if (!wf3Var.Y) {
                wf3Var.Y = true;
                wf3Var.v();
            }
        } else {
            wf3 wf3Var2 = (wf3) r60Var;
            if (wf3Var2.Y) {
                wf3Var2.Y = false;
                wf3Var2.v();
            }
        }
        jx8 jx8Var = this.f;
        jx8Var.getClass();
        wf3 wf3Var3 = (wf3) r60Var;
        wf3Var3.m = jx8Var;
        f1c f1cVar = this.h;
        f1cVar.getClass();
        ((g70) wf3Var3.r).f = f1cVar;
        wf3Var3.n = new lo4(this, (byte) 17);
    }

    @Override
    public final void r(long j, boolean z, boolean z2) {
        super.r(j, z, z2);
        ((wf3) this.f1).f();
        this.n1 = j;
        this.u1 = -9223372036854775807L;
        this.v1 = -9223372036854775807L;
        this.w1 = false;
        this.q1 = false;
        this.r1 = false;
        this.o1 = true;
    }

    @Override
    public final boolean r0(long j, long j2, k07 k07Var, ByteBuffer byteBuffer, int i, int i2, int i3, long j3, boolean z, boolean z2, ix4 ix4Var) {
        l07 l07Var;
        int i4;
        int i5;
        byteBuffer.getClass();
        this.u1 = -9223372036854775807L;
        if (this.m1 != null && (i2 & 2) != 0) {
            k07Var.getClass();
            k07Var.f(i);
            return true;
        } else if (z) {
            if (k07Var != null) {
                k07Var.f(i);
            }
            this.R0.f += i3;
            ((wf3) this.f1).G = true;
            return true;
        } else {
            try {
                try {
                    l07Var = this;
                } catch (RuntimeException e) {
                    throw e;
                } catch (Exception e2) {
                    vga.q(e2);
                    return false;
                }
            } catch (n60 e3) {
                e = e3;
                l07Var = this;
            } catch (q60 e4) {
                e = e4;
                l07Var = this;
            }
            try {
                bh bhVar = new bh(l07Var, byteBuffer, j3, i3);
                if (k07Var != null) {
                    k07Var.l(bhVar);
                } else {
                    bhVar.run();
                }
                if (l07Var.h1.get()) {
                    if (k07Var != null) {
                        k07Var.f(i);
                    }
                    l07Var.R0.e += i3;
                    return true;
                }
                l07Var.u1 = j3;
                return false;
            } catch (n60 e5) {
                e = e5;
                n60 n60Var = e;
                ix4 ix4Var2 = l07Var.l1;
                if (l07Var.A0) {
                    gs9 gs9Var = l07Var.d;
                    gs9Var.getClass();
                    if (gs9Var.a != 0) {
                        i5 = 5004;
                        throw l07Var.e(n60Var, ix4Var2, n60Var.a, i5);
                    }
                }
                i5 = 5001;
                throw l07Var.e(n60Var, ix4Var2, n60Var.a, i5);
            } catch (q60 e6) {
                e = e6;
                q60 q60Var = e;
                if (l07Var.A0) {
                    gs9 gs9Var2 = l07Var.d;
                    gs9Var2.getClass();
                    if (gs9Var2.a != 0) {
                        i4 = 5003;
                        throw l07Var.e(q60Var, ix4Var, q60Var.b, i4);
                    }
                }
                i4 = 5002;
                throw l07Var.e(q60Var, ix4Var, q60Var.b, i4);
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
        sv6 sv6Var;
        ((g70) ((wf3) this.f1).r).d();
        if (Build.VERSION.SDK_INT >= 35 && (sv6Var = this.g1) != null) {
            sv6Var.b();
        }
    }

    @Override
    public final void u0() {
        int i;
        try {
            ((wf3) this.f1).t();
            long j = this.S0.h;
            if (j != -9223372036854775807L) {
                this.u1 = j;
            }
        } catch (q60 e) {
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
        r60 r60Var = this.f1;
        this.q1 = false;
        this.r1 = false;
        this.u1 = -9223372036854775807L;
        try {
            this.A0 = false;
            v0();
            t0();
            ax2.D(this.a0, null);
            this.a0 = null;
        } finally {
            if (this.p1) {
                this.p1 = false;
                ((wf3) r60Var).w();
            }
        }
    }

    @Override
    public final void w() {
        ((wf3) this.f1).r();
        this.t1 = true;
    }

    @Override
    public final void x() {
        M0();
        this.t1 = false;
        ((wf3) this.f1).q();
        this.r1 = false;
        this.v1 = -9223372036854775807L;
        this.w1 = false;
    }

    @Override
    public final i07 h() {
        return this;
    }
}
