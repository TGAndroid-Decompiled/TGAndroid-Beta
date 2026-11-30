package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.media.MediaExtractor;
import android.net.Uri;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.Editable;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.util.Log;
import android.view.View;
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
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.PremiumPreviewFragment;
public final class vn4 implements jn4, q12, tq5, ysa, j05, oi0, w29, az8, zy8, xj0, eab, yb2 {
    public final byte a;
    public Object b;
    public Object c;

    public vn4(long[] jArr) {
        this.a = (byte) 22;
        this.c = jArr;
        if (jArr.length >= 30) {
            this.b = new sz0[(int) (Math.pow(2.0d, Math.floor((Math.log(jArr.length) / 0.6931471805599453d) + 1.0d)) * 2.0d)];
            n(1, 0, jArr.length);
        }
    }

    @Override
    public final boolean A1(gm gmVar) {
        return false;
    }

    public final File B() {
        if (((File) this.b) == null) {
            synchronized (this) {
                if (((File) this.b) == null) {
                    String str = "PersistedInstallation." + ((gj4) this.c).d() + ".json";
                    gj4 gj4Var = (gj4) this.c;
                    gj4Var.a();
                    File file = new File(gj4Var.a.getNoBackupFilesDir(), str);
                    this.b = file;
                    if (file.exists()) {
                        return (File) this.b;
                    }
                    gj4 gj4Var2 = (gj4) this.c;
                    gj4Var2.a();
                    File file2 = new File(gj4Var2.a.getFilesDir(), str);
                    if (file2.exists() && !file2.renameTo((File) this.b)) {
                        Log.e("PersistedInstallation", "Unable to move the file from back up to non back up directory", new IOException("Unable to move the file from back up to non back up directory"));
                        return file2;
                    }
                }
            }
        }
        return (File) this.b;
    }

    public final long B0(int i, int i2) {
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
        return D0(1, i, i2);
    }

    public final String C(String str) {
        Resources resources = (Resources) this.b;
        int identifier = resources.getIdentifier(str, "string", (String) this.c);
        if (identifier == 0) {
            return null;
        }
        return resources.getString(identifier);
    }

    public final long D0(int i, int i2, int i3) {
        sz0 sz0Var = ((sz0[]) this.b)[i];
        Integer num = (Integer) sz0Var.e;
        if (num != null) {
            int i4 = sz0Var.c;
            int i5 = sz0Var.d;
            if (i2 >= i4 && i3 <= i5) {
                return num.intValue();
            }
        }
        int i6 = sz0Var.c;
        int i7 = sz0Var.d;
        if (i6 >= i2 && i7 <= i3) {
            return sz0Var.b;
        }
        if ((i2 <= i6 && i3 >= i6) || (i2 >= i6 && i2 <= i7)) {
            t0(i);
            int i8 = i << 1;
            return Math.min(D0(i8, i2, i3), D0(i8 + 1, i2, i3));
        }
        return 2147483647L;
    }

    @Override
    public final boolean E(ec2 ec2Var, TLRPC.TodoItem todoItem) {
        return false;
    }

    @Override
    public final boolean E0() {
        System.currentTimeMillis();
        return true;
    }

