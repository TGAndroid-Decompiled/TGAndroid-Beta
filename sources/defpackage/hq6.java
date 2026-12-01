package defpackage;

import android.content.Context;
import android.media.MediaCodecInfo;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.SystemClock;
import android.os.Trace;
import android.util.SparseArray;
import android.view.Surface;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.PriorityQueue;
public class hq6 extends wp6 {
    public static final int[] V1 = {1920, 1600, 1440, 1280, 960, 854, 640, 540, 480};
    public static boolean W1;
    public static boolean X1;
    public int A1;
    public long B1;
    public int C1;
    public int D1;
    public int E1;
    public yz9 F1;
    public long G1;
    public boolean H1;
    public long I1;
    public int J1;
    public long K1;
    public klc L1;
    public klc M1;
    public int N1;
    public boolean O1;
    public int P1;
    public gq6 Q1;
    public wjc R1;
    public long S1;
    public boolean T1;
    public int U1;
    public final Context a1;
    public final boolean b1;
    public final whb c1;
    public final byte d1;
    public final boolean e1;
    public final yjc f1;
    public final dz0 g1;
    public final yl4 h1;
    public final u07 i1;
    public final long j1;
    public final zjc k1;
    public final PriorityQueue l1;
    public bd0 m1;
    public boolean n1;
    public boolean o1;
    public boolean p1;
    public boolean q1;
    public jlc r1;
    public boolean s1;
    public int t1;
    public List u1;
    public Surface v1;
    public rj8 w1;
    public qra x1;
    public boolean y1;
    public int z1;

    public hq6(defpackage.fq6 r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hq6.<init>(fq6):void");
    }

    public static boolean J0(java.lang.String r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hq6.J0(java.lang.String):boolean");
    }

    public static int K0(defpackage.tp6 r11, defpackage.kq4 r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hq6.K0(tp6, kq4):int");
    }

    public static List L0(Context context, kq4 kq4Var, boolean z, boolean z2) {
        List e;
        String str = kq4Var.t;
        if (str == null) {
            nr5 nr5Var = pr5.b;
            return ce9.e;
        }
        if (Build.VERSION.SDK_INT >= 26 && "video/dolby-vision".equals(str) && !qt5.b(context)) {
            String c = cq6.c(kq4Var);
            if (c == null) {
                nr5 nr5Var2 = pr5.b;
                e = ce9.e;
            } else {
                e = cq6.e(c, z, z2);
            }
            if (!e.isEmpty()) {
                return e;
            }
        }
        return cq6.g(kq4Var, z, z2);
    }

    public static int M0(tp6 tp6Var, kq4 kq4Var) {
        int i = kq4Var.u;
        List list = kq4Var.w;
        if (i != -1) {
            int size = list.size();
            int i2 = 0;
            for (int i3 = 0; i3 < size; i3++) {
                i2 += ((byte[]) list.get(i3)).length;
            }
            return kq4Var.u + i2;
        }
        return K0(tp6Var, kq4Var);
    }

    @Override
    public final boolean A0(defpackage.ya3 r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hq6.A0(ya3):boolean");
    }

    @Override
    public final void B(long j, long j2) {
        jlc jlcVar = this.r1;
        if (jlcVar != null) {
            try {
                jlcVar.q(j, j2);
            } catch (ilc e) {
                throw e(e, e.a, false, 7001);
            }
        }
        super.B(j, j2);
    }

    @Override
    public final boolean B0() {
        boolean z;
        if (this.E0) {
            kq4 kq4Var = this.d0;
            long j = this.I;
            if (j != -9223372036854775807L) {
                if (this.U0 + 1 + j <= Long.MAX_VALUE - (this.P0.c + j)) {
                    z = false;
                    if (this.F1 != null || this.H1 || this.O1 || ((kq4Var != null && kq4Var.v > 0) || z || this.P0.h != -9223372036854775807L)) {
                        return true;
                    }
                }
            }
            z = true;
            if (this.F1 != null) {
            }
            return true;
        }
        return false;
    }

    @Override
    public final boolean C0(tp6 tp6Var) {
        return O0(tp6Var);
    }

    @Override
    public final boolean D0() {
        tp6 tp6Var = this.j0;
        if (this.r1 != null && tp6Var != null) {
            String str = tp6Var.a;
            if (str.equals("c2.mtk.avc.decoder") || str.equals("c2.mtk.hevc.decoder") || str.equals("c2.mtk.vp9.decoder")) {
                return true;
            }
        }
        return super.D0();
    }

    @Override
    public final void E(float f, float f2) {
        super.E(f, f2);
        jlc jlcVar = this.r1;
        if (jlcVar != null) {
            jlcVar.e(f);
        } else {
            this.f1.g(f);
        }
        zjc zjcVar = this.k1;
        if (zjcVar != null) {
            zjcVar.c(f);
        }
    }

