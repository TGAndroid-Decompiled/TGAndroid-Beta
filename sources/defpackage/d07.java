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
public class d07 extends j07 implements a07 {
    public final Context d1;
    public final sa7 e1;
    public final p60 f1;
    public final lv6 g1;
    public final AtomicBoolean h1;
    public int i1;
    public boolean j1;
    public boolean k1;
    public cx4 l1;
    public cx4 m1;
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

    public d07(Context context, b07 b07Var, Handler handler, nd4 nd4Var, p60 p60Var) {
        super(context.getApplicationContext(), 1, b07Var);
        lv6 lv6Var;
        if (Build.VERSION.SDK_INT >= 35) {
            lv6Var = new lv6();
        } else {
            lv6Var = null;
        }
        this.d1 = context.getApplicationContext();
        this.f1 = p60Var;
        this.g1 = lv6Var;
        this.s1 = -1000;
        this.e1 = new sa7(handler, nd4Var);
        this.h1 = new AtomicBoolean();
        this.u1 = -9223372036854775807L;
        this.v1 = -9223372036854775807L;
        this.w1 = false;
    }

    public static tq9 L0(cx4 cx4Var, boolean z, p60 p60Var) {
        g07 g07Var;
        if (cx4Var.t == null) {
            vv4 vv4Var = t06.b;
            return tq9.e;
        }
        if (((of3) p60Var).j(cx4Var) != 0) {
            List e = p07.e("audio/raw", false, false);
            if (e.isEmpty()) {
                g07Var = null;
            } else {
                g07Var = (g07) e.get(0);
            }
            if (g07Var != null) {
                return t06.u(g07Var);
            }
        }
        return p07.g(cx4Var, z, false);
    }

    @Override
    public final boolean E0(cx4 cx4Var) {
        as9 as9Var = this.d;
        as9Var.getClass();
        if (as9Var.a != 0) {
            int J0 = J0(cx4Var);
            if ((J0 & 512) != 0) {
                as9 as9Var2 = this.d;
                as9Var2.getClass();
                if (as9Var2.a == 2 || (J0 & 1024) != 0 || (cx4Var.R == 0 && cx4Var.S == 0)) {
                    return true;
                }
            }
        }
        if (((of3) this.f1).j(cx4Var) != 0) {
            return true;
        }
        return false;
    }

    @Override
    public final int F0(defpackage.cx4 r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d07.F0(cx4):int");
    }

