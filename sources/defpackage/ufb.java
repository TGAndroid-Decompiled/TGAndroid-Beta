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
import org.telegram.ui.Components.RLottieNative;
public final class ufb {
    public String A;
    public int A0;
    public String B;
    public int B0;
    public long C;
    public CharSequence C0;
    public long D;
    public float E;
    public mhb E0;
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
    public et6 a1;
    public long b;
    public boolean b0;
    public Bitmap b1;
    public boolean c;
    public TLRPC.Document c0;
    public boolean c1;
    public long d;
    public ds7 d0;
    public tfb d1;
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
    public us6 m0;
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
    public final int a = uic.t0;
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
    public boolean y0 = svb.I.o();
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
        if (((i2 * i3) << 3) <= maxMemory && Math.max(i2, i3) <= 4200 && fma.o() > 0) {
            return;
        }
        options.inScaled = true;
        options.inDensity = options.outWidth;
        options.inTargetDensity = i;
    }

    public static Boolean C(k97 k97Var) {
        TLRPC.Peer peer;
        if (k97Var != null) {
            int i = k97Var.K1;
            TLRPC.Message message = k97Var.k;
            if (message != null) {
                TLRPC.Chat M0 = qh7.s1(i).M0(Long.valueOf(-ai3.n(message.peer_id)));
                if ((M0 != null && M0.noforwards) || !se2.V(M0)) {
                    TLRPC.MessageFwdHeader messageFwdHeader = k97Var.k.fwd_from;
                    if (messageFwdHeader != null && (peer = messageFwdHeader.from_id) != null && (messageFwdHeader.flags & 4) != 0) {
                        long n = ai3.n(peer);
                        TLRPC.Chat M02 = qh7.s1(i).M0(Long.valueOf(-n));
                        if (n < 0 && ((M02 == null || !M02.noforwards) && se2.V(M02))) {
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

    public static ufb a(vm2 vm2Var, ArrayList arrayList) {
        ufb ufbVar = new ufb();
        ufbVar.S = vm2Var;
        ufbVar.T = arrayList;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ufb ufbVar2 = (ufb) obj;
            if (ufbVar2.K) {
                ufbVar.K = true;
                ufbVar2.V = 0.0f;
                ufbVar2.W = Math.min(1.0f, 59000.0f / ((float) ufbVar2.h0));
            }
        }
        if (ufbVar.K) {
            ufbVar.k0 = 720;
            ufbVar.l0 = 1280;
            ufbVar.i0 = 720;
            ufbVar.j0 = 1280;
        } else {
            ufbVar.k0 = 1080;
            ufbVar.l0 = 1920;
            ufbVar.i0 = 1080;
            ufbVar.j0 = 1920;
        }
        ufbVar.z();
        return ufbVar;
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

    public static ufb l(ct6 ct6Var) {
        boolean z;
        int i;
        ufb ufbVar = new ufb();
        ufbVar.L = new File(ct6Var.I);
        ufbVar.Q = ct6Var.J;
        ufbVar.R = ct6Var.K;
        if (!ct6Var.d() && ct6Var.b) {
            z = true;
        } else {
            z = false;
        }
        ufbVar.K = z;
        ufbVar.N = ct6Var.c;
        long j = ct6Var.E * 1000;
        ufbVar.h0 = j;
        ufbVar.Z = 0.0f;
        ufbVar.a0 = Math.min(1.0f, 59000.0f / ((float) j));
        if (ufbVar.K && ufbVar.N == null) {
            ufbVar.N = "vthumb://" + ct6Var.C;
        }
        ufbVar.A0 = ct6Var.T;
        ufbVar.B0 = ct6Var.U;
        ufbVar.h(ufbVar.L.getAbsolutePath());
        int i2 = ct6Var.F;
        if (i2 > 0 && (i = ct6Var.G) > 0) {
            ufbVar.k0 = i2;
            ufbVar.l0 = i;
        }
        ufbVar.z();
        return ufbVar;
    }

    public static ufb m(File file, int i) {
        ufb ufbVar = new ufb();
        ufbVar.L = file;
        ufbVar.M = true;
        ufbVar.Q = i;
        ufbVar.R = 0;
        ufbVar.K = false;
        if (file != null) {
            ufbVar.h(file.getAbsolutePath());
        }
        ufbVar.z();
        return ufbVar;
    }

    public static ufb n(File file, TL_stories.StoryItem storyItem) {
        ufb ufbVar = new ufb();
        ufbVar.g = true;
        ufbVar.f = storyItem.id;
        ufbVar.L = file;
        ufbVar.M = false;
        ufbVar.k0 = 720;
        ufbVar.l0 = 1280;
        TLRPC.MessageMedia messageMedia = storyItem.media;
        boolean z = messageMedia instanceof TLRPC.TL_messageMediaPhoto;
        int i = ufbVar.a;
        if (z) {
            ufbVar.K = false;
            if (file != null) {
                ufbVar.h(file.getAbsolutePath());
            }
        } else if (messageMedia instanceof TLRPC.TL_messageMediaDocument) {
            ufbVar.K = true;
            TLRPC.Document document = messageMedia.document;
            if (document != null && document.attributes != null) {
                int i2 = 0;
                while (true) {
                    if (i2 >= storyItem.media.document.attributes.size()) {
                        break;
                    }
                    TLRPC.DocumentAttribute documentAttribute = storyItem.media.document.attributes.get(i2);
                    if (documentAttribute instanceof TLRPC.TL_documentAttributeVideo) {
                        ufbVar.k0 = documentAttribute.w;
                        ufbVar.l0 = documentAttribute.h;
                        ufbVar.i = documentAttribute.duration;
                        break;
                    }
                    i2++;
                }
            }
            TLRPC.Document document2 = storyItem.media.document;
            if (document2 != null) {
                String str = storyItem.firstFramePath;
                if (str != null) {
                    ufbVar.N = str;
                } else if (document2.thumbs != null) {
                    int i3 = 0;
                    while (true) {
                        if (i3 >= storyItem.media.document.thumbs.size()) {
                            break;
                        }
                        TLRPC.PhotoSize photoSize = storyItem.media.document.thumbs.get(i3);
                        if (photoSize instanceof TLRPC.TL_photoStrippedSize) {
                            ufbVar.O = rr5.B(null, photoSize.bytes);
                            break;
                        }
                        df4.H(i);
                        File L = df4.L(photoSize, null, true, true);
                        if (L != null && L.exists()) {
                            ufbVar.N = L.getAbsolutePath();
                            break;
                        }
                        i3++;
                    }
                }
            }
        }
        ArrayList arrayList = ufbVar.F0;
        arrayList.clear();
        ArrayList<TLRPC.PrivacyRule> arrayList2 = storyItem.privacy;
        qh7 s1 = qh7.s1(i);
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
                        TLRPC.InputUser q1 = s1.q1(s1.X1(l));
                        if (!(q1 instanceof TLRPC.TL_inputUserEmpty)) {
                            tL_inputPrivacyValueDisallowUsers.users.add(q1);
                        }
                    }
                    arrayList3.add(tL_inputPrivacyValueDisallowUsers);
                } else if (privacyRule instanceof TLRPC.TL_privacyValueAllowUsers) {
                    TLRPC.TL_privacyValueAllowUsers tL_privacyValueAllowUsers = (TLRPC.TL_privacyValueAllowUsers) privacyRule;
                    TLRPC.TL_inputPrivacyValueAllowUsers tL_inputPrivacyValueAllowUsers = new TLRPC.TL_inputPrivacyValueAllowUsers();
                    for (int i6 = 0; i6 < tL_privacyValueAllowUsers.users.size(); i6++) {
                        Long l2 = tL_privacyValueAllowUsers.users.get(i6);
                        l2.getClass();
                        TLRPC.InputUser q12 = s1.q1(s1.X1(l2));
                        if (!(q12 instanceof TLRPC.TL_inputUserEmpty)) {
                            tL_inputPrivacyValueAllowUsers.users.add(q12);
                        }
                    }
                    arrayList3.add(tL_inputPrivacyValueAllowUsers);
                }
            }
        }
        arrayList.addAll(arrayList3);
        ufbVar.I0 = storyItem.expire_date - storyItem.date;
        try {
            CharSequence m = yx3.m(new SpannableString(storyItem.caption), svb.o2.getFontMetricsInt(), true, null, 0);
            k97.b(m, storyItem.entities, true, false, true, false, 0);
            ufbVar.C0 = k97.C5(m, storyItem.entities, svb.o2.getFontMetricsInt(), false);
        } catch (Exception unused) {
        }
        ufbVar.z();
        ufbVar.e(storyItem);
        ufbVar.m = storyItem.media_areas;
        ufbVar.v0 = qh7.s1(i).j1(storyItem.dialogId);
        return ufbVar;
    }

    public static ufb o(File file, String str, long j) {
        ufb ufbVar = new ufb();
        ufbVar.c1 = true;
        ufbVar.L = file;
        ufbVar.M = true;
        ufbVar.Q = 0;
        ufbVar.R = 0;
        ufbVar.K = true;
        ufbVar.h0 = j;
        ufbVar.N = str;
        ufbVar.Z = 0.0f;
        ufbVar.a0 = Math.min(1.0f, 59500.0f / ((float) j));
        return ufbVar;
    }

    public static long p(k97 k97Var) {
        Boolean C = C(k97Var);
        if (C == null) {
            return 0L;
        }
        if (C.booleanValue()) {
            return ai3.n(k97Var.k.fwd_from.from_id);
        }
        return k97.B0(k97Var.k);
    }

    public static Bitmap q(sfb sfbVar, int i, int i2, int i3, boolean z) {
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
        sfbVar.g(options);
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
            return sfbVar.g(options);
        }
        if (z && z2 && fma.o() >= 1) {
            Bitmap g = sfbVar.g(options);
            float max = Math.max(i5 / g.getWidth(), i4 / g.getHeight());
            Bitmap createBitmap = Bitmap.createBitmap((int) (g.getWidth() * max), (int) (g.getHeight() * max), Bitmap.Config.ARGB_8888);
            Utilities.y(g, createBitmap);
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
        return sfbVar.g(options);
    }

    public static boolean u(TLRPC.Document document, String str) {
        long j;
        if (document != null) {
            if (!"video/webm".equals(document.mime_type) && !"video/mp4".equals(document.mime_type)) {
                if (k97.L2(document, true)) {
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
        tL_fileLocationToBeDeprecated.local_id = fma.p();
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
        df4.H(i);
        return df4.L(tL_videoSize_layer127, str, true, true);
    }

    public static ufb x(ArrayList arrayList) {
        k97 k97Var;
        int i;
        ufb ufbVar = new ufb();
        ufbVar.u = true;
        ufbVar.v = arrayList;
        ufbVar.i0 = 1080;
        ufbVar.j0 = 1920;
        ufbVar.z0 = p((k97) arrayList.get(0));
        jmc jmcVar = new jmc();
        jmcVar.a = (byte) 6;
        jmcVar.c = 0.5f;
        jmcVar.d = 0.5f;
        ArrayList arrayList2 = new ArrayList();
        ufbVar.T0 = arrayList2;
        arrayList2.add(jmcVar);
        if (arrayList.size() == 1 && (k97Var = (k97) arrayList.get(0)) != null && ((i = k97Var.D) == 8 || i == 3 || i == 5)) {
            TLRPC.Message message = k97Var.k;
            if (message != null && message.attachPath != null) {
                ufbVar.L = new File(k97Var.k.attachPath);
            }
            File file = ufbVar.L;
            if (file == null || !file.exists()) {
                df4.H(ufbVar.a);
                ufbVar.L = df4.O(k97Var.k, false, true);
            }
            File file2 = ufbVar.L;
            if (file2 != null && file2.exists()) {
                ufbVar.K = true;
                ufbVar.M = false;
                long M0 = (long) (k97Var.M0() * 1000.0d);
                ufbVar.h0 = M0;
                ufbVar.Z = 0.0f;
                ufbVar.a0 = Math.min(1.0f, 59500.0f / ((float) M0));
                return ufbVar;
            }
            ufbVar.L = null;
        }
        return ufbVar;
    }

    public final void A() {
        long j;
        if (this.K && !v() && !this.g && !this.n && this.h0 > 69000 && uic.h(this.a).p()) {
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
        k97 k97Var;
        TLRPC.Message message;
        ArrayList arrayList3 = this.T0;
        if (!this.K && this.y == null && this.o0 == null && ((arrayList = this.v) == null || arrayList.size() != 1 || (k97Var = (k97) this.v.get(0)) == null || (message = k97Var.k) == null || !(message.action instanceof TLRPC.TL_messageActionStarGiftUnique))) {
            if (arrayList3 != null && !arrayList3.isEmpty()) {
                for (int i = 0; i < arrayList3.size(); i++) {
                    jmc jmcVar = (jmc) arrayList3.get(i);
                    byte b = jmcVar.a;
                    if (b == 0) {
                        if (!u(jmcVar.B, jmcVar.j)) {
                        }
                    } else {
                        if (b == 1 && (arrayList2 = jmcVar.k) != null && !arrayList2.isEmpty()) {
                            for (int i2 = 0; i2 < jmcVar.k.size(); i2++) {
                                imc imcVar = (imc) jmcVar.k.get(i2);
                                if (!u(imcVar.document, imcVar.a)) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ufb.b(float, android.graphics.Bitmap):android.graphics.Bitmap");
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
            if4.g(e, true);
        }
        b.recycle();
    }

    public final void e(TL_stories.StoryItem storyItem) {
        if (storyItem != null && storyItem.media != null) {
            TLRPC.TL_messages_getAttachedStickers tL_messages_getAttachedStickers = new TLRPC.TL_messages_getAttachedStickers();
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
                    tL_messages_getAttachedStickers.media = tL_inputStickeredMediaPhoto;
                } else {
                    return;
                }
            } else {
                TLRPC.Document document = messageMedia.document;
                if (document != null && k97.W2(document)) {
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
                    tL_messages_getAttachedStickers.media = tL_inputStickeredMediaDocument;
                } else {
                    return;
                }
            }
            this.e1 = ConnectionsManager.getInstance(this.a).sendRequest(tL_messages_getAttachedStickers, new ev0(this, storyItem, tL_messages_getAttachedStickers, new yt9(this, (byte) 13), (byte) 27));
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

    public final ufb g() {
        ufb ufbVar = new ufb();
        ufbVar.b = this.b;
        ufbVar.c = this.c;
        ufbVar.d = this.d;
        ufbVar.e = this.e;
        ufbVar.f = this.f;
        ufbVar.g = this.g;
        ufbVar.h = this.h;
        ufbVar.i = this.i;
        ufbVar.j = this.j;
        ufbVar.k = this.k;
        ufbVar.l = this.l;
        ufbVar.m = this.m;
        ufbVar.w = this.w;
        ufbVar.x = this.x;
        ufbVar.y = this.y;
        ufbVar.z = this.z;
        ufbVar.A = this.A;
        ufbVar.B = this.B;
        ufbVar.C = this.C;
        ufbVar.D = this.D;
        ufbVar.E = this.E;
        ufbVar.F = this.F;
        ufbVar.G = this.G;
        ufbVar.H = this.H;
        ufbVar.I = this.I;
        ufbVar.J = this.J;
        ufbVar.K = this.K;
        ufbVar.L = this.L;
        ufbVar.M = this.M;
        boolean z = this.M;
        int i = this.a;
        if (z) {
            File w = w(i, k(this.L));
            ufbVar.L = w;
            ul.F(this.L, w);
        }
        ufbVar.N = this.N;
        ufbVar.Y = this.Y;
        ufbVar.Z = this.Z;
        ufbVar.a0 = this.a0;
        ufbVar.h0 = this.h0;
        ufbVar.k0 = this.k0;
        ufbVar.l0 = this.l0;
        ufbVar.i0 = this.i0;
        ufbVar.j0 = this.j0;
        ufbVar.v0 = this.v0;
        ufbVar.R = this.R;
        ufbVar.n0.set(this.n0);
        ufbVar.A0 = this.A0;
        ufbVar.B0 = this.B0;
        ufbVar.C0 = this.C0;
        ufbVar.D0 = this.D0;
        ufbVar.E0 = this.E0;
        ArrayList arrayList = ufbVar.F0;
        arrayList.clear();
        arrayList.addAll(this.F0);
        ufbVar.G0 = this.G0;
        ufbVar.H0 = this.H0;
        ufbVar.I0 = this.I0;
        ufbVar.M0 = this.M0;
        ufbVar.N0 = this.N0;
        ufbVar.w0 = this.w0;
        File file = this.N0;
        if (file != null && file.exists()) {
            File w2 = w(i, k(this.N0));
            ufbVar.N0 = w2;
            ul.F(this.N0, w2);
        }
        ufbVar.O0 = this.O0;
        File file2 = this.O0;
        if (file2 != null && file2.exists()) {
            File w3 = w(i, k(this.O0));
            ufbVar.O0 = w3;
            ul.F(this.O0, w3);
        }
        ufbVar.P0 = this.P0;
        File file3 = this.P0;
        if (file3 != null && file3.exists()) {
            File w4 = w(i, k(this.P0));
            ufbVar.P0 = w4;
            ul.F(this.P0, w4);
        }
        ufbVar.W0 = this.W0;
        File file4 = this.W0;
        if (file4 != null && file4.exists()) {
            File w5 = w(i, k(this.W0));
            ufbVar.W0 = w5;
            ul.F(this.W0, w5);
        }
        ufbVar.Y0 = this.Y0;
        File file5 = this.Y0;
        if (file5 != null && file5.exists()) {
            File w6 = w(i, k(this.Y0));
            ufbVar.Y0 = w6;
            ul.F(this.Y0, w6);
        }
        ufbVar.Q0 = this.Q0;
        File file6 = this.Q0;
        if (file6 != null && file6.exists()) {
            File w7 = w(i, k(this.Q0));
            ufbVar.Q0 = w7;
            ul.F(this.Q0, w7);
        }
        ufbVar.R0 = this.R0;
        File file7 = this.R0;
        if (file7 != null && file7.exists()) {
            File w8 = w(i, k(this.R0));
            ufbVar.R0 = w8;
            ul.F(this.R0, w8);
        }
        ufbVar.S0 = this.S0;
        ufbVar.T0 = new ArrayList();
        if (this.T0 != null) {
            for (int i2 = 0; i2 < this.T0.size(); i2++) {
                ufbVar.T0.add(((jmc) this.T0.get(i2)).a());
            }
        }
        ufbVar.U0 = this.U0;
        ufbVar.V0 = this.V0;
        ufbVar.Z0 = this.Z0;
        File file8 = this.Z0;
        if (file8 != null && file8.exists()) {
            File w9 = w(i, k(this.Z0));
            ufbVar.Z0 = w9;
            ul.F(this.Z0, w9);
        }
        ufbVar.a1 = this.a1;
        ufbVar.b1 = this.b1;
        ufbVar.c1 = this.c1;
        ufbVar.O = this.O;
        ufbVar.n = this.n;
        ufbVar.o = this.o;
        ufbVar.o0 = this.o0;
        ufbVar.s0 = this.s0;
        ufbVar.t0 = this.t0;
        ufbVar.q0 = this.q0;
        ufbVar.p0 = this.p0;
        ufbVar.r0 = this.r0;
        ufbVar.u0 = this.u0;
        ufbVar.b0 = this.b0;
        ufbVar.J0 = this.J0;
        ufbVar.K0 = this.K0;
        ufbVar.L0 = this.L0;
        ufbVar.e0 = this.e0;
        ufbVar.T = this.T;
        ufbVar.S = this.S;
        ufbVar.U = this.U;
        ufbVar.X = this.X;
        ufbVar.P = this.P;
        return ufbVar;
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
                    jmc jmcVar = (jmc) obj;
                    if (jmcVar.a == 2 && !TextUtils.isEmpty(jmcVar.t)) {
                        try {
                            new File(jmcVar.t).delete();
                        } catch (Exception e) {
                            if4.g(e, true);
                        }
                        jmcVar.t = "";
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
                ((ufb) this.T.get(i2)).i(z);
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

    public final void s(mkc mkcVar) {
        String absolutePath;
        int i;
        String absolutePath2;
        int i2;
        if (!D()) {
            mkcVar.a(null);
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
        zza zzaVar = new zza(this, absolutePath, iArr, mkcVar, (byte) 10);
        if (v()) {
            String[] strArr = new String[this.T.size()];
            for (int i3 = 0; i3 < this.T.size(); i3++) {
                if (((ufb) this.T.get(i3)).L == null) {
                    absolutePath2 = null;
                } else {
                    absolutePath2 = ((ufb) this.T.get(i3)).L.getAbsolutePath();
                }
                strArr[i3] = absolutePath2;
                iArr[i3] = new int[11];
            }
            Utilities.e.b(new vza(strArr, iArr, zzaVar, (byte) 20));
        } else if (this.L == null) {
            zzaVar.run();
        } else {
            Utilities.e.b(new vza(absolutePath, iArr, zzaVar, (byte) 21));
        }
    }

    public final boolean t() {
        if (v()) {
            for (int i = 0; i < this.T.size(); i++) {
                if (((ufb) this.T.get(i)).K) {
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
                    int[] b = tre.b(bitmap, true);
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
                int[] b2 = tre.b(bitmap2, true);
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
        matrix.postTranslate(f10.c(f3, f4, this.i0, 2.0f), f10.c(i2, f4, this.j0, 2.0f));
    }
}
