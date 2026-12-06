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
public class br6 extends hr6 implements yq6 {
    public final Context a1;
    public final fj2 b1;
    public final a50 c1;
    public final wm6 d1;
    public final AtomicBoolean e1;
    public int f1;
    public boolean g1;
    public boolean h1;
    public or4 i1;
    public or4 j1;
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

    public br6(Context context, zq6 zq6Var, Handler handler, s84 s84Var, a50 a50Var) {
        super(context.getApplicationContext(), 1, zq6Var);
        wm6 wm6Var;
        if (Build.VERSION.SDK_INT >= 35) {
            wm6Var = new wm6();
        } else {
            wm6Var = null;
        }
        this.a1 = context.getApplicationContext();
        this.c1 = a50Var;
        this.d1 = wm6Var;
        this.p1 = -1000;
        this.b1 = new fj2(handler, s84Var);
        this.e1 = new AtomicBoolean();
        this.r1 = -9223372036854775807L;
        this.s1 = -9223372036854775807L;
        this.t1 = false;
    }

    public static ig9 L0(or4 or4Var, boolean z, a50 a50Var) {
        er6 er6Var;
        if (or4Var.t == null) {
            ws5 ws5Var = ys5.b;
            return ig9.e;
        }
        if (((nc3) a50Var).j(or4Var) != 0) {
            List e = nr6.e("audio/raw", false, false);
            if (e.isEmpty()) {
                er6Var = null;
            } else {
                er6Var = (er6) e.get(0);
            }
            if (er6Var != null) {
                return ys5.u(er6Var);
            }
        }
        return nr6.g(or4Var, z, false);
    }

    @Override
    public final boolean E0(or4 or4Var) {
        qh9 qh9Var = this.d;
        qh9Var.getClass();
        if (qh9Var.a != 0) {
            int J0 = J0(or4Var);
            if ((J0 & 512) != 0) {
                qh9 qh9Var2 = this.d;
                qh9Var2.getClass();
                if (qh9Var2.a == 2 || (J0 & 1024) != 0 || (or4Var.R == 0 && or4Var.S == 0)) {
                    return true;
                }
            }
        }
        if (((nc3) this.c1).j(or4Var) != 0) {
            return true;
        }
        return false;
    }

    @Override
    public final int F0(defpackage.or4 r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.br6.F0(or4):int");
    }

