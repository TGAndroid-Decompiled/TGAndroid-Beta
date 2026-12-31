package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.provider.MediaStore;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import java.io.File;
import java.io.FileOutputStream;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.RLottieNative;
public final class bbb {
    public String A;
    public int A0;
    public String B;
    public int B0;
    public long C;
    public CharSequence C0;
    public long D;
    public float E;
    public rcb E0;
    public long H;
    public boolean H0;
    public long I;
    public long J;
    public long J0;
    public boolean K;
    public File L;
    public v2c L0;
    public boolean M;
    public Bitmap M0;
    public String N;
    public File N0;
    public Bitmap O;
    public File O0;
    public File P0;
    public int Q;
    public File Q0;
    public int R;
    public File R0;
    public il2 S;
    public ArrayList T;
    public ArrayList T0;
    public ArrayList U0;
    public ArrayList V0;
    public File W0;
    public long X;
    public File X0;
    public boolean Y;
    public File Y0;
    public float Z;
    public File Z0;
    public fs6 a1;
    public long b;
    public boolean b0;
    public Bitmap b1;
    public boolean c;
    public TLRPC.Document c0;
    public boolean c1;
    public long d;
    public av6 d0;
    public abb d1;
    public long e;
    public int f;
    public boolean f0;
    public boolean g;
    public Bitmap g0;
    public boolean h;
    public long h0;
    public boolean j;
    public boolean k;
    public int k0;
    public boolean l;
    public int l0;
    public ArrayList m;
    public wr6 m0;
    public boolean n;
    public boolean o;
    public File o0;
    public SpannableStringBuilder p;
    public String p0;
    public bnc q;
    public long q0;
    public int r;
    public long r0;
    public String s;
    public float s0;
    public mfc t;
    public boolean u;
    public ArrayList v;
    public h4c v0;
    public boolean w;
    public HashSet w0;
    public jxb x;
    public Drawable x0;
    public String y;
    public c1c z;
    public final int a = zhf.w0;
    public double i = -1.0d;
    public float F = 1.0f;
    public float G = 1.0f;
    public float P = 1.0f;
    public boolean U = false;
    public float V = 0.0f;
    public float W = 1.0f;
    public float a0 = 1.0f;
    public long e0 = -1;
    public int i0 = 720;
    public int j0 = 1280;
    public final Matrix n0 = new Matrix();
    public float t0 = 1.0f;
    public float u0 = 1.0f;
    public boolean y0 = ave.I.o();
    public long z0 = Long.MIN_VALUE;
    public boolean D0 = true;
    public final ArrayList F0 = new ArrayList();
    public boolean G0 = true;
    public int I0 = 86400;
    public String K0 = "";
    public long S0 = 5000;
    public int e1 = 0;

    public static void B(BitmapFactory.Options options, int i) {
        Runtime runtime = Runtime.getRuntime();
        long maxMemory = runtime.maxMemory() - (runtime.totalMemory() - runtime.freeMemory());
        int i2 = options.outWidth;
        int i3 = options.outHeight;
        if (((i2 * i3) << 3) <= maxMemory && Math.max(i2, i3) <= 4200 && oia.o() > 0) {
            return;
        }
        options.inScaled = true;
        options.inDensity = options.outWidth;
        options.inTargetDensity = i;
    }

    public static Boolean C(z77 z77Var) {
        bnc bncVar;
        if (z77Var != null) {
            int i = z77Var.K1;
            fac facVar = z77Var.k;
            if (facVar != null) {
                iqb O0 = gg7.w1(i).O0(Long.valueOf(-nth.n(facVar.peer_id)));
                if ((O0 != null && O0.noforwards) || !gd2.V(O0)) {
                    jfc jfcVar = z77Var.k.fwd_from;
                    if (jfcVar != null && (bncVar = jfcVar.from_id) != null && (jfcVar.flags & 4) != 0) {
                        long n = nth.n(bncVar);
                        iqb O02 = gg7.w1(i).O0(Long.valueOf(-n));
                        if (n < 0 && ((O02 == null || !O02.noforwards) && gd2.V(O02))) {
                            return Boolean.TRUE;
                        }
                    }
                    return null;
                }
                return Boolean.FALSE;
            }
        }
        return null;
    }

