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
public final class pk4 implements iz8, pn4, m22, pr5, hta, f15, oj0, d39, jz8, xk0, mab {
    public final byte a;
    public Object b;
    public Object c;

    public pk4(long[] jArr) {
        this.a = (byte) 24;
        this.c = jArr;
        if (jArr.length >= 30) {
            this.b = new r01[(int) (Math.pow(2.0d, Math.floor((Math.log(jArr.length) / 0.6931471805599453d) + 1.0d)) * 2.0d)];
            d(1, 0, jArr.length);
        }
    }

    public final void A(double d) {
        ej2 ej2Var = (ej2) this.b;
        ej2Var.getClass();
        try {
            oue oueVar = (oue) ej2Var.a;
            Parcel R = oueVar.R();
            R.writeDouble(d);
            oueVar.V(R, 5);
        } catch (RemoteException e) {
            w3d.k(e);
        }
    }

    public final void B(int i) {
        ej2 ej2Var = (ej2) this.b;
        ej2Var.getClass();
        try {
            oue oueVar = (oue) ej2Var.a;
            Parcel R = oueVar.R();
            R.writeInt(i);
            oueVar.V(R, 9);
        } catch (RemoteException e) {
            w3d.k(e);
        }
    }

    @Override
    public final v96 G(lv6 lv6Var) {
        v96 G = ((ee) this.b).G(lv6Var);
        if (G == null) {
            return null;
        }
        return e4.o(G, new fs4(this, (byte) 2));
    }