    public final int J0(or4 or4Var) {
        o10 a;
        int i;
        nc3 nc3Var = (nc3) this.c1;
        if (nc3Var.a0) {
            a = o10.d;
        } else {
            s10 b = ((p50) nc3Var.r).b(nc3Var.i(or4Var));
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

    public final int K0(er6 er6Var, or4 or4Var) {
        if ("OMX.google.raw.decoder".equals(er6Var.a) && Build.VERSION.SDK_INT == 23 && !dkc.Q(this.a1)) {
            return -1;
        }
        return or4Var.u;
    }

    @Override
    public ac3 M(er6 er6Var, or4 or4Var, or4 or4Var2, boolean z) {
        byte b;
        ac3 b2 = er6Var.b(or4Var, or4Var2);
        int i = b2.e;
        if (this.X == null && E0(or4Var2)) {
            i |= 32768;
        }
        if (K0(er6Var, or4Var2) > this.f1) {
            i |= 64;
        }
        int i2 = i;
        String str = er6Var.a;
        if (i2 != 0) {
            b = 0;
        } else {
            b = b2.d;
        }
        return new ac3(str, or4Var, or4Var2, b, i2);
    }

    public final void M0() {
        n();
        long h = ((nc3) this.c1).h();
        if (h != Long.MIN_VALUE) {
            if (!this.l1) {
                h = Math.max(this.k1, h);
            }
            this.k1 = h;
            this.l1 = false;
        }
    }

    @Override
    public final ArrayList W(or4 or4Var, boolean z) {
        ig9 L0 = L0(or4Var, z, this.c1);
        HashMap hashMap = nr6.a;
        ArrayList arrayList = new ArrayList(L0);
        Collections.sort(arrayList, new n01(new ir6(this.a1, or4Var, (byte) 0), (byte) 6));
        return arrayList;
    }

    @Override
    public final long X(long j, long j2, boolean z) {
        boolean z2;
        float f;
        nc3 nc3Var = (nc3) this.c1;
        if (nc3Var.n() && this.r1 != -9223372036854775807L) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!this.q1) {
            if (z2 || this.K0) {
                return 1000000L;
            }
        } else {
            long g = nc3Var.g();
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
    public final defpackage.wp Z(defpackage.er6 r17, defpackage.or4 r18, android.media.MediaCrypto r19, float r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.br6.Z(er6, or4, android.media.MediaCrypto, float):wp");
    }

    @Override
    public final void a0(wb3 wb3Var) {
        or4 or4Var;
        ij2 ij2Var;
        if (Build.VERSION.SDK_INT >= 29 && (or4Var = wb3Var.a) != null && Objects.equals(or4Var.t, "audio/opus") && this.x0) {
            ByteBuffer byteBuffer = wb3Var.f;
            byteBuffer.getClass();
            or4 or4Var2 = wb3Var.a;
            or4Var2.getClass();
            int i = or4Var2.R;
            if (byteBuffer.remaining() == 8) {
                int i2 = (int) ((byteBuffer.order(ByteOrder.LITTLE_ENDIAN).getLong() * 48000) / 1000000000);
                nc3 nc3Var = (nc3) this.c1;
                n50 n50Var = nc3Var.t;
                if (n50Var != null && n50Var.c() && (ij2Var = nc3Var.p) != null && ((v10) ij2Var.e).k) {
                    nc3Var.t.d(i, i2);
                }
            }
        }
    }

    @Override
    public final void c(im8 im8Var) {
        ((nc3) this.c1).C(im8Var);
    }

    @Override
    public final void d(int i, Object obj) {
        im8 im8Var;
        wm6 wm6Var;
        a50 a50Var = this.c1;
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
                                        ((nc3) a50Var).y((w10) obj);
                                        return;
                                    }
                                    obj.getClass();
                                    int intValue = ((Integer) obj).intValue();
                                    nc3 nc3Var = (nc3) a50Var;
                                    if (intValue == 0 || intValue == -1) {
                                        intValue = -1;
                                    }
                                    if (nc3Var.X != intValue) {
                                        nc3Var.X = intValue;
                                        nc3Var.v();
                                        return;
                                    }
                                    return;
                                }
                                obj.getClass();
                                int intValue2 = ((Integer) obj).intValue();
                                ((nc3) a50Var).z(intValue2);
                                if (Build.VERSION.SDK_INT >= 35 && (wm6Var = this.d1) != null) {
                                    wm6Var.d(intValue2);
                                    return;
                                }
                                return;
                            }
                            obj.getClass();
                            nc3 nc3Var2 = (nc3) a50Var;
                            nc3Var2.y = ((Boolean) obj).booleanValue();
                            if (nc3Var2.E()) {
                                im8Var = im8.d;
                            } else {
                                im8Var = nc3Var2.x;
                            }
                            mc3 mc3Var = new mc3(im8Var, -9223372036854775807L, -9223372036854775807L);
                            if (nc3Var2.p()) {
                                nc3Var2.v = mc3Var;
                                return;
                            } else {
                                nc3Var2.w = mc3Var;
                                return;
                            }
                        }
                        obj.getClass();
                        this.p1 = ((Integer) obj).intValue();
                        ar6 ar6Var = this.c0;
                        if (ar6Var != null && Build.VERSION.SDK_INT >= 35) {
                            Bundle bundle = new Bundle();
                            bundle.putInt("importance", Math.max(0, -this.p1));
                            ar6Var.setParameters(bundle);
                            return;
                        }
                        return;
                    }
                    AudioDeviceInfo audioDeviceInfo = (AudioDeviceInfo) obj;
                    nc3 nc3Var3 = (nc3) a50Var;
                    nc3Var3.W = audioDeviceInfo;
                    n50 n50Var = nc3Var3.t;
                    if (n50Var != null) {
                        n50Var.a.setPreferredDevice(audioDeviceInfo);
                        return;
                    }
                    return;
                }
                yb0 yb0Var = (yb0) obj;
                yb0Var.getClass();
                ((nc3) a50Var).A(yb0Var);
                return;
            }
            t00 t00Var = (t00) obj;
            t00Var.getClass();
            nc3 nc3Var4 = (nc3) a50Var;
            if (!nc3Var4.u.equals(t00Var)) {
                nc3Var4.u = t00Var;
                if (!nc3Var4.Y) {
                    nc3Var4.v();
                    return;
                }
                return;
            }
            return;
        }
        obj.getClass();
        float floatValue = ((Float) obj).floatValue();
        nc3 nc3Var5 = (nc3) a50Var;
        if (nc3Var5.K != floatValue) {
            nc3Var5.K = floatValue;
            if (nc3Var5.p()) {
                nc3Var5.t.a.setVolume(nc3Var5.K);
            }
        }
    }

    @Override
    public final void g0(Exception exc) {
        vnd.d("MediaCodecAudioRenderer", "Audio codec error", exc);
        fj2 fj2Var = this.b1;
        Handler handler = (Handler) fj2Var.b;
        if (handler != null) {
            handler.post(new m40(fj2Var, exc, (byte) 0));
        }
    }

    @Override
    public final void h0(long j, long j2, String str) {
        fj2 fj2Var = this.b1;
        Handler handler = (Handler) fj2Var.b;
        if (handler != null) {
            handler.post(new q40(fj2Var, str, j, j2, (byte) 0));
        }
    }

    @Override
    public final String i() {
        return "MediaCodecAudioRenderer";
    }

    @Override
    public final void i0(km2 km2Var) {
        fj2 fj2Var = this.b1;
        Handler handler = (Handler) fj2Var.b;
        if (handler != null) {
            handler.post(new c40(fj2Var, km2Var, (byte) 2));
        }
    }

    @Override
    public final im8 j() {
        return ((nc3) this.c1).x;
    }

    @Override
    public final void j0(String str) {
        fj2 fj2Var = this.b1;
        Handler handler = (Handler) fj2Var.b;
        if (handler != null) {
            handler.post(new c40(fj2Var, str, (byte) 1));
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
    public final ac3 k0(xp4 xp4Var) {
        or4 or4Var = (or4) xp4Var.c;
        or4Var.getClass();
        this.i1 = or4Var;
        ac3 k0 = super.k0(xp4Var);
        fj2 fj2Var = this.b1;
        Handler handler = (Handler) fj2Var.b;
        if (handler != null) {
            handler.post(new rw6(fj2Var, or4Var, k0, (byte) 13));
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
    public final void l0(or4 or4Var, MediaFormat mediaFormat) {
        int i;
        boolean z;
        int integer;
        or4 or4Var2 = this.j1;
        boolean z2 = true;
        us5 us5Var = null;
        if (or4Var2 != null) {
            or4Var = or4Var2;
        } else if (this.c0 != null) {
            mediaFormat.getClass();
            String str = or4Var.t;
            int i2 = or4Var.N;
            if ("audio/raw".equals(str)) {
                i = or4Var.Q;
            } else if (Build.VERSION.SDK_INT >= 24 && mediaFormat.containsKey("pcm-encoding")) {
                i = mediaFormat.getInteger("pcm-encoding");
            } else if (mediaFormat.containsKey("v-bits-per-sample")) {
                i = dkc.F(mediaFormat.getInteger("v-bits-per-sample"), ByteOrder.LITTLE_ENDIAN);
            } else {
                i = 2;
            }
            int integer2 = mediaFormat.getInteger("channel-count");
            int i3 = or4Var.O;
            if (i3 == -1 || i2 != integer2) {
                i3 = -1;
            }
            if (mediaFormat.containsKey("channel-mask") && (integer = mediaFormat.getInteger("channel-mask")) != 0 && Integer.bitCount(integer) == integer2) {
                i3 = integer;
            }
            nr4 nr4Var = new nr4();
            nr4Var.s = al7.n("audio/raw");
            nr4Var.P = i;
            nr4Var.Q = or4Var.R;
            nr4Var.R = or4Var.S;
            nr4Var.l = or4Var.m;
            nr4Var.a = or4Var.a;
            nr4Var.b = or4Var.b;
            nr4Var.c = ys5.q(or4Var.c);
            nr4Var.d = or4Var.d;
            nr4Var.e = or4Var.e;
            nr4Var.f = or4Var.f;
            nr4Var.M = integer2;
            nr4Var.N = i3;
            nr4Var.O = mediaFormat.getInteger("sample-rate");
            or4Var = new or4(nr4Var);
            boolean z3 = this.g1;
            int i4 = or4Var.N;
            if (z3 && i4 == 6 && i2 < 6) {
                if (i2 >= 0) {
                    z = true;
                } else {
                    z = false;
                }
                u4f.c(i2, "Invalid initialCapacity: %s", z);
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
                            s37.b("cannot store more than MAX_VALUE elements");
                            return;
                        }
                    }
                    int[] iArr2 = iArr;
                    iArr[i6] = i5;
                    i5++;
                    i6 = i7;
                    iArr = iArr2;
                }
                us5Var = i6 == 0 ? us5.c : new us5(iArr, i6);
            } else if (this.h1) {
                if (i4 != 3) {
                    if (i4 != 5) {
                        if (i4 != 6) {
                            if (i4 != 7) {
                                if (i4 != 8) {
                                    us5 us5Var2 = mwc.a;
                                } else {
                                    us5Var = mwc.e;
                                }
                            } else {
                                us5Var = mwc.d;
                            }
                        } else {
                            us5Var = mwc.c;
                        }
                    } else {
                        us5Var = mwc.b;
                    }
                } else {
                    us5Var = mwc.a;
                }
            }
        }
        try {
            int i9 = Build.VERSION.SDK_INT;
            a50 a50Var = this.c1;
            if (i9 >= 29) {
                if (this.x0) {
                    qh9 qh9Var = this.d;
                    qh9Var.getClass();
                    if (qh9Var.a != 0) {
                        qh9 qh9Var2 = this.d;
                        qh9Var2.getClass();
                        byte b = qh9Var2.a;
                        nc3 nc3Var = (nc3) a50Var;
                        if (i9 < 29) {
                            z2 = false;
                        }
                        u4f.p(z2);
                        nc3Var.i = b;
                    }
                }
                nc3 nc3Var2 = (nc3) a50Var;
                if (i9 < 29) {
                    z2 = false;
                }
                u4f.p(z2);
                nc3Var2.i = (byte) 0;
            }
            zfa zfaVar = new zfa(or4Var);
            zfaVar.b = us5Var;
            zfaVar.c = this.G;
            zfaVar.d = this.H;
            ((nc3) a50Var).c(zfaVar.h());
            G0(this.d0);
        } catch (v40 e) {
            throw e(e, e.a, false, 5001);
        }
    }

    @Override
    public final void m0(long j) {
        ((nc3) this.c1).J = j;
    }

    @Override
    public final boolean n() {
        if (this.K0) {
            nc3 nc3Var = (nc3) this.c1;
            if (nc3Var.p()) {
                if (nc3Var.O && !nc3Var.n()) {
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
        if (((nc3) this.c1).n()) {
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
        ((nc3) this.c1).G = true;
    }

    @Override
    public final void q() {
        fj2 fj2Var = this.b1;
        this.m1 = true;
        this.i1 = null;
        this.r1 = -9223372036854775807L;
        this.o1 = false;
        try {
            ((nc3) this.c1).f();
            super.q();
        } finally {
            fj2Var.s(this.O0);
        }
    }

    @Override
    public final void r(boolean z, boolean z2) {
        ?? obj = new Object();
        this.O0 = obj;
        fj2 fj2Var = this.b1;
        Handler handler = (Handler) fj2Var.b;
        if (handler != null) {
            handler.post(new n40(fj2Var, obj, (byte) 1));
        }
        qh9 qh9Var = this.d;
        qh9Var.getClass();
        boolean z3 = qh9Var.b;
        a50 a50Var = this.c1;
        if (z3) {
            nc3 nc3Var = (nc3) a50Var;
            u4f.p(nc3Var.S);
            if (!nc3Var.Y) {
                nc3Var.Y = true;
                nc3Var.v();
            }
        } else {
            nc3 nc3Var2 = (nc3) a50Var;
            if (nc3Var2.Y) {
                nc3Var2.Y = false;
                nc3Var2.v();
            }
        }
        cn8 cn8Var = this.f;
        cn8Var.getClass();
        nc3 nc3Var3 = (nc3) a50Var;
        nc3Var3.m = cn8Var;
        mob mobVar = this.h;
        mobVar.getClass();
        ((p50) nc3Var3.r).f = mobVar;
        nc3Var3.n = new xu4(this, (byte) 12);
    }

    @Override
    public final boolean r0(long j, long j2, ar6 ar6Var, ByteBuffer byteBuffer, int i, int i2, int i3, long j3, boolean z, boolean z2, or4 or4Var) {
        br6 br6Var;
        int i4;
        int i5;
        byteBuffer.getClass();
        this.r1 = -9223372036854775807L;
        if (this.j1 != null && (i2 & 2) != 0) {
            ar6Var.getClass();
            ar6Var.c(i);
            return true;
        } else if (z) {
            if (ar6Var != null) {
                ar6Var.c(i);
            }
            this.O0.f += i3;
            ((nc3) this.c1).G = true;
            return true;
        } else {
            try {
                try {
                    br6Var = this;
                } catch (RuntimeException e) {
                    throw e;
                } catch (Exception e2) {
                    dma.k(e2);
                    return false;
                }
            } catch (w40 e3) {
                e = e3;
                br6Var = this;
            } catch (z40 e4) {
                e = e4;
                br6Var = this;
            }
            try {
                uf ufVar = new uf(br6Var, byteBuffer, j3, i3);
                if (ar6Var != null) {
                    ar6Var.i(ufVar);
                } else {
                    ufVar.run();
                }
                if (br6Var.e1.get()) {
                    if (ar6Var != null) {
                        ar6Var.c(i);
                    }
                    br6Var.O0.e += i3;
                    return true;
                }
                br6Var.r1 = j3;
                return false;
            } catch (w40 e5) {
                e = e5;
                w40 w40Var = e;
                or4 or4Var2 = br6Var.i1;
                if (br6Var.x0) {
                    qh9 qh9Var = br6Var.d;
                    qh9Var.getClass();
                    if (qh9Var.a != 0) {
                        i5 = 5004;
                        throw br6Var.e(w40Var, or4Var2, w40Var.a, i5);
                    }
                }
                i5 = 5001;
                throw br6Var.e(w40Var, or4Var2, w40Var.a, i5);
            } catch (z40 e6) {
                e = e6;
                z40 z40Var = e;
                if (br6Var.x0) {
                    qh9 qh9Var2 = br6Var.d;
                    qh9Var2.getClass();
                    if (qh9Var2.a != 0) {
                        i4 = 5003;
                        throw br6Var.e(z40Var, or4Var, z40Var.b, i4);
                    }
                }
                i4 = 5002;
                throw br6Var.e(z40Var, or4Var, z40Var.b, i4);
            }
        }
    }

    @Override
    public final void s(long j, boolean z, boolean z2) {
        super.s(j, z, z2);
        ((nc3) this.c1).f();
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
        wm6 wm6Var;
        ((p50) ((nc3) this.c1).r).d();
        if (Build.VERSION.SDK_INT >= 35 && (wm6Var = this.d1) != null) {
            wm6Var.b();
        }
    }

    @Override
    public final void u0() {
        int i;
        try {
            ((nc3) this.c1).t();
            long j = this.P0.h;
            if (j != -9223372036854775807L) {
                this.r1 = j;
            }
        } catch (z40 e) {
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
        a50 a50Var = this.c1;
        this.n1 = false;
        this.o1 = false;
        this.r1 = -9223372036854775807L;
        try {
            this.x0 = false;
            v0();
            t0();
            gu2.C(this.X, null);
            this.X = null;
        } finally {
            if (this.m1) {
                this.m1 = false;
                ((nc3) a50Var).w();
            }
        }
    }

    @Override
    public final void w() {
        ((nc3) this.c1).r();
        this.q1 = true;
    }

    @Override
    public final void x() {
        M0();
        this.q1 = false;
        ((nc3) this.c1).q();
        this.o1 = false;
        this.s1 = -9223372036854775807L;
        this.t1 = false;
    }

    @Override
    public final yq6 h() {
        return this;
    }
}
