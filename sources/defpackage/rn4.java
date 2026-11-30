package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.SurfaceTexture;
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
public final class rn4 implements jn4, wc9, az8, uub, p19, a86, li9, zhc, zy8, SuccessContinuation {
    public final byte a;
    public Object b;
    public Object c;

    public rn4(ArrayList arrayList, ArrayList arrayList2) {
        this.a = (byte) 4;
        int size = arrayList.size();
        this.b = new int[size];
        this.c = new float[size];
        for (int i = 0; i < size; i++) {
            ((int[]) this.b)[i] = ((Integer) arrayList.get(i)).intValue();
            ((float[]) this.c)[i] = ((Float) arrayList2.get(i)).floatValue();
        }
    }

    public static rn4 S(int i, boolean z, byte[] bArr, byte[] bArr2) {
        int i2;
        byte[] byteArray;
        rn4 rn4Var = new rn4((byte) 11);
        if (bArr != null && bArr.length != 0) {
            if (z) {
                i2 = 8;
            } else {
                i2 = 0;
            }
            if (i != 1) {
                if (i != 2) {
                    return rn4Var;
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
                rn4Var.b = serializedData3.toByteArray();
                serializedData3.cleanup();
                SerializedData serializedData4 = new SerializedData();
                serializedData4.writeBytes(o2, 0, 8);
                serializedData4.writeBytes(o, 8, 16);
                serializedData4.writeBytes(o2, 24, 8);
                rn4Var.c = serializedData4.toByteArray();
                serializedData4.cleanup();
                return rn4Var;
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
            rn4Var.b = serializedData9.toByteArray();
            serializedData9.cleanup();
            SerializedData serializedData10 = new SerializedData();
            serializedData10.writeBytes(n, 8, 12);
            serializedData10.writeBytes(n2, 0, 8);
            serializedData10.writeBytes(n3, 16, 4);
            serializedData10.writeBytes(n4, 0, 8);
            rn4Var.c = serializedData10.toByteArray();
            serializedData10.cleanup();
            return rn4Var;
        }
        rn4Var.c = null;
        rn4Var.b = null;
        return rn4Var;
    }

    @Override
    public final void A(q19 q19Var) {
        gl.C2(q19Var);
        ((Runnable) this.c).run();
    }

    public final void B(eq4 eq4Var, boolean z) {
        eq4 eq4Var2 = ((hr4) this.b).y;
        if (eq4Var2 != null) {
            eq4Var2.p().o.B(eq4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            wtb.o();
        }
    }

    @Override
    public final boolean E() {
        boolean z;
        he8 he8Var = (he8) this.c;
        if (he8Var.C0 == null) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            he8Var.t0(null, true);
        }
        return z;
    }

    @Override
    public final boolean F(mi9 mi9Var) {
        return false;
    }

    @Override
    public final void H() {
        ((ed9) this.b).f((fd9) this.c);
    }

    public final void I(eq4 eq4Var, boolean z) {
        eq4 eq4Var2 = ((hr4) this.b).y;
        if (eq4Var2 != null) {
            eq4Var2.p().o.I(eq4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            wtb.o();
        }
    }

    public final void J(eq4 eq4Var, Bundle bundle, boolean z) {
        eq4 eq4Var2 = ((hr4) this.b).y;
        if (eq4Var2 != null) {
            eq4Var2.p().o.J(eq4Var, bundle, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            wtb.o();
        }
    }

    public final void K(eq4 eq4Var, boolean z) {
        eq4 eq4Var2 = ((hr4) this.b).y;
        if (eq4Var2 != null) {
            eq4Var2.p().o.K(eq4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            wtb.o();
        }
    }

    public final void L(eq4 eq4Var, boolean z) {
        eq4 eq4Var2 = ((hr4) this.b).y;
        if (eq4Var2 != null) {
            eq4Var2.p().o.L(eq4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            wtb.o();
        }
    }

    @Override
    public final void M(CharSequence charSequence) {
        ((rh9) this.b).L0(charSequence);
    }

    public final void N(eq4 eq4Var, boolean z) {
        eq4 eq4Var2 = ((hr4) this.b).y;
        if (eq4Var2 != null) {
            eq4Var2.p().o.N(eq4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            wtb.o();
        }
    }

    @Override
    public final void O() {
        he8 he8Var = (he8) this.c;
        he8Var.p0.a.f();
        he8Var.V0.setViewHidden(false);
    }

    public final void P(int[] iArr, int i) {
        iv4 iv4Var = (iv4) this.b;
        if (i != 0) {
            int length = iArr.length - i;
            if (length > 0) {
                ArrayList arrayList = (ArrayList) this.c;
                if (i >= arrayList.size()) {
                    jv4 jv4Var = (jv4) b00.g(1, arrayList);
                    for (int size = arrayList.size(); size <= i; size++) {
                        jv4Var = jv4Var.g(new jv4(iv4Var, new int[]{1, iv4Var.a[(size - 1) + (iv4Var.g ? 1 : 0)]}));
                        arrayList.add(jv4Var);
                    }
                }
                jv4 jv4Var2 = (jv4) arrayList.get(i);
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
                            iArr4[i4] = iv4Var.c(iArr2[i4], 1);
                        }
                        jv4 jv4Var3 = new jv4(iv4Var, iArr4);
                        if (iv4Var.equals(jv4Var2.a)) {
                            if (!jv4Var2.e()) {
                                jv4 jv4Var4 = iv4Var.c;
                                int b = iv4Var.b(jv4Var2.c(jv4Var2.d()));
                                while (jv4Var3.d() >= jv4Var2.d() && !jv4Var3.e()) {
                                    int d = jv4Var3.d() - jv4Var2.d();
                                    int c = iv4Var.c(jv4Var3.c(jv4Var3.d()), b);
                                    jv4 h = jv4Var2.h(d, c);
                                    jv4Var4 = jv4Var4.a(iv4Var.a(d, c));
                                    jv4Var3 = jv4Var3.a(h);
                                }
                                int[] iArr5 = new jv4[]{jv4Var4, jv4Var3}[1].b;
                                int length3 = i - iArr5.length;
                                for (int i5 = 0; i5 < length3; i5++) {
                                    iArr[length + i5] = 0;
                                }
                                System.arraycopy(iArr5, 0, iArr, length + length3, iArr5.length);
                                return;
                            }
                            kr5.i("Divide by 0");
                            return;
                        }
                        kr5.i("GenericGFPolys do not have same GenericGF field");
                        return;
                    }
                    q09.c();
                    return;
                }
                q09.c();
                return;
            }
            kr5.i("No data bytes provided");
            return;
        }
        kr5.i("No error correction bytes");
    }

    @Override
    public final void Q(Editable editable) {
        ((sh9) this.c).i();
        ((rh9) this.b).B1();
    }

    @Override
    public final void R() {
        he8 he8Var = (he8) this.c;
        if (he8Var.C0 != null) {
            he8Var.t0(null, true);
        }
        he8Var.V0.setViewHidden(true);
    }

    public final synchronized Map T() {
        Map map;
        map = (Map) this.c;
        if (map == null) {
            map = DesugarCollections.unmodifiableMap(new HashMap((HashMap) this.b));
            this.c = map;
        }
        return map;
    }

    @Override
    public final void U(mi9 mi9Var) {
        ((rh9) this.b).q();
    }

    @Override
    public final boolean W(boolean z) {
        return false;
    }

    @Override
    public final void X(boolean z, float f) {
        h58 h58Var = (h58) this.b;
        lf8 lf8Var = (lf8) this.c;
        bic bicVar = lf8Var.d;
        if (bicVar != null) {
            long U = bicVar.U();
            float max = 2.8f / ((float) Math.max(60L, U));
            long j = (((f / (1.0f - max)) * max) + f) * ((float) U);
            lf8Var.e = j;
            lf8Var.d.p0(j, !z);
            if (!z) {
                gl.r(h58Var);
                gl.e3(h58Var, 120L);
            }
        }
    }

    public final fq6 Y() {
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

    public final void Z(String str, String str2) {
        boolean equals = "PHONE_VERIFICATION_NEEDED".equals(str);
        z28 z28Var = ((k28) this.c).a;
        if (equals) {
            z28Var.Q1(true, str2, (vi7) this.b, this, z28Var.C1);
        } else {
            z28Var.P1(true, false);
        }
    }

    public final void a(Object obj, String str) {
        int length = str.length();
        String valueOf = String.valueOf(obj);
        ((ArrayList) this.b).add(uv6.o(str, "=", valueOf, new StringBuilder(length + 1 + valueOf.length())));
    }

    public final void a0(boolean z, boolean z2, float f) {
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) this.b;
        h88 h88Var = (h88) this.c;
        cfb cfbVar = h88Var.e;
        cfb.B1 = f;
        bfb bfbVar = cfbVar.A0;
        if (bfbVar != null) {
            bfbVar.setSpeed(f);
        }
        m88 m88Var = h88Var.x;
        int i = m88.O3;
        m88Var.g1(z);
        if (z2 && actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack() != null) {
            actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().b(true);
        }
    }

    public final void b(eq4 eq4Var, boolean z) {
        eq4 eq4Var2 = ((hr4) this.b).y;
        if (eq4Var2 != null) {
            eq4Var2.p().o.b(eq4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            wtb.o();
        }
    }

    public final void b0(cw6 cw6Var) {
        if (cw6Var != null) {
            if (!((Set) this.c).add(cw6Var)) {
                Log.w("MediaControllerCompat", "the callback has already been registered");
                return;
            }
            Handler handler = new Handler();
            cw6Var.f(handler);
            a aVar = (a) this.b;
            aVar.a.registerCallback(cw6Var.a, handler);
            synchronized (aVar.b) {
                if (aVar.e.a() != null) {
                    aq6 aq6Var = new aq6(cw6Var);
                    aVar.d.put(cw6Var, aq6Var);
                    cw6Var.c = aq6Var;
                    try {
                        aVar.e.a().F(aq6Var);
                        cw6Var.e(13, null, null);
                    } catch (RemoteException e) {
                        Log.e("MediaControllerCompat", "Dead object in registerCallback.", e);
                    }
                } else {
                    cw6Var.c = null;
                    aVar.c.add(cw6Var);
                }
            }
            return;
        }
        kr5.i("callback must not be null");
    }

    @Override
    public final void c() {
        ((ed9) this.b).c();
    }

    public final void c0(int i) {
        try {
            nde ndeVar = (nde) this.b;
            Parcel R = ndeVar.R();
            R.writeInt(i);
            ndeVar.V(R, 16);
        } catch (RemoteException e) {
            m6d.i(e);
        }
    }

    @Override
    public final void d(String str) {
        ((gfc) this.b).a(str);
    }

    public final List d0(CharSequence charSequence) {
        charSequence.getClass();
        tra traVar = new tra((t29) this.c, this, charSequence);
        ArrayList arrayList = new ArrayList();
        while (traVar.hasNext()) {
            arrayList.add((String) traVar.next());
        }
        return DesugarCollections.unmodifiableList(arrayList);
    }

    @Override
    public final void e(mi9 mi9Var) {
        ((rh9) this.b).e(mi9Var);
    }

    public final void e0(cw6 cw6Var) {
        if (cw6Var != null) {
            if (!((Set) this.c).remove(cw6Var)) {
                Log.w("MediaControllerCompat", "the callback has never been registered");
                return;
            }
            try {
                ((a) this.b).b(cw6Var);
                return;
            } finally {
                cw6Var.f(null);
            }
        }
        kr5.i("callback must not be null");
    }

    public final void f(eq4 eq4Var, boolean z) {
        hr4 hr4Var = (hr4) this.b;
        Context context = hr4Var.w.b;
        eq4 eq4Var2 = hr4Var.y;
        if (eq4Var2 != null) {
            eq4Var2.p().o.f(eq4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            wtb.o();
        }
    }

    @Override
    public final Object mo24get() {
        switch (this.a) {
            case 12:
                return new dh7((Context) ((or5) this.b).a, (vy6) ((k23) this.c).mo24get());
            default:
                return new mca((iub) ((zy8) this.b).mo24get(), (mfc) ((zy8) this.c).mo24get());
        }
    }

    public final void h(eq4 eq4Var, boolean z) {
        eq4 eq4Var2 = ((hr4) this.b).y;
        if (eq4Var2 != null) {
            eq4Var2.p().o.h(eq4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            wtb.o();
        }
    }

    @Override
    public final boolean i() {
        return ((rh9) this.b).d1();
    }

    @Override
    public final java.lang.Object k(defpackage.kn4 r10, defpackage.ix2 r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rn4.k(kn4, ix2):java.lang.Object");
    }

    @Override
    public final void l(int i, int i2) {
        ((rh9) this.b).o1(i, i2);
    }

    @Override
    public final boolean m() {
        return false;
    }

    @Override
    public final boolean n(float f) {
        return false;
    }

    public final void o(eq4 eq4Var, boolean z) {
        eq4 eq4Var2 = ((hr4) this.b).y;
        if (eq4Var2 != null) {
            eq4Var2.p().o.o(eq4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            wtb.o();
        }
    }

    @Override
    public final void onError(bic bicVar, Exception exc) {
        SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.c;
        int i = secretMediaViewer.a0;
        if (i > 0) {
            secretMediaViewer.a0 = i - 1;
            gl.e3(new ep9(this, (File) this.b, (byte) 21), 100L);
            return;
        }
        yc4.g(exc, true);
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
        i0a i0aVar = secretMediaViewer.h1;
        if (secretMediaViewer.E != null && secretMediaViewer.g0 != null) {
            gl.r(i0aVar);
            gl.d3(i0aVar);
            if (i != 4 && i != 1) {
                try {
                    secretMediaViewer.b.getWindow().addFlags(128);
                } catch (Exception e) {
                    yc4.g(e, true);
                }
            } else {
                try {
                    secretMediaViewer.b.getWindow().clearFlags(128);
                } catch (Exception e2) {
                    yc4.g(e2, true);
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
        ix ixVar = ((SecretMediaViewer) this.c).x;
        if (ixVar != null) {
            if (i2 == 0) {
                f2 = 1.0f;
            } else {
                f2 = (i * f) / i2;
            }
            ixVar.a(f2, 0);
        }
    }

    @Override
    public final void q() {
        ((yb8) this.b).run();
    }

    public final void r(eq4 eq4Var, boolean z) {
        eq4 eq4Var2 = ((hr4) this.b).y;
        if (eq4Var2 != null) {
            eq4Var2.p().o.r(eq4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            wtb.o();
        }
    }

    @Override
    public final void s(mi9 mi9Var, int i, int i2) {
        qob E0;
        rh9 rh9Var = (rh9) this.b;
        if (!((sh9) this.c).d && i != i2 && (E0 = rh9Var.E0()) != null) {
            if (!E0.w() || E0.W != rh9Var.S0()) {
                mi9Var.post(new jz0(this, mi9Var, i2, E0, rh9Var, i));
            }
        }
    }

    @Override
    public final Task then(Object obj) {
        FileWriter fileWriter;
        Void r9 = (Void) obj;
        v09 v09Var = (v09) this.c;
        JSONObject jSONObject = (JSONObject) ((r03) ((vy6) this.b).d).a.submit(new lk(this, (byte) 3)).get();
        FileWriter fileWriter2 = null;
        if (jSONObject != null) {
            uda c0 = ((gh9) v09Var.d).c0(jSONObject);
            wj6 wj6Var = (wj6) v09Var.e;
            long j = c0.c;
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", "Writing settings to cache file...", null);
            }
            try {
                jSONObject.put("expires_at", j);
                fileWriter = new FileWriter((File) wj6Var.b);
                try {
                    try {
                        fileWriter.write(jSONObject.toString());
                        fileWriter.flush();
                    } catch (Exception e) {
                        e = e;
                        Log.e("FirebaseCrashlytics", "Failed to cache settings", e);
                        sn2.b(fileWriter, "Failed to close settings writer.");
                        v09.e("Loaded settings: ", jSONObject);
                        String str = ((oea) v09Var.c).f;
                        SharedPreferences.Editor edit = ((Context) v09Var.b).getSharedPreferences("com.google.firebase.crashlytics", 0).edit();
                        edit.putString("existing_instance_identifier", str);
                        edit.apply();
                        v09Var.a.set(c0);
                        ((TaskCompletionSource) ((AtomicReference) v09Var.h).get()).trySetResult(c0);
                        return Tasks.forResult(null);
                    }
                } catch (Throwable th) {
                    th = th;
                    fileWriter2 = fileWriter;
                    sn2.b(fileWriter2, "Failed to close settings writer.");
                    throw th;
                }
            } catch (Exception e2) {
                e = e2;
                fileWriter = null;
            } catch (Throwable th2) {
                th = th2;
                sn2.b(fileWriter2, "Failed to close settings writer.");
                throw th;
            }
            sn2.b(fileWriter, "Failed to close settings writer.");
            v09.e("Loaded settings: ", jSONObject);
            String str2 = ((oea) v09Var.c).f;
            SharedPreferences.Editor edit2 = ((Context) v09Var.b).getSharedPreferences("com.google.firebase.crashlytics", 0).edit();
            edit2.putString("existing_instance_identifier", str2);
            edit2.apply();
            v09Var.a.set(c0);
            ((TaskCompletionSource) ((AtomicReference) v09Var.h).get()).trySetResult(c0);
        }
        return Tasks.forResult(null);
    }

    public final String toString() {
        switch (this.a) {
            case 15:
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
        sb sbVar = ((he8) this.c).H0;
        if (sbVar != null) {
            sbVar.invalidate();
        }
    }

    @Override
    public final void v() {
        he8 he8Var = (he8) this.c;
        if (he8Var.U0) {
            he8Var.U0 = false;
            return;
        }
        he8Var.d1.b(1);
        he8Var.s((w01) w01.a.get(0));
    }

    @Override
    public final boolean w(mi9 mi9Var) {
        return false;
    }

    public final void x(eq4 eq4Var, boolean z) {
        eq4 eq4Var2 = ((hr4) this.b).y;
        if (eq4Var2 != null) {
            eq4Var2.p().o.x(eq4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            wtb.o();
        }
    }

    public final void z(eq4 eq4Var, boolean z) {
        hr4 hr4Var = (hr4) this.b;
        Context context = hr4Var.w.b;
        eq4 eq4Var2 = hr4Var.y;
        if (eq4Var2 != null) {
            eq4Var2.p().o.z(eq4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            wtb.o();
        }
    }

    @Override
    public final void onRenderedFirstFrame(tj tjVar) {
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
    public final void b1(long j) {
    }

    @Override
    public final void e1(boolean z) {
    }

    @Override
    public final void g(int i) {
    }

    @Override
    public final void g2(long j) {
    }

    @Override
    public final void j(boolean z) {
    }

    @Override
    public final void m0(float f) {
    }

    @Override
    public final void onSeekFinished(tj tjVar) {
    }

    @Override
    public final void onSeekStarted(tj tjVar) {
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

    public rn4(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public rn4(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public rn4(Object obj) {
        this.a = (byte) 15;
        this.c = obj;
        this.b = new ArrayList();
    }

    public rn4(nde ndeVar) {
        this.a = (byte) 3;
        vye.h(ndeVar);
        this.b = ndeVar;
    }

    public rn4(hr4 hr4Var) {
        this.a = (byte) 2;
        this.b = hr4Var;
        this.c = new CopyOnWriteArrayList();
    }

    public rn4(iv4 iv4Var) {
        this.a = (byte) 22;
        this.b = iv4Var;
        ArrayList arrayList = new ArrayList();
        this.c = arrayList;
        arrayList.add(new jv4(iv4Var, new int[]{1}));
    }

    public rn4(qx7 qx7Var) {
        this.a = (byte) 16;
        this.b = qx7Var;
    }

    public rn4(lf8 lf8Var) {
        this.a = (byte) 19;
        this.c = lf8Var;
        this.b = new h58(this, (byte) 22);
    }

    public rn4() {
        this.a = (byte) 5;
        this.b = new HashMap();
    }

    public rn4(t29 t29Var) {
        this.a = (byte) 29;
        bk1 bk1Var = bk1.f;
        this.c = t29Var;
        this.b = bk1Var;
    }

    public rn4(byte b) {
        this.a = b;
    }

    public rn4(int i, int i2) {
        this.a = (byte) 4;
        this.b = new int[]{i, i2};
        this.c = new float[]{0.0f, 1.0f};
    }

    public rn4(Context context, MediaSessionCompat$Token mediaSessionCompat$Token) {
        this.a = (byte) 9;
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
        kr5.i("sessionToken must not be null");
        throw null;
    }

    public rn4(int i, int i2, int i3) {
        this.a = (byte) 4;
        this.b = new int[]{i, i2, i3};
        this.c = new float[]{0.0f, 0.5f, 1.0f};
    }

    public rn4(rb9 rb9Var, int[] iArr) {
        this.a = (byte) 14;
        this.b = op5.q(rb9Var);
        this.c = iArr;
    }
}
