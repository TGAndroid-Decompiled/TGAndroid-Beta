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
public final class bq4 implements up4, v22, gv5, qya, q45, t49, h79, pc6, on9, rnc, SuccessContinuation, xfb {
    public final byte a;
    public Object b;
    public Object c;

    public bq4(Attributes attributes, HashMap hashMap) {
        this.a = (byte) 29;
        this.c = attributes;
        String k = qob.k("style", attributes);
        if (k != null) {
            ArrayList arrayList = new ArrayList();
            this.b = arrayList;
            arrayList.add(new oob(k));
            return;
        }
        String k2 = qob.k("class", attributes);
        if (k2 != null) {
            this.b = new ArrayList();
            for (String str : k2.split(" ")) {
                oob oobVar = (oob) hashMap.get(str.trim());
                if (oobVar != null) {
                    ((ArrayList) this.b).add(oobVar);
                }
            }
        }
    }

    public final boolean B(a47 a47Var, String str) {
        int i = a47Var.b;
        Context context = (Context) this.b;
        if (i < 0) {
            if (context.getPackageManager().checkPermission(str, a47Var.a) == 0) {
                return true;
            }
            return false;
        } else if (context.checkPermission(str, i, a47Var.c) == 0) {
            return true;
        } else {
            return false;
        }
    }

    public final qb0 D() {
        JSONObject jSONObject;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[16384];
        try {
            FileInputStream fileInputStream = new FileInputStream(q());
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
        int i2 = zr8.G(5)[optInt];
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
            xpb.d(ku2.n("Missing required properties:", sb));
            return null;
        }
        t8d.i("Null registrationStatus");
        return null;
    }

