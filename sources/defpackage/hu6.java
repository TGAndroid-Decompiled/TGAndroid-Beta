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
public class hu6 extends nu6 implements eu6 {
    public final Context a1;
    public final vj2 b1;
    public final g50 c1;
    public final qp6 d1;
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

    public hu6(Context context, fu6 fu6Var, Handler handler, j94 j94Var, g50 g50Var) {
        super(context.getApplicationContext(), 1, fu6Var);
        qp6 qp6Var;
        if (Build.VERSION.SDK_INT >= 35) {
            qp6Var = new qp6();
        } else {
            qp6Var = null;
        }
        this.a1 = context.getApplicationContext();
        this.c1 = g50Var;
        this.d1 = qp6Var;
        this.p1 = -1000;
        this.b1 = new vj2(handler, j94Var);
        this.e1 = new AtomicBoolean();
        this.r1 = -9223372036854775807L;
        this.s1 = -9223372036854775807L;
        this.t1 = false;
    }

    public static gk9 L0(is4 is4Var, boolean z, g50 g50Var) {
        ku6 ku6Var;
        if (is4Var.t == null) {
            jv5 jv5Var = lv5.b;
            return gk9.e;
        }
        if (((zc3) g50Var).j(is4Var) != 0) {
            List e = su6.e("audio/raw", false, false);
            if (e.isEmpty()) {
                ku6Var = null;
            } else {
                ku6Var = (ku6) e.get(0);
            }
            if (ku6Var != null) {
                return lv5.u(ku6Var);
            }
        }
        return su6.g(is4Var, z, false);
    }

    @Override
    public final boolean E0(is4 is4Var) {
        nl9 nl9Var = this.d;
        nl9Var.getClass();
        if (nl9Var.a != 0) {
            int J0 = J0(is4Var);
            if ((J0 & 512) != 0) {
                nl9 nl9Var2 = this.d;
                nl9Var2.getClass();
                if (nl9Var2.a == 2 || (J0 & 1024) != 0 || (is4Var.R == 0 && is4Var.S == 0)) {
                    return true;
                }
            }
        }
        if (((zc3) this.c1).j(is4Var) != 0) {
            return true;
        }
        return false;
    }

    @Override
    public final int F0(defpackage.is4 r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hu6.F0(is4):int");
    }