    public final ia0 F0() {
        JSONObject jSONObject;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[16384];
        try {
            FileInputStream fileInputStream = new FileInputStream(B());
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
        int i = ia0.h;
        byte b = (byte) (((byte) (0 | 2)) | 1);
        int i2 = km8.G(5)[optInt];
        if (i2 != 0) {
            byte b2 = (byte) (((byte) (b | 2)) | 1);
            if (b2 == 3 && i2 != 0) {
                return new ia0(optString, i2, optString2, optString3, optLong2, optLong, optString4);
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
            wtb.i(ks2.o("Missing required properties:", sb));
            return null;
        }
        m6d.h("Null registrationStatus");
        return null;
    }

    @Override
    public final boolean G0(ec2 ec2Var, TLRPC.TodoItem todoItem, boolean z) {
        return false;
    }

    public final void H0() {
        fi2 fi2Var = (fi2) this.b;
        fi2Var.getClass();
        try {
            cue cueVar = (cue) fi2Var.a;
            cueVar.V(cueVar.R(), 1);
            ((u15) this.c).c.remove(fi2Var);
        } catch (RemoteException e) {
            m6d.i(e);
        }
    }

    public final boolean I(Long l) {
        boolean z;
        synchronized (((HashMap) this.c)) {
            za9 za9Var = (za9) ((HashMap) this.c).get(l);
            if (za9Var != null && !za9Var.isEmpty()) {
                z = true;
            } else {
                z = false;
            }
        }
        return z;
    }

    public final void J(ia0 ia0Var) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("Fid", ia0Var.a);
            jSONObject.put("Status", km8.F(ia0Var.b));
            jSONObject.put("AuthToken", ia0Var.c);
            jSONObject.put("RefreshToken", ia0Var.d);
            jSONObject.put("TokenCreationEpochInSecs", ia0Var.f);
            jSONObject.put("ExpiresInSecs", ia0Var.e);
            jSONObject.put("FisError", ia0Var.g);
            gj4 gj4Var = (gj4) this.c;
            gj4Var.a();
            File createTempFile = File.createTempFile("PersistedInstallation", "tmp", gj4Var.a.getFilesDir());
            FileOutputStream fileOutputStream = new FileOutputStream(createTempFile);
            fileOutputStream.write(jSONObject.toString().getBytes("UTF-8"));
            fileOutputStream.close();
            if (!createTempFile.renameTo(B())) {
                throw new IOException("unable to rename the tmpfile to PersistedInstallation");
            }
        } catch (IOException | JSONException unused) {
        }
    }

    @Override
    public final fg8 J1() {
        return null;
    }

    @Override
    public final boolean K() {
        return false;
    }

    public final void L0(int i) {
        fi2 fi2Var = (fi2) this.b;
        fi2Var.getClass();
        try {
            cue cueVar = (cue) fi2Var.a;
            Parcel R = cueVar.R();
            R.writeInt(i);
            cueVar.V(R, 11);
        } catch (RemoteException e) {
            m6d.i(e);
        }
    }

    @Override
    public final boolean L1(long j) {
        return ((hmb) this.c).s;
    }

    @Override
    public final boolean M() {
        return false;
    }

    @Override
    public final String M0(ec2 ec2Var) {
        return null;
    }

    @Override
    public final int N() {
        return 0;
    }

    @Override
    public final void O0(vq0 vq0Var) {
        vq0Var.run();
    }

    @Override
    public final int P(ec2 ec2Var) {
        return 0;
    }

