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
public final class jf4 implements d78, er4, p22, ec6, oya, f55, u65, mk0, d99 {
    public final byte a;
    public Object b;
    public Object c;

    public jf4(byte b) {
        this.a = b;
        switch (b) {
            case 18:
                this.b = new v37((byte) 24);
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

    public final void A(zt4 zt4Var, boolean z) {
        zt4 zt4Var2 = ((bv4) this.b).y;
        if (zt4Var2 != null) {
            zt4Var2.p().o.A(zt4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            wte.g();
        }
    }

    public final void B(zt4 zt4Var, boolean z) {
        zt4 zt4Var2 = ((bv4) this.b).y;
        if (zt4Var2 != null) {
            zt4Var2.p().o.B(zt4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            wte.g();
        }
    }

    public final void C(zt4 zt4Var, Bundle bundle, boolean z) {
        zt4 zt4Var2 = ((bv4) this.b).y;
        if (zt4Var2 != null) {
            zt4Var2.p().o.C(zt4Var, bundle, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            wte.g();
        }
    }

    @Override
    public final StackTraceElement[] D(StackTraceElement[] stackTraceElementArr) {
        if (stackTraceElementArr.length <= 1024) {
            return stackTraceElementArr;
        }
        oya[] oyaVarArr = (oya[]) this.b;
        StackTraceElement[] stackTraceElementArr2 = stackTraceElementArr;
        for (int i = 0; i < 1; i++) {
            oya oyaVar = oyaVarArr[i];
            if (stackTraceElementArr2.length <= 1024) {
                break;
            }
            stackTraceElementArr2 = oyaVar.D(stackTraceElementArr);
        }
        if (stackTraceElementArr2.length > 1024) {
            return ((k1i) this.c).D(stackTraceElementArr2);
        }
        return stackTraceElementArr2;
    }

    public final void E(zt4 zt4Var, boolean z) {
        zt4 zt4Var2 = ((bv4) this.b).y;
        if (zt4Var2 != null) {
            zt4Var2.p().o.E(zt4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            wte.g();
        }
    }

    public final void F(zt4 zt4Var, boolean z) {
        zt4 zt4Var2 = ((bv4) this.b).y;
        if (zt4Var2 != null) {
            zt4Var2.p().o.F(zt4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            wte.g();
        }
    }

    public final void G(zt4 zt4Var, boolean z) {
        zt4 zt4Var2 = ((bv4) this.b).y;
        if (zt4Var2 != null) {
            zt4Var2.p().o.G(zt4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            wte.g();
        }
    }

    public final void H(String str, PrintWriter printWriter) {
        boolean z;
        oh6 oh6Var = (oh6) this.c;
        if (oh6Var.b.c > 0) {
            printWriter.print(str);
            printWriter.println("Loaders:");
            String concat = str.concat("    ");
            int i = 0;
            while (true) {
                mwa mwaVar = oh6Var.b;
                if (i < mwaVar.c) {
                    nh6 nh6Var = (nh6) mwaVar.b[i];
                    printWriter.print(str);
                    printWriter.print("  #");
                    printWriter.print(oh6Var.b.a[i]);
                    printWriter.print(": ");
                    printWriter.println(nh6Var.toString());
                    printWriter.print(concat);
                    printWriter.print("mId=");
                    printWriter.print(0);
                    printWriter.print(" mArgs=");
                    Object obj = null;
                    printWriter.println((Object) null);
                    printWriter.print(concat);
                    printWriter.print("mLoader=");
                    printWriter.println(nh6Var.l);
                    h6g h6gVar = nh6Var.l;
                    String concat2 = concat.concat("  ");
                    h6gVar.getClass();
                    printWriter.print(concat2);
                    printWriter.print("mId=");
                    printWriter.print(0);
                    printWriter.print(" mListener=");
                    printWriter.println(h6gVar.a);
                    if (h6gVar.b || h6gVar.e) {
                        printWriter.print(concat2);
                        printWriter.print("mStarted=");
                        printWriter.print(h6gVar.b);
                        printWriter.print(" mContentChanged=");
                        printWriter.print(h6gVar.e);
                        printWriter.print(" mProcessingChange=");
                        printWriter.println(false);
                    }
                    if (h6gVar.c || h6gVar.d) {
                        printWriter.print(concat2);
                        printWriter.print("mAbandoned=");
                        printWriter.print(h6gVar.c);
                        printWriter.print(" mReset=");
                        printWriter.println(h6gVar.d);
                    }
                    if (h6gVar.g != null) {
                        printWriter.print(concat2);
                        printWriter.print("mTask=");
                        printWriter.print(h6gVar.g);
                        printWriter.print(" waiting=");
                        h6gVar.g.getClass();
                        printWriter.println(false);
                    }
                    if (h6gVar.h != null) {
                        printWriter.print(concat2);
                        printWriter.print("mCancellingTask=");
                        printWriter.print(h6gVar.h);
                        printWriter.print(" waiting=");
                        h6gVar.h.getClass();
                        printWriter.println(false);
                    }
                    if (nh6Var.n != null) {
                        printWriter.print(concat);
                        printWriter.print("mCallbacks=");
                        printWriter.println(nh6Var.n);
                        e51 e51Var = nh6Var.n;
                        String concat3 = concat.concat("  ");
                        e51Var.getClass();
                        printWriter.print(concat3);
                        printWriter.print("mDeliveredData=");
                        printWriter.println(e51Var.b);
                    }
                    printWriter.print(concat);
                    printWriter.print("mData=");
                    h6g h6gVar2 = nh6Var.l;
                    Object obj2 = nh6Var.e;
                    if (obj2 != hq7.k) {
                        obj = obj2;
                    }
                    h6gVar2.getClass();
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
                    if (nh6Var.c > 0) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jf4.I(java.lang.String):com.google.android.datatransport.cct.CctBackendFactory");
    }

    public final File J() {
        if (((File) this.b) == null) {
            synchronized (this) {
                if (((File) this.b) == null) {
                    String str = "PersistedInstallation." + ((dn4) this.c).d() + ".json";
                    dn4 dn4Var = (dn4) this.c;
                    dn4Var.a();
                    File file = new File(dn4Var.a.getNoBackupFilesDir(), str);
                    this.b = file;
                    if (file.exists()) {
                        return (File) this.b;
                    }
                    dn4 dn4Var2 = (dn4) this.c;
                    dn4Var2.a();
                    File file2 = new File(dn4Var2.a.getFilesDir(), str);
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

    @Override
    public final boolean K1() {
        System.currentTimeMillis();
        return true;
    }

    public final kv6 L() {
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

    public final boolean M(Long l) {
        boolean z;
        synchronized (((HashMap) this.c)) {
            wg9 wg9Var = (wg9) ((HashMap) this.c).get(l);
            if (wg9Var != null && !wg9Var.isEmpty()) {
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
            jSONObject.put("Status", vs8.F(kc0Var.b));
            jSONObject.put("AuthToken", kc0Var.c);
            jSONObject.put("RefreshToken", kc0Var.d);
            jSONObject.put("TokenCreationEpochInSecs", kc0Var.f);
            jSONObject.put("ExpiresInSecs", kc0Var.e);
            jSONObject.put("FisError", kc0Var.g);
            dn4 dn4Var = (dn4) this.c;
            dn4Var.a();
            File createTempFile = File.createTempFile("PersistedInstallation", "tmp", dn4Var.a.getFilesDir());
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
        f87 f87Var = (f87) this.c;
        x77 x77Var = f87Var.f;
        boolean z2 = false;
        if (f87Var.getNeededLayoutManager() != f87Var.getCurrentLayoutManager() && f87Var.a()) {
            if (x77Var.Q0 > 0) {
                f87Var.S = true;
                f87Var.o(false);
                return;
            }
            f87Var.b.setLayoutManager(f87Var.getNeededLayoutManager());
        }
        if (z && !f87Var.a()) {
            z = false;
        }
        if (!z || x77Var.K() > 0) {
            z2 = z;
        }
        f87Var.o(z2);
    }

    public final void P(boolean z) {
        ((f87) this.c).l(z);
    }

    public final void Q(String str, String str2) {
        boolean equals = "PHONE_VERIFICATION_NEEDED".equals(str);
        u98 u98Var = ((g98) this.c).a;
        if (equals) {
            u98Var.Z1(true, str2, (su7) this.b, this, u98Var.F1);
        } else {
            u98Var.Y1(true, false);
        }
    }

    public final void R() {
        long j;
        f87 f87Var = (f87) this.c;
        av6 av6Var = f87Var.O;
        if (f87Var.b.getLayoutManager() != f87Var.d && f87Var.N) {
            nm.r(av6Var);
            if (((e) this.b).getFragmentBeginToShow()) {
                j = 0;
            } else {
                j = 100;
            }
            nm.i3(av6Var, j);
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
        int i2 = vs8.G(5)[optInt];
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
            vce.b(du2.o("Missing required properties:", sb));
            return null;
        }
        i1g.h("Null registrationStatus");
        return null;
    }

    public final void T(d17 d17Var) {
        if (d17Var != null) {
            if (!((Set) this.c).add(d17Var)) {
                Log.w("MediaControllerCompat", "the callback has already been registered");
                return;
            }
            Handler handler = new Handler();
            d17Var.f(handler);
            a aVar = (a) this.b;
            aVar.a.registerCallback(d17Var.a, handler);
            synchronized (aVar.b) {
                if (aVar.e.a() != null) {
                    fv6 fv6Var = new fv6(d17Var);
                    aVar.d.put(d17Var, fv6Var);
                    d17Var.c = fv6Var;
                    try {
                        aVar.e.a().F(fv6Var);
                        d17Var.e(13, null, null);
                    } catch (RemoteException e) {
                        Log.e("MediaControllerCompat", "Dead object in registerCallback.", e);
                    }
                } else {
                    d17Var.c = null;
                    aVar.c.add(d17Var);
                }
            }
            return;
        }
        ji6.l("callback must not be null");
    }

    public final void U(int i) {
        try {
            e8h e8hVar = (e8h) this.b;
            Parcel R = e8hVar.R();
            R.writeInt(i);
            e8hVar.V(R, 16);
        } catch (RemoteException e) {
            i1g.i(e);
        }
    }

    public final void V(d17 d17Var) {
        if (d17Var != null) {
            if (!((Set) this.c).remove(d17Var)) {
                Log.w("MediaControllerCompat", "the callback has never been registered");
                return;
            }
            try {
                ((a) this.b).b(d17Var);
                return;
            } finally {
                d17Var.f(null);
            }
        }
        ji6.l("callback must not be null");
    }

    @Override
    public final lk0 a(sd3 sd3Var, long j) {
        long j2 = sd3Var.d;
        int min = (int) Math.min(20000L, sd3Var.c - j2);
        z68 z68Var = (z68) this.c;
        z68Var.K(min);
        sd3Var.i(z68Var.a, 0, min, false);
        int i = -1;
        int i2 = -1;
        long j3 = -9223372036854775807L;
        while (z68Var.a() >= 4) {
            if (vo4.b(z68Var.b, z68Var.a) != 442) {
                z68Var.O(1);
            } else {
                z68Var.O(4);
                long c = e69.c(z68Var);
                if (c != -9223372036854775807L) {
                    long b = ((aoe) this.b).b(c);
                    if (b > j) {
                        if (j3 == -9223372036854775807L) {
                            return new lk0(b, -1, j2);
                        }
                        return new lk0(-9223372036854775807L, 0, j2 + i2);
                    }
                    int i3 = ((b + 100000) > j ? 1 : ((b + 100000) == j ? 0 : -1));
                    int i4 = z68Var.b;
                    if (i3 > 0) {
                        return new lk0(-9223372036854775807L, 0, j2 + i4);
                    }
                    i2 = i4;
                    j3 = b;
                }
                int i5 = z68Var.c;
                if (z68Var.a() < 10) {
                    z68Var.N(i5);
                } else {
                    z68Var.O(9);
                    int A = z68Var.A() & 7;
                    if (z68Var.a() < A) {
                        z68Var.N(i5);
                    } else {
                        z68Var.O(A);
                        if (z68Var.a() < 4) {
                            z68Var.N(i5);
                        } else {
                            if (vo4.b(z68Var.b, z68Var.a) == 443) {
                                z68Var.O(4);
                                int H = z68Var.H();
                                if (z68Var.a() < H) {
                                    z68Var.N(i5);
                                } else {
                                    z68Var.O(H);
                                }
                            }
                            while (true) {
                                if (z68Var.a() < 4) {
                                    break;
                                }
                                int b2 = vo4.b(z68Var.b, z68Var.a);
                                if (b2 == 442 || b2 == 441 || (b2 >>> 8) != 1) {
                                    break;
                                }
                                z68Var.O(4);
                                if (z68Var.a() < 2) {
                                    z68Var.N(i5);
                                    break;
                                }
                                z68Var.N(Math.min(z68Var.c, z68Var.b + z68Var.H()));
                            }
                        }
                    }
                }
                i = z68Var.b;
            }
        }
        if (j3 != -9223372036854775807L) {
            return new lk0(j3, -2, j2 + i);
        }
        return lk0.d;
    }

    @Override
    public final boolean a0() {
        return false;
    }

    @Override
    public final void b(c99 c99Var, int i) {
        int[] iArr = (int[]) this.c;
        try {
            c99Var.read((byte[]) this.b, iArr[0], i);
            iArr[0] = iArr[0] + i;
        } finally {
            c99Var.close();
        }
    }

    @Override
    public final EGLContext d(EGLDisplay eGLDisplay, int i, int[] iArr) {
        EGLContext eGLContext = (EGLContext) this.c;
        if (eGLContext == null) {
            EGLContext d = ((v37) this.b).d(eGLDisplay, i, iArr);
            this.c = d;
            return d;
        }
        return eGLContext;
    }

    @Override
    public final void e() {
        ((xq6) ((m82) this.c).e).s0();
    }

    @Override
    public final java.lang.Object f(defpackage.fr4 r10, defpackage.uy2 r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jf4.f(fr4, uy2):java.lang.Object");
    }

    @Override
    public final EGLSurface h(EGLDisplay eGLDisplay, Object obj, int i, boolean z) {
        return ((v37) this.b).h(eGLDisplay, obj, i, z);
    }

    @Override
    public final void i() {
        xq6 xq6Var = (xq6) ((m82) this.c).e;
        xq6Var.p0 = new b06(((fc6) this.b).getContext(), xq6Var.e, xq6Var.d, xq6Var.o0, xq6Var, xq6Var.n, true, xq6Var.h);
        xq6Var.p0.show();
    }

    @Override
    public final m55 j(int i, int i2, int i3) {
        return ((v37) this.b).j(i, i2, i3);
    }

    @Override
    public final void k(o1 o1Var) {
        o1Var.run();
    }

    @Override
    public final void n(float f, float f2, float f3, float f4, Canvas canvas) {
        Paint paint = (Paint) this.b;
        PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) this.c;
        ot8 ot8Var = premiumPreviewFragment.q0;
        if (premiumPreviewFragment.l0) {
            paint.setColor(premiumPreviewFragment.getThemedColor(aje.U6));
            canvas.drawRect(f, f2, f3, f4, paint);
            return;
        }
        ot8Var.d(0, (-premiumPreviewFragment.h0.getMeasuredWidth()) * 0.1f * premiumPreviewFragment.f0, 0, premiumPreviewFragment.h0.getMeasuredWidth(), 0.0f, premiumPreviewFragment.h0.getMeasuredHeight());
        canvas.drawRect(f, f2, f3, f4, ot8Var.f);
    }

    @Override
    public final EGLSurface o(EGLContext eGLContext, EGLDisplay eGLDisplay) {
        return ncg.i(eGLContext, eGLDisplay);
    }

    @Override
    public final void p() {
        byte[] bArr = t7f.b;
        ((z68) this.c).L(bArr.length, bArr);
    }

    @Override
    public final Object q(Uri uri, l93 l93Var) {
        cl4 cl4Var = (cl4) ((d78) this.b).q(uri, l93Var);
        List list = (List) this.c;
        if (list != null && !list.isEmpty()) {
            return (cl4) cl4Var.a(list);
        }
        return cl4Var;
    }

    public final void r(Object obj, String str) {
        int length = str.length();
        String valueOf = String.valueOf(obj);
        ((ArrayList) this.b).add(ss6.q(str, "=", valueOf, new StringBuilder(length + 1 + valueOf.length())));
    }

    @Override
    public final void r1(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        v22 v22Var = (v22) this.b;
        try {
            HashMap<Object, Object> selectedPhotos = v22Var.s1.getSelectedPhotos();
            if (!selectedPhotos.isEmpty()) {
                uu6 uu6Var = (uu6) selectedPhotos.values().iterator().next();
                String str = uu6Var.h;
                if (str == null) {
                    str = uu6Var.I;
                }
                t56 t56Var = (t56) this.c;
                t56Var.U(t56Var.X(str, true));
                v22Var.dismiss();
            }
        } catch (Throwable th) {
            tg4.g(th, true);
        }
    }

    @Override
    public final void s(EGLDisplay eGLDisplay) {
        EGLContext eGLContext = (EGLContext) this.c;
        if (eGLContext != null) {
            ncg.k(eGLContext, eGLDisplay);
        }
    }

    public final void t(zt4 zt4Var, boolean z) {
        zt4 zt4Var2 = ((bv4) this.b).y;
        if (zt4Var2 != null) {
            zt4Var2.p().o.t(zt4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            wte.g();
        }
    }

    public final String toString() {
        switch (this.a) {
            case 11:
                StringBuilder sb = new StringBuilder(128);
                sb.append("LoaderManager{");
                sb.append(Integer.toHexString(System.identityHashCode(this)));
                sb.append(" in ");
                Class<?> cls = ((da6) this.b).getClass();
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

    public final void u(zt4 zt4Var, boolean z) {
        bv4 bv4Var = (bv4) this.b;
        Context context = bv4Var.w.b;
        zt4 zt4Var2 = bv4Var.y;
        if (zt4Var2 != null) {
            zt4Var2.p().o.u(zt4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            wte.g();
        }
    }

    public final void v(zt4 zt4Var, boolean z) {
        zt4 zt4Var2 = ((bv4) this.b).y;
        if (zt4Var2 != null) {
            zt4Var2.p().o.v(zt4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            wte.g();
        }
    }

    public final void w(zt4 zt4Var, boolean z) {
        zt4 zt4Var2 = ((bv4) this.b).y;
        if (zt4Var2 != null) {
            zt4Var2.p().o.w(zt4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            wte.g();
        }
    }

    public final void x(zt4 zt4Var, boolean z) {
        zt4 zt4Var2 = ((bv4) this.b).y;
        if (zt4Var2 != null) {
            zt4Var2.p().o.x(zt4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            wte.g();
        }
    }

    public final void y(zt4 zt4Var, boolean z) {
        zt4 zt4Var2 = ((bv4) this.b).y;
        if (zt4Var2 != null) {
            zt4Var2.p().o.y(zt4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            wte.g();
        }
    }

    public final void z(zt4 zt4Var, boolean z) {
        bv4 bv4Var = (bv4) this.b;
        Context context = bv4Var.w.b;
        zt4 zt4Var2 = bv4Var.y;
        if (zt4Var2 != null) {
            zt4Var2.p().o.z(zt4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            wte.g();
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
    public final void p0() {
    }

    @Override
    public final void K0(Object obj) {
    }

    @Override
    public final void W(qzc qzcVar) {
    }

    public jf4(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public jf4(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public jf4(Object obj) {
        this.a = (byte) 20;
        this.c = obj;
        this.b = new ArrayList();
    }

    public jf4(e8h e8hVar) {
        this.a = (byte) 6;
        dvh.h(e8hVar);
        this.b = e8hVar;
    }

    public jf4(bv4 bv4Var) {
        this.a = (byte) 5;
        this.b = bv4Var;
        this.c = new CopyOnWriteArrayList();
    }

    public jf4(oya[] oyaVarArr) {
        this.a = (byte) 17;
        this.b = oyaVarArr;
        this.c = new k1i((byte) 23);
    }

    public jf4(da6 da6Var, qef qefVar) {
        this.a = (byte) 11;
        this.b = da6Var;
        this.c = (oh6) new ph8(qefVar, oh6.d).K1(oh6.class);
    }

    public jf4(aoe aoeVar) {
        this.a = (byte) 26;
        this.b = aoeVar;
        this.c = new z68();
    }

    public jf4(n48 n48Var) {
        this.a = (byte) 21;
        this.b = n48Var;
    }

    public jf4(Object obj, byte b) {
        this.a = b;
        this.c = null;
        this.b = obj;
    }

    public jf4(dn4 dn4Var) {
        this.a = (byte) 24;
        this.c = dn4Var;
    }

    public jf4(ArrayList arrayList, ArrayList arrayList2) {
        this.a = (byte) 7;
        int size = arrayList.size();
        this.b = new int[size];
        this.c = new float[size];
        for (int i = 0; i < size; i++) {
            ((int[]) this.b)[i] = ((Integer) arrayList.get(i)).intValue();
            ((float[]) this.c)[i] = ((Float) arrayList2.get(i)).floatValue();
        }
    }

    public jf4(int i, int i2) {
        this.a = (byte) 7;
        this.b = new int[]{i, i2};
        this.c = new float[]{0.0f, 1.0f};
    }

    public jf4(Context context, MediaSessionCompat$Token mediaSessionCompat$Token) {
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
        ji6.l("sessionToken must not be null");
        throw null;
    }

    public jf4(int i, int i2, int i3) {
        this.a = (byte) 7;
        this.b = new int[]{i, i2, i3};
        this.c = new float[]{0.0f, 0.5f, 1.0f};
    }

    public jf4(oh9 oh9Var, int[] iArr) {
        this.a = (byte) 19;
        this.b = dv5.q(oh9Var);
        this.c = iArr;
    }

    public jf4(PremiumPreviewFragment premiumPreviewFragment) {
        this.a = (byte) 25;
        this.c = premiumPreviewFragment;
        this.b = new Paint();
    }

    @Override
    public final void N0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
