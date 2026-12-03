package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.SurfaceTexture;
import android.media.MediaExtractor;
import android.media.session.MediaController;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcel;
import android.os.RemoteException;
import android.support.v4.media.session.MediaSessionCompat$Token;
import android.support.v4.media.session.a;
import android.support.v4.media.session.c;
import android.text.Editable;
import android.util.Log;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import j$.util.DesugarCollections;
import java.io.Closeable;
import java.io.File;
import java.io.FileWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicReference;
import java.util.regex.Pattern;
import org.json.JSONObject;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.SerializedData;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.SecretMediaViewer;
public final class sp4 implements ep4, xf9, d29, ayb, s49, ua6, ll9, jlc, c29, SuccessContinuation, idb {
    public final byte a;
    public Object b;
    public Object c;

    public sp4(ArrayList arrayList, ArrayList arrayList2) {
        this.a = (byte) 3;
        int size = arrayList.size();
        this.b = new int[size];
        this.c = new float[size];
        for (int i = 0; i < size; i++) {
            ((int[]) this.b)[i] = ((Integer) arrayList.get(i)).intValue();
            ((float[]) this.c)[i] = ((Float) arrayList2.get(i)).floatValue();
        }
    }

    public static sp4 Y(int i, boolean z, byte[] bArr, byte[] bArr2) {
        int i2;
        byte[] byteArray;
        sp4 sp4Var = new sp4((byte) 10);
        if (bArr != null && bArr.length != 0) {
            if (z) {
                i2 = 8;
            } else {
                i2 = 0;
            }
            if (i != 1) {
                if (i != 2) {
                    return sp4Var;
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
                sp4Var.b = serializedData3.toByteArray();
                serializedData3.cleanup();
                SerializedData serializedData4 = new SerializedData();
                serializedData4.writeBytes(o2, 0, 8);
                serializedData4.writeBytes(o, 8, 16);
                serializedData4.writeBytes(o2, 24, 8);
                sp4Var.c = serializedData4.toByteArray();
                serializedData4.cleanup();
                return sp4Var;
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
            sp4Var.b = serializedData9.toByteArray();
            serializedData9.cleanup();
            SerializedData serializedData10 = new SerializedData();
            serializedData10.writeBytes(n, 8, 12);
            serializedData10.writeBytes(n2, 0, 8);
            serializedData10.writeBytes(n3, 16, 4);
            serializedData10.writeBytes(n4, 0, 8);
            sp4Var.c = serializedData10.toByteArray();
            serializedData10.cleanup();
            return sp4Var;
        }
        sp4Var.c = null;
        sp4Var.b = null;
        return sp4Var;
    }

    @Override
    public final void A(t49 t49Var) {
        ol.C2(t49Var);
        ((Runnable) this.c).run();
    }

    @Override
    public final void B() {
        jh8 jh8Var = (jh8) this.c;
        jh8Var.z0.a.i();
        jh8Var.f1.setViewHidden(false);
    }

    @Override
    public final void E() {
        jh8 jh8Var = (jh8) this.c;
        if (jh8Var.M0 != null) {
            jh8Var.v0(null, true);
        }
        jh8Var.f1.setViewHidden(true);
    }

    @Override
    public final boolean F(ml9 ml9Var) {
        return false;
    }

    public final void H(yr4 yr4Var, boolean z) {
        yr4 yr4Var2 = ((bt4) this.b).y;
        if (yr4Var2 != null) {
            yr4Var2.p().o.H(yr4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            qkc.c();
        }
    }

    public final void I(yr4 yr4Var, boolean z) {
        yr4 yr4Var2 = ((bt4) this.b).y;
        if (yr4Var2 != null) {
            yr4Var2.p().o.I(yr4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            qkc.c();
        }
    }

    public final void J(yr4 yr4Var, boolean z) {
        bt4 bt4Var = (bt4) this.b;
        Context context = bt4Var.w.b;
        yr4 yr4Var2 = bt4Var.y;
        if (yr4Var2 != null) {
            yr4Var2.p().o.J(yr4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            qkc.c();
        }
    }

    @Override
    public final void K() {
        ((fg9) this.b).e((gg9) this.c);
    }

    public final void L(yr4 yr4Var, boolean z) {
        yr4 yr4Var2 = ((bt4) this.b).y;
        if (yr4Var2 != null) {
            yr4Var2.p().o.L(yr4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            qkc.c();
        }
    }

    @Override
    public final void M(CharSequence charSequence) {
        ((rk9) this.b).L0(charSequence);
    }

    public final void N(yr4 yr4Var, boolean z) {
        yr4 yr4Var2 = ((bt4) this.b).y;
        if (yr4Var2 != null) {
            yr4Var2.p().o.N(yr4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            qkc.c();
        }
    }

    @Override
    public final void O(Editable editable) {
        ((sk9) this.c).i();
        ((rk9) this.b).B1();
    }

    @Override
    public final void P(ml9 ml9Var) {
        ((rk9) this.b).q();
    }

    public final void Q(yr4 yr4Var, Bundle bundle, boolean z) {
        yr4 yr4Var2 = ((bt4) this.b).y;
        if (yr4Var2 != null) {
            yr4Var2.p().o.Q(yr4Var, bundle, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            qkc.c();
        }
    }

    public final void R(yr4 yr4Var, boolean z) {
        yr4 yr4Var2 = ((bt4) this.b).y;
        if (yr4Var2 != null) {
            yr4Var2.p().o.R(yr4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            qkc.c();
        }
    }

    @Override
    public final boolean S(boolean z) {
        return false;
    }

    public final void T(yr4 yr4Var, boolean z) {
        yr4 yr4Var2 = ((bt4) this.b).y;
        if (yr4Var2 != null) {
            yr4Var2.p().o.T(yr4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            qkc.c();
        }
    }

    public final void U(yr4 yr4Var, boolean z) {
        yr4 yr4Var2 = ((bt4) this.b).y;
        if (yr4Var2 != null) {
            yr4Var2.p().o.U(yr4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            qkc.c();
        }
    }

    public final void W(int[] iArr, int i) {
        tx4 tx4Var = (tx4) this.b;
        if (i != 0) {
            int length = iArr.length - i;
            if (length > 0) {
                ArrayList arrayList = (ArrayList) this.c;
                if (i >= arrayList.size()) {
                    ux4 ux4Var = (ux4) z00.g(1, arrayList);
                    for (int size = arrayList.size(); size <= i; size++) {
                        ux4Var = ux4Var.g(new ux4(tx4Var, new int[]{1, tx4Var.a[(size - 1) + (tx4Var.g ? 1 : 0)]}));
                        arrayList.add(ux4Var);
                    }
                }
                ux4 ux4Var2 = (ux4) arrayList.get(i);
                int[] iArr2 = new int[length];
                System.arraycopy(iArr, 0, iArr2, 0, length);
                if (length != 0) {
                    if (length > 1 && iArr2[0] == 0) {
                        int i2 = 1;
                        while (i2 < length && iArr2[i2] == 0) {
                            i2++;
                        }
                        if (i2 == length) {
                            iArr2 = new int[]{0};
                        } else {
                            int i3 = length - i2;
                            int[] iArr3 = new int[i3];
                            System.arraycopy(iArr2, i2, iArr3, 0, i3);
                            iArr2 = iArr3;
                        }
                    }
                    if (i >= 0) {
                        int length2 = iArr2.length;
                        int[] iArr4 = new int[length2 + i];
                        for (int i4 = 0; i4 < length2; i4++) {
                            iArr4[i4] = tx4Var.c(iArr2[i4], 1);
                        }
                        ux4 ux4Var3 = new ux4(tx4Var, iArr4);
                        if (tx4Var.equals(ux4Var2.a)) {
                            if (!ux4Var2.e()) {
                                ux4 ux4Var4 = tx4Var.c;
                                int b = tx4Var.b(ux4Var2.c(ux4Var2.d()));
                                while (ux4Var3.d() >= ux4Var2.d() && !ux4Var3.e()) {
                                    int d = ux4Var3.d() - ux4Var2.d();
                                    int c = tx4Var.c(ux4Var3.c(ux4Var3.d()), b);
                                    ux4 h = ux4Var2.h(d, c);
                                    ux4Var4 = ux4Var4.a(tx4Var.a(d, c));
                                    ux4Var3 = ux4Var3.a(h);
                                }
                                int[] iArr5 = new ux4[]{ux4Var4, ux4Var3}[1].b;
                                int length3 = i - iArr5.length;
                                for (int i5 = 0; i5 < length3; i5++) {
                                    iArr[length + i5] = 0;
                                }
                                System.arraycopy(iArr5, 0, iArr, length + length3, iArr5.length);
                                return;
                            }
                            nf6.i("Divide by 0");
                            return;
                        }
                        nf6.i("GenericGFPolys do not have same GenericGF field");
                        return;
                    }
                    yf8.d();
                    return;
                }
                yf8.d();
                return;
            }
            nf6.i("No data bytes provided");
            return;
        }
        nf6.i("No error correction bytes");
    }

    @Override
    public final void X(boolean z, float f) {
        u58 u58Var = (u58) this.b;
        ni8 ni8Var = (ni8) this.c;
        llc llcVar = ni8Var.d;
        if (llcVar != null) {
            long U = llcVar.U();
            float max = 2.8f / ((float) Math.max(60L, U));
            long j = (((f / (1.0f - max)) * max) + f) * ((float) U);
            ni8Var.e = j;
            ni8Var.d.p0(j, !z);
            if (!z) {
                ol.r(u58Var);
                ol.e3(u58Var, 120L);
            }
        }
    }

    public final synchronized Map Z() {
        Map map;
        map = (Map) this.c;
        if (map == null) {
            map = DesugarCollections.unmodifiableMap(new HashMap((HashMap) this.b));
            this.c = map;
        }
        return map;
    }

    public final void a(Object obj, String str) {
        int length = str.length();
        String valueOf = String.valueOf(obj);
        ((ArrayList) this.b).add(my6.o(str, "=", valueOf, new StringBuilder(length + 1 + valueOf.length())));
    }

    public final ys6 a0() {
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

    public final void b(yr4 yr4Var, boolean z) {
        yr4 yr4Var2 = ((bt4) this.b).y;
        if (yr4Var2 != null) {
            yr4Var2.p().o.b(yr4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            qkc.c();
        }
    }

    public final void b0(String str, String str2) {
        boolean equals = "PHONE_VERIFICATION_NEEDED".equals(str);
        a68 a68Var = ((k58) this.c).a;
        if (equals) {
            a68Var.R1(true, str2, (nf7) this.b, this, a68Var.C1);
        } else {
            a68Var.Q1(true, false);
        }
    }

    @Override
    public final String c() {
        StringBuilder sb = new StringBuilder();
        sb.append((String) this.b);
        sb.append("|");
        File file = (File) this.c;
        sb.append(file.length());
        sb.append("|");
        sb.append(file.lastModified());
        return sb.toString();
    }

    public final void c0(boolean z, boolean z2, float f) {
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) this.b;
        hb8 hb8Var = (hb8) this.c;
        gib gibVar = hb8Var.e;
        gib.B1 = f;
        fib fibVar = gibVar.A0;
        if (fibVar != null) {
            fibVar.setSpeed(f);
        }
        nb8 nb8Var = hb8Var.x;
        int i = nb8.Y3;
        nb8Var.i1(z);
        if (z2 && actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack() != null) {
            actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().b(true);
        }
    }

    @Override
    public final void d() {
        ((fg9) this.b).d();
    }

    public final void d0(uy6 uy6Var) {
        if (uy6Var != null) {
            if (!((Set) this.c).add(uy6Var)) {
                Log.w("MediaControllerCompat", "the callback has already been registered");
                return;
            }
            Handler handler = new Handler();
            uy6Var.f(handler);
            a aVar = (a) this.b;
            aVar.a.registerCallback(uy6Var.a, handler);
            synchronized (aVar.b) {
                if (aVar.e.a() != null) {
                    ts6 ts6Var = new ts6(uy6Var);
                    aVar.d.put(uy6Var, ts6Var);
                    uy6Var.c = ts6Var;
                    try {
                        aVar.e.a().F(ts6Var);
                        uy6Var.e(13, null, null);
                    } catch (RemoteException e) {
                        Log.e("MediaControllerCompat", "Dead object in registerCallback.", e);
                    }
                } else {
                    uy6Var.c = null;
                    aVar.c.add(uy6Var);
                }
            }
            return;
        }
        nf6.i("callback must not be null");
    }

    @Override
    public final void e(ml9 ml9Var) {
        ((rk9) this.b).e(ml9Var);
    }

    public final void e0(int i) {
        try {
            ihe iheVar = (ihe) this.b;
            Parcel R = iheVar.R();
            R.writeInt(i);
            iheVar.V(R, 16);
        } catch (RemoteException e) {
            g7d.k(e);
        }
    }

    @Override
    public final Closeable f(MediaExtractor mediaExtractor) {
        mediaExtractor.setDataSource((String) this.b);
        return null;
    }

    public final List f0(CharSequence charSequence) {
        charSequence.getClass();
        yua yuaVar = new yua((u59) this.c, this, charSequence);
        ArrayList arrayList = new ArrayList();
        while (yuaVar.hasNext()) {
            arrayList.add((String) yuaVar.next());
        }
        return DesugarCollections.unmodifiableList(arrayList);
    }

    @Override
    public final void g() {
        ((ye8) this.b).run();
    }

    public final void g0(uy6 uy6Var) {
        if (uy6Var != null) {
            if (!((Set) this.c).remove(uy6Var)) {
                Log.w("MediaControllerCompat", "the callback has never been registered");
                return;
            }
            try {
                ((a) this.b).b(uy6Var);
                return;
            } finally {
                uy6Var.f(null);
            }
        }
        nf6.i("callback must not be null");
    }

    @Override
    public final Object mo11get() {
        switch (this.a) {
            case 11:
                return new ak7((Context) ((nz3) this.b).b, (n17) ((y33) this.c).mo11get());
            default:
                return new lfa((oxb) ((c29) this.b).mo11get(), (vic) ((c29) this.c).mo11get());
        }
    }

    @Override
    public final boolean h() {
        return ((rk9) this.b).d1();
    }

    public final void i(yr4 yr4Var, boolean z) {
        bt4 bt4Var = (bt4) this.b;
        Context context = bt4Var.w.b;
        yr4 yr4Var2 = bt4Var.y;
        if (yr4Var2 != null) {
            yr4Var2.p().o.i(yr4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            qkc.c();
        }
    }

    @Override
    public final java.lang.Object k(defpackage.fp4 r5, defpackage.wy2 r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sp4.k(fp4, wy2):java.lang.Object");
    }

    public final void m(yr4 yr4Var, boolean z) {
        yr4 yr4Var2 = ((bt4) this.b).y;
        if (yr4Var2 != null) {
            yr4Var2.p().o.m(yr4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            qkc.c();
        }
    }

    @Override
    public final void n() {
        tb tbVar = ((jh8) this.c).R0;
        if (tbVar != null) {
            tbVar.invalidate();
        }
    }

    public final void o(yr4 yr4Var, boolean z) {
        yr4 yr4Var2 = ((bt4) this.b).y;
        if (yr4Var2 != null) {
            yr4Var2.p().o.o(yr4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            qkc.c();
        }
    }

    @Override
    public final void onError(llc llcVar, Exception exc) {
        SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.c;
        int i = secretMediaViewer.a0;
        if (i > 0) {
            secretMediaViewer.a0 = i - 1;
            ol.e3(new zo9(this, (File) this.b, (byte) 23), 100L);
            return;
        }
        ue4.g(exc, true);
    }

    @Override
    public final void onRenderedFirstFrame() {
        SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.c;
        if (!secretMediaViewer.b0) {
            secretMediaViewer.b0 = true;
            secretMediaViewer.e.invalidate();
        }
    }

    @Override
    public final void onStateChanged(boolean z, int i) {
        SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.c;
        h3a h3aVar = secretMediaViewer.h1;
        if (secretMediaViewer.E != null && secretMediaViewer.g0 != null) {
            ol.r(h3aVar);
            ol.d3(h3aVar);
            if (i != 4 && i != 1) {
                try {
                    secretMediaViewer.b.getWindow().addFlags(128);
                } catch (Exception e) {
                    ue4.g(e, true);
                }
            } else {
                try {
                    secretMediaViewer.b.getWindow().clearFlags(128);
                } catch (Exception e2) {
                    ue4.g(e2, true);
                }
            }
            if (i == 3 && secretMediaViewer.x.getVisibility() != 0) {
                secretMediaViewer.x.setVisibility(0);
            }
            if (secretMediaViewer.E.c0() && i != 4) {
                if (!secretMediaViewer.F) {
                    secretMediaViewer.F = true;
                }
            } else if (secretMediaViewer.F) {
                secretMediaViewer.F = false;
                if (i == 4) {
                    secretMediaViewer.I = true;
                    if (secretMediaViewer.J) {
                        secretMediaViewer.c(true, !secretMediaViewer.p1);
                        return;
                    }
                    secretMediaViewer.E.p0(0L, false);
                    secretMediaViewer.E.g0();
                }
            }
        }
    }

    @Override
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        return false;
    }

    @Override
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
        float f2;
        ux uxVar = ((SecretMediaViewer) this.c).x;
        if (uxVar != null) {
            if (i2 == 0) {
                f2 = 1.0f;
            } else {
                f2 = (i * f) / i2;
            }
            uxVar.a(f2, 0);
        }
    }

    @Override
    public final void p(int i, int i2) {
        ((rk9) this.b).o1(i, i2);
    }

    @Override
    public final boolean q() {
        return false;
    }

    @Override
    public final boolean r(float f) {
        return false;
    }

    @Override
    public final void s(ml9 ml9Var, int i, int i2) {
        yrb E0;
        rk9 rk9Var = (rk9) this.b;
        if (!((sk9) this.c).d && i != i2 && (E0 = rk9Var.E0()) != null) {
            if (!E0.w() || E0.W != rk9Var.S0()) {
                ml9Var.post(new g01(this, ml9Var, i2, E0, rk9Var, i));
            }
        }
    }

    @Override
    public final Task then(Object obj) {
        ?? r3;
        Closeable closeable;
        Void r9 = (Void) obj;
        gd1 gd1Var = (gd1) this.c;
        JSONObject jSONObject = (JSONObject) ((e23) ((n17) this.b).d).a.submit(new tk(this, (byte) 3)).get();
        Closeable closeable2 = null;
        if (jSONObject != null) {
            tga b0 = ((xt8) gd1Var.d).b0(jSONObject);
            hf9 hf9Var = (hf9) gd1Var.e;
            long j = b0.c;
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", "Writing settings to cache file...", null);
            }
            try {
                jSONObject.put("expires_at", j);
                r3 = new FileWriter((File) hf9Var.b);
                try {
                    try {
                        r3.write(jSONObject.toString());
                        r3.flush();
                        closeable = r3;
                    } catch (Throwable th) {
                        th = th;
                        closeable2 = r3;
                        yo2.b(closeable2, "Failed to close settings writer.");
                        throw th;
                    }
                } catch (Exception e) {
                    e = e;
                    Log.e("FirebaseCrashlytics", "Failed to cache settings", e);
                    closeable = r3;
                    yo2.b(closeable, "Failed to close settings writer.");
                    gd1.f("Loaded settings: ", jSONObject);
                    String str = ((nha) gd1Var.c).f;
                    SharedPreferences.Editor edit = ((Context) gd1Var.b).getSharedPreferences("com.google.firebase.crashlytics", 0).edit();
                    r3 = "existing_instance_identifier";
                    edit.putString("existing_instance_identifier", str);
                    edit.apply();
                    ((AtomicReference) gd1Var.g).set(b0);
                    ((TaskCompletionSource) ((AtomicReference) gd1Var.h).get()).trySetResult(b0);
                    return Tasks.forResult(null);
                }
            } catch (Exception e2) {
                e = e2;
                r3 = 0;
            } catch (Throwable th2) {
                th = th2;
                yo2.b(closeable2, "Failed to close settings writer.");
                throw th;
            }
            yo2.b(closeable, "Failed to close settings writer.");
            gd1.f("Loaded settings: ", jSONObject);
            String str2 = ((nha) gd1Var.c).f;
            SharedPreferences.Editor edit2 = ((Context) gd1Var.b).getSharedPreferences("com.google.firebase.crashlytics", 0).edit();
            r3 = "existing_instance_identifier";
            edit2.putString("existing_instance_identifier", str2);
            edit2.apply();
            ((AtomicReference) gd1Var.g).set(b0);
            ((TaskCompletionSource) ((AtomicReference) gd1Var.h).get()).trySetResult(b0);
        }
        return Tasks.forResult(null);
    }

    public final String toString() {
        switch (this.a) {
            case 14:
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
    public final void v() {
        jh8 jh8Var = (jh8) this.c;
        if (jh8Var.e1) {
            jh8Var.e1 = false;
            return;
        }
        jh8Var.n1.b(1);
        jh8Var.s((t11) t11.a.get(0));
    }

    @Override
    public final void w(String str) {
        ((pic) this.b).a(str);
    }

    @Override
    public final boolean x() {
        boolean z;
        jh8 jh8Var = (jh8) this.c;
        if (jh8Var.M0 == null) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            jh8Var.v0(null, true);
        }
        return z;
    }

    @Override
    public final boolean z(ml9 ml9Var) {
        return false;
    }

    @Override
    public final void onRenderedFirstFrame(bk bkVar) {
    }

    @Override
    public final void G() {
    }

    @Override
    public final void S1() {
    }

    @Override
    public final void V() {
    }

    @Override
    public final void u() {
    }

    @Override
    public final void E1(float f) {
    }

    @Override
    public final void H0(float f) {
    }

    @Override
    public final void P1(float f) {
    }

    @Override
    public final void Z1(float f) {
    }

    @Override
    public final void c1(long j) {
    }

    @Override
    public final void e1(boolean z) {
    }

    @Override
    public final void g2(long j) {
    }

    @Override
    public final void j(int i) {
    }

    @Override
    public final void l(boolean z) {
    }

    @Override
    public final void m0(float f) {
    }

    @Override
    public final void onSeekFinished(bk bkVar) {
    }

    @Override
    public final void onSeekStarted(bk bkVar) {
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    @Override
    public final void s1(float f) {
    }

    @Override
    public final void t(float f) {
    }

    @Override
    public final void v0(boolean z) {
    }

    @Override
    public final void y(float f) {
    }

    @Override
    public final void B0(float f, int i) {
    }

    @Override
    public final void C(long j, boolean z) {
    }

    @Override
    public final void O1(float f, int i) {
    }

    @Override
    public final void b2(int i, long j) {
    }

    @Override
    public final void p1(float f, int i) {
    }

    public sp4(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public sp4(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public sp4(Object obj) {
        this.a = (byte) 14;
        this.c = obj;
        this.b = new ArrayList();
    }

    public sp4(ihe iheVar) {
        this.a = (byte) 2;
        u2f.h(iheVar);
        this.b = iheVar;
    }

    public sp4(bt4 bt4Var) {
        this.a = (byte) 1;
        this.b = bt4Var;
        this.c = new CopyOnWriteArrayList();
    }

    public sp4(tx4 tx4Var) {
        this.a = (byte) 21;
        this.b = tx4Var;
        ArrayList arrayList = new ArrayList();
        this.c = arrayList;
        arrayList.add(new ux4(tx4Var, new int[]{1}));
    }

    public sp4(r08 r08Var) {
        this.a = (byte) 15;
        this.b = r08Var;
    }

    public sp4(ni8 ni8Var) {
        this.a = (byte) 18;
        this.c = ni8Var;
        this.b = new u58(this, (byte) 26);
    }

    public sp4() {
        this.a = (byte) 4;
        this.b = new HashMap();
    }

    public sp4(u59 u59Var) {
        this.a = (byte) 28;
        al1 al1Var = al1.f;
        this.c = u59Var;
        this.b = al1Var;
    }

    public sp4(byte b) {
        this.a = b;
    }

    public sp4(int i, int i2) {
        this.a = (byte) 3;
        this.b = new int[]{i, i2};
        this.c = new float[]{0.0f, 1.0f};
    }

    public sp4(Context context, MediaSessionCompat$Token mediaSessionCompat$Token) {
        this.a = (byte) 8;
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
        nf6.i("sessionToken must not be null");
        throw null;
    }

    public sp4(int i, int i2, int i3) {
        this.a = (byte) 3;
        this.b = new int[]{i, i2, i3};
        this.c = new float[]{0.0f, 0.5f, 1.0f};
    }

    public sp4(se9 se9Var, int[] iArr) {
        this.a = (byte) 13;
        this.b = is5.q(se9Var);
        this.c = iArr;
    }
}
