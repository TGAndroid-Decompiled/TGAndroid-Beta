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
public final class oq4 implements hq4, v22, bw5, a0b, b55, v59, i89, ld6, uo9, kpc, SuccessContinuation, jhb {
    public final byte a;
    public Object b;
    public Object c;

    public oq4(Attributes attributes, HashMap hashMap) {
        this.a = (byte) 29;
        this.c = attributes;
        String k = bqb.k("style", attributes);
        if (k != null) {
            ArrayList arrayList = new ArrayList();
            this.b = arrayList;
            arrayList.add(new zpb(k));
            return;
        }
        String k2 = bqb.k("class", attributes);
        if (k2 != null) {
            this.b = new ArrayList();
            for (String str : k2.split(" ")) {
                zpb zpbVar = (zpb) hashMap.get(str.trim());
                if (zpbVar != null) {
                    ((ArrayList) this.b).add(zpbVar);
                }
            }
        }
    }

    @Override
    public final void A(p1 p1Var) {
        p1Var.run();
    }

    public final void B() {
        hk2 hk2Var = (hk2) this.b;
        hk2Var.getClass();
        try {
            u1f u1fVar = (u1f) hk2Var.a;
            u1fVar.V(u1fVar.R(), 1);
            ((q65) this.c).c.remove(hk2Var);
        } catch (RemoteException e) {
            oad.g(e);
        }
    }

    @Override
    public final void C() {
        ((sj9) this.b).d((tj9) this.c);
    }

    @Override
    public final void C1(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        b32 b32Var = (b32) this.b;
        try {
            HashMap<Object, Object> selectedPhotos = b32Var.p1.getSelectedPhotos();
            if (!selectedPhotos.isEmpty()) {
                qu6 qu6Var = (qu6) selectedPhotos.values().iterator().next();
                String str = qu6Var.h;
                if (str == null) {
                    str = qu6Var.I;
                }
                h56 h56Var = (h56) this.c;
                h56Var.U(h56Var.X(str, true));
                b32Var.dismiss();
            }
        } catch (Throwable th) {
            zf4.g(th, true);
        }
    }

    public final void D(int i) {
        hk2 hk2Var = (hk2) this.b;
        hk2Var.getClass();
        try {
            u1f u1fVar = (u1f) hk2Var.a;
            Parcel R = u1fVar.R();
            R.writeInt(i);
            u1fVar.V(R, 11);
        } catch (RemoteException e) {
            oad.g(e);
        }
    }

    public final void E(double d) {
        hk2 hk2Var = (hk2) this.b;
        hk2Var.getClass();
        try {
            u1f u1fVar = (u1f) hk2Var.a;
            Parcel R = u1fVar.R();
            R.writeDouble(d);
            u1fVar.V(R, 5);
        } catch (RemoteException e) {
            oad.g(e);
        }
    }

    public final void F(int i) {
        hk2 hk2Var = (hk2) this.b;
        hk2Var.getClass();
        try {
            u1f u1fVar = (u1f) hk2Var.a;
            Parcel R = u1fVar.R();
            R.writeInt(i);
            u1fVar.V(R, 9);
        } catch (RemoteException e) {
            oad.g(e);
        }
    }

    @Override
    public final void F1(vo9 vo9Var) {
        ((zn9) this.b).p();
    }

    public final List G(CharSequence charSequence) {
        charSequence.getClass();
        tya tyaVar = new tya((o89) this.c, this, charSequence);
        ArrayList arrayList = new ArrayList();
        while (tyaVar.hasNext()) {
            arrayList.add((String) tyaVar.next());
        }
        return DesugarCollections.unmodifiableList(arrayList);
    }

    @Override
    public final void I(vo9 vo9Var, int i, int i2) {
        yvb E0;
        zn9 zn9Var = (zn9) this.b;
        if (!((ao9) this.c).d && i != i2 && (E0 = zn9Var.E0()) != null) {
            if (!E0.w() || E0.W != zn9Var.P0()) {
                vo9Var.post(new r01(this, vo9Var, i2, E0, zn9Var, i));
            }
        }
    }

