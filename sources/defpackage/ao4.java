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
public final class ao4 implements on4, q12, xr5, gua, e15, oi0, c49, j09, i09, xj0, lbb, zb2 {
    public final byte a;
    public Object b;
    public Object c;

    public ao4(long[] jArr) {
        this.a = (byte) 22;
        this.c = jArr;
        if (jArr.length >= 30) {
            this.b = new sz0[(int) (Math.pow(2.0d, Math.floor((Math.log(jArr.length) / 0.6931471805599453d) + 1.0d)) * 2.0d)];
            n(1, 0, jArr.length);
        }
    }

    @Override
    public final boolean A1(hm hmVar) {
        return false;
    }

    public final String B(String str) {
        Resources resources = (Resources) this.b;
        int identifier = resources.getIdentifier(str, "string", (String) this.c);
        if (identifier == 0) {
            return null;
        }
        return resources.getString(identifier);
    }

    public final ia0 B0() {
        JSONObject jSONObject;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[16384];
        try {
            FileInputStream fileInputStream = new FileInputStream(y());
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
        int i2 = tn8.G(5)[optInt];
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
            llb.g(ls2.n("Missing required properties:", sb));
            return null;
        }
        p4d.j("Null registrationStatus");
        return null;
    }

    public final boolean C(Long l) {
        boolean z;
        synchronized (((HashMap) this.c)) {
            gc9 gc9Var = (gc9) ((HashMap) this.c).get(l);
            if (gc9Var != null && !gc9Var.isEmpty()) {
                z = true;
            } else {
                z = false;
            }
        }
        return z;
    }

    public final void D0() {
        gi2 gi2Var = (gi2) this.b;
        gi2Var.getClass();
        try {
            vve vveVar = (vve) gi2Var.a;
            vveVar.V(vveVar.R(), 1);
            ((p25) this.c).c.remove(gi2Var);
        } catch (RemoteException e) {
            p4d.k(e);
        }
    }

    @Override
    public final boolean E(fc2 fc2Var, TLRPC.TodoItem todoItem) {
        return false;
    }

    public final void F0(int i) {
        gi2 gi2Var = (gi2) this.b;
        gi2Var.getClass();
        try {
            vve vveVar = (vve) gi2Var.a;
            Parcel R = vveVar.R();
            R.writeInt(i);
            vveVar.V(R, 11);
        } catch (RemoteException e) {
            p4d.k(e);
        }
    }

    @Override
    public final boolean G0(fc2 fc2Var, TLRPC.TodoItem todoItem, boolean z) {
        return false;
    }

