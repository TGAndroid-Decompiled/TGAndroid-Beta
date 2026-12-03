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
public final class up4 implements gp4, yf9, e29, ayb, t49, wa6, ml9, klc, d29, SuccessContinuation, jdb {
    public final byte a;
    public Object b;
    public Object c;

    public up4(ArrayList arrayList, ArrayList arrayList2) {
        this.a = (byte) 3;
        int size = arrayList.size();
        this.b = new int[size];
        this.c = new float[size];
        for (int i = 0; i < size; i++) {
            ((int[]) this.b)[i] = ((Integer) arrayList.get(i)).intValue();
            ((float[]) this.c)[i] = ((Float) arrayList2.get(i)).floatValue();
        }
    }

    public static up4 Y(int i, boolean z, byte[] bArr, byte[] bArr2) {
        int i2;
        byte[] byteArray;
        up4 up4Var = new up4((byte) 10);
        if (bArr != null && bArr.length != 0) {
            if (z) {
                i2 = 8;
            } else {
                i2 = 0;
            }
            if (i != 1) {
                if (i != 2) {
                    return up4Var;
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
                up4Var.b = serializedData3.toByteArray();
                serializedData3.cleanup();
                SerializedData serializedData4 = new SerializedData();
                serializedData4.writeBytes(o2, 0, 8);
                serializedData4.writeBytes(o, 8, 16);
                serializedData4.writeBytes(o2, 24, 8);
                up4Var.c = serializedData4.toByteArray();
                serializedData4.cleanup();
                return up4Var;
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
            up4Var.b = serializedData9.toByteArray();
            serializedData9.cleanup();
            SerializedData serializedData10 = new SerializedData();
            serializedData10.writeBytes(n, 8, 12);
            serializedData10.writeBytes(n2, 0, 8);
            serializedData10.writeBytes(n3, 16, 4);
            serializedData10.writeBytes(n4, 0, 8);
            up4Var.c = serializedData10.toByteArray();
            serializedData10.cleanup();
            return up4Var;
        }
        up4Var.c = null;
        up4Var.b = null;
        return up4Var;
    }

    @Override
    public final void A(u49 u49Var) {
        pl.D2(u49Var);
        ((Runnable) this.c).run();
    }

    @Override
    public final void B() {
        kh8 kh8Var = (kh8) this.c;
        kh8Var.z0.a.i();
        kh8Var.f1.setViewHidden(false);
    }

    @Override
    public final void E() {
        kh8 kh8Var = (kh8) this.c;
        if (kh8Var.M0 != null) {
            kh8Var.v0(null, true);
        }
        kh8Var.f1.setViewHidden(true);
    }

    @Override
    public final boolean F(nl9 nl9Var) {
        return false;
    }

    public final void H(as4 as4Var, boolean z) {
        as4 as4Var2 = ((dt4) this.b).y;
        if (as4Var2 != null) {
            as4Var2.p().o.H(as4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            rkc.c();
        }
    }

    public final void I(as4 as4Var, boolean z) {
        as4 as4Var2 = ((dt4) this.b).y;
        if (as4Var2 != null) {
            as4Var2.p().o.I(as4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            rkc.c();
        }
    }

    public final void J(as4 as4Var, boolean z) {
        dt4 dt4Var = (dt4) this.b;
        Context context = dt4Var.w.b;
        as4 as4Var2 = dt4Var.y;
        if (as4Var2 != null) {
            as4Var2.p().o.J(as4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            rkc.c();
        }
    }

    @Override
    public final void K() {
        ((gg9) this.b).e((hg9) this.c);
    }

    public final void L(as4 as4Var, boolean z) {
        as4 as4Var2 = ((dt4) this.b).y;
        if (as4Var2 != null) {
            as4Var2.p().o.L(as4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            rkc.c();
        }
    }

    @Override
    public final void M(CharSequence charSequence) {
        ((sk9) this.b).L0(charSequence);
    }

    public final void N(as4 as4Var, boolean z) {
        as4 as4Var2 = ((dt4) this.b).y;
        if (as4Var2 != null) {
            as4Var2.p().o.N(as4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            rkc.c();
        }
    }

    @Override
    public final void O(Editable editable) {
        ((tk9) this.c).i();
        ((sk9) this.b).B1();
    }

    @Override
    public final void P(nl9 nl9Var) {
        ((sk9) this.b).q();
    }

    public final void Q(as4 as4Var, Bundle bundle, boolean z) {
        as4 as4Var2 = ((dt4) this.b).y;
        if (as4Var2 != null) {
            as4Var2.p().o.Q(as4Var, bundle, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            rkc.c();
        }
    }

    public final void R(as4 as4Var, boolean z) {
        as4 as4Var2 = ((dt4) this.b).y;
        if (as4Var2 != null) {
            as4Var2.p().o.R(as4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            rkc.c();
        }
    }

    @Override
    public final boolean S(boolean z) {
        return false;
    }

    public final void T(as4 as4Var, boolean z) {
        as4 as4Var2 = ((dt4) this.b).y;
        if (as4Var2 != null) {
            as4Var2.p().o.T(as4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            rkc.c();
        }
    }

    public final void U(as4 as4Var, boolean z) {
        as4 as4Var2 = ((dt4) this.b).y;
        if (as4Var2 != null) {
            as4Var2.p().o.U(as4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            rkc.c();
        }
    }

    public final void W(int[] iArr, int i) {
        vx4 vx4Var = (vx4) this.b;
        if (i != 0) {
            int length = iArr.length - i;
            if (length > 0) {
                ArrayList arrayList = (ArrayList) this.c;
                if (i >= arrayList.size()) {
                    wx4 wx4Var = (wx4) a10.g(1, arrayList);
                    for (int size = arrayList.size(); size <= i; size++) {
                        wx4Var = wx4Var.g(new wx4(vx4Var, new int[]{1, vx4Var.a[(size - 1) + (vx4Var.g ? 1 : 0)]}));
                        arrayList.add(wx4Var);
                    }
                }
                wx4 wx4Var2 = (wx4) arrayList.get(i);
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
                            iArr4[i4] = vx4Var.c(iArr2[i4], 1);
                        }
                        wx4 wx4Var3 = new wx4(vx4Var, iArr4);
                        if (vx4Var.equals(wx4Var2.a)) {
                            if (!wx4Var2.e()) {
                                wx4 wx4Var4 = vx4Var.c;
                                int b = vx4Var.b(wx4Var2.c(wx4Var2.d()));
                                while (wx4Var3.d() >= wx4Var2.d() && !wx4Var3.e()) {
                                    int d = wx4Var3.d() - wx4Var2.d();
                                    int c = vx4Var.c(wx4Var3.c(wx4Var3.d()), b);
                                    wx4 h = wx4Var2.h(d, c);
                                    wx4Var4 = wx4Var4.a(vx4Var.a(d, c));
                                    wx4Var3 = wx4Var3.a(h);
                                }
                                int[] iArr5 = new wx4[]{wx4Var4, wx4Var3}[1].b;
                                int length3 = i - iArr5.length;
                                for (int i5 = 0; i5 < length3; i5++) {
                                    iArr[length + i5] = 0;
                                }
                                System.arraycopy(iArr5, 0, iArr, length + length3, iArr5.length);
                                return;
                            }
                            pf6.i("Divide by 0");
                            return;
                        }
                        pf6.i("GenericGFPolys do not have same GenericGF field");
                        return;
                    }
                    zf8.d();
                    return;
                }
                zf8.d();
                return;
            }
            pf6.i("No data bytes provided");
            return;
        }
        pf6.i("No error correction bytes");
    }

    @Override
    public final void X(boolean z, float f) {
        v58 v58Var = (v58) this.b;
        oi8 oi8Var = (oi8) this.c;
        mlc mlcVar = oi8Var.d;
        if (mlcVar != null) {
            long U = mlcVar.U();
            float max = 2.8f / ((float) Math.max(60L, U));
            long j = (((f / (1.0f - max)) * max) + f) * ((float) U);
            oi8Var.e = j;
            oi8Var.d.p0(j, !z);
            if (!z) {
                pl.r(v58Var);
                pl.f3(v58Var, 120L);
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
        ((ArrayList) this.b).add(x07.o(str, "=", valueOf, new StringBuilder(length + 1 + valueOf.length())));
    }

    public final at6 a0() {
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

    public final void b(as4 as4Var, boolean z) {
        as4 as4Var2 = ((dt4) this.b).y;
        if (as4Var2 != null) {
            as4Var2.p().o.b(as4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            rkc.c();
        }
    }

    public final void b0(String str, String str2) {
        boolean equals = "PHONE_VERIFICATION_NEEDED".equals(str);
        b68 b68Var = ((l58) this.c).a;
        if (equals) {
            b68Var.R1(true, str2, (pf7) this.b, this, b68Var.C1);
        } else {
            b68Var.Q1(true, false);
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
        ib8 ib8Var = (ib8) this.c;
        hib hibVar = ib8Var.e;
        hib.B1 = f;
        gib gibVar = hibVar.A0;
        if (gibVar != null) {
            gibVar.setSpeed(f);
        }
        ob8 ob8Var = ib8Var.x;
        int i = ob8.Y3;
        ob8Var.i1(z);
        if (z2 && actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack() != null) {
            actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().b(true);
        }
    }

    @Override
    public final void d() {
        ((gg9) this.b).d();
    }

    public final void d0(vy6 vy6Var) {
        if (vy6Var != null) {
            if (!((Set) this.c).add(vy6Var)) {
                Log.w("MediaControllerCompat", "the callback has already been registered");
                return;
            }
            Handler handler = new Handler();
            vy6Var.f(handler);
            a aVar = (a) this.b;
            aVar.a.registerCallback(vy6Var.a, handler);
            synchronized (aVar.b) {
                if (aVar.e.a() != null) {
                    vs6 vs6Var = new vs6(vy6Var);
                    aVar.d.put(vy6Var, vs6Var);
                    vy6Var.c = vs6Var;
                    try {
                        aVar.e.a().F(vs6Var);
                        vy6Var.e(13, null, null);
                    } catch (RemoteException e) {
                        Log.e("MediaControllerCompat", "Dead object in registerCallback.", e);
                    }
                } else {
                    vy6Var.c = null;
                    aVar.c.add(vy6Var);
                }
            }
            return;
        }
        pf6.i("callback must not be null");
    }

    @Override
    public final void e(nl9 nl9Var) {
        ((sk9) this.b).e(nl9Var);
    }

    public final void e0(int i) {
        try {
            ihe iheVar = (ihe) this.b;
            Parcel R = iheVar.R();
            R.writeInt(i);
            iheVar.V(R, 16);
        } catch (RemoteException e) {
            h7d.k(e);
        }
    }

    @Override
    public final Closeable f(MediaExtractor mediaExtractor) {
        mediaExtractor.setDataSource((String) this.b);
        return null;
    }

    public final List f0(CharSequence charSequence) {
        charSequence.getClass();
        zua zuaVar = new zua((v59) this.c, this, charSequence);
        ArrayList arrayList = new ArrayList();
        while (zuaVar.hasNext()) {
            arrayList.add((String) zuaVar.next());
        }
        return DesugarCollections.unmodifiableList(arrayList);
    }

    @Override
    public final void g() {
        ((ze8) this.b).run();
    }

    public final void g0(vy6 vy6Var) {
        if (vy6Var != null) {
            if (!((Set) this.c).remove(vy6Var)) {
                Log.w("MediaControllerCompat", "the callback has never been registered");
                return;
            }
            try {
                ((a) this.b).b(vy6Var);
                return;
            } finally {
                vy6Var.f(null);
            }
        }
        pf6.i("callback must not be null");
    }

    @Override
    public final Object mo11get() {
        switch (this.a) {
            case 11:
                return new bk7((Context) ((oz3) this.b).b, (p17) ((z33) this.c).mo11get());
            default:
                return new mfa((oxb) ((d29) this.b).mo11get(), (wic) ((d29) this.c).mo11get());
        }
    }

    @Override
    public final boolean h() {
        return ((sk9) this.b).d1();
    }

    public final void i(as4 as4Var, boolean z) {
        dt4 dt4Var = (dt4) this.b;
        Context context = dt4Var.w.b;
        as4 as4Var2 = dt4Var.y;
        if (as4Var2 != null) {
            as4Var2.p().o.i(as4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            rkc.c();
        }
    }

    @Override
    public final java.lang.Object k(defpackage.hp4 r5, defpackage.xy2 r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.up4.k(hp4, xy2):java.lang.Object");
    }

    public final void m(as4 as4Var, boolean z) {
        as4 as4Var2 = ((dt4) this.b).y;
        if (as4Var2 != null) {
            as4Var2.p().o.m(as4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            rkc.c();
        }
    }

    @Override
    public final void n() {
        tb tbVar = ((kh8) this.c).R0;
        if (tbVar != null) {
            tbVar.invalidate();
        }
    }

    public final void o(as4 as4Var, boolean z) {
        as4 as4Var2 = ((dt4) this.b).y;
        if (as4Var2 != null) {
            as4Var2.p().o.o(as4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            rkc.c();
        }
    }

    @Override
    public final void onError(mlc mlcVar, Exception exc) {
        SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.c;
        int i = secretMediaViewer.a0;
        if (i > 0) {
            secretMediaViewer.a0 = i - 1;
            pl.f3(new zo9(this, (File) this.b, (byte) 23), 100L);
            return;
        }
        ve4.g(exc, true);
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
        i3a i3aVar = secretMediaViewer.h1;
        if (secretMediaViewer.E != null && secretMediaViewer.g0 != null) {
            pl.r(i3aVar);
            pl.e3(i3aVar);
            if (i != 4 && i != 1) {
                try {
                    secretMediaViewer.b.getWindow().addFlags(128);
                } catch (Exception e) {
                    ve4.g(e, true);
                }
            } else {
                try {
                    secretMediaViewer.b.getWindow().clearFlags(128);
                } catch (Exception e2) {
                    ve4.g(e2, true);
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
        vx vxVar = ((SecretMediaViewer) this.c).x;
        if (vxVar != null) {
            if (i2 == 0) {
                f2 = 1.0f;
            } else {
                f2 = (i * f) / i2;
            }
            vxVar.a(f2, 0);
        }
    }

    @Override
    public final void p(int i, int i2) {
        ((sk9) this.b).o1(i, i2);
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
    public final void s(nl9 nl9Var, int i, int i2) {
        zrb E0;
        sk9 sk9Var = (sk9) this.b;
        if (!((tk9) this.c).d && i != i2 && (E0 = sk9Var.E0()) != null) {
            if (!E0.w() || E0.W != sk9Var.S0()) {
                nl9Var.post(new h01(this, nl9Var, i2, E0, sk9Var, i));
            }
        }
    }

    @Override
    public final Task then(Object obj) {
        ?? r3;
        Closeable closeable;
        Void r9 = (Void) obj;
        hd1 hd1Var = (hd1) this.c;
        JSONObject jSONObject = (JSONObject) ((f23) ((p17) this.b).d).a.submit(new uk(this, (byte) 3)).get();
        Closeable closeable2 = null;
        if (jSONObject != null) {
            uga b0 = ((yt8) hd1Var.d).b0(jSONObject);
            if9 if9Var = (if9) hd1Var.e;
            long j = b0.c;
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", "Writing settings to cache file...", null);
            }
            try {
                jSONObject.put("expires_at", j);
                r3 = new FileWriter((File) if9Var.b);
                try {
                    try {
                        r3.write(jSONObject.toString());
                        r3.flush();
                        closeable = r3;
                    } catch (Throwable th) {
                        th = th;
                        closeable2 = r3;
                        zo2.b(closeable2, "Failed to close settings writer.");
                        throw th;
                    }
                } catch (Exception e) {
                    e = e;
                    Log.e("FirebaseCrashlytics", "Failed to cache settings", e);
                    closeable = r3;
                    zo2.b(closeable, "Failed to close settings writer.");
                    hd1.f("Loaded settings: ", jSONObject);
                    String str = ((oha) hd1Var.c).f;
                    SharedPreferences.Editor edit = ((Context) hd1Var.b).getSharedPreferences("com.google.firebase.crashlytics", 0).edit();
                    r3 = "existing_instance_identifier";
                    edit.putString("existing_instance_identifier", str);
                    edit.apply();
                    ((AtomicReference) hd1Var.g).set(b0);
                    ((TaskCompletionSource) ((AtomicReference) hd1Var.h).get()).trySetResult(b0);
                    return Tasks.forResult(null);
                }
            } catch (Exception e2) {
                e = e2;
                r3 = 0;
            } catch (Throwable th2) {
                th = th2;
                zo2.b(closeable2, "Failed to close settings writer.");
                throw th;
            }
            zo2.b(closeable, "Failed to close settings writer.");
            hd1.f("Loaded settings: ", jSONObject);
            String str2 = ((oha) hd1Var.c).f;
            SharedPreferences.Editor edit2 = ((Context) hd1Var.b).getSharedPreferences("com.google.firebase.crashlytics", 0).edit();
            r3 = "existing_instance_identifier";
            edit2.putString("existing_instance_identifier", str2);
            edit2.apply();
            ((AtomicReference) hd1Var.g).set(b0);
            ((TaskCompletionSource) ((AtomicReference) hd1Var.h).get()).trySetResult(b0);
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
        kh8 kh8Var = (kh8) this.c;
        if (kh8Var.e1) {
            kh8Var.e1 = false;
            return;
        }
        kh8Var.n1.b(1);
        kh8Var.s((u11) u11.a.get(0));
    }

    @Override
    public final void w(String str) {
        ((qic) this.b).a(str);
    }

    @Override
    public final boolean x() {
        boolean z;
        kh8 kh8Var = (kh8) this.c;
        if (kh8Var.M0 == null) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            kh8Var.v0(null, true);
        }
        return z;
    }

    @Override
    public final boolean z(nl9 nl9Var) {
        return false;
    }

    @Override
    public final void onRenderedFirstFrame(ck ckVar) {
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
    public final void onSeekFinished(ck ckVar) {
    }

    @Override
    public final void onSeekStarted(ck ckVar) {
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

    public up4(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public up4(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public up4(Object obj) {
        this.a = (byte) 14;
        this.c = obj;
        this.b = new ArrayList();
    }

    public up4(ihe iheVar) {
        this.a = (byte) 2;
        u2f.h(iheVar);
        this.b = iheVar;
    }

    public up4(dt4 dt4Var) {
        this.a = (byte) 1;
        this.b = dt4Var;
        this.c = new CopyOnWriteArrayList();
    }

    public up4(vx4 vx4Var) {
        this.a = (byte) 21;
        this.b = vx4Var;
        ArrayList arrayList = new ArrayList();
        this.c = arrayList;
        arrayList.add(new wx4(vx4Var, new int[]{1}));
    }

    public up4(s08 s08Var) {
        this.a = (byte) 15;
        this.b = s08Var;
    }

    public up4(oi8 oi8Var) {
        this.a = (byte) 18;
        this.c = oi8Var;
        this.b = new v58(this, (byte) 26);
    }

    public up4() {
        this.a = (byte) 4;
        this.b = new HashMap();
    }

    public up4(v59 v59Var) {
        this.a = (byte) 28;
        bl1 bl1Var = bl1.f;
        this.c = v59Var;
        this.b = bl1Var;
    }

    public up4(byte b) {
        this.a = b;
    }

    public up4(int i, int i2) {
        this.a = (byte) 3;
        this.b = new int[]{i, i2};
        this.c = new float[]{0.0f, 1.0f};
    }

    public up4(Context context, MediaSessionCompat$Token mediaSessionCompat$Token) {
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
        pf6.i("sessionToken must not be null");
        throw null;
    }

    public up4(int i, int i2, int i3) {
        this.a = (byte) 3;
        this.b = new int[]{i, i2, i3};
        this.c = new float[]{0.0f, 0.5f, 1.0f};
    }

    public up4(te9 te9Var, int[] iArr) {
        this.a = (byte) 13;
        this.b = ks5.q(te9Var);
        this.c = iArr;
    }
}
