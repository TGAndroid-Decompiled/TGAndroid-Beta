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
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.Components.RLottieNative;
public final class kgb {
    public String A;
    public int A0;
    public String B;
    public int B0;
    public long C;
    public CharSequence C0;
    public long D;
    public float E;
    public aib E0;
    public long H;
    public boolean H0;
    public long I;
    public long J;
    public long J0;
    public boolean K;
    public File L;
    public TLRPC.InputMedia L0;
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
    public um2 S;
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
    public wu6 a1;
    public long b;
    public boolean b0;
    public Bitmap b1;
    public boolean c;
    public TLRPC.Document c0;
    public boolean c1;
    public long d;
    public bg7 d0;
    public jgb d1;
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
    public nu6 m0;
    public boolean n;
    public boolean o;
    public File o0;
    public SpannableStringBuilder p;
    public String p0;
    public cic q;
    public long q0;
    public int r;
    public long r0;
    public String s;
    public float s0;
    public TLRPC.MessageMedia t;
    public boolean u;
    public ArrayList v;
    public p5c v0;
    public boolean w;
    public HashSet w0;
    public TLRPC.TL_error x;
    public Drawable x0;
    public String y;
    public h3c z;
    public final int a = b6f.w0;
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
    public boolean y0 = aje.I.o();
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
        if (((i2 * i3) << 3) <= maxMemory && Math.max(i2, i3) <= 4200 && fna.o() > 0) {
            return;
        }
        options.inScaled = true;
        options.inDensity = options.outWidth;
        options.inTargetDensity = i;
    }

    public static Boolean C(xa7 xa7Var) {
        cic cicVar;
        if (xa7Var != null) {
            int i = xa7Var.K1;
            TLRPC.Message message = xa7Var.k;
            if (message != null) {
                tub O0 = gj7.w1(i).O0(Long.valueOf(-fj3.n(message.peer_id)));
                if ((O0 != null && O0.noforwards) || !pe2.V(O0)) {
                    hfc hfcVar = xa7Var.k.fwd_from;
                    if (hfcVar != null && (cicVar = hfcVar.from_id) != null && (hfcVar.flags & 4) != 0) {
                        long n = fj3.n(cicVar);
                        tub O02 = gj7.w1(i).O0(Long.valueOf(-n));
                        if (n < 0 && ((O02 == null || !O02.noforwards) && pe2.V(O02))) {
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

    public static kgb a(um2 um2Var, ArrayList arrayList) {
        kgb kgbVar = new kgb();
        kgbVar.S = um2Var;
        kgbVar.T = arrayList;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            kgb kgbVar2 = (kgb) obj;
            if (kgbVar2.K) {
                kgbVar.K = true;
                kgbVar2.V = 0.0f;
                kgbVar2.W = Math.min(1.0f, 59000.0f / ((float) kgbVar2.h0));
            }
        }
        if (kgbVar.K) {
            kgbVar.k0 = 720;
            kgbVar.l0 = 1280;
            kgbVar.i0 = 720;
            kgbVar.j0 = 1280;
        } else {
            kgbVar.k0 = 1080;
            kgbVar.l0 = 1920;
            kgbVar.i0 = 1080;
            kgbVar.j0 = 1920;
        }
        kgbVar.z();
        return kgbVar;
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

    public static kgb l(uu6 uu6Var) {
        boolean z;
        int i;
        kgb kgbVar = new kgb();
        kgbVar.L = new File(uu6Var.I);
        kgbVar.Q = uu6Var.J;
        kgbVar.R = uu6Var.K;
        if (!uu6Var.d() && uu6Var.b) {
            z = true;
        } else {
            z = false;
        }
        kgbVar.K = z;
        kgbVar.N = uu6Var.c;
        long j = uu6Var.E * 1000;
        kgbVar.h0 = j;
        kgbVar.Z = 0.0f;
        kgbVar.a0 = Math.min(1.0f, 59000.0f / ((float) j));
        if (kgbVar.K && kgbVar.N == null) {
            kgbVar.N = "vthumb://" + uu6Var.C;
        }
        kgbVar.A0 = uu6Var.T;
        kgbVar.B0 = uu6Var.U;
        kgbVar.h(kgbVar.L.getAbsolutePath());
        int i2 = uu6Var.F;
        if (i2 > 0 && (i = uu6Var.G) > 0) {
            kgbVar.k0 = i2;
            kgbVar.l0 = i;
        }
        kgbVar.z();
        return kgbVar;
    }

    public static kgb m(File file, int i) {
        kgb kgbVar = new kgb();
        kgbVar.L = file;
        kgbVar.M = true;
        kgbVar.Q = i;
        kgbVar.R = 0;
        kgbVar.K = false;
        if (file != null) {
            kgbVar.h(file.getAbsolutePath());
        }
        kgbVar.z();
        return kgbVar;
    }

    public static kgb n(File file, TL_stories.StoryItem storyItem) {
        kgb kgbVar = new kgb();
        kgbVar.g = true;
        kgbVar.f = storyItem.id;
        kgbVar.L = file;
        kgbVar.M = false;
        kgbVar.k0 = 720;
        kgbVar.l0 = 1280;
        TLRPC.MessageMedia messageMedia = storyItem.media;
        boolean z = messageMedia instanceof TLRPC.TL_messageMediaPhoto;
        int i = kgbVar.a;
        if (z) {
            kgbVar.K = false;
            if (file != null) {
                kgbVar.h(file.getAbsolutePath());
            }
        } else if (messageMedia instanceof TLRPC.TL_messageMediaDocument) {
            kgbVar.K = true;
            TLRPC.Document document = messageMedia.document;
            if (document != null && document.attributes != null) {
                int i2 = 0;
                while (true) {
                    if (i2 >= storyItem.media.document.attributes.size()) {
                        break;
                    }
                    TLRPC.DocumentAttribute documentAttribute = storyItem.media.document.attributes.get(i2);
                    if (documentAttribute instanceof TLRPC.TL_documentAttributeVideo) {
                        kgbVar.k0 = documentAttribute.w;
                        kgbVar.l0 = documentAttribute.h;
                        kgbVar.i = documentAttribute.duration;
                        break;
                    }
                    i2++;
                }
            }
            TLRPC.Document document2 = storyItem.media.document;
            if (document2 != null) {
                String str = storyItem.firstFramePath;
                if (str != null) {
                    kgbVar.N = str;
                } else if (document2.thumbs != null) {
                    int i3 = 0;
                    while (true) {
                        if (i3 >= storyItem.media.document.thumbs.size()) {
                            break;
                        }
                        TLRPC.PhotoSize photoSize = storyItem.media.document.thumbs.get(i3);
                        if (photoSize instanceof TLRPC.TL_photoStrippedSize) {
                            kgbVar.O = xt5.B(null, photoSize.bytes);
                            break;
                        }
                        og4.I(i);
                        File M = og4.M(photoSize, null, true, true);
                        if (M != null && M.exists()) {
                            kgbVar.N = M.getAbsolutePath();
                            break;
                        }
                        i3++;
                    }
                }
            }
        }
        ArrayList arrayList = kgbVar.F0;
        arrayList.clear();
        ArrayList<kkc> arrayList2 = storyItem.privacy;
        gj7 w1 = gj7.w1(i);
        ArrayList arrayList3 = new ArrayList();
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            kkc kkcVar = arrayList2.get(i4);
            if (kkcVar != null) {
                if (kkcVar instanceof lkc) {
                    arrayList3.add(new TLObject());
                } else if (kkcVar instanceof okc) {
                    arrayList3.add(new TLObject());
                } else if (kkcVar instanceof pkc) {
                    arrayList3.add(new TLObject());
                } else if (kkcVar instanceof wkc) {
                    wkc wkcVar = (wkc) kkcVar;
                    p6c p6cVar = new p6c();
                    for (int i5 = 0; i5 < wkcVar.users.size(); i5++) {
                        Long l = wkcVar.users.get(i5);
                        l.getClass();
                        b9c u1 = w1.u1(w1.b2(l));
                        if (!(u1 instanceof d9c)) {
                            p6cVar.users.add(u1);
                        }
                    }
                    arrayList3.add(p6cVar);
                } else if (kkcVar instanceof rkc) {
                    rkc rkcVar = (rkc) kkcVar;
                    n6c n6cVar = new n6c();
                    for (int i6 = 0; i6 < rkcVar.users.size(); i6++) {
                        Long l2 = rkcVar.users.get(i6);
                        l2.getClass();
                        b9c u12 = w1.u1(w1.b2(l2));
                        if (!(u12 instanceof d9c)) {
                            n6cVar.users.add(u12);
                        }
                    }
                    arrayList3.add(n6cVar);
                }
            }
        }
        arrayList.addAll(arrayList3);
        kgbVar.I0 = storyItem.expire_date - storyItem.date;
        try {
            CharSequence m = nz3.m(new SpannableString(storyItem.caption), aje.i2.getFontMetricsInt(), true, null, 0);
            xa7.b(m, storyItem.entities, true, false, true, false, 0);
            kgbVar.C0 = xa7.P5(m, storyItem.entities, aje.i2.getFontMetricsInt(), false);
        } catch (Exception unused) {
        }
        kgbVar.z();
        kgbVar.e(storyItem);
        kgbVar.m = storyItem.media_areas;
        kgbVar.v0 = gj7.w1(i).n1(storyItem.dialogId);
        return kgbVar;
    }

    public static kgb o(File file, String str, long j) {
        kgb kgbVar = new kgb();
        kgbVar.c1 = true;
        kgbVar.L = file;
        kgbVar.M = true;
        kgbVar.Q = 0;
        kgbVar.R = 0;
        kgbVar.K = true;
        kgbVar.h0 = j;
        kgbVar.N = str;
        kgbVar.Z = 0.0f;
        kgbVar.a0 = Math.min(1.0f, 59500.0f / ((float) j));
        return kgbVar;
    }

    public static long p(xa7 xa7Var) {
        Boolean C = C(xa7Var);
        if (C == null) {
            return 0L;
        }
        if (C.booleanValue()) {
            return fj3.n(xa7Var.k.fwd_from.from_id);
        }
        return xa7.E0(xa7Var.k);
    }

    public static Bitmap q(igb igbVar, int i, int i2, int i3, boolean z) {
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
        igbVar.g(options);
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
            return igbVar.g(options);
        }
        if (z && z2 && fna.o() >= 1) {
            Bitmap g = igbVar.g(options);
            float max = Math.max(i5 / g.getWidth(), i4 / g.getHeight());
            Bitmap createBitmap = Bitmap.createBitmap((int) (g.getWidth() * max), (int) (g.getHeight() * max), Bitmap.Config.ARGB_8888);
            Utilities.z(g, createBitmap);
            return createBitmap;
        }
        options.inScaled = true;
        int i8 = options.outWidth;
        int i9 = options.outHeight;
        if (i5 / i8 > i4 / i9) {
            options.inDensity = i8;
            options.inTargetDensity = i5;
        } else {
            options.inDensity = i9;
            options.inTargetDensity = i4;
        }
        return igbVar.g(options);
    }

    public static boolean u(TLRPC.Document document, String str) {
        long j;
        if (document != null) {
            if (!"video/webm".equals(document.mime_type) && !"video/mp4".equals(document.mime_type)) {
                if (xa7.V2(document, true)) {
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
        tL_fileLocationToBeDeprecated.local_id = fna.p();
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
        og4.I(i);
        return og4.M(tL_videoSize_layer127, str, true, true);
    }

    public static kgb x(ArrayList arrayList) {
        xa7 xa7Var;
        int i;
        kgb kgbVar = new kgb();
        kgbVar.u = true;
        kgbVar.v = arrayList;
        kgbVar.i0 = 1080;
        kgbVar.j0 = 1920;
        kgbVar.z0 = p((xa7) arrayList.get(0));
        baf bafVar = new baf();
        bafVar.a = (byte) 6;
        bafVar.c = 0.5f;
        bafVar.d = 0.5f;
        ArrayList arrayList2 = new ArrayList();
        kgbVar.T0 = arrayList2;
        arrayList2.add(bafVar);
        if (arrayList.size() == 1 && (xa7Var = (xa7) arrayList.get(0)) != null && ((i = xa7Var.D) == 8 || i == 3 || i == 5)) {
            TLRPC.Message message = xa7Var.k;
            if (message != null && message.attachPath != null) {
                kgbVar.L = new File(xa7Var.k.attachPath);
            }
            File file = kgbVar.L;
            if (file == null || !file.exists()) {
                og4.I(kgbVar.a);
                kgbVar.L = og4.P(xa7Var.k, false, true);
            }
            File file2 = kgbVar.L;
            if (file2 != null && file2.exists()) {
                kgbVar.K = true;
                kgbVar.M = false;
                long P0 = (long) (xa7Var.P0() * 1000.0d);
                kgbVar.h0 = P0;
                kgbVar.Z = 0.0f;
                kgbVar.a0 = Math.min(1.0f, 59500.0f / ((float) P0));
                return kgbVar;
            }
            kgbVar.L = null;
        }
        return kgbVar;
    }

    public final void A() {
        long j;
        if (this.K && !v() && !this.g && !this.n && this.h0 > 69000 && b6f.h(this.a).p()) {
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
        xa7 xa7Var;
        TLRPC.Message message;
        ArrayList arrayList3 = this.T0;
        if (!this.K && this.y == null && this.o0 == null && ((arrayList = this.v) == null || arrayList.size() != 1 || (xa7Var = (xa7) this.v.get(0)) == null || (message = xa7Var.k) == null || !(message.action instanceof gec))) {
            if (arrayList3 != null && !arrayList3.isEmpty()) {
                for (int i = 0; i < arrayList3.size(); i++) {
                    baf bafVar = (baf) arrayList3.get(i);
                    byte b = bafVar.a;
                    if (b == 0) {
                        if (!u(bafVar.B, bafVar.j)) {
                        }
                    } else {
                        if (b == 1 && (arrayList2 = bafVar.k) != null && !arrayList2.isEmpty()) {
                            for (int i2 = 0; i2 < bafVar.k.size(); i2++) {
                                aaf aafVar = (aaf) bafVar.k.get(i2);
                                if (!u(aafVar.document, aafVar.a)) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kgb.b(float, android.graphics.Bitmap):android.graphics.Bitmap");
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
            tg4.g(e, true);
        }
        b.recycle();
    }

    public final void e(TL_stories.StoryItem storyItem) {
        if (storyItem != null && storyItem.media != null) {
            ?? tLMethod = new TLMethod();
            TLRPC.MessageMedia messageMedia = storyItem.media;
            TLRPC.Photo photo = messageMedia.photo;
            if (photo != null) {
                if (photo.has_stickers) {
                    ?? tLObject = new TLObject();
                    f6c f6cVar = new f6c((byte) 0);
                    tLObject.id = f6cVar;
                    f6cVar.id = photo.id;
                    f6cVar.access_hash = photo.access_hash;
                    byte[] bArr = photo.file_reference;
                    f6cVar.file_reference = bArr;
                    if (bArr == null) {
                        f6cVar.file_reference = new byte[0];
                    }
                    tLMethod.media = tLObject;
                } else {
                    return;
                }
            } else {
                TLRPC.Document document = messageMedia.document;
                if (document != null && xa7.i3(document)) {
                    ?? tLObject2 = new TLObject();
                    i3c i3cVar = new i3c((byte) 0);
                    tLObject2.id = i3cVar;
                    i3cVar.id = document.id;
                    i3cVar.access_hash = document.access_hash;
                    byte[] bArr2 = document.file_reference;
                    i3cVar.file_reference = bArr2;
                    if (bArr2 == null) {
                        i3cVar.file_reference = new byte[0];
                    }
                    tLMethod.media = tLObject2;
                } else {
                    return;
                }
            }
            this.e1 = ConnectionsManager.getInstance(this.a).sendRequest(tLMethod, new rv0(this, storyItem, (Object) tLMethod, new kpa(this, (byte) 10), (byte) 27));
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

    public final kgb g() {
        kgb kgbVar = new kgb();
        kgbVar.b = this.b;
        kgbVar.c = this.c;
        kgbVar.d = this.d;
        kgbVar.e = this.e;
        kgbVar.f = this.f;
        kgbVar.g = this.g;
        kgbVar.h = this.h;
        kgbVar.i = this.i;
        kgbVar.j = this.j;
        kgbVar.k = this.k;
        kgbVar.l = this.l;
        kgbVar.m = this.m;
        kgbVar.w = this.w;
        kgbVar.x = this.x;
        kgbVar.y = this.y;
        kgbVar.z = this.z;
        kgbVar.A = this.A;
        kgbVar.B = this.B;
        kgbVar.C = this.C;
        kgbVar.D = this.D;
        kgbVar.E = this.E;
        kgbVar.F = this.F;
        kgbVar.G = this.G;
        kgbVar.H = this.H;
        kgbVar.I = this.I;
        kgbVar.J = this.J;
        kgbVar.K = this.K;
        kgbVar.L = this.L;
        kgbVar.M = this.M;
        boolean z = this.M;
        int i = this.a;
        if (z) {
            File w = w(i, k(this.L));
            kgbVar.L = w;
            nm.F(this.L, w);
        }
        kgbVar.N = this.N;
        kgbVar.Y = this.Y;
        kgbVar.Z = this.Z;
        kgbVar.a0 = this.a0;
        kgbVar.h0 = this.h0;
        kgbVar.k0 = this.k0;
        kgbVar.l0 = this.l0;
        kgbVar.i0 = this.i0;
        kgbVar.j0 = this.j0;
        kgbVar.v0 = this.v0;
        kgbVar.R = this.R;
        kgbVar.n0.set(this.n0);
        kgbVar.A0 = this.A0;
        kgbVar.B0 = this.B0;
        kgbVar.C0 = this.C0;
        kgbVar.D0 = this.D0;
        kgbVar.E0 = this.E0;
        ArrayList arrayList = kgbVar.F0;
        arrayList.clear();
        arrayList.addAll(this.F0);
        kgbVar.G0 = this.G0;
        kgbVar.H0 = this.H0;
        kgbVar.I0 = this.I0;
        kgbVar.M0 = this.M0;
        kgbVar.N0 = this.N0;
        kgbVar.w0 = this.w0;
        File file = this.N0;
        if (file != null && file.exists()) {
            File w2 = w(i, k(this.N0));
            kgbVar.N0 = w2;
            nm.F(this.N0, w2);
        }
        kgbVar.O0 = this.O0;
        File file2 = this.O0;
        if (file2 != null && file2.exists()) {
            File w3 = w(i, k(this.O0));
            kgbVar.O0 = w3;
            nm.F(this.O0, w3);
        }
        kgbVar.P0 = this.P0;
        File file3 = this.P0;
        if (file3 != null && file3.exists()) {
            File w4 = w(i, k(this.P0));
            kgbVar.P0 = w4;
            nm.F(this.P0, w4);
        }
        kgbVar.W0 = this.W0;
        File file4 = this.W0;
        if (file4 != null && file4.exists()) {
            File w5 = w(i, k(this.W0));
            kgbVar.W0 = w5;
            nm.F(this.W0, w5);
        }
        kgbVar.Y0 = this.Y0;
        File file5 = this.Y0;
        if (file5 != null && file5.exists()) {
            File w6 = w(i, k(this.Y0));
            kgbVar.Y0 = w6;
            nm.F(this.Y0, w6);
        }
        kgbVar.Q0 = this.Q0;
        File file6 = this.Q0;
        if (file6 != null && file6.exists()) {
            File w7 = w(i, k(this.Q0));
            kgbVar.Q0 = w7;
            nm.F(this.Q0, w7);
        }
        kgbVar.R0 = this.R0;
        File file7 = this.R0;
        if (file7 != null && file7.exists()) {
            File w8 = w(i, k(this.R0));
            kgbVar.R0 = w8;
            nm.F(this.R0, w8);
        }
        kgbVar.S0 = this.S0;
        kgbVar.T0 = new ArrayList();
        if (this.T0 != null) {
            for (int i2 = 0; i2 < this.T0.size(); i2++) {
                kgbVar.T0.add(((baf) this.T0.get(i2)).a());
            }
        }
        kgbVar.U0 = this.U0;
        kgbVar.V0 = this.V0;
        kgbVar.Z0 = this.Z0;
        File file8 = this.Z0;
        if (file8 != null && file8.exists()) {
            File w9 = w(i, k(this.Z0));
            kgbVar.Z0 = w9;
            nm.F(this.Z0, w9);
        }
        kgbVar.a1 = this.a1;
        kgbVar.b1 = this.b1;
        kgbVar.c1 = this.c1;
        kgbVar.O = this.O;
        kgbVar.n = this.n;
        kgbVar.o = this.o;
        kgbVar.o0 = this.o0;
        kgbVar.s0 = this.s0;
        kgbVar.t0 = this.t0;
        kgbVar.q0 = this.q0;
        kgbVar.p0 = this.p0;
        kgbVar.r0 = this.r0;
        kgbVar.u0 = this.u0;
        kgbVar.b0 = this.b0;
        kgbVar.J0 = this.J0;
        kgbVar.K0 = this.K0;
        kgbVar.L0 = this.L0;
        kgbVar.e0 = this.e0;
        kgbVar.T = this.T;
        kgbVar.S = this.S;
        kgbVar.U = this.U;
        kgbVar.X = this.X;
        kgbVar.P = this.P;
        return kgbVar;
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
                    baf bafVar = (baf) obj;
                    if (bafVar.a == 2 && !TextUtils.isEmpty(bafVar.t)) {
                        try {
                            new File(bafVar.t).delete();
                        } catch (Exception e) {
                            tg4.g(e, true);
                        }
                        bafVar.t = "";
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
                ((kgb) this.T.get(i2)).i(z);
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

    public final void s(d8f d8fVar) {
        String absolutePath;
        int i;
        String absolutePath2;
        int i2;
        if (!D()) {
            d8fVar.a(null);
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
        k0b k0bVar = new k0b(this, absolutePath, iArr, d8fVar, (byte) 12);
        if (v()) {
            String[] strArr = new String[this.T.size()];
            for (int i3 = 0; i3 < this.T.size(); i3++) {
                if (((kgb) this.T.get(i3)).L == null) {
                    absolutePath2 = null;
                } else {
                    absolutePath2 = ((kgb) this.T.get(i3)).L.getAbsolutePath();
                }
                strArr[i3] = absolutePath2;
                iArr[i3] = new int[11];
            }
            Utilities.e.b(new pdb(strArr, iArr, k0bVar, (byte) 2));
        } else if (this.L == null) {
            k0bVar.run();
        } else {
            Utilities.e.b(new pdb(absolutePath, iArr, k0bVar, (byte) 3));
        }
    }

    public final boolean t() {
        if (v()) {
            for (int i = 0; i < this.T.size(); i++) {
                if (((kgb) this.T.get(i)).K) {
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
                    int[] b = aih.b(bitmap, true);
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
                int[] b2 = aih.b(bitmap2, true);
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
        matrix.postTranslate(h50.c(f3, f4, this.i0, 2.0f), h50.c(i2, f4, this.j0, 2.0f));
    }
}
