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
public class sr6 extends hr6 {
    public static final int[] V1 = {1920, 1600, 1440, 1280, 960, 854, 640, 540, 480};
    public static boolean W1;
    public static boolean X1;
    public int A1;
    public long B1;
    public int C1;
    public int D1;
    public int E1;
    public h2a F1;
    public long G1;
    public boolean H1;
    public long I1;
    public int J1;
    public long K1;
    public foc L1;
    public foc M1;
    public int N1;
    public boolean O1;
    public int P1;
    public rr6 Q1;
    public pmc R1;
    public long S1;
    public boolean T1;
    public int U1;
    public final Context a1;
    public final boolean b1;
    public final bec c1;
    public final byte d1;
    public final boolean e1;
    public final rmc f1;
    public final vz0 g1;
    public final dn4 h1;
    public final e27 i1;
    public final long j1;
    public final smc k1;
    public final PriorityQueue l1;
    public ud0 m1;
    public boolean n1;
    public boolean o1;
    public boolean p1;
    public boolean q1;
    public eoc r1;
    public boolean s1;
    public int t1;
    public List u1;
    public Surface v1;
    public xl8 w1;
    public gua x1;
    public boolean y1;
    public int z1;

    public sr6(defpackage.qr6 r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sr6.<init>(qr6):void");
    }

    public static boolean J0(java.lang.String r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sr6.J0(java.lang.String):boolean");
    }

    public static int K0(defpackage.er6 r11, defpackage.or4 r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sr6.K0(er6, or4):int");
    }

    public static List L0(Context context, or4 or4Var, boolean z, boolean z2) {
        List e;
        String str = or4Var.t;
        if (str == null) {
            ws5 ws5Var = ys5.b;
            return ig9.e;
        }
        if (Build.VERSION.SDK_INT >= 26 && "video/dolby-vision".equals(str) && !yu5.b(context)) {
            String c = nr6.c(or4Var);
            if (c == null) {
                ws5 ws5Var2 = ys5.b;
                e = ig9.e;
            } else {
                e = nr6.e(c, z, z2);
            }
            if (!e.isEmpty()) {
                return e;
            }
        }
        return nr6.g(or4Var, z, z2);
    }

    public static int M0(er6 er6Var, or4 or4Var) {
        int i = or4Var.u;
        List list = or4Var.w;
        if (i != -1) {
            int size = list.size();
            int i2 = 0;
            for (int i3 = 0; i3 < size; i3++) {
                i2 += ((byte[]) list.get(i3)).length;
            }
            return or4Var.u + i2;
        }
        return K0(er6Var, or4Var);
    }

    @Override
    public final boolean A0(defpackage.wb3 r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sr6.A0(wb3):boolean");
    }

    @Override
    public final void B(long j, long j2) {
        eoc eocVar = this.r1;
        if (eocVar != null) {
            try {
                eocVar.q(j, j2);
            } catch (doc e) {
                throw e(e, e.a, false, 7001);
            }
        }
        super.B(j, j2);
    }

