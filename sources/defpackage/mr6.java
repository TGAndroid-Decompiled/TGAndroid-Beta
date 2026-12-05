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
public class mr6 extends br6 {
    public static final int[] V1 = {1920, 1600, 1440, 1280, 960, 854, 640, 540, 480};
    public static boolean W1;
    public static boolean X1;
    public int A1;
    public long B1;
    public int C1;
    public int D1;
    public int E1;
    public w1a F1;
    public long G1;
    public boolean H1;
    public long I1;
    public int J1;
    public long K1;
    public ync L1;
    public ync M1;
    public int N1;
    public boolean O1;
    public int P1;
    public lr6 Q1;
    public imc R1;
    public long S1;
    public boolean T1;
    public int U1;
    public final Context a1;
    public final boolean b1;
    public final dkb c1;
    public final byte d1;
    public final boolean e1;
    public final kmc f1;
    public final qz0 g1;
    public final bn4 h1;
    public final y17 i1;
    public final long j1;
    public final lmc k1;
    public final PriorityQueue l1;
    public pd0 m1;
    public boolean n1;
    public boolean o1;
    public boolean p1;
    public boolean q1;
    public xnc r1;
    public boolean s1;
    public int t1;
    public List u1;
    public Surface v1;
    public ql8 w1;
    public tta x1;
    public boolean y1;
    public int z1;

    public mr6(defpackage.kr6 r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mr6.<init>(kr6):void");
    }

    public static boolean J0(java.lang.String r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mr6.J0(java.lang.String):boolean");
    }

    public static int K0(defpackage.yq6 r11, defpackage.mr4 r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mr6.K0(yq6, mr4):int");
    }

    public static List L0(Context context, mr4 mr4Var, boolean z, boolean z2) {
        List e;
        String str = mr4Var.t;
        if (str == null) {
            ps5 ps5Var = rs5.b;
            return yf9.e;
        }
        if (Build.VERSION.SDK_INT >= 26 && "video/dolby-vision".equals(str) && !tu5.b(context)) {
            String c = hr6.c(mr4Var);
            if (c == null) {
                ps5 ps5Var2 = rs5.b;
                e = yf9.e;
            } else {
                e = hr6.e(c, z, z2);
            }
            if (!e.isEmpty()) {
                return e;
            }
        }
        return hr6.g(mr4Var, z, z2);
    }

    public static int M0(yq6 yq6Var, mr4 mr4Var) {
        int i = mr4Var.u;
        List list = mr4Var.w;
        if (i != -1) {
            int size = list.size();
            int i2 = 0;
            for (int i3 = 0; i3 < size; i3++) {
                i2 += ((byte[]) list.get(i3)).length;
            }
            return mr4Var.u + i2;
        }
        return K0(yq6Var, mr4Var);
    }

    @Override
    public final boolean A0(defpackage.rb3 r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mr6.A0(rb3):boolean");
    }

    @Override
    public final void B(long j, long j2) {
        xnc xncVar = this.r1;
        if (xncVar != null) {
            try {
                xncVar.q(j, j2);
            } catch (wnc e) {
                throw e(e, e.a, false, 7001);
            }
        }
        super.B(j, j2);
    }

