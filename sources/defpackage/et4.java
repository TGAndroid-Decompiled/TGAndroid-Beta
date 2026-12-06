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
public final class et4 implements oh9, u39, yzb, l35, sj0, p79, t39, cl0 {
    public final byte a;
    public Object b;
    public Object c;

    public et4(ArrayList arrayList, ArrayList arrayList2) {
        this.a = (byte) 2;
        int size = arrayList.size();
        this.b = new int[size];
        this.c = new float[size];
        for (int i = 0; i < size; i++) {
            ((int[]) this.b)[i] = ((Integer) arrayList.get(i)).intValue();
            ((float[]) this.c)[i] = ((Float) arrayList2.get(i)).floatValue();
        }
    }

    public static et4 A(int i, boolean z, byte[] bArr, byte[] bArr2) {
        int i2;
        byte[] byteArray;
        et4 et4Var = new et4((byte) 9, false);
        if (bArr != null && bArr.length != 0) {
            if (z) {
                i2 = 8;
            } else {
                i2 = 0;
            }
            if (i != 1) {
                if (i != 2) {
                    return et4Var;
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
                et4Var.b = serializedData3.toByteArray();
                serializedData3.cleanup();
                SerializedData serializedData4 = new SerializedData();
                serializedData4.writeBytes(o2, 0, 8);
                serializedData4.writeBytes(o, 8, 16);
                serializedData4.writeBytes(o2, 24, 8);
                et4Var.c = serializedData4.toByteArray();
                serializedData4.cleanup();
                return et4Var;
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
            et4Var.b = serializedData9.toByteArray();
            serializedData9.cleanup();
            SerializedData serializedData10 = new SerializedData();
            serializedData10.writeBytes(n, 8, 12);
            serializedData10.writeBytes(n2, 0, 8);
            serializedData10.writeBytes(n3, 16, 4);
            serializedData10.writeBytes(n4, 0, 8);
            et4Var.c = serializedData10.toByteArray();
            serializedData10.cleanup();
            return et4Var;
        }
        et4Var.c = null;
        et4Var.b = null;
        return et4Var;
    }

    @Override
    public final void B(float f, float f2, float f3, float f4, Canvas canvas) {
        float f5;
        sz8 sz8Var = (sz8) this.c;
        if (sz8Var.l != null) {
            f5 = sz8Var.o;
        } else {
            f5 = 0.0f;
        }
        int i = (f5 > 1.0f ? 1 : (f5 == 1.0f ? 0 : -1));
        if (i < 0) {
            ((qz8) this.b).B(f, f2, f3, f4, canvas);
        }
        if (f5 > 0.0f) {
            if (i < 0) {
                canvas.saveLayerAlpha(f, f2, f3, f4, (int) (f5 * 255.0f));
            }
            sz8Var.l.B(f, f2, f3, f4, canvas);
            if (i < 0) {
                canvas.restore();
            }
        }
    }

    public final synchronized Map D() {
        Map map;
        map = (Map) this.c;
        if (map == null) {
            map = DesugarCollections.unmodifiableMap(new HashMap((HashMap) this.b));
            this.c = map;
        }
        return map;
    }

    public final qt6 E() {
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

    @Override
    public final lc6 F(by6 by6Var) {
        lc6 F = ((rd) this.b).F(by6Var);
        if (F == null) {
            return null;
        }
        return e4.o(F, new iu4(this, (byte) 2));
    }

    public final boolean G(Long l) {
        boolean z;
        synchronized (((HashMap) this.c)) {
            qf9 qf9Var = (qf9) ((HashMap) this.c).get(l);
            if (qf9Var != null && !qf9Var.isEmpty()) {
                z = true;
            } else {
                z = false;
            }
        }
        return z;
    }

    public final void H(String str, String str2) {
        boolean equals = "PHONE_VERIFICATION_NEEDED".equals(str);
        r78 r78Var = ((c78) this.c).a;
        if (equals) {
            r78Var.R1(true, str2, (k58) this.b, this, r78Var.C1);
        } else {
            r78Var.Q1(true, false);
        }
    }

    public final void I(boolean z, boolean z2, float f) {
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) this.b;
        yc8 yc8Var = (yc8) this.c;
        dkb dkbVar = yc8Var.e;
        dkb.B1 = f;
        ckb ckbVar = dkbVar.A0;
        if (ckbVar != null) {
            ckbVar.setSpeed(f);
        }
        dd8 dd8Var = yc8Var.x;
        int i = dd8.E3;
        dd8Var.a1(z);
        if (z2 && actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack() != null) {
            actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().b(true);
        }
    }

    @Override
    public final void J() {
        zi8 zi8Var = (zi8) this.c;
        zi8Var.f0.a.j();
        zi8Var.L0.setViewHidden(false);
    }

    @Override
    public final void K() {
        zi8 zi8Var = (zi8) this.c;
        if (zi8Var.s0 != null) {
            zi8Var.n0(null, true);
        }
        zi8Var.L0.setViewHidden(true);
    }

    public final void L(int i) {
        v01[] v01VarArr = (v01[]) this.b;
        v01 v01Var = v01VarArr[i];
        Integer num = (Integer) v01Var.e;
        if (num != null) {
            int i2 = i << 1;
            g(v01VarArr[i2], num.intValue());
            g(v01VarArr[i2 + 1], ((Integer) v01Var.e).intValue());
            v01Var.e = null;
        }
    }

    public final long M(int i, int i2) {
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
        return N(1, i, i2);
    }

    public final long N(int i, int i2, int i3) {
        v01 v01Var = ((v01[]) this.b)[i];
        Integer num = (Integer) v01Var.e;
        if (num != null) {
            int i4 = v01Var.c;
            int i5 = v01Var.d;
            if (i2 >= i4 && i3 <= i5) {
                return num.intValue();
            }
        }
        int i6 = v01Var.c;
        int i7 = v01Var.d;
        if (i6 >= i2 && i7 <= i3) {
            return v01Var.a;
        }
        if ((i2 <= i6 && i3 >= i6) || (i2 >= i6 && i2 <= i7)) {
            L(i);
            int i8 = i << 1;
            return Math.max(N(i8, i2, i3), N(i8 + 1, i2, i3));
        }
        return 0L;
    }

    @Override
    public final lc6 O(byte[] bArr) {
        return e4.o(((rd) this.b).O(bArr), new iu4(this, (byte) 2));
    }

    public final long P(int i, int i2) {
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

    public final long Q(int i, int i2, int i3) {
        v01 v01Var = ((v01[]) this.b)[i];
        Integer num = (Integer) v01Var.e;
        if (num != null) {
            int i4 = v01Var.c;
            int i5 = v01Var.d;
            if (i2 >= i4 && i3 <= i5) {
                return num.intValue();
            }
        }
        int i6 = v01Var.c;
        int i7 = v01Var.d;
        if (i6 >= i2 && i7 <= i3) {
            return v01Var.b;
        }
        if ((i2 <= i6 && i3 >= i6) || (i2 >= i6 && i2 <= i7)) {
            L(i);
            int i8 = i << 1;
            return Math.min(Q(i8, i2, i3), Q(i8 + 1, i2, i3));
        }
        return 2147483647L;
    }

    public final void R(mz6 mz6Var) {
        if (mz6Var != null) {
            if (!((Set) this.c).add(mz6Var)) {
                Log.w("MediaControllerCompat", "the callback has already been registered");
                return;
            }
            Handler handler = new Handler();
            mz6Var.f(handler);
            a aVar = (a) this.b;
            aVar.a.registerCallback(mz6Var.a, handler);
            synchronized (aVar.b) {
                if (aVar.e.a() != null) {
                    lt6 lt6Var = new lt6(mz6Var);
                    aVar.d.put(mz6Var, lt6Var);
                    mz6Var.c = lt6Var;
                    try {
                        aVar.e.a().F(lt6Var);
                        mz6Var.e(13, null, null);
                    } catch (RemoteException e) {
                        Log.e("MediaControllerCompat", "Dead object in registerCallback.", e);
                    }
                } else {
                    mz6Var.c = null;
                    aVar.c.add(mz6Var);
                }
            }
            return;
        }
        eg6.i("callback must not be null");
    }

    public final void S(int i) {
        try {
            dje djeVar = (dje) this.b;
            Parcel R = djeVar.R();
            R.writeInt(i);
            djeVar.V(R, 16);
        } catch (RemoteException e) {
            i8d.j(e);
        }
    }

    public final void T(mz6 mz6Var) {
        if (mz6Var != null) {
            if (!((Set) this.c).remove(mz6Var)) {
                Log.w("MediaControllerCompat", "the callback has never been registered");
                return;
            }
            try {
                ((a) this.b).b(mz6Var);
                return;
            } finally {
                mz6Var.f(null);
            }
        }
        eg6.i("callback must not be null");
    }

    @Override
    public final void W(boolean z, float f) {
        dk8 dk8Var = (dk8) this.b;
        ek8 ek8Var = (ek8) this.c;
        inc incVar = ek8Var.d;
        if (incVar != null) {
            long U = incVar.U();
            float max = 2.8f / ((float) Math.max(60L, U));
            long j = (((f / (1.0f - max)) * max) + f) * ((float) U);
            ek8Var.e = j;
            ek8Var.d.p0(j, !z);
            if (!z) {
                ul.r(dk8Var);
                ul.f3(dk8Var, 120L);
            }
        }
    }

    @Override
    public final void a(o79 o79Var, int i) {
        int[] iArr = (int[]) this.c;
        try {
            o79Var.read((byte[]) this.b, iArr[0], i);
            iArr[0] = iArr[0] + i;
        } finally {
            o79Var.close();
        }
    }

    @Override
    public final rj0 b(hd3 hd3Var, long j) {
        long j2 = hd3Var.d;
        int min = (int) Math.min(20000L, hd3Var.c - j2);
        r48 r48Var = (r48) this.c;
        r48Var.K(min);
        hd3Var.d(r48Var.a, 0, min, false);
        int i = -1;
        int i2 = -1;
        long j3 = -9223372036854775807L;
        while (r48Var.a() >= 4) {
            if (hn4.b(r48Var.b, r48Var.a) != 442) {
                r48Var.O(1);
            } else {
                r48Var.O(4);
                long c = r49.c(r48Var);
                if (c != -9223372036854775807L) {
                    long b = ((o0c) this.b).b(c);
                    if (b > j) {
                        if (j3 == -9223372036854775807L) {
                            return new rj0(b, -1, j2);
                        }
                        return new rj0(-9223372036854775807L, 0, j2 + i2);
                    }
                    int i3 = ((b + 100000) > j ? 1 : ((b + 100000) == j ? 0 : -1));
                    int i4 = r48Var.b;
                    if (i3 > 0) {
                        return new rj0(-9223372036854775807L, 0, j2 + i4);
                    }
                    i2 = i4;
                    j3 = b;
                }
                int i5 = r48Var.c;
                if (r48Var.a() < 10) {
                    r48Var.N(i5);
                } else {
                    r48Var.O(9);
                    int A = r48Var.A() & 7;
                    if (r48Var.a() < A) {
                        r48Var.N(i5);
                    } else {
                        r48Var.O(A);
                        if (r48Var.a() < 4) {
                            r48Var.N(i5);
                        } else {
                            if (hn4.b(r48Var.b, r48Var.a) == 443) {
                                r48Var.O(4);
                                int H = r48Var.H();
                                if (r48Var.a() < H) {
                                    r48Var.N(i5);
                                } else {
                                    r48Var.O(H);
                                }
                            }
                            while (true) {
                                if (r48Var.a() < 4) {
                                    break;
                                }
                                int b2 = hn4.b(r48Var.b, r48Var.a);
                                if (b2 == 442 || b2 == 441 || (b2 >>> 8) != 1) {
                                    break;
                                }
                                r48Var.O(4);
                                if (r48Var.a() < 2) {
                                    r48Var.N(i5);
                                    break;
                                }
                                r48Var.N(Math.min(r48Var.c, r48Var.b + r48Var.H()));
                            }
                        }
                    }
                }
                i = r48Var.b;
            }
        }
        if (j3 != -9223372036854775807L) {
            return new rj0(j3, -2, j2 + i);
        }
        return rj0.d;
    }

    @Override
    public final void c() {
        byte[] bArr = dkc.b;
        ((r48) this.c).L(bArr.length, bArr);
    }

    public final void d(Object obj, String str) {
        int length = str.length();
        String valueOf = String.valueOf(obj);
        ((ArrayList) this.b).add(ez6.o(str, "=", valueOf, new StringBuilder(length + 1 + valueOf.length())));
    }

    public final void f(int i, int i2, int i3) {
        v01[] v01VarArr = (v01[]) this.b;
        ?? obj = new Object();
        obj.e = null;
        v01VarArr[i] = obj;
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
        v01 v01Var = v01VarArr[i];
        v01 v01Var2 = v01VarArr[i4];
        v01Var2.getClass();
        v01 v01Var3 = v01VarArr[i6];
        v01Var3.getClass();
        v01Var.getClass();
        v01Var.a = Math.max(v01Var2.a, v01Var3.a);
        v01VarArr[i].b = Math.min(v01VarArr[i4].b, v01VarArr[i6].b);
    }

    public final void g(v01 v01Var, int i) {
        v01Var.e = Integer.valueOf(i);
        int i2 = v01Var.c;
        long j = i;
        v01Var.a = j;
        v01Var.b = j;
        ((long[]) this.c)[i2] = j;
    }

    @Override
    public final Object mo0get() {
        switch (this.a) {
            case 10:
                return new sk7((Context) ((ad3) this.b).b, (f27) ((d43) this.c).mo0get());
            case 24:
                return new ch9((ks) ((t39) this.b).mo0get(), (oz2) ((u9) this.c).a);
            case 26:
                ?? obj = new Object();
                lff lffVar = new lff((byte) 28);
                j1a j1aVar = (j1a) ((sg9) this.b).mo0get();
                return new fz9(obj, lffVar, va0.f, j1aVar, (u39) this.c);
            default:
                return new gia((fja) ((t39) this.b).mo0get(), (fja) ((t39) this.c).mo0get());
        }
    }

    public final void h(ks4 ks4Var, boolean z) {
        ks4 ks4Var2 = ((pt4) this.b).y;
        if (ks4Var2 != null) {
            ks4Var2.p().o.h(ks4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            lec.d();
        }
    }

    public final void i(ks4 ks4Var, boolean z) {
        pt4 pt4Var = (pt4) this.b;
        Context context = pt4Var.w.b;
        ks4 ks4Var2 = pt4Var.y;
        if (ks4Var2 != null) {
            ks4Var2.p().o.i(ks4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            lec.d();
        }
    }

    public final void j(ks4 ks4Var, boolean z) {
        ks4 ks4Var2 = ((pt4) this.b).y;
        if (ks4Var2 != null) {
            ks4Var2.p().o.j(ks4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            lec.d();
        }
    }

    public final void k(ks4 ks4Var, boolean z) {
        ks4 ks4Var2 = ((pt4) this.b).y;
        if (ks4Var2 != null) {
            ks4Var2.p().o.k(ks4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            lec.d();
        }
    }

    public final void l(ks4 ks4Var, boolean z) {
        ks4 ks4Var2 = ((pt4) this.b).y;
        if (ks4Var2 != null) {
            ks4Var2.p().o.l(ks4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            lec.d();
        }
    }

    @Override
    public final void m() {
        ((og8) this.b).run();
    }

    public final void n(ks4 ks4Var, boolean z) {
        ks4 ks4Var2 = ((pt4) this.b).y;
        if (ks4Var2 != null) {
            ks4Var2.p().o.n(ks4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            lec.d();
        }
    }

    public final void o(ks4 ks4Var, boolean z) {
        pt4 pt4Var = (pt4) this.b;
        Context context = pt4Var.w.b;
        ks4 ks4Var2 = pt4Var.y;
        if (ks4Var2 != null) {
            ks4Var2.p().o.o(ks4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            lec.d();
        }
    }

    @Override
    public final void p() {
        vb vbVar = ((zi8) this.c).x0;
        if (vbVar != null) {
            vbVar.invalidate();
        }
    }

    public final void q(ks4 ks4Var, boolean z) {
        ks4 ks4Var2 = ((pt4) this.b).y;
        if (ks4Var2 != null) {
            ks4Var2.p().o.q(ks4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            lec.d();
        }
    }

    public final void r(ks4 ks4Var, boolean z) {
        ks4 ks4Var2 = ((pt4) this.b).y;
        if (ks4Var2 != null) {
            ks4Var2.p().o.r(ks4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            lec.d();
        }
    }

    @Override
    public final void t() {
        zi8 zi8Var = (zi8) this.c;
        if (zi8Var.K0) {
            zi8Var.K0 = false;
            return;
        }
        zi8Var.T0.b(1);
        zi8Var.s((z11) z11.a.get(0));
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

    public final void u(ks4 ks4Var, Bundle bundle, boolean z) {
        ks4 ks4Var2 = ((pt4) this.b).y;
        if (ks4Var2 != null) {
            ks4Var2.p().o.u(ks4Var, bundle, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            lec.d();
        }
    }

    @Override
    public final boolean v() {
        boolean z;
        zi8 zi8Var = (zi8) this.c;
        if (zi8Var.s0 == null) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            zi8Var.n0(null, true);
        }
        return z;
    }

    public final void w(ks4 ks4Var, boolean z) {
        ks4 ks4Var2 = ((pt4) this.b).y;
        if (ks4Var2 != null) {
            ks4Var2.p().o.w(ks4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            lec.d();
        }
    }

    public final void x(ks4 ks4Var, boolean z) {
        ks4 ks4Var2 = ((pt4) this.b).y;
        if (ks4Var2 != null) {
            ks4Var2.p().o.x(ks4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            lec.d();
        }
    }

    public final void z(ks4 ks4Var, boolean z) {
        ks4 ks4Var2 = ((pt4) this.b).y;
        if (ks4Var2 != null) {
            ks4Var2.p().o.z(ks4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            lec.d();
        }
    }

    @Override
    public final void R1() {
    }

    @Override
    public final void U() {
    }

    @Override
    public final void D1(float f) {
    }

    @Override
    public final void G0(float f) {
    }

    @Override
    public final void O1(float f) {
    }

    @Override
    public final void Y0(long j) {
    }

    @Override
    public final void Y1(float f) {
    }

    @Override
    public final void b1(boolean z) {
    }

    @Override
    public final void e(int i) {
    }

    @Override
    public final void f2(long j) {
    }

    @Override
    public final void k1(float f) {
    }

    @Override
    public final void l0(float f) {
    }

    @Override
    public final void s(float f) {
    }

    @Override
    public final void u0(boolean z) {
    }

    @Override
    public final void y(float f) {
    }

    @Override
    public final void A0(float f, int i) {
    }

    @Override
    public final void C(long j, boolean z) {
    }

    @Override
    public final void N1(float f, int i) {
    }

    @Override
    public final void a2(int i, long j) {
    }

    @Override
    public final void h1(float f, int i) {
    }

    public et4(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public et4(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public et4(Object obj) {
        this.a = (byte) 13;
        this.c = obj;
        this.b = new ArrayList();
    }

    public et4(dje djeVar) {
        this.a = (byte) 1;
        r4f.h(djeVar);
        this.b = djeVar;
    }

    public et4(long[] jArr) {
        this.a = (byte) 27;
        this.c = jArr;
        if (jArr.length >= 30) {
            this.b = new v01[(int) (Math.pow(2.0d, Math.floor((Math.log(jArr.length) / 0.6931471805599453d) + 1.0d)) * 2.0d)];
            f(1, 0, jArr.length);
        }
    }

    public et4(pt4 pt4Var) {
        this.a = (byte) 0;
        this.b = pt4Var;
        this.c = new CopyOnWriteArrayList();
    }

    public et4(ExecutorService executorService) {
        this.a = (byte) 25;
        this.c = new kta(0);
        this.b = executorService;
    }

    public et4(o0c o0cVar) {
        this.a = (byte) 20;
        this.b = o0cVar;
        this.c = new r48();
    }

    public et4(g28 g28Var) {
        this.a = (byte) 14;
        this.b = g28Var;
    }

    public et4(ek8 ek8Var) {
        this.a = (byte) 17;
        this.c = ek8Var;
        this.b = new dk8(this, (byte) 1);
    }

    public et4(byte b) {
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

    public et4(byte b, boolean z) {
        this.a = b;
    }

    public et4(int i, int i2) {
        this.a = (byte) 2;
        this.b = new int[]{i, i2};
        this.c = new float[]{0.0f, 1.0f};
    }

    public et4(Context context, MediaSessionCompat$Token mediaSessionCompat$Token) {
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
        eg6.i("sessionToken must not be null");
        throw null;
    }

    public et4(int i, int i2, int i3) {
        this.a = (byte) 2;
        this.b = new int[]{i, i2, i3};
        this.c = new float[]{0.0f, 0.5f, 1.0f};
    }

    public et4(ig9 ig9Var, int[] iArr) {
        this.a = (byte) 12;
        this.b = ys5.q(ig9Var);
        this.c = iArr;
    }
}
