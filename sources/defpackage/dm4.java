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
public final class dm4 implements c29, ep4, q22, nt5, dwa, v25, mj0, x59, d29, vk0, idb {
    public final byte a;
    public Object b;
    public Object c;

    public dm4(long[] jArr) {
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
            vxe vxeVar = (vxe) mj2Var.a;
            vxeVar.V(vxeVar.R(), 1);
            ((g45) this.c).c.remove(mj2Var);
        } catch (RemoteException e) {
            g7d.k(e);
        }
    }

    public final void B(int i) {
        mj2 mj2Var = (mj2) this.b;
        mj2Var.getClass();
        try {
            vxe vxeVar = (vxe) mj2Var.a;
            Parcel R = vxeVar.R();
            R.writeInt(i);
            vxeVar.V(R, 11);
        } catch (RemoteException e) {
            g7d.k(e);
        }
    }

    public final void C(double d) {
        mj2 mj2Var = (mj2) this.b;
        mj2Var.getClass();
        try {
            vxe vxeVar = (vxe) mj2Var.a;
            Parcel R = vxeVar.R();
            R.writeDouble(d);
            vxeVar.V(R, 5);
        } catch (RemoteException e) {
            g7d.k(e);
        }
    }

    public final void E(int i) {
        mj2 mj2Var = (mj2) this.b;
        mj2Var.getClass();
        try {
            vxe vxeVar = (vxe) mj2Var.a;
            Parcel R = vxeVar.R();
            R.writeInt(i);
            vxeVar.V(R, 9);
        } catch (RemoteException e) {
            g7d.k(e);
        }
    }

    @Override
    public final ub6 F(jx6 jx6Var) {
        ub6 F = ((ld) this.b).F(jx6Var);
        if (F == null) {
            return null;
        }
        return e4.o(F, new ut4(this, (byte) 2));
    }

    @Override
    public final ub6 O(byte[] bArr) {
        return e4.o(((ld) this.b).O(bArr), new ut4(this, (byte) 2));
    }

    @Override
    public final void a(w59 w59Var, int i) {
        int[] iArr = (int[]) this.c;
        try {
            w59Var.read((byte[]) this.b, iArr[0], i);
            iArr[0] = iArr[0] + i;
        } finally {
            w59Var.close();
        }
    }

    @Override
    public final lj0 b(bd3 bd3Var, long j) {
        long j2 = bd3Var.d;
        int min = (int) Math.min(20000L, bd3Var.c - j2);
        c38 c38Var = (c38) this.c;
        c38Var.K(min);
        bd3Var.d(c38Var.a, 0, min, false);
        int i = -1;
        int i2 = -1;
        long j3 = -9223372036854775807L;
        while (c38Var.a() >= 4) {
            if (vm4.b(c38Var.b, c38Var.a) != 442) {
                c38Var.O(1);
            } else {
                c38Var.O(4);
                long c = z29.c(c38Var);
                if (c != -9223372036854775807L) {
                    long b = ((ryb) this.b).b(c);
                    if (b > j) {
                        if (j3 == -9223372036854775807L) {
                            return new lj0(b, -1, j2);
                        }
                        return new lj0(-9223372036854775807L, 0, j2 + i2);
                    }
                    int i3 = ((b + 100000) > j ? 1 : ((b + 100000) == j ? 0 : -1));
                    int i4 = c38Var.b;
                    if (i3 > 0) {
                        return new lj0(-9223372036854775807L, 0, j2 + i4);
                    }
                    i2 = i4;
                    j3 = b;
                }
                int i5 = c38Var.c;
                if (c38Var.a() < 10) {
                    c38Var.N(i5);
                } else {
                    c38Var.O(9);
                    int A = c38Var.A() & 7;
                    if (c38Var.a() < A) {
                        c38Var.N(i5);
                    } else {
                        c38Var.O(A);
                        if (c38Var.a() < 4) {
                            c38Var.N(i5);
                        } else {
                            if (vm4.b(c38Var.b, c38Var.a) == 443) {
                                c38Var.O(4);
                                int H = c38Var.H();
                                if (c38Var.a() < H) {
                                    c38Var.N(i5);
                                } else {
                                    c38Var.O(H);
                                }
                            }
                            while (true) {
                                if (c38Var.a() < 4) {
                                    break;
                                }
                                int b2 = vm4.b(c38Var.b, c38Var.a);
                                if (b2 == 442 || b2 == 441 || (b2 >>> 8) != 1) {
                                    break;
                                }
                                c38Var.O(4);
                                if (c38Var.a() < 2) {
                                    c38Var.N(i5);
                                    break;
                                }
                                c38Var.N(Math.min(c38Var.c, c38Var.b + c38Var.H()));
                            }
                        }
                    }
                }
                i = c38Var.b;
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
        byte[] bArr = gic.b;
        ((c38) this.c).L(bArr.length, bArr);
    }

    @Override
    public final void e(float f, float f2, float f3, float f4, Canvas canvas) {
        Paint paint = (Paint) this.b;
        PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) this.c;
        fq8 fq8Var = premiumPreviewFragment.n0;
        if (premiumPreviewFragment.i0) {
            paint.setColor(premiumPreviewFragment.getThemedColor(wtb.a7));
            canvas.drawRect(f, f2, f3, f4, paint);
            return;
        }
        fq8Var.d(0, (-premiumPreviewFragment.e0.getMeasuredWidth()) * 0.1f * premiumPreviewFragment.c0, 0, premiumPreviewFragment.e0.getMeasuredWidth(), 0.0f, premiumPreviewFragment.e0.getMeasuredHeight());
        canvas.drawRect(f, f2, f3, f4, fq8Var.f);
    }

    @Override
    public final Closeable f(MediaExtractor mediaExtractor) {
        jdb jdbVar = new jdb(((Long) this.c).longValue(), (Uri) this.b);
        mediaExtractor.setDataSource(jdbVar);
        return jdbVar;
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
    public final mt5 g1(sp4 sp4Var) {
        int i;
        ArrayList arrayList = (ArrayList) this.c;
        ArrayList arrayList2 = (ArrayList) sp4Var.b;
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
        return new ep6(sp4Var, (ArrayList) this.b, arrayList);
    }

    @Override
    public final Object mo11get() {
        switch (this.a) {
            case 0:
                Context context = (Context) ((iu5) this.b).a;
                jz2 jz2Var = (jz2) ((iu5) this.c).a;
                context.getClass();
                jz2Var.getClass();
                return bm4.a(jqf.d, new fw8(new kz2((byte) 1), (byte) 5), hle.a(jz2Var), new am4(context, (byte) 0));
            case 23:
                ?? obj = new Object();
                qdf qdfVar = new qdf((byte) 28);
                qz9 qz9Var = (qz9) ((xc9) this.b).mo11get();
                return new mx9(obj, qdfVar, pa0.f, qz9Var, (d29) this.c);
            default:
                return new nga((mha) ((c29) this.b).mo11get(), (mha) ((c29) this.c).mo11get());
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
        se6 se6Var = (se6) this.c;
        if (se6Var.b.c > 0) {
            printWriter.print(str);
            printWriter.println("Loaders:");
            String concat = str.concat("    ");
            int i = 0;
            while (true) {
                cua cuaVar = se6Var.b;
                if (i < cuaVar.c) {
                    re6 re6Var = (re6) cuaVar.b[i];
                    printWriter.print(str);
                    printWriter.print("  #");
                    printWriter.print(se6Var.b.a[i]);
                    printWriter.print(": ");
                    printWriter.println(re6Var.toString());
                    printWriter.print(concat);
                    printWriter.print("mId=");
                    printWriter.print(0);
                    printWriter.print(" mArgs=");
                    Object obj = null;
                    printWriter.println((Object) null);
                    printWriter.print(concat);
                    printWriter.print("mLoader=");
                    printWriter.println(re6Var.l);
                    efd efdVar = re6Var.l;
                    String concat2 = concat.concat("  ");
                    efdVar.getClass();
                    printWriter.print(concat2);
                    printWriter.print("mId=");
                    printWriter.print(0);
                    printWriter.print(" mListener=");
                    printWriter.println(efdVar.a);
                    if (efdVar.b || efdVar.e) {
                        printWriter.print(concat2);
                        printWriter.print("mStarted=");
                        printWriter.print(efdVar.b);
                        printWriter.print(" mContentChanged=");
                        printWriter.print(efdVar.e);
                        printWriter.print(" mProcessingChange=");
                        printWriter.println(false);
                    }
                    if (efdVar.c || efdVar.d) {
                        printWriter.print(concat2);
                        printWriter.print("mAbandoned=");
                        printWriter.print(efdVar.c);
                        printWriter.print(" mReset=");
                        printWriter.println(efdVar.d);
                    }
                    if (efdVar.g != null) {
                        printWriter.print(concat2);
                        printWriter.print("mTask=");
                        printWriter.print(efdVar.g);
                        printWriter.print(" waiting=");
                        efdVar.g.getClass();
                        printWriter.println(false);
                    }
                    if (efdVar.h != null) {
                        printWriter.print(concat2);
                        printWriter.print("mCancellingTask=");
                        printWriter.print(efdVar.h);
                        printWriter.print(" waiting=");
                        efdVar.h.getClass();
                        printWriter.println(false);
                    }
                    if (re6Var.n != null) {
                        printWriter.print(concat);
                        printWriter.print("mCallbacks=");
                        printWriter.println(re6Var.n);
                        l41 l41Var = re6Var.n;
                        String concat3 = concat.concat("  ");
                        l41Var.getClass();
                        printWriter.print(concat3);
                        printWriter.print("mDeliveredData=");
                        printWriter.println(l41Var.b);
                    }
                    printWriter.print(concat);
                    printWriter.print("mData=");
                    efd efdVar2 = re6Var.l;
                    Object obj2 = re6Var.e;
                    if (obj2 != rn7.k) {
                        obj = obj2;
                    }
                    efdVar2.getClass();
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
                    if (re6Var.c > 0) {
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
    public final java.lang.Object k(defpackage.fp4 r8, defpackage.wy2 r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dm4.k(fp4, wy2):java.lang.Object");
    }

    public final com.google.android.datatransport.cct.CctBackendFactory l(java.lang.String r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dm4.l(java.lang.String):com.google.android.datatransport.cct.CctBackendFactory");
    }

    public final File m() {
        if (((File) this.b) == null) {
            synchronized (this) {
                if (((File) this.b) == null) {
                    String str = "PersistedInstallation." + ((bl4) this.c).d() + ".json";
                    bl4 bl4Var = (bl4) this.c;
                    bl4Var.a();
                    File file = new File(bl4Var.a.getNoBackupFilesDir(), str);
                    this.b = file;
                    if (file.exists()) {
                        return (File) this.b;
                    }
                    bl4 bl4Var2 = (bl4) this.c;
                    bl4Var2.a();
                    File file2 = new File(bl4Var2.a.getFilesDir(), str);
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
        dwa[] dwaVarArr = (dwa[]) this.b;
        StackTraceElement[] stackTraceElementArr2 = stackTraceElementArr;
        for (int i = 0; i < 1; i++) {
            dwa dwaVar = dwaVarArr[i];
            if (stackTraceElementArr2.length <= 1024) {
                break;
            }
            stackTraceElementArr2 = dwaVar.o(stackTraceElementArr);
        }
        if (stackTraceElementArr2.length > 1024) {
            return ((wk7) this.c).o(stackTraceElementArr2);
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
            ae9 ae9Var = (ae9) ((HashMap) this.c).get(l);
            if (ae9Var != null && !ae9Var.isEmpty()) {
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
            jSONObject.put("Status", np8.F(fb0Var.b));
            jSONObject.put("AuthToken", fb0Var.c);
            jSONObject.put("RefreshToken", fb0Var.d);
            jSONObject.put("TokenCreationEpochInSecs", fb0Var.f);
            jSONObject.put("ExpiresInSecs", fb0Var.e);
            jSONObject.put("FisError", fb0Var.g);
            bl4 bl4Var = (bl4) this.c;
            bl4Var.a();
            File createTempFile = File.createTempFile("PersistedInstallation", "tmp", bl4Var.a.getFilesDir());
            FileOutputStream fileOutputStream = new FileOutputStream(createTempFile);
            fileOutputStream.write(jSONObject.toString().getBytes("UTF-8"));
            fileOutputStream.close();
            if (!createTempFile.renameTo(m())) {
                throw new IOException("unable to rename the tmpfile to PersistedInstallation");
            }
        } catch (IOException | JSONException unused) {
        }
    }

    public final boolean s(q27 q27Var, String str) {
        int i = q27Var.b;
        Context context = (Context) this.b;
        if (i < 0) {
            if (context.getPackageManager().checkPermission(str, q27Var.a) == 0) {
                return true;
            }
            return false;
        } else if (context.checkPermission(str, i, q27Var.c) == 0) {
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
                ks6 ks6Var = (ks6) selectedPhotos.values().iterator().next();
                String str = ks6Var.h;
                if (str == null) {
                    str = ks6Var.I;
                }
                s26 s26Var = (s26) this.c;
                s26Var.c0(s26Var.f0(str, true));
                w22Var.dismiss();
            }
        } catch (Throwable th) {
            ue4.g(th, true);
        }
    }

    public final String toString() {
        switch (this.a) {
            case 7:
                StringBuilder sb = new StringBuilder(128);
                sb.append("LoaderManager{");
                sb.append(Integer.toHexString(System.identityHashCode(this)));
                sb.append(" in ");
                Class<?> cls = ((e76) this.b).getClass();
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
        int i2 = np8.G(5)[optInt];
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
            jnb.g(wt2.o("Missing required properties:", sb));
            return null;
        }
        g7d.j("Null registrationStatus");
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

    public dm4(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public dm4(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public dm4(byte b, boolean z) {
        this.a = b;
    }

    public dm4(byte b) {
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

    public dm4(dwa[] dwaVarArr) {
        this.a = (byte) 12;
        this.b = dwaVarArr;
        this.c = new wk7((byte) 22);
    }

    public dm4(ExecutorService executorService) {
        this.a = (byte) 22;
        this.c = new kra(0);
        this.b = executorService;
    }

    public dm4(e76 e76Var, snc sncVar) {
        this.a = (byte) 7;
        this.b = e76Var;
        this.c = (se6) new xc9(sncVar, se6.d).m(se6.class);
    }

    public dm4(byte[] bArr) {
        this.a = (byte) 9;
        this.b = bArr;
    }

    public dm4(ryb rybVar) {
        this.a = (byte) 18;
        this.b = rybVar;
        this.c = new c38();
    }

    public dm4(bl4 bl4Var) {
        this.a = (byte) 16;
        this.c = bl4Var;
    }

    public dm4(Context context, byte b) {
        this.a = b;
        switch (b) {
            case 29:
                u2f.h(context);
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

    public dm4(int i) {
        this.a = (byte) 27;
        Bitmap createBitmap = Bitmap.createBitmap(i, i, Bitmap.Config.ALPHA_8);
        this.b = createBitmap;
        Shader.TileMode tileMode = Shader.TileMode.REPEAT;
        this.c = new BitmapShader(createBitmap, tileMode, tileMode);
    }

    public dm4(PremiumPreviewFragment premiumPreviewFragment) {
        this.a = (byte) 17;
        this.c = premiumPreviewFragment;
        this.b = new Paint();
    }

    @Override
    public final void f0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
