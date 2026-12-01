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
public class gq6 extends vp6 {
    public static final int[] V1 = {1920, 1600, 1440, 1280, 960, 854, 640, 540, 480};
    public static boolean W1;
    public static boolean X1;
    public int A1;
    public long B1;
    public int C1;
    public int D1;
    public int E1;
    public zz9 F1;
    public long G1;
    public boolean H1;
    public long I1;
    public int J1;
    public long K1;
    public nlc L1;
    public nlc M1;
    public int N1;
    public boolean O1;
    public int P1;
    public fq6 Q1;
    public zjc R1;
    public long S1;
    public boolean T1;
    public int U1;
    public final Context a1;
    public final boolean b1;
    public final xhb c1;
    public final byte d1;
    public final boolean e1;
    public final bkc f1;
    public final dz0 g1;
    public final xl4 h1;
    public final t07 i1;
    public final long j1;
    public final ckc k1;
    public final PriorityQueue l1;
    public bd0 m1;
    public boolean n1;
    public boolean o1;
    public boolean p1;
    public boolean q1;
    public mlc r1;
    public boolean s1;
    public int t1;
    public List u1;
    public Surface v1;
    public tj8 w1;
    public rra x1;
    public boolean y1;
    public int z1;

    public gq6(defpackage.eq6 r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gq6.<init>(eq6):void");
    }

    public static boolean J0(java.lang.String r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gq6.J0(java.lang.String):boolean");
    }

    public static int K0(defpackage.sp6 r11, defpackage.jq4 r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gq6.K0(sp6, jq4):int");
    }

    public static List L0(Context context, jq4 jq4Var, boolean z, boolean z2) {
        List e;
        String str = jq4Var.t;
        if (str == null) {
            mr5 mr5Var = or5.b;
            return de9.e;
        }
        if (Build.VERSION.SDK_INT >= 26 && "video/dolby-vision".equals(str) && !pt5.b(context)) {
            String c = bq6.c(jq4Var);
            if (c == null) {
                mr5 mr5Var2 = or5.b;
                e = de9.e;
            } else {
                e = bq6.e(c, z, z2);
            }
            if (!e.isEmpty()) {
                return e;
            }
        }
        return bq6.g(jq4Var, z, z2);
    }

    public static int M0(sp6 sp6Var, jq4 jq4Var) {
        int i = jq4Var.u;
        List list = jq4Var.w;
        if (i != -1) {
            int size = list.size();
            int i2 = 0;
            for (int i3 = 0; i3 < size; i3++) {
                i2 += ((byte[]) list.get(i3)).length;
            }
            return jq4Var.u + i2;
        }
        return K0(sp6Var, jq4Var);
    }

    @Override
    public final boolean A0(defpackage.ya3 r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gq6.A0(ya3):boolean");
    }

    @Override
    public final void B(long j, long j2) {
        mlc mlcVar = this.r1;
        if (mlcVar != null) {
            try {
                mlcVar.q(j, j2);
            } catch (llc e) {
                throw e(e, e.a, false, 7001);
            }
        }
        super.B(j, j2);
    }

