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
public class u07 extends j07 {
    public static final int[] Y1 = {1920, 1600, 1440, 1280, 960, 854, 640, 540, 480};
    public static boolean Z1;
    public static boolean a2;
    public w5b A1;
    public boolean B1;
    public int C1;
    public int D1;
    public long E1;
    public int F1;
    public int G1;
    public int H1;
    public bda I1;
    public long J1;
    public boolean K1;
    public long L1;
    public int M1;
    public long N1;
    public rme O1;
    public rme P1;
    public int Q1;
    public boolean R1;
    public int S1;
    public t07 T1;
    public zje U1;
    public long V1;
    public boolean W1;
    public int X1;
    public final Context d1;
    public final boolean e1;
    public final l8b f1;
    public final byte g1;
    public final boolean h1;
    public final kke i1;
    public final i11 j1;
    public final ns4 k1;
    public final sl2 l1;
    public final long m1;
    public final lke n1;
    public final PriorityQueue o1;
    public jf0 p1;
    public boolean q1;
    public boolean r1;
    public boolean s1;
    public boolean t1;
    public qme u1;
    public boolean v1;
    public int w1;
    public List x1;
    public Surface y1;
    public yv8 z1;

    public u07(defpackage.s07 r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u07.<init>(s07):void");
    }

    public static boolean J0(java.lang.String r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u07.J0(java.lang.String):boolean");
    }

    public static int K0(defpackage.g07 r11, defpackage.cx4 r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u07.K0(g07, cx4):int");
    }

    public static List L0(Context context, cx4 cx4Var, boolean z, boolean z2) {
        List e;
        String str = cx4Var.t;
        if (str == null) {
            vv4 vv4Var = t06.b;
            return tq9.e;
        }
        if (Build.VERSION.SDK_INT >= 26 && "video/dolby-vision".equals(str) && !w26.b(context)) {
            String c = p07.c(cx4Var);
            if (c == null) {
                vv4 vv4Var2 = t06.b;
                e = tq9.e;
            } else {
                e = p07.e(c, z, z2);
            }
            if (!e.isEmpty()) {
                return e;
            }
        }
        return p07.g(cx4Var, z, z2);
    }

    public static int M0(g07 g07Var, cx4 cx4Var) {
        int i = cx4Var.u;
        List list = cx4Var.w;
        if (i != -1) {
            int size = list.size();
            int i2 = 0;
            for (int i3 = 0; i3 < size; i3++) {
                i2 += ((byte[]) list.get(i3)).length;
            }
            return cx4Var.u + i2;
        }
        return K0(g07Var, cx4Var);
    }

    @Override
    public final boolean A0(defpackage.te3 r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u07.A0(te3):boolean");
    }

    @Override
    public final void B(long j, long j2) {
        qme qmeVar = this.u1;
        if (qmeVar != null) {
            try {
                qmeVar.q(j, j2);
            } catch (pme e) {
                throw e(e, e.a, false, 7001);
            }
        }
        super.B(j, j2);
    }

    @Override
    public final boolean B0() {
        boolean z;
        if (this.H0) {
            cx4 cx4Var = this.g0;
            long j = this.L;
            if (j != -9223372036854775807L) {
                if (this.X0 + 1 + j <= Long.MAX_VALUE - (this.S0.c + j)) {
                    z = false;
                    if (this.I1 != null || this.K1 || this.R1 || ((cx4Var != null && cx4Var.v > 0) || z || this.S0.h != -9223372036854775807L)) {
                        return true;
                    }
                }
            }
            z = true;
            if (this.I1 != null) {
            }
            return true;
        }
        return false;
    }

    @Override
    public final boolean C0(g07 g07Var) {
        return O0(g07Var);
    }

    @Override
    public final boolean D0() {
        g07 g07Var = this.m0;
        if (this.u1 != null && g07Var != null) {
            String str = g07Var.a;
            if (str.equals("c2.mtk.avc.decoder") || str.equals("c2.mtk.hevc.decoder") || str.equals("c2.mtk.vp9.decoder")) {
                return true;
            }
        }
        return super.D0();
    }

    @Override
    public final void E(float f, float f2) {
        super.E(f, f2);
        qme qmeVar = this.u1;
        if (qmeVar != null) {
            qmeVar.e(f);
        } else {
            this.i1.g(f);
        }
        lke lkeVar = this.n1;
        if (lkeVar != null) {
            lkeVar.c(f);
        }
    }