    @Override
    public final int F0(kq4 kq4Var) {
        boolean z;
        boolean z2;
        int i;
        int i2;
        int i3;
        int i4;
        int i5 = 0;
        if (!pj7.m(kq4Var.t)) {
            return sw6.a(0, 0, 0, 0);
        }
        if (kq4Var.x != null) {
            z = true;
        } else {
            z = false;
        }
        Context context = this.a1;
        List L0 = L0(context, kq4Var, z, false);
        if (z && L0.isEmpty()) {
            L0 = L0(context, kq4Var, false, false);
        }
        if (L0.isEmpty()) {
            return sw6.a(1, 0, 0, 0);
        }
        int i6 = kq4Var.X;
        if (i6 != 0 && i6 != 2) {
            return sw6.a(2, 0, 0, 0);
        }
        tp6 tp6Var = (tp6) L0.get(0);
        boolean e = tp6Var.e(context, kq4Var);
        if (!e) {
            for (int i7 = 1; i7 < L0.size(); i7++) {
                tp6 tp6Var2 = (tp6) L0.get(i7);
                if (tp6Var2.e(context, kq4Var)) {
                    z2 = false;
                    e = true;
                    tp6Var = tp6Var2;
                    break;
                }
            }
        }
        z2 = true;
        if (e) {
            i = 4;
        } else {
            i = 3;
        }
        if (tp6Var.f(kq4Var)) {
            i2 = 16;
        } else {
            i2 = 8;
        }
        if (tp6Var.g) {
            i3 = 64;
        } else {
            i3 = 0;
        }
        if (z2) {
            i4 = 128;
        } else {
            i4 = 0;
        }
        if (Build.VERSION.SDK_INT >= 26 && "video/dolby-vision".equals(kq4Var.t) && !qt5.b(context)) {
            i4 = 256;
        }
        if (e) {
            List L02 = L0(context, kq4Var, z, true);
            if (!L02.isEmpty()) {
                HashMap hashMap = cq6.a;
                ArrayList arrayList = new ArrayList(L02);
                Collections.sort(arrayList, new vz0(new xp6(context, kq4Var, (byte) 0), (byte) 5));
                tp6 tp6Var3 = (tp6) arrayList.get(0);
                if (tp6Var3.e(context, kq4Var) && tp6Var3.f(kq4Var)) {
                    i5 = 32;
                }
            }
        }
        return i | i2 | i5 | i3 | i4;
    }

    @Override
    public final boolean I(long j) {
        if (this.H0 == -9223372036854775807L || j < this.G1) {
            return false;
        }
        long j2 = this.Q0;
        if (j2 != -9223372036854775807L && j <= j2) {
            return false;
        }
        return true;
    }

    @Override
    public final cb3 M(tp6 tp6Var, kq4 kq4Var, kq4 kq4Var2, boolean z) {
        byte b;
        int i;
        cb3 b2 = tp6Var.b(kq4Var, kq4Var2);
        float f = kq4Var.F;
        float f2 = kq4Var2.F;
        int i2 = b2.e;
        bd0 bd0Var = this.m1;
        bd0Var.getClass();
        if (kq4Var2.A > bd0Var.a || kq4Var2.B > bd0Var.b) {
            i2 |= 256;
        }
        if (M0(tp6Var, kq4Var2) > bd0Var.c) {
            i2 |= 64;
        }
        if (this.A1 != Integer.MIN_VALUE && (i = Build.VERSION.SDK_INT) < 31 && ((i != 30 || Build.MODEL.startsWith("MiTV")) && f != -1.0f && f2 != -1.0f && (!tp6Var.f || !z))) {
            float max = Math.max(f2, f) / Math.min(f2, f);
            if (Math.abs(max - Math.round(max)) > 0.01f) {
                i2 |= 65536;
            }
        }
        int i3 = i2;
        String str = tp6Var.a;
        if (i3 != 0) {
            b = 0;
        } else {
            b = b2.d;
        }
        return new cb3(str, kq4Var, kq4Var2, b, i3);
    }

    @Override
    public final sp6 N(IllegalStateException illegalStateException, tp6 tp6Var) {
        Surface surface = this.v1;
        sp6 sp6Var = new sp6(illegalStateException, tp6Var);
        System.identityHashCode(surface);
        if (surface != null) {
            surface.isValid();
        }
        return sp6Var;
    }

    public final android.view.Surface N0(defpackage.tp6 r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hq6.N0(tp6):android.view.Surface");
    }

