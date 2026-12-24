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
public final class fn4 implements v79, jq4, o22, qw5, c2b, p55, xj0, ob9, w79, hl0, ujb {
    public final byte a;
    public Object b;
    public Object c;

    public fn4(long[] jArr) {
        this.a = (byte) 24;
        this.c = jArr;
        if (jArr.length >= 30) {
            this.b = new x01[(int) (Math.pow(2.0d, Math.floor((Math.log(jArr.length) / 0.6931471805599453d) + 1.0d)) * 2.0d)];
            i(1, 0, jArr.length);
        }
    }

    public final long A(int i, int i2, int i3) {
        x01 x01Var = ((x01[]) this.b)[i];
        Integer num = (Integer) x01Var.e;
        if (num != null) {
            int i4 = x01Var.c;
            int i5 = x01Var.d;
            if (i2 >= i4 && i3 <= i5) {
                return num.intValue();
            }
        }
        int i6 = x01Var.c;
        int i7 = x01Var.d;
        if (i6 >= i2 && i7 <= i3) {
            return x01Var.b;
        }
        if ((i2 <= i6 && i3 >= i6) || (i2 >= i6 && i2 <= i7)) {
            w(i);
            int i8 = i << 1;
            return Math.min(A(i8, i2, i3), A(i8 + 1, i2, i3));
        }
        return 2147483647L;
    }