    @Override
    public final boolean P0(ec2 ec2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    public final void R0(double d) {
        fi2 fi2Var = (fi2) this.b;
        fi2Var.getClass();
        try {
            cue cueVar = (cue) fi2Var.a;
            Parcel R = cueVar.R();
            R.writeDouble(d);
            cueVar.V(R, 5);
        } catch (RemoteException e) {
            m6d.i(e);
        }
    }

    @Override
    public final boolean R1(y57 y57Var) {
        return true;
    }

    @Override
    public final lv1 S() {
        return null;
    }

    public final void S0(int i) {
        fi2 fi2Var = (fi2) this.b;
        fi2Var.getClass();
        try {
            cue cueVar = (cue) fi2Var.a;
            Parcel R = cueVar.R();
            R.writeInt(i);
            cueVar.V(R, 9);
        } catch (RemoteException e) {
            m6d.i(e);
        }
    }

    @Override
    public final boolean V1(ec2 ec2Var, TLRPC.User user) {
        return false;
    }

    @Override
    public final boolean W1(ec2 ec2Var) {
        return false;
    }

    @Override
    public final a96 X(ru6 ru6Var) {
        a96 X = ((dd) this.b).X(ru6Var);
        if (X == null) {
            return null;
        }
        return e4.o(X, new as4(this, (byte) 2));
    }

    @Override
    public final boolean Z() {
        return false;
    }

    @Override
    public final void a(v29 v29Var, int i) {
        int[] iArr = (int[]) this.c;
        try {
            v29Var.read((byte[]) this.b, iArr[0], i);
            iArr[0] = iArr[0] + i;
        } finally {
            v29Var.close();
        }
    }

    @Override
    public final CharacterStyle a0(ec2 ec2Var) {
        return null;
    }

    @Override
    public final boolean b() {
        return false;
    }

    @Override
    public final a96 b0(byte[] bArr) {
        return e4.o(((dd) this.b).b0(bArr), new as4(this, (byte) 2));
    }

    @Override
    public final ni0 c(lb3 lb3Var, long j) {
        long j2 = lb3Var.d;
        int min = (int) Math.min(20000L, lb3Var.c - j2);
        b08 b08Var = (b08) this.c;
        b08Var.K(min);
        lb3Var.d(b08Var.a, 0, min, false);
        int i = -1;
        int i2 = -1;
        long j3 = -9223372036854775807L;
        while (b08Var.a() >= 4) {
            if (zk4.b(b08Var.b, b08Var.a) != 442) {
                b08Var.O(1);
            } else {
                b08Var.O(4);
                long c = wz8.c(b08Var);
                if (c != -9223372036854775807L) {
                    long b = ((kvb) this.b).b(c);
                    if (b > j) {
                        if (j3 == -9223372036854775807L) {
                            return new ni0(b, -1, j2);
                        }
                        return new ni0(-9223372036854775807L, 0, j2 + i2);
                    }
                    int i3 = ((b + 100000) > j ? 1 : ((b + 100000) == j ? 0 : -1));
                    int i4 = b08Var.b;
                    if (i3 > 0) {
                        return new ni0(-9223372036854775807L, 0, j2 + i4);
                    }
                    i2 = i4;
                    j3 = b;
                }
                int i5 = b08Var.c;
                if (b08Var.a() < 10) {
                    b08Var.N(i5);
                } else {
                    b08Var.O(9);
                    int A = b08Var.A() & 7;
                    if (b08Var.a() < A) {
                        b08Var.N(i5);
                    } else {
                        b08Var.O(A);
                        if (b08Var.a() < 4) {
                            b08Var.N(i5);
                        } else {
                            if (zk4.b(b08Var.b, b08Var.a) == 443) {
                                b08Var.O(4);
                                int H = b08Var.H();
                                if (b08Var.a() < H) {
                                    b08Var.N(i5);
                                } else {
                                    b08Var.O(H);
                                }
                            }
                            while (true) {
                                if (b08Var.a() < 4) {
                                    break;
                                }
                                int b2 = zk4.b(b08Var.b, b08Var.a);
                                if (b2 == 442 || b2 == 441 || (b2 >>> 8) != 1) {
                                    break;
                                }
                                b08Var.O(4);
                                if (b08Var.a() < 2) {
                                    b08Var.N(i5);
                                    break;
                                }
                                b08Var.N(Math.min(b08Var.c, b08Var.b + b08Var.H()));
                            }
                        }
                    }
                }
                i = b08Var.b;
            }
        }
        if (j3 != -9223372036854775807L) {
            return new ni0(j3, -2, j2 + i);
        }
        return ni0.d;
    }

    @Override
    public final boolean c0() {
        return false;
    }

    @Override
    public final void e(float f, float f2, float f3, float f4, Canvas canvas) {
        Paint paint = (Paint) this.b;
        PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) this.c;
        dn8 dn8Var = premiumPreviewFragment.n0;
        if (premiumPreviewFragment.i0) {
            paint.setColor(premiumPreviewFragment.getThemedColor(pqb.a7));
            canvas.drawRect(f, f2, f3, f4, paint);
            return;
        }
        dn8Var.d(0, (-premiumPreviewFragment.e0.getMeasuredWidth()) * 0.1f * premiumPreviewFragment.c0, 0, premiumPreviewFragment.e0.getMeasuredWidth(), 0.0f, premiumPreviewFragment.e0.getMeasuredHeight());
        canvas.drawRect(f, f2, f3, f4, dn8Var.f);
    }