    @Override
    public final void H0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        o22 o22Var = (o22) this.b;
        try {
            HashMap<Object, Object> selectedPhotos = o22Var.d2.getSelectedPhotos();
            if (!selectedPhotos.isEmpty()) {
                lq6 lq6Var = (lq6) selectedPhotos.values().iterator().next();
                String str = lq6Var.h;
                if (str == null) {
                    str = lq6Var.I;
                }
                t06 t06Var = (t06) this.c;
                t06Var.a0(t06Var.d0(str, true));
                o22Var.dismiss();
            }
        } catch (Throwable th) {
            fd4.g(th, true);
        }
    }

    @Override
    public final boolean J() {
        return false;
    }

    @Override
    public final v96 O(byte[] bArr) {
        return e4.o(((ee) this.b).O(bArr), new fs4(this, (byte) 2));
    }

    @Override
    public final boolean O0() {
        System.currentTimeMillis();
        return true;
    }

    @Override
    public final void a(c39 c39Var, int i) {
        int[] iArr = (int[]) this.c;
        try {
            c39Var.read((byte[]) this.b, iArr[0], i);
            iArr[0] = iArr[0] + i;
        } finally {
            c39Var.close();
        }
    }

    @Override
    public final nj0 b(kc3 kc3Var, long j) {
        long j2 = kc3Var.d;
        int min = (int) Math.min(20000L, kc3Var.c - j2);
        n08 n08Var = (n08) this.c;
        n08Var.K(min);
        kc3Var.d(n08Var.a, 0, min, false);
        int i = -1;
        int i2 = -1;
        long j3 = -9223372036854775807L;
        while (n08Var.a() >= 4) {
            if (hl4.b(n08Var.b, n08Var.a) != 442) {
                n08Var.O(1);
            } else {
                n08Var.O(4);
                long c = e09.c(n08Var);
                if (c != -9223372036854775807L) {
                    long b = ((wvb) this.b).b(c);
                    if (b > j) {
                        if (j3 == -9223372036854775807L) {
                            return new nj0(b, -1, j2);
                        }
                        return new nj0(-9223372036854775807L, 0, j2 + i2);
                    }
                    int i3 = ((b + 100000) > j ? 1 : ((b + 100000) == j ? 0 : -1));
                    int i4 = n08Var.b;
                    if (i3 > 0) {
                        return new nj0(-9223372036854775807L, 0, j2 + i4);
                    }
                    i2 = i4;
                    j3 = b;
                }
                int i5 = n08Var.c;
                if (n08Var.a() < 10) {
                    n08Var.N(i5);
                } else {
                    n08Var.O(9);
                    int A = n08Var.A() & 7;
                    if (n08Var.a() < A) {
                        n08Var.N(i5);
                    } else {
                        n08Var.O(A);
                        if (n08Var.a() < 4) {
                            n08Var.N(i5);
                        } else {
                            if (hl4.b(n08Var.b, n08Var.a) == 443) {
                                n08Var.O(4);
                                int H = n08Var.H();
                                if (n08Var.a() < H) {
                                    n08Var.N(i5);
                                } else {
                                    n08Var.O(H);
                                }
                            }
                            while (true) {
                                if (n08Var.a() < 4) {
                                    break;
                                }
                                int b2 = hl4.b(n08Var.b, n08Var.a);
                                if (b2 == 442 || b2 == 441 || (b2 >>> 8) != 1) {
                                    break;
                                }
                                n08Var.O(4);
                                if (n08Var.a() < 2) {
                                    n08Var.N(i5);
                                    break;
                                }
                                n08Var.N(Math.min(n08Var.c, n08Var.b + n08Var.H()));
                            }
                        }
                    }
                }
                i = n08Var.b;
            }
        }
        if (j3 != -9223372036854775807L) {
            return new nj0(j3, -2, j2 + i);
        }
        return nj0.d;
    }

    @Override
    public final void c() {
        byte[] bArr = ifc.b;
        ((n08) this.c).L(bArr.length, bArr);
    }

    @Override
    public final void c1(vr0 vr0Var) {
        vr0Var.run();
    }

    public final void d(int i, int i2, int i3) {
        r01[] r01VarArr = (r01[]) this.b;
        ?? obj = new Object();
        obj.e = null;
        r01VarArr[i] = obj;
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
        d(i4, i2, i5);
        int i6 = i4 + 1;
        d(i6, i2 + i5, i3 - i5);
        r01 r01Var = r01VarArr[i];
        r01 r01Var2 = r01VarArr[i4];
        r01Var2.getClass();
        r01 r01Var3 = r01VarArr[i6];
        r01Var3.getClass();
        r01Var.getClass();
        r01Var.a = Math.max(r01Var2.a, r01Var3.a);
        r01VarArr[i].b = Math.min(r01VarArr[i4].b, r01VarArr[i6].b);
    }

    @Override
    public final void e(float f, float f2, float f3, float f4, Canvas canvas) {
        Paint paint = (Paint) this.b;
        PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) this.c;
        mn8 mn8Var = premiumPreviewFragment.n0;
        if (premiumPreviewFragment.i0) {
            paint.setColor(premiumPreviewFragment.getThemedColor(brb.a7));
            canvas.drawRect(f, f2, f3, f4, paint);
            return;
        }
        mn8Var.d(0, (-premiumPreviewFragment.e0.getMeasuredWidth()) * 0.1f * premiumPreviewFragment.c0, 0, premiumPreviewFragment.e0.getMeasuredWidth(), 0.0f, premiumPreviewFragment.e0.getMeasuredHeight());
        canvas.drawRect(f, f2, f3, f4, mn8Var.f);
    }

    public final void f(r01 r01Var, int i) {
        r01Var.e = Integer.valueOf(i);
        int i2 = r01Var.c;
        long j = i;
        r01Var.a = j;
        r01Var.b = j;
        ((long[]) this.c)[i2] = j;
    }

    @Override
    public final String g() {
        return "tg|" + ((Uri) this.b).getQueryParameter("id") + "|" + ((Long) this.c);
    }

    @Override
    public final or5 g1(do4 do4Var) {
        int i;
        ArrayList arrayList = (ArrayList) this.c;
        ArrayList arrayList2 = (ArrayList) do4Var.b;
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
        return new fn6(do4Var, (ArrayList) this.b, arrayList);
    }

    @Override
    public final Object mo4get() {
        switch (this.a) {
            case 0:
                Context context = (Context) ((a54) this.b).b;
                sy2 sy2Var = (sy2) ((a54) this.c).b;
                context.getClass();
                sy2Var.getClass();
                return nk4.a(bnf.d, new ha9(new ty2((byte) 1), (byte) 1), nhe.a(sy2Var), new mk4(context, (byte) 0));
            case 23:
                ?? obj = new Object();
                iaf iafVar = new iaf((byte) 28);
                ax9 ax9Var = (ax9) ((et8) this.b).mo4get();
                return new wu9(obj, iafVar, sa0.f, ax9Var, (jz8) this.c);
            default:
                return new uda((tea) ((iz8) this.b).mo4get(), (tea) ((iz8) this.c).mo4get());
        }
    }

    public final void h() {
        this.b = null;
        this.c = null;
    }

    @Override
    public final Closeable i(MediaExtractor mediaExtractor) {
        nab nabVar = new nab(((Long) this.c).longValue(), (Uri) this.b);
        mediaExtractor.setDataSource(nabVar);
        return nabVar;
    }

    @Override
    public final java.lang.Object j(defpackage.qn4 r8, defpackage.fy2 r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pk4.j(qn4, fy2):java.lang.Object");
    }

    public final void k(String str, PrintWriter printWriter) {
        boolean z;
        sc6 sc6Var = (sc6) this.c;
        if (sc6Var.b.c > 0) {
            printWriter.print(str);
            printWriter.println("Loaders:");
            String concat = str.concat("    ");
            int i = 0;
            while (true) {
                gra graVar = sc6Var.b;
                if (i < graVar.c) {
                    rc6 rc6Var = (rc6) graVar.b[i];
                    printWriter.print(str);
                    printWriter.print("  #");
                    printWriter.print(sc6Var.b.a[i]);
                    printWriter.print(": ");
                    printWriter.println(rc6Var.toString());
                    printWriter.print(concat);
                    printWriter.print("mId=");
                    printWriter.print(0);
                    printWriter.print(" mArgs=");
                    Object obj = null;
                    printWriter.println((Object) null);
                    printWriter.print(concat);
                    printWriter.print("mLoader=");
                    printWriter.println(rc6Var.l);
                    wbd wbdVar = rc6Var.l;
                    String concat2 = concat.concat("  ");
                    wbdVar.getClass();
                    printWriter.print(concat2);
                    printWriter.print("mId=");
                    printWriter.print(0);
                    printWriter.print(" mListener=");
                    printWriter.println(wbdVar.a);
                    if (wbdVar.b || wbdVar.e) {
                        printWriter.print(concat2);
                        printWriter.print("mStarted=");
                        printWriter.print(wbdVar.b);
                        printWriter.print(" mContentChanged=");
                        printWriter.print(wbdVar.e);
                        printWriter.print(" mProcessingChange=");
                        printWriter.println(false);
                    }
                    if (wbdVar.c || wbdVar.d) {
                        printWriter.print(concat2);
                        printWriter.print("mAbandoned=");
                        printWriter.print(wbdVar.c);
                        printWriter.print(" mReset=");
                        printWriter.println(wbdVar.d);
                    }
                    if (wbdVar.g != null) {
                        printWriter.print(concat2);
                        printWriter.print("mTask=");
                        printWriter.print(wbdVar.g);
                        printWriter.print(" waiting=");
                        wbdVar.g.getClass();
                        printWriter.println(false);
                    }
                    if (wbdVar.h != null) {
                        printWriter.print(concat2);
                        printWriter.print("mCancellingTask=");
                        printWriter.print(wbdVar.h);
                        printWriter.print(" waiting=");
                        wbdVar.h.getClass();
                        printWriter.println(false);
                    }
                    if (rc6Var.n != null) {
                        printWriter.print(concat);
                        printWriter.print("mCallbacks=");
                        printWriter.println(rc6Var.n);
                        n41 n41Var = rc6Var.n;
                        String concat3 = concat.concat("  ");
                        n41Var.getClass();
                        printWriter.print(concat3);
                        printWriter.print("mDeliveredData=");
                        printWriter.println(n41Var.b);
                    }
                    printWriter.print(concat);
                    printWriter.print("mData=");
                    wbd wbdVar2 = rc6Var.l;
                    Object obj2 = rc6Var.e;
                    if (obj2 != vl7.k) {
                        obj = obj2;
                    }
                    wbdVar2.getClass();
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
                    if (rc6Var.c > 0) {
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

    public final com.google.android.datatransport.cct.CctBackendFactory l(java.lang.String r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pk4.l(java.lang.String):com.google.android.datatransport.cct.CctBackendFactory");
    }

    public final File m() {
        if (((File) this.b) == null) {
            synchronized (this) {
                if (((File) this.b) == null) {
                    String str = "PersistedInstallation." + ((oj4) this.c).d() + ".json";
                    oj4 oj4Var = (oj4) this.c;
                    oj4Var.a();
                    File file = new File(oj4Var.a.getNoBackupFilesDir(), str);
                    this.b = file;
                    if (file.exists()) {
                        return (File) this.b;
                    }
                    oj4 oj4Var2 = (oj4) this.c;
                    oj4Var2.a();
                    File file2 = new File(oj4Var2.a.getFilesDir(), str);
                    if (file2.exists() && !file2.renameTo((File) this.b)) {
                        Log.e("PersistedInstallation", "Unable to move the file from back up to non back up directory", new IOException("Unable to move the file from back up to non back up directory"));
                        return file2;
                    }
                }
            }
        }
        return (File) this.b;
    }

    public final String n(String str) {
        Resources resources = (Resources) this.b;
        int identifier = resources.getIdentifier(str, "string", (String) this.c);
        if (identifier == 0) {
            return null;
        }
        return resources.getString(identifier);
    }

    @Override
    public final StackTraceElement[] o(StackTraceElement[] stackTraceElementArr) {
        if (stackTraceElementArr.length <= 1024) {
            return stackTraceElementArr;
        }
        hta[] htaVarArr = (hta[]) this.b;
        StackTraceElement[] stackTraceElementArr2 = stackTraceElementArr;
        for (int i = 0; i < 1; i++) {
            hta htaVar = htaVarArr[i];
            if (stackTraceElementArr2.length <= 1024) {
                break;
            }
            stackTraceElementArr2 = htaVar.o(stackTraceElementArr);
        }
        if (stackTraceElementArr2.length > 1024) {
            return ((vi7) this.c).o(stackTraceElementArr2);
        }
        return stackTraceElementArr2;
    }

    public final boolean p(Long l) {
        boolean z;
        synchronized (((HashMap) this.c)) {
            jb9 jb9Var = (jb9) ((HashMap) this.c).get(l);
            if (jb9Var != null && !jb9Var.isEmpty()) {
                z = true;
            } else {
                z = false;
            }
        }
        return z;
    }

    public final void q(ib0 ib0Var) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("Fid", ib0Var.a);
            jSONObject.put("Status", um8.F(ib0Var.b));
            jSONObject.put("AuthToken", ib0Var.c);
            jSONObject.put("RefreshToken", ib0Var.d);
            jSONObject.put("TokenCreationEpochInSecs", ib0Var.f);
            jSONObject.put("ExpiresInSecs", ib0Var.e);
            jSONObject.put("FisError", ib0Var.g);
            oj4 oj4Var = (oj4) this.c;
            oj4Var.a();
            File createTempFile = File.createTempFile("PersistedInstallation", "tmp", oj4Var.a.getFilesDir());
            FileOutputStream fileOutputStream = new FileOutputStream(createTempFile);
            fileOutputStream.write(jSONObject.toString().getBytes("UTF-8"));
            fileOutputStream.close();
            if (!createTempFile.renameTo(m())) {
                throw new IOException("unable to rename the tmpfile to PersistedInstallation");
            }
        } catch (IOException | JSONException unused) {
        }
    }

    public final boolean r(r07 r07Var, String str) {
        int i = r07Var.b;
        Context context = (Context) this.b;
        if (i < 0) {
            if (context.getPackageManager().checkPermission(str, r07Var.a) == 0) {
                return true;
            }
            return false;
        } else if (context.checkPermission(str, i, r07Var.c) == 0) {
            return true;
        } else {
            return false;
        }
    }

    public final void s(int i) {
        r01[] r01VarArr = (r01[]) this.b;
        r01 r01Var = r01VarArr[i];
        Integer num = (Integer) r01Var.e;
        if (num != null) {
            int i2 = i << 1;
            f(r01VarArr[i2], num.intValue());
            f(r01VarArr[i2 + 1], ((Integer) r01Var.e).intValue());
            r01Var.e = null;
        }
    }

    public final long t(int i, int i2) {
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
        return u(1, i, i2);
    }

    public final String toString() {
        switch (this.a) {
            case 7:
                StringBuilder sb = new StringBuilder(128);
                sb.append("LoaderManager{");
                sb.append(Integer.toHexString(System.identityHashCode(this)));
                sb.append(" in ");
                Class<?> cls = ((f56) this.b).getClass();
                sb.append(cls.getSimpleName());
                sb.append("{");
                sb.append(Integer.toHexString(System.identityHashCode(cls)));
                sb.append("}}");
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public final long u(int i, int i2, int i3) {
        r01 r01Var = ((r01[]) this.b)[i];
        Integer num = (Integer) r01Var.e;
        if (num != null) {
            int i4 = r01Var.c;
            int i5 = r01Var.d;
            if (i2 >= i4 && i3 <= i5) {
                return num.intValue();
            }
        }
        int i6 = r01Var.c;
        int i7 = r01Var.d;
        if (i6 >= i2 && i7 <= i3) {
            return r01Var.a;
        }
        if ((i2 <= i6 && i3 >= i6) || (i2 >= i6 && i2 <= i7)) {
            s(i);
            int i8 = i << 1;
            return Math.max(u(i8, i2, i3), u(i8 + 1, i2, i3));
        }
        return 0L;
    }

    public final long v(int i, int i2) {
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
        return w(1, i, i2);
    }

    public final long w(int i, int i2, int i3) {
        r01 r01Var = ((r01[]) this.b)[i];
        Integer num = (Integer) r01Var.e;
        if (num != null) {
            int i4 = r01Var.c;
            int i5 = r01Var.d;
            if (i2 >= i4 && i3 <= i5) {
                return num.intValue();
            }
        }
        int i6 = r01Var.c;
        int i7 = r01Var.d;
        if (i6 >= i2 && i7 <= i3) {
            return r01Var.b;
        }
        if ((i2 <= i6 && i3 >= i6) || (i2 >= i6 && i2 <= i7)) {
            s(i);
            int i8 = i << 1;
            return Math.min(w(i8, i2, i3), w(i8 + 1, i2, i3));
        }
        return 2147483647L;
    }

    public final ib0 x() {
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
        int i = ib0.h;
        byte b = (byte) (((byte) (0 | 2)) | 1);
        int i2 = um8.G(5)[optInt];
        if (i2 != 0) {
            byte b2 = (byte) (((byte) (b | 2)) | 1);
            if (b2 == 3 && i2 != 0) {
                return new ib0(optString, i2, optString2, optString3, optLong2, optLong, optString4);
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
            okb.g(ht2.o("Missing required properties:", sb));
            return null;
        }
        w3d.j("Null registrationStatus");
        return null;
    }

    public final void y() {
        ej2 ej2Var = (ej2) this.b;
        ej2Var.getClass();
        try {
            oue oueVar = (oue) ej2Var.a;
            oueVar.V(oueVar.R(), 1);
            ((p25) this.c).c.remove(ej2Var);
        } catch (RemoteException e) {
            w3d.k(e);
        }
    }

    public final void z(int i) {
        ej2 ej2Var = (ej2) this.b;
        ej2Var.getClass();
        try {
            oue oueVar = (oue) ej2Var.a;
            Parcel R = oueVar.R();
            R.writeInt(i);
            oueVar.V(R, 11);
        } catch (RemoteException e) {
            w3d.k(e);
        }
    }

    @Override
    public final void f0() {
    }

    @Override
    public final void m0() {
    }

    @Override
    public final void E0(TLRPC.User user) {
    }

    @Override
    public final void v0(Object obj) {
    }

    public pk4(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public pk4(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public pk4(byte b, boolean z) {
        this.a = b;
    }

    public pk4(byte b) {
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

    public pk4(hta[] htaVarArr) {
        this.a = (byte) 12;
        this.b = htaVarArr;
        this.c = new vi7((byte) 22);
    }

    public pk4(ExecutorService executorService) {
        this.a = (byte) 22;
        this.c = new poa(0);
        this.b = executorService;
    }

    public pk4(f56 f56Var, ukc ukcVar) {
        this.a = (byte) 7;
        this.b = f56Var;
        this.c = (sc6) new et8(ukcVar, sc6.d).j(sc6.class);
    }

    public pk4(byte[] bArr) {
        this.a = (byte) 9;
        this.b = bArr;
    }

    public pk4(wvb wvbVar) {
        this.a = (byte) 18;
        this.b = wvbVar;
        this.c = new n08();
    }

    public pk4(oj4 oj4Var) {
        this.a = (byte) 16;
        this.c = oj4Var;
    }

    public pk4(Context context, byte b) {
        this.a = b;
        switch (b) {
            case 29:
                hze.h(context);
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

    public pk4(int i) {
        this.a = (byte) 27;
        Bitmap createBitmap = Bitmap.createBitmap(i, i, Bitmap.Config.ALPHA_8);
        this.b = createBitmap;
        Shader.TileMode tileMode = Shader.TileMode.REPEAT;
        this.c = new BitmapShader(createBitmap, tileMode, tileMode);
    }

    public pk4(PremiumPreviewFragment premiumPreviewFragment) {
        this.a = (byte) 17;
        this.c = premiumPreviewFragment;
        this.b = new Paint();
    }

    @Override
    public final void z0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
