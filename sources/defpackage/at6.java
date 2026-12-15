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
public class at6 extends ht6 implements xs6 {
    public final Context a1;
    public final vj2 b1;
    public final g50 c1;
    public final xo6 d1;
    public final AtomicBoolean e1;
    public int f1;
    public boolean g1;
    public boolean h1;
    public fs4 i1;
    public fs4 j1;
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

    public at6(Context context, ys6 ys6Var, Handler handler, j94 j94Var, g50 g50Var) {
        super(context.getApplicationContext(), 1, ys6Var);
        xo6 xo6Var;
        if (Build.VERSION.SDK_INT >= 35) {
            xo6Var = new xo6();
        } else {
            xo6Var = null;
        }
        this.a1 = context.getApplicationContext();
        this.c1 = g50Var;
        this.d1 = xo6Var;
        this.p1 = -1000;
        this.b1 = new vj2(handler, j94Var);
        this.e1 = new AtomicBoolean();
        this.r1 = -9223372036854775807L;
        this.s1 = -9223372036854775807L;
        this.t1 = false;
    }

    public static fi9 L0(fs4 fs4Var, boolean z, g50 g50Var) {
        dt6 dt6Var;
        if (fs4Var.t == null) {
            uu5 uu5Var = wu5.b;
            return fi9.e;
        }
        if (((ed3) g50Var).j(fs4Var) != 0) {
            List e = mt6.e("audio/raw", false, false);
            if (e.isEmpty()) {
                dt6Var = null;
            } else {
                dt6Var = (dt6) e.get(0);
            }
            if (dt6Var != null) {
                return wu5.u(dt6Var);
            }
        }
        return mt6.g(fs4Var, z, false);
    }

    @Override
    public final boolean E0(fs4 fs4Var) {
        mj9 mj9Var = this.d;
        mj9Var.getClass();
        if (mj9Var.a != 0) {
            int J0 = J0(fs4Var);
            if ((J0 & 512) != 0) {
                mj9 mj9Var2 = this.d;
                mj9Var2.getClass();
                if (mj9Var2.a == 2 || (J0 & 1024) != 0 || (fs4Var.R == 0 && fs4Var.S == 0)) {
                    return true;
                }
            }
        }
        if (((ed3) this.c1).j(fs4Var) != 0) {
            return true;
        }
        return false;
    }

    @Override
    public final int F0(defpackage.fs4 r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.at6.F0(fs4):int");
    }