    @Override
    public final void f() {
        byte[] bArr = xec.b;
        ((b08) this.c).L(bArr.length, bArr);
    }

    @Override
    public final String g() {
        return "tg|" + ((Uri) this.b).getQueryParameter("id") + "|" + ((Long) this.c);
    }

    @Override
    public final Object mo24get() {
        switch (this.a) {
            case 21:
                ?? obj = new Object();
                w9f w9fVar = new w9f((byte) 28);
                qw9 qw9Var = (qw9) ((us8) this.b).mo24get();
                return new mu9(obj, w9fVar, s90.f, qw9Var, (az8) this.c);
            default:
                return new oda((nea) ((zy8) this.b).mo24get(), (nea) ((zy8) this.c).mo24get());
        }
    }

    @Override
    public final boolean h() {
        return true;
    }

    @Override
    public final boolean i1() {
        return false;
    }

    @Override
    public final boolean i2(int i) {
        return false;
    }

    @Override
    public final Closeable j(MediaExtractor mediaExtractor) {
        fab fabVar = new fab(((Long) this.c).longValue(), (Uri) this.b);
        mediaExtractor.setDataSource(fabVar);
        return fabVar;
    }

    @Override
    public final boolean j1(y57 y57Var) {
        return dp1.a(y57Var);
    }

    @Override
    public final boolean j2(ec2 ec2Var, y57 y57Var) {
        return false;
    }

    @Override
    public final Object k(kn4 kn4Var, ix2 ix2Var) {
        Object k = ((rn4) this.b).k(new xn4(new Object(), kn4Var, (f83) this.c), ix2Var);
        if (k == ey2.a) {
            return k;
        }
        return xbc.a;
    }

    @Override
    public final boolean k0(ec2 ec2Var, boolean z) {
        return false;
    }

    @Override
    public final boolean k1(ec2 ec2Var, int i) {
        return false;
    }

    @Override
    public final rob l2() {
        return null;
    }

    public final boolean m0(yz6 yz6Var, String str) {
        int i = yz6Var.b;
        Context context = (Context) this.b;
        if (i < 0) {
            if (context.getPackageManager().checkPermission(str, yz6Var.a) == 0) {
                return true;
            }
            return false;
        } else if (context.checkPermission(str, i, yz6Var.c) == 0) {
            return true;
        } else {
            return false;
        }
    }

    public final void n(int i, int i2, int i3) {
        sz0[] sz0VarArr = (sz0[]) this.b;
        ?? obj = new Object();
        obj.e = null;
        sz0VarArr[i] = obj;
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
        n(i4, i2, i5);
        int i6 = i4 + 1;
        n(i6, i2 + i5, i3 - i5);
        sz0 sz0Var = sz0VarArr[i];
        sz0 sz0Var2 = sz0VarArr[i4];
        sz0Var2.getClass();
        sz0 sz0Var3 = sz0VarArr[i6];
        sz0Var3.getClass();
        sz0Var.getClass();
        sz0Var.a = Math.max(sz0Var2.a, sz0Var3.a);
        sz0VarArr[i].b = Math.min(sz0VarArr[i4].b, sz0VarArr[i6].b);
    }

    @Override
    public final boolean o() {
        return false;
    }

    @Override
    public final boolean o0(ec2 ec2Var, TLRPC.Chat chat) {
        return false;
    }