    @Override
    public final int F0(cx4 cx4Var) {
        boolean z;
        boolean z2;
        int i;
        int i2;
        int i3;
        int i4;
        int i5 = 0;
        if (!vt7.m(cx4Var.t)) {
            return de9.b(0, 0, 0, 0);
        }
        if (cx4Var.x != null) {
            z = true;
        } else {
            z = false;
        }
        Context context = this.d1;
        List L0 = L0(context, cx4Var, z, false);
        if (z && L0.isEmpty()) {
            L0 = L0(context, cx4Var, false, false);
        }
        if (L0.isEmpty()) {
            return de9.b(1, 0, 0, 0);
        }
        int i6 = cx4Var.X;
        if (i6 != 0 && i6 != 2) {
            return de9.b(2, 0, 0, 0);
        }
        g07 g07Var = (g07) L0.get(0);
        boolean e = g07Var.e(context, cx4Var);
        if (!e) {
            for (int i7 = 1; i7 < L0.size(); i7++) {
                g07 g07Var2 = (g07) L0.get(i7);
                if (g07Var2.e(context, cx4Var)) {
                    z2 = false;
                    e = true;
                    g07Var = g07Var2;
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
        if (g07Var.f(cx4Var)) {
            i2 = 16;
        } else {
            i2 = 8;
        }
        if (g07Var.g) {
            i3 = 64;
        } else {
            i3 = 0;
        }
        if (z2) {
            i4 = 128;
        } else {
            i4 = 0;
        }
        if (Build.VERSION.SDK_INT >= 26 && "video/dolby-vision".equals(cx4Var.t) && !w26.b(context)) {
            i4 = 256;
        }
        if (e) {
            List L02 = L0(context, cx4Var, z, true);
            if (!L02.isEmpty()) {
                HashMap hashMap = p07.a;
                ArrayList arrayList = new ArrayList(L02);
                Collections.sort(arrayList, new c21(new k07(context, cx4Var, (byte) 0), (byte) 7));
                g07 g07Var3 = (g07) arrayList.get(0);
                if (g07Var3.e(context, cx4Var) && g07Var3.f(cx4Var)) {
                    i5 = 32;
                }
            }
        }
        return i | i2 | i5 | i3 | i4;
    }

    @Override
    public final boolean I(long j) {
        if (this.K0 == -9223372036854775807L || j < this.J1) {
            return false;
        }
        long j2 = this.T0;
        if (j2 != -9223372036854775807L && j <= j2) {
            return false;
        }
        return true;
    }

    @Override
    public final xe3 M(g07 g07Var, cx4 cx4Var, cx4 cx4Var2, boolean z) {
        byte b;
        int i;
        xe3 b2 = g07Var.b(cx4Var, cx4Var2);
        float f = cx4Var.F;
        float f2 = cx4Var2.F;
        int i2 = b2.e;
        jf0 jf0Var = this.p1;
        jf0Var.getClass();
        if (cx4Var2.A > jf0Var.a || cx4Var2.B > jf0Var.b) {
            i2 |= 256;
        }
        if (M0(g07Var, cx4Var2) > jf0Var.c) {
            i2 |= 64;
        }
        if (this.D1 != Integer.MIN_VALUE && (i = Build.VERSION.SDK_INT) < 31 && ((i != 30 || Build.MODEL.startsWith("MiTV")) && f != -1.0f && f2 != -1.0f && (!g07Var.f || !z))) {
            float max = Math.max(f2, f) / Math.min(f2, f);
            if (Math.abs(max - Math.round(max)) > 0.01f) {
                i2 |= 65536;
            }
        }
        int i3 = i2;
        String str = g07Var.a;
        if (i3 != 0) {
            b = 0;
        } else {
            b = b2.d;
        }
        return new xe3(str, cx4Var, cx4Var2, b, i3);
    }

    @Override
    public final f07 N(IllegalStateException illegalStateException, g07 g07Var) {
        Surface surface = this.y1;
        f07 f07Var = new f07(illegalStateException, g07Var);
        System.identityHashCode(surface);
        if (surface != null) {
            surface.isValid();
        }
        return f07Var;
    }

    public final android.view.Surface N0(defpackage.g07 r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u07.N0(g07):android.view.Surface");
    }

    public final boolean O0(g07 g07Var) {
        if (this.u1 == null) {
            Surface surface = this.y1;
            if ((surface == null || !surface.isValid()) && !V0(g07Var) && !W0(g07Var)) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final boolean P0(te3 te3Var) {
        if (!j() && !te3Var.isLastSample()) {
            long j = this.L;
            if (j != -9223372036854775807L && j - (te3Var.e - this.S0.c) > 100000) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final void Q0() {
        if (this.F1 > 0) {
            this.h.getClass();
            long elapsedRealtime = SystemClock.elapsedRealtime();
            long j = elapsedRealtime - this.E1;
            int i = this.F1;
            l8b l8bVar = this.f1;
            Handler handler = (Handler) l8bVar.b;
            if (handler != null) {
                handler.post(new bme(l8bVar, i, j));
            }
            this.F1 = 0;
            this.E1 = elapsedRealtime;
        }
    }

    public final void R0() {
        c07 c07Var;
        if (this.R1 && (c07Var = this.f0) != null) {
            this.T1 = new t07(this, c07Var);
            if (Build.VERSION.SDK_INT >= 33) {
                Bundle bundle = new Bundle();
                bundle.putInt("tunnel-peek", 1);
                c07Var.setParameters(bundle);
            }
        }
    }

    public final void S0(c07 c07Var, int i, long j) {
        Surface surface;
        Trace.beginSection("releaseOutputBuffer");
        c07Var.k(i, j);
        Trace.endSection();
        this.R0.e++;
        boolean z = false;
        this.G1 = 0;
        if (this.u1 == null) {
            rme rmeVar = this.O1;
            boolean equals = rmeVar.equals(rme.d);
            l8b l8bVar = this.f1;
            if (!equals && !rmeVar.equals(this.P1)) {
                this.P1 = rmeVar;
                l8bVar.E(rmeVar);
            }
            kke kkeVar = this.i1;
            if (kkeVar.e != 3) {
                z = true;
            }
            kkeVar.e = 3;
            kkeVar.k.getClass();
            kkeVar.g = ghe.X(SystemClock.elapsedRealtime());
            if (z && (surface = this.y1) != null) {
                l8bVar.C(surface);
                this.B1 = true;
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
        Surface surface2 = this.y1;
        l8b l8bVar = this.f1;
        if (surface2 != surface) {
            this.y1 = surface;
            qme qmeVar = this.u1;
            kke kkeVar = this.i1;
            if (qmeVar == null) {
                kkeVar.f(surface);
            }
            boolean z = false;
            this.B1 = false;
            byte b = this.n;
            c07 c07Var = this.f0;
            if (c07Var != null) {
                if (this.u1 == null) {
                    g07 g07Var = this.m0;
                    g07Var.getClass();
                    if (O0(g07Var) && !this.q1) {
                        Surface N0 = N0(g07Var);
                        if (N0 != null) {
                            try {
                                c07Var.q(N0);
                            } catch (Throwable th) {
                                th.printStackTrace();
                                throw new IllegalArgumentException(th);
                            }
                        } else if (Build.VERSION.SDK_INT >= 35) {
                            c07Var.j();
                        } else {
                            dld.a();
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
                rme rmeVar = this.P1;
                if (rmeVar != null) {
                    l8bVar.E(rmeVar);
                }
            } else {
                this.P1 = null;
                qme qmeVar2 = this.u1;
                if (qmeVar2 != null) {
                    qmeVar2.m();
                }
            }
            if (b == 2) {
                qme qmeVar3 = this.u1;
                if (qmeVar3 != null) {
                    qmeVar3.r(z);
                } else {
                    kkeVar.c(z);
                }
            }
            R0();
        } else if (surface != null) {
            rme rmeVar2 = this.P1;
            if (rmeVar2 != null) {
                l8bVar.E(rmeVar2);
            }
            Surface surface3 = this.y1;
            if (surface3 != null && this.B1) {
                l8bVar.C(surface3);
            }
        }
    }

    @Override
    public final int U(te3 te3Var) {
        if (Build.VERSION.SDK_INT >= 34) {
            if ((this.I1 != null || this.R1) && te3Var.e < this.x && !P0(te3Var)) {
                return 32;
            }
            return 0;
        }
        return 0;
    }

    public final boolean U0(long j, long j2, boolean z, boolean z2) {
        int F;
        boolean z3;
        if (this.u1 != null && this.e1) {
            j2 -= -this.V1;
        }
        if (j >= -500000 || z || (F = F(j2)) == 0) {
            return false;
        }
        this.J1 = j2;
        if (this.i1.h != -9223372036854775807L) {
            z3 = true;
        } else {
            z3 = false;
        }
        PriorityQueue priorityQueue = this.o1;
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
        qe3 qe3Var = this.R0;
        if (z2) {
            int i3 = qe3Var.d + F;
            qe3Var.f += this.H1;
            qe3Var.d = i3 + i + i2;
        } else {
            qe3Var.j++;
            Y0(F + i, this.H1);
            this.R0.d += i2;
        }
        if (S()) {
            d0();
        }
        qme qmeVar = this.u1;
        if (qmeVar != null) {
            qmeVar.o(false);
        }
        return true;
    }

    @Override
    public final float V(float f, cx4 cx4Var, cx4[] cx4VarArr) {
        float f2;
        g07 g07Var;
        float f3 = -1.0f;
        for (cx4 cx4Var2 : cx4VarArr) {
            float f4 = cx4Var2.F;
            if (f4 != -1.0f) {
                f3 = Math.max(f3, f4);
            }
        }
        if (f3 == -1.0f && this.f0 != null) {
            ns4 ns4Var = this.k1;
            if (ns4Var.a() != -9223372036854775807L) {
                f3 = 1.0E9f / ((float) ns4Var.a());
            }
        }
        if (f3 == -1.0f) {
            f2 = -1.0f;
        } else {
            f2 = f3 * f;
        }
        if (this.I1 != null && (g07Var = this.m0) != null) {
            int i = cx4Var.A;
            int i2 = cx4Var.B;
            float f5 = -3.4028235E38f;
            if (g07Var.i) {
                float f6 = g07Var.l;
                if (f6 != -3.4028235E38f && g07Var.j == i && g07Var.k == i2) {
                    f5 = f6;
                } else {
                    f5 = 1024.0f;
                    if (!g07Var.g(i, i2, 1024.0d)) {
                        float f7 = 0.0f;
                        while (true) {
                            float f8 = f5 - f7;
                            if (Math.abs(f8) <= 5.0f) {
                                break;
                            }
                            float f9 = (f8 / 2.0f) + f7;
                            if (g07Var.g(i, i2, f9)) {
                                f7 = f9;
                            } else {
                                f5 = f9;
                            }
                        }
                        f5 = f7;
                    }
                    g07Var.l = f5;
                    g07Var.j = i;
                    g07Var.k = i2;
                }
            }
            if (f2 != -1.0f) {
                return Math.max(f2, f5);
            }
            return f5;
        }
        return f2;
    }

    public boolean V0(g07 g07Var) {
        if (Build.VERSION.SDK_INT >= 35 && g07Var.h) {
            return true;
        }
        return false;
    }

    @Override
    public final ArrayList W(cx4 cx4Var, boolean z) {
        boolean z2 = this.R1;
        Context context = this.d1;
        List L0 = L0(context, cx4Var, z, z2);
        HashMap hashMap = p07.a;
        ArrayList arrayList = new ArrayList(L0);
        Collections.sort(arrayList, new c21(new k07(context, cx4Var, (byte) 0), (byte) 7));
        return arrayList;
    }

    public boolean W0(g07 g07Var) {
        if (!this.R1 && !J0(g07Var.a)) {
            if (!g07Var.f || yv8.b(this.d1)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void X0(c07 c07Var, int i) {
        Trace.beginSection("skipVideoBuffer");
        c07Var.i(i);
        Trace.endSection();
        this.R0.f++;
    }

    public final void Y0(int i, int i2) {
        qe3 qe3Var = this.R0;
        qe3Var.h += i;
        int i3 = i + i2;
        qe3Var.g += i3;
        this.F1 += i3;
        int i4 = this.G1 + i3;
        this.G1 = i4;
        qe3Var.i = Math.max(i4, qe3Var.i);
        byte b = this.g1;
        if (b > 0 && this.F1 >= b) {
            Q0();
        }
    }

    @Override
    public final defpackage.dr Z(defpackage.g07 r25, defpackage.cx4 r26, android.media.MediaCrypto r27, float r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u07.Z(g07, cx4, android.media.MediaCrypto, float):dr");
    }

    public final void Z0(long j) {
        qe3 qe3Var = this.R0;
        qe3Var.k += j;
        qe3Var.l++;
        this.L1 += j;
        this.M1++;
    }

    @Override
    public final void a0(te3 te3Var) {
        ByteBuffer byteBuffer = te3Var.f;
        if (byteBuffer != null && byteBuffer.remaining() >= 7) {
            byte b = byteBuffer.get();
            short s = byteBuffer.getShort();
            short s2 = byteBuffer.getShort();
            byte b2 = byteBuffer.get();
            byte b3 = byteBuffer.get();
            boolean z = false;
            byteBuffer.position(0);
            if (b == -75 && s == 60 && s2 == 1 && b2 == 4 && (b3 == 0 || b3 == 1)) {
                if (this.s1) {
                    byte[] bArr = new byte[byteBuffer.remaining()];
                    byteBuffer.get(bArr);
                    byteBuffer.position(0);
                    c07 c07Var = this.f0;
                    c07Var.getClass();
                    Bundle bundle = new Bundle();
                    bundle.putByteArray("hdr10-plus-info", bArr);
                    c07Var.setParameters(bundle);
                }
            } else if (Build.VERSION.SDK_INT >= 37) {
                byte[] bArr2 = ap2.a;
                int remaining = byteBuffer.remaining();
                byte[] bArr3 = ap2.d;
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
                    this.t1 = z;
                    if (z) {
                        Bundle bundle2 = new Bundle();
                        bundle2.putByteArray("hdr-st2094-50-info", bArr4);
                        c07 c07Var2 = this.f0;
                        c07Var2.getClass();
                        c07Var2.setParameters(bundle2);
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
                                            this.Q1 = ((Integer) obj).intValue();
                                            c07 c07Var = this.f0;
                                            if (c07Var != null && Build.VERSION.SDK_INT >= 35) {
                                                Bundle bundle = new Bundle();
                                                bundle.putInt("importance", Math.max(0, -this.Q1));
                                                c07Var.setParameters(bundle);
                                                return;
                                            }
                                            return;
                                        case 17:
                                            Surface surface = this.y1;
                                            T0(null);
                                            obj.getClass();
                                            ((u07) obj).d(1, surface);
                                            return;
                                        case 18:
                                            if (this.I1 != null) {
                                                z = true;
                                            } else {
                                                z = false;
                                            }
                                            bda bdaVar = (bda) obj;
                                            this.I1 = bdaVar;
                                            if (bdaVar == null) {
                                                z2 = false;
                                            }
                                            if (z != z2) {
                                                G0(this.g0);
                                                return;
                                            }
                                            return;
                                        default:
                                            super.d(i, obj);
                                            return;
                                    }
                                }
                                obj.getClass();
                                w5b w5bVar = (w5b) obj;
                                if (w5bVar.a != 0 && w5bVar.b != 0) {
                                    this.A1 = w5bVar;
                                    qme qmeVar = this.u1;
                                    if (qmeVar != null) {
                                        Surface surface2 = this.y1;
                                        surface2.getClass();
                                        qmeVar.f(surface2, w5bVar);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            obj.getClass();
                            List list = (List) obj;
                            if (list.equals(jke.a)) {
                                qme qmeVar2 = this.u1;
                                if (qmeVar2 != null && qmeVar2.u()) {
                                    this.u1.d();
                                    return;
                                }
                                return;
                            }
                            this.x1 = list;
                            qme qmeVar3 = this.u1;
                            if (qmeVar3 != null) {
                                qmeVar3.p(list);
                                return;
                            }
                            return;
                        }
                        obj.getClass();
                        int intValue = ((Integer) obj).intValue();
                        this.D1 = intValue;
                        qme qmeVar4 = this.u1;
                        if (qmeVar4 != null) {
                            qmeVar4.l(intValue);
                            return;
                        }
                        pke pkeVar = this.i1.b;
                        if (pkeVar.i != intValue) {
                            pkeVar.i = intValue;
                            pkeVar.c(true);
                            return;
                        }
                        return;
                    }
                    obj.getClass();
                    int intValue2 = ((Integer) obj).intValue();
                    this.C1 = intValue2;
                    c07 c07Var2 = this.f0;
                    if (c07Var2 != null) {
                        c07Var2.p(intValue2);
                        return;
                    }
                    return;
                }
                obj.getClass();
                int intValue3 = ((Integer) obj).intValue();
                if (this.S1 != intValue3) {
                    this.S1 = intValue3;
                    if (this.R1) {
                        t0();
                        return;
                    }
                    return;
                }
                return;
            }
            obj.getClass();
            zje zjeVar = (zje) obj;
            this.U1 = zjeVar;
            qme qmeVar5 = this.u1;
            if (qmeVar5 != null) {
                qmeVar5.t(zjeVar);
                return;
            }
            return;
        }
        T0(obj);
    }

    @Override
    public final void f() {
        qme qmeVar = this.u1;
        if (qmeVar != null) {
            int i = this.w1;
            if (i != 0 && i != 1) {
                qmeVar.w();
                return;
            } else {
                this.w1 = 0;
                return;
            }
        }
        kke kkeVar = this.i1;
        if (kkeVar.e == 0) {
            kkeVar.e = 1;
        }
    }

    @Override
    public final boolean f0(cx4 cx4Var) {
        qme qmeVar = this.u1;
        if (qmeVar != null && !qmeVar.u()) {
            try {
                return this.u1.n(cx4Var);
            } catch (pme e) {
                throw this.e(e, cx4Var, false, 7000);
            }
        }
        return true;
    }

    @Override
    public final void g0(Exception exc) {
        rmf.e("MediaCodecVideoRenderer", "Video codec error", exc);
        l8b l8bVar = this.f1;
        Handler handler = (Handler) l8bVar.b;
        if (handler != null) {
            handler.post(new mge(l8bVar, exc, (byte) 18));
        }
    }

    @Override
    public final void h0(long j, long j2, String str) {
        String str2;
        boolean z;
        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr;
        l8b l8bVar = this.f1;
        Handler handler = (Handler) l8bVar.b;
        if (handler != null) {
            str2 = str;
            handler.post(new e60(l8bVar, str2, j, j2, (byte) 17));
        } else {
            str2 = str;
        }
        this.q1 = J0(str2);
        g07 g07Var = this.m0;
        g07Var.getClass();
        boolean z2 = false;
        if (Build.VERSION.SDK_INT >= 29 && "video/x-vnd.on2.vp9".equals(g07Var.b)) {
            MediaCodecInfo.CodecCapabilities codecCapabilities = g07Var.d;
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
        this.s1 = z;
        if (Build.VERSION.SDK_INT < 37) {
            g07 g07Var2 = this.m0;
            g07Var2.getClass();
            if (g07Var2.b.equals("video/av01")) {
                z2 = true;
            }
        }
        this.r1 = z2;
        R0();
    }

    @Override
    public final String i() {
        return "MediaCodecVideoRenderer";
    }

    @Override
    public final void i0(yo2 yo2Var) {
        l8b l8bVar = this.f1;
        Handler handler = (Handler) l8bVar.b;
        if (handler != null) {
            handler.post(new mge(l8bVar, yo2Var, (byte) 16));
        }
    }

    @Override
    public final void j0(String str) {
        l8b l8bVar = this.f1;
        Handler handler = (Handler) l8bVar.b;
        if (handler != null) {
            handler.post(new mge(l8bVar, str, (byte) 19));
        }
    }

    @Override
    public final xe3 k0(ti4 ti4Var) {
        xe3 k0 = super.k0(ti4Var);
        this.t1 = false;
        cx4 cx4Var = (cx4) ti4Var.c;
        cx4Var.getClass();
        l8b l8bVar = this.f1;
        Handler handler = (Handler) l8bVar.b;
        if (handler != null) {
            handler.post(new yle(l8bVar, cx4Var, k0, (byte) 1));
        }
        lke lkeVar = this.n1;
        if (lkeVar != null) {
            lkeVar.b();
        }
        return k0;
    }

    @Override
    public final boolean l() {
        if (this.N0) {
            qme qmeVar = this.u1;
            if (qmeVar == null || qmeVar.c()) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void l0(cx4 cx4Var, MediaFormat mediaFormat) {
        int integer;
        int i;
        c07 c07Var = this.f0;
        if (c07Var != null) {
            c07Var.p(this.C1);
        }
        if (this.R1) {
            i = cx4Var.A;
            integer = cx4Var.B;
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
        float f = cx4Var.I;
        int i2 = cx4Var.G;
        if (i2 == 90 || i2 == 270) {
            f = 1.0f / f;
            int i3 = integer;
            integer = i;
            i = i3;
        }
        this.O1 = new rme(f, i, integer);
        qme qmeVar = this.u1;
        if (qmeVar != null && this.W1) {
            if (i > 0 && integer > 0) {
                bx4 a = cx4Var.a();
                a.z = i;
                a.A = integer;
                a.H = f;
                cx4 cx4Var2 = new cx4(a);
                int i4 = this.w1;
                List list = this.x1;
                if (list == null) {
                    vv4 vv4Var = t06.b;
                    list = tq9.e;
                }
                qmeVar.v(i4, this.S0.b, cx4Var2, list);
                this.w1 = 2;
            } else {
                return;
            }
        } else {
            float f2 = cx4Var.F;
            ns4 ns4Var = this.k1;
            ns4Var.f = f2;
            ns4Var.a.c();
            ns4Var.b.c();
            ns4Var.c = false;
            ns4Var.d = -9223372036854775807L;
            ns4Var.e = 0;
            ns4Var.c();
        }
        this.W1 = false;
    }

    @Override
    public final boolean m() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u07.m():boolean");
    }

    @Override
    public final void n0(long j) {
        super.n0(j);
        if (!this.R1) {
            this.H1--;
        }
    }

    @Override
    public final void o0() {
        qme qmeVar = this.u1;
        if (qmeVar != null) {
            qmeVar.b();
            long j = this.V1;
            if (j == -9223372036854775807L) {
                j = this.S0.b;
                this.V1 = j;
            }
            this.u1.k(-j);
        } else {
            this.i1.e(2);
        }
        this.W1 = true;
        R0();
    }

    @Override
    public final void p() {
        l8b l8bVar = this.f1;
        this.P1 = null;
        R0();
        this.B1 = false;
        this.T1 = null;
        this.K1 = B0();
        try {
            super.p();
        } finally {
            l8bVar.r(this.R0);
            l8bVar.E(rme.d);
        }
    }

    @Override
    public final void p0(te3 te3Var) {
        ByteBuffer byteBuffer;
        int i;
        int i2;
        ByteBuffer byteBuffer2;
        boolean z;
        lq2 lq2Var;
        g07 g07Var = this.m0;
        g07Var.getClass();
        String str = g07Var.b;
        if (str.equals("video/av01") && (byteBuffer2 = te3Var.c) != null) {
            cx4 cx4Var = this.g0;
            if (cx4Var != null && (lq2Var = cx4Var.L) != null && lq2Var.e > 8) {
                z = true;
            } else {
                z = false;
            }
            if (this.t1 && !byteBuffer2.isReadOnly()) {
                g11.b(byteBuffer2, false);
            } else if (z && this.r1 && !byteBuffer2.isReadOnly()) {
                g11.b(byteBuffer2, true);
            }
            sl2 sl2Var = this.l1;
            if (sl2Var != null && te3Var.isKeyFrame()) {
                int position = byteBuffer2.position();
                int limit = byteBuffer2.limit();
                byteBuffer2.limit(Math.min(limit, position + 500));
                ByteBuffer byteBuffer3 = (ByteBuffer) sl2Var.b;
                byteBuffer3.clear();
                byteBuffer3.put(byteBuffer2);
                byteBuffer3.flip();
                byteBuffer2.position(position);
                byteBuffer2.limit(limit);
            }
        } else if (str.equals("video/hevc") && (byteBuffer = te3Var.c) != null && this.t1 && !byteBuffer.isReadOnly()) {
            ByteBuffer byteBuffer4 = te3Var.c;
            int position2 = byteBuffer4.position();
            int limit2 = byteBuffer4.limit();
            if (limit2 - position2 >= 4) {
                while (position2 < limit2) {
                    int a = mwg.a(byteBuffer4, position2, limit2);
                    if (a == limit2 || (i = a + 3) >= limit2 || ((i2 = (byteBuffer4.get(i) & 126) >> 1) >= 0 && i2 <= 31)) {
                        break;
                    }
                    if (i2 == 39) {
                        int i3 = a + 5;
                        i = mwg.a(byteBuffer4, i3, limit2);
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
        this.X1 = 0;
        int U = U(te3Var);
        if ((Build.VERSION.SDK_INT < 34 || (U & 32) == 0) && !this.R1) {
            this.H1++;
        }
    }

    @Override
    public final void r(boolean z, boolean z2) {
        boolean z3;
        qme qmeVar;
        this.R0 = new Object();
        as9 as9Var = this.d;
        as9Var.getClass();
        boolean z4 = as9Var.b;
        if (z4 && this.S1 == 0) {
            z3 = false;
        } else {
            z3 = true;
        }
        i4h.q(z3);
        if (this.R1 != z4) {
            this.R1 = z4;
            t0();
        }
        qe3 qe3Var = this.R0;
        l8b l8bVar = this.f1;
        Handler handler = (Handler) l8bVar.b;
        if (handler != null) {
            handler.post(new cme(l8bVar, qe3Var, (byte) 0));
        }
        boolean z5 = this.v1;
        kke kkeVar = this.i1;
        if (!z5) {
            if (this.x1 != null && this.u1 == null) {
                dt3 dt3Var = new dt3(this.d1, kkeVar);
                dt3Var.a = true;
                long j = this.m1;
                long j2 = -9223372036854775807L;
                if (j != -9223372036854775807L) {
                    j2 = -j;
                }
                dt3Var.c = j2;
                y0c y0cVar = this.h;
                y0cVar.getClass();
                dt3Var.g = y0cVar;
                i4h.q(!dt3Var.b);
                if (((ax7) dt3Var.f) == null) {
                    dt3Var.f = new ax7();
                }
                tw8 tw8Var = new tw8(dt3Var);
                dt3Var.b = true;
                if (1 >= tw8Var.z) {
                    tw8Var.z = 1;
                }
                SparseArray sparseArray = tw8Var.c;
                if (ghe.l(sparseArray, 0)) {
                    qmeVar = (qme) sparseArray.get(0);
                } else {
                    qw8 qw8Var = new qw8(tw8Var, tw8Var.a);
                    tw8Var.h.add(qw8Var);
                    sparseArray.put(0, qw8Var);
                    qmeVar = qw8Var;
                }
                this.u1 = qmeVar;
            }
            this.v1 = true;
        }
        qme qmeVar2 = this.u1;
        if (qmeVar2 != null) {
            qmeVar2.j(new bl3(this, (byte) 20));
            zje zjeVar = this.U1;
            if (zjeVar != null) {
                this.u1.t(zjeVar);
            }
            if (this.y1 != null && !this.A1.equals(w5b.c)) {
                this.u1.f(this.y1, this.A1);
            }
            this.u1.l(this.D1);
            this.u1.e(this.d0);
            List list = this.x1;
            if (list != null) {
                this.u1.p(list);
            }
            this.w1 = !z2 ? 1 : 0;
            this.V0 = true;
            return;
        }
        y0c y0cVar2 = this.h;
        y0cVar2.getClass();
        kkeVar.k = y0cVar2;
        kkeVar.e(!z2 ? 1 : 0);
    }

    @Override
    public final boolean r0(long j, long j2, c07 c07Var, ByteBuffer byteBuffer, int i, int i2, int i3, long j3, boolean z, boolean z2, cx4 cx4Var) {
        boolean z3;
        ns4 ns4Var;
        c07Var.getClass();
        long j4 = j3 - this.S0.c;
        if (this.i1.h != -9223372036854775807L) {
            z3 = true;
        } else {
            z3 = false;
        }
        int i4 = 0;
        int i5 = 0;
        while (true) {
            PriorityQueue priorityQueue = this.o1;
            Long l = (Long) priorityQueue.peek();
            ns4Var = this.k1;
            if (l == null || l.longValue() >= j3) {
                break;
            }
            priorityQueue.poll();
            ns4Var.b(1000 * l.longValue());
            if (l.longValue() >= this.x && !z3) {
                i4++;
            } else {
                i5++;
            }
        }
        Y0(i4, 0);
        this.R0.d += i5;
        ns4Var.b(j3 * 1000);
        qme qmeVar = this.u1;
        if (qmeVar != null) {
            if (z && !z2) {
                X0(c07Var, i);
                return true;
            }
            return qmeVar.g(j3, new r07(this, c07Var, i, j4));
        }
        int a = this.i1.a(j3, j, j2, this.S0.b, z, z2, ns4Var.a(), ns4Var.h, this.j1);
        i11 i11Var = this.j1;
        lke lkeVar = this.n1;
        if (lkeVar != null && a != 5 && a != 4) {
            lkeVar.a(j3, i11Var.a);
        }
        if (a != 0) {
            if (a != 1) {
                if (a != 2) {
                    if (a != 3) {
                        if (a != 4 && a != 5) {
                            dld.b(String.valueOf(a));
                            return false;
                        }
                        return false;
                    }
                    X0(c07Var, i);
                    Z0(i11Var.a);
                    return true;
                }
                Trace.beginSection("dropVideoBuffer");
                c07Var.i(i);
                Trace.endSection();
                Y0(0, 1);
                Z0(i11Var.a);
                return true;
            }
            long j5 = i11Var.b;
            long j6 = i11Var.a;
            if (j5 == this.N1) {
                X0(c07Var, i);
            } else {
                zje zjeVar = this.U1;
                if (zjeVar != null) {
                    zjeVar.a(j4, j5, cx4Var, this.h0);
                }
                S0(c07Var, i, j5);
            }
            Z0(j6);
            this.N1 = j5;
            return true;
        }
        this.h.getClass();
        long nanoTime = System.nanoTime();
        zje zjeVar2 = this.U1;
        if (zjeVar2 != null) {
            zjeVar2.a(j4, nanoTime, cx4Var, this.h0);
        }
        S0(c07Var, i, nanoTime);
        Z0(i11Var.a);
        return true;
    }

    @Override
    public final void s(long j, boolean z, boolean z2) {
        qme qmeVar = this.u1;
        if (qmeVar != null && !z) {
            qmeVar.o(true);
        }
        if (z2) {
            this.J1 = j;
        }
        super.s(j, z, z2);
        qme qmeVar2 = this.u1;
        kke kkeVar = this.i1;
        if (qmeVar2 == null) {
            kkeVar.b.b();
            kkeVar.f = -9223372036854775807L;
            kkeVar.e = Math.min(kkeVar.e, 1);
            kkeVar.h = -9223372036854775807L;
            kkeVar.m = false;
        }
        lke lkeVar = this.n1;
        if (lkeVar != null) {
            lkeVar.b();
        }
        if (z) {
            qme qmeVar3 = this.u1;
            if (qmeVar3 != null) {
                qmeVar3.r(false);
            } else {
                kkeVar.c(false);
            }
        }
        R0();
        this.G1 = 0;
    }

    @Override
    public final void t() {
        qme qmeVar = this.u1;
        if (qmeVar != null && this.e1) {
            qmeVar.release();
        }
    }

    @Override
    public final void u0() {
        qme qmeVar = this.u1;
        if (qmeVar != null) {
            qmeVar.b();
        } else {
            long j = this.S0.h;
        }
    }

    @Override
    public final void v() {
        try {
            this.A0 = false;
            v0();
            t0();
            sw2.D(this.a0, null);
            this.a0 = null;
        } finally {
            this.v1 = false;
            this.V1 = -9223372036854775807L;
            this.t1 = false;
            yv8 yv8Var = this.z1;
            if (yv8Var != null) {
                yv8Var.release();
                this.z1 = null;
            }
        }
    }

    @Override
    public final void w() {
        this.F1 = 0;
        this.h.getClass();
        this.E1 = SystemClock.elapsedRealtime();
        this.L1 = 0L;
        this.M1 = 0;
        qme qmeVar = this.u1;
        if (qmeVar != null) {
            qmeVar.i();
        } else {
            this.i1.d();
        }
    }

    @Override
    public final void w0() {
        super.w0();
        this.o1.clear();
        this.H1 = 0;
        this.X1 = 0;
        this.K1 = false;
        sl2 sl2Var = this.l1;
        if (sl2Var != null) {
            sl2Var.c = null;
            ByteBuffer byteBuffer = (ByteBuffer) sl2Var.b;
            byteBuffer.position(byteBuffer.limit());
        }
    }

    @Override
    public final void x() {
        Q0();
        int i = this.M1;
        if (i != 0) {
            long j = this.L1;
            l8b l8bVar = this.f1;
            Handler handler = (Handler) l8bVar.b;
            if (handler != null) {
                handler.post(new bme(l8bVar, j, i));
            }
            this.L1 = 0L;
            this.M1 = 0;
        }
        qme qmeVar = this.u1;
        if (qmeVar != null) {
            qmeVar.h();
        } else {
            kke kkeVar = this.i1;
            kkeVar.d = false;
            kkeVar.h = -9223372036854775807L;
            pke pkeVar = kkeVar.b;
            pkeVar.d = false;
            mke mkeVar = pkeVar.c;
            if (mkeVar != null) {
                mkeVar.b();
            }
            pkeVar.a();
        }
        lke lkeVar = this.n1;
        if (lkeVar != null) {
            lkeVar.b();
        }
    }

    @Override
    public final void y(cx4[] cx4VarArr, long j, long j2, xc7 xc7Var) {
        super.y(cx4VarArr, j, j2, xc7Var);
        lke lkeVar = this.n1;
        if (lkeVar != null) {
            lkeVar.b();
        }
    }
}
