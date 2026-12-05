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
public class vq6 extends br6 implements sq6 {
    public final Context a1;
    public final aj2 b1;
    public final v40 c1;
    public final rm6 d1;
    public final AtomicBoolean e1;
    public int f1;
    public boolean g1;
    public boolean h1;
    public mr4 i1;
    public mr4 j1;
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

    public vq6(Context context, tq6 tq6Var, Handler handler, o84 o84Var, v40 v40Var) {
        super(context.getApplicationContext(), 1, tq6Var);
        rm6 rm6Var;
        if (Build.VERSION.SDK_INT >= 35) {
            rm6Var = new rm6();
        } else {
            rm6Var = null;
        }
        this.a1 = context.getApplicationContext();
        this.c1 = v40Var;
        this.d1 = rm6Var;
        this.p1 = -1000;
        this.b1 = new aj2(handler, o84Var);
        this.e1 = new AtomicBoolean();
        this.r1 = -9223372036854775807L;
        this.s1 = -9223372036854775807L;
        this.t1 = false;
    }

    public static yf9 L0(mr4 mr4Var, boolean z, v40 v40Var) {
        yq6 yq6Var;
        if (mr4Var.t == null) {
            ps5 ps5Var = rs5.b;
            return yf9.e;
        }
        if (((ic3) v40Var).j(mr4Var) != 0) {
            List e = hr6.e("audio/raw", false, false);
            if (e.isEmpty()) {
                yq6Var = null;
            } else {
                yq6Var = (yq6) e.get(0);
            }
            if (yq6Var != null) {
                return rs5.u(yq6Var);
            }
        }
        return hr6.g(mr4Var, z, false);
    }

    @Override
    public final boolean E0(mr4 mr4Var) {
        fh9 fh9Var = this.d;
        fh9Var.getClass();
        if (fh9Var.a != 0) {
            int J0 = J0(mr4Var);
            if ((J0 & 512) != 0) {
                fh9 fh9Var2 = this.d;
                fh9Var2.getClass();
                if (fh9Var2.a == 2 || (J0 & 1024) != 0 || (mr4Var.R == 0 && mr4Var.S == 0)) {
                    return true;
                }
            }
        }
        if (((ic3) this.c1).j(mr4Var) != 0) {
            return true;
        }
        return false;
    }

    @Override
    public final int F0(defpackage.mr4 r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vq6.F0(mr4):int");
    }

