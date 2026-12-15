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
public class ut6 extends kt6 {
    public static final int[] V1 = {1920, 1600, 1440, 1280, 960, 854, 640, 540, 480};
    public static boolean W1;
    public static boolean X1;
    public int A1;
    public long B1;
    public int C1;
    public int D1;
    public int E1;
    public d4a F1;
    public long G1;
    public boolean H1;
    public long I1;
    public int J1;
    public long K1;
    public sqc L1;
    public sqc M1;
    public int N1;
    public boolean O1;
    public int P1;
    public tt6 Q1;
    public dpc R1;
    public long S1;
    public boolean T1;
    public int U1;
    public final Context a1;
    public final boolean b1;
    public final sgc c1;
    public final byte d1;
    public final boolean e1;
    public final fpc f1;
    public final a01 g1;
    public final xn4 h1;
    public final v37 i1;
    public final long j1;
    public final gpc k1;
    public final PriorityQueue l1;
    public ae0 m1;
    public boolean n1;
    public boolean o1;
    public boolean p1;
    public boolean q1;
    public rqc r1;
    public boolean s1;
    public int t1;
    public List u1;
    public Surface v1;
    public yn8 w1;
    public jwa x1;
    public boolean y1;
    public int z1;

    public ut6(defpackage.st6 r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ut6.<init>(st6):void");
    }

    public static boolean J0(java.lang.String r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ut6.J0(java.lang.String):boolean");
    }

    public static int K0(defpackage.gt6 r11, defpackage.is4 r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ut6.K0(gt6, is4):int");
    }

    public static List L0(Context context, is4 is4Var, boolean z, boolean z2) {
        List e;
        String str = is4Var.t;
        if (str == null) {
            xu5 xu5Var = zu5.b;
            return ji9.e;
        }
        if (Build.VERSION.SDK_INT >= 26 && "video/dolby-vision".equals(str) && !zw5.b(context)) {
            String c = pt6.c(is4Var);
            if (c == null) {
                xu5 xu5Var2 = zu5.b;
                e = ji9.e;
            } else {
                e = pt6.e(c, z, z2);
            }
            if (!e.isEmpty()) {
                return e;
            }
        }
        return pt6.g(is4Var, z, z2);
    }

    public static int M0(gt6 gt6Var, is4 is4Var) {
        int i = is4Var.u;
        List list = is4Var.w;
        if (i != -1) {
            int size = list.size();
            int i2 = 0;
            for (int i3 = 0; i3 < size; i3++) {
                i2 += ((byte[]) list.get(i3)).length;
            }
            return is4Var.u + i2;
        }
        return K0(gt6Var, is4Var);
    }

    @Override
    public final boolean A0(defpackage.nc3 r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ut6.A0(nc3):boolean");
    }

    @Override
    public final void B(long j, long j2) {
        rqc rqcVar = this.r1;
        if (rqcVar != null) {
            try {
                rqcVar.p(j, j2);
            } catch (qqc e) {
                throw h(e, e.a, false, 7001);
            }
        }
        super.B(j, j2);
    }

