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
public class ap6 extends po6 {
    public static final int[] V1 = {1920, 1600, 1440, 1280, 960, 854, 640, 540, 480};
    public static boolean W1;
    public static boolean X1;
    public int A1;
    public long B1;
    public int C1;
    public int D1;
    public int E1;
    public xx9 F1;
    public long G1;
    public boolean H1;
    public long I1;
    public int J1;
    public long K1;
    public ijc L1;
    public ijc M1;
    public int N1;
    public boolean O1;
    public int P1;
    public zo6 Q1;
    public uhc R1;
    public long S1;
    public boolean T1;
    public int U1;
    public final Context a1;
    public final boolean b1;
    public final ufb c1;
    public final byte d1;
    public final boolean e1;
    public final whc f1;
    public final rz0 g1;
    public final dl4 h1;
    public final si2 i1;
    public final long j1;
    public final xhc k1;
    public final PriorityQueue l1;
    public rd0 m1;
    public boolean n1;
    public boolean o1;
    public boolean p1;
    public boolean q1;
    public hjc r1;
    public boolean s1;
    public int t1;
    public List u1;
    public Surface v1;
    public oh8 w1;
    public lpa x1;
    public boolean y1;
    public int z1;

    public ap6(defpackage.yo6 r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ap6.<init>(yo6):void");
    }

    public static boolean J0(java.lang.String r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ap6.J0(java.lang.String):boolean");
    }

    public static int K0(defpackage.lo6 r11, defpackage.np4 r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ap6.K0(lo6, np4):int");
    }

    public static List L0(Context context, np4 np4Var, boolean z, boolean z2) {
        List e;
        String str = np4Var.t;
        if (str == null) {
            iq5 iq5Var = kq5.b;
            return bc9.e;
        }
        if (Build.VERSION.SDK_INT >= 26 && "video/dolby-vision".equals(str) && !ks5.b(context)) {
            String c = vo6.c(np4Var);
            if (c == null) {
                iq5 iq5Var2 = kq5.b;
                e = bc9.e;
            } else {
                e = vo6.e(c, z, z2);
            }
            if (!e.isEmpty()) {
                return e;
            }
        }
        return vo6.g(np4Var, z, z2);
    }

    public static int M0(lo6 lo6Var, np4 np4Var) {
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
        return K0(lo6Var, np4Var);
    }

    @Override
    public final boolean A0(defpackage.ab3 r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ap6.A0(ab3):boolean");
    }