    @Override
    public final boolean B0() {
        boolean z;
        if (this.E0) {
            jq4 jq4Var = this.d0;
            long j = this.I;
            if (j != -9223372036854775807L) {
                if (this.U0 + 1 + j <= Long.MAX_VALUE - (this.P0.c + j)) {
                    z = false;
                    if (this.F1 != null || this.H1 || this.O1 || ((jq4Var != null && jq4Var.v > 0) || z || this.P0.h != -9223372036854775807L)) {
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
    public final boolean C0(sp6 sp6Var) {
        return O0(sp6Var);
    }

    @Override
    public final boolean D0() {
        sp6 sp6Var = this.j0;
        if (this.r1 != null && sp6Var != null) {
            String str = sp6Var.a;
            if (str.equals("c2.mtk.avc.decoder") || str.equals("c2.mtk.hevc.decoder") || str.equals("c2.mtk.vp9.decoder")) {
                return true;
            }
        }
        return super.D0();
    }

    @Override
    public final void E(float f, float f2) {
        super.E(f, f2);
        mlc mlcVar = this.r1;
        if (mlcVar != null) {
            mlcVar.e(f);
        } else {
            this.f1.g(f);
        }
        ckc ckcVar = this.k1;
        if (ckcVar != null) {
            ckcVar.c(f);
        }
    }

    @Override
    public final int F0(jq4 jq4Var) {
        boolean z;
        boolean z2;
        int i;
        int i2;
        int i3;
        int i4;
        int i5 = 0;
        if (!pj7.m(jq4Var.t)) {
            return rw6.a(0, 0, 0, 0);
        }
        if (jq4Var.x != null) {
            z = true;
        } else {
            z = false;
        }
        Context context = this.a1;
        List L0 = L0(context, jq4Var, z, false);
        if (z && L0.isEmpty()) {
            L0 = L0(context, jq4Var, false, false);
        }
        if (L0.isEmpty()) {
            return rw6.a(1, 0, 0, 0);
        }
        int i6 = jq4Var.X;
        if (i6 != 0 && i6 != 2) {
            return rw6.a(2, 0, 0, 0);
        }
        sp6 sp6Var = (sp6) L0.get(0);
        boolean e = sp6Var.e(context, jq4Var);
        if (!e) {
            for (int i7 = 1; i7 < L0.size(); i7++) {
                sp6 sp6Var2 = (sp6) L0.get(i7);
                if (sp6Var2.e(context, jq4Var)) {
                    z2 = false;
                    e = true;
                    sp6Var = sp6Var2;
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
        if (sp6Var.f(jq4Var)) {
            i2 = 16;
        } else {
            i2 = 8;
        }
        if (sp6Var.g) {
            i3 = 64;
        } else {
            i3 = 0;
        }
        if (z2) {
            i4 = 128;
        } else {
            i4 = 0;
        }
        if (Build.VERSION.SDK_INT >= 26 && "video/dolby-vision".equals(jq4Var.t) && !pt5.b(context)) {
            i4 = 256;
        }
        if (e) {
            List L02 = L0(context, jq4Var, z, true);
            if (!L02.isEmpty()) {
                HashMap hashMap = bq6.a;
                ArrayList arrayList = new ArrayList(L02);
                Collections.sort(arrayList, new vz0(new wp6(context, jq4Var, (byte) 0), (byte) 5));
                sp6 sp6Var3 = (sp6) arrayList.get(0);
                if (sp6Var3.e(context, jq4Var) && sp6Var3.f(jq4Var)) {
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
    public final cb3 M(sp6 sp6Var, jq4 jq4Var, jq4 jq4Var2, boolean z) {
        byte b;
        int i;
        cb3 b2 = sp6Var.b(jq4Var, jq4Var2);
        float f = jq4Var.F;
        float f2 = jq4Var2.F;
        int i2 = b2.e;
        bd0 bd0Var = this.m1;
        bd0Var.getClass();
        if (jq4Var2.A > bd0Var.a || jq4Var2.B > bd0Var.b) {
            i2 |= 256;
        }
        if (M0(sp6Var, jq4Var2) > bd0Var.c) {
            i2 |= 64;
        }
        if (this.A1 != Integer.MIN_VALUE && (i = Build.VERSION.SDK_INT) < 31 && ((i != 30 || Build.MODEL.startsWith("MiTV")) && f != -1.0f && f2 != -1.0f && (!sp6Var.f || !z))) {
            float max = Math.max(f2, f) / Math.min(f2, f);
            if (Math.abs(max - Math.round(max)) > 0.01f) {
                i2 |= 65536;
            }
        }
        int i3 = i2;
        String str = sp6Var.a;
        if (i3 != 0) {
            b = 0;
        } else {
            b = b2.d;
        }
        return new cb3(str, jq4Var, jq4Var2, b, i3);
    }

    @Override
    public final rp6 N(IllegalStateException illegalStateException, sp6 sp6Var) {
        Surface surface = this.v1;
        rp6 rp6Var = new rp6(illegalStateException, sp6Var);
        System.identityHashCode(surface);
        if (surface != null) {
            surface.isValid();
        }
        return rp6Var;
    }

    public final android.view.Surface N0(defpackage.sp6 r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gq6.N0(sp6):android.view.Surface");
    }

    public final boolean O0(sp6 sp6Var) {
        if (this.r1 == null) {
            Surface surface = this.v1;
            if ((surface == null || !surface.isValid()) && !V0(sp6Var) && !W0(sp6Var)) {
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
            xhb xhbVar = this.c1;
            Handler handler = (Handler) xhbVar.b;
            if (handler != null) {
                handler.post(new alc(xhbVar, i, j));
            }
            this.C1 = 0;
            this.B1 = elapsedRealtime;
        }
    }

    public final void R0() {
        op6 op6Var;
        if (this.O1 && (op6Var = this.c0) != null) {
            this.Q1 = new fq6(this, op6Var);
            if (Build.VERSION.SDK_INT >= 33) {
                Bundle bundle = new Bundle();
                bundle.putInt("tunnel-peek", 1);
                op6Var.setParameters(bundle);
            }
        }
    }

    public final void S0(op6 op6Var, int i, long j) {
        Surface surface;
        Trace.beginSection("releaseOutputBuffer");
        op6Var.e(i, j);
        Trace.endSection();
        this.O0.e++;
        boolean z = false;
        this.D1 = 0;
        if (this.r1 == null) {
            nlc nlcVar = this.L1;
            boolean equals = nlcVar.equals(nlc.d);
            xhb xhbVar = this.c1;
            if (!equals && !nlcVar.equals(this.M1)) {
                this.M1 = nlcVar;
                xhbVar.r(nlcVar);
            }
            bkc bkcVar = this.f1;
            if (bkcVar.e != 3) {
                z = true;
            }
            bkcVar.e = 3;
            bkcVar.k.getClass();
            bkcVar.g = mhc.T(SystemClock.elapsedRealtime());
            if (z && (surface = this.v1) != null) {
                xhbVar.q(surface);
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
        xhb xhbVar = this.c1;
        if (surface2 != surface) {
            this.v1 = surface;
            mlc mlcVar = this.r1;
            bkc bkcVar = this.f1;
            if (mlcVar == null) {
                bkcVar.f(surface);
            }
            boolean z = false;
            this.y1 = false;
            byte b = this.n;
            op6 op6Var = this.c0;
            if (op6Var != null) {
                if (this.r1 == null) {
                    sp6 sp6Var = this.j0;
                    sp6Var.getClass();
                    if (O0(sp6Var) && !this.n1) {
                        Surface N0 = N0(sp6Var);
                        if (N0 != null) {
                            try {
                                op6Var.k(N0);
                            } catch (Throwable th) {
                                th.printStackTrace();
                                throw new IllegalArgumentException(th);
                            }
                        } else if (Build.VERSION.SDK_INT >= 35) {
                            op6Var.d();
                        } else {
                            rmb.c();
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
                nlc nlcVar = this.M1;
                if (nlcVar != null) {
                    xhbVar.r(nlcVar);
                }
            } else {
                this.M1 = null;
                mlc mlcVar2 = this.r1;
                if (mlcVar2 != null) {
                    mlcVar2.l();
                }
            }
            if (b == 2) {
                mlc mlcVar3 = this.r1;
                if (mlcVar3 != null) {
                    mlcVar3.r(z);
                } else {
                    bkcVar.c(z);
                }
            }
            R0();
        } else if (surface != null) {
            nlc nlcVar2 = this.M1;
            if (nlcVar2 != null) {
                xhbVar.r(nlcVar2);
            }
            Surface surface3 = this.v1;
            if (surface3 != null && this.y1) {
                xhbVar.q(surface3);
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
        mlc mlcVar = this.r1;
        if (mlcVar != null) {
            mlcVar.o(false);
        }
        return true;
    }

    @Override
    public final float V(float f, jq4 jq4Var, jq4[] jq4VarArr) {
        float f2;
        sp6 sp6Var;
        float f3 = -1.0f;
        for (jq4 jq4Var2 : jq4VarArr) {
            float f4 = jq4Var2.F;
            if (f4 != -1.0f) {
                f3 = Math.max(f3, f4);
            }
        }
        if (f3 == -1.0f && this.c0 != null) {
            xl4 xl4Var = this.h1;
            if (xl4Var.a() != -9223372036854775807L) {
                f3 = 1.0E9f / ((float) xl4Var.a());
            }
        }
        if (f3 == -1.0f) {
            f2 = -1.0f;
        } else {
            f2 = f3 * f;
        }
        if (this.F1 != null && (sp6Var = this.j0) != null) {
            int i = jq4Var.A;
            int i2 = jq4Var.B;
            float f5 = -3.4028235E38f;
            if (sp6Var.i) {
                float f6 = sp6Var.l;
                if (f6 != -3.4028235E38f && sp6Var.j == i && sp6Var.k == i2) {
                    f5 = f6;
                } else {
                    f5 = 1024.0f;
                    if (!sp6Var.g(i, i2, 1024.0d)) {
                        float f7 = 0.0f;
                        while (true) {
                            float f8 = f5 - f7;
                            if (Math.abs(f8) <= 5.0f) {
                                break;
                            }
                            float f9 = (f8 / 2.0f) + f7;
                            if (sp6Var.g(i, i2, f9)) {
                                f7 = f9;
                            } else {
                                f5 = f9;
                            }
                        }
                        f5 = f7;
                    }
                    sp6Var.l = f5;
                    sp6Var.j = i;
                    sp6Var.k = i2;
                }
            }
            if (f2 != -1.0f) {
                return Math.max(f2, f5);
            }
            return f5;
        }
        return f2;
    }

    public boolean V0(sp6 sp6Var) {
        if (Build.VERSION.SDK_INT >= 35 && sp6Var.h) {
            return true;
        }
        return false;
    }

    @Override
    public final ArrayList W(jq4 jq4Var, boolean z) {
        boolean z2 = this.O1;
        Context context = this.a1;
        List L0 = L0(context, jq4Var, z, z2);
        HashMap hashMap = bq6.a;
        ArrayList arrayList = new ArrayList(L0);
        Collections.sort(arrayList, new vz0(new wp6(context, jq4Var, (byte) 0), (byte) 5));
        return arrayList;
    }

    public boolean W0(sp6 sp6Var) {
        if (!this.O1 && !J0(sp6Var.a)) {
            if (!sp6Var.f || tj8.b(this.a1)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void X0(op6 op6Var, int i) {
        Trace.beginSection("skipVideoBuffer");
        op6Var.c(i);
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
    public final defpackage.dp Z(defpackage.sp6 r25, defpackage.jq4 r26, android.media.MediaCrypto r27, float r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gq6.Z(sp6, jq4, android.media.MediaCrypto, float):dp");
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
                    op6 op6Var = this.c0;
                    op6Var.getClass();
                    Bundle bundle = new Bundle();
                    bundle.putByteArray("hdr10-plus-info", bArr);
                    op6Var.setParameters(bundle);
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
                        op6 op6Var2 = this.c0;
                        op6Var2.getClass();
                        op6Var2.setParameters(bundle2);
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
                                            op6 op6Var = this.c0;
                                            if (op6Var != null && Build.VERSION.SDK_INT >= 35) {
                                                Bundle bundle = new Bundle();
                                                bundle.putInt("importance", Math.max(0, -this.N1));
                                                op6Var.setParameters(bundle);
                                                return;
                                            }
                                            return;
                                        case 17:
                                            Surface surface = this.v1;
                                            T0(null);
                                            obj.getClass();
                                            ((gq6) obj).d(1, surface);
                                            return;
                                        case 18:
                                            if (this.F1 != null) {
                                                z = true;
                                            } else {
                                                z = false;
                                            }
                                            zz9 zz9Var = (zz9) obj;
                                            this.F1 = zz9Var;
                                            if (zz9Var == null) {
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
                                rra rraVar = (rra) obj;
                                if (rraVar.a != 0 && rraVar.b != 0) {
                                    this.x1 = rraVar;
                                    mlc mlcVar = this.r1;
                                    if (mlcVar != null) {
                                        Surface surface2 = this.v1;
                                        surface2.getClass();
                                        mlcVar.d(surface2, rraVar);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            obj.getClass();
                            List list = (List) obj;
                            if (list.equals(akc.a)) {
                                mlc mlcVar2 = this.r1;
                                if (mlcVar2 != null && mlcVar2.v()) {
                                    this.r1.u();
                                    return;
                                }
                                return;
                            }
                            this.u1 = list;
                            mlc mlcVar3 = this.r1;
                            if (mlcVar3 != null) {
                                mlcVar3.p(list);
                                return;
                            }
                            return;
                        }
                        obj.getClass();
                        int intValue = ((Integer) obj).intValue();
                        this.A1 = intValue;
                        mlc mlcVar4 = this.r1;
                        if (mlcVar4 != null) {
                            mlcVar4.k(intValue);
                            return;
                        }
                        gkc gkcVar = this.f1.b;
                        if (gkcVar.i != intValue) {
                            gkcVar.i = intValue;
                            gkcVar.c(true);
                            return;
                        }
                        return;
                    }
                    obj.getClass();
                    int intValue2 = ((Integer) obj).intValue();
                    this.z1 = intValue2;
                    op6 op6Var2 = this.c0;
                    if (op6Var2 != null) {
                        op6Var2.i(intValue2);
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
            zjc zjcVar = (zjc) obj;
            this.R1 = zjcVar;
            mlc mlcVar5 = this.r1;
            if (mlcVar5 != null) {
                mlcVar5.t(zjcVar);
                return;
            }
            return;
        }
        T0(obj);
    }

    @Override
    public final void f() {
        mlc mlcVar = this.r1;
        if (mlcVar != null) {
            int i = this.t1;
            if (i != 0 && i != 1) {
                mlcVar.w();
                return;
            } else {
                this.t1 = 0;
                return;
            }
        }
        bkc bkcVar = this.f1;
        if (bkcVar.e == 0) {
            bkcVar.e = 1;
        }
    }

    @Override
    public final boolean f0(jq4 jq4Var) {
        mlc mlcVar = this.r1;
        if (mlcVar != null && !mlcVar.v()) {
            try {
                return this.r1.n(jq4Var);
            } catch (llc e) {
                throw this.e(e, jq4Var, false, 7000);
            }
        }
        return true;
    }

    @Override
    public final void g0(Exception exc) {
        bld.d("MediaCodecVideoRenderer", "Video codec error", exc);
        xhb xhbVar = this.c1;
        Handler handler = (Handler) xhbVar.b;
        if (handler != null) {
            handler.post(new j9c(xhbVar, exc, (byte) 25));
        }
    }

    @Override
    public final void h0(long j, long j2, String str) {
        String str2;
        boolean z;
        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr;
        xhb xhbVar = this.c1;
        Handler handler = (Handler) xhbVar.b;
        if (handler != null) {
            str2 = str;
            handler.post(new x30(xhbVar, str2, j, j2, (byte) 17));
        } else {
            str2 = str;
        }
        this.n1 = J0(str2);
        sp6 sp6Var = this.j0;
        sp6Var.getClass();
        boolean z2 = false;
        if (Build.VERSION.SDK_INT >= 29 && "video/x-vnd.on2.vp9".equals(sp6Var.b)) {
            MediaCodecInfo.CodecCapabilities codecCapabilities = sp6Var.d;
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
            sp6 sp6Var2 = this.j0;
            sp6Var2.getClass();
            if (sp6Var2.b.equals("video/av01")) {
                z2 = true;
            }
        }
        this.o1 = z2;
        R0();
    }

    @Override
    public final void i0(sl2 sl2Var) {
        xhb xhbVar = this.c1;
        Handler handler = (Handler) xhbVar.b;
        if (handler != null) {
            handler.post(new j9c(xhbVar, sl2Var, (byte) 23));
        }
    }

    @Override
    public final void j0(String str) {
        xhb xhbVar = this.c1;
        Handler handler = (Handler) xhbVar.b;
        if (handler != null) {
            handler.post(new j9c(xhbVar, str, (byte) 26));
        }
    }

    @Override
    public final cb3 k0(jl4 jl4Var) {
        cb3 k0 = super.k0(jl4Var);
        this.q1 = false;
        jq4 jq4Var = (jq4) jl4Var.c;
        jq4Var.getClass();
        xhb xhbVar = this.c1;
        Handler handler = (Handler) xhbVar.b;
        if (handler != null) {
            handler.post(new byb(xhbVar, jq4Var, k0, (byte) 15));
        }
        ckc ckcVar = this.k1;
        if (ckcVar != null) {
            ckcVar.b();
        }
        return k0;
    }

    @Override
    public final String l() {
        return "MediaCodecVideoRenderer";
    }

    @Override
    public final void l0(jq4 jq4Var, MediaFormat mediaFormat) {
        int integer;
        int i;
        op6 op6Var = this.c0;
        if (op6Var != null) {
            op6Var.i(this.z1);
        }
        if (this.O1) {
            i = jq4Var.A;
            integer = jq4Var.B;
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
        float f = jq4Var.I;
        int i2 = jq4Var.G;
        if (i2 == 90 || i2 == 270) {
            f = 1.0f / f;
            int i3 = integer;
            integer = i;
            i = i3;
        }
        this.L1 = new nlc(f, i, integer);
        mlc mlcVar = this.r1;
        if (mlcVar != null && this.T1) {
            if (i > 0 && integer > 0) {
                iq4 a = jq4Var.a();
                a.z = i;
                a.A = integer;
                a.H = f;
                jq4 jq4Var2 = new jq4(a);
                int i4 = this.t1;
                List list = this.u1;
                if (list == null) {
                    mr5 mr5Var = or5.b;
                    list = de9.e;
                }
                mlcVar.h(jq4Var2, this.P0.b, i4, list);
                this.t1 = 2;
            } else {
                return;
            }
        } else {
            float f2 = jq4Var.F;
            xl4 xl4Var = this.h1;
            xl4Var.f = f2;
            xl4Var.a.c();
            xl4Var.b.c();
            xl4Var.c = false;
            xl4Var.d = -9223372036854775807L;
            xl4Var.e = 0;
            xl4Var.c();
        }
        this.T1 = false;
    }

    @Override
    public final boolean n() {
        if (this.K0) {
            mlc mlcVar = this.r1;
            if (mlcVar == null || mlcVar.a()) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gq6.o():boolean");
    }

    @Override
    public final void o0() {
        mlc mlcVar = this.r1;
        if (mlcVar != null) {
            mlcVar.j();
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
        sp6 sp6Var = this.j0;
        sp6Var.getClass();
        String str = sp6Var.b;
        if (str.equals("video/av01") && (byteBuffer2 = ya3Var.c) != null) {
            jq4 jq4Var = this.d0;
            if (jq4Var != null && (en2Var = jq4Var.L) != null && en2Var.e > 8) {
                z = true;
            } else {
                z = false;
            }
            if (this.q1 && !byteBuffer2.isReadOnly()) {
                bz0.b(byteBuffer2, false);
            } else if (z && this.o1 && !byteBuffer2.isReadOnly()) {
                bz0.b(byteBuffer2, true);
            }
            t07 t07Var = this.i1;
            if (t07Var != null && ya3Var.isKeyFrame()) {
                int position = byteBuffer2.position();
                int limit = byteBuffer2.limit();
                byteBuffer2.limit(Math.min(limit, position + 500));
                ByteBuffer byteBuffer3 = (ByteBuffer) t07Var.b;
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
                    int a = gue.a(byteBuffer4, position2, limit2);
                    if (a == limit2 || (i = a + 3) >= limit2 || ((i2 = (byteBuffer4.get(i) & 126) >> 1) >= 0 && i2 <= 31)) {
                        break;
                    }
                    if (i2 == 39) {
                        int i3 = a + 5;
                        i = gue.a(byteBuffer4, i3, limit2);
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
        xhb xhbVar = this.c1;
        this.M1 = null;
        R0();
        this.y1 = false;
        this.Q1 = null;
        this.H1 = B0();
        try {
            super.q();
        } finally {
            xhbVar.j(this.O0);
            xhbVar.r(nlc.d);
        }
    }

    @Override
    public final void r(boolean z, boolean z2) {
        boolean z3;
        mlc mlcVar;
        this.O0 = new Object();
        kf9 kf9Var = this.d;
        kf9Var.getClass();
        boolean z4 = kf9Var.b;
        if (z4 && this.P1 == 0) {
            z3 = false;
        } else {
            z3 = true;
        }
        y1f.p(z3);
        if (this.O1 != z4) {
            this.O1 = z4;
            t0();
        }
        va3 va3Var = this.O0;
        xhb xhbVar = this.c1;
        Handler handler = (Handler) xhbVar.b;
        if (handler != null) {
            handler.post(new blc(xhbVar, va3Var, (byte) 0));
        }
        boolean z5 = this.s1;
        bkc bkcVar = this.f1;
        if (!z5) {
            if (this.u1 != null && this.r1 == null) {
                wn3 wn3Var = new wn3(this.a1, bkcVar);
                wn3Var.a = true;
                long j = this.j1;
                long j2 = -9223372036854775807L;
                if (j != -9223372036854775807L) {
                    j2 = -j;
                }
                wn3Var.c = j2;
                ylb ylbVar = this.h;
                ylbVar.getClass();
                wn3Var.g = ylbVar;
                y1f.p(!wn3Var.b);
                if (((lk8) wn3Var.f) == null) {
                    wn3Var.f = new lk8();
                }
                nk8 nk8Var = new nk8(wn3Var);
                wn3Var.b = true;
                if (1 >= nk8Var.p) {
                    nk8Var.p = 1;
                }
                SparseArray sparseArray = nk8Var.c;
                if (sparseArray.indexOfKey(0) >= 0) {
                    mlcVar = (mlc) sparseArray.get(0);
                } else {
                    jk8 jk8Var = new jk8(nk8Var, nk8Var.a);
                    nk8Var.g.add(jk8Var);
                    sparseArray.put(0, jk8Var);
                    mlcVar = jk8Var;
                }
                this.r1 = mlcVar;
            }
            this.s1 = true;
        }
        mlc mlcVar2 = this.r1;
        if (mlcVar2 != null) {
            mlcVar2.b(new sq3(this));
            zjc zjcVar = this.R1;
            if (zjcVar != null) {
                this.r1.t(zjcVar);
            }
            if (this.v1 != null && !this.x1.equals(rra.c)) {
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
        ylb ylbVar2 = this.h;
        ylbVar2.getClass();
        bkcVar.k = ylbVar2;
        bkcVar.e(!z2 ? 1 : 0);
    }

    @Override
    public final boolean r0(long j, long j2, op6 op6Var, ByteBuffer byteBuffer, int i, int i2, int i3, long j3, boolean z, boolean z2, jq4 jq4Var) {
        boolean z3;
        xl4 xl4Var;
        op6Var.getClass();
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
            xl4Var = this.h1;
            if (l == null || l.longValue() >= j3) {
                break;
            }
            priorityQueue.poll();
            xl4Var.b(1000 * l.longValue());
            if (l.longValue() >= this.x && !z3) {
                i4++;
            } else {
                i5++;
            }
        }
        Y0(i4, 0);
        this.O0.d += i5;
        xl4Var.b(j3 * 1000);
        mlc mlcVar = this.r1;
        if (mlcVar != null) {
            if (z && !z2) {
                X0(op6Var, i);
                return true;
            }
            return mlcVar.m(j3, new dq6(this, op6Var, i, j4));
        }
        int a = this.f1.a(j3, j, j2, this.P0.b, z, z2, xl4Var.a(), xl4Var.h, this.g1);
        dz0 dz0Var = this.g1;
        ckc ckcVar = this.k1;
        if (ckcVar != null && a != 5 && a != 4) {
            ckcVar.a(j3, dz0Var.a);
        }
        if (a != 0) {
            if (a != 1) {
                if (a != 2) {
                    if (a != 3) {
                        if (a != 4 && a != 5) {
                            rmb.g(String.valueOf(a));
                            return false;
                        }
                        return false;
                    }
                    X0(op6Var, i);
                    Z0(dz0Var.a);
                    return true;
                }
                Trace.beginSection("dropVideoBuffer");
                op6Var.c(i);
                Trace.endSection();
                Y0(0, 1);
                Z0(dz0Var.a);
                return true;
            }
            long j5 = dz0Var.b;
            long j6 = dz0Var.a;
            if (j5 == this.K1) {
                X0(op6Var, i);
            } else {
                zjc zjcVar = this.R1;
                if (zjcVar != null) {
                    zjcVar.b(j4, j5, jq4Var, this.e0);
                }
                S0(op6Var, i, j5);
            }
            Z0(j6);
            this.K1 = j5;
            return true;
        }
        this.h.getClass();
        long nanoTime = System.nanoTime();
        zjc zjcVar2 = this.R1;
        if (zjcVar2 != null) {
            zjcVar2.b(j4, nanoTime, jq4Var, this.e0);
        }
        S0(op6Var, i, nanoTime);
        Z0(dz0Var.a);
        return true;
    }

    @Override
    public final void s(long j, boolean z, boolean z2) {
        mlc mlcVar = this.r1;
        if (mlcVar != null && !z) {
            mlcVar.o(true);
        }
        if (z2) {
            this.G1 = j;
        }
        super.s(j, z, z2);
        mlc mlcVar2 = this.r1;
        bkc bkcVar = this.f1;
        if (mlcVar2 == null) {
            bkcVar.b.b();
            bkcVar.f = -9223372036854775807L;
            bkcVar.e = Math.min(bkcVar.e, 1);
            bkcVar.h = -9223372036854775807L;
            bkcVar.m = false;
        }
        ckc ckcVar = this.k1;
        if (ckcVar != null) {
            ckcVar.b();
        }
        if (z) {
            mlc mlcVar3 = this.r1;
            if (mlcVar3 != null) {
                mlcVar3.r(false);
            } else {
                bkcVar.c(false);
            }
        }
        R0();
        this.D1 = 0;
    }

    @Override
    public final void t() {
        mlc mlcVar = this.r1;
        if (mlcVar != null && this.b1) {
            mlcVar.release();
        }
    }

    @Override
    public final void u0() {
        mlc mlcVar = this.r1;
        if (mlcVar != null) {
            mlcVar.j();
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
            tj8 tj8Var = this.w1;
            if (tj8Var != null) {
                tj8Var.release();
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
        mlc mlcVar = this.r1;
        if (mlcVar != null) {
            mlcVar.g();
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
        t07 t07Var = this.i1;
        if (t07Var != null) {
            t07Var.c = null;
            ByteBuffer byteBuffer = (ByteBuffer) t07Var.b;
            byteBuffer.position(byteBuffer.limit());
        }
    }

    @Override
    public final void x() {
        Q0();
        int i = this.J1;
        if (i != 0) {
            long j = this.I1;
            xhb xhbVar = this.c1;
            Handler handler = (Handler) xhbVar.b;
            if (handler != null) {
                handler.post(new alc(xhbVar, j, i));
            }
            this.I1 = 0L;
            this.J1 = 0;
        }
        mlc mlcVar = this.r1;
        if (mlcVar != null) {
            mlcVar.f();
        } else {
            bkc bkcVar = this.f1;
            bkcVar.d = false;
            bkcVar.h = -9223372036854775807L;
            gkc gkcVar = bkcVar.b;
            gkcVar.d = false;
            dkc dkcVar = gkcVar.c;
            if (dkcVar != null) {
                dkcVar.b();
            }
            gkcVar.a();
        }
        ckc ckcVar = this.k1;
        if (ckcVar != null) {
            ckcVar.b();
        }
    }

    @Override
    public final void y(jq4[] jq4VarArr, long j, long j2, y27 y27Var) {
        super.y(jq4VarArr, j, j2, y27Var);
        ckc ckcVar = this.k1;
        if (ckcVar != null) {
            ckcVar.b();
        }
    }
}
