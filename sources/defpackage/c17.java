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
public class c17 extends r07 {
    public static final int[] Y1 = {1920, 1600, 1440, 1280, 960, 854, 640, 540, 480};
    public static boolean Z1;
    public static boolean a2;
    public d6b A1;
    public boolean B1;
    public int C1;
    public int D1;
    public long E1;
    public int F1;
    public int G1;
    public int H1;
    public jda I1;
    public long J1;
    public boolean K1;
    public long L1;
    public int M1;
    public long N1;
    public l3d O1;
    public l3d P1;
    public int Q1;
    public boolean R1;
    public int S1;
    public b17 T1;
    public u0d U1;
    public long V1;
    public boolean W1;
    public int X1;
    public final Context d1;
    public final boolean e1;
    public final s8b f1;
    public final byte g1;
    public final boolean h1;
    public final f1d i1;
    public final o11 j1;
    public final vs4 k1;
    public final bm2 l1;
    public final long m1;
    public final g1d n1;
    public final PriorityQueue o1;
    public lf0 p1;
    public boolean q1;
    public boolean r1;
    public boolean s1;
    public boolean t1;
    public k3d u1;
    public boolean v1;
    public int w1;
    public List x1;
    public Surface y1;
    public cw8 z1;

    public c17(defpackage.a17 r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c17.<init>(a17):void");
    }

    public static boolean J0(java.lang.String r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c17.J0(java.lang.String):boolean");
    }

    public static int K0(defpackage.o07 r11, defpackage.ix4 r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c17.K0(o07, ix4):int");
    }

    public static List L0(Context context, ix4 ix4Var, boolean z, boolean z2) {
        List e;
        String str = ix4Var.t;
        if (str == null) {
            bw4 bw4Var = b16.b;
            return zq9.e;
        }
        if (Build.VERSION.SDK_INT >= 26 && "video/dolby-vision".equals(str) && !f36.b(context)) {
            String c = x07.c(ix4Var);
            if (c == null) {
                bw4 bw4Var2 = b16.b;
                e = zq9.e;
            } else {
                e = x07.e(c, z, z2);
            }
            if (!e.isEmpty()) {
                return e;
            }
        }
        return x07.g(ix4Var, z, z2);
    }

    public static int M0(o07 o07Var, ix4 ix4Var) {
        int i = ix4Var.u;
        List list = ix4Var.w;
        if (i != -1) {
            int size = list.size();
            int i2 = 0;
            for (int i3 = 0; i3 < size; i3++) {
                i2 += ((byte[]) list.get(i3)).length;
            }
            return ix4Var.u + i2;
        }
        return K0(o07Var, ix4Var);
    }

    @Override
    public final boolean A0(defpackage.bf3 r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c17.A0(bf3):boolean");
    }

    @Override
    public final void B(long j, long j2) {
        k3d k3dVar = this.u1;
        if (k3dVar != null) {
            try {
                k3dVar.p(j, j2);
            } catch (j3d e) {
                throw e(e, e.a, false, 7001);
            }
        }
        super.B(j, j2);
    }

