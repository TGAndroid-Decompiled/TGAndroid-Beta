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
public final class dq4 implements wp4, z22, hv5, wya, q45, e59, r79, qc6, xn9, boc, SuccessContinuation, cgb {
    public final byte a;
    public Object b;
    public Object c;

    public dq4(Attributes attributes, HashMap hashMap) {
        this.a = (byte) 29;
        this.c = attributes;
        String k = uob.k("style", attributes);
        if (k != null) {
            ArrayList arrayList = new ArrayList();
            this.b = arrayList;
            arrayList.add(new sob(k));
            return;
        }
        String k2 = uob.k("class", attributes);
        if (k2 != null) {
            this.b = new ArrayList();
            for (String str : k2.split(" ")) {
                sob sobVar = (sob) hashMap.get(str.trim());
                if (sobVar != null) {
                    ((ArrayList) this.b).add(sobVar);
                }
            }
        }
    }

    public final qb0 A() {
        JSONObject jSONObject;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[16384];
        try {
            FileInputStream fileInputStream = new FileInputStream(p());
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
        int i = qb0.h;
        byte b = (byte) (((byte) (0 | 2)) | 1);
        int i2 = js8.G(5)[optInt];
        if (i2 != 0) {
            byte b2 = (byte) (((byte) (b | 2)) | 1);
            if (b2 == 3 && i2 != 0) {
                return new qb0(optString, i2, optString2, optString3, optLong2, optLong, optString4);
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
            bqb.d(lu2.n("Missing required properties:", sb));
            return null;
        }
        c9d.i("Null registrationStatus");
        return null;
    }

    public final void B() {
        vj2 vj2Var = (vj2) this.b;
        vj2Var.getClass();
        try {
            k0f k0fVar = (k0f) vj2Var.a;
            k0fVar.V(k0fVar.R(), 1);
            ((a65) this.c).c.remove(vj2Var);
        } catch (RemoteException e) {
            c9d.j(e);
        }
    }

    public final void D(int i) {
        vj2 vj2Var = (vj2) this.b;
        vj2Var.getClass();
        try {
            k0f k0fVar = (k0f) vj2Var.a;
            Parcel R = k0fVar.R();
            R.writeInt(i);
            k0fVar.V(R, 11);
        } catch (RemoteException e) {
            c9d.j(e);
        }
    }

    @Override
    public final boolean E(yn9 yn9Var) {
        return false;
    }

    public final void F(double d) {
        vj2 vj2Var = (vj2) this.b;
        vj2Var.getClass();
        try {
            k0f k0fVar = (k0f) vj2Var.a;
            Parcel R = k0fVar.R();
            R.writeDouble(d);
            k0fVar.V(R, 5);
        } catch (RemoteException e) {
            c9d.j(e);
        }
    }

    @Override
    public final void J(float f, float f2, float f3, float f4, Canvas canvas) {
        Paint paint = (Paint) this.b;
        PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) this.c;
        bt8 bt8Var = premiumPreviewFragment.n0;
        if (premiumPreviewFragment.i0) {
            paint.setColor(premiumPreviewFragment.getThemedColor(nwb.a7));
            canvas.drawRect(f, f2, f3, f4, paint);
            return;
        }
        bt8Var.d(0, (-premiumPreviewFragment.e0.getMeasuredWidth()) * 0.1f * premiumPreviewFragment.c0, 0, premiumPreviewFragment.e0.getMeasuredWidth(), 0.0f, premiumPreviewFragment.e0.getMeasuredHeight());
        canvas.drawRect(f, f2, f3, f4, bt8Var.f);
    }

    @Override
    public final void L(CharSequence charSequence) {
        ((dn9) this.b).L0(charSequence);
    }

    public final void M(int i) {
        vj2 vj2Var = (vj2) this.b;
        vj2Var.getClass();
        try {
            k0f k0fVar = (k0f) vj2Var.a;
            Parcel R = k0fVar.R();
            R.writeInt(i);
            k0fVar.V(R, 9);
        } catch (RemoteException e) {
            c9d.j(e);
        }
    }

    @Override
    public final void N(s79 s79Var) {
        bm.E2(s79Var);
        ((Runnable) this.c).run();
    }

    public final List O(CharSequence charSequence) {
        charSequence.getClass();
        qxa qxaVar = new qxa((n19) this.c, this, charSequence);
        ArrayList arrayList = new ArrayList();
        while (qxaVar.hasNext()) {
            arrayList.add((String) qxaVar.next());
        }
        return DesugarCollections.unmodifiableList(arrayList);
    }

    @Override
    public final void Q(Editable editable) {
        ((en9) this.c).i();
        ((dn9) this.b).z1();
    }

    @Override
    public final void T(yn9 yn9Var) {
        ((dn9) this.b).o();
    }

    @Override
    public final gv5 T1(kt4 kt4Var) {
        int i;
        ArrayList arrayList = (ArrayList) this.c;
        ArrayList arrayList2 = (ArrayList) kt4Var.b;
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
        return new dr6(kt4Var, (ArrayList) this.b, arrayList);
    }

    @Override
    public final boolean V(boolean z) {
        return false;
    }

    @Override
    public final void a() {
        ((zi9) this.b).a();
    }

    public final void b() {
        this.b = null;
        this.c = null;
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
    public final void d(yn9 yn9Var) {
        ((dn9) this.b).d(yn9Var);
    }

    @Override
    public final Closeable e(MediaExtractor mediaExtractor) {
        mediaExtractor.setDataSource((String) this.b);
        return null;
    }

    public final void f(String str, PrintWriter printWriter) {
        boolean z;
        og6 og6Var = (og6) this.c;
        if (og6Var.b.c > 0) {
            printWriter.print(str);
            printWriter.println("Loaders:");
            String concat = str.concat("    ");
            int i = 0;
            while (true) {
                uwa uwaVar = og6Var.b;
                if (i < uwaVar.c) {
                    ng6 ng6Var = (ng6) uwaVar.b[i];
                    printWriter.print(str);
                    printWriter.print("  #");
                    printWriter.print(og6Var.b.a[i]);
                    printWriter.print(": ");
                    printWriter.println(ng6Var.toString());
                    printWriter.print(concat);
                    printWriter.print("mId=");
                    printWriter.print(0);
                    printWriter.print(" mArgs=");
                    Object obj = null;
                    printWriter.println((Object) null);
                    printWriter.print(concat);
                    printWriter.print("mLoader=");
                    printWriter.println(ng6Var.l);
                    shd shdVar = ng6Var.l;
                    String concat2 = concat.concat("  ");
                    shdVar.getClass();
                    printWriter.print(concat2);
                    printWriter.print("mId=");
                    printWriter.print(0);
                    printWriter.print(" mListener=");
                    printWriter.println(shdVar.a);
                    if (shdVar.b || shdVar.e) {
                        printWriter.print(concat2);
                        printWriter.print("mStarted=");
                        printWriter.print(shdVar.b);
                        printWriter.print(" mContentChanged=");
                        printWriter.print(shdVar.e);
                        printWriter.print(" mProcessingChange=");
                        printWriter.println(false);
                    }
                    if (shdVar.c || shdVar.d) {
                        printWriter.print(concat2);
                        printWriter.print("mAbandoned=");
                        printWriter.print(shdVar.c);
                        printWriter.print(" mReset=");
                        printWriter.println(shdVar.d);
                    }
                    if (shdVar.g != null) {
                        printWriter.print(concat2);
                        printWriter.print("mTask=");
                        printWriter.print(shdVar.g);
                        printWriter.print(" waiting=");
                        shdVar.g.getClass();
                        printWriter.println(false);
                    }
                    if (shdVar.h != null) {
                        printWriter.print(concat2);
                        printWriter.print("mCancellingTask=");
                        printWriter.print(shdVar.h);
                        printWriter.print(" waiting=");
                        shdVar.h.getClass();
                        printWriter.println(false);
                    }
                    if (ng6Var.n != null) {
                        printWriter.print(concat);
                        printWriter.print("mCallbacks=");
                        printWriter.println(ng6Var.n);
                        w41 w41Var = ng6Var.n;
                        String concat3 = concat.concat("  ");
                        w41Var.getClass();
                        printWriter.print(concat3);
                        printWriter.print("mDeliveredData=");
                        printWriter.println(w41Var.b);
                    }
                    printWriter.print(concat);
                    printWriter.print("mData=");
                    shd shdVar2 = ng6Var.l;
                    Object obj2 = ng6Var.e;
                    if (obj2 != qp7.k) {
                        obj = obj2;
                    }
                    shdVar2.getClass();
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
                    if (ng6Var.c > 0) {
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

    public final void g(int[] iArr, int i) {
        ny4 ny4Var = (ny4) this.b;
        if (i != 0) {
            int length = iArr.length - i;
            if (length > 0) {
                ArrayList arrayList = (ArrayList) this.c;
                if (i >= arrayList.size()) {
                    oy4 oy4Var = (oy4) k10.g(1, arrayList);
                    for (int size = arrayList.size(); size <= i; size++) {
                        oy4Var = oy4Var.g(new oy4(ny4Var, new int[]{1, ny4Var.a[(size - 1) + (ny4Var.g ? 1 : 0)]}));
                        arrayList.add(oy4Var);
                    }
                }
                oy4 oy4Var2 = (oy4) arrayList.get(i);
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
                            iArr4[i4] = ny4Var.c(iArr2[i4], 1);
                        }
                        oy4 oy4Var3 = new oy4(ny4Var, iArr4);
                        if (ny4Var.equals(oy4Var2.a)) {
                            if (!oy4Var2.e()) {
                                oy4 oy4Var4 = ny4Var.c;
                                int b = ny4Var.b(oy4Var2.c(oy4Var2.d()));
                                while (oy4Var3.d() >= oy4Var2.d() && !oy4Var3.e()) {
                                    int d = oy4Var3.d() - oy4Var2.d();
                                    int c = ny4Var.c(oy4Var3.c(oy4Var3.d()), b);
                                    oy4 h = oy4Var2.h(d, c);
                                    oy4Var4 = oy4Var4.a(ny4Var.a(d, c));
                                    oy4Var3 = oy4Var3.a(h);
                                }
                                int[] iArr5 = new oy4[]{oy4Var4, oy4Var3}[1].b;
                                int length3 = i - iArr5.length;
                                for (int i5 = 0; i5 < length3; i5++) {
                                    iArr[length + i5] = 0;
                                }
                                System.arraycopy(iArr5, 0, iArr, length + length3, iArr5.length);
                                return;
                            }
                            jh6.j("Divide by 0");
                            return;
                        }
                        jh6.j("GenericGFPolys do not have same GenericGF field");
                        return;
                    }
                    mc8.i();
                    return;
                }
                mc8.i();
                return;
            }
            jh6.j("No data bytes provided");
            return;
        }
        jh6.j("No error correction bytes");
    }

    @Override
    public final Object mo9get() {
        switch (this.a) {
            case 17:
                return new mw8((Context) ((bw5) this.b).a, (mlc) ((e59) this.c).mo9get());
            default:
                return new zha((g0c) ((e59) this.b).mo9get(), (mlc) ((e59) this.c).mo9get());
        }
    }

    @Override
    public final boolean h() {
        return ((dn9) this.b).d1();
    }

    @Override
    public final java.lang.Object i(defpackage.xp4 r8, defpackage.gz2 r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dq4.i(xp4, gz2):java.lang.Object");
    }

    public final com.google.android.datatransport.cct.CctBackendFactory j(java.lang.String r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dq4.j(java.lang.String):com.google.android.datatransport.cct.CctBackendFactory");
    }

    @Override
    public final void k(int i, int i2) {
        ((dn9) this.b).k1(i, i2);
    }

    @Override
    public final void l(p1 p1Var) {
        p1Var.run();
    }

    public final String m(String str) {
        ArrayList arrayList = (ArrayList) this.b;
        String str2 = null;
        if (arrayList != null && !arrayList.isEmpty()) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                str2 = (String) ((sob) arrayList.get(i)).a.get(str);
                if (str2 != null) {
                    break;
                }
            }
        }
        if (str2 == null) {
            return uob.k(str, (Attributes) this.c);
        }
        return str2;
    }

    @Override
    public final void n(String str) {
        ((glc) this.b).a(str);
    }

    @Override
    public final StackTraceElement[] o(StackTraceElement[] stackTraceElementArr) {
        if (stackTraceElementArr.length <= 1024) {
            return stackTraceElementArr;
        }
        wya[] wyaVarArr = (wya[]) this.b;
        StackTraceElement[] stackTraceElementArr2 = stackTraceElementArr;
        for (int i = 0; i < 1; i++) {
            wya wyaVar = wyaVarArr[i];
            if (stackTraceElementArr2.length <= 1024) {
                break;
            }
            stackTraceElementArr2 = wyaVar.o(stackTraceElementArr);
        }
        if (stackTraceElementArr2.length > 1024) {
            return ((um7) this.c).o(stackTraceElementArr2);
        }
        return stackTraceElementArr2;
    }

    @Override
    public final void onError(doc docVar, Exception exc) {
        SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.c;
        int i = secretMediaViewer.a0;
        if (i > 0) {
            secretMediaViewer.a0 = i - 1;
            bm.g3(new wx9(this, (File) this.b, (byte) 11), 100L);
            return;
        }
        mf4.g(exc, true);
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
        u5a u5aVar = secretMediaViewer.h1;
        if (secretMediaViewer.E != null && secretMediaViewer.g0 != null) {
            bm.r(u5aVar);
            bm.f3(u5aVar);
            if (i != 4 && i != 1) {
                try {
                    secretMediaViewer.b.getWindow().addFlags(128);
                } catch (Exception e) {
                    mf4.g(e, true);
                }
            } else {
                try {
                    secretMediaViewer.b.getWindow().clearFlags(128);
                } catch (Exception e2) {
                    mf4.g(e2, true);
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

    public final File p() {
        if (((File) this.b) == null) {
            synchronized (this) {
                if (((File) this.b) == null) {
                    String str = "PersistedInstallation." + ((sl4) this.c).d() + ".json";
                    sl4 sl4Var = (sl4) this.c;
                    sl4Var.a();
                    File file = new File(sl4Var.a.getNoBackupFilesDir(), str);
                    this.b = file;
                    if (file.exists()) {
                        return (File) this.b;
                    }
                    sl4 sl4Var2 = (sl4) this.c;
                    sl4Var2.a();
                    File file2 = new File(sl4Var2.a.getFilesDir(), str);
                    if (file2.exists() && !file2.renameTo((File) this.b)) {
                        Log.e("PersistedInstallation", "Unable to move the file from back up to non back up directory", new IOException("Unable to move the file from back up to non back up directory"));
                        return file2;
                    }
                }
            }
        }
        return (File) this.b;
    }

    public final java.lang.Integer q(java.lang.String r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dq4.q(java.lang.String):java.lang.Integer");
    }

    @Override
    public final void q0() {
        ((zi9) this.b).h((aj9) this.c);
    }

    public final void r(qb0 qb0Var) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("Fid", qb0Var.a);
            jSONObject.put("Status", js8.F(qb0Var.b));
            jSONObject.put("AuthToken", qb0Var.c);
            jSONObject.put("RefreshToken", qb0Var.d);
            jSONObject.put("TokenCreationEpochInSecs", qb0Var.f);
            jSONObject.put("ExpiresInSecs", qb0Var.e);
            jSONObject.put("FisError", qb0Var.g);
            sl4 sl4Var = (sl4) this.c;
            sl4Var.a();
            File createTempFile = File.createTempFile("PersistedInstallation", "tmp", sl4Var.a.getFilesDir());
            FileOutputStream fileOutputStream = new FileOutputStream(createTempFile);
            fileOutputStream.write(jSONObject.toString().getBytes("UTF-8"));
            fileOutputStream.close();
            if (!createTempFile.renameTo(p())) {
                throw new IOException("unable to rename the tmpfile to PersistedInstallation");
            }
        } catch (IOException | JSONException unused) {
        }
    }

    @Override
    public final void t(yn9 yn9Var, int i, int i2) {
        pub F0;
        dn9 dn9Var = (dn9) this.b;
        if (!((en9) this.c).d && i != i2 && (F0 = dn9Var.F0()) != null) {
            if (!F0.w() || F0.W != dn9Var.T0()) {
                yn9Var.post(new r01(this, yn9Var, i2, F0, dn9Var, i));
            }
        }
    }

    @Override
    public final Task then(Object obj) {
        ?? r3;
        Closeable closeable;
        Void r9 = (Void) obj;
        rd1 rd1Var = (rd1) this.c;
        JSONObject jSONObject = (JSONObject) ((o23) ((j37) this.b).d).a.submit(new gl(this, (byte) 3)).get();
        Closeable closeable2 = null;
        if (jSONObject != null) {
            hja b0 = ((sm9) rd1Var.d).b0(jSONObject);
            a55 a55Var = (a55) rd1Var.e;
            long j = b0.c;
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", "Writing settings to cache file...", null);
            }
            try {
                jSONObject.put("expires_at", j);
                r3 = new FileWriter((File) a55Var.b);
                try {
                    try {
                        r3.write(jSONObject.toString());
                        r3.flush();
                        closeable = r3;
                    } catch (Throwable th) {
                        th = th;
                        closeable2 = r3;
                        ip2.b(closeable2, "Failed to close settings writer.");
                        throw th;
                    }
                } catch (Exception e) {
                    e = e;
                    Log.e("FirebaseCrashlytics", "Failed to cache settings", e);
                    closeable = r3;
                    ip2.b(closeable, "Failed to close settings writer.");
                    rd1.f("Loaded settings: ", jSONObject);
                    String str = ((bka) rd1Var.c).f;
                    SharedPreferences.Editor edit = ((Context) rd1Var.b).getSharedPreferences("com.google.firebase.crashlytics", 0).edit();
                    r3 = "existing_instance_identifier";
                    edit.putString("existing_instance_identifier", str);
                    edit.apply();
                    ((AtomicReference) rd1Var.g).set(b0);
                    ((TaskCompletionSource) ((AtomicReference) rd1Var.h).get()).trySetResult(b0);
                    return Tasks.forResult(null);
                }
            } catch (Exception e2) {
                e = e2;
                r3 = 0;
            } catch (Throwable th2) {
                th = th2;
                ip2.b(closeable2, "Failed to close settings writer.");
                throw th;
            }
            ip2.b(closeable, "Failed to close settings writer.");
            rd1.f("Loaded settings: ", jSONObject);
            String str2 = ((bka) rd1Var.c).f;
            SharedPreferences.Editor edit2 = ((Context) rd1Var.b).getSharedPreferences("com.google.firebase.crashlytics", 0).edit();
            r3 = "existing_instance_identifier";
            edit2.putString("existing_instance_identifier", str2);
            edit2.apply();
            ((AtomicReference) rd1Var.g).set(b0);
            ((TaskCompletionSource) ((AtomicReference) rd1Var.h).get()).trySetResult(b0);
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
                Class<?> cls = ((b96) this.b).getClass();
                sb.append(cls.getSimpleName());
                sb.append("{");
                sb.append(Integer.toHexString(System.identityHashCode(cls)));
                sb.append("}}");
                return sb.toString();
            default:
                return super.toString();
        }
    }

    @Override
    public final boolean u() {
        return false;
    }

    @Override
    public final boolean v(float f) {
        return false;
    }

    @Override
    public final boolean w() {
        return false;
    }

    public final boolean x(m47 m47Var, String str) {
        int i = m47Var.b;
        Context context = (Context) this.b;
        if (i < 0) {
            if (context.getPackageManager().checkPermission(str, m47Var.a) == 0) {
                return true;
            }
            return false;
        } else if (context.checkPermission(str, i, m47Var.c) == 0) {
            return true;
        } else {
            return false;
        }
    }

    @Override
    public final void x0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        f32 f32Var = (f32) this.b;
        try {
            HashMap<Object, Object> selectedPhotos = f32Var.p1.getSelectedPhotos();
            if (!selectedPhotos.isEmpty()) {
                hu6 hu6Var = (hu6) selectedPhotos.values().iterator().next();
                String str = hu6Var.h;
                if (str == null) {
                    str = hu6Var.I;
                }
                o46 o46Var = (o46) this.c;
                o46Var.U(o46Var.X(str, true));
                f32Var.dismiss();
            }
        } catch (Throwable th) {
            mf4.g(th, true);
        }
    }

    @Override
    public final boolean y(yn9 yn9Var) {
        return false;
    }

    @Override
    public final boolean z0() {
        System.currentTimeMillis();
        return true;
    }

    @Override
    public final void onRenderedFirstFrame(ok okVar) {
    }

    @Override
    public final void G() {
    }

    @Override
    public final void H() {
    }

    @Override
    public final void I() {
    }

    @Override
    public final void z() {
    }

    @Override
    public final void K(Object obj) {
    }

    @Override
    public final void i0(TLRPC.User user) {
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

    @Override
    public final void s(boolean z) {
    }

    public dq4(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public dq4(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public dq4() {
        this.a = (byte) 12;
        this.b = new AtomicInteger();
        this.c = new AtomicInteger();
    }

    public dq4(wya[] wyaVarArr) {
        this.a = (byte) 11;
        this.b = wyaVarArr;
        this.c = new um7((byte) 22);
    }

    public dq4(ny4 ny4Var) {
        this.a = (byte) 19;
        this.b = ny4Var;
        ArrayList arrayList = new ArrayList();
        this.c = arrayList;
        arrayList.add(new oy4(ny4Var, new int[]{1}));
    }

    public dq4(b96 b96Var, jqc jqcVar) {
        this.a = (byte) 6;
        this.b = b96Var;
        this.c = (og6) new dk9(jqcVar, og6.d).k(og6.class);
    }

    public dq4(byte[] bArr) {
        this.a = (byte) 8;
        this.b = bArr;
    }

    public dq4(sl4 sl4Var) {
        this.a = (byte) 15;
        this.c = sl4Var;
    }

    public dq4(Context context) {
        this.a = (byte) 10;
        this.c = null;
        this.b = context;
    }

    public dq4(n19 n19Var) {
        this.a = (byte) 26;
        ll1 ll1Var = ll1.f;
        this.c = n19Var;
        this.b = ll1Var;
    }

    public dq4(PremiumPreviewFragment premiumPreviewFragment) {
        this.a = (byte) 16;
        this.c = premiumPreviewFragment;
        this.b = new Paint();
    }

    public dq4(byte b) {
        this.a = b;
    }

    @Override
    public final void a0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
