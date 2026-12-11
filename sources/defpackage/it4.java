package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.media.session.MediaController;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcel;
import android.os.RemoteException;
import android.support.v4.media.session.MediaSessionCompat$Token;
import android.support.v4.media.session.a;
import android.support.v4.media.session.c;
import android.util.Log;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.regex.Pattern;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.SerializedData;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class it4 implements ii9, u49, n0c, q45, yj0, m89, t49, il0 {
    public final byte a;
    public Object b;
    public Object c;

    public it4(ArrayList arrayList, ArrayList arrayList2) {
        this.a = (byte) 2;
        int size = arrayList.size();
        this.b = new int[size];
        this.c = new float[size];
        for (int i = 0; i < size; i++) {
            ((int[]) this.b)[i] = ((Integer) arrayList.get(i)).intValue();
            ((float[]) this.c)[i] = ((Float) arrayList2.get(i)).floatValue();
        }
    }

    public static it4 z(int i, boolean z, byte[] bArr, byte[] bArr2) {
        int i2;
        byte[] byteArray;
        it4 it4Var = new it4((byte) 9, false);
        if (bArr != null && bArr.length != 0) {
            if (z) {
                i2 = 8;
            } else {
                i2 = 0;
            }
            if (i != 1) {
                if (i != 2) {
                    return it4Var;
                }
                SerializedData serializedData = new SerializedData();
                serializedData.writeBytes(bArr2, 0, 16);
                serializedData.writeBytes(bArr, i2, 36);
                byte[] byteArray2 = serializedData.toByteArray();
                Pattern pattern = Utilities.a;
                byte[] o = Utilities.o(byteArray2.length, byteArray2);
                serializedData.cleanup();
                SerializedData serializedData2 = new SerializedData();
                serializedData2.writeBytes(bArr, i2 + 40, 36);
                serializedData2.writeBytes(bArr2, 0, 16);
                byte[] o2 = Utilities.o(byteArray.length, serializedData2.toByteArray());
                serializedData2.cleanup();
                SerializedData serializedData3 = new SerializedData();
                serializedData3.writeBytes(o, 0, 8);
                serializedData3.writeBytes(o2, 8, 16);
                serializedData3.writeBytes(o, 24, 8);
                it4Var.b = serializedData3.toByteArray();
                serializedData3.cleanup();
                SerializedData serializedData4 = new SerializedData();
                serializedData4.writeBytes(o2, 0, 8);
                serializedData4.writeBytes(o, 8, 16);
                serializedData4.writeBytes(o2, 24, 8);
                it4Var.c = serializedData4.toByteArray();
                serializedData4.cleanup();
                return it4Var;
            }
            SerializedData serializedData5 = new SerializedData();
            serializedData5.writeBytes(bArr2);
            serializedData5.writeBytes(bArr, i2, 32);
            byte[] n = Utilities.n(serializedData5.toByteArray());
            serializedData5.cleanup();
            SerializedData serializedData6 = new SerializedData();
            serializedData6.writeBytes(bArr, i2 + 32, 16);
            serializedData6.writeBytes(bArr2);
            serializedData6.writeBytes(bArr, i2 + 48, 16);
            byte[] n2 = Utilities.n(serializedData6.toByteArray());
            serializedData6.cleanup();
            SerializedData serializedData7 = new SerializedData();
            serializedData7.writeBytes(bArr, i2 + 64, 32);
            serializedData7.writeBytes(bArr2);
            byte[] n3 = Utilities.n(serializedData7.toByteArray());
            serializedData7.cleanup();
            SerializedData serializedData8 = new SerializedData();
            serializedData8.writeBytes(bArr2);
            serializedData8.writeBytes(bArr, i2 + 96, 32);
            byte[] n4 = Utilities.n(serializedData8.toByteArray());
            serializedData8.cleanup();
            SerializedData serializedData9 = new SerializedData();
            serializedData9.writeBytes(n, 0, 8);
            serializedData9.writeBytes(n2, 8, 12);
            serializedData9.writeBytes(n3, 4, 12);
            it4Var.b = serializedData9.toByteArray();
            serializedData9.cleanup();
            SerializedData serializedData10 = new SerializedData();
            serializedData10.writeBytes(n, 8, 12);
            serializedData10.writeBytes(n2, 0, 8);
            serializedData10.writeBytes(n3, 16, 4);
            serializedData10.writeBytes(n4, 0, 8);
            it4Var.c = serializedData10.toByteArray();
            serializedData10.cleanup();
            return it4Var;
        }
        it4Var.c = null;
        it4Var.b = null;
        return it4Var;
    }

    @Override
    public final boolean A() {
        boolean z;
        vj8 vj8Var = (vj8) this.c;
        if (vj8Var.s0 == null) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            vj8Var.n0(null, true);
        }
        return z;
    }

    public final synchronized Map C() {
        Map map;
        map = (Map) this.c;
        if (map == null) {
            map = DesugarCollections.unmodifiableMap(new HashMap((HashMap) this.b));
            this.c = map;
        }
        return map;
    }

    public final ju6 D() {
        MediaController.TransportControls transportControls = ((a) this.b).a.getTransportControls();
        int i = Build.VERSION.SDK_INT;
        if (i >= 29) {
            return new c(transportControls);
        }
        if (i >= 24) {
            return new c(transportControls);
        }
        return new c(transportControls);
    }

    public final boolean E(Long l) {
        boolean z;
        synchronized (((HashMap) this.c)) {
            lg9 lg9Var = (lg9) ((HashMap) this.c).get(l);
            if (lg9Var != null && !lg9Var.isEmpty()) {
                z = true;
            } else {
                z = false;
            }
        }
        return z;
    }

    @Override
    public final pd6 F(uy6 uy6Var) {
        pd6 F = ((pd) this.b).F(uy6Var);
        if (F == null) {
            return null;
        }
        return e4.o(F, new lu4(this, (byte) 2));
    }

    public final void G(String str, String str2) {
        boolean equals = "PHONE_VERIFICATION_NEEDED".equals(str);
        m88 m88Var = ((x78) this.c).a;
        if (equals) {
            m88Var.S1(true, str2, (w48) this.b, this, m88Var.C1);
        } else {
            m88Var.R1(true, false);
        }
    }

    public final void H(boolean z, boolean z2, float f) {
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) this.b;
        ud8 ud8Var = (ud8) this.c;
        ukb ukbVar = ud8Var.e;
        ukb.B1 = f;
        tkb tkbVar = ukbVar.A0;
        if (tkbVar != null) {
            tkbVar.setSpeed(f);
        }
        zd8 zd8Var = ud8Var.x;
        int i = zd8.E3;
        zd8Var.a1(z);
        if (z2 && actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack() != null) {
            actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().b(true);
        }
    }

    public final void I(int i) {
        a11[] a11VarArr = (a11[]) this.b;
        a11 a11Var = a11VarArr[i];
        Integer num = (Integer) a11Var.e;
        if (num != null) {
            int i2 = i << 1;
            g(a11VarArr[i2], num.intValue());
            g(a11VarArr[i2 + 1], ((Integer) a11Var.e).intValue());
            a11Var.e = null;
        }
    }

    public final long J(int i, int i2) {
        long[] jArr = (long[]) this.c;
        if (jArr.length < 30) {
            if (i < 0) {
                i = 0;
            }
            if (i2 > jArr.length - 1) {
                i2 = jArr.length - 1;
            }
            long j = Long.MIN_VALUE;
            while (i <= i2) {
                long j2 = jArr[i];
                if (j2 > j) {
                    j = j2;
                }
                i++;
            }
            return j;
        }
        return M(1, i, i2);
    }

    @Override
    public final void K() {
        vj8 vj8Var = (vj8) this.c;
        vj8Var.f0.a.j();
        vj8Var.L0.setViewHidden(false);
    }

    @Override
    public final void L() {
        vj8 vj8Var = (vj8) this.c;
        if (vj8Var.s0 != null) {
            vj8Var.n0(null, true);
        }
        vj8Var.L0.setViewHidden(true);
    }

    public final long M(int i, int i2, int i3) {
        a11 a11Var = ((a11[]) this.b)[i];
        Integer num = (Integer) a11Var.e;
        if (num != null) {
            int i4 = a11Var.c;
            int i5 = a11Var.d;
            if (i2 >= i4 && i3 <= i5) {
                return num.intValue();
            }
        }
        int i6 = a11Var.c;
        int i7 = a11Var.d;
        if (i6 >= i2 && i7 <= i3) {
            return a11Var.a;
        }
        if ((i2 <= i6 && i3 >= i6) || (i2 >= i6 && i2 <= i7)) {
            I(i);
            int i8 = i << 1;
            return Math.max(M(i8, i2, i3), M(i8 + 1, i2, i3));
        }
        return 0L;
    }

    public final long N(int i, int i2) {
        long[] jArr = (long[]) this.c;
        if (jArr.length < 30) {
            if (i < 0) {
                i = 0;
            }
            if (i2 > jArr.length - 1) {
                i2 = jArr.length - 1;
            }
            long j = Long.MAX_VALUE;
            while (i <= i2) {
                long j2 = jArr[i];
                if (j2 < j) {
                    j = j2;
                }
                i++;
            }
            return j;
        }
        return Q(1, i, i2);
    }

    @Override
    public final pd6 O(byte[] bArr) {
        return e4.o(((pd) this.b).O(bArr), new lu4(this, (byte) 2));
    }

    @Override
    public final void P(float f, float f2, float f3, float f4, Canvas canvas) {
        float f5;
        q09 q09Var = (q09) this.c;
        if (q09Var.l != null) {
            f5 = q09Var.o;
        } else {
            f5 = 0.0f;
        }
        int i = (f5 > 1.0f ? 1 : (f5 == 1.0f ? 0 : -1));
        if (i < 0) {
            ((o09) this.b).P(f, f2, f3, f4, canvas);
        }
        if (f5 > 0.0f) {
            if (i < 0) {
                canvas.saveLayerAlpha(f, f2, f3, f4, (int) (f5 * 255.0f));
            }
            q09Var.l.P(f, f2, f3, f4, canvas);
            if (i < 0) {
                canvas.restore();
            }
        }
    }

    public final long Q(int i, int i2, int i3) {
        a11 a11Var = ((a11[]) this.b)[i];
        Integer num = (Integer) a11Var.e;
        if (num != null) {
            int i4 = a11Var.c;
            int i5 = a11Var.d;
            if (i2 >= i4 && i3 <= i5) {
                return num.intValue();
            }
        }
        int i6 = a11Var.c;
        int i7 = a11Var.d;
        if (i6 >= i2 && i7 <= i3) {
            return a11Var.b;
        }
        if ((i2 <= i6 && i3 >= i6) || (i2 >= i6 && i2 <= i7)) {
            I(i);
            int i8 = i << 1;
            return Math.min(Q(i8, i2, i3), Q(i8 + 1, i2, i3));
        }
        return 2147483647L;
    }

    public final void R(f07 f07Var) {
        if (f07Var != null) {
            if (!((Set) this.c).add(f07Var)) {
                Log.w("MediaControllerCompat", "the callback has already been registered");
                return;
            }
            Handler handler = new Handler();
            f07Var.f(handler);
            a aVar = (a) this.b;
            aVar.a.registerCallback(f07Var.a, handler);
            synchronized (aVar.b) {
                if (aVar.e.a() != null) {
                    eu6 eu6Var = new eu6(f07Var);
                    aVar.d.put(f07Var, eu6Var);
                    f07Var.c = eu6Var;
                    try {
                        aVar.e.a().F(eu6Var);
                        f07Var.e(13, null, null);
                    } catch (RemoteException e) {
                        Log.e("MediaControllerCompat", "Dead object in registerCallback.", e);
                    }
                } else {
                    f07Var.c = null;
                    aVar.c.add(f07Var);
                }
            }
            return;
        }
        ih6.i("callback must not be null");
    }

    public final void S(int i) {
        try {
            pje pjeVar = (pje) this.b;
            Parcel R = pjeVar.R();
            R.writeInt(i);
            pjeVar.V(R, 16);
        } catch (RemoteException e) {
            t8d.j(e);
        }
    }

    public final void T(f07 f07Var) {
        if (f07Var != null) {
            if (!((Set) this.c).remove(f07Var)) {
                Log.w("MediaControllerCompat", "the callback has never been registered");
                return;
            }
            try {
                ((a) this.b).b(f07Var);
                return;
            } finally {
                f07Var.f(null);
            }
        }
        ih6.i("callback must not be null");
    }

    @Override
    public final void W(boolean z, float f) {
        ok8 ok8Var = (ok8) this.b;
        bl8 bl8Var = (bl8) this.c;
        tnc tncVar = bl8Var.d;
        if (tncVar != null) {
            long U = tncVar.U();
            float max = 2.8f / ((float) Math.max(60L, U));
            long j = (((f / (1.0f - max)) * max) + f) * ((float) U);
            bl8Var.e = j;
            bl8Var.d.p0(j, !z);
            if (!z) {
                am.r(ok8Var);
                am.g3(ok8Var, 120L);
            }
        }
    }

    @Override
    public final void a(l89 l89Var, int i) {
        int[] iArr = (int[]) this.c;
        try {
            l89Var.read((byte[]) this.b, iArr[0], i);
            iArr[0] = iArr[0] + i;
        } finally {
            l89Var.close();
        }
    }

    @Override
    public final xj0 b(kd3 kd3Var, long j) {
        long j2 = kd3Var.d;
        int min = (int) Math.min(20000L, kd3Var.c - j2);
        o58 o58Var = (o58) this.c;
        o58Var.K(min);
        kd3Var.d(o58Var.a, 0, min, false);
        int i = -1;
        int i2 = -1;
        long j3 = -9223372036854775807L;
        while (o58Var.a() >= 4) {
            if (kn4.b(o58Var.b, o58Var.a) != 442) {
                o58Var.O(1);
            } else {
                o58Var.O(4);
                long c = q59.c(o58Var);
                if (c != -9223372036854775807L) {
                    long b = ((d1c) this.b).b(c);
                    if (b > j) {
                        if (j3 == -9223372036854775807L) {
                            return new xj0(b, -1, j2);
                        }
                        return new xj0(-9223372036854775807L, 0, j2 + i2);
                    }
                    int i3 = ((b + 100000) > j ? 1 : ((b + 100000) == j ? 0 : -1));
                    int i4 = o58Var.b;
                    if (i3 > 0) {
                        return new xj0(-9223372036854775807L, 0, j2 + i4);
                    }
                    i2 = i4;
                    j3 = b;
                }
                int i5 = o58Var.c;
                if (o58Var.a() < 10) {
                    o58Var.N(i5);
                } else {
                    o58Var.O(9);
                    int A = o58Var.A() & 7;
                    if (o58Var.a() < A) {
                        o58Var.N(i5);
                    } else {
                        o58Var.O(A);
                        if (o58Var.a() < 4) {
                            o58Var.N(i5);
                        } else {
                            if (kn4.b(o58Var.b, o58Var.a) == 443) {
                                o58Var.O(4);
                                int H = o58Var.H();
                                if (o58Var.a() < H) {
                                    o58Var.N(i5);
                                } else {
                                    o58Var.O(H);
                                }
                            }
                            while (true) {
                                if (o58Var.a() < 4) {
                                    break;
                                }
                                int b2 = kn4.b(o58Var.b, o58Var.a);
                                if (b2 == 442 || b2 == 441 || (b2 >>> 8) != 1) {
                                    break;
                                }
                                o58Var.O(4);
                                if (o58Var.a() < 2) {
                                    o58Var.N(i5);
                                    break;
                                }
                                o58Var.N(Math.min(o58Var.c, o58Var.b + o58Var.H()));
                            }
                        }
                    }
                }
                i = o58Var.b;
            }
        }
        if (j3 != -9223372036854775807L) {
            return new xj0(j3, -2, j2 + i);
        }
        return xj0.d;
    }

    @Override
    public final void c() {
        byte[] bArr = nkc.b;
        ((o58) this.c).L(bArr.length, bArr);
    }

    public final void d(Object obj, String str) {
        int length = str.length();
        String valueOf = String.valueOf(obj);
        ((ArrayList) this.b).add(xz6.o(str, "=", valueOf, new StringBuilder(length + 1 + valueOf.length())));
    }

    public final void f(int i, int i2, int i3) {
        a11[] a11VarArr = (a11[]) this.b;
        ?? obj = new Object();
        obj.e = null;
        a11VarArr[i] = obj;
        obj.c = i2;
        obj.d = (i2 + i3) - 1;
        if (i3 == 1) {
            long j = ((long[]) this.c)[i2];
            obj.a = j;
            obj.b = j;
            return;
        }
        int i4 = i << 1;
        int i5 = i3 / 2;
        f(i4, i2, i5);
        int i6 = i4 + 1;
        f(i6, i2 + i5, i3 - i5);
        a11 a11Var = a11VarArr[i];
        a11 a11Var2 = a11VarArr[i4];
        a11Var2.getClass();
        a11 a11Var3 = a11VarArr[i6];
        a11Var3.getClass();
        a11Var.getClass();
        a11Var.a = Math.max(a11Var2.a, a11Var3.a);
        a11VarArr[i].b = Math.min(a11VarArr[i4].b, a11VarArr[i6].b);
    }

    public final void g(a11 a11Var, int i) {
        a11Var.e = Integer.valueOf(i);
        int i2 = a11Var.c;
        long j = i;
        a11Var.a = j;
        a11Var.b = j;
        ((long[]) this.c)[i2] = j;
    }

    @Override
    public final Object mo8get() {
        switch (this.a) {
            case 10:
                return new ll7((Context) ((w64) this.b).b, (x27) ((h43) this.c).mo8get());
            case 24:
                return new wh9((qs) ((t49) this.b).mo8get(), (qz2) ((u9) this.c).a);
            case 26:
                ?? obj = new Object();
                wff wffVar = new wff((byte) 28);
                v1a v1aVar = (v1a) ((uj9) this.b).mo8get();
                return new rz9(obj, wffVar, ab0.f, v1aVar, (u49) this.c);
            default:
                return new uia((tja) ((t49) this.b).mo8get(), (tja) ((t49) this.c).mo8get());
        }
    }

    public final void h(os4 os4Var, boolean z) {
        os4 os4Var2 = ((st4) this.b).y;
        if (os4Var2 != null) {
            os4Var2.p().o.h(os4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            odc.d();
        }
    }

    public final void i(os4 os4Var, boolean z) {
        st4 st4Var = (st4) this.b;
        Context context = st4Var.w.b;
        os4 os4Var2 = st4Var.y;
        if (os4Var2 != null) {
            os4Var2.p().o.i(os4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            odc.d();
        }
    }

    public final void j(os4 os4Var, boolean z) {
        os4 os4Var2 = ((st4) this.b).y;
        if (os4Var2 != null) {
            os4Var2.p().o.j(os4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            odc.d();
        }
    }

    public final void k(os4 os4Var, boolean z) {
        os4 os4Var2 = ((st4) this.b).y;
        if (os4Var2 != null) {
            os4Var2.p().o.k(os4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            odc.d();
        }
    }

    public final void l(os4 os4Var, boolean z) {
        os4 os4Var2 = ((st4) this.b).y;
        if (os4Var2 != null) {
            os4Var2.p().o.l(os4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            odc.d();
        }
    }

    public final void m(os4 os4Var, boolean z) {
        os4 os4Var2 = ((st4) this.b).y;
        if (os4Var2 != null) {
            os4Var2.p().o.m(os4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            odc.d();
        }
    }

    public final void n(os4 os4Var, boolean z) {
        st4 st4Var = (st4) this.b;
        Context context = st4Var.w.b;
        os4 os4Var2 = st4Var.y;
        if (os4Var2 != null) {
            os4Var2.p().o.n(os4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            odc.d();
        }
    }

    public final void o(os4 os4Var, boolean z) {
        os4 os4Var2 = ((st4) this.b).y;
        if (os4Var2 != null) {
            os4Var2.p().o.o(os4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            odc.d();
        }
    }

    public final void p(os4 os4Var, boolean z) {
        os4 os4Var2 = ((st4) this.b).y;
        if (os4Var2 != null) {
            os4Var2.p().o.p(os4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            odc.d();
        }
    }

    public final void q(os4 os4Var, Bundle bundle, boolean z) {
        os4 os4Var2 = ((st4) this.b).y;
        if (os4Var2 != null) {
            os4Var2.p().o.q(os4Var, bundle, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            odc.d();
        }
    }

    public final void r(os4 os4Var, boolean z) {
        os4 os4Var2 = ((st4) this.b).y;
        if (os4Var2 != null) {
            os4Var2.p().o.r(os4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            odc.d();
        }
    }

    @Override
    public final void t() {
        ((kh8) this.b).run();
    }

    public final String toString() {
        switch (this.a) {
            case 13:
                StringBuilder sb = new StringBuilder(100);
                sb.append(this.c.getClass().getSimpleName());
                sb.append('{');
                ArrayList arrayList = (ArrayList) this.b;
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    sb.append((String) arrayList.get(i));
                    if (i < size - 1) {
                        sb.append(", ");
                    }
                }
                sb.append('}');
                return sb.toString();
            default:
                return super.toString();
        }
    }

    @Override
    public final void u() {
        vb vbVar = ((vj8) this.c).x0;
        if (vbVar != null) {
            vbVar.invalidate();
        }
    }

    @Override
    public final void v() {
        vj8 vj8Var = (vj8) this.c;
        if (vj8Var.K0) {
            vj8Var.K0 = false;
            return;
        }
        vj8Var.T0.b(1);
        vj8Var.s((e21) e21.a.get(0));
    }

    public final void w(os4 os4Var, boolean z) {
        os4 os4Var2 = ((st4) this.b).y;
        if (os4Var2 != null) {
            os4Var2.p().o.w(os4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            odc.d();
        }
    }

    public final void y(os4 os4Var, boolean z) {
        os4 os4Var2 = ((st4) this.b).y;
        if (os4Var2 != null) {
            os4Var2.p().o.y(os4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            odc.d();
        }
    }

    @Override
    public final void S1() {
    }

    @Override
    public final void U() {
    }

    @Override
    public final void H0(float f) {
    }

    @Override
    public final void P1(float f) {
    }

    @Override
    public final void Z0(long j) {
    }

    @Override
    public final void Z1(float f) {
    }

    @Override
    public final void c1(boolean z) {
    }

    @Override
    public final void e(int i) {
    }

    @Override
    public final void g2(long j) {
    }

    @Override
    public final void l0(float f) {
    }

    @Override
    public final void l1(float f) {
    }

    @Override
    public final void s(float f) {
    }

    @Override
    public final void s1(float f) {
    }

    @Override
    public final void t0(boolean z) {
    }

    @Override
    public final void x(float f) {
    }

    @Override
    public final void B(long j, boolean z) {
    }

    @Override
    public final void B0(float f, int i) {
    }

    @Override
    public final void O1(float f, int i) {
    }

    @Override
    public final void b2(int i, long j) {
    }

    @Override
    public final void i1(float f, int i) {
    }

    public it4(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public it4(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public it4(Object obj) {
        this.a = (byte) 13;
        this.c = obj;
        this.b = new ArrayList();
    }

    public it4(pje pjeVar) {
        this.a = (byte) 1;
        f5f.h(pjeVar);
        this.b = pjeVar;
    }

    public it4(long[] jArr) {
        this.a = (byte) 27;
        this.c = jArr;
        if (jArr.length >= 30) {
            this.b = new a11[(int) (Math.pow(2.0d, Math.floor((Math.log(jArr.length) / 0.6931471805599453d) + 1.0d)) * 2.0d)];
            f(1, 0, jArr.length);
        }
    }

    public it4(st4 st4Var) {
        this.a = (byte) 0;
        this.b = st4Var;
        this.c = new CopyOnWriteArrayList();
    }

    public it4(ExecutorService executorService) {
        this.a = (byte) 25;
        this.c = new aua(0);
        this.b = executorService;
    }

    public it4(d1c d1cVar) {
        this.a = (byte) 20;
        this.b = d1cVar;
        this.c = new o58();
    }

    public it4(a38 a38Var) {
        this.a = (byte) 14;
        this.b = a38Var;
    }

    public it4(bl8 bl8Var) {
        this.a = (byte) 17;
        this.c = bl8Var;
        this.b = new ok8(this, (byte) 3);
    }

    public it4(byte b) {
        this.a = b;
        switch (b) {
            case 23:
                this.c = new HashMap();
                return;
            default:
                this.b = new HashMap();
                return;
        }
    }

    public it4(byte b, boolean z) {
        this.a = b;
    }

    public it4(int i, int i2) {
        this.a = (byte) 2;
        this.b = new int[]{i, i2};
        this.c = new float[]{0.0f, 1.0f};
    }

    public it4(Context context, MediaSessionCompat$Token mediaSessionCompat$Token) {
        this.a = (byte) 7;
        if (mediaSessionCompat$Token != null) {
            this.c = DesugarCollections.synchronizedSet(new HashSet());
            if (Build.VERSION.SDK_INT >= 29) {
                this.b = new a(context, mediaSessionCompat$Token);
                return;
            } else {
                this.b = new a(context, mediaSessionCompat$Token);
                return;
            }
        }
        ih6.i("sessionToken must not be null");
        throw null;
    }

    public it4(int i, int i2, int i3) {
        this.a = (byte) 2;
        this.b = new int[]{i, i2, i3};
        this.c = new float[]{0.0f, 0.5f, 1.0f};
    }

    public it4(dh9 dh9Var, int[] iArr) {
        this.a = (byte) 12;
        this.b = bu5.q(dh9Var);
        this.c = iArr;
    }
}
