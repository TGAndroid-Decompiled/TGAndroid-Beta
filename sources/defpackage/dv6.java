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
public class dv6 extends su6 {
    public static final int[] Y1 = {1920, 1600, 1440, 1280, 960, 854, 640, 540, 480};
    public static boolean Z1;
    public static boolean a2;
    public pwa A1;
    public boolean B1;
    public int C1;
    public int D1;
    public long E1;
    public int F1;
    public int G1;
    public int H1;
    public e5a I1;
    public long J1;
    public boolean K1;
    public long L1;
    public int M1;
    public long N1;
    public ahf O1;
    public ahf P1;
    public int Q1;
    public boolean R1;
    public int S1;
    public cv6 T1;
    public gef U1;
    public long V1;
    public boolean W1;
    public int X1;
    public final Context d1;
    public final boolean e1;
    public final uk9 f1;
    public final byte g1;
    public final boolean h1;
    public final ref i1;
    public final h01 j1;
    public final so4 k1;
    public final gj2 l1;
    public final long m1;
    public final sef n1;
    public final PriorityQueue o1;
    public qe0 p1;
    public boolean q1;
    public boolean r1;
    public boolean s1;
    public boolean t1;
    public zgf u1;
    public boolean v1;
    public int w1;
    public List x1;
    public Surface y1;
    public gp8 z1;

    public dv6(defpackage.bv6 r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dv6.<init>(bv6):void");
    }

    public static boolean J0(java.lang.String r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dv6.J0(java.lang.String):boolean");
    }

    public static int K0(defpackage.pu6 r11, defpackage.et4 r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dv6.K0(pu6, et4):int");
    }

    public static List L0(Context context, et4 et4Var, boolean z, boolean z2) {
        List e;
        String str = et4Var.t;
        if (str == null) {
            yr4 yr4Var = fv5.b;
            return gj9.e;
        }
        if (Build.VERSION.SDK_INT >= 26 && "video/dolby-vision".equals(str) && !ix5.b(context)) {
            String c = yu6.c(et4Var);
            if (c == null) {
                yr4 yr4Var2 = fv5.b;
                e = gj9.e;
            } else {
                e = yu6.e(c, z, z2);
            }
            if (!e.isEmpty()) {
                return e;
            }
        }
        return yu6.g(et4Var, z, z2);
    }

    public static int M0(pu6 pu6Var, et4 et4Var) {
        int i = et4Var.u;
        List list = et4Var.w;
        if (i != -1) {
            int size = list.size();
            int i2 = 0;
            for (int i3 = 0; i3 < size; i3++) {
                i2 += ((byte[]) list.get(i3)).length;
            }
            return et4Var.u + i2;
        }
        return K0(pu6Var, et4Var);
    }

    @Override
    public final boolean A0(defpackage.xb3 r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dv6.A0(xb3):boolean");
    }

    @Override
    public final void B(long j, long j2) {
        zgf zgfVar = this.u1;
        if (zgfVar != null) {
            try {
                zgfVar.q(j, j2);
            } catch (ygf e) {
                throw e(e, e.a, false, 7001);
            }
        }
        super.B(j, j2);
    }

