package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.SurfaceTexture;
import android.media.MediaExtractor;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.Editable;
import android.util.Log;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import j$.util.DesugarCollections;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONException;
import org.json.JSONObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.SecretMediaViewer;
import org.xml.sax.Attributes;
public final class rq4 implements kq4, v22, ew5, e0b, e55, z59, m89, od6, yo9, tpc, SuccessContinuation, thb {
    public final byte a;
    public Object b;
    public Object c;

    public rq4(Attributes attributes, HashMap hashMap) {
        this.a = (byte) 29;
        this.c = attributes;
        String k = mqb.k("style", attributes);
        if (k != null) {
            ArrayList arrayList = new ArrayList();
            this.b = arrayList;
            arrayList.add(new kqb(k));
            return;
        }
        String k2 = mqb.k("class", attributes);
        if (k2 != null) {
            this.b = new ArrayList();
            for (String str : k2.split(" ")) {
                kqb kqbVar = (kqb) hashMap.get(str.trim());
                if (kqbVar != null) {
                    ((ArrayList) this.b).add(kqbVar);
                }
            }
        }
    }

    @Override
    public final void A(p1 p1Var) {
        p1Var.run();
    }

    public final rb0 B() {
        JSONObject jSONObject;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[16384];
        try {
            FileInputStream fileInputStream = new FileInputStream(v());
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
        int i = rb0.h;
        byte b = (byte) (((byte) (0 | 2)) | 1);
        int i2 = dt8.G(5)[optInt];
        if (i2 != 0) {
            byte b2 = (byte) (((byte) (b | 2)) | 1);
            if (b2 == 3 && i2 != 0) {
                return new rb0(optString, i2, optString2, optString3, optLong2, optLong, optString4);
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
            trb.b(zu2.m("Missing required properties:", sb));
            return null;
        }
        zad.f("Null registrationStatus");
        return null;
    }

    @Override
    public final void C() {
        ((wj9) this.b).d((xj9) this.c);
    }

    @Override
    public final void C1(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        b32 b32Var = (b32) this.b;
        try {
            HashMap<Object, Object> selectedPhotos = b32Var.p1.getSelectedPhotos();
            if (!selectedPhotos.isEmpty()) {
                uu6 uu6Var = (uu6) selectedPhotos.values().iterator().next();
                String str = uu6Var.h;
                if (str == null) {
                    str = uu6Var.I;
                }
                k56 k56Var = (k56) this.c;
                k56Var.U(k56Var.X(str, true));
                b32Var.dismiss();
            }
        } catch (Throwable th) {
            cg4.g(th, true);
        }
    }

    public final void D() {
        hk2 hk2Var = (hk2) this.b;
        hk2Var.getClass();
        try {
            g2f g2fVar = (g2f) hk2Var.a;
            g2fVar.V(g2fVar.R(), 1);
            ((t65) this.c).c.remove(hk2Var);
        } catch (RemoteException e) {
            zad.g(e);
        }
    }

    public final void E(int i) {
        hk2 hk2Var = (hk2) this.b;
        hk2Var.getClass();
        try {
            g2f g2fVar = (g2f) hk2Var.a;
            Parcel R = g2fVar.R();
            R.writeInt(i);
            g2fVar.V(R, 11);
        } catch (RemoteException e) {
            zad.g(e);
        }
    }

    public final void F(double d) {
        hk2 hk2Var = (hk2) this.b;
        hk2Var.getClass();
        try {
            g2f g2fVar = (g2f) hk2Var.a;
            Parcel R = g2fVar.R();
            R.writeDouble(d);
            g2fVar.V(R, 5);
        } catch (RemoteException e) {
            zad.g(e);
        }
    }

    @Override
    public final void F1(zo9 zo9Var) {
        ((do9) this.b).p();
    }

    public final void G(int i) {
        hk2 hk2Var = (hk2) this.b;
        hk2Var.getClass();
        try {
            g2f g2fVar = (g2f) hk2Var.a;
            Parcel R = g2fVar.R();
            R.writeInt(i);
            g2fVar.V(R, 9);
        } catch (RemoteException e) {
            zad.g(e);
        }
    }

    public final List H(CharSequence charSequence) {
        charSequence.getClass();
        xya xyaVar = new xya((s89) this.c, this, charSequence);
        ArrayList arrayList = new ArrayList();
        while (xyaVar.hasNext()) {
            arrayList.add((String) xyaVar.next());
        }
        return DesugarCollections.unmodifiableList(arrayList);
    }

    @Override
    public final void I(zo9 zo9Var, int i, int i2) {
        hwb E0;
        do9 do9Var = (do9) this.b;
        if (!((eo9) this.c).d && i != i2 && (E0 = do9Var.E0()) != null) {
            if (!E0.w() || E0.W != do9Var.P0()) {
                zo9Var.post(new r01(this, zo9Var, i2, E0, do9Var, i));
            }
        }
    }

    @Override
    public final void J(float f, float f2, float f3, float f4, Canvas canvas) {
        Paint paint = (Paint) this.b;
        PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) this.c;
        vt8 vt8Var = premiumPreviewFragment.n0;
        if (premiumPreviewFragment.i0) {
            paint.setColor(premiumPreviewFragment.getThemedColor(eyb.U6));
            canvas.drawRect(f, f2, f3, f4, paint);
            return;
        }
        vt8Var.d(0, (-premiumPreviewFragment.e0.getMeasuredWidth()) * 0.1f * premiumPreviewFragment.c0, 0, premiumPreviewFragment.e0.getMeasuredWidth(), 0.0f, premiumPreviewFragment.e0.getMeasuredHeight());
        canvas.drawRect(f, f2, f3, f4, vt8Var.f);
    }

    @Override
    public final boolean O1(boolean z) {
        return false;
    }

    @Override
    public final boolean U(zo9 zo9Var) {
        return false;
    }

    @Override
    public final void U0(CharSequence charSequence) {
        ((do9) this.b).L0(charSequence);
    }

    @Override
    public final boolean U1() {
        System.currentTimeMillis();
        return true;
    }

    @Override
    public final boolean V() {
        return false;
    }

    @Override
    public final boolean a() {
        return false;
    }

    @Override
    public final void b(String str) {
        ((zmc) this.b).a(str);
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

    @Override
    public final void d(zo9 zo9Var) {
        ((do9) this.b).d(zo9Var);
    }

    @Override
    public final void e() {
        ((wj9) this.b).e();
    }

    @Override
    public final Closeable f(MediaExtractor mediaExtractor) {
        mediaExtractor.setDataSource((String) this.b);
        return null;
    }

    @Override
    public final java.lang.Object g(defpackage.lq4 r8, defpackage.qz2 r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rq4.g(lq4, qz2):java.lang.Object");
    }

    @Override
    public final Object mo22get() {
        switch (this.a) {
            case 17:
                return new gx8((Context) ((yw5) this.b).a, (fnc) ((z59) this.c).mo22get());
            default:
                return new fja((b2c) ((z59) this.b).mo22get(), (fnc) ((z59) this.c).mo22get());
        }
    }

    public final void h() {
        this.b = null;
        this.c = null;
    }

    @Override
    public final boolean j() {
        return false;
    }

    @Override
    public final StackTraceElement[] k(StackTraceElement[] stackTraceElementArr) {
        if (stackTraceElementArr.length <= 1024) {
            return stackTraceElementArr;
        }
        e0b[] e0bVarArr = (e0b[]) this.b;
        StackTraceElement[] stackTraceElementArr2 = stackTraceElementArr;
        for (int i = 0; i < 1; i++) {
            e0b e0bVar = e0bVarArr[i];
            if (stackTraceElementArr2.length <= 1024) {
                break;
            }
            stackTraceElementArr2 = e0bVar.k(stackTraceElementArr);
        }
        if (stackTraceElementArr2.length > 1024) {
            return ((in7) this.c).k(stackTraceElementArr2);
        }
        return stackTraceElementArr2;
    }

    @Override
    public final boolean l() {
        return ((do9) this.b).Y0();
    }

    @Override
    public final void l1(Editable editable) {
        ((eo9) this.c).i();
        ((do9) this.b).m1();
    }

    public final void n(String str, PrintWriter printWriter) {
        boolean z;
        mh6 mh6Var = (mh6) this.c;
        if (mh6Var.b.c > 0) {
            printWriter.print(str);
            printWriter.println("Loaders:");
            String concat = str.concat("    ");
            int i = 0;
            while (true) {
                bya byaVar = mh6Var.b;
                if (i < byaVar.c) {
                    lh6 lh6Var = (lh6) byaVar.b[i];
                    printWriter.print(str);
                    printWriter.print("  #");
                    printWriter.print(mh6Var.b.a[i]);
                    printWriter.print(": ");
                    printWriter.println(lh6Var.toString());
                    printWriter.print(concat);
                    printWriter.print("mId=");
                    printWriter.print(0);
                    printWriter.print(" mArgs=");
                    Object obj = null;
                    printWriter.println((Object) null);
                    printWriter.print(concat);
                    printWriter.print("mLoader=");
                    printWriter.println(lh6Var.l);
                    pjd pjdVar = lh6Var.l;
                    String concat2 = concat.concat("  ");
                    pjdVar.getClass();
                    printWriter.print(concat2);
                    printWriter.print("mId=");
                    printWriter.print(0);
                    printWriter.print(" mListener=");
                    printWriter.println(pjdVar.a);
                    if (pjdVar.b || pjdVar.e) {
                        printWriter.print(concat2);
                        printWriter.print("mStarted=");
                        printWriter.print(pjdVar.b);
                        printWriter.print(" mContentChanged=");
                        printWriter.print(pjdVar.e);
                        printWriter.print(" mProcessingChange=");
                        printWriter.println(false);
                    }
                    if (pjdVar.c || pjdVar.d) {
                        printWriter.print(concat2);
                        printWriter.print("mAbandoned=");
                        printWriter.print(pjdVar.c);
                        printWriter.print(" mReset=");
                        printWriter.println(pjdVar.d);
                    }
                    if (pjdVar.g != null) {
                        printWriter.print(concat2);
                        printWriter.print("mTask=");
                        printWriter.print(pjdVar.g);
                        printWriter.print(" waiting=");
                        pjdVar.g.getClass();
                        printWriter.println(false);
                    }
                    if (pjdVar.h != null) {
                        printWriter.print(concat2);
                        printWriter.print("mCancellingTask=");
                        printWriter.print(pjdVar.h);
                        printWriter.print(" waiting=");
                        pjdVar.h.getClass();
                        printWriter.println(false);
                    }
                    if (lh6Var.n != null) {
                        printWriter.print(concat);
                        printWriter.print("mCallbacks=");
                        printWriter.println(lh6Var.n);
                        w41 w41Var = lh6Var.n;
                        String concat3 = concat.concat("  ");
                        w41Var.getClass();
                        printWriter.print(concat3);
                        printWriter.print("mDeliveredData=");
                        printWriter.println(w41Var.b);
                    }
                    printWriter.print(concat);
                    printWriter.print("mData=");
                    pjd pjdVar2 = lh6Var.l;
                    Object obj2 = lh6Var.e;
                    if (obj2 != dq7.k) {
                        obj = obj2;
                    }
                    pjdVar2.getClass();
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
                    if (lh6Var.c > 0) {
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

    @Override
    public final void o(n89 n89Var) {
        bm.E2(n89Var);
        ((Runnable) this.c).run();
    }

    @Override
    public final void onError(vpc vpcVar, Exception exc) {
        SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.c;
        int i = secretMediaViewer.a0;
        if (i > 0) {
            secretMediaViewer.a0 = i - 1;
            bm.g3(new uy9(this, (File) this.b, (byte) 12), 100L);
            return;
        }
        cg4.g(exc, true);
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
        u6a u6aVar = secretMediaViewer.h1;
        if (secretMediaViewer.E != null && secretMediaViewer.g0 != null) {
            bm.r(u6aVar);
            bm.f3(u6aVar);
            if (i != 4 && i != 1) {
                try {
                    secretMediaViewer.b.getWindow().addFlags(128);
                } catch (Exception e) {
                    cg4.g(e, true);
                }
            } else {
                try {
                    secretMediaViewer.b.getWindow().clearFlags(128);
                } catch (Exception e2) {
                    cg4.g(e2, true);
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
        gy gyVar = ((SecretMediaViewer) this.c).x;
        if (gyVar != null) {
            if (i2 == 0) {
                f2 = 1.0f;
            } else {
                f2 = (i * f) / i2;
            }
            gyVar.a(f2, 0);
        }
    }

    @Override
    public final boolean p(float f) {
        return false;
    }

    public final void q(int[] iArr, int i) {
        cz4 cz4Var = (cz4) this.b;
        if (i != 0) {
            int length = iArr.length - i;
            if (length > 0) {
                ArrayList arrayList = (ArrayList) this.c;
                if (i >= arrayList.size()) {
                    dz4 dz4Var = (dz4) o40.h(1, arrayList);
                    for (int size = arrayList.size(); size <= i; size++) {
                        dz4Var = dz4Var.g(new dz4(cz4Var, new int[]{1, cz4Var.a[(size - 1) + (cz4Var.g ? 1 : 0)]}));
                        arrayList.add(dz4Var);
                    }
                }
                dz4 dz4Var2 = (dz4) arrayList.get(i);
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
                            iArr4[i4] = cz4Var.c(iArr2[i4], 1);
                        }
                        dz4 dz4Var3 = new dz4(cz4Var, iArr4);
                        if (cz4Var.equals(dz4Var2.a)) {
                            if (!dz4Var2.e()) {
                                dz4 dz4Var4 = cz4Var.c;
                                int b = cz4Var.b(dz4Var2.c(dz4Var2.d()));
                                while (dz4Var3.d() >= dz4Var2.d() && !dz4Var3.e()) {
                                    int d = dz4Var3.d() - dz4Var2.d();
                                    int c = cz4Var.c(dz4Var3.c(dz4Var3.d()), b);
                                    dz4 h = dz4Var2.h(d, c);
                                    dz4Var4 = dz4Var4.a(cz4Var.a(d, c));
                                    dz4Var3 = dz4Var3.a(h);
                                }
                                int[] iArr5 = new dz4[]{dz4Var4, dz4Var3}[1].b;
                                int length3 = i - iArr5.length;
                                for (int i5 = 0; i5 < length3; i5++) {
                                    iArr[length + i5] = 0;
                                }
                                System.arraycopy(iArr5, 0, iArr, length + length3, iArr5.length);
                                return;
                            }
                            hi6.j("Divide by 0");
                            return;
                        }
                        hi6.j("GenericGFPolys do not have same GenericGF field");
                        return;
                    }
                    jd8.h();
                    return;
                }
                jd8.h();
                return;
            }
            hi6.j("No data bytes provided");
            return;
        }
        hi6.j("No error correction bytes");
    }

    public final com.google.android.datatransport.cct.CctBackendFactory s(java.lang.String r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rq4.s(java.lang.String):com.google.android.datatransport.cct.CctBackendFactory");
    }

    @Override
    public final boolean s0(zo9 zo9Var) {
        return false;
    }

    @Override
    public final Task then(Object obj) {
        ?? r3;
        Closeable closeable;
        Void r9 = (Void) obj;
        ud1 ud1Var = (ud1) this.c;
        JSONObject jSONObject = (JSONObject) ((y23) ((w37) this.b).d).a.submit(new gl(this, (byte) 3)).get();
        Closeable closeable2 = null;
        if (jSONObject != null) {
            oka N2 = ((jv8) ud1Var.c).N2(jSONObject);
            yi9 yi9Var = (yi9) ud1Var.d;
            long j = N2.c;
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", "Writing settings to cache file...", null);
            }
            try {
                jSONObject.put("expires_at", j);
                r3 = new FileWriter((File) yi9Var.a);
                try {
                    try {
                        r3.write(jSONObject.toString());
                        r3.flush();
                        closeable = r3;
                    } catch (Throwable th) {
                        th = th;
                        closeable2 = r3;
                        up2.b(closeable2, "Failed to close settings writer.");
                        throw th;
                    }
                } catch (Exception e) {
                    e = e;
                    Log.e("FirebaseCrashlytics", "Failed to cache settings", e);
                    closeable = r3;
                    up2.b(closeable, "Failed to close settings writer.");
                    ud1.f("Loaded settings: ", jSONObject);
                    String str = ((ila) ud1Var.b).f;
                    SharedPreferences.Editor edit = ((Context) ud1Var.a).getSharedPreferences("com.google.firebase.crashlytics", 0).edit();
                    r3 = "existing_instance_identifier";
                    edit.putString("existing_instance_identifier", str);
                    edit.apply();
                    ((AtomicReference) ud1Var.g).set(N2);
                    ((TaskCompletionSource) ((AtomicReference) ud1Var.h).get()).trySetResult(N2);
                    return Tasks.forResult(null);
                }
            } catch (Exception e2) {
                e = e2;
                r3 = 0;
            } catch (Throwable th2) {
                th = th2;
                up2.b(closeable2, "Failed to close settings writer.");
                throw th;
            }
            up2.b(closeable, "Failed to close settings writer.");
            ud1.f("Loaded settings: ", jSONObject);
            String str2 = ((ila) ud1Var.b).f;
            SharedPreferences.Editor edit2 = ((Context) ud1Var.a).getSharedPreferences("com.google.firebase.crashlytics", 0).edit();
            r3 = "existing_instance_identifier";
            edit2.putString("existing_instance_identifier", str2);
            edit2.apply();
            ((AtomicReference) ud1Var.g).set(N2);
            ((TaskCompletionSource) ((AtomicReference) ud1Var.h).get()).trySetResult(N2);
        }
        return Tasks.forResult(null);
    }

    public final String toString() {
        switch (this.a) {
            case 6:
                StringBuilder sb = new StringBuilder(128);
                sb.append("LoaderManager{");
                sb.append(Integer.toHexString(System.identityHashCode(this)));
                sb.append(" in ");
                Class<?> cls = ((y96) this.b).getClass();
                sb.append(cls.getSimpleName());
                sb.append("{");
                sb.append(Integer.toHexString(System.identityHashCode(cls)));
                sb.append("}}");
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public final String u(String str) {
        ArrayList arrayList = (ArrayList) this.b;
        String str2 = null;
        if (arrayList != null && !arrayList.isEmpty()) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                str2 = (String) ((kqb) arrayList.get(i)).a.get(str);
                if (str2 != null) {
                    break;
                }
            }
        }
        if (str2 == null) {
            return mqb.k(str, (Attributes) this.c);
        }
        return str2;
    }

    public final File v() {
        if (((File) this.b) == null) {
            synchronized (this) {
                if (((File) this.b) == null) {
                    String str = "PersistedInstallation." + ((jm4) this.c).d() + ".json";
                    jm4 jm4Var = (jm4) this.c;
                    jm4Var.a();
                    File file = new File(jm4Var.a.getNoBackupFilesDir(), str);
                    this.b = file;
                    if (file.exists()) {
                        return (File) this.b;
                    }
                    jm4 jm4Var2 = (jm4) this.c;
                    jm4Var2.a();
                    File file2 = new File(jm4Var2.a.getFilesDir(), str);
                    if (file2.exists() && !file2.renameTo((File) this.b)) {
                        Log.e("PersistedInstallation", "Unable to move the file from back up to non back up directory", new IOException("Unable to move the file from back up to non back up directory"));
                        return file2;
                    }
                }
            }
        }
        return (File) this.b;
    }

    @Override
    public final dw5 v1(yt4 yt4Var) {
        int i;
        ArrayList arrayList = (ArrayList) this.c;
        ArrayList arrayList2 = (ArrayList) yt4Var.b;
        if (arrayList2 != null) {
            i = arrayList2.size();
        } else {
            i = 0;
        }
        if (i > 0) {
            ArrayList arrayList3 = new ArrayList(arrayList.size() + i);
            arrayList3.addAll(arrayList);
            arrayList3.addAll(arrayList2);
            arrayList = arrayList3;
        }
        return new zr6(yt4Var, (ArrayList) this.b, arrayList);
    }

    public final java.lang.Integer w(java.lang.String r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rq4.w(java.lang.String):java.lang.Integer");
    }

    public final void x(rb0 rb0Var) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("Fid", rb0Var.a);
            jSONObject.put("Status", dt8.F(rb0Var.b));
            jSONObject.put("AuthToken", rb0Var.c);
            jSONObject.put("RefreshToken", rb0Var.d);
            jSONObject.put("TokenCreationEpochInSecs", rb0Var.f);
            jSONObject.put("ExpiresInSecs", rb0Var.e);
            jSONObject.put("FisError", rb0Var.g);
            jm4 jm4Var = (jm4) this.c;
            jm4Var.a();
            File createTempFile = File.createTempFile("PersistedInstallation", "tmp", jm4Var.a.getFilesDir());
            FileOutputStream fileOutputStream = new FileOutputStream(createTempFile);
            fileOutputStream.write(jSONObject.toString().getBytes("UTF-8"));
            fileOutputStream.close();
            if (!createTempFile.renameTo(v())) {
                throw new IOException("unable to rename the tmpfile to PersistedInstallation");
            }
        } catch (IOException | JSONException unused) {
        }
    }

    public final boolean y(z47 z47Var, String str) {
        int i = z47Var.b;
        Context context = (Context) this.b;
        if (i < 0) {
            if (context.getPackageManager().checkPermission(str, z47Var.a) == 0) {
                return true;
            }
            return false;
        } else if (context.checkPermission(str, i, z47Var.c) == 0) {
            return true;
        } else {
            return false;
        }
    }

    @Override
    public final void z(int i, int i2) {
        ((do9) this.b).d1(i, i2);
    }

    @Override
    public final void onRenderedFirstFrame(ok okVar) {
    }

    @Override
    public final void B0() {
    }

    @Override
    public final void M0() {
    }

    @Override
    public final void r() {
    }

    @Override
    public final void v0() {
    }

    @Override
    public final void T0(Object obj) {
    }

    @Override
    public final void i(boolean z) {
    }

    @Override
    public final void i1(TLRPC.User user) {
    }

    @Override
    public final void onSeekFinished(ok okVar) {
    }

    @Override
    public final void onSeekStarted(ok okVar) {
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    public rq4(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public rq4(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public rq4() {
        this.a = (byte) 12;
        this.b = new AtomicInteger();
        this.c = new AtomicInteger();
    }

    public rq4(e0b[] e0bVarArr) {
        this.a = (byte) 11;
        this.b = e0bVarArr;
        this.c = new in7((byte) 22);
    }

    public rq4(cz4 cz4Var) {
        this.a = (byte) 19;
        this.b = cz4Var;
        ArrayList arrayList = new ArrayList();
        this.c = arrayList;
        arrayList.add(new dz4(cz4Var, new int[]{1}));
    }

    public rq4(y96 y96Var, csc cscVar) {
        this.a = (byte) 6;
        this.b = y96Var;
        this.c = (mh6) new lx8(cscVar, mh6.d).g(mh6.class);
    }

    public rq4(byte[] bArr) {
        this.a = (byte) 8;
        this.b = bArr;
    }

    public rq4(jm4 jm4Var) {
        this.a = (byte) 15;
        this.c = jm4Var;
    }

    public rq4(Context context) {
        this.a = (byte) 10;
        this.c = null;
        this.b = context;
    }

    public rq4(s89 s89Var) {
        this.a = (byte) 26;
        ll1 ll1Var = ll1.f;
        this.c = s89Var;
        this.b = ll1Var;
    }

    public rq4(PremiumPreviewFragment premiumPreviewFragment) {
        this.a = (byte) 16;
        this.c = premiumPreviewFragment;
        this.b = new Paint();
    }

    public rq4(byte b) {
        this.a = b;
    }

    @Override
    public final void V0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
