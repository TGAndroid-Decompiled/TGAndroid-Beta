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
public final class jl4 implements m19, lo4, d22, ts5, lva, b25, zi0, g59, n19, ik0, qcb {
    public final byte a;
    public Object b;
    public Object c;

    public jl4(long[] jArr) {
        this.a = (byte) 24;
        this.c = jArr;
        if (jArr.length >= 30) {
            this.b = new d01[(int) (Math.pow(2.0d, Math.floor((Math.log(jArr.length) / 0.6931471805599453d) + 1.0d)) * 2.0d)];
            d(1, 0, jArr.length);
        }
    }

    @Override
    public final Closeable A(MediaExtractor mediaExtractor) {
        rcb rcbVar = new rcb(((Long) this.c).longValue(), (Uri) this.b);
        mediaExtractor.setDataSource(rcbVar);
        return rcbVar;
    }

    public final void B(int i) {
        zi2 zi2Var = (zi2) this.b;
        zi2Var.getClass();
        try {
            ywe yweVar = (ywe) zi2Var.a;
            Parcel R = yweVar.R();
            R.writeInt(i);
            yweVar.V(R, 11);
        } catch (RemoteException e) {
            u5d.k(e);
        }
    }

    @Override
    public final boolean B0() {
        System.currentTimeMillis();
        return true;
    }

    public final void C(double d) {
        zi2 zi2Var = (zi2) this.b;
        zi2Var.getClass();
        try {
            ywe yweVar = (ywe) zi2Var.a;
            Parcel R = yweVar.R();
            R.writeDouble(d);
            yweVar.V(R, 5);
        } catch (RemoteException e) {
            u5d.k(e);
        }
    }

    public final void E(int i) {
        zi2 zi2Var = (zi2) this.b;
        zi2Var.getClass();
        try {
            ywe yweVar = (ywe) zi2Var.a;
            Parcel R = yweVar.R();
            R.writeInt(i);
            yweVar.V(R, 9);
        } catch (RemoteException e) {
            u5d.k(e);
        }
    }

    @Override
    public final bb6 G(qw6 qw6Var) {
        bb6 G = ((dd) this.b).G(qw6Var);
        if (G == null) {
            return null;
        }
        return e4.o(G, new bt4(this, (byte) 2));
    }

    @Override
    public final bb6 O(byte[] bArr) {
        return e4.o(((dd) this.b).O(bArr), new bt4(this, (byte) 2));
    }

    @Override
    public final void a(f59 f59Var, int i) {
        int[] iArr = (int[]) this.c;
        try {
            f59Var.read((byte[]) this.b, iArr[0], i);
            iArr[0] = iArr[0] + i;
        } finally {
            f59Var.close();
        }
    }

    @Override
    public final yi0 b(ic3 ic3Var, long j) {
        long j2 = ic3Var.d;
        int min = (int) Math.min(20000L, ic3Var.c - j2);
        n28 n28Var = (n28) this.c;
        n28Var.K(min);
        ic3Var.d(n28Var.a, 0, min, false);
        int i = -1;
        int i2 = -1;
        long j3 = -9223372036854775807L;
        while (n28Var.a() >= 4) {
            if (bm4.b(n28Var.b, n28Var.a) != 442) {
                n28Var.O(1);
            } else {
                n28Var.O(4);
                long c = j29.c(n28Var);
                if (c != -9223372036854775807L) {
                    long b = ((zxb) this.b).b(c);
                    if (b > j) {
                        if (j3 == -9223372036854775807L) {
                            return new yi0(b, -1, j2);
                        }
                        return new yi0(-9223372036854775807L, 0, j2 + i2);
                    }
                    int i3 = ((b + 100000) > j ? 1 : ((b + 100000) == j ? 0 : -1));
                    int i4 = n28Var.b;
                    if (i3 > 0) {
                        return new yi0(-9223372036854775807L, 0, j2 + i4);
                    }
                    i2 = i4;
                    j3 = b;
                }
                int i5 = n28Var.c;
                if (n28Var.a() < 10) {
                    n28Var.N(i5);
                } else {
                    n28Var.O(9);
                    int A = n28Var.A() & 7;
                    if (n28Var.a() < A) {
                        n28Var.N(i5);
                    } else {
                        n28Var.O(A);
                        if (n28Var.a() < 4) {
                            n28Var.N(i5);
                        } else {
                            if (bm4.b(n28Var.b, n28Var.a) == 443) {
                                n28Var.O(4);
                                int H = n28Var.H();
                                if (n28Var.a() < H) {
                                    n28Var.N(i5);
                                } else {
                                    n28Var.O(H);
                                }
                            }
                            while (true) {
                                if (n28Var.a() < 4) {
                                    break;
                                }
                                int b2 = bm4.b(n28Var.b, n28Var.a);
                                if (b2 == 442 || b2 == 441 || (b2 >>> 8) != 1) {
                                    break;
                                }
                                n28Var.O(4);
                                if (n28Var.a() < 2) {
                                    n28Var.N(i5);
                                    break;
                                }
                                n28Var.N(Math.min(n28Var.c, n28Var.b + n28Var.H()));
                            }
                        }
                    }
                }
                i = n28Var.b;
            }
        }
        if (j3 != -9223372036854775807L) {
            return new yi0(j3, -2, j2 + i);
        }
        return yi0.d;
    }

