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
public final class vt4 implements kj9, w59, e2c, b55, yj0, n99, v59, il0 {
    public final byte a;
    public Object b;
    public Object c;

    public vt4(ArrayList arrayList, ArrayList arrayList2) {
        this.a = (byte) 2;
        int size = arrayList.size();
        this.b = new int[size];
        this.c = new float[size];
        for (int i = 0; i < size; i++) {
            ((int[]) this.b)[i] = ((Integer) arrayList.get(i)).intValue();
            ((float[]) this.c)[i] = ((Float) arrayList2.get(i)).floatValue();
        }
    }

    public static vt4 D(int i, boolean z, byte[] bArr, byte[] bArr2) {
        int i2;
        byte[] byteArray;
        vt4 vt4Var = new vt4((byte) 9, false);
        if (bArr != null && bArr.length != 0) {
            if (z) {
                i2 = 8;
            } else {
                i2 = 0;
            }
            if (i != 1) {
                if (i != 2) {
                    return vt4Var;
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
                vt4Var.b = serializedData3.toByteArray();
                serializedData3.cleanup();
                SerializedData serializedData4 = new SerializedData();
                serializedData4.writeBytes(o2, 0, 8);
                serializedData4.writeBytes(o, 8, 16);
                serializedData4.writeBytes(o2, 24, 8);
                vt4Var.c = serializedData4.toByteArray();
                serializedData4.cleanup();
                return vt4Var;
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
            vt4Var.b = serializedData9.toByteArray();
            serializedData9.cleanup();
            SerializedData serializedData10 = new SerializedData();
            serializedData10.writeBytes(n, 8, 12);
            serializedData10.writeBytes(n2, 0, 8);
            serializedData10.writeBytes(n3, 16, 4);
            serializedData10.writeBytes(n4, 0, 8);
            vt4Var.c = serializedData10.toByteArray();
            serializedData10.cleanup();
            return vt4Var;
        }
        vt4Var.c = null;
        vt4Var.b = null;
        return vt4Var;
    }

    public final void A(bt4 bt4Var, boolean z) {
        bt4 bt4Var2 = ((fu4) this.b).y;
        if (bt4Var2 != null) {
            bt4Var2.p().o.A(bt4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            gfc.e();
        }
    }

    @Override
    public final void B(boolean z, float f) {
        dl8 dl8Var = (dl8) this.b;
        bm8 bm8Var = (bm8) this.c;
        mpc mpcVar = bm8Var.d;
        if (mpcVar != null) {
            long U = mpcVar.U();
            float max = 2.8f / ((float) Math.max(60L, U));
            long j = (((f / (1.0f - max)) * max) + f) * ((float) U);
            bm8Var.e = j;
            bm8Var.d.p0(j, !z);
            if (!z) {
                bm.r(dl8Var);
                bm.g3(dl8Var, 120L);
            }
        }
    }

    public final void C(bt4 bt4Var, boolean z) {
        bt4 bt4Var2 = ((fu4) this.b).y;
        if (bt4Var2 != null) {
            bt4Var2.p().o.C(bt4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            gfc.e();
        }
    }

    @Override
    public final boolean E() {
        boolean z;
        vk8 vk8Var = (vk8) this.c;
        if (vk8Var.t0 == null) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            vk8Var.n0(null, true);
        }
        return z;
    }

    @Override
    public final le6 H(pz6 pz6Var) {
        le6 H = ((qd) this.b).H(pz6Var);
        if (H == null) {
            return null;
        }
        return e4.o(H, new zu4(this, (byte) 2));
    }

    @Override
    public final void J(float f, float f2, float f3, float f4, Canvas canvas) {
        float f5;
        s19 s19Var = (s19) this.c;
        if (s19Var.l != null) {
            f5 = s19Var.o;
        } else {
            f5 = 0.0f;
        }
        int i = (f5 > 1.0f ? 1 : (f5 == 1.0f ? 0 : -1));
        if (i < 0) {
            ((q19) this.b).J(f, f2, f3, f4, canvas);
        }
        if (f5 > 0.0f) {
            if (i < 0) {
                canvas.saveLayerAlpha(f, f2, f3, f4, (int) (f5 * 255.0f));
            }
            s19Var.l.J(f, f2, f3, f4, canvas);
            if (i < 0) {
                canvas.restore();
            }
        }
    }

    public final synchronized Map K() {
        Map map;
        map = (Map) this.c;
        if (map == null) {
            map = DesugarCollections.unmodifiableMap(new HashMap((HashMap) this.b));
            this.c = map;
        }
        return map;
    }

    public final ev6 M() {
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
    public final le6 N(byte[] bArr) {
        return e4.o(((qd) this.b).N(bArr), new zu4(this, (byte) 2));
    }

    public final boolean O(Long l) {
        boolean z;
        synchronized (((HashMap) this.c)) {
            nh9 nh9Var = (nh9) ((HashMap) this.c).get(l);
            if (nh9Var != null && !nh9Var.isEmpty()) {
                z = true;
            } else {
                z = false;
            }
        }
        return z;
    }

    public final void S(String str, String str2) {
        boolean equals = "PHONE_VERIFICATION_NEEDED".equals(str);
        o98 o98Var = ((z88) this.c).a;
        if (equals) {
            o98Var.S1(true, str2, (e38) this.b, this, o98Var.C1);
        } else {
            o98Var.R1(true, false);
        }
    }

    public final void T(boolean z, boolean z2, float f) {
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) this.b;
        we8 we8Var = (we8) this.c;
        gmb gmbVar = we8Var.e;
        gmb.B1 = f;
        fmb fmbVar = gmbVar.A0;
        if (fmbVar != null) {
            fmbVar.setSpeed(f);
        }
        bf8 bf8Var = we8Var.x;
        int i = bf8.F3;
        bf8Var.a1(z);
        if (z2 && actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack() != null) {
            actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().b(true);
        }
    }

    public final void V(int i) {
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

    public final long W(int i, int i2) {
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
        return c0(1, i, i2);
    }

    @Override
    public final void Y() {
        vk8 vk8Var = (vk8) this.c;
        vk8Var.g0.a.i();
        vk8Var.M0.setViewHidden(false);
    }

    @Override
    public final void a(m99 m99Var, int i) {
        int[] iArr = (int[]) this.c;
        try {
            m99Var.read((byte[]) this.b, iArr[0], i);
            iArr[0] = iArr[0] + i;
        } finally {
            m99Var.close();
        }
    }

    @Override
    public final xj0 b(yd3 yd3Var, long j) {
        long j2 = yd3Var.d;
        int min = (int) Math.min(20000L, yd3Var.c - j2);
        p68 p68Var = (p68) this.c;
        p68Var.K(min);
        yd3Var.f(p68Var.a, 0, min, false);
        int i = -1;
        int i2 = -1;
        long j3 = -9223372036854775807L;
        while (p68Var.a() >= 4) {
            if (yn4.b(p68Var.b, p68Var.a) != 442) {
                p68Var.O(1);
            } else {
                p68Var.O(4);
                long c = r69.c(p68Var);
                if (c != -9223372036854775807L) {
                    long b = ((u2c) this.b).b(c);
                    if (b > j) {
                        if (j3 == -9223372036854775807L) {
                            return new xj0(b, -1, j2);
                        }
                        return new xj0(-9223372036854775807L, 0, j2 + i2);
                    }
                    int i3 = ((b + 100000) > j ? 1 : ((b + 100000) == j ? 0 : -1));
                    int i4 = p68Var.b;
                    if (i3 > 0) {
                        return new xj0(-9223372036854775807L, 0, j2 + i4);
                    }
                    i2 = i4;
                    j3 = b;
                }
                int i5 = p68Var.c;
                if (p68Var.a() < 10) {
                    p68Var.N(i5);
                } else {
                    p68Var.O(9);
                    int A = p68Var.A() & 7;
                    if (p68Var.a() < A) {
                        p68Var.N(i5);
                    } else {
                        p68Var.O(A);
                        if (p68Var.a() < 4) {
                            p68Var.N(i5);
                        } else {
                            if (yn4.b(p68Var.b, p68Var.a) == 443) {
                                p68Var.O(4);
                                int H = p68Var.H();
                                if (p68Var.a() < H) {
                                    p68Var.N(i5);
                                } else {
                                    p68Var.O(H);
                                }
                            }
                            while (true) {
                                if (p68Var.a() < 4) {
                                    break;
                                }
                                int b2 = yn4.b(p68Var.b, p68Var.a);
                                if (b2 == 442 || b2 == 441 || (b2 >>> 8) != 1) {
                                    break;
                                }
                                p68Var.O(4);
                                if (p68Var.a() < 2) {
                                    p68Var.N(i5);
                                    break;
                                }
                                p68Var.N(Math.min(p68Var.c, p68Var.b + p68Var.H()));
                            }
                        }
                    }
                }
                i = p68Var.b;
            }
        }
        if (j3 != -9223372036854775807L) {
            return new xj0(j3, -2, j2 + i);
        }
        return xj0.d;
    }

    public final long c0(int i, int i2, int i3) {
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
            V(i);
            int i8 = i << 1;
            return Math.max(c0(i8, i2, i3), c0(i8 + 1, i2, i3));
        }
        return 0L;
    }

    @Override
    public final void d() {
        byte[] bArr = gmc.b;
        ((p68) this.c).L(bArr.length, bArr);
    }

    public final long d0(int i, int i2) {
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
        return g0(1, i, i2);
    }

    public final void e(Object obj, String str) {
        int length = str.length();
        String valueOf = String.valueOf(obj);
        ((ArrayList) this.b).add(a37.o(str, "=", valueOf, new StringBuilder(length + 1 + valueOf.length())));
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

    public final long g0(int i, int i2, int i3) {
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
            V(i);
            int i8 = i << 1;
            return Math.min(g0(i8, i2, i3), g0(i8 + 1, i2, i3));
        }
        return 2147483647L;
    }

    @Override
    public final Object mo21get() {
        switch (this.a) {
            case 10:
                return new im7((Context) ((pd3) this.b).b, (s37) ((u43) this.c).mo21get());
            case 24:
                return new yi9((rs) ((v59) this.b).mo21get(), (d03) ((vw5) this.c).a);
            case 26:
                ?? obj = new Object();
                ohf ohfVar = new ohf((byte) 28);
                b3a b3aVar = (b3a) ((o89) this.b).mo21get();
                return new x0a(obj, ohfVar, bb0.f, b3aVar, (w59) this.c);
            default:
                return new eka((dla) ((v59) this.b).mo21get(), (dla) ((v59) this.c).mo21get());
        }
    }

    public final void h(bt4 bt4Var, boolean z) {
        bt4 bt4Var2 = ((fu4) this.b).y;
        if (bt4Var2 != null) {
            bt4Var2.p().o.h(bt4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            gfc.e();
        }
    }

    @Override
    public final void h0() {
        vk8 vk8Var = (vk8) this.c;
        if (vk8Var.t0 != null) {
            vk8Var.n0(null, true);
        }
        vk8Var.M0.setViewHidden(true);
    }

    public final void i(bt4 bt4Var, boolean z) {
        fu4 fu4Var = (fu4) this.b;
        Context context = fu4Var.w.b;
        bt4 bt4Var2 = fu4Var.y;
        if (bt4Var2 != null) {
            bt4Var2.p().o.i(bt4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            gfc.e();
        }
    }

    public final void i0(z07 z07Var) {
        if (z07Var != null) {
            if (!((Set) this.c).add(z07Var)) {
                Log.w("MediaControllerCompat", "the callback has already been registered");
                return;
            }
            Handler handler = new Handler();
            z07Var.f(handler);
            a aVar = (a) this.b;
            aVar.a.registerCallback(z07Var.a, handler);
            synchronized (aVar.b) {
                if (aVar.e.a() != null) {
                    zu6 zu6Var = new zu6(z07Var);
                    aVar.d.put(z07Var, zu6Var);
                    z07Var.c = zu6Var;
                    try {
                        aVar.e.a().F(zu6Var);
                        z07Var.e(13, null, null);
                    } catch (RemoteException e) {
                        Log.e("MediaControllerCompat", "Dead object in registerCallback.", e);
                    }
                } else {
                    z07Var.c = null;
                    aVar.c.add(z07Var);
                }
            }
            return;
        }
        ei6.j("callback must not be null");
    }

    public final void j0(int i) {
        try {
            ile ileVar = (ile) this.b;
            Parcel R = ileVar.R();
            R.writeInt(i);
            ileVar.V(R, 16);
        } catch (RemoteException e) {
            oad.g(e);
        }
    }

    public final void k(bt4 bt4Var, boolean z) {
        bt4 bt4Var2 = ((fu4) this.b).y;
        if (bt4Var2 != null) {
            bt4Var2.p().o.k(bt4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            gfc.e();
        }
    }

    public final void l(bt4 bt4Var, boolean z) {
        bt4 bt4Var2 = ((fu4) this.b).y;
        if (bt4Var2 != null) {
            bt4Var2.p().o.l(bt4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            gfc.e();
        }
    }

    public final void l0(z07 z07Var) {
        if (z07Var != null) {
            if (!((Set) this.c).remove(z07Var)) {
                Log.w("MediaControllerCompat", "the callback has never been registered");
                return;
            }
            try {
                ((a) this.b).b(z07Var);
                return;
            } finally {
                z07Var.f(null);
            }
        }
        ei6.j("callback must not be null");
    }

    public final void m(bt4 bt4Var, boolean z) {
        bt4 bt4Var2 = ((fu4) this.b).y;
        if (bt4Var2 != null) {
            bt4Var2.p().o.m(bt4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            gfc.e();
        }
    }

    public final void o(bt4 bt4Var, boolean z) {
        bt4 bt4Var2 = ((fu4) this.b).y;
        if (bt4Var2 != null) {
            bt4Var2.p().o.o(bt4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            gfc.e();
        }
    }

    public final void q(bt4 bt4Var, boolean z) {
        fu4 fu4Var = (fu4) this.b;
        Context context = fu4Var.w.b;
        bt4 bt4Var2 = fu4Var.y;
        if (bt4Var2 != null) {
            bt4Var2.p().o.q(bt4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            gfc.e();
        }
    }

    public final void r(bt4 bt4Var, boolean z) {
        bt4 bt4Var2 = ((fu4) this.b).y;
        if (bt4Var2 != null) {
            bt4Var2.p().o.r(bt4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            gfc.e();
        }
    }

    @Override
    public final void s() {
        ((li8) this.b).run();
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
        wb wbVar = ((vk8) this.c).y0;
        if (wbVar != null) {
            wbVar.invalidate();
        }
    }

    public final void v(bt4 bt4Var, boolean z) {
        bt4 bt4Var2 = ((fu4) this.b).y;
        if (bt4Var2 != null) {
            bt4Var2.p().o.v(bt4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            gfc.e();
        }
    }

    @Override
    public final void w() {
        vk8 vk8Var = (vk8) this.c;
        if (vk8Var.L0) {
            vk8Var.L0 = false;
            return;
        }
        vk8Var.U0.b(1);
        vk8Var.s((e21) e21.a.get(0));
    }

    public final void x(bt4 bt4Var, Bundle bundle, boolean z) {
        bt4 bt4Var2 = ((fu4) this.b).y;
        if (bt4Var2 != null) {
            bt4Var2.p().o.x(bt4Var, bundle, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            gfc.e();
        }
    }

    public final void z(bt4 bt4Var, boolean z) {
        bt4 bt4Var2 = ((fu4) this.b).y;
        if (bt4Var2 != null) {
            bt4Var2.p().o.z(bt4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            gfc.e();
        }
    }

    @Override
    public final void b0() {
    }

    @Override
    public final void y() {
    }

    @Override
    public final void F(float f) {
    }

    @Override
    public final void G(boolean z) {
    }

    @Override
    public final void L(float f) {
    }

    @Override
    public final void P(long j) {
    }

    @Override
    public final void Q(boolean z) {
    }

    @Override
    public final void U(float f) {
    }

    @Override
    public final void X(float f) {
    }

    @Override
    public final void a0(float f) {
    }

    @Override
    public final void c(int i) {
    }

    @Override
    public final void e0(float f) {
    }

    @Override
    public final void j(float f) {
    }

    @Override
    public final void k0(long j) {
    }

    @Override
    public final void n(float f) {
    }

    @Override
    public final void I(float f, int i) {
    }

    @Override
    public final void R(float f, int i) {
    }

    @Override
    public final void Z(float f, int i) {
    }

    @Override
    public final void f0(int i, long j) {
    }

    @Override
    public final void p(long j, boolean z) {
    }

    public vt4(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public vt4(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public vt4(Object obj) {
        this.a = (byte) 13;
        this.c = obj;
        this.b = new ArrayList();
    }

    public vt4(ile ileVar) {
        this.a = (byte) 1;
        z6f.h(ileVar);
        this.b = ileVar;
    }

    public vt4(long[] jArr) {
        this.a = (byte) 27;
        this.c = jArr;
        if (jArr.length >= 30) {
            this.b = new a11[(int) (Math.pow(2.0d, Math.floor((Math.log(jArr.length) / 0.6931471805599453d) + 1.0d)) * 2.0d)];
            f(1, 0, jArr.length);
        }
    }

    public vt4(fu4 fu4Var) {
        this.a = (byte) 0;
        this.b = fu4Var;
        this.c = new CopyOnWriteArrayList();
    }

    public vt4(ExecutorService executorService) {
        this.a = (byte) 25;
        this.c = new iva(0);
        this.b = executorService;
    }

    public vt4(u2c u2cVar) {
        this.a = (byte) 20;
        this.b = u2cVar;
        this.c = new p68();
    }

    public vt4(d48 d48Var) {
        this.a = (byte) 14;
        this.b = d48Var;
    }

    public vt4(bm8 bm8Var) {
        this.a = (byte) 17;
        this.c = bm8Var;
        this.b = new dl8(this, (byte) 5);
    }

    public vt4(byte b) {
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

    public vt4(byte b, boolean z) {
        this.a = b;
    }

    public vt4(int i, int i2) {
        this.a = (byte) 2;
        this.b = new int[]{i, i2};
        this.c = new float[]{0.0f, 1.0f};
    }

    public vt4(Context context, MediaSessionCompat$Token mediaSessionCompat$Token) {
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
        ei6.j("sessionToken must not be null");
        throw null;
    }

    public vt4(int i, int i2, int i3) {
        this.a = (byte) 2;
        this.b = new int[]{i, i2, i3};
        this.c = new float[]{0.0f, 0.5f, 1.0f};
    }

    public vt4(fi9 fi9Var, int[] iArr) {
        this.a = (byte) 12;
        this.b = wu5.q(fi9Var);
        this.c = iArr;
    }
}