    @Override
    public final void H0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        s12 s12Var = (s12) this.b;
        try {
            HashMap<Object, Object> selectedPhotos = s12Var.d2.getSelectedPhotos();
            if (!selectedPhotos.isEmpty()) {
                uq6 uq6Var = (uq6) selectedPhotos.values().iterator().next();
                String str = uq6Var.h;
                if (str == null) {
                    str = uq6Var.I;
                }
                b16 b16Var = (b16) this.c;
                b16Var.a0(b16Var.d0(str, true));
                s12Var.dismiss();
            }
        } catch (Throwable th) {
            ed4.g(th, true);
        }
    }

    @Override
    public final da6 I(tv6 tv6Var) {
        da6 I = ((ed) this.b).I(tv6Var);
        if (I == null) {
            return null;
        }
        return e4.o(I, new fs4(this, (byte) 2));
    }

    @Override
    public final boolean J() {
        return false;
    }

    @Override
    public final nh8 J1() {
        return null;
    }

    @Override
    public final boolean K() {
        return false;
    }

    public final void L0(double d) {
        gi2 gi2Var = (gi2) this.b;
        gi2Var.getClass();
        try {
            vve vveVar = (vve) gi2Var.a;
            Parcel R = vveVar.R();
            R.writeDouble(d);
            vveVar.V(R, 5);
        } catch (RemoteException e) {
            p4d.k(e);
        }
    }

    @Override
    public final boolean L1(long j) {
        return ((pnb) this.c).s;
    }

    @Override
    public final boolean M() {
        return false;
    }

    @Override
    public final String M0(fc2 fc2Var) {
        return null;
    }

    @Override
    public final int N() {
        return 0;
    }

    @Override
    public final boolean O0() {
        System.currentTimeMillis();
        return true;
    }

    @Override
    public final int P(fc2 fc2Var) {
        return 0;
    }

    @Override
    public final boolean P0(fc2 fc2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override
    public final da6 R(byte[] bArr) {
        return e4.o(((ed) this.b).R(bArr), new fs4(this, (byte) 2));
    }

    public final void R0(int i) {
        gi2 gi2Var = (gi2) this.b;
        gi2Var.getClass();
        try {
            vve vveVar = (vve) gi2Var.a;
            Parcel R = vveVar.R();
            R.writeInt(i);
            vveVar.V(R, 9);
        } catch (RemoteException e) {
            p4d.k(e);
        }
    }

    @Override
    public final boolean R1(a77 a77Var) {
        return true;
    }

    @Override
    public final lv1 S() {
        return null;
    }

    public final void V(ia0 ia0Var) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("Fid", ia0Var.a);
            jSONObject.put("Status", tn8.F(ia0Var.b));
            jSONObject.put("AuthToken", ia0Var.c);
            jSONObject.put("RefreshToken", ia0Var.d);
            jSONObject.put("TokenCreationEpochInSecs", ia0Var.f);
            jSONObject.put("ExpiresInSecs", ia0Var.e);
            jSONObject.put("FisError", ia0Var.g);
            mj4 mj4Var = (mj4) this.c;
            mj4Var.a();
            File createTempFile = File.createTempFile("PersistedInstallation", "tmp", mj4Var.a.getFilesDir());
            FileOutputStream fileOutputStream = new FileOutputStream(createTempFile);
            fileOutputStream.write(jSONObject.toString().getBytes("UTF-8"));
            fileOutputStream.close();
            if (!createTempFile.renameTo(y())) {
                throw new IOException("unable to rename the tmpfile to PersistedInstallation");
            }
        } catch (IOException | JSONException unused) {
        }
    }

    @Override
    public final boolean V1(fc2 fc2Var, TLRPC.User user) {
        return false;
    }

    @Override
    public final boolean W1(fc2 fc2Var) {
        return false;
    }

    public final boolean X(z07 z07Var, String str) {
        int i = z07Var.b;
        Context context = (Context) this.b;
        if (i < 0) {
            if (context.getPackageManager().checkPermission(str, z07Var.a) == 0) {
                return true;
            }
            return false;
        } else if (context.checkPermission(str, i, z07Var.c) == 0) {
            return true;
        } else {
            return false;
        }
    }

    @Override
    public final boolean Z() {
        return false;
    }

    @Override
    public final void a(b49 b49Var, int i) {
        int[] iArr = (int[]) this.c;
        try {
            b49Var.read((byte[]) this.b, iArr[0], i);
            iArr[0] = iArr[0] + i;
        } finally {
            b49Var.close();
        }
    }

    @Override
    public final CharacterStyle a0(fc2 fc2Var) {
        return null;
    }

    @Override
    public final boolean b() {
        return false;
    }

    public final boolean b0(View view) {
        skc skcVar = (skc) this.c;
        tkc tkcVar = (tkc) this.b;
        int A = tkcVar.A();
        int I = tkcVar.I();
        int r = tkcVar.r(view);
        int U = tkcVar.U(view);
        skcVar.b = A;
        skcVar.c = I;
        skcVar.d = r;
        skcVar.e = U;
        skcVar.a = 24579;
        return skcVar.a();
    }

    @Override
    public final void b1(vq0 vq0Var) {
        vq0Var.run();
    }

    @Override
    public final ni0 c(ob3 ob3Var, long j) {
        long j2 = ob3Var.d;
        int min = (int) Math.min(20000L, ob3Var.c - j2);
        i18 i18Var = (i18) this.c;
        i18Var.K(min);
        ob3Var.d(i18Var.a, 0, min, false);
        int i = -1;
        int i2 = -1;
        long j3 = -9223372036854775807L;
        while (i18Var.a() >= 4) {
            if (el4.b(i18Var.b, i18Var.a) != 442) {
                i18Var.O(1);
            } else {
                i18Var.O(4);
                long c = f19.c(i18Var);
                if (c != -9223372036854775807L) {
                    long b = ((rwb) this.b).b(c);
                    if (b > j) {
                        if (j3 == -9223372036854775807L) {
                            return new ni0(b, -1, j2);
                        }
                        return new ni0(-9223372036854775807L, 0, j2 + i2);
                    }
                    int i3 = ((b + 100000) > j ? 1 : ((b + 100000) == j ? 0 : -1));
                    int i4 = i18Var.b;
                    if (i3 > 0) {
                        return new ni0(-9223372036854775807L, 0, j2 + i4);
                    }
                    i2 = i4;
                    j3 = b;
                }
                int i5 = i18Var.c;
                if (i18Var.a() < 10) {
                    i18Var.N(i5);
                } else {
                    i18Var.O(9);
                    int A = i18Var.A() & 7;
                    if (i18Var.a() < A) {
                        i18Var.N(i5);
                    } else {
                        i18Var.O(A);
                        if (i18Var.a() < 4) {
                            i18Var.N(i5);
                        } else {
                            if (el4.b(i18Var.b, i18Var.a) == 443) {
                                i18Var.O(4);
                                int H = i18Var.H();
                                if (i18Var.a() < H) {
                                    i18Var.N(i5);
                                } else {
                                    i18Var.O(H);
                                }
                            }
                            while (true) {
                                if (i18Var.a() < 4) {
                                    break;
                                }
                                int b2 = el4.b(i18Var.b, i18Var.a);
                                if (b2 == 442 || b2 == 441 || (b2 >>> 8) != 1) {
                                    break;
                                }
                                i18Var.O(4);
                                if (i18Var.a() < 2) {
                                    i18Var.N(i5);
                                    break;
                                }
                                i18Var.N(Math.min(i18Var.c, i18Var.b + i18Var.H()));
                            }
                        }
                    }
                }
                i = i18Var.b;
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
        lo8 lo8Var = premiumPreviewFragment.n0;
        if (premiumPreviewFragment.i0) {
            paint.setColor(premiumPreviewFragment.getThemedColor(xrb.a7));
            canvas.drawRect(f, f2, f3, f4, paint);
            return;
        }
        lo8Var.d(0, (-premiumPreviewFragment.e0.getMeasuredWidth()) * 0.1f * premiumPreviewFragment.c0, 0, premiumPreviewFragment.e0.getMeasuredWidth(), 0.0f, premiumPreviewFragment.e0.getMeasuredHeight());
        canvas.drawRect(f, f2, f3, f4, lo8Var.f);
    }

    public final void e0(int i) {
        sz0[] sz0VarArr = (sz0[]) this.b;
        sz0 sz0Var = sz0VarArr[i];
        Integer num = (Integer) sz0Var.e;
        if (num != null) {
            int i2 = i << 1;
            p(sz0VarArr[i2], num.intValue());
            p(sz0VarArr[i2 + 1], ((Integer) sz0Var.e).intValue());
            sz0Var.e = null;
        }
    }

    @Override
    public final void f() {
        byte[] bArr = egc.b;
        ((i18) this.c).L(bArr.length, bArr);
    }

    @Override
    public final String g() {
        return "tg|" + ((Uri) this.b).getQueryParameter("id") + "|" + ((Long) this.c);
    }

    @Override
    public final Object mo8get() {
        switch (this.a) {
            case 21:
                ?? obj = new Object();
                obf obfVar = new obf((byte) 28);
                yx9 yx9Var = (yx9) ((du8) this.b).mo8get();
                return new uv9(obj, obfVar, s90.f, yx9Var, (j09) this.c);
            default:
                return new uea((tfa) ((i09) this.b).mo8get(), (tfa) ((i09) this.c).mo8get());
        }
    }

    @Override
    public final boolean h() {
        return true;
    }

    public final long i0(int i, int i2) {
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
        return p0(1, i, i2);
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
    public final Object j(pn4 pn4Var, kx2 kx2Var) {
        Object j = ((wn4) this.b).j(new co4(new Object(), pn4Var, (i83) this.c), kx2Var);
        if (j == gy2.a) {
            return j;
        }
        return edc.a;
    }

    @Override
    public final boolean j1(a77 a77Var) {
        return dp1.a(a77Var);
    }

    @Override
    public final boolean j2(fc2 fc2Var, a77 a77Var) {
        return false;
    }

    @Override
    public final boolean k0(fc2 fc2Var, boolean z) {
        return false;
    }

    @Override
    public final boolean k1(fc2 fc2Var, int i) {
        return false;
    }

    @Override
    public final Closeable l(MediaExtractor mediaExtractor) {
        mbb mbbVar = new mbb(((Long) this.c).longValue(), (Uri) this.b);
        mediaExtractor.setDataSource(mbbVar);
        return mbbVar;
    }

    @Override
    public final zpb l2() {
        return null;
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
    public final StackTraceElement[] o(StackTraceElement[] stackTraceElementArr) {
        if (stackTraceElementArr.length <= 1024) {
            return stackTraceElementArr;
        }
        gua[] guaVarArr = (gua[]) this.b;
        StackTraceElement[] stackTraceElementArr2 = stackTraceElementArr;
        for (int i = 0; i < 1; i++) {
            gua guaVar = guaVarArr[i];
            if (stackTraceElementArr2.length <= 1024) {
                break;
            }
            stackTraceElementArr2 = guaVar.o(stackTraceElementArr);
        }
        if (stackTraceElementArr2.length > 1024) {
            return ((cj7) this.c).o(stackTraceElementArr2);
        }
        return stackTraceElementArr2;
    }

    @Override
    public final boolean o0(fc2 fc2Var, TLRPC.Chat chat) {
        return false;
    }

    public final void p(sz0 sz0Var, int i) {
        sz0Var.e = Integer.valueOf(i);
        int i2 = sz0Var.c;
        long j = i;
        sz0Var.a = j;
        sz0Var.b = j;
        ((long[]) this.c)[i2] = j;
    }

    public final long p0(int i, int i2, int i3) {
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
            e0(i);
            int i8 = i << 1;
            return Math.max(p0(i8, i2, i3), p0(i8 + 1, i2, i3));
        }
        return 0L;
    }

    @Override
    public final wr5 r(wn4 wn4Var) {
        int i;
        ArrayList arrayList = (ArrayList) this.c;
        ArrayList arrayList2 = (ArrayList) wn4Var.b;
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
        return new on6(wn4Var, (ArrayList) this.b, arrayList);
    }

    public final void s() {
        this.b = null;
        this.c = null;
    }

    @Override
    public final boolean s0(fc2 fc2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override
    public final String t(long j) {
        String trim = ((EditTextBoldCursor) this.b).getText().toString().trim();
        if (trim.length() > 16) {
            trim = trim.substring(0, 16);
        }
        if (!((pnb) this.c).s && TextUtils.isEmpty(trim)) {
            return null;
        }
        return trim;
    }

    public final long t0(int i, int i2) {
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
        return x0(1, i, i2);
    }

    public final String toString() {
        switch (this.a) {
            case 5:
                StringBuilder sb = new StringBuilder(128);
                sb.append("LoaderManager{");
                sb.append(Integer.toHexString(System.identityHashCode(this)));
                sb.append(" in ");
                Class<?> cls = ((n56) this.b).getClass();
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
    public final void u1(fc2 fc2Var, TLRPC.WebPage webPage, String str, boolean z) {
        n01.u(fc2Var.getContext(), str);
    }

    public final void v(String str, PrintWriter printWriter) {
        boolean z;
        bd6 bd6Var = (bd6) this.c;
        if (bd6Var.b.c > 0) {
            printWriter.print(str);
            printWriter.println("Loaders:");
            String concat = str.concat("    ");
            int i = 0;
            while (true) {
                fsa fsaVar = bd6Var.b;
                if (i < fsaVar.c) {
                    ad6 ad6Var = (ad6) fsaVar.b[i];
                    printWriter.print(str);
                    printWriter.print("  #");
                    printWriter.print(bd6Var.b.a[i]);
                    printWriter.print(": ");
                    printWriter.println(ad6Var.toString());
                    printWriter.print(concat);
                    printWriter.print("mId=");
                    printWriter.print(0);
                    printWriter.print(" mArgs=");
                    Object obj = null;
                    printWriter.println((Object) null);
                    printWriter.print(concat);
                    printWriter.print("mLoader=");
                    printWriter.println(ad6Var.l);
                    cdd cddVar = ad6Var.l;
                    String concat2 = concat.concat("  ");
                    cddVar.getClass();
                    printWriter.print(concat2);
                    printWriter.print("mId=");
                    printWriter.print(0);
                    printWriter.print(" mListener=");
                    printWriter.println(cddVar.a);
                    if (cddVar.b || cddVar.e) {
                        printWriter.print(concat2);
                        printWriter.print("mStarted=");
                        printWriter.print(cddVar.b);
                        printWriter.print(" mContentChanged=");
                        printWriter.print(cddVar.e);
                        printWriter.print(" mProcessingChange=");
                        printWriter.println(false);
                    }
                    if (cddVar.c || cddVar.d) {
                        printWriter.print(concat2);
                        printWriter.print("mAbandoned=");
                        printWriter.print(cddVar.c);
                        printWriter.print(" mReset=");
                        printWriter.println(cddVar.d);
                    }
                    if (cddVar.g != null) {
                        printWriter.print(concat2);
                        printWriter.print("mTask=");
                        printWriter.print(cddVar.g);
                        printWriter.print(" waiting=");
                        cddVar.g.getClass();
                        printWriter.println(false);
                    }
                    if (cddVar.h != null) {
                        printWriter.print(concat2);
                        printWriter.print("mCancellingTask=");
                        printWriter.print(cddVar.h);
                        printWriter.print(" waiting=");
                        cddVar.h.getClass();
                        printWriter.println(false);
                    }
                    if (ad6Var.n != null) {
                        printWriter.print(concat);
                        printWriter.print("mCallbacks=");
                        printWriter.println(ad6Var.n);
                        o31 o31Var = ad6Var.n;
                        String concat3 = concat.concat("  ");
                        o31Var.getClass();
                        printWriter.print(concat3);
                        printWriter.print("mDeliveredData=");
                        printWriter.println(o31Var.b);
                    }
                    printWriter.print(concat);
                    printWriter.print("mData=");
                    cdd cddVar2 = ad6Var.l;
                    Object obj2 = ad6Var.e;
                    if (obj2 != cm7.k) {
                        obj = obj2;
                    }
                    cddVar2.getClass();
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
                    if (ad6Var.c > 0) {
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

    public final View w(int i, int i2, int i3, int i4) {
        int i5;
        skc skcVar = (skc) this.c;
        tkc tkcVar = (tkc) this.b;
        int A = tkcVar.A();
        int I = tkcVar.I();
        if (i2 > i) {
            i5 = 1;
        } else {
            i5 = -1;
        }
        View view = null;
        while (i != i2) {
            View R = tkcVar.R(i);
            int r = tkcVar.r(R);
            int U = tkcVar.U(R);
            skcVar.b = A;
            skcVar.c = I;
            skcVar.d = r;
            skcVar.e = U;
            if (i3 != 0) {
                skcVar.a = i3;
                if (skcVar.a()) {
                    return R;
                }
            }
            if (i4 != 0) {
                skcVar.a = i4;
                if (skcVar.a()) {
                    view = R;
                }
            }
            i += i5;
        }
        return view;
    }

    @Override
    public final boolean w0(fc2 fc2Var) {
        return false;
    }

    @Override
    public final boolean w1() {
        return false;
    }

    public final com.google.android.datatransport.cct.CctBackendFactory x(java.lang.String r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ao4.x(java.lang.String):com.google.android.datatransport.cct.CctBackendFactory");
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
            return sz0Var.b;
        }
        if ((i2 <= i6 && i3 >= i6) || (i2 >= i6 && i2 <= i7)) {
            e0(i);
            int i8 = i << 1;
            return Math.min(x0(i8, i2, i3), x0(i8 + 1, i2, i3));
        }
        return 2147483647L;
    }

    public final File y() {
        if (((File) this.b) == null) {
            synchronized (this) {
                if (((File) this.b) == null) {
                    String str = "PersistedInstallation." + ((mj4) this.c).d() + ".json";
                    mj4 mj4Var = (mj4) this.c;
                    mj4Var.a();
                    File file = new File(mj4Var.a.getNoBackupFilesDir(), str);
                    this.b = file;
                    if (file.exists()) {
                        return (File) this.b;
                    }
                    mj4 mj4Var2 = (mj4) this.c;
                    mj4Var2.a();
                    File file2 = new File(mj4Var2.a.getFilesDir(), str);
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
    public final boolean y0(long j) {
        return ((pnb) this.c).w;
    }

    @Override
    public final void Q0() {
    }

    @Override
    public final void d() {
    }

    @Override
    public final void d2() {
    }

    @Override
    public final void f0() {
    }

    @Override
    public final void i() {
    }

    @Override
    public final void k2() {
    }

    @Override
    public final void m0() {
    }

    @Override
    public final void q() {
    }

    @Override
    public final void r0() {
    }

    @Override
    public final void z1() {
    }

    @Override
    public final void A(fc2 fc2Var) {
    }

    @Override
    public final void C0(fc2 fc2Var) {
    }

    @Override
    public final void E0(TLRPC.User user) {
    }

    @Override
    public final void G(fc2 fc2Var) {
    }

    @Override
    public final void G1(fc2 fc2Var) {
    }

    @Override
    public final void I1(fc2 fc2Var) {
    }

    @Override
    public final void J0(fc2 fc2Var) {
    }

    @Override
    public final void N0(fc2 fc2Var) {
    }

    @Override
    public final void N1(fc2 fc2Var) {
    }

    @Override
    public final void O(fc2 fc2Var) {
    }

    @Override
    public final void Q(fc2 fc2Var) {
    }

    @Override
    public final void T(a77 a77Var) {
    }

    @Override
    public final void U0(fc2 fc2Var) {
    }

    @Override
    public final void Y(int i) {
    }

    @Override
    public final void Y0(fc2 fc2Var) {
    }

    @Override
    public final void a1(fc2 fc2Var) {
    }

    @Override
    public final void d0(a77 a77Var) {
    }

    @Override
    public final void e2(fc2 fc2Var) {
    }

    @Override
    public final void g0(String str) {
    }

    @Override
    public final void h1(fc2 fc2Var) {
    }

    @Override
    public final void j0(fc2 fc2Var) {
    }

    @Override
    public final void k(fc2 fc2Var) {
    }

    @Override
    public final void m2(fc2 fc2Var) {
    }

    @Override
    public final void n1(x67 x67Var) {
    }

    @Override
    public final void v0(Object obj) {
    }

    @Override
    public final void v1(fc2 fc2Var) {
    }

    @Override
    public final void A0(fc2 fc2Var, boolean z) {
    }

    @Override
    public final void I0(fc2 fc2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void K1(String str, String str2) {
    }

    @Override
    public final void M1(fc2 fc2Var, x68 x68Var) {
    }

    @Override
    public final void U(fc2 fc2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override
    public final void U1(fc2 fc2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override
    public final void h0(fc2 fc2Var, int i) {
    }

    @Override
    public final void l0(fc2 fc2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void l1(fc2 fc2Var, boolean z) {
    }

    @Override
    public final void q1(fc2 fc2Var, int i) {
    }

    @Override
    public final void u0(fc2 fc2Var, long j) {
    }

    @Override
    public final void y1(fc2 fc2Var, iq0 iq0Var) {
    }

    public ao4(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public ao4(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public ao4(byte b, boolean z) {
        this.a = b;
    }

    public ao4(byte b) {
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

    public ao4(gua[] guaVarArr) {
        this.a = (byte) 10;
        this.b = guaVarArr;
        this.c = new cj7((byte) 22);
    }

    public ao4(ExecutorService executorService) {
        this.a = (byte) 20;
        this.c = new npa(0);
        this.b = executorService;
    }

    public ao4(n56 n56Var, qlc qlcVar) {
        this.a = (byte) 5;
        this.b = n56Var;
        this.c = (bd6) new du8(qlcVar, bd6.d).j(bd6.class);
    }

    @Override
    public final void F(fc2 fc2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override
    public final void F1(fc2 fc2Var, TLObject tLObject, boolean z) {
    }

    @Override
    public final void K0(fc2 fc2Var, float f, float f2) {
    }

    @Override
    public final void L(fc2 fc2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override
    public final void a2(fc2 fc2Var, float f, float f2) {
    }

    @Override
    public final void f1(fc2 fc2Var, float f, float f2) {
    }

    @Override
    public final void h2(fc2 fc2Var, boolean z, boolean z2) {
    }

    @Override
    public final void n0(fc2 fc2Var, int i, int i2) {
    }

    @Override
    public final void r1(fc2 fc2Var, boolean z, boolean z2) {
    }

    @Override
    public final void u(fc2 fc2Var, float f, float f2) {
    }

    public ao4(byte[] bArr) {
        this.a = (byte) 7;
        this.b = bArr;
    }

    public ao4(rwb rwbVar) {
        this.a = (byte) 16;
        this.b = rwbVar;
        this.c = new i18();
    }

    public ao4(mj4 mj4Var) {
        this.a = (byte) 14;
        this.c = mj4Var;
    }

    public ao4(Context context, byte b) {
        this.a = b;
        switch (b) {
            case 27:
                r0f.h(context);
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

    public ao4(tkc tkcVar) {
        this.a = (byte) 29;
        this.b = tkcVar;
        ?? obj = new Object();
        obj.a = 0;
        this.c = obj;
    }

    public ao4(int i) {
        this.a = (byte) 25;
        Bitmap createBitmap = Bitmap.createBitmap(i, i, Bitmap.Config.ALPHA_8);
        this.b = createBitmap;
        Shader.TileMode tileMode = Shader.TileMode.REPEAT;
        this.c = new BitmapShader(createBitmap, tileMode, tileMode);
    }

    public ao4(PremiumPreviewFragment premiumPreviewFragment) {
        this.a = (byte) 15;
        this.c = premiumPreviewFragment;
        this.b = new Paint();
    }

    @Override
    public final void W(fc2 fc2Var, TLRPC.User user, float f, float f2) {
    }

    @Override
    public final void m(fc2 fc2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override
    public final void q0(fc2 fc2Var, float f, float f2, boolean z) {
    }

    @Override
    public final void z(fc2 fc2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    @Override
    public final void H(fc2 fc2Var, int i, float f, float f2, boolean z) {
    }

    @Override
    public final void V0(fc2 fc2Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
    }

    @Override
    public final void c1(fc2 fc2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override
    public final void z0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }

    @Override
    public final void T1(fc2 fc2Var, TLRPC.Chat chat, int i, float f, float f2, boolean z) {
    }

    @Override
    public final void t1(a77 a77Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