    @Override
    public final void c() {
        byte[] bArr = mhc.b;
        ((n28) this.c).L(bArr.length, bArr);
    }

    public final void d(int i, int i2, int i3) {
        d01[] d01VarArr = (d01[]) this.b;
        ?? obj = new Object();
        obj.e = null;
        d01VarArr[i] = obj;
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
        d01 d01Var = d01VarArr[i];
        d01 d01Var2 = d01VarArr[i4];
        d01Var2.getClass();
        d01 d01Var3 = d01VarArr[i6];
        d01Var3.getClass();
        d01Var.getClass();
        d01Var.a = Math.max(d01Var2.a, d01Var3.a);
        d01VarArr[i].b = Math.min(d01VarArr[i4].b, d01VarArr[i6].b);
    }

    @Override
    public final void e(float f, float f2, float f3, float f4, Canvas canvas) {
        Paint paint = (Paint) this.b;
        PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) this.c;
        rp8 rp8Var = premiumPreviewFragment.n0;
        if (premiumPreviewFragment.i0) {
            paint.setColor(premiumPreviewFragment.getThemedColor(etb.a7));
            canvas.drawRect(f, f2, f3, f4, paint);
            return;
        }
        rp8Var.d(0, (-premiumPreviewFragment.e0.getMeasuredWidth()) * 0.1f * premiumPreviewFragment.c0, 0, premiumPreviewFragment.e0.getMeasuredWidth(), 0.0f, premiumPreviewFragment.e0.getMeasuredHeight());
        canvas.drawRect(f, f2, f3, f4, rp8Var.f);
    }

    public final void f(d01 d01Var, int i) {
        d01Var.e = Integer.valueOf(i);
        int i2 = d01Var.c;
        long j = i;
        d01Var.a = j;
        d01Var.b = j;
        ((long[]) this.c)[i2] = j;
    }

    @Override
    public final ss5 f1(zo4 zo4Var) {
        int i;
        ArrayList arrayList = (ArrayList) this.c;
        ArrayList arrayList2 = (ArrayList) zo4Var.b;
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
        return new lo6(zo4Var, (ArrayList) this.b, arrayList);
    }

    public final void g() {
        this.b = null;
        this.c = null;
    }

    @Override
    public final Object mo14get() {
        switch (this.a) {
            case 0:
                Context context = (Context) ((eo3) this.b).b;
                qy2 qy2Var = (qy2) ((eo3) this.c).b;
                context.getClass();
                qy2Var.getClass();
                return hl4.a(kpf.d, new bc9(new ry2((byte) 1), (byte) 2), jke.a(qy2Var), new gl4(context, (byte) 0));
            case 23:
                ?? obj = new Object();
                rcf rcfVar = new rcf((byte) 28);
                bz9 bz9Var = (bz9) ((f33) this.b).mo14get();
                return new xw9(obj, rcfVar, ca0.f, bz9Var, (n19) this.c);
            default:
                return new zfa((yga) ((m19) this.b).mo14get(), (yga) ((m19) this.c).mo14get());
        }
    }

    public final void h(String str, PrintWriter printWriter) {
        boolean z;
        yd6 yd6Var = (yd6) this.c;
        if (yd6Var.b.c > 0) {
            printWriter.print(str);
            printWriter.println("Loaders:");
            String concat = str.concat("    ");
            int i = 0;
            while (true) {
                kta ktaVar = yd6Var.b;
                if (i < ktaVar.c) {
                    xd6 xd6Var = (xd6) ktaVar.b[i];
                    printWriter.print(str);
                    printWriter.print("  #");
                    printWriter.print(yd6Var.b.a[i]);
                    printWriter.print(": ");
                    printWriter.println(xd6Var.toString());
                    printWriter.print(concat);
                    printWriter.print("mId=");
                    printWriter.print(0);
                    printWriter.print(" mArgs=");
                    Object obj = null;
                    printWriter.println((Object) null);
                    printWriter.print(concat);
                    printWriter.print("mLoader=");
                    printWriter.println(xd6Var.l);
                    fed fedVar = xd6Var.l;
                    String concat2 = concat.concat("  ");
                    fedVar.getClass();
                    printWriter.print(concat2);
                    printWriter.print("mId=");
                    printWriter.print(0);
                    printWriter.print(" mListener=");
                    printWriter.println(fedVar.a);
                    if (fedVar.b || fedVar.e) {
                        printWriter.print(concat2);
                        printWriter.print("mStarted=");
                        printWriter.print(fedVar.b);
                        printWriter.print(" mContentChanged=");
                        printWriter.print(fedVar.e);
                        printWriter.print(" mProcessingChange=");
                        printWriter.println(false);
                    }
                    if (fedVar.c || fedVar.d) {
                        printWriter.print(concat2);
                        printWriter.print("mAbandoned=");
                        printWriter.print(fedVar.c);
                        printWriter.print(" mReset=");
                        printWriter.println(fedVar.d);
                    }
                    if (fedVar.g != null) {
                        printWriter.print(concat2);
                        printWriter.print("mTask=");
                        printWriter.print(fedVar.g);
                        printWriter.print(" waiting=");
                        fedVar.g.getClass();
                        printWriter.println(false);
                    }
                    if (fedVar.h != null) {
                        printWriter.print(concat2);
                        printWriter.print("mCancellingTask=");
                        printWriter.print(fedVar.h);
                        printWriter.print(" waiting=");
                        fedVar.h.getClass();
                        printWriter.println(false);
                    }
                    if (xd6Var.n != null) {
                        printWriter.print(concat);
                        printWriter.print("mCallbacks=");
                        printWriter.println(xd6Var.n);
                        z31 z31Var = xd6Var.n;
                        String concat3 = concat.concat("  ");
                        z31Var.getClass();
                        printWriter.print(concat3);
                        printWriter.print("mDeliveredData=");
                        printWriter.println(z31Var.b);
                    }
                    printWriter.print(concat);
                    printWriter.print("mData=");
                    fed fedVar2 = xd6Var.l;
                    Object obj2 = xd6Var.e;
                    if (obj2 != cn7.k) {
                        obj = obj2;
                    }
                    fedVar2.getClass();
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
                    if (xd6Var.c > 0) {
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

    public final com.google.android.datatransport.cct.CctBackendFactory i(java.lang.String r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jl4.i(java.lang.String):com.google.android.datatransport.cct.CctBackendFactory");
    }

    public final File j() {
        if (((File) this.b) == null) {
            synchronized (this) {
                if (((File) this.b) == null) {
                    String str = "PersistedInstallation." + ((ik4) this.c).d() + ".json";
                    ik4 ik4Var = (ik4) this.c;
                    ik4Var.a();
                    File file = new File(ik4Var.a.getNoBackupFilesDir(), str);
                    this.b = file;
                    if (file.exists()) {
                        return (File) this.b;
                    }
                    ik4 ik4Var2 = (ik4) this.c;
                    ik4Var2.a();
                    File file2 = new File(ik4Var2.a.getFilesDir(), str);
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
    public final java.lang.Object k(defpackage.mo4 r8, defpackage.dy2 r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jl4.k(mo4, dy2):java.lang.Object");
    }

    public final String l(String str) {
        Resources resources = (Resources) this.b;
        int identifier = resources.getIdentifier(str, "string", (String) this.c);
        if (identifier == 0) {
            return null;
        }
        return resources.getString(identifier);
    }

    public final boolean m(Long l) {
        boolean z;
        synchronized (((HashMap) this.c)) {
            ld9 ld9Var = (ld9) ((HashMap) this.c).get(l);
            if (ld9Var != null && !ld9Var.isEmpty()) {
                z = true;
            } else {
                z = false;
            }
        }
        return z;
    }

    @Override
    public final StackTraceElement[] n(StackTraceElement[] stackTraceElementArr) {
        if (stackTraceElementArr.length <= 1024) {
            return stackTraceElementArr;
        }
        lva[] lvaVarArr = (lva[]) this.b;
        StackTraceElement[] stackTraceElementArr2 = stackTraceElementArr;
        for (int i = 0; i < 1; i++) {
            lva lvaVar = lvaVarArr[i];
            if (stackTraceElementArr2.length <= 1024) {
                break;
            }
            stackTraceElementArr2 = lvaVar.n(stackTraceElementArr);
        }
        if (stackTraceElementArr2.length > 1024) {
            return ((dk7) this.c).n(stackTraceElementArr2);
        }
        return stackTraceElementArr2;
    }

    @Override
    public final String o() {
        return "tg|" + ((Uri) this.b).getQueryParameter("id") + "|" + ((Long) this.c);
    }

    @Override
    public final void p(p1 p1Var) {
        p1Var.run();
    }

    public final void q(sa0 sa0Var) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("Fid", sa0Var.a);
            jSONObject.put("Status", zo8.F(sa0Var.b));
            jSONObject.put("AuthToken", sa0Var.c);
            jSONObject.put("RefreshToken", sa0Var.d);
            jSONObject.put("TokenCreationEpochInSecs", sa0Var.f);
            jSONObject.put("ExpiresInSecs", sa0Var.e);
            jSONObject.put("FisError", sa0Var.g);
            ik4 ik4Var = (ik4) this.c;
            ik4Var.a();
            File createTempFile = File.createTempFile("PersistedInstallation", "tmp", ik4Var.a.getFilesDir());
            FileOutputStream fileOutputStream = new FileOutputStream(createTempFile);
            fileOutputStream.write(jSONObject.toString().getBytes("UTF-8"));
            fileOutputStream.close();
            if (!createTempFile.renameTo(j())) {
                throw new IOException("unable to rename the tmpfile to PersistedInstallation");
            }
        } catch (IOException | JSONException unused) {
        }
    }

    public final boolean r(x17 x17Var, String str) {
        int i = x17Var.b;
        Context context = (Context) this.b;
        if (i < 0) {
            if (context.getPackageManager().checkPermission(str, x17Var.a) == 0) {
                return true;
            }
            return false;
        } else if (context.checkPermission(str, i, x17Var.c) == 0) {
            return true;
        } else {
            return false;
        }
    }

    public final void s(int i) {
        d01[] d01VarArr = (d01[]) this.b;
        d01 d01Var = d01VarArr[i];
        Integer num = (Integer) d01Var.e;
        if (num != null) {
            int i2 = i << 1;
            f(d01VarArr[i2], num.intValue());
            f(d01VarArr[i2 + 1], ((Integer) d01Var.e).intValue());
            d01Var.e = null;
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
                Class<?> cls = ((k66) this.b).getClass();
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
        d01 d01Var = ((d01[]) this.b)[i];
        Integer num = (Integer) d01Var.e;
        if (num != null) {
            int i4 = d01Var.c;
            int i5 = d01Var.d;
            if (i2 >= i4 && i3 <= i5) {
                return num.intValue();
            }
        }
        int i6 = d01Var.c;
        int i7 = d01Var.d;
        if (i6 >= i2 && i7 <= i3) {
            return d01Var.a;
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
        d01 d01Var = ((d01[]) this.b)[i];
        Integer num = (Integer) d01Var.e;
        if (num != null) {
            int i4 = d01Var.c;
            int i5 = d01Var.d;
            if (i2 >= i4 && i3 <= i5) {
                return num.intValue();
            }
        }
        int i6 = d01Var.c;
        int i7 = d01Var.d;
        if (i6 >= i2 && i7 <= i3) {
            return d01Var.b;
        }
        if ((i2 <= i6 && i3 >= i6) || (i2 >= i6 && i2 <= i7)) {
            s(i);
            int i8 = i << 1;
            return Math.min(w(i8, i2, i3), w(i8 + 1, i2, i3));
        }
        return 2147483647L;
    }

    @Override
    public final boolean x() {
        return false;
    }

    public final sa0 y() {
        JSONObject jSONObject;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[16384];
        try {
            FileInputStream fileInputStream = new FileInputStream(j());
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
        int i = sa0.h;
        byte b = (byte) (((byte) (0 | 2)) | 1);
        int i2 = zo8.G(5)[optInt];
        if (i2 != 0) {
            byte b2 = (byte) (((byte) (b | 2)) | 1);
            if (b2 == 3 && i2 != 0) {
                return new sa0(optString, i2, optString2, optString3, optLong2, optLong, optString4);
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
            rmb.g(et2.n("Missing required properties:", sb));
            return null;
        }
        u5d.j("Null registrationStatus");
        return null;
    }

    public final void z() {
        zi2 zi2Var = (zi2) this.b;
        zi2Var.getClass();
        try {
            ywe yweVar = (ywe) zi2Var.a;
            yweVar.V(yweVar.R(), 1);
            ((m35) this.c).c.remove(zi2Var);
        } catch (RemoteException e) {
            u5d.k(e);
        }
    }

    @Override
    public final void z0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        j22 j22Var = (j22) this.b;
        try {
            HashMap<Object, Object> selectedPhotos = j22Var.p1.getSelectedPhotos();
            if (!selectedPhotos.isEmpty()) {
                rr6 rr6Var = (rr6) selectedPhotos.values().iterator().next();
                String str = rr6Var.h;
                if (str == null) {
                    str = rr6Var.I;
                }
                y16 y16Var = (y16) this.c;
                y16Var.a0(y16Var.d0(str, true));
                j22Var.dismiss();
            }
        } catch (Throwable th) {
            zd4.g(th, true);
        }
    }

    @Override
    public final void L() {
    }

    @Override
    public final void b0() {
    }

    @Override
    public final void f0(Object obj) {
    }

    @Override
    public final void q0(TLRPC.User user) {
    }

    public jl4(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public jl4(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public jl4(byte b, boolean z) {
        this.a = b;
    }

    public jl4(byte b) {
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

    public jl4(lva[] lvaVarArr) {
        this.a = (byte) 12;
        this.b = lvaVarArr;
        this.c = new dk7((byte) 22);
    }

    public jl4(ExecutorService executorService) {
        this.a = (byte) 22;
        this.c = new vqa(0);
        this.b = executorService;
    }

    public jl4(k66 k66Var, ymc ymcVar) {
        this.a = (byte) 7;
        this.b = k66Var;
        this.c = (yd6) new xm8(ymcVar, yd6.d).r(yd6.class);
    }

    public jl4(byte[] bArr) {
        this.a = (byte) 9;
        this.b = bArr;
    }

    public jl4(zxb zxbVar) {
        this.a = (byte) 18;
        this.b = zxbVar;
        this.c = new n28();
    }

    public jl4(ik4 ik4Var) {
        this.a = (byte) 16;
        this.c = ik4Var;
    }

    public jl4(Context context, byte b) {
        this.a = b;
        switch (b) {
            case 29:
                x1f.h(context);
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

    public jl4(int i) {
        this.a = (byte) 27;
        Bitmap createBitmap = Bitmap.createBitmap(i, i, Bitmap.Config.ALPHA_8);
        this.b = createBitmap;
        Shader.TileMode tileMode = Shader.TileMode.REPEAT;
        this.c = new BitmapShader(createBitmap, tileMode, tileMode);
    }

    public jl4(PremiumPreviewFragment premiumPreviewFragment) {
        this.a = (byte) 17;
        this.c = premiumPreviewFragment;
        this.b = new Paint();
    }

    @Override
    public final void n0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