    public final boolean O0(tp6 tp6Var) {
        if (this.r1 == null) {
            Surface surface = this.v1;
            if ((surface == null || !surface.isValid()) && !V0(tp6Var) && !W0(tp6Var)) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final boolean P0(ya3 ya3Var) {
        if (!m() && !ya3Var.isLastSample()) {
            long j = this.I;
            if (j != -9223372036854775807L && j - (ya3Var.e - this.P0.c) > 100000) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final void Q0() {
        if (this.C1 > 0) {
            this.h.getClass();
            long elapsedRealtime = SystemClock.elapsedRealtime();
            long j = elapsedRealtime - this.B1;
            int i = this.C1;
            whb whbVar = this.c1;
            Handler handler = (Handler) whbVar.b;
            if (handler != null) {
                handler.post(new xkc(whbVar, i, j));
            }
            this.C1 = 0;
            this.B1 = elapsedRealtime;
        }
    }

    public final void R0() {
        pp6 pp6Var;
        if (this.O1 && (pp6Var = this.c0) != null) {
            this.Q1 = new gq6(this, pp6Var);
            if (Build.VERSION.SDK_INT >= 33) {
                Bundle bundle = new Bundle();
                bundle.putInt("tunnel-peek", 1);
                pp6Var.setParameters(bundle);
            }
        }
    }

    public final void S0(pp6 pp6Var, int i, long j) {
        Surface surface;
        Trace.beginSection("releaseOutputBuffer");
        pp6Var.e(i, j);
        Trace.endSection();
        this.O0.e++;
        boolean z = false;
        this.D1 = 0;
        if (this.r1 == null) {
            klc klcVar = this.L1;
            boolean equals = klcVar.equals(klc.d);
            whb whbVar = this.c1;
            if (!equals && !klcVar.equals(this.M1)) {
                this.M1 = klcVar;
                whbVar.r(klcVar);
            }
            yjc yjcVar = this.f1;
            if (yjcVar.e != 3) {
                z = true;
            }
            yjcVar.e = 3;
            yjcVar.k.getClass();
            yjcVar.g = jhc.T(SystemClock.elapsedRealtime());
            if (z && (surface = this.v1) != null) {
                whbVar.q(surface);
                this.y1 = true;
            }
        }
    }

    public final void T0(Object obj) {
        Surface surface;
        if (obj instanceof Surface) {
            surface = (Surface) obj;
        } else {
            surface = null;
        }
        Surface surface2 = this.v1;
        whb whbVar = this.c1;
        if (surface2 != surface) {
            this.v1 = surface;
            jlc jlcVar = this.r1;
            yjc yjcVar = this.f1;
            if (jlcVar == null) {
                yjcVar.f(surface);
            }
            boolean z = false;
            this.y1 = false;
            byte b = this.n;
            pp6 pp6Var = this.c0;
            if (pp6Var != null) {
                if (this.r1 == null) {
                    tp6 tp6Var = this.j0;
                    tp6Var.getClass();
                    if (O0(tp6Var) && !this.n1) {
                        Surface N0 = N0(tp6Var);
                        if (N0 != null) {
                            try {
                                pp6Var.k(N0);
                            } catch (Throwable th) {
                                th.printStackTrace();
                                throw new IllegalArgumentException(th);
                            }
                        } else if (Build.VERSION.SDK_INT >= 35) {
                            pp6Var.d();
                        } else {
                            qmb.c();
                            return;
                        }
                    } else {
                        t0();
                        d0();
                    }
                }
                z = true;
            }
            if (surface != null) {
                klc klcVar = this.M1;
                if (klcVar != null) {
                    whbVar.r(klcVar);
                }
            } else {
                this.M1 = null;
                jlc jlcVar2 = this.r1;
                if (jlcVar2 != null) {
                    jlcVar2.l();
                }
            }
            if (b == 2) {
                jlc jlcVar3 = this.r1;
                if (jlcVar3 != null) {
                    jlcVar3.r(z);
                } else {
                    yjcVar.c(z);
                }
            }
            R0();
        } else if (surface != null) {
            klc klcVar2 = this.M1;
            if (klcVar2 != null) {
                whbVar.r(klcVar2);
            }
            Surface surface3 = this.v1;
            if (surface3 != null && this.y1) {
                whbVar.q(surface3);
            }
        }
    }

    @Override
    public final int U(ya3 ya3Var) {
        if (Build.VERSION.SDK_INT >= 34) {
            if ((this.F1 != null || this.O1) && ya3Var.e < this.x && !P0(ya3Var)) {
                return 32;
            }
            return 0;
        }
        return 0;
    }

    public final boolean U0(long j, long j2, boolean z, boolean z2) {
        int F;
        boolean z3;
        if (this.r1 != null && this.b1) {
            j2 -= -this.S1;
        }
        if (j >= -500000 || z || (F = F(j2)) == 0) {
            return false;
        }
        this.G1 = j2;
        if (this.f1.h != -9223372036854775807L) {
            z3 = true;
        } else {
            z3 = false;
        }
        PriorityQueue priorityQueue = this.l1;
        Iterator it = priorityQueue.iterator();
        int i = 0;
        int i2 = 0;
        while (it.hasNext()) {
            if (((Long) it.next()).longValue() >= this.x && !z3) {
                i++;
            } else {
                i2++;
            }
        }
        priorityQueue.clear();
        va3 va3Var = this.O0;
        if (z2) {
            int i3 = va3Var.d + F;
            va3Var.f += this.E1;
            va3Var.d = i3 + i + i2;
        } else {
            va3Var.j++;
            Y0(F + i, this.E1);
            this.O0.d += i2;
        }
        if (S()) {
            d0();
        }
        jlc jlcVar = this.r1;
        if (jlcVar != null) {
            jlcVar.o(false);
        }
        return true;
    }

    @Override
    public final float V(float f, kq4 kq4Var, kq4[] kq4VarArr) {
        float f2;
        tp6 tp6Var;
        float f3 = -1.0f;
        for (kq4 kq4Var2 : kq4VarArr) {
            float f4 = kq4Var2.F;
            if (f4 != -1.0f) {
                f3 = Math.max(f3, f4);
            }
        }
        if (f3 == -1.0f && this.c0 != null) {
            yl4 yl4Var = this.h1;
            if (yl4Var.a() != -9223372036854775807L) {
                f3 = 1.0E9f / ((float) yl4Var.a());
            }
        }
        if (f3 == -1.0f) {
            f2 = -1.0f;
        } else {
            f2 = f3 * f;
        }
        if (this.F1 != null && (tp6Var = this.j0) != null) {
            int i = kq4Var.A;
            int i2 = kq4Var.B;
            float f5 = -3.4028235E38f;
            if (tp6Var.i) {
                float f6 = tp6Var.l;
                if (f6 != -3.4028235E38f && tp6Var.j == i && tp6Var.k == i2) {
                    f5 = f6;
                } else {
                    f5 = 1024.0f;
                    if (!tp6Var.g(i, i2, 1024.0d)) {
                        float f7 = 0.0f;
                        while (true) {
                            float f8 = f5 - f7;
                            if (Math.abs(f8) <= 5.0f) {
                                break;
                            }
                            float f9 = (f8 / 2.0f) + f7;
                            if (tp6Var.g(i, i2, f9)) {
                                f7 = f9;
                            } else {
                                f5 = f9;
                            }
                        }
                        f5 = f7;
                    }
                    tp6Var.l = f5;
                    tp6Var.j = i;
                    tp6Var.k = i2;
                }
            }
            if (f2 != -1.0f) {
                return Math.max(f2, f5);
            }
            return f5;
        }
        return f2;
    }

    public boolean V0(tp6 tp6Var) {
        if (Build.VERSION.SDK_INT >= 35 && tp6Var.h) {
            return true;
        }
        return false;
    }

    @Override
    public final ArrayList W(kq4 kq4Var, boolean z) {
        boolean z2 = this.O1;
        Context context = this.a1;
        List L0 = L0(context, kq4Var, z, z2);
        HashMap hashMap = cq6.a;
        ArrayList arrayList = new ArrayList(L0);
        Collections.sort(arrayList, new vz0(new xp6(context, kq4Var, (byte) 0), (byte) 5));
        return arrayList;
    }

    public boolean W0(tp6 tp6Var) {
        if (!this.O1 && !J0(tp6Var.a)) {
            if (!tp6Var.f || rj8.b(this.a1)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void X0(pp6 pp6Var, int i) {
        Trace.beginSection("skipVideoBuffer");
        pp6Var.c(i);
        Trace.endSection();
        this.O0.f++;
    }

    public final void Y0(int i, int i2) {
        va3 va3Var = this.O0;
        va3Var.h += i;
        int i3 = i + i2;
        va3Var.g += i3;
        this.C1 += i3;
        int i4 = this.D1 + i3;
        this.D1 = i4;
        va3Var.i = Math.max(i4, va3Var.i);
        byte b = this.d1;
        if (b > 0 && this.C1 >= b) {
            Q0();
        }
    }

    @Override
    public final defpackage.dp Z(defpackage.tp6 r25, defpackage.kq4 r26, android.media.MediaCrypto r27, float r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hq6.Z(tp6, kq4, android.media.MediaCrypto, float):dp");
    }

    public final void Z0(long j) {
        va3 va3Var = this.O0;
        va3Var.k += j;
        va3Var.l++;
        this.I1 += j;
        this.J1++;
    }

    @Override
    public final void a0(ya3 ya3Var) {
        ByteBuffer byteBuffer = ya3Var.f;
        if (byteBuffer != null && byteBuffer.remaining() >= 7) {
            byte b = byteBuffer.get();
            short s = byteBuffer.getShort();
            short s2 = byteBuffer.getShort();
            byte b2 = byteBuffer.get();
            byte b3 = byteBuffer.get();
            boolean z = false;
            byteBuffer.position(0);
            if (b == -75 && s == 60 && s2 == 1 && b2 == 4 && (b3 == 0 || b3 == 1)) {
                if (this.p1) {
                    byte[] bArr = new byte[byteBuffer.remaining()];
                    byteBuffer.get(bArr);
                    byteBuffer.position(0);
                    pp6 pp6Var = this.c0;
                    pp6Var.getClass();
                    Bundle bundle = new Bundle();
                    bundle.putByteArray("hdr10-plus-info", bArr);
                    pp6Var.setParameters(bundle);
                }
            } else if (Build.VERSION.SDK_INT >= 37) {
                byte[] bArr2 = ul2.a;
                int remaining = byteBuffer.remaining();
                byte[] bArr3 = ul2.d;
                if (remaining >= bArr3.length) {
                    int position = byteBuffer.position();
                    for (int i = 0; i < bArr3.length; i++) {
                        if (byteBuffer.get(position + i) != bArr3[i]) {
                            return;
                        }
                    }
                    byteBuffer.position(5);
                    int remaining2 = byteBuffer.remaining();
                    byte[] bArr4 = new byte[remaining2];
                    byteBuffer.get(bArr4);
                    byteBuffer.position(0);
                    if (remaining2 > 0) {
                        z = true;
                    }
                    this.q1 = z;
                    if (z) {
                        Bundle bundle2 = new Bundle();
                        bundle2.putByteArray("hdr-st2094-50-info", bArr4);
                        pp6 pp6Var2 = this.c0;
                        pp6Var2.getClass();
                        pp6Var2.setParameters(bundle2);
                    }
                }
            }
        }
    }

    @Override
    public final void d(int i, Object obj) {
        boolean z;
        boolean z2 = true;
        if (i != 1) {
            if (i != 7) {
                if (i != 10) {
                    if (i != 4) {
                        if (i != 5) {
                            if (i != 13) {
                                if (i != 14) {
                                    switch (i) {
                                        case 16:
                                            obj.getClass();
                                            this.N1 = ((Integer) obj).intValue();
                                            pp6 pp6Var = this.c0;
                                            if (pp6Var != null && Build.VERSION.SDK_INT >= 35) {
                                                Bundle bundle = new Bundle();
                                                bundle.putInt("importance", Math.max(0, -this.N1));
                                                pp6Var.setParameters(bundle);
                                                return;
                                            }
                                            return;
                                        case 17:
                                            Surface surface = this.v1;
                                            T0(null);
                                            obj.getClass();
                                            ((hq6) obj).d(1, surface);
                                            return;
                                        case 18:
                                            if (this.F1 != null) {
                                                z = true;
                                            } else {
                                                z = false;
                                            }
                                            yz9 yz9Var = (yz9) obj;
                                            this.F1 = yz9Var;
                                            if (yz9Var == null) {
                                                z2 = false;
                                            }
                                            if (z != z2) {
                                                G0(this.d0);
                                                return;
                                            }
                                            return;
                                        default:
                                            super.d(i, obj);
                                            return;
                                    }
                                }
                                obj.getClass();
                                qra qraVar = (qra) obj;
                                if (qraVar.a != 0 && qraVar.b != 0) {
                                    this.x1 = qraVar;
                                    jlc jlcVar = this.r1;
                                    if (jlcVar != null) {
                                        Surface surface2 = this.v1;
                                        surface2.getClass();
                                        jlcVar.d(surface2, qraVar);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            obj.getClass();
                            List list = (List) obj;
                            if (list.equals(xjc.a)) {
                                jlc jlcVar2 = this.r1;
                                if (jlcVar2 != null && jlcVar2.v()) {
                                    this.r1.u();
                                    return;
                                }
                                return;
                            }
                            this.u1 = list;
                            jlc jlcVar3 = this.r1;
                            if (jlcVar3 != null) {
                                jlcVar3.p(list);
                                return;
                            }
                            return;
                        }
                        obj.getClass();
                        int intValue = ((Integer) obj).intValue();
                        this.A1 = intValue;
                        jlc jlcVar4 = this.r1;
                        if (jlcVar4 != null) {
                            jlcVar4.k(intValue);
                            return;
                        }
                        dkc dkcVar = this.f1.b;
                        if (dkcVar.i != intValue) {
                            dkcVar.i = intValue;
                            dkcVar.c(true);
                            return;
                        }
                        return;
                    }
                    obj.getClass();
                    int intValue2 = ((Integer) obj).intValue();
                    this.z1 = intValue2;
                    pp6 pp6Var2 = this.c0;
                    if (pp6Var2 != null) {
                        pp6Var2.i(intValue2);
                        return;
                    }
                    return;
                }
                obj.getClass();
                int intValue3 = ((Integer) obj).intValue();
                if (this.P1 != intValue3) {
                    this.P1 = intValue3;
                    if (this.O1) {
                        t0();
                        return;
                    }
                    return;
                }
                return;
            }
            obj.getClass();
            wjc wjcVar = (wjc) obj;
            this.R1 = wjcVar;
            jlc jlcVar5 = this.r1;
            if (jlcVar5 != null) {
                jlcVar5.t(wjcVar);
                return;
            }
            return;
        }
        T0(obj);
    }

    @Override
    public final void f() {
        jlc jlcVar = this.r1;
        if (jlcVar != null) {
            int i = this.t1;
            if (i != 0 && i != 1) {
                jlcVar.w();
                return;
            } else {
                this.t1 = 0;
                return;
            }
        }
        yjc yjcVar = this.f1;
        if (yjcVar.e == 0) {
            yjcVar.e = 1;
        }
    }

    @Override
    public final boolean f0(kq4 kq4Var) {
        jlc jlcVar = this.r1;
        if (jlcVar != null && !jlcVar.v()) {
            try {
                return this.r1.n(kq4Var);
            } catch (ilc e) {
                throw this.e(e, kq4Var, false, 7000);
            }
        }
        return true;
    }

    @Override
    public final void g0(Exception exc) {
        ald.d("MediaCodecVideoRenderer", "Video codec error", exc);
        whb whbVar = this.c1;
        Handler handler = (Handler) whbVar.b;
        if (handler != null) {
            handler.post(new xbc(whbVar, exc, (byte) 24));
        }
    }

    @Override
    public final void h0(long j, long j2, String str) {
        String str2;
        boolean z;
        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr;
        whb whbVar = this.c1;
        Handler handler = (Handler) whbVar.b;
        if (handler != null) {
            str2 = str;
            handler.post(new x30(whbVar, str2, j, j2, (byte) 17));
        } else {
            str2 = str;
        }
        this.n1 = J0(str2);
        tp6 tp6Var = this.j0;
        tp6Var.getClass();
        boolean z2 = false;
        if (Build.VERSION.SDK_INT >= 29 && "video/x-vnd.on2.vp9".equals(tp6Var.b)) {
            MediaCodecInfo.CodecCapabilities codecCapabilities = tp6Var.d;
            if (codecCapabilities == null || (codecProfileLevelArr = codecCapabilities.profileLevels) == null) {
                codecProfileLevelArr = new MediaCodecInfo.CodecProfileLevel[0];
            }
            for (MediaCodecInfo.CodecProfileLevel codecProfileLevel : codecProfileLevelArr) {
                if (codecProfileLevel.profile == 16384) {
                    z = true;
                    break;
                }
            }
        }
        z = false;
        this.p1 = z;
        if (Build.VERSION.SDK_INT < 37) {
            tp6 tp6Var2 = this.j0;
            tp6Var2.getClass();
            if (tp6Var2.b.equals("video/av01")) {
                z2 = true;
            }
        }
        this.o1 = z2;
        R0();
    }

    @Override
    public final void i0(sl2 sl2Var) {
        whb whbVar = this.c1;
        Handler handler = (Handler) whbVar.b;
        if (handler != null) {
            handler.post(new xbc(whbVar, sl2Var, (byte) 22));
        }
    }

    @Override
    public final void j0(String str) {
        whb whbVar = this.c1;
        Handler handler = (Handler) whbVar.b;
        if (handler != null) {
            handler.post(new xbc(whbVar, str, (byte) 25));
        }
    }

    @Override
    public final cb3 k0(jl4 jl4Var) {
        cb3 k0 = super.k0(jl4Var);
        this.q1 = false;
        kq4 kq4Var = (kq4) jl4Var.c;
        kq4Var.getClass();
        whb whbVar = this.c1;
        Handler handler = (Handler) whbVar.b;
        if (handler != null) {
            handler.post(new jyb(whbVar, kq4Var, k0, (byte) 14));
        }
        zjc zjcVar = this.k1;
        if (zjcVar != null) {
            zjcVar.b();
        }
        return k0;
    }

    @Override
    public final String l() {
        return "MediaCodecVideoRenderer";
    }

    @Override
    public final void l0(kq4 kq4Var, MediaFormat mediaFormat) {
        int integer;
        int i;
        pp6 pp6Var = this.c0;
        if (pp6Var != null) {
            pp6Var.i(this.z1);
        }
        if (this.O1) {
            i = kq4Var.A;
            integer = kq4Var.B;
        } else {
            mediaFormat.getClass();
            if (mediaFormat.containsKey("crop-right") && mediaFormat.containsKey("crop-left") && mediaFormat.containsKey("crop-bottom") && mediaFormat.containsKey("crop-top")) {
                i = (mediaFormat.getInteger("crop-right") - mediaFormat.getInteger("crop-left")) + 1;
                integer = (mediaFormat.getInteger("crop-bottom") - mediaFormat.getInteger("crop-top")) + 1;
            } else {
                int integer2 = mediaFormat.getInteger("width");
                integer = mediaFormat.getInteger("height");
                i = integer2;
            }
        }
        float f = kq4Var.I;
        int i2 = kq4Var.G;
        if (i2 == 90 || i2 == 270) {
            f = 1.0f / f;
            int i3 = integer;
            integer = i;
            i = i3;
        }
        this.L1 = new klc(f, i, integer);
        jlc jlcVar = this.r1;
        if (jlcVar != null && this.T1) {
            if (i > 0 && integer > 0) {
                jq4 a = kq4Var.a();
                a.z = i;
                a.A = integer;
                a.H = f;
                kq4 kq4Var2 = new kq4(a);
                int i4 = this.t1;
                List list = this.u1;
                if (list == null) {
                    nr5 nr5Var = pr5.b;
                    list = ce9.e;
                }
                jlcVar.h(kq4Var2, this.P0.b, i4, list);
                this.t1 = 2;
            } else {
                return;
            }
        } else {
            float f2 = kq4Var.F;
            yl4 yl4Var = this.h1;
            yl4Var.f = f2;
            yl4Var.a.c();
            yl4Var.b.c();
            yl4Var.c = false;
            yl4Var.d = -9223372036854775807L;
            yl4Var.e = 0;
            yl4Var.c();
        }
        this.T1 = false;
    }

    @Override
    public final boolean n() {
        if (this.K0) {
            jlc jlcVar = this.r1;
            if (jlcVar == null || jlcVar.a()) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void n0(long j) {
        super.n0(j);
        if (!this.O1) {
            this.E1--;
        }
    }

    @Override
    public final boolean o() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hq6.o():boolean");
    }

    @Override
    public final void o0() {
        jlc jlcVar = this.r1;
        if (jlcVar != null) {
            jlcVar.j();
            long j = this.S1;
            if (j == -9223372036854775807L) {
                j = this.P0.b;
                this.S1 = j;
            }
            this.r1.i(-j);
        } else {
            this.f1.e(2);
        }
        this.T1 = true;
        R0();
    }

    @Override
    public final void p0(ya3 ya3Var) {
        ByteBuffer byteBuffer;
        int i;
        int i2;
        ByteBuffer byteBuffer2;
        boolean z;
        en2 en2Var;
        tp6 tp6Var = this.j0;
        tp6Var.getClass();
        String str = tp6Var.b;
        if (str.equals("video/av01") && (byteBuffer2 = ya3Var.c) != null) {
            kq4 kq4Var = this.d0;
            if (kq4Var != null && (en2Var = kq4Var.L) != null && en2Var.e > 8) {
                z = true;
            } else {
                z = false;
            }
            if (this.q1 && !byteBuffer2.isReadOnly()) {
                bz0.b(byteBuffer2, false);
            } else if (z && this.o1 && !byteBuffer2.isReadOnly()) {
                bz0.b(byteBuffer2, true);
            }
            u07 u07Var = this.i1;
            if (u07Var != null && ya3Var.isKeyFrame()) {
                int position = byteBuffer2.position();
                int limit = byteBuffer2.limit();
                byteBuffer2.limit(Math.min(limit, position + 500));
                ByteBuffer byteBuffer3 = (ByteBuffer) u07Var.b;
                byteBuffer3.clear();
                byteBuffer3.put(byteBuffer2);
                byteBuffer3.flip();
                byteBuffer2.position(position);
                byteBuffer2.limit(limit);
            }
        } else if (str.equals("video/hevc") && (byteBuffer = ya3Var.c) != null && this.q1 && !byteBuffer.isReadOnly()) {
            ByteBuffer byteBuffer4 = ya3Var.c;
            int position2 = byteBuffer4.position();
            int limit2 = byteBuffer4.limit();
            if (limit2 - position2 >= 4) {
                while (position2 < limit2) {
                    int a = fue.a(byteBuffer4, position2, limit2);
                    if (a == limit2 || (i = a + 3) >= limit2 || ((i2 = (byteBuffer4.get(i) & 126) >> 1) >= 0 && i2 <= 31)) {
                        break;
                    }
                    if (i2 == 39) {
                        int i3 = a + 5;
                        i = fue.a(byteBuffer4, i3, limit2);
                        int i4 = 0;
                        while (i3 < i) {
                            int i5 = 0;
                            while (true) {
                                if (i3 >= i) {
                                    break;
                                }
                                int i6 = byteBuffer4.get(i3) & 255;
                                if (i6 == 3 && i4 >= 2) {
                                    i3++;
                                    i4 = 0;
                                } else {
                                    if (i6 == 0) {
                                        i4++;
                                    } else {
                                        i4 = 0;
                                    }
                                    int i7 = i3 + 1;
                                    i5 += i6;
                                    if (i6 != 255) {
                                        if (i5 == 4) {
                                            byteBuffer4.put(i3, (byte) -2);
                                        }
                                        i3 = i7;
                                    } else {
                                        i3 = i7;
                                    }
                                }
                            }
                            if (i3 < i) {
                                int i8 = 0;
                                while (i3 < i) {
                                    int i9 = byteBuffer4.get(i3) & 255;
                                    if (i9 == 3 && i4 >= 2) {
                                        i3++;
                                        i4 = 0;
                                    } else {
                                        if (i9 == 0) {
                                            i4++;
                                        } else {
                                            i4 = 0;
                                        }
                                        i3++;
                                        i8 += i9;
                                        if (i9 != 255) {
                                            break;
                                        }
                                    }
                                }
                                int i10 = 0;
                                while (i10 < i8 && i3 < i) {
                                    int i11 = i3 + 1;
                                    int i12 = byteBuffer4.get(i3) & 255;
                                    if (i12 == 3 && i4 >= 2) {
                                        i10--;
                                    } else if (i12 == 0) {
                                        i4++;
                                        i10++;
                                        i3 = i11;
                                    }
                                    i4 = 0;
                                    i10++;
                                    i3 = i11;
                                }
                            }
                        }
                    }
                    position2 = i;
                }
            }
        }
        this.U1 = 0;
        int U = U(ya3Var);
        if ((Build.VERSION.SDK_INT < 34 || (U & 32) == 0) && !this.O1) {
            this.E1++;
        }
    }

    @Override
    public final void q() {
        whb whbVar = this.c1;
        this.M1 = null;
        R0();
        this.y1 = false;
        this.Q1 = null;
        this.H1 = B0();
        try {
            super.q();
        } finally {
            whbVar.j(this.O0);
            whbVar.r(klc.d);
        }
    }

    @Override
    public final void r(boolean z, boolean z2) {
        boolean z3;
        jlc jlcVar;
        this.O0 = new Object();
        jf9 jf9Var = this.d;
        jf9Var.getClass();
        boolean z4 = jf9Var.b;
        if (z4 && this.P1 == 0) {
            z3 = false;
        } else {
            z3 = true;
        }
        x1f.p(z3);
        if (this.O1 != z4) {
            this.O1 = z4;
            t0();
        }
        va3 va3Var = this.O0;
        whb whbVar = this.c1;
        Handler handler = (Handler) whbVar.b;
        if (handler != null) {
            handler.post(new ykc(whbVar, va3Var, (byte) 0));
        }
        boolean z5 = this.s1;
        yjc yjcVar = this.f1;
        if (!z5) {
            if (this.u1 != null && this.r1 == null) {
                xn3 xn3Var = new xn3(this.a1, yjcVar);
                xn3Var.a = true;
                long j = this.j1;
                long j2 = -9223372036854775807L;
                if (j != -9223372036854775807L) {
                    j2 = -j;
                }
                xn3Var.c = j2;
                xlb xlbVar = this.h;
                xlbVar.getClass();
                xn3Var.g = xlbVar;
                x1f.p(!xn3Var.b);
                if (((jk8) xn3Var.f) == null) {
                    xn3Var.f = new jk8();
                }
                lk8 lk8Var = new lk8(xn3Var);
                xn3Var.b = true;
                if (1 >= lk8Var.p) {
                    lk8Var.p = 1;
                }
                SparseArray sparseArray = lk8Var.c;
                if (sparseArray.indexOfKey(0) >= 0) {
                    jlcVar = (jlc) sparseArray.get(0);
                } else {
                    hk8 hk8Var = new hk8(lk8Var, lk8Var.a);
                    lk8Var.g.add(hk8Var);
                    sparseArray.put(0, hk8Var);
                    jlcVar = hk8Var;
                }
                this.r1 = jlcVar;
            }
            this.s1 = true;
        }
        jlc jlcVar2 = this.r1;
        if (jlcVar2 != null) {
            jlcVar2.b(new tq3(this));
            wjc wjcVar = this.R1;
            if (wjcVar != null) {
                this.r1.t(wjcVar);
            }
            if (this.v1 != null && !this.x1.equals(qra.c)) {
                this.r1.d(this.v1, this.x1);
            }
            this.r1.k(this.A1);
            this.r1.e(this.a0);
            List list = this.u1;
            if (list != null) {
                this.r1.p(list);
            }
            this.t1 = !z2 ? 1 : 0;
            this.S0 = true;
            return;
        }
        xlb xlbVar2 = this.h;
        xlbVar2.getClass();
        yjcVar.k = xlbVar2;
        yjcVar.e(!z2 ? 1 : 0);
    }

    @Override
    public final boolean r0(long j, long j2, pp6 pp6Var, ByteBuffer byteBuffer, int i, int i2, int i3, long j3, boolean z, boolean z2, kq4 kq4Var) {
        boolean z3;
        yl4 yl4Var;
        pp6Var.getClass();
        long j4 = j3 - this.P0.c;
        if (this.f1.h != -9223372036854775807L) {
            z3 = true;
        } else {
            z3 = false;
        }
        int i4 = 0;
        int i5 = 0;
        while (true) {
            PriorityQueue priorityQueue = this.l1;
            Long l = (Long) priorityQueue.peek();
            yl4Var = this.h1;
            if (l == null || l.longValue() >= j3) {
                break;
            }
            priorityQueue.poll();
            yl4Var.b(1000 * l.longValue());
            if (l.longValue() >= this.x && !z3) {
                i4++;
            } else {
                i5++;
            }
        }
        Y0(i4, 0);
        this.O0.d += i5;
        yl4Var.b(j3 * 1000);
        jlc jlcVar = this.r1;
        if (jlcVar != null) {
            if (z && !z2) {
                X0(pp6Var, i);
                return true;
            }
            return jlcVar.m(j3, new eq6(this, pp6Var, i, j4));
        }
        int a = this.f1.a(j3, j, j2, this.P0.b, z, z2, yl4Var.a(), yl4Var.h, this.g1);
        dz0 dz0Var = this.g1;
        zjc zjcVar = this.k1;
        if (zjcVar != null && a != 5 && a != 4) {
            zjcVar.a(j3, dz0Var.a);
        }
        if (a != 0) {
            if (a != 1) {
                if (a != 2) {
                    if (a != 3) {
                        if (a != 4 && a != 5) {
                            qmb.g(String.valueOf(a));
                            return false;
                        }
                        return false;
                    }
                    X0(pp6Var, i);
                    Z0(dz0Var.a);
                    return true;
                }
                Trace.beginSection("dropVideoBuffer");
                pp6Var.c(i);
                Trace.endSection();
                Y0(0, 1);
                Z0(dz0Var.a);
                return true;
            }
            long j5 = dz0Var.b;
            long j6 = dz0Var.a;
            if (j5 == this.K1) {
                X0(pp6Var, i);
            } else {
                wjc wjcVar = this.R1;
                if (wjcVar != null) {
                    wjcVar.b(j4, j5, kq4Var, this.e0);
                }
                S0(pp6Var, i, j5);
            }
            Z0(j6);
            this.K1 = j5;
            return true;
        }
        this.h.getClass();
        long nanoTime = System.nanoTime();
        wjc wjcVar2 = this.R1;
        if (wjcVar2 != null) {
            wjcVar2.b(j4, nanoTime, kq4Var, this.e0);
        }
        S0(pp6Var, i, nanoTime);
        Z0(dz0Var.a);
        return true;
    }

    @Override
    public final void s(long j, boolean z, boolean z2) {
        jlc jlcVar = this.r1;
        if (jlcVar != null && !z) {
            jlcVar.o(true);
        }
        if (z2) {
            this.G1 = j;
        }
        super.s(j, z, z2);
        jlc jlcVar2 = this.r1;
        yjc yjcVar = this.f1;
        if (jlcVar2 == null) {
            yjcVar.b.b();
            yjcVar.f = -9223372036854775807L;
            yjcVar.e = Math.min(yjcVar.e, 1);
            yjcVar.h = -9223372036854775807L;
            yjcVar.m = false;
        }
        zjc zjcVar = this.k1;
        if (zjcVar != null) {
            zjcVar.b();
        }
        if (z) {
            jlc jlcVar3 = this.r1;
            if (jlcVar3 != null) {
                jlcVar3.r(false);
            } else {
                yjcVar.c(false);
            }
        }
        R0();
        this.D1 = 0;
    }

    @Override
    public final void t() {
        jlc jlcVar = this.r1;
        if (jlcVar != null && this.b1) {
            jlcVar.release();
        }
    }

    @Override
    public final void u0() {
        jlc jlcVar = this.r1;
        if (jlcVar != null) {
            jlcVar.j();
        } else {
            long j = this.P0.h;
        }
    }

    @Override
    public final void v() {
        try {
            this.x0 = false;
            v0();
            t0();
            et2.C(this.X, null);
            this.X = null;
        } finally {
            this.s1 = false;
            this.S1 = -9223372036854775807L;
            this.q1 = false;
            rj8 rj8Var = this.w1;
            if (rj8Var != null) {
                rj8Var.release();
                this.w1 = null;
            }
        }
    }

    @Override
    public final void w() {
        this.C1 = 0;
        this.h.getClass();
        this.B1 = SystemClock.elapsedRealtime();
        this.I1 = 0L;
        this.J1 = 0;
        jlc jlcVar = this.r1;
        if (jlcVar != null) {
            jlcVar.g();
        } else {
            this.f1.d();
        }
    }

    @Override
    public final void w0() {
        super.w0();
        this.l1.clear();
        this.E1 = 0;
        this.U1 = 0;
        this.H1 = false;
        u07 u07Var = this.i1;
        if (u07Var != null) {
            u07Var.c = null;
            ByteBuffer byteBuffer = (ByteBuffer) u07Var.b;
            byteBuffer.position(byteBuffer.limit());
        }
    }

    @Override
    public final void x() {
        Q0();
        int i = this.J1;
        if (i != 0) {
            long j = this.I1;
            whb whbVar = this.c1;
            Handler handler = (Handler) whbVar.b;
            if (handler != null) {
                handler.post(new xkc(whbVar, j, i));
            }
            this.I1 = 0L;
            this.J1 = 0;
        }
        jlc jlcVar = this.r1;
        if (jlcVar != null) {
            jlcVar.f();
        } else {
            yjc yjcVar = this.f1;
            yjcVar.d = false;
            yjcVar.h = -9223372036854775807L;
            dkc dkcVar = yjcVar.b;
            dkcVar.d = false;
            akc akcVar = dkcVar.c;
            if (akcVar != null) {
                akcVar.b();
            }
            dkcVar.a();
        }
        zjc zjcVar = this.k1;
        if (zjcVar != null) {
            zjcVar.b();
        }
    }

    @Override
    public final void y(kq4[] kq4VarArr, long j, long j2, z27 z27Var) {
        super.y(kq4VarArr, j, j2, z27Var);
        zjc zjcVar = this.k1;
        if (zjcVar != null) {
            zjcVar.b();
        }
    }
}