    public final int J0(is4 is4Var) {
        s10 a;
        int i;
        zc3 zc3Var = (zc3) this.c1;
        if (zc3Var.a0) {
            a = s10.d;
        } else {
            w10 b = ((v50) zc3Var.r).b(zc3Var.i(is4Var));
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

    public final int K0(ku6 ku6Var, is4 is4Var) {
        if ("OMX.google.raw.decoder".equals(ku6Var.a) && Build.VERSION.SDK_INT == 23 && !spc.Q(this.a1)) {
            return -1;
        }
        return is4Var.u;
    }

    @Override
    public mc3 M(ku6 ku6Var, is4 is4Var, is4 is4Var2, boolean z) {
        byte b;
        mc3 b2 = ku6Var.b(is4Var, is4Var2);
        int i = b2.e;
        if (this.X == null && E0(is4Var2)) {
            i |= 32768;
        }
        if (K0(ku6Var, is4Var2) > this.f1) {
            i |= 64;
        }
        int i2 = i;
        String str = ku6Var.a;
        if (i2 != 0) {
            b = 0;
        } else {
            b = b2.d;
        }
        return new mc3(str, is4Var, is4Var2, b, i2);
    }

    public final void M0() {
        n();
        long h = ((zc3) this.c1).h();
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
        gk9 L0 = L0(is4Var, z, this.c1);
        HashMap hashMap = su6.a;
        ArrayList arrayList = new ArrayList(L0);
        Collections.sort(arrayList, new p01(new yo6(this.a1, is4Var, (byte) 2), (byte) 6));
        return arrayList;
    }

    @Override
    public final long X(long j, long j2, boolean z) {
        boolean z2;
        float f;
        zc3 zc3Var = (zc3) this.c1;
        if (zc3Var.n() && this.r1 != -9223372036854775807L) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!this.q1) {
            if (z2 || this.K0) {
                return 1000000L;
            }
        } else {
            long g = zc3Var.g();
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
    public final defpackage.eq Z(defpackage.ku6 r17, defpackage.is4 r18, android.media.MediaCrypto r19, float r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hu6.Z(ku6, is4, android.media.MediaCrypto, float):eq");
    }

    @Override
    public final void a0(ic3 ic3Var) {
        is4 is4Var;
        yj2 yj2Var;
        if (Build.VERSION.SDK_INT >= 29 && (is4Var = ic3Var.a) != null && Objects.equals(is4Var.t, "audio/opus") && this.x0) {
            ByteBuffer byteBuffer = ic3Var.f;
            byteBuffer.getClass();
            is4 is4Var2 = ic3Var.a;
            is4Var2.getClass();
            int i = is4Var2.R;
            if (byteBuffer.remaining() == 8) {
                int i2 = (int) ((byteBuffer.order(ByteOrder.LITTLE_ENDIAN).getLong() * 48000) / 1000000000);
                zc3 zc3Var = (zc3) this.c1;
                t50 t50Var = zc3Var.t;
                if (t50Var != null && t50Var.c() && (yj2Var = zc3Var.p) != null && ((z10) yj2Var.e).k) {
                    zc3Var.t.d(i, i2);
                }
            }
        }
    }

    @Override
    public final void b(bq8 bq8Var) {
        ((zc3) this.c1).C(bq8Var);
    }

    @Override
    public final void d(int i, Object obj) {
        bq8 bq8Var;
        qp6 qp6Var;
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
                                        ((zc3) g50Var).y((a20) obj);
                                        return;
                                    }
                                    obj.getClass();
                                    int intValue = ((Integer) obj).intValue();
                                    zc3 zc3Var = (zc3) g50Var;
                                    if (intValue == 0 || intValue == -1) {
                                        intValue = -1;
                                    }
                                    if (zc3Var.X != intValue) {
                                        zc3Var.X = intValue;
                                        zc3Var.v();
                                        return;
                                    }
                                    return;
                                }
                                obj.getClass();
                                int intValue2 = ((Integer) obj).intValue();
                                ((zc3) g50Var).z(intValue2);
                                if (Build.VERSION.SDK_INT >= 35 && (qp6Var = this.d1) != null) {
                                    qp6Var.d(intValue2);
                                    return;
                                }
                                return;
                            }
                            obj.getClass();
                            zc3 zc3Var2 = (zc3) g50Var;
                            zc3Var2.y = ((Boolean) obj).booleanValue();
                            if (zc3Var2.E()) {
                                bq8Var = bq8.d;
                            } else {
                                bq8Var = zc3Var2.x;
                            }
                            yc3 yc3Var = new yc3(bq8Var, -9223372036854775807L, -9223372036854775807L);
                            if (zc3Var2.p()) {
                                zc3Var2.v = yc3Var;
                                return;
                            } else {
                                zc3Var2.w = yc3Var;
                                return;
                            }
                        }
                        obj.getClass();
                        this.p1 = ((Integer) obj).intValue();
                        gu6 gu6Var = this.c0;
                        if (gu6Var != null && Build.VERSION.SDK_INT >= 35) {
                            Bundle bundle = new Bundle();
                            bundle.putInt("importance", Math.max(0, -this.p1));
                            gu6Var.setParameters(bundle);
                            return;
                        }
                        return;
                    }
                    AudioDeviceInfo audioDeviceInfo = (AudioDeviceInfo) obj;
                    zc3 zc3Var3 = (zc3) g50Var;
                    zc3Var3.W = audioDeviceInfo;
                    t50 t50Var = zc3Var3.t;
                    if (t50Var != null) {
                        t50Var.a.setPreferredDevice(audioDeviceInfo);
                        return;
                    }
                    return;
                }
                ec0 ec0Var = (ec0) obj;
                ec0Var.getClass();
                ((zc3) g50Var).A(ec0Var);
                return;
            }
            z00 z00Var = (z00) obj;
            z00Var.getClass();
            zc3 zc3Var4 = (zc3) g50Var;
            if (!zc3Var4.u.equals(z00Var)) {
                zc3Var4.u = z00Var;
                if (!zc3Var4.Y) {
                    zc3Var4.v();
                    return;
                }
                return;
            }
            return;
        }
        obj.getClass();
        float floatValue = ((Float) obj).floatValue();
        zc3 zc3Var5 = (zc3) g50Var;
        if (zc3Var5.K != floatValue) {
            zc3Var5.K = floatValue;
            if (zc3Var5.p()) {
                zc3Var5.t.a.setVolume(zc3Var5.K);
            }
        }
    }

    @Override
    public final bq8 f() {
        return ((zc3) this.c1).x;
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
        rtd.d("MediaCodecAudioRenderer", "Audio codec error", exc);
        vj2 vj2Var = this.b1;
        Handler handler = (Handler) vj2Var.b;
        if (handler != null) {
            handler.post(new s40(vj2Var, exc, (byte) 0));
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
        vj2 vj2Var = this.b1;
        Handler handler = (Handler) vj2Var.b;
        if (handler != null) {
            handler.post(new w40(vj2Var, str, j, j2, (byte) 0));
        }
    }

    @Override
    public final void i0(zm2 zm2Var) {
        vj2 vj2Var = this.b1;
        Handler handler = (Handler) vj2Var.b;
        if (handler != null) {
            handler.post(new d40(vj2Var, zm2Var, (byte) 3));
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
    public final mc3 k0(fn4 fn4Var) {
        is4 is4Var = (is4) fn4Var.c;
        is4Var.getClass();
        this.i1 = is4Var;
        mc3 k0 = super.k0(fn4Var);
        vj2 vj2Var = this.b1;
        Handler handler = (Handler) vj2Var.b;
        if (handler != null) {
            handler.post(new lz6(vj2Var, is4Var, k0, (byte) 12));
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
        hv5 hv5Var = null;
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
                i = spc.F(mediaFormat.getInteger("v-bits-per-sample"), ByteOrder.LITTLE_ENDIAN);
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
            hs4Var.s = yn7.n("audio/raw");
            hs4Var.P = i;
            hs4Var.Q = is4Var.R;
            hs4Var.R = is4Var.S;
            hs4Var.l = is4Var.m;
            hs4Var.a = is4Var.a;
            hs4Var.b = is4Var.b;
            hs4Var.c = lv5.q(is4Var.c);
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
                vaf.c(i2, "Invalid initialCapacity: %s", z);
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
                            o67.b("cannot store more than MAX_VALUE elements");
                            return;
                        }
                    }
                    int[] iArr2 = iArr;
                    iArr[i6] = i5;
                    i5++;
                    i6 = i7;
                    iArr = iArr2;
                }
                hv5Var = i6 == 0 ? hv5.c : new hv5(iArr, i6);
            } else if (this.h1) {
                if (i4 != 3) {
                    if (i4 != 5) {
                        if (i4 != 6) {
                            if (i4 != 7) {
                                if (i4 != 8) {
                                    hv5 hv5Var2 = k2d.a;
                                } else {
                                    hv5Var = k2d.e;
                                }
                            } else {
                                hv5Var = k2d.d;
                            }
                        } else {
                            hv5Var = k2d.c;
                        }
                    } else {
                        hv5Var = k2d.b;
                    }
                } else {
                    hv5Var = k2d.a;
                }
            }
        }
        try {
            int i9 = Build.VERSION.SDK_INT;
            g50 g50Var = this.c1;
            if (i9 >= 29) {
                if (this.x0) {
                    nl9 nl9Var = this.d;
                    nl9Var.getClass();
                    if (nl9Var.a != 0) {
                        nl9 nl9Var2 = this.d;
                        nl9Var2.getClass();
                        byte b = nl9Var2.a;
                        zc3 zc3Var = (zc3) g50Var;
                        if (i9 < 29) {
                            z2 = false;
                        }
                        vaf.p(z2);
                        zc3Var.i = b;
                    }
                }
                zc3 zc3Var2 = (zc3) g50Var;
                if (i9 < 29) {
                    z2 = false;
                }
                vaf.p(z2);
                zc3Var2.i = (byte) 0;
            }
            yja yjaVar = new yja(is4Var);
            yjaVar.c = hv5Var;
            yjaVar.d = this.G;
            yjaVar.e = this.H;
            ((zc3) g50Var).c(yjaVar.i());
            G0(this.d0);
        } catch (b50 e) {
            throw e(e, e.a, false, 5001);
        }
    }

    @Override
    public final void m0(long j) {
        ((zc3) this.c1).J = j;
    }

    @Override
    public final boolean n() {
        if (this.K0) {
            zc3 zc3Var = (zc3) this.c1;
            if (zc3Var.p()) {
                if (zc3Var.O && !zc3Var.n()) {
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
        if (((zc3) this.c1).n()) {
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
        ((zc3) this.c1).G = true;
    }

    @Override
    public final void q() {
        vj2 vj2Var = this.b1;
        this.m1 = true;
        this.i1 = null;
        this.r1 = -9223372036854775807L;
        this.o1 = false;
        try {
            ((zc3) this.c1).f();
            super.q();
        } finally {
            vj2Var.A(this.O0);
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
        nl9 nl9Var = this.d;
        nl9Var.getClass();
        boolean z3 = nl9Var.b;
        g50 g50Var = this.c1;
        if (z3) {
            zc3 zc3Var = (zc3) g50Var;
            vaf.p(zc3Var.S);
            if (!zc3Var.Y) {
                zc3Var.Y = true;
                zc3Var.v();
            }
        } else {
            zc3 zc3Var2 = (zc3) g50Var;
            if (zc3Var2.Y) {
                zc3Var2.Y = false;
                zc3Var2.v();
            }
        }
        vq8 vq8Var = this.f;
        vq8Var.getClass();
        zc3 zc3Var3 = (zc3) g50Var;
        zc3Var3.m = vq8Var;
        itb itbVar = this.h;
        itbVar.getClass();
        ((v50) zc3Var3.r).f = itbVar;
        zc3Var3.n = new gm3(this, (byte) 19);
    }

    @Override
    public final boolean r0(long j, long j2, gu6 gu6Var, ByteBuffer byteBuffer, int i, int i2, int i3, long j3, boolean z, boolean z2, is4 is4Var) {
        hu6 hu6Var;
        int i4;
        int i5;
        byteBuffer.getClass();
        this.r1 = -9223372036854775807L;
        if (this.j1 != null && (i2 & 2) != 0) {
            gu6Var.getClass();
            gu6Var.g(i);
            return true;
        } else if (z) {
            if (gu6Var != null) {
                gu6Var.g(i);
            }
            this.O0.f += i3;
            ((zc3) this.c1).G = true;
            return true;
        } else {
            try {
                try {
                    hu6Var = this;
                    try {
                        ag agVar = new ag(hu6Var, byteBuffer, j3, i3);
                        if (gu6Var != null) {
                            gu6Var.m(agVar);
                        } else {
                            agVar.run();
                        }
                        if (hu6Var.e1.get()) {
                            if (gu6Var != null) {
                                gu6Var.g(i);
                            }
                            hu6Var.O0.e += i3;
                            return true;
                        }
                        hu6Var.r1 = j3;
                        return false;
                    } catch (c50 e) {
                        e = e;
                        c50 c50Var = e;
                        is4 is4Var2 = hu6Var.i1;
                        if (hu6Var.x0) {
                            nl9 nl9Var = hu6Var.d;
                            nl9Var.getClass();
                            if (nl9Var.a != 0) {
                                i5 = 5004;
                                throw hu6Var.e(c50Var, is4Var2, c50Var.a, i5);
                            }
                        }
                        i5 = 5001;
                        throw hu6Var.e(c50Var, is4Var2, c50Var.a, i5);
                    } catch (f50 e2) {
                        e = e2;
                        f50 f50Var = e;
                        if (hu6Var.x0) {
                            nl9 nl9Var2 = hu6Var.d;
                            nl9Var2.getClass();
                            if (nl9Var2.a != 0) {
                                i4 = 5003;
                                throw hu6Var.e(f50Var, is4Var, f50Var.b, i4);
                            }
                        }
                        i4 = 5002;
                        throw hu6Var.e(f50Var, is4Var, f50Var.b, i4);
                    }
                } catch (RuntimeException e3) {
                    throw e3;
                } catch (Exception e4) {
                    ila.m(e4);
                    return false;
                }
            } catch (c50 e5) {
                e = e5;
                hu6Var = this;
            } catch (f50 e6) {
                e = e6;
                hu6Var = this;
            }
        }
    }

    @Override
    public final void s(long j, boolean z, boolean z2) {
        super.s(j, z, z2);
        ((zc3) this.c1).f();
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
        qp6 qp6Var;
        ((v50) ((zc3) this.c1).r).d();
        if (Build.VERSION.SDK_INT >= 35 && (qp6Var = this.d1) != null) {
            qp6Var.b();
        }
    }

    @Override
    public final void u0() {
        int i;
        try {
            ((zc3) this.c1).t();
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
            throw e(e, e.c, e.b, i);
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
            xu2.C(this.X, null);
            this.X = null;
        } finally {
            if (this.m1) {
                this.m1 = false;
                ((zc3) g50Var).w();
            }
        }
    }

    @Override
    public final void w() {
        ((zc3) this.c1).r();
        this.q1 = true;
    }

    @Override
    public final void x() {
        M0();
        this.q1 = false;
        ((zc3) this.c1).q();
        this.o1 = false;
        this.s1 = -9223372036854775807L;
        this.t1 = false;
    }

    @Override
    public final eu6 k() {
        return this;
    }
}