    @Override
    public final boolean B0() {
        boolean z;
        if (this.E0) {
            or4 or4Var = this.d0;
            long j = this.I;
            if (j != -9223372036854775807L) {
                if (this.U0 + 1 + j <= Long.MAX_VALUE - (this.P0.c + j)) {
                    z = false;
                    if (this.F1 != null || this.H1 || this.O1 || ((or4Var != null && or4Var.v > 0) || z || this.P0.h != -9223372036854775807L)) {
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
    public final boolean C0(er6 er6Var) {
        return O0(er6Var);
    }

    @Override
    public final boolean D0() {
        er6 er6Var = this.j0;
        if (this.r1 != null && er6Var != null) {
            String str = er6Var.a;
            if (str.equals("c2.mtk.avc.decoder") || str.equals("c2.mtk.hevc.decoder") || str.equals("c2.mtk.vp9.decoder")) {
                return true;
            }
        }
        return super.D0();
    }

    @Override
    public final void E(float f, float f2) {
        super.E(f, f2);
        eoc eocVar = this.r1;
        if (eocVar != null) {
            eocVar.d(f);
        } else {
            this.f1.g(f);
        }
        smc smcVar = this.k1;
        if (smcVar != null) {
            smcVar.c(f);
        }
    }

    @Override
    public final int F0(or4 or4Var) {
        boolean z;
        boolean z2;
        int i;
        int i2;
        int i3;
        int i4;
        int i5 = 0;
        if (!al7.m(or4Var.t)) {
            return ez6.a(0, 0, 0, 0);
        }
        if (or4Var.x != null) {
            z = true;
        } else {
            z = false;
        }
        Context context = this.a1;
        List L0 = L0(context, or4Var, z, false);
        if (z && L0.isEmpty()) {
            L0 = L0(context, or4Var, false, false);
        }
        if (L0.isEmpty()) {
            return ez6.a(1, 0, 0, 0);
        }
        int i6 = or4Var.X;
        if (i6 != 0 && i6 != 2) {
            return ez6.a(2, 0, 0, 0);
        }
        er6 er6Var = (er6) L0.get(0);
        boolean e = er6Var.e(context, or4Var);
        if (!e) {
            for (int i7 = 1; i7 < L0.size(); i7++) {
                er6 er6Var2 = (er6) L0.get(i7);
                if (er6Var2.e(context, or4Var)) {
                    z2 = false;
                    e = true;
                    er6Var = er6Var2;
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
        if (er6Var.f(or4Var)) {
            i2 = 16;
        } else {
            i2 = 8;
        }
        if (er6Var.g) {
            i3 = 64;
        } else {
            i3 = 0;
        }
        if (z2) {
            i4 = 128;
        } else {
            i4 = 0;
        }
        if (Build.VERSION.SDK_INT >= 26 && "video/dolby-vision".equals(or4Var.t) && !yu5.b(context)) {
            i4 = 256;
        }
        if (e) {
            List L02 = L0(context, or4Var, z, true);
            if (!L02.isEmpty()) {
                HashMap hashMap = nr6.a;
                ArrayList arrayList = new ArrayList(L02);
                Collections.sort(arrayList, new n01(new ir6(context, or4Var, (byte) 0), (byte) 6));
                er6 er6Var3 = (er6) arrayList.get(0);
                if (er6Var3.e(context, or4Var) && er6Var3.f(or4Var)) {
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
    public final ac3 M(er6 er6Var, or4 or4Var, or4 or4Var2, boolean z) {
        byte b;
        int i;
        ac3 b2 = er6Var.b(or4Var, or4Var2);
        float f = or4Var.F;
        float f2 = or4Var2.F;
        int i2 = b2.e;
        ud0 ud0Var = this.m1;
        ud0Var.getClass();
        if (or4Var2.A > ud0Var.a || or4Var2.B > ud0Var.b) {
            i2 |= 256;
        }
        if (M0(er6Var, or4Var2) > ud0Var.c) {
            i2 |= 64;
        }
        if (this.A1 != Integer.MIN_VALUE && (i = Build.VERSION.SDK_INT) < 31 && ((i != 30 || Build.MODEL.startsWith("MiTV")) && f != -1.0f && f2 != -1.0f && (!er6Var.f || !z))) {
            float max = Math.max(f2, f) / Math.min(f2, f);
            if (Math.abs(max - Math.round(max)) > 0.01f) {
                i2 |= 65536;
            }
        }
        int i3 = i2;
        String str = er6Var.a;
        if (i3 != 0) {
            b = 0;
        } else {
            b = b2.d;
        }
        return new ac3(str, or4Var, or4Var2, b, i3);
    }

    @Override
    public final dr6 N(IllegalStateException illegalStateException, er6 er6Var) {
        Surface surface = this.v1;
        dr6 dr6Var = new dr6(illegalStateException, er6Var);
        System.identityHashCode(surface);
        if (surface != null) {
            surface.isValid();
        }
        return dr6Var;
    }

    public final android.view.Surface N0(defpackage.er6 r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sr6.N0(er6):android.view.Surface");
    }

    public final boolean O0(er6 er6Var) {
        if (this.r1 == null) {
            Surface surface = this.v1;
            if ((surface == null || !surface.isValid()) && !V0(er6Var) && !W0(er6Var)) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final boolean P0(wb3 wb3Var) {
        if (!m() && !wb3Var.isLastSample()) {
            long j = this.I;
            if (j != -9223372036854775807L && j - (wb3Var.e - this.P0.c) > 100000) {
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
            bec becVar = this.c1;
            Handler handler = (Handler) becVar.b;
            if (handler != null) {
                handler.post(new rnc(becVar, i, j));
            }
            this.C1 = 0;
            this.B1 = elapsedRealtime;
        }
    }

    public final void R0() {
        ar6 ar6Var;
        if (this.O1 && (ar6Var = this.c0) != null) {
            this.Q1 = new rr6(this, ar6Var);
            if (Build.VERSION.SDK_INT >= 33) {
                Bundle bundle = new Bundle();
                bundle.putInt("tunnel-peek", 1);
                ar6Var.setParameters(bundle);
            }
        }
    }

    public final void S0(ar6 ar6Var, int i, long j) {
        Surface surface;
        Trace.beginSection("releaseOutputBuffer");
        ar6Var.e(i, j);
        Trace.endSection();
        this.O0.e++;
        boolean z = false;
        this.D1 = 0;
        if (this.r1 == null) {
            foc focVar = this.L1;
            boolean equals = focVar.equals(foc.d);
            bec becVar = this.c1;
            if (!equals && !focVar.equals(this.M1)) {
                this.M1 = focVar;
                becVar.v(focVar);
            }
            rmc rmcVar = this.f1;
            if (rmcVar.e != 3) {
                z = true;
            }
            rmcVar.e = 3;
            rmcVar.k.getClass();
            rmcVar.g = dkc.T(SystemClock.elapsedRealtime());
            if (z && (surface = this.v1) != null) {
                becVar.t(surface);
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
        bec becVar = this.c1;
        if (surface2 != surface) {
            this.v1 = surface;
            eoc eocVar = this.r1;
            rmc rmcVar = this.f1;
            if (eocVar == null) {
                rmcVar.f(surface);
            }
            boolean z = false;
            this.y1 = false;
            byte b = this.n;
            ar6 ar6Var = this.c0;
            if (ar6Var != null) {
                if (this.r1 == null) {
                    er6 er6Var = this.j0;
                    er6Var.getClass();
                    if (O0(er6Var) && !this.n1) {
                        Surface N0 = N0(er6Var);
                        if (N0 != null) {
                            try {
                                ar6Var.k(N0);
                            } catch (Throwable th) {
                                th.printStackTrace();
                                throw new IllegalArgumentException(th);
                            }
                        } else if (Build.VERSION.SDK_INT >= 35) {
                            ar6Var.d();
                        } else {
                            fpb.b();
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
                foc focVar = this.M1;
                if (focVar != null) {
                    becVar.v(focVar);
                }
            } else {
                this.M1 = null;
                eoc eocVar2 = this.r1;
                if (eocVar2 != null) {
                    eocVar2.l();
                }
            }
            if (b == 2) {
                eoc eocVar3 = this.r1;
                if (eocVar3 != null) {
                    eocVar3.r(z);
                } else {
                    rmcVar.c(z);
                }
            }
            R0();
        } else if (surface != null) {
            foc focVar2 = this.M1;
            if (focVar2 != null) {
                becVar.v(focVar2);
            }
            Surface surface3 = this.v1;
            if (surface3 != null && this.y1) {
                becVar.t(surface3);
            }
        }
    }

    @Override
    public final int U(wb3 wb3Var) {
        if (Build.VERSION.SDK_INT >= 34) {
            if ((this.F1 != null || this.O1) && wb3Var.e < this.x && !P0(wb3Var)) {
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
        tb3 tb3Var = this.O0;
        if (z2) {
            int i3 = tb3Var.d + F;
            tb3Var.f += this.E1;
            tb3Var.d = i3 + i + i2;
        } else {
            tb3Var.j++;
            Y0(F + i, this.E1);
            this.O0.d += i2;
        }
        if (S()) {
            d0();
        }
        eoc eocVar = this.r1;
        if (eocVar != null) {
            eocVar.o(false);
        }
        return true;
    }

    @Override
    public final float V(float f, or4 or4Var, or4[] or4VarArr) {
        float f2;
        er6 er6Var;
        float f3 = -1.0f;
        for (or4 or4Var2 : or4VarArr) {
            float f4 = or4Var2.F;
            if (f4 != -1.0f) {
                f3 = Math.max(f3, f4);
            }
        }
        if (f3 == -1.0f && this.c0 != null) {
            dn4 dn4Var = this.h1;
            if (dn4Var.a() != -9223372036854775807L) {
                f3 = 1.0E9f / ((float) dn4Var.a());
            }
        }
        if (f3 == -1.0f) {
            f2 = -1.0f;
        } else {
            f2 = f3 * f;
        }
        if (this.F1 != null && (er6Var = this.j0) != null) {
            int i = or4Var.A;
            int i2 = or4Var.B;
            float f5 = -3.4028235E38f;
            if (er6Var.i) {
                float f6 = er6Var.l;
                if (f6 != -3.4028235E38f && er6Var.j == i && er6Var.k == i2) {
                    f5 = f6;
                } else {
                    f5 = 1024.0f;
                    if (!er6Var.g(i, i2, 1024.0d)) {
                        float f7 = 0.0f;
                        while (true) {
                            float f8 = f5 - f7;
                            if (Math.abs(f8) <= 5.0f) {
                                break;
                            }
                            float f9 = (f8 / 2.0f) + f7;
                            if (er6Var.g(i, i2, f9)) {
                                f7 = f9;
                            } else {
                                f5 = f9;
                            }
                        }
                        f5 = f7;
                    }
                    er6Var.l = f5;
                    er6Var.j = i;
                    er6Var.k = i2;
                }
            }
            if (f2 != -1.0f) {
                return Math.max(f2, f5);
            }
            return f5;
        }
        return f2;
    }

    public boolean V0(er6 er6Var) {
        if (Build.VERSION.SDK_INT >= 35 && er6Var.h) {
            return true;
        }
        return false;
    }

    @Override
    public final ArrayList W(or4 or4Var, boolean z) {
        boolean z2 = this.O1;
        Context context = this.a1;
        List L0 = L0(context, or4Var, z, z2);
        HashMap hashMap = nr6.a;
        ArrayList arrayList = new ArrayList(L0);
        Collections.sort(arrayList, new n01(new ir6(context, or4Var, (byte) 0), (byte) 6));
        return arrayList;
    }

    public boolean W0(er6 er6Var) {
        if (!this.O1 && !J0(er6Var.a)) {
            if (!er6Var.f || xl8.b(this.a1)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void X0(ar6 ar6Var, int i) {
        Trace.beginSection("skipVideoBuffer");
        ar6Var.c(i);
        Trace.endSection();
        this.O0.f++;
    }

    public final void Y0(int i, int i2) {
        tb3 tb3Var = this.O0;
        tb3Var.h += i;
        int i3 = i + i2;
        tb3Var.g += i3;
        this.C1 += i3;
        int i4 = this.D1 + i3;
        this.D1 = i4;
        tb3Var.i = Math.max(i4, tb3Var.i);
        byte b = this.d1;
        if (b > 0 && this.C1 >= b) {
            Q0();
        }
    }

    @Override
    public final defpackage.wp Z(defpackage.er6 r25, defpackage.or4 r26, android.media.MediaCrypto r27, float r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sr6.Z(er6, or4, android.media.MediaCrypto, float):wp");
    }

    public final void Z0(long j) {
        tb3 tb3Var = this.O0;
        tb3Var.k += j;
        tb3Var.l++;
        this.I1 += j;
        this.J1++;
    }

    @Override
    public final void a0(wb3 wb3Var) {
        ByteBuffer byteBuffer = wb3Var.f;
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
                    ar6 ar6Var = this.c0;
                    ar6Var.getClass();
                    Bundle bundle = new Bundle();
                    bundle.putByteArray("hdr10-plus-info", bArr);
                    ar6Var.setParameters(bundle);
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
                    this.q1 = z;
                    if (z) {
                        Bundle bundle2 = new Bundle();
                        bundle2.putByteArray("hdr-st2094-50-info", bArr4);
                        ar6 ar6Var2 = this.c0;
                        ar6Var2.getClass();
                        ar6Var2.setParameters(bundle2);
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
                                            ar6 ar6Var = this.c0;
                                            if (ar6Var != null && Build.VERSION.SDK_INT >= 35) {
                                                Bundle bundle = new Bundle();
                                                bundle.putInt("importance", Math.max(0, -this.N1));
                                                ar6Var.setParameters(bundle);
                                                return;
                                            }
                                            return;
                                        case 17:
                                            Surface surface = this.v1;
                                            T0(null);
                                            obj.getClass();
                                            ((sr6) obj).d(1, surface);
                                            return;
                                        case 18:
                                            if (this.F1 != null) {
                                                z = true;
                                            } else {
                                                z = false;
                                            }
                                            h2a h2aVar = (h2a) obj;
                                            this.F1 = h2aVar;
                                            if (h2aVar == null) {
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
                                gua guaVar = (gua) obj;
                                if (guaVar.a != 0 && guaVar.b != 0) {
                                    this.x1 = guaVar;
                                    eoc eocVar = this.r1;
                                    if (eocVar != null) {
                                        Surface surface2 = this.v1;
                                        surface2.getClass();
                                        eocVar.c(surface2, guaVar);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            obj.getClass();
                            List list = (List) obj;
                            if (list.equals(qmc.a)) {
                                eoc eocVar2 = this.r1;
                                if (eocVar2 != null && eocVar2.v()) {
                                    this.r1.u();
                                    return;
                                }
                                return;
                            }
                            this.u1 = list;
                            eoc eocVar3 = this.r1;
                            if (eocVar3 != null) {
                                eocVar3.p(list);
                                return;
                            }
                            return;
                        }
                        obj.getClass();
                        int intValue = ((Integer) obj).intValue();
                        this.A1 = intValue;
                        eoc eocVar4 = this.r1;
                        if (eocVar4 != null) {
                            eocVar4.j(intValue);
                            return;
                        }
                        wmc wmcVar = this.f1.b;
                        if (wmcVar.i != intValue) {
                            wmcVar.i = intValue;
                            wmcVar.c(true);
                            return;
                        }
                        return;
                    }
                    obj.getClass();
                    int intValue2 = ((Integer) obj).intValue();
                    this.z1 = intValue2;
                    ar6 ar6Var2 = this.c0;
                    if (ar6Var2 != null) {
                        ar6Var2.j(intValue2);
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
            pmc pmcVar = (pmc) obj;
            this.R1 = pmcVar;
            eoc eocVar5 = this.r1;
            if (eocVar5 != null) {
                eocVar5.t(pmcVar);
                return;
            }
            return;
        }
        T0(obj);
    }

    @Override
    public final void f() {
        eoc eocVar = this.r1;
        if (eocVar != null) {
            int i = this.t1;
            if (i != 0 && i != 1) {
                eocVar.w();
                return;
            } else {
                this.t1 = 0;
                return;
            }
        }
        rmc rmcVar = this.f1;
        if (rmcVar.e == 0) {
            rmcVar.e = 1;
        }
    }

    @Override
    public final boolean f0(or4 or4Var) {
        eoc eocVar = this.r1;
        if (eocVar != null && !eocVar.v()) {
            try {
                return this.r1.n(or4Var);
            } catch (doc e) {
                throw this.e(e, or4Var, false, 7000);
            }
        }
        return true;
    }

    @Override
    public final void g0(Exception exc) {
        vnd.d("MediaCodecVideoRenderer", "Video codec error", exc);
        bec becVar = this.c1;
        Handler handler = (Handler) becVar.b;
        if (handler != null) {
            handler.post(new bnc(becVar, exc, (byte) 6));
        }
    }

    @Override
    public final void h0(long j, long j2, String str) {
        String str2;
        boolean z;
        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr;
        bec becVar = this.c1;
        Handler handler = (Handler) becVar.b;
        if (handler != null) {
            str2 = str;
            handler.post(new q40(becVar, str2, j, j2, (byte) 17));
        } else {
            str2 = str;
        }
        this.n1 = J0(str2);
        er6 er6Var = this.j0;
        er6Var.getClass();
        boolean z2 = false;
        if (Build.VERSION.SDK_INT >= 29 && "video/x-vnd.on2.vp9".equals(er6Var.b)) {
            MediaCodecInfo.CodecCapabilities codecCapabilities = er6Var.d;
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
            er6 er6Var2 = this.j0;
            er6Var2.getClass();
            if (er6Var2.b.equals("video/av01")) {
                z2 = true;
            }
        }
        this.o1 = z2;
        R0();
    }

    @Override
    public final String i() {
        return "MediaCodecVideoRenderer";
    }

    @Override
    public final void i0(km2 km2Var) {
        bec becVar = this.c1;
        Handler handler = (Handler) becVar.b;
        if (handler != null) {
            handler.post(new bnc(becVar, km2Var, (byte) 4));
        }
    }

    @Override
    public final void j0(String str) {
        bec becVar = this.c1;
        Handler handler = (Handler) becVar.b;
        if (handler != null) {
            handler.post(new bnc(becVar, str, (byte) 7));
        }
    }

    @Override
    public final ac3 k0(xp4 xp4Var) {
        ac3 k0 = super.k0(xp4Var);
        this.q1 = false;
        or4 or4Var = (or4) xp4Var.c;
        or4Var.getClass();
        bec becVar = this.c1;
        Handler handler = (Handler) becVar.b;
        if (handler != null) {
            handler.post(new oyb(becVar, or4Var, k0, (byte) 17));
        }
        smc smcVar = this.k1;
        if (smcVar != null) {
            smcVar.b();
        }
        return k0;
    }

    @Override
    public final void l0(or4 or4Var, MediaFormat mediaFormat) {
        int integer;
        int i;
        ar6 ar6Var = this.c0;
        if (ar6Var != null) {
            ar6Var.j(this.z1);
        }
        if (this.O1) {
            i = or4Var.A;
            integer = or4Var.B;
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
        float f = or4Var.I;
        int i2 = or4Var.G;
        if (i2 == 90 || i2 == 270) {
            f = 1.0f / f;
            int i3 = integer;
            integer = i;
            i = i3;
        }
        this.L1 = new foc(f, i, integer);
        eoc eocVar = this.r1;
        if (eocVar != null && this.T1) {
            if (i > 0 && integer > 0) {
                nr4 a = or4Var.a();
                a.z = i;
                a.A = integer;
                a.H = f;
                or4 or4Var2 = new or4(a);
                int i4 = this.t1;
                List list = this.u1;
                if (list == null) {
                    ws5 ws5Var = ys5.b;
                    list = ig9.e;
                }
                eocVar.g(or4Var2, this.P0.b, i4, list);
                this.t1 = 2;
            } else {
                return;
            }
        } else {
            float f2 = or4Var.F;
            dn4 dn4Var = this.h1;
            dn4Var.f = f2;
            dn4Var.a.c();
            dn4Var.b.c();
            dn4Var.c = false;
            dn4Var.d = -9223372036854775807L;
            dn4Var.e = 0;
            dn4Var.c();
        }
        this.T1 = false;
    }

    @Override
    public final boolean n() {
        if (this.K0) {
            eoc eocVar = this.r1;
            if (eocVar == null || eocVar.a()) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sr6.o():boolean");
    }

    @Override
    public final void o0() {
        eoc eocVar = this.r1;
        if (eocVar != null) {
            eocVar.i();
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
    public final void p0(wb3 wb3Var) {
        ByteBuffer byteBuffer;
        int i;
        int i2;
        ByteBuffer byteBuffer2;
        boolean z;
        wn2 wn2Var;
        er6 er6Var = this.j0;
        er6Var.getClass();
        String str = er6Var.b;
        if (str.equals("video/av01") && (byteBuffer2 = wb3Var.c) != null) {
            or4 or4Var = this.d0;
            if (or4Var != null && (wn2Var = or4Var.L) != null && wn2Var.e > 8) {
                z = true;
            } else {
                z = false;
            }
            if (this.q1 && !byteBuffer2.isReadOnly()) {
                tz0.b(byteBuffer2, false);
            } else if (z && this.o1 && !byteBuffer2.isReadOnly()) {
                tz0.b(byteBuffer2, true);
            }
            e27 e27Var = this.i1;
            if (e27Var != null && wb3Var.isKeyFrame()) {
                int position = byteBuffer2.position();
                int limit = byteBuffer2.limit();
                byteBuffer2.limit(Math.min(limit, position + 500));
                ByteBuffer byteBuffer3 = (ByteBuffer) e27Var.b;
                byteBuffer3.clear();
                byteBuffer3.put(byteBuffer2);
                byteBuffer3.flip();
                byteBuffer2.position(position);
                byteBuffer2.limit(limit);
            }
        } else if (str.equals("video/hevc") && (byteBuffer = wb3Var.c) != null && this.q1 && !byteBuffer.isReadOnly()) {
            ByteBuffer byteBuffer4 = wb3Var.c;
            int position2 = byteBuffer4.position();
            int limit2 = byteBuffer4.limit();
            if (limit2 - position2 >= 4) {
                while (position2 < limit2) {
                    int a = ywe.a(byteBuffer4, position2, limit2);
                    if (a == limit2 || (i = a + 3) >= limit2 || ((i2 = (byteBuffer4.get(i) & 126) >> 1) >= 0 && i2 <= 31)) {
                        break;
                    }
                    if (i2 == 39) {
                        int i3 = a + 5;
                        i = ywe.a(byteBuffer4, i3, limit2);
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
        int U = U(wb3Var);
        if ((Build.VERSION.SDK_INT < 34 || (U & 32) == 0) && !this.O1) {
            this.E1++;
        }
    }

    @Override
    public final void q() {
        bec becVar = this.c1;
        this.M1 = null;
        R0();
        this.y1 = false;
        this.Q1 = null;
        this.H1 = B0();
        try {
            super.q();
        } finally {
            becVar.l(this.O0);
            becVar.v(foc.d);
        }
    }

    @Override
    public final void r(boolean z, boolean z2) {
        boolean z3;
        eoc eocVar;
        this.O0 = new Object();
        qh9 qh9Var = this.d;
        qh9Var.getClass();
        boolean z4 = qh9Var.b;
        if (z4 && this.P1 == 0) {
            z3 = false;
        } else {
            z3 = true;
        }
        u4f.p(z3);
        if (this.O1 != z4) {
            this.O1 = z4;
            t0();
        }
        tb3 tb3Var = this.O0;
        bec becVar = this.c1;
        Handler handler = (Handler) becVar.b;
        if (handler != null) {
            handler.post(new snc(becVar, tb3Var, (byte) 0));
        }
        boolean z5 = this.s1;
        rmc rmcVar = this.f1;
        if (!z5) {
            if (this.u1 != null && this.r1 == null) {
                yo3 yo3Var = new yo3(this.a1, rmcVar);
                yo3Var.a = true;
                long j = this.j1;
                long j2 = -9223372036854775807L;
                if (j != -9223372036854775807L) {
                    j2 = -j;
                }
                yo3Var.c = j2;
                mob mobVar = this.h;
                mobVar.getClass();
                yo3Var.g = mobVar;
                u4f.p(!yo3Var.b);
                if (((pm8) yo3Var.f) == null) {
                    yo3Var.f = new pm8();
                }
                rm8 rm8Var = new rm8(yo3Var);
                yo3Var.b = true;
                if (1 >= rm8Var.p) {
                    rm8Var.p = 1;
                }
                SparseArray sparseArray = rm8Var.c;
                if (sparseArray.indexOfKey(0) >= 0) {
                    eocVar = (eoc) sparseArray.get(0);
                } else {
                    nm8 nm8Var = new nm8(rm8Var, rm8Var.a);
                    rm8Var.g.add(nm8Var);
                    sparseArray.put(0, nm8Var);
                    eocVar = nm8Var;
                }
                this.r1 = eocVar;
            }
            this.s1 = true;
        }
        eoc eocVar2 = this.r1;
        if (eocVar2 != null) {
            eocVar2.k(new ad3(this, (byte) 22));
            pmc pmcVar = this.R1;
            if (pmcVar != null) {
                this.r1.t(pmcVar);
            }
            if (this.v1 != null && !this.x1.equals(gua.c)) {
                this.r1.c(this.v1, this.x1);
            }
            this.r1.j(this.A1);
            this.r1.d(this.a0);
            List list = this.u1;
            if (list != null) {
                this.r1.p(list);
            }
            this.t1 = !z2 ? 1 : 0;
            this.S0 = true;
            return;
        }
        mob mobVar2 = this.h;
        mobVar2.getClass();
        rmcVar.k = mobVar2;
        rmcVar.e(!z2 ? 1 : 0);
    }

    @Override
    public final boolean r0(long j, long j2, ar6 ar6Var, ByteBuffer byteBuffer, int i, int i2, int i3, long j3, boolean z, boolean z2, or4 or4Var) {
        boolean z3;
        dn4 dn4Var;
        ar6Var.getClass();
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
            dn4Var = this.h1;
            if (l == null || l.longValue() >= j3) {
                break;
            }
            priorityQueue.poll();
            dn4Var.b(1000 * l.longValue());
            if (l.longValue() >= this.x && !z3) {
                i4++;
            } else {
                i5++;
            }
        }
        Y0(i4, 0);
        this.O0.d += i5;
        dn4Var.b(j3 * 1000);
        eoc eocVar = this.r1;
        if (eocVar != null) {
            if (z && !z2) {
                X0(ar6Var, i);
                return true;
            }
            return eocVar.m(j3, new pr6(this, ar6Var, i, j4));
        }
        int a = this.f1.a(j3, j, j2, this.P0.b, z, z2, dn4Var.a(), dn4Var.h, this.g1);
        vz0 vz0Var = this.g1;
        smc smcVar = this.k1;
        if (smcVar != null && a != 5 && a != 4) {
            smcVar.a(j3, vz0Var.a);
        }
        if (a != 0) {
            if (a != 1) {
                if (a != 2) {
                    if (a != 3) {
                        if (a != 4 && a != 5) {
                            fpb.c(String.valueOf(a));
                            return false;
                        }
                        return false;
                    }
                    X0(ar6Var, i);
                    Z0(vz0Var.a);
                    return true;
                }
                Trace.beginSection("dropVideoBuffer");
                ar6Var.c(i);
                Trace.endSection();
                Y0(0, 1);
                Z0(vz0Var.a);
                return true;
            }
            long j5 = vz0Var.b;
            long j6 = vz0Var.a;
            if (j5 == this.K1) {
                X0(ar6Var, i);
            } else {
                pmc pmcVar = this.R1;
                if (pmcVar != null) {
                    pmcVar.b(j4, j5, or4Var, this.e0);
                }
                S0(ar6Var, i, j5);
            }
            Z0(j6);
            this.K1 = j5;
            return true;
        }
        this.h.getClass();
        long nanoTime = System.nanoTime();
        pmc pmcVar2 = this.R1;
        if (pmcVar2 != null) {
            pmcVar2.b(j4, nanoTime, or4Var, this.e0);
        }
        S0(ar6Var, i, nanoTime);
        Z0(vz0Var.a);
        return true;
    }

    @Override
    public final void s(long j, boolean z, boolean z2) {
        eoc eocVar = this.r1;
        if (eocVar != null && !z) {
            eocVar.o(true);
        }
        if (z2) {
            this.G1 = j;
        }
        super.s(j, z, z2);
        eoc eocVar2 = this.r1;
        rmc rmcVar = this.f1;
        if (eocVar2 == null) {
            rmcVar.b.b();
            rmcVar.f = -9223372036854775807L;
            rmcVar.e = Math.min(rmcVar.e, 1);
            rmcVar.h = -9223372036854775807L;
            rmcVar.m = false;
        }
        smc smcVar = this.k1;
        if (smcVar != null) {
            smcVar.b();
        }
        if (z) {
            eoc eocVar3 = this.r1;
            if (eocVar3 != null) {
                eocVar3.r(false);
            } else {
                rmcVar.c(false);
            }
        }
        R0();
        this.D1 = 0;
    }

    @Override
    public final void t() {
        eoc eocVar = this.r1;
        if (eocVar != null && this.b1) {
            eocVar.release();
        }
    }

    @Override
    public final void u0() {
        eoc eocVar = this.r1;
        if (eocVar != null) {
            eocVar.i();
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
            gu2.C(this.X, null);
            this.X = null;
        } finally {
            this.s1 = false;
            this.S1 = -9223372036854775807L;
            this.q1 = false;
            xl8 xl8Var = this.w1;
            if (xl8Var != null) {
                xl8Var.release();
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
        eoc eocVar = this.r1;
        if (eocVar != null) {
            eocVar.f();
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
        e27 e27Var = this.i1;
        if (e27Var != null) {
            e27Var.c = null;
            ByteBuffer byteBuffer = (ByteBuffer) e27Var.b;
            byteBuffer.position(byteBuffer.limit());
        }
    }

    @Override
    public final void x() {
        Q0();
        int i = this.J1;
        if (i != 0) {
            long j = this.I1;
            bec becVar = this.c1;
            Handler handler = (Handler) becVar.b;
            if (handler != null) {
                handler.post(new rnc(becVar, j, i));
            }
            this.I1 = 0L;
            this.J1 = 0;
        }
        eoc eocVar = this.r1;
        if (eocVar != null) {
            eocVar.e();
        } else {
            rmc rmcVar = this.f1;
            rmcVar.d = false;
            rmcVar.h = -9223372036854775807L;
            wmc wmcVar = rmcVar.b;
            wmcVar.d = false;
            tmc tmcVar = wmcVar.c;
            if (tmcVar != null) {
                tmcVar.b();
            }
            wmcVar.a();
        }
        smc smcVar = this.k1;
        if (smcVar != null) {
            smcVar.b();
        }
    }

    @Override
    public final void y(or4[] or4VarArr, long j, long j2, j47 j47Var) {
        super.y(or4VarArr, j, j2, j47Var);
        smc smcVar = this.k1;
        if (smcVar != null) {
            smcVar.b();
        }
    }
}
