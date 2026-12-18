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
public class rz6 extends gz6 {
    public static final int[] Y1 = {1920, 1600, 1440, 1280, 960, 854, 640, 540, 480};
    public static boolean Z1;
    public static boolean a2;
    public h4b A1;
    public boolean B1;
    public int C1;
    public int D1;
    public long E1;
    public int F1;
    public int G1;
    public int H1;
    public vba I1;
    public long J1;
    public boolean K1;
    public long L1;
    public int M1;
    public long N1;
    public b1d O1;
    public b1d P1;
    public int Q1;
    public boolean R1;
    public int S1;
    public qz6 T1;
    public jyc U1;
    public long V1;
    public boolean W1;
    public int X1;
    public final Context d1;
    public final boolean e1;
    public final iga f1;
    public final byte g1;
    public final boolean h1;
    public final uyc i1;
    public final o01 j1;
    public final pr4 k1;
    public final o97 l1;
    public final long m1;
    public final vyc n1;
    public final PriorityQueue o1;
    public le0 p1;
    public boolean q1;
    public boolean r1;
    public boolean s1;
    public boolean t1;
    public a1d u1;
    public boolean v1;
    public int w1;
    public List x1;
    public Surface y1;
    public qu8 z1;

    public rz6(defpackage.pz6 r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rz6.<init>(pz6):void");
    }

    public static boolean J0(java.lang.String r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rz6.J0(java.lang.String):boolean");
    }

    public static int K0(defpackage.dz6 r11, defpackage.ew4 r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rz6.K0(dz6, ew4):int");
    }

    public static List L0(Context context, ew4 ew4Var, boolean z, boolean z2) {
        List e;
        String str = ew4Var.t;
        if (str == null) {
            xu4 xu4Var = uz5.b;
            return hp9.e;
        }
        if (Build.VERSION.SDK_INT >= 26 && "video/dolby-vision".equals(str) && !y16.b(context)) {
            String c = mz6.c(ew4Var);
            if (c == null) {
                xu4 xu4Var2 = uz5.b;
                e = hp9.e;
            } else {
                e = mz6.e(c, z, z2);
            }
            if (!e.isEmpty()) {
                return e;
            }
        }
        return mz6.g(ew4Var, z, z2);
    }

    public static int M0(dz6 dz6Var, ew4 ew4Var) {
        int i = ew4Var.u;
        List list = ew4Var.w;
        if (i != -1) {
            int size = list.size();
            int i2 = 0;
            for (int i3 = 0; i3 < size; i3++) {
                i2 += ((byte[]) list.get(i3)).length;
            }
            return ew4Var.u + i2;
        }
        return K0(dz6Var, ew4Var);
    }

    @Override
    public final boolean A0(defpackage.xd3 r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rz6.A0(xd3):boolean");
    }

    @Override
    public final void B(long j, long j2) {
        a1d a1dVar = this.u1;
        if (a1dVar != null) {
            try {
                a1dVar.p(j, j2);
            } catch (z0d e) {
                throw e(e, e.a, false, 7001);
            }
        }
        super.B(j, j2);
    }

