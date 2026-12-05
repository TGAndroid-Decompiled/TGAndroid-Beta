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
public final class cq4 implements op4, dh9, l39, rzb, c69, gb6, sm9, zmc, k39, SuccessContinuation, yeb {
    public final byte a;
    public Object b;
    public Object c;

    public cq4(ArrayList arrayList, ArrayList arrayList2) {
        this.a = (byte) 3;
        int size = arrayList.size();
        this.b = new int[size];
        this.c = new float[size];
        for (int i = 0; i < size; i++) {
            ((int[]) this.b)[i] = ((Integer) arrayList.get(i)).intValue();
            ((float[]) this.c)[i] = ((Float) arrayList2.get(i)).floatValue();
        }
    }

    public static cq4 Y(int i, boolean z, byte[] bArr, byte[] bArr2) {
        int i2;
        byte[] byteArray;
        cq4 cq4Var = new cq4((byte) 10);
        if (bArr != null && bArr.length != 0) {
            if (z) {
                i2 = 8;
            } else {
                i2 = 0;
            }
            if (i != 1) {
                if (i != 2) {
                    return cq4Var;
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
                cq4Var.b = serializedData3.toByteArray();
                serializedData3.cleanup();
                SerializedData serializedData4 = new SerializedData();
                serializedData4.writeBytes(o2, 0, 8);
                serializedData4.writeBytes(o, 8, 16);
                serializedData4.writeBytes(o2, 24, 8);
                cq4Var.c = serializedData4.toByteArray();
                serializedData4.cleanup();
                return cq4Var;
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
            cq4Var.b = serializedData9.toByteArray();
            serializedData9.cleanup();
            SerializedData serializedData10 = new SerializedData();
            serializedData10.writeBytes(n, 8, 12);
            serializedData10.writeBytes(n2, 0, 8);
            serializedData10.writeBytes(n3, 16, 4);
            serializedData10.writeBytes(n4, 0, 8);
            cq4Var.c = serializedData10.toByteArray();
            serializedData10.cleanup();
            return cq4Var;
        }
        cq4Var.c = null;
        cq4Var.b = null;
        return cq4Var;
    }

    @Override
    public final boolean A() {
        boolean z;
        ri8 ri8Var = (ri8) this.c;
        if (ri8Var.M0 == null) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            ri8Var.v0(null, true);
        }
        return z;
    }

    public final void B(is4 is4Var, boolean z) {
        is4 is4Var2 = ((lt4) this.b).y;
        if (is4Var2 != null) {
            is4Var2.p().o.B(is4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            ucc.d();
        }
    }

    @Override
    public final void E() {
        ((lh9) this.b).e((mh9) this.c);
    }

    @Override
    public final boolean F(tm9 tm9Var) {
        return false;
    }

    @Override
    public final void H(d69 d69Var) {
        pl.D2(d69Var);
        ((Runnable) this.c).run();
    }

    public final void I(is4 is4Var, boolean z) {
        lt4 lt4Var = (lt4) this.b;
        Context context = lt4Var.w.b;
        is4 is4Var2 = lt4Var.y;
        if (is4Var2 != null) {
            is4Var2.p().o.I(is4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            ucc.d();
        }
    }

    @Override
    public final void J(CharSequence charSequence) {
        ((yl9) this.b).M0(charSequence);
    }

    @Override
    public final void K() {
        ri8 ri8Var = (ri8) this.c;
        ri8Var.z0.a.k();
        ri8Var.f1.setViewHidden(false);
    }

    public final void L(is4 is4Var, boolean z) {
        is4 is4Var2 = ((lt4) this.b).y;
        if (is4Var2 != null) {
            is4Var2.p().o.L(is4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            ucc.d();
        }
    }

    @Override
    public final void M(Editable editable) {
        ((zl9) this.c).i();
        ((yl9) this.b).C1();
    }

    public final void N(is4 is4Var, boolean z) {
        is4 is4Var2 = ((lt4) this.b).y;
        if (is4Var2 != null) {
            is4Var2.p().o.N(is4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            ucc.d();
        }
    }

    public final void O(is4 is4Var, Bundle bundle, boolean z) {
        is4 is4Var2 = ((lt4) this.b).y;
        if (is4Var2 != null) {
            is4Var2.p().o.O(is4Var, bundle, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            ucc.d();
        }
    }

    @Override
    public final void P(tm9 tm9Var) {
        ((yl9) this.b).q();
    }

    @Override
    public final void Q() {
        ri8 ri8Var = (ri8) this.c;
        if (ri8Var.M0 != null) {
            ri8Var.v0(null, true);
        }
        ri8Var.f1.setViewHidden(true);
    }

    @Override
    public final boolean R(boolean z) {
        return false;
    }

    public final void S(is4 is4Var, boolean z) {
        is4 is4Var2 = ((lt4) this.b).y;
        if (is4Var2 != null) {
            is4Var2.p().o.S(is4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            ucc.d();
        }
    }

    public final void T(is4 is4Var, boolean z) {
        is4 is4Var2 = ((lt4) this.b).y;
        if (is4Var2 != null) {
            is4Var2.p().o.T(is4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            ucc.d();
        }
    }

    public final void U(is4 is4Var, boolean z) {
        is4 is4Var2 = ((lt4) this.b).y;
        if (is4Var2 != null) {
            is4Var2.p().o.U(is4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            ucc.d();
        }
    }

    public final void W(int[] iArr, int i) {
        dy4 dy4Var = (dy4) this.b;
        if (i != 0) {
            int length = iArr.length - i;
            if (length > 0) {
                ArrayList arrayList = (ArrayList) this.c;
                if (i >= arrayList.size()) {
                    ey4 ey4Var = (ey4) a10.g(1, arrayList);
                    for (int size = arrayList.size(); size <= i; size++) {
                        ey4Var = ey4Var.g(new ey4(dy4Var, new int[]{1, dy4Var.a[(size - 1) + (dy4Var.g ? 1 : 0)]}));
                        arrayList.add(ey4Var);
                    }
                }
                ey4 ey4Var2 = (ey4) arrayList.get(i);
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
                            iArr4[i4] = dy4Var.c(iArr2[i4], 1);
                        }
                        ey4 ey4Var3 = new ey4(dy4Var, iArr4);
                        if (dy4Var.equals(ey4Var2.a)) {
                            if (!ey4Var2.e()) {
                                ey4 ey4Var4 = dy4Var.c;
                                int b = dy4Var.b(ey4Var2.c(ey4Var2.d()));
                                while (ey4Var3.d() >= ey4Var2.d() && !ey4Var3.e()) {
                                    int d = ey4Var3.d() - ey4Var2.d();
                                    int c = dy4Var.c(ey4Var3.c(ey4Var3.d()), b);
                                    ey4 h = ey4Var2.h(d, c);
                                    ey4Var4 = ey4Var4.a(dy4Var.a(d, c));
                                    ey4Var3 = ey4Var3.a(h);
                                }
                                int[] iArr5 = new ey4[]{ey4Var4, ey4Var3}[1].b;
                                int length3 = i - iArr5.length;
                                for (int i5 = 0; i5 < length3; i5++) {
                                    iArr[length + i5] = 0;
                                }
                                System.arraycopy(iArr5, 0, iArr, length + length3, iArr5.length);
                                return;
                            }
                            zf6.i("Divide by 0");
                            return;
                        }
                        zf6.i("GenericGFPolys do not have same GenericGF field");
                        return;
                    }
                    ab8.i();
                    return;
                }
                ab8.i();
                return;
            }
            zf6.i("No data bytes provided");
            return;
        }
        zf6.i("No error correction bytes");
    }

    @Override
    public final void X(boolean z, float f) {
        vj8 vj8Var = (vj8) this.b;
        wj8 wj8Var = (wj8) this.c;
        bnc bncVar = wj8Var.d;
        if (bncVar != null) {
            long U = bncVar.U();
            float max = 2.8f / ((float) Math.max(60L, U));
            long j = (((f / (1.0f - max)) * max) + f) * ((float) U);
            wj8Var.e = j;
            wj8Var.d.p0(j, !z);
            if (!z) {
                pl.r(vj8Var);
                pl.f3(vj8Var, 120L);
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
        ((ArrayList) this.b).add(wx6.p(str, "=", valueOf, new StringBuilder(length + 1 + valueOf.length())));
    }

    public final kt6 a0() {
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

    public final void b(is4 is4Var, boolean z) {
        is4 is4Var2 = ((lt4) this.b).y;
        if (is4Var2 != null) {
            is4Var2.p().o.b(is4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            ucc.d();
        }
    }

    public final void b0(String str, String str2) {
        boolean equals = "PHONE_VERIFICATION_NEEDED".equals(str);
        k78 k78Var = ((v68) this.c).a;
        if (equals) {
            k78Var.R1(true, str2, (s58) this.b, this, k78Var.C1);
        } else {
            k78Var.Q1(true, false);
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
        rc8 rc8Var = (rc8) this.c;
        ujb ujbVar = rc8Var.e;
        ujb.B1 = f;
        tjb tjbVar = ujbVar.A0;
        if (tjbVar != null) {
            tjbVar.setSpeed(f);
        }
        wc8 wc8Var = rc8Var.x;
        int i = wc8.Y3;
        wc8Var.i1(z);
        if (z2 && actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack() != null) {
            actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().b(true);
        }
    }

    @Override
    public final void d() {
        ((lh9) this.b).d();
    }

    public final void d0(gz6 gz6Var) {
        if (gz6Var != null) {
            if (!((Set) this.c).add(gz6Var)) {
                Log.w("MediaControllerCompat", "the callback has already been registered");
                return;
            }
            Handler handler = new Handler();
            gz6Var.f(handler);
            a aVar = (a) this.b;
            aVar.a.registerCallback(gz6Var.a, handler);
            synchronized (aVar.b) {
                if (aVar.e.a() != null) {
                    ft6 ft6Var = new ft6(gz6Var);
                    aVar.d.put(gz6Var, ft6Var);
                    gz6Var.c = ft6Var;
                    try {
                        aVar.e.a().F(ft6Var);
                        gz6Var.e(13, null, null);
                    } catch (RemoteException e) {
                        Log.e("MediaControllerCompat", "Dead object in registerCallback.", e);
                    }
                } else {
                    gz6Var.c = null;
                    aVar.c.add(gz6Var);
                }
            }
            return;
        }
        zf6.i("callback must not be null");
    }

    @Override
    public final void e(tm9 tm9Var) {
        ((yl9) this.b).e(tm9Var);
    }

    public final void e0(int i) {
        try {
            yie yieVar = (yie) this.b;
            Parcel R = yieVar.R();
            R.writeInt(i);
            yieVar.V(R, 16);
        } catch (RemoteException e) {
            b8d.j(e);
        }
    }

    public final List f0(CharSequence charSequence) {
        charSequence.getClass();
        mwa mwaVar = new mwa((ct8) this.c, this, charSequence);
        ArrayList arrayList = new ArrayList();
        while (mwaVar.hasNext()) {
            arrayList.add((String) mwaVar.next());
        }
        return DesugarCollections.unmodifiableList(arrayList);
    }

    @Override
    public final void g() {
        ((hg8) this.b).run();
    }

    public final void g0(gz6 gz6Var) {
        if (gz6Var != null) {
            if (!((Set) this.c).remove(gz6Var)) {
                Log.w("MediaControllerCompat", "the callback has never been registered");
                return;
            }
            try {
                ((a) this.b).b(gz6Var);
                return;
            } finally {
                gz6Var.f(null);
            }
        }
        zf6.i("callback must not be null");
    }

    @Override
    public final Object mo4get() {
        switch (this.a) {
            case 11:
                return new mk7((Context) ((su5) this.b).a, (z17) ((y33) this.c).mo4get());
            default:
                return new tga((fzb) ((k39) this.b).mo4get(), (lkc) ((k39) this.c).mo4get());
        }
    }

    @Override
    public final Closeable h(MediaExtractor mediaExtractor) {
        mediaExtractor.setDataSource((String) this.b);
        return null;
    }

    @Override
    public final boolean j() {
        return ((yl9) this.b).e1();
    }

    @Override
    public final java.lang.Object k(defpackage.pp4 r5, defpackage.wy2 r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cq4.k(pp4, wy2):java.lang.Object");
    }

    public final void m(is4 is4Var, boolean z) {
        lt4 lt4Var = (lt4) this.b;
        Context context = lt4Var.w.b;
        is4 is4Var2 = lt4Var.y;
        if (is4Var2 != null) {
            is4Var2.p().o.m(is4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            ucc.d();
        }
    }

    public final void n(is4 is4Var, boolean z) {
        is4 is4Var2 = ((lt4) this.b).y;
        if (is4Var2 != null) {
            is4Var2.p().o.n(is4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            ucc.d();
        }
    }

    public final void o(is4 is4Var, boolean z) {
        is4 is4Var2 = ((lt4) this.b).y;
        if (is4Var2 != null) {
            is4Var2.p().o.o(is4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            ucc.d();
        }
    }

    @Override
    public final void onError(bnc bncVar, Exception exc) {
        SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.c;
        int i = secretMediaViewer.a0;
        if (i > 0) {
            secretMediaViewer.a0 = i - 1;
            pl.f3(new r3a(this, (File) this.b, (byte) 3), 100L);
            return;
        }
        ef4.g(exc, true);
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
        q4a q4aVar = secretMediaViewer.h1;
        if (secretMediaViewer.E != null && secretMediaViewer.g0 != null) {
            pl.r(q4aVar);
            pl.e3(q4aVar);
            if (i != 4 && i != 1) {
                try {
                    secretMediaViewer.b.getWindow().addFlags(128);
                } catch (Exception e) {
                    ef4.g(e, true);
                }
            } else {
                try {
                    secretMediaViewer.b.getWindow().clearFlags(128);
                } catch (Exception e2) {
                    ef4.g(e2, true);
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
        ((yl9) this.b).p1(i, i2);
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
    public final void s(tm9 tm9Var, int i, int i2) {
        mtb F0;
        yl9 yl9Var = (yl9) this.b;
        if (!((zl9) this.c).d && i != i2 && (F0 = yl9Var.F0()) != null) {
            if (!F0.w() || F0.W != yl9Var.V0()) {
                tm9Var.post(new h01(this, tm9Var, i2, F0, yl9Var, i));
            }
        }
    }

    @Override
    public final void t() {
        tb tbVar = ((ri8) this.c).R0;
        if (tbVar != null) {
            tbVar.invalidate();
        }
    }

    @Override
    public final Task then(Object obj) {
        ?? r3;
        Closeable closeable;
        Void r9 = (Void) obj;
        hd1 hd1Var = (hd1) this.c;
        JSONObject jSONObject = (JSONObject) ((e23) ((z17) this.b).d).a.submit(new uk(this, (byte) 3)).get();
        Closeable closeable2 = null;
        if (jSONObject != null) {
            bia e0 = ((vp8) hd1Var.d).e0(jSONObject);
            ng9 ng9Var = (ng9) hd1Var.e;
            long j = e0.c;
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", "Writing settings to cache file...", null);
            }
            try {
                jSONObject.put("expires_at", j);
                r3 = new FileWriter((File) ng9Var.b);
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
                    String str = ((via) hd1Var.c).f;
                    SharedPreferences.Editor edit = ((Context) hd1Var.b).getSharedPreferences("com.google.firebase.crashlytics", 0).edit();
                    r3 = "existing_instance_identifier";
                    edit.putString("existing_instance_identifier", str);
                    edit.apply();
                    ((AtomicReference) hd1Var.g).set(e0);
                    ((TaskCompletionSource) ((AtomicReference) hd1Var.h).get()).trySetResult(e0);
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
            String str2 = ((via) hd1Var.c).f;
            SharedPreferences.Editor edit2 = ((Context) hd1Var.b).getSharedPreferences("com.google.firebase.crashlytics", 0).edit();
            r3 = "existing_instance_identifier";
            edit2.putString("existing_instance_identifier", str2);
            edit2.apply();
            ((AtomicReference) hd1Var.g).set(e0);
            ((TaskCompletionSource) ((AtomicReference) hd1Var.h).get()).trySetResult(e0);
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
        ri8 ri8Var = (ri8) this.c;
        if (ri8Var.e1) {
            ri8Var.e1 = false;
            return;
        }
        ri8Var.n1.b(1);
        ri8Var.s((u11) u11.a.get(0));
    }

    @Override
    public final boolean w(tm9 tm9Var) {
        return false;
    }

    public final void x(is4 is4Var, boolean z) {
        is4 is4Var2 = ((lt4) this.b).y;
        if (is4Var2 != null) {
            is4Var2.p().o.x(is4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            ucc.d();
        }
    }

    @Override
    public final void z(String str) {
        ((fkc) this.b).a(str);
    }

    @Override
    public final void onRenderedFirstFrame(ck ckVar) {
    }

    @Override
    public final void G() {
    }

    @Override
    public final void T1() {
    }

    @Override
    public final void V() {
    }

    @Override
    public final void u() {
    }

    @Override
    public final void F1(float f) {
    }

    @Override
    public final void I0(float f) {
    }

    @Override
    public final void Q1(float f) {
    }

    @Override
    public final void a2(float f) {
    }

    @Override
    public final void d1(long j) {
    }

    @Override
    public final void f(int i) {
    }

    @Override
    public final void f1(boolean z) {
    }

    @Override
    public final void i(float f) {
    }

    @Override
    public final void i2(long j) {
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
    public final void t1(float f) {
    }

    @Override
    public final void u0(boolean z) {
    }

    @Override
    public final void y(float f) {
    }

    @Override
    public final void C(long j, boolean z) {
    }

    @Override
    public final void C0(float f, int i) {
    }

    @Override
    public final void P1(float f, int i) {
    }

    @Override
    public final void c2(int i, long j) {
    }

    @Override
    public final void q1(float f, int i) {
    }

    public cq4(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public cq4(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public cq4(Object obj) {
        this.a = (byte) 14;
        this.c = obj;
        this.b = new ArrayList();
    }

    public cq4(yie yieVar) {
        this.a = (byte) 2;
        n4f.h(yieVar);
        this.b = yieVar;
    }

    public cq4(lt4 lt4Var) {
        this.a = (byte) 1;
        this.b = lt4Var;
        this.c = new CopyOnWriteArrayList();
    }

    public cq4(dy4 dy4Var) {
        this.a = (byte) 21;
        this.b = dy4Var;
        ArrayList arrayList = new ArrayList();
        this.c = arrayList;
        arrayList.add(new ey4(dy4Var, new int[]{1}));
    }

    public cq4(z18 z18Var) {
        this.a = (byte) 15;
        this.b = z18Var;
    }

    public cq4(wj8 wj8Var) {
        this.a = (byte) 18;
        this.c = wj8Var;
        this.b = new vj8(this, (byte) 0);
    }

    public cq4() {
        this.a = (byte) 4;
        this.b = new HashMap();
    }

    public cq4(ct8 ct8Var) {
        this.a = (byte) 28;
        al1 al1Var = al1.f;
        this.c = ct8Var;
        this.b = al1Var;
    }

    public cq4(byte b) {
        this.a = b;
    }

    public cq4(int i, int i2) {
        this.a = (byte) 3;
        this.b = new int[]{i, i2};
        this.c = new float[]{0.0f, 1.0f};
    }

    public cq4(Context context, MediaSessionCompat$Token mediaSessionCompat$Token) {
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
        zf6.i("sessionToken must not be null");
        throw null;
    }

    public cq4(int i, int i2, int i3) {
        this.a = (byte) 3;
        this.b = new int[]{i, i2, i3};
        this.c = new float[]{0.0f, 0.5f, 1.0f};
    }

    public cq4(yf9 yf9Var, int[] iArr) {
        this.a = (byte) 13;
        this.b = rs5.q(yf9Var);
        this.c = iArr;
    }
}
