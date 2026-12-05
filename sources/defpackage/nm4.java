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
public final class nm4 implements k39, op4, q22, wt5, rxa, f35, nj0, g79, l39, wk0, yeb {
    public final byte a;
    public Object b;
    public Object c;

    public nm4(long[] jArr) {
        this.a = (byte) 24;
        this.c = jArr;
        if (jArr.length >= 30) {
            this.b = new q01[(int) (Math.pow(2.0d, Math.floor((Math.log(jArr.length) / 0.6931471805599453d) + 1.0d)) * 2.0d)];
            f(1, 0, jArr.length);
        }
    }

    public final void A() {
        mj2 mj2Var = (mj2) this.b;
        mj2Var.getClass();
        try {
            mze mzeVar = (mze) mj2Var.a;
            mzeVar.V(mzeVar.R(), 1);
            ((q45) this.c).c.remove(mj2Var);
        } catch (RemoteException e) {
            b8d.j(e);
        }
    }

    public final void B(int i) {
        mj2 mj2Var = (mj2) this.b;
        mj2Var.getClass();
        try {
            mze mzeVar = (mze) mj2Var.a;
            Parcel R = mzeVar.R();
            R.writeInt(i);
            mzeVar.V(R, 11);
        } catch (RemoteException e) {
            b8d.j(e);
        }
    }

    public final void C(double d) {
        mj2 mj2Var = (mj2) this.b;
        mj2Var.getClass();
        try {
            mze mzeVar = (mze) mj2Var.a;
            Parcel R = mzeVar.R();
            R.writeDouble(d);
            mzeVar.V(R, 5);
        } catch (RemoteException e) {
            b8d.j(e);
        }
    }

    public final void E(int i) {
        mj2 mj2Var = (mj2) this.b;
        mj2Var.getClass();
        try {
            mze mzeVar = (mze) mj2Var.a;
            Parcel R = mzeVar.R();
            R.writeInt(i);
            mzeVar.V(R, 9);
        } catch (RemoteException e) {
            b8d.j(e);
        }
    }

    @Override
    public final gc6 G(vx6 vx6Var) {
        gc6 G = ((md) this.b).G(vx6Var);
        if (G == null) {
            return null;
        }
        return e4.o(G, new eu4(this, (byte) 2));
    }

    @Override
    public final gc6 O(byte[] bArr) {
        return e4.o(((md) this.b).O(bArr), new eu4(this, (byte) 2));
    }

    @Override
    public final void a(f79 f79Var, int i) {
        int[] iArr = (int[]) this.c;
        try {
            f79Var.read((byte[]) this.b, iArr[0], i);
            iArr[0] = iArr[0] + i;
        } finally {
            f79Var.close();
        }
    }

    @Override
    public final mj0 b(bd3 bd3Var, long j) {
        long j2 = bd3Var.d;
        int min = (int) Math.min(20000L, bd3Var.c - j2);
        l48 l48Var = (l48) this.c;
        l48Var.K(min);
        bd3Var.d(l48Var.a, 0, min, false);
        int i = -1;
        int i2 = -1;
        long j3 = -9223372036854775807L;
        while (l48Var.a() >= 4) {
            if (fn4.b(l48Var.b, l48Var.a) != 442) {
                l48Var.O(1);
            } else {
                l48Var.O(4);
                long c = i49.c(l48Var);
                if (c != -9223372036854775807L) {
                    long b = ((h0c) this.b).b(c);
                    if (b > j) {
                        if (j3 == -9223372036854775807L) {
                            return new mj0(b, -1, j2);
                        }
                        return new mj0(-9223372036854775807L, 0, j2 + i2);
                    }
                    int i3 = ((b + 100000) > j ? 1 : ((b + 100000) == j ? 0 : -1));
                    int i4 = l48Var.b;
                    if (i3 > 0) {
                        return new mj0(-9223372036854775807L, 0, j2 + i4);
                    }
                    i2 = i4;
                    j3 = b;
                }
                int i5 = l48Var.c;
                if (l48Var.a() < 10) {
                    l48Var.N(i5);
                } else {
                    l48Var.O(9);
                    int A = l48Var.A() & 7;
                    if (l48Var.a() < A) {
                        l48Var.N(i5);
                    } else {
                        l48Var.O(A);
                        if (l48Var.a() < 4) {
                            l48Var.N(i5);
                        } else {
                            if (fn4.b(l48Var.b, l48Var.a) == 443) {
                                l48Var.O(4);
                                int H = l48Var.H();
                                if (l48Var.a() < H) {
                                    l48Var.N(i5);
                                } else {
                                    l48Var.O(H);
                                }
                            }
                            while (true) {
                                if (l48Var.a() < 4) {
                                    break;
                                }
                                int b2 = fn4.b(l48Var.b, l48Var.a);
                                if (b2 == 442 || b2 == 441 || (b2 >>> 8) != 1) {
                                    break;
                                }
                                l48Var.O(4);
                                if (l48Var.a() < 2) {
                                    l48Var.N(i5);
                                    break;
                                }
                                l48Var.N(Math.min(l48Var.c, l48Var.b + l48Var.H()));
                            }
                        }
                    }
                }
                i = l48Var.b;
            }
        }
        if (j3 != -9223372036854775807L) {
            return new mj0(j3, -2, j2 + i);
        }
        return mj0.d;
    }

