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
public class jp6 extends xo6 {
    public static final int[] V1 = {1920, 1600, 1440, 1280, 960, 854, 640, 540, 480};
    public static boolean W1;
    public static boolean X1;
    public int A1;
    public long B1;
    public int C1;
    public int D1;
    public int E1;
    public wy9 F1;
    public long G1;
    public boolean H1;
    public long I1;
    public int J1;
    public long K1;
    public fkc L1;
    public fkc M1;
    public int N1;
    public boolean O1;
    public int P1;
    public ip6 Q1;
    public ric R1;
    public long S1;
    public boolean T1;
    public int U1;
    public final Context a1;
    public final boolean b1;
    public final gbb c1;
    public final byte d1;
    public final boolean e1;
    public final tic f1;
    public final sy0 g1;
    public final al4 h1;
    public final vz6 i1;
    public final long j1;
    public final uic k1;
    public final PriorityQueue l1;
    public rc0 m1;
    public boolean n1;
    public boolean o1;
    public boolean p1;
    public boolean q1;
    public ekc r1;
    public boolean s1;
    public int t1;
    public List u1;
    public Surface v1;
    public ni8 w1;
    public kqa x1;
    public boolean y1;
    public int z1;

    public jp6(defpackage.hp6 r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jp6.<init>(hp6):void");
    }

    public static boolean J0(java.lang.String r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jp6.J0(java.lang.String):boolean");
    }

    public static int K0(defpackage.uo6 r11, defpackage.np4 r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jp6.K0(uo6, np4):int");
    }

    public static List L0(Context context, np4 np4Var, boolean z, boolean z2) {
        List e;
        String str = np4Var.t;
        if (str == null) {
            qq5 qq5Var = sq5.b;
            return yc9.e;
        }
        if (Build.VERSION.SDK_INT >= 26 && "video/dolby-vision".equals(str) && !ss5.b(context)) {
            String c = dp6.c(np4Var);
            if (c == null) {
                qq5 qq5Var2 = sq5.b;
                e = yc9.e;
            } else {
                e = dp6.e(c, z, z2);
            }
            if (!e.isEmpty()) {
                return e;
            }
        }
        return dp6.g(np4Var, z, z2);
    }

    public static int M0(uo6 uo6Var, np4 np4Var) {
        int i = np4Var.u;
        List list = np4Var.w;
        if (i != -1) {
            int size = list.size();
            int i2 = 0;
            for (int i3 = 0; i3 < size; i3++) {
                i2 += ((byte[]) list.get(i3)).length;
            }
            return np4Var.u + i2;
        }
        return K0(uo6Var, np4Var);
    }

    @Override
    public final boolean A0(defpackage.ea3 r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jp6.A0(ea3):boolean");
    }

    @Override
    public final void B(long j, long j2) {
        ekc ekcVar = this.r1;
        if (ekcVar != null) {
            try {
                ekcVar.q(j, j2);
            } catch (dkc e) {
                throw e(e, e.a, false, 7001);
            }
        }
        super.B(j, j2);
    }