    public final int J0(fs4 fs4Var) {
        s10 a;
        int i;
        ed3 ed3Var = (ed3) this.c1;
        if (ed3Var.a0) {
            a = s10.d;
        } else {
            w10 b = ((v50) ed3Var.r).b(ed3Var.i(fs4Var));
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

    public final int K0(dt6 dt6Var, fs4 fs4Var) {
        if ("OMX.google.raw.decoder".equals(dt6Var.a) && Build.VERSION.SDK_INT == 23 && !gmc.Q(this.a1)) {
            return -1;
        }
        return fs4Var.u;
    }

    @Override
    public rc3 M(dt6 dt6Var, fs4 fs4Var, fs4 fs4Var2, boolean z) {
        byte b;
        rc3 b2 = dt6Var.b(fs4Var, fs4Var2);
        int i = b2.e;
        if (this.X == null && E0(fs4Var2)) {
            i |= 32768;
        }
        if (K0(dt6Var, fs4Var2) > this.f1) {
            i |= 64;
        }
        int i2 = i;
        String str = dt6Var.a;
        if (i2 != 0) {
            b = 0;
        } else {
            b = b2.d;
        }
        return new rc3(str, fs4Var, fs4Var2, b, i2);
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
    public final ArrayList W(fs4 fs4Var, boolean z) {
        fi9 L0 = L0(fs4Var, z, this.c1);
        HashMap hashMap = mt6.a;
        ArrayList arrayList = new ArrayList(L0);
        Collections.sort(arrayList, new s01(new et6(this.a1, fs4Var, (byte) 1), (byte) 6));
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
    public final defpackage.eq Z(defpackage.dt6 r17, defpackage.fs4 r18, android.media.MediaCrypto r19, float r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.at6.Z(dt6, fs4, android.media.MediaCrypto, float):eq");
    }

    @Override
    public final void a0(nc3 nc3Var) {
        fs4 fs4Var;
        yj2 yj2Var;
        if (Build.VERSION.SDK_INT >= 29 && (fs4Var = nc3Var.a) != null && Objects.equals(fs4Var.t, "audio/opus") && this.x0) {
            ByteBuffer byteBuffer = nc3Var.f;
            byteBuffer.getClass();
            fs4 fs4Var2 = nc3Var.a;
            fs4Var2.getClass();
            int i = fs4Var2.R;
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
    public final void b(fo8 fo8Var) {
        ((ed3) this.c1).C(fo8Var);
    }

    @Override
    public final void d(int i, Object obj) {
        fo8 fo8Var;
        xo6 xo6Var;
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
                                if (Build.VERSION.SDK_INT >= 35 && (xo6Var = this.d1) != null) {
                                    xo6Var.d(intValue2);
                                    return;
                                }
                                return;
                            }
                            obj.getClass();
                            ed3 ed3Var2 = (ed3) g50Var;
                            ed3Var2.y = ((Boolean) obj).booleanValue();
                            if (ed3Var2.E()) {
                                fo8Var = fo8.d;
                            } else {
                                fo8Var = ed3Var2.x;
                            }
                            dd3 dd3Var = new dd3(fo8Var, -9223372036854775807L, -9223372036854775807L);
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
                        zs6 zs6Var = this.c0;
                        if (zs6Var != null && Build.VERSION.SDK_INT >= 35) {
                            Bundle bundle = new Bundle();
                            bundle.putInt("importance", Math.max(0, -this.p1));
                            zs6Var.setParameters(bundle);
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
    public final fo8 e() {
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
        zpd.d("MediaCodecAudioRenderer", "Audio codec error", exc);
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
    public final rc3 k0(oq4 oq4Var) {
        fs4 fs4Var = (fs4) oq4Var.c;
        fs4Var.getClass();
        this.i1 = fs4Var;
        rc3 k0 = super.k0(oq4Var);
        vj2 vj2Var = this.b1;
        Handler handler = (Handler) vj2Var.b;
        if (handler != null) {
            handler.post(new fy6(vj2Var, fs4Var, k0, (byte) 12));
        }
        return k0;
    }

    @Override
    public final String l() {
        return "MediaCodecAudioRenderer";
    }

    @Override
    public final void l0(fs4 fs4Var, MediaFormat mediaFormat) {
        int i;
        boolean z;
        int integer;
        fs4 fs4Var2 = this.j1;
        boolean z2 = true;
        su5 su5Var = null;
        if (fs4Var2 != null) {
            fs4Var = fs4Var2;
        } else if (this.c0 != null) {
            mediaFormat.getClass();
            String str = fs4Var.t;
            int i2 = fs4Var.N;
            if ("audio/raw".equals(str)) {
                i = fs4Var.Q;
            } else if (Build.VERSION.SDK_INT >= 24 && mediaFormat.containsKey("pcm-encoding")) {
                i = mediaFormat.getInteger("pcm-encoding");
            } else if (mediaFormat.containsKey("v-bits-per-sample")) {
                i = gmc.F(mediaFormat.getInteger("v-bits-per-sample"), ByteOrder.LITTLE_ENDIAN);
            } else {
                i = 2;
            }
            int integer2 = mediaFormat.getInteger("channel-count");
            int i3 = fs4Var.O;
            if (i3 == -1 || i2 != integer2) {
                i3 = -1;
            }
            if (mediaFormat.containsKey("channel-mask") && (integer = mediaFormat.getInteger("channel-mask")) != 0 && Integer.bitCount(integer) == integer2) {
                i3 = integer;
            }
            es4 es4Var = new es4();
            es4Var.s = qm7.n("audio/raw");
            es4Var.P = i;
            es4Var.Q = fs4Var.R;
            es4Var.R = fs4Var.S;
            es4Var.l = fs4Var.m;
            es4Var.a = fs4Var.a;
            es4Var.b = fs4Var.b;
            es4Var.c = wu5.q(fs4Var.c);
            es4Var.d = fs4Var.d;
            es4Var.e = fs4Var.e;
            es4Var.f = fs4Var.f;
            es4Var.M = integer2;
            es4Var.N = i3;
            es4Var.O = mediaFormat.getInteger("sample-rate");
            fs4Var = new fs4(es4Var);
            boolean z3 = this.g1;
            int i4 = fs4Var.N;
            if (z3 && i4 == 6 && i2 < 6) {
                if (i2 >= 0) {
                    z = true;
                } else {
                    z = false;
                }
                a7f.c(i2, "Invalid initialCapacity: %s", z);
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
                            f57.a("cannot store more than MAX_VALUE elements");
                            return;
                        }
                    }
                    int[] iArr2 = iArr;
                    iArr[i6] = i5;
                    i5++;
                    i6 = i7;
                    iArr = iArr2;
                }
                su5Var = i6 == 0 ? su5.c : new su5(iArr, i6);
            } else if (this.h1) {
                if (i4 != 3) {
                    if (i4 != 5) {
                        if (i4 != 6) {
                            if (i4 != 7) {
                                if (i4 != 8) {
                                    su5 su5Var2 = qyc.a;
                                } else {
                                    su5Var = qyc.e;
                                }
                            } else {
                                su5Var = qyc.d;
                            }
                        } else {
                            su5Var = qyc.c;
                        }
                    } else {
                        su5Var = qyc.b;
                    }
                } else {
                    su5Var = qyc.a;
                }
            }
        }
        try {
            int i9 = Build.VERSION.SDK_INT;
            g50 g50Var = this.c1;
            if (i9 >= 29) {
                if (this.x0) {
                    mj9 mj9Var = this.d;
                    mj9Var.getClass();
                    if (mj9Var.a != 0) {
                        mj9 mj9Var2 = this.d;
                        mj9Var2.getClass();
                        byte b = mj9Var2.a;
                        ed3 ed3Var = (ed3) g50Var;
                        if (i9 < 29) {
                            z2 = false;
                        }
                        a7f.p(z2);
                        ed3Var.i = b;
                    }
                }
                ed3 ed3Var2 = (ed3) g50Var;
                if (i9 < 29) {
                    z2 = false;
                }
                a7f.p(z2);
                ed3Var2.i = (byte) 0;
            }
            wha whaVar = new wha(fs4Var);
            whaVar.c = su5Var;
            whaVar.d = this.G;
            whaVar.e = this.H;
            ((ed3) g50Var).c(whaVar.f());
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
        mj9 mj9Var = this.d;
        mj9Var.getClass();
        boolean z3 = mj9Var.b;
        g50 g50Var = this.c1;
        if (z3) {
            ed3 ed3Var = (ed3) g50Var;
            a7f.p(ed3Var.S);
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
        zo8 zo8Var = this.f;
        zo8Var.getClass();
        ed3 ed3Var3 = (ed3) g50Var;
        ed3Var3.m = zo8Var;
        pqb pqbVar = this.h;
        pqbVar.getClass();
        ((v50) ed3Var3.r).f = pqbVar;
        ed3Var3.n = new vl4(this, (byte) 16);
    }

    @Override
    public final boolean r0(long j, long j2, zs6 zs6Var, ByteBuffer byteBuffer, int i, int i2, int i3, long j3, boolean z, boolean z2, fs4 fs4Var) {
        at6 at6Var;
        int i4;
        int i5;
        byteBuffer.getClass();
        this.r1 = -9223372036854775807L;
        if (this.j1 != null && (i2 & 2) != 0) {
            zs6Var.getClass();
            zs6Var.k(i);
            return true;
        } else if (z) {
            if (zs6Var != null) {
                zs6Var.k(i);
            }
            this.O0.f += i3;
            ((ed3) this.c1).G = true;
            return true;
        } else {
            try {
                try {
                    at6Var = this;
                    try {
                        ag agVar = new ag(at6Var, byteBuffer, j3, i3);
                        if (zs6Var != null) {
                            zs6Var.q(agVar);
                        } else {
                            agVar.run();
                        }
                        if (at6Var.e1.get()) {
                            if (zs6Var != null) {
                                zs6Var.k(i);
                            }
                            at6Var.O0.e += i3;
                            return true;
                        }
                        at6Var.r1 = j3;
                        return false;
                    } catch (c50 e) {
                        e = e;
                        c50 c50Var = e;
                        fs4 fs4Var2 = at6Var.i1;
                        if (at6Var.x0) {
                            mj9 mj9Var = at6Var.d;
                            mj9Var.getClass();
                            if (mj9Var.a != 0) {
                                i5 = 5004;
                                throw at6Var.h(c50Var, fs4Var2, c50Var.a, i5);
                            }
                        }
                        i5 = 5001;
                        throw at6Var.h(c50Var, fs4Var2, c50Var.a, i5);
                    } catch (f50 e2) {
                        e = e2;
                        f50 f50Var = e;
                        if (at6Var.x0) {
                            mj9 mj9Var2 = at6Var.d;
                            mj9Var2.getClass();
                            if (mj9Var2.a != 0) {
                                i4 = 5003;
                                throw at6Var.h(f50Var, fs4Var, f50Var.b, i4);
                            }
                        }
                        i4 = 5002;
                        throw at6Var.h(f50Var, fs4Var, f50Var.b, i4);
                    }
                } catch (RuntimeException e3) {
                    throw e3;
                } catch (Exception e4) {
                    gja.l(e4);
                    return false;
                }
            } catch (c50 e5) {
                e = e5;
                at6Var = this;
            } catch (f50 e6) {
                e = e6;
                at6Var = this;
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
        xo6 xo6Var;
        ((v50) ((ed3) this.c1).r).d();
        if (Build.VERSION.SDK_INT >= 35 && (xo6Var = this.d1) != null) {
            xo6Var.b();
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
    public final xs6 k() {
        return this;
    }
}