    @Override
    public final boolean B0() {
        boolean z;
        if (this.H0) {
            ix4 ix4Var = this.g0;
            long j = this.L;
            if (j != -9223372036854775807L) {
                if (this.X0 + 1 + j <= Long.MAX_VALUE - (this.S0.c + j)) {
                    z = false;
                    if (this.I1 != null || this.K1 || this.R1 || ((ix4Var != null && ix4Var.v > 0) || z || this.S0.h != -9223372036854775807L)) {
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
    public final boolean C0(o07 o07Var) {
        return O0(o07Var);
    }

    @Override
    public final boolean D0() {
        o07 o07Var = this.m0;
        if (this.u1 != null && o07Var != null) {
            String str = o07Var.a;
            if (str.equals("c2.mtk.avc.decoder") || str.equals("c2.mtk.hevc.decoder") || str.equals("c2.mtk.vp9.decoder")) {
                return true;
            }
        }
        return super.D0();
    }

    @Override
    public final void E(float f, float f2) {
        super.E(f, f2);
        k3d k3dVar = this.u1;
        if (k3dVar != null) {
            k3dVar.e(f);
        } else {
            this.i1.g(f);
        }
        g1d g1dVar = this.n1;
        if (g1dVar != null) {
            g1dVar.c(f);
        }
    }

    @Override
    public final int F0(ix4 ix4Var) {
        boolean z;
        boolean z2;
        int i;
        int i2;
        int i3;
        int i4;
        int i5 = 0;
        if (!zt7.m(ix4Var.t)) {
            return dg9.b(0, 0, 0, 0);
        }
        if (ix4Var.x != null) {
            z = true;
        } else {
            z = false;
        }
        Context context = this.d1;
        List L0 = L0(context, ix4Var, z, false);
        if (z && L0.isEmpty()) {
            L0 = L0(context, ix4Var, false, false);
        }
        if (L0.isEmpty()) {
            return dg9.b(1, 0, 0, 0);
        }
        int i6 = ix4Var.X;
        if (i6 != 0 && i6 != 2) {
            return dg9.b(2, 0, 0, 0);
        }
        o07 o07Var = (o07) L0.get(0);
        boolean e = o07Var.e(context, ix4Var);
        if (!e) {
            for (int i7 = 1; i7 < L0.size(); i7++) {
                o07 o07Var2 = (o07) L0.get(i7);
                if (o07Var2.e(context, ix4Var)) {
                    z2 = false;
                    e = true;
                    o07Var = o07Var2;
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
        if (o07Var.f(ix4Var)) {
            i2 = 16;
        } else {
            i2 = 8;
        }
        if (o07Var.g) {
            i3 = 64;
        } else {
            i3 = 0;
        }
        if (z2) {
            i4 = 128;
        } else {
            i4 = 0;
        }
        if (Build.VERSION.SDK_INT >= 26 && "video/dolby-vision".equals(ix4Var.t) && !f36.b(context)) {
            i4 = 256;
        }
        if (e) {
            List L02 = L0(context, ix4Var, z, true);
            if (!L02.isEmpty()) {
                HashMap hashMap = x07.a;
                ArrayList arrayList = new ArrayList(L02);
                Collections.sort(arrayList, new i21(new s07(context, ix4Var, (byte) 0), (byte) 6));
                o07 o07Var3 = (o07) arrayList.get(0);
                if (o07Var3.e(context, ix4Var) && o07Var3.f(ix4Var)) {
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
    public final ff3 M(o07 o07Var, ix4 ix4Var, ix4 ix4Var2, boolean z) {
        byte b;
        int i;
        ff3 b2 = o07Var.b(ix4Var, ix4Var2);
        float f = ix4Var.F;
        float f2 = ix4Var2.F;
        int i2 = b2.e;
        lf0 lf0Var = this.p1;
        lf0Var.getClass();
        if (ix4Var2.A > lf0Var.a || ix4Var2.B > lf0Var.b) {
            i2 |= 256;
        }
        if (M0(o07Var, ix4Var2) > lf0Var.c) {
            i2 |= 64;
        }
        if (this.D1 != Integer.MIN_VALUE && (i = Build.VERSION.SDK_INT) < 31 && ((i != 30 || Build.MODEL.startsWith("MiTV")) && f != -1.0f && f2 != -1.0f && (!o07Var.f || !z))) {
            float max = Math.max(f2, f) / Math.min(f2, f);
            if (Math.abs(max - Math.round(max)) > 0.01f) {
                i2 |= 65536;
            }
        }
        int i3 = i2;
        String str = o07Var.a;
        if (i3 != 0) {
            b = 0;
        } else {
            b = b2.d;
        }
        return new ff3(str, ix4Var, ix4Var2, b, i3);
    }

    @Override
    public final n07 N(IllegalStateException illegalStateException, o07 o07Var) {
        Surface surface = this.y1;
        n07 n07Var = new n07(illegalStateException, o07Var);
        System.identityHashCode(surface);
        if (surface != null) {
            surface.isValid();
        }
        return n07Var;
    }

    public final android.view.Surface N0(defpackage.o07 r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c17.N0(o07):android.view.Surface");
    }

    public final boolean O0(o07 o07Var) {
        if (this.u1 == null) {
            Surface surface = this.y1;
            if ((surface == null || !surface.isValid()) && !V0(o07Var) && !W0(o07Var)) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final boolean P0(bf3 bf3Var) {
        if (!k() && !bf3Var.isLastSample()) {
            long j = this.L;
            if (j != -9223372036854775807L && j - (bf3Var.e - this.S0.c) > 100000) {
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
            s8b s8bVar = this.f1;
            Handler handler = (Handler) s8bVar.b;
            if (handler != null) {
                handler.post(new v2d(s8bVar, i, j));
            }
            this.F1 = 0;
            this.E1 = elapsedRealtime;
        }
    }

    public final void R0() {
        k07 k07Var;
        if (this.R1 && (k07Var = this.f0) != null) {
            this.T1 = new b17(this, k07Var);
            if (Build.VERSION.SDK_INT >= 33) {
                Bundle bundle = new Bundle();
                bundle.putInt("tunnel-peek", 1);
                k07Var.setParameters(bundle);
            }
        }
    }

    public final void S0(k07 k07Var, int i, long j) {
        Surface surface;
        Trace.beginSection("releaseOutputBuffer");
        k07Var.i(i, j);
        Trace.endSection();
        this.R0.e++;
        boolean z = false;
        this.G1 = 0;
        if (this.u1 == null) {
            l3d l3dVar = this.O1;
            boolean equals = l3dVar.equals(l3d.d);
            s8b s8bVar = this.f1;
            if (!equals && !l3dVar.equals(this.P1)) {
                this.P1 = l3dVar;
                s8bVar.F(l3dVar);
            }
            f1d f1dVar = this.i1;
            if (f1dVar.e != 3) {
                z = true;
            }
            f1dVar.e = 3;
            f1dVar.k.getClass();
            f1dVar.g = ayc.X(SystemClock.elapsedRealtime());
            if (z && (surface = this.y1) != null) {
                s8bVar.D(surface);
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
        s8b s8bVar = this.f1;
        if (surface2 != surface) {
            this.y1 = surface;
            k3d k3dVar = this.u1;
            f1d f1dVar = this.i1;
            if (k3dVar == null) {
                f1dVar.f(surface);
            }
            boolean z = false;
            this.B1 = false;
            byte b = this.n;
            k07 k07Var = this.f0;
            if (k07Var != null) {
                if (this.u1 == null) {
                    o07 o07Var = this.m0;
                    o07Var.getClass();
                    if (O0(o07Var) && !this.q1) {
                        Surface N0 = N0(o07Var);
                        if (N0 != null) {
                            try {
                                k07Var.n(N0);
                            } catch (Throwable th) {
                                th.printStackTrace();
                                throw new IllegalArgumentException(th);
                            }
                        } else if (Build.VERSION.SDK_INT >= 35) {
                            k07Var.g();
                        } else {
                            w5c.e();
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
                l3d l3dVar = this.P1;
                if (l3dVar != null) {
                    s8bVar.F(l3dVar);
                }
            } else {
                this.P1 = null;
                k3d k3dVar2 = this.u1;
                if (k3dVar2 != null) {
                    k3dVar2.l();
                }
            }
            if (b == 2) {
                k3d k3dVar3 = this.u1;
                if (k3dVar3 != null) {
                    k3dVar3.q(z);
                } else {
                    f1dVar.c(z);
                }
            }
            R0();
        } else if (surface != null) {
            l3d l3dVar2 = this.P1;
            if (l3dVar2 != null) {
                s8bVar.F(l3dVar2);
            }
            Surface surface3 = this.y1;
            if (surface3 != null && this.B1) {
                s8bVar.D(surface3);
            }
        }
    }

    @Override
    public final int U(bf3 bf3Var) {
        if (Build.VERSION.SDK_INT >= 34) {
            if ((this.I1 != null || this.R1) && bf3Var.e < this.x && !P0(bf3Var)) {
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
        ye3 ye3Var = this.R0;
        if (z2) {
            int i3 = ye3Var.d + F;
            ye3Var.f += this.H1;
            ye3Var.d = i3 + i + i2;
        } else {
            ye3Var.j++;
            Y0(F + i, this.H1);
            this.R0.d += i2;
        }
        if (S()) {
            d0();
        }
        k3d k3dVar = this.u1;
        if (k3dVar != null) {
            k3dVar.n(false);
        }
        return true;
    }

    @Override
    public final float V(float f, ix4 ix4Var, ix4[] ix4VarArr) {
        float f2;
        o07 o07Var;
        float f3 = -1.0f;
        for (ix4 ix4Var2 : ix4VarArr) {
            float f4 = ix4Var2.F;
            if (f4 != -1.0f) {
                f3 = Math.max(f3, f4);
            }
        }
        if (f3 == -1.0f && this.f0 != null) {
            vs4 vs4Var = this.k1;
            if (vs4Var.a() != -9223372036854775807L) {
                f3 = 1.0E9f / ((float) vs4Var.a());
            }
        }
        if (f3 == -1.0f) {
            f2 = -1.0f;
        } else {
            f2 = f3 * f;
        }
        if (this.I1 != null && (o07Var = this.m0) != null) {
            int i = ix4Var.A;
            int i2 = ix4Var.B;
            float f5 = -3.4028235E38f;
            if (o07Var.i) {
                float f6 = o07Var.l;
                if (f6 != -3.4028235E38f && o07Var.j == i && o07Var.k == i2) {
                    f5 = f6;
                } else {
                    f5 = 1024.0f;
                    if (!o07Var.g(i, i2, 1024.0d)) {
                        float f7 = 0.0f;
                        while (true) {
                            float f8 = f5 - f7;
                            if (Math.abs(f8) <= 5.0f) {
                                break;
                            }
                            float f9 = (f8 / 2.0f) + f7;
                            if (o07Var.g(i, i2, f9)) {
                                f7 = f9;
                            } else {
                                f5 = f9;
                            }
                        }
                        f5 = f7;
                    }
                    o07Var.l = f5;
                    o07Var.j = i;
                    o07Var.k = i2;
                }
            }
            if (f2 != -1.0f) {
                return Math.max(f2, f5);
            }
            return f5;
        }
        return f2;
    }

    public boolean V0(o07 o07Var) {
        if (Build.VERSION.SDK_INT >= 35 && o07Var.h) {
            return true;
        }
        return false;
    }

    @Override
    public final ArrayList W(ix4 ix4Var, boolean z) {
        boolean z2 = this.R1;
        Context context = this.d1;
        List L0 = L0(context, ix4Var, z, z2);
        HashMap hashMap = x07.a;
        ArrayList arrayList = new ArrayList(L0);
        Collections.sort(arrayList, new i21(new s07(context, ix4Var, (byte) 0), (byte) 6));
        return arrayList;
    }

    public boolean W0(o07 o07Var) {
        if (!this.R1 && !J0(o07Var.a)) {
            if (!o07Var.f || cw8.b(this.d1)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void X0(k07 k07Var, int i) {
        Trace.beginSection("skipVideoBuffer");
        k07Var.f(i);
        Trace.endSection();
        this.R0.f++;
    }

    public final void Y0(int i, int i2) {
        ye3 ye3Var = this.R0;
        ye3Var.h += i;
        int i3 = i + i2;
        ye3Var.g += i3;
        this.F1 += i3;
        int i4 = this.G1 + i3;
        this.G1 = i4;
        ye3Var.i = Math.max(i4, ye3Var.i);
        byte b = this.g1;
        if (b > 0 && this.F1 >= b) {
            Q0();
        }
    }

    @Override
    public final defpackage.fr Z(defpackage.o07 r25, defpackage.ix4 r26, android.media.MediaCrypto r27, float r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c17.Z(o07, ix4, android.media.MediaCrypto, float):fr");
    }

    public final void Z0(long j) {
        ye3 ye3Var = this.R0;
        ye3Var.k += j;
        ye3Var.l++;
        this.L1 += j;
        this.M1++;
    }

    @Override
    public final void a0(bf3 bf3Var) {
        ByteBuffer byteBuffer = bf3Var.f;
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
                    k07 k07Var = this.f0;
                    k07Var.getClass();
                    Bundle bundle = new Bundle();
                    bundle.putByteArray("hdr10-plus-info", bArr);
                    k07Var.setParameters(bundle);
                }
            } else if (Build.VERSION.SDK_INT >= 37) {
                byte[] bArr2 = ip2.a;
                int remaining = byteBuffer.remaining();
                byte[] bArr3 = ip2.d;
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
                        k07 k07Var2 = this.f0;
                        k07Var2.getClass();
                        k07Var2.setParameters(bundle2);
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
                                            k07 k07Var = this.f0;
                                            if (k07Var != null && Build.VERSION.SDK_INT >= 35) {
                                                Bundle bundle = new Bundle();
                                                bundle.putInt("importance", Math.max(0, -this.Q1));
                                                k07Var.setParameters(bundle);
                                                return;
                                            }
                                            return;
                                        case 17:
                                            Surface surface = this.y1;
                                            T0(null);
                                            obj.getClass();
                                            ((c17) obj).d(1, surface);
                                            return;
                                        case 18:
                                            if (this.I1 != null) {
                                                z = true;
                                            } else {
                                                z = false;
                                            }
                                            jda jdaVar = (jda) obj;
                                            this.I1 = jdaVar;
                                            if (jdaVar == null) {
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
                                d6b d6bVar = (d6b) obj;
                                if (d6bVar.a != 0 && d6bVar.b != 0) {
                                    this.A1 = d6bVar;
                                    k3d k3dVar = this.u1;
                                    if (k3dVar != null) {
                                        Surface surface2 = this.y1;
                                        surface2.getClass();
                                        k3dVar.f(surface2, d6bVar);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            obj.getClass();
                            List list = (List) obj;
                            if (list.equals(e1d.a)) {
                                k3d k3dVar2 = this.u1;
                                if (k3dVar2 != null && k3dVar2.u()) {
                                    this.u1.d();
                                    return;
                                }
                                return;
                            }
                            this.x1 = list;
                            k3d k3dVar3 = this.u1;
                            if (k3dVar3 != null) {
                                k3dVar3.o(list);
                                return;
                            }
                            return;
                        }
                        obj.getClass();
                        int intValue = ((Integer) obj).intValue();
                        this.D1 = intValue;
                        k3d k3dVar4 = this.u1;
                        if (k3dVar4 != null) {
                            k3dVar4.k(intValue);
                            return;
                        }
                        k1d k1dVar = this.i1.b;
                        if (k1dVar.i != intValue) {
                            k1dVar.i = intValue;
                            k1dVar.c(true);
                            return;
                        }
                        return;
                    }
                    obj.getClass();
                    int intValue2 = ((Integer) obj).intValue();
                    this.C1 = intValue2;
                    k07 k07Var2 = this.f0;
                    if (k07Var2 != null) {
                        k07Var2.m(intValue2);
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
            u0d u0dVar = (u0d) obj;
            this.U1 = u0dVar;
            k3d k3dVar5 = this.u1;
            if (k3dVar5 != null) {
                k3dVar5.s(u0dVar);
                return;
            }
            return;
        }
        T0(obj);
    }

    @Override
    public final void f() {
        k3d k3dVar = this.u1;
        if (k3dVar != null) {
            int i = this.w1;
            if (i != 0 && i != 1) {
                k3dVar.w();
                return;
            } else {
                this.w1 = 0;
                return;
            }
        }
        f1d f1dVar = this.i1;
        if (f1dVar.e == 0) {
            f1dVar.e = 1;
        }
    }

    @Override
    public final boolean f0(ix4 ix4Var) {
        k3d k3dVar = this.u1;
        if (k3dVar != null && !k3dVar.u()) {
            try {
                return this.u1.m(ix4Var);
            } catch (j3d e) {
                throw this.e(e, ix4Var, false, 7000);
            }
        }
        return true;
    }

    @Override
    public final void g0(Exception exc) {
        j3e.e("MediaCodecVideoRenderer", "Video codec error", exc);
        s8b s8bVar = this.f1;
        Handler handler = (Handler) s8bVar.b;
        if (handler != null) {
            handler.post(new fxc(s8bVar, exc, (byte) 19));
        }
    }

    @Override
    public final void h0(long j, long j2, String str) {
        String str2;
        boolean z;
        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr;
        s8b s8bVar = this.f1;
        Handler handler = (Handler) s8bVar.b;
        if (handler != null) {
            str2 = str;
            handler.post(new g60(s8bVar, str2, j, j2, (byte) 17));
        } else {
            str2 = str;
        }
        this.q1 = J0(str2);
        o07 o07Var = this.m0;
        o07Var.getClass();
        boolean z2 = false;
        if (Build.VERSION.SDK_INT >= 29 && "video/x-vnd.on2.vp9".equals(o07Var.b)) {
            MediaCodecInfo.CodecCapabilities codecCapabilities = o07Var.d;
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
            o07 o07Var2 = this.m0;
            o07Var2.getClass();
            if (o07Var2.b.equals("video/av01")) {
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
    public final void i0(gp2 gp2Var) {
        s8b s8bVar = this.f1;
        Handler handler = (Handler) s8bVar.b;
        if (handler != null) {
            handler.post(new fxc(s8bVar, gp2Var, (byte) 17));
        }
    }

    @Override
    public final void j0(String str) {
        s8b s8bVar = this.f1;
        Handler handler = (Handler) s8bVar.b;
        if (handler != null) {
            handler.post(new fxc(s8bVar, str, (byte) 20));
        }
    }

    @Override
    public final ff3 k0(aj4 aj4Var) {
        ff3 k0 = super.k0(aj4Var);
        this.t1 = false;
        ix4 ix4Var = (ix4) aj4Var.c;
        ix4Var.getClass();
        s8b s8bVar = this.f1;
        Handler handler = (Handler) s8bVar.b;
        if (handler != null) {
            handler.post(new d0d(s8bVar, ix4Var, k0, (byte) 3));
        }
        g1d g1dVar = this.n1;
        if (g1dVar != null) {
            g1dVar.b();
        }
        return k0;
    }

    @Override
    public final boolean l() {
        if (this.N0) {
            k3d k3dVar = this.u1;
            if (k3dVar == null || k3dVar.c()) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void l0(ix4 ix4Var, MediaFormat mediaFormat) {
        int integer;
        int i;
        k07 k07Var = this.f0;
        if (k07Var != null) {
            k07Var.m(this.C1);
        }
        if (this.R1) {
            i = ix4Var.A;
            integer = ix4Var.B;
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
        float f = ix4Var.I;
        int i2 = ix4Var.G;
        if (i2 == 90 || i2 == 270) {
            f = 1.0f / f;
            int i3 = integer;
            integer = i;
            i = i3;
        }
        this.O1 = new l3d(f, i, integer);
        k3d k3dVar = this.u1;
        if (k3dVar != null && this.W1) {
            if (i > 0 && integer > 0) {
                hx4 a = ix4Var.a();
                a.z = i;
                a.A = integer;
                a.H = f;
                ix4 ix4Var2 = new ix4(a);
                int i4 = this.w1;
                List list = this.x1;
                if (list == null) {
                    bw4 bw4Var = b16.b;
                    list = zq9.e;
                }
                k3dVar.v(i4, this.S0.b, ix4Var2, list);
                this.w1 = 2;
            } else {
                return;
            }
        } else {
            float f2 = ix4Var.F;
            vs4 vs4Var = this.k1;
            vs4Var.f = f2;
            vs4Var.a.c();
            vs4Var.b.c();
            vs4Var.c = false;
            vs4Var.d = -9223372036854775807L;
            vs4Var.e = 0;
            vs4Var.c();
        }
        this.W1 = false;
    }

    @Override
    public final boolean m() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c17.m():boolean");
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
        s8b s8bVar = this.f1;
        this.P1 = null;
        R0();
        this.B1 = false;
        this.T1 = null;
        this.K1 = B0();
        try {
            super.o();
        } finally {
            s8bVar.u(this.R0);
            s8bVar.F(l3d.d);
        }
    }

    @Override
    public final void o0() {
        k3d k3dVar = this.u1;
        if (k3dVar != null) {
            k3dVar.b();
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
    public final void p0(bf3 bf3Var) {
        ByteBuffer byteBuffer;
        int i;
        int i2;
        ByteBuffer byteBuffer2;
        boolean z;
        tq2 tq2Var;
        o07 o07Var = this.m0;
        o07Var.getClass();
        String str = o07Var.b;
        if (str.equals("video/av01") && (byteBuffer2 = bf3Var.c) != null) {
            ix4 ix4Var = this.g0;
            if (ix4Var != null && (tq2Var = ix4Var.L) != null && tq2Var.e > 8) {
                z = true;
            } else {
                z = false;
            }
            if (this.t1 && !byteBuffer2.isReadOnly()) {
                m11.b(byteBuffer2, false);
            } else if (z && this.r1 && !byteBuffer2.isReadOnly()) {
                m11.b(byteBuffer2, true);
            }
            bm2 bm2Var = this.l1;
            if (bm2Var != null && bf3Var.isKeyFrame()) {
                int position = byteBuffer2.position();
                int limit = byteBuffer2.limit();
                byteBuffer2.limit(Math.min(limit, position + 500));
                ByteBuffer byteBuffer3 = (ByteBuffer) bm2Var.b;
                byteBuffer3.clear();
                byteBuffer3.put(byteBuffer2);
                byteBuffer3.flip();
                byteBuffer2.position(position);
                byteBuffer2.limit(limit);
            }
        } else if (str.equals("video/hevc") && (byteBuffer = bf3Var.c) != null && this.t1 && !byteBuffer.isReadOnly()) {
            ByteBuffer byteBuffer4 = bf3Var.c;
            int position2 = byteBuffer4.position();
            int limit2 = byteBuffer4.limit();
            if (limit2 - position2 >= 4) {
                while (position2 < limit2) {
                    int a = bdf.a(byteBuffer4, position2, limit2);
                    if (a == limit2 || (i = a + 3) >= limit2 || ((i2 = (byteBuffer4.get(i) & 126) >> 1) >= 0 && i2 <= 31)) {
                        break;
                    }
                    if (i2 == 39) {
                        int i3 = a + 5;
                        i = bdf.a(byteBuffer4, i3, limit2);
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
        int U = U(bf3Var);
        if ((Build.VERSION.SDK_INT < 34 || (U & 32) == 0) && !this.R1) {
            this.H1++;
        }
    }

    @Override
    public final void q(boolean z, boolean z2) {
        boolean z3;
        k3d k3dVar;
        this.R0 = new Object();
        gs9 gs9Var = this.d;
        gs9Var.getClass();
        boolean z4 = gs9Var.b;
        if (z4 && this.S1 == 0) {
            z3 = false;
        } else {
            z3 = true;
        }
        alf.q(z3);
        if (this.R1 != z4) {
            this.R1 = z4;
            t0();
        }
        ye3 ye3Var = this.R0;
        s8b s8bVar = this.f1;
        Handler handler = (Handler) s8bVar.b;
        if (handler != null) {
            handler.post(new w2d(s8bVar, ye3Var, (byte) 0));
        }
        boolean z5 = this.v1;
        f1d f1dVar = this.i1;
        if (!z5) {
            if (this.x1 != null && this.u1 == null) {
                kt3 kt3Var = new kt3(this.d1, f1dVar);
                kt3Var.a = true;
                long j = this.m1;
                long j2 = -9223372036854775807L;
                if (j != -9223372036854775807L) {
                    j2 = -j;
                }
                kt3Var.c = j2;
                f1c f1cVar = this.h;
                f1cVar.getClass();
                kt3Var.g = f1cVar;
                alf.q(!kt3Var.b);
                if (((ex7) kt3Var.f) == null) {
                    kt3Var.f = new ex7();
                }
                yw8 yw8Var = new yw8(kt3Var);
                kt3Var.b = true;
                if (1 >= yw8Var.z) {
                    yw8Var.z = 1;
                }
                SparseArray sparseArray = yw8Var.c;
                if (ayc.l(sparseArray, 0)) {
                    k3dVar = (k3d) sparseArray.get(0);
                } else {
                    vw8 vw8Var = new vw8(yw8Var, yw8Var.a);
                    yw8Var.h.add(vw8Var);
                    sparseArray.put(0, vw8Var);
                    k3dVar = vw8Var;
                }
                this.u1 = k3dVar;
            }
            this.v1 = true;
        }
        k3d k3dVar2 = this.u1;
        if (k3dVar2 != null) {
            k3dVar2.t(new ei3(this));
            u0d u0dVar = this.U1;
            if (u0dVar != null) {
                this.u1.s(u0dVar);
            }
            if (this.y1 != null && !this.A1.equals(d6b.c)) {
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
        f1c f1cVar2 = this.h;
        f1cVar2.getClass();
        f1dVar.k = f1cVar2;
        f1dVar.e(!z2 ? 1 : 0);
    }

    @Override
    public final void r(long j, boolean z, boolean z2) {
        k3d k3dVar = this.u1;
        if (k3dVar != null && !z) {
            k3dVar.n(true);
        }
        if (z2) {
            this.J1 = j;
        }
        super.r(j, z, z2);
        k3d k3dVar2 = this.u1;
        f1d f1dVar = this.i1;
        if (k3dVar2 == null) {
            f1dVar.b.b();
            f1dVar.f = -9223372036854775807L;
            f1dVar.e = Math.min(f1dVar.e, 1);
            f1dVar.h = -9223372036854775807L;
            f1dVar.m = false;
        }
        g1d g1dVar = this.n1;
        if (g1dVar != null) {
            g1dVar.b();
        }
        if (z) {
            k3d k3dVar3 = this.u1;
            if (k3dVar3 != null) {
                k3dVar3.q(false);
            } else {
                f1dVar.c(false);
            }
        }
        R0();
        this.G1 = 0;
    }

    @Override
    public final boolean r0(long j, long j2, k07 k07Var, ByteBuffer byteBuffer, int i, int i2, int i3, long j3, boolean z, boolean z2, ix4 ix4Var) {
        boolean z3;
        vs4 vs4Var;
        k07Var.getClass();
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
            vs4Var = this.k1;
            if (l == null || l.longValue() >= j3) {
                break;
            }
            priorityQueue.poll();
            vs4Var.b(1000 * l.longValue());
            if (l.longValue() >= this.x && !z3) {
                i4++;
            } else {
                i5++;
            }
        }
        Y0(i4, 0);
        this.R0.d += i5;
        vs4Var.b(j3 * 1000);
        k3d k3dVar = this.u1;
        if (k3dVar != null) {
            if (z && !z2) {
                X0(k07Var, i);
                return true;
            }
            return k3dVar.g(j3, new z07(this, k07Var, i, j4));
        }
        int a = this.i1.a(j3, j, j2, this.S0.b, z, z2, vs4Var.a(), vs4Var.h, this.j1);
        o11 o11Var = this.j1;
        g1d g1dVar = this.n1;
        if (g1dVar != null && a != 5 && a != 4) {
            g1dVar.a(j3, o11Var.a);
        }
        if (a != 0) {
            if (a != 1) {
                if (a != 2) {
                    if (a != 3) {
                        if (a != 4 && a != 5) {
                            w5c.h(String.valueOf(a));
                            return false;
                        }
                        return false;
                    }
                    X0(k07Var, i);
                    Z0(o11Var.a);
                    return true;
                }
                Trace.beginSection("dropVideoBuffer");
                k07Var.f(i);
                Trace.endSection();
                Y0(0, 1);
                Z0(o11Var.a);
                return true;
            }
            long j5 = o11Var.b;
            long j6 = o11Var.a;
            if (j5 == this.N1) {
                X0(k07Var, i);
            } else {
                u0d u0dVar = this.U1;
                if (u0dVar != null) {
                    u0dVar.a(j4, j5, ix4Var, this.h0);
                }
                S0(k07Var, i, j5);
            }
            Z0(j6);
            this.N1 = j5;
            return true;
        }
        this.h.getClass();
        long nanoTime = System.nanoTime();
        u0d u0dVar2 = this.U1;
        if (u0dVar2 != null) {
            u0dVar2.a(j4, nanoTime, ix4Var, this.h0);
        }
        S0(k07Var, i, nanoTime);
        Z0(o11Var.a);
        return true;
    }

    @Override
    public final void t() {
        k3d k3dVar = this.u1;
        if (k3dVar != null && this.e1) {
            k3dVar.release();
        }
    }

    @Override
    public final void u0() {
        k3d k3dVar = this.u1;
        if (k3dVar != null) {
            k3dVar.b();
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
            ax2.D(this.a0, null);
            this.a0 = null;
        } finally {
            this.v1 = false;
            this.V1 = -9223372036854775807L;
            this.t1 = false;
            cw8 cw8Var = this.z1;
            if (cw8Var != null) {
                cw8Var.release();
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
        k3d k3dVar = this.u1;
        if (k3dVar != null) {
            k3dVar.i();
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
        bm2 bm2Var = this.l1;
        if (bm2Var != null) {
            bm2Var.c = null;
            ByteBuffer byteBuffer = (ByteBuffer) bm2Var.b;
            byteBuffer.position(byteBuffer.limit());
        }
    }

    @Override
    public final void x() {
        Q0();
        int i = this.M1;
        if (i != 0) {
            long j = this.L1;
            s8b s8bVar = this.f1;
            Handler handler = (Handler) s8bVar.b;
            if (handler != null) {
                handler.post(new v2d(s8bVar, j, i));
            }
            this.L1 = 0L;
            this.M1 = 0;
        }
        k3d k3dVar = this.u1;
        if (k3dVar != null) {
            k3dVar.h();
        } else {
            f1d f1dVar = this.i1;
            f1dVar.d = false;
            f1dVar.h = -9223372036854775807L;
            k1d k1dVar = f1dVar.b;
            k1dVar.d = false;
            h1d h1dVar = k1dVar.c;
            if (h1dVar != null) {
                h1dVar.b();
            }
            k1dVar.a();
        }
        g1d g1dVar = this.n1;
        if (g1dVar != null) {
            g1dVar.b();
        }
    }

    @Override
    public final void y(ix4[] ix4VarArr, long j, long j2, fd7 fd7Var) {
        super.y(ix4VarArr, j, j2, fd7Var);
        g1d g1dVar = this.n1;
        if (g1dVar != null) {
            g1dVar.b();
        }
    }
}
