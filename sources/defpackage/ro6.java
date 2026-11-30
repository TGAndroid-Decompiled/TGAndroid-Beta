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
public class ro6 extends xo6 implements oo6 {
    public final Context a1;
    public final uh2 b1;
    public final x30 c1;
    public final ok6 d1;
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

    public ro6(Context context, po6 po6Var, Handler handler, y64 y64Var, x30 x30Var) {
        super(context.getApplicationContext(), 1, po6Var);
        ok6 ok6Var;
        if (Build.VERSION.SDK_INT >= 35) {
            ok6Var = new ok6();
        } else {
            ok6Var = null;
        }
        this.a1 = context.getApplicationContext();
        this.c1 = x30Var;
        this.d1 = ok6Var;
        this.p1 = -1000;
        this.b1 = new uh2(handler, y64Var);
        this.e1 = new AtomicBoolean();
        this.r1 = -9223372036854775807L;
        this.s1 = -9223372036854775807L;
        this.t1 = false;
    }

    public static yc9 L0(np4 np4Var, boolean z, x30 x30Var) {
        uo6 uo6Var;
        if (np4Var.t == null) {
            qq5 qq5Var = sq5.b;
            return yc9.e;
        }
        if (((va3) x30Var).j(np4Var) != 0) {
            List e = dp6.e("audio/raw", false, false);
            if (e.isEmpty()) {
                uo6Var = null;
            } else {
                uo6Var = (uo6) e.get(0);
            }
            if (uo6Var != null) {
                return sq5.u(uo6Var);
            }
        }
        return dp6.g(np4Var, z, false);
    }

    @Override
    public final boolean E0(np4 np4Var) {
        fe9 fe9Var = this.d;
        fe9Var.getClass();
        if (fe9Var.a != 0) {
            int J0 = J0(np4Var);
            if ((J0 & 512) != 0) {
                fe9 fe9Var2 = this.d;
                fe9Var2.getClass();
                if (fe9Var2.a == 2 || (J0 & 1024) != 0 || (np4Var.R == 0 && np4Var.S == 0)) {
                    return true;
                }
            }
        }
        if (((va3) this.c1).j(np4Var) != 0) {
            return true;
        }
        return false;
    }

    @Override
    public final int F0(defpackage.np4 r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ro6.F0(np4):int");
    }