    @Override
    public final String c() {
        return "tg|" + ((Uri) this.b).getQueryParameter("id") + "|" + ((Long) this.c);
    }

    @Override
    public final void d() {
        byte[] bArr = wjc.b;
        ((l48) this.c).L(bArr.length, bArr);
    }

    @Override
    public final void e(float f, float f2, float f3, float f4, Canvas canvas) {
        Paint paint = (Paint) this.b;
        PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) this.c;
        pr8 pr8Var = premiumPreviewFragment.n0;
        if (premiumPreviewFragment.i0) {
            paint.setColor(premiumPreviewFragment.getThemedColor(lvb.a7));
            canvas.drawRect(f, f2, f3, f4, paint);
            return;
        }
        pr8Var.d(0, (-premiumPreviewFragment.e0.getMeasuredWidth()) * 0.1f * premiumPreviewFragment.c0, 0, premiumPreviewFragment.e0.getMeasuredWidth(), 0.0f, premiumPreviewFragment.e0.getMeasuredHeight());
        canvas.drawRect(f, f2, f3, f4, pr8Var.f);
    }

    public final void f(int i, int i2, int i3) {
        q01[] q01VarArr = (q01[]) this.b;
        ?? obj = new Object();
        obj.e = null;
        q01VarArr[i] = obj;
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
        f(i4, i2, i5);
        int i6 = i4 + 1;
        f(i6, i2 + i5, i3 - i5);
        q01 q01Var = q01VarArr[i];
        q01 q01Var2 = q01VarArr[i4];
        q01Var2.getClass();
        q01 q01Var3 = q01VarArr[i6];
        q01Var3.getClass();
        q01Var.getClass();
        q01Var.a = Math.max(q01Var2.a, q01Var3.a);
        q01VarArr[i].b = Math.min(q01VarArr[i4].b, q01VarArr[i6].b);
    }

    @Override
    public final vt5 f1(cq4 cq4Var) {
        int i;
        ArrayList arrayList = (ArrayList) this.c;
        ArrayList arrayList2 = (ArrayList) cq4Var.b;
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
        return new qp6(cq4Var, (ArrayList) this.b, arrayList);
    }

    public final void g(q01 q01Var, int i) {
        q01Var.e = Integer.valueOf(i);
        int i2 = q01Var.c;
        long j = i;
        q01Var.a = j;
        q01Var.b = j;
        ((long[]) this.c)[i2] = j;
    }

    @Override
    public final Object mo4get() {
        switch (this.a) {
            case 0:
                Context context = (Context) ((ru5) this.b).a;
                jz2 jz2Var = (jz2) ((ru5) this.c).a;
                context.getClass();
                jz2Var.getClass();
                return lm4.a(yrf.d, new e59(new kz2((byte) 1), (byte) 4), wme.a(jz2Var), new km4(context, (byte) 0));
            case 23:
                ?? obj = new Object();
                fff fffVar = new fff((byte) 28);
                y0a y0aVar = (y0a) ((mc9) this.b).mo4get();
                return new uy9(obj, fffVar, qa0.f, y0aVar, (l39) this.c);
            default:
                return new vha((uia) ((k39) this.b).mo4get(), (uia) ((k39) this.c).mo4get());
        }
    }

    @Override
    public final Closeable h(MediaExtractor mediaExtractor) {
        zeb zebVar = new zeb(((Long) this.c).longValue(), (Uri) this.b);
        mediaExtractor.setDataSource(zebVar);
        return zebVar;
    }

    public final void i() {
        this.b = null;
        this.c = null;
    }

    public final void j(String str, PrintWriter printWriter) {
        boolean z;
        ef6 ef6Var = (ef6) this.c;
        if (ef6Var.b.c > 0) {
            printWriter.print(str);
            printWriter.println("Loaders:");
            String concat = str.concat("    ");
            int i = 0;
            while (true) {
                qva qvaVar = ef6Var.b;
                if (i < qvaVar.c) {
                    df6 df6Var = (df6) qvaVar.b[i];
                    printWriter.print(str);
                    printWriter.print("  #");
                    printWriter.print(ef6Var.b.a[i]);
                    printWriter.print(": ");
                    printWriter.println(df6Var.toString());
                    printWriter.print(concat);
                    printWriter.print("mId=");
                    printWriter.print(0);
                    printWriter.print(" mArgs=");
                    Object obj = null;
                    printWriter.println((Object) null);
                    printWriter.print(concat);
                    printWriter.print("mLoader=");
                    printWriter.println(df6Var.l);
                    tgd tgdVar = df6Var.l;
                    String concat2 = concat.concat("  ");
                    tgdVar.getClass();
                    printWriter.print(concat2);
                    printWriter.print("mId=");
                    printWriter.print(0);
                    printWriter.print(" mListener=");
                    printWriter.println(tgdVar.a);
                    if (tgdVar.b || tgdVar.e) {
                        printWriter.print(concat2);
                        printWriter.print("mStarted=");
                        printWriter.print(tgdVar.b);
                        printWriter.print(" mContentChanged=");
                        printWriter.print(tgdVar.e);
                        printWriter.print(" mProcessingChange=");
                        printWriter.println(false);
                    }
                    if (tgdVar.c || tgdVar.d) {
                        printWriter.print(concat2);
                        printWriter.print("mAbandoned=");
                        printWriter.print(tgdVar.c);
                        printWriter.print(" mReset=");
                        printWriter.println(tgdVar.d);
                    }
                    if (tgdVar.g != null) {
                        printWriter.print(concat2);
                        printWriter.print("mTask=");
                        printWriter.print(tgdVar.g);
                        printWriter.print(" waiting=");
                        tgdVar.g.getClass();
                        printWriter.println(false);
                    }
                    if (tgdVar.h != null) {
                        printWriter.print(concat2);
                        printWriter.print("mCancellingTask=");
                        printWriter.print(tgdVar.h);
                        printWriter.print(" waiting=");
                        tgdVar.h.getClass();
                        printWriter.println(false);
                    }
                    if (df6Var.n != null) {
                        printWriter.print(concat);
                        printWriter.print("mCallbacks=");
                        printWriter.println(df6Var.n);
                        m41 m41Var = df6Var.n;
                        String concat3 = concat.concat("  ");
                        m41Var.getClass();
                        printWriter.print(concat3);
                        printWriter.print("mDeliveredData=");
                        printWriter.println(m41Var.b);
                    }
                    printWriter.print(concat);
                    printWriter.print("mData=");
                    tgd tgdVar2 = df6Var.l;
                    Object obj2 = df6Var.e;
                    if (obj2 != do7.k) {
                        obj = obj2;
                    }
                    tgdVar2.getClass();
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
                    if (df6Var.c > 0) {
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
    public final java.lang.Object k(defpackage.pp4 r8, defpackage.wy2 r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nm4.k(pp4, wy2):java.lang.Object");
    }

    public final com.google.android.datatransport.cct.CctBackendFactory l(java.lang.String r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nm4.l(java.lang.String):com.google.android.datatransport.cct.CctBackendFactory");
    }

    public final File m() {
        if (((File) this.b) == null) {
            synchronized (this) {
                if (((File) this.b) == null) {
                    String str = "PersistedInstallation." + ((ml4) this.c).d() + ".json";
                    ml4 ml4Var = (ml4) this.c;
                    ml4Var.a();
                    File file = new File(ml4Var.a.getNoBackupFilesDir(), str);
                    this.b = file;
                    if (file.exists()) {
                        return (File) this.b;
                    }
                    ml4 ml4Var2 = (ml4) this.c;
                    ml4Var2.a();
                    File file2 = new File(ml4Var2.a.getFilesDir(), str);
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
    public final StackTraceElement[] n(StackTraceElement[] stackTraceElementArr) {
        if (stackTraceElementArr.length <= 1024) {
            return stackTraceElementArr;
        }
        rxa[] rxaVarArr = (rxa[]) this.b;
        StackTraceElement[] stackTraceElementArr2 = stackTraceElementArr;
        for (int i = 0; i < 1; i++) {
            rxa rxaVar = rxaVarArr[i];
            if (stackTraceElementArr2.length <= 1024) {
                break;
            }
            stackTraceElementArr2 = rxaVar.n(stackTraceElementArr);
        }
        if (stackTraceElementArr2.length > 1024) {
            return ((il7) this.c).n(stackTraceElementArr2);
        }
        return stackTraceElementArr2;
    }

    @Override
    public final void o(p1 p1Var) {
        p1Var.run();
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
            gf9 gf9Var = (gf9) ((HashMap) this.c).get(l);
            if (gf9Var != null && !gf9Var.isEmpty()) {
                z = true;
            } else {
                z = false;
            }
        }
        return z;
    }

    public final void r(gb0 gb0Var) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("Fid", gb0Var.a);
            jSONObject.put("Status", xq8.F(gb0Var.b));
            jSONObject.put("AuthToken", gb0Var.c);
            jSONObject.put("RefreshToken", gb0Var.d);
            jSONObject.put("TokenCreationEpochInSecs", gb0Var.f);
            jSONObject.put("ExpiresInSecs", gb0Var.e);
            jSONObject.put("FisError", gb0Var.g);
            ml4 ml4Var = (ml4) this.c;
            ml4Var.a();
            File createTempFile = File.createTempFile("PersistedInstallation", "tmp", ml4Var.a.getFilesDir());
            FileOutputStream fileOutputStream = new FileOutputStream(createTempFile);
            fileOutputStream.write(jSONObject.toString().getBytes("UTF-8"));
            fileOutputStream.close();
            if (!createTempFile.renameTo(m())) {
                throw new IOException("unable to rename the tmpfile to PersistedInstallation");
            }
        } catch (IOException | JSONException unused) {
        }
    }

    public final boolean s(c37 c37Var, String str) {
        int i = c37Var.b;
        Context context = (Context) this.b;
        if (i < 0) {
            if (context.getPackageManager().checkPermission(str, c37Var.a) == 0) {
                return true;
            }
            return false;
        } else if (context.checkPermission(str, i, c37Var.c) == 0) {
            return true;
        } else {
            return false;
        }
    }

    public final void t(int i) {
        q01[] q01VarArr = (q01[]) this.b;
        q01 q01Var = q01VarArr[i];
        Integer num = (Integer) q01Var.e;
        if (num != null) {
            int i2 = i << 1;
            g(q01VarArr[i2], num.intValue());
            g(q01VarArr[i2 + 1], ((Integer) q01Var.e).intValue());
            q01Var.e = null;
        }
    }

    public final String toString() {
        switch (this.a) {
            case 7:
                StringBuilder sb = new StringBuilder(128);
                sb.append("LoaderManager{");
                sb.append(Integer.toHexString(System.identityHashCode(this)));
                sb.append(" in ");
                Class<?> cls = ((p76) this.b).getClass();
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

    @Override
    public final void u0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        w22 w22Var = (w22) this.b;
        try {
            HashMap<Object, Object> selectedPhotos = w22Var.p1.getSelectedPhotos();
            if (!selectedPhotos.isEmpty()) {
                ws6 ws6Var = (ws6) selectedPhotos.values().iterator().next();
                String str = ws6Var.h;
                if (str == null) {
                    str = ws6Var.I;
                }
                d36 d36Var = (d36) this.c;
                d36Var.c0(d36Var.f0(str, true));
                w22Var.dismiss();
            }
        } catch (Throwable th) {
            ef4.g(th, true);
        }
    }

    public final long v(int i, int i2, int i3) {
        q01 q01Var = ((q01[]) this.b)[i];
        Integer num = (Integer) q01Var.e;
        if (num != null) {
            int i4 = q01Var.c;
            int i5 = q01Var.d;
            if (i2 >= i4 && i3 <= i5) {
                return num.intValue();
            }
        }
        int i6 = q01Var.c;
        int i7 = q01Var.d;
        if (i6 >= i2 && i7 <= i3) {
            return q01Var.a;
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
        q01 q01Var = ((q01[]) this.b)[i];
        Integer num = (Integer) q01Var.e;
        if (num != null) {
            int i4 = q01Var.c;
            int i5 = q01Var.d;
            if (i2 >= i4 && i3 <= i5) {
                return num.intValue();
            }
        }
        int i6 = q01Var.c;
        int i7 = q01Var.d;
        if (i6 >= i2 && i7 <= i3) {
            return q01Var.b;
        }
        if ((i2 <= i6 && i3 >= i6) || (i2 >= i6 && i2 <= i7)) {
            t(i);
            int i8 = i << 1;
            return Math.min(y(i8, i2, i3), y(i8 + 1, i2, i3));
        }
        return 2147483647L;
    }

    public final gb0 z() {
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
        int i = gb0.h;
        byte b = (byte) (((byte) (0 | 2)) | 1);
        int i2 = xq8.G(5)[optInt];
        if (i2 != 0) {
            byte b2 = (byte) (((byte) (b | 2)) | 1);
            if (b2 == 3 && i2 != 0) {
                return new gb0(optString, i2, optString2, optString3, optLong2, optLong, optString4);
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
            xob.c(zt2.n("Missing required properties:", sb));
            return null;
        }
        b8d.i("Null registrationStatus");
        return null;
    }

    @Override
    public final boolean z0() {
        System.currentTimeMillis();
        return true;
    }

    @Override
    public final void L() {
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

    public nm4(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public nm4(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public nm4(byte b, boolean z) {
        this.a = b;
    }

    public nm4(byte b) {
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

    public nm4(rxa[] rxaVarArr) {
        this.a = (byte) 12;
        this.b = rxaVarArr;
        this.c = new il7((byte) 22);
    }

    public nm4(ExecutorService executorService) {
        this.a = (byte) 22;
        this.c = new xsa(0);
        this.b = executorService;
    }

    public nm4(p76 p76Var, ipc ipcVar) {
        this.a = (byte) 7;
        this.b = p76Var;
        this.c = (ef6) new mc9(ipcVar, ef6.d).j(ef6.class);
    }

    public nm4(byte[] bArr) {
        this.a = (byte) 9;
        this.b = bArr;
    }

    public nm4(h0c h0cVar) {
        this.a = (byte) 18;
        this.b = h0cVar;
        this.c = new l48();
    }

    public nm4(ml4 ml4Var) {
        this.a = (byte) 16;
        this.c = ml4Var;
    }

    public nm4(Context context, byte b) {
        this.a = b;
        switch (b) {
            case 29:
                n4f.h(context);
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

    public nm4(int i) {
        this.a = (byte) 27;
        Bitmap createBitmap = Bitmap.createBitmap(i, i, Bitmap.Config.ALPHA_8);
        this.b = createBitmap;
        Shader.TileMode tileMode = Shader.TileMode.REPEAT;
        this.c = new BitmapShader(createBitmap, tileMode, tileMode);
    }

    public nm4(PremiumPreviewFragment premiumPreviewFragment) {
        this.a = (byte) 17;
        this.c = premiumPreviewFragment;
        this.b = new Paint();
    }

    @Override
    public final void f0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