    @Override
    public final boolean B0() {
        boolean z;
        if (this.E0) {
            is4 is4Var = this.d0;
            long j = this.I;
            if (j != -9223372036854775807L) {
                if (this.U0 + 1 + j <= Long.MAX_VALUE - (this.P0.c + j)) {
                    z = false;
                    if (this.F1 != null || this.H1 || this.O1 || ((is4Var != null && is4Var.v > 0) || z || this.P0.h != -9223372036854775807L)) {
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
    public final boolean C0(gt6 gt6Var) {
        return O0(gt6Var);
    }

    @Override
    public final boolean D0() {
        gt6 gt6Var = this.j0;
        if (this.r1 != null && gt6Var != null) {
            String str = gt6Var.a;
            if (str.equals("c2.mtk.avc.decoder") || str.equals("c2.mtk.hevc.decoder") || str.equals("c2.mtk.vp9.decoder")) {
                return true;
            }
        }
        return super.D0();
    }

    @Override
    public final void E(float f, float f2) {
        super.E(f, f2);
        rqc rqcVar = this.r1;
        if (rqcVar != null) {
            rqcVar.c(f);
        } else {
            this.f1.g(f);
        }
        gpc gpcVar = this.k1;
        if (gpcVar != null) {
            gpcVar.c(f);
        }
    }

    @Override
    public final int F0(is4 is4Var) {
        boolean z;
        boolean z2;
        int i;
        int i2;
        int i3;
        int i4;
        int i5 = 0;
        if (!um7.m(is4Var.t)) {
            return e37.a(0, 0, 0, 0);
        }
        if (is4Var.x != null) {
            z = true;
        } else {
            z = false;
        }
        Context context = this.a1;
        List L0 = L0(context, is4Var, z, false);
        if (z && L0.isEmpty()) {
            L0 = L0(context, is4Var, false, false);
        }
        if (L0.isEmpty()) {
            return e37.a(1, 0, 0, 0);
        }
        int i6 = is4Var.X;
        if (i6 != 0 && i6 != 2) {
            return e37.a(2, 0, 0, 0);
        }
        gt6 gt6Var = (gt6) L0.get(0);
        boolean e = gt6Var.e(context, is4Var);
        if (!e) {
            for (int i7 = 1; i7 < L0.size(); i7++) {
                gt6 gt6Var2 = (gt6) L0.get(i7);
                if (gt6Var2.e(context, is4Var)) {
                    z2 = false;
                    e = true;
                    gt6Var = gt6Var2;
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
        if (gt6Var.f(is4Var)) {
            i2 = 16;
        } else {
            i2 = 8;
        }
        if (gt6Var.g) {
            i3 = 64;
        } else {
            i3 = 0;
        }
        if (z2) {
            i4 = 128;
        } else {
            i4 = 0;
        }
        if (Build.VERSION.SDK_INT >= 26 && "video/dolby-vision".equals(is4Var.t) && !zw5.b(context)) {
            i4 = 256;
        }
        if (e) {
            List L02 = L0(context, is4Var, z, true);
            if (!L02.isEmpty()) {
                HashMap hashMap = pt6.a;
                ArrayList arrayList = new ArrayList(L02);
                Collections.sort(arrayList, new s01(new ht6(context, is4Var, (byte) 1), (byte) 6));
                gt6 gt6Var3 = (gt6) arrayList.get(0);
                if (gt6Var3.e(context, is4Var) && gt6Var3.f(is4Var)) {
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
    public final rc3 M(gt6 gt6Var, is4 is4Var, is4 is4Var2, boolean z) {
        byte b;
        int i;
        rc3 b2 = gt6Var.b(is4Var, is4Var2);
        float f = is4Var.F;
        float f2 = is4Var2.F;
        int i2 = b2.e;
        ae0 ae0Var = this.m1;
        ae0Var.getClass();
        if (is4Var2.A > ae0Var.a || is4Var2.B > ae0Var.b) {
            i2 |= 256;
        }
        if (M0(gt6Var, is4Var2) > ae0Var.c) {
            i2 |= 64;
        }
        if (this.A1 != Integer.MIN_VALUE && (i = Build.VERSION.SDK_INT) < 31 && ((i != 30 || Build.MODEL.startsWith("MiTV")) && f != -1.0f && f2 != -1.0f && (!gt6Var.f || !z))) {
            float max = Math.max(f2, f) / Math.min(f2, f);
            if (Math.abs(max - Math.round(max)) > 0.01f) {
                i2 |= 65536;
            }
        }
        int i3 = i2;
        String str = gt6Var.a;
        if (i3 != 0) {
            b = 0;
        } else {
            b = b2.d;
        }
        return new rc3(str, is4Var, is4Var2, b, i3);
    }

    @Override
    public final ft6 N(IllegalStateException illegalStateException, gt6 gt6Var) {
        Surface surface = this.v1;
        ft6 ft6Var = new ft6(illegalStateException, gt6Var);
        System.identityHashCode(surface);
        if (surface != null) {
            surface.isValid();
        }
        return ft6Var;
    }

    public final android.view.Surface N0(defpackage.gt6 r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ut6.N0(gt6):android.view.Surface");
    }

    public final boolean O0(gt6 gt6Var) {
        if (this.r1 == null) {
            Surface surface = this.v1;
            if ((surface == null || !surface.isValid()) && !V0(gt6Var) && !W0(gt6Var)) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final boolean P0(nc3 nc3Var) {
        if (!m() && !nc3Var.isLastSample()) {
            long j = this.I;
            if (j != -9223372036854775807L && j - (nc3Var.e - this.P0.c) > 100000) {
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
            sgc sgcVar = this.c1;
            Handler handler = (Handler) sgcVar.b;
            if (handler != null) {
                handler.post(new fqc(sgcVar, i, j));
            }
            this.C1 = 0;
            this.B1 = elapsedRealtime;
        }
    }

    public final void R0() {
        ct6 ct6Var;
        if (this.O1 && (ct6Var = this.c0) != null) {
            this.Q1 = new tt6(this, ct6Var);
            if (Build.VERSION.SDK_INT >= 33) {
                Bundle bundle = new Bundle();
                bundle.putInt("tunnel-peek", 1);
                ct6Var.setParameters(bundle);
            }
        }
    }

    public final void S0(ct6 ct6Var, int i, long j) {
        Surface surface;
        Trace.beginSection("releaseOutputBuffer");
        ct6Var.m(i, j);
        Trace.endSection();
        this.O0.e++;
        boolean z = false;
        this.D1 = 0;
        if (this.r1 == null) {
            sqc sqcVar = this.L1;
            boolean equals = sqcVar.equals(sqc.d);
            sgc sgcVar = this.c1;
            if (!equals && !sqcVar.equals(this.M1)) {
                this.M1 = sqcVar;
                sgcVar.x(sqcVar);
            }
            fpc fpcVar = this.f1;
            if (fpcVar.e != 3) {
                z = true;
            }
            fpcVar.e = 3;
            fpcVar.k.getClass();
            fpcVar.g = pmc.T(SystemClock.elapsedRealtime());
            if (z && (surface = this.v1) != null) {
                sgcVar.w(surface);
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
        sgc sgcVar = this.c1;
        if (surface2 != surface) {
            this.v1 = surface;
            rqc rqcVar = this.r1;
            fpc fpcVar = this.f1;
            if (rqcVar == null) {
                fpcVar.f(surface);
            }
            boolean z = false;
            this.y1 = false;
            byte b = this.n;
            ct6 ct6Var = this.c0;
            if (ct6Var != null) {
                if (this.r1 == null) {
                    gt6 gt6Var = this.j0;
                    gt6Var.getClass();
                    if (O0(gt6Var) && !this.n1) {
                        Surface N0 = N0(gt6Var);
                        if (N0 != null) {
                            try {
                                ct6Var.s(N0);
                            } catch (Throwable th) {
                                th.printStackTrace();
                                throw new IllegalArgumentException(th);
                            }
                        } else if (Build.VERSION.SDK_INT >= 35) {
                            ct6Var.l();
                        } else {
                            trb.a();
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
                sqc sqcVar = this.M1;
                if (sqcVar != null) {
                    sgcVar.x(sqcVar);
                }
            } else {
                this.M1 = null;
                rqc rqcVar2 = this.r1;
                if (rqcVar2 != null) {
                    rqcVar2.k();
                }
            }
            if (b == 2) {
                rqc rqcVar3 = this.r1;
                if (rqcVar3 != null) {
                    rqcVar3.q(z);
                } else {
                    fpcVar.c(z);
                }
            }
            R0();
        } else if (surface != null) {
            sqc sqcVar2 = this.M1;
            if (sqcVar2 != null) {
                sgcVar.x(sqcVar2);
            }
            Surface surface3 = this.v1;
            if (surface3 != null && this.y1) {
                sgcVar.w(surface3);
            }
        }
    }

    @Override
    public final int U(nc3 nc3Var) {
        if (Build.VERSION.SDK_INT >= 34) {
            if ((this.F1 != null || this.O1) && nc3Var.e < this.x && !P0(nc3Var)) {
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
        kc3 kc3Var = this.O0;
        if (z2) {
            int i3 = kc3Var.d + F;
            kc3Var.f += this.E1;
            kc3Var.d = i3 + i + i2;
        } else {
            kc3Var.j++;
            Y0(F + i, this.E1);
            this.O0.d += i2;
        }
        if (S()) {
            d0();
        }
        rqc rqcVar = this.r1;
        if (rqcVar != null) {
            rqcVar.n(false);
        }
        return true;
    }

    @Override
    public final float V(float f, is4 is4Var, is4[] is4VarArr) {
        float f2;
        gt6 gt6Var;
        float f3 = -1.0f;
        for (is4 is4Var2 : is4VarArr) {
            float f4 = is4Var2.F;
            if (f4 != -1.0f) {
                f3 = Math.max(f3, f4);
            }
        }
        if (f3 == -1.0f && this.c0 != null) {
            xn4 xn4Var = this.h1;
            if (xn4Var.a() != -9223372036854775807L) {
                f3 = 1.0E9f / ((float) xn4Var.a());
            }
        }
        if (f3 == -1.0f) {
            f2 = -1.0f;
        } else {
            f2 = f3 * f;
        }
        if (this.F1 != null && (gt6Var = this.j0) != null) {
            int i = is4Var.A;
            int i2 = is4Var.B;
            float f5 = -3.4028235E38f;
            if (gt6Var.i) {
                float f6 = gt6Var.l;
                if (f6 != -3.4028235E38f && gt6Var.j == i && gt6Var.k == i2) {
                    f5 = f6;
                } else {
                    f5 = 1024.0f;
                    if (!gt6Var.g(i, i2, 1024.0d)) {
                        float f7 = 0.0f;
                        while (true) {
                            float f8 = f5 - f7;
                            if (Math.abs(f8) <= 5.0f) {
                                break;
                            }
                            float f9 = (f8 / 2.0f) + f7;
                            if (gt6Var.g(i, i2, f9)) {
                                f7 = f9;
                            } else {
                                f5 = f9;
                            }
                        }
                        f5 = f7;
                    }
                    gt6Var.l = f5;
                    gt6Var.j = i;
                    gt6Var.k = i2;
                }
            }
            if (f2 != -1.0f) {
                return Math.max(f2, f5);
            }
            return f5;
        }
        return f2;
    }

    public boolean V0(gt6 gt6Var) {
        if (Build.VERSION.SDK_INT >= 35 && gt6Var.h) {
            return true;
        }
        return false;
    }

    @Override
    public final ArrayList W(is4 is4Var, boolean z) {
        boolean z2 = this.O1;
        Context context = this.a1;
        List L0 = L0(context, is4Var, z, z2);
        HashMap hashMap = pt6.a;
        ArrayList arrayList = new ArrayList(L0);
        Collections.sort(arrayList, new s01(new ht6(context, is4Var, (byte) 1), (byte) 6));
        return arrayList;
    }

    public boolean W0(gt6 gt6Var) {
        if (!this.O1 && !J0(gt6Var.a)) {
            if (!gt6Var.f || yn8.b(this.a1)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void X0(ct6 ct6Var, int i) {
        Trace.beginSection("skipVideoBuffer");
        ct6Var.k(i);
        Trace.endSection();
        this.O0.f++;
    }

    public final void Y0(int i, int i2) {
        kc3 kc3Var = this.O0;
        kc3Var.h += i;
        int i3 = i + i2;
        kc3Var.g += i3;
        this.C1 += i3;
        int i4 = this.D1 + i3;
        this.D1 = i4;
        kc3Var.i = Math.max(i4, kc3Var.i);
        byte b = this.d1;
        if (b > 0 && this.C1 >= b) {
            Q0();
        }
    }

    @Override
    public final defpackage.eq Z(defpackage.gt6 r25, defpackage.is4 r26, android.media.MediaCrypto r27, float r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ut6.Z(gt6, is4, android.media.MediaCrypto, float):eq");
    }

    public final void Z0(long j) {
        kc3 kc3Var = this.O0;
        kc3Var.k += j;
        kc3Var.l++;
        this.I1 += j;
        this.J1++;
    }

    @Override
    public final void a0(nc3 nc3Var) {
        ByteBuffer byteBuffer = nc3Var.f;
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
                    ct6 ct6Var = this.c0;
                    ct6Var.getClass();
                    Bundle bundle = new Bundle();
                    bundle.putByteArray("hdr10-plus-info", bArr);
                    ct6Var.setParameters(bundle);
                }
            } else if (Build.VERSION.SDK_INT >= 37) {
                byte[] bArr2 = dn2.a;
                int remaining = byteBuffer.remaining();
                byte[] bArr3 = dn2.d;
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
                        ct6 ct6Var2 = this.c0;
                        ct6Var2.getClass();
                        ct6Var2.setParameters(bundle2);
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
                                            ct6 ct6Var = this.c0;
                                            if (ct6Var != null && Build.VERSION.SDK_INT >= 35) {
                                                Bundle bundle = new Bundle();
                                                bundle.putInt("importance", Math.max(0, -this.N1));
                                                ct6Var.setParameters(bundle);
                                                return;
                                            }
                                            return;
                                        case 17:
                                            Surface surface = this.v1;
                                            T0(null);
                                            obj.getClass();
                                            ((ut6) obj).d(1, surface);
                                            return;
                                        case 18:
                                            if (this.F1 != null) {
                                                z = true;
                                            } else {
                                                z = false;
                                            }
                                            d4a d4aVar = (d4a) obj;
                                            this.F1 = d4aVar;
                                            if (d4aVar == null) {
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
                                jwa jwaVar = (jwa) obj;
                                if (jwaVar.a != 0 && jwaVar.b != 0) {
                                    this.x1 = jwaVar;
                                    rqc rqcVar = this.r1;
                                    if (rqcVar != null) {
                                        Surface surface2 = this.v1;
                                        surface2.getClass();
                                        rqcVar.d(surface2, jwaVar);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            obj.getClass();
                            List list = (List) obj;
                            if (list.equals(epc.a)) {
                                rqc rqcVar2 = this.r1;
                                if (rqcVar2 != null && rqcVar2.v()) {
                                    this.r1.t();
                                    return;
                                }
                                return;
                            }
                            this.u1 = list;
                            rqc rqcVar3 = this.r1;
                            if (rqcVar3 != null) {
                                rqcVar3.o(list);
                                return;
                            }
                            return;
                        }
                        obj.getClass();
                        int intValue = ((Integer) obj).intValue();
                        this.A1 = intValue;
                        rqc rqcVar4 = this.r1;
                        if (rqcVar4 != null) {
                            rqcVar4.j(intValue);
                            return;
                        }
                        kpc kpcVar = this.f1.b;
                        if (kpcVar.i != intValue) {
                            kpcVar.i = intValue;
                            kpcVar.c(true);
                            return;
                        }
                        return;
                    }
                    obj.getClass();
                    int intValue2 = ((Integer) obj).intValue();
                    this.z1 = intValue2;
                    ct6 ct6Var2 = this.c0;
                    if (ct6Var2 != null) {
                        ct6Var2.r(intValue2);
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
            dpc dpcVar = (dpc) obj;
            this.R1 = dpcVar;
            rqc rqcVar5 = this.r1;
            if (rqcVar5 != null) {
                rqcVar5.s(dpcVar);
                return;
            }
            return;
        }
        T0(obj);
    }

    @Override
    public final boolean f0(is4 is4Var) {
        rqc rqcVar = this.r1;
        if (rqcVar != null && !rqcVar.v()) {
            try {
                return this.r1.m(is4Var);
            } catch (qqc e) {
                throw this.h(e, is4Var, false, 7000);
            }
        }
        return true;
    }

    @Override
    public final void g0(Exception exc) {
        lqd.d("MediaCodecVideoRenderer", "Video codec error", exc);
        sgc sgcVar = this.c1;
        Handler handler = (Handler) sgcVar.b;
        if (handler != null) {
            handler.post(new flc(sgcVar, exc, (byte) 17));
        }
    }

    @Override
    public final void h0(long j, long j2, String str) {
        String str2;
        boolean z;
        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr;
        sgc sgcVar = this.c1;
        Handler handler = (Handler) sgcVar.b;
        if (handler != null) {
            str2 = str;
            handler.post(new w40(sgcVar, str2, j, j2, (byte) 17));
        } else {
            str2 = str;
        }
        this.n1 = J0(str2);
        gt6 gt6Var = this.j0;
        gt6Var.getClass();
        boolean z2 = false;
        if (Build.VERSION.SDK_INT >= 29 && "video/x-vnd.on2.vp9".equals(gt6Var.b)) {
            MediaCodecInfo.CodecCapabilities codecCapabilities = gt6Var.d;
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
            gt6 gt6Var2 = this.j0;
            gt6Var2.getClass();
            if (gt6Var2.b.equals("video/av01")) {
                z2 = true;
            }
        }
        this.o1 = z2;
        R0();
    }

    @Override
    public final void i() {
        rqc rqcVar = this.r1;
        if (rqcVar != null) {
            int i = this.t1;
            if (i != 0 && i != 1) {
                rqcVar.w();
                return;
            } else {
                this.t1 = 0;
                return;
            }
        }
        fpc fpcVar = this.f1;
        if (fpcVar.e == 0) {
            fpcVar.e = 1;
        }
    }

    @Override
    public final void i0(bn2 bn2Var) {
        sgc sgcVar = this.c1;
        Handler handler = (Handler) sgcVar.b;
        if (handler != null) {
            handler.post(new flc(sgcVar, bn2Var, (byte) 15));
        }
    }

    @Override
    public final void j0(String str) {
        sgc sgcVar = this.c1;
        Handler handler = (Handler) sgcVar.b;
        if (handler != null) {
            handler.post(new flc(sgcVar, str, (byte) 18));
        }
    }

    @Override
    public final rc3 k0(rq4 rq4Var) {
        rc3 k0 = super.k0(rq4Var);
        this.q1 = false;
        is4 is4Var = (is4) rq4Var.c;
        is4Var.getClass();
        sgc sgcVar = this.c1;
        Handler handler = (Handler) sgcVar.b;
        if (handler != null) {
            handler.post(new hub(sgcVar, is4Var, k0, (byte) 20));
        }
        gpc gpcVar = this.k1;
        if (gpcVar != null) {
            gpcVar.b();
        }
        return k0;
    }

    @Override
    public final String l() {
        return "MediaCodecVideoRenderer";
    }

    @Override
    public final void l0(is4 is4Var, MediaFormat mediaFormat) {
        int integer;
        int i;
        ct6 ct6Var = this.c0;
        if (ct6Var != null) {
            ct6Var.r(this.z1);
        }
        if (this.O1) {
            i = is4Var.A;
            integer = is4Var.B;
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
        float f = is4Var.I;
        int i2 = is4Var.G;
        if (i2 == 90 || i2 == 270) {
            f = 1.0f / f;
            int i3 = integer;
            integer = i;
            i = i3;
        }
        this.L1 = new sqc(f, i, integer);
        rqc rqcVar = this.r1;
        if (rqcVar != null && this.T1) {
            if (i > 0 && integer > 0) {
                hs4 a = is4Var.a();
                a.z = i;
                a.A = integer;
                a.H = f;
                is4 is4Var2 = new is4(a);
                int i4 = this.t1;
                List list = this.u1;
                if (list == null) {
                    xu5 xu5Var = zu5.b;
                    list = ji9.e;
                }
                rqcVar.g(is4Var2, this.P0.b, i4, list);
                this.t1 = 2;
            } else {
                return;
            }
        } else {
            float f2 = is4Var.F;
            xn4 xn4Var = this.h1;
            xn4Var.f = f2;
            xn4Var.a.c();
            xn4Var.b.c();
            xn4Var.c = false;
            xn4Var.d = -9223372036854775807L;
            xn4Var.e = 0;
            xn4Var.c();
        }
        this.T1 = false;
    }

    @Override
    public final boolean n() {
        if (this.K0) {
            rqc rqcVar = this.r1;
            if (rqcVar == null || rqcVar.a()) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ut6.o():boolean");
    }

    @Override
    public final void o0() {
        rqc rqcVar = this.r1;
        if (rqcVar != null) {
            rqcVar.i();
            long j = this.S1;
            if (j == -9223372036854775807L) {
                j = this.P0.b;
                this.S1 = j;
            }
            this.r1.h(-j);
        } else {
            this.f1.e(2);
        }
        this.T1 = true;
        R0();
    }

    @Override
    public final void p0(nc3 nc3Var) {
        ByteBuffer byteBuffer;
        int i;
        int i2;
        ByteBuffer byteBuffer2;
        boolean z;
        no2 no2Var;
        gt6 gt6Var = this.j0;
        gt6Var.getClass();
        String str = gt6Var.b;
        if (str.equals("video/av01") && (byteBuffer2 = nc3Var.c) != null) {
            is4 is4Var = this.d0;
            if (is4Var != null && (no2Var = is4Var.L) != null && no2Var.e > 8) {
                z = true;
            } else {
                z = false;
            }
            if (this.q1 && !byteBuffer2.isReadOnly()) {
                yz0.b(byteBuffer2, false);
            } else if (z && this.o1 && !byteBuffer2.isReadOnly()) {
                yz0.b(byteBuffer2, true);
            }
            v37 v37Var = this.i1;
            if (v37Var != null && nc3Var.isKeyFrame()) {
                int position = byteBuffer2.position();
                int limit = byteBuffer2.limit();
                byteBuffer2.limit(Math.min(limit, position + 500));
                ByteBuffer byteBuffer3 = (ByteBuffer) v37Var.b;
                byteBuffer3.clear();
                byteBuffer3.put(byteBuffer2);
                byteBuffer3.flip();
                byteBuffer2.position(position);
                byteBuffer2.limit(limit);
            }
        } else if (str.equals("video/hevc") && (byteBuffer = nc3Var.c) != null && this.q1 && !byteBuffer.isReadOnly()) {
            ByteBuffer byteBuffer4 = nc3Var.c;
            int position2 = byteBuffer4.position();
            int limit2 = byteBuffer4.limit();
            if (limit2 - position2 >= 4) {
                while (position2 < limit2) {
                    int a = sze.a(byteBuffer4, position2, limit2);
                    if (a == limit2 || (i = a + 3) >= limit2 || ((i2 = (byteBuffer4.get(i) & 126) >> 1) >= 0 && i2 <= 31)) {
                        break;
                    }
                    if (i2 == 39) {
                        int i3 = a + 5;
                        i = sze.a(byteBuffer4, i3, limit2);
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
        int U = U(nc3Var);
        if ((Build.VERSION.SDK_INT < 34 || (U & 32) == 0) && !this.O1) {
            this.E1++;
        }
    }

    @Override
    public final void q() {
        sgc sgcVar = this.c1;
        this.M1 = null;
        R0();
        this.y1 = false;
        this.Q1 = null;
        this.H1 = B0();
        try {
            super.q();
        } finally {
            sgcVar.q(this.O0);
            sgcVar.x(sqc.d);
        }
    }

    @Override
    public final void r(boolean z, boolean z2) {
        boolean z3;
        rqc rqcVar;
        this.O0 = new Object();
        qj9 qj9Var = this.d;
        qj9Var.getClass();
        boolean z4 = qj9Var.b;
        if (z4 && this.P1 == 0) {
            z3 = false;
        } else {
            z3 = true;
        }
        m7f.p(z3);
        if (this.O1 != z4) {
            this.O1 = z4;
            t0();
        }
        kc3 kc3Var = this.O0;
        sgc sgcVar = this.c1;
        Handler handler = (Handler) sgcVar.b;
        if (handler != null) {
            handler.post(new gqc(sgcVar, kc3Var, (byte) 0));
        }
        boolean z5 = this.s1;
        fpc fpcVar = this.f1;
        if (!z5) {
            if (this.u1 != null && this.r1 == null) {
                pp3 pp3Var = new pp3(this.a1, fpcVar);
                pp3Var.a = true;
                long j = this.j1;
                long j2 = -9223372036854775807L;
                if (j != -9223372036854775807L) {
                    j2 = -j;
                }
                pp3Var.c = j2;
                arb arbVar = this.h;
                arbVar.getClass();
                pp3Var.g = arbVar;
                m7f.p(!pp3Var.b);
                if (((qo8) pp3Var.f) == null) {
                    pp3Var.f = new qo8();
                }
                so8 so8Var = new so8(pp3Var);
                pp3Var.b = true;
                if (1 >= so8Var.p) {
                    so8Var.p = 1;
                }
                SparseArray sparseArray = so8Var.c;
                if (sparseArray.indexOfKey(0) >= 0) {
                    rqcVar = (rqc) sparseArray.get(0);
                } else {
                    oo8 oo8Var = new oo8(so8Var, so8Var.a);
                    so8Var.g.add(oo8Var);
                    sparseArray.put(0, oo8Var);
                    rqcVar = oo8Var;
                }
                this.r1 = rqcVar;
            }
            this.s1 = true;
        }
        rqc rqcVar2 = this.r1;
        if (rqcVar2 != null) {
            rqcVar2.u(new pd3(this, (byte) 22));
            dpc dpcVar = this.R1;
            if (dpcVar != null) {
                this.r1.s(dpcVar);
            }
            if (this.v1 != null && !this.x1.equals(jwa.c)) {
                this.r1.d(this.v1, this.x1);
            }
            this.r1.j(this.A1);
            this.r1.c(this.a0);
            List list = this.u1;
            if (list != null) {
                this.r1.o(list);
            }
            this.t1 = !z2 ? 1 : 0;
            this.S0 = true;
            return;
        }
        arb arbVar2 = this.h;
        arbVar2.getClass();
        fpcVar.k = arbVar2;
        fpcVar.e(!z2 ? 1 : 0);
    }

    @Override
    public final boolean r0(long j, long j2, ct6 ct6Var, ByteBuffer byteBuffer, int i, int i2, int i3, long j3, boolean z, boolean z2, is4 is4Var) {
        boolean z3;
        xn4 xn4Var;
        ct6Var.getClass();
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
            xn4Var = this.h1;
            if (l == null || l.longValue() >= j3) {
                break;
            }
            priorityQueue.poll();
            xn4Var.b(1000 * l.longValue());
            if (l.longValue() >= this.x && !z3) {
                i4++;
            } else {
                i5++;
            }
        }
        Y0(i4, 0);
        this.O0.d += i5;
        xn4Var.b(j3 * 1000);
        rqc rqcVar = this.r1;
        if (rqcVar != null) {
            if (z && !z2) {
                X0(ct6Var, i);
                return true;
            }
            return rqcVar.l(j3, new rt6(this, ct6Var, i, j4));
        }
        int a = this.f1.a(j3, j, j2, this.P0.b, z, z2, xn4Var.a(), xn4Var.h, this.g1);
        a01 a01Var = this.g1;
        gpc gpcVar = this.k1;
        if (gpcVar != null && a != 5 && a != 4) {
            gpcVar.a(j3, a01Var.a);
        }
        if (a != 0) {
            if (a != 1) {
                if (a != 2) {
                    if (a != 3) {
                        if (a != 4 && a != 5) {
                            trb.b(String.valueOf(a));
                            return false;
                        }
                        return false;
                    }
                    X0(ct6Var, i);
                    Z0(a01Var.a);
                    return true;
                }
                Trace.beginSection("dropVideoBuffer");
                ct6Var.k(i);
                Trace.endSection();
                Y0(0, 1);
                Z0(a01Var.a);
                return true;
            }
            long j5 = a01Var.b;
            long j6 = a01Var.a;
            if (j5 == this.K1) {
                X0(ct6Var, i);
            } else {
                dpc dpcVar = this.R1;
                if (dpcVar != null) {
                    dpcVar.b(j4, j5, is4Var, this.e0);
                }
                S0(ct6Var, i, j5);
            }
            Z0(j6);
            this.K1 = j5;
            return true;
        }
        this.h.getClass();
        long nanoTime = System.nanoTime();
        dpc dpcVar2 = this.R1;
        if (dpcVar2 != null) {
            dpcVar2.b(j4, nanoTime, is4Var, this.e0);
        }
        S0(ct6Var, i, nanoTime);
        Z0(a01Var.a);
        return true;
    }

    @Override
    public final void s(long j, boolean z, boolean z2) {
        rqc rqcVar = this.r1;
        if (rqcVar != null && !z) {
            rqcVar.n(true);
        }
        if (z2) {
            this.G1 = j;
        }
        super.s(j, z, z2);
        rqc rqcVar2 = this.r1;
        fpc fpcVar = this.f1;
        if (rqcVar2 == null) {
            fpcVar.b.b();
            fpcVar.f = -9223372036854775807L;
            fpcVar.e = Math.min(fpcVar.e, 1);
            fpcVar.h = -9223372036854775807L;
            fpcVar.m = false;
        }
        gpc gpcVar = this.k1;
        if (gpcVar != null) {
            gpcVar.b();
        }
        if (z) {
            rqc rqcVar3 = this.r1;
            if (rqcVar3 != null) {
                rqcVar3.q(false);
            } else {
                fpcVar.c(false);
            }
        }
        R0();
        this.D1 = 0;
    }

    @Override
    public final void t() {
        rqc rqcVar = this.r1;
        if (rqcVar != null && this.b1) {
            rqcVar.release();
        }
    }

    @Override
    public final void u0() {
        rqc rqcVar = this.r1;
        if (rqcVar != null) {
            rqcVar.i();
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
            zu2.C(this.X, null);
            this.X = null;
        } finally {
            this.s1 = false;
            this.S1 = -9223372036854775807L;
            this.q1 = false;
            yn8 yn8Var = this.w1;
            if (yn8Var != null) {
                yn8Var.release();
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
        rqc rqcVar = this.r1;
        if (rqcVar != null) {
            rqcVar.f();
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
        v37 v37Var = this.i1;
        if (v37Var != null) {
            v37Var.c = null;
            ByteBuffer byteBuffer = (ByteBuffer) v37Var.b;
            byteBuffer.position(byteBuffer.limit());
        }
    }

    @Override
    public final void x() {
        Q0();
        int i = this.J1;
        if (i != 0) {
            long j = this.I1;
            sgc sgcVar = this.c1;
            Handler handler = (Handler) sgcVar.b;
            if (handler != null) {
                handler.post(new fqc(sgcVar, j, i));
            }
            this.I1 = 0L;
            this.J1 = 0;
        }
        rqc rqcVar = this.r1;
        if (rqcVar != null) {
            rqcVar.e();
        } else {
            fpc fpcVar = this.f1;
            fpcVar.d = false;
            fpcVar.h = -9223372036854775807L;
            kpc kpcVar = fpcVar.b;
            kpcVar.d = false;
            hpc hpcVar = kpcVar.c;
            if (hpcVar != null) {
                hpcVar.b();
            }
            kpcVar.a();
        }
        gpc gpcVar = this.k1;
        if (gpcVar != null) {
            gpcVar.b();
        }
    }

    @Override
    public final void y(is4[] is4VarArr, long j, long j2, a67 a67Var) {
        super.y(is4VarArr, j, j2, a67Var);
        gpc gpcVar = this.k1;
        if (gpcVar != null) {
            gpcVar.b();
        }
    }
}