    @Override
    public final boolean B0() {
        boolean z;
        if (this.E0) {
            mr4 mr4Var = this.d0;
            long j = this.I;
            if (j != -9223372036854775807L) {
                if (this.U0 + 1 + j <= Long.MAX_VALUE - (this.P0.c + j)) {
                    z = false;
                    if (this.F1 != null || this.H1 || this.O1 || ((mr4Var != null && mr4Var.v > 0) || z || this.P0.h != -9223372036854775807L)) {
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
    public final boolean C0(yq6 yq6Var) {
        return O0(yq6Var);
    }

    @Override
    public final boolean D0() {
        yq6 yq6Var = this.j0;
        if (this.r1 != null && yq6Var != null) {
            String str = yq6Var.a;
            if (str.equals("c2.mtk.avc.decoder") || str.equals("c2.mtk.hevc.decoder") || str.equals("c2.mtk.vp9.decoder")) {
                return true;
            }
        }
        return super.D0();
    }

    @Override
    public final void E(float f, float f2) {
        super.E(f, f2);
        xnc xncVar = this.r1;
        if (xncVar != null) {
            xncVar.e(f);
        } else {
            this.f1.g(f);
        }
        lmc lmcVar = this.k1;
        if (lmcVar != null) {
            lmcVar.c(f);
        }
    }

    @Override
    public final int F0(mr4 mr4Var) {
        boolean z;
        boolean z2;
        int i;
        int i2;
        int i3;
        int i4;
        int i5 = 0;
        if (!uk7.m(mr4Var.t)) {
            return wx6.a(0, 0, 0, 0);
        }
        if (mr4Var.x != null) {
            z = true;
        } else {
            z = false;
        }
        Context context = this.a1;
        List L0 = L0(context, mr4Var, z, false);
        if (z && L0.isEmpty()) {
            L0 = L0(context, mr4Var, false, false);
        }
        if (L0.isEmpty()) {
            return wx6.a(1, 0, 0, 0);
        }
        int i6 = mr4Var.X;
        if (i6 != 0 && i6 != 2) {
            return wx6.a(2, 0, 0, 0);
        }
        yq6 yq6Var = (yq6) L0.get(0);
        boolean e = yq6Var.e(context, mr4Var);
        if (!e) {
            for (int i7 = 1; i7 < L0.size(); i7++) {
                yq6 yq6Var2 = (yq6) L0.get(i7);
                if (yq6Var2.e(context, mr4Var)) {
                    z2 = false;
                    e = true;
                    yq6Var = yq6Var2;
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
        if (yq6Var.f(mr4Var)) {
            i2 = 16;
        } else {
            i2 = 8;
        }
        if (yq6Var.g) {
            i3 = 64;
        } else {
            i3 = 0;
        }
        if (z2) {
            i4 = 128;
        } else {
            i4 = 0;
        }
        if (Build.VERSION.SDK_INT >= 26 && "video/dolby-vision".equals(mr4Var.t) && !tu5.b(context)) {
            i4 = 256;
        }
        if (e) {
            List L02 = L0(context, mr4Var, z, true);
            if (!L02.isEmpty()) {
                HashMap hashMap = hr6.a;
                ArrayList arrayList = new ArrayList(L02);
                Collections.sort(arrayList, new i01(new cr6(context, mr4Var, (byte) 0), (byte) 6));
                yq6 yq6Var3 = (yq6) arrayList.get(0);
                if (yq6Var3.e(context, mr4Var) && yq6Var3.f(mr4Var)) {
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
    public final vb3 M(yq6 yq6Var, mr4 mr4Var, mr4 mr4Var2, boolean z) {
        byte b;
        int i;
        vb3 b2 = yq6Var.b(mr4Var, mr4Var2);
        float f = mr4Var.F;
        float f2 = mr4Var2.F;
        int i2 = b2.e;
        pd0 pd0Var = this.m1;
        pd0Var.getClass();
        if (mr4Var2.A > pd0Var.a || mr4Var2.B > pd0Var.b) {
            i2 |= 256;
        }
        if (M0(yq6Var, mr4Var2) > pd0Var.c) {
            i2 |= 64;
        }
        if (this.A1 != Integer.MIN_VALUE && (i = Build.VERSION.SDK_INT) < 31 && ((i != 30 || Build.MODEL.startsWith("MiTV")) && f != -1.0f && f2 != -1.0f && (!yq6Var.f || !z))) {
            float max = Math.max(f2, f) / Math.min(f2, f);
            if (Math.abs(max - Math.round(max)) > 0.01f) {
                i2 |= 65536;
            }
        }
        int i3 = i2;
        String str = yq6Var.a;
        if (i3 != 0) {
            b = 0;
        } else {
            b = b2.d;
        }
        return new vb3(str, mr4Var, mr4Var2, b, i3);
    }

    @Override
    public final xq6 N(IllegalStateException illegalStateException, yq6 yq6Var) {
        Surface surface = this.v1;
        xq6 xq6Var = new xq6(illegalStateException, yq6Var);
        System.identityHashCode(surface);
        if (surface != null) {
            surface.isValid();
        }
        return xq6Var;
    }

    public final android.view.Surface N0(defpackage.yq6 r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mr6.N0(yq6):android.view.Surface");
    }

    public final boolean O0(yq6 yq6Var) {
        if (this.r1 == null) {
            Surface surface = this.v1;
            if ((surface == null || !surface.isValid()) && !V0(yq6Var) && !W0(yq6Var)) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final boolean P0(rb3 rb3Var) {
        if (!m() && !rb3Var.isLastSample()) {
            long j = this.I;
            if (j != -9223372036854775807L && j - (rb3Var.e - this.P0.c) > 100000) {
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
            dkb dkbVar = this.c1;
            Handler handler = (Handler) dkbVar.b;
            if (handler != null) {
                handler.post(new knc(dkbVar, i, j));
            }
            this.C1 = 0;
            this.B1 = elapsedRealtime;
        }
    }

    public final void R0() {
        uq6 uq6Var;
        if (this.O1 && (uq6Var = this.c0) != null) {
            this.Q1 = new lr6(this, uq6Var);
            if (Build.VERSION.SDK_INT >= 33) {
                Bundle bundle = new Bundle();
                bundle.putInt("tunnel-peek", 1);
                uq6Var.setParameters(bundle);
            }
        }
    }

    public final void S0(uq6 uq6Var, int i, long j) {
        Surface surface;
        Trace.beginSection("releaseOutputBuffer");
        uq6Var.e(i, j);
        Trace.endSection();
        this.O0.e++;
        boolean z = false;
        this.D1 = 0;
        if (this.r1 == null) {
            ync yncVar = this.L1;
            boolean equals = yncVar.equals(ync.d);
            dkb dkbVar = this.c1;
            if (!equals && !yncVar.equals(this.M1)) {
                this.M1 = yncVar;
                dkbVar.y(yncVar);
            }
            kmc kmcVar = this.f1;
            if (kmcVar.e != 3) {
                z = true;
            }
            kmcVar.e = 3;
            kmcVar.k.getClass();
            kmcVar.g = wjc.T(SystemClock.elapsedRealtime());
            if (z && (surface = this.v1) != null) {
                dkbVar.x(surface);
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
        dkb dkbVar = this.c1;
        if (surface2 != surface) {
            this.v1 = surface;
            xnc xncVar = this.r1;
            kmc kmcVar = this.f1;
            if (xncVar == null) {
                kmcVar.f(surface);
            }
            boolean z = false;
            this.y1 = false;
            byte b = this.n;
            uq6 uq6Var = this.c0;
            if (uq6Var != null) {
                if (this.r1 == null) {
                    yq6 yq6Var = this.j0;
                    yq6Var.getClass();
                    if (O0(yq6Var) && !this.n1) {
                        Surface N0 = N0(yq6Var);
                        if (N0 != null) {
                            try {
                                uq6Var.k(N0);
                            } catch (Throwable th) {
                                th.printStackTrace();
                                throw new IllegalArgumentException(th);
                            }
                        } else if (Build.VERSION.SDK_INT >= 35) {
                            uq6Var.d();
                        } else {
                            xob.b();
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
                ync yncVar = this.M1;
                if (yncVar != null) {
                    dkbVar.y(yncVar);
                }
            } else {
                this.M1 = null;
                xnc xncVar2 = this.r1;
                if (xncVar2 != null) {
                    xncVar2.l();
                }
            }
            if (b == 2) {
                xnc xncVar3 = this.r1;
                if (xncVar3 != null) {
                    xncVar3.r(z);
                } else {
                    kmcVar.c(z);
                }
            }
            R0();
        } else if (surface != null) {
            ync yncVar2 = this.M1;
            if (yncVar2 != null) {
                dkbVar.y(yncVar2);
            }
            Surface surface3 = this.v1;
            if (surface3 != null && this.y1) {
                dkbVar.x(surface3);
            }
        }
    }

    @Override
    public final int U(rb3 rb3Var) {
        if (Build.VERSION.SDK_INT >= 34) {
            if ((this.F1 != null || this.O1) && rb3Var.e < this.x && !P0(rb3Var)) {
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
        ob3 ob3Var = this.O0;
        if (z2) {
            int i3 = ob3Var.d + F;
            ob3Var.f += this.E1;
            ob3Var.d = i3 + i + i2;
        } else {
            ob3Var.j++;
            Y0(F + i, this.E1);
            this.O0.d += i2;
        }
        if (S()) {
            d0();
        }
        xnc xncVar = this.r1;
        if (xncVar != null) {
            xncVar.o(false);
        }
        return true;
    }

    @Override
    public final float V(float f, mr4 mr4Var, mr4[] mr4VarArr) {
        float f2;
        yq6 yq6Var;
        float f3 = -1.0f;
        for (mr4 mr4Var2 : mr4VarArr) {
            float f4 = mr4Var2.F;
            if (f4 != -1.0f) {
                f3 = Math.max(f3, f4);
            }
        }
        if (f3 == -1.0f && this.c0 != null) {
            bn4 bn4Var = this.h1;
            if (bn4Var.a() != -9223372036854775807L) {
                f3 = 1.0E9f / ((float) bn4Var.a());
            }
        }
        if (f3 == -1.0f) {
            f2 = -1.0f;
        } else {
            f2 = f3 * f;
        }
        if (this.F1 != null && (yq6Var = this.j0) != null) {
            int i = mr4Var.A;
            int i2 = mr4Var.B;
            float f5 = -3.4028235E38f;
            if (yq6Var.i) {
                float f6 = yq6Var.l;
                if (f6 != -3.4028235E38f && yq6Var.j == i && yq6Var.k == i2) {
                    f5 = f6;
                } else {
                    f5 = 1024.0f;
                    if (!yq6Var.g(i, i2, 1024.0d)) {
                        float f7 = 0.0f;
                        while (true) {
                            float f8 = f5 - f7;
                            if (Math.abs(f8) <= 5.0f) {
                                break;
                            }
                            float f9 = (f8 / 2.0f) + f7;
                            if (yq6Var.g(i, i2, f9)) {
                                f7 = f9;
                            } else {
                                f5 = f9;
                            }
                        }
                        f5 = f7;
                    }
                    yq6Var.l = f5;
                    yq6Var.j = i;
                    yq6Var.k = i2;
                }
            }
            if (f2 != -1.0f) {
                return Math.max(f2, f5);
            }
            return f5;
        }
        return f2;
    }

    public boolean V0(yq6 yq6Var) {
        if (Build.VERSION.SDK_INT >= 35 && yq6Var.h) {
            return true;
        }
        return false;
    }

    @Override
    public final ArrayList W(mr4 mr4Var, boolean z) {
        boolean z2 = this.O1;
        Context context = this.a1;
        List L0 = L0(context, mr4Var, z, z2);
        HashMap hashMap = hr6.a;
        ArrayList arrayList = new ArrayList(L0);
        Collections.sort(arrayList, new i01(new cr6(context, mr4Var, (byte) 0), (byte) 6));
        return arrayList;
    }

    public boolean W0(yq6 yq6Var) {
        if (!this.O1 && !J0(yq6Var.a)) {
            if (!yq6Var.f || ql8.b(this.a1)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void X0(uq6 uq6Var, int i) {
        Trace.beginSection("skipVideoBuffer");
        uq6Var.c(i);
        Trace.endSection();
        this.O0.f++;
    }

    public final void Y0(int i, int i2) {
        ob3 ob3Var = this.O0;
        ob3Var.h += i;
        int i3 = i + i2;
        ob3Var.g += i3;
        this.C1 += i3;
        int i4 = this.D1 + i3;
        this.D1 = i4;
        ob3Var.i = Math.max(i4, ob3Var.i);
        byte b = this.d1;
        if (b > 0 && this.C1 >= b) {
            Q0();
        }
    }

    @Override
    public final defpackage.rp Z(defpackage.yq6 r25, defpackage.mr4 r26, android.media.MediaCrypto r27, float r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mr6.Z(yq6, mr4, android.media.MediaCrypto, float):rp");
    }

    public final void Z0(long j) {
        ob3 ob3Var = this.O0;
        ob3Var.k += j;
        ob3Var.l++;
        this.I1 += j;
        this.J1++;
    }

    @Override
    public final void a0(rb3 rb3Var) {
        ByteBuffer byteBuffer = rb3Var.f;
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
                    uq6 uq6Var = this.c0;
                    uq6Var.getClass();
                    Bundle bundle = new Bundle();
                    bundle.putByteArray("hdr10-plus-info", bArr);
                    uq6Var.setParameters(bundle);
                }
            } else if (Build.VERSION.SDK_INT >= 37) {
                byte[] bArr2 = im2.a;
                int remaining = byteBuffer.remaining();
                byte[] bArr3 = im2.d;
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
                        uq6 uq6Var2 = this.c0;
                        uq6Var2.getClass();
                        uq6Var2.setParameters(bundle2);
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
                                            uq6 uq6Var = this.c0;
                                            if (uq6Var != null && Build.VERSION.SDK_INT >= 35) {
                                                Bundle bundle = new Bundle();
                                                bundle.putInt("importance", Math.max(0, -this.N1));
                                                uq6Var.setParameters(bundle);
                                                return;
                                            }
                                            return;
                                        case 17:
                                            Surface surface = this.v1;
                                            T0(null);
                                            obj.getClass();
                                            ((mr6) obj).d(1, surface);
                                            return;
                                        case 18:
                                            if (this.F1 != null) {
                                                z = true;
                                            } else {
                                                z = false;
                                            }
                                            w1a w1aVar = (w1a) obj;
                                            this.F1 = w1aVar;
                                            if (w1aVar == null) {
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
                                tta ttaVar = (tta) obj;
                                if (ttaVar.a != 0 && ttaVar.b != 0) {
                                    this.x1 = ttaVar;
                                    xnc xncVar = this.r1;
                                    if (xncVar != null) {
                                        Surface surface2 = this.v1;
                                        surface2.getClass();
                                        xncVar.d(surface2, ttaVar);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            obj.getClass();
                            List list = (List) obj;
                            if (list.equals(jmc.a)) {
                                xnc xncVar2 = this.r1;
                                if (xncVar2 != null && xncVar2.v()) {
                                    this.r1.u();
                                    return;
                                }
                                return;
                            }
                            this.u1 = list;
                            xnc xncVar3 = this.r1;
                            if (xncVar3 != null) {
                                xncVar3.p(list);
                                return;
                            }
                            return;
                        }
                        obj.getClass();
                        int intValue = ((Integer) obj).intValue();
                        this.A1 = intValue;
                        xnc xncVar4 = this.r1;
                        if (xncVar4 != null) {
                            xncVar4.k(intValue);
                            return;
                        }
                        pmc pmcVar = this.f1.b;
                        if (pmcVar.i != intValue) {
                            pmcVar.i = intValue;
                            pmcVar.c(true);
                            return;
                        }
                        return;
                    }
                    obj.getClass();
                    int intValue2 = ((Integer) obj).intValue();
                    this.z1 = intValue2;
                    uq6 uq6Var2 = this.c0;
                    if (uq6Var2 != null) {
                        uq6Var2.i(intValue2);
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
            imc imcVar = (imc) obj;
            this.R1 = imcVar;
            xnc xncVar5 = this.r1;
            if (xncVar5 != null) {
                xncVar5.t(imcVar);
                return;
            }
            return;
        }
        T0(obj);
    }

    @Override
    public final void f() {
        xnc xncVar = this.r1;
        if (xncVar != null) {
            int i = this.t1;
            if (i != 0 && i != 1) {
                xncVar.w();
                return;
            } else {
                this.t1 = 0;
                return;
            }
        }
        kmc kmcVar = this.f1;
        if (kmcVar.e == 0) {
            kmcVar.e = 1;
        }
    }

    @Override
    public final boolean f0(mr4 mr4Var) {
        xnc xncVar = this.r1;
        if (xncVar != null && !xncVar.v()) {
            try {
                return this.r1.n(mr4Var);
            } catch (wnc e) {
                throw this.e(e, mr4Var, false, 7000);
            }
        }
        return true;
    }

    @Override
    public final void g0(Exception exc) {
        qnd.d("MediaCodecVideoRenderer", "Video codec error", exc);
        dkb dkbVar = this.c1;
        Handler handler = (Handler) dkbVar.b;
        if (handler != null) {
            handler.post(new umc(dkbVar, exc, (byte) 6));
        }
    }

    @Override
    public final void h0(long j, long j2, String str) {
        String str2;
        boolean z;
        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr;
        dkb dkbVar = this.c1;
        Handler handler = (Handler) dkbVar.b;
        if (handler != null) {
            str2 = str;
            handler.post(new l40(dkbVar, str2, j, j2, (byte) 17));
        } else {
            str2 = str;
        }
        this.n1 = J0(str2);
        yq6 yq6Var = this.j0;
        yq6Var.getClass();
        boolean z2 = false;
        if (Build.VERSION.SDK_INT >= 29 && "video/x-vnd.on2.vp9".equals(yq6Var.b)) {
            MediaCodecInfo.CodecCapabilities codecCapabilities = yq6Var.d;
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
            yq6 yq6Var2 = this.j0;
            yq6Var2.getClass();
            if (yq6Var2.b.equals("video/av01")) {
                z2 = true;
            }
        }
        this.o1 = z2;
        R0();
    }

    @Override
    public final void i0(gm2 gm2Var) {
        dkb dkbVar = this.c1;
        Handler handler = (Handler) dkbVar.b;
        if (handler != null) {
            handler.post(new umc(dkbVar, gm2Var, (byte) 4));
        }
    }

    @Override
    public final void j0(String str) {
        dkb dkbVar = this.c1;
        Handler handler = (Handler) dkbVar.b;
        if (handler != null) {
            handler.post(new umc(dkbVar, str, (byte) 7));
        }
    }

    @Override
    public final vb3 k0(nm4 nm4Var) {
        vb3 k0 = super.k0(nm4Var);
        this.q1 = false;
        mr4 mr4Var = (mr4) nm4Var.c;
        mr4Var.getClass();
        dkb dkbVar = this.c1;
        Handler handler = (Handler) dkbVar.b;
        if (handler != null) {
            handler.post(new hyb(dkbVar, mr4Var, k0, (byte) 17));
        }
        lmc lmcVar = this.k1;
        if (lmcVar != null) {
            lmcVar.b();
        }
        return k0;
    }

    @Override
    public final String l() {
        return "MediaCodecVideoRenderer";
    }

    @Override
    public final void l0(mr4 mr4Var, MediaFormat mediaFormat) {
        int integer;
        int i;
        uq6 uq6Var = this.c0;
        if (uq6Var != null) {
            uq6Var.i(this.z1);
        }
        if (this.O1) {
            i = mr4Var.A;
            integer = mr4Var.B;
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
        float f = mr4Var.I;
        int i2 = mr4Var.G;
        if (i2 == 90 || i2 == 270) {
            f = 1.0f / f;
            int i3 = integer;
            integer = i;
            i = i3;
        }
        this.L1 = new ync(f, i, integer);
        xnc xncVar = this.r1;
        if (xncVar != null && this.T1) {
            if (i > 0 && integer > 0) {
                lr4 a = mr4Var.a();
                a.z = i;
                a.A = integer;
                a.H = f;
                mr4 mr4Var2 = new mr4(a);
                int i4 = this.t1;
                List list = this.u1;
                if (list == null) {
                    ps5 ps5Var = rs5.b;
                    list = yf9.e;
                }
                xncVar.h(mr4Var2, this.P0.b, i4, list);
                this.t1 = 2;
            } else {
                return;
            }
        } else {
            float f2 = mr4Var.F;
            bn4 bn4Var = this.h1;
            bn4Var.f = f2;
            bn4Var.a.c();
            bn4Var.b.c();
            bn4Var.c = false;
            bn4Var.d = -9223372036854775807L;
            bn4Var.e = 0;
            bn4Var.c();
        }
        this.T1 = false;
    }

    @Override
    public final boolean n() {
        if (this.K0) {
            xnc xncVar = this.r1;
            if (xncVar == null || xncVar.a()) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mr6.o():boolean");
    }

    @Override
    public final void o0() {
        xnc xncVar = this.r1;
        if (xncVar != null) {
            xncVar.j();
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
    public final void p0(rb3 rb3Var) {
        ByteBuffer byteBuffer;
        int i;
        int i2;
        ByteBuffer byteBuffer2;
        boolean z;
        sn2 sn2Var;
        yq6 yq6Var = this.j0;
        yq6Var.getClass();
        String str = yq6Var.b;
        if (str.equals("video/av01") && (byteBuffer2 = rb3Var.c) != null) {
            mr4 mr4Var = this.d0;
            if (mr4Var != null && (sn2Var = mr4Var.L) != null && sn2Var.e > 8) {
                z = true;
            } else {
                z = false;
            }
            if (this.q1 && !byteBuffer2.isReadOnly()) {
                oz0.b(byteBuffer2, false);
            } else if (z && this.o1 && !byteBuffer2.isReadOnly()) {
                oz0.b(byteBuffer2, true);
            }
            y17 y17Var = this.i1;
            if (y17Var != null && rb3Var.isKeyFrame()) {
                int position = byteBuffer2.position();
                int limit = byteBuffer2.limit();
                byteBuffer2.limit(Math.min(limit, position + 500));
                ByteBuffer byteBuffer3 = (ByteBuffer) y17Var.b;
                byteBuffer3.clear();
                byteBuffer3.put(byteBuffer2);
                byteBuffer3.flip();
                byteBuffer2.position(position);
                byteBuffer2.limit(limit);
            }
        } else if (str.equals("video/hevc") && (byteBuffer = rb3Var.c) != null && this.q1 && !byteBuffer.isReadOnly()) {
            ByteBuffer byteBuffer4 = rb3Var.c;
            int position2 = byteBuffer4.position();
            int limit2 = byteBuffer4.limit();
            if (limit2 - position2 >= 4) {
                while (position2 < limit2) {
                    int a = uwe.a(byteBuffer4, position2, limit2);
                    if (a == limit2 || (i = a + 3) >= limit2 || ((i2 = (byteBuffer4.get(i) & 126) >> 1) >= 0 && i2 <= 31)) {
                        break;
                    }
                    if (i2 == 39) {
                        int i3 = a + 5;
                        i = uwe.a(byteBuffer4, i3, limit2);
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
        int U = U(rb3Var);
        if ((Build.VERSION.SDK_INT < 34 || (U & 32) == 0) && !this.O1) {
            this.E1++;
        }
    }

    @Override
    public final void q() {
        dkb dkbVar = this.c1;
        this.M1 = null;
        R0();
        this.y1 = false;
        this.Q1 = null;
        this.H1 = B0();
        try {
            super.q();
        } finally {
            dkbVar.q(this.O0);
            dkbVar.y(ync.d);
        }
    }

    @Override
    public final void r(boolean z, boolean z2) {
        boolean z3;
        xnc xncVar;
        this.O0 = new Object();
        fh9 fh9Var = this.d;
        fh9Var.getClass();
        boolean z4 = fh9Var.b;
        if (z4 && this.P1 == 0) {
            z3 = false;
        } else {
            z3 = true;
        }
        q4f.p(z3);
        if (this.O1 != z4) {
            this.O1 = z4;
            t0();
        }
        ob3 ob3Var = this.O0;
        dkb dkbVar = this.c1;
        Handler handler = (Handler) dkbVar.b;
        if (handler != null) {
            handler.post(new lnc(dkbVar, ob3Var, (byte) 0));
        }
        boolean z5 = this.s1;
        kmc kmcVar = this.f1;
        if (!z5) {
            if (this.u1 != null && this.r1 == null) {
                so3 so3Var = new so3(this.a1, kmcVar);
                so3Var.a = true;
                long j = this.j1;
                long j2 = -9223372036854775807L;
                if (j != -9223372036854775807L) {
                    j2 = -j;
                }
                so3Var.c = j2;
                eob eobVar = this.h;
                eobVar.getClass();
                so3Var.g = eobVar;
                q4f.p(!so3Var.b);
                if (((im8) so3Var.f) == null) {
                    so3Var.f = new im8();
                }
                km8 km8Var = new km8(so3Var);
                so3Var.b = true;
                if (1 >= km8Var.p) {
                    km8Var.p = 1;
                }
                SparseArray sparseArray = km8Var.c;
                if (sparseArray.indexOfKey(0) >= 0) {
                    xncVar = (xnc) sparseArray.get(0);
                } else {
                    gm8 gm8Var = new gm8(km8Var, km8Var.a);
                    km8Var.g.add(gm8Var);
                    sparseArray.put(0, gm8Var);
                    xncVar = gm8Var;
                }
                this.r1 = xncVar;
            }
            this.s1 = true;
        }
        xnc xncVar2 = this.r1;
        if (xncVar2 != null) {
            xncVar2.b(new or3(this));
            imc imcVar = this.R1;
            if (imcVar != null) {
                this.r1.t(imcVar);
            }
            if (this.v1 != null && !this.x1.equals(tta.c)) {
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
        eob eobVar2 = this.h;
        eobVar2.getClass();
        kmcVar.k = eobVar2;
        kmcVar.e(!z2 ? 1 : 0);
    }

    @Override
    public final boolean r0(long j, long j2, uq6 uq6Var, ByteBuffer byteBuffer, int i, int i2, int i3, long j3, boolean z, boolean z2, mr4 mr4Var) {
        boolean z3;
        bn4 bn4Var;
        uq6Var.getClass();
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
            bn4Var = this.h1;
            if (l == null || l.longValue() >= j3) {
                break;
            }
            priorityQueue.poll();
            bn4Var.b(1000 * l.longValue());
            if (l.longValue() >= this.x && !z3) {
                i4++;
            } else {
                i5++;
            }
        }
        Y0(i4, 0);
        this.O0.d += i5;
        bn4Var.b(j3 * 1000);
        xnc xncVar = this.r1;
        if (xncVar != null) {
            if (z && !z2) {
                X0(uq6Var, i);
                return true;
            }
            return xncVar.m(j3, new jr6(this, uq6Var, i, j4));
        }
        int a = this.f1.a(j3, j, j2, this.P0.b, z, z2, bn4Var.a(), bn4Var.h, this.g1);
        qz0 qz0Var = this.g1;
        lmc lmcVar = this.k1;
        if (lmcVar != null && a != 5 && a != 4) {
            lmcVar.a(j3, qz0Var.a);
        }
        if (a != 0) {
            if (a != 1) {
                if (a != 2) {
                    if (a != 3) {
                        if (a != 4 && a != 5) {
                            xob.c(String.valueOf(a));
                            return false;
                        }
                        return false;
                    }
                    X0(uq6Var, i);
                    Z0(qz0Var.a);
                    return true;
                }
                Trace.beginSection("dropVideoBuffer");
                uq6Var.c(i);
                Trace.endSection();
                Y0(0, 1);
                Z0(qz0Var.a);
                return true;
            }
            long j5 = qz0Var.b;
            long j6 = qz0Var.a;
            if (j5 == this.K1) {
                X0(uq6Var, i);
            } else {
                imc imcVar = this.R1;
                if (imcVar != null) {
                    imcVar.b(j4, j5, mr4Var, this.e0);
                }
                S0(uq6Var, i, j5);
            }
            Z0(j6);
            this.K1 = j5;
            return true;
        }
        this.h.getClass();
        long nanoTime = System.nanoTime();
        imc imcVar2 = this.R1;
        if (imcVar2 != null) {
            imcVar2.b(j4, nanoTime, mr4Var, this.e0);
        }
        S0(uq6Var, i, nanoTime);
        Z0(qz0Var.a);
        return true;
    }

    @Override
    public final void s(long j, boolean z, boolean z2) {
        xnc xncVar = this.r1;
        if (xncVar != null && !z) {
            xncVar.o(true);
        }
        if (z2) {
            this.G1 = j;
        }
        super.s(j, z, z2);
        xnc xncVar2 = this.r1;
        kmc kmcVar = this.f1;
        if (xncVar2 == null) {
            kmcVar.b.b();
            kmcVar.f = -9223372036854775807L;
            kmcVar.e = Math.min(kmcVar.e, 1);
            kmcVar.h = -9223372036854775807L;
            kmcVar.m = false;
        }
        lmc lmcVar = this.k1;
        if (lmcVar != null) {
            lmcVar.b();
        }
        if (z) {
            xnc xncVar3 = this.r1;
            if (xncVar3 != null) {
                xncVar3.r(false);
            } else {
                kmcVar.c(false);
            }
        }
        R0();
        this.D1 = 0;
    }

    @Override
    public final void t() {
        xnc xncVar = this.r1;
        if (xncVar != null && this.b1) {
            xncVar.release();
        }
    }

    @Override
    public final void u0() {
        xnc xncVar = this.r1;
        if (xncVar != null) {
            xncVar.j();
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
            zt2.C(this.X, null);
            this.X = null;
        } finally {
            this.s1 = false;
            this.S1 = -9223372036854775807L;
            this.q1 = false;
            ql8 ql8Var = this.w1;
            if (ql8Var != null) {
                ql8Var.release();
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
        xnc xncVar = this.r1;
        if (xncVar != null) {
            xncVar.g();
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
        y17 y17Var = this.i1;
        if (y17Var != null) {
            y17Var.c = null;
            ByteBuffer byteBuffer = (ByteBuffer) y17Var.b;
            byteBuffer.position(byteBuffer.limit());
        }
    }

    @Override
    public final void x() {
        Q0();
        int i = this.J1;
        if (i != 0) {
            long j = this.I1;
            dkb dkbVar = this.c1;
            Handler handler = (Handler) dkbVar.b;
            if (handler != null) {
                handler.post(new knc(dkbVar, j, i));
            }
            this.I1 = 0L;
            this.J1 = 0;
        }
        xnc xncVar = this.r1;
        if (xncVar != null) {
            xncVar.f();
        } else {
            kmc kmcVar = this.f1;
            kmcVar.d = false;
            kmcVar.h = -9223372036854775807L;
            pmc pmcVar = kmcVar.b;
            pmcVar.d = false;
            mmc mmcVar = pmcVar.c;
            if (mmcVar != null) {
                mmcVar.b();
            }
            pmcVar.a();
        }
        lmc lmcVar = this.k1;
        if (lmcVar != null) {
            lmcVar.b();
        }
    }

    @Override
    public final void y(mr4[] mr4VarArr, long j, long j2, d47 d47Var) {
        super.y(mr4VarArr, j, j2, d47Var);
        lmc lmcVar = this.k1;
        if (lmcVar != null) {
            lmcVar.b();
        }
    }
}