    public final int J0(np4 np4Var) {
        k00 a;
        int i;
        va3 va3Var = (va3) this.c1;
        if (va3Var.a0) {
            a = k00.d;
        } else {
            o00 b = ((m40) va3Var.r).b(va3Var.i(np4Var));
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

    public final int K0(uo6 uo6Var, np4 np4Var) {
        if ("OMX.google.raw.decoder".equals(uo6Var.a) && Build.VERSION.SDK_INT == 23 && !egc.Q(this.a1)) {
            return -1;
        }
        return np4Var.u;
    }

    @Override
    public ia3 M(uo6 uo6Var, np4 np4Var, np4 np4Var2, boolean z) {
        byte b;
        ia3 b2 = uo6Var.b(np4Var, np4Var2);
        int i = b2.e;
        if (this.X == null && E0(np4Var2)) {
            i |= 32768;
        }
        if (K0(uo6Var, np4Var2) > this.f1) {
            i |= 64;
        }
        int i2 = i;
        String str = uo6Var.a;
        if (i2 != 0) {
            b = 0;
        } else {
            b = b2.d;
        }
        return new ia3(str, np4Var, np4Var2, b, i2);
    }

    public final void M0() {
        n();
        long h = ((va3) this.c1).h();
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
        yc9 L0 = L0(np4Var, z, this.c1);
        HashMap hashMap = dp6.a;
        ArrayList arrayList = new ArrayList(L0);
        Collections.sort(arrayList, new kz0(new yo6(this.a1, np4Var, (byte) 0), (byte) 5));
        return arrayList;
    }

    @Override
    public final long X(long j, long j2, boolean z) {
        boolean z2;
        float f;
        va3 va3Var = (va3) this.c1;
        if (va3Var.n() && this.r1 != -9223372036854775807L) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!this.q1) {
            if (z2 || this.K0) {
                return 1000000L;
            }
        } else {
            long g = va3Var.g();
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
    public final defpackage.ep Z(defpackage.uo6 r17, defpackage.np4 r18, android.media.MediaCrypto r19, float r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ro6.Z(uo6, np4, android.media.MediaCrypto, float):ep");
    }

    @Override
    public final void a0(ea3 ea3Var) {
        np4 np4Var;
        xh2 xh2Var;
        if (Build.VERSION.SDK_INT >= 29 && (np4Var = ea3Var.a) != null && Objects.equals(np4Var.t, "audio/opus") && this.x0) {
            ByteBuffer byteBuffer = ea3Var.f;
            byteBuffer.getClass();
            np4 np4Var2 = ea3Var.a;
            np4Var2.getClass();
            int i = np4Var2.R;
            if (byteBuffer.remaining() == 8) {
                int i2 = (int) ((byteBuffer.order(ByteOrder.LITTLE_ENDIAN).getLong() * 48000) / 1000000000);
                va3 va3Var = (va3) this.c1;
                k40 k40Var = va3Var.t;
                if (k40Var != null && k40Var.c() && (xh2Var = va3Var.p) != null && ((r00) xh2Var.e).k) {
                    va3Var.t.d(i, i2);
                }
            }
        }
    }

    @Override
    public final void c(yi8 yi8Var) {
        ((va3) this.c1).C(yi8Var);
    }

    @Override
    public final void d(int i, Object obj) {
        yi8 yi8Var;
        ok6 ok6Var;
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
                                        ((va3) x30Var).y((s00) obj);
                                        return;
                                    }
                                    obj.getClass();
                                    int intValue = ((Integer) obj).intValue();
                                    va3 va3Var = (va3) x30Var;
                                    if (intValue == 0 || intValue == -1) {
                                        intValue = -1;
                                    }
                                    if (va3Var.X != intValue) {
                                        va3Var.X = intValue;
                                        va3Var.v();
                                        return;
                                    }
                                    return;
                                }
                                obj.getClass();
                                int intValue2 = ((Integer) obj).intValue();
                                ((va3) x30Var).z(intValue2);
                                if (Build.VERSION.SDK_INT >= 35 && (ok6Var = this.d1) != null) {
                                    ok6Var.d(intValue2);
                                    return;
                                }
                                return;
                            }
                            obj.getClass();
                            va3 va3Var2 = (va3) x30Var;
                            va3Var2.y = ((Boolean) obj).booleanValue();
                            if (va3Var2.E()) {
                                yi8Var = yi8.d;
                            } else {
                                yi8Var = va3Var2.x;
                            }
                            ua3 ua3Var = new ua3(yi8Var, -9223372036854775807L, -9223372036854775807L);
                            if (va3Var2.p()) {
                                va3Var2.v = ua3Var;
                                return;
                            } else {
                                va3Var2.w = ua3Var;
                                return;
                            }
                        }
                        obj.getClass();
                        this.p1 = ((Integer) obj).intValue();
                        qo6 qo6Var = this.c0;
                        if (qo6Var != null && Build.VERSION.SDK_INT >= 35) {
                            Bundle bundle = new Bundle();
                            bundle.putInt("importance", Math.max(0, -this.p1));
                            qo6Var.setParameters(bundle);
                            return;
                        }
                        return;
                    }
                    AudioDeviceInfo audioDeviceInfo = (AudioDeviceInfo) obj;
                    va3 va3Var3 = (va3) x30Var;
                    va3Var3.W = audioDeviceInfo;
                    k40 k40Var = va3Var3.t;
                    if (k40Var != null) {
                        k40Var.a.setPreferredDevice(audioDeviceInfo);
                        return;
                    }
                    return;
                }
                va0 va0Var = (va0) obj;
                va0Var.getClass();
                ((va3) x30Var).A(va0Var);
                return;
            }
            nz nzVar = (nz) obj;
            nzVar.getClass();
            va3 va3Var4 = (va3) x30Var;
            if (!va3Var4.u.equals(nzVar)) {
                va3Var4.u = nzVar;
                if (!va3Var4.Y) {
                    va3Var4.v();
                    return;
                }
                return;
            }
            return;
        }
        obj.getClass();
        float floatValue = ((Float) obj).floatValue();
        va3 va3Var5 = (va3) x30Var;
        if (va3Var5.K != floatValue) {
            va3Var5.K = floatValue;
            if (va3Var5.p()) {
                va3Var5.t.a.setVolume(va3Var5.K);
            }
        }
    }

    @Override
    public final yi8 f() {
        return ((va3) this.c1).x;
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
        xjd.d("MediaCodecAudioRenderer", "Audio codec error", exc);
        uh2 uh2Var = this.b1;
        Handler handler = (Handler) uh2Var.b;
        if (handler != null) {
            handler.post(new j30(uh2Var, exc, (byte) 0));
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
        uh2 uh2Var = this.b1;
        Handler handler = (Handler) uh2Var.b;
        if (handler != null) {
            handler.post(new n30(uh2Var, str, j, j2, (byte) 0));
        }
    }

    @Override
    public final void i0(zk2 zk2Var) {
        uh2 uh2Var = this.b1;
        Handler handler = (Handler) uh2Var.b;
        if (handler != null) {
            handler.post(new z20(uh2Var, zk2Var, (byte) 2));
        }
    }

    @Override
    public final void j0(String str) {
        uh2 uh2Var = this.b1;
        Handler handler = (Handler) uh2Var.b;
        if (handler != null) {
            handler.post(new z20(uh2Var, str, (byte) 1));
        }
    }

    @Override
    public final ia3 k0(ao4 ao4Var) {
        np4 np4Var = (np4) ao4Var.c;
        np4Var.getClass();
        this.i1 = np4Var;
        ia3 k0 = super.k0(ao4Var);
        uh2 uh2Var = this.b1;
        Handler handler = (Handler) uh2Var.b;
        if (handler != null) {
            handler.post(new ju6(uh2Var, np4Var, k0, (byte) 13));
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
        oq5 oq5Var = null;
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
                i = egc.F(mediaFormat.getInteger("v-bits-per-sample"), ByteOrder.LITTLE_ENDIAN);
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
            mp4Var.s = oi7.n("audio/raw");
            mp4Var.P = i;
            mp4Var.Q = np4Var.R;
            mp4Var.R = np4Var.S;
            mp4Var.l = np4Var.m;
            mp4Var.a = np4Var.a;
            mp4Var.b = np4Var.b;
            mp4Var.c = sq5.q(np4Var.c);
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
                u0f.c(i2, "Invalid initialCapacity: %s", z);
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
                            j17.c("cannot store more than MAX_VALUE elements");
                            return;
                        }
                    }
                    int[] iArr2 = iArr;
                    iArr[i6] = i5;
                    i5++;
                    i6 = i7;
                    iArr = iArr2;
                }
                oq5Var = i6 == 0 ? oq5.c : new oq5(iArr, i6);
            } else if (this.h1) {
                if (i4 != 3) {
                    if (i4 != 5) {
                        if (i4 != 6) {
                            if (i4 != 7) {
                                if (i4 != 8) {
                                    oq5 oq5Var2 = qsc.a;
                                } else {
                                    oq5Var = qsc.e;
                                }
                            } else {
                                oq5Var = qsc.d;
                            }
                        } else {
                            oq5Var = qsc.c;
                        }
                    } else {
                        oq5Var = qsc.b;
                    }
                } else {
                    oq5Var = qsc.a;
                }
            }
        }
        try {
            int i9 = Build.VERSION.SDK_INT;
            x30 x30Var = this.c1;
            if (i9 >= 29) {
                if (this.x0) {
                    fe9 fe9Var = this.d;
                    fe9Var.getClass();
                    if (fe9Var.a != 0) {
                        fe9 fe9Var2 = this.d;
                        fe9Var2.getClass();
                        byte b = fe9Var2.a;
                        va3 va3Var = (va3) x30Var;
                        if (i9 < 29) {
                            z2 = false;
                        }
                        u0f.p(z2);
                        va3Var.i = b;
                    }
                }
                va3 va3Var2 = (va3) x30Var;
                if (i9 < 29) {
                    z2 = false;
                }
                u0f.p(z2);
                va3Var2.i = (byte) 0;
            }
            nca ncaVar = new nca(np4Var);
            ncaVar.b = oq5Var;
            ncaVar.c = this.G;
            ncaVar.d = this.H;
            ((va3) x30Var).c(ncaVar.k());
            G0(this.d0);
        } catch (s30 e) {
            throw e(e, e.a, false, 5001);
        }
    }

    @Override
    public final void m0(long j) {
        ((va3) this.c1).J = j;
    }

    @Override
    public final boolean n() {
        if (this.K0) {
            va3 va3Var = (va3) this.c1;
            if (va3Var.p()) {
                if (va3Var.O && !va3Var.n()) {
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
        if (((va3) this.c1).n()) {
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
        ((va3) this.c1).G = true;
    }

    @Override
    public final void q() {
        uh2 uh2Var = this.b1;
        this.m1 = true;
        this.i1 = null;
        this.r1 = -9223372036854775807L;
        this.o1 = false;
        try {
            ((va3) this.c1).f();
            super.q();
        } finally {
            uh2Var.y(this.O0);
        }
    }

    @Override
    public final void r(boolean z, boolean z2) {
        ?? obj = new Object();
        this.O0 = obj;
        uh2 uh2Var = this.b1;
        Handler handler = (Handler) uh2Var.b;
        if (handler != null) {
            handler.post(new k30(uh2Var, obj, (byte) 1));
        }
        fe9 fe9Var = this.d;
        fe9Var.getClass();
        boolean z3 = fe9Var.b;
        x30 x30Var = this.c1;
        if (z3) {
            va3 va3Var = (va3) x30Var;
            u0f.p(va3Var.S);
            if (!va3Var.Y) {
                va3Var.Y = true;
                va3Var.v();
            }
        } else {
            va3 va3Var2 = (va3) x30Var;
            if (va3Var2.Y) {
                va3Var2.Y = false;
                va3Var2.v();
            }
        }
        sj8 sj8Var = this.f;
        sj8Var.getClass();
        va3 va3Var3 = (va3) x30Var;
        va3Var3.m = sj8Var;
        skb skbVar = this.h;
        skbVar.getClass();
        ((m40) va3Var3.r).f = skbVar;
        va3Var3.n = new yj3(this, (byte) 18);
    }

    @Override
    public final boolean r0(long j, long j2, qo6 qo6Var, ByteBuffer byteBuffer, int i, int i2, int i3, long j3, boolean z, boolean z2, np4 np4Var) {
        ro6 ro6Var;
        int i4;
        int i5;
        byteBuffer.getClass();
        this.r1 = -9223372036854775807L;
        if (this.j1 != null && (i2 & 2) != 0) {
            qo6Var.getClass();
            qo6Var.c(i);
            return true;
        } else if (z) {
            if (qo6Var != null) {
                qo6Var.c(i);
            }
            this.O0.f += i3;
            ((va3) this.c1).G = true;
            return true;
        } else {
            try {
                try {
                    ro6Var = this;
                } catch (RuntimeException e) {
                    throw e;
                } catch (Exception e2) {
                    qja.k(e2);
                    return false;
                }
            } catch (t30 e3) {
                e = e3;
                ro6Var = this;
            } catch (w30 e4) {
                e = e4;
                ro6Var = this;
            }
            try {
                ff ffVar = new ff(ro6Var, byteBuffer, j3, i3);
                if (qo6Var != null) {
                    qo6Var.i(ffVar);
                } else {
                    ffVar.run();
                }
                if (ro6Var.e1.get()) {
                    if (qo6Var != null) {
                        qo6Var.c(i);
                    }
                    ro6Var.O0.e += i3;
                    return true;
                }
                ro6Var.r1 = j3;
                return false;
            } catch (t30 e5) {
                e = e5;
                t30 t30Var = e;
                np4 np4Var2 = ro6Var.i1;
                if (ro6Var.x0) {
                    fe9 fe9Var = ro6Var.d;
                    fe9Var.getClass();
                    if (fe9Var.a != 0) {
                        i5 = 5004;
                        throw ro6Var.e(t30Var, np4Var2, t30Var.a, i5);
                    }
                }
                i5 = 5001;
                throw ro6Var.e(t30Var, np4Var2, t30Var.a, i5);
            } catch (w30 e6) {
                e = e6;
                w30 w30Var = e;
                if (ro6Var.x0) {
                    fe9 fe9Var2 = ro6Var.d;
                    fe9Var2.getClass();
                    if (fe9Var2.a != 0) {
                        i4 = 5003;
                        throw ro6Var.e(w30Var, np4Var, w30Var.b, i4);
                    }
                }
                i4 = 5002;
                throw ro6Var.e(w30Var, np4Var, w30Var.b, i4);
            }
        }
    }

    @Override
    public final void s(long j, boolean z, boolean z2) {
        super.s(j, z, z2);
        ((va3) this.c1).f();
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
        ok6 ok6Var;
        ((m40) ((va3) this.c1).r).d();
        if (Build.VERSION.SDK_INT >= 35 && (ok6Var = this.d1) != null) {
            ok6Var.b();
        }
    }

    @Override
    public final void u0() {
        int i;
        try {
            ((va3) this.c1).t();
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
            ls2.C(this.X, null);
            this.X = null;
        } finally {
            if (this.m1) {
                this.m1 = false;
                ((va3) x30Var).w();
            }
        }
    }

    @Override
    public final void w() {
        ((va3) this.c1).r();
        this.q1 = true;
    }

    @Override
    public final void x() {
        M0();
        this.q1 = false;
        ((va3) this.c1).q();
        this.o1 = false;
        this.s1 = -9223372036854775807L;
        this.t1 = false;
    }

    @Override
    public final oo6 k() {
        return this;
    }
}