    public final int J0(mr4 mr4Var) {
        j10 a;
        int i;
        ic3 ic3Var = (ic3) this.c1;
        if (ic3Var.a0) {
            a = j10.d;
        } else {
            n10 b = ((k50) ic3Var.r).b(ic3Var.i(mr4Var));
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

    public final int K0(yq6 yq6Var, mr4 mr4Var) {
        if ("OMX.google.raw.decoder".equals(yq6Var.a) && Build.VERSION.SDK_INT == 23 && !wjc.Q(this.a1)) {
            return -1;
        }
        return mr4Var.u;
    }

    @Override
    public vb3 M(yq6 yq6Var, mr4 mr4Var, mr4 mr4Var2, boolean z) {
        byte b;
        vb3 b2 = yq6Var.b(mr4Var, mr4Var2);
        int i = b2.e;
        if (this.X == null && E0(mr4Var2)) {
            i |= 32768;
        }
        if (K0(yq6Var, mr4Var2) > this.f1) {
            i |= 64;
        }
        int i2 = i;
        String str = yq6Var.a;
        if (i2 != 0) {
            b = 0;
        } else {
            b = b2.d;
        }
        return new vb3(str, mr4Var, mr4Var2, b, i2);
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
    public final ArrayList W(mr4 mr4Var, boolean z) {
        yf9 L0 = L0(mr4Var, z, this.c1);
        HashMap hashMap = hr6.a;
        ArrayList arrayList = new ArrayList(L0);
        Collections.sort(arrayList, new i01(new cr6(this.a1, mr4Var, (byte) 0), (byte) 6));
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
    public final defpackage.rp Z(defpackage.yq6 r17, defpackage.mr4 r18, android.media.MediaCrypto r19, float r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vq6.Z(yq6, mr4, android.media.MediaCrypto, float):rp");
    }

    @Override
    public final void a0(rb3 rb3Var) {
        mr4 mr4Var;
        dj2 dj2Var;
        if (Build.VERSION.SDK_INT >= 29 && (mr4Var = rb3Var.a) != null && Objects.equals(mr4Var.t, "audio/opus") && this.x0) {
            ByteBuffer byteBuffer = rb3Var.f;
            byteBuffer.getClass();
            mr4 mr4Var2 = rb3Var.a;
            mr4Var2.getClass();
            int i = mr4Var2.R;
            if (byteBuffer.remaining() == 8) {
                int i2 = (int) ((byteBuffer.order(ByteOrder.LITTLE_ENDIAN).getLong() * 48000) / 1000000000);
                ic3 ic3Var = (ic3) this.c1;
                i50 i50Var = ic3Var.t;
                if (i50Var != null && i50Var.c() && (dj2Var = ic3Var.p) != null && ((q10) dj2Var.e).k) {
                    ic3Var.t.d(i, i2);
                }
            }
        }
    }

    @Override
    public final void c(bm8 bm8Var) {
        ((ic3) this.c1).C(bm8Var);
    }

    @Override
    public final void d(int i, Object obj) {
        bm8 bm8Var;
        rm6 rm6Var;
        v40 v40Var = this.c1;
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
                                        ((ic3) v40Var).y((r10) obj);
                                        return;
                                    }
                                    obj.getClass();
                                    int intValue = ((Integer) obj).intValue();
                                    ic3 ic3Var = (ic3) v40Var;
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
                                ((ic3) v40Var).z(intValue2);
                                if (Build.VERSION.SDK_INT >= 35 && (rm6Var = this.d1) != null) {
                                    rm6Var.d(intValue2);
                                    return;
                                }
                                return;
                            }
                            obj.getClass();
                            ic3 ic3Var2 = (ic3) v40Var;
                            ic3Var2.y = ((Boolean) obj).booleanValue();
                            if (ic3Var2.E()) {
                                bm8Var = bm8.d;
                            } else {
                                bm8Var = ic3Var2.x;
                            }
                            hc3 hc3Var = new hc3(bm8Var, -9223372036854775807L, -9223372036854775807L);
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
                        uq6 uq6Var = this.c0;
                        if (uq6Var != null && Build.VERSION.SDK_INT >= 35) {
                            Bundle bundle = new Bundle();
                            bundle.putInt("importance", Math.max(0, -this.p1));
                            uq6Var.setParameters(bundle);
                            return;
                        }
                        return;
                    }
                    AudioDeviceInfo audioDeviceInfo = (AudioDeviceInfo) obj;
                    ic3 ic3Var3 = (ic3) v40Var;
                    ic3Var3.W = audioDeviceInfo;
                    i50 i50Var = ic3Var3.t;
                    if (i50Var != null) {
                        i50Var.a.setPreferredDevice(audioDeviceInfo);
                        return;
                    }
                    return;
                }
                tb0 tb0Var = (tb0) obj;
                tb0Var.getClass();
                ((ic3) v40Var).A(tb0Var);
                return;
            }
            o00 o00Var = (o00) obj;
            o00Var.getClass();
            ic3 ic3Var4 = (ic3) v40Var;
            if (!ic3Var4.u.equals(o00Var)) {
                ic3Var4.u = o00Var;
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
        ic3 ic3Var5 = (ic3) v40Var;
        if (ic3Var5.K != floatValue) {
            ic3Var5.K = floatValue;
            if (ic3Var5.p()) {
                ic3Var5.t.a.setVolume(ic3Var5.K);
            }
        }
    }

    @Override
    public final void g0(Exception exc) {
        qnd.d("MediaCodecAudioRenderer", "Audio codec error", exc);
        aj2 aj2Var = this.b1;
        Handler handler = (Handler) aj2Var.b;
        if (handler != null) {
            handler.post(new h40(aj2Var, exc, (byte) 0));
        }
    }

    @Override
    public final void h0(long j, long j2, String str) {
        aj2 aj2Var = this.b1;
        Handler handler = (Handler) aj2Var.b;
        if (handler != null) {
            handler.post(new l40(aj2Var, str, j, j2, (byte) 0));
        }
    }

    @Override
    public final bm8 i() {
        return ((ic3) this.c1).x;
    }

    @Override
    public final void i0(gm2 gm2Var) {
        aj2 aj2Var = this.b1;
        Handler handler = (Handler) aj2Var.b;
        if (handler != null) {
            handler.post(new x30(aj2Var, gm2Var, (byte) 2));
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
            handler.post(new x30(aj2Var, str, (byte) 1));
        }
    }

    @Override
    public final boolean k() {
        boolean z = this.n1;
        this.n1 = false;
        return z;
    }

