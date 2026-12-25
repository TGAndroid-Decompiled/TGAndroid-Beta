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
public class n07 extends c07 {
    public static final int[] Y1 = {1920, 1600, 1440, 1280, 960, 854, 640, 540, 480};
    public static boolean Z1;
    public static boolean a2;
    public e5b A1;
    public boolean B1;
    public int C1;
    public int D1;
    public long E1;
    public int F1;
    public int G1;
    public int H1;
    public jca I1;
    public long J1;
    public boolean K1;
    public long L1;
    public int M1;
    public long N1;
    public a2d O1;
    public a2d P1;
    public int Q1;
    public boolean R1;
    public int S1;
    public m07 T1;
    public izc U1;
    public long V1;
    public boolean W1;
    public int X1;
    public final Context d1;
    public final boolean e1;
    public final t7b f1;
    public final byte g1;
    public final boolean h1;
    public final tzc i1;
    public final n11 j1;
    public final ts4 k1;
    public final zl2 l1;
    public final long m1;
    public final uzc n1;
    public final PriorityQueue o1;
    public lf0 p1;
    public boolean q1;
    public boolean r1;
    public boolean s1;
    public boolean t1;
    public z1d u1;
    public boolean v1;
    public int w1;
    public List x1;
    public Surface y1;
    public cv8 z1;

    public n07(defpackage.l07 r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n07.<init>(l07):void");
    }

    public static boolean J0(java.lang.String r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n07.J0(java.lang.String):boolean");
    }

    public static int K0(defpackage.zz6 r11, defpackage.gx4 r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n07.K0(zz6, gx4):int");
    }

    public static List L0(Context context, gx4 gx4Var, boolean z, boolean z2) {
        List e;
        String str = gx4Var.t;
        if (str == null) {
            zv4 zv4Var = x06.b;
            return zp9.e;
        }
        if (Build.VERSION.SDK_INT >= 26 && "video/dolby-vision".equals(str) && !b36.b(context)) {
            String c = i07.c(gx4Var);
            if (c == null) {
                zv4 zv4Var2 = x06.b;
                e = zp9.e;
            } else {
                e = i07.e(c, z, z2);
            }
            if (!e.isEmpty()) {
                return e;
            }
        }
        return i07.g(gx4Var, z, z2);
    }

    public static int M0(zz6 zz6Var, gx4 gx4Var) {
        int i = gx4Var.u;
        List list = gx4Var.w;
        if (i != -1) {
            int size = list.size();
            int i2 = 0;
            for (int i3 = 0; i3 < size; i3++) {
                i2 += ((byte[]) list.get(i3)).length;
            }
            return gx4Var.u + i2;
        }
        return K0(zz6Var, gx4Var);
    }

    @Override
    public final boolean A0(defpackage.ze3 r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n07.A0(ze3):boolean");
    }

    @Override
    public final void B(long j, long j2) {
        z1d z1dVar = this.u1;
        if (z1dVar != null) {
            try {
                z1dVar.p(j, j2);
            } catch (y1d e) {
                throw e(e, e.a, false, 7001);
            }
        }
        super.B(j, j2);
    }

