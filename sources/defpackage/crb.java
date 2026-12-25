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
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tlgen.TLMethod_messages_getAttachedStickers;
import org.telegram.ui.Components.RLottieNative;
public final class crb {
    public String A;
    public int A0;
    public String B;
    public int B0;
    public long C;
    public CharSequence C0;
    public long D;
    public float E;
    public wsb E0;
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
    public pp2 S;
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
    public n17 a1;
    public long b;
    public boolean b0;
    public Bitmap b1;
    public boolean c;
    public TLRPC.Document c0;
    public boolean c1;
    public long d;
    public z08 d0;
    public brb d1;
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
    public d17 m0;
    public boolean n;
    public boolean o;
    public File o0;
    public SpannableStringBuilder p;
    public String p0;
    public TLRPC.Peer q;
    public long q0;
    public int r;
    public long r0;
    public String s;
    public float s0;
    public TLRPC.MessageMedia t;
    public boolean u;
    public ArrayList v;
    public TLRPC.InputPeer v0;
    public boolean w;
    public HashSet w0;
    public TLRPC.TL_error x;
    public Drawable x0;
    public String y;
    public TLRPC.InputDocument z;
    public final int a = yuc.w0;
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
    public boolean y0 = d7c.I.o();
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
        if (((i2 * i3) << 3) <= maxMemory && Math.max(i2, i3) <= 4200 && xwa.o() > 0) {
            return;
        }
        options.inScaled = true;
        options.inDensity = options.outWidth;
        options.inTargetDensity = i;
    }

    public static Boolean C(qh7 qh7Var) {
        TLRPC.Peer peer;
        if (qh7Var != null) {
            int i = qh7Var.K1;
            TLRPC.Message message = qh7Var.k;
            if (message != null) {
                TLRPC.Chat O0 = cq7.w1(i).O0(Long.valueOf(-im3.n(message.peer_id)));
                if ((O0 != null && O0.noforwards) || !fh2.V(O0)) {
                    TLRPC.MessageFwdHeader messageFwdHeader = qh7Var.k.fwd_from;
                    if (messageFwdHeader != null && (peer = messageFwdHeader.from_id) != null && (messageFwdHeader.flags & 4) != 0) {
                        long n = im3.n(peer);
                        TLRPC.Chat O02 = cq7.w1(i).O0(Long.valueOf(-n));
                        if (n < 0 && ((O02 == null || !O02.noforwards) && fh2.V(O02))) {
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

    public static crb a(pp2 pp2Var, ArrayList arrayList) {
        crb crbVar = new crb();
        crbVar.S = pp2Var;
        crbVar.T = arrayList;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            crb crbVar2 = (crb) obj;
            if (crbVar2.K) {
                crbVar.K = true;
                crbVar2.V = 0.0f;
                crbVar2.W = Math.min(1.0f, 59000.0f / ((float) crbVar2.h0));
            }
        }
        if (crbVar.K) {
            crbVar.k0 = 720;
            crbVar.l0 = 1280;
            crbVar.i0 = 720;
            crbVar.j0 = 1280;
        } else {
            crbVar.k0 = 1080;
            crbVar.l0 = 1920;
            crbVar.i0 = 1080;
            crbVar.j0 = 1920;
        }
        crbVar.z();
        return crbVar;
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

    public static crb l(l17 l17Var) {
        boolean z;
        int i;
        crb crbVar = new crb();
        crbVar.L = new File(l17Var.I);
        crbVar.Q = l17Var.J;
        crbVar.R = l17Var.K;
        if (!l17Var.d() && l17Var.b) {
            z = true;
        } else {
            z = false;
        }
        crbVar.K = z;
        crbVar.N = l17Var.c;
        long j = l17Var.E * 1000;
        crbVar.h0 = j;
        crbVar.Z = 0.0f;
        crbVar.a0 = Math.min(1.0f, 59000.0f / ((float) j));
        if (crbVar.K && crbVar.N == null) {
            crbVar.N = "vthumb://" + l17Var.C;
        }
        crbVar.A0 = l17Var.T;
        crbVar.B0 = l17Var.U;
        crbVar.h(crbVar.L.getAbsolutePath());
        int i2 = l17Var.F;
        if (i2 > 0 && (i = l17Var.G) > 0) {
            crbVar.k0 = i2;
            crbVar.l0 = i;
        }
        crbVar.z();
        return crbVar;
    }

    public static crb m(File file, int i) {
        crb crbVar = new crb();
        crbVar.L = file;
        crbVar.M = true;
        crbVar.Q = i;
        crbVar.R = 0;
        crbVar.K = false;
        if (file != null) {
            crbVar.h(file.getAbsolutePath());
        }
        crbVar.z();
        return crbVar;
    }

    public static crb n(File file, TL_stories.StoryItem storyItem) {
        crb crbVar = new crb();
        crbVar.g = true;
        crbVar.f = storyItem.id;
        crbVar.L = file;
        crbVar.M = false;
        crbVar.k0 = 720;
        crbVar.l0 = 1280;
        TLRPC.MessageMedia messageMedia = storyItem.media;
        boolean z = messageMedia instanceof TLRPC.TL_messageMediaPhoto;
        int i = crbVar.a;
        if (z) {
            crbVar.K = false;
            if (file != null) {
                crbVar.h(file.getAbsolutePath());
            }
        } else if (messageMedia instanceof TLRPC.TL_messageMediaDocument) {
            crbVar.K = true;
            TLRPC.Document document = messageMedia.document;
            if (document != null && document.attributes != null) {
                int i2 = 0;
                while (true) {
                    if (i2 >= storyItem.media.document.attributes.size()) {
                        break;
                    }
                    TLRPC.DocumentAttribute documentAttribute = storyItem.media.document.attributes.get(i2);
                    if (documentAttribute instanceof TLRPC.TL_documentAttributeVideo) {
                        crbVar.k0 = documentAttribute.w;
                        crbVar.l0 = documentAttribute.h;
                        crbVar.i = documentAttribute.duration;
                        break;
                    }
                    i2++;
                }
            }
            TLRPC.Document document2 = storyItem.media.document;
            if (document2 != null) {
                String str = storyItem.firstFramePath;
                if (str != null) {
                    crbVar.N = str;
                } else if (document2.thumbs != null) {
                    int i3 = 0;
                    while (true) {
                        if (i3 >= storyItem.media.document.thumbs.size()) {
                            break;
                        }
                        TLRPC.PhotoSize photoSize = storyItem.media.document.thumbs.get(i3);
                        if (photoSize instanceof TLRPC.TL_photoStrippedSize) {
                            crbVar.O = sz5.B(null, photoSize.bytes);
                            break;
                        }
                        mk4.I(i);
                        File M = mk4.M(photoSize, null, true, true);
                        if (M != null && M.exists()) {
                            crbVar.N = M.getAbsolutePath();
                            break;
                        }
                        i3++;
                    }
                }
            }
        }
        ArrayList arrayList = crbVar.F0;
        arrayList.clear();
        ArrayList<TLRPC.PrivacyRule> arrayList2 = storyItem.privacy;
        cq7 w1 = cq7.w1(i);
        ArrayList arrayList3 = new ArrayList();
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            TLRPC.PrivacyRule privacyRule = arrayList2.get(i4);
            if (privacyRule != null) {
                if (privacyRule instanceof TLRPC.TL_privacyValueAllowAll) {
                    arrayList3.add(new TLRPC.TL_inputPrivacyValueAllowAll());
                } else if (privacyRule instanceof TLRPC.TL_privacyValueAllowCloseFriends) {
                    arrayList3.add(new TLRPC.TL_inputPrivacyValueAllowCloseFriends());
                } else if (privacyRule instanceof TLRPC.TL_privacyValueAllowContacts) {
                    arrayList3.add(new TLRPC.TL_inputPrivacyValueAllowContacts());
                } else if (privacyRule instanceof TLRPC.TL_privacyValueDisallowUsers) {
                    TLRPC.TL_privacyValueDisallowUsers tL_privacyValueDisallowUsers = (TLRPC.TL_privacyValueDisallowUsers) privacyRule;
                    TLRPC.TL_inputPrivacyValueDisallowUsers tL_inputPrivacyValueDisallowUsers = new TLRPC.TL_inputPrivacyValueDisallowUsers();
                    for (int i5 = 0; i5 < tL_privacyValueDisallowUsers.users.size(); i5++) {
                        Long l = tL_privacyValueDisallowUsers.users.get(i5);
                        l.getClass();
                        TLRPC.InputUser u1 = w1.u1(w1.b2(l));
                        if (!(u1 instanceof TLRPC.TL_inputUserEmpty)) {
                            tL_inputPrivacyValueDisallowUsers.users.add(u1);
                        }
                    }
                    arrayList3.add(tL_inputPrivacyValueDisallowUsers);
                } else if (privacyRule instanceof TLRPC.TL_privacyValueAllowUsers) {
                    TLRPC.TL_privacyValueAllowUsers tL_privacyValueAllowUsers = (TLRPC.TL_privacyValueAllowUsers) privacyRule;
                    TLRPC.TL_inputPrivacyValueAllowUsers tL_inputPrivacyValueAllowUsers = new TLRPC.TL_inputPrivacyValueAllowUsers();
                    for (int i6 = 0; i6 < tL_privacyValueAllowUsers.users.size(); i6++) {
                        Long l2 = tL_privacyValueAllowUsers.users.get(i6);
                        l2.getClass();
                        TLRPC.InputUser u12 = w1.u1(w1.b2(l2));
                        if (!(u12 instanceof TLRPC.TL_inputUserEmpty)) {
                            tL_inputPrivacyValueAllowUsers.users.add(u12);
                        }
                    }
                    arrayList3.add(tL_inputPrivacyValueAllowUsers);
                }
            }
        }
        arrayList.addAll(arrayList3);
        crbVar.I0 = storyItem.expire_date - storyItem.date;
        try {
            CharSequence m = s24.m(new SpannableString(storyItem.caption), d7c.i2.getFontMetricsInt(), true, null, 0);
            qh7.b(m, storyItem.entities, true, false, true, false, 0);
            crbVar.C0 = qh7.O5(m, storyItem.entities, d7c.i2.getFontMetricsInt(), false);
        } catch (Exception unused) {
        }
        crbVar.z();
        crbVar.e(storyItem);
        crbVar.m = storyItem.media_areas;
        crbVar.v0 = cq7.w1(i).n1(storyItem.dialogId);
        return crbVar;
    }

    public static crb o(File file, String str, long j) {
        crb crbVar = new crb();
        crbVar.c1 = true;
        crbVar.L = file;
        crbVar.M = true;
        crbVar.Q = 0;
        crbVar.R = 0;
        crbVar.K = true;
        crbVar.h0 = j;
        crbVar.N = str;
        crbVar.Z = 0.0f;
        crbVar.a0 = Math.min(1.0f, 59500.0f / ((float) j));
        return crbVar;
    }

    public static long p(qh7 qh7Var) {
        Boolean C = C(qh7Var);
        if (C == null) {
            return 0L;
        }
        if (C.booleanValue()) {
            return im3.n(qh7Var.k.fwd_from.from_id);
        }
        return qh7.E0(qh7Var.k);
    }

    public static Bitmap q(arb arbVar, int i, int i2, int i3, boolean z) {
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
        arbVar.i(options);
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
            return arbVar.i(options);
        }
        if (z && z2 && xwa.o() >= 1) {
            Bitmap i8 = arbVar.i(options);
            float max = Math.max(i5 / i8.getWidth(), i4 / i8.getHeight());
            Bitmap createBitmap = Bitmap.createBitmap((int) (i8.getWidth() * max), (int) (i8.getHeight() * max), Bitmap.Config.ARGB_8888);
            Utilities.y(i8, createBitmap);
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
        return arbVar.i(options);
    }

    public static boolean u(TLRPC.Document document, String str) {
        long j;
        if (document != null) {
            if (!"video/webm".equals(document.mime_type) && !"video/mp4".equals(document.mime_type)) {
                if (qh7.U2(document, true)) {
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
        tL_fileLocationToBeDeprecated.local_id = xwa.p();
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
        mk4.I(i);
        return mk4.M(tL_videoSize_layer127, str, true, true);
    }

    public static crb x(ArrayList arrayList) {
        qh7 qh7Var;
        int i;
        crb crbVar = new crb();
        crbVar.u = true;
        crbVar.v = arrayList;
        crbVar.i0 = 1080;
        crbVar.j0 = 1920;
        crbVar.z0 = p((qh7) arrayList.get(0));
        zyc zycVar = new zyc();
        zycVar.a = (byte) 6;
        zycVar.c = 0.5f;
        zycVar.d = 0.5f;
        ArrayList arrayList2 = new ArrayList();
        crbVar.T0 = arrayList2;
        arrayList2.add(zycVar);
        if (arrayList.size() == 1 && (qh7Var = (qh7) arrayList.get(0)) != null && ((i = qh7Var.D) == 8 || i == 3 || i == 5)) {
            TLRPC.Message message = qh7Var.k;
            if (message != null && message.attachPath != null) {
                crbVar.L = new File(qh7Var.k.attachPath);
            }
            File file = crbVar.L;
            if (file == null || !file.exists()) {
                mk4.I(crbVar.a);
                crbVar.L = mk4.P(qh7Var.k, false, true);
            }
            File file2 = crbVar.L;
            if (file2 != null && file2.exists()) {
                crbVar.K = true;
                crbVar.M = false;
                long P0 = (long) (qh7Var.P0() * 1000.0d);
                crbVar.h0 = P0;
                crbVar.Z = 0.0f;
                crbVar.a0 = Math.min(1.0f, 59500.0f / ((float) P0));
                return crbVar;
            }
            crbVar.L = null;
        }
        return crbVar;
    }

    public final void A() {
        long j;
        if (this.K && !v() && !this.g && !this.n && this.h0 > 69000 && yuc.h(this.a).p()) {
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
        qh7 qh7Var;
        TLRPC.Message message;
        ArrayList arrayList3 = this.T0;
        if (!this.K && this.y == null && this.o0 == null && ((arrayList = this.v) == null || arrayList.size() != 1 || (qh7Var = (qh7) this.v.get(0)) == null || (message = qh7Var.k) == null || !(message.action instanceof TLRPC.TL_messageActionStarGiftUnique))) {
            if (arrayList3 != null && !arrayList3.isEmpty()) {
                for (int i = 0; i < arrayList3.size(); i++) {
                    zyc zycVar = (zyc) arrayList3.get(i);
                    byte b = zycVar.a;
                    if (b == 0) {
                        if (!u(zycVar.B, zycVar.j)) {
                        }
                    } else {
                        if (b == 1 && (arrayList2 = zycVar.k) != null && !arrayList2.isEmpty()) {
                            for (int i2 = 0; i2 < zycVar.k.size(); i2++) {
                                yyc yycVar = (yyc) zycVar.k.get(i2);
                                if (!u(yycVar.document, yycVar.a)) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.crb.b(float, android.graphics.Bitmap):android.graphics.Bitmap");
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
            rk4.g(e, true);
        }
        b.recycle();
    }

    public final void e(TL_stories.StoryItem storyItem) {
        if (storyItem != null && storyItem.media != null) {
            TLMethod_messages_getAttachedStickers tLMethod_messages_getAttachedStickers = new TLMethod_messages_getAttachedStickers();
            TLRPC.MessageMedia messageMedia = storyItem.media;
            TLRPC.Photo photo = messageMedia.photo;
            if (photo != null) {
                if (photo.has_stickers) {
                    TLRPC.TL_inputStickeredMediaPhoto tL_inputStickeredMediaPhoto = new TLRPC.TL_inputStickeredMediaPhoto();
                    TLRPC.TL_inputPhoto tL_inputPhoto = new TLRPC.TL_inputPhoto();
                    tL_inputStickeredMediaPhoto.id = tL_inputPhoto;
                    tL_inputPhoto.id = photo.id;
                    tL_inputPhoto.access_hash = photo.access_hash;
                    byte[] bArr = photo.file_reference;
                    tL_inputPhoto.file_reference = bArr;
                    if (bArr == null) {
                        tL_inputPhoto.file_reference = new byte[0];
                    }
                    tLMethod_messages_getAttachedStickers.media = tL_inputStickeredMediaPhoto;
                } else {
                    return;
                }
            } else {
                TLRPC.Document document = messageMedia.document;
                if (document != null && qh7.h3(document)) {
                    TLRPC.TL_inputStickeredMediaDocument tL_inputStickeredMediaDocument = new TLRPC.TL_inputStickeredMediaDocument();
                    TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                    tL_inputStickeredMediaDocument.id = tL_inputDocument;
                    tL_inputDocument.id = document.id;
                    tL_inputDocument.access_hash = document.access_hash;
                    byte[] bArr2 = document.file_reference;
                    tL_inputDocument.file_reference = bArr2;
                    if (bArr2 == null) {
                        tL_inputDocument.file_reference = new byte[0];
                    }
                    tLMethod_messages_getAttachedStickers.media = tL_inputStickeredMediaDocument;
                } else {
                    return;
                }
            }
            this.e1 = ConnectionsManager.getInstance(this.a).sendRequest(tLMethod_messages_getAttachedStickers, new vw0(this, storyItem, tLMethod_messages_getAttachedStickers, new aja(this, (byte) 11), (byte) 28));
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

    public final crb g() {
        crb crbVar = new crb();
        crbVar.b = this.b;
        crbVar.c = this.c;
        crbVar.d = this.d;
        crbVar.e = this.e;
        crbVar.f = this.f;
        crbVar.g = this.g;
        crbVar.h = this.h;
        crbVar.i = this.i;
        crbVar.j = this.j;
        crbVar.k = this.k;
        crbVar.l = this.l;
        crbVar.m = this.m;
        crbVar.w = this.w;
        crbVar.x = this.x;
        crbVar.y = this.y;
        crbVar.z = this.z;
        crbVar.A = this.A;
        crbVar.B = this.B;
        crbVar.C = this.C;
        crbVar.D = this.D;
        crbVar.E = this.E;
        crbVar.F = this.F;
        crbVar.G = this.G;
        crbVar.H = this.H;
        crbVar.I = this.I;
        crbVar.J = this.J;
        crbVar.K = this.K;
        crbVar.L = this.L;
        crbVar.M = this.M;
        boolean z = this.M;
        int i = this.a;
        if (z) {
            File w = w(i, k(this.L));
            crbVar.L = w;
            cn.F(this.L, w);
        }
        crbVar.N = this.N;
        crbVar.Y = this.Y;
        crbVar.Z = this.Z;
        crbVar.a0 = this.a0;
        crbVar.h0 = this.h0;
        crbVar.k0 = this.k0;
        crbVar.l0 = this.l0;
        crbVar.i0 = this.i0;
        crbVar.j0 = this.j0;
        crbVar.v0 = this.v0;
        crbVar.R = this.R;
        crbVar.n0.set(this.n0);
        crbVar.A0 = this.A0;
        crbVar.B0 = this.B0;
        crbVar.C0 = this.C0;
        crbVar.D0 = this.D0;
        crbVar.E0 = this.E0;
        ArrayList arrayList = crbVar.F0;
        arrayList.clear();
        arrayList.addAll(this.F0);
        crbVar.G0 = this.G0;
        crbVar.H0 = this.H0;
        crbVar.I0 = this.I0;
        crbVar.M0 = this.M0;
        crbVar.N0 = this.N0;
        crbVar.w0 = this.w0;
        File file = this.N0;
        if (file != null && file.exists()) {
            File w2 = w(i, k(this.N0));
            crbVar.N0 = w2;
            cn.F(this.N0, w2);
        }
        crbVar.O0 = this.O0;
        File file2 = this.O0;
        if (file2 != null && file2.exists()) {
            File w3 = w(i, k(this.O0));
            crbVar.O0 = w3;
            cn.F(this.O0, w3);
        }
        crbVar.P0 = this.P0;
        File file3 = this.P0;
        if (file3 != null && file3.exists()) {
            File w4 = w(i, k(this.P0));
            crbVar.P0 = w4;
            cn.F(this.P0, w4);
        }
        crbVar.W0 = this.W0;
        File file4 = this.W0;
        if (file4 != null && file4.exists()) {
            File w5 = w(i, k(this.W0));
            crbVar.W0 = w5;
            cn.F(this.W0, w5);
        }
        crbVar.Y0 = this.Y0;
        File file5 = this.Y0;
        if (file5 != null && file5.exists()) {
            File w6 = w(i, k(this.Y0));
            crbVar.Y0 = w6;
            cn.F(this.Y0, w6);
        }
        crbVar.Q0 = this.Q0;
        File file6 = this.Q0;
        if (file6 != null && file6.exists()) {
            File w7 = w(i, k(this.Q0));
            crbVar.Q0 = w7;
            cn.F(this.Q0, w7);
        }
        crbVar.R0 = this.R0;
        File file7 = this.R0;
        if (file7 != null && file7.exists()) {
            File w8 = w(i, k(this.R0));
            crbVar.R0 = w8;
            cn.F(this.R0, w8);
        }
        crbVar.S0 = this.S0;
        crbVar.T0 = new ArrayList();
        if (this.T0 != null) {
            for (int i2 = 0; i2 < this.T0.size(); i2++) {
                crbVar.T0.add(((zyc) this.T0.get(i2)).a());
            }
        }
        crbVar.U0 = this.U0;
        crbVar.V0 = this.V0;
        crbVar.Z0 = this.Z0;
        File file8 = this.Z0;
        if (file8 != null && file8.exists()) {
            File w9 = w(i, k(this.Z0));
            crbVar.Z0 = w9;
            cn.F(this.Z0, w9);
        }
        crbVar.a1 = this.a1;
        crbVar.b1 = this.b1;
        crbVar.c1 = this.c1;
        crbVar.O = this.O;
        crbVar.n = this.n;
        crbVar.o = this.o;
        crbVar.o0 = this.o0;
        crbVar.s0 = this.s0;
        crbVar.t0 = this.t0;
        crbVar.q0 = this.q0;
        crbVar.p0 = this.p0;
        crbVar.r0 = this.r0;
        crbVar.u0 = this.u0;
        crbVar.b0 = this.b0;
        crbVar.J0 = this.J0;
        crbVar.K0 = this.K0;
        crbVar.L0 = this.L0;
        crbVar.e0 = this.e0;
        crbVar.T = this.T;
        crbVar.S = this.S;
        crbVar.U = this.U;
        crbVar.X = this.X;
        crbVar.P = this.P;
        return crbVar;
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
                    zyc zycVar = (zyc) obj;
                    if (zycVar.a == 2 && !TextUtils.isEmpty(zycVar.t)) {
                        try {
                            new File(zycVar.t).delete();
                        } catch (Exception e) {
                            rk4.g(e, true);
                        }
                        zycVar.t = "";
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
                ((crb) this.T.get(i2)).i(z);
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

    public final void s(cxc cxcVar) {
        String absolutePath;
        int i;
        String absolutePath2;
        int i2;
        if (!D()) {
            cxcVar.a(null);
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
        bab babVar = new bab(this, absolutePath, iArr, cxcVar, (byte) 13);
        if (v()) {
            String[] strArr = new String[this.T.size()];
            for (int i3 = 0; i3 < this.T.size(); i3++) {
                if (((crb) this.T.get(i3)).L == null) {
                    absolutePath2 = null;
                } else {
                    absolutePath2 = ((crb) this.T.get(i3)).L.getAbsolutePath();
                }
                strArr[i3] = absolutePath2;
                iArr[i3] = new int[11];
            }
            Utilities.e.b(new gob(strArr, iArr, babVar, (byte) 2));
        } else if (this.L == null) {
            babVar.run();
        } else {
            Utilities.e.b(new gob(absolutePath, iArr, babVar, (byte) 3));
        }
    }

    public final boolean t() {
        if (v()) {
            for (int i = 0; i < this.T.size(); i++) {
                if (((crb) this.T.get(i)).K) {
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
                    int[] b = t6f.b(bitmap, true);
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
                int[] b2 = t6f.b(bitmap2, true);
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
        matrix.postTranslate(y50.c(f3, f4, this.i0, 2.0f), y50.c(i2, f4, this.j0, 2.0f));
    }
}
