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
public final class fib {
    public String A;
    public int A0;
    public String B;
    public int B0;
    public long C;
    public CharSequence C0;
    public long D;
    public float E;
    public vjb E0;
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
    public vm2 S;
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
    public dw6 a1;
    public long b;
    public boolean b0;
    public Bitmap b1;
    public boolean c;
    public TLRPC.Document c0;
    public boolean c1;
    public long d;
    public wy6 d0;
    public eib d1;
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
    public tv6 m0;
    public boolean n;
    public boolean o;
    public File o0;
    public SpannableStringBuilder p;
    public String p0;
    public ukc q;
    public long q0;
    public int r;
    public long r0;
    public String s;
    public float s0;
    public TLRPC.MessageMedia t;
    public boolean u;
    public ArrayList v;
    public g8c v0;
    public boolean w;
    public HashSet w0;
    public TLRPC.TL_error x;
    public Drawable x0;
    public String y;
    public y5c z;
    public final int a = t9f.w0;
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
    public boolean y0 = yle.I.o();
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
        if (((i2 * i3) << 3) <= maxMemory && Math.max(i2, i3) <= 4200 && apa.o() > 0) {
            return;
        }
        options.inScaled = true;
        options.inDensity = options.outWidth;
        options.inTargetDensity = i;
    }

    public static Boolean C(dc7 dc7Var) {
        ukc ukcVar;
        if (dc7Var != null) {
            int i = dc7Var.K1;
            TLRPC.Message message = dc7Var.k;
            if (message != null) {
                bxb O0 = mk7.w1(i).O0(Long.valueOf(-gj3.n(message.peer_id)));
                if ((O0 != null && O0.noforwards) || !qe2.V(O0)) {
                    zhc zhcVar = dc7Var.k.fwd_from;
                    if (zhcVar != null && (ukcVar = zhcVar.from_id) != null && (zhcVar.flags & 4) != 0) {
                        long n = gj3.n(ukcVar);
                        bxb O02 = mk7.w1(i).O0(Long.valueOf(-n));
                        if (n < 0 && ((O02 == null || !O02.noforwards) && qe2.V(O02))) {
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

    public static fib a(vm2 vm2Var, ArrayList arrayList) {
        fib fibVar = new fib();
        fibVar.S = vm2Var;
        fibVar.T = arrayList;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            fib fibVar2 = (fib) obj;
            if (fibVar2.K) {
                fibVar.K = true;
                fibVar2.V = 0.0f;
                fibVar2.W = Math.min(1.0f, 59000.0f / ((float) fibVar2.h0));
            }
        }
        if (fibVar.K) {
            fibVar.k0 = 720;
            fibVar.l0 = 1280;
            fibVar.i0 = 720;
            fibVar.j0 = 1280;
        } else {
            fibVar.k0 = 1080;
            fibVar.l0 = 1920;
            fibVar.i0 = 1080;
            fibVar.j0 = 1920;
        }
        fibVar.z();
        return fibVar;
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

    public static fib l(bw6 bw6Var) {
        boolean z;
        int i;
        fib fibVar = new fib();
        fibVar.L = new File(bw6Var.I);
        fibVar.Q = bw6Var.J;
        fibVar.R = bw6Var.K;
        if (!bw6Var.d() && bw6Var.b) {
            z = true;
        } else {
            z = false;
        }
        fibVar.K = z;
        fibVar.N = bw6Var.c;
        long j = bw6Var.E * 1000;
        fibVar.h0 = j;
        fibVar.Z = 0.0f;
        fibVar.a0 = Math.min(1.0f, 59000.0f / ((float) j));
        if (fibVar.K && fibVar.N == null) {
            fibVar.N = "vthumb://" + bw6Var.C;
        }
        fibVar.A0 = bw6Var.T;
        fibVar.B0 = bw6Var.U;
        fibVar.h(fibVar.L.getAbsolutePath());
        int i2 = bw6Var.F;
        if (i2 > 0 && (i = bw6Var.G) > 0) {
            fibVar.k0 = i2;
            fibVar.l0 = i;
        }
        fibVar.z();
        return fibVar;
    }

    public static fib m(File file, int i) {
        fib fibVar = new fib();
        fibVar.L = file;
        fibVar.M = true;
        fibVar.Q = i;
        fibVar.R = 0;
        fibVar.K = false;
        if (file != null) {
            fibVar.h(file.getAbsolutePath());
        }
        fibVar.z();
        return fibVar;
    }

    public static fib n(File file, TL_stories.StoryItem storyItem) {
        fib fibVar = new fib();
        fibVar.g = true;
        fibVar.f = storyItem.id;
        fibVar.L = file;
        fibVar.M = false;
        fibVar.k0 = 720;
        fibVar.l0 = 1280;
        TLRPC.MessageMedia messageMedia = storyItem.media;
        boolean z = messageMedia instanceof TLRPC.TL_messageMediaPhoto;
        int i = fibVar.a;
        if (z) {
            fibVar.K = false;
            if (file != null) {
                fibVar.h(file.getAbsolutePath());
            }
        } else if (messageMedia instanceof TLRPC.TL_messageMediaDocument) {
            fibVar.K = true;
            TLRPC.Document document = messageMedia.document;
            if (document != null && document.attributes != null) {
                int i2 = 0;
                while (true) {
                    if (i2 >= storyItem.media.document.attributes.size()) {
                        break;
                    }
                    u0c u0cVar = storyItem.media.document.attributes.get(i2);
                    if (u0cVar instanceof b1c) {
                        fibVar.k0 = u0cVar.w;
                        fibVar.l0 = u0cVar.h;
                        fibVar.i = u0cVar.duration;
                        break;
                    }
                    i2++;
                }
            }
            TLRPC.Document document2 = storyItem.media.document;
            if (document2 != null) {
                String str = storyItem.firstFramePath;
                if (str != null) {
                    fibVar.N = str;
                } else if (document2.thumbs != null) {
                    int i3 = 0;
                    while (true) {
                        if (i3 >= storyItem.media.document.thumbs.size()) {
                            break;
                        }
                        TLRPC.PhotoSize photoSize = storyItem.media.document.thumbs.get(i3);
                        if (photoSize instanceof TLRPC.TL_photoStrippedSize) {
                            fibVar.O = zt5.B(null, photoSize.bytes);
                            break;
                        }
                        pg4.I(i);
                        File M = pg4.M(photoSize, null, true, true);
                        if (M != null && M.exists()) {
                            fibVar.N = M.getAbsolutePath();
                            break;
                        }
                        i3++;
                    }
                }
            }
        }
        ArrayList arrayList = fibVar.F0;
        arrayList.clear();
        ArrayList<cnc> arrayList2 = storyItem.privacy;
        mk7 w1 = mk7.w1(i);
        ArrayList arrayList3 = new ArrayList();
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            cnc cncVar = arrayList2.get(i4);
            if (cncVar != null) {
                if (cncVar instanceof dnc) {
                    arrayList3.add(new TLObject());
                } else if (cncVar instanceof gnc) {
                    arrayList3.add(new TLObject());
                } else if (cncVar instanceof hnc) {
                    arrayList3.add(new TLObject());
                } else if (cncVar instanceof onc) {
                    onc oncVar = (onc) cncVar;
                    g9c g9cVar = new g9c();
                    for (int i5 = 0; i5 < oncVar.users.size(); i5++) {
                        Long l = oncVar.users.get(i5);
                        l.getClass();
                        sbc u1 = w1.u1(w1.b2(l));
                        if (!(u1 instanceof ubc)) {
                            g9cVar.users.add(u1);
                        }
                    }
                    arrayList3.add(g9cVar);
                } else if (cncVar instanceof jnc) {
                    jnc jncVar = (jnc) cncVar;
                    e9c e9cVar = new e9c();
                    for (int i6 = 0; i6 < jncVar.users.size(); i6++) {
                        Long l2 = jncVar.users.get(i6);
                        l2.getClass();
                        sbc u12 = w1.u1(w1.b2(l2));
                        if (!(u12 instanceof ubc)) {
                            e9cVar.users.add(u12);
                        }
                    }
                    arrayList3.add(e9cVar);
                }
            }
        }
        arrayList.addAll(arrayList3);
        fibVar.I0 = storyItem.expire_date - storyItem.date;
        try {
            CharSequence m = oz3.m(new SpannableString(storyItem.caption), yle.i2.getFontMetricsInt(), true, null, 0);
            dc7.b(m, storyItem.entities, true, false, true, false, 0);
            fibVar.C0 = dc7.Q5(m, storyItem.entities, yle.i2.getFontMetricsInt(), false);
        } catch (Exception unused) {
        }
        fibVar.z();
        fibVar.e(storyItem);
        fibVar.m = storyItem.media_areas;
        fibVar.v0 = mk7.w1(i).n1(storyItem.dialogId);
        return fibVar;
    }

    public static fib o(File file, String str, long j) {
        fib fibVar = new fib();
        fibVar.c1 = true;
        fibVar.L = file;
        fibVar.M = true;
        fibVar.Q = 0;
        fibVar.R = 0;
        fibVar.K = true;
        fibVar.h0 = j;
        fibVar.N = str;
        fibVar.Z = 0.0f;
        fibVar.a0 = Math.min(1.0f, 59500.0f / ((float) j));
        return fibVar;
    }

    public static long p(dc7 dc7Var) {
        Boolean C = C(dc7Var);
        if (C == null) {
            return 0L;
        }
        if (C.booleanValue()) {
            return gj3.n(dc7Var.k.fwd_from.from_id);
        }
        return dc7.E0(dc7Var.k);
    }

    public static Bitmap q(dib dibVar, int i, int i2, int i3, boolean z) {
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
        dibVar.k(options);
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
            return dibVar.k(options);
        }
        if (z && z2 && apa.o() >= 1) {
            Bitmap k = dibVar.k(options);
            float max = Math.max(i5 / k.getWidth(), i4 / k.getHeight());
            Bitmap createBitmap = Bitmap.createBitmap((int) (k.getWidth() * max), (int) (k.getHeight() * max), Bitmap.Config.ARGB_8888);
            Utilities.z(k, createBitmap);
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
        return dibVar.k(options);
    }

    public static boolean u(TLRPC.Document document, String str) {
        long j;
        if (document != null) {
            if (!"video/webm".equals(document.mime_type) && !"video/mp4".equals(document.mime_type)) {
                if (dc7.W2(document, true)) {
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
        tL_fileLocationToBeDeprecated.local_id = apa.p();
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
        pg4.I(i);
        return pg4.M(tL_videoSize_layer127, str, true, true);
    }

    public static fib x(ArrayList arrayList) {
        dc7 dc7Var;
        int i;
        fib fibVar = new fib();
        fibVar.u = true;
        fibVar.v = arrayList;
        fibVar.i0 = 1080;
        fibVar.j0 = 1920;
        fibVar.z0 = p((dc7) arrayList.get(0));
        wdf wdfVar = new wdf();
        wdfVar.a = (byte) 6;
        wdfVar.c = 0.5f;
        wdfVar.d = 0.5f;
        ArrayList arrayList2 = new ArrayList();
        fibVar.T0 = arrayList2;
        arrayList2.add(wdfVar);
        if (arrayList.size() == 1 && (dc7Var = (dc7) arrayList.get(0)) != null && ((i = dc7Var.D) == 8 || i == 3 || i == 5)) {
            TLRPC.Message message = dc7Var.k;
            if (message != null && message.attachPath != null) {
                fibVar.L = new File(dc7Var.k.attachPath);
            }
            File file = fibVar.L;
            if (file == null || !file.exists()) {
                pg4.I(fibVar.a);
                fibVar.L = pg4.P(dc7Var.k, false, true);
            }
            File file2 = fibVar.L;
            if (file2 != null && file2.exists()) {
                fibVar.K = true;
                fibVar.M = false;
                long P0 = (long) (dc7Var.P0() * 1000.0d);
                fibVar.h0 = P0;
                fibVar.Z = 0.0f;
                fibVar.a0 = Math.min(1.0f, 59500.0f / ((float) P0));
                return fibVar;
            }
            fibVar.L = null;
        }
        return fibVar;
    }

    public final void A() {
        long j;
        if (this.K && !v() && !this.g && !this.n && this.h0 > 69000 && t9f.h(this.a).p()) {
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
        dc7 dc7Var;
        TLRPC.Message message;
        ArrayList arrayList3 = this.T0;
        if (!this.K && this.y == null && this.o0 == null && ((arrayList = this.v) == null || arrayList.size() != 1 || (dc7Var = (dc7) this.v.get(0)) == null || (message = dc7Var.k) == null || !(message.action instanceof ygc))) {
            if (arrayList3 != null && !arrayList3.isEmpty()) {
                for (int i = 0; i < arrayList3.size(); i++) {
                    wdf wdfVar = (wdf) arrayList3.get(i);
                    byte b = wdfVar.a;
                    if (b == 0) {
                        if (!u(wdfVar.B, wdfVar.j)) {
                        }
                    } else {
                        if (b == 1 && (arrayList2 = wdfVar.k) != null && !arrayList2.isEmpty()) {
                            for (int i2 = 0; i2 < wdfVar.k.size(); i2++) {
                                vdf vdfVar = (vdf) wdfVar.k.get(i2);
                                if (!u(vdfVar.document, vdfVar.a)) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fib.b(float, android.graphics.Bitmap):android.graphics.Bitmap");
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
            ug4.g(e, true);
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
                    w8c w8cVar = new w8c((byte) 0);
                    tLObject.id = w8cVar;
                    w8cVar.id = photo.id;
                    w8cVar.access_hash = photo.access_hash;
                    byte[] bArr = photo.file_reference;
                    w8cVar.file_reference = bArr;
                    if (bArr == null) {
                        w8cVar.file_reference = new byte[0];
                    }
                    tLMethod.media = tLObject;
                } else {
                    return;
                }
            } else {
                TLRPC.Document document = messageMedia.document;
                if (document != null && dc7.j3(document)) {
                    ?? tLObject2 = new TLObject();
                    z5c z5cVar = new z5c((byte) 0);
                    tLObject2.id = z5cVar;
                    z5cVar.id = document.id;
                    z5cVar.access_hash = document.access_hash;
                    byte[] bArr2 = document.file_reference;
                    z5cVar.file_reference = bArr2;
                    if (bArr2 == null) {
                        z5cVar.file_reference = new byte[0];
                    }
                    tLMethod.media = tLObject2;
                } else {
                    return;
                }
            }
            this.e1 = ConnectionsManager.getInstance(this.a).sendRequest(tLMethod, new rv0(this, storyItem, (Object) tLMethod, new dra(this, (byte) 10), (byte) 27));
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

    public final fib g() {
        fib fibVar = new fib();
        fibVar.b = this.b;
        fibVar.c = this.c;
        fibVar.d = this.d;
        fibVar.e = this.e;
        fibVar.f = this.f;
        fibVar.g = this.g;
        fibVar.h = this.h;
        fibVar.i = this.i;
        fibVar.j = this.j;
        fibVar.k = this.k;
        fibVar.l = this.l;
        fibVar.m = this.m;
        fibVar.w = this.w;
        fibVar.x = this.x;
        fibVar.y = this.y;
        fibVar.z = this.z;
        fibVar.A = this.A;
        fibVar.B = this.B;
        fibVar.C = this.C;
        fibVar.D = this.D;
        fibVar.E = this.E;
        fibVar.F = this.F;
        fibVar.G = this.G;
        fibVar.H = this.H;
        fibVar.I = this.I;
        fibVar.J = this.J;
        fibVar.K = this.K;
        fibVar.L = this.L;
        fibVar.M = this.M;
        boolean z = this.M;
        int i = this.a;
        if (z) {
            File w = w(i, k(this.L));
            fibVar.L = w;
            nm.F(this.L, w);
        }
        fibVar.N = this.N;
        fibVar.Y = this.Y;
        fibVar.Z = this.Z;
        fibVar.a0 = this.a0;
        fibVar.h0 = this.h0;
        fibVar.k0 = this.k0;
        fibVar.l0 = this.l0;
        fibVar.i0 = this.i0;
        fibVar.j0 = this.j0;
        fibVar.v0 = this.v0;
        fibVar.R = this.R;
        fibVar.n0.set(this.n0);
        fibVar.A0 = this.A0;
        fibVar.B0 = this.B0;
        fibVar.C0 = this.C0;
        fibVar.D0 = this.D0;
        fibVar.E0 = this.E0;
        ArrayList arrayList = fibVar.F0;
        arrayList.clear();
        arrayList.addAll(this.F0);
        fibVar.G0 = this.G0;
        fibVar.H0 = this.H0;
        fibVar.I0 = this.I0;
        fibVar.M0 = this.M0;
        fibVar.N0 = this.N0;
        fibVar.w0 = this.w0;
        File file = this.N0;
        if (file != null && file.exists()) {
            File w2 = w(i, k(this.N0));
            fibVar.N0 = w2;
            nm.F(this.N0, w2);
        }
        fibVar.O0 = this.O0;
        File file2 = this.O0;
        if (file2 != null && file2.exists()) {
            File w3 = w(i, k(this.O0));
            fibVar.O0 = w3;
            nm.F(this.O0, w3);
        }
        fibVar.P0 = this.P0;
        File file3 = this.P0;
        if (file3 != null && file3.exists()) {
            File w4 = w(i, k(this.P0));
            fibVar.P0 = w4;
            nm.F(this.P0, w4);
        }
        fibVar.W0 = this.W0;
        File file4 = this.W0;
        if (file4 != null && file4.exists()) {
            File w5 = w(i, k(this.W0));
            fibVar.W0 = w5;
            nm.F(this.W0, w5);
        }
        fibVar.Y0 = this.Y0;
        File file5 = this.Y0;
        if (file5 != null && file5.exists()) {
            File w6 = w(i, k(this.Y0));
            fibVar.Y0 = w6;
            nm.F(this.Y0, w6);
        }
        fibVar.Q0 = this.Q0;
        File file6 = this.Q0;
        if (file6 != null && file6.exists()) {
            File w7 = w(i, k(this.Q0));
            fibVar.Q0 = w7;
            nm.F(this.Q0, w7);
        }
        fibVar.R0 = this.R0;
        File file7 = this.R0;
        if (file7 != null && file7.exists()) {
            File w8 = w(i, k(this.R0));
            fibVar.R0 = w8;
            nm.F(this.R0, w8);
        }
        fibVar.S0 = this.S0;
        fibVar.T0 = new ArrayList();
        if (this.T0 != null) {
            for (int i2 = 0; i2 < this.T0.size(); i2++) {
                fibVar.T0.add(((wdf) this.T0.get(i2)).a());
            }
        }
        fibVar.U0 = this.U0;
        fibVar.V0 = this.V0;
        fibVar.Z0 = this.Z0;
        File file8 = this.Z0;
        if (file8 != null && file8.exists()) {
            File w9 = w(i, k(this.Z0));
            fibVar.Z0 = w9;
            nm.F(this.Z0, w9);
        }
        fibVar.a1 = this.a1;
        fibVar.b1 = this.b1;
        fibVar.c1 = this.c1;
        fibVar.O = this.O;
        fibVar.n = this.n;
        fibVar.o = this.o;
        fibVar.o0 = this.o0;
        fibVar.s0 = this.s0;
        fibVar.t0 = this.t0;
        fibVar.q0 = this.q0;
        fibVar.p0 = this.p0;
        fibVar.r0 = this.r0;
        fibVar.u0 = this.u0;
        fibVar.b0 = this.b0;
        fibVar.J0 = this.J0;
        fibVar.K0 = this.K0;
        fibVar.L0 = this.L0;
        fibVar.e0 = this.e0;
        fibVar.T = this.T;
        fibVar.S = this.S;
        fibVar.U = this.U;
        fibVar.X = this.X;
        fibVar.P = this.P;
        return fibVar;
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
                    wdf wdfVar = (wdf) obj;
                    if (wdfVar.a == 2 && !TextUtils.isEmpty(wdfVar.t)) {
                        try {
                            new File(wdfVar.t).delete();
                        } catch (Exception e) {
                            ug4.g(e, true);
                        }
                        wdfVar.t = "";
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
                ((fib) this.T.get(i2)).i(z);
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

    public final void s(ubf ubfVar) {
        String absolutePath;
        int i;
        String absolutePath2;
        int i2;
        if (!D()) {
            ubfVar.a(null);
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
        p1b p1bVar = new p1b(this, absolutePath, iArr, ubfVar, (byte) 13);
        if (v()) {
            String[] strArr = new String[this.T.size()];
            for (int i3 = 0; i3 < this.T.size(); i3++) {
                if (((fib) this.T.get(i3)).L == null) {
                    absolutePath2 = null;
                } else {
                    absolutePath2 = ((fib) this.T.get(i3)).L.getAbsolutePath();
                }
                strArr[i3] = absolutePath2;
                iArr[i3] = new int[11];
            }
            Utilities.e.b(new bfb(strArr, iArr, p1bVar, (byte) 4));
        } else if (this.L == null) {
            p1bVar.run();
        } else {
            Utilities.e.b(new bfb(absolutePath, iArr, p1bVar, (byte) 5));
        }
    }

    public final boolean t() {
        if (v()) {
            for (int i = 0; i < this.T.size(); i++) {
                if (((fib) this.T.get(i)).K) {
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
                    int[] b = tlh.b(bitmap, true);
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
                int[] b2 = tlh.b(bitmap2, true);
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
