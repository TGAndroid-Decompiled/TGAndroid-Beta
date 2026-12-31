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
public class gr6 extends vq6 {
    public static final int[] Y1 = {1920, 1600, 1440, 1280, 960, 854, 640, 540, 480};
    public static boolean Z1;
    public static boolean a2;
    public ypa A1;
    public boolean B1;
    public int C1;
    public int D1;
    public long E1;
    public int F1;
    public int G1;
    public int H1;
    public gz9 I1;
    public long J1;
    public boolean K1;
    public long L1;
    public int M1;
    public long N1;
    public dpf O1;
    public dpf P1;
    public int Q1;
    public boolean R1;
    public int S1;
    public fr6 T1;
    public jmf U1;
    public long V1;
    public boolean W1;
    public int X1;
    public final Context d1;
    public final boolean e1;
    public final xc9 f1;
    public final byte g1;
    public final boolean h1;
    public final umf i1;
    public final wz0 j1;
    public final fm4 k1;
    public final uh2 l1;
    public final long m1;
    public final vmf n1;
    public final PriorityQueue o1;
    public le0 p1;
    public boolean q1;
    public boolean r1;
    public boolean s1;
    public boolean t1;
    public cpf u1;
    public boolean v1;
    public int w1;
    public List x1;
    public Surface y1;
    public mk8 z1;

    public gr6(defpackage.er6 r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gr6.<init>(er6):void");
    }

    public static boolean J0(java.lang.String r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gr6.J0(java.lang.String):boolean");
    }

    public static int K0(defpackage.sq6 r11, defpackage.qq4 r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gr6.K0(sq6, qq4):int");
    }

    public static List L0(Context context, qq4 qq4Var, boolean z, boolean z2) {
        List e;
        String str = qq4Var.t;
        if (str == null) {
            mp4 mp4Var = vr5.b;
            return wd9.e;
        }
        if (Build.VERSION.SDK_INT >= 26 && "video/dolby-vision".equals(str) && !yt5.b(context)) {
            String c = br6.c(qq4Var);
            if (c == null) {
                mp4 mp4Var2 = vr5.b;
                e = wd9.e;
            } else {
                e = br6.e(c, z, z2);
            }
            if (!e.isEmpty()) {
                return e;
            }
        }
        return br6.g(qq4Var, z, z2);
    }

    public static int M0(sq6 sq6Var, qq4 qq4Var) {
        int i = qq4Var.u;
        List list = qq4Var.w;
        if (i != -1) {
            int size = list.size();
            int i2 = 0;
            for (int i3 = 0; i3 < size; i3++) {
                i2 += ((byte[]) list.get(i3)).length;
            }
            return qq4Var.u + i2;
        }
        return K0(sq6Var, qq4Var);
    }

    @Override
    public final boolean A0(defpackage.ia3 r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gr6.A0(ia3):boolean");
    }

    @Override
    public final void B(long j, long j2) {
        cpf cpfVar = this.u1;
        if (cpfVar != null) {
            try {
                cpfVar.p(j, j2);
            } catch (bpf e) {
                throw e(e, e.a, false, 7001);
            }
        }
        super.B(j, j2);
    }

