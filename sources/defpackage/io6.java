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
public class io6 extends po6 implements fo6 {
    public final Context a1;
    public final nz6 b1;
    public final x40 c1;
    public final fk6 d1;
    public final AtomicBoolean e1;
    public int f1;
    public boolean g1;
    public boolean h1;
    public np4 i1;
    public np4 j1;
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

    public io6(Context context, go6 go6Var, Handler handler, q74 q74Var, x40 x40Var) {
        super(context.getApplicationContext(), 1, go6Var);
        fk6 fk6Var;
        if (Build.VERSION.SDK_INT >= 35) {
            fk6Var = new fk6();
        } else {
            fk6Var = null;
        }
        this.a1 = context.getApplicationContext();
        this.c1 = x40Var;
        this.d1 = fk6Var;
        this.p1 = -1000;
        this.b1 = new nz6(handler, q74Var);
        this.e1 = new AtomicBoolean();
        this.r1 = -9223372036854775807L;
        this.s1 = -9223372036854775807L;
        this.t1 = false;
    }

    public static bc9 L0(np4 np4Var, boolean z, x40 x40Var) {
        lo6 lo6Var;
        if (np4Var.t == null) {
            iq5 iq5Var = kq5.b;
            return bc9.e;
        }
        if (((rb3) x40Var).j(np4Var) != 0) {
            List e = vo6.e("audio/raw", false, false);
            if (e.isEmpty()) {
                lo6Var = null;
            } else {
                lo6Var = (lo6) e.get(0);
            }
            if (lo6Var != null) {
                return kq5.u(lo6Var);
            }
        }
        return vo6.g(np4Var, z, false);
    }

    @Override
    public final boolean E0(np4 np4Var) {
        id9 id9Var = this.d;
        id9Var.getClass();
        if (id9Var.a != 0) {
            int J0 = J0(np4Var);
            if ((J0 & 512) != 0) {
                id9 id9Var2 = this.d;
                id9Var2.getClass();
                if (id9Var2.a == 2 || (J0 & 1024) != 0 || (np4Var.R == 0 && np4Var.S == 0)) {
                    return true;
                }
            }
        }
        if (((rb3) this.c1).j(np4Var) != 0) {
            return true;
        }
        return false;
    }

    @Override
    public final int F0(defpackage.np4 r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.io6.F0(np4):int");
    }

