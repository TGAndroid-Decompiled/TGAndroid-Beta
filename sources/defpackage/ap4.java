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
public final class ap4 implements mo4, hf9, m19, gxb, z39, ba6, vk9, mkc, l19, SuccessContinuation, pcb {
    public final byte a;
    public Object b;
    public Object c;

    public ap4(ArrayList arrayList, ArrayList arrayList2) {
        this.a = (byte) 3;
        int size = arrayList.size();
        this.b = new int[size];
        this.c = new float[size];
        for (int i = 0; i < size; i++) {
            ((int[]) this.b)[i] = ((Integer) arrayList.get(i)).intValue();
            ((float[]) this.c)[i] = ((Float) arrayList2.get(i)).floatValue();
        }
    }

    public static ap4 U(int i, boolean z, byte[] bArr, byte[] bArr2) {
        int i2;
        byte[] byteArray;
        ap4 ap4Var = new ap4((byte) 10);
        if (bArr != null && bArr.length != 0) {
            if (z) {
                i2 = 8;
            } else {
                i2 = 0;
            }
            if (i != 1) {
                if (i != 2) {
                    return ap4Var;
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
                ap4Var.b = serializedData3.toByteArray();
                serializedData3.cleanup();
                SerializedData serializedData4 = new SerializedData();
                serializedData4.writeBytes(o2, 0, 8);
                serializedData4.writeBytes(o, 8, 16);
                serializedData4.writeBytes(o2, 24, 8);
                ap4Var.c = serializedData4.toByteArray();
                serializedData4.cleanup();
                return ap4Var;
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
            ap4Var.b = serializedData9.toByteArray();
            serializedData9.cleanup();
            SerializedData serializedData10 = new SerializedData();
            serializedData10.writeBytes(n, 8, 12);
            serializedData10.writeBytes(n2, 0, 8);
            serializedData10.writeBytes(n3, 16, 4);
            serializedData10.writeBytes(n4, 0, 8);
            ap4Var.c = serializedData10.toByteArray();
            serializedData10.cleanup();
            return ap4Var;
        }
        ap4Var.c = null;
        ap4Var.b = null;
        return ap4Var;
    }

    @Override
    public final Closeable A(MediaExtractor mediaExtractor) {
        mediaExtractor.setDataSource((String) this.b);
        return null;
    }

    public final void B(gr4 gr4Var, boolean z) {
        gr4 gr4Var2 = ((js4) this.b).y;
        if (gr4Var2 != null) {
            gr4Var2.p().o.B(gr4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            kic.d();
        }
    }

    public final void E(gr4 gr4Var, boolean z) {
        gr4 gr4Var2 = ((js4) this.b).y;
        if (gr4Var2 != null) {
            gr4Var2.p().o.E(gr4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            kic.d();
        }
    }

    @Override
    public final void F() {
        ((pf9) this.b).e((qf9) this.c);
    }

    public final void G(gr4 gr4Var, boolean z) {
        gr4 gr4Var2 = ((js4) this.b).y;
        if (gr4Var2 != null) {
            gr4Var2.p().o.G(gr4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            kic.d();
        }
    }

    @Override
    public final boolean H(wk9 wk9Var) {
        return false;
    }

    public final void J(gr4 gr4Var, boolean z) {
        gr4 gr4Var2 = ((js4) this.b).y;
        if (gr4Var2 != null) {
            gr4Var2.p().o.J(gr4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            kic.d();
        }
    }

    public final void K(gr4 gr4Var, boolean z) {
        js4 js4Var = (js4) this.b;
        Context context = js4Var.w.b;
        gr4 gr4Var2 = js4Var.y;
        if (gr4Var2 != null) {
            gr4Var2.p().o.K(gr4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            kic.d();
        }
    }

    public final void L(gr4 gr4Var, boolean z) {
        gr4 gr4Var2 = ((js4) this.b).y;
        if (gr4Var2 != null) {
            gr4Var2.p().o.L(gr4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            kic.d();
        }
    }

    public final void M(gr4 gr4Var, boolean z) {
        gr4 gr4Var2 = ((js4) this.b).y;
        if (gr4Var2 != null) {
            gr4Var2.p().o.M(gr4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            kic.d();
        }
    }

    public final void N(gr4 gr4Var, Bundle bundle, boolean z) {
        gr4 gr4Var2 = ((js4) this.b).y;
        if (gr4Var2 != null) {
            gr4Var2.p().o.N(gr4Var, bundle, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            kic.d();
        }
    }

    public final void O(gr4 gr4Var, boolean z) {
        gr4 gr4Var2 = ((js4) this.b).y;
        if (gr4Var2 != null) {
            gr4Var2.p().o.O(gr4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            kic.d();
        }
    }

    @Override
    public final void P(CharSequence charSequence) {
        ((bk9) this.b).O0(charSequence);
    }

    public final void Q(gr4 gr4Var, boolean z) {
        gr4 gr4Var2 = ((js4) this.b).y;
        if (gr4Var2 != null) {
            gr4Var2.p().o.Q(gr4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            kic.d();
        }
    }

    public final void R(gr4 gr4Var, boolean z) {
        gr4 gr4Var2 = ((js4) this.b).y;
        if (gr4Var2 != null) {
            gr4Var2.p().o.R(gr4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            kic.d();
        }
    }

    public final void S(int[] iArr, int i) {
        ax4 ax4Var = (ax4) this.b;
        if (i != 0) {
            int length = iArr.length - i;
            if (length > 0) {
                ArrayList arrayList = (ArrayList) this.c;
                if (i >= arrayList.size()) {
                    bx4 bx4Var = (bx4) m00.g(1, arrayList);
                    for (int size = arrayList.size(); size <= i; size++) {
                        bx4Var = bx4Var.g(new bx4(ax4Var, new int[]{1, ax4Var.a[(size - 1) + (ax4Var.g ? 1 : 0)]}));
                        arrayList.add(bx4Var);
                    }
                }
                bx4 bx4Var2 = (bx4) arrayList.get(i);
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
                            iArr4[i4] = ax4Var.c(iArr2[i4], 1);
                        }
                        bx4 bx4Var3 = new bx4(ax4Var, iArr4);
                        if (ax4Var.equals(bx4Var2.a)) {
                            if (!bx4Var2.e()) {
                                bx4 bx4Var4 = ax4Var.c;
                                int b = ax4Var.b(bx4Var2.c(bx4Var2.d()));
                                while (bx4Var3.d() >= bx4Var2.d() && !bx4Var3.e()) {
                                    int d = bx4Var3.d() - bx4Var2.d();
                                    int c = ax4Var.c(bx4Var3.c(bx4Var3.d()), b);
                                    bx4 h = bx4Var2.h(d, c);
                                    bx4Var4 = bx4Var4.a(ax4Var.a(d, c));
                                    bx4Var3 = bx4Var3.a(h);
                                }
                                int[] iArr5 = new bx4[]{bx4Var4, bx4Var3}[1].b;
                                int length3 = i - iArr5.length;
                                for (int i5 = 0; i5 < length3; i5++) {
                                    iArr[length + i5] = 0;
                                }
                                System.arraycopy(iArr5, 0, iArr, length + length3, iArr5.length);
                                return;
                            }
                            ue6.j("Divide by 0");
                            return;
                        }
                        ue6.j("GenericGFPolys do not have same GenericGF field");
                        return;
                    }
                    ze8.d();
                    return;
                }
                ze8.d();
                return;
            }
            ue6.j("No data bytes provided");
            return;
        }
        ue6.j("No error correction bytes");
    }

    @Override
    public final void T(Editable editable) {
        ((ck9) this.c).i();
        ((bk9) this.b).E1();
    }

    @Override
    public final void W(wk9 wk9Var) {
        ((bk9) this.b).p();
    }

    @Override
    public final void X(boolean z, float f) {
        a78 a78Var = (a78) this.b;
        xh8 xh8Var = (xh8) this.c;
        okc okcVar = xh8Var.d;
        if (okcVar != null) {
            long U = okcVar.U();
            float max = 2.8f / ((float) Math.max(60L, U));
            long j = (((f / (1.0f - max)) * max) + f) * ((float) U);
            xh8Var.e = j;
            xh8Var.d.p0(j, !z);
            if (!z) {
                gl.r(a78Var);
                gl.e3(a78Var, 120L);
            }
        }
    }

    @Override
    public final boolean Y(boolean z) {
        return false;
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
        ((ArrayList) this.b).add(sw6.p(str, "=", valueOf, new StringBuilder(length + 1 + valueOf.length())));
    }

    public final gs6 a0() {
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

    public final void b(gr4 gr4Var, boolean z) {
        gr4 gr4Var2 = ((js4) this.b).y;
        if (gr4Var2 != null) {
            gr4Var2.p().o.b(gr4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            kic.d();
        }
    }

    public final void b0(String str, String str2) {
        boolean equals = "PHONE_VERIFICATION_NEEDED".equals(str);
        j58 j58Var = ((u48) this.c).a;
        if (equals) {
            j58Var.Q1(true, str2, (gg7) this.b, this, j58Var.C1);
        } else {
            j58Var.P1(true, false);
        }
    }

    @Override
    public final void c(String str) {
        ((shc) this.b).a(str);
    }

    public final void c0(boolean z, boolean z2, float f) {
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) this.b;
        ra8 ra8Var = (ra8) this.c;
        nhb nhbVar = ra8Var.e;
        nhb.B1 = f;
        mhb mhbVar = nhbVar.A0;
        if (mhbVar != null) {
            mhbVar.setSpeed(f);
        }
        xa8 xa8Var = ra8Var.x;
        int i = xa8.U3;
        xa8Var.g1(z);
        if (z2 && actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack() != null) {
            actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().b(true);
        }
    }

    @Override
    public final void d() {
        ((pf9) this.b).d();
    }

    public final void d0(cy6 cy6Var) {
        if (cy6Var != null) {
            if (!((Set) this.c).add(cy6Var)) {
                Log.w("MediaControllerCompat", "the callback has already been registered");
                return;
            }
            Handler handler = new Handler();
            cy6Var.f(handler);
            a aVar = (a) this.b;
            aVar.a.registerCallback(cy6Var.a, handler);
            synchronized (aVar.b) {
                if (aVar.e.a() != null) {
                    bs6 bs6Var = new bs6(cy6Var);
                    aVar.d.put(cy6Var, bs6Var);
                    cy6Var.c = bs6Var;
                    try {
                        aVar.e.a().F(bs6Var);
                        cy6Var.e(13, null, null);
                    } catch (RemoteException e) {
                        Log.e("MediaControllerCompat", "Dead object in registerCallback.", e);
                    }
                } else {
                    cy6Var.c = null;
                    aVar.c.add(cy6Var);
                }
            }
            return;
        }
        ue6.j("callback must not be null");
    }

    @Override
    public final void e(wk9 wk9Var) {
        ((bk9) this.b).e(wk9Var);
    }

    public final void e0(int i) {
        try {
            kge kgeVar = (kge) this.b;
            Parcel R = kgeVar.R();
            R.writeInt(i);
            kgeVar.V(R, 16);
        } catch (RemoteException e) {
            s5d.k(e);
        }
    }

    public final List f0(CharSequence charSequence) {
        charSequence.getClass();
        fua fuaVar = new fua((qu8) this.c, this, charSequence);
        ArrayList arrayList = new ArrayList();
        while (fuaVar.hasNext()) {
            arrayList.add((String) fuaVar.next());
        }
        return DesugarCollections.unmodifiableList(arrayList);
    }

    @Override
    public final void g() {
        ((ie8) this.b).run();
    }

    public final void g0(cy6 cy6Var) {
        if (cy6Var != null) {
            if (!((Set) this.c).remove(cy6Var)) {
                Log.w("MediaControllerCompat", "the callback has never been registered");
                return;
            }
            try {
                ((a) this.b).b(cy6Var);
                return;
            } finally {
                cy6Var.f(null);
            }
        }
        ue6.j("callback must not be null");
    }

    @Override
    public final Object mo15get() {
        switch (this.a) {
            case 11:
                return new hj7((Context) ((pt5) this.b).a, (v07) ((f33) this.c).mo15get());
            default:
                return new wea((uwb) ((l19) this.b).mo15get(), (yhc) ((l19) this.c).mo15get());
        }
    }

    @Override
    public final boolean h() {
        return ((bk9) this.b).g1();
    }

    @Override
    public final void i() {
        sb sbVar = ((tg8) this.c).N0;
        if (sbVar != null) {
            sbVar.invalidate();
        }
    }

    @Override
    public final void j(a49 a49Var) {
        gl.C2(a49Var);
        ((Runnable) this.c).run();
    }

    @Override
    public final java.lang.Object k(defpackage.no4 r5, defpackage.dy2 r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ap4.k(no4, dy2):java.lang.Object");
    }

    @Override
    public final void m(int i, int i2) {
        ((bk9) this.b).r1(i, i2);
    }

    @Override
    public final void n() {
        tg8 tg8Var = (tg8) this.c;
        if (tg8Var.a1) {
            tg8Var.a1 = false;
            return;
        }
        tg8Var.j1.b(1);
        tg8Var.s((h11) h11.a.get(0));
    }

    @Override
    public final String o() {
        StringBuilder sb = new StringBuilder();
        sb.append((String) this.b);
        sb.append("|");
        File file = (File) this.c;
        sb.append(file.length());
        sb.append("|");
        sb.append(file.lastModified());
        return sb.toString();
    }

    @Override
    public final void onError(okc okcVar, Exception exc) {
        SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.c;
        int i = secretMediaViewer.a0;
        if (i > 0) {
            secretMediaViewer.a0 = i - 1;
            gl.e3(new iq9(this, (File) this.b, (byte) 22), 100L);
            return;
        }
        ae4.g(exc, true);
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
        r2a r2aVar = secretMediaViewer.h1;
        if (secretMediaViewer.E != null && secretMediaViewer.g0 != null) {
            gl.r(r2aVar);
            gl.d3(r2aVar);
            if (i != 4 && i != 1) {
                try {
                    secretMediaViewer.b.getWindow().addFlags(128);
                } catch (Exception e) {
                    ae4.g(e, true);
                }
            } else {
                try {
                    secretMediaViewer.b.getWindow().clearFlags(128);
                } catch (Exception e2) {
                    ae4.g(e2, true);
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
        hx hxVar = ((SecretMediaViewer) this.c).x;
        if (hxVar != null) {
            if (i2 == 0) {
                f2 = 1.0f;
            } else {
                f2 = (i * f) / i2;
            }
            hxVar.a(f2, 0);
        }
    }

    @Override
    public final boolean p() {
        return false;
    }

    @Override
    public final boolean q(float f) {
        return false;
    }

    @Override
    public final boolean r() {
        boolean z;
        tg8 tg8Var = (tg8) this.c;
        if (tg8Var.I0 == null) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            tg8Var.u0(null, true);
        }
        return z;
    }

    @Override
    public final Task then(Object obj) {
        ?? r3;
        Closeable closeable;
        Void r9 = (Void) obj;
        uc1 uc1Var = (uc1) this.c;
        JSONObject jSONObject = (JSONObject) ((l13) ((v07) this.b).d).a.submit(new lk(this, (byte) 3)).get();
        Closeable closeable2 = null;
        if (jSONObject != null) {
            ega k0 = ((ic9) uc1Var.d).k0(jSONObject);
            yl6 yl6Var = (yl6) uc1Var.e;
            long j = k0.c;
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", "Writing settings to cache file...", null);
            }
            try {
                jSONObject.put("expires_at", j);
                r3 = new FileWriter((File) yl6Var.b);
                try {
                    try {
                        r3.write(jSONObject.toString());
                        r3.flush();
                        closeable = r3;
                    } catch (Throwable th) {
                        th = th;
                        closeable2 = r3;
                        lo2.b(closeable2, "Failed to close settings writer.");
                        throw th;
                    }
                } catch (Exception e) {
                    e = e;
                    Log.e("FirebaseCrashlytics", "Failed to cache settings", e);
                    closeable = r3;
                    lo2.b(closeable, "Failed to close settings writer.");
                    uc1.f("Loaded settings: ", jSONObject);
                    String str = ((yga) uc1Var.c).f;
                    SharedPreferences.Editor edit = ((Context) uc1Var.b).getSharedPreferences("com.google.firebase.crashlytics", 0).edit();
                    r3 = "existing_instance_identifier";
                    edit.putString("existing_instance_identifier", str);
                    edit.apply();
                    ((AtomicReference) uc1Var.g).set(k0);
                    ((TaskCompletionSource) ((AtomicReference) uc1Var.h).get()).trySetResult(k0);
                    return Tasks.forResult(null);
                }
            } catch (Exception e2) {
                e = e2;
                r3 = 0;
            } catch (Throwable th2) {
                th = th2;
                lo2.b(closeable2, "Failed to close settings writer.");
                throw th;
            }
            lo2.b(closeable, "Failed to close settings writer.");
            uc1.f("Loaded settings: ", jSONObject);
            String str2 = ((yga) uc1Var.c).f;
            SharedPreferences.Editor edit2 = ((Context) uc1Var.b).getSharedPreferences("com.google.firebase.crashlytics", 0).edit();
            r3 = "existing_instance_identifier";
            edit2.putString("existing_instance_identifier", str2);
            edit2.apply();
            ((AtomicReference) uc1Var.g).set(k0);
            ((TaskCompletionSource) ((AtomicReference) uc1Var.h).get()).trySetResult(k0);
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
    public final void u(wk9 wk9Var, int i, int i2) {
        erb H0;
        bk9 bk9Var = (bk9) this.b;
        if (!((ck9) this.c).d && i != i2 && (H0 = bk9Var.H0()) != null) {
            if (!H0.w() || H0.W != bk9Var.Y0()) {
                wk9Var.post(new uz0(this, wk9Var, i2, H0, bk9Var, i));
            }
        }
    }

    @Override
    public final void v() {
        tg8 tg8Var = (tg8) this.c;
        tg8Var.v0.a.i();
        tg8Var.b1.setViewHidden(false);
    }

    @Override
    public final void w() {
        tg8 tg8Var = (tg8) this.c;
        if (tg8Var.I0 != null) {
            tg8Var.u0(null, true);
        }
        tg8Var.b1.setViewHidden(true);
    }

    public final void x(gr4 gr4Var, boolean z) {
        js4 js4Var = (js4) this.b;
        Context context = js4Var.w.b;
        gr4 gr4Var2 = js4Var.y;
        if (gr4Var2 != null) {
            gr4Var2.p().o.x(gr4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            kic.d();
        }
    }

    @Override
    public final boolean z(wk9 wk9Var) {
        return false;
    }

    @Override
    public final void onRenderedFirstFrame(tj tjVar) {
    }

    @Override
    public final void I() {
    }

    @Override
    public final void V() {
    }

    @Override
    public final void V1() {
    }

    @Override
    public final void t() {
    }

    @Override
    public final void H1(float f) {
    }

    @Override
    public final void K0(float f) {
    }

    @Override
    public final void S1(float f) {
    }

    @Override
    public final void c2(float f) {
    }

    @Override
    public final void f(int i) {
    }

    @Override
    public final void f1(long j) {
    }

    @Override
    public final void h1(boolean z) {
    }

    @Override
    public final void k2(long j) {
    }

    @Override
    public final void l(boolean z) {
    }

    @Override
    public final void n0(float f) {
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
    public final void s(float f) {
    }

    @Override
    public final void v1(float f) {
    }

    @Override
    public final void w0(boolean z) {
    }

    @Override
    public final void y(float f) {
    }

    @Override
    public final void C(long j, boolean z) {
    }

    @Override
    public final void E0(float f, int i) {
    }

    @Override
    public final void R1(float f, int i) {
    }

    @Override
    public final void e2(int i, long j) {
    }

    @Override
    public final void s1(float f, int i) {
    }

    public ap4(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public ap4(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public ap4(Object obj) {
        this.a = (byte) 14;
        this.c = obj;
        this.b = new ArrayList();
    }

    public ap4(kge kgeVar) {
        this.a = (byte) 2;
        w1f.h(kgeVar);
        this.b = kgeVar;
    }

    public ap4(js4 js4Var) {
        this.a = (byte) 1;
        this.b = js4Var;
        this.c = new CopyOnWriteArrayList();
    }

    public ap4(ax4 ax4Var) {
        this.a = (byte) 21;
        this.b = ax4Var;
        ArrayList arrayList = new ArrayList();
        this.c = arrayList;
        arrayList.add(new bx4(ax4Var, new int[]{1}));
    }

    public ap4(b08 b08Var) {
        this.a = (byte) 15;
        this.b = b08Var;
    }

    public ap4(xh8 xh8Var) {
        this.a = (byte) 18;
        this.c = xh8Var;
        this.b = new a78(this, (byte) 24);
    }

    public ap4() {
        this.a = (byte) 4;
        this.b = new HashMap();
    }

    public ap4(qu8 qu8Var) {
        this.a = (byte) 28;
        nk1 nk1Var = nk1.f;
        this.c = qu8Var;
        this.b = nk1Var;
    }

    public ap4(byte b) {
        this.a = b;
    }

    public ap4(int i, int i2) {
        this.a = (byte) 3;
        this.b = new int[]{i, i2};
        this.c = new float[]{0.0f, 1.0f};
    }

    public ap4(Context context, MediaSessionCompat$Token mediaSessionCompat$Token) {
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
        ue6.j("sessionToken must not be null");
        throw null;
    }

    public ap4(int i, int i2, int i3) {
        this.a = (byte) 3;
        this.b = new int[]{i, i2, i3};
        this.c = new float[]{0.0f, 0.5f, 1.0f};
    }

    public ap4(ce9 ce9Var, int[] iArr) {
        this.a = (byte) 13;
        this.b = pr5.q(ce9Var);
        this.c = iArr;
    }
}
