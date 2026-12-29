package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.media.session.MediaController;
import android.net.Uri;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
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
import j$.util.DesugarCollections;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONException;
import org.json.JSONObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;
public final class kf4 implements v88, fr4, q22, ic6, j0b, g55, v65, mk0, wa9 {
    public final byte a;
    public Object b;
    public Object c;

    public kf4(byte b) {
        this.a = b;
        switch (b) {
            case 18:
                this.b = new c57((byte) 24);
                return;
            case 23:
                return;
            case 29:
                this.c = new HashMap();
                return;
            default:
                this.c = new HashMap();
                return;
        }
    }

    public final void A(au4 au4Var, boolean z) {
        au4 au4Var2 = ((cv4) this.b).y;
        if (au4Var2 != null) {
            au4Var2.p().o.A(au4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            cze.e();
        }
    }

    public final void B(au4 au4Var, boolean z) {
        au4 au4Var2 = ((cv4) this.b).y;
        if (au4Var2 != null) {
            au4Var2.p().o.B(au4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            cze.e();
        }
    }

    public final void C(au4 au4Var, Bundle bundle, boolean z) {
        au4 au4Var2 = ((cv4) this.b).y;
        if (au4Var2 != null) {
            au4Var2.p().o.C(au4Var, bundle, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            cze.e();
        }
    }

    @Override
    public final StackTraceElement[] D(StackTraceElement[] stackTraceElementArr) {
        if (stackTraceElementArr.length <= 1024) {
            return stackTraceElementArr;
        }
        j0b[] j0bVarArr = (j0b[]) this.b;
        StackTraceElement[] stackTraceElementArr2 = stackTraceElementArr;
        for (int i = 0; i < 1; i++) {
            j0b j0bVar = j0bVarArr[i];
            if (stackTraceElementArr2.length <= 1024) {
                break;
            }
            stackTraceElementArr2 = j0bVar.D(stackTraceElementArr);
        }
        if (stackTraceElementArr2.length > 1024) {
            return ((d5i) this.c).D(stackTraceElementArr2);
        }
        return stackTraceElementArr2;
    }

    public final void E(au4 au4Var, boolean z) {
        au4 au4Var2 = ((cv4) this.b).y;
        if (au4Var2 != null) {
            au4Var2.p().o.E(au4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            cze.e();
        }
    }

    public final void F(au4 au4Var, boolean z) {
        au4 au4Var2 = ((cv4) this.b).y;
        if (au4Var2 != null) {
            au4Var2.p().o.F(au4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            cze.e();
        }
    }

    public final void G(au4 au4Var, boolean z) {
        au4 au4Var2 = ((cv4) this.b).y;
        if (au4Var2 != null) {
            au4Var2.p().o.G(au4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            cze.e();
        }
    }

    public final void H(String str, PrintWriter printWriter) {
        boolean z;
        sh6 sh6Var = (sh6) this.c;
        if (sh6Var.b.c > 0) {
            printWriter.print(str);
            printWriter.println("Loaders:");
            String concat = str.concat("    ");
            int i = 0;
            while (true) {
                hya hyaVar = sh6Var.b;
                if (i < hyaVar.c) {
                    rh6 rh6Var = (rh6) hyaVar.b[i];
                    printWriter.print(str);
                    printWriter.print("  #");
                    printWriter.print(sh6Var.b.a[i]);
                    printWriter.print(": ");
                    printWriter.println(rh6Var.toString());
                    printWriter.print(concat);
                    printWriter.print("mId=");
                    printWriter.print(0);
                    printWriter.print(" mArgs=");
                    Object obj = null;
                    printWriter.println((Object) null);
                    printWriter.print(concat);
                    printWriter.print("mLoader=");
                    printWriter.println(rh6Var.l);
                    bag bagVar = rh6Var.l;
                    String concat2 = concat.concat("  ");
                    bagVar.getClass();
                    printWriter.print(concat2);
                    printWriter.print("mId=");
                    printWriter.print(0);
                    printWriter.print(" mListener=");
                    printWriter.println(bagVar.a);
                    if (bagVar.b || bagVar.e) {
                        printWriter.print(concat2);
                        printWriter.print("mStarted=");
                        printWriter.print(bagVar.b);
                        printWriter.print(" mContentChanged=");
                        printWriter.print(bagVar.e);
                        printWriter.print(" mProcessingChange=");
                        printWriter.println(false);
                    }
                    if (bagVar.c || bagVar.d) {
                        printWriter.print(concat2);
                        printWriter.print("mAbandoned=");
                        printWriter.print(bagVar.c);
                        printWriter.print(" mReset=");
                        printWriter.println(bagVar.d);
                    }
                    if (bagVar.g != null) {
                        printWriter.print(concat2);
                        printWriter.print("mTask=");
                        printWriter.print(bagVar.g);
                        printWriter.print(" waiting=");
                        bagVar.g.getClass();
                        printWriter.println(false);
                    }
                    if (bagVar.h != null) {
                        printWriter.print(concat2);
                        printWriter.print("mCancellingTask=");
                        printWriter.print(bagVar.h);
                        printWriter.print(" waiting=");
                        bagVar.h.getClass();
                        printWriter.println(false);
                    }
                    if (rh6Var.n != null) {
                        printWriter.print(concat);
                        printWriter.print("mCallbacks=");
                        printWriter.println(rh6Var.n);
                        f51 f51Var = rh6Var.n;
                        String concat3 = concat.concat("  ");
                        f51Var.getClass();
                        printWriter.print(concat3);
                        printWriter.print("mDeliveredData=");
                        printWriter.println(f51Var.b);
                    }
                    printWriter.print(concat);
                    printWriter.print("mData=");
                    bag bagVar2 = rh6Var.l;
                    Object obj2 = rh6Var.e;
                    if (obj2 != mr7.k) {
                        obj = obj2;
                    }
                    bagVar2.getClass();
                    StringBuilder sb = new StringBuilder(64);
                    if (obj == null) {
                        sb.append("null");
                    } else {
                        Class<?> cls = obj.getClass();
                        sb.append(cls.getSimpleName());
                        sb.append("{");
                        sb.append(Integer.toHexString(System.identityHashCode(cls)));
                        sb.append("}");
                    }
                    printWriter.println(sb.toString());
                    printWriter.print(concat);
                    printWriter.print("mStarted=");
                    if (rh6Var.c > 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    printWriter.println(z);
                    i++;
                } else {
                    return;
                }
            }
        }
    }

    public final com.google.android.datatransport.cct.CctBackendFactory I(java.lang.String r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kf4.I(java.lang.String):com.google.android.datatransport.cct.CctBackendFactory");
    }

    public final File J() {
        if (((File) this.b) == null) {
            synchronized (this) {
                if (((File) this.b) == null) {
                    String str = "PersistedInstallation." + ((en4) this.c).d() + ".json";
                    en4 en4Var = (en4) this.c;
                    en4Var.a();
                    File file = new File(en4Var.a.getNoBackupFilesDir(), str);
                    this.b = file;
                    if (file.exists()) {
                        return (File) this.b;
                    }
                    en4 en4Var2 = (en4) this.c;
                    en4Var2.a();
                    File file2 = new File(en4Var2.a.getFilesDir(), str);
                    if (file2.exists() && !file2.renameTo((File) this.b)) {
                        Log.e("PersistedInstallation", "Unable to move the file from back up to non back up directory", new IOException("Unable to move the file from back up to non back up directory"));
                        return file2;
                    }
                }
            }
        }
        return (File) this.b;
    }

    public final synchronized Map K() {
        Map map;
        map = (Map) this.b;
        if (map == null) {
            map = DesugarCollections.unmodifiableMap(new HashMap((HashMap) this.c));
            this.b = map;
        }
        return map;
    }

    public final qw6 L() {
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
    public final boolean L1() {
        System.currentTimeMillis();
        return true;
    }

    public final boolean M(Long l) {
        boolean z;
        synchronized (((HashMap) this.c)) {
            oi9 oi9Var = (oi9) ((HashMap) this.c).get(l);
            if (oi9Var != null && !oi9Var.isEmpty()) {
                z = true;
            } else {
                z = false;
            }
        }
        return z;
    }

    public final void N(kc0 kc0Var) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("Fid", kc0Var.a);
            jSONObject.put("Status", nu8.F(kc0Var.b));
            jSONObject.put("AuthToken", kc0Var.c);
            jSONObject.put("RefreshToken", kc0Var.d);
            jSONObject.put("TokenCreationEpochInSecs", kc0Var.f);
            jSONObject.put("ExpiresInSecs", kc0Var.e);
            jSONObject.put("FisError", kc0Var.g);
            en4 en4Var = (en4) this.c;
            en4Var.a();
            File createTempFile = File.createTempFile("PersistedInstallation", "tmp", en4Var.a.getFilesDir());
            FileOutputStream fileOutputStream = new FileOutputStream(createTempFile);
            fileOutputStream.write(jSONObject.toString().getBytes("UTF-8"));
            fileOutputStream.close();
            if (!createTempFile.renameTo(J())) {
                throw new IOException("unable to rename the tmpfile to PersistedInstallation");
            }
        } catch (IOException | JSONException unused) {
        }
    }

    public final void O(boolean z) {
        l97 l97Var = (l97) this.c;
        d97 d97Var = l97Var.f;
        boolean z2 = false;
        if (l97Var.getNeededLayoutManager() != l97Var.getCurrentLayoutManager() && l97Var.a()) {
            if (d97Var.Q0 > 0) {
                l97Var.S = true;
                l97Var.o(false);
                return;
            }
            l97Var.b.setLayoutManager(l97Var.getNeededLayoutManager());
        }
        if (z && !l97Var.a()) {
            z = false;
        }
        if (!z || d97Var.K() > 0) {
            z2 = z;
        }
        l97Var.o(z2);
    }

    public final void P(boolean z) {
        ((l97) this.c).l(z);
    }

    public final void Q(String str, String str2) {
        boolean equals = "PHONE_VERIFICATION_NEEDED".equals(str);
        mb8 mb8Var = ((ya8) this.c).a;
        if (equals) {
            mb8Var.Z1(true, str2, (kv7) this.b, this, mb8Var.F1);
        } else {
            mb8Var.Y1(true, false);
        }
    }

    public final void R() {
        long j;
        l97 l97Var = (l97) this.c;
        yv6 yv6Var = l97Var.O;
        if (l97Var.b.getLayoutManager() != l97Var.d && l97Var.N) {
            nm.r(yv6Var);
            if (((e) this.b).getFragmentBeginToShow()) {
                j = 0;
            } else {
                j = 100;
            }
            nm.i3(yv6Var, j);
        }
    }

    public final kc0 S() {
        JSONObject jSONObject;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[16384];
        try {
            FileInputStream fileInputStream = new FileInputStream(J());
            while (true) {
                int read = fileInputStream.read(bArr, 0, 16384);
                if (read < 0) {
                    break;
                }
                byteArrayOutputStream.write(bArr, 0, read);
            }
            jSONObject = new JSONObject(byteArrayOutputStream.toString());
            fileInputStream.close();
        } catch (IOException | JSONException unused) {
            jSONObject = new JSONObject();
        }
        String optString = jSONObject.optString("Fid", null);
        int optInt = jSONObject.optInt("Status", 0);
        String optString2 = jSONObject.optString("AuthToken", null);
        String optString3 = jSONObject.optString("RefreshToken", null);
        long optLong = jSONObject.optLong("TokenCreationEpochInSecs", 0L);
        long optLong2 = jSONObject.optLong("ExpiresInSecs", 0L);
        String optString4 = jSONObject.optString("FisError", null);
        int i = kc0.h;
        byte b = (byte) (((byte) (0 | 2)) | 1);
        int i2 = nu8.G(5)[optInt];
        if (i2 != 0) {
            byte b2 = (byte) (((byte) (b | 2)) | 1);
            if (b2 == 3 && i2 != 0) {
                return new kc0(optString, i2, optString2, optString3, optLong2, optLong, optString4);
            }
            StringBuilder sb = new StringBuilder();
            if (i2 == 0) {
                sb.append(" registrationStatus");
            }
            if ((b2 & 1) == 0) {
                sb.append(" expiresInSecs");
            }
            if ((b2 & 2) == 0) {
                sb.append(" tokenCreationEpochInSecs");
            }
            rfe.b(eu2.o("Missing required properties:", sb));
            return null;
        }
        i3g.j("Null registrationStatus");
        return null;
    }

    public final void T(k27 k27Var) {
        if (k27Var != null) {
            if (!((Set) this.c).add(k27Var)) {
                Log.w("MediaControllerCompat", "the callback has already been registered");
                return;
            }
            Handler handler = new Handler();
            k27Var.f(handler);
            a aVar = (a) this.b;
            aVar.a.registerCallback(k27Var.a, handler);
            synchronized (aVar.b) {
                if (aVar.e.a() != null) {
                    lw6 lw6Var = new lw6(k27Var);
                    aVar.d.put(k27Var, lw6Var);
                    k27Var.c = lw6Var;
                    try {
                        aVar.e.a().F(lw6Var);
                        k27Var.e(13, null, null);
                    } catch (RemoteException e) {
                        Log.e("MediaControllerCompat", "Dead object in registerCallback.", e);
                    }
                } else {
                    k27Var.c = null;
                    aVar.c.add(k27Var);
                }
            }
            return;
        }
        ej6.j("callback must not be null");
    }

    public final void U(int i) {
        try {
            ybh ybhVar = (ybh) this.b;
            Parcel R = ybhVar.R();
            R.writeInt(i);
            ybhVar.V(R, 16);
        } catch (RemoteException e) {
            i3g.k(e);
        }
    }

    public final void W(k27 k27Var) {
        if (k27Var != null) {
            if (!((Set) this.c).remove(k27Var)) {
                Log.w("MediaControllerCompat", "the callback has never been registered");
                return;
            }
            try {
                ((a) this.b).b(k27Var);
                return;
            } finally {
                k27Var.f(null);
            }
        }
        ej6.j("callback must not be null");
    }

    @Override
    public final boolean Z() {
        return false;
    }

    @Override
    public final lk0 a(td3 td3Var, long j) {
        long j2 = td3Var.d;
        int min = (int) Math.min(20000L, td3Var.c - j2);
        r88 r88Var = (r88) this.c;
        r88Var.K(min);
        td3Var.i(r88Var.a, 0, min, false);
        int i = -1;
        int i2 = -1;
        long j3 = -9223372036854775807L;
        while (r88Var.a() >= 4) {
            if (wo4.b(r88Var.b, r88Var.a) != 442) {
                r88Var.O(1);
            } else {
                r88Var.O(4);
                long c = x79.c(r88Var);
                if (c != -9223372036854775807L) {
                    long b = ((bre) this.b).b(c);
                    if (b > j) {
                        if (j3 == -9223372036854775807L) {
                            return new lk0(b, -1, j2);
                        }
                        return new lk0(-9223372036854775807L, 0, j2 + i2);
                    }
                    int i3 = ((b + 100000) > j ? 1 : ((b + 100000) == j ? 0 : -1));
                    int i4 = r88Var.b;
                    if (i3 > 0) {
                        return new lk0(-9223372036854775807L, 0, j2 + i4);
                    }
                    i2 = i4;
                    j3 = b;
                }
                int i5 = r88Var.c;
                if (r88Var.a() < 10) {
                    r88Var.N(i5);
                } else {
                    r88Var.O(9);
                    int A = r88Var.A() & 7;
                    if (r88Var.a() < A) {
                        r88Var.N(i5);
                    } else {
                        r88Var.O(A);
                        if (r88Var.a() < 4) {
                            r88Var.N(i5);
                        } else {
                            if (wo4.b(r88Var.b, r88Var.a) == 443) {
                                r88Var.O(4);
                                int H = r88Var.H();
                                if (r88Var.a() < H) {
                                    r88Var.N(i5);
                                } else {
                                    r88Var.O(H);
                                }
                            }
                            while (true) {
                                if (r88Var.a() < 4) {
                                    break;
                                }
                                int b2 = wo4.b(r88Var.b, r88Var.a);
                                if (b2 == 442 || b2 == 441 || (b2 >>> 8) != 1) {
                                    break;
                                }
                                r88Var.O(4);
                                if (r88Var.a() < 2) {
                                    r88Var.N(i5);
                                    break;
                                }
                                r88Var.N(Math.min(r88Var.c, r88Var.b + r88Var.H()));
                            }
                        }
                    }
                }
                i = r88Var.b;
            }
        }
        if (j3 != -9223372036854775807L) {
            return new lk0(j3, -2, j2 + i);
        }
        return lk0.d;
    }

    @Override
    public final void b(va9 va9Var, int i) {
        int[] iArr = (int[]) this.c;
        try {
            va9Var.read((byte[]) this.b, iArr[0], i);
            iArr[0] = iArr[0] + i;
        } finally {
            va9Var.close();
        }
    }

    @Override
    public final EGLContext d(EGLDisplay eGLDisplay, int i, int[] iArr) {
        EGLContext eGLContext = (EGLContext) this.c;
        if (eGLContext == null) {
            EGLContext d = ((c57) this.b).d(eGLDisplay, i, iArr);
            this.c = d;
            return d;
        }
        return eGLContext;
    }

    @Override
    public final void e() {
        ((sr6) ((n82) this.c).e).s0();
    }

    @Override
    public final java.lang.Object f(defpackage.gr4 r10, defpackage.wy2 r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kf4.f(gr4, wy2):java.lang.Object");
    }

    @Override
    public final EGLSurface h(EGLDisplay eGLDisplay, Object obj, int i, boolean z) {
        return ((c57) this.b).h(eGLDisplay, obj, i, z);
    }

    @Override
    public final void i() {
        sr6 sr6Var = (sr6) ((n82) this.c).e;
        sr6Var.p0 = new c06(((jc6) this.b).getContext(), sr6Var.e, sr6Var.d, sr6Var.o0, sr6Var, sr6Var.n, true, sr6Var.h);
        sr6Var.p0.show();
    }

    @Override
    public final n55 j(int i, int i2, int i3) {
        return ((c57) this.b).j(i, i2, i3);
    }

    @Override
    public final void k(o1 o1Var) {
        o1Var.run();
    }

    @Override
    public final void n(float f, float f2, float f3, float f4, Canvas canvas) {
        Paint paint = (Paint) this.b;
        PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) this.c;
        gv8 gv8Var = premiumPreviewFragment.q0;
        if (premiumPreviewFragment.l0) {
            paint.setColor(premiumPreviewFragment.getThemedColor(yle.U6));
            canvas.drawRect(f, f2, f3, f4, paint);
            return;
        }
        gv8Var.d(0, (-premiumPreviewFragment.h0.getMeasuredWidth()) * 0.1f * premiumPreviewFragment.f0, 0, premiumPreviewFragment.h0.getMeasuredWidth(), 0.0f, premiumPreviewFragment.h0.getMeasuredHeight());
        canvas.drawRect(f, f2, f3, f4, gv8Var.f);
    }

    @Override
    public final EGLSurface o(EGLContext eGLContext, EGLDisplay eGLDisplay) {
        return agg.i(eGLContext, eGLDisplay);
    }

    @Override
    public final void p() {
        byte[] bArr = lbf.b;
        ((r88) this.c).L(bArr.length, bArr);
    }

    @Override
    public final Object q(Uri uri, m93 m93Var) {
        dl4 dl4Var = (dl4) ((v88) this.b).q(uri, m93Var);
        List list = (List) this.c;
        if (list != null && !list.isEmpty()) {
            return (dl4) dl4Var.a(list);
        }
        return dl4Var;
    }

    public final void r(Object obj, String str) {
        int length = str.length();
        String valueOf = String.valueOf(obj);
        ((ArrayList) this.b).add(zt6.q(str, "=", valueOf, new StringBuilder(length + 1 + valueOf.length())));
    }

    @Override
    public final void r1(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        w22 w22Var = (w22) this.b;
        try {
            HashMap<Object, Object> selectedPhotos = w22Var.s1.getSelectedPhotos();
            if (!selectedPhotos.isEmpty()) {
                bw6 bw6Var = (bw6) selectedPhotos.values().iterator().next();
                String str = bw6Var.h;
                if (str == null) {
                    str = bw6Var.I;
                }
                u56 u56Var = (u56) this.c;
                u56Var.U(u56Var.X(str, true));
                w22Var.dismiss();
            }
        } catch (Throwable th) {
            ug4.g(th, true);
        }
    }

    @Override
    public final void s(EGLDisplay eGLDisplay) {
        EGLContext eGLContext = (EGLContext) this.c;
        if (eGLContext != null) {
            agg.k(eGLContext, eGLDisplay);
        }
    }

    public final void t(au4 au4Var, boolean z) {
        au4 au4Var2 = ((cv4) this.b).y;
        if (au4Var2 != null) {
            au4Var2.p().o.t(au4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            cze.e();
        }
    }

    public final String toString() {
        switch (this.a) {
            case 11:
                StringBuilder sb = new StringBuilder(128);
                sb.append("LoaderManager{");
                sb.append(Integer.toHexString(System.identityHashCode(this)));
                sb.append(" in ");
                Class<?> cls = ((ha6) this.b).getClass();
                sb.append(cls.getSimpleName());
                sb.append("{");
                sb.append(Integer.toHexString(System.identityHashCode(cls)));
                sb.append("}}");
                return sb.toString();
            case 20:
                StringBuilder sb2 = new StringBuilder(100);
                sb2.append(this.c.getClass().getSimpleName());
                sb2.append('{');
                ArrayList arrayList = (ArrayList) this.b;
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    sb2.append((String) arrayList.get(i));
                    if (i < size - 1) {
                        sb2.append(", ");
                    }
                }
                sb2.append('}');
                return sb2.toString();
            default:
                return super.toString();
        }
    }

    public final void u(au4 au4Var, boolean z) {
        cv4 cv4Var = (cv4) this.b;
        Context context = cv4Var.w.b;
        au4 au4Var2 = cv4Var.y;
        if (au4Var2 != null) {
            au4Var2.p().o.u(au4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            cze.e();
        }
    }

    public final void v(au4 au4Var, boolean z) {
        au4 au4Var2 = ((cv4) this.b).y;
        if (au4Var2 != null) {
            au4Var2.p().o.v(au4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            cze.e();
        }
    }

    public final void w(au4 au4Var, boolean z) {
        au4 au4Var2 = ((cv4) this.b).y;
        if (au4Var2 != null) {
            au4Var2.p().o.w(au4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            cze.e();
        }
    }

    public final void x(au4 au4Var, boolean z) {
        au4 au4Var2 = ((cv4) this.b).y;
        if (au4Var2 != null) {
            au4Var2.p().o.x(au4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            cze.e();
        }
    }

    public final void y(au4 au4Var, boolean z) {
        au4 au4Var2 = ((cv4) this.b).y;
        if (au4Var2 != null) {
            au4Var2.p().o.y(au4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            cze.e();
        }
    }

    public final void z(au4 au4Var, boolean z) {
        cv4 cv4Var = (cv4) this.b;
        Context context = cv4Var.w.b;
        au4 au4Var2 = cv4Var.y;
        if (au4Var2 != null) {
            au4Var2.p().o.z(au4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            cze.e();
        }
    }

    @Override
    public final void B0() {
    }

    @Override
    public final void c() {
    }

    @Override
    public final void m() {
    }

    @Override
    public final void o0() {
    }

    @Override
    public final void K0(Object obj) {
    }

    @Override
    public final void V(k2d k2dVar) {
    }

    public kf4(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public kf4(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public kf4(Object obj) {
        this.a = (byte) 20;
        this.c = obj;
        this.b = new ArrayList();
    }

    public kf4(ybh ybhVar) {
        this.a = (byte) 6;
        ryh.h(ybhVar);
        this.b = ybhVar;
    }

    public kf4(cv4 cv4Var) {
        this.a = (byte) 5;
        this.b = cv4Var;
        this.c = new CopyOnWriteArrayList();
    }

    public kf4(j0b[] j0bVarArr) {
        this.a = (byte) 17;
        this.b = j0bVarArr;
        this.c = new d5i((byte) 23);
    }

    public kf4(ha6 ha6Var, nif nifVar) {
        this.a = (byte) 11;
        this.b = ha6Var;
        this.c = (sh6) new hj8(nifVar, sh6.d).L1(sh6.class);
    }

    public kf4(bre breVar) {
        this.a = (byte) 26;
        this.b = breVar;
        this.c = new r88();
    }

    public kf4(g68 g68Var) {
        this.a = (byte) 21;
        this.b = g68Var;
    }

    public kf4(Object obj, byte b) {
        this.a = b;
        this.c = null;
        this.b = obj;
    }

    public kf4(en4 en4Var) {
        this.a = (byte) 24;
        this.c = en4Var;
    }

    public kf4(ArrayList arrayList, ArrayList arrayList2) {
        this.a = (byte) 7;
        int size = arrayList.size();
        this.b = new int[size];
        this.c = new float[size];
        for (int i = 0; i < size; i++) {
            ((int[]) this.b)[i] = ((Integer) arrayList.get(i)).intValue();
            ((float[]) this.c)[i] = ((Float) arrayList2.get(i)).floatValue();
        }
    }

    public kf4(int i, int i2) {
        this.a = (byte) 7;
        this.b = new int[]{i, i2};
        this.c = new float[]{0.0f, 1.0f};
    }

    public kf4(Context context, MediaSessionCompat$Token mediaSessionCompat$Token) {
        this.a = (byte) 13;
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
        ej6.j("sessionToken must not be null");
        throw null;
    }

    public kf4(int i, int i2, int i3) {
        this.a = (byte) 7;
        this.b = new int[]{i, i2, i3};
        this.c = new float[]{0.0f, 0.5f, 1.0f};
    }

    public kf4(gj9 gj9Var, int[] iArr) {
        this.a = (byte) 19;
        this.b = fv5.q(gj9Var);
        this.c = iArr;
    }

    public kf4(PremiumPreviewFragment premiumPreviewFragment) {
        this.a = (byte) 25;
        this.c = premiumPreviewFragment;
        this.b = new Paint();
    }

    @Override
    public final void N0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
