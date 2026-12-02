package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Shader;
import android.media.MediaExtractor;
import android.net.Uri;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.Editable;
import android.util.Log;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONException;
import org.json.JSONObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PremiumPreviewFragment;
public final class em4 implements d29, fp4, q22, ot5, ewa, w25, mj0, y59, e29, vk0, jdb {
    public final byte a;
    public Object b;
    public Object c;

    public em4(long[] jArr) {
        this.a = (byte) 24;
        this.c = jArr;
        if (jArr.length >= 30) {
            this.b = new p01[(int) (Math.pow(2.0d, Math.floor((Math.log(jArr.length) / 0.6931471805599453d) + 1.0d)) * 2.0d)];
            g(1, 0, jArr.length);
        }
    }

    public final void A() {
        mj2 mj2Var = (mj2) this.b;
        mj2Var.getClass();
        try {
            wxe wxeVar = (wxe) mj2Var.a;
            wxeVar.V(wxeVar.R(), 1);
            ((h45) this.c).c.remove(mj2Var);
        } catch (RemoteException e) {
            h7d.k(e);
        }
    }

    public final void B(int i) {
        mj2 mj2Var = (mj2) this.b;
        mj2Var.getClass();
        try {
            wxe wxeVar = (wxe) mj2Var.a;
            Parcel R = wxeVar.R();
            R.writeInt(i);
            wxeVar.V(R, 11);
        } catch (RemoteException e) {
            h7d.k(e);
        }
    }

    public final void C(double d) {
        mj2 mj2Var = (mj2) this.b;
        mj2Var.getClass();
        try {
            wxe wxeVar = (wxe) mj2Var.a;
            Parcel R = wxeVar.R();
            R.writeDouble(d);
            wxeVar.V(R, 5);
        } catch (RemoteException e) {
            h7d.k(e);
        }
    }

    public final void E(int i) {
        mj2 mj2Var = (mj2) this.b;
        mj2Var.getClass();
        try {
            wxe wxeVar = (wxe) mj2Var.a;
            Parcel R = wxeVar.R();
            R.writeInt(i);
            wxeVar.V(R, 9);
        } catch (RemoteException e) {
            h7d.k(e);
        }
    }

    @Override
    public final vb6 F(kx6 kx6Var) {
        vb6 F = ((ld) this.b).F(kx6Var);
        if (F == null) {
            return null;
        }
        return e4.o(F, new vt4(this, (byte) 2));
    }

    @Override
    public final vb6 O(byte[] bArr) {
        return e4.o(((ld) this.b).O(bArr), new vt4(this, (byte) 2));
    }

    @Override
    public final void a(x59 x59Var, int i) {
        int[] iArr = (int[]) this.c;
        try {
            x59Var.read((byte[]) this.b, iArr[0], i);
            iArr[0] = iArr[0] + i;
        } finally {
            x59Var.close();
        }
    }