    public final int J0(cx4 cx4Var) {
        b30 a;
        int i;
        of3 of3Var = (of3) this.f1;
        if (of3Var.a0) {
            a = b30.d;
        } else {
            f30 b = ((e70) of3Var.r).b(of3Var.i(cx4Var));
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

    public final int K0(g07 g07Var, cx4 cx4Var) {
        if ("OMX.google.raw.decoder".equals(g07Var.a) && Build.VERSION.SDK_INT == 23 && !ghe.T(this.d1)) {
            return -1;
        }
        return cx4Var.u;
    }

    @Override
    public xe3 M(g07 g07Var, cx4 cx4Var, cx4 cx4Var2, boolean z) {
        byte b;
        xe3 b2 = g07Var.b(cx4Var, cx4Var2);
        int i = b2.e;
        if (this.a0 == null && E0(cx4Var2)) {
            i |= 32768;
        }
        if (K0(g07Var, cx4Var2) > this.i1) {
            i |= 64;
        }
        int i2 = i;
        String str = g07Var.a;
        if (i2 != 0) {
            b = 0;
        } else {
            b = b2.d;
        }
        return new xe3(str, cx4Var, cx4Var2, b, i2);
    }

    public final void M0() {
        l();
        long h = ((of3) this.f1).h();
        if (h != Long.MIN_VALUE) {
            if (!this.o1) {
                h = Math.max(this.n1, h);
            }
            this.n1 = h;
            this.o1 = false;
        }
    }

    @Override
    public final ArrayList W(cx4 cx4Var, boolean z) {
        tq9 L0 = L0(cx4Var, z, this.f1);
        HashMap hashMap = p07.a;
        ArrayList arrayList = new ArrayList(L0);
        Collections.sort(arrayList, new c21(new k07(this.d1, cx4Var, (byte) 0), (byte) 7));
        return arrayList;
    }

    @Override
    public final long X(long j, long j2, boolean z) {
        boolean z2;
        float f;
        of3 of3Var = (of3) this.f1;
        if (of3Var.n() && this.u1 != -9223372036854775807L) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!this.t1) {
            if (z2 || this.N0) {
                return 1000000L;
            }
        } else {
            long g = of3Var.g();
            if (this.r1 && z2 && g != -9223372036854775807L) {
                float min = (float) Math.min(g, this.u1 - j);
                if (k() != null) {
                    f = k().a;
                } else {
                    f = 1.0f;
                }
                return Math.max(10000L, (min / f) / 2.0f);
            }
        }
        return 10000L;
    }

    @Override
    public final defpackage.dr Z(defpackage.g07 r17, defpackage.cx4 r18, android.media.MediaCrypto r19, float r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d07.Z(g07, cx4, android.media.MediaCrypto, float):dr");
    }

    @Override
    public final void a(jw8 jw8Var) {
        ((of3) this.f1).C(jw8Var);
    }

    @Override
    public final void a0(te3 te3Var) {
        cx4 cx4Var;
        vl2 vl2Var;
        if (Build.VERSION.SDK_INT >= 29 && (cx4Var = te3Var.a) != null && Objects.equals(cx4Var.t, "audio/opus") && this.A0) {
            ByteBuffer byteBuffer = te3Var.f;
            byteBuffer.getClass();
            cx4 cx4Var2 = te3Var.a;
            cx4Var2.getClass();
            int i = cx4Var2.R;
            if (byteBuffer.remaining() == 8) {
                int i2 = (int) ((byteBuffer.order(ByteOrder.LITTLE_ENDIAN).getLong() * 48000) / 1000000000);
                of3 of3Var = (of3) this.f1;
                c70 c70Var = of3Var.t;
                if (c70Var != null && c70Var.c() && (vl2Var = of3Var.p) != null && ((i30) vl2Var.e).k) {
                    of3Var.t.d(i, i2);
                }
            }
        }
    }

    @Override
    public final void d(int i, Object obj) {
        jw8 jw8Var;
        lv6 lv6Var;
        p60 p60Var = this.f1;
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
                                        ((of3) p60Var).y((j30) obj);
                                        return;
                                    }
                                    obj.getClass();
                                    int intValue = ((Integer) obj).intValue();
                                    of3 of3Var = (of3) p60Var;
                                    if (intValue == 0 || intValue == -1) {
                                        intValue = -1;
                                    }
                                    if (of3Var.X != intValue) {
                                        of3Var.X = intValue;
                                        of3Var.v();
                                        return;
                                    }
                                    return;
                                }
                                obj.getClass();
                                int intValue2 = ((Integer) obj).intValue();
                                ((of3) p60Var).z(intValue2);
                                if (Build.VERSION.SDK_INT >= 35 && (lv6Var = this.g1) != null) {
                                    lv6Var.d(intValue2);
                                    return;
                                }
                                return;
                            }
                            obj.getClass();
                            of3 of3Var2 = (of3) p60Var;
                            of3Var2.y = ((Boolean) obj).booleanValue();
                            if (of3Var2.E()) {
                                jw8Var = jw8.d;
                            } else {
                                jw8Var = of3Var2.x;
                            }
                            nf3 nf3Var = new nf3(jw8Var, -9223372036854775807L, -9223372036854775807L);
                            if (of3Var2.p()) {
                                of3Var2.v = nf3Var;
                                return;
                            } else {
                                of3Var2.w = nf3Var;
                                return;
                            }
                        }
                        obj.getClass();
                        this.s1 = ((Integer) obj).intValue();
                        c07 c07Var = this.f0;
                        if (c07Var != null && Build.VERSION.SDK_INT >= 35) {
                            Bundle bundle = new Bundle();
                            bundle.putInt("importance", Math.max(0, -this.s1));
                            c07Var.setParameters(bundle);
                            return;
                        }
                        return;
                    }
                    AudioDeviceInfo audioDeviceInfo = (AudioDeviceInfo) obj;
                    of3 of3Var3 = (of3) p60Var;
                    of3Var3.W = audioDeviceInfo;
                    c70 c70Var = of3Var3.t;
                    if (c70Var != null) {
                        c70Var.a.setPreferredDevice(audioDeviceInfo);
                        return;
                    }
                    return;
                }
                nd0 nd0Var = (nd0) obj;
                nd0Var.getClass();
                ((of3) p60Var).A(nd0Var);
                return;
            }
            c20 c20Var = (c20) obj;
            c20Var.getClass();
            of3 of3Var4 = (of3) p60Var;
            if (!of3Var4.u.equals(c20Var)) {
                of3Var4.u = c20Var;
                if (!of3Var4.Y) {
                    of3Var4.v();
                    return;
                }
                return;
            }
            return;
        }
        obj.getClass();
        float floatValue = ((Float) obj).floatValue();
        of3 of3Var5 = (of3) p60Var;
        if (of3Var5.K != floatValue) {
            of3Var5.K = floatValue;
            if (of3Var5.p()) {
                of3Var5.t.a.setVolume(of3Var5.K);
            }
        }
    }

    @Override
    public final void g0(Exception exc) {
        rmf.e("MediaCodecAudioRenderer", "Audio codec error", exc);
        sa7 sa7Var = this.e1;
        Handler handler = (Handler) sa7Var.b;
        if (handler != null) {
            handler.post(new a60(sa7Var, exc, (byte) 0));
        }
    }

    @Override
    public final void h0(long j, long j2, String str) {
        sa7 sa7Var = this.e1;
        Handler handler = (Handler) sa7Var.b;
        if (handler != null) {
            handler.post(new e60(sa7Var, str, j, j2, (byte) 0));
        }
    }

    @Override
    public final String i() {
        return "MediaCodecAudioRenderer";
    }

    @Override
    public final void i0(yo2 yo2Var) {
        sa7 sa7Var = this.e1;
        Handler handler = (Handler) sa7Var.b;
        if (handler != null) {
            handler.post(new y20(sa7Var, yo2Var, (byte) 4));
        }
    }

    @Override
    public final void j0(String str) {
        sa7 sa7Var = this.e1;
        Handler handler = (Handler) sa7Var.b;
        if (handler != null) {
            handler.post(new y20(sa7Var, str, (byte) 3));
        }
    }

    @Override
    public final jw8 k() {
        return ((of3) this.f1).x;
    }

    @Override
    public final xe3 k0(ti4 ti4Var) {
        cx4 cx4Var = (cx4) ti4Var.c;
        cx4Var.getClass();
        this.l1 = cx4Var;
        xe3 k0 = super.k0(ti4Var);
        sa7 sa7Var = this.e1;
        Handler handler = (Handler) sa7Var.b;
        if (handler != null) {
            handler.post(new h57(sa7Var, cx4Var, k0, (byte) 12));
        }
        return k0;
    }

    @Override
    public final boolean l() {
        if (this.N0) {
            of3 of3Var = (of3) this.f1;
            if (of3Var.p()) {
                if (of3Var.O && !of3Var.n()) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    @Override
    public final void l0(cx4 cx4Var, MediaFormat mediaFormat) {
        int i;
        boolean z;
        int integer;
        cx4 cx4Var2 = this.m1;
        boolean z2 = true;
        q06 q06Var = null;
        if (cx4Var2 != null) {
            cx4Var = cx4Var2;
        } else if (this.f0 != null) {
            mediaFormat.getClass();
            String str = cx4Var.t;
            int i2 = cx4Var.N;
            if ("audio/raw".equals(str)) {
                i = cx4Var.Q;
            } else if (Build.VERSION.SDK_INT >= 24 && mediaFormat.containsKey("pcm-encoding")) {
                i = mediaFormat.getInteger("pcm-encoding");
            } else if (mediaFormat.containsKey("v-bits-per-sample")) {
                i = ghe.H(mediaFormat.getInteger("v-bits-per-sample"), ByteOrder.LITTLE_ENDIAN);
            } else {
                i = 2;
            }
            int integer2 = mediaFormat.getInteger("channel-count");
            int i3 = cx4Var.O;
            if (i3 == -1 || i2 != integer2) {
                i3 = -1;
            }
            if (mediaFormat.containsKey("channel-mask") && (integer = mediaFormat.getInteger("channel-mask")) != 0 && Integer.bitCount(integer) == integer2) {
                i3 = integer;
            }
            bx4 bx4Var = new bx4();
            bx4Var.s = vt7.n("audio/raw");
            bx4Var.P = i;
            bx4Var.Q = cx4Var.R;
            bx4Var.R = cx4Var.S;
            bx4Var.l = cx4Var.m;
            bx4Var.a = cx4Var.a;
            bx4Var.b = cx4Var.b;
            bx4Var.c = t06.q(cx4Var.c);
            bx4Var.d = cx4Var.d;
            bx4Var.e = cx4Var.e;
            bx4Var.f = cx4Var.f;
            bx4Var.M = integer2;
            bx4Var.N = i3;
            bx4Var.O = mediaFormat.getInteger("sample-rate");
            cx4Var = new cx4(bx4Var);
            boolean z3 = this.j1;
            int i4 = cx4Var.N;
            if (z3 && i4 == 6 && i2 < 6) {
                if (i2 >= 0) {
                    z = true;
                } else {
                    z = false;
                }
                i4h.c(i2, "Invalid initialCapacity: %s", z);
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
                            bt7.j("cannot store more than MAX_VALUE elements");
                            return;
                        }
                    }
                    int[] iArr2 = iArr;
                    iArr[i6] = i5;
                    i5++;
                    i6 = i7;
                    iArr = iArr2;
                }
                q06Var = i6 == 0 ? q06.c : new q06(iArr, i6);
            } else if (this.k1) {
                if (i4 != 3) {
                    if (i4 != 5) {
                        if (i4 != 6) {
                            if (i4 != 7) {
                                if (i4 != 8) {
                                    q06 q06Var2 = fve.a;
                                } else {
                                    q06Var = fve.e;
                                }
                            } else {
                                q06Var = fve.d;
                            }
                        } else {
                            q06Var = fve.c;
                        }
                    } else {
                        q06Var = fve.b;
                    }
                } else {
                    q06Var = fve.a;
                }
            }
        }
        try {
            int i9 = Build.VERSION.SDK_INT;
            p60 p60Var = this.f1;
            if (i9 >= 29) {
                if (this.A0) {
                    as9 as9Var = this.d;
                    as9Var.getClass();
                    if (as9Var.a != 0) {
                        as9 as9Var2 = this.d;
                        as9Var2.getClass();
                        byte b = as9Var2.a;
                        of3 of3Var = (of3) p60Var;
                        if (i9 < 29) {
                            z2 = false;
                        }
                        i4h.q(z2);
                        of3Var.i = b;
                    }
                }
                of3 of3Var2 = (of3) p60Var;
                if (i9 < 29) {
                    z2 = false;
                }
                i4h.q(z2);
                of3Var2.i = (byte) 0;
            }
            ira iraVar = new ira(cx4Var);
            iraVar.c = q06Var;
            iraVar.d = this.J;
            iraVar.e = this.K;
            ((of3) p60Var).c(iraVar.e());
            G0(this.g0);
        } catch (k60 e) {
            throw e(e, e.a, false, 5001);
        }
    }

    @Override
    public final boolean m() {
        if (((of3) this.f1).n()) {
            this.v1 = -9223372036854775807L;
            this.w1 = true;
            return true;
        } else if (this.w1 && this.t1 && n() && !j()) {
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
        ((of3) this.f1).J = j;
    }

    @Override
    public final long o() {
        if (this.n == 2) {
            M0();
        }
        return this.n1;
    }

    @Override
    public final void o0() {
        ((of3) this.f1).G = true;
    }

    @Override
    public final void p() {
        sa7 sa7Var = this.e1;
        this.p1 = true;
        this.l1 = null;
        this.u1 = -9223372036854775807L;
        this.r1 = false;
        try {
            ((of3) this.f1).f();
            super.p();
        } finally {
            sa7Var.f(this.R0);
        }
    }

    @Override
    public final boolean q() {
        boolean z = this.q1;
        this.q1 = false;
        return z;
    }

    @Override
    public final void r(boolean z, boolean z2) {
        ?? obj = new Object();
        this.R0 = obj;
        sa7 sa7Var = this.e1;
        Handler handler = (Handler) sa7Var.b;
        if (handler != null) {
            handler.post(new b60(sa7Var, obj, (byte) 1));
        }
        as9 as9Var = this.d;
        as9Var.getClass();
        boolean z3 = as9Var.b;
        p60 p60Var = this.f1;
        if (z3) {
            of3 of3Var = (of3) p60Var;
            i4h.q(of3Var.S);
            if (!of3Var.Y) {
                of3Var.Y = true;
                of3Var.v();
            }
        } else {
            of3 of3Var2 = (of3) p60Var;
            if (of3Var2.Y) {
                of3Var2.Y = false;
                of3Var2.v();
            }
        }
        ex8 ex8Var = this.f;
        ex8Var.getClass();
        of3 of3Var3 = (of3) p60Var;
        of3Var3.m = ex8Var;
        y0c y0cVar = this.h;
        y0cVar.getClass();
        ((e70) of3Var3.r).f = y0cVar;
        of3Var3.n = new kc5(this, (byte) 8);
    }

    @Override
    public final boolean r0(long j, long j2, c07 c07Var, ByteBuffer byteBuffer, int i, int i2, int i3, long j3, boolean z, boolean z2, cx4 cx4Var) {
        d07 d07Var;
        int i4;
        int i5;
        byteBuffer.getClass();
        this.u1 = -9223372036854775807L;
        if (this.m1 != null && (i2 & 2) != 0) {
            c07Var.getClass();
            c07Var.i(i);
            return true;
        } else if (z) {
            if (c07Var != null) {
                c07Var.i(i);
            }
            this.R0.f += i3;
            ((of3) this.f1).G = true;
            return true;
        } else {
            try {
                try {
                    d07Var = this;
                    try {
                        ah ahVar = new ah(d07Var, byteBuffer, j3, i3);
                        if (c07Var != null) {
                            c07Var.o(ahVar);
                        } else {
                            ahVar.run();
                        }
                        if (d07Var.h1.get()) {
                            if (c07Var != null) {
                                c07Var.i(i);
                            }
                            d07Var.R0.e += i3;
                            return true;
                        }
                        d07Var.u1 = j3;
                        return false;
                    } catch (l60 e) {
                        e = e;
                        l60 l60Var = e;
                        cx4 cx4Var2 = d07Var.l1;
                        if (d07Var.A0) {
                            as9 as9Var = d07Var.d;
                            as9Var.getClass();
                            if (as9Var.a != 0) {
                                i5 = 5004;
                                throw d07Var.e(l60Var, cx4Var2, l60Var.a, i5);
                            }
                        }
                        i5 = 5001;
                        throw d07Var.e(l60Var, cx4Var2, l60Var.a, i5);
                    } catch (o60 e2) {
                        e = e2;
                        o60 o60Var = e;
                        if (d07Var.A0) {
                            as9 as9Var2 = d07Var.d;
                            as9Var2.getClass();
                            if (as9Var2.a != 0) {
                                i4 = 5003;
                                throw d07Var.e(o60Var, cx4Var, o60Var.b, i4);
                            }
                        }
                        i4 = 5002;
                        throw d07Var.e(o60Var, cx4Var, o60Var.b, i4);
                    }
                } catch (l60 e3) {
                    e = e3;
                    d07Var = this;
                } catch (o60 e4) {
                    e = e4;
                    d07Var = this;
                }
            } catch (RuntimeException e5) {
                throw e5;
            } catch (Exception e6) {
                oga.r(e6);
                return false;
            }
        }
    }

    @Override
    public final void s(long j, boolean z, boolean z2) {
        super.s(j, z, z2);
        ((of3) this.f1).f();
        this.n1 = j;
        this.u1 = -9223372036854775807L;
        this.v1 = -9223372036854775807L;
        this.w1 = false;
        this.q1 = false;
        this.r1 = false;
        this.o1 = true;
    }

    @Override
    public final void t() {
        lv6 lv6Var;
        ((e70) ((of3) this.f1).r).d();
        if (Build.VERSION.SDK_INT >= 35 && (lv6Var = this.g1) != null) {
            lv6Var.b();
        }
    }

    @Override
    public final void u0() {
        int i;
        try {
            ((of3) this.f1).t();
            long j = this.S0.h;
            if (j != -9223372036854775807L) {
                this.u1 = j;
            }
        } catch (o60 e) {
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
        p60 p60Var = this.f1;
        this.q1 = false;
        this.r1 = false;
        this.u1 = -9223372036854775807L;
        try {
            this.A0 = false;
            v0();
            t0();
            sw2.D(this.a0, null);
            this.a0 = null;
        } finally {
            if (this.p1) {
                this.p1 = false;
                ((of3) p60Var).w();
            }
        }
    }

    @Override
    public final void w() {
        ((of3) this.f1).r();
        this.t1 = true;
    }

    @Override
    public final void x() {
        M0();
        this.t1 = false;
        ((of3) this.f1).q();
        this.r1 = false;
        this.v1 = -9223372036854775807L;
        this.w1 = false;
    }

    @Override
    public final a07 h() {
        return this;
    }
}
