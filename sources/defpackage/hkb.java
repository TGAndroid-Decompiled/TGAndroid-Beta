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
public final class hkb {
    public String A;
    public int A0;
    public String B;
    public int B0;
    public long C;
    public CharSequence C0;
    public long D;
    public float E;
    public zlb E0;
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
    public kn2 S;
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
    public zv6 a1;
    public long b;
    public boolean b0;
    public Bitmap b1;
    public boolean c;
    public TLRPC.Document c0;
    public boolean c1;
    public long d;
    public dv7 d0;
    public gkb d1;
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
    public ov6 m0;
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
    public final int a = znc.t0;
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
    public boolean y0 = p0c.I.o();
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
        if (((i2 * i3) << 3) <= maxMemory && Math.max(i2, i3) <= 4200 && hqa.o() > 0) {
            return;
        }
        options.inScaled = true;
        options.inDensity = options.outWidth;
        options.inTargetDensity = i;
    }

    public static Boolean C(fc7 fc7Var) {
        TLRPC.Peer peer;
        if (fc7Var != null) {
            int i = fc7Var.K1;
            TLRPC.Message message = fc7Var.k;
            if (message != null) {
                TLRPC.Chat M0 = pk7.u1(i).M0(Long.valueOf(-qi3.n(message.peer_id)));
                if ((M0 != null && M0.noforwards) || !bf2.V(M0)) {
                    TLRPC.MessageFwdHeader messageFwdHeader = fc7Var.k.fwd_from;
                    if (messageFwdHeader != null && (peer = messageFwdHeader.from_id) != null && (messageFwdHeader.flags & 4) != 0) {
                        long n = qi3.n(peer);
                        TLRPC.Chat M02 = pk7.u1(i).M0(Long.valueOf(-n));
                        if (n < 0 && ((M02 == null || !M02.noforwards) && bf2.V(M02))) {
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

    public static hkb a(kn2 kn2Var, ArrayList arrayList) {
        hkb hkbVar = new hkb();
        hkbVar.S = kn2Var;
        hkbVar.T = arrayList;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            hkb hkbVar2 = (hkb) obj;
            if (hkbVar2.K) {
                hkbVar.K = true;
                hkbVar2.V = 0.0f;
                hkbVar2.W = Math.min(1.0f, 59000.0f / ((float) hkbVar2.h0));
            }
        }
        if (hkbVar.K) {
            hkbVar.k0 = 720;
            hkbVar.l0 = 1280;
            hkbVar.i0 = 720;
            hkbVar.j0 = 1280;
        } else {
            hkbVar.k0 = 1080;
            hkbVar.l0 = 1920;
            hkbVar.i0 = 1080;
            hkbVar.j0 = 1920;
        }
        hkbVar.z();
        return hkbVar;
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

    public static hkb l(xv6 xv6Var) {
        boolean z;
        int i;
        hkb hkbVar = new hkb();
        hkbVar.L = new File(xv6Var.I);
        hkbVar.Q = xv6Var.J;
        hkbVar.R = xv6Var.K;
        if (!xv6Var.d() && xv6Var.b) {
            z = true;
        } else {
            z = false;
        }
        hkbVar.K = z;
        hkbVar.N = xv6Var.c;
        long j = xv6Var.E * 1000;
        hkbVar.h0 = j;
        hkbVar.Z = 0.0f;
        hkbVar.a0 = Math.min(1.0f, 59000.0f / ((float) j));
        if (hkbVar.K && hkbVar.N == null) {
            hkbVar.N = "vthumb://" + xv6Var.C;
        }
        hkbVar.A0 = xv6Var.T;
        hkbVar.B0 = xv6Var.U;
        hkbVar.h(hkbVar.L.getAbsolutePath());
        int i2 = xv6Var.F;
        if (i2 > 0 && (i = xv6Var.G) > 0) {
            hkbVar.k0 = i2;
            hkbVar.l0 = i;
        }
        hkbVar.z();
        return hkbVar;
    }

    public static hkb m(File file, int i) {
        hkb hkbVar = new hkb();
        hkbVar.L = file;
        hkbVar.M = true;
        hkbVar.Q = i;
        hkbVar.R = 0;
        hkbVar.K = false;
        if (file != null) {
            hkbVar.h(file.getAbsolutePath());
        }
        hkbVar.z();
        return hkbVar;
    }

    public static hkb n(File file, TL_stories.StoryItem storyItem) {
        hkb hkbVar = new hkb();
        hkbVar.g = true;
        hkbVar.f = storyItem.id;
        hkbVar.L = file;
        hkbVar.M = false;
        hkbVar.k0 = 720;
        hkbVar.l0 = 1280;
        TLRPC.MessageMedia messageMedia = storyItem.media;
        boolean z = messageMedia instanceof TLRPC.TL_messageMediaPhoto;
        int i = hkbVar.a;
        if (z) {
            hkbVar.K = false;
            if (file != null) {
                hkbVar.h(file.getAbsolutePath());
            }
        } else if (messageMedia instanceof TLRPC.TL_messageMediaDocument) {
            hkbVar.K = true;
            TLRPC.Document document = messageMedia.document;
            if (document != null && document.attributes != null) {
                int i2 = 0;
                while (true) {
                    if (i2 >= storyItem.media.document.attributes.size()) {
                        break;
                    }
                    TLRPC.DocumentAttribute documentAttribute = storyItem.media.document.attributes.get(i2);
                    if (documentAttribute instanceof TLRPC.TL_documentAttributeVideo) {
                        hkbVar.k0 = documentAttribute.w;
                        hkbVar.l0 = documentAttribute.h;
                        hkbVar.i = documentAttribute.duration;
                        break;
                    }
                    i2++;
                }
            }
            TLRPC.Document document2 = storyItem.media.document;
            if (document2 != null) {
                String str = storyItem.firstFramePath;
                if (str != null) {
                    hkbVar.N = str;
                } else if (document2.thumbs != null) {
                    int i3 = 0;
                    while (true) {
                        if (i3 >= storyItem.media.document.thumbs.size()) {
                            break;
                        }
                        TLRPC.PhotoSize photoSize = storyItem.media.document.thumbs.get(i3);
                        if (photoSize instanceof TLRPC.TL_photoStrippedSize) {
                            hkbVar.O = fu5.B(null, photoSize.bytes);
                            break;
                        }
                        uf4.I(i);
                        File M = uf4.M(photoSize, null, true, true);
                        if (M != null && M.exists()) {
                            hkbVar.N = M.getAbsolutePath();
                            break;
                        }
                        i3++;
                    }
                }
            }
        }
        ArrayList arrayList = hkbVar.F0;
        arrayList.clear();
        ArrayList<TLRPC.PrivacyRule> arrayList2 = storyItem.privacy;
        pk7 u1 = pk7.u1(i);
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
                        TLRPC.InputUser s1 = u1.s1(u1.Z1(l));
                        if (!(s1 instanceof TLRPC.TL_inputUserEmpty)) {
                            tL_inputPrivacyValueDisallowUsers.users.add(s1);
                        }
                    }
                    arrayList3.add(tL_inputPrivacyValueDisallowUsers);
                } else if (privacyRule instanceof TLRPC.TL_privacyValueAllowUsers) {
                    TLRPC.TL_privacyValueAllowUsers tL_privacyValueAllowUsers = (TLRPC.TL_privacyValueAllowUsers) privacyRule;
                    TLRPC.TL_inputPrivacyValueAllowUsers tL_inputPrivacyValueAllowUsers = new TLRPC.TL_inputPrivacyValueAllowUsers();
                    for (int i6 = 0; i6 < tL_privacyValueAllowUsers.users.size(); i6++) {
                        Long l2 = tL_privacyValueAllowUsers.users.get(i6);
                        l2.getClass();
                        TLRPC.InputUser s12 = u1.s1(u1.Z1(l2));
                        if (!(s12 instanceof TLRPC.TL_inputUserEmpty)) {
                            tL_inputPrivacyValueAllowUsers.users.add(s12);
                        }
                    }
                    arrayList3.add(tL_inputPrivacyValueAllowUsers);
                }
            }
        }
        arrayList.addAll(arrayList3);
        hkbVar.I0 = storyItem.expire_date - storyItem.date;
        try {
            CharSequence m = sy3.m(new SpannableString(storyItem.caption), p0c.i2.getFontMetricsInt(), true, null, 0);
            fc7.b(m, storyItem.entities, true, false, true, false, 0);
            hkbVar.C0 = fc7.M5(m, storyItem.entities, p0c.i2.getFontMetricsInt(), false);
        } catch (Exception unused) {
        }
        hkbVar.z();
        hkbVar.e(storyItem);
        hkbVar.m = storyItem.media_areas;
        hkbVar.v0 = pk7.u1(i).l1(storyItem.dialogId);
        return hkbVar;
    }

    public static hkb o(File file, String str, long j) {
        hkb hkbVar = new hkb();
        hkbVar.c1 = true;
        hkbVar.L = file;
        hkbVar.M = true;
        hkbVar.Q = 0;
        hkbVar.R = 0;
        hkbVar.K = true;
        hkbVar.h0 = j;
        hkbVar.N = str;
        hkbVar.Z = 0.0f;
        hkbVar.a0 = Math.min(1.0f, 59500.0f / ((float) j));
        return hkbVar;
    }

    public static long p(fc7 fc7Var) {
        Boolean C = C(fc7Var);
        if (C == null) {
            return 0L;
        }
        if (C.booleanValue()) {
            return qi3.n(fc7Var.k.fwd_from.from_id);
        }
        return fc7.E0(fc7Var.k);
    }

    public static Bitmap q(fkb fkbVar, int i, int i2, int i3, boolean z) {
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
        fkbVar.i(options);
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
            return fkbVar.i(options);
        }
        if (z && z2 && hqa.o() >= 1) {
            Bitmap i8 = fkbVar.i(options);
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
        return fkbVar.i(options);
    }

    public static boolean u(TLRPC.Document document, String str) {
        long j;
        if (document != null) {
            if (!"video/webm".equals(document.mime_type) && !"video/mp4".equals(document.mime_type)) {
                if (fc7.Q2(document, true)) {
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
        tL_fileLocationToBeDeprecated.local_id = hqa.p();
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
        uf4.I(i);
        return uf4.M(tL_videoSize_layer127, str, true, true);
    }

    public static hkb x(ArrayList arrayList) {
        fc7 fc7Var;
        int i;
        hkb hkbVar = new hkb();
        hkbVar.u = true;
        hkbVar.v = arrayList;
        hkbVar.i0 = 1080;
        hkbVar.j0 = 1920;
        hkbVar.z0 = p((fc7) arrayList.get(0));
        dsc dscVar = new dsc();
        dscVar.a = (byte) 6;
        dscVar.c = 0.5f;
        dscVar.d = 0.5f;
        ArrayList arrayList2 = new ArrayList();
        hkbVar.T0 = arrayList2;
        arrayList2.add(dscVar);
        if (arrayList.size() == 1 && (fc7Var = (fc7) arrayList.get(0)) != null && ((i = fc7Var.D) == 8 || i == 3 || i == 5)) {
            TLRPC.Message message = fc7Var.k;
            if (message != null && message.attachPath != null) {
                hkbVar.L = new File(fc7Var.k.attachPath);
            }
            File file = hkbVar.L;
            if (file == null || !file.exists()) {
                uf4.I(hkbVar.a);
                hkbVar.L = uf4.P(fc7Var.k, false, true);
            }
            File file2 = hkbVar.L;
            if (file2 != null && file2.exists()) {
                hkbVar.K = true;
                hkbVar.M = false;
                long P0 = (long) (fc7Var.P0() * 1000.0d);
                hkbVar.h0 = P0;
                hkbVar.Z = 0.0f;
                hkbVar.a0 = Math.min(1.0f, 59500.0f / ((float) P0));
                return hkbVar;
            }
            hkbVar.L = null;
        }
        return hkbVar;
    }

    public final void A() {
        long j;
        if (this.K && !v() && !this.g && !this.n && this.h0 > 69000 && znc.h(this.a).p()) {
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
        fc7 fc7Var;
        TLRPC.Message message;
        ArrayList arrayList3 = this.T0;
        if (!this.K && this.y == null && this.o0 == null && ((arrayList = this.v) == null || arrayList.size() != 1 || (fc7Var = (fc7) this.v.get(0)) == null || (message = fc7Var.k) == null || !(message.action instanceof TLRPC.TL_messageActionStarGiftUnique))) {
            if (arrayList3 != null && !arrayList3.isEmpty()) {
                for (int i = 0; i < arrayList3.size(); i++) {
                    dsc dscVar = (dsc) arrayList3.get(i);
                    byte b = dscVar.a;
                    if (b == 0) {
                        if (!u(dscVar.B, dscVar.j)) {
                        }
                    } else {
                        if (b == 1 && (arrayList2 = dscVar.k) != null && !arrayList2.isEmpty()) {
                            for (int i2 = 0; i2 < dscVar.k.size(); i2++) {
                                csc cscVar = (csc) dscVar.k.get(i2);
                                if (!u(cscVar.document, cscVar.a)) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hkb.b(float, android.graphics.Bitmap):android.graphics.Bitmap");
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
            zf4.g(e, true);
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
                if (document != null && fc7.f3(document)) {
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
            this.e1 = ConnectionsManager.getInstance(this.a).sendRequest(tLMethod_messages_getAttachedStickers, new fv0(this, storyItem, tLMethod_messages_getAttachedStickers, new mca(this, (byte) 11), (byte) 28));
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

    public final hkb g() {
        hkb hkbVar = new hkb();
        hkbVar.b = this.b;
        hkbVar.c = this.c;
        hkbVar.d = this.d;
        hkbVar.e = this.e;
        hkbVar.f = this.f;
        hkbVar.g = this.g;
        hkbVar.h = this.h;
        hkbVar.i = this.i;
        hkbVar.j = this.j;
        hkbVar.k = this.k;
        hkbVar.l = this.l;
        hkbVar.m = this.m;
        hkbVar.w = this.w;
        hkbVar.x = this.x;
        hkbVar.y = this.y;
        hkbVar.z = this.z;
        hkbVar.A = this.A;
        hkbVar.B = this.B;
        hkbVar.C = this.C;
        hkbVar.D = this.D;
        hkbVar.E = this.E;
        hkbVar.F = this.F;
        hkbVar.G = this.G;
        hkbVar.H = this.H;
        hkbVar.I = this.I;
        hkbVar.J = this.J;
        hkbVar.K = this.K;
        hkbVar.L = this.L;
        hkbVar.M = this.M;
        boolean z = this.M;
        int i = this.a;
        if (z) {
            File w = w(i, k(this.L));
            hkbVar.L = w;
            bm.F(this.L, w);
        }
        hkbVar.N = this.N;
        hkbVar.Y = this.Y;
        hkbVar.Z = this.Z;
        hkbVar.a0 = this.a0;
        hkbVar.h0 = this.h0;
        hkbVar.k0 = this.k0;
        hkbVar.l0 = this.l0;
        hkbVar.i0 = this.i0;
        hkbVar.j0 = this.j0;
        hkbVar.v0 = this.v0;
        hkbVar.R = this.R;
        hkbVar.n0.set(this.n0);
        hkbVar.A0 = this.A0;
        hkbVar.B0 = this.B0;
        hkbVar.C0 = this.C0;
        hkbVar.D0 = this.D0;
        hkbVar.E0 = this.E0;
        ArrayList arrayList = hkbVar.F0;
        arrayList.clear();
        arrayList.addAll(this.F0);
        hkbVar.G0 = this.G0;
        hkbVar.H0 = this.H0;
        hkbVar.I0 = this.I0;
        hkbVar.M0 = this.M0;
        hkbVar.N0 = this.N0;
        hkbVar.w0 = this.w0;
        File file = this.N0;
        if (file != null && file.exists()) {
            File w2 = w(i, k(this.N0));
            hkbVar.N0 = w2;
            bm.F(this.N0, w2);
        }
        hkbVar.O0 = this.O0;
        File file2 = this.O0;
        if (file2 != null && file2.exists()) {
            File w3 = w(i, k(this.O0));
            hkbVar.O0 = w3;
            bm.F(this.O0, w3);
        }
        hkbVar.P0 = this.P0;
        File file3 = this.P0;
        if (file3 != null && file3.exists()) {
            File w4 = w(i, k(this.P0));
            hkbVar.P0 = w4;
            bm.F(this.P0, w4);
        }
        hkbVar.W0 = this.W0;
        File file4 = this.W0;
        if (file4 != null && file4.exists()) {
            File w5 = w(i, k(this.W0));
            hkbVar.W0 = w5;
            bm.F(this.W0, w5);
        }
        hkbVar.Y0 = this.Y0;
        File file5 = this.Y0;
        if (file5 != null && file5.exists()) {
            File w6 = w(i, k(this.Y0));
            hkbVar.Y0 = w6;
            bm.F(this.Y0, w6);
        }
        hkbVar.Q0 = this.Q0;
        File file6 = this.Q0;
        if (file6 != null && file6.exists()) {
            File w7 = w(i, k(this.Q0));
            hkbVar.Q0 = w7;
            bm.F(this.Q0, w7);
        }
        hkbVar.R0 = this.R0;
        File file7 = this.R0;
        if (file7 != null && file7.exists()) {
            File w8 = w(i, k(this.R0));
            hkbVar.R0 = w8;
            bm.F(this.R0, w8);
        }
        hkbVar.S0 = this.S0;
        hkbVar.T0 = new ArrayList();
        if (this.T0 != null) {
            for (int i2 = 0; i2 < this.T0.size(); i2++) {
                hkbVar.T0.add(((dsc) this.T0.get(i2)).a());
            }
        }
        hkbVar.U0 = this.U0;
        hkbVar.V0 = this.V0;
        hkbVar.Z0 = this.Z0;
        File file8 = this.Z0;
        if (file8 != null && file8.exists()) {
            File w9 = w(i, k(this.Z0));
            hkbVar.Z0 = w9;
            bm.F(this.Z0, w9);
        }
        hkbVar.a1 = this.a1;
        hkbVar.b1 = this.b1;
        hkbVar.c1 = this.c1;
        hkbVar.O = this.O;
        hkbVar.n = this.n;
        hkbVar.o = this.o;
        hkbVar.o0 = this.o0;
        hkbVar.s0 = this.s0;
        hkbVar.t0 = this.t0;
        hkbVar.q0 = this.q0;
        hkbVar.p0 = this.p0;
        hkbVar.r0 = this.r0;
        hkbVar.u0 = this.u0;
        hkbVar.b0 = this.b0;
        hkbVar.J0 = this.J0;
        hkbVar.K0 = this.K0;
        hkbVar.L0 = this.L0;
        hkbVar.e0 = this.e0;
        hkbVar.T = this.T;
        hkbVar.S = this.S;
        hkbVar.U = this.U;
        hkbVar.X = this.X;
        hkbVar.P = this.P;
        return hkbVar;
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
                    dsc dscVar = (dsc) obj;
                    if (dscVar.a == 2 && !TextUtils.isEmpty(dscVar.t)) {
                        try {
                            new File(dscVar.t).delete();
                        } catch (Exception e) {
                            zf4.g(e, true);
                        }
                        dscVar.t = "";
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
                ((hkb) this.T.get(i2)).i(z);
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

    public final void s(cqc cqcVar) {
        String absolutePath;
        int i;
        String absolutePath2;
        int i2;
        if (!D()) {
            cqcVar.a(null);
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
        x3b x3bVar = new x3b(this, absolutePath, iArr, cqcVar, (byte) 12);
        if (v()) {
            String[] strArr = new String[this.T.size()];
            for (int i3 = 0; i3 < this.T.size(); i3++) {
                if (((hkb) this.T.get(i3)).L == null) {
                    absolutePath2 = null;
                } else {
                    absolutePath2 = ((hkb) this.T.get(i3)).L.getAbsolutePath();
                }
                strArr[i3] = absolutePath2;
                iArr[i3] = new int[11];
            }
            Utilities.e.b(new djb(strArr, iArr, x3bVar, (byte) 1));
        } else if (this.L == null) {
            x3bVar.run();
        } else {
            Utilities.e.b(new djb(absolutePath, iArr, x3bVar, (byte) 2));
        }
    }

    public final boolean t() {
        if (v()) {
            for (int i = 0; i < this.T.size(); i++) {
                if (((hkb) this.T.get(i)).K) {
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
                    int[] b = sxe.b(bitmap, true);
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
                int[] b2 = sxe.b(bitmap2, true);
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
        matrix.postTranslate(o40.c(f3, f4, this.i0, 2.0f), o40.c(i2, f4, this.j0, 2.0f));
    }
}