    @Override
    public final lj0 b(bd3 bd3Var, long j) {
        long j2 = bd3Var.d;
        int min = (int) Math.min(20000L, bd3Var.c - j2);
        d38 d38Var = (d38) this.c;
        d38Var.K(min);
        bd3Var.d(d38Var.a, 0, min, false);
        int i = -1;
        int i2 = -1;
        long j3 = -9223372036854775807L;
        while (d38Var.a() >= 4) {
            if (wm4.b(d38Var.b, d38Var.a) != 442) {
                d38Var.O(1);
            } else {
                d38Var.O(4);
                long c = a39.c(d38Var);
                if (c != -9223372036854775807L) {
                    long b = ((syb) this.b).b(c);
                    if (b > j) {
                        if (j3 == -9223372036854775807L) {
                            return new lj0(b, -1, j2);
                        }
                        return new lj0(-9223372036854775807L, 0, j2 + i2);
                    }
                    int i3 = ((b + 100000) > j ? 1 : ((b + 100000) == j ? 0 : -1));
                    int i4 = d38Var.b;
                    if (i3 > 0) {
                        return new lj0(-9223372036854775807L, 0, j2 + i4);
                    }
                    i2 = i4;
                    j3 = b;
                }
                int i5 = d38Var.c;
                if (d38Var.a() < 10) {
                    d38Var.N(i5);
                } else {
                    d38Var.O(9);
                    int A = d38Var.A() & 7;
                    if (d38Var.a() < A) {
                        d38Var.N(i5);
                    } else {
                        d38Var.O(A);
                        if (d38Var.a() < 4) {
                            d38Var.N(i5);
                        } else {
                            if (wm4.b(d38Var.b, d38Var.a) == 443) {
                                d38Var.O(4);
                                int H = d38Var.H();
                                if (d38Var.a() < H) {
                                    d38Var.N(i5);
                                } else {
                                    d38Var.O(H);
                                }
                            }
                            while (true) {
                                if (d38Var.a() < 4) {
                                    break;
                                }
                                int b2 = wm4.b(d38Var.b, d38Var.a);
                                if (b2 == 442 || b2 == 441 || (b2 >>> 8) != 1) {
                                    break;
                                }
                                d38Var.O(4);
                                if (d38Var.a() < 2) {
                                    d38Var.N(i5);
                                    break;
                                }
                                d38Var.N(Math.min(d38Var.c, d38Var.b + d38Var.H()));
                            }
                        }
                    }
                }
                i = d38Var.b;
            }
        }
        if (j3 != -9223372036854775807L) {
            return new lj0(j3, -2, j2 + i);
        }
        return lj0.d;
    }

    @Override
    public final String c() {
        return "tg|" + ((Uri) this.b).getQueryParameter("id") + "|" + ((Long) this.c);
    }

    @Override
    public final void d() {
        byte[] bArr = hic.b;
        ((d38) this.c).L(bArr.length, bArr);
    }