    @Override
    public final StackTraceElement[] p(StackTraceElement[] stackTraceElementArr) {
        if (stackTraceElementArr.length <= 1024) {
            return stackTraceElementArr;
        }
        ysa[] ysaVarArr = (ysa[]) this.b;
        StackTraceElement[] stackTraceElementArr2 = stackTraceElementArr;
        for (int i = 0; i < 1; i++) {
            ysa ysaVar = ysaVarArr[i];
            if (stackTraceElementArr2.length <= 1024) {
                break;
            }
            stackTraceElementArr2 = ysaVar.p(stackTraceElementArr);
        }
        if (stackTraceElementArr2.length > 1024) {
            return ((zh7) this.c).p(stackTraceElementArr2);
        }
        return stackTraceElementArr2;
    }

    public final boolean p0(View view) {
        kjc kjcVar = (kjc) this.c;
        ljc ljcVar = (ljc) this.b;
        int m = ljcVar.m();
        int A = ljcVar.A();
        int c = ljcVar.c(view);
        int C = ljcVar.C(view);
        kjcVar.b = m;
        kjcVar.c = A;
        kjcVar.d = c;
        kjcVar.e = C;
        kjcVar.a = 24579;
        return kjcVar.a();
    }

    @Override
    public final sq5 q(rn4 rn4Var) {
        int i;
        ArrayList arrayList = (ArrayList) this.c;
        ArrayList arrayList2 = (ArrayList) rn4Var.b;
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
        return new lm6(rn4Var, (ArrayList) this.b, arrayList);
    }

    public final void s(sz0 sz0Var, int i) {
        sz0Var.e = Integer.valueOf(i);
        int i2 = sz0Var.c;
        long j = i;
        sz0Var.a = j;
        sz0Var.b = j;
        ((long[]) this.c)[i2] = j;
    }