    @Override
    public final vb3 k0(nm4 nm4Var) {
        mr4 mr4Var = (mr4) nm4Var.c;
        mr4Var.getClass();
        this.i1 = mr4Var;
        vb3 k0 = super.k0(nm4Var);
        aj2 aj2Var = this.b1;
        Handler handler = (Handler) aj2Var.b;
        if (handler != null) {
            handler.post(new lw6(aj2Var, mr4Var, k0, (byte) 13));
        }
        return k0;
    }

    @Override
    public final String l() {
        return "MediaCodecAudioRenderer";
    }

    @Override
    public final void l0(mr4 mr4Var, MediaFormat mediaFormat) {
        int i;
        boolean z;
        int integer;
        mr4 mr4Var2 = this.j1;
        boolean z2 = true;
        ns5 ns5Var = null;
        if (mr4Var2 != null) {
            mr4Var = mr4Var2;
        } else if (this.c0 != null) {
            mediaFormat.getClass();
            String str = mr4Var.t;
            int i2 = mr4Var.N;
            if ("audio/raw".equals(str)) {
                i = mr4Var.Q;
            } else if (Build.VERSION.SDK_INT >= 24 && mediaFormat.containsKey("pcm-encoding")) {
                i = mediaFormat.getInteger("pcm-encoding");
            } else if (mediaFormat.containsKey("v-bits-per-sample")) {
                i = wjc.F(mediaFormat.getInteger("v-bits-per-sample"), ByteOrder.LITTLE_ENDIAN);
            } else {
                i = 2;
            }
            int integer2 = mediaFormat.getInteger("channel-count");
            int i3 = mr4Var.O;
            if (i3 == -1 || i2 != integer2) {
                i3 = -1;
            }
            if (mediaFormat.containsKey("channel-mask") && (integer = mediaFormat.getInteger("channel-mask")) != 0 && Integer.bitCount(integer) == integer2) {
                i3 = integer;
            }
            lr4 lr4Var = new lr4();
            lr4Var.s = uk7.n("audio/raw");
            lr4Var.P = i;
            lr4Var.Q = mr4Var.R;
            lr4Var.R = mr4Var.S;
            lr4Var.l = mr4Var.m;
            lr4Var.a = mr4Var.a;
            lr4Var.b = mr4Var.b;
            lr4Var.c = rs5.q(mr4Var.c);
            lr4Var.d = mr4Var.d;
            lr4Var.e = mr4Var.e;
            lr4Var.f = mr4Var.f;
            lr4Var.M = integer2;
            lr4Var.N = i3;
            lr4Var.O = mediaFormat.getInteger("sample-rate");
            mr4Var = new mr4(lr4Var);
            boolean z3 = this.g1;
            int i4 = mr4Var.N;
            if (z3 && i4 == 6 && i2 < 6) {
                if (i2 >= 0) {
                    z = true;
                } else {
                    z = false;
                }
                q4f.c(i2, "Invalid initialCapacity: %s", z);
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
                            m37.b("cannot store more than MAX_VALUE elements");
                            return;
                        }
                    }
                    int[] iArr2 = iArr;
                    iArr[i6] = i5;
                    i5++;
                    i6 = i7;
                    iArr = iArr2;
                }
                ns5Var = i6 == 0 ? ns5.c : new ns5(iArr, i6);
            } else if (this.h1) {
                if (i4 != 3) {
                    if (i4 != 5) {
                        if (i4 != 6) {
                            if (i4 != 7) {
                                if (i4 != 8) {
                                    ns5 ns5Var2 = fwc.a;
                                } else {
                                    ns5Var = fwc.e;
                                }
                            } else {
                                ns5Var = fwc.d;
                            }
                        } else {
                            ns5Var = fwc.c;
                        }
                    } else {
                        ns5Var = fwc.b;
                    }
                } else {
                    ns5Var = fwc.a;
                }
            }
        }
        try {
            int i9 = Build.VERSION.SDK_INT;
            v40 v40Var = this.c1;
            if (i9 >= 29) {
                if (this.x0) {
                    fh9 fh9Var = this.d;
                    fh9Var.getClass();
                    if (fh9Var.a != 0) {
                        fh9 fh9Var2 = this.d;
                        fh9Var2.getClass();
                        byte b = fh9Var2.a;
                        ic3 ic3Var = (ic3) v40Var;
                        if (i9 < 29) {
                            z2 = false;
                        }
                        q4f.p(z2);
                        ic3Var.i = b;
                    }
                }
                ic3 ic3Var2 = (ic3) v40Var;
                if (i9 < 29) {
                    z2 = false;
                }
                q4f.p(z2);
                ic3Var2.i = (byte) 0;
            }
            ofa ofaVar = new ofa(mr4Var);
            ofaVar.b = ns5Var;
            ofaVar.c = this.G;
            ofaVar.d = this.H;
            ((ic3) v40Var).c(ofaVar.h());
            G0(this.d0);
        } catch (q40 e) {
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
            handler.post(new i40(aj2Var, obj, (byte) 1));
        }
        fh9 fh9Var = this.d;
        fh9Var.getClass();
        boolean z3 = fh9Var.b;
        v40 v40Var = this.c1;
        if (z3) {
            ic3 ic3Var = (ic3) v40Var;
            q4f.p(ic3Var.S);
            if (!ic3Var.Y) {
                ic3Var.Y = true;
                ic3Var.v();
            }
        } else {
            ic3 ic3Var2 = (ic3) v40Var;
            if (ic3Var2.Y) {
                ic3Var2.Y = false;
                ic3Var2.v();
            }
        }
        vm8 vm8Var = this.f;
        vm8Var.getClass();
        ic3 ic3Var3 = (ic3) v40Var;
        ic3Var3.m = vm8Var;
        eob eobVar = this.h;
        eobVar.getClass();
        ((k50) ic3Var3.r).f = eobVar;
        ic3Var3.n = new qj4(this, (byte) 15);
    }

    @Override
    public final boolean r0(long j, long j2, uq6 uq6Var, ByteBuffer byteBuffer, int i, int i2, int i3, long j3, boolean z, boolean z2, mr4 mr4Var) {
        vq6 vq6Var;
        int i4;
        int i5;
        byteBuffer.getClass();
        this.r1 = -9223372036854775807L;
        if (this.j1 != null && (i2 & 2) != 0) {
            uq6Var.getClass();
            uq6Var.c(i);
            return true;
        } else if (z) {
            if (uq6Var != null) {
                uq6Var.c(i);
            }
            this.O0.f += i3;
            ((ic3) this.c1).G = true;
            return true;
        } else {
            try {
                try {
                    vq6Var = this;
                    try {
                        of ofVar = new of(vq6Var, byteBuffer, j3, i3);
                        if (uq6Var != null) {
                            uq6Var.h(ofVar);
                        } else {
                            ofVar.run();
                        }
                        if (vq6Var.e1.get()) {
                            if (uq6Var != null) {
                                uq6Var.c(i);
                            }
                            vq6Var.O0.e += i3;
                            return true;
                        }
                        vq6Var.r1 = j3;
                        return false;
                    } catch (r40 e) {
                        e = e;
                        r40 r40Var = e;
                        mr4 mr4Var2 = vq6Var.i1;
                        if (vq6Var.x0) {
                            fh9 fh9Var = vq6Var.d;
                            fh9Var.getClass();
                            if (fh9Var.a != 0) {
                                i5 = 5004;
                                throw vq6Var.e(r40Var, mr4Var2, r40Var.a, i5);
                            }
                        }
                        i5 = 5001;
                        throw vq6Var.e(r40Var, mr4Var2, r40Var.a, i5);
                    } catch (u40 e2) {
                        e = e2;
                        u40 u40Var = e;
                        if (vq6Var.x0) {
                            fh9 fh9Var2 = vq6Var.d;
                            fh9Var2.getClass();
                            if (fh9Var2.a != 0) {
                                i4 = 5003;
                                throw vq6Var.e(u40Var, mr4Var, u40Var.b, i4);
                            }
                        }
                        i4 = 5002;
                        throw vq6Var.e(u40Var, mr4Var, u40Var.b, i4);
                    }
                } catch (RuntimeException e3) {
                    throw e3;
                } catch (Exception e4) {
                    rla.l(e4);
                    return false;
                }
            } catch (r40 e5) {
                e = e5;
                vq6Var = this;
            } catch (u40 e6) {
                e = e6;
                vq6Var = this;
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
        rm6 rm6Var;
        ((k50) ((ic3) this.c1).r).d();
        if (Build.VERSION.SDK_INT >= 35 && (rm6Var = this.d1) != null) {
            rm6Var.b();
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
        } catch (u40 e) {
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
        v40 v40Var = this.c1;
        this.n1 = false;
        this.o1 = false;
        this.r1 = -9223372036854775807L;
        try {
            this.x0 = false;
            v0();
            t0();
            zt2.C(this.X, null);
            this.X = null;
        } finally {
            if (this.m1) {
                this.m1 = false;
                ((ic3) v40Var).w();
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
    public final sq6 h() {
        return this;
    }
}