    @Override
    public final boolean B0() {
        boolean z;
        if (this.H0) {
            ew4 ew4Var = this.g0;
            long j = this.L;
            if (j != -9223372036854775807L) {
                if (this.X0 + 1 + j <= Long.MAX_VALUE - (this.S0.c + j)) {
                    z = false;
                    if (this.I1 != null || this.K1 || this.R1 || ((ew4Var != null && ew4Var.v > 0) || z || this.S0.h != -9223372036854775807L)) {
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
    public final boolean C0(dz6 dz6Var) {
        return O0(dz6Var);
    }

    @Override
    public final boolean D0() {
        dz6 dz6Var = this.m0;
        if (this.u1 != null && dz6Var != null) {
            String str = dz6Var.a;
            if (str.equals("c2.mtk.avc.decoder") || str.equals("c2.mtk.hevc.decoder") || str.equals("c2.mtk.vp9.decoder")) {
                return true;
            }
        }
        return super.D0();
    }

    @Override
    public final void E(float f, float f2) {
        super.E(f, f2);
        a1d a1dVar = this.u1;
        if (a1dVar != null) {
            a1dVar.e(f);
        } else {
            this.i1.g(f);
        }
        vyc vycVar = this.n1;
        if (vycVar != null) {
            vycVar.c(f);
        }
    }

    @Override
    public final int F0(ew4 ew4Var) {
        boolean z;
        boolean z2;
        int i;
        int i2;
        int i3;
        int i4;
        int i5 = 0;
        if (!ns7.m(ew4Var.t)) {
            return le9.c(0, 0, 0, 0);
        }
        if (ew4Var.x != null) {
            z = true;
        } else {
            z = false;
        }
        Context context = this.d1;
        List L0 = L0(context, ew4Var, z, false);
        if (z && L0.isEmpty()) {
            L0 = L0(context, ew4Var, false, false);
        }
        if (L0.isEmpty()) {
            return le9.c(1, 0, 0, 0);
        }
        int i6 = ew4Var.X;
        if (i6 != 0 && i6 != 2) {
            return le9.c(2, 0, 0, 0);
        }
        dz6 dz6Var = (dz6) L0.get(0);
        boolean e = dz6Var.e(context, ew4Var);
        if (!e) {
            for (int i7 = 1; i7 < L0.size(); i7++) {
                dz6 dz6Var2 = (dz6) L0.get(i7);
                if (dz6Var2.e(context, ew4Var)) {
                    z2 = false;
                    e = true;
                    dz6Var = dz6Var2;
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
        if (dz6Var.f(ew4Var)) {
            i2 = 16;
        } else {
            i2 = 8;
        }
        if (dz6Var.g) {
            i3 = 64;
        } else {
            i3 = 0;
        }
        if (z2) {
            i4 = 128;
        } else {
            i4 = 0;
        }
        if (Build.VERSION.SDK_INT >= 26 && "video/dolby-vision".equals(ew4Var.t) && !y16.b(context)) {
            i4 = 256;
        }
        if (e) {
            List L02 = L0(context, ew4Var, z, true);
            if (!L02.isEmpty()) {
                HashMap hashMap = mz6.a;
                ArrayList arrayList = new ArrayList(L02);
                Collections.sort(arrayList, new i11(new hz6(context, ew4Var, (byte) 0), (byte) 6));
                dz6 dz6Var3 = (dz6) arrayList.get(0);
                if (dz6Var3.e(context, ew4Var) && dz6Var3.f(ew4Var)) {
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
    public final be3 M(dz6 dz6Var, ew4 ew4Var, ew4 ew4Var2, boolean z) {
        byte b;
        int i;
        be3 b2 = dz6Var.b(ew4Var, ew4Var2);
        float f = ew4Var.F;
        float f2 = ew4Var2.F;
        int i2 = b2.e;
        le0 le0Var = this.p1;
        le0Var.getClass();
        if (ew4Var2.A > le0Var.a || ew4Var2.B > le0Var.b) {
            i2 |= 256;
        }
        if (M0(dz6Var, ew4Var2) > le0Var.c) {
            i2 |= 64;
        }
        if (this.D1 != Integer.MIN_VALUE && (i = Build.VERSION.SDK_INT) < 31 && ((i != 30 || Build.MODEL.startsWith("MiTV")) && f != -1.0f && f2 != -1.0f && (!dz6Var.f || !z))) {
            float max = Math.max(f2, f) / Math.min(f2, f);
            if (Math.abs(max - Math.round(max)) > 0.01f) {
                i2 |= 65536;
            }
        }
        int i3 = i2;
        String str = dz6Var.a;
        if (i3 != 0) {
            b = 0;
        } else {
            b = b2.d;
        }
        return new be3(str, ew4Var, ew4Var2, b, i3);
    }

    @Override
    public final cz6 N(IllegalStateException illegalStateException, dz6 dz6Var) {
        Surface surface = this.y1;
        cz6 cz6Var = new cz6(illegalStateException, dz6Var);
        System.identityHashCode(surface);
        if (surface != null) {
            surface.isValid();
        }
        return cz6Var;
    }

    public final android.view.Surface N0(defpackage.dz6 r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rz6.N0(dz6):android.view.Surface");
    }

    public final boolean O0(dz6 dz6Var) {
        if (this.u1 == null) {
            Surface surface = this.y1;
            if ((surface == null || !surface.isValid()) && !V0(dz6Var) && !W0(dz6Var)) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final boolean P0(xd3 xd3Var) {
        if (!k() && !xd3Var.isLastSample()) {
            long j = this.L;
            if (j != -9223372036854775807L && j - (xd3Var.e - this.S0.c) > 100000) {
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
            iga igaVar = this.f1;
            Handler handler = (Handler) igaVar.b;
            if (handler != null) {
                handler.post(new l0d(igaVar, i, j));
            }
            this.F1 = 0;
            this.E1 = elapsedRealtime;
        }
    }

    public final void R0() {
        zy6 zy6Var;
        if (this.R1 && (zy6Var = this.f0) != null) {
            this.T1 = new qz6(this, zy6Var);
            if (Build.VERSION.SDK_INT >= 33) {
                Bundle bundle = new Bundle();
                bundle.putInt("tunnel-peek", 1);
                zy6Var.setParameters(bundle);
            }
        }
    }

    public final void S0(zy6 zy6Var, int i, long j) {
        Surface surface;
        Trace.beginSection("releaseOutputBuffer");
        zy6Var.j(i, j);
        Trace.endSection();
        this.R0.e++;
        boolean z = false;
        this.G1 = 0;
        if (this.u1 == null) {
            b1d b1dVar = this.O1;
            boolean equals = b1dVar.equals(b1d.d);
            iga igaVar = this.f1;
            if (!equals && !b1dVar.equals(this.P1)) {
                this.P1 = b1dVar;
                igaVar.M(b1dVar);
            }
            uyc uycVar = this.i1;
            if (uycVar.e != 3) {
                z = true;
            }
            uycVar.e = 3;
            uycVar.k.getClass();
            uycVar.g = ovc.X(SystemClock.elapsedRealtime());
            if (z && (surface = this.y1) != null) {
                igaVar.J(surface);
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
        iga igaVar = this.f1;
        if (surface2 != surface) {
            this.y1 = surface;
            a1d a1dVar = this.u1;
            uyc uycVar = this.i1;
            if (a1dVar == null) {
                uycVar.f(surface);
            }
            boolean z = false;
            this.B1 = false;
            byte b = this.n;
            zy6 zy6Var = this.f0;
            if (zy6Var != null) {
                if (this.u1 == null) {
                    dz6 dz6Var = this.m0;
                    dz6Var.getClass();
                    if (O0(dz6Var) && !this.q1) {
                        Surface N0 = N0(dz6Var);
                        if (N0 != null) {
                            try {
                                zy6Var.o(N0);
                            } catch (Throwable th) {
                                th.printStackTrace();
                                throw new IllegalArgumentException(th);
                            }
                        } else if (Build.VERSION.SDK_INT >= 35) {
                            zy6Var.h();
                        } else {
                            wzb.a();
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
                b1d b1dVar = this.P1;
                if (b1dVar != null) {
                    igaVar.M(b1dVar);
                }
            } else {
                this.P1 = null;
                a1d a1dVar2 = this.u1;
                if (a1dVar2 != null) {
                    a1dVar2.l();
                }
            }
            if (b == 2) {
                a1d a1dVar3 = this.u1;
                if (a1dVar3 != null) {
                    a1dVar3.q(z);
                } else {
                    uycVar.c(z);
                }
            }
            R0();
        } else if (surface != null) {
            b1d b1dVar2 = this.P1;
            if (b1dVar2 != null) {
                igaVar.M(b1dVar2);
            }
            Surface surface3 = this.y1;
            if (surface3 != null && this.B1) {
                igaVar.J(surface3);
            }
        }
    }

    @Override
    public final int U(xd3 xd3Var) {
        if (Build.VERSION.SDK_INT >= 34) {
            if ((this.I1 != null || this.R1) && xd3Var.e < this.x && !P0(xd3Var)) {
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
        ud3 ud3Var = this.R0;
        if (z2) {
            int i3 = ud3Var.d + F;
            ud3Var.f += this.H1;
            ud3Var.d = i3 + i + i2;
        } else {
            ud3Var.j++;
            Y0(F + i, this.H1);
            this.R0.d += i2;
        }
        if (S()) {
            d0();
        }
        a1d a1dVar = this.u1;
        if (a1dVar != null) {
            a1dVar.n(false);
        }
        return true;
    }

    @Override
    public final float V(float f, ew4 ew4Var, ew4[] ew4VarArr) {
        float f2;
        dz6 dz6Var;
        float f3 = -1.0f;
        for (ew4 ew4Var2 : ew4VarArr) {
            float f4 = ew4Var2.F;
            if (f4 != -1.0f) {
                f3 = Math.max(f3, f4);
            }
        }
        if (f3 == -1.0f && this.f0 != null) {
            pr4 pr4Var = this.k1;
            if (pr4Var.a() != -9223372036854775807L) {
                f3 = 1.0E9f / ((float) pr4Var.a());
            }
        }
        if (f3 == -1.0f) {
            f2 = -1.0f;
        } else {
            f2 = f3 * f;
        }
        if (this.I1 != null && (dz6Var = this.m0) != null) {
            int i = ew4Var.A;
            int i2 = ew4Var.B;
            float f5 = -3.4028235E38f;
            if (dz6Var.i) {
                float f6 = dz6Var.l;
                if (f6 != -3.4028235E38f && dz6Var.j == i && dz6Var.k == i2) {
                    f5 = f6;
                } else {
                    f5 = 1024.0f;
                    if (!dz6Var.g(i, i2, 1024.0d)) {
                        float f7 = 0.0f;
                        while (true) {
                            float f8 = f5 - f7;
                            if (Math.abs(f8) <= 5.0f) {
                                break;
                            }
                            float f9 = (f8 / 2.0f) + f7;
                            if (dz6Var.g(i, i2, f9)) {
                                f7 = f9;
                            } else {
                                f5 = f9;
                            }
                        }
                        f5 = f7;
                    }
                    dz6Var.l = f5;
                    dz6Var.j = i;
                    dz6Var.k = i2;
                }
            }
            if (f2 != -1.0f) {
                return Math.max(f2, f5);
            }
            return f5;
        }
        return f2;
    }

    public boolean V0(dz6 dz6Var) {
        if (Build.VERSION.SDK_INT >= 35 && dz6Var.h) {
            return true;
        }
        return false;
    }

    @Override
    public final ArrayList W(ew4 ew4Var, boolean z) {
        boolean z2 = this.R1;
        Context context = this.d1;
        List L0 = L0(context, ew4Var, z, z2);
        HashMap hashMap = mz6.a;
        ArrayList arrayList = new ArrayList(L0);
        Collections.sort(arrayList, new i11(new hz6(context, ew4Var, (byte) 0), (byte) 6));
        return arrayList;
    }

    public boolean W0(dz6 dz6Var) {
        if (!this.R1 && !J0(dz6Var.a)) {
            if (!dz6Var.f || qu8.b(this.d1)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void X0(zy6 zy6Var, int i) {
        Trace.beginSection("skipVideoBuffer");
        zy6Var.g(i);
        Trace.endSection();
        this.R0.f++;
    }

    public final void Y0(int i, int i2) {
        ud3 ud3Var = this.R0;
        ud3Var.h += i;
        int i3 = i + i2;
        ud3Var.g += i3;
        this.F1 += i3;
        int i4 = this.G1 + i3;
        this.G1 = i4;
        ud3Var.i = Math.max(i4, ud3Var.i);
        byte b = this.g1;
        if (b > 0 && this.F1 >= b) {
            Q0();
        }
    }

    @Override
    public final defpackage.fq Z(defpackage.dz6 r25, defpackage.ew4 r26, android.media.MediaCrypto r27, float r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rz6.Z(dz6, ew4, android.media.MediaCrypto, float):fq");
    }

    public final void Z0(long j) {
        ud3 ud3Var = this.R0;
        ud3Var.k += j;
        ud3Var.l++;
        this.L1 += j;
        this.M1++;
    }

    @Override
    public final void a0(xd3 xd3Var) {
        ByteBuffer byteBuffer = xd3Var.f;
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
                    zy6 zy6Var = this.f0;
                    zy6Var.getClass();
                    Bundle bundle = new Bundle();
                    bundle.putByteArray("hdr10-plus-info", bArr);
                    zy6Var.setParameters(bundle);
                }
            } else if (Build.VERSION.SDK_INT >= 37) {
                byte[] bArr2 = go2.a;
                int remaining = byteBuffer.remaining();
                byte[] bArr3 = go2.d;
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
                        zy6 zy6Var2 = this.f0;
                        zy6Var2.getClass();
                        zy6Var2.setParameters(bundle2);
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
                                            zy6 zy6Var = this.f0;
                                            if (zy6Var != null && Build.VERSION.SDK_INT >= 35) {
                                                Bundle bundle = new Bundle();
                                                bundle.putInt("importance", Math.max(0, -this.Q1));
                                                zy6Var.setParameters(bundle);
                                                return;
                                            }
                                            return;
                                        case 17:
                                            Surface surface = this.y1;
                                            T0(null);
                                            obj.getClass();
                                            ((rz6) obj).d(1, surface);
                                            return;
                                        case 18:
                                            if (this.I1 != null) {
                                                z = true;
                                            } else {
                                                z = false;
                                            }
                                            vba vbaVar = (vba) obj;
                                            this.I1 = vbaVar;
                                            if (vbaVar == null) {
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
                                h4b h4bVar = (h4b) obj;
                                if (h4bVar.a != 0 && h4bVar.b != 0) {
                                    this.A1 = h4bVar;
                                    a1d a1dVar = this.u1;
                                    if (a1dVar != null) {
                                        Surface surface2 = this.y1;
                                        surface2.getClass();
                                        a1dVar.f(surface2, h4bVar);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            obj.getClass();
                            List list = (List) obj;
                            if (list.equals(tyc.a)) {
                                a1d a1dVar2 = this.u1;
                                if (a1dVar2 != null && a1dVar2.u()) {
                                    this.u1.d();
                                    return;
                                }
                                return;
                            }
                            this.x1 = list;
                            a1d a1dVar3 = this.u1;
                            if (a1dVar3 != null) {
                                a1dVar3.o(list);
                                return;
                            }
                            return;
                        }
                        obj.getClass();
                        int intValue = ((Integer) obj).intValue();
                        this.D1 = intValue;
                        a1d a1dVar4 = this.u1;
                        if (a1dVar4 != null) {
                            a1dVar4.k(intValue);
                            return;
                        }
                        zyc zycVar = this.i1.b;
                        if (zycVar.i != intValue) {
                            zycVar.i = intValue;
                            zycVar.c(true);
                            return;
                        }
                        return;
                    }
                    obj.getClass();
                    int intValue2 = ((Integer) obj).intValue();
                    this.C1 = intValue2;
                    zy6 zy6Var2 = this.f0;
                    if (zy6Var2 != null) {
                        zy6Var2.n(intValue2);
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
            jyc jycVar = (jyc) obj;
            this.U1 = jycVar;
            a1d a1dVar5 = this.u1;
            if (a1dVar5 != null) {
                a1dVar5.s(jycVar);
                return;
            }
            return;
        }
        T0(obj);
    }

    @Override
    public final void f() {
        a1d a1dVar = this.u1;
        if (a1dVar != null) {
            int i = this.w1;
            if (i != 0 && i != 1) {
                a1dVar.w();
                return;
            } else {
                this.w1 = 0;
                return;
            }
        }
        uyc uycVar = this.i1;
        if (uycVar.e == 0) {
            uycVar.e = 1;
        }
    }

    @Override
    public final boolean f0(ew4 ew4Var) {
        a1d a1dVar = this.u1;
        if (a1dVar != null && !a1dVar.u()) {
            try {
                return this.u1.m(ew4Var);
            } catch (z0d e) {
                throw this.e(e, ew4Var, false, 7000);
            }
        }
        return true;
    }

    @Override
    public final void g0(Exception exc) {
        v0e.e("MediaCodecVideoRenderer", "Video codec error", exc);
        iga igaVar = this.f1;
        Handler handler = (Handler) igaVar.b;
        if (handler != null) {
            handler.post(new gyc(igaVar, exc, (byte) 8));
        }
    }

    @Override
    public final void h0(long j, long j2, String str) {
        String str2;
        boolean z;
        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr;
        iga igaVar = this.f1;
        Handler handler = (Handler) igaVar.b;
        if (handler != null) {
            str2 = str;
            handler.post(new g50(igaVar, str2, j, j2, (byte) 17));
        } else {
            str2 = str;
        }
        this.q1 = J0(str2);
        dz6 dz6Var = this.m0;
        dz6Var.getClass();
        boolean z2 = false;
        if (Build.VERSION.SDK_INT >= 29 && "video/x-vnd.on2.vp9".equals(dz6Var.b)) {
            MediaCodecInfo.CodecCapabilities codecCapabilities = dz6Var.d;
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
            dz6 dz6Var2 = this.m0;
            dz6Var2.getClass();
            if (dz6Var2.b.equals("video/av01")) {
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
    public final void i0(eo2 eo2Var) {
        iga igaVar = this.f1;
        Handler handler = (Handler) igaVar.b;
        if (handler != null) {
            handler.post(new gyc(igaVar, eo2Var, (byte) 6));
        }
    }

    @Override
    public final void j0(String str) {
        iga igaVar = this.f1;
        Handler handler = (Handler) igaVar.b;
        if (handler != null) {
            handler.post(new gyc(igaVar, str, (byte) 9));
        }
    }

    @Override
    public final be3 k0(bb4 bb4Var) {
        be3 k0 = super.k0(bb4Var);
        this.t1 = false;
        ew4 ew4Var = (ew4) bb4Var.c;
        ew4Var.getClass();
        iga igaVar = this.f1;
        Handler handler = (Handler) igaVar.b;
        if (handler != null) {
            handler.post(new hsb(igaVar, ew4Var, k0, (byte) 25));
        }
        vyc vycVar = this.n1;
        if (vycVar != null) {
            vycVar.b();
        }
        return k0;
    }

    @Override
    public final boolean l() {
        if (this.N0) {
            a1d a1dVar = this.u1;
            if (a1dVar == null || a1dVar.c()) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void l0(ew4 ew4Var, MediaFormat mediaFormat) {
        int integer;
        int i;
        zy6 zy6Var = this.f0;
        if (zy6Var != null) {
            zy6Var.n(this.C1);
        }
        if (this.R1) {
            i = ew4Var.A;
            integer = ew4Var.B;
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
        float f = ew4Var.I;
        int i2 = ew4Var.G;
        if (i2 == 90 || i2 == 270) {
            f = 1.0f / f;
            int i3 = integer;
            integer = i;
            i = i3;
        }
        this.O1 = new b1d(f, i, integer);
        a1d a1dVar = this.u1;
        if (a1dVar != null && this.W1) {
            if (i > 0 && integer > 0) {
                dw4 a = ew4Var.a();
                a.z = i;
                a.A = integer;
                a.H = f;
                ew4 ew4Var2 = new ew4(a);
                int i4 = this.w1;
                List list = this.x1;
                if (list == null) {
                    xu4 xu4Var = uz5.b;
                    list = hp9.e;
                }
                a1dVar.v(i4, this.S0.b, ew4Var2, list);
                this.w1 = 2;
            } else {
                return;
            }
        } else {
            float f2 = ew4Var.F;
            pr4 pr4Var = this.k1;
            pr4Var.f = f2;
            pr4Var.a.c();
            pr4Var.b.c();
            pr4Var.c = false;
            pr4Var.d = -9223372036854775807L;
            pr4Var.e = 0;
            pr4Var.c();
        }
        this.W1 = false;
    }

    @Override
    public final boolean m() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rz6.m():boolean");
    }

    @Override
    public final void n0(long j) {
        super.n0(j);
        if (!this.R1) {
            this.H1--;
        }
    }

    @Override
    public final void o() {
        iga igaVar = this.f1;
        this.P1 = null;
        R0();
        this.B1 = false;
        this.T1 = null;
        this.K1 = B0();
        try {
            super.o();
        } finally {
            igaVar.v(this.R0);
            igaVar.M(b1d.d);
        }
    }

    @Override
    public final void o0() {
        a1d a1dVar = this.u1;
        if (a1dVar != null) {
            a1dVar.b();
            long j = this.V1;
            if (j == -9223372036854775807L) {
                j = this.S0.b;
                this.V1 = j;
            }
            this.u1.j(-j);
        } else {
            this.i1.e(2);
        }
        this.W1 = true;
        R0();
    }

    @Override
    public final void p0(xd3 xd3Var) {
        ByteBuffer byteBuffer;
        int i;
        int i2;
        ByteBuffer byteBuffer2;
        boolean z;
        rp2 rp2Var;
        dz6 dz6Var = this.m0;
        dz6Var.getClass();
        String str = dz6Var.b;
        if (str.equals("video/av01") && (byteBuffer2 = xd3Var.c) != null) {
            ew4 ew4Var = this.g0;
            if (ew4Var != null && (rp2Var = ew4Var.L) != null && rp2Var.e > 8) {
                z = true;
            } else {
                z = false;
            }
            if (this.t1 && !byteBuffer2.isReadOnly()) {
                m01.b(byteBuffer2, false);
            } else if (z && this.r1 && !byteBuffer2.isReadOnly()) {
                m01.b(byteBuffer2, true);
            }
            o97 o97Var = this.l1;
            if (o97Var != null && xd3Var.isKeyFrame()) {
                int position = byteBuffer2.position();
                int limit = byteBuffer2.limit();
                byteBuffer2.limit(Math.min(limit, position + 500));
                ByteBuffer byteBuffer3 = (ByteBuffer) o97Var.a;
                byteBuffer3.clear();
                byteBuffer3.put(byteBuffer2);
                byteBuffer3.flip();
                byteBuffer2.position(position);
                byteBuffer2.limit(limit);
            }
        } else if (str.equals("video/hevc") && (byteBuffer = xd3Var.c) != null && this.t1 && !byteBuffer.isReadOnly()) {
            ByteBuffer byteBuffer4 = xd3Var.c;
            int position2 = byteBuffer4.position();
            int limit2 = byteBuffer4.limit();
            if (limit2 - position2 >= 4) {
                while (position2 < limit2) {
                    int a = oaf.a(byteBuffer4, position2, limit2);
                    if (a == limit2 || (i = a + 3) >= limit2 || ((i2 = (byteBuffer4.get(i) & 126) >> 1) >= 0 && i2 <= 31)) {
                        break;
                    }
                    if (i2 == 39) {
                        int i3 = a + 5;
                        i = oaf.a(byteBuffer4, i3, limit2);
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
        int U = U(xd3Var);
        if ((Build.VERSION.SDK_INT < 34 || (U & 32) == 0) && !this.R1) {
            this.H1++;
        }
    }

    @Override
    public final void q(boolean z, boolean z2) {
        boolean z3;
        a1d a1dVar;
        this.R0 = new Object();
        oq9 oq9Var = this.d;
        oq9Var.getClass();
        boolean z4 = oq9Var.b;
        if (z4 && this.S1 == 0) {
            z3 = false;
        } else {
            z3 = true;
        }
        nif.q(z3);
        if (this.R1 != z4) {
            this.R1 = z4;
            t0();
        }
        ud3 ud3Var = this.R0;
        iga igaVar = this.f1;
        Handler handler = (Handler) igaVar.b;
        if (handler != null) {
            handler.post(new m0d(igaVar, ud3Var, (byte) 0));
        }
        boolean z5 = this.v1;
        uyc uycVar = this.i1;
        if (!z5) {
            if (this.x1 != null && this.u1 == null) {
                ds3 ds3Var = new ds3(this.d1, uycVar);
                ds3Var.a = true;
                long j = this.m1;
                long j2 = -9223372036854775807L;
                if (j != -9223372036854775807L) {
                    j2 = -j;
                }
                ds3Var.c = j2;
                dzb dzbVar = this.h;
                dzbVar.getClass();
                ds3Var.g = dzbVar;
                nif.q(!ds3Var.b);
                if (((tv7) ds3Var.f) == null) {
                    ds3Var.f = new tv7();
                }
                lv8 lv8Var = new lv8(ds3Var);
                ds3Var.b = true;
                if (1 >= lv8Var.z) {
                    lv8Var.z = 1;
                }
                SparseArray sparseArray = lv8Var.c;
                if (ovc.l(sparseArray, 0)) {
                    a1dVar = (a1d) sparseArray.get(0);
                } else {
                    iv8 iv8Var = new iv8(lv8Var, lv8Var.a);
                    lv8Var.h.add(iv8Var);
                    sparseArray.put(0, iv8Var);
                    a1dVar = iv8Var;
                }
                this.u1 = a1dVar;
            }
            this.v1 = true;
        }
        a1d a1dVar2 = this.u1;
        if (a1dVar2 != null) {
            a1dVar2.t(new ah3(this));
            jyc jycVar = this.U1;
            if (jycVar != null) {
                this.u1.s(jycVar);
            }
            if (this.y1 != null && !this.A1.equals(h4b.c)) {
                this.u1.f(this.y1, this.A1);
            }
            this.u1.k(this.D1);
            this.u1.e(this.d0);
            List list = this.x1;
            if (list != null) {
                this.u1.o(list);
            }
            this.w1 = !z2 ? 1 : 0;
            this.V0 = true;
            return;
        }
        dzb dzbVar2 = this.h;
        dzbVar2.getClass();
        uycVar.k = dzbVar2;
        uycVar.e(!z2 ? 1 : 0);
    }

    @Override
    public final boolean r0(long j, long j2, zy6 zy6Var, ByteBuffer byteBuffer, int i, int i2, int i3, long j3, boolean z, boolean z2, ew4 ew4Var) {
        boolean z3;
        pr4 pr4Var;
        zy6Var.getClass();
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
            pr4Var = this.k1;
            if (l == null || l.longValue() >= j3) {
                break;
            }
            priorityQueue.poll();
            pr4Var.b(1000 * l.longValue());
            if (l.longValue() >= this.x && !z3) {
                i4++;
            } else {
                i5++;
            }
        }
        Y0(i4, 0);
        this.R0.d += i5;
        pr4Var.b(j3 * 1000);
        a1d a1dVar = this.u1;
        if (a1dVar != null) {
            if (z && !z2) {
                X0(zy6Var, i);
                return true;
            }
            return a1dVar.g(j3, new oz6(this, zy6Var, i, j4));
        }
        int a = this.i1.a(j3, j, j2, this.S0.b, z, z2, pr4Var.a(), pr4Var.h, this.j1);
        o01 o01Var = this.j1;
        vyc vycVar = this.n1;
        if (vycVar != null && a != 5 && a != 4) {
            vycVar.a(j3, o01Var.a);
        }
        if (a != 0) {
            if (a != 1) {
                if (a != 2) {
                    if (a != 3) {
                        if (a != 4 && a != 5) {
                            wzb.b(String.valueOf(a));
                            return false;
                        }
                        return false;
                    }
                    X0(zy6Var, i);
                    Z0(o01Var.a);
                    return true;
                }
                Trace.beginSection("dropVideoBuffer");
                zy6Var.g(i);
                Trace.endSection();
                Y0(0, 1);
                Z0(o01Var.a);
                return true;
            }
            long j5 = o01Var.b;
            long j6 = o01Var.a;
            if (j5 == this.N1) {
                X0(zy6Var, i);
            } else {
                jyc jycVar = this.U1;
                if (jycVar != null) {
                    jycVar.a(j4, j5, ew4Var, this.h0);
                }
                S0(zy6Var, i, j5);
            }
            Z0(j6);
            this.N1 = j5;
            return true;
        }
        this.h.getClass();
        long nanoTime = System.nanoTime();
        jyc jycVar2 = this.U1;
        if (jycVar2 != null) {
            jycVar2.a(j4, nanoTime, ew4Var, this.h0);
        }
        S0(zy6Var, i, nanoTime);
        Z0(o01Var.a);
        return true;
    }

    @Override
    public final void s(long j, boolean z, boolean z2) {
        a1d a1dVar = this.u1;
        if (a1dVar != null && !z) {
            a1dVar.n(true);
        }
        if (z2) {
            this.J1 = j;
        }
        super.s(j, z, z2);
        a1d a1dVar2 = this.u1;
        uyc uycVar = this.i1;
        if (a1dVar2 == null) {
            uycVar.b.b();
            uycVar.f = -9223372036854775807L;
            uycVar.e = Math.min(uycVar.e, 1);
            uycVar.h = -9223372036854775807L;
            uycVar.m = false;
        }
        vyc vycVar = this.n1;
        if (vycVar != null) {
            vycVar.b();
        }
        if (z) {
            a1d a1dVar3 = this.u1;
            if (a1dVar3 != null) {
                a1dVar3.q(false);
            } else {
                uycVar.c(false);
            }
        }
        R0();
        this.G1 = 0;
    }

    @Override
    public final void t() {
        a1d a1dVar = this.u1;
        if (a1dVar != null && this.e1) {
            a1dVar.release();
        }
    }

    @Override
    public final void u0() {
        a1d a1dVar = this.u1;
        if (a1dVar != null) {
            a1dVar.b();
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
            xv2.D(this.a0, null);
            this.a0 = null;
        } finally {
            this.v1 = false;
            this.V1 = -9223372036854775807L;
            this.t1 = false;
            qu8 qu8Var = this.z1;
            if (qu8Var != null) {
                qu8Var.release();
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
        a1d a1dVar = this.u1;
        if (a1dVar != null) {
            a1dVar.i();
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
        o97 o97Var = this.l1;
        if (o97Var != null) {
            o97Var.b = null;
            ByteBuffer byteBuffer = (ByteBuffer) o97Var.a;
            byteBuffer.position(byteBuffer.limit());
        }
    }

    @Override
    public final void x() {
        Q0();
        int i = this.M1;
        if (i != 0) {
            long j = this.L1;
            iga igaVar = this.f1;
            Handler handler = (Handler) igaVar.b;
            if (handler != null) {
                handler.post(new l0d(igaVar, j, i));
            }
            this.L1 = 0L;
            this.M1 = 0;
        }
        a1d a1dVar = this.u1;
        if (a1dVar != null) {
            a1dVar.h();
        } else {
            uyc uycVar = this.i1;
            uycVar.d = false;
            uycVar.h = -9223372036854775807L;
            zyc zycVar = uycVar.b;
            zycVar.d = false;
            wyc wycVar = zycVar.c;
            if (wycVar != null) {
                wycVar.b();
            }
            zycVar.a();
        }
        vyc vycVar = this.n1;
        if (vycVar != null) {
            vycVar.b();
        }
    }

    @Override
    public final void y(ew4[] ew4VarArr, long j, long j2, sb7 sb7Var) {
        super.y(ew4VarArr, j, j2, sb7Var);
        vyc vycVar = this.n1;
        if (vycVar != null) {
            vycVar.b();
        }
    }
}
