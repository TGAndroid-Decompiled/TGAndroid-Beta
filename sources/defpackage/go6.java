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
public class go6 extends vn6 {
    public static final int[] V1 = {1920, 1600, 1440, 1280, 960, 854, 640, 540, 480};
    public static boolean W1;
    public static boolean X1;
    public int A1;
    public long B1;
    public int C1;
    public int D1;
    public int E1;
    public px9 F1;
    public long G1;
    public boolean H1;
    public long I1;
    public int J1;
    public long K1;
    public xic L1;
    public xic M1;
    public int N1;
    public boolean O1;
    public int P1;
    public fo6 Q1;
    public jhc R1;
    public long S1;
    public boolean T1;
    public int U1;
    public final Context a1;
    public final boolean b1;
    public final z9b c1;
    public final byte d1;
    public final boolean e1;
    public final lhc f1;
    public final sy0 g1;
    public final vk4 h1;
    public final uy6 i1;
    public final long j1;
    public final mhc k1;
    public final PriorityQueue l1;
    public rc0 m1;
    public boolean n1;
    public boolean o1;
    public boolean p1;
    public boolean q1;
    public wic r1;
    public boolean s1;
    public int t1;
    public List u1;
    public Surface v1;
    public fh8 w1;
    public dpa x1;
    public boolean y1;
    public int z1;

    public go6(defpackage.eo6 r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.go6.<init>(eo6):void");
    }

    public static boolean J0(java.lang.String r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.go6.J0(java.lang.String):boolean");
    }

    public static int K0(defpackage.sn6 r11, defpackage.ip4 r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.go6.K0(sn6, ip4):int");
    }

    public static List L0(Context context, ip4 ip4Var, boolean z, boolean z2) {
        List e;
        String str = ip4Var.t;
        if (str == null) {
            mp5 mp5Var = op5.b;
            return rb9.e;
        }
        if (Build.VERSION.SDK_INT >= 26 && "video/dolby-vision".equals(str) && !pr5.b(context)) {
            String c = bo6.c(ip4Var);
            if (c == null) {
                mp5 mp5Var2 = op5.b;
                e = rb9.e;
            } else {
                e = bo6.e(c, z, z2);
            }
            if (!e.isEmpty()) {
                return e;
            }
        }
        return bo6.g(ip4Var, z, z2);
    }

    public static int M0(sn6 sn6Var, ip4 ip4Var) {
        int i = ip4Var.u;
        List list = ip4Var.w;
        if (i != -1) {
            int size = list.size();
            int i2 = 0;
            for (int i3 = 0; i3 < size; i3++) {
                i2 += ((byte[]) list.get(i3)).length;
            }
            return ip4Var.u + i2;
        }
        return K0(sn6Var, ip4Var);
    }

    @Override
    public final boolean A0(defpackage.ba3 r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.go6.A0(ba3):boolean");
    }

    @Override
    public final void B(long j, long j2) {
        wic wicVar = this.r1;
        if (wicVar != null) {
            try {
                wicVar.q(j, j2);
            } catch (vic e) {
                throw e(e, e.a, false, 7001);
            }
        }
        super.B(j, j2);
    }