    public final rb0 B() {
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
        int i = rb0.h;
        byte b = (byte) (((byte) (0 | 2)) | 1);
        int i2 = vu8.G(5)[optInt];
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
            cub.b(xu2.m("Missing required properties:", sb));
            return null;
        }
        hed.e("Null registrationStatus");
        return null;
    }

    public final void C() {
        hk2 hk2Var = (hk2) this.b;
        hk2Var.getClass();
        try {
            r5f r5fVar = (r5f) hk2Var.a;
            r5fVar.V(r5fVar.R(), 1);
            ((d75) this.c).c.remove(hk2Var);
        } catch (RemoteException e) {
            hed.f(e);
        }
    }

    public final void D(int i) {
        hk2 hk2Var = (hk2) this.b;
        hk2Var.getClass();
        try {
            r5f r5fVar = (r5f) hk2Var.a;
            Parcel R = r5fVar.R();
            R.writeInt(i);
            r5fVar.V(R, 11);
        } catch (RemoteException e) {
            hed.f(e);
        }
    }

    public final void E(double d) {
        hk2 hk2Var = (hk2) this.b;
        hk2Var.getClass();
        try {
            r5f r5fVar = (r5f) hk2Var.a;
            Parcel R = r5fVar.R();
            R.writeDouble(d);
            r5fVar.V(R, 5);
        } catch (RemoteException e) {
            hed.f(e);
        }
    }

    @Override
    public final void E0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        u22 u22Var = (u22) this.b;
        try {
            HashMap<Object, Object> selectedPhotos = u22Var.p1.getSelectedPhotos();
            if (!selectedPhotos.isEmpty()) {
                xv6 xv6Var = (xv6) selectedPhotos.values().iterator().next();
                String str = xv6Var.h;
                if (str == null) {
                    str = xv6Var.I;
                }
                y56 y56Var = (y56) this.c;
                y56Var.U(y56Var.X(str, true));
                u22Var.dismiss();
            }
        } catch (Throwable th) {
            zf4.g(th, true);
        }
    }

    @Override
    public final cf6 F(x07 x07Var) {
        cf6 F = ((qd) this.b).F(x07Var);
        if (F == null) {
            return null;
        }
        return e4.o(F, new jv4(this, (byte) 2));
    }

    public final void G(int i) {
        hk2 hk2Var = (hk2) this.b;
        hk2Var.getClass();
        try {
            r5f r5fVar = (r5f) hk2Var.a;
            Parcel R = r5fVar.R();
            R.writeInt(i);
            r5fVar.V(R, 9);
        } catch (RemoteException e) {
            hed.f(e);
        }
    }

    @Override
    public final boolean I() {
        return false;
    }

    @Override
    public final boolean I0() {
        System.currentTimeMillis();
        return true;
    }

    @Override
    public final cf6 O(byte[] bArr) {
        return e4.o(((qd) this.b).O(bArr), new jv4(this, (byte) 2));
    }

    @Override
    public final void a(nb9 nb9Var, int i) {
        int[] iArr = (int[]) this.c;
        try {
            nb9Var.read((byte[]) this.b, iArr[0], i);
            iArr[0] = iArr[0] + i;
        } finally {
            nb9Var.close();
        }
    }

    @Override
    public final wj0 b(sd3 sd3Var, long j) {
        long j2 = sd3Var.d;
        int min = (int) Math.min(20000L, sd3Var.c - j2);
        m88 m88Var = (m88) this.c;
        m88Var.K(min);
        sd3Var.d(m88Var.a, 0, min, false);
        int i = -1;
        int i2 = -1;
        long j3 = -9223372036854775807L;
        while (m88Var.a() >= 4) {
            if (yn4.b(m88Var.b, m88Var.a) != 442) {
                m88Var.O(1);
            } else {
                m88Var.O(4);
                long c = r89.c(m88Var);
                if (c != -9223372036854775807L) {
                    long b = ((w5c) this.b).b(c);
                    if (b > j) {
                        if (j3 == -9223372036854775807L) {
                            return new wj0(b, -1, j2);
                        }
                        return new wj0(-9223372036854775807L, 0, j2 + i2);
                    }
                    int i3 = ((b + 100000) > j ? 1 : ((b + 100000) == j ? 0 : -1));
                    int i4 = m88Var.b;
                    if (i3 > 0) {
                        return new wj0(-9223372036854775807L, 0, j2 + i4);
                    }
                    i2 = i4;
                    j3 = b;
                }
                int i5 = m88Var.c;
                if (m88Var.a() < 10) {
                    m88Var.N(i5);
                } else {
                    m88Var.O(9);
                    int A = m88Var.A() & 7;
                    if (m88Var.a() < A) {
                        m88Var.N(i5);
                    } else {
                        m88Var.O(A);
                        if (m88Var.a() < 4) {
                            m88Var.N(i5);
                        } else {
                            if (yn4.b(m88Var.b, m88Var.a) == 443) {
                                m88Var.O(4);
                                int H = m88Var.H();
                                if (m88Var.a() < H) {
                                    m88Var.N(i5);
                                } else {
                                    m88Var.O(H);
                                }
                            }
                            while (true) {
                                if (m88Var.a() < 4) {
                                    break;
                                }
                                int b2 = yn4.b(m88Var.b, m88Var.a);
                                if (b2 == 442 || b2 == 441 || (b2 >>> 8) != 1) {
                                    break;
                                }
                                m88Var.O(4);
                                if (m88Var.a() < 2) {
                                    m88Var.N(i5);
                                    break;
                                }
                                m88Var.N(Math.min(m88Var.c, m88Var.b + m88Var.H()));
                            }
                        }
                    }
                }
                i = m88Var.b;
            }
        }
        if (j3 != -9223372036854775807L) {
            return new wj0(j3, -2, j2 + i);
        }
        return wj0.d;
    }

    @Override
    public final boolean c() {
        return true;
    }

    @Override
    public final java.lang.Object e(defpackage.kq4 r8, defpackage.nz2 r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fn4.e(kq4, nz2):java.lang.Object");
    }

    @Override
    public final void f(float f, float f2, float f3, float f4, Canvas canvas) {
        Paint paint = (Paint) this.b;
        PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) this.c;
        ov8 ov8Var = premiumPreviewFragment.n0;
        if (premiumPreviewFragment.i0) {
            paint.setColor(premiumPreviewFragment.getThemedColor(p0c.U6));
            canvas.drawRect(f, f2, f3, f4, paint);
            return;
        }
        ov8Var.d(0, (-premiumPreviewFragment.e0.getMeasuredWidth()) * 0.1f * premiumPreviewFragment.c0, 0, premiumPreviewFragment.e0.getMeasuredWidth(), 0.0f, premiumPreviewFragment.e0.getMeasuredHeight());
        canvas.drawRect(f, f2, f3, f4, ov8Var.f);
    }

    @Override
    public final pw5 f1(xq4 xq4Var) {
        int i;
        ArrayList arrayList = (ArrayList) this.c;
        ArrayList arrayList2 = (ArrayList) xq4Var.b;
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
        return new dt6(xq4Var, (ArrayList) this.b, arrayList);
    }

    @Override
    public final String g() {
        return "tg|" + ((Uri) this.b).getQueryParameter("id") + "|" + ((Long) this.c);
    }

    @Override
    public final Object mo8get() {
        switch (this.a) {
            case 0:
                Context context = (Context) ((kx5) this.b).a;
                a03 a03Var = (a03) ((kx5) this.c).a;
                context.getClass();
                a03Var.getClass();
                return cn4.a(eyf.d, new wh8(new b03((byte) 1), (byte) 8), use.a(a03Var), new bn4(context, (byte) 0));
            case 23:
                ?? obj = new Object();
                llf llfVar = new llf((byte) 28);
                b5a b5aVar = (b5a) ((k59) this.b).mo8get();
                return new w2a(obj, llfVar, bb0.f, b5aVar, (w79) this.c);
            default:
                return new hma((ina) ((v79) this.b).mo8get(), (ina) ((v79) this.c).mo8get());
        }
    }

    @Override
    public final void h() {
        byte[] bArr = spc.b;
        ((m88) this.c).L(bArr.length, bArr);
    }

    public final void i(int i, int i2, int i3) {
        x01[] x01VarArr = (x01[]) this.b;
        ?? obj = new Object();
        obj.e = null;
        x01VarArr[i] = obj;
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
        i(i4, i2, i5);
        int i6 = i4 + 1;
        i(i6, i2 + i5, i3 - i5);
        x01 x01Var = x01VarArr[i];
        x01 x01Var2 = x01VarArr[i4];
        x01Var2.getClass();
        x01 x01Var3 = x01VarArr[i6];
        x01Var3.getClass();
        x01Var.getClass();
        x01Var.a = Math.max(x01Var2.a, x01Var3.a);
        x01VarArr[i].b = Math.min(x01VarArr[i4].b, x01VarArr[i6].b);
    }

    public final void j(x01 x01Var, int i) {
        x01Var.e = Integer.valueOf(i);
        int i2 = x01Var.c;
        long j = i;
        x01Var.a = j;
        x01Var.b = j;
        ((long[]) this.c)[i2] = j;
    }

    public final void k() {
        this.b = null;
        this.c = null;
    }

    @Override
    public final StackTraceElement[] l(StackTraceElement[] stackTraceElementArr) {
        if (stackTraceElementArr.length <= 1024) {
            return stackTraceElementArr;
        }
        c2b[] c2bVarArr = (c2b[]) this.b;
        StackTraceElement[] stackTraceElementArr2 = stackTraceElementArr;
        for (int i = 0; i < 1; i++) {
            c2b c2bVar = c2bVarArr[i];
            if (stackTraceElementArr2.length <= 1024) {
                break;
            }
            stackTraceElementArr2 = c2bVar.l(stackTraceElementArr);
        }
        if (stackTraceElementArr2.length > 1024) {
            return ((mo7) this.c).l(stackTraceElementArr2);
        }
        return stackTraceElementArr2;
    }

    public final void m(String str, PrintWriter printWriter) {
        boolean z;
        ai6 ai6Var = (ai6) this.c;
        if (ai6Var.b.c > 0) {
            printWriter.print(str);
            printWriter.println("Loaders:");
            String concat = str.concat("    ");
            int i = 0;
            while (true) {
                b0b b0bVar = ai6Var.b;
                if (i < b0bVar.c) {
                    zh6 zh6Var = (zh6) b0bVar.b[i];
                    printWriter.print(str);
                    printWriter.print("  #");
                    printWriter.print(ai6Var.b.a[i]);
                    printWriter.print(": ");
                    printWriter.println(zh6Var.toString());
                    printWriter.print(concat);
                    printWriter.print("mId=");
                    printWriter.print(0);
                    printWriter.print(" mArgs=");
                    Object obj = null;
                    printWriter.println((Object) null);
                    printWriter.print(concat);
                    printWriter.print("mLoader=");
                    printWriter.println(zh6Var.l);
                    zmd zmdVar = zh6Var.l;
                    String concat2 = concat.concat("  ");
                    zmdVar.getClass();
                    printWriter.print(concat2);
                    printWriter.print("mId=");
                    printWriter.print(0);
                    printWriter.print(" mListener=");
                    printWriter.println(zmdVar.a);
                    if (zmdVar.b || zmdVar.e) {
                        printWriter.print(concat2);
                        printWriter.print("mStarted=");
                        printWriter.print(zmdVar.b);
                        printWriter.print(" mContentChanged=");
                        printWriter.print(zmdVar.e);
                        printWriter.print(" mProcessingChange=");
                        printWriter.println(false);
                    }
                    if (zmdVar.c || zmdVar.d) {
                        printWriter.print(concat2);
                        printWriter.print("mAbandoned=");
                        printWriter.print(zmdVar.c);
                        printWriter.print(" mReset=");
                        printWriter.println(zmdVar.d);
                    }
                    if (zmdVar.g != null) {
                        printWriter.print(concat2);
                        printWriter.print("mTask=");
                        printWriter.print(zmdVar.g);
                        printWriter.print(" waiting=");
                        zmdVar.g.getClass();
                        printWriter.println(false);
                    }
                    if (zmdVar.h != null) {
                        printWriter.print(concat2);
                        printWriter.print("mCancellingTask=");
                        printWriter.print(zmdVar.h);
                        printWriter.print(" waiting=");
                        zmdVar.h.getClass();
                        printWriter.println(false);
                    }
                    if (zh6Var.n != null) {
                        printWriter.print(concat);
                        printWriter.print("mCallbacks=");
                        printWriter.println(zh6Var.n);
                        t41 t41Var = zh6Var.n;
                        String concat3 = concat.concat("  ");
                        t41Var.getClass();
                        printWriter.print(concat3);
                        printWriter.print("mDeliveredData=");
                        printWriter.println(t41Var.b);
                    }
                    printWriter.print(concat);
                    printWriter.print("mData=");
                    zmd zmdVar2 = zh6Var.l;
                    Object obj2 = zh6Var.e;
                    if (obj2 != hr7.k) {
                        obj = obj2;
                    }
                    zmdVar2.getClass();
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
                    if (zh6Var.c > 0) {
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

    public final com.google.android.datatransport.cct.CctBackendFactory n(java.lang.String r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fn4.n(java.lang.String):com.google.android.datatransport.cct.CctBackendFactory");
    }

    @Override
    public final Closeable o(MediaExtractor mediaExtractor) {
        vjb vjbVar = new vjb(((Long) this.c).longValue(), (Uri) this.b);
        mediaExtractor.setDataSource(vjbVar);
        return vjbVar;
    }

    public final File p() {
        if (((File) this.b) == null) {
            synchronized (this) {
                if (((File) this.b) == null) {
                    String str = "PersistedInstallation." + ((dm4) this.c).d() + ".json";
                    dm4 dm4Var = (dm4) this.c;
                    dm4Var.a();
                    File file = new File(dm4Var.a.getNoBackupFilesDir(), str);
                    this.b = file;
                    if (file.exists()) {
                        return (File) this.b;
                    }
                    dm4 dm4Var2 = (dm4) this.c;
                    dm4Var2.a();
                    File file2 = new File(dm4Var2.a.getFilesDir(), str);
                    if (file2.exists() && !file2.renameTo((File) this.b)) {
                        Log.e("PersistedInstallation", "Unable to move the file from back up to non back up directory", new IOException("Unable to move the file from back up to non back up directory"));
                        return file2;
                    }
                }
            }
        }
        return (File) this.b;
    }

    public final String r(String str) {
        Resources resources = (Resources) this.b;
        int identifier = resources.getIdentifier(str, "string", (String) this.c);
        if (identifier == 0) {
            return null;
        }
        return resources.getString(identifier);
    }

    @Override
    public final void s(p1 p1Var) {
        p1Var.run();
    }

    public final boolean t(Long l) {
        boolean z;
        synchronized (((HashMap) this.c)) {
            oj9 oj9Var = (oj9) ((HashMap) this.c).get(l);
            if (oj9Var != null && !oj9Var.isEmpty()) {
                z = true;
            } else {
                z = false;
            }
        }
        return z;
    }

    public final String toString() {
        switch (this.a) {
            case 7:
                StringBuilder sb = new StringBuilder(128);
                sb.append("LoaderManager{");
                sb.append(Integer.toHexString(System.identityHashCode(this)));
                sb.append(" in ");
                Class<?> cls = ((ma6) this.b).getClass();
                sb.append(cls.getSimpleName());
                sb.append("{");
                sb.append(Integer.toHexString(System.identityHashCode(cls)));
                sb.append("}}");
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public final void u(rb0 rb0Var) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("Fid", rb0Var.a);
            jSONObject.put("Status", vu8.F(rb0Var.b));
            jSONObject.put("AuthToken", rb0Var.c);
            jSONObject.put("RefreshToken", rb0Var.d);
            jSONObject.put("TokenCreationEpochInSecs", rb0Var.f);
            jSONObject.put("ExpiresInSecs", rb0Var.e);
            jSONObject.put("FisError", rb0Var.g);
            dm4 dm4Var = (dm4) this.c;
            dm4Var.a();
            File createTempFile = File.createTempFile("PersistedInstallation", "tmp", dm4Var.a.getFilesDir());
            FileOutputStream fileOutputStream = new FileOutputStream(createTempFile);
            fileOutputStream.write(jSONObject.toString().getBytes("UTF-8"));
            fileOutputStream.close();
            if (!createTempFile.renameTo(p())) {
                throw new IOException("unable to rename the tmpfile to PersistedInstallation");
            }
        } catch (IOException | JSONException unused) {
        }
    }

    public final boolean v(d67 d67Var, String str) {
        int i = d67Var.b;
        Context context = (Context) this.b;
        if (i < 0) {
            if (context.getPackageManager().checkPermission(str, d67Var.a) == 0) {
                return true;
            }
            return false;
        } else if (context.checkPermission(str, i, d67Var.c) == 0) {
            return true;
        } else {
            return false;
        }
    }

    public final void w(int i) {
        x01[] x01VarArr = (x01[]) this.b;
        x01 x01Var = x01VarArr[i];
        Integer num = (Integer) x01Var.e;
        if (num != null) {
            int i2 = i << 1;
            j(x01VarArr[i2], num.intValue());
            j(x01VarArr[i2 + 1], ((Integer) x01Var.e).intValue());
            x01Var.e = null;
        }
    }

    public final long x(int i, int i2) {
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
        return y(1, i, i2);
    }

    public final long y(int i, int i2, int i3) {
        x01 x01Var = ((x01[]) this.b)[i];
        Integer num = (Integer) x01Var.e;
        if (num != null) {
            int i4 = x01Var.c;
            int i5 = x01Var.d;
            if (i2 >= i4 && i3 <= i5) {
                return num.intValue();
            }
        }
        int i6 = x01Var.c;
        int i7 = x01Var.d;
        if (i6 >= i2 && i7 <= i3) {
            return x01Var.a;
        }
        if ((i2 <= i6 && i3 >= i6) || (i2 >= i6 && i2 <= i7)) {
            w(i);
            int i8 = i << 1;
            return Math.max(y(i8, i2, i3), y(i8 + 1, i2, i3));
        }
        return 0L;
    }

    public final long z(int i, int i2) {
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
        return A(1, i, i2);
    }

    @Override
    public final void Q() {
    }

    @Override
    public final void T() {
    }

    @Override
    public final void j0(Object obj) {
    }

    @Override
    public final void u0(TLRPC.User user) {
    }

    public fn4(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public fn4(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public fn4(byte b, boolean z) {
        this.a = b;
    }

    public fn4(byte b) {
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

    public fn4(c2b[] c2bVarArr) {
        this.a = (byte) 12;
        this.b = c2bVarArr;
        this.c = new mo7((byte) 22);
    }

    public fn4(ExecutorService executorService) {
        this.a = (byte) 22;
        this.c = new nxa(0);
        this.b = executorService;
    }

    public fn4(ma6 ma6Var, lvc lvcVar) {
        this.a = (byte) 7;
        this.b = ma6Var;
        this.c = (ai6) new wh8(lvcVar, ai6.d).p0(ai6.class);
    }

    public fn4(byte[] bArr) {
        this.a = (byte) 9;
        this.b = bArr;
    }

    public fn4(w5c w5cVar) {
        this.a = (byte) 18;
        this.b = w5cVar;
        this.c = new m88();
    }

    public fn4(dm4 dm4Var) {
        this.a = (byte) 16;
        this.c = dm4Var;
    }

    public fn4(Context context, byte b) {
        this.a = b;
        switch (b) {
            case 29:
                saf.h(context);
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

    public fn4(int i) {
        this.a = (byte) 27;
        Bitmap createBitmap = Bitmap.createBitmap(i, i, Bitmap.Config.ALPHA_8);
        this.b = createBitmap;
        Shader.TileMode tileMode = Shader.TileMode.REPEAT;
        this.c = new BitmapShader(createBitmap, tileMode, tileMode);
    }

    public fn4(PremiumPreviewFragment premiumPreviewFragment) {
        this.a = (byte) 17;
        this.c = premiumPreviewFragment;
        this.b = new Paint();
    }

    @Override
    public final void m0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