    @Override
    public final boolean s0(ec2 ec2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    public final void t() {
        this.b = null;
        this.c = null;
    }

    public final void t0(int i) {
        sz0[] sz0VarArr = (sz0[]) this.b;
        sz0 sz0Var = sz0VarArr[i];
        Integer num = (Integer) sz0Var.e;
        if (num != null) {
            int i2 = i << 1;
            s(sz0VarArr[i2], num.intValue());
            s(sz0VarArr[i2 + 1], ((Integer) sz0Var.e).intValue());
            sz0Var.e = null;
        }
    }

    public final String toString() {
        switch (this.a) {
            case 5:
                StringBuilder sb = new StringBuilder(128);
                sb.append("LoaderManager{");
                sb.append(Integer.toHexString(System.identityHashCode(this)));
                sb.append(" in ");
                Class<?> cls = ((k46) this.b).getClass();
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
    public final String u(long j) {
        String trim = ((EditTextBoldCursor) this.b).getText().toString().trim();
        if (trim.length() > 16) {
            trim = trim.substring(0, 16);
        }
        if (!((hmb) this.c).s && TextUtils.isEmpty(trim)) {
            return null;
        }
        return trim;
    }

    @Override
    public final void u1(ec2 ec2Var, TLRPC.WebPage webPage, String str, boolean z) {
        n01.u(ec2Var.getContext(), str);
    }

    public final long v0(int i, int i2) {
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
        return x0(1, i, i2);
    }

    public final void w(String str, PrintWriter printWriter) {
        boolean z;
        xb6 xb6Var = (xb6) this.c;
        if (xb6Var.b.c > 0) {
            printWriter.print(str);
            printWriter.println("Loaders:");
            String concat = str.concat("    ");
            int i = 0;
            while (true) {
                xqa xqaVar = xb6Var.b;
                if (i < xqaVar.c) {
                    wb6 wb6Var = (wb6) xqaVar.b[i];
                    printWriter.print(str);
                    printWriter.print("  #");
                    printWriter.print(xb6Var.b.a[i]);
                    printWriter.print(": ");
                    printWriter.println(wb6Var.toString());
                    printWriter.print(concat);
                    printWriter.print("mId=");
                    printWriter.print(0);
                    printWriter.print(" mArgs=");
                    Object obj = null;
                    printWriter.println((Object) null);
                    printWriter.print(concat);
                    printWriter.print("mLoader=");
                    printWriter.println(wb6Var.l);
                    jbd jbdVar = wb6Var.l;
                    String concat2 = concat.concat("  ");
                    jbdVar.getClass();
                    printWriter.print(concat2);
                    printWriter.print("mId=");
                    printWriter.print(0);
                    printWriter.print(" mListener=");
                    printWriter.println(jbdVar.a);
                    if (jbdVar.b || jbdVar.e) {
                        printWriter.print(concat2);
                        printWriter.print("mStarted=");
                        printWriter.print(jbdVar.b);
                        printWriter.print(" mContentChanged=");
                        printWriter.print(jbdVar.e);
                        printWriter.print(" mProcessingChange=");
                        printWriter.println(false);
                    }
                    if (jbdVar.c || jbdVar.d) {
                        printWriter.print(concat2);
                        printWriter.print("mAbandoned=");
                        printWriter.print(jbdVar.c);
                        printWriter.print(" mReset=");
                        printWriter.println(jbdVar.d);
                    }
                    if (jbdVar.g != null) {
                        printWriter.print(concat2);
                        printWriter.print("mTask=");
                        printWriter.print(jbdVar.g);
                        printWriter.print(" waiting=");
                        jbdVar.g.getClass();
                        printWriter.println(false);
                    }
                    if (jbdVar.h != null) {
                        printWriter.print(concat2);
                        printWriter.print("mCancellingTask=");
                        printWriter.print(jbdVar.h);
                        printWriter.print(" waiting=");
                        jbdVar.h.getClass();
                        printWriter.println(false);
                    }
                    if (wb6Var.n != null) {
                        printWriter.print(concat);
                        printWriter.print("mCallbacks=");
                        printWriter.println(wb6Var.n);
                        o31 o31Var = wb6Var.n;
                        String concat3 = concat.concat("  ");
                        o31Var.getClass();
                        printWriter.print(concat3);
                        printWriter.print("mDeliveredData=");
                        printWriter.println(o31Var.b);
                    }
                    printWriter.print(concat);
                    printWriter.print("mData=");
                    jbd jbdVar2 = wb6Var.l;
                    Object obj2 = wb6Var.e;
                    if (obj2 != al7.k) {
                        obj = obj2;
                    }
                    jbdVar2.getClass();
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
                    if (wb6Var.c > 0) {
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
    public final boolean w0(ec2 ec2Var) {
        return false;
    }

    @Override
    public final boolean w1() {
        return false;
    }

    public final View x(int i, int i2, int i3, int i4) {
        int i5;
        kjc kjcVar = (kjc) this.c;
        ljc ljcVar = (ljc) this.b;
        int m = ljcVar.m();
        int A = ljcVar.A();
        if (i2 > i) {
            i5 = 1;
        } else {
            i5 = -1;
        }
        View view = null;
        while (i != i2) {
            View B = ljcVar.B(i);
            int c = ljcVar.c(B);
            int C = ljcVar.C(B);
            kjcVar.b = m;
            kjcVar.c = A;
            kjcVar.d = c;
            kjcVar.e = C;
            if (i3 != 0) {
                kjcVar.a = i3;
                if (kjcVar.a()) {
                    return B;
                }
            }
            if (i4 != 0) {
                kjcVar.a = i4;
                if (kjcVar.a()) {
                    view = B;
                }
            }
            i += i5;
        }
        return view;
    }

    public final long x0(int i, int i2, int i3) {
        sz0 sz0Var = ((sz0[]) this.b)[i];
        Integer num = (Integer) sz0Var.e;
        if (num != null) {
            int i4 = sz0Var.c;
            int i5 = sz0Var.d;
            if (i2 >= i4 && i3 <= i5) {
                return num.intValue();
            }
        }
        int i6 = sz0Var.c;
        int i7 = sz0Var.d;
        if (i6 >= i2 && i7 <= i3) {
            return sz0Var.a;
        }
        if ((i2 <= i6 && i3 >= i6) || (i2 >= i6 && i2 <= i7)) {
            t0(i);
            int i8 = i << 1;
            return Math.max(x0(i8, i2, i3), x0(i8 + 1, i2, i3));
        }
        return 0L;
    }

    public final com.google.android.datatransport.cct.CctBackendFactory y(java.lang.String r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vn4.y(java.lang.String):com.google.android.datatransport.cct.CctBackendFactory");
    }

    @Override
    public final boolean y0(long j) {
        return ((hmb) this.c).w;
    }

    @Override
    public final void z0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        s12 s12Var = (s12) this.b;
        try {
            HashMap<Object, Object> selectedPhotos = s12Var.d2.getSelectedPhotos();
            if (!selectedPhotos.isEmpty()) {
                rp6 rp6Var = (rp6) selectedPhotos.values().iterator().next();
                String str = rp6Var.h;
                if (str == null) {
                    str = rp6Var.I;
                }
                yz5 yz5Var = (yz5) this.c;
                yz5Var.a0(yz5Var.d0(str, true));
                s12Var.dismiss();
            }
        } catch (Throwable th) {
            yc4.g(th, true);
        }
    }

    @Override
    public final void Q0() {
    }

    @Override
    public final void R() {
    }

    @Override
    public final void V() {
    }

    @Override
    public final void d() {
    }

    @Override
    public final void d2() {
    }

    @Override
    public final void i() {
    }

    @Override
    public final void k2() {
    }

    @Override
    public final void r() {
    }

    @Override
    public final void r0() {
    }

    @Override
    public final void z1() {
    }

    @Override
    public final void A(ec2 ec2Var) {
    }

    @Override
    public final void C0(ec2 ec2Var) {
    }

    @Override
    public final void G(ec2 ec2Var) {
    }

    @Override
    public final void G1(ec2 ec2Var) {
    }

    @Override
    public final void I1(ec2 ec2Var) {
    }

    @Override
    public final void J0(ec2 ec2Var) {
    }

    @Override
    public final void N0(ec2 ec2Var) {
    }

    @Override
    public final void N1(ec2 ec2Var) {
    }

    @Override
    public final void O(ec2 ec2Var) {
    }

    @Override
    public final void Q(ec2 ec2Var) {
    }

    @Override
    public final void T(y57 y57Var) {
    }

    @Override
    public final void U0(ec2 ec2Var) {
    }

    @Override
    public final void Y(int i) {
    }

    @Override
    public final void Y0(ec2 ec2Var) {
    }

    @Override
    public final void a1(ec2 ec2Var) {
    }

    @Override
    public final void d0(y57 y57Var) {
    }

    @Override
    public final void e0(Object obj) {
    }

    @Override
    public final void e2(ec2 ec2Var) {
    }

    @Override
    public final void g0(String str) {
    }

    @Override
    public final void h1(ec2 ec2Var) {
    }

    @Override
    public final void i0(TLRPC.User user) {
    }

    @Override
    public final void j0(ec2 ec2Var) {
    }

    @Override
    public final void l(ec2 ec2Var) {
    }

    @Override
    public final void m2(ec2 ec2Var) {
    }

    @Override
    public final void n1(v57 v57Var) {
    }

    @Override
    public final void v1(ec2 ec2Var) {
    }

    @Override
    public final void A0(ec2 ec2Var, boolean z) {
    }

    @Override
    public final void I0(ec2 ec2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void K1(String str, String str2) {
    }

    @Override
    public final void M1(ec2 ec2Var, q58 q58Var) {
    }

    @Override
    public final void U(ec2 ec2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override
    public final void U1(ec2 ec2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override
    public final void h0(ec2 ec2Var, int i) {
    }

    @Override
    public final void l0(ec2 ec2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void l1(ec2 ec2Var, boolean z) {
    }

    @Override
    public final void q1(ec2 ec2Var, int i) {
    }

    @Override
    public final void u0(ec2 ec2Var, long j) {
    }

    @Override
    public final void y1(ec2 ec2Var, iq0 iq0Var) {
    }

    public vn4(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public vn4(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public vn4(byte b, boolean z) {
        this.a = b;
    }

    public vn4(byte b) {
        this.a = b;
        switch (b) {
            case 19:
                this.c = new HashMap();
                return;
            default:
                this.b = new AtomicInteger();
                this.c = new AtomicInteger();
                return;
        }
    }

    public vn4(ysa[] ysaVarArr) {
        this.a = (byte) 10;
        this.b = ysaVarArr;
        this.c = new zh7((byte) 22);
    }

    public vn4(ExecutorService executorService) {
        this.a = (byte) 20;
        this.c = new goa(0);
        this.b = executorService;
    }

    public vn4(k46 k46Var, ikc ikcVar) {
        this.a = (byte) 5;
        this.b = k46Var;
        this.c = (xb6) new us8(ikcVar, xb6.d).n(xb6.class);
    }

    @Override
    public final void F(ec2 ec2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override
    public final void F1(ec2 ec2Var, TLObject tLObject, boolean z) {
    }

    @Override
    public final void K0(ec2 ec2Var, float f, float f2) {
    }

    @Override
    public final void L(ec2 ec2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override
    public final void a2(ec2 ec2Var, float f, float f2) {
    }

    @Override
    public final void f1(ec2 ec2Var, float f, float f2) {
    }

    @Override
    public final void h2(ec2 ec2Var, boolean z, boolean z2) {
    }

    @Override
    public final void n0(ec2 ec2Var, int i, int i2) {
    }

    @Override
    public final void r1(ec2 ec2Var, boolean z, boolean z2) {
    }

    @Override
    public final void v(ec2 ec2Var, float f, float f2) {
    }

    public vn4(byte[] bArr) {
        this.a = (byte) 7;
        this.b = bArr;
    }

    public vn4(kvb kvbVar) {
        this.a = (byte) 16;
        this.b = kvbVar;
        this.c = new b08();
    }

    public vn4(gj4 gj4Var) {
        this.a = (byte) 14;
        this.c = gj4Var;
    }

    public vn4(Context context, byte b) {
        this.a = b;
        switch (b) {
            case 27:
                vye.h(context);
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

    public vn4(ljc ljcVar) {
        this.a = (byte) 29;
        this.b = ljcVar;
        ?? obj = new Object();
        obj.a = 0;
        this.c = obj;
    }

    public vn4(int i) {
        this.a = (byte) 25;
        Bitmap createBitmap = Bitmap.createBitmap(i, i, Bitmap.Config.ALPHA_8);
        this.b = createBitmap;
        Shader.TileMode tileMode = Shader.TileMode.REPEAT;
        this.c = new BitmapShader(createBitmap, tileMode, tileMode);
    }

    public vn4(PremiumPreviewFragment premiumPreviewFragment) {
        this.a = (byte) 15;
        this.c = premiumPreviewFragment;
        this.b = new Paint();
    }

    @Override
    public final void W(ec2 ec2Var, TLRPC.User user, float f, float f2) {
    }

    @Override
    public final void m(ec2 ec2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override
    public final void q0(ec2 ec2Var, float f, float f2, boolean z) {
    }

    @Override
    public final void z(ec2 ec2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    @Override
    public final void H(ec2 ec2Var, int i, float f, float f2, boolean z) {
    }

    @Override
    public final void V0(ec2 ec2Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
    }

    @Override
    public final void c1(ec2 ec2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override
    public final void f0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }

    @Override
    public final void T1(ec2 ec2Var, TLRPC.Chat chat, int i, float f, float f2, boolean z) {
    }

    @Override
    public final void t1(y57 y57Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