    public final int J0(np4 np4Var) {
        k10 a;
        int i;
        rb3 rb3Var = (rb3) this.c1;
        if (rb3Var.a0) {
            a = k10.d;
        } else {
            o10 b = ((m50) rb3Var.r).b(rb3Var.i(np4Var));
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

    public final int K0(lo6 lo6Var, np4 np4Var) {
        if ("OMX.google.raw.decoder".equals(lo6Var.a) && Build.VERSION.SDK_INT == 23 && !ifc.Q(this.a1)) {
            return -1;
        }
        return np4Var.u;
    }

    @Override
    public eb3 M(lo6 lo6Var, np4 np4Var, np4 np4Var2, boolean z) {
        byte b;
        eb3 b2 = lo6Var.b(np4Var, np4Var2);
        int i = b2.e;
        if (this.X == null && E0(np4Var2)) {
            i |= 32768;
        }
        if (K0(lo6Var, np4Var2) > this.f1) {
            i |= 64;
        }
        int i2 = i;
        String str = lo6Var.a;
        if (i2 != 0) {
            b = 0;
        } else {
            b = b2.d;
        }
        return new eb3(str, np4Var, np4Var2, b, i2);
    }

    public final void M0() {
        n();
        long h = ((rb3) this.c1).h();
        if (h != Long.MIN_VALUE) {
            if (!this.l1) {
                h = Math.max(this.k1, h);
            }
            this.k1 = h;
            this.l1 = false;
        }
    }

    @Override
    public final ArrayList W(np4 np4Var, boolean z) {
        bc9 L0 = L0(np4Var, z, this.c1);
        HashMap hashMap = vo6.a;
        ArrayList arrayList = new ArrayList(L0);
        Collections.sort(arrayList, new j01(new qo6(this.a1, np4Var, (byte) 0), (byte) 5));
        return arrayList;
    }

    @Override
    public final long X(long j, long j2, boolean z) {
        boolean z2;
        float f;
        rb3 rb3Var = (rb3) this.c1;
        if (rb3Var.n() && this.r1 != -9223372036854775807L) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!this.q1) {
            if (z2 || this.K0) {
                return 1000000L;
            }
        } else {
            long g = rb3Var.g();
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
    public final defpackage.eq Z(defpackage.lo6 r17, defpackage.np4 r18, android.media.MediaCrypto r19, float r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.io6.Z(lo6, np4, android.media.MediaCrypto, float):eq");
    }

    @Override
    public final void a0(ab3 ab3Var) {
        np4 np4Var;
        vi2 vi2Var;
        if (Build.VERSION.SDK_INT >= 29 && (np4Var = ab3Var.a) != null && Objects.equals(np4Var.t, "audio/opus") && this.x0) {
            ByteBuffer byteBuffer = ab3Var.f;
            byteBuffer.getClass();
            np4 np4Var2 = ab3Var.a;
            np4Var2.getClass();
            int i = np4Var2.R;
            if (byteBuffer.remaining() == 8) {
                int i2 = (int) ((byteBuffer.order(ByteOrder.LITTLE_ENDIAN).getLong() * 48000) / 1000000000);
                rb3 rb3Var = (rb3) this.c1;
                k50 k50Var = rb3Var.t;
                if (k50Var != null && k50Var.c() && (vi2Var = rb3Var.p) != null && ((r10) vi2Var.e).k) {
                    rb3Var.t.d(i, i2);
                }
            }
        }
    }

    @Override
    public final void c(zh8 zh8Var) {
        ((rb3) this.c1).C(zh8Var);
    }

    @Override
    public final void d(int i, Object obj) {
        zh8 zh8Var;
        fk6 fk6Var;
        x40 x40Var = this.c1;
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
                                        ((rb3) x40Var).y((s10) obj);
                                        return;
                                    }
                                    obj.getClass();
                                    int intValue = ((Integer) obj).intValue();
                                    rb3 rb3Var = (rb3) x40Var;
                                    if (intValue == 0 || intValue == -1) {
                                        intValue = -1;
                                    }
                                    if (rb3Var.X != intValue) {
                                        rb3Var.X = intValue;
                                        rb3Var.v();
                                        return;
                                    }
                                    return;
                                }
                                obj.getClass();
                                int intValue2 = ((Integer) obj).intValue();
                                ((rb3) x40Var).z(intValue2);
                                if (Build.VERSION.SDK_INT >= 35 && (fk6Var = this.d1) != null) {
                                    fk6Var.d(intValue2);
                                    return;
                                }
                                return;
                            }
                            obj.getClass();
                            rb3 rb3Var2 = (rb3) x40Var;
                            rb3Var2.y = ((Boolean) obj).booleanValue();
                            if (rb3Var2.E()) {
                                zh8Var = zh8.d;
                            } else {
                                zh8Var = rb3Var2.x;
                            }
                            qb3 qb3Var = new qb3(zh8Var, -9223372036854775807L, -9223372036854775807L);
                            if (rb3Var2.p()) {
                                rb3Var2.v = qb3Var;
                                return;
                            } else {
                                rb3Var2.w = qb3Var;
                                return;
                            }
                        }
                        obj.getClass();
                        this.p1 = ((Integer) obj).intValue();
                        ho6 ho6Var = this.c0;
                        if (ho6Var != null && Build.VERSION.SDK_INT >= 35) {
                            Bundle bundle = new Bundle();
                            bundle.putInt("importance", Math.max(0, -this.p1));
                            ho6Var.setParameters(bundle);
                            return;
                        }
                        return;
                    }
                    AudioDeviceInfo audioDeviceInfo = (AudioDeviceInfo) obj;
                    rb3 rb3Var3 = (rb3) x40Var;
                    rb3Var3.W = audioDeviceInfo;
                    k50 k50Var = rb3Var3.t;
                    if (k50Var != null) {
                        k50Var.a.setPreferredDevice(audioDeviceInfo);
                        return;
                    }
                    return;
                }
                vb0 vb0Var = (vb0) obj;
                vb0Var.getClass();
                ((rb3) x40Var).A(vb0Var);
                return;
            }
            o00 o00Var = (o00) obj;
            o00Var.getClass();
            rb3 rb3Var4 = (rb3) x40Var;
            if (!rb3Var4.u.equals(o00Var)) {
                rb3Var4.u = o00Var;
                if (!rb3Var4.Y) {
                    rb3Var4.v();
                    return;
                }
                return;
            }
            return;
        }
        obj.getClass();
        float floatValue = ((Float) obj).floatValue();
        rb3 rb3Var5 = (rb3) x40Var;
        if (rb3Var5.K != floatValue) {
            rb3Var5.K = floatValue;
            if (rb3Var5.p()) {
                rb3Var5.t.a.setVolume(rb3Var5.K);
            }
        }
    }

    @Override
    public final zh8 f() {
        return ((rb3) this.c1).x;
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
        rid.d("MediaCodecAudioRenderer", "Audio codec error", exc);
        nz6 nz6Var = this.b1;
        Handler handler = (Handler) nz6Var.b;
        if (handler != null) {
            handler.post(new j40(nz6Var, exc, (byte) 0));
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
        nz6 nz6Var = this.b1;
        Handler handler = (Handler) nz6Var.b;
        if (handler != null) {
            handler.post(new n40(nz6Var, str, j, j2, (byte) 0));
        }
    }

    @Override
    public final void i0(wl2 wl2Var) {
        nz6 nz6Var = this.b1;
        Handler handler = (Handler) nz6Var.b;
        if (handler != null) {
            handler.post(new x30(nz6Var, wl2Var, (byte) 3));
        }
    }

    @Override
    public final void j0(String str) {
        nz6 nz6Var = this.b1;
        Handler handler = (Handler) nz6Var.b;
        if (handler != null) {
            handler.post(new x30(nz6Var, str, (byte) 2));
        }
    }

    @Override
    public final eb3 k0(pk4 pk4Var) {
        np4 np4Var = (np4) pk4Var.c;
        np4Var.getClass();
        this.i1 = np4Var;
        eb3 k0 = super.k0(pk4Var);
        nz6 nz6Var = this.b1;
        Handler handler = (Handler) nz6Var.b;
        if (handler != null) {
            handler.post(new bu6(nz6Var, np4Var, k0, (byte) 13));
        }
        return k0;
    }

    @Override
    public final String l() {
        return "MediaCodecAudioRenderer";
    }

    @Override
    public final void l0(np4 np4Var, MediaFormat mediaFormat) {
        int i;
        boolean z;
        int integer;
        np4 np4Var2 = this.j1;
        boolean z2 = true;
        gq5 gq5Var = null;
        if (np4Var2 != null) {
            np4Var = np4Var2;
        } else if (this.c0 != null) {
            mediaFormat.getClass();
            String str = np4Var.t;
            int i2 = np4Var.N;
            if ("audio/raw".equals(str)) {
                i = np4Var.Q;
            } else if (Build.VERSION.SDK_INT >= 24 && mediaFormat.containsKey("pcm-encoding")) {
                i = mediaFormat.getInteger("pcm-encoding");
            } else if (mediaFormat.containsKey("v-bits-per-sample")) {
                i = ifc.F(mediaFormat.getInteger("v-bits-per-sample"), ByteOrder.LITTLE_ENDIAN);
            } else {
                i = 2;
            }
            int integer2 = mediaFormat.getInteger("channel-count");
            int i3 = np4Var.O;
            if (i3 == -1 || i2 != integer2) {
                i3 = -1;
            }
            if (mediaFormat.containsKey("channel-mask") && (integer = mediaFormat.getInteger("channel-mask")) != 0 && Integer.bitCount(integer) == integer2) {
                i3 = integer;
            }
            mp4 mp4Var = new mp4();
            mp4Var.s = hi7.n("audio/raw");
            mp4Var.P = i;
            mp4Var.Q = np4Var.R;
            mp4Var.R = np4Var.S;
            mp4Var.l = np4Var.m;
            mp4Var.a = np4Var.a;
            mp4Var.b = np4Var.b;
            mp4Var.c = kq5.q(np4Var.c);
            mp4Var.d = np4Var.d;
            mp4Var.e = np4Var.e;
            mp4Var.f = np4Var.f;
            mp4Var.M = integer2;
            mp4Var.N = i3;
            mp4Var.O = mediaFormat.getInteger("sample-rate");
            np4Var = new np4(mp4Var);
            boolean z3 = this.g1;
            int i4 = np4Var.N;
            if (z3 && i4 == 6 && i2 < 6) {
                if (i2 >= 0) {
                    z = true;
                } else {
                    z = false;
                }
                kze.c(i2, "Invalid initialCapacity: %s", z);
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
                            c17.c("cannot store more than MAX_VALUE elements");
                            return;
                        }
                    }
                    int[] iArr2 = iArr;
                    iArr[i6] = i5;
                    i5++;
                    i6 = i7;
                    iArr = iArr2;
                }
                gq5Var = i6 == 0 ? gq5.c : new gq5(iArr, i6);
            } else if (this.h1) {
                if (i4 != 3) {
                    if (i4 != 5) {
                        if (i4 != 6) {
                            if (i4 != 7) {
                                if (i4 != 8) {
                                    gq5 gq5Var2 = qrc.a;
                                } else {
                                    gq5Var = qrc.e;
                                }
                            } else {
                                gq5Var = qrc.d;
                            }
                        } else {
                            gq5Var = qrc.c;
                        }
                    } else {
                        gq5Var = qrc.b;
                    }
                } else {
                    gq5Var = qrc.a;
                }
            }
        }
        try {
            int i9 = Build.VERSION.SDK_INT;
            x40 x40Var = this.c1;
            if (i9 >= 29) {
                if (this.x0) {
                    id9 id9Var = this.d;
                    id9Var.getClass();
                    if (id9Var.a != 0) {
                        id9 id9Var2 = this.d;
                        id9Var2.getClass();
                        byte b = id9Var2.a;
                        rb3 rb3Var = (rb3) x40Var;
                        if (i9 < 29) {
                            z2 = false;
                        }
                        kze.p(z2);
                        rb3Var.i = b;
                    }
                }
                rb3 rb3Var2 = (rb3) x40Var;
                if (i9 < 29) {
                    z2 = false;
                }
                kze.p(z2);
                rb3Var2.i = (byte) 0;
            }
            nba nbaVar = new nba(np4Var);
            nbaVar.b = gq5Var;
            nbaVar.c = this.G;
            nbaVar.d = this.H;
            ((rb3) x40Var).c(nbaVar.h());
            G0(this.d0);
        } catch (s40 e) {
            throw e(e, e.a, false, 5001);
        }
    }

    @Override
    public final void m0(long j) {
        ((rb3) this.c1).J = j;
    }

    @Override
    public final boolean n() {
        if (this.K0) {
            rb3 rb3Var = (rb3) this.c1;
            if (rb3Var.p()) {
                if (rb3Var.O && !rb3Var.n()) {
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
        if (((rb3) this.c1).n()) {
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
        ((rb3) this.c1).G = true;
    }

    @Override
    public final void q() {
        nz6 nz6Var = this.b1;
        this.m1 = true;
        this.i1 = null;
        this.r1 = -9223372036854775807L;
        this.o1 = false;
        try {
            ((rb3) this.c1).f();
            super.q();
        } finally {
            nz6Var.n(this.O0);
        }
    }

    @Override
    public final void r(boolean z, boolean z2) {
        ?? obj = new Object();
        this.O0 = obj;
        nz6 nz6Var = this.b1;
        Handler handler = (Handler) nz6Var.b;
        if (handler != null) {
            handler.post(new k40(nz6Var, obj, (byte) 1));
        }
        id9 id9Var = this.d;
        id9Var.getClass();
        boolean z3 = id9Var.b;
        x40 x40Var = this.c1;
        if (z3) {
            rb3 rb3Var = (rb3) x40Var;
            kze.p(rb3Var.S);
            if (!rb3Var.Y) {
                rb3Var.Y = true;
                rb3Var.v();
            }
        } else {
            rb3 rb3Var2 = (rb3) x40Var;
            if (rb3Var2.Y) {
                rb3Var2.Y = false;
                rb3Var2.v();
            }
        }
        ti8 ti8Var = this.f;
        ti8Var.getClass();
        rb3 rb3Var3 = (rb3) x40Var;
        rb3Var3.m = ti8Var;
        vjb vjbVar = this.h;
        vjbVar.getClass();
        ((m50) rb3Var3.r).f = vjbVar;
        rb3Var3.n = new tk3(this, (byte) 18);
    }

    @Override
    public final boolean r0(long j, long j2, ho6 ho6Var, ByteBuffer byteBuffer, int i, int i2, int i3, long j3, boolean z, boolean z2, np4 np4Var) {
        io6 io6Var;
        int i4;
        int i5;
        byteBuffer.getClass();
        this.r1 = -9223372036854775807L;
        if (this.j1 != null && (i2 & 2) != 0) {
            ho6Var.getClass();
            ho6Var.c(i);
            return true;
        } else if (z) {
            if (ho6Var != null) {
                ho6Var.c(i);
            }
            this.O0.f += i3;
            ((rb3) this.c1).G = true;
            return true;
        } else {
            try {
                try {
                    io6Var = this;
                } catch (RuntimeException e) {
                    throw e;
                } catch (Exception e2) {
                    ou9.i(e2);
                    return false;
                }
            } catch (t40 e3) {
                e = e3;
                io6Var = this;
            } catch (w40 e4) {
                e = e4;
                io6Var = this;
            }
            try {
                gg ggVar = new gg(io6Var, byteBuffer, j3, i3);
                if (ho6Var != null) {
                    ho6Var.i(ggVar);
                } else {
                    ggVar.run();
                }
                if (io6Var.e1.get()) {
                    if (ho6Var != null) {
                        ho6Var.c(i);
                    }
                    io6Var.O0.e += i3;
                    return true;
                }
                io6Var.r1 = j3;
                return false;
            } catch (t40 e5) {
                e = e5;
                t40 t40Var = e;
                np4 np4Var2 = io6Var.i1;
                if (io6Var.x0) {
                    id9 id9Var = io6Var.d;
                    id9Var.getClass();
                    if (id9Var.a != 0) {
                        i5 = 5004;
                        throw io6Var.e(t40Var, np4Var2, t40Var.a, i5);
                    }
                }
                i5 = 5001;
                throw io6Var.e(t40Var, np4Var2, t40Var.a, i5);
            } catch (w40 e6) {
                e = e6;
                w40 w40Var = e;
                if (io6Var.x0) {
                    id9 id9Var2 = io6Var.d;
                    id9Var2.getClass();
                    if (id9Var2.a != 0) {
                        i4 = 5003;
                        throw io6Var.e(w40Var, np4Var, w40Var.b, i4);
                    }
                }
                i4 = 5002;
                throw io6Var.e(w40Var, np4Var, w40Var.b, i4);
            }
        }
    }

    @Override
    public final void s(long j, boolean z, boolean z2) {
        super.s(j, z, z2);
        ((rb3) this.c1).f();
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
        fk6 fk6Var;
        ((m50) ((rb3) this.c1).r).d();
        if (Build.VERSION.SDK_INT >= 35 && (fk6Var = this.d1) != null) {
            fk6Var.b();
        }
    }

    @Override
    public final void u0() {
        int i;
        try {
            ((rb3) this.c1).t();
            long j = this.P0.h;
            if (j != -9223372036854775807L) {
                this.r1 = j;
            }
        } catch (w40 e) {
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
        x40 x40Var = this.c1;
        this.n1 = false;
        this.o1 = false;
        this.r1 = -9223372036854775807L;
        try {
            this.x0 = false;
            v0();
            t0();
            ht2.C(this.X, null);
            this.X = null;
        } finally {
            if (this.m1) {
                this.m1 = false;
                ((rb3) x40Var).w();
            }
        }
    }

    @Override
    public final void w() {
        ((rb3) this.c1).r();
        this.q1 = true;
    }

    @Override
    public final void x() {
        M0();
        this.q1 = false;
        ((rb3) this.c1).q();
        this.o1 = false;
        this.s1 = -9223372036854775807L;
        this.t1 = false;
    }

    @Override
    public final fo6 k() {
        return this;
    }
}