    @Override
    public final boolean B0() {
        boolean z;
        if (this.H0) {
            et4 et4Var = this.g0;
            long j = this.L;
            if (j != -9223372036854775807L) {
                if (this.X0 + 1 + j <= Long.MAX_VALUE - (this.S0.c + j)) {
                    z = false;
                    if (this.I1 != null || this.K1 || this.R1 || ((et4Var != null && et4Var.v > 0) || z || this.S0.h != -9223372036854775807L)) {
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
    public final boolean C0(pu6 pu6Var) {
        return O0(pu6Var);
    }

    @Override
    public final boolean D0() {
        pu6 pu6Var = this.m0;
        if (this.u1 != null && pu6Var != null) {
            String str = pu6Var.a;
            if (str.equals("c2.mtk.avc.decoder") || str.equals("c2.mtk.hevc.decoder") || str.equals("c2.mtk.vp9.decoder")) {
                return true;
            }
        }
        return super.D0();
    }

    @Override
    public final void E(float f, float f2) {
        super.E(f, f2);
        zgf zgfVar = this.u1;
        if (zgfVar != null) {
            zgfVar.e(f);
        } else {
            this.i1.g(f);
        }
        sef sefVar = this.n1;
        if (sefVar != null) {
            sefVar.c(f);
        }
    }

    @Override
    public final int F0(et4 et4Var) {
        boolean z;
        boolean z2;
        int i;
        int i2;
        int i3;
        int i4;
        int i5 = 0;
        if (!xn7.m(et4Var.t)) {
            return y69.b(0, 0, 0, 0);
        }
        if (et4Var.x != null) {
            z = true;
        } else {
            z = false;
        }
        Context context = this.d1;
        List L0 = L0(context, et4Var, z, false);
        if (z && L0.isEmpty()) {
            L0 = L0(context, et4Var, false, false);
        }
        if (L0.isEmpty()) {
            return y69.b(1, 0, 0, 0);
        }
        int i6 = et4Var.X;
        if (i6 != 0 && i6 != 2) {
            return y69.b(2, 0, 0, 0);
        }
        pu6 pu6Var = (pu6) L0.get(0);
        boolean e = pu6Var.e(context, et4Var);
        if (!e) {
            for (int i7 = 1; i7 < L0.size(); i7++) {
                pu6 pu6Var2 = (pu6) L0.get(i7);
                if (pu6Var2.e(context, et4Var)) {
                    z2 = false;
                    e = true;
                    pu6Var = pu6Var2;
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
        if (pu6Var.f(et4Var)) {
            i2 = 16;
        } else {
            i2 = 8;
        }
        if (pu6Var.g) {
            i3 = 64;
        } else {
            i3 = 0;
        }
        if (z2) {
            i4 = 128;
        } else {
            i4 = 0;
        }
        if (Build.VERSION.SDK_INT >= 26 && "video/dolby-vision".equals(et4Var.t) && !ix5.b(context)) {
            i4 = 256;
        }
        if (e) {
            List L02 = L0(context, et4Var, z, true);
            if (!L02.isEmpty()) {
                HashMap hashMap = yu6.a;
                ArrayList arrayList = new ArrayList(L02);
                Collections.sort(arrayList, new b11(new tu6(context, et4Var, (byte) 0), (byte) 7));
                pu6 pu6Var3 = (pu6) arrayList.get(0);
                if (pu6Var3.e(context, et4Var) && pu6Var3.f(et4Var)) {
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
    public final bc3 M(pu6 pu6Var, et4 et4Var, et4 et4Var2, boolean z) {
        byte b;
        int i;
        bc3 b2 = pu6Var.b(et4Var, et4Var2);
        float f = et4Var.F;
        float f2 = et4Var2.F;
        int i2 = b2.e;
        qe0 qe0Var = this.p1;
        qe0Var.getClass();
        if (et4Var2.A > qe0Var.a || et4Var2.B > qe0Var.b) {
            i2 |= 256;
        }
        if (M0(pu6Var, et4Var2) > qe0Var.c) {
            i2 |= 64;
        }
        if (this.D1 != Integer.MIN_VALUE && (i = Build.VERSION.SDK_INT) < 31 && ((i != 30 || Build.MODEL.startsWith("MiTV")) && f != -1.0f && f2 != -1.0f && (!pu6Var.f || !z))) {
            float max = Math.max(f2, f) / Math.min(f2, f);
            if (Math.abs(max - Math.round(max)) > 0.01f) {
                i2 |= 65536;
            }
        }
        int i3 = i2;
        String str = pu6Var.a;
        if (i3 != 0) {
            b = 0;
        } else {
            b = b2.d;
        }
        return new bc3(str, et4Var, et4Var2, b, i3);
    }

    @Override
    public final ou6 N(IllegalStateException illegalStateException, pu6 pu6Var) {
        Surface surface = this.y1;
        ou6 ou6Var = new ou6(illegalStateException, pu6Var);
        System.identityHashCode(surface);
        if (surface != null) {
            surface.isValid();
        }
        return ou6Var;
    }

    public final android.view.Surface N0(defpackage.pu6 r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dv6.N0(pu6):android.view.Surface");
    }

    public final boolean O0(pu6 pu6Var) {
        if (this.u1 == null) {
            Surface surface = this.y1;
            if ((surface == null || !surface.isValid()) && !V0(pu6Var) && !W0(pu6Var)) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final boolean P0(xb3 xb3Var) {
        if (!k() && !xb3Var.isLastSample()) {
            long j = this.L;
            if (j != -9223372036854775807L && j - (xb3Var.e - this.S0.c) > 100000) {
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
            uk9 uk9Var = this.f1;
            Handler handler = (Handler) uk9Var.b;
            if (handler != null) {
                handler.post(new jgf(uk9Var, i, j));
            }
            this.F1 = 0;
            this.E1 = elapsedRealtime;
        }
    }

    public final void R0() {
        lu6 lu6Var;
        if (this.R1 && (lu6Var = this.f0) != null) {
            this.T1 = new cv6(this, lu6Var);
            if (Build.VERSION.SDK_INT >= 33) {
                Bundle bundle = new Bundle();
                bundle.putInt("tunnel-peek", 1);
                lu6Var.setParameters(bundle);
            }
        }
    }

    public final void S0(lu6 lu6Var, int i, long j) {
        Surface surface;
        Trace.beginSection("releaseOutputBuffer");
        lu6Var.i(i, j);
        Trace.endSection();
        this.R0.e++;
        boolean z = false;
        this.G1 = 0;
        if (this.u1 == null) {
            ahf ahfVar = this.O1;
            boolean equals = ahfVar.equals(ahf.d);
            uk9 uk9Var = this.f1;
            if (!equals && !ahfVar.equals(this.P1)) {
                this.P1 = ahfVar;
                uk9Var.N0(ahfVar);
            }
            ref refVar = this.i1;
            if (refVar.e != 3) {
                z = true;
            }
            refVar.e = 3;
            refVar.k.getClass();
            refVar.g = lbf.X(SystemClock.elapsedRealtime());
            if (z && (surface = this.y1) != null) {
                uk9Var.M0(surface);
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
        uk9 uk9Var = this.f1;
        if (surface2 != surface) {
            this.y1 = surface;
            zgf zgfVar = this.u1;
            ref refVar = this.i1;
            if (zgfVar == null) {
                refVar.f(surface);
            }
            boolean z = false;
            this.B1 = false;
            byte b = this.n;
            lu6 lu6Var = this.f0;
            if (lu6Var != null) {
                if (this.u1 == null) {
                    pu6 pu6Var = this.m0;
                    pu6Var.getClass();
                    if (O0(pu6Var) && !this.q1) {
                        Surface N0 = N0(pu6Var);
                        if (N0 != null) {
                            try {
                                lu6Var.n(N0);
                            } catch (Throwable th) {
                                th.printStackTrace();
                                throw new IllegalArgumentException(th);
                            }
                        } else if (Build.VERSION.SDK_INT >= 35) {
                            lu6Var.g();
                        } else {
                            rfe.a();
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
                ahf ahfVar = this.P1;
                if (ahfVar != null) {
                    uk9Var.N0(ahfVar);
                }
            } else {
                this.P1 = null;
                zgf zgfVar2 = this.u1;
                if (zgfVar2 != null) {
                    zgfVar2.m();
                }
            }
            if (b == 2) {
                zgf zgfVar3 = this.u1;
                if (zgfVar3 != null) {
                    zgfVar3.r(z);
                } else {
                    refVar.c(z);
                }
            }
            R0();
        } else if (surface != null) {
            ahf ahfVar2 = this.P1;
            if (ahfVar2 != null) {
                uk9Var.N0(ahfVar2);
            }
            Surface surface3 = this.y1;
            if (surface3 != null && this.B1) {
                uk9Var.M0(surface3);
            }
        }
    }

    @Override
    public final int U(xb3 xb3Var) {
        if (Build.VERSION.SDK_INT >= 34) {
            if ((this.I1 != null || this.R1) && xb3Var.e < this.x && !P0(xb3Var)) {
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
        ub3 ub3Var = this.R0;
        if (z2) {
            int i3 = ub3Var.d + F;
            ub3Var.f += this.H1;
            ub3Var.d = i3 + i + i2;
        } else {
            ub3Var.j++;
            Y0(F + i, this.H1);
            this.R0.d += i2;
        }
        if (S()) {
            d0();
        }
        zgf zgfVar = this.u1;
        if (zgfVar != null) {
            zgfVar.o(false);
        }
        return true;
    }

    @Override
    public final float V(float f, et4 et4Var, et4[] et4VarArr) {
        float f2;
        pu6 pu6Var;
        float f3 = -1.0f;
        for (et4 et4Var2 : et4VarArr) {
            float f4 = et4Var2.F;
            if (f4 != -1.0f) {
                f3 = Math.max(f3, f4);
            }
        }
        if (f3 == -1.0f && this.f0 != null) {
            so4 so4Var = this.k1;
            if (so4Var.a() != -9223372036854775807L) {
                f3 = 1.0E9f / ((float) so4Var.a());
            }
        }
        if (f3 == -1.0f) {
            f2 = -1.0f;
        } else {
            f2 = f3 * f;
        }
        if (this.I1 != null && (pu6Var = this.m0) != null) {
            int i = et4Var.A;
            int i2 = et4Var.B;
            float f5 = -3.4028235E38f;
            if (pu6Var.i) {
                float f6 = pu6Var.l;
                if (f6 != -3.4028235E38f && pu6Var.j == i && pu6Var.k == i2) {
                    f5 = f6;
                } else {
                    f5 = 1024.0f;
                    if (!pu6Var.g(i, i2, 1024.0d)) {
                        float f7 = 0.0f;
                        while (true) {
                            float f8 = f5 - f7;
                            if (Math.abs(f8) <= 5.0f) {
                                break;
                            }
                            float f9 = (f8 / 2.0f) + f7;
                            if (pu6Var.g(i, i2, f9)) {
                                f7 = f9;
                            } else {
                                f5 = f9;
                            }
                        }
                        f5 = f7;
                    }
                    pu6Var.l = f5;
                    pu6Var.j = i;
                    pu6Var.k = i2;
                }
            }
            if (f2 != -1.0f) {
                return Math.max(f2, f5);
            }
            return f5;
        }
        return f2;
    }

    public boolean V0(pu6 pu6Var) {
        if (Build.VERSION.SDK_INT >= 35 && pu6Var.h) {
            return true;
        }
        return false;
    }

    @Override
    public final ArrayList W(et4 et4Var, boolean z) {
        boolean z2 = this.R1;
        Context context = this.d1;
        List L0 = L0(context, et4Var, z, z2);
        HashMap hashMap = yu6.a;
        ArrayList arrayList = new ArrayList(L0);
        Collections.sort(arrayList, new b11(new tu6(context, et4Var, (byte) 0), (byte) 7));
        return arrayList;
    }

    public boolean W0(pu6 pu6Var) {
        if (!this.R1 && !J0(pu6Var.a)) {
            if (!pu6Var.f || gp8.b(this.d1)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void X0(lu6 lu6Var, int i) {
        Trace.beginSection("skipVideoBuffer");
        lu6Var.f(i);
        Trace.endSection();
        this.R0.f++;
    }

    public final void Y0(int i, int i2) {
        ub3 ub3Var = this.R0;
        ub3Var.h += i;
        int i3 = i + i2;
        ub3Var.g += i3;
        this.F1 += i3;
        int i4 = this.G1 + i3;
        this.G1 = i4;
        ub3Var.i = Math.max(i4, ub3Var.i);
        byte b = this.g1;
        if (b > 0 && this.F1 >= b) {
            Q0();
        }
    }

    @Override
    public final defpackage.qq Z(defpackage.pu6 r25, defpackage.et4 r26, android.media.MediaCrypto r27, float r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dv6.Z(pu6, et4, android.media.MediaCrypto, float):qq");
    }

    public final void Z0(long j) {
        ub3 ub3Var = this.R0;
        ub3Var.k += j;
        ub3Var.l++;
        this.L1 += j;
        this.M1++;
    }

    @Override
    public final void a0(xb3 xb3Var) {
        ByteBuffer byteBuffer = xb3Var.f;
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
                    lu6 lu6Var = this.f0;
                    lu6Var.getClass();
                    Bundle bundle = new Bundle();
                    bundle.putByteArray("hdr10-plus-info", bArr);
                    lu6Var.setParameters(bundle);
                }
            } else if (Build.VERSION.SDK_INT >= 37) {
                byte[] bArr2 = mm2.a;
                int remaining = byteBuffer.remaining();
                byte[] bArr3 = mm2.d;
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
                        lu6 lu6Var2 = this.f0;
                        lu6Var2.getClass();
                        lu6Var2.setParameters(bundle2);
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
                                            lu6 lu6Var = this.f0;
                                            if (lu6Var != null && Build.VERSION.SDK_INT >= 35) {
                                                Bundle bundle = new Bundle();
                                                bundle.putInt("importance", Math.max(0, -this.Q1));
                                                lu6Var.setParameters(bundle);
                                                return;
                                            }
                                            return;
                                        case 17:
                                            Surface surface = this.y1;
                                            T0(null);
                                            obj.getClass();
                                            ((dv6) obj).d(1, surface);
                                            return;
                                        case 18:
                                            if (this.I1 != null) {
                                                z = true;
                                            } else {
                                                z = false;
                                            }
                                            e5a e5aVar = (e5a) obj;
                                            this.I1 = e5aVar;
                                            if (e5aVar == null) {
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
                                pwa pwaVar = (pwa) obj;
                                if (pwaVar.a != 0 && pwaVar.b != 0) {
                                    this.A1 = pwaVar;
                                    zgf zgfVar = this.u1;
                                    if (zgfVar != null) {
                                        Surface surface2 = this.y1;
                                        surface2.getClass();
                                        zgfVar.f(surface2, pwaVar);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            obj.getClass();
                            List list = (List) obj;
                            if (list.equals(qef.a)) {
                                zgf zgfVar2 = this.u1;
                                if (zgfVar2 != null && zgfVar2.u()) {
                                    this.u1.d();
                                    return;
                                }
                                return;
                            }
                            this.x1 = list;
                            zgf zgfVar3 = this.u1;
                            if (zgfVar3 != null) {
                                zgfVar3.p(list);
                                return;
                            }
                            return;
                        }
                        obj.getClass();
                        int intValue = ((Integer) obj).intValue();
                        this.D1 = intValue;
                        zgf zgfVar4 = this.u1;
                        if (zgfVar4 != null) {
                            zgfVar4.l(intValue);
                            return;
                        }
                        wef wefVar = this.i1.b;
                        if (wefVar.i != intValue) {
                            wefVar.i = intValue;
                            wefVar.c(true);
                            return;
                        }
                        return;
                    }
                    obj.getClass();
                    int intValue2 = ((Integer) obj).intValue();
                    this.C1 = intValue2;
                    lu6 lu6Var2 = this.f0;
                    if (lu6Var2 != null) {
                        lu6Var2.m(intValue2);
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
            gef gefVar = (gef) obj;
            this.U1 = gefVar;
            zgf zgfVar5 = this.u1;
            if (zgfVar5 != null) {
                zgfVar5.t(gefVar);
                return;
            }
            return;
        }
        T0(obj);
    }

    @Override
    public final void f() {
        zgf zgfVar = this.u1;
        if (zgfVar != null) {
            int i = this.w1;
            if (i != 0 && i != 1) {
                zgfVar.w();
                return;
            } else {
                this.w1 = 0;
                return;
            }
        }
        ref refVar = this.i1;
        if (refVar.e == 0) {
            refVar.e = 1;
        }
    }

    @Override
    public final boolean f0(et4 et4Var) {
        zgf zgfVar = this.u1;
        if (zgfVar != null && !zgfVar.u()) {
            try {
                return this.u1.n(et4Var);
            } catch (ygf e) {
                throw this.e(e, et4Var, false, 7000);
            }
        }
        return true;
    }

    @Override
    public final void g0(Exception exc) {
        tgg.e("MediaCodecVideoRenderer", "Video codec error", exc);
        uk9 uk9Var = this.f1;
        Handler handler = (Handler) uk9Var.b;
        if (handler != null) {
            handler.post(new jaf(uk9Var, exc, (byte) 22));
        }
    }

    @Override
    public final void h0(long j, long j2, String str) {
        String str2;
        boolean z;
        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr;
        uk9 uk9Var = this.f1;
        Handler handler = (Handler) uk9Var.b;
        if (handler != null) {
            str2 = str;
            handler.post(new p50(uk9Var, str2, j, j2, (byte) 18));
        } else {
            str2 = str;
        }
        this.q1 = J0(str2);
        pu6 pu6Var = this.m0;
        pu6Var.getClass();
        boolean z2 = false;
        if (Build.VERSION.SDK_INT >= 29 && "video/x-vnd.on2.vp9".equals(pu6Var.b)) {
            MediaCodecInfo.CodecCapabilities codecCapabilities = pu6Var.d;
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
            pu6 pu6Var2 = this.m0;
            pu6Var2.getClass();
            if (pu6Var2.b.equals("video/av01")) {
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
    public final void i0(km2 km2Var) {
        uk9 uk9Var = this.f1;
        Handler handler = (Handler) uk9Var.b;
        if (handler != null) {
            handler.post(new jaf(uk9Var, km2Var, (byte) 20));
        }
    }

    @Override
    public final void j0(String str) {
        uk9 uk9Var = this.f1;
        Handler handler = (Handler) uk9Var.b;
        if (handler != null) {
            handler.post(new jaf(uk9Var, str, (byte) 23));
        }
    }

    @Override
    public final bc3 k0(ey3 ey3Var) {
        bc3 k0 = super.k0(ey3Var);
        this.t1 = false;
        et4 et4Var = (et4) ey3Var.c;
        et4Var.getClass();
        uk9 uk9Var = this.f1;
        Handler handler = (Handler) uk9Var.b;
        if (handler != null) {
            handler.post(new def(uk9Var, et4Var, k0, (byte) 2));
        }
        sef sefVar = this.n1;
        if (sefVar != null) {
            sefVar.b();
        }
        return k0;
    }

    @Override
    public final boolean l() {
        if (this.N0) {
            zgf zgfVar = this.u1;
            if (zgfVar == null || zgfVar.c()) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void l0(et4 et4Var, MediaFormat mediaFormat) {
        int integer;
        int i;
        lu6 lu6Var = this.f0;
        if (lu6Var != null) {
            lu6Var.m(this.C1);
        }
        if (this.R1) {
            i = et4Var.A;
            integer = et4Var.B;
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
        float f = et4Var.I;
        int i2 = et4Var.G;
        if (i2 == 90 || i2 == 270) {
            f = 1.0f / f;
            int i3 = integer;
            integer = i;
            i = i3;
        }
        this.O1 = new ahf(f, i, integer);
        zgf zgfVar = this.u1;
        if (zgfVar != null && this.W1) {
            if (i > 0 && integer > 0) {
                dt4 a = et4Var.a();
                a.z = i;
                a.A = integer;
                a.H = f;
                et4 et4Var2 = new et4(a);
                int i4 = this.w1;
                List list = this.x1;
                if (list == null) {
                    yr4 yr4Var = fv5.b;
                    list = gj9.e;
                }
                zgfVar.v(i4, this.S0.b, et4Var2, list);
                this.w1 = 2;
            } else {
                return;
            }
        } else {
            float f2 = et4Var.F;
            so4 so4Var = this.k1;
            so4Var.f = f2;
            so4Var.a.c();
            so4Var.b.c();
            so4Var.c = false;
            so4Var.d = -9223372036854775807L;
            so4Var.e = 0;
            so4Var.c();
        }
        this.W1 = false;
    }

    @Override
    public final boolean m() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dv6.m():boolean");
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
        zgf zgfVar = this.u1;
        if (zgfVar != null) {
            zgfVar.b();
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
        uk9 uk9Var = this.f1;
        this.P1 = null;
        R0();
        this.B1 = false;
        this.T1 = null;
        this.K1 = B0();
        try {
            super.p();
        } finally {
            uk9Var.o0(this.R0);
            uk9Var.N0(ahf.d);
        }
    }

    @Override
    public final void p0(xb3 xb3Var) {
        ByteBuffer byteBuffer;
        int i;
        int i2;
        ByteBuffer byteBuffer2;
        boolean z;
        xn2 xn2Var;
        pu6 pu6Var = this.m0;
        pu6Var.getClass();
        String str = pu6Var.b;
        if (str.equals("video/av01") && (byteBuffer2 = xb3Var.c) != null) {
            et4 et4Var = this.g0;
            if (et4Var != null && (xn2Var = et4Var.L) != null && xn2Var.e > 8) {
                z = true;
            } else {
                z = false;
            }
            if (this.t1 && !byteBuffer2.isReadOnly()) {
                f01.b(byteBuffer2, false);
            } else if (z && this.r1 && !byteBuffer2.isReadOnly()) {
                f01.b(byteBuffer2, true);
            }
            gj2 gj2Var = this.l1;
            if (gj2Var != null && xb3Var.isKeyFrame()) {
                int position = byteBuffer2.position();
                int limit = byteBuffer2.limit();
                byteBuffer2.limit(Math.min(limit, position + 500));
                ByteBuffer byteBuffer3 = (ByteBuffer) gj2Var.b;
                byteBuffer3.clear();
                byteBuffer3.put(byteBuffer2);
                byteBuffer3.flip();
                byteBuffer2.position(position);
                byteBuffer2.limit(limit);
            }
        } else if (str.equals("video/hevc") && (byteBuffer = xb3Var.c) != null && this.t1 && !byteBuffer.isReadOnly()) {
            ByteBuffer byteBuffer4 = xb3Var.c;
            int position2 = byteBuffer4.position();
            int limit2 = byteBuffer4.limit();
            if (limit2 - position2 >= 4) {
                while (position2 < limit2) {
                    int a = xqh.a(byteBuffer4, position2, limit2);
                    if (a == limit2 || (i = a + 3) >= limit2 || ((i2 = (byteBuffer4.get(i) & 126) >> 1) >= 0 && i2 <= 31)) {
                        break;
                    }
                    if (i2 == 39) {
                        int i3 = a + 5;
                        i = xqh.a(byteBuffer4, i3, limit2);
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
        int U = U(xb3Var);
        if ((Build.VERSION.SDK_INT < 34 || (U & 32) == 0) && !this.R1) {
            this.H1++;
        }
    }

    @Override
    public final void q(boolean z, boolean z2) {
        boolean z3;
        zgf zgfVar;
        this.R0 = new Object();
        nk9 nk9Var = this.d;
        nk9Var.getClass();
        boolean z4 = nk9Var.b;
        if (z4 && this.S1 == 0) {
            z3 = false;
        } else {
            z3 = true;
        }
        wyh.q(z3);
        if (this.R1 != z4) {
            this.R1 = z4;
            t0();
        }
        ub3 ub3Var = this.R0;
        uk9 uk9Var = this.f1;
        Handler handler = (Handler) uk9Var.b;
        if (handler != null) {
            handler.post(new kgf(uk9Var, ub3Var, (byte) 0));
        }
        boolean z5 = this.v1;
        ref refVar = this.i1;
        if (!z5) {
            if (this.x1 != null && this.u1 == null) {
                dq3 dq3Var = new dq3(this.d1, refVar);
                dq3Var.a = true;
                long j = this.m1;
                long j2 = -9223372036854775807L;
                if (j != -9223372036854775807L) {
                    j2 = -j;
                }
                dq3Var.c = j2;
                irb irbVar = this.h;
                irbVar.getClass();
                dq3Var.g = irbVar;
                wyh.q(!dq3Var.b);
                if (((br7) dq3Var.f) == null) {
                    dq3Var.f = new br7();
                }
                bq8 bq8Var = new bq8(dq3Var);
                dq3Var.b = true;
                if (1 >= bq8Var.z) {
                    bq8Var.z = 1;
                }
                SparseArray sparseArray = bq8Var.c;
                if (lbf.l(sparseArray, 0)) {
                    zgfVar = (zgf) sparseArray.get(0);
                } else {
                    yp8 yp8Var = new yp8(bq8Var, bq8Var.a);
                    bq8Var.h.add(yp8Var);
                    sparseArray.put(0, yp8Var);
                    zgfVar = yp8Var;
                }
                this.u1 = zgfVar;
            }
            this.v1 = true;
        }
        zgf zgfVar2 = this.u1;
        if (zgfVar2 != null) {
            zgfVar2.i(new nk4(this));
            gef gefVar = this.U1;
            if (gefVar != null) {
                this.u1.t(gefVar);
            }
            if (this.y1 != null && !this.A1.equals(pwa.c)) {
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
        irb irbVar2 = this.h;
        irbVar2.getClass();
        refVar.k = irbVar2;
        refVar.e(!z2 ? 1 : 0);
    }

    @Override
    public final void r(long j, boolean z, boolean z2) {
        zgf zgfVar = this.u1;
        if (zgfVar != null && !z) {
            zgfVar.o(true);
        }
        if (z2) {
            this.J1 = j;
        }
        super.r(j, z, z2);
        zgf zgfVar2 = this.u1;
        ref refVar = this.i1;
        if (zgfVar2 == null) {
            refVar.b.b();
            refVar.f = -9223372036854775807L;
            refVar.e = Math.min(refVar.e, 1);
            refVar.h = -9223372036854775807L;
            refVar.m = false;
        }
        sef sefVar = this.n1;
        if (sefVar != null) {
            sefVar.b();
        }
        if (z) {
            zgf zgfVar3 = this.u1;
            if (zgfVar3 != null) {
                zgfVar3.r(false);
            } else {
                refVar.c(false);
            }
        }
        R0();
        this.G1 = 0;
    }

    @Override
    public final boolean r0(long j, long j2, lu6 lu6Var, ByteBuffer byteBuffer, int i, int i2, int i3, long j3, boolean z, boolean z2, et4 et4Var) {
        boolean z3;
        so4 so4Var;
        lu6Var.getClass();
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
            so4Var = this.k1;
            if (l == null || l.longValue() >= j3) {
                break;
            }
            priorityQueue.poll();
            so4Var.b(1000 * l.longValue());
            if (l.longValue() >= this.x && !z3) {
                i4++;
            } else {
                i5++;
            }
        }
        Y0(i4, 0);
        this.R0.d += i5;
        so4Var.b(j3 * 1000);
        zgf zgfVar = this.u1;
        if (zgfVar != null) {
            if (z && !z2) {
                X0(lu6Var, i);
                return true;
            }
            return zgfVar.g(j3, new av6(this, lu6Var, i, j4));
        }
        int a = this.i1.a(j3, j, j2, this.S0.b, z, z2, so4Var.a(), so4Var.h, this.j1);
        h01 h01Var = this.j1;
        sef sefVar = this.n1;
        if (sefVar != null && a != 5 && a != 4) {
            sefVar.a(j3, h01Var.a);
        }
        if (a != 0) {
            if (a != 1) {
                if (a != 2) {
                    if (a != 3) {
                        if (a != 4 && a != 5) {
                            rfe.b(String.valueOf(a));
                            return false;
                        }
                        return false;
                    }
                    X0(lu6Var, i);
                    Z0(h01Var.a);
                    return true;
                }
                Trace.beginSection("dropVideoBuffer");
                lu6Var.f(i);
                Trace.endSection();
                Y0(0, 1);
                Z0(h01Var.a);
                return true;
            }
            long j5 = h01Var.b;
            long j6 = h01Var.a;
            if (j5 == this.N1) {
                X0(lu6Var, i);
            } else {
                gef gefVar = this.U1;
                if (gefVar != null) {
                    gefVar.a(j4, j5, et4Var, this.h0);
                }
                S0(lu6Var, i, j5);
            }
            Z0(j6);
            this.N1 = j5;
            return true;
        }
        this.h.getClass();
        long nanoTime = System.nanoTime();
        gef gefVar2 = this.U1;
        if (gefVar2 != null) {
            gefVar2.a(j4, nanoTime, et4Var, this.h0);
        }
        S0(lu6Var, i, nanoTime);
        Z0(h01Var.a);
        return true;
    }

    @Override
    public final void t() {
        zgf zgfVar = this.u1;
        if (zgfVar != null && this.e1) {
            zgfVar.release();
        }
    }

    @Override
    public final void u0() {
        zgf zgfVar = this.u1;
        if (zgfVar != null) {
            zgfVar.b();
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
            eu2.D(this.a0, null);
            this.a0 = null;
        } finally {
            this.v1 = false;
            this.V1 = -9223372036854775807L;
            this.t1 = false;
            gp8 gp8Var = this.z1;
            if (gp8Var != null) {
                gp8Var.release();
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
        zgf zgfVar = this.u1;
        if (zgfVar != null) {
            zgfVar.j();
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
        gj2 gj2Var = this.l1;
        if (gj2Var != null) {
            gj2Var.c = null;
            ByteBuffer byteBuffer = (ByteBuffer) gj2Var.b;
            byteBuffer.position(byteBuffer.limit());
        }
    }

    @Override
    public final void x() {
        Q0();
        int i = this.M1;
        if (i != 0) {
            long j = this.L1;
            uk9 uk9Var = this.f1;
            Handler handler = (Handler) uk9Var.b;
            if (handler != null) {
                handler.post(new jgf(uk9Var, j, i));
            }
            this.L1 = 0L;
            this.M1 = 0;
        }
        zgf zgfVar = this.u1;
        if (zgfVar != null) {
            zgfVar.h();
        } else {
            ref refVar = this.i1;
            refVar.d = false;
            refVar.h = -9223372036854775807L;
            wef wefVar = refVar.b;
            wefVar.d = false;
            tef tefVar = wefVar.c;
            if (tefVar != null) {
                tefVar.b();
            }
            wefVar.a();
        }
        sef sefVar = this.n1;
        if (sefVar != null) {
            sefVar.b();
        }
    }

    @Override
    public final void y(et4[] et4VarArr, long j, long j2, h77 h77Var) {
        super.y(et4VarArr, j, j2, h77Var);
        sef sefVar = this.n1;
        if (sefVar != null) {
            sefVar.b();
        }
    }
}