    @Override
    public final boolean B0() {
        boolean z;
        if (this.H0) {
            gx4 gx4Var = this.g0;
            long j = this.L;
            if (j != -9223372036854775807L) {
                if (this.X0 + 1 + j <= Long.MAX_VALUE - (this.S0.c + j)) {
                    z = false;
                    if (this.I1 != null || this.K1 || this.R1 || ((gx4Var != null && gx4Var.v > 0) || z || this.S0.h != -9223372036854775807L)) {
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
    public final boolean C0(zz6 zz6Var) {
        return O0(zz6Var);
    }

    @Override
    public final boolean D0() {
        zz6 zz6Var = this.m0;
        if (this.u1 != null && zz6Var != null) {
            String str = zz6Var.a;
            if (str.equals("c2.mtk.avc.decoder") || str.equals("c2.mtk.hevc.decoder") || str.equals("c2.mtk.vp9.decoder")) {
                return true;
            }
        }
        return super.D0();
    }

    @Override
    public final void E(float f, float f2) {
        super.E(f, f2);
        z1d z1dVar = this.u1;
        if (z1dVar != null) {
            z1dVar.e(f);
        } else {
            this.i1.g(f);
        }
        uzc uzcVar = this.n1;
        if (uzcVar != null) {
            uzcVar.c(f);
        }
    }

    @Override
    public final int F0(gx4 gx4Var) {
        boolean z;
        boolean z2;
        int i;
        int i2;
        int i3;
        int i4;
        int i5 = 0;
        if (!lt7.m(gx4Var.t)) {
            return hd9.b(0, 0, 0, 0);
        }
        if (gx4Var.x != null) {
            z = true;
        } else {
            z = false;
        }
        Context context = this.d1;
        List L0 = L0(context, gx4Var, z, false);
        if (z && L0.isEmpty()) {
            L0 = L0(context, gx4Var, false, false);
        }
        if (L0.isEmpty()) {
            return hd9.b(1, 0, 0, 0);
        }
        int i6 = gx4Var.X;
        if (i6 != 0 && i6 != 2) {
            return hd9.b(2, 0, 0, 0);
        }
        zz6 zz6Var = (zz6) L0.get(0);
        boolean e = zz6Var.e(context, gx4Var);
        if (!e) {
            for (int i7 = 1; i7 < L0.size(); i7++) {
                zz6 zz6Var2 = (zz6) L0.get(i7);
                if (zz6Var2.e(context, gx4Var)) {
                    z2 = false;
                    e = true;
                    zz6Var = zz6Var2;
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
        if (zz6Var.f(gx4Var)) {
            i2 = 16;
        } else {
            i2 = 8;
        }
        if (zz6Var.g) {
            i3 = 64;
        } else {
            i3 = 0;
        }
        if (z2) {
            i4 = 128;
        } else {
            i4 = 0;
        }
        if (Build.VERSION.SDK_INT >= 26 && "video/dolby-vision".equals(gx4Var.t) && !b36.b(context)) {
            i4 = 256;
        }
        if (e) {
            List L02 = L0(context, gx4Var, z, true);
            if (!L02.isEmpty()) {
                HashMap hashMap = i07.a;
                ArrayList arrayList = new ArrayList(L02);
                Collections.sort(arrayList, new g21(new d07(context, gx4Var, (byte) 0), (byte) 7));
                zz6 zz6Var3 = (zz6) arrayList.get(0);
                if (zz6Var3.e(context, gx4Var) && zz6Var3.f(gx4Var)) {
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
    public final df3 M(zz6 zz6Var, gx4 gx4Var, gx4 gx4Var2, boolean z) {
        byte b;
        int i;
        df3 b2 = zz6Var.b(gx4Var, gx4Var2);
        float f = gx4Var.F;
        float f2 = gx4Var2.F;
        int i2 = b2.e;
        lf0 lf0Var = this.p1;
        lf0Var.getClass();
        if (gx4Var2.A > lf0Var.a || gx4Var2.B > lf0Var.b) {
            i2 |= 256;
        }
        if (M0(zz6Var, gx4Var2) > lf0Var.c) {
            i2 |= 64;
        }
        if (this.D1 != Integer.MIN_VALUE && (i = Build.VERSION.SDK_INT) < 31 && ((i != 30 || Build.MODEL.startsWith("MiTV")) && f != -1.0f && f2 != -1.0f && (!zz6Var.f || !z))) {
            float max = Math.max(f2, f) / Math.min(f2, f);
            if (Math.abs(max - Math.round(max)) > 0.01f) {
                i2 |= 65536;
            }
        }
        int i3 = i2;
        String str = zz6Var.a;
        if (i3 != 0) {
            b = 0;
        } else {
            b = b2.d;
        }
        return new df3(str, gx4Var, gx4Var2, b, i3);
    }

    @Override
    public final yz6 N(IllegalStateException illegalStateException, zz6 zz6Var) {
        Surface surface = this.y1;
        yz6 yz6Var = new yz6(illegalStateException, zz6Var);
        System.identityHashCode(surface);
        if (surface != null) {
            surface.isValid();
        }
        return yz6Var;
    }

    public final android.view.Surface N0(defpackage.zz6 r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n07.N0(zz6):android.view.Surface");
    }

    public final boolean O0(zz6 zz6Var) {
        if (this.u1 == null) {
            Surface surface = this.y1;
            if ((surface == null || !surface.isValid()) && !V0(zz6Var) && !W0(zz6Var)) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final boolean P0(ze3 ze3Var) {
        if (!k() && !ze3Var.isLastSample()) {
            long j = this.L;
            if (j != -9223372036854775807L && j - (ze3Var.e - this.S0.c) > 100000) {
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
            t7b t7bVar = this.f1;
            Handler handler = (Handler) t7bVar.b;
            if (handler != null) {
                handler.post(new j1d(t7bVar, i, j));
            }
            this.F1 = 0;
            this.E1 = elapsedRealtime;
        }
    }

    public final void R0() {
        vz6 vz6Var;
        if (this.R1 && (vz6Var = this.f0) != null) {
            this.T1 = new m07(this, vz6Var);
            if (Build.VERSION.SDK_INT >= 33) {
                Bundle bundle = new Bundle();
                bundle.putInt("tunnel-peek", 1);
                vz6Var.setParameters(bundle);
            }
        }
    }

    public final void S0(vz6 vz6Var, int i, long j) {
        Surface surface;
        Trace.beginSection("releaseOutputBuffer");
        vz6Var.i(i, j);
        Trace.endSection();
        this.R0.e++;
        boolean z = false;
        this.G1 = 0;
        if (this.u1 == null) {
            a2d a2dVar = this.O1;
            boolean equals = a2dVar.equals(a2d.d);
            t7b t7bVar = this.f1;
            if (!equals && !a2dVar.equals(this.P1)) {
                this.P1 = a2dVar;
                t7bVar.F(a2dVar);
            }
            tzc tzcVar = this.i1;
            if (tzcVar.e != 3) {
                z = true;
            }
            tzcVar.e = 3;
            tzcVar.k.getClass();
            tzcVar.g = swc.X(SystemClock.elapsedRealtime());
            if (z && (surface = this.y1) != null) {
                t7bVar.D(surface);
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
        t7b t7bVar = this.f1;
        if (surface2 != surface) {
            this.y1 = surface;
            z1d z1dVar = this.u1;
            tzc tzcVar = this.i1;
            if (z1dVar == null) {
                tzcVar.f(surface);
            }
            boolean z = false;
            this.B1 = false;
            byte b = this.n;
            vz6 vz6Var = this.f0;
            if (vz6Var != null) {
                if (this.u1 == null) {
                    zz6 zz6Var = this.m0;
                    zz6Var.getClass();
                    if (O0(zz6Var) && !this.q1) {
                        Surface N0 = N0(zz6Var);
                        if (N0 != null) {
                            try {
                                vz6Var.n(N0);
                            } catch (Throwable th) {
                                th.printStackTrace();
                                throw new IllegalArgumentException(th);
                            }
                        } else if (Build.VERSION.SDK_INT >= 35) {
                            vz6Var.g();
                        } else {
                            qac.e();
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
                a2d a2dVar = this.P1;
                if (a2dVar != null) {
                    t7bVar.F(a2dVar);
                }
            } else {
                this.P1 = null;
                z1d z1dVar2 = this.u1;
                if (z1dVar2 != null) {
                    z1dVar2.l();
                }
            }
            if (b == 2) {
                z1d z1dVar3 = this.u1;
                if (z1dVar3 != null) {
                    z1dVar3.q(z);
                } else {
                    tzcVar.c(z);
                }
            }
            R0();
        } else if (surface != null) {
            a2d a2dVar2 = this.P1;
            if (a2dVar2 != null) {
                t7bVar.F(a2dVar2);
            }
            Surface surface3 = this.y1;
            if (surface3 != null && this.B1) {
                t7bVar.D(surface3);
            }
        }
    }

    @Override
    public final int U(ze3 ze3Var) {
        if (Build.VERSION.SDK_INT >= 34) {
            if ((this.I1 != null || this.R1) && ze3Var.e < this.x && !P0(ze3Var)) {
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
        we3 we3Var = this.R0;
        if (z2) {
            int i3 = we3Var.d + F;
            we3Var.f += this.H1;
            we3Var.d = i3 + i + i2;
        } else {
            we3Var.j++;
            Y0(F + i, this.H1);
            this.R0.d += i2;
        }
        if (S()) {
            d0();
        }
        z1d z1dVar = this.u1;
        if (z1dVar != null) {
            z1dVar.n(false);
        }
        return true;
    }

    @Override
    public final float V(float f, gx4 gx4Var, gx4[] gx4VarArr) {
        float f2;
        zz6 zz6Var;
        float f3 = -1.0f;
        for (gx4 gx4Var2 : gx4VarArr) {
            float f4 = gx4Var2.F;
            if (f4 != -1.0f) {
                f3 = Math.max(f3, f4);
            }
        }
        if (f3 == -1.0f && this.f0 != null) {
            ts4 ts4Var = this.k1;
            if (ts4Var.a() != -9223372036854775807L) {
                f3 = 1.0E9f / ((float) ts4Var.a());
            }
        }
        if (f3 == -1.0f) {
            f2 = -1.0f;
        } else {
            f2 = f3 * f;
        }
        if (this.I1 != null && (zz6Var = this.m0) != null) {
            int i = gx4Var.A;
            int i2 = gx4Var.B;
            float f5 = -3.4028235E38f;
            if (zz6Var.i) {
                float f6 = zz6Var.l;
                if (f6 != -3.4028235E38f && zz6Var.j == i && zz6Var.k == i2) {
                    f5 = f6;
                } else {
                    f5 = 1024.0f;
                    if (!zz6Var.g(i, i2, 1024.0d)) {
                        float f7 = 0.0f;
                        while (true) {
                            float f8 = f5 - f7;
                            if (Math.abs(f8) <= 5.0f) {
                                break;
                            }
                            float f9 = (f8 / 2.0f) + f7;
                            if (zz6Var.g(i, i2, f9)) {
                                f7 = f9;
                            } else {
                                f5 = f9;
                            }
                        }
                        f5 = f7;
                    }
                    zz6Var.l = f5;
                    zz6Var.j = i;
                    zz6Var.k = i2;
                }
            }
            if (f2 != -1.0f) {
                return Math.max(f2, f5);
            }
            return f5;
        }
        return f2;
    }

    public boolean V0(zz6 zz6Var) {
        if (Build.VERSION.SDK_INT >= 35 && zz6Var.h) {
            return true;
        }
        return false;
    }

    @Override
    public final ArrayList W(gx4 gx4Var, boolean z) {
        boolean z2 = this.R1;
        Context context = this.d1;
        List L0 = L0(context, gx4Var, z, z2);
        HashMap hashMap = i07.a;
        ArrayList arrayList = new ArrayList(L0);
        Collections.sort(arrayList, new g21(new d07(context, gx4Var, (byte) 0), (byte) 7));
        return arrayList;
    }

    public boolean W0(zz6 zz6Var) {
        if (!this.R1 && !J0(zz6Var.a)) {
            if (!zz6Var.f || cv8.b(this.d1)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void X0(vz6 vz6Var, int i) {
        Trace.beginSection("skipVideoBuffer");
        vz6Var.f(i);
        Trace.endSection();
        this.R0.f++;
    }

    public final void Y0(int i, int i2) {
        we3 we3Var = this.R0;
        we3Var.h += i;
        int i3 = i + i2;
        we3Var.g += i3;
        this.F1 += i3;
        int i4 = this.G1 + i3;
        this.G1 = i4;
        we3Var.i = Math.max(i4, we3Var.i);
        byte b = this.g1;
        if (b > 0 && this.F1 >= b) {
            Q0();
        }
    }

    @Override
    public final defpackage.fr Z(defpackage.zz6 r25, defpackage.gx4 r26, android.media.MediaCrypto r27, float r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n07.Z(zz6, gx4, android.media.MediaCrypto, float):fr");
    }

    public final void Z0(long j) {
        we3 we3Var = this.R0;
        we3Var.k += j;
        we3Var.l++;
        this.L1 += j;
        this.M1++;
    }

    @Override
    public final void a0(ze3 ze3Var) {
        ByteBuffer byteBuffer = ze3Var.f;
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
                    vz6 vz6Var = this.f0;
                    vz6Var.getClass();
                    Bundle bundle = new Bundle();
                    bundle.putByteArray("hdr10-plus-info", bArr);
                    vz6Var.setParameters(bundle);
                }
            } else if (Build.VERSION.SDK_INT >= 37) {
                byte[] bArr2 = gp2.a;
                int remaining = byteBuffer.remaining();
                byte[] bArr3 = gp2.d;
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
                        vz6 vz6Var2 = this.f0;
                        vz6Var2.getClass();
                        vz6Var2.setParameters(bundle2);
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
                                            vz6 vz6Var = this.f0;
                                            if (vz6Var != null && Build.VERSION.SDK_INT >= 35) {
                                                Bundle bundle = new Bundle();
                                                bundle.putInt("importance", Math.max(0, -this.Q1));
                                                vz6Var.setParameters(bundle);
                                                return;
                                            }
                                            return;
                                        case 17:
                                            Surface surface = this.y1;
                                            T0(null);
                                            obj.getClass();
                                            ((n07) obj).d(1, surface);
                                            return;
                                        case 18:
                                            if (this.I1 != null) {
                                                z = true;
                                            } else {
                                                z = false;
                                            }
                                            jca jcaVar = (jca) obj;
                                            this.I1 = jcaVar;
                                            if (jcaVar == null) {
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
                                e5b e5bVar = (e5b) obj;
                                if (e5bVar.a != 0 && e5bVar.b != 0) {
                                    this.A1 = e5bVar;
                                    z1d z1dVar = this.u1;
                                    if (z1dVar != null) {
                                        Surface surface2 = this.y1;
                                        surface2.getClass();
                                        z1dVar.f(surface2, e5bVar);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            obj.getClass();
                            List list = (List) obj;
                            if (list.equals(szc.a)) {
                                z1d z1dVar2 = this.u1;
                                if (z1dVar2 != null && z1dVar2.u()) {
                                    this.u1.d();
                                    return;
                                }
                                return;
                            }
                            this.x1 = list;
                            z1d z1dVar3 = this.u1;
                            if (z1dVar3 != null) {
                                z1dVar3.o(list);
                                return;
                            }
                            return;
                        }
                        obj.getClass();
                        int intValue = ((Integer) obj).intValue();
                        this.D1 = intValue;
                        z1d z1dVar4 = this.u1;
                        if (z1dVar4 != null) {
                            z1dVar4.k(intValue);
                            return;
                        }
                        yzc yzcVar = this.i1.b;
                        if (yzcVar.i != intValue) {
                            yzcVar.i = intValue;
                            yzcVar.c(true);
                            return;
                        }
                        return;
                    }
                    obj.getClass();
                    int intValue2 = ((Integer) obj).intValue();
                    this.C1 = intValue2;
                    vz6 vz6Var2 = this.f0;
                    if (vz6Var2 != null) {
                        vz6Var2.m(intValue2);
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
            izc izcVar = (izc) obj;
            this.U1 = izcVar;
            z1d z1dVar5 = this.u1;
            if (z1dVar5 != null) {
                z1dVar5.s(izcVar);
                return;
            }
            return;
        }
        T0(obj);
    }

    @Override
    public final void f() {
        z1d z1dVar = this.u1;
        if (z1dVar != null) {
            int i = this.w1;
            if (i != 0 && i != 1) {
                z1dVar.w();
                return;
            } else {
                this.w1 = 0;
                return;
            }
        }
        tzc tzcVar = this.i1;
        if (tzcVar.e == 0) {
            tzcVar.e = 1;
        }
    }

    @Override
    public final boolean f0(gx4 gx4Var) {
        z1d z1dVar = this.u1;
        if (z1dVar != null && !z1dVar.u()) {
            try {
                return this.u1.m(gx4Var);
            } catch (y1d e) {
                throw this.e(e, gx4Var, false, 7000);
            }
        }
        return true;
    }

    @Override
    public final void g0(Exception exc) {
        b2e.e("MediaCodecVideoRenderer", "Video codec error", exc);
        t7b t7bVar = this.f1;
        Handler handler = (Handler) t7bVar.b;
        if (handler != null) {
            handler.post(new yvc(t7bVar, exc, (byte) 16));
        }
    }

    @Override
    public final void h0(long j, long j2, String str) {
        String str2;
        boolean z;
        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr;
        t7b t7bVar = this.f1;
        Handler handler = (Handler) t7bVar.b;
        if (handler != null) {
            str2 = str;
            handler.post(new g60(t7bVar, str2, j, j2, (byte) 17));
        } else {
            str2 = str;
        }
        this.q1 = J0(str2);
        zz6 zz6Var = this.m0;
        zz6Var.getClass();
        boolean z2 = false;
        if (Build.VERSION.SDK_INT >= 29 && "video/x-vnd.on2.vp9".equals(zz6Var.b)) {
            MediaCodecInfo.CodecCapabilities codecCapabilities = zz6Var.d;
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
            zz6 zz6Var2 = this.m0;
            zz6Var2.getClass();
            if (zz6Var2.b.equals("video/av01")) {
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
    public final void i0(ep2 ep2Var) {
        t7b t7bVar = this.f1;
        Handler handler = (Handler) t7bVar.b;
        if (handler != null) {
            handler.post(new yvc(t7bVar, ep2Var, (byte) 14));
        }
    }

    @Override
    public final void j0(String str) {
        t7b t7bVar = this.f1;
        Handler handler = (Handler) t7bVar.b;
        if (handler != null) {
            handler.post(new yvc(t7bVar, str, (byte) 17));
        }
    }

    @Override
    public final df3 k0(yi4 yi4Var) {
        df3 k0 = super.k0(yi4Var);
        this.t1 = false;
        gx4 gx4Var = (gx4) yi4Var.c;
        gx4Var.getClass();
        t7b t7bVar = this.f1;
        Handler handler = (Handler) t7bVar.b;
        if (handler != null) {
            handler.post(new l1d(t7bVar, gx4Var, k0, (byte) 0));
        }
        uzc uzcVar = this.n1;
        if (uzcVar != null) {
            uzcVar.b();
        }
        return k0;
    }

    @Override
    public final boolean l() {
        if (this.N0) {
            z1d z1dVar = this.u1;
            if (z1dVar == null || z1dVar.c()) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void l0(gx4 gx4Var, MediaFormat mediaFormat) {
        int integer;
        int i;
        vz6 vz6Var = this.f0;
        if (vz6Var != null) {
            vz6Var.m(this.C1);
        }
        if (this.R1) {
            i = gx4Var.A;
            integer = gx4Var.B;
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
        float f = gx4Var.I;
        int i2 = gx4Var.G;
        if (i2 == 90 || i2 == 270) {
            f = 1.0f / f;
            int i3 = integer;
            integer = i;
            i = i3;
        }
        this.O1 = new a2d(f, i, integer);
        z1d z1dVar = this.u1;
        if (z1dVar != null && this.W1) {
            if (i > 0 && integer > 0) {
                fx4 a = gx4Var.a();
                a.z = i;
                a.A = integer;
                a.H = f;
                gx4 gx4Var2 = new gx4(a);
                int i4 = this.w1;
                List list = this.x1;
                if (list == null) {
                    zv4 zv4Var = x06.b;
                    list = zp9.e;
                }
                z1dVar.v(i4, this.S0.b, gx4Var2, list);
                this.w1 = 2;
            } else {
                return;
            }
        } else {
            float f2 = gx4Var.F;
            ts4 ts4Var = this.k1;
            ts4Var.f = f2;
            ts4Var.a.c();
            ts4Var.b.c();
            ts4Var.c = false;
            ts4Var.d = -9223372036854775807L;
            ts4Var.e = 0;
            ts4Var.c();
        }
        this.W1 = false;
    }

    @Override
    public final boolean m() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n07.m():boolean");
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
        t7b t7bVar = this.f1;
        this.P1 = null;
        R0();
        this.B1 = false;
        this.T1 = null;
        this.K1 = B0();
        try {
            super.o();
        } finally {
            t7bVar.u(this.R0);
            t7bVar.F(a2d.d);
        }
    }

    @Override
    public final void o0() {
        z1d z1dVar = this.u1;
        if (z1dVar != null) {
            z1dVar.b();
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
    public final void p0(ze3 ze3Var) {
        ByteBuffer byteBuffer;
        int i;
        int i2;
        ByteBuffer byteBuffer2;
        boolean z;
        rq2 rq2Var;
        zz6 zz6Var = this.m0;
        zz6Var.getClass();
        String str = zz6Var.b;
        if (str.equals("video/av01") && (byteBuffer2 = ze3Var.c) != null) {
            gx4 gx4Var = this.g0;
            if (gx4Var != null && (rq2Var = gx4Var.L) != null && rq2Var.e > 8) {
                z = true;
            } else {
                z = false;
            }
            if (this.t1 && !byteBuffer2.isReadOnly()) {
                l11.b(byteBuffer2, false);
            } else if (z && this.r1 && !byteBuffer2.isReadOnly()) {
                l11.b(byteBuffer2, true);
            }
            zl2 zl2Var = this.l1;
            if (zl2Var != null && ze3Var.isKeyFrame()) {
                int position = byteBuffer2.position();
                int limit = byteBuffer2.limit();
                byteBuffer2.limit(Math.min(limit, position + 500));
                ByteBuffer byteBuffer3 = (ByteBuffer) zl2Var.b;
                byteBuffer3.clear();
                byteBuffer3.put(byteBuffer2);
                byteBuffer3.flip();
                byteBuffer2.position(position);
                byteBuffer2.limit(limit);
            }
        } else if (str.equals("video/hevc") && (byteBuffer = ze3Var.c) != null && this.t1 && !byteBuffer.isReadOnly()) {
            ByteBuffer byteBuffer4 = ze3Var.c;
            int position2 = byteBuffer4.position();
            int limit2 = byteBuffer4.limit();
            if (limit2 - position2 >= 4) {
                while (position2 < limit2) {
                    int a = xbf.a(byteBuffer4, position2, limit2);
                    if (a == limit2 || (i = a + 3) >= limit2 || ((i2 = (byteBuffer4.get(i) & 126) >> 1) >= 0 && i2 <= 31)) {
                        break;
                    }
                    if (i2 == 39) {
                        int i3 = a + 5;
                        i = xbf.a(byteBuffer4, i3, limit2);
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
        int U = U(ze3Var);
        if ((Build.VERSION.SDK_INT < 34 || (U & 32) == 0) && !this.R1) {
            this.H1++;
        }
    }

    @Override
    public final void q(boolean z, boolean z2) {
        boolean z3;
        z1d z1dVar;
        this.R0 = new Object();
        gr9 gr9Var = this.d;
        gr9Var.getClass();
        boolean z4 = gr9Var.b;
        if (z4 && this.S1 == 0) {
            z3 = false;
        } else {
            z3 = true;
        }
        tjf.q(z3);
        if (this.R1 != z4) {
            this.R1 = z4;
            t0();
        }
        we3 we3Var = this.R0;
        t7b t7bVar = this.f1;
        Handler handler = (Handler) t7bVar.b;
        if (handler != null) {
            handler.post(new k1d(t7bVar, we3Var, (byte) 0));
        }
        boolean z5 = this.v1;
        tzc tzcVar = this.i1;
        if (!z5) {
            if (this.x1 != null && this.u1 == null) {
                it3 it3Var = new it3(this.d1, tzcVar);
                it3Var.a = true;
                long j = this.m1;
                long j2 = -9223372036854775807L;
                if (j != -9223372036854775807L) {
                    j2 = -j;
                }
                it3Var.c = j2;
                yzb yzbVar = this.h;
                yzbVar.getClass();
                it3Var.g = yzbVar;
                tjf.q(!it3Var.b);
                if (((qw7) it3Var.f) == null) {
                    it3Var.f = new qw7();
                }
                yv8 yv8Var = new yv8(it3Var);
                it3Var.b = true;
                if (1 >= yv8Var.z) {
                    yv8Var.z = 1;
                }
                SparseArray sparseArray = yv8Var.c;
                if (swc.l(sparseArray, 0)) {
                    z1dVar = (z1d) sparseArray.get(0);
                } else {
                    vv8 vv8Var = new vv8(yv8Var, yv8Var.a);
                    yv8Var.h.add(vv8Var);
                    sparseArray.put(0, vv8Var);
                    z1dVar = vv8Var;
                }
                this.u1 = z1dVar;
            }
            this.v1 = true;
        }
        z1d z1dVar2 = this.u1;
        if (z1dVar2 != null) {
            z1dVar2.t(new ci3(this));
            izc izcVar = this.U1;
            if (izcVar != null) {
                this.u1.s(izcVar);
            }
            if (this.y1 != null && !this.A1.equals(e5b.c)) {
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
        yzb yzbVar2 = this.h;
        yzbVar2.getClass();
        tzcVar.k = yzbVar2;
        tzcVar.e(!z2 ? 1 : 0);
    }

    @Override
    public final void r(long j, boolean z, boolean z2) {
        z1d z1dVar = this.u1;
        if (z1dVar != null && !z) {
            z1dVar.n(true);
        }
        if (z2) {
            this.J1 = j;
        }
        super.r(j, z, z2);
        z1d z1dVar2 = this.u1;
        tzc tzcVar = this.i1;
        if (z1dVar2 == null) {
            tzcVar.b.b();
            tzcVar.f = -9223372036854775807L;
            tzcVar.e = Math.min(tzcVar.e, 1);
            tzcVar.h = -9223372036854775807L;
            tzcVar.m = false;
        }
        uzc uzcVar = this.n1;
        if (uzcVar != null) {
            uzcVar.b();
        }
        if (z) {
            z1d z1dVar3 = this.u1;
            if (z1dVar3 != null) {
                z1dVar3.q(false);
            } else {
                tzcVar.c(false);
            }
        }
        R0();
        this.G1 = 0;
    }

    @Override
    public final boolean r0(long j, long j2, vz6 vz6Var, ByteBuffer byteBuffer, int i, int i2, int i3, long j3, boolean z, boolean z2, gx4 gx4Var) {
        boolean z3;
        ts4 ts4Var;
        vz6Var.getClass();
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
            ts4Var = this.k1;
            if (l == null || l.longValue() >= j3) {
                break;
            }
            priorityQueue.poll();
            ts4Var.b(1000 * l.longValue());
            if (l.longValue() >= this.x && !z3) {
                i4++;
            } else {
                i5++;
            }
        }
        Y0(i4, 0);
        this.R0.d += i5;
        ts4Var.b(j3 * 1000);
        z1d z1dVar = this.u1;
        if (z1dVar != null) {
            if (z && !z2) {
                X0(vz6Var, i);
                return true;
            }
            return z1dVar.g(j3, new k07(this, vz6Var, i, j4));
        }
        int a = this.i1.a(j3, j, j2, this.S0.b, z, z2, ts4Var.a(), ts4Var.h, this.j1);
        n11 n11Var = this.j1;
        uzc uzcVar = this.n1;
        if (uzcVar != null && a != 5 && a != 4) {
            uzcVar.a(j3, n11Var.a);
        }
        if (a != 0) {
            if (a != 1) {
                if (a != 2) {
                    if (a != 3) {
                        if (a != 4 && a != 5) {
                            qac.g(String.valueOf(a));
                            return false;
                        }
                        return false;
                    }
                    X0(vz6Var, i);
                    Z0(n11Var.a);
                    return true;
                }
                Trace.beginSection("dropVideoBuffer");
                vz6Var.f(i);
                Trace.endSection();
                Y0(0, 1);
                Z0(n11Var.a);
                return true;
            }
            long j5 = n11Var.b;
            long j6 = n11Var.a;
            if (j5 == this.N1) {
                X0(vz6Var, i);
            } else {
                izc izcVar = this.U1;
                if (izcVar != null) {
                    izcVar.a(j4, j5, gx4Var, this.h0);
                }
                S0(vz6Var, i, j5);
            }
            Z0(j6);
            this.N1 = j5;
            return true;
        }
        this.h.getClass();
        long nanoTime = System.nanoTime();
        izc izcVar2 = this.U1;
        if (izcVar2 != null) {
            izcVar2.a(j4, nanoTime, gx4Var, this.h0);
        }
        S0(vz6Var, i, nanoTime);
        Z0(n11Var.a);
        return true;
    }

    @Override
    public final void t() {
        z1d z1dVar = this.u1;
        if (z1dVar != null && this.e1) {
            z1dVar.release();
        }
    }

    @Override
    public final void u0() {
        z1d z1dVar = this.u1;
        if (z1dVar != null) {
            z1dVar.b();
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
            yw2.D(this.a0, null);
            this.a0 = null;
        } finally {
            this.v1 = false;
            this.V1 = -9223372036854775807L;
            this.t1 = false;
            cv8 cv8Var = this.z1;
            if (cv8Var != null) {
                cv8Var.release();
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
        z1d z1dVar = this.u1;
        if (z1dVar != null) {
            z1dVar.i();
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
        zl2 zl2Var = this.l1;
        if (zl2Var != null) {
            zl2Var.c = null;
            ByteBuffer byteBuffer = (ByteBuffer) zl2Var.b;
            byteBuffer.position(byteBuffer.limit());
        }
    }

    @Override
    public final void x() {
        Q0();
        int i = this.M1;
        if (i != 0) {
            long j = this.L1;
            t7b t7bVar = this.f1;
            Handler handler = (Handler) t7bVar.b;
            if (handler != null) {
                handler.post(new j1d(t7bVar, j, i));
            }
            this.L1 = 0L;
            this.M1 = 0;
        }
        z1d z1dVar = this.u1;
        if (z1dVar != null) {
            z1dVar.h();
        } else {
            tzc tzcVar = this.i1;
            tzcVar.d = false;
            tzcVar.h = -9223372036854775807L;
            yzc yzcVar = tzcVar.b;
            yzcVar.d = false;
            vzc vzcVar = yzcVar.c;
            if (vzcVar != null) {
                vzcVar.b();
            }
            yzcVar.a();
        }
        uzc uzcVar = this.n1;
        if (uzcVar != null) {
            uzcVar.b();
        }
    }

    @Override
    public final void y(gx4[] gx4VarArr, long j, long j2, qc7 qc7Var) {
        super.y(gx4VarArr, j, j2, qc7Var);
        uzc uzcVar = this.n1;
        if (uzcVar != null) {
            uzcVar.b();
        }
    }
}