    @Override
    public final void D0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        b32 b32Var = (b32) this.b;
        try {
            HashMap<Object, Object> selectedPhotos = b32Var.p1.getSelectedPhotos();
            if (!selectedPhotos.isEmpty()) {
                vt6 vt6Var = (vt6) selectedPhotos.values().iterator().next();
                String str = vt6Var.h;
                if (str == null) {
                    str = vt6Var.I;
                }
                l46 l46Var = (l46) this.c;
                l46Var.U(l46Var.X(str, true));
                b32Var.dismiss();
            }
        } catch (Throwable th) {
            lf4.g(th, true);
        }
    }

    public final void E() {
        vj2 vj2Var = (vj2) this.b;
        vj2Var.getClass();
        try {
            b0f b0fVar = (b0f) vj2Var.a;
            b0fVar.V(b0fVar.R(), 1);
            ((a65) this.c).c.remove(vj2Var);
        } catch (RemoteException e) {
            t8d.j(e);
        }
    }

    @Override
    public final boolean E0() {
        System.currentTimeMillis();
        return true;
    }

    @Override
    public final void F(i79 i79Var) {
        am.E2(i79Var);
        ((Runnable) this.c).run();
    }

    @Override
    public final void G(CharSequence charSequence) {
        ((um9) this.b).L0(charSequence);
    }

    public final void H(int i) {
        vj2 vj2Var = (vj2) this.b;
        vj2Var.getClass();
        try {
            b0f b0fVar = (b0f) vj2Var.a;
            Parcel R = b0fVar.R();
            R.writeInt(i);
            b0fVar.V(R, 11);
        } catch (RemoteException e) {
            t8d.j(e);
        }
    }

    @Override
    public final void I(Editable editable) {
        ((vm9) this.c).i();
        ((um9) this.b).t1();
    }

    public final void J(double d) {
        vj2 vj2Var = (vj2) this.b;
        vj2Var.getClass();
        try {
            b0f b0fVar = (b0f) vj2Var.a;
            Parcel R = b0fVar.R();
            R.writeDouble(d);
            b0fVar.V(R, 5);
        } catch (RemoteException e) {
            t8d.j(e);
        }
    }

    public final void K(int i) {
        vj2 vj2Var = (vj2) this.b;
        vj2Var.getClass();
        try {
            b0f b0fVar = (b0f) vj2Var.a;
            Parcel R = b0fVar.R();
            R.writeInt(i);
            b0fVar.V(R, 9);
        } catch (RemoteException e) {
            t8d.j(e);
        }
    }

    public final List L(CharSequence charSequence) {
        charSequence.getClass();
        kxa kxaVar = new kxa((fu8) this.c, this, charSequence);
        ArrayList arrayList = new ArrayList();
        while (kxaVar.hasNext()) {
            arrayList.add((String) kxaVar.next());
        }
        return DesugarCollections.unmodifiableList(arrayList);
    }

    @Override
    public final void M(pn9 pn9Var) {
        ((um9) this.b).p();
    }

    @Override
    public final boolean O(boolean z) {
        return false;
    }

    @Override
    public final void P(float f, float f2, float f3, float f4, Canvas canvas) {
        Paint paint = (Paint) this.b;
        PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) this.c;
        rs8 rs8Var = premiumPreviewFragment.n0;
        if (premiumPreviewFragment.i0) {
            paint.setColor(premiumPreviewFragment.getThemedColor(jwb.a7));
            canvas.drawRect(f, f2, f3, f4, paint);
            return;
        }
        rs8Var.d(0, (-premiumPreviewFragment.e0.getMeasuredWidth()) * 0.1f * premiumPreviewFragment.c0, 0, premiumPreviewFragment.e0.getMeasuredWidth(), 0.0f, premiumPreviewFragment.e0.getMeasuredHeight());
        canvas.drawRect(f, f2, f3, f4, rs8Var.f);
    }

    @Override
    public final fv5 Y1(it4 it4Var) {
        int i;
        ArrayList arrayList = (ArrayList) this.c;
        ArrayList arrayList2 = (ArrayList) it4Var.b;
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
        return new cr6(it4Var, (ArrayList) this.b, arrayList);
    }

    @Override
    public final void a() {
        ((qi9) this.b).a();
    }

    public final void b() {
        this.b = null;
        this.c = null;
    }

    @Override
    public final void c(String str) {
        ((xkc) this.b).a(str);
    }

    @Override
    public final void d(pn9 pn9Var) {
        ((um9) this.b).d(pn9Var);
    }

    @Override
    public final String e() {
        StringBuilder sb = new StringBuilder();
        sb.append((String) this.b);
        sb.append("|");
        File file = (File) this.c;
        sb.append(file.length());
        sb.append("|");
        sb.append(file.lastModified());
        return sb.toString();
    }

    public final void f(String str, PrintWriter printWriter) {
        boolean z;
        ng6 ng6Var = (ng6) this.c;
        if (ng6Var.b.c > 0) {
            printWriter.print(str);
            printWriter.println("Loaders:");
            String concat = str.concat("    ");
            int i = 0;
            while (true) {
                owa owaVar = ng6Var.b;
                if (i < owaVar.c) {
                    mg6 mg6Var = (mg6) owaVar.b[i];
                    printWriter.print(str);
                    printWriter.print("  #");
                    printWriter.print(ng6Var.b.a[i]);
                    printWriter.print(": ");
                    printWriter.println(mg6Var.toString());
                    printWriter.print(concat);
                    printWriter.print("mId=");
                    printWriter.print(0);
                    printWriter.print(" mArgs=");
                    Object obj = null;
                    printWriter.println((Object) null);
                    printWriter.print(concat);
                    printWriter.print("mLoader=");
                    printWriter.println(mg6Var.l);
                    khd khdVar = mg6Var.l;
                    String concat2 = concat.concat("  ");
                    khdVar.getClass();
                    printWriter.print(concat2);
                    printWriter.print("mId=");
                    printWriter.print(0);
                    printWriter.print(" mListener=");
                    printWriter.println(khdVar.a);
                    if (khdVar.b || khdVar.e) {
                        printWriter.print(concat2);
                        printWriter.print("mStarted=");
                        printWriter.print(khdVar.b);
                        printWriter.print(" mContentChanged=");
                        printWriter.print(khdVar.e);
                        printWriter.print(" mProcessingChange=");
                        printWriter.println(false);
                    }
                    if (khdVar.c || khdVar.d) {
                        printWriter.print(concat2);
                        printWriter.print("mAbandoned=");
                        printWriter.print(khdVar.c);
                        printWriter.print(" mReset=");
                        printWriter.println(khdVar.d);
                    }
                    if (khdVar.g != null) {
                        printWriter.print(concat2);
                        printWriter.print("mTask=");
                        printWriter.print(khdVar.g);
                        printWriter.print(" waiting=");
                        khdVar.g.getClass();
                        printWriter.println(false);
                    }
                    if (khdVar.h != null) {
                        printWriter.print(concat2);
                        printWriter.print("mCancellingTask=");
                        printWriter.print(khdVar.h);
                        printWriter.print(" waiting=");
                        khdVar.h.getClass();
                        printWriter.println(false);
                    }
                    if (mg6Var.n != null) {
                        printWriter.print(concat);
                        printWriter.print("mCallbacks=");
                        printWriter.println(mg6Var.n);
                        w41 w41Var = mg6Var.n;
                        String concat3 = concat.concat("  ");
                        w41Var.getClass();
                        printWriter.print(concat3);
                        printWriter.print("mDeliveredData=");
                        printWriter.println(w41Var.b);
                    }
                    printWriter.print(concat);
                    printWriter.print("mData=");
                    khd khdVar2 = mg6Var.l;
                    Object obj2 = mg6Var.e;
                    if (obj2 != dp7.k) {
                        obj = obj2;
                    }
                    khdVar2.getClass();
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
                    if (mg6Var.c > 0) {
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
        ly4 ly4Var = (ly4) this.b;
        if (i != 0) {
            int length = iArr.length - i;
            if (length > 0) {
                ArrayList arrayList = (ArrayList) this.c;
                if (i >= arrayList.size()) {
                    my4 my4Var = (my4) j10.g(1, arrayList);
                    for (int size = arrayList.size(); size <= i; size++) {
                        my4Var = my4Var.g(new my4(ly4Var, new int[]{1, ly4Var.a[(size - 1) + (ly4Var.g ? 1 : 0)]}));
                        arrayList.add(my4Var);
                    }
                }
                my4 my4Var2 = (my4) arrayList.get(i);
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
                            iArr4[i4] = ly4Var.c(iArr2[i4], 1);
                        }
                        my4 my4Var3 = new my4(ly4Var, iArr4);
                        if (ly4Var.equals(my4Var2.a)) {
                            if (!my4Var2.e()) {
                                my4 my4Var4 = ly4Var.c;
                                int b = ly4Var.b(my4Var2.c(my4Var2.d()));
                                while (my4Var3.d() >= my4Var2.d() && !my4Var3.e()) {
                                    int d = my4Var3.d() - my4Var2.d();
                                    int c = ly4Var.c(my4Var3.c(my4Var3.d()), b);
                                    my4 h = my4Var2.h(d, c);
                                    my4Var4 = my4Var4.a(ly4Var.a(d, c));
                                    my4Var3 = my4Var3.a(h);
                                }
                                int[] iArr5 = new my4[]{my4Var4, my4Var3}[1].b;
                                int length3 = i - iArr5.length;
                                for (int i5 = 0; i5 < length3; i5++) {
                                    iArr[length + i5] = 0;
                                }
                                System.arraycopy(iArr5, 0, iArr, length + length3, iArr5.length);
                                return;
                            }
                            ih6.i("Divide by 0");
                            return;
                        }
                        ih6.i("GenericGFPolys do not have same GenericGF field");
                        return;
                    }
                    dc8.i();
                    return;
                }
                dc8.i();
                return;
            }
            ih6.i("No data bytes provided");
            return;
        }
        ih6.i("No error correction bytes");
    }

    @Override
    public final Object mo8get() {
        switch (this.a) {
            case 17:
                return new dw8((Context) ((u9) this.b).a, (dlc) ((t49) this.c).mo8get());
            default:
                return new rha((b0c) ((t49) this.b).mo8get(), (dlc) ((t49) this.c).mo8get());
        }
    }

    @Override
    public final boolean h() {
        return ((um9) this.b).a1();
    }

    @Override
    public final java.lang.Object i(defpackage.vp4 r8, defpackage.dz2 r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bq4.i(vp4, dz2):java.lang.Object");
    }

    @Override
    public final Closeable j(MediaExtractor mediaExtractor) {
        mediaExtractor.setDataSource((String) this.b);
        return null;
    }

    @Override
    public final void k(int i, int i2) {
        ((um9) this.b).h1(i, i2);
    }

    public final com.google.android.datatransport.cct.CctBackendFactory l(java.lang.String r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bq4.l(java.lang.String):com.google.android.datatransport.cct.CctBackendFactory");
    }

    @Override
    public final void m(p1 p1Var) {
        p1Var.run();
    }

    @Override
    public final void n(pn9 pn9Var, int i, int i2) {
        lub E0;
        um9 um9Var = (um9) this.b;
        if (!((vm9) this.c).d && i != i2 && (E0 = um9Var.E0()) != null) {
            if (!E0.w() || E0.W != um9Var.M0()) {
                pn9Var.post(new r01(this, pn9Var, i2, E0, um9Var, i));
            }
        }
    }

    public final String o(String str) {
        ArrayList arrayList = (ArrayList) this.b;
        String str2 = null;
        if (arrayList != null && !arrayList.isEmpty()) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                str2 = (String) ((oob) arrayList.get(i)).a.get(str);
                if (str2 != null) {
                    break;
                }
            }
        }
        if (str2 == null) {
            return qob.k(str, (Attributes) this.c);
        }
        return str2;
    }

    @Override
    public final void onError(tnc tncVar, Exception exc) {
        SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.c;
        int i = secretMediaViewer.a0;
        if (i > 0) {
            secretMediaViewer.a0 = i - 1;
            am.g3(new nx9(this, (File) this.b, (byte) 11), 100L);
            return;
        }
        lf4.g(exc, true);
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
        m5a m5aVar = secretMediaViewer.h1;
        if (secretMediaViewer.E != null && secretMediaViewer.g0 != null) {
            am.r(m5aVar);
            am.f3(m5aVar);
            if (i != 4 && i != 1) {
                try {
                    secretMediaViewer.b.getWindow().addFlags(128);
                } catch (Exception e) {
                    lf4.g(e, true);
                }
            } else {
                try {
                    secretMediaViewer.b.getWindow().clearFlags(128);
                } catch (Exception e2) {
                    lf4.g(e2, true);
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
        fy fyVar = ((SecretMediaViewer) this.c).x;
        if (fyVar != null) {
            if (i2 == 0) {
                f2 = 1.0f;
            } else {
                f2 = (i * f) / i2;
            }
            fyVar.a(f2, 0);
        }
    }

    @Override
    public final StackTraceElement[] p(StackTraceElement[] stackTraceElementArr) {
        if (stackTraceElementArr.length <= 1024) {
            return stackTraceElementArr;
        }
        qya[] qyaVarArr = (qya[]) this.b;
        StackTraceElement[] stackTraceElementArr2 = stackTraceElementArr;
        for (int i = 0; i < 1; i++) {
            qya qyaVar = qyaVarArr[i];
            if (stackTraceElementArr2.length <= 1024) {
                break;
            }
            stackTraceElementArr2 = qyaVar.p(stackTraceElementArr);
        }
        if (stackTraceElementArr2.length > 1024) {
            return ((hm7) this.c).p(stackTraceElementArr2);
        }
        return stackTraceElementArr2;
    }

    @Override
    public final void p0() {
        ((qi9) this.b).h((ri9) this.c);
    }

    public final File q() {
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

    public final java.lang.Integer s(java.lang.String r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bq4.s(java.lang.String):java.lang.Integer");
    }

    @Override
    public final boolean t() {
        return false;
    }

    @Override
    public final Task then(Object obj) {
        ?? r3;
        Closeable closeable;
        Void r9 = (Void) obj;
        rd1 rd1Var = (rd1) this.c;
        JSONObject jSONObject = (JSONObject) ((m23) ((x27) this.b).d).a.submit(new fl(this, (byte) 3)).get();
        Closeable closeable2 = null;
        if (jSONObject != null) {
            aja X = ((q79) rd1Var.d).X(jSONObject);
            no6 no6Var = (no6) rd1Var.e;
            long j = X.c;
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", "Writing settings to cache file...", null);
            }
            try {
                jSONObject.put("expires_at", j);
                r3 = new FileWriter((File) no6Var.a);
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
                    String str = ((uja) rd1Var.c).f;
                    SharedPreferences.Editor edit = ((Context) rd1Var.b).getSharedPreferences("com.google.firebase.crashlytics", 0).edit();
                    r3 = "existing_instance_identifier";
                    edit.putString("existing_instance_identifier", str);
                    edit.apply();
                    ((AtomicReference) rd1Var.g).set(X);
                    ((TaskCompletionSource) ((AtomicReference) rd1Var.h).get()).trySetResult(X);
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
            String str2 = ((uja) rd1Var.c).f;
            SharedPreferences.Editor edit2 = ((Context) rd1Var.b).getSharedPreferences("com.google.firebase.crashlytics", 0).edit();
            r3 = "existing_instance_identifier";
            edit2.putString("existing_instance_identifier", str2);
            edit2.apply();
            ((AtomicReference) rd1Var.g).set(X);
            ((TaskCompletionSource) ((AtomicReference) rd1Var.h).get()).trySetResult(X);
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
                Class<?> cls = ((z86) this.b).getClass();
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
    public final boolean u(float f) {
        return false;
    }

    public final void v(qb0 qb0Var) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("Fid", qb0Var.a);
            jSONObject.put("Status", zr8.F(qb0Var.b));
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
            if (!createTempFile.renameTo(q())) {
                throw new IOException("unable to rename the tmpfile to PersistedInstallation");
            }
        } catch (IOException | JSONException unused) {
        }
    }

    @Override
    public final boolean w() {
        return false;
    }

    @Override
    public final boolean x(pn9 pn9Var) {
        return false;
    }

    @Override
    public final boolean z(pn9 pn9Var) {
        return false;
    }

    @Override
    public final void onRenderedFirstFrame(nk nkVar) {
    }

    @Override
    public final void A() {
    }

    @Override
    public final void a0() {
    }

    @Override
    public final void h0() {
    }

    @Override
    public final void y() {
    }

    @Override
    public final void o0(Object obj) {
    }

    @Override
    public final void onSeekFinished(nk nkVar) {
    }

    @Override
    public final void onSeekStarted(nk nkVar) {
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    @Override
    public final void r(boolean z) {
    }

    @Override
    public final void z0(TLRPC.User user) {
    }

    public bq4(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public bq4(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public bq4() {
        this.a = (byte) 12;
        this.b = new AtomicInteger();
        this.c = new AtomicInteger();
    }

    public bq4(qya[] qyaVarArr) {
        this.a = (byte) 11;
        this.b = qyaVarArr;
        this.c = new hm7((byte) 22);
    }

    public bq4(ly4 ly4Var) {
        this.a = (byte) 19;
        this.b = ly4Var;
        ArrayList arrayList = new ArrayList();
        this.c = arrayList;
        arrayList.add(new my4(ly4Var, new int[]{1}));
    }

    public bq4(z86 z86Var, zpc zpcVar) {
        this.a = (byte) 6;
        this.b = z86Var;
        this.c = (ng6) new uj9(zpcVar, ng6.d).k(ng6.class);
    }

    public bq4(byte[] bArr) {
        this.a = (byte) 8;
        this.b = bArr;
    }

    public bq4(sl4 sl4Var) {
        this.a = (byte) 15;
        this.c = sl4Var;
    }

    public bq4(Context context) {
        this.a = (byte) 10;
        this.c = null;
        this.b = context;
    }

    public bq4(fu8 fu8Var) {
        this.a = (byte) 26;
        il1 il1Var = il1.f;
        this.c = fu8Var;
        this.b = il1Var;
    }

    public bq4(PremiumPreviewFragment premiumPreviewFragment) {
        this.a = (byte) 16;
        this.c = premiumPreviewFragment;
        this.b = new Paint();
    }

    public bq4(byte b) {
        this.a = b;
    }

    @Override
    public final void y0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
