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
public final class do4 implements pn4, gd9, jz8, gvb, x19, v86, ui9, kic, iz8, SuccessContinuation, mab {
    public final byte a;
    public Object b;
    public Object c;

    public do4(ArrayList arrayList, ArrayList arrayList2) {
        this.a = (byte) 3;
        int size = arrayList.size();
        this.b = new int[size];
        this.c = new float[size];
        for (int i = 0; i < size; i++) {
            ((int[]) this.b)[i] = ((Integer) arrayList.get(i)).intValue();
            ((float[]) this.c)[i] = ((Float) arrayList2.get(i)).floatValue();
        }
    }

    public static do4 Y(int i, boolean z, byte[] bArr, byte[] bArr2) {
        int i2;
        byte[] byteArray;
        do4 do4Var = new do4((byte) 10);
        if (bArr != null && bArr.length != 0) {
            if (z) {
                i2 = 8;
            } else {
                i2 = 0;
            }
            if (i != 1) {
                if (i != 2) {
                    return do4Var;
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
                do4Var.b = serializedData3.toByteArray();
                serializedData3.cleanup();
                SerializedData serializedData4 = new SerializedData();
                serializedData4.writeBytes(o2, 0, 8);
                serializedData4.writeBytes(o, 8, 16);
                serializedData4.writeBytes(o2, 24, 8);
                do4Var.c = serializedData4.toByteArray();
                serializedData4.cleanup();
                return do4Var;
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
            do4Var.b = serializedData9.toByteArray();
            serializedData9.cleanup();
            SerializedData serializedData10 = new SerializedData();
            serializedData10.writeBytes(n, 8, 12);
            serializedData10.writeBytes(n2, 0, 8);
            serializedData10.writeBytes(n3, 16, 4);
            serializedData10.writeBytes(n4, 0, 8);
            do4Var.c = serializedData10.toByteArray();
            serializedData10.cleanup();
            return do4Var;
        }
        do4Var.c = null;
        do4Var.b = null;
        return do4Var;
    }

    @Override
    public final void A() {
        ((od9) this.b).f((pd9) this.c);
    }

    @Override
    public final void B() {
        re8 re8Var = (re8) this.c;
        if (re8Var.I0 != null) {
            re8Var.t0(null, true);
        }
        re8Var.b1.setViewHidden(true);
    }

    @Override
    public final boolean E(vi9 vi9Var) {
        return false;
    }

    public final void G(jq4 jq4Var, boolean z) {
        jq4 jq4Var2 = ((mr4) this.b).y;
        if (jq4Var2 != null) {
            jq4Var2.p().o.G(jq4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            xjc.d();
        }
    }

    public final void H(jq4 jq4Var, boolean z) {
        jq4 jq4Var2 = ((mr4) this.b).y;
        if (jq4Var2 != null) {
            jq4Var2.p().o.H(jq4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            xjc.d();
        }
    }

    public final void I(jq4 jq4Var, boolean z) {
        jq4 jq4Var2 = ((mr4) this.b).y;
        if (jq4Var2 != null) {
            jq4Var2.p().o.I(jq4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            xjc.d();
        }
    }

    public final void J(jq4 jq4Var, boolean z) {
        jq4 jq4Var2 = ((mr4) this.b).y;
        if (jq4Var2 != null) {
            jq4Var2.p().o.J(jq4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            xjc.d();
        }
    }

    @Override
    public final void K(CharSequence charSequence) {
        ((zh9) this.b).L0(charSequence);
    }

    public final void L(jq4 jq4Var, boolean z) {
        mr4 mr4Var = (mr4) this.b;
        Context context = mr4Var.w.b;
        jq4 jq4Var2 = mr4Var.y;
        if (jq4Var2 != null) {
            jq4Var2.p().o.L(jq4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            xjc.d();
        }
    }

    @Override
    public final void M(Editable editable) {
        ((ai9) this.c).i();
        ((zh9) this.b).B1();
    }

    public final void N(jq4 jq4Var, boolean z) {
        jq4 jq4Var2 = ((mr4) this.b).y;
        if (jq4Var2 != null) {
            jq4Var2.p().o.N(jq4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            xjc.d();
        }
    }

    public final void O(jq4 jq4Var, boolean z) {
        jq4 jq4Var2 = ((mr4) this.b).y;
        if (jq4Var2 != null) {
            jq4Var2.p().o.O(jq4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            xjc.d();
        }
    }

    @Override
    public final void P(vi9 vi9Var) {
        ((zh9) this.b).n();
    }

    public final void Q(jq4 jq4Var, Bundle bundle, boolean z) {
        jq4 jq4Var2 = ((mr4) this.b).y;
        if (jq4Var2 != null) {
            jq4Var2.p().o.Q(jq4Var, bundle, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            xjc.d();
        }
    }

    public final void R(jq4 jq4Var, boolean z) {
        jq4 jq4Var2 = ((mr4) this.b).y;
        if (jq4Var2 != null) {
            jq4Var2.p().o.R(jq4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            xjc.d();
        }
    }

    @Override
    public final boolean S(boolean z) {
        return false;
    }

    public final void T(jq4 jq4Var, boolean z) {
        jq4 jq4Var2 = ((mr4) this.b).y;
        if (jq4Var2 != null) {
            jq4Var2.p().o.T(jq4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            xjc.d();
        }
    }

    public final void U(jq4 jq4Var, boolean z) {
        jq4 jq4Var2 = ((mr4) this.b).y;
        if (jq4Var2 != null) {
            jq4Var2.p().o.U(jq4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            xjc.d();
        }
    }

    public final void W(int[] iArr, int i) {
        dw4 dw4Var = (dw4) this.b;
        if (i != 0) {
            int length = iArr.length - i;
            if (length > 0) {
                ArrayList arrayList = (ArrayList) this.c;
                if (i >= arrayList.size()) {
                    ew4 ew4Var = (ew4) b10.g(1, arrayList);
                    for (int size = arrayList.size(); size <= i; size++) {
                        ew4Var = ew4Var.g(new ew4(dw4Var, new int[]{1, dw4Var.a[(size - 1) + (dw4Var.g ? 1 : 0)]}));
                        arrayList.add(ew4Var);
                    }
                }
                ew4 ew4Var2 = (ew4) arrayList.get(i);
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
                            iArr4[i4] = dw4Var.c(iArr2[i4], 1);
                        }
                        ew4 ew4Var3 = new ew4(dw4Var, iArr4);
                        if (dw4Var.equals(ew4Var2.a)) {
                            if (!ew4Var2.e()) {
                                ew4 ew4Var4 = dw4Var.c;
                                int b = dw4Var.b(ew4Var2.c(ew4Var2.d()));
                                while (ew4Var3.d() >= ew4Var2.d() && !ew4Var3.e()) {
                                    int d = ew4Var3.d() - ew4Var2.d();
                                    int c = dw4Var.c(ew4Var3.c(ew4Var3.d()), b);
                                    ew4 h = ew4Var2.h(d, c);
                                    ew4Var4 = ew4Var4.a(dw4Var.a(d, c));
                                    ew4Var3 = ew4Var3.a(h);
                                }
                                int[] iArr5 = new ew4[]{ew4Var4, ew4Var3}[1].b;
                                int length3 = i - iArr5.length;
                                for (int i5 = 0; i5 < length3; i5++) {
                                    iArr[length + i5] = 0;
                                }
                                System.arraycopy(iArr5, 0, iArr, length + length3, iArr5.length);
                                return;
                            }
                            no5.i("Divide by 0");
                            return;
                        }
                        no5.i("GenericGFPolys do not have same GenericGF field");
                        return;
                    }
                    vr8.c();
                    return;
                }
                vr8.c();
                return;
            }
            no5.i("No data bytes provided");
            return;
        }
        no5.i("No error correction bytes");
    }

    @Override
    public final void X(boolean z, float f) {
        z48 z48Var = (z48) this.b;
        vf8 vf8Var = (vf8) this.c;
        mic micVar = vf8Var.d;
        if (micVar != null) {
            long U = micVar.U();
            float max = 2.8f / ((float) Math.max(60L, U));
            long j = (((f / (1.0f - max)) * max) + f) * ((float) U);
            vf8Var.e = j;
            vf8Var.d.p0(j, !z);
            if (!z) {
                hm.r(z48Var);
                hm.d3(z48Var, 120L);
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
        ((ArrayList) this.b).add(ow6.o(str, "=", valueOf, new StringBuilder(length + 1 + valueOf.length())));
    }

    public final zq6 a0() {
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

    public final void b(jq4 jq4Var, boolean z) {
        jq4 jq4Var2 = ((mr4) this.b).y;
        if (jq4Var2 != null) {
            jq4Var2.p().o.b(jq4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            xjc.d();
        }
    }

    public final void b0(String str, String str2) {
        boolean equals = "PHONE_VERIFICATION_NEEDED".equals(str);
        j38 j38Var = ((u28) this.c).a;
        if (equals) {
            j38Var.R1(true, str2, (c97) this.b, this, j38Var.C1);
        } else {
            j38Var.Q1(true, false);
        }
    }

    @Override
    public final void c() {
        ((od9) this.b).c();
    }

    public final void c0(boolean z, boolean z2, float f) {
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) this.b;
        r88 r88Var = (r88) this.c;
        lfb lfbVar = r88Var.e;
        lfb.B1 = f;
        kfb kfbVar = lfbVar.A0;
        if (kfbVar != null) {
            kfbVar.setSpeed(f);
        }
        x88 x88Var = r88Var.x;
        int i = x88.U3;
        x88Var.g1(z);
        if (z2 && actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack() != null) {
            actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().b(true);
        }
    }

    @Override
    public final void d(String str) {
        ((rfc) this.b).a(str);
    }

    public final void d0(ww6 ww6Var) {
        if (ww6Var != null) {
            if (!((Set) this.c).add(ww6Var)) {
                Log.w("MediaControllerCompat", "the callback has already been registered");
                return;
            }
            Handler handler = new Handler();
            ww6Var.f(handler);
            a aVar = (a) this.b;
            aVar.a.registerCallback(ww6Var.a, handler);
            synchronized (aVar.b) {
                if (aVar.e.a() != null) {
                    uq6 uq6Var = new uq6(ww6Var);
                    aVar.d.put(ww6Var, uq6Var);
                    ww6Var.c = uq6Var;
                    try {
                        aVar.e.a().F(uq6Var);
                        ww6Var.e(13, null, null);
                    } catch (RemoteException e) {
                        Log.e("MediaControllerCompat", "Dead object in registerCallback.", e);
                    }
                } else {
                    ww6Var.c = null;
                    aVar.c.add(ww6Var);
                }
            }
            return;
        }
        no5.i("callback must not be null");
    }

    @Override
    public final void e(vi9 vi9Var) {
        ((zh9) this.b).e(vi9Var);
    }

    public final void e0(int i) {
        try {
            bee beeVar = (bee) this.b;
            Parcel R = beeVar.R();
            R.writeInt(i);
            beeVar.V(R, 16);
        } catch (RemoteException e) {
            w3d.k(e);
        }
    }

    public final List f0(CharSequence charSequence) {
        charSequence.getClass();
        csa csaVar = new csa((e29) this.c, this, charSequence);
        ArrayList arrayList = new ArrayList();
        while (csaVar.hasNext()) {
            arrayList.add((String) csaVar.next());
        }
        return DesugarCollections.unmodifiableList(arrayList);
    }

    @Override
    public final String g() {
        StringBuilder sb = new StringBuilder();
        sb.append((String) this.b);
        sb.append("|");
        File file = (File) this.c;
        sb.append(file.length());
        sb.append("|");
        sb.append(file.lastModified());
        return sb.toString();
    }

    public final void g0(ww6 ww6Var) {
        if (ww6Var != null) {
            if (!((Set) this.c).remove(ww6Var)) {
                Log.w("MediaControllerCompat", "the callback has never been registered");
                return;
            }
            try {
                ((a) this.b).b(ww6Var);
                return;
            } finally {
                ww6Var.f(null);
            }
        }
        no5.i("callback must not be null");
    }

    @Override
    public final Object mo4get() {
        switch (this.a) {
            case 11:
                return new zh7((Context) ((js5) this.b).a, (oz6) ((h33) this.c).mo4get());
            default:
                return new sca((uub) ((iz8) this.b).mo4get(), (xfc) ((iz8) this.c).mo4get());
        }
    }

    @Override
    public final boolean h() {
        return ((zh9) this.b).d1();
    }

    @Override
    public final Closeable i(MediaExtractor mediaExtractor) {
        mediaExtractor.setDataSource((String) this.b);
        return null;
    }

    @Override
    public final java.lang.Object j(defpackage.qn4 r5, defpackage.fy2 r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.do4.j(qn4, fy2):java.lang.Object");
    }

    @Override
    public final boolean l() {
        return false;
    }

    @Override
    public final void m(int i, int i2) {
        ((zh9) this.b).o1(i, i2);
    }

    @Override
    public final boolean n(float f) {
        return false;
    }

    @Override
    public final void o() {
        ((hc8) this.b).run();
    }

    @Override
    public final void onError(mic micVar, Exception exc) {
        SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.c;
        int i = secretMediaViewer.a0;
        if (i > 0) {
            secretMediaViewer.a0 = i - 1;
            hm.d3(new op9(this, (File) this.b, (byte) 19), 100L);
            return;
        }
        fd4.g(exc, true);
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
        q0a q0aVar = secretMediaViewer.h1;
        if (secretMediaViewer.E != null && secretMediaViewer.g0 != null) {
            hm.r(q0aVar);
            hm.c3(q0aVar);
            if (i != 4 && i != 1) {
                try {
                    secretMediaViewer.b.getWindow().addFlags(128);
                } catch (Exception e) {
                    fd4.g(e, true);
                }
            } else {
                try {
                    secretMediaViewer.b.getWindow().clearFlags(128);
                } catch (Exception e2) {
                    fd4.g(e2, true);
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
        jy jyVar = ((SecretMediaViewer) this.c).x;
        if (jyVar != null) {
            if (i2 == 0) {
                f2 = 1.0f;
            } else {
                f2 = (i * f) / i2;
            }
            jyVar.a(f2, 0);
        }
    }

    @Override
    public final void q(vi9 vi9Var, int i, int i2) {
        cpb E0;
        zh9 zh9Var = (zh9) this.b;
        if (!((ai9) this.c).d && i != i2 && (E0 = zh9Var.E0()) != null) {
            if (!E0.w() || E0.W != zh9Var.S0()) {
                vi9Var.post(new i01(this, vi9Var, i2, E0, zh9Var, i));
            }
        }
    }

    @Override
    public final void r() {
        tb tbVar = ((re8) this.c).N0;
        if (tbVar != null) {
            tbVar.invalidate();
        }
    }

    @Override
    public final void t() {
        re8 re8Var = (re8) this.c;
        if (re8Var.a1) {
            re8Var.a1 = false;
            return;
        }
        re8Var.j1.b(1);
        re8Var.s((v11) v11.a.get(0));
    }

    @Override
    public final Task then(Object obj) {
        FileWriter fileWriter;
        Void r9 = (Void) obj;
        d19 d19Var = (d19) this.c;
        JSONObject jSONObject = (JSONObject) ((n13) ((oz6) this.b).d).a.submit(new ml(this, (byte) 3)).get();
        FileWriter fileWriter2 = null;
        if (jSONObject != null) {
            aea d0 = ((dr8) d19Var.d).d0(jSONObject);
            rk6 rk6Var = (rk6) d19Var.e;
            long j = d0.c;
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", "Writing settings to cache file...", null);
            }
            try {
                jSONObject.put("expires_at", j);
                fileWriter = new FileWriter((File) rk6Var.b);
                try {
                    try {
                        fileWriter.write(jSONObject.toString());
                        fileWriter.flush();
                    } catch (Exception e) {
                        e = e;
                        Log.e("FirebaseCrashlytics", "Failed to cache settings", e);
                        po2.b(fileWriter, "Failed to close settings writer.");
                        d19.e("Loaded settings: ", jSONObject);
                        String str = ((uea) d19Var.c).f;
                        SharedPreferences.Editor edit = ((Context) d19Var.b).getSharedPreferences("com.google.firebase.crashlytics", 0).edit();
                        edit.putString("existing_instance_identifier", str);
                        edit.apply();
                        d19Var.a.set(d0);
                        ((TaskCompletionSource) ((AtomicReference) d19Var.h).get()).trySetResult(d0);
                        return Tasks.forResult(null);
                    }
                } catch (Throwable th) {
                    th = th;
                    fileWriter2 = fileWriter;
                    po2.b(fileWriter2, "Failed to close settings writer.");
                    throw th;
                }
            } catch (Exception e2) {
                e = e2;
                fileWriter = null;
            } catch (Throwable th2) {
                th = th2;
                po2.b(fileWriter2, "Failed to close settings writer.");
                throw th;
            }
            po2.b(fileWriter, "Failed to close settings writer.");
            d19.e("Loaded settings: ", jSONObject);
            String str2 = ((uea) d19Var.c).f;
            SharedPreferences.Editor edit2 = ((Context) d19Var.b).getSharedPreferences("com.google.firebase.crashlytics", 0).edit();
            edit2.putString("existing_instance_identifier", str2);
            edit2.apply();
            d19Var.a.set(d0);
            ((TaskCompletionSource) ((AtomicReference) d19Var.h).get()).trySetResult(d0);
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
    public final boolean u() {
        boolean z;
        re8 re8Var = (re8) this.c;
        if (re8Var.I0 == null) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            re8Var.t0(null, true);
        }
        return z;
    }

    @Override
    public final boolean v(vi9 vi9Var) {
        return false;
    }

    public final void w(jq4 jq4Var, boolean z) {
        mr4 mr4Var = (mr4) this.b;
        Context context = mr4Var.w.b;
        jq4 jq4Var2 = mr4Var.y;
        if (jq4Var2 != null) {
            jq4Var2.p().o.w(jq4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            xjc.d();
        }
    }

    @Override
    public final void x() {
        re8 re8Var = (re8) this.c;
        re8Var.v0.a.a();
        re8Var.b1.setViewHidden(false);
    }

    @Override
    public final void z(y19 y19Var) {
        hm.B2(y19Var);
        ((Runnable) this.c).run();
    }

    @Override
    public final void onRenderedFirstFrame(uk ukVar) {
    }

    @Override
    public final void F() {
    }

    @Override
    public final void S1() {
    }

    @Override
    public final void V() {
    }

    @Override
    public final void p() {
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
    public final void f(int i) {
    }

    @Override
    public final void g2(long j) {
    }

    @Override
    public final void k(boolean z) {
    }

    @Override
    public final void m0(float f) {
    }

    @Override
    public final void onSeekFinished(uk ukVar) {
    }

    @Override
    public final void onSeekStarted(uk ukVar) {
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    @Override
    public final void s(float f) {
    }

    @Override
    public final void s1(float f) {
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

    public do4(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public do4(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public do4(Object obj) {
        this.a = (byte) 14;
        this.c = obj;
        this.b = new ArrayList();
    }

    public do4(bee beeVar) {
        this.a = (byte) 2;
        hze.h(beeVar);
        this.b = beeVar;
    }

    public do4(mr4 mr4Var) {
        this.a = (byte) 1;
        this.b = mr4Var;
        this.c = new CopyOnWriteArrayList();
    }

    public do4(dw4 dw4Var) {
        this.a = (byte) 21;
        this.b = dw4Var;
        ArrayList arrayList = new ArrayList();
        this.c = arrayList;
        arrayList.add(new ew4(dw4Var, new int[]{1}));
    }

    public do4(by7 by7Var) {
        this.a = (byte) 15;
        this.b = by7Var;
    }

    public do4(vf8 vf8Var) {
        this.a = (byte) 18;
        this.c = vf8Var;
        this.b = new z48(this, (byte) 24);
    }

    public do4() {
        this.a = (byte) 4;
        this.b = new HashMap();
    }

    public do4(e29 e29Var) {
        this.a = (byte) 28;
        zk1 zk1Var = zk1.f;
        this.c = e29Var;
        this.b = zk1Var;
    }

    public do4(byte b) {
        this.a = b;
    }

    public do4(int i, int i2) {
        this.a = (byte) 3;
        this.b = new int[]{i, i2};
        this.c = new float[]{0.0f, 1.0f};
    }

    public do4(Context context, MediaSessionCompat$Token mediaSessionCompat$Token) {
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
        no5.i("sessionToken must not be null");
        throw null;
    }

    public do4(int i, int i2, int i3) {
        this.a = (byte) 3;
        this.b = new int[]{i, i2, i3};
        this.c = new float[]{0.0f, 0.5f, 1.0f};
    }

    public do4(bc9 bc9Var, int[] iArr) {
        this.a = (byte) 13;
        this.b = kq5.q(bc9Var);
        this.c = iArr;
    }
}