    @Override
    public final boolean B0() {
        boolean z;
        if (this.H0) {
            qq4 qq4Var = this.g0;
            long j = this.L;
            if (j != -9223372036854775807L) {
                if (this.X0 + 1 + j <= Long.MAX_VALUE - (this.S0.c + j)) {
                    z = false;
                    if (this.I1 != null || this.K1 || this.R1 || ((qq4Var != null && qq4Var.v > 0) || z || this.S0.h != -9223372036854775807L)) {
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
    public final boolean C0(sq6 sq6Var) {
        return O0(sq6Var);
    }

    @Override
    public final boolean D0() {
        sq6 sq6Var = this.m0;
        if (this.u1 != null && sq6Var != null) {
            String str = sq6Var.a;
            if (str.equals("c2.mtk.avc.decoder") || str.equals("c2.mtk.hevc.decoder") || str.equals("c2.mtk.vp9.decoder")) {
                return true;
            }
        }
        return super.D0();
    }

    @Override
    public final void E(float f, float f2) {
        super.E(f, f2);
        cpf cpfVar = this.u1;
        if (cpfVar != null) {
            cpfVar.c(f);
        } else {
            this.i1.g(f);
        }
        vmf vmfVar = this.n1;
        if (vmfVar != null) {
            vmfVar.c(f);
        }
    }

    @Override
    public final int F0(qq4 qq4Var) {
        boolean z;
        boolean z2;
        int i;
        int i2;
        int i3;
        int i4;
        int i5 = 0;
        if (!rj7.m(qq4Var.t)) {
            return dd8.b(0, 0, 0, 0);
        }
        if (qq4Var.x != null) {
            z = true;
        } else {
            z = false;
        }
        Context context = this.d1;
        List L0 = L0(context, qq4Var, z, false);
        if (z && L0.isEmpty()) {
            L0 = L0(context, qq4Var, false, false);
        }
        if (L0.isEmpty()) {
            return dd8.b(1, 0, 0, 0);
        }
        int i6 = qq4Var.X;
        if (i6 != 0 && i6 != 2) {
            return dd8.b(2, 0, 0, 0);
        }
        sq6 sq6Var = (sq6) L0.get(0);
        boolean e = sq6Var.e(context, qq4Var);
        if (!e) {
            for (int i7 = 1; i7 < L0.size(); i7++) {
                sq6 sq6Var2 = (sq6) L0.get(i7);
                if (sq6Var2.e(context, qq4Var)) {
                    z2 = false;
                    e = true;
                    sq6Var = sq6Var2;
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
        if (sq6Var.f(qq4Var)) {
            i2 = 16;
        } else {
            i2 = 8;
        }
        if (sq6Var.g) {
            i3 = 64;
        } else {
            i3 = 0;
        }
        if (z2) {
            i4 = 128;
        } else {
            i4 = 0;
        }
        if (Build.VERSION.SDK_INT >= 26 && "video/dolby-vision".equals(qq4Var.t) && !yt5.b(context)) {
            i4 = 256;
        }
        if (e) {
            List L02 = L0(context, qq4Var, z, true);
            if (!L02.isEmpty()) {
                HashMap hashMap = br6.a;
                ArrayList arrayList = new ArrayList(L02);
                Collections.sort(arrayList, new q01(new wq6(context, qq4Var, (byte) 0), (byte) 7));
                sq6 sq6Var3 = (sq6) arrayList.get(0);
                if (sq6Var3.e(context, qq4Var) && sq6Var3.f(qq4Var)) {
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
    public final ma3 M(sq6 sq6Var, qq4 qq4Var, qq4 qq4Var2, boolean z) {
        byte b;
        int i;
        ma3 b2 = sq6Var.b(qq4Var, qq4Var2);
        float f = qq4Var.F;
        float f2 = qq4Var2.F;
        int i2 = b2.e;
        le0 le0Var = this.p1;
        le0Var.getClass();
        if (qq4Var2.A > le0Var.a || qq4Var2.B > le0Var.b) {
            i2 |= 256;
        }
        if (M0(sq6Var, qq4Var2) > le0Var.c) {
            i2 |= 64;
        }
        if (this.D1 != Integer.MIN_VALUE && (i = Build.VERSION.SDK_INT) < 31 && ((i != 30 || Build.MODEL.startsWith("MiTV")) && f != -1.0f && f2 != -1.0f && (!sq6Var.f || !z))) {
            float max = Math.max(f2, f) / Math.min(f2, f);
            if (Math.abs(max - Math.round(max)) > 0.01f) {
                i2 |= 65536;
            }
        }
        int i3 = i2;
        String str = sq6Var.a;
        if (i3 != 0) {
            b = 0;
        } else {
            b = b2.d;
        }
        return new ma3(str, qq4Var, qq4Var2, b, i3);
    }

    @Override
    public final rq6 N(IllegalStateException illegalStateException, sq6 sq6Var) {
        Surface surface = this.y1;
        rq6 rq6Var = new rq6(illegalStateException, sq6Var);
        System.identityHashCode(surface);
        if (surface != null) {
            surface.isValid();
        }
        return rq6Var;
    }

    public final android.view.Surface N0(defpackage.sq6 r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gr6.N0(sq6):android.view.Surface");
    }

    public final boolean O0(sq6 sq6Var) {
        if (this.u1 == null) {
            Surface surface = this.y1;
            if ((surface == null || !surface.isValid()) && !V0(sq6Var) && !W0(sq6Var)) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final boolean P0(ia3 ia3Var) {
        if (!k() && !ia3Var.isLastSample()) {
            long j = this.L;
            if (j != -9223372036854775807L && j - (ia3Var.e - this.S0.c) > 100000) {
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
            xc9 xc9Var = this.f1;
            Handler handler = (Handler) xc9Var.b;
            if (handler != null) {
                handler.post(new lof(xc9Var, i, j));
            }
            this.F1 = 0;
            this.E1 = elapsedRealtime;
        }
    }

    public final void R0() {
        oq6 oq6Var;
        if (this.R1 && (oq6Var = this.f0) != null) {
            this.T1 = new fr6(this, oq6Var);
            if (Build.VERSION.SDK_INT >= 33) {
                Bundle bundle = new Bundle();
                bundle.putInt("tunnel-peek", 1);
                oq6Var.setParameters(bundle);
            }
        }
    }

    public final void S0(oq6 oq6Var, int i, long j) {
        Surface surface;
        Trace.beginSection("releaseOutputBuffer");
        oq6Var.f(i, j);
        Trace.endSection();
        this.R0.e++;
        boolean z = false;
        this.G1 = 0;
        if (this.u1 == null) {
            dpf dpfVar = this.O1;
            boolean equals = dpfVar.equals(dpf.d);
            xc9 xc9Var = this.f1;
            if (!equals && !dpfVar.equals(this.P1)) {
                this.P1 = dpfVar;
                xc9Var.U(dpfVar);
            }
            umf umfVar = this.i1;
            if (umfVar.e != 3) {
                z = true;
            }
            umfVar.e = 3;
            umfVar.k.getClass();
            umfVar.g = pjf.X(SystemClock.elapsedRealtime());
            if (z && (surface = this.y1) != null) {
                xc9Var.S(surface);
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
        xc9 xc9Var = this.f1;
        if (surface2 != surface) {
            this.y1 = surface;
            cpf cpfVar = this.u1;
            umf umfVar = this.i1;
            if (cpfVar == null) {
                umfVar.f(surface);
            }
            boolean z = false;
            this.B1 = false;
            byte b = this.n;
            oq6 oq6Var = this.f0;
            if (oq6Var != null) {
                if (this.u1 == null) {
                    sq6 sq6Var = this.m0;
                    sq6Var.getClass();
                    if (O0(sq6Var) && !this.q1) {
                        Surface N0 = N0(sq6Var);
                        if (N0 != null) {
                            try {
                                oq6Var.k(N0);
                            } catch (Throwable th) {
                                th.printStackTrace();
                                throw new IllegalArgumentException(th);
                            }
                        } else if (Build.VERSION.SDK_INT >= 35) {
                            oq6Var.e();
                        } else {
                            une.a();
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
                dpf dpfVar = this.P1;
                if (dpfVar != null) {
                    xc9Var.U(dpfVar);
                }
            } else {
                this.P1 = null;
                cpf cpfVar2 = this.u1;
                if (cpfVar2 != null) {
                    cpfVar2.l();
                }
            }
            if (b == 2) {
                cpf cpfVar3 = this.u1;
                if (cpfVar3 != null) {
                    cpfVar3.q(z);
                } else {
                    umfVar.c(z);
                }
            }
            R0();
        } else if (surface != null) {
            dpf dpfVar2 = this.P1;
            if (dpfVar2 != null) {
                xc9Var.U(dpfVar2);
            }
            Surface surface3 = this.y1;
            if (surface3 != null && this.B1) {
                xc9Var.S(surface3);
            }
        }
    }

    @Override
    public final int U(ia3 ia3Var) {
        if (Build.VERSION.SDK_INT >= 34) {
            if ((this.I1 != null || this.R1) && ia3Var.e < this.x && !P0(ia3Var)) {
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
        fa3 fa3Var = this.R0;
        if (z2) {
            int i3 = fa3Var.d + F;
            fa3Var.f += this.H1;
            fa3Var.d = i3 + i + i2;
        } else {
            fa3Var.j++;
            Y0(F + i, this.H1);
            this.R0.d += i2;
        }
        if (S()) {
            d0();
        }
        cpf cpfVar = this.u1;
        if (cpfVar != null) {
            cpfVar.n(false);
        }
        return true;
    }

    @Override
    public final float V(float f, qq4 qq4Var, qq4[] qq4VarArr) {
        float f2;
        sq6 sq6Var;
        float f3 = -1.0f;
        for (qq4 qq4Var2 : qq4VarArr) {
            float f4 = qq4Var2.F;
            if (f4 != -1.0f) {
                f3 = Math.max(f3, f4);
            }
        }
        if (f3 == -1.0f && this.f0 != null) {
            fm4 fm4Var = this.k1;
            if (fm4Var.a() != -9223372036854775807L) {
                f3 = 1.0E9f / ((float) fm4Var.a());
            }
        }
        if (f3 == -1.0f) {
            f2 = -1.0f;
        } else {
            f2 = f3 * f;
        }
        if (this.I1 != null && (sq6Var = this.m0) != null) {
            int i = qq4Var.A;
            int i2 = qq4Var.B;
            float f5 = -3.4028235E38f;
            if (sq6Var.i) {
                float f6 = sq6Var.l;
                if (f6 != -3.4028235E38f && sq6Var.j == i && sq6Var.k == i2) {
                    f5 = f6;
                } else {
                    f5 = 1024.0f;
                    if (!sq6Var.g(i, i2, 1024.0d)) {
                        float f7 = 0.0f;
                        while (true) {
                            float f8 = f5 - f7;
                            if (Math.abs(f8) <= 5.0f) {
                                break;
                            }
                            float f9 = (f8 / 2.0f) + f7;
                            if (sq6Var.g(i, i2, f9)) {
                                f7 = f9;
                            } else {
                                f5 = f9;
                            }
                        }
                        f5 = f7;
                    }
                    sq6Var.l = f5;
                    sq6Var.j = i;
                    sq6Var.k = i2;
                }
            }
            if (f2 != -1.0f) {
                return Math.max(f2, f5);
            }
            return f5;
        }
        return f2;
    }

    public boolean V0(sq6 sq6Var) {
        if (Build.VERSION.SDK_INT >= 35 && sq6Var.h) {
            return true;
        }
        return false;
    }

    @Override
    public final ArrayList W(qq4 qq4Var, boolean z) {
        boolean z2 = this.R1;
        Context context = this.d1;
        List L0 = L0(context, qq4Var, z, z2);
        HashMap hashMap = br6.a;
        ArrayList arrayList = new ArrayList(L0);
        Collections.sort(arrayList, new q01(new wq6(context, qq4Var, (byte) 0), (byte) 7));
        return arrayList;
    }

    public boolean W0(sq6 sq6Var) {
        if (!this.R1 && !J0(sq6Var.a)) {
            if (!sq6Var.f || mk8.b(this.d1)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void X0(oq6 oq6Var, int i) {
        Trace.beginSection("skipVideoBuffer");
        oq6Var.c(i);
        Trace.endSection();
        this.R0.f++;
    }

    public final void Y0(int i, int i2) {
        fa3 fa3Var = this.R0;
        fa3Var.h += i;
        int i3 = i + i2;
        fa3Var.g += i3;
        this.F1 += i3;
        int i4 = this.G1 + i3;
        this.G1 = i4;
        fa3Var.i = Math.max(i4, fa3Var.i);
        byte b = this.g1;
        if (b > 0 && this.F1 >= b) {
            Q0();
        }
    }

    @Override
    public final defpackage.sq Z(defpackage.sq6 r25, defpackage.qq4 r26, android.media.MediaCrypto r27, float r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gr6.Z(sq6, qq4, android.media.MediaCrypto, float):sq");
    }

    public final void Z0(long j) {
        fa3 fa3Var = this.R0;
        fa3Var.k += j;
        fa3Var.l++;
        this.L1 += j;
        this.M1++;
    }

    @Override
    public final void a0(ia3 ia3Var) {
        ByteBuffer byteBuffer = ia3Var.f;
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
                    oq6 oq6Var = this.f0;
                    oq6Var.getClass();
                    Bundle bundle = new Bundle();
                    bundle.putByteArray("hdr10-plus-info", bArr);
                    oq6Var.setParameters(bundle);
                }
            } else if (Build.VERSION.SDK_INT >= 37) {
                byte[] bArr2 = zk2.a;
                int remaining = byteBuffer.remaining();
                byte[] bArr3 = zk2.d;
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
                        oq6 oq6Var2 = this.f0;
                        oq6Var2.getClass();
                        oq6Var2.setParameters(bundle2);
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
                                            oq6 oq6Var = this.f0;
                                            if (oq6Var != null && Build.VERSION.SDK_INT >= 35) {
                                                Bundle bundle = new Bundle();
                                                bundle.putInt("importance", Math.max(0, -this.Q1));
                                                oq6Var.setParameters(bundle);
                                                return;
                                            }
                                            return;
                                        case 17:
                                            Surface surface = this.y1;
                                            T0(null);
                                            obj.getClass();
                                            ((gr6) obj).d(1, surface);
                                            return;
                                        case 18:
                                            if (this.I1 != null) {
                                                z = true;
                                            } else {
                                                z = false;
                                            }
                                            gz9 gz9Var = (gz9) obj;
                                            this.I1 = gz9Var;
                                            if (gz9Var == null) {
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
                                ypa ypaVar = (ypa) obj;
                                if (ypaVar.a != 0 && ypaVar.b != 0) {
                                    this.A1 = ypaVar;
                                    cpf cpfVar = this.u1;
                                    if (cpfVar != null) {
                                        Surface surface2 = this.y1;
                                        surface2.getClass();
                                        cpfVar.f(surface2, ypaVar);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            obj.getClass();
                            List list = (List) obj;
                            if (list.equals(tmf.a)) {
                                cpf cpfVar2 = this.u1;
                                if (cpfVar2 != null && cpfVar2.t()) {
                                    this.u1.e();
                                    return;
                                }
                                return;
                            }
                            this.x1 = list;
                            cpf cpfVar3 = this.u1;
                            if (cpfVar3 != null) {
                                cpfVar3.o(list);
                                return;
                            }
                            return;
                        }
                        obj.getClass();
                        int intValue = ((Integer) obj).intValue();
                        this.D1 = intValue;
                        cpf cpfVar4 = this.u1;
                        if (cpfVar4 != null) {
                            cpfVar4.k(intValue);
                            return;
                        }
                        zmf zmfVar = this.i1.b;
                        if (zmfVar.i != intValue) {
                            zmfVar.i = intValue;
                            zmfVar.c(true);
                            return;
                        }
                        return;
                    }
                    obj.getClass();
                    int intValue2 = ((Integer) obj).intValue();
                    this.C1 = intValue2;
                    oq6 oq6Var2 = this.f0;
                    if (oq6Var2 != null) {
                        oq6Var2.j(intValue2);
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
            jmf jmfVar = (jmf) obj;
            this.U1 = jmfVar;
            cpf cpfVar5 = this.u1;
            if (cpfVar5 != null) {
                cpfVar5.s(jmfVar);
                return;
            }
            return;
        }
        T0(obj);
    }

    @Override
    public final void f() {
        cpf cpfVar = this.u1;
        if (cpfVar != null) {
            int i = this.w1;
            if (i != 0 && i != 1) {
                cpfVar.v();
                return;
            } else {
                this.w1 = 0;
                return;
            }
        }
        umf umfVar = this.i1;
        if (umfVar.e == 0) {
            umfVar.e = 1;
        }
    }

    @Override
    public final boolean f0(qq4 qq4Var) {
        cpf cpfVar = this.u1;
        if (cpfVar != null && !cpfVar.t()) {
            try {
                return this.u1.m(qq4Var);
            } catch (bpf e) {
                throw this.e(e, qq4Var, false, 7000);
            }
        }
        return true;
    }

    @Override
    public final void g0(Exception exc) {
        log.e("MediaCodecVideoRenderer", "Video codec error", exc);
        xc9 xc9Var = this.f1;
        Handler handler = (Handler) xc9Var.b;
        if (handler != null) {
            handler.post(new nif(xc9Var, exc, (byte) 22));
        }
    }

    @Override
    public final void h0(long j, long j2, String str) {
        String str2;
        boolean z;
        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr;
        xc9 xc9Var = this.f1;
        Handler handler = (Handler) xc9Var.b;
        if (handler != null) {
            str2 = str;
            handler.post(new k50(xc9Var, str2, j, j2, (byte) 18));
        } else {
            str2 = str;
        }
        this.q1 = J0(str2);
        sq6 sq6Var = this.m0;
        sq6Var.getClass();
        boolean z2 = false;
        if (Build.VERSION.SDK_INT >= 29 && "video/x-vnd.on2.vp9".equals(sq6Var.b)) {
            MediaCodecInfo.CodecCapabilities codecCapabilities = sq6Var.d;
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
            sq6 sq6Var2 = this.m0;
            sq6Var2.getClass();
            if (sq6Var2.b.equals("video/av01")) {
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
    public final void i0(xk2 xk2Var) {
        xc9 xc9Var = this.f1;
        Handler handler = (Handler) xc9Var.b;
        if (handler != null) {
            handler.post(new nif(xc9Var, xk2Var, (byte) 20));
        }
    }

    @Override
    public final void j0(String str) {
        xc9 xc9Var = this.f1;
        Handler handler = (Handler) xc9Var.b;
        if (handler != null) {
            handler.post(new nif(xc9Var, str, (byte) 23));
        }
    }

    @Override
    public final ma3 k0(oj3 oj3Var) {
        ma3 k0 = super.k0(oj3Var);
        this.t1 = false;
        qq4 qq4Var = (qq4) oj3Var.c;
        qq4Var.getClass();
        xc9 xc9Var = this.f1;
        Handler handler = (Handler) xc9Var.b;
        if (handler != null) {
            handler.post(new gmf(xc9Var, qq4Var, k0, (byte) 2));
        }
        vmf vmfVar = this.n1;
        if (vmfVar != null) {
            vmfVar.b();
        }
        return k0;
    }

    @Override
    public final boolean l() {
        if (this.N0) {
            cpf cpfVar = this.u1;
            if (cpfVar == null || cpfVar.d()) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void l0(qq4 qq4Var, MediaFormat mediaFormat) {
        int integer;
        int i;
        oq6 oq6Var = this.f0;
        if (oq6Var != null) {
            oq6Var.j(this.C1);
        }
        if (this.R1) {
            i = qq4Var.A;
            integer = qq4Var.B;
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
        float f = qq4Var.I;
        int i2 = qq4Var.G;
        if (i2 == 90 || i2 == 270) {
            f = 1.0f / f;
            int i3 = integer;
            integer = i;
            i = i3;
        }
        this.O1 = new dpf(f, i, integer);
        cpf cpfVar = this.u1;
        if (cpfVar != null && this.W1) {
            if (i > 0 && integer > 0) {
                pq4 a = qq4Var.a();
                a.z = i;
                a.A = integer;
                a.H = f;
                qq4 qq4Var2 = new qq4(a);
                int i4 = this.w1;
                List list = this.x1;
                if (list == null) {
                    mp4 mp4Var = vr5.b;
                    list = wd9.e;
                }
                cpfVar.u(i4, this.S0.b, qq4Var2, list);
                this.w1 = 2;
            } else {
                return;
            }
        } else {
            float f2 = qq4Var.F;
            fm4 fm4Var = this.k1;
            fm4Var.f = f2;
            fm4Var.a.c();
            fm4Var.b.c();
            fm4Var.c = false;
            fm4Var.d = -9223372036854775807L;
            fm4Var.e = 0;
            fm4Var.c();
        }
        this.W1 = false;
    }

    @Override
    public final boolean m() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gr6.m():boolean");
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
        xc9 xc9Var = this.f1;
        this.P1 = null;
        R0();
        this.B1 = false;
        this.T1 = null;
        this.K1 = B0();
        try {
            super.o();
        } finally {
            xc9Var.t(this.R0);
            xc9Var.U(dpf.d);
        }
    }

    @Override
    public final void o0() {
        cpf cpfVar = this.u1;
        if (cpfVar != null) {
            cpfVar.b();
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
    public final void p(boolean z, boolean z2) {
        boolean z3;
        cpf cpfVar;
        this.R0 = new Object();
        df9 df9Var = this.d;
        df9Var.getClass();
        boolean z4 = df9Var.b;
        if (z4 && this.S1 == 0) {
            z3 = false;
        } else {
            z3 = true;
        }
        a7i.q(z3);
        if (this.R1 != z4) {
            this.R1 = z4;
            t0();
        }
        fa3 fa3Var = this.R0;
        xc9 xc9Var = this.f1;
        Handler handler = (Handler) xc9Var.b;
        if (handler != null) {
            handler.post(new mof(xc9Var, fa3Var, (byte) 0));
        }
        boolean z5 = this.v1;
        umf umfVar = this.i1;
        if (!z5) {
            if (this.x1 != null && this.u1 == null) {
                no3 no3Var = new no3(this.d1, umfVar);
                no3Var.a = true;
                long j = this.m1;
                long j2 = -9223372036854775807L;
                if (j != -9223372036854775807L) {
                    j2 = -j;
                }
                no3Var.c = j2;
                xjb xjbVar = this.h;
                xjbVar.getClass();
                no3Var.g = xjbVar;
                a7i.q(!no3Var.b);
                if (((wm7) no3Var.f) == null) {
                    no3Var.f = new wm7();
                }
                hl8 hl8Var = new hl8(no3Var);
                no3Var.b = true;
                if (1 >= hl8Var.z) {
                    hl8Var.z = 1;
                }
                SparseArray sparseArray = hl8Var.c;
                if (pjf.l(sparseArray, 0)) {
                    cpfVar = (cpf) sparseArray.get(0);
                } else {
                    el8 el8Var = new el8(hl8Var, hl8Var.a);
                    hl8Var.h.add(el8Var);
                    sparseArray.put(0, el8Var);
                    cpfVar = el8Var;
                }
                this.u1 = cpfVar;
            }
            this.v1 = true;
        }
        cpf cpfVar2 = this.u1;
        if (cpfVar2 != null) {
            cpfVar2.w(new ej4(this, (byte) 16));
            jmf jmfVar = this.U1;
            if (jmfVar != null) {
                this.u1.s(jmfVar);
            }
            if (this.y1 != null && !this.A1.equals(ypa.c)) {
                this.u1.f(this.y1, this.A1);
            }
            this.u1.k(this.D1);
            this.u1.c(this.d0);
            List list = this.x1;
            if (list != null) {
                this.u1.o(list);
            }
            this.w1 = !z2 ? 1 : 0;
            this.V0 = true;
            return;
        }
        xjb xjbVar2 = this.h;
        xjbVar2.getClass();
        umfVar.k = xjbVar2;
        umfVar.e(!z2 ? 1 : 0);
    }

    @Override
    public final void p0(ia3 ia3Var) {
        ByteBuffer byteBuffer;
        int i;
        int i2;
        ByteBuffer byteBuffer2;
        boolean z;
        jm2 jm2Var;
        sq6 sq6Var = this.m0;
        sq6Var.getClass();
        String str = sq6Var.b;
        if (str.equals("video/av01") && (byteBuffer2 = ia3Var.c) != null) {
            qq4 qq4Var = this.g0;
            if (qq4Var != null && (jm2Var = qq4Var.L) != null && jm2Var.e > 8) {
                z = true;
            } else {
                z = false;
            }
            if (this.t1 && !byteBuffer2.isReadOnly()) {
                uz0.b(byteBuffer2, false);
            } else if (z && this.r1 && !byteBuffer2.isReadOnly()) {
                uz0.b(byteBuffer2, true);
            }
            uh2 uh2Var = this.l1;
            if (uh2Var != null && ia3Var.isKeyFrame()) {
                int position = byteBuffer2.position();
                int limit = byteBuffer2.limit();
                byteBuffer2.limit(Math.min(limit, position + 500));
                ByteBuffer byteBuffer3 = (ByteBuffer) uh2Var.b;
                byteBuffer3.clear();
                byteBuffer3.put(byteBuffer2);
                byteBuffer3.flip();
                byteBuffer2.position(position);
                byteBuffer2.limit(limit);
            }
        } else if (str.equals("video/hevc") && (byteBuffer = ia3Var.c) != null && this.t1 && !byteBuffer.isReadOnly()) {
            ByteBuffer byteBuffer4 = ia3Var.c;
            int position2 = byteBuffer4.position();
            int limit2 = byteBuffer4.limit();
            if (limit2 - position2 >= 4) {
                while (position2 < limit2) {
                    int a = yyh.a(byteBuffer4, position2, limit2);
                    if (a == limit2 || (i = a + 3) >= limit2 || ((i2 = (byteBuffer4.get(i) & 126) >> 1) >= 0 && i2 <= 31)) {
                        break;
                    }
                    if (i2 == 39) {
                        int i3 = a + 5;
                        i = yyh.a(byteBuffer4, i3, limit2);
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
        int U = U(ia3Var);
        if ((Build.VERSION.SDK_INT < 34 || (U & 32) == 0) && !this.R1) {
            this.H1++;
        }
    }

    @Override
    public final void r(long j, boolean z, boolean z2) {
        cpf cpfVar = this.u1;
        if (cpfVar != null && !z) {
            cpfVar.n(true);
        }
        if (z2) {
            this.J1 = j;
        }
        super.r(j, z, z2);
        cpf cpfVar2 = this.u1;
        umf umfVar = this.i1;
        if (cpfVar2 == null) {
            umfVar.b.b();
            umfVar.f = -9223372036854775807L;
            umfVar.e = Math.min(umfVar.e, 1);
            umfVar.h = -9223372036854775807L;
            umfVar.m = false;
        }
        vmf vmfVar = this.n1;
        if (vmfVar != null) {
            vmfVar.b();
        }
        if (z) {
            cpf cpfVar3 = this.u1;
            if (cpfVar3 != null) {
                cpfVar3.q(false);
            } else {
                umfVar.c(false);
            }
        }
        R0();
        this.G1 = 0;
    }

    @Override
    public final boolean r0(long j, long j2, oq6 oq6Var, ByteBuffer byteBuffer, int i, int i2, int i3, long j3, boolean z, boolean z2, qq4 qq4Var) {
        boolean z3;
        fm4 fm4Var;
        oq6Var.getClass();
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
            fm4Var = this.k1;
            if (l == null || l.longValue() >= j3) {
                break;
            }
            priorityQueue.poll();
            fm4Var.b(1000 * l.longValue());
            if (l.longValue() >= this.x && !z3) {
                i4++;
            } else {
                i5++;
            }
        }
        Y0(i4, 0);
        this.R0.d += i5;
        fm4Var.b(j3 * 1000);
        cpf cpfVar = this.u1;
        if (cpfVar != null) {
            if (z && !z2) {
                X0(oq6Var, i);
                return true;
            }
            return cpfVar.g(j3, new dr6(this, oq6Var, i, j4));
        }
        int a = this.i1.a(j3, j, j2, this.S0.b, z, z2, fm4Var.a(), fm4Var.h, this.j1);
        wz0 wz0Var = this.j1;
        vmf vmfVar = this.n1;
        if (vmfVar != null && a != 5 && a != 4) {
            vmfVar.a(j3, wz0Var.a);
        }
        if (a != 0) {
            if (a != 1) {
                if (a != 2) {
                    if (a != 3) {
                        if (a != 4 && a != 5) {
                            une.b(String.valueOf(a));
                            return false;
                        }
                        return false;
                    }
                    X0(oq6Var, i);
                    Z0(wz0Var.a);
                    return true;
                }
                Trace.beginSection("dropVideoBuffer");
                oq6Var.c(i);
                Trace.endSection();
                Y0(0, 1);
                Z0(wz0Var.a);
                return true;
            }
            long j5 = wz0Var.b;
            long j6 = wz0Var.a;
            if (j5 == this.N1) {
                X0(oq6Var, i);
            } else {
                jmf jmfVar = this.U1;
                if (jmfVar != null) {
                    jmfVar.a(j4, j5, qq4Var, this.h0);
                }
                S0(oq6Var, i, j5);
            }
            Z0(j6);
            this.N1 = j5;
            return true;
        }
        this.h.getClass();
        long nanoTime = System.nanoTime();
        jmf jmfVar2 = this.U1;
        if (jmfVar2 != null) {
            jmfVar2.a(j4, nanoTime, qq4Var, this.h0);
        }
        S0(oq6Var, i, nanoTime);
        Z0(wz0Var.a);
        return true;
    }

    @Override
    public final void t() {
        cpf cpfVar = this.u1;
        if (cpfVar != null && this.e1) {
            cpfVar.release();
        }
    }

    @Override
    public final void u0() {
        cpf cpfVar = this.u1;
        if (cpfVar != null) {
            cpfVar.b();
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
            os2.D(this.a0, null);
            this.a0 = null;
        } finally {
            this.v1 = false;
            this.V1 = -9223372036854775807L;
            this.t1 = false;
            mk8 mk8Var = this.z1;
            if (mk8Var != null) {
                mk8Var.release();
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
        cpf cpfVar = this.u1;
        if (cpfVar != null) {
            cpfVar.i();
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
        uh2 uh2Var = this.l1;
        if (uh2Var != null) {
            uh2Var.c = null;
            ByteBuffer byteBuffer = (ByteBuffer) uh2Var.b;
            byteBuffer.position(byteBuffer.limit());
        }
    }

    @Override
    public final void x() {
        Q0();
        int i = this.M1;
        if (i != 0) {
            long j = this.L1;
            xc9 xc9Var = this.f1;
            Handler handler = (Handler) xc9Var.b;
            if (handler != null) {
                handler.post(new lof(xc9Var, j, i));
            }
            this.L1 = 0L;
            this.M1 = 0;
        }
        cpf cpfVar = this.u1;
        if (cpfVar != null) {
            cpfVar.h();
        } else {
            umf umfVar = this.i1;
            umfVar.d = false;
            umfVar.h = -9223372036854775807L;
            zmf zmfVar = umfVar.b;
            zmfVar.d = false;
            wmf wmfVar = zmfVar.c;
            if (wmfVar != null) {
                wmfVar.b();
            }
            zmfVar.a();
        }
        vmf vmfVar = this.n1;
        if (vmfVar != null) {
            vmfVar.b();
        }
    }

    @Override
    public final void y(qq4[] qq4VarArr, long j, long j2, k37 k37Var) {
        super.y(qq4VarArr, j, j2, k37Var);
        vmf vmfVar = this.n1;
        if (vmfVar != null) {
            vmfVar.b();
        }
    }
}