    @Override
    public final boolean B0() {
        boolean z;
        if (this.E0) {
            ip4 ip4Var = this.d0;
            long j = this.I;
            if (j != -9223372036854775807L) {
                if (this.U0 + 1 + j <= Long.MAX_VALUE - (this.P0.c + j)) {
                    z = false;
                    if (this.F1 != null || this.H1 || this.O1 || ((ip4Var != null && ip4Var.v > 0) || z || this.P0.h != -9223372036854775807L)) {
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
    public final boolean C0(sn6 sn6Var) {
        return O0(sn6Var);
    }

    @Override
    public final boolean D0() {
        sn6 sn6Var = this.j0;
        if (this.r1 != null && sn6Var != null) {
            String str = sn6Var.a;
            if (str.equals("c2.mtk.avc.decoder") || str.equals("c2.mtk.hevc.decoder") || str.equals("c2.mtk.vp9.decoder")) {
                return true;
            }
        }
        return super.D0();
    }

    @Override
    public final void E(float f, float f2) {
        super.E(f, f2);
        wic wicVar = this.r1;
        if (wicVar != null) {
            wicVar.d(f);
        } else {
            this.f1.g(f);
        }
        mhc mhcVar = this.k1;
        if (mhcVar != null) {
            mhcVar.c(f);
        }
    }

    @Override
    public final int F0(ip4 ip4Var) {
        boolean z;
        boolean z2;
        int i;
        int i2;
        int i3;
        int i4;
        int i5 = 0;
        if (!lh7.m(ip4Var.t)) {
            return uv6.a(0, 0, 0, 0);
        }
        if (ip4Var.x != null) {
            z = true;
        } else {
            z = false;
        }
        Context context = this.a1;
        List L0 = L0(context, ip4Var, z, false);
        if (z && L0.isEmpty()) {
            L0 = L0(context, ip4Var, false, false);
        }
        if (L0.isEmpty()) {
            return uv6.a(1, 0, 0, 0);
        }
        int i6 = ip4Var.X;
        if (i6 != 0 && i6 != 2) {
            return uv6.a(2, 0, 0, 0);
        }
        sn6 sn6Var = (sn6) L0.get(0);
        boolean e = sn6Var.e(context, ip4Var);
        if (!e) {
            for (int i7 = 1; i7 < L0.size(); i7++) {
                sn6 sn6Var2 = (sn6) L0.get(i7);
                if (sn6Var2.e(context, ip4Var)) {
                    z2 = false;
                    e = true;
                    sn6Var = sn6Var2;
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
        if (sn6Var.f(ip4Var)) {
            i2 = 16;
        } else {
            i2 = 8;
        }
        if (sn6Var.g) {
            i3 = 64;
        } else {
            i3 = 0;
        }
        if (z2) {
            i4 = 128;
        } else {
            i4 = 0;
        }
        if (Build.VERSION.SDK_INT >= 26 && "video/dolby-vision".equals(ip4Var.t) && !pr5.b(context)) {
            i4 = 256;
        }
        if (e) {
            List L02 = L0(context, ip4Var, z, true);
            if (!L02.isEmpty()) {
                HashMap hashMap = bo6.a;
                ArrayList arrayList = new ArrayList(L02);
                Collections.sort(arrayList, new kz0(new wn6(context, ip4Var, (byte) 0), (byte) 4));
                sn6 sn6Var3 = (sn6) arrayList.get(0);
                if (sn6Var3.e(context, ip4Var) && sn6Var3.f(ip4Var)) {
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
    public final fa3 M(sn6 sn6Var, ip4 ip4Var, ip4 ip4Var2, boolean z) {
        byte b;
        int i;
        fa3 b2 = sn6Var.b(ip4Var, ip4Var2);
        float f = ip4Var.F;
        float f2 = ip4Var2.F;
        int i2 = b2.e;
        rc0 rc0Var = this.m1;
        rc0Var.getClass();
        if (ip4Var2.A > rc0Var.a || ip4Var2.B > rc0Var.b) {
            i2 |= 256;
        }
        if (M0(sn6Var, ip4Var2) > rc0Var.c) {
            i2 |= 64;
        }
        if (this.A1 != Integer.MIN_VALUE && (i = Build.VERSION.SDK_INT) < 31 && ((i != 30 || Build.MODEL.startsWith("MiTV")) && f != -1.0f && f2 != -1.0f && (!sn6Var.f || !z))) {
            float max = Math.max(f2, f) / Math.min(f2, f);
            if (Math.abs(max - Math.round(max)) > 0.01f) {
                i2 |= 65536;
            }
        }
        int i3 = i2;
        String str = sn6Var.a;
        if (i3 != 0) {
            b = 0;
        } else {
            b = b2.d;
        }
        return new fa3(str, ip4Var, ip4Var2, b, i3);
    }

    @Override
    public final rn6 N(IllegalStateException illegalStateException, sn6 sn6Var) {
        Surface surface = this.v1;
        rn6 rn6Var = new rn6(illegalStateException, sn6Var);
        System.identityHashCode(surface);
        if (surface != null) {
            surface.isValid();
        }
        return rn6Var;
    }

    public final android.view.Surface N0(defpackage.sn6 r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.go6.N0(sn6):android.view.Surface");
    }

    public final boolean O0(sn6 sn6Var) {
        if (this.r1 == null) {
            Surface surface = this.v1;
            if ((surface == null || !surface.isValid()) && !V0(sn6Var) && !W0(sn6Var)) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final boolean P0(ba3 ba3Var) {
        if (!m() && !ba3Var.isLastSample()) {
            long j = this.I;
            if (j != -9223372036854775807L && j - (ba3Var.e - this.P0.c) > 100000) {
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
            z9b z9bVar = this.c1;
            Handler handler = (Handler) z9bVar.b;
            if (handler != null) {
                handler.post(new kic(z9bVar, i, j));
            }
            this.C1 = 0;
            this.B1 = elapsedRealtime;
        }
    }

    public final void R0() {
        on6 on6Var;
        if (this.O1 && (on6Var = this.c0) != null) {
            this.Q1 = new fo6(this, on6Var);
            if (Build.VERSION.SDK_INT >= 33) {
                Bundle bundle = new Bundle();
                bundle.putInt("tunnel-peek", 1);
                on6Var.setParameters(bundle);
            }
        }
    }

    public final void S0(on6 on6Var, int i, long j) {
        Surface surface;
        Trace.beginSection("releaseOutputBuffer");
        on6Var.f(i, j);
        Trace.endSection();
        this.O0.e++;
        boolean z = false;
        this.D1 = 0;
        if (this.r1 == null) {
            xic xicVar = this.L1;
            boolean equals = xicVar.equals(xic.d);
            z9b z9bVar = this.c1;
            if (!equals && !xicVar.equals(this.M1)) {
                this.M1 = xicVar;
                z9bVar.t(xicVar);
            }
            lhc lhcVar = this.f1;
            if (lhcVar.e != 3) {
                z = true;
            }
            lhcVar.e = 3;
            lhcVar.k.getClass();
            lhcVar.g = xec.T(SystemClock.elapsedRealtime());
            if (z && (surface = this.v1) != null) {
                z9bVar.s(surface);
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
        z9b z9bVar = this.c1;
        if (surface2 != surface) {
            this.v1 = surface;
            wic wicVar = this.r1;
            lhc lhcVar = this.f1;
            if (wicVar == null) {
                lhcVar.f(surface);
            }
            boolean z = false;
            this.y1 = false;
            byte b = this.n;
            on6 on6Var = this.c0;
            if (on6Var != null) {
                if (this.r1 == null) {
                    sn6 sn6Var = this.j0;
                    sn6Var.getClass();
                    if (O0(sn6Var) && !this.n1) {
                        Surface N0 = N0(sn6Var);
                        if (N0 != null) {
                            try {
                                on6Var.k(N0);
                            } catch (Throwable th) {
                                th.printStackTrace();
                                throw new IllegalArgumentException(th);
                            }
                        } else if (Build.VERSION.SDK_INT >= 35) {
                            on6Var.e();
                        } else {
                            wtb.g();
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
                xic xicVar = this.M1;
                if (xicVar != null) {
                    z9bVar.t(xicVar);
                }
            } else {
                this.M1 = null;
                wic wicVar2 = this.r1;
                if (wicVar2 != null) {
                    wicVar2.l();
                }
            }
            if (b == 2) {
                wic wicVar3 = this.r1;
                if (wicVar3 != null) {
                    wicVar3.r(z);
                } else {
                    lhcVar.c(z);
                }
            }
            R0();
        } else if (surface != null) {
            xic xicVar2 = this.M1;
            if (xicVar2 != null) {
                z9bVar.t(xicVar2);
            }
            Surface surface3 = this.v1;
            if (surface3 != null && this.y1) {
                z9bVar.s(surface3);
            }
        }
    }

    @Override
    public final int U(ba3 ba3Var) {
        if (Build.VERSION.SDK_INT >= 34) {
            if ((this.F1 != null || this.O1) && ba3Var.e < this.x && !P0(ba3Var)) {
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
        y93 y93Var = this.O0;
        if (z2) {
            int i3 = y93Var.d + F;
            y93Var.f += this.E1;
            y93Var.d = i3 + i + i2;
        } else {
            y93Var.j++;
            Y0(F + i, this.E1);
            this.O0.d += i2;
        }
        if (S()) {
            d0();
        }
        wic wicVar = this.r1;
        if (wicVar != null) {
            wicVar.o(false);
        }
        return true;
    }

    @Override
    public final float V(float f, ip4 ip4Var, ip4[] ip4VarArr) {
        float f2;
        sn6 sn6Var;
        float f3 = -1.0f;
        for (ip4 ip4Var2 : ip4VarArr) {
            float f4 = ip4Var2.F;
            if (f4 != -1.0f) {
                f3 = Math.max(f3, f4);
            }
        }
        if (f3 == -1.0f && this.c0 != null) {
            vk4 vk4Var = this.h1;
            if (vk4Var.a() != -9223372036854775807L) {
                f3 = 1.0E9f / ((float) vk4Var.a());
            }
        }
        if (f3 == -1.0f) {
            f2 = -1.0f;
        } else {
            f2 = f3 * f;
        }
        if (this.F1 != null && (sn6Var = this.j0) != null) {
            int i = ip4Var.A;
            int i2 = ip4Var.B;
            float f5 = -3.4028235E38f;
            if (sn6Var.i) {
                float f6 = sn6Var.l;
                if (f6 != -3.4028235E38f && sn6Var.j == i && sn6Var.k == i2) {
                    f5 = f6;
                } else {
                    f5 = 1024.0f;
                    if (!sn6Var.g(i, i2, 1024.0d)) {
                        float f7 = 0.0f;
                        while (true) {
                            float f8 = f5 - f7;
                            if (Math.abs(f8) <= 5.0f) {
                                break;
                            }
                            float f9 = (f8 / 2.0f) + f7;
                            if (sn6Var.g(i, i2, f9)) {
                                f7 = f9;
                            } else {
                                f5 = f9;
                            }
                        }
                        f5 = f7;
                    }
                    sn6Var.l = f5;
                    sn6Var.j = i;
                    sn6Var.k = i2;
                }
            }
            if (f2 != -1.0f) {
                return Math.max(f2, f5);
            }
            return f5;
        }
        return f2;
    }

    public boolean V0(sn6 sn6Var) {
        if (Build.VERSION.SDK_INT >= 35 && sn6Var.h) {
            return true;
        }
        return false;
    }

    @Override
    public final ArrayList W(ip4 ip4Var, boolean z) {
        boolean z2 = this.O1;
        Context context = this.a1;
        List L0 = L0(context, ip4Var, z, z2);
        HashMap hashMap = bo6.a;
        ArrayList arrayList = new ArrayList(L0);
        Collections.sort(arrayList, new kz0(new wn6(context, ip4Var, (byte) 0), (byte) 4));
        return arrayList;
    }

    public boolean W0(sn6 sn6Var) {
        if (!this.O1 && !J0(sn6Var.a)) {
            if (!sn6Var.f || fh8.b(this.a1)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void X0(on6 on6Var, int i) {
        Trace.beginSection("skipVideoBuffer");
        on6Var.c(i);
        Trace.endSection();
        this.O0.f++;
    }

    public final void Y0(int i, int i2) {
        y93 y93Var = this.O0;
        y93Var.h += i;
        int i3 = i + i2;
        y93Var.g += i3;
        this.C1 += i3;
        int i4 = this.D1 + i3;
        this.D1 = i4;
        y93Var.i = Math.max(i4, y93Var.i);
        byte b = this.d1;
        if (b > 0 && this.C1 >= b) {
            Q0();
        }
    }

    @Override
    public final defpackage.ep Z(defpackage.sn6 r25, defpackage.ip4 r26, android.media.MediaCrypto r27, float r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.go6.Z(sn6, ip4, android.media.MediaCrypto, float):ep");
    }

    public final void Z0(long j) {
        y93 y93Var = this.O0;
        y93Var.k += j;
        y93Var.l++;
        this.I1 += j;
        this.J1++;
    }

    @Override
    public final void a0(ba3 ba3Var) {
        ByteBuffer byteBuffer = ba3Var.f;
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
                    on6 on6Var = this.c0;
                    on6Var.getClass();
                    Bundle bundle = new Bundle();
                    bundle.putByteArray("hdr10-plus-info", bArr);
                    on6Var.setParameters(bundle);
                }
            } else if (Build.VERSION.SDK_INT >= 37) {
                byte[] bArr2 = al2.a;
                int remaining = byteBuffer.remaining();
                byte[] bArr3 = al2.d;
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
                        on6 on6Var2 = this.c0;
                        on6Var2.getClass();
                        on6Var2.setParameters(bundle2);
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
                                            on6 on6Var = this.c0;
                                            if (on6Var != null && Build.VERSION.SDK_INT >= 35) {
                                                Bundle bundle = new Bundle();
                                                bundle.putInt("importance", Math.max(0, -this.N1));
                                                on6Var.setParameters(bundle);
                                                return;
                                            }
                                            return;
                                        case 17:
                                            Surface surface = this.v1;
                                            T0(null);
                                            obj.getClass();
                                            ((go6) obj).d(1, surface);
                                            return;
                                        case 18:
                                            if (this.F1 != null) {
                                                z = true;
                                            } else {
                                                z = false;
                                            }
                                            px9 px9Var = (px9) obj;
                                            this.F1 = px9Var;
                                            if (px9Var == null) {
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
                                dpa dpaVar = (dpa) obj;
                                if (dpaVar.a != 0 && dpaVar.b != 0) {
                                    this.x1 = dpaVar;
                                    wic wicVar = this.r1;
                                    if (wicVar != null) {
                                        Surface surface2 = this.v1;
                                        surface2.getClass();
                                        wicVar.c(surface2, dpaVar);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            obj.getClass();
                            List list = (List) obj;
                            if (list.equals(khc.a)) {
                                wic wicVar2 = this.r1;
                                if (wicVar2 != null && wicVar2.v()) {
                                    this.r1.u();
                                    return;
                                }
                                return;
                            }
                            this.u1 = list;
                            wic wicVar3 = this.r1;
                            if (wicVar3 != null) {
                                wicVar3.p(list);
                                return;
                            }
                            return;
                        }
                        obj.getClass();
                        int intValue = ((Integer) obj).intValue();
                        this.A1 = intValue;
                        wic wicVar4 = this.r1;
                        if (wicVar4 != null) {
                            wicVar4.k(intValue);
                            return;
                        }
                        qhc qhcVar = this.f1.b;
                        if (qhcVar.i != intValue) {
                            qhcVar.i = intValue;
                            qhcVar.c(true);
                            return;
                        }
                        return;
                    }
                    obj.getClass();
                    int intValue2 = ((Integer) obj).intValue();
                    this.z1 = intValue2;
                    on6 on6Var2 = this.c0;
                    if (on6Var2 != null) {
                        on6Var2.j(intValue2);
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
            jhc jhcVar = (jhc) obj;
            this.R1 = jhcVar;
            wic wicVar5 = this.r1;
            if (wicVar5 != null) {
                wicVar5.t(jhcVar);
                return;
            }
            return;
        }
        T0(obj);
    }

    @Override
    public final boolean f0(ip4 ip4Var) {
        wic wicVar = this.r1;
        if (wicVar != null && !wicVar.v()) {
            try {
                return this.r1.n(ip4Var);
            } catch (vic e) {
                throw this.e(e, ip4Var, false, 7000);
            }
        }
        return true;
    }

    @Override
    public final void g0(Exception exc) {
        bid.d("MediaCodecVideoRenderer", "Video codec error", exc);
        z9b z9bVar = this.c1;
        Handler handler = (Handler) z9bVar.b;
        if (handler != null) {
            handler.post(new n9c(z9bVar, exc, (byte) 23));
        }
    }

    @Override
    public final void h0(long j, long j2, String str) {
        String str2;
        boolean z;
        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr;
        z9b z9bVar = this.c1;
        Handler handler = (Handler) z9bVar.b;
        if (handler != null) {
            str2 = str;
            handler.post(new n30(z9bVar, str2, j, j2, (byte) 17));
        } else {
            str2 = str;
        }
        this.n1 = J0(str2);
        sn6 sn6Var = this.j0;
        sn6Var.getClass();
        boolean z2 = false;
        if (Build.VERSION.SDK_INT >= 29 && "video/x-vnd.on2.vp9".equals(sn6Var.b)) {
            MediaCodecInfo.CodecCapabilities codecCapabilities = sn6Var.d;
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
            sn6 sn6Var2 = this.j0;
            sn6Var2.getClass();
            if (sn6Var2.b.equals("video/av01")) {
                z2 = true;
            }
        }
        this.o1 = z2;
        R0();
    }

    @Override
    public final void i() {
        wic wicVar = this.r1;
        if (wicVar != null) {
            int i = this.t1;
            if (i != 0 && i != 1) {
                wicVar.w();
                return;
            } else {
                this.t1 = 0;
                return;
            }
        }
        lhc lhcVar = this.f1;
        if (lhcVar.e == 0) {
            lhcVar.e = 1;
        }
    }

    @Override
    public final void i0(yk2 yk2Var) {
        z9b z9bVar = this.c1;
        Handler handler = (Handler) z9bVar.b;
        if (handler != null) {
            handler.post(new n9c(z9bVar, yk2Var, (byte) 21));
        }
    }

    @Override
    public final void j0(String str) {
        z9b z9bVar = this.c1;
        Handler handler = (Handler) z9bVar.b;
        if (handler != null) {
            handler.post(new n9c(z9bVar, str, (byte) 24));
        }
    }

    @Override
    public final fa3 k0(vn4 vn4Var) {
        fa3 k0 = super.k0(vn4Var);
        this.q1 = false;
        ip4 ip4Var = (ip4) vn4Var.c;
        ip4Var.getClass();
        z9b z9bVar = this.c1;
        Handler handler = (Handler) z9bVar.b;
        if (handler != null) {
            handler.post(new nvb(z9bVar, ip4Var, k0, (byte) 15));
        }
        mhc mhcVar = this.k1;
        if (mhcVar != null) {
            mhcVar.b();
        }
        return k0;
    }

    @Override
    public final String l() {
        return "MediaCodecVideoRenderer";
    }

    @Override
    public final void l0(ip4 ip4Var, MediaFormat mediaFormat) {
        int integer;
        int i;
        on6 on6Var = this.c0;
        if (on6Var != null) {
            on6Var.j(this.z1);
        }
        if (this.O1) {
            i = ip4Var.A;
            integer = ip4Var.B;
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
        float f = ip4Var.I;
        int i2 = ip4Var.G;
        if (i2 == 90 || i2 == 270) {
            f = 1.0f / f;
            int i3 = integer;
            integer = i;
            i = i3;
        }
        this.L1 = new xic(f, i, integer);
        wic wicVar = this.r1;
        if (wicVar != null && this.T1) {
            if (i > 0 && integer > 0) {
                hp4 a = ip4Var.a();
                a.z = i;
                a.A = integer;
                a.H = f;
                ip4 ip4Var2 = new ip4(a);
                int i4 = this.t1;
                List list = this.u1;
                if (list == null) {
                    mp5 mp5Var = op5.b;
                    list = rb9.e;
                }
                wicVar.g(ip4Var2, this.P0.b, i4, list);
                this.t1 = 2;
            } else {
                return;
            }
        } else {
            float f2 = ip4Var.F;
            vk4 vk4Var = this.h1;
            vk4Var.f = f2;
            vk4Var.a.c();
            vk4Var.b.c();
            vk4Var.c = false;
            vk4Var.d = -9223372036854775807L;
            vk4Var.e = 0;
            vk4Var.c();
        }
        this.T1 = false;
    }

    @Override
    public final boolean n() {
        if (this.K0) {
            wic wicVar = this.r1;
            if (wicVar == null || wicVar.a()) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.go6.o():boolean");
    }

    @Override
    public final void o0() {
        wic wicVar = this.r1;
        if (wicVar != null) {
            wicVar.j();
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
    public final void p0(ba3 ba3Var) {
        ByteBuffer byteBuffer;
        int i;
        int i2;
        ByteBuffer byteBuffer2;
        boolean z;
        km2 km2Var;
        sn6 sn6Var = this.j0;
        sn6Var.getClass();
        String str = sn6Var.b;
        if (str.equals("video/av01") && (byteBuffer2 = ba3Var.c) != null) {
            ip4 ip4Var = this.d0;
            if (ip4Var != null && (km2Var = ip4Var.L) != null && km2Var.e > 8) {
                z = true;
            } else {
                z = false;
            }
            if (this.q1 && !byteBuffer2.isReadOnly()) {
                qy0.b(byteBuffer2, false);
            } else if (z && this.o1 && !byteBuffer2.isReadOnly()) {
                qy0.b(byteBuffer2, true);
            }
            uy6 uy6Var = this.i1;
            if (uy6Var != null && ba3Var.isKeyFrame()) {
                int position = byteBuffer2.position();
                int limit = byteBuffer2.limit();
                byteBuffer2.limit(Math.min(limit, position + 500));
                ByteBuffer byteBuffer3 = (ByteBuffer) uy6Var.b;
                byteBuffer3.clear();
                byteBuffer3.put(byteBuffer2);
                byteBuffer3.flip();
                byteBuffer2.position(position);
                byteBuffer2.limit(limit);
            }
        } else if (str.equals("video/hevc") && (byteBuffer = ba3Var.c) != null && this.q1 && !byteBuffer.isReadOnly()) {
            ByteBuffer byteBuffer4 = ba3Var.c;
            int position2 = byteBuffer4.position();
            int limit2 = byteBuffer4.limit();
            if (limit2 - position2 >= 4) {
                while (position2 < limit2) {
                    int a = ere.a(byteBuffer4, position2, limit2);
                    if (a == limit2 || (i = a + 3) >= limit2 || ((i2 = (byteBuffer4.get(i) & 126) >> 1) >= 0 && i2 <= 31)) {
                        break;
                    }
                    if (i2 == 39) {
                        int i3 = a + 5;
                        i = ere.a(byteBuffer4, i3, limit2);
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
        int U = U(ba3Var);
        if ((Build.VERSION.SDK_INT < 34 || (U & 32) == 0) && !this.O1) {
            this.E1++;
        }
    }

    @Override
    public final void q() {
        z9b z9bVar = this.c1;
        this.M1 = null;
        R0();
        this.y1 = false;
        this.Q1 = null;
        this.H1 = B0();
        try {
            super.q();
        } finally {
            z9bVar.l(this.O0);
            z9bVar.t(xic.d);
        }
    }

    @Override
    public final void r(boolean z, boolean z2) {
        boolean z3;
        wic wicVar;
        this.O0 = new Object();
        yc9 yc9Var = this.d;
        yc9Var.getClass();
        boolean z4 = yc9Var.b;
        if (z4 && this.P1 == 0) {
            z3 = false;
        } else {
            z3 = true;
        }
        yye.p(z3);
        if (this.O1 != z4) {
            this.O1 = z4;
            t0();
        }
        y93 y93Var = this.O0;
        z9b z9bVar = this.c1;
        Handler handler = (Handler) z9bVar.b;
        if (handler != null) {
            handler.post(new lic(z9bVar, y93Var, (byte) 0));
        }
        boolean z5 = this.s1;
        lhc lhcVar = this.f1;
        if (!z5) {
            if (this.u1 != null && this.r1 == null) {
                bn3 bn3Var = new bn3(this.a1, lhcVar);
                bn3Var.a = true;
                long j = this.j1;
                long j2 = -9223372036854775807L;
                if (j != -9223372036854775807L) {
                    j2 = -j;
                }
                bn3Var.c = j2;
                ljb ljbVar = this.h;
                ljbVar.getClass();
                bn3Var.g = ljbVar;
                yye.p(!bn3Var.b);
                if (((xh8) bn3Var.f) == null) {
                    bn3Var.f = new xh8();
                }
                zh8 zh8Var = new zh8(bn3Var);
                bn3Var.b = true;
                if (1 >= zh8Var.p) {
                    zh8Var.p = 1;
                }
                SparseArray sparseArray = zh8Var.c;
                if (sparseArray.indexOfKey(0) >= 0) {
                    wicVar = (wic) sparseArray.get(0);
                } else {
                    vh8 vh8Var = new vh8(zh8Var, zh8Var.a);
                    zh8Var.g.add(vh8Var);
                    sparseArray.put(0, vh8Var);
                    wicVar = vh8Var;
                }
                this.r1 = wicVar;
            }
            this.s1 = true;
        }
        wic wicVar2 = this.r1;
        if (wicVar2 != null) {
            wicVar2.i(new e44(this, (byte) 15));
            jhc jhcVar = this.R1;
            if (jhcVar != null) {
                this.r1.t(jhcVar);
            }
            if (this.v1 != null && !this.x1.equals(dpa.c)) {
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
        ljb ljbVar2 = this.h;
        ljbVar2.getClass();
        lhcVar.k = ljbVar2;
        lhcVar.e(!z2 ? 1 : 0);
    }

    @Override
    public final boolean r0(long j, long j2, on6 on6Var, ByteBuffer byteBuffer, int i, int i2, int i3, long j3, boolean z, boolean z2, ip4 ip4Var) {
        boolean z3;
        vk4 vk4Var;
        on6Var.getClass();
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
            vk4Var = this.h1;
            if (l == null || l.longValue() >= j3) {
                break;
            }
            priorityQueue.poll();
            vk4Var.b(1000 * l.longValue());
            if (l.longValue() >= this.x && !z3) {
                i4++;
            } else {
                i5++;
            }
        }
        Y0(i4, 0);
        this.O0.d += i5;
        vk4Var.b(j3 * 1000);
        wic wicVar = this.r1;
        if (wicVar != null) {
            if (z && !z2) {
                X0(on6Var, i);
                return true;
            }
            return wicVar.m(j3, new do6(this, on6Var, i, j4));
        }
        int a = this.f1.a(j3, j, j2, this.P0.b, z, z2, vk4Var.a(), vk4Var.h, this.g1);
        sy0 sy0Var = this.g1;
        mhc mhcVar = this.k1;
        if (mhcVar != null && a != 5 && a != 4) {
            mhcVar.a(j3, sy0Var.a);
        }
        if (a != 0) {
            if (a != 1) {
                if (a != 2) {
                    if (a != 3) {
                        if (a != 4 && a != 5) {
                            wtb.i(String.valueOf(a));
                            return false;
                        }
                        return false;
                    }
                    X0(on6Var, i);
                    Z0(sy0Var.a);
                    return true;
                }
                Trace.beginSection("dropVideoBuffer");
                on6Var.c(i);
                Trace.endSection();
                Y0(0, 1);
                Z0(sy0Var.a);
                return true;
            }
            long j5 = sy0Var.b;
            long j6 = sy0Var.a;
            if (j5 == this.K1) {
                X0(on6Var, i);
            } else {
                jhc jhcVar = this.R1;
                if (jhcVar != null) {
                    jhcVar.b(j4, j5, ip4Var, this.e0);
                }
                S0(on6Var, i, j5);
            }
            Z0(j6);
            this.K1 = j5;
            return true;
        }
        this.h.getClass();
        long nanoTime = System.nanoTime();
        jhc jhcVar2 = this.R1;
        if (jhcVar2 != null) {
            jhcVar2.b(j4, nanoTime, ip4Var, this.e0);
        }
        S0(on6Var, i, nanoTime);
        Z0(sy0Var.a);
        return true;
    }

    @Override
    public final void s(long j, boolean z, boolean z2) {
        wic wicVar = this.r1;
        if (wicVar != null && !z) {
            wicVar.o(true);
        }
        if (z2) {
            this.G1 = j;
        }
        super.s(j, z, z2);
        wic wicVar2 = this.r1;
        lhc lhcVar = this.f1;
        if (wicVar2 == null) {
            lhcVar.b.b();
            lhcVar.f = -9223372036854775807L;
            lhcVar.e = Math.min(lhcVar.e, 1);
            lhcVar.h = -9223372036854775807L;
            lhcVar.m = false;
        }
        mhc mhcVar = this.k1;
        if (mhcVar != null) {
            mhcVar.b();
        }
        if (z) {
            wic wicVar3 = this.r1;
            if (wicVar3 != null) {
                wicVar3.r(false);
            } else {
                lhcVar.c(false);
            }
        }
        R0();
        this.D1 = 0;
    }

    @Override
    public final void t() {
        wic wicVar = this.r1;
        if (wicVar != null && this.b1) {
            wicVar.release();
        }
    }

    @Override
    public final void u0() {
        wic wicVar = this.r1;
        if (wicVar != null) {
            wicVar.j();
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
            ks2.C(this.X, null);
            this.X = null;
        } finally {
            this.s1 = false;
            this.S1 = -9223372036854775807L;
            this.q1 = false;
            fh8 fh8Var = this.w1;
            if (fh8Var != null) {
                fh8Var.release();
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
        wic wicVar = this.r1;
        if (wicVar != null) {
            wicVar.f();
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
        uy6 uy6Var = this.i1;
        if (uy6Var != null) {
            uy6Var.c = null;
            ByteBuffer byteBuffer = (ByteBuffer) uy6Var.b;
            byteBuffer.position(byteBuffer.limit());
        }
    }

    @Override
    public final void x() {
        Q0();
        int i = this.J1;
        if (i != 0) {
            long j = this.I1;
            z9b z9bVar = this.c1;
            Handler handler = (Handler) z9bVar.b;
            if (handler != null) {
                handler.post(new kic(z9bVar, j, i));
            }
            this.I1 = 0L;
            this.J1 = 0;
        }
        wic wicVar = this.r1;
        if (wicVar != null) {
            wicVar.e();
        } else {
            lhc lhcVar = this.f1;
            lhcVar.d = false;
            lhcVar.h = -9223372036854775807L;
            qhc qhcVar = lhcVar.b;
            qhcVar.d = false;
            nhc nhcVar = qhcVar.c;
            if (nhcVar != null) {
                nhcVar.b();
            }
            qhcVar.a();
        }
        mhc mhcVar = this.k1;
        if (mhcVar != null) {
            mhcVar.b();
        }
    }

    @Override
    public final void y(ip4[] ip4VarArr, long j, long j2, z07 z07Var) {
        super.y(ip4VarArr, j, j2, z07Var);
        mhc mhcVar = this.k1;
        if (mhcVar != null) {
            mhcVar.b();
        }
    }
}