    @Override
    public final void B(long j, long j2) {
        hjc hjcVar = this.r1;
        if (hjcVar != null) {
            try {
                hjcVar.q(j, j2);
            } catch (gjc e) {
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
    public final boolean C0(lo6 lo6Var) {
        return O0(lo6Var);
    }

    @Override
    public final boolean D0() {
        lo6 lo6Var = this.j0;
        if (this.r1 != null && lo6Var != null) {
            String str = lo6Var.a;
            if (str.equals("c2.mtk.avc.decoder") || str.equals("c2.mtk.hevc.decoder") || str.equals("c2.mtk.vp9.decoder")) {
                return true;
            }
        }
        return super.D0();
    }

    @Override
    public final void E(float f, float f2) {
        super.E(f, f2);
        hjc hjcVar = this.r1;
        if (hjcVar != null) {
            hjcVar.d(f);
        } else {
            this.f1.g(f);
        }
        xhc xhcVar = this.k1;
        if (xhcVar != null) {
            xhcVar.c(f);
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
        if (!hi7.m(np4Var.t)) {
            return ow6.a(0, 0, 0, 0);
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
            return ow6.a(1, 0, 0, 0);
        }
        int i6 = np4Var.X;
        if (i6 != 0 && i6 != 2) {
            return ow6.a(2, 0, 0, 0);
        }
        lo6 lo6Var = (lo6) L0.get(0);
        boolean e = lo6Var.e(context, np4Var);
        if (!e) {
            for (int i7 = 1; i7 < L0.size(); i7++) {
                lo6 lo6Var2 = (lo6) L0.get(i7);
                if (lo6Var2.e(context, np4Var)) {
                    z2 = false;
                    e = true;
                    lo6Var = lo6Var2;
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
        if (lo6Var.f(np4Var)) {
            i2 = 16;
        } else {
            i2 = 8;
        }
        if (lo6Var.g) {
            i3 = 64;
        } else {
            i3 = 0;
        }
        if (z2) {
            i4 = 128;
        } else {
            i4 = 0;
        }
        if (Build.VERSION.SDK_INT >= 26 && "video/dolby-vision".equals(np4Var.t) && !ks5.b(context)) {
            i4 = 256;
        }
        if (e) {
            List L02 = L0(context, np4Var, z, true);
            if (!L02.isEmpty()) {
                HashMap hashMap = vo6.a;
                ArrayList arrayList = new ArrayList(L02);
                Collections.sort(arrayList, new j01(new qo6(context, np4Var, (byte) 0), (byte) 5));
                lo6 lo6Var3 = (lo6) arrayList.get(0);
                if (lo6Var3.e(context, np4Var) && lo6Var3.f(np4Var)) {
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
    public final eb3 M(lo6 lo6Var, np4 np4Var, np4 np4Var2, boolean z) {
        byte b;
        int i;
        eb3 b2 = lo6Var.b(np4Var, np4Var2);
        float f = np4Var.F;
        float f2 = np4Var2.F;
        int i2 = b2.e;
        rd0 rd0Var = this.m1;
        rd0Var.getClass();
        if (np4Var2.A > rd0Var.a || np4Var2.B > rd0Var.b) {
            i2 |= 256;
        }
        if (M0(lo6Var, np4Var2) > rd0Var.c) {
            i2 |= 64;
        }
        if (this.A1 != Integer.MIN_VALUE && (i = Build.VERSION.SDK_INT) < 31 && ((i != 30 || Build.MODEL.startsWith("MiTV")) && f != -1.0f && f2 != -1.0f && (!lo6Var.f || !z))) {
            float max = Math.max(f2, f) / Math.min(f2, f);
            if (Math.abs(max - Math.round(max)) > 0.01f) {
                i2 |= 65536;
            }
        }
        int i3 = i2;
        String str = lo6Var.a;
        if (i3 != 0) {
            b = 0;
        } else {
            b = b2.d;
        }
        return new eb3(str, np4Var, np4Var2, b, i3);
    }

    @Override
    public final ko6 N(IllegalStateException illegalStateException, lo6 lo6Var) {
        Surface surface = this.v1;
        ko6 ko6Var = new ko6(illegalStateException, lo6Var);
        System.identityHashCode(surface);
        if (surface != null) {
            surface.isValid();
        }
        return ko6Var;
    }

    public final android.view.Surface N0(defpackage.lo6 r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ap6.N0(lo6):android.view.Surface");
    }

    public final boolean O0(lo6 lo6Var) {
        if (this.r1 == null) {
            Surface surface = this.v1;
            if ((surface == null || !surface.isValid()) && !V0(lo6Var) && !W0(lo6Var)) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final boolean P0(ab3 ab3Var) {
        if (!m() && !ab3Var.isLastSample()) {
            long j = this.I;
            if (j != -9223372036854775807L && j - (ab3Var.e - this.P0.c) > 100000) {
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
            ufb ufbVar = this.c1;
            Handler handler = (Handler) ufbVar.b;
            if (handler != null) {
                handler.post(new vic(ufbVar, i, j));
            }
            this.C1 = 0;
            this.B1 = elapsedRealtime;
        }
    }

    public final void R0() {
        ho6 ho6Var;
        if (this.O1 && (ho6Var = this.c0) != null) {
            this.Q1 = new zo6(this, ho6Var);
            if (Build.VERSION.SDK_INT >= 33) {
                Bundle bundle = new Bundle();
                bundle.putInt("tunnel-peek", 1);
                ho6Var.setParameters(bundle);
            }
        }
    }

    public final void S0(ho6 ho6Var, int i, long j) {
        Surface surface;
        Trace.beginSection("releaseOutputBuffer");
        ho6Var.e(i, j);
        Trace.endSection();
        this.O0.e++;
        boolean z = false;
        this.D1 = 0;
        if (this.r1 == null) {
            ijc ijcVar = this.L1;
            boolean equals = ijcVar.equals(ijc.d);
            ufb ufbVar = this.c1;
            if (!equals && !ijcVar.equals(this.M1)) {
                this.M1 = ijcVar;
                ufbVar.r(ijcVar);
            }
            whc whcVar = this.f1;
            if (whcVar.e != 3) {
                z = true;
            }
            whcVar.e = 3;
            whcVar.k.getClass();
            whcVar.g = ifc.T(SystemClock.elapsedRealtime());
            if (z && (surface = this.v1) != null) {
                ufbVar.q(surface);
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
        ufb ufbVar = this.c1;
        if (surface2 != surface) {
            this.v1 = surface;
            hjc hjcVar = this.r1;
            whc whcVar = this.f1;
            if (hjcVar == null) {
                whcVar.f(surface);
            }
            boolean z = false;
            this.y1 = false;
            byte b = this.n;
            ho6 ho6Var = this.c0;
            if (ho6Var != null) {
                if (this.r1 == null) {
                    lo6 lo6Var = this.j0;
                    lo6Var.getClass();
                    if (O0(lo6Var) && !this.n1) {
                        Surface N0 = N0(lo6Var);
                        if (N0 != null) {
                            try {
                                ho6Var.k(N0);
                            } catch (Throwable th) {
                                th.printStackTrace();
                                throw new IllegalArgumentException(th);
                            }
                        } else if (Build.VERSION.SDK_INT >= 35) {
                            ho6Var.d();
                        } else {
                            okb.c();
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
                ijc ijcVar = this.M1;
                if (ijcVar != null) {
                    ufbVar.r(ijcVar);
                }
            } else {
                this.M1 = null;
                hjc hjcVar2 = this.r1;
                if (hjcVar2 != null) {
                    hjcVar2.l();
                }
            }
            if (b == 2) {
                hjc hjcVar3 = this.r1;
                if (hjcVar3 != null) {
                    hjcVar3.r(z);
                } else {
                    whcVar.c(z);
                }
            }
            R0();
        } else if (surface != null) {
            ijc ijcVar2 = this.M1;
            if (ijcVar2 != null) {
                ufbVar.r(ijcVar2);
            }
            Surface surface3 = this.v1;
            if (surface3 != null && this.y1) {
                ufbVar.q(surface3);
            }
        }
    }

    @Override
    public final int U(ab3 ab3Var) {
        if (Build.VERSION.SDK_INT >= 34) {
            if ((this.F1 != null || this.O1) && ab3Var.e < this.x && !P0(ab3Var)) {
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
        xa3 xa3Var = this.O0;
        if (z2) {
            int i3 = xa3Var.d + F;
            xa3Var.f += this.E1;
            xa3Var.d = i3 + i + i2;
        } else {
            xa3Var.j++;
            Y0(F + i, this.E1);
            this.O0.d += i2;
        }
        if (S()) {
            d0();
        }
        hjc hjcVar = this.r1;
        if (hjcVar != null) {
            hjcVar.o(false);
        }
        return true;
    }

    @Override
    public final float V(float f, np4 np4Var, np4[] np4VarArr) {
        float f2;
        lo6 lo6Var;
        float f3 = -1.0f;
        for (np4 np4Var2 : np4VarArr) {
            float f4 = np4Var2.F;
            if (f4 != -1.0f) {
                f3 = Math.max(f3, f4);
            }
        }
        if (f3 == -1.0f && this.c0 != null) {
            dl4 dl4Var = this.h1;
            if (dl4Var.a() != -9223372036854775807L) {
                f3 = 1.0E9f / ((float) dl4Var.a());
            }
        }
        if (f3 == -1.0f) {
            f2 = -1.0f;
        } else {
            f2 = f3 * f;
        }
        if (this.F1 != null && (lo6Var = this.j0) != null) {
            int i = np4Var.A;
            int i2 = np4Var.B;
            float f5 = -3.4028235E38f;
            if (lo6Var.i) {
                float f6 = lo6Var.l;
                if (f6 != -3.4028235E38f && lo6Var.j == i && lo6Var.k == i2) {
                    f5 = f6;
                } else {
                    f5 = 1024.0f;
                    if (!lo6Var.g(i, i2, 1024.0d)) {
                        float f7 = 0.0f;
                        while (true) {
                            float f8 = f5 - f7;
                            if (Math.abs(f8) <= 5.0f) {
                                break;
                            }
                            float f9 = (f8 / 2.0f) + f7;
                            if (lo6Var.g(i, i2, f9)) {
                                f7 = f9;
                            } else {
                                f5 = f9;
                            }
                        }
                        f5 = f7;
                    }
                    lo6Var.l = f5;
                    lo6Var.j = i;
                    lo6Var.k = i2;
                }
            }
            if (f2 != -1.0f) {
                return Math.max(f2, f5);
            }
            return f5;
        }
        return f2;
    }

    public boolean V0(lo6 lo6Var) {
        if (Build.VERSION.SDK_INT >= 35 && lo6Var.h) {
            return true;
        }
        return false;
    }

    @Override
    public final ArrayList W(np4 np4Var, boolean z) {
        boolean z2 = this.O1;
        Context context = this.a1;
        List L0 = L0(context, np4Var, z, z2);
        HashMap hashMap = vo6.a;
        ArrayList arrayList = new ArrayList(L0);
        Collections.sort(arrayList, new j01(new qo6(context, np4Var, (byte) 0), (byte) 5));
        return arrayList;
    }

    public boolean W0(lo6 lo6Var) {
        if (!this.O1 && !J0(lo6Var.a)) {
            if (!lo6Var.f || oh8.b(this.a1)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void X0(ho6 ho6Var, int i) {
        Trace.beginSection("skipVideoBuffer");
        ho6Var.c(i);
        Trace.endSection();
        this.O0.f++;
    }

    public final void Y0(int i, int i2) {
        xa3 xa3Var = this.O0;
        xa3Var.h += i;
        int i3 = i + i2;
        xa3Var.g += i3;
        this.C1 += i3;
        int i4 = this.D1 + i3;
        this.D1 = i4;
        xa3Var.i = Math.max(i4, xa3Var.i);
        byte b = this.d1;
        if (b > 0 && this.C1 >= b) {
            Q0();
        }
    }

    @Override
    public final defpackage.eq Z(defpackage.lo6 r25, defpackage.np4 r26, android.media.MediaCrypto r27, float r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ap6.Z(lo6, np4, android.media.MediaCrypto, float):eq");
    }

    public final void Z0(long j) {
        xa3 xa3Var = this.O0;
        xa3Var.k += j;
        xa3Var.l++;
        this.I1 += j;
        this.J1++;
    }

    @Override
    public final void a0(ab3 ab3Var) {
        ByteBuffer byteBuffer = ab3Var.f;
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
                    ho6 ho6Var = this.c0;
                    ho6Var.getClass();
                    Bundle bundle = new Bundle();
                    bundle.putByteArray("hdr10-plus-info", bArr);
                    ho6Var.setParameters(bundle);
                }
            } else if (Build.VERSION.SDK_INT >= 37) {
                byte[] bArr2 = yl2.a;
                int remaining = byteBuffer.remaining();
                byte[] bArr3 = yl2.d;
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
                        ho6 ho6Var2 = this.c0;
                        ho6Var2.getClass();
                        ho6Var2.setParameters(bundle2);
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
                                            ho6 ho6Var = this.c0;
                                            if (ho6Var != null && Build.VERSION.SDK_INT >= 35) {
                                                Bundle bundle = new Bundle();
                                                bundle.putInt("importance", Math.max(0, -this.N1));
                                                ho6Var.setParameters(bundle);
                                                return;
                                            }
                                            return;
                                        case 17:
                                            Surface surface = this.v1;
                                            T0(null);
                                            obj.getClass();
                                            ((ap6) obj).d(1, surface);
                                            return;
                                        case 18:
                                            if (this.F1 != null) {
                                                z = true;
                                            } else {
                                                z = false;
                                            }
                                            xx9 xx9Var = (xx9) obj;
                                            this.F1 = xx9Var;
                                            if (xx9Var == null) {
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
                                lpa lpaVar = (lpa) obj;
                                if (lpaVar.a != 0 && lpaVar.b != 0) {
                                    this.x1 = lpaVar;
                                    hjc hjcVar = this.r1;
                                    if (hjcVar != null) {
                                        Surface surface2 = this.v1;
                                        surface2.getClass();
                                        hjcVar.c(surface2, lpaVar);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            obj.getClass();
                            List list = (List) obj;
                            if (list.equals(vhc.a)) {
                                hjc hjcVar2 = this.r1;
                                if (hjcVar2 != null && hjcVar2.v()) {
                                    this.r1.u();
                                    return;
                                }
                                return;
                            }
                            this.u1 = list;
                            hjc hjcVar3 = this.r1;
                            if (hjcVar3 != null) {
                                hjcVar3.p(list);
                                return;
                            }
                            return;
                        }
                        obj.getClass();
                        int intValue = ((Integer) obj).intValue();
                        this.A1 = intValue;
                        hjc hjcVar4 = this.r1;
                        if (hjcVar4 != null) {
                            hjcVar4.k(intValue);
                            return;
                        }
                        bic bicVar = this.f1.b;
                        if (bicVar.i != intValue) {
                            bicVar.i = intValue;
                            bicVar.c(true);
                            return;
                        }
                        return;
                    }
                    obj.getClass();
                    int intValue2 = ((Integer) obj).intValue();
                    this.z1 = intValue2;
                    ho6 ho6Var2 = this.c0;
                    if (ho6Var2 != null) {
                        ho6Var2.j(intValue2);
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
            uhc uhcVar = (uhc) obj;
            this.R1 = uhcVar;
            hjc hjcVar5 = this.r1;
            if (hjcVar5 != null) {
                hjcVar5.t(uhcVar);
                return;
            }
            return;
        }
        T0(obj);
    }

    @Override
    public final boolean f0(np4 np4Var) {
        hjc hjcVar = this.r1;
        if (hjcVar != null && !hjcVar.v()) {
            try {
                return this.r1.n(np4Var);
            } catch (gjc e) {
                throw this.e(e, np4Var, false, 7000);
            }
        }
        return true;
    }

    @Override
    public final void g0(Exception exc) {
        rid.d("MediaCodecVideoRenderer", "Video codec error", exc);
        ufb ufbVar = this.c1;
        Handler handler = (Handler) ufbVar.b;
        if (handler != null) {
            handler.post(new mac(ufbVar, exc, (byte) 21));
        }
    }

    @Override
    public final void h0(long j, long j2, String str) {
        String str2;
        boolean z;
        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr;
        ufb ufbVar = this.c1;
        Handler handler = (Handler) ufbVar.b;
        if (handler != null) {
            str2 = str;
            handler.post(new n40(ufbVar, str2, j, j2, (byte) 17));
        } else {
            str2 = str;
        }
        this.n1 = J0(str2);
        lo6 lo6Var = this.j0;
        lo6Var.getClass();
        boolean z2 = false;
        if (Build.VERSION.SDK_INT >= 29 && "video/x-vnd.on2.vp9".equals(lo6Var.b)) {
            MediaCodecInfo.CodecCapabilities codecCapabilities = lo6Var.d;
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
            lo6 lo6Var2 = this.j0;
            lo6Var2.getClass();
            if (lo6Var2.b.equals("video/av01")) {
                z2 = true;
            }
        }
        this.o1 = z2;
        R0();
    }

    @Override
    public final void i() {
        hjc hjcVar = this.r1;
        if (hjcVar != null) {
            int i = this.t1;
            if (i != 0 && i != 1) {
                hjcVar.w();
                return;
            } else {
                this.t1 = 0;
                return;
            }
        }
        whc whcVar = this.f1;
        if (whcVar.e == 0) {
            whcVar.e = 1;
        }
    }

    @Override
    public final void i0(wl2 wl2Var) {
        ufb ufbVar = this.c1;
        Handler handler = (Handler) ufbVar.b;
        if (handler != null) {
            handler.post(new mac(ufbVar, wl2Var, (byte) 19));
        }
    }

    @Override
    public final void j0(String str) {
        ufb ufbVar = this.c1;
        Handler handler = (Handler) ufbVar.b;
        if (handler != null) {
            handler.post(new mac(ufbVar, str, (byte) 22));
        }
    }

    @Override
    public final eb3 k0(pk4 pk4Var) {
        eb3 k0 = super.k0(pk4Var);
        this.q1 = false;
        np4 np4Var = (np4) pk4Var.c;
        np4Var.getClass();
        ufb ufbVar = this.c1;
        Handler handler = (Handler) ufbVar.b;
        if (handler != null) {
            handler.post(new c9c(ufbVar, np4Var, k0, (byte) 9));
        }
        xhc xhcVar = this.k1;
        if (xhcVar != null) {
            xhcVar.b();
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
        ho6 ho6Var = this.c0;
        if (ho6Var != null) {
            ho6Var.j(this.z1);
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
        this.L1 = new ijc(f, i, integer);
        hjc hjcVar = this.r1;
        if (hjcVar != null && this.T1) {
            if (i > 0 && integer > 0) {
                mp4 a = np4Var.a();
                a.z = i;
                a.A = integer;
                a.H = f;
                np4 np4Var2 = new np4(a);
                int i4 = this.t1;
                List list = this.u1;
                if (list == null) {
                    iq5 iq5Var = kq5.b;
                    list = bc9.e;
                }
                hjcVar.h(np4Var2, this.P0.b, i4, list);
                this.t1 = 2;
            } else {
                return;
            }
        } else {
            float f2 = np4Var.F;
            dl4 dl4Var = this.h1;
            dl4Var.f = f2;
            dl4Var.a.c();
            dl4Var.b.c();
            dl4Var.c = false;
            dl4Var.d = -9223372036854775807L;
            dl4Var.e = 0;
            dl4Var.c();
        }
        this.T1 = false;
    }

    @Override
    public final boolean n() {
        if (this.K0) {
            hjc hjcVar = this.r1;
            if (hjcVar == null || hjcVar.a()) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ap6.o():boolean");
    }

    @Override
    public final void o0() {
        hjc hjcVar = this.r1;
        if (hjcVar != null) {
            hjcVar.j();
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
    public final void p0(ab3 ab3Var) {
        ByteBuffer byteBuffer;
        int i;
        int i2;
        ByteBuffer byteBuffer2;
        boolean z;
        in2 in2Var;
        lo6 lo6Var = this.j0;
        lo6Var.getClass();
        String str = lo6Var.b;
        if (str.equals("video/av01") && (byteBuffer2 = ab3Var.c) != null) {
            np4 np4Var = this.d0;
            if (np4Var != null && (in2Var = np4Var.L) != null && in2Var.e > 8) {
                z = true;
            } else {
                z = false;
            }
            if (this.q1 && !byteBuffer2.isReadOnly()) {
                pz0.b(byteBuffer2, false);
            } else if (z && this.o1 && !byteBuffer2.isReadOnly()) {
                pz0.b(byteBuffer2, true);
            }
            si2 si2Var = this.i1;
            if (si2Var != null && ab3Var.isKeyFrame()) {
                int position = byteBuffer2.position();
                int limit = byteBuffer2.limit();
                byteBuffer2.limit(Math.min(limit, position + 500));
                ByteBuffer byteBuffer3 = (ByteBuffer) si2Var.b;
                byteBuffer3.clear();
                byteBuffer3.put(byteBuffer2);
                byteBuffer3.flip();
                byteBuffer2.position(position);
                byteBuffer2.limit(limit);
            }
        } else if (str.equals("video/hevc") && (byteBuffer = ab3Var.c) != null && this.q1 && !byteBuffer.isReadOnly()) {
            ByteBuffer byteBuffer4 = ab3Var.c;
            int position2 = byteBuffer4.position();
            int limit2 = byteBuffer4.limit();
            if (limit2 - position2 >= 4) {
                while (position2 < limit2) {
                    int a = rre.a(byteBuffer4, position2, limit2);
                    if (a == limit2 || (i = a + 3) >= limit2 || ((i2 = (byteBuffer4.get(i) & 126) >> 1) >= 0 && i2 <= 31)) {
                        break;
                    }
                    if (i2 == 39) {
                        int i3 = a + 5;
                        i = rre.a(byteBuffer4, i3, limit2);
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
        int U = U(ab3Var);
        if ((Build.VERSION.SDK_INT < 34 || (U & 32) == 0) && !this.O1) {
            this.E1++;
        }
    }

    @Override
    public final void q() {
        ufb ufbVar = this.c1;
        this.M1 = null;
        R0();
        this.y1 = false;
        this.Q1 = null;
        this.H1 = B0();
        try {
            super.q();
        } finally {
            ufbVar.j(this.O0);
            ufbVar.r(ijc.d);
        }
    }

    @Override
    public final void r(boolean z, boolean z2) {
        boolean z3;
        hjc hjcVar;
        this.O0 = new Object();
        id9 id9Var = this.d;
        id9Var.getClass();
        boolean z4 = id9Var.b;
        if (z4 && this.P1 == 0) {
            z3 = false;
        } else {
            z3 = true;
        }
        kze.p(z3);
        if (this.O1 != z4) {
            this.O1 = z4;
            t0();
        }
        xa3 xa3Var = this.O0;
        ufb ufbVar = this.c1;
        Handler handler = (Handler) ufbVar.b;
        if (handler != null) {
            handler.post(new wic(ufbVar, xa3Var, (byte) 0));
        }
        boolean z5 = this.s1;
        whc whcVar = this.f1;
        if (!z5) {
            if (this.u1 != null && this.r1 == null) {
                yn3 yn3Var = new yn3(this.a1, whcVar);
                yn3Var.a = true;
                long j = this.j1;
                long j2 = -9223372036854775807L;
                if (j != -9223372036854775807L) {
                    j2 = -j;
                }
                yn3Var.c = j2;
                vjb vjbVar = this.h;
                vjbVar.getClass();
                yn3Var.g = vjbVar;
                kze.p(!yn3Var.b);
                if (((gi8) yn3Var.f) == null) {
                    yn3Var.f = new gi8();
                }
                ii8 ii8Var = new ii8(yn3Var);
                yn3Var.b = true;
                if (1 >= ii8Var.p) {
                    ii8Var.p = 1;
                }
                SparseArray sparseArray = ii8Var.c;
                if (sparseArray.indexOfKey(0) >= 0) {
                    hjcVar = (hjc) sparseArray.get(0);
                } else {
                    ei8 ei8Var = new ei8(ii8Var, ii8Var.a);
                    ii8Var.g.add(ei8Var);
                    sparseArray.put(0, ei8Var);
                    hjcVar = ei8Var;
                }
                this.r1 = hjcVar;
            }
            this.s1 = true;
        }
        hjc hjcVar2 = this.r1;
        if (hjcVar2 != null) {
            hjcVar2.g(new ci4(this, (byte) 15));
            uhc uhcVar = this.R1;
            if (uhcVar != null) {
                this.r1.t(uhcVar);
            }
            if (this.v1 != null && !this.x1.equals(lpa.c)) {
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
        vjb vjbVar2 = this.h;
        vjbVar2.getClass();
        whcVar.k = vjbVar2;
        whcVar.e(!z2 ? 1 : 0);
    }

    @Override
    public final boolean r0(long j, long j2, ho6 ho6Var, ByteBuffer byteBuffer, int i, int i2, int i3, long j3, boolean z, boolean z2, np4 np4Var) {
        boolean z3;
        dl4 dl4Var;
        ho6Var.getClass();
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
            dl4Var = this.h1;
            if (l == null || l.longValue() >= j3) {
                break;
            }
            priorityQueue.poll();
            dl4Var.b(1000 * l.longValue());
            if (l.longValue() >= this.x && !z3) {
                i4++;
            } else {
                i5++;
            }
        }
        Y0(i4, 0);
        this.O0.d += i5;
        dl4Var.b(j3 * 1000);
        hjc hjcVar = this.r1;
        if (hjcVar != null) {
            if (z && !z2) {
                X0(ho6Var, i);
                return true;
            }
            return hjcVar.m(j3, new xo6(this, ho6Var, i, j4));
        }
        int a = this.f1.a(j3, j, j2, this.P0.b, z, z2, dl4Var.a(), dl4Var.h, this.g1);
        rz0 rz0Var = this.g1;
        xhc xhcVar = this.k1;
        if (xhcVar != null && a != 5 && a != 4) {
            xhcVar.a(j3, rz0Var.a);
        }
        if (a != 0) {
            if (a != 1) {
                if (a != 2) {
                    if (a != 3) {
                        if (a != 4 && a != 5) {
                            okb.g(String.valueOf(a));
                            return false;
                        }
                        return false;
                    }
                    X0(ho6Var, i);
                    Z0(rz0Var.a);
                    return true;
                }
                Trace.beginSection("dropVideoBuffer");
                ho6Var.c(i);
                Trace.endSection();
                Y0(0, 1);
                Z0(rz0Var.a);
                return true;
            }
            long j5 = rz0Var.b;
            long j6 = rz0Var.a;
            if (j5 == this.K1) {
                X0(ho6Var, i);
            } else {
                uhc uhcVar = this.R1;
                if (uhcVar != null) {
                    uhcVar.b(j4, j5, np4Var, this.e0);
                }
                S0(ho6Var, i, j5);
            }
            Z0(j6);
            this.K1 = j5;
            return true;
        }
        this.h.getClass();
        long nanoTime = System.nanoTime();
        uhc uhcVar2 = this.R1;
        if (uhcVar2 != null) {
            uhcVar2.b(j4, nanoTime, np4Var, this.e0);
        }
        S0(ho6Var, i, nanoTime);
        Z0(rz0Var.a);
        return true;
    }

    @Override
    public final void s(long j, boolean z, boolean z2) {
        hjc hjcVar = this.r1;
        if (hjcVar != null && !z) {
            hjcVar.o(true);
        }
        if (z2) {
            this.G1 = j;
        }
        super.s(j, z, z2);
        hjc hjcVar2 = this.r1;
        whc whcVar = this.f1;
        if (hjcVar2 == null) {
            whcVar.b.b();
            whcVar.f = -9223372036854775807L;
            whcVar.e = Math.min(whcVar.e, 1);
            whcVar.h = -9223372036854775807L;
            whcVar.m = false;
        }
        xhc xhcVar = this.k1;
        if (xhcVar != null) {
            xhcVar.b();
        }
        if (z) {
            hjc hjcVar3 = this.r1;
            if (hjcVar3 != null) {
                hjcVar3.r(false);
            } else {
                whcVar.c(false);
            }
        }
        R0();
        this.D1 = 0;
    }

    @Override
    public final void t() {
        hjc hjcVar = this.r1;
        if (hjcVar != null && this.b1) {
            hjcVar.release();
        }
    }

    @Override
    public final void u0() {
        hjc hjcVar = this.r1;
        if (hjcVar != null) {
            hjcVar.j();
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
            ht2.C(this.X, null);
            this.X = null;
        } finally {
            this.s1 = false;
            this.S1 = -9223372036854775807L;
            this.q1 = false;
            oh8 oh8Var = this.w1;
            if (oh8Var != null) {
                oh8Var.release();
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
        hjc hjcVar = this.r1;
        if (hjcVar != null) {
            hjcVar.f();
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
        si2 si2Var = this.i1;
        if (si2Var != null) {
            si2Var.c = null;
            ByteBuffer byteBuffer = (ByteBuffer) si2Var.b;
            byteBuffer.position(byteBuffer.limit());
        }
    }

    @Override
    public final void x() {
        Q0();
        int i = this.J1;
        if (i != 0) {
            long j = this.I1;
            ufb ufbVar = this.c1;
            Handler handler = (Handler) ufbVar.b;
            if (handler != null) {
                handler.post(new vic(ufbVar, j, i));
            }
            this.I1 = 0L;
            this.J1 = 0;
        }
        hjc hjcVar = this.r1;
        if (hjcVar != null) {
            hjcVar.e();
        } else {
            whc whcVar = this.f1;
            whcVar.d = false;
            whcVar.h = -9223372036854775807L;
            bic bicVar = whcVar.b;
            bicVar.d = false;
            yhc yhcVar = bicVar.c;
            if (yhcVar != null) {
                yhcVar.b();
            }
            bicVar.a();
        }
        xhc xhcVar = this.k1;
        if (xhcVar != null) {
            xhcVar.b();
        }
    }

    @Override
    public final void y(np4[] np4VarArr, long j, long j2, s17 s17Var) {
        super.y(np4VarArr, j, j2, s17Var);
        xhc xhcVar = this.k1;
        if (xhcVar != null) {
            xhcVar.b();
        }
    }
}