    public static bbb a(il2 il2Var, ArrayList arrayList) {
        bbb bbbVar = new bbb();
        bbbVar.S = il2Var;
        bbbVar.T = arrayList;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            bbb bbbVar2 = (bbb) obj;
            if (bbbVar2.K) {
                bbbVar.K = true;
                bbbVar2.V = 0.0f;
                bbbVar2.W = Math.min(1.0f, 59000.0f / ((float) bbbVar2.h0));
            }
        }
        if (bbbVar.K) {
            bbbVar.k0 = 720;
            bbbVar.l0 = 1280;
            bbbVar.i0 = 720;
            bbbVar.j0 = 1280;
        } else {
            bbbVar.k0 = 1080;
            bbbVar.l0 = 1920;
            bbbVar.i0 = 1080;
            bbbVar.j0 = 1920;
        }
        bbbVar.z();
        return bbbVar;
    }

    public static int d(BitmapFactory.Options options, int i, int i2) {
        int min;
        int i3 = options.outHeight;
        int i4 = options.outWidth;
        if (i3 <= i2 && i4 <= i) {
            min = 1;
        } else {
            min = Math.min((int) Math.ceil(i3 / i2), (int) Math.ceil(i4 / i));
        }
        double d = min;
        return Math.max(1, (int) Math.pow(d, Math.floor(Math.log(d) / 0.6931471805599453d)));
    }

    public static void j(Canvas canvas, Drawable drawable, int i, int i2) {
        if (drawable == null) {
            return;
        }
        Rect rect = new Rect(drawable.getBounds());
        Drawable.Callback callback = drawable.getCallback();
        drawable.setCallback(null);
        if (drawable instanceof BitmapDrawable) {
            BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
            float width = bitmapDrawable.getBitmap().getWidth();
            float height = bitmapDrawable.getBitmap().getHeight();
            float max = Math.max(i / width, i2 / height);
            drawable.setBounds(0, 0, (int) (width * max), (int) (height * max));
            drawable.draw(canvas);
        } else {
            drawable.setBounds(0, 0, i, i2);
            drawable.draw(canvas);
        }
        drawable.setBounds(rect);
        drawable.setCallback(callback);
    }

    public static String k(File file) {
        String path;
        int lastIndexOf;
        if (file != null && (lastIndexOf = (path = file.getPath()).lastIndexOf(46)) > 0) {
            return path.substring(lastIndexOf + 1);
        }
        return null;
    }

    public static bbb l(ds6 ds6Var) {
        boolean z;
        int i;
        bbb bbbVar = new bbb();
        bbbVar.L = new File(ds6Var.I);
        bbbVar.Q = ds6Var.J;
        bbbVar.R = ds6Var.K;
        if (!ds6Var.d() && ds6Var.b) {
            z = true;
        } else {
            z = false;
        }
        bbbVar.K = z;
        bbbVar.N = ds6Var.c;
        long j = ds6Var.E * 1000;
        bbbVar.h0 = j;
        bbbVar.Z = 0.0f;
        bbbVar.a0 = Math.min(1.0f, 59000.0f / ((float) j));
        if (bbbVar.K && bbbVar.N == null) {
            bbbVar.N = "vthumb://" + ds6Var.C;
        }
        bbbVar.A0 = ds6Var.T;
        bbbVar.B0 = ds6Var.U;
        bbbVar.h(bbbVar.L.getAbsolutePath());
        int i2 = ds6Var.F;
        if (i2 > 0 && (i = ds6Var.G) > 0) {
            bbbVar.k0 = i2;
            bbbVar.l0 = i;
        }
        bbbVar.z();
        return bbbVar;
    }

    public static bbb m(File file, int i) {
        bbb bbbVar = new bbb();
        bbbVar.L = file;
        bbbVar.M = true;
        bbbVar.Q = i;
        bbbVar.R = 0;
        bbbVar.K = false;
        if (file != null) {
            bbbVar.h(file.getAbsolutePath());
        }
        bbbVar.z();
        return bbbVar;
    }

    public static bbb n(File file, e0d e0dVar) {
        bbb bbbVar = new bbb();
        bbbVar.g = true;
        bbbVar.f = e0dVar.id;
        bbbVar.L = file;
        bbbVar.M = false;
        bbbVar.k0 = 720;
        bbbVar.l0 = 1280;
        mfc mfcVar = e0dVar.media;
        boolean z = mfcVar instanceof fgc;
        int i = bbbVar.a;
        if (z) {
            bbbVar.K = false;
            if (file != null) {
                bbbVar.h(file.getAbsolutePath());
            }
        } else if (mfcVar instanceof rfc) {
            bbbVar.K = true;
            TLRPC.Document document = mfcVar.document;
            if (document != null && document.attributes != null) {
                int i2 = 0;
                while (true) {
                    if (i2 >= e0dVar.media.document.attributes.size()) {
                        break;
                    }
                    jvb jvbVar = e0dVar.media.document.attributes.get(i2);
                    if (jvbVar instanceof qvb) {
                        bbbVar.k0 = jvbVar.w;
                        bbbVar.l0 = jvbVar.h;
                        bbbVar.i = jvbVar.duration;
                        break;
                    }
                    i2++;
                }
            }
            TLRPC.Document document2 = e0dVar.media.document;
            if (document2 != null) {
                String str = e0dVar.firstFramePath;
                if (str != null) {
                    bbbVar.N = str;
                } else if (document2.thumbs != null) {
                    int i3 = 0;
                    while (true) {
                        if (i3 >= e0dVar.media.document.thumbs.size()) {
                            break;
                        }
                        TLRPC.PhotoSize photoSize = e0dVar.media.document.thumbs.get(i3);
                        if (photoSize instanceof TLRPC.TL_photoStrippedSize) {
                            bbbVar.O = sq5.B(null, photoSize.bytes);
                            break;
                        }
                        le4.I(i);
                        File M = le4.M(photoSize, null, true, true);
                        if (M != null && M.exists()) {
                            bbbVar.N = M.getAbsolutePath();
                            break;
                        }
                        i3++;
                    }
                }
            }
        }
        ArrayList arrayList = bbbVar.F0;
        arrayList.clear();
        ArrayList<ypc> arrayList2 = e0dVar.privacy;
        gg7 w1 = gg7.w1(i);
        ArrayList arrayList3 = new ArrayList();
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            ypc ypcVar = arrayList2.get(i4);
            if (ypcVar != null) {
                if (ypcVar instanceof zpc) {
                    arrayList3.add(new TLObject());
                } else if (ypcVar instanceof cqc) {
                    arrayList3.add(new TLObject());
                } else if (ypcVar instanceof dqc) {
                    arrayList3.add(new TLObject());
                } else if (ypcVar instanceof kqc) {
                    kqc kqcVar = (kqc) ypcVar;
                    h5c h5cVar = new h5c();
                    for (int i5 = 0; i5 < kqcVar.users.size(); i5++) {
                        Long l = kqcVar.users.get(i5);
                        l.getClass();
                        w7c u1 = w1.u1(w1.b2(l));
                        if (!(u1 instanceof y7c)) {
                            h5cVar.users.add(u1);
                        }
                    }
                    arrayList3.add(h5cVar);
                } else if (ypcVar instanceof fqc) {
                    fqc fqcVar = (fqc) ypcVar;
                    f5c f5cVar = new f5c();
                    for (int i6 = 0; i6 < fqcVar.users.size(); i6++) {
                        Long l2 = fqcVar.users.get(i6);
                        l2.getClass();
                        w7c u12 = w1.u1(w1.b2(l2));
                        if (!(u12 instanceof y7c)) {
                            f5cVar.users.add(u12);
                        }
                    }
                    arrayList3.add(f5cVar);
                }
            }
        }
        arrayList.addAll(arrayList3);
        bbbVar.I0 = e0dVar.expire_date - e0dVar.date;
        try {
            CharSequence m = wx3.m(new SpannableString(e0dVar.caption), ave.i2.getFontMetricsInt(), true, null, 0);
            z77.b(m, e0dVar.entities, true, false, true, false, 0);
            bbbVar.C0 = z77.Q5(m, e0dVar.entities, ave.i2.getFontMetricsInt(), false);
        } catch (Exception unused) {
        }
        bbbVar.z();
        bbbVar.e(e0dVar);
        bbbVar.m = e0dVar.media_areas;
        bbbVar.v0 = gg7.w1(i).n1(e0dVar.dialogId);
        return bbbVar;
    }

    public static bbb o(File file, String str, long j) {
        bbb bbbVar = new bbb();
        bbbVar.c1 = true;
        bbbVar.L = file;
        bbbVar.M = true;
        bbbVar.Q = 0;
        bbbVar.R = 0;
        bbbVar.K = true;
        bbbVar.h0 = j;
        bbbVar.N = str;
        bbbVar.Z = 0.0f;
        bbbVar.a0 = Math.min(1.0f, 59500.0f / ((float) j));
        return bbbVar;
    }

    public static long p(z77 z77Var) {
        Boolean C = C(z77Var);
        if (C == null) {
            return 0L;
        }
        if (C.booleanValue()) {
            return nth.n(z77Var.k.fwd_from.from_id);
        }
        return z77.E0(z77Var.k);
    }

    public static Bitmap q(zab zabVar, int i, int i2, int i3, boolean z) {
        int i4;
        int i5;
        if (i3 != 90 && i3 != 270) {
            i5 = i;
            i4 = i2;
        } else {
            i4 = i;
            i5 = i2;
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        zabVar.i(options);
        boolean z2 = false;
        options.inJustDecodeBounds = false;
        options.inScaled = false;
        Runtime runtime = Runtime.getRuntime();
        long maxMemory = runtime.maxMemory() - (runtime.totalMemory() - runtime.freeMemory());
        int i6 = options.outWidth;
        int i7 = options.outHeight;
        if ((((i6 * i7) << 2) + ((i5 * i4) << 2)) * 1.1d <= maxMemory) {
            z2 = true;
        }
        if (i6 <= i5 && i7 <= i4) {
            return zabVar.i(options);
        }
        if (z && z2 && oia.o() >= 1) {
            Bitmap i8 = zabVar.i(options);
            float max = Math.max(i5 / i8.getWidth(), i4 / i8.getHeight());
            Bitmap createBitmap = Bitmap.createBitmap((int) (i8.getWidth() * max), (int) (i8.getHeight() * max), Bitmap.Config.ARGB_8888);
            Utilities.z(i8, createBitmap);
            return createBitmap;
        }
        options.inScaled = true;
        int i9 = options.outWidth;
        int i10 = options.outHeight;
        if (i5 / i9 > i4 / i10) {
            options.inDensity = i9;
            options.inTargetDensity = i5;
        } else {
            options.inDensity = i10;
            options.inTargetDensity = i4;
        }
        return zabVar.i(options);
    }

    public static boolean u(TLRPC.Document document, String str) {
        long j;
        if (document != null) {
            if (!"video/webm".equals(document.mime_type) && !"video/mp4".equals(document.mime_type)) {
                if (z77.W2(document, true)) {
                    RLottieNative a = RLottieNative.a(str, null, null, null, 0, null);
                    if (a != null) {
                        int i = a.a[0];
                        a.d();
                        j = i;
                    } else {
                        j = 0;
                    }
                    if (j > 1) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    public static File w(int i, String str) {
        TLRPC.TL_videoSize_layer127 tL_videoSize_layer127;
        TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated = new TLRPC.TL_fileLocationToBeDeprecated();
        tL_fileLocationToBeDeprecated.volume_id = -2147483648L;
        tL_fileLocationToBeDeprecated.dc_id = Integer.MIN_VALUE;
        tL_fileLocationToBeDeprecated.local_id = oia.p();
        tL_fileLocationToBeDeprecated.file_reference = new byte[0];
        if (!"mp4".equals(str) && !"webm".equals(str)) {
            ?? tL_photoSize_layer127 = new TLRPC.TL_photoSize_layer127();
            tL_photoSize_layer127.location = tL_fileLocationToBeDeprecated;
            tL_videoSize_layer127 = tL_photoSize_layer127;
        } else {
            TLRPC.TL_videoSize_layer127 tL_videoSize_layer1272 = new TLRPC.TL_videoSize_layer127();
            tL_videoSize_layer1272.location = tL_fileLocationToBeDeprecated;
            tL_videoSize_layer127 = tL_videoSize_layer1272;
        }
        le4.I(i);
        return le4.M(tL_videoSize_layer127, str, true, true);
    }

    public static bbb x(ArrayList arrayList) {
        z77 z77Var;
        int i;
        bbb bbbVar = new bbb();
        bbbVar.u = true;
        bbbVar.v = arrayList;
        bbbVar.i0 = 1080;
        bbbVar.j0 = 1920;
        bbbVar.z0 = p((z77) arrayList.get(0));
        zlf zlfVar = new zlf();
        zlfVar.a = (byte) 6;
        zlfVar.c = 0.5f;
        zlfVar.d = 0.5f;
        ArrayList arrayList2 = new ArrayList();
        bbbVar.T0 = arrayList2;
        arrayList2.add(zlfVar);
        if (arrayList.size() == 1 && (z77Var = (z77) arrayList.get(0)) != null && ((i = z77Var.D) == 8 || i == 3 || i == 5)) {
            fac facVar = z77Var.k;
            if (facVar != null && facVar.attachPath != null) {
                bbbVar.L = new File(z77Var.k.attachPath);
            }
            File file = bbbVar.L;
            if (file == null || !file.exists()) {
                le4.I(bbbVar.a);
                bbbVar.L = le4.P(z77Var.k, false, true);
            }
            File file2 = bbbVar.L;
            if (file2 != null && file2.exists()) {
                bbbVar.K = true;
                bbbVar.M = false;
                long P0 = (long) (z77Var.P0() * 1000.0d);
                bbbVar.h0 = P0;
                bbbVar.Z = 0.0f;
                bbbVar.a0 = Math.min(1.0f, 59500.0f / ((float) P0));
                return bbbVar;
            }
            bbbVar.L = null;
        }
        return bbbVar;
    }

    public final void A() {
        long j;
        if (this.K && !v() && !this.g && !this.n && this.h0 > 69000 && zhf.h(this.a).p()) {
            long j2 = this.h0 - 59000;
            if (j2 > 10000) {
                j = Math.min(59000L, j2) + 59000;
            } else {
                j = 59000;
            }
            long j3 = this.h0 - j;
            if (j3 > 10000) {
                j += Math.min(59000L, j3);
            }
            this.a0 = Math.min(1.0f, ((float) j) / ((float) this.h0));
        }
    }

    public final boolean D() {
        ArrayList arrayList;
        ArrayList arrayList2;
        z77 z77Var;
        fac facVar;
        ArrayList arrayList3 = this.T0;
        if (!this.K && this.y == null && this.o0 == null && ((arrayList = this.v) == null || arrayList.size() != 1 || (z77Var = (z77) this.v.get(0)) == null || (facVar = z77Var.k) == null || !(facVar.action instanceof ldc))) {
            if (arrayList3 != null && !arrayList3.isEmpty()) {
                for (int i = 0; i < arrayList3.size(); i++) {
                    zlf zlfVar = (zlf) arrayList3.get(i);
                    byte b = zlfVar.a;
                    if (b == 0) {
                        if (!u(zlfVar.B, zlfVar.j)) {
                        }
                    } else {
                        if (b == 1 && (arrayList2 = zlfVar.k) != null && !arrayList2.isEmpty()) {
                            for (int i2 = 0; i2 < zlfVar.k.size(); i2++) {
                                ylf ylfVar = (ylf) zlfVar.k.get(i2);
                                if (!u(ylfVar.document, ylfVar.a)) {
                                }
                            }
                            continue;
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public final android.graphics.Bitmap b(float r27, android.graphics.Bitmap r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bbb.b(float, android.graphics.Bitmap):android.graphics.Bitmap");
    }

    public final void c(File file) {
        Bitmap b = b(1.0f, null);
        Bitmap bitmap = this.b1;
        if (bitmap != null) {
            bitmap.recycle();
            this.b1 = null;
        }
        this.b1 = Bitmap.createScaledBitmap(b, 40, 22, true);
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            b.compress(Bitmap.CompressFormat.JPEG, 95, fileOutputStream);
            fileOutputStream.close();
        } catch (Exception e) {
            qe4.g(e, true);
        }
        b.recycle();
    }

    public final void e(e0d e0dVar) {
        if (e0dVar != null && e0dVar.media != null) {
            ?? tLMethod = new TLMethod();
            mfc mfcVar = e0dVar.media;
            TLRPC.Photo photo = mfcVar.photo;
            if (photo != null) {
                if (photo.has_stickers) {
                    ?? tLObject = new TLObject();
                    x4c x4cVar = new x4c((byte) 0);
                    tLObject.id = x4cVar;
                    x4cVar.id = photo.id;
                    x4cVar.access_hash = photo.access_hash;
                    byte[] bArr = photo.file_reference;
                    x4cVar.file_reference = bArr;
                    if (bArr == null) {
                        x4cVar.file_reference = new byte[0];
                    }
                    tLMethod.media = tLObject;
                } else {
                    return;
                }
            } else {
                TLRPC.Document document = mfcVar.document;
                if (document != null && z77.j3(document)) {
                    ?? tLObject2 = new TLObject();
                    d1c d1cVar = new d1c((byte) 0);
                    tLObject2.id = d1cVar;
                    d1cVar.id = document.id;
                    d1cVar.access_hash = document.access_hash;
                    byte[] bArr2 = document.file_reference;
                    d1cVar.file_reference = bArr2;
                    if (bArr2 == null) {
                        d1cVar.file_reference = new byte[0];
                    }
                    tLMethod.media = tLObject2;
                } else {
                    return;
                }
            }
            this.e1 = ConnectionsManager.getInstance(this.a).sendRequest(tLMethod, new gv0(this, e0dVar, (Object) tLMethod, new oka(this, (byte) 10), (byte) 27));
        }
    }

    public final void f() {
        File file = this.P0;
        if (file != null) {
            file.delete();
            this.P0 = null;
        }
        File file2 = this.Y0;
        if (file2 != null) {
            file2.delete();
            this.Y0 = null;
        }
        File file3 = this.W0;
        if (file3 != null) {
            file3.delete();
            this.W0 = null;
        }
        File file4 = this.X0;
        if (file4 != null) {
            file4.delete();
            this.X0 = null;
        }
        File file5 = this.R0;
        if (file5 != null) {
            file5.delete();
            this.R0 = null;
        }
    }

    public final bbb g() {
        bbb bbbVar = new bbb();
        bbbVar.b = this.b;
        bbbVar.c = this.c;
        bbbVar.d = this.d;
        bbbVar.e = this.e;
        bbbVar.f = this.f;
        bbbVar.g = this.g;
        bbbVar.h = this.h;
        bbbVar.i = this.i;
        bbbVar.j = this.j;
        bbbVar.k = this.k;
        bbbVar.l = this.l;
        bbbVar.m = this.m;
        bbbVar.w = this.w;
        bbbVar.x = this.x;
        bbbVar.y = this.y;
        bbbVar.z = this.z;
        bbbVar.A = this.A;
        bbbVar.B = this.B;
        bbbVar.C = this.C;
        bbbVar.D = this.D;
        bbbVar.E = this.E;
        bbbVar.F = this.F;
        bbbVar.G = this.G;
        bbbVar.H = this.H;
        bbbVar.I = this.I;
        bbbVar.J = this.J;
        bbbVar.K = this.K;
        bbbVar.L = this.L;
        bbbVar.M = this.M;
        boolean z = this.M;
        int i = this.a;
        if (z) {
            File w = w(i, k(this.L));
            bbbVar.L = w;
            pm.F(this.L, w);
        }
        bbbVar.N = this.N;
        bbbVar.Y = this.Y;
        bbbVar.Z = this.Z;
        bbbVar.a0 = this.a0;
        bbbVar.h0 = this.h0;
        bbbVar.k0 = this.k0;
        bbbVar.l0 = this.l0;
        bbbVar.i0 = this.i0;
        bbbVar.j0 = this.j0;
        bbbVar.v0 = this.v0;
        bbbVar.R = this.R;
        bbbVar.n0.set(this.n0);
        bbbVar.A0 = this.A0;
        bbbVar.B0 = this.B0;
        bbbVar.C0 = this.C0;
        bbbVar.D0 = this.D0;
        bbbVar.E0 = this.E0;
        ArrayList arrayList = bbbVar.F0;
        arrayList.clear();
        arrayList.addAll(this.F0);
        bbbVar.G0 = this.G0;
        bbbVar.H0 = this.H0;
        bbbVar.I0 = this.I0;
        bbbVar.M0 = this.M0;
        bbbVar.N0 = this.N0;
        bbbVar.w0 = this.w0;
        File file = this.N0;
        if (file != null && file.exists()) {
            File w2 = w(i, k(this.N0));
            bbbVar.N0 = w2;
            pm.F(this.N0, w2);
        }
        bbbVar.O0 = this.O0;
        File file2 = this.O0;
        if (file2 != null && file2.exists()) {
            File w3 = w(i, k(this.O0));
            bbbVar.O0 = w3;
            pm.F(this.O0, w3);
        }
        bbbVar.P0 = this.P0;
        File file3 = this.P0;
        if (file3 != null && file3.exists()) {
            File w4 = w(i, k(this.P0));
            bbbVar.P0 = w4;
            pm.F(this.P0, w4);
        }
        bbbVar.W0 = this.W0;
        File file4 = this.W0;
        if (file4 != null && file4.exists()) {
            File w5 = w(i, k(this.W0));
            bbbVar.W0 = w5;
            pm.F(this.W0, w5);
        }
        bbbVar.Y0 = this.Y0;
        File file5 = this.Y0;
        if (file5 != null && file5.exists()) {
            File w6 = w(i, k(this.Y0));
            bbbVar.Y0 = w6;
            pm.F(this.Y0, w6);
        }
        bbbVar.Q0 = this.Q0;
        File file6 = this.Q0;
        if (file6 != null && file6.exists()) {
            File w7 = w(i, k(this.Q0));
            bbbVar.Q0 = w7;
            pm.F(this.Q0, w7);
        }
        bbbVar.R0 = this.R0;
        File file7 = this.R0;
        if (file7 != null && file7.exists()) {
            File w8 = w(i, k(this.R0));
            bbbVar.R0 = w8;
            pm.F(this.R0, w8);
        }
        bbbVar.S0 = this.S0;
        bbbVar.T0 = new ArrayList();
        if (this.T0 != null) {
            for (int i2 = 0; i2 < this.T0.size(); i2++) {
                bbbVar.T0.add(((zlf) this.T0.get(i2)).a());
            }
        }
        bbbVar.U0 = this.U0;
        bbbVar.V0 = this.V0;
        bbbVar.Z0 = this.Z0;
        File file8 = this.Z0;
        if (file8 != null && file8.exists()) {
            File w9 = w(i, k(this.Z0));
            bbbVar.Z0 = w9;
            pm.F(this.Z0, w9);
        }
        bbbVar.a1 = this.a1;
        bbbVar.b1 = this.b1;
        bbbVar.c1 = this.c1;
        bbbVar.O = this.O;
        bbbVar.n = this.n;
        bbbVar.o = this.o;
        bbbVar.o0 = this.o0;
        bbbVar.s0 = this.s0;
        bbbVar.t0 = this.t0;
        bbbVar.q0 = this.q0;
        bbbVar.p0 = this.p0;
        bbbVar.r0 = this.r0;
        bbbVar.u0 = this.u0;
        bbbVar.b0 = this.b0;
        bbbVar.J0 = this.J0;
        bbbVar.K0 = this.K0;
        bbbVar.L0 = this.L0;
        bbbVar.e0 = this.e0;
        bbbVar.T = this.T;
        bbbVar.S = this.S;
        bbbVar.U = this.U;
        bbbVar.X = this.X;
        bbbVar.P = this.P;
        return bbbVar;
    }

    public final void h(String str) {
        if (str != null) {
            try {
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inJustDecodeBounds = true;
                BitmapFactory.decodeFile(str, options);
                this.k0 = options.outWidth;
                this.l0 = options.outHeight;
            } catch (Exception unused) {
            }
        }
        if (!this.K) {
            if (((int) Math.max(this.k0, (this.l0 / 16.0f) * 9.0f)) <= 900) {
                this.i0 = 720;
                this.j0 = 1280;
                return;
            }
            this.i0 = 1080;
            this.j0 = 1920;
        }
    }

    public final void i(boolean z) {
        if (this.M0 != null) {
            this.M0 = null;
        }
        File file = this.N0;
        if (file != null) {
            file.delete();
            this.N0 = null;
        }
        if (!z) {
            f();
            File file2 = this.Z0;
            if (file2 != null) {
                file2.delete();
                this.Z0 = null;
            }
            File file3 = this.L;
            if (file3 != null) {
                if (this.M && (!this.g || this.j)) {
                    file3.delete();
                }
                this.L = null;
            }
            if (this.N != null) {
                if (this.M) {
                    new File(this.N).delete();
                }
                this.N = null;
            }
            ArrayList arrayList = this.T0;
            if (arrayList != null) {
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    zlf zlfVar = (zlf) obj;
                    if (zlfVar.a == 2 && !TextUtils.isEmpty(zlfVar.t)) {
                        try {
                            new File(zlfVar.t).delete();
                        } catch (Exception e) {
                            qe4.g(e, true);
                        }
                        zlfVar.t = "";
                    }
                }
            }
            File file4 = this.o0;
            if (file4 != null && (!this.g || this.j)) {
                file4.delete();
                this.o0 = null;
            }
            if (this.p0 != null && (!this.g || this.j)) {
                try {
                    new File(this.p0).delete();
                } catch (Exception unused) {
                }
                this.p0 = null;
            }
        }
        this.O = null;
        if (this.T != null) {
            for (int i2 = 0; i2 < this.T.size(); i2++) {
                ((bbb) this.T.get(i2)).i(z);
            }
        }
        if (this.e1 != 0) {
            ConnectionsManager.getInstance(this.a).cancelRequest(this.e1, true);
        }
    }

    public final int r() {
        long j;
        if (this.K && !v() && !this.g) {
            long j2 = this.h0;
            if (j2 > 0 && !this.n) {
                if ((this.a0 - this.Z) * ((float) j2) >= 68999) {
                    return (int) Math.ceil(((float) j) / 59000.0f);
                }
                return 1;
            }
            return 1;
        }
        return 1;
    }

    public final void s(yjf yjfVar) {
        String absolutePath;
        int i;
        String absolutePath2;
        int i2;
        if (!D()) {
            yjfVar.a(null);
            return;
        }
        if (!this.K && ((i2 = this.i0) > 720 || this.j0 > 1280)) {
            float f = 720.0f / i2;
            this.n0.postScale(f, f, 0.0f, 0.0f);
            this.i0 = 720;
            this.j0 = 1280;
        }
        File file = this.L;
        if (file == null) {
            absolutePath = null;
        } else {
            absolutePath = file.getAbsolutePath();
        }
        if (v()) {
            i = this.T.size();
        } else {
            i = 0;
        }
        int[][] iArr = (int[][]) Array.newInstance(Integer.TYPE, Math.max(1, i), 11);
        iArr[0] = new int[11];
        cva cvaVar = new cva((Object) this, absolutePath, (Object) iArr, (Object) yjfVar, (byte) 13);
        if (v()) {
            String[] strArr = new String[this.T.size()];
            for (int i3 = 0; i3 < this.T.size(); i3++) {
                if (((bbb) this.T.get(i3)).L == null) {
                    absolutePath2 = null;
                } else {
                    absolutePath2 = ((bbb) this.T.get(i3)).L.getAbsolutePath();
                }
                strArr[i3] = absolutePath2;
                iArr[i3] = new int[11];
            }
            Utilities.e.b(new w7b(strArr, iArr, cvaVar, (byte) 4));
        } else if (this.L == null) {
            cvaVar.run();
        } else {
            Utilities.e.b(new w7b(absolutePath, iArr, cvaVar, (byte) 5));
        }
    }

    public final boolean t() {
        if (v()) {
            for (int i = 0; i < this.T.size(); i++) {
                if (((bbb) this.T.get(i)).K) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean v() {
        if (this.S != null && this.T != null) {
            return true;
        }
        return false;
    }

    public final void y(Runnable runnable) {
        Bitmap bitmap;
        if (this.K && this.A0 == 0 && this.B0 == 0) {
            if (this.N != null) {
                try {
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    if (this.N.startsWith("vthumb://")) {
                        long parseInt = Integer.parseInt(this.N.substring(9));
                        options.inJustDecodeBounds = true;
                        MediaStore.Video.Thumbnails.getThumbnail(a.b.getContentResolver(), parseInt, 1, options);
                        options.inSampleSize = d(options, 240, 240);
                        options.inJustDecodeBounds = false;
                        options.inPreferredConfig = Bitmap.Config.RGB_565;
                        options.inDither = true;
                        bitmap = MediaStore.Video.Thumbnails.getThumbnail(a.b.getContentResolver(), parseInt, 1, options);
                    } else {
                        options.inJustDecodeBounds = true;
                        BitmapFactory.decodeFile(this.N);
                        options.inSampleSize = d(options, 240, 240);
                        options.inJustDecodeBounds = false;
                        options.inPreferredConfig = Bitmap.Config.RGB_565;
                        options.inDither = true;
                        bitmap = BitmapFactory.decodeFile(this.N);
                    }
                } catch (Exception unused) {
                    bitmap = null;
                }
                if (bitmap != null) {
                    int[] b = luh.b(bitmap, true);
                    this.A0 = b[0];
                    this.B0 = b[1];
                    bitmap.recycle();
                    runnable.run();
                    return;
                }
                return;
            }
            Bitmap bitmap2 = this.O;
            if (bitmap2 != null) {
                int[] b2 = luh.b(bitmap2, true);
                this.A0 = b2[0];
                this.B0 = b2[1];
                runnable.run();
            }
        }
    }

    public final void z() {
        float f;
        Matrix matrix = this.n0;
        matrix.reset();
        int i = this.k0;
        int i2 = this.l0;
        int i3 = this.Q;
        int i4 = this.R;
        float f2 = 1.0f;
        if (i4 == 1) {
            f = -1.0f;
        } else {
            f = 1.0f;
        }
        if (i4 == 2) {
            f2 = -1.0f;
        }
        matrix.postScale(f, f2, i / 2.0f, i2 / 2.0f);
        if (i3 != 0) {
            matrix.postTranslate((-i) / 2.0f, (-i2) / 2.0f);
            matrix.postRotate(i3);
            if (i3 == 90 || i3 == 270) {
                i2 = i;
                i = i2;
            }
            matrix.postTranslate(i / 2.0f, i2 / 2.0f);
        }
        float f3 = i;
        float f4 = this.i0 / f3;
        if (this.J0 != 0) {
            f4 = Math.min(f4, this.j0 / i2);
        } else {
            float f5 = i2;
            if (f5 / f3 > 1.29f) {
                f4 = Math.max(f4, this.j0 / f5);
            }
        }
        matrix.postScale(f4, f4);
        matrix.postTranslate(c50.c(f3, f4, this.i0, 2.0f), c50.c(i2, f4, this.j0, 2.0f));
    }
}