    @Override
    public final void J(float f, float f2, float f3, float f4, Canvas canvas) {
        Paint paint = (Paint) this.b;
        PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) this.c;
        rt8 rt8Var = premiumPreviewFragment.n0;
        if (premiumPreviewFragment.i0) {
            paint.setColor(premiumPreviewFragment.getThemedColor(vxb.U6));
            canvas.drawRect(f, f2, f3, f4, paint);
            return;
        }
        rt8Var.d(0, (-premiumPreviewFragment.e0.getMeasuredWidth()) * 0.1f * premiumPreviewFragment.c0, 0, premiumPreviewFragment.e0.getMeasuredWidth(), 0.0f, premiumPreviewFragment.e0.getMeasuredHeight());
        canvas.drawRect(f, f2, f3, f4, rt8Var.f);
    }

    @Override
    public final boolean O1(boolean z) {
        return false;
    }

    @Override
    public final boolean U(vo9 vo9Var) {
        return false;
    }

    @Override
    public final void U0(CharSequence charSequence) {
        ((zn9) this.b).L0(charSequence);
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
    public final void a(String str) {
        ((qmc) this.b).a(str);
    }

    @Override
    public final void b(j89 j89Var) {
        bm.E2(j89Var);
        ((Runnable) this.c).run();
    }

    public final void c() {
        this.b = null;
        this.c = null;
    }

    @Override
    public final void d(vo9 vo9Var) {
        ((zn9) this.b).d(vo9Var);
    }

    @Override
    public final void e() {
        ((sj9) this.b).e();
    }

    @Override
    public final String f() {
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
    public final java.lang.Object g(defpackage.iq4 r8, defpackage.qz2 r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oq4.g(iq4, qz2):java.lang.Object");
    }

    @Override
    public final Object mo21get() {
        switch (this.a) {
            case 17:
                return new cx8((Context) ((vw5) this.b).a, (wmc) ((v59) this.c).mo21get());
            default:
                return new bja((s1c) ((v59) this.b).mo21get(), (wmc) ((v59) this.c).mo21get());
        }
    }

    public final void h(String str, PrintWriter printWriter) {
        boolean z;
        jh6 jh6Var = (jh6) this.c;
        if (jh6Var.b.c > 0) {
            printWriter.print(str);
            printWriter.println("Loaders:");
            String concat = str.concat("    ");
            int i = 0;
            while (true) {
                xxa xxaVar = jh6Var.b;
                if (i < xxaVar.c) {
                    ih6 ih6Var = (ih6) xxaVar.b[i];
                    printWriter.print(str);
                    printWriter.print("  #");
                    printWriter.print(jh6Var.b.a[i]);
                    printWriter.print(": ");
                    printWriter.println(ih6Var.toString());
                    printWriter.print(concat);
                    printWriter.print("mId=");
                    printWriter.print(0);
                    printWriter.print(" mArgs=");
                    Object obj = null;
                    printWriter.println((Object) null);
                    printWriter.print(concat);
                    printWriter.print("mLoader=");
                    printWriter.println(ih6Var.l);
                    ejd ejdVar = ih6Var.l;
                    String concat2 = concat.concat("  ");
                    ejdVar.getClass();
                    printWriter.print(concat2);
                    printWriter.print("mId=");
                    printWriter.print(0);
                    printWriter.print(" mListener=");
                    printWriter.println(ejdVar.a);
                    if (ejdVar.b || ejdVar.e) {
                        printWriter.print(concat2);
                        printWriter.print("mStarted=");
                        printWriter.print(ejdVar.b);
                        printWriter.print(" mContentChanged=");
                        printWriter.print(ejdVar.e);
                        printWriter.print(" mProcessingChange=");
                        printWriter.println(false);
                    }
                    if (ejdVar.c || ejdVar.d) {
                        printWriter.print(concat2);
                        printWriter.print("mAbandoned=");
                        printWriter.print(ejdVar.c);
                        printWriter.print(" mReset=");
                        printWriter.println(ejdVar.d);
                    }
                    if (ejdVar.g != null) {
                        printWriter.print(concat2);
                        printWriter.print("mTask=");
                        printWriter.print(ejdVar.g);
                        printWriter.print(" waiting=");
                        ejdVar.g.getClass();
                        printWriter.println(false);
                    }
                    if (ejdVar.h != null) {
                        printWriter.print(concat2);
                        printWriter.print("mCancellingTask=");
                        printWriter.print(ejdVar.h);
                        printWriter.print(" waiting=");
                        ejdVar.h.getClass();
                        printWriter.println(false);
                    }
                    if (ih6Var.n != null) {
                        printWriter.print(concat);
                        printWriter.print("mCallbacks=");
                        printWriter.println(ih6Var.n);
                        w41 w41Var = ih6Var.n;
                        String concat3 = concat.concat("  ");
                        w41Var.getClass();
                        printWriter.print(concat3);
                        printWriter.print("mDeliveredData=");
                        printWriter.println(w41Var.b);
                    }
                    printWriter.print(concat);
                    printWriter.print("mData=");
                    ejd ejdVar2 = ih6Var.l;
                    Object obj2 = ih6Var.e;
                    if (obj2 != zp7.k) {
                        obj = obj2;
                    }
                    ejdVar2.getClass();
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
                    if (ih6Var.c > 0) {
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
    public final boolean j() {
        return false;
    }

    @Override
    public final StackTraceElement[] k(StackTraceElement[] stackTraceElementArr) {
        if (stackTraceElementArr.length <= 1024) {
            return stackTraceElementArr;
        }
        a0b[] a0bVarArr = (a0b[]) this.b;
        StackTraceElement[] stackTraceElementArr2 = stackTraceElementArr;
        for (int i = 0; i < 1; i++) {
            a0b a0bVar = a0bVarArr[i];
            if (stackTraceElementArr2.length <= 1024) {
                break;
            }
            stackTraceElementArr2 = a0bVar.k(stackTraceElementArr);
        }
        if (stackTraceElementArr2.length > 1024) {
            return ((en7) this.c).k(stackTraceElementArr2);
        }
        return stackTraceElementArr2;
    }

    @Override
    public final boolean l() {
        return ((zn9) this.b).Y0();
    }

    @Override
    public final void l1(Editable editable) {
        ((ao9) this.c).i();
        ((zn9) this.b).m1();
    }

    @Override
    public final Closeable n(MediaExtractor mediaExtractor) {
        mediaExtractor.setDataSource((String) this.b);
        return null;
    }

    public final void o(int[] iArr, int i) {
        zy4 zy4Var = (zy4) this.b;
        if (i != 0) {
            int length = iArr.length - i;
            if (length > 0) {
                ArrayList arrayList = (ArrayList) this.c;
                if (i >= arrayList.size()) {
                    az4 az4Var = (az4) o40.h(1, arrayList);
                    for (int size = arrayList.size(); size <= i; size++) {
                        az4Var = az4Var.g(new az4(zy4Var, new int[]{1, zy4Var.a[(size - 1) + (zy4Var.g ? 1 : 0)]}));
                        arrayList.add(az4Var);
                    }
                }
                az4 az4Var2 = (az4) arrayList.get(i);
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
                            iArr4[i4] = zy4Var.c(iArr2[i4], 1);
                        }
                        az4 az4Var3 = new az4(zy4Var, iArr4);
                        if (zy4Var.equals(az4Var2.a)) {
                            if (!az4Var2.e()) {
                                az4 az4Var4 = zy4Var.c;
                                int b = zy4Var.b(az4Var2.c(az4Var2.d()));
                                while (az4Var3.d() >= az4Var2.d() && !az4Var3.e()) {
                                    int d = az4Var3.d() - az4Var2.d();
                                    int c = zy4Var.c(az4Var3.c(az4Var3.d()), b);
                                    az4 h = az4Var2.h(d, c);
                                    az4Var4 = az4Var4.a(zy4Var.a(d, c));
                                    az4Var3 = az4Var3.a(h);
                                }
                                int[] iArr5 = new az4[]{az4Var4, az4Var3}[1].b;
                                int length3 = i - iArr5.length;
                                for (int i5 = 0; i5 < length3; i5++) {
                                    iArr[length + i5] = 0;
                                }
                                System.arraycopy(iArr5, 0, iArr, length + length3, iArr5.length);
                                return;
                            }
                            ei6.j("Divide by 0");
                            return;
                        }
                        ei6.j("GenericGFPolys do not have same GenericGF field");
                        return;
                    }
                    fd8.h();
                    return;
                }
                fd8.h();
                return;
            }
            ei6.j("No data bytes provided");
            return;
        }
        ei6.j("No error correction bytes");
    }

    @Override
    public final void onError(mpc mpcVar, Exception exc) {
        SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.c;
        int i = secretMediaViewer.a0;
        if (i > 0) {
            secretMediaViewer.a0 = i - 1;
            bm.g3(new ty9(this, (File) this.b, (byte) 11), 100L);
            return;
        }
        zf4.g(exc, true);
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
        q6a q6aVar = secretMediaViewer.h1;
        if (secretMediaViewer.E != null && secretMediaViewer.g0 != null) {
            bm.r(q6aVar);
            bm.f3(q6aVar);
            if (i != 4 && i != 1) {
                try {
                    secretMediaViewer.b.getWindow().addFlags(128);
                } catch (Exception e) {
                    zf4.g(e, true);
                }
            } else {
                try {
                    secretMediaViewer.b.getWindow().clearFlags(128);
                } catch (Exception e2) {
                    zf4.g(e2, true);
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

    public final com.google.android.datatransport.cct.CctBackendFactory q(java.lang.String r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oq4.q(java.lang.String):com.google.android.datatransport.cct.CctBackendFactory");
    }

    public final String s(String str) {
        ArrayList arrayList = (ArrayList) this.b;
        String str2 = null;
        if (arrayList != null && !arrayList.isEmpty()) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                str2 = (String) ((zpb) arrayList.get(i)).a.get(str);
                if (str2 != null) {
                    break;
                }
            }
        }
        if (str2 == null) {
            return bqb.k(str, (Attributes) this.c);
        }
        return str2;
    }

    @Override
    public final boolean s0(vo9 vo9Var) {
        return false;
    }

    @Override
    public final Task then(Object obj) {
        ?? r3;
        Closeable closeable;
        Void r9 = (Void) obj;
        ud1 ud1Var = (ud1) this.c;
        JSONObject jSONObject = (JSONObject) ((y23) ((s37) this.b).d).a.submit(new gl(this, (byte) 3)).get();
        Closeable closeable2 = null;
        if (jSONObject != null) {
            kka N2 = ((fv8) ud1Var.c).N2(jSONObject);
            ui9 ui9Var = (ui9) ud1Var.d;
            long j = N2.c;
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", "Writing settings to cache file...", null);
            }
            try {
                jSONObject.put("expires_at", j);
                r3 = new FileWriter((File) ui9Var.a);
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
                    String str = ((ela) ud1Var.b).f;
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
            String str2 = ((ela) ud1Var.b).f;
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
                Class<?> cls = ((v96) this.b).getClass();
                sb.append(cls.getSimpleName());
                sb.append("{");
                sb.append(Integer.toHexString(System.identityHashCode(cls)));
                sb.append("}}");
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public final File u() {
        if (((File) this.b) == null) {
            synchronized (this) {
                if (((File) this.b) == null) {
                    String str = "PersistedInstallation." + ((gm4) this.c).d() + ".json";
                    gm4 gm4Var = (gm4) this.c;
                    gm4Var.a();
                    File file = new File(gm4Var.a.getNoBackupFilesDir(), str);
                    this.b = file;
                    if (file.exists()) {
                        return (File) this.b;
                    }
                    gm4 gm4Var2 = (gm4) this.c;
                    gm4Var2.a();
                    File file2 = new File(gm4Var2.a.getFilesDir(), str);
                    if (file2.exists() && !file2.renameTo((File) this.b)) {
                        Log.e("PersistedInstallation", "Unable to move the file from back up to non back up directory", new IOException("Unable to move the file from back up to non back up directory"));
                        return file2;
                    }
                }
            }
        }
        return (File) this.b;
    }

    public final java.lang.Integer v(java.lang.String r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oq4.v(java.lang.String):java.lang.Integer");
    }

    @Override
    public final aw5 v1(vt4 vt4Var) {
        int i;
        ArrayList arrayList = (ArrayList) this.c;
        ArrayList arrayList2 = (ArrayList) vt4Var.b;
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
        return new wr6(vt4Var, (ArrayList) this.b, arrayList);
    }

    public final void w(rb0 rb0Var) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("Fid", rb0Var.a);
            jSONObject.put("Status", zs8.F(rb0Var.b));
            jSONObject.put("AuthToken", rb0Var.c);
            jSONObject.put("RefreshToken", rb0Var.d);
            jSONObject.put("TokenCreationEpochInSecs", rb0Var.f);
            jSONObject.put("ExpiresInSecs", rb0Var.e);
            jSONObject.put("FisError", rb0Var.g);
            gm4 gm4Var = (gm4) this.c;
            gm4Var.a();
            File createTempFile = File.createTempFile("PersistedInstallation", "tmp", gm4Var.a.getFilesDir());
            FileOutputStream fileOutputStream = new FileOutputStream(createTempFile);
            fileOutputStream.write(jSONObject.toString().getBytes("UTF-8"));
            fileOutputStream.close();
            if (!createTempFile.renameTo(u())) {
                throw new IOException("unable to rename the tmpfile to PersistedInstallation");
            }
        } catch (IOException | JSONException unused) {
        }
    }

    public final boolean x(v47 v47Var, String str) {
        int i = v47Var.b;
        Context context = (Context) this.b;
        if (i < 0) {
            if (context.getPackageManager().checkPermission(str, v47Var.a) == 0) {
                return true;
            }
            return false;
        } else if (context.checkPermission(str, i, v47Var.c) == 0) {
            return true;
        } else {
            return false;
        }
    }

    public final rb0 y() {
        JSONObject jSONObject;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[16384];
        try {
            FileInputStream fileInputStream = new FileInputStream(u());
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
        int i2 = zs8.G(5)[optInt];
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
            irb.b(zu2.m("Missing required properties:", sb));
            return null;
        }
        oad.f("Null registrationStatus");
        return null;
    }

    @Override
    public final void z(int i, int i2) {
        ((zn9) this.b).d1(i, i2);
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

    public oq4(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public oq4(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public oq4() {
        this.a = (byte) 12;
        this.b = new AtomicInteger();
        this.c = new AtomicInteger();
    }

    public oq4(a0b[] a0bVarArr) {
        this.a = (byte) 11;
        this.b = a0bVarArr;
        this.c = new en7((byte) 22);
    }

    public oq4(zy4 zy4Var) {
        this.a = (byte) 19;
        this.b = zy4Var;
        ArrayList arrayList = new ArrayList();
        this.c = arrayList;
        arrayList.add(new az4(zy4Var, new int[]{1}));
    }

    public oq4(v96 v96Var, src srcVar) {
        this.a = (byte) 6;
        this.b = v96Var;
        this.c = (jh6) new hx8(srcVar, jh6.d).g(jh6.class);
    }

    public oq4(byte[] bArr) {
        this.a = (byte) 8;
        this.b = bArr;
    }

    public oq4(gm4 gm4Var) {
        this.a = (byte) 15;
        this.c = gm4Var;
    }

    public oq4(Context context) {
        this.a = (byte) 10;
        this.c = null;
        this.b = context;
    }

    public oq4(o89 o89Var) {
        this.a = (byte) 26;
        ll1 ll1Var = ll1.f;
        this.c = o89Var;
        this.b = ll1Var;
    }

    public oq4(PremiumPreviewFragment premiumPreviewFragment) {
        this.a = (byte) 16;
        this.c = premiumPreviewFragment;
        this.b = new Paint();
    }

    public oq4(byte b) {
        this.a = b;
    }

    @Override
    public final void V0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