    @Override
    public final void e(float f, float f2, float f3, float f4, Canvas canvas) {
        Paint paint = (Paint) this.b;
        PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) this.c;
        gq8 gq8Var = premiumPreviewFragment.n0;
        if (premiumPreviewFragment.i0) {
            paint.setColor(premiumPreviewFragment.getThemedColor(xtb.a7));
            canvas.drawRect(f, f2, f3, f4, paint);
            return;
        }
        gq8Var.d(0, (-premiumPreviewFragment.e0.getMeasuredWidth()) * 0.1f * premiumPreviewFragment.c0, 0, premiumPreviewFragment.e0.getMeasuredWidth(), 0.0f, premiumPreviewFragment.e0.getMeasuredHeight());
        canvas.drawRect(f, f2, f3, f4, gq8Var.f);
    }

    @Override
    public final Closeable f(MediaExtractor mediaExtractor) {
        kdb kdbVar = new kdb(((Long) this.c).longValue(), (Uri) this.b);
        mediaExtractor.setDataSource(kdbVar);
        return kdbVar;
    }

    public final void g(int i, int i2, int i3) {
        p01[] p01VarArr = (p01[]) this.b;
        ?? obj = new Object();
        obj.e = null;
        p01VarArr[i] = obj;
        obj.c = i2;
        obj.d = (i2 + i3) - 1;
        if (i3 == 1) {
            long j = ((long[]) this.c)[i2];
            obj.a = j;
            obj.b = j;
            return;
        }
        int i4 = i << 1;
        int i5 = i3 / 2;
        g(i4, i2, i5);
        int i6 = i4 + 1;
        g(i6, i2 + i5, i3 - i5);
        p01 p01Var = p01VarArr[i];
        p01 p01Var2 = p01VarArr[i4];
        p01Var2.getClass();
        p01 p01Var3 = p01VarArr[i6];
        p01Var3.getClass();
        p01Var.getClass();
        p01Var.a = Math.max(p01Var2.a, p01Var3.a);
        p01VarArr[i].b = Math.min(p01VarArr[i4].b, p01VarArr[i6].b);
    }

    @Override
    public final nt5 g1(tp4 tp4Var) {
        int i;
        ArrayList arrayList = (ArrayList) this.c;
        ArrayList arrayList2 = (ArrayList) tp4Var.b;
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
        return new fp6(tp4Var, (ArrayList) this.b, arrayList);
    }

    @Override
    public final Object mo11get() {
        switch (this.a) {
            case 0:
                Context context = (Context) ((ju5) this.b).a;
                jz2 jz2Var = (jz2) ((ju5) this.c).a;
                context.getClass();
                jz2Var.getClass();
                return cm4.a(kqf.d, new gw8(new kz2((byte) 1), (byte) 5), ile.a(jz2Var), new bm4(context, (byte) 0));
            case 23:
                ?? obj = new Object();
                rdf rdfVar = new rdf((byte) 28);
                rz9 rz9Var = (rz9) ((yc9) this.b).mo11get();
                return new nx9(obj, rdfVar, pa0.f, rz9Var, (e29) this.c);
            default:
                return new oga((nha) ((d29) this.b).mo11get(), (nha) ((d29) this.c).mo11get());
        }
    }

    public final void h(p01 p01Var, int i) {
        p01Var.e = Integer.valueOf(i);
        int i2 = p01Var.c;
        long j = i;
        p01Var.a = j;
        p01Var.b = j;
        ((long[]) this.c)[i2] = j;
    }

    public final void i() {
        this.b = null;
        this.c = null;
    }

    public final void j(String str, PrintWriter printWriter) {
        boolean z;
        te6 te6Var = (te6) this.c;
        if (te6Var.b.c > 0) {
            printWriter.print(str);
            printWriter.println("Loaders:");
            String concat = str.concat("    ");
            int i = 0;
            while (true) {
                dua duaVar = te6Var.b;
                if (i < duaVar.c) {
                    se6 se6Var = (se6) duaVar.b[i];
                    printWriter.print(str);
                    printWriter.print("  #");
                    printWriter.print(te6Var.b.a[i]);
                    printWriter.print(": ");
                    printWriter.println(se6Var.toString());
                    printWriter.print(concat);
                    printWriter.print("mId=");
                    printWriter.print(0);
                    printWriter.print(" mArgs=");
                    Object obj = null;
                    printWriter.println((Object) null);
                    printWriter.print(concat);
                    printWriter.print("mLoader=");
                    printWriter.println(se6Var.l);
                    ffd ffdVar = se6Var.l;
                    String concat2 = concat.concat("  ");
                    ffdVar.getClass();
                    printWriter.print(concat2);
                    printWriter.print("mId=");
                    printWriter.print(0);
                    printWriter.print(" mListener=");
                    printWriter.println(ffdVar.a);
                    if (ffdVar.b || ffdVar.e) {
                        printWriter.print(concat2);
                        printWriter.print("mStarted=");
                        printWriter.print(ffdVar.b);
                        printWriter.print(" mContentChanged=");
                        printWriter.print(ffdVar.e);
                        printWriter.print(" mProcessingChange=");
                        printWriter.println(false);
                    }
                    if (ffdVar.c || ffdVar.d) {
                        printWriter.print(concat2);
                        printWriter.print("mAbandoned=");
                        printWriter.print(ffdVar.c);
                        printWriter.print(" mReset=");
                        printWriter.println(ffdVar.d);
                    }
                    if (ffdVar.g != null) {
                        printWriter.print(concat2);
                        printWriter.print("mTask=");
                        printWriter.print(ffdVar.g);
                        printWriter.print(" waiting=");
                        ffdVar.g.getClass();
                        printWriter.println(false);
                    }
                    if (ffdVar.h != null) {
                        printWriter.print(concat2);
                        printWriter.print("mCancellingTask=");
                        printWriter.print(ffdVar.h);
                        printWriter.print(" waiting=");
                        ffdVar.h.getClass();
                        printWriter.println(false);
                    }
                    if (se6Var.n != null) {
                        printWriter.print(concat);
                        printWriter.print("mCallbacks=");
                        printWriter.println(se6Var.n);
                        l41 l41Var = se6Var.n;
                        String concat3 = concat.concat("  ");
                        l41Var.getClass();
                        printWriter.print(concat3);
                        printWriter.print("mDeliveredData=");
                        printWriter.println(l41Var.b);
                    }
                    printWriter.print(concat);
                    printWriter.print("mData=");
                    ffd ffdVar2 = se6Var.l;
                    Object obj2 = se6Var.e;
                    if (obj2 != sn7.k) {
                        obj = obj2;
                    }
                    ffdVar2.getClass();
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
                    if (se6Var.c > 0) {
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
    public final java.lang.Object k(defpackage.gp4 r8, defpackage.wy2 r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.em4.k(gp4, wy2):java.lang.Object");
    }

    public final com.google.android.datatransport.cct.CctBackendFactory l(java.lang.String r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.em4.l(java.lang.String):com.google.android.datatransport.cct.CctBackendFactory");
    }

    public final File m() {
        if (((File) this.b) == null) {
            synchronized (this) {
                if (((File) this.b) == null) {
                    String str = "PersistedInstallation." + ((cl4) this.c).d() + ".json";
                    cl4 cl4Var = (cl4) this.c;
                    cl4Var.a();
                    File file = new File(cl4Var.a.getNoBackupFilesDir(), str);
                    this.b = file;
                    if (file.exists()) {
                        return (File) this.b;
                    }
                    cl4 cl4Var2 = (cl4) this.c;
                    cl4Var2.a();
                    File file2 = new File(cl4Var2.a.getFilesDir(), str);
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
    public final void n(p1 p1Var) {
        p1Var.run();
    }

    @Override
    public final StackTraceElement[] o(StackTraceElement[] stackTraceElementArr) {
        if (stackTraceElementArr.length <= 1024) {
            return stackTraceElementArr;
        }
        ewa[] ewaVarArr = (ewa[]) this.b;
        StackTraceElement[] stackTraceElementArr2 = stackTraceElementArr;
        for (int i = 0; i < 1; i++) {
            ewa ewaVar = ewaVarArr[i];
            if (stackTraceElementArr2.length <= 1024) {
                break;
            }
            stackTraceElementArr2 = ewaVar.o(stackTraceElementArr);
        }
        if (stackTraceElementArr2.length > 1024) {
            return ((xk7) this.c).o(stackTraceElementArr2);
        }
        return stackTraceElementArr2;
    }

    public final String p(String str) {
        Resources resources = (Resources) this.b;
        int identifier = resources.getIdentifier(str, "string", (String) this.c);
        if (identifier == 0) {
            return null;
        }
        return resources.getString(identifier);
    }

    public final boolean q(Long l) {
        boolean z;
        synchronized (((HashMap) this.c)) {
            be9 be9Var = (be9) ((HashMap) this.c).get(l);
            if (be9Var != null && !be9Var.isEmpty()) {
                z = true;
            } else {
                z = false;
            }
        }
        return z;
    }

    public final void r(fb0 fb0Var) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("Fid", fb0Var.a);
            jSONObject.put("Status", op8.F(fb0Var.b));
            jSONObject.put("AuthToken", fb0Var.c);
            jSONObject.put("RefreshToken", fb0Var.d);
            jSONObject.put("TokenCreationEpochInSecs", fb0Var.f);
            jSONObject.put("ExpiresInSecs", fb0Var.e);
            jSONObject.put("FisError", fb0Var.g);
            cl4 cl4Var = (cl4) this.c;
            cl4Var.a();
            File createTempFile = File.createTempFile("PersistedInstallation", "tmp", cl4Var.a.getFilesDir());
            FileOutputStream fileOutputStream = new FileOutputStream(createTempFile);
            fileOutputStream.write(jSONObject.toString().getBytes("UTF-8"));
            fileOutputStream.close();
            if (!createTempFile.renameTo(m())) {
                throw new IOException("unable to rename the tmpfile to PersistedInstallation");
            }
        } catch (IOException | JSONException unused) {
        }
    }

    public final boolean s(r27 r27Var, String str) {
        int i = r27Var.b;
        Context context = (Context) this.b;
        if (i < 0) {
            if (context.getPackageManager().checkPermission(str, r27Var.a) == 0) {
                return true;
            }
            return false;
        } else if (context.checkPermission(str, i, r27Var.c) == 0) {
            return true;
        } else {
            return false;
        }
    }

    public final void t(int i) {
        p01[] p01VarArr = (p01[]) this.b;
        p01 p01Var = p01VarArr[i];
        Integer num = (Integer) p01Var.e;
        if (num != null) {
            int i2 = i << 1;
            h(p01VarArr[i2], num.intValue());
            h(p01VarArr[i2 + 1], ((Integer) p01Var.e).intValue());
            p01Var.e = null;
        }
    }

    @Override
    public final void t0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        w22 w22Var = (w22) this.b;
        try {
            HashMap<Object, Object> selectedPhotos = w22Var.p1.getSelectedPhotos();
            if (!selectedPhotos.isEmpty()) {
                ls6 ls6Var = (ls6) selectedPhotos.values().iterator().next();
                String str = ls6Var.h;
                if (str == null) {
                    str = ls6Var.I;
                }
                t26 t26Var = (t26) this.c;
                t26Var.c0(t26Var.f0(str, true));
                w22Var.dismiss();
            }
        } catch (Throwable th) {
            ve4.g(th, true);
        }
    }

    public final String toString() {
        switch (this.a) {
            case 7:
                StringBuilder sb = new StringBuilder(128);
                sb.append("LoaderManager{");
                sb.append(Integer.toHexString(System.identityHashCode(this)));
                sb.append(" in ");
                Class<?> cls = ((f76) this.b).getClass();
                sb.append(cls.getSimpleName());
                sb.append("{");
                sb.append(Integer.toHexString(System.identityHashCode(cls)));
                sb.append("}}");
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public final long u(int i, int i2) {
        long[] jArr = (long[]) this.c;
        if (jArr.length < 30) {
            if (i < 0) {
                i = 0;
            }
            if (i2 > jArr.length - 1) {
                i2 = jArr.length - 1;
            }
            long j = Long.MIN_VALUE;
            while (i <= i2) {
                long j2 = jArr[i];
                if (j2 > j) {
                    j = j2;
                }
                i++;
            }
            return j;
        }
        return v(1, i, i2);
    }

    public final long v(int i, int i2, int i3) {
        p01 p01Var = ((p01[]) this.b)[i];
        Integer num = (Integer) p01Var.e;
        if (num != null) {
            int i4 = p01Var.c;
            int i5 = p01Var.d;
            if (i2 >= i4 && i3 <= i5) {
                return num.intValue();
            }
        }
        int i6 = p01Var.c;
        int i7 = p01Var.d;
        if (i6 >= i2 && i7 <= i3) {
            return p01Var.a;
        }
        if ((i2 <= i6 && i3 >= i6) || (i2 >= i6 && i2 <= i7)) {
            t(i);
            int i8 = i << 1;
            return Math.max(v(i8, i2, i3), v(i8 + 1, i2, i3));
        }
        return 0L;
    }

    public final long w(int i, int i2) {
        long[] jArr = (long[]) this.c;
        if (jArr.length < 30) {
            if (i < 0) {
                i = 0;
            }
            if (i2 > jArr.length - 1) {
                i2 = jArr.length - 1;
            }
            long j = Long.MAX_VALUE;
            while (i <= i2) {
                long j2 = jArr[i];
                if (j2 < j) {
                    j = j2;
                }
                i++;
            }
            return j;
        }
        return y(1, i, i2);
    }

    @Override
    public final boolean x() {
        return false;
    }

    public final long y(int i, int i2, int i3) {
        p01 p01Var = ((p01[]) this.b)[i];
        Integer num = (Integer) p01Var.e;
        if (num != null) {
            int i4 = p01Var.c;
            int i5 = p01Var.d;
            if (i2 >= i4 && i3 <= i5) {
                return num.intValue();
            }
        }
        int i6 = p01Var.c;
        int i7 = p01Var.d;
        if (i6 >= i2 && i7 <= i3) {
            return p01Var.b;
        }
        if ((i2 <= i6 && i3 >= i6) || (i2 >= i6 && i2 <= i7)) {
            t(i);
            int i8 = i << 1;
            return Math.min(y(i8, i2, i3), y(i8 + 1, i2, i3));
        }
        return 2147483647L;
    }

    public final fb0 z() {
        JSONObject jSONObject;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[16384];
        try {
            FileInputStream fileInputStream = new FileInputStream(m());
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
        int i = fb0.h;
        byte b = (byte) (((byte) (0 | 2)) | 1);
        int i2 = op8.G(5)[optInt];
        if (i2 != 0) {
            byte b2 = (byte) (((byte) (b | 2)) | 1);
            if (b2 == 3 && i2 != 0) {
                return new fb0(optString, i2, optString2, optString3, optLong2, optLong, optString4);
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
            knb.g(wt2.o("Missing required properties:", sb));
            return null;
        }
        h7d.j("Null registrationStatus");
        return null;
    }

    @Override
    public final boolean z0() {
        System.currentTimeMillis();
        return true;
    }

    @Override
    public final void R() {
    }

    @Override
    public final void b0() {
    }

    @Override
    public final void e0(Object obj) {
    }

    @Override
    public final void p0(TLRPC.User user) {
    }

    public em4(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public em4(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public em4(byte b, boolean z) {
        this.a = b;
    }

    public em4(byte b) {
        this.a = b;
        switch (b) {
            case 21:
                this.c = new HashMap();
                return;
            default:
                this.b = new AtomicInteger();
                this.c = new AtomicInteger();
                return;
        }
    }

    public em4(ewa[] ewaVarArr) {
        this.a = (byte) 12;
        this.b = ewaVarArr;
        this.c = new xk7((byte) 22);
    }

    public em4(ExecutorService executorService) {
        this.a = (byte) 22;
        this.c = new lra(0);
        this.b = executorService;
    }

    public em4(f76 f76Var, tnc tncVar) {
        this.a = (byte) 7;
        this.b = f76Var;
        this.c = (te6) new yc9(tncVar, te6.d).m(te6.class);
    }

    public em4(byte[] bArr) {
        this.a = (byte) 9;
        this.b = bArr;
    }

    public em4(syb sybVar) {
        this.a = (byte) 18;
        this.b = sybVar;
        this.c = new d38();
    }

    public em4(cl4 cl4Var) {
        this.a = (byte) 16;
        this.c = cl4Var;
    }

    public em4(Context context, byte b) {
        this.a = b;
        switch (b) {
            case 29:
                v2f.h(context);
                Resources resources = context.getResources();
                this.b = resources;
                this.c = resources.getResourcePackageName(2131689567);
                return;
            default:
                this.c = null;
                this.b = context;
                return;
        }
    }

    public em4(int i) {
        this.a = (byte) 27;
        Bitmap createBitmap = Bitmap.createBitmap(i, i, Bitmap.Config.ALPHA_8);
        this.b = createBitmap;
        Shader.TileMode tileMode = Shader.TileMode.REPEAT;
        this.c = new BitmapShader(createBitmap, tileMode, tileMode);
    }

    public em4(PremiumPreviewFragment premiumPreviewFragment) {
        this.a = (byte) 17;
        this.c = premiumPreviewFragment;
        this.b = new Paint();
    }

    @Override
    public final void f0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