    @Override
    public final boolean B0() {
        boolean z;
        if (this.E0) {
            np4 np4Var = this.d0;
            long j = this.I;
            if (j != -9223372036854775807L) {
                if (this.U0 + 1 + j <= Long.MAX_VALUE - (this.P0.c + j)) {
                    z = false;
                    if (this.F1 != null || this.H1 || this.O1 || ((np4Var != null && np4Var.v > 0) || z || this.P0.h != -9223372036854775807L)) {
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
    public final boolean C0(uo6 uo6Var) {
        return O0(uo6Var);
    }

    @Override
    public final boolean D0() {
        uo6 uo6Var = this.j0;
        if (this.r1 != null && uo6Var != null) {
            String str = uo6Var.a;
            if (str.equals("c2.mtk.avc.decoder") || str.equals("c2.mtk.hevc.decoder") || str.equals("c2.mtk.vp9.decoder")) {
                return true;
            }
        }
        return super.D0();
    }

    @Override
    public final void E(float f, float f2) {
        super.E(f, f2);
        ekc ekcVar = this.r1;
        if (ekcVar != null) {
            ekcVar.d(f);
        } else {
            this.f1.g(f);
        }
        uic uicVar = this.k1;
        if (uicVar != null) {
            uicVar.c(f);
        }
    }

    @Override
    public final int F0(np4 np4Var) {
        boolean z;
        boolean z2;
        int i;
        int i2;
        int i3;
        int i4;
        int i5 = 0;
        if (!oi7.m(np4Var.t)) {
            return uv6.a(0, 0, 0, 0);
        }
        if (np4Var.x != null) {
            z = true;
        } else {
            z = false;
        }
        Context context = this.a1;
        List L0 = L0(context, np4Var, z, false);
        if (z && L0.isEmpty()) {
            L0 = L0(context, np4Var, false, false);
        }
        if (L0.isEmpty()) {
            return uv6.a(1, 0, 0, 0);
        }
        int i6 = np4Var.X;
        if (i6 != 0 && i6 != 2) {
            return uv6.a(2, 0, 0, 0);
        }
        uo6 uo6Var = (uo6) L0.get(0);
        boolean e = uo6Var.e(context, np4Var);
        if (!e) {
            for (int i7 = 1; i7 < L0.size(); i7++) {
                uo6 uo6Var2 = (uo6) L0.get(i7);
                if (uo6Var2.e(context, np4Var)) {
                    z2 = false;
                    e = true;
                    uo6Var = uo6Var2;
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
        if (uo6Var.f(np4Var)) {
            i2 = 16;
        } else {
            i2 = 8;
        }
        if (uo6Var.g) {
            i3 = 64;
        } else {
            i3 = 0;
        }
        if (z2) {
            i4 = 128;
        } else {
            i4 = 0;
        }
        if (Build.VERSION.SDK_INT >= 26 && "video/dolby-vision".equals(np4Var.t) && !ss5.b(context)) {
            i4 = 256;
        }
        if (e) {
            List L02 = L0(context, np4Var, z, true);
            if (!L02.isEmpty()) {
                HashMap hashMap = dp6.a;
                ArrayList arrayList = new ArrayList(L02);
                Collections.sort(arrayList, new kz0(new yo6(context, np4Var, (byte) 0), (byte) 5));
                uo6 uo6Var3 = (uo6) arrayList.get(0);
                if (uo6Var3.e(context, np4Var) && uo6Var3.f(np4Var)) {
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
    public final ia3 M(uo6 uo6Var, np4 np4Var, np4 np4Var2, boolean z) {
        byte b;
        int i;
        ia3 b2 = uo6Var.b(np4Var, np4Var2);
        float f = np4Var.F;
        float f2 = np4Var2.F;
        int i2 = b2.e;
        rc0 rc0Var = this.m1;
        rc0Var.getClass();
        if (np4Var2.A > rc0Var.a || np4Var2.B > rc0Var.b) {
            i2 |= 256;
        }
        if (M0(uo6Var, np4Var2) > rc0Var.c) {
            i2 |= 64;
        }
        if (this.A1 != Integer.MIN_VALUE && (i = Build.VERSION.SDK_INT) < 31 && ((i != 30 || Build.MODEL.startsWith("MiTV")) && f != -1.0f && f2 != -1.0f && (!uo6Var.f || !z))) {
            float max = Math.max(f2, f) / Math.min(f2, f);
            if (Math.abs(max - Math.round(max)) > 0.01f) {
                i2 |= 65536;
            }
        }
        int i3 = i2;
        String str = uo6Var.a;
        if (i3 != 0) {
            b = 0;
        } else {
            b = b2.d;
        }
        return new ia3(str, np4Var, np4Var2, b, i3);
    }

    @Override
    public final to6 N(IllegalStateException illegalStateException, uo6 uo6Var) {
        Surface surface = this.v1;
        to6 to6Var = new to6(illegalStateException, uo6Var);
        System.identityHashCode(surface);
        if (surface != null) {
            surface.isValid();
        }
        return to6Var;
    }

    public final android.view.Surface N0(defpackage.uo6 r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jp6.N0(uo6):android.view.Surface");
    }

    public final boolean O0(uo6 uo6Var) {
        if (this.r1 == null) {
            Surface surface = this.v1;
            if ((surface == null || !surface.isValid()) && !V0(uo6Var) && !W0(uo6Var)) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final boolean P0(ea3 ea3Var) {
        if (!m() && !ea3Var.isLastSample()) {
            long j = this.I;
            if (j != -9223372036854775807L && j - (ea3Var.e - this.P0.c) > 100000) {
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
            gbb gbbVar = this.c1;
            Handler handler = (Handler) gbbVar.b;
            if (handler != null) {
                handler.post(new sjc(gbbVar, i, j));
            }
            this.C1 = 0;
            this.B1 = elapsedRealtime;
        }
    }

    public final void R0() {
        qo6 qo6Var;
        if (this.O1 && (qo6Var = this.c0) != null) {
            this.Q1 = new ip6(this, qo6Var);
            if (Build.VERSION.SDK_INT >= 33) {
                Bundle bundle = new Bundle();
                bundle.putInt("tunnel-peek", 1);
                qo6Var.setParameters(bundle);
            }
        }
    }

    public final void S0(qo6 qo6Var, int i, long j) {
        Surface surface;
        Trace.beginSection("releaseOutputBuffer");
        qo6Var.e(i, j);
        Trace.endSection();
        this.O0.e++;
        boolean z = false;
        this.D1 = 0;
        if (this.r1 == null) {
            fkc fkcVar = this.L1;
            boolean equals = fkcVar.equals(fkc.d);
            gbb gbbVar = this.c1;
            if (!equals && !fkcVar.equals(this.M1)) {
                this.M1 = fkcVar;
                gbbVar.t(fkcVar);
            }
            tic ticVar = this.f1;
            if (ticVar.e != 3) {
                z = true;
            }
            ticVar.e = 3;
            ticVar.k.getClass();
            ticVar.g = egc.T(SystemClock.elapsedRealtime());
            if (z && (surface = this.v1) != null) {
                gbbVar.s(surface);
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
        gbb gbbVar = this.c1;
        if (surface2 != surface) {
            this.v1 = surface;
            ekc ekcVar = this.r1;
            tic ticVar = this.f1;
            if (ekcVar == null) {
                ticVar.f(surface);
            }
            boolean z = false;
            this.y1 = false;
            byte b = this.n;
            qo6 qo6Var = this.c0;
            if (qo6Var != null) {
                if (this.r1 == null) {
                    uo6 uo6Var = this.j0;
                    uo6Var.getClass();
                    if (O0(uo6Var) && !this.n1) {
                        Surface N0 = N0(uo6Var);
                        if (N0 != null) {
                            try {
                                qo6Var.k(N0);
                            } catch (Throwable th) {
                                th.printStackTrace();
                                throw new IllegalArgumentException(th);
                            }
                        } else if (Build.VERSION.SDK_INT >= 35) {
                            qo6Var.d();
                        } else {
                            llb.c();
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
                fkc fkcVar = this.M1;
                if (fkcVar != null) {
                    gbbVar.t(fkcVar);
                }
            } else {
                this.M1 = null;
                ekc ekcVar2 = this.r1;
                if (ekcVar2 != null) {
                    ekcVar2.l();
                }
            }
            if (b == 2) {
                ekc ekcVar3 = this.r1;
                if (ekcVar3 != null) {
                    ekcVar3.r(z);
                } else {
                    ticVar.c(z);
                }
            }
            R0();
        } else if (surface != null) {
            fkc fkcVar2 = this.M1;
            if (fkcVar2 != null) {
                gbbVar.t(fkcVar2);
            }
            Surface surface3 = this.v1;
            if (surface3 != null && this.y1) {
                gbbVar.s(surface3);
            }
        }
    }

    @Override
    public final int U(ea3 ea3Var) {
        if (Build.VERSION.SDK_INT >= 34) {
            if ((this.F1 != null || this.O1) && ea3Var.e < this.x && !P0(ea3Var)) {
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
        ba3 ba3Var = this.O0;
        if (z2) {
            int i3 = ba3Var.d + F;
            ba3Var.f += this.E1;
            ba3Var.d = i3 + i + i2;
        } else {
            ba3Var.j++;
            Y0(F + i, this.E1);
            this.O0.d += i2;
        }
        if (S()) {
            d0();
        }
        ekc ekcVar = this.r1;
        if (ekcVar != null) {
            ekcVar.o(false);
        }
        return true;
    }

    @Override
    public final float V(float f, np4 np4Var, np4[] np4VarArr) {
        float f2;
        uo6 uo6Var;
        float f3 = -1.0f;
        for (np4 np4Var2 : np4VarArr) {
            float f4 = np4Var2.F;
            if (f4 != -1.0f) {
                f3 = Math.max(f3, f4);
            }
        }
        if (f3 == -1.0f && this.c0 != null) {
            al4 al4Var = this.h1;
            if (al4Var.a() != -9223372036854775807L) {
                f3 = 1.0E9f / ((float) al4Var.a());
            }
        }
        if (f3 == -1.0f) {
            f2 = -1.0f;
        } else {
            f2 = f3 * f;
        }
        if (this.F1 != null && (uo6Var = this.j0) != null) {
            int i = np4Var.A;
            int i2 = np4Var.B;
            float f5 = -3.4028235E38f;
            if (uo6Var.i) {
                float f6 = uo6Var.l;
                if (f6 != -3.4028235E38f && uo6Var.j == i && uo6Var.k == i2) {
                    f5 = f6;
                } else {
                    f5 = 1024.0f;
                    if (!uo6Var.g(i, i2, 1024.0d)) {
                        float f7 = 0.0f;
                        while (true) {
                            float f8 = f5 - f7;
                            if (Math.abs(f8) <= 5.0f) {
                                break;
                            }
                            float f9 = (f8 / 2.0f) + f7;
                            if (uo6Var.g(i, i2, f9)) {
                                f7 = f9;
                            } else {
                                f5 = f9;
                            }
                        }
                        f5 = f7;
                    }
                    uo6Var.l = f5;
                    uo6Var.j = i;
                    uo6Var.k = i2;
                }
            }
            if (f2 != -1.0f) {
                return Math.max(f2, f5);
            }
            return f5;
        }
        return f2;
    }

    public boolean V0(uo6 uo6Var) {
        if (Build.VERSION.SDK_INT >= 35 && uo6Var.h) {
            return true;
        }
        return false;
    }

    @Override
    public final ArrayList W(np4 np4Var, boolean z) {
        boolean z2 = this.O1;
        Context context = this.a1;
        List L0 = L0(context, np4Var, z, z2);
        HashMap hashMap = dp6.a;
        ArrayList arrayList = new ArrayList(L0);
        Collections.sort(arrayList, new kz0(new yo6(context, np4Var, (byte) 0), (byte) 5));
        return arrayList;
    }

    public boolean W0(uo6 uo6Var) {
        if (!this.O1 && !J0(uo6Var.a)) {
            if (!uo6Var.f || ni8.b(this.a1)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void X0(qo6 qo6Var, int i) {
        Trace.beginSection("skipVideoBuffer");
        qo6Var.c(i);
        Trace.endSection();
        this.O0.f++;
    }

    public final void Y0(int i, int i2) {
        ba3 ba3Var = this.O0;
        ba3Var.h += i;
        int i3 = i + i2;
        ba3Var.g += i3;
        this.C1 += i3;
        int i4 = this.D1 + i3;
        this.D1 = i4;
        ba3Var.i = Math.max(i4, ba3Var.i);
        byte b = this.d1;
        if (b > 0 && this.C1 >= b) {
            Q0();
        }
    }

    @Override
    public final defpackage.ep Z(defpackage.uo6 r25, defpackage.np4 r26, android.media.MediaCrypto r27, float r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jp6.Z(uo6, np4, android.media.MediaCrypto, float):ep");
    }

    public final void Z0(long j) {
        ba3 ba3Var = this.O0;
        ba3Var.k += j;
        ba3Var.l++;
        this.I1 += j;
        this.J1++;
    }

    @Override
    public final void a0(ea3 ea3Var) {
        ByteBuffer byteBuffer = ea3Var.f;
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
                    qo6 qo6Var = this.c0;
                    qo6Var.getClass();
                    Bundle bundle = new Bundle();
                    bundle.putByteArray("hdr10-plus-info", bArr);
                    qo6Var.setParameters(bundle);
                }
            } else if (Build.VERSION.SDK_INT >= 37) {
                byte[] bArr2 = bl2.a;
                int remaining = byteBuffer.remaining();
                byte[] bArr3 = bl2.d;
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
                        qo6 qo6Var2 = this.c0;
                        qo6Var2.getClass();
                        qo6Var2.setParameters(bundle2);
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
                                            qo6 qo6Var = this.c0;
                                            if (qo6Var != null && Build.VERSION.SDK_INT >= 35) {
                                                Bundle bundle = new Bundle();
                                                bundle.putInt("importance", Math.max(0, -this.N1));
                                                qo6Var.setParameters(bundle);
                                                return;
                                            }
                                            return;
                                        case 17:
                                            Surface surface = this.v1;
                                            T0(null);
                                            obj.getClass();
                                            ((jp6) obj).d(1, surface);
                                            return;
                                        case 18:
                                            if (this.F1 != null) {
                                                z = true;
                                            } else {
                                                z = false;
                                            }
                                            wy9 wy9Var = (wy9) obj;
                                            this.F1 = wy9Var;
                                            if (wy9Var == null) {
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
                                kqa kqaVar = (kqa) obj;
                                if (kqaVar.a != 0 && kqaVar.b != 0) {
                                    this.x1 = kqaVar;
                                    ekc ekcVar = this.r1;
                                    if (ekcVar != null) {
                                        Surface surface2 = this.v1;
                                        surface2.getClass();
                                        ekcVar.c(surface2, kqaVar);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            obj.getClass();
                            List list = (List) obj;
                            if (list.equals(sic.a)) {
                                ekc ekcVar2 = this.r1;
                                if (ekcVar2 != null && ekcVar2.v()) {
                                    this.r1.u();
                                    return;
                                }
                                return;
                            }
                            this.u1 = list;
                            ekc ekcVar3 = this.r1;
                            if (ekcVar3 != null) {
                                ekcVar3.p(list);
                                return;
                            }
                            return;
                        }
                        obj.getClass();
                        int intValue = ((Integer) obj).intValue();
                        this.A1 = intValue;
                        ekc ekcVar4 = this.r1;
                        if (ekcVar4 != null) {
                            ekcVar4.k(intValue);
                            return;
                        }
                        yic yicVar = this.f1.b;
                        if (yicVar.i != intValue) {
                            yicVar.i = intValue;
                            yicVar.c(true);
                            return;
                        }
                        return;
                    }
                    obj.getClass();
                    int intValue2 = ((Integer) obj).intValue();
                    this.z1 = intValue2;
                    qo6 qo6Var2 = this.c0;
                    if (qo6Var2 != null) {
                        qo6Var2.j(intValue2);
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
            ric ricVar = (ric) obj;
            this.R1 = ricVar;
            ekc ekcVar5 = this.r1;
            if (ekcVar5 != null) {
                ekcVar5.t(ricVar);
                return;
            }
            return;
        }
        T0(obj);
    }

    @Override
    public final boolean f0(np4 np4Var) {
        ekc ekcVar = this.r1;
        if (ekcVar != null && !ekcVar.v()) {
            try {
                return this.r1.n(np4Var);
            } catch (dkc e) {
                throw this.e(e, np4Var, false, 7000);
            }
        }
        return true;
    }

    @Override
    public final void g0(Exception exc) {
        xjd.d("MediaCodecVideoRenderer", "Video codec error", exc);
        gbb gbbVar = this.c1;
        Handler handler = (Handler) gbbVar.b;
        if (handler != null) {
            handler.post(new sac(gbbVar, exc, (byte) 24));
        }
    }

    @Override
    public final void h0(long j, long j2, String str) {
        String str2;
        boolean z;
        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr;
        gbb gbbVar = this.c1;
        Handler handler = (Handler) gbbVar.b;
        if (handler != null) {
            str2 = str;
            handler.post(new n30(gbbVar, str2, j, j2, (byte) 17));
        } else {
            str2 = str;
        }
        this.n1 = J0(str2);
        uo6 uo6Var = this.j0;
        uo6Var.getClass();
        boolean z2 = false;
        if (Build.VERSION.SDK_INT >= 29 && "video/x-vnd.on2.vp9".equals(uo6Var.b)) {
            MediaCodecInfo.CodecCapabilities codecCapabilities = uo6Var.d;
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
            uo6 uo6Var2 = this.j0;
            uo6Var2.getClass();
            if (uo6Var2.b.equals("video/av01")) {
                z2 = true;
            }
        }
        this.o1 = z2;
        R0();
    }

    @Override
    public final void i() {
        ekc ekcVar = this.r1;
        if (ekcVar != null) {
            int i = this.t1;
            if (i != 0 && i != 1) {
                ekcVar.w();
                return;
            } else {
                this.t1 = 0;
                return;
            }
        }
        tic ticVar = this.f1;
        if (ticVar.e == 0) {
            ticVar.e = 1;
        }
    }

    @Override
    public final void i0(zk2 zk2Var) {
        gbb gbbVar = this.c1;
        Handler handler = (Handler) gbbVar.b;
        if (handler != null) {
            handler.post(new sac(gbbVar, zk2Var, (byte) 22));
        }
    }

    @Override
    public final void j0(String str) {
        gbb gbbVar = this.c1;
        Handler handler = (Handler) gbbVar.b;
        if (handler != null) {
            handler.post(new sac(gbbVar, str, (byte) 25));
        }
    }

    @Override
    public final ia3 k0(ao4 ao4Var) {
        ia3 k0 = super.k0(ao4Var);
        this.q1 = false;
        np4 np4Var = (np4) ao4Var.c;
        np4Var.getClass();
        gbb gbbVar = this.c1;
        Handler handler = (Handler) gbbVar.b;
        if (handler != null) {
            handler.post(new twb(gbbVar, np4Var, k0, (byte) 15));
        }
        uic uicVar = this.k1;
        if (uicVar != null) {
            uicVar.b();
        }
        return k0;
    }

    @Override
    public final String l() {
        return "MediaCodecVideoRenderer";
    }

    @Override
    public final void l0(np4 np4Var, MediaFormat mediaFormat) {
        int integer;
        int i;
        qo6 qo6Var = this.c0;
        if (qo6Var != null) {
            qo6Var.j(this.z1);
        }
        if (this.O1) {
            i = np4Var.A;
            integer = np4Var.B;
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
        float f = np4Var.I;
        int i2 = np4Var.G;
        if (i2 == 90 || i2 == 270) {
            f = 1.0f / f;
            int i3 = integer;
            integer = i;
            i = i3;
        }
        this.L1 = new fkc(f, i, integer);
        ekc ekcVar = this.r1;
        if (ekcVar != null && this.T1) {
            if (i > 0 && integer > 0) {
                mp4 a = np4Var.a();
                a.z = i;
                a.A = integer;
                a.H = f;
                np4 np4Var2 = new np4(a);
                int i4 = this.t1;
                List list = this.u1;
                if (list == null) {
                    qq5 qq5Var = sq5.b;
                    list = yc9.e;
                }
                ekcVar.h(np4Var2, this.P0.b, i4, list);
                this.t1 = 2;
            } else {
                return;
            }
        } else {
            float f2 = np4Var.F;
            al4 al4Var = this.h1;
            al4Var.f = f2;
            al4Var.a.c();
            al4Var.b.c();
            al4Var.c = false;
            al4Var.d = -9223372036854775807L;
            al4Var.e = 0;
            al4Var.c();
        }
        this.T1 = false;
    }

    @Override
    public final boolean n() {
        if (this.K0) {
            ekc ekcVar = this.r1;
            if (ekcVar == null || ekcVar.a()) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jp6.o():boolean");
    }

    @Override
    public final void o0() {
        ekc ekcVar = this.r1;
        if (ekcVar != null) {
            ekcVar.j();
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
    public final void p0(ea3 ea3Var) {
        ByteBuffer byteBuffer;
        int i;
        int i2;
        ByteBuffer byteBuffer2;
        boolean z;
        lm2 lm2Var;
        uo6 uo6Var = this.j0;
        uo6Var.getClass();
        String str = uo6Var.b;
        if (str.equals("video/av01") && (byteBuffer2 = ea3Var.c) != null) {
            np4 np4Var = this.d0;
            if (np4Var != null && (lm2Var = np4Var.L) != null && lm2Var.e > 8) {
                z = true;
            } else {
                z = false;
            }
            if (this.q1 && !byteBuffer2.isReadOnly()) {
                qy0.b(byteBuffer2, false);
            } else if (z && this.o1 && !byteBuffer2.isReadOnly()) {
                qy0.b(byteBuffer2, true);
            }
            vz6 vz6Var = this.i1;
            if (vz6Var != null && ea3Var.isKeyFrame()) {
                int position = byteBuffer2.position();
                int limit = byteBuffer2.limit();
                byteBuffer2.limit(Math.min(limit, position + 500));
                ByteBuffer byteBuffer3 = (ByteBuffer) vz6Var.b;
                byteBuffer3.clear();
                byteBuffer3.put(byteBuffer2);
                byteBuffer3.flip();
                byteBuffer2.position(position);
                byteBuffer2.limit(limit);
            }
        } else if (str.equals("video/hevc") && (byteBuffer = ea3Var.c) != null && this.q1 && !byteBuffer.isReadOnly()) {
            ByteBuffer byteBuffer4 = ea3Var.c;
            int position2 = byteBuffer4.position();
            int limit2 = byteBuffer4.limit();
            if (limit2 - position2 >= 4) {
                while (position2 < limit2) {
                    int a = zse.a(byteBuffer4, position2, limit2);
                    if (a == limit2 || (i = a + 3) >= limit2 || ((i2 = (byteBuffer4.get(i) & 126) >> 1) >= 0 && i2 <= 31)) {
                        break;
                    }
                    if (i2 == 39) {
                        int i3 = a + 5;
                        i = zse.a(byteBuffer4, i3, limit2);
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
        int U = U(ea3Var);
        if ((Build.VERSION.SDK_INT < 34 || (U & 32) == 0) && !this.O1) {
            this.E1++;
        }
    }

    @Override
    public final void q() {
        gbb gbbVar = this.c1;
        this.M1 = null;
        R0();
        this.y1 = false;
        this.Q1 = null;
        this.H1 = B0();
        try {
            super.q();
        } finally {
            gbbVar.k(this.O0);
            gbbVar.t(fkc.d);
        }
    }

    @Override
    public final void r(boolean z, boolean z2) {
        boolean z3;
        ekc ekcVar;
        this.O0 = new Object();
        fe9 fe9Var = this.d;
        fe9Var.getClass();
        boolean z4 = fe9Var.b;
        if (z4 && this.P1 == 0) {
            z3 = false;
        } else {
            z3 = true;
        }
        u0f.p(z3);
        if (this.O1 != z4) {
            this.O1 = z4;
            t0();
        }
        ba3 ba3Var = this.O0;
        gbb gbbVar = this.c1;
        Handler handler = (Handler) gbbVar.b;
        if (handler != null) {
            handler.post(new tjc(gbbVar, ba3Var, (byte) 0));
        }
        boolean z5 = this.s1;
        tic ticVar = this.f1;
        if (!z5) {
            if (this.u1 != null && this.r1 == null) {
                en3 en3Var = new en3(this.a1, ticVar);
                en3Var.a = true;
                long j = this.j1;
                long j2 = -9223372036854775807L;
                if (j != -9223372036854775807L) {
                    j2 = -j;
                }
                en3Var.c = j2;
                skb skbVar = this.h;
                skbVar.getClass();
                en3Var.g = skbVar;
                u0f.p(!en3Var.b);
                if (((fj8) en3Var.f) == null) {
                    en3Var.f = new fj8();
                }
                hj8 hj8Var = new hj8(en3Var);
                en3Var.b = true;
                if (1 >= hj8Var.p) {
                    hj8Var.p = 1;
                }
                SparseArray sparseArray = hj8Var.c;
                if (sparseArray.indexOfKey(0) >= 0) {
                    ekcVar = (ekc) sparseArray.get(0);
                } else {
                    dj8 dj8Var = new dj8(hj8Var, hj8Var.a);
                    hj8Var.g.add(dj8Var);
                    sparseArray.put(0, dj8Var);
                    ekcVar = dj8Var;
                }
                this.r1 = ekcVar;
            }
            this.s1 = true;
        }
        ekc ekcVar2 = this.r1;
        if (ekcVar2 != null) {
            ekcVar2.g(new zh4(this, (byte) 15));
            ric ricVar = this.R1;
            if (ricVar != null) {
                this.r1.t(ricVar);
            }
            if (this.v1 != null && !this.x1.equals(kqa.c)) {
                this.r1.c(this.v1, this.x1);
            }
            this.r1.k(this.A1);
            this.r1.d(this.a0);
            List list = this.u1;
            if (list != null) {
                this.r1.p(list);
            }
            this.t1 = !z2 ? 1 : 0;
            this.S0 = true;
            return;
        }
        skb skbVar2 = this.h;
        skbVar2.getClass();
        ticVar.k = skbVar2;
        ticVar.e(!z2 ? 1 : 0);
    }

    @Override
    public final boolean r0(long j, long j2, qo6 qo6Var, ByteBuffer byteBuffer, int i, int i2, int i3, long j3, boolean z, boolean z2, np4 np4Var) {
        boolean z3;
        al4 al4Var;
        qo6Var.getClass();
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
            al4Var = this.h1;
            if (l == null || l.longValue() >= j3) {
                break;
            }
            priorityQueue.poll();
            al4Var.b(1000 * l.longValue());
            if (l.longValue() >= this.x && !z3) {
                i4++;
            } else {
                i5++;
            }
        }
        Y0(i4, 0);
        this.O0.d += i5;
        al4Var.b(j3 * 1000);
        ekc ekcVar = this.r1;
        if (ekcVar != null) {
            if (z && !z2) {
                X0(qo6Var, i);
                return true;
            }
            return ekcVar.m(j3, new gp6(this, qo6Var, i, j4));
        }
        int a = this.f1.a(j3, j, j2, this.P0.b, z, z2, al4Var.a(), al4Var.h, this.g1);
        sy0 sy0Var = this.g1;
        uic uicVar = this.k1;
        if (uicVar != null && a != 5 && a != 4) {
            uicVar.a(j3, sy0Var.a);
        }
        if (a != 0) {
            if (a != 1) {
                if (a != 2) {
                    if (a != 3) {
                        if (a != 4 && a != 5) {
                            llb.g(String.valueOf(a));
                            return false;
                        }
                        return false;
                    }
                    X0(qo6Var, i);
                    Z0(sy0Var.a);
                    return true;
                }
                Trace.beginSection("dropVideoBuffer");
                qo6Var.c(i);
                Trace.endSection();
                Y0(0, 1);
                Z0(sy0Var.a);
                return true;
            }
            long j5 = sy0Var.b;
            long j6 = sy0Var.a;
            if (j5 == this.K1) {
                X0(qo6Var, i);
            } else {
                ric ricVar = this.R1;
                if (ricVar != null) {
                    ricVar.b(j4, j5, np4Var, this.e0);
                }
                S0(qo6Var, i, j5);
            }
            Z0(j6);
            this.K1 = j5;
            return true;
        }
        this.h.getClass();
        long nanoTime = System.nanoTime();
        ric ricVar2 = this.R1;
        if (ricVar2 != null) {
            ricVar2.b(j4, nanoTime, np4Var, this.e0);
        }
        S0(qo6Var, i, nanoTime);
        Z0(sy0Var.a);
        return true;
    }

    @Override
    public final void s(long j, boolean z, boolean z2) {
        ekc ekcVar = this.r1;
        if (ekcVar != null && !z) {
            ekcVar.o(true);
        }
        if (z2) {
            this.G1 = j;
        }
        super.s(j, z, z2);
        ekc ekcVar2 = this.r1;
        tic ticVar = this.f1;
        if (ekcVar2 == null) {
            ticVar.b.b();
            ticVar.f = -9223372036854775807L;
            ticVar.e = Math.min(ticVar.e, 1);
            ticVar.h = -9223372036854775807L;
            ticVar.m = false;
        }
        uic uicVar = this.k1;
        if (uicVar != null) {
            uicVar.b();
        }
        if (z) {
            ekc ekcVar3 = this.r1;
            if (ekcVar3 != null) {
                ekcVar3.r(false);
            } else {
                ticVar.c(false);
            }
        }
        R0();
        this.D1 = 0;
    }

    @Override
    public final void t() {
        ekc ekcVar = this.r1;
        if (ekcVar != null && this.b1) {
            ekcVar.release();
        }
    }

    @Override
    public final void u0() {
        ekc ekcVar = this.r1;
        if (ekcVar != null) {
            ekcVar.j();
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
            ls2.C(this.X, null);
            this.X = null;
        } finally {
            this.s1 = false;
            this.S1 = -9223372036854775807L;
            this.q1 = false;
            ni8 ni8Var = this.w1;
            if (ni8Var != null) {
                ni8Var.release();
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
        ekc ekcVar = this.r1;
        if (ekcVar != null) {
            ekcVar.f();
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
        vz6 vz6Var = this.i1;
        if (vz6Var != null) {
            vz6Var.c = null;
            ByteBuffer byteBuffer = (ByteBuffer) vz6Var.b;
            byteBuffer.position(byteBuffer.limit());
        }
    }

    @Override
    public final void x() {
        Q0();
        int i = this.J1;
        if (i != 0) {
            long j = this.I1;
            gbb gbbVar = this.c1;
            Handler handler = (Handler) gbbVar.b;
            if (handler != null) {
                handler.post(new sjc(gbbVar, j, i));
            }
            this.I1 = 0L;
            this.J1 = 0;
        }
        ekc ekcVar = this.r1;
        if (ekcVar != null) {
            ekcVar.e();
        } else {
            tic ticVar = this.f1;
            ticVar.d = false;
            ticVar.h = -9223372036854775807L;
            yic yicVar = ticVar.b;
            yicVar.d = false;
            vic vicVar = yicVar.c;
            if (vicVar != null) {
                vicVar.b();
            }
            yicVar.a();
        }
        uic uicVar = this.k1;
        if (uicVar != null) {
            uicVar.b();
        }
    }

    @Override
    public final void y(np4[] np4VarArr, long j, long j2, a27 a27Var) {
        super.y(np4VarArr, j, j2, a27Var);
        uic uicVar = this.k1;
        if (uicVar != null) {
            uicVar.b();
        }
    }
}
