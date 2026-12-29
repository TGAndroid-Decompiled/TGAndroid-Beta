package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.SparseArray;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.concurrent.CountDownLatch;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.GZIPInputStream;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class pg4 extends ph0 {
    public static Pattern M;
    public static volatile js3 N = new js3("fileUploadQueue");
    public static SparseArray O = null;
    public static final pg4[] P = new pg4[4];
    public static final ig4 Q = new Object();
    public final HashMap H;
    public ne I;
    public int J;
    public final ConcurrentHashMap K;
    public final jg4 L;
    public int a;
    public final rg4[] b;
    public final rg4[] c;
    public final ch4 d;
    public final LinkedList e;
    public final LinkedList f;
    public final ConcurrentHashMap h;
    public final ConcurrentHashMap n;
    public int r;
    public int s;
    public final ConcurrentHashMap w;
    public final ConcurrentHashMap x;
    public final HashMap y;

    public pg4(int i) {
        super(i);
        this.b = new rg4[5];
        this.c = new rg4[5];
        this.e = new LinkedList();
        this.f = new LinkedList();
        this.h = new ConcurrentHashMap();
        this.n = new ConcurrentHashMap();
        this.r = 0;
        this.s = 0;
        this.w = new ConcurrentHashMap();
        this.x = new ConcurrentHashMap(10, 1.0f, 2);
        this.y = new HashMap();
        this.H = new HashMap();
        this.I = null;
        this.K = new ConcurrentHashMap();
        this.L = new jg4(this, (byte) 0);
        this.d = new ch4(i);
        int i2 = 0;
        while (true) {
            rg4[] rg4VarArr = this.b;
            if (i2 >= rg4VarArr.length) {
                break;
            }
            rg4VarArr[i2] = new rg4(i, 0, N);
            this.c[i2] = new rg4(i, 1, N);
            i2++;
        }
        if (!z21.a) {
            return;
        }
        N.a(this.L);
        N.c(this.L, 10000L);
    }

    public static File B(int i) {
        File file = (File) O.get(i);
        if (file == null && i != 4) {
            file = (File) O.get(4);
        }
        if (z21.b && file != null) {
            try {
                if (!file.isDirectory()) {
                    file.mkdirs();
                }
            } catch (Exception unused) {
            }
        }
        return file;
    }

    public static String C(TLRPC.Document document) {
        String str;
        String D = D(document);
        int lastIndexOf = D.lastIndexOf(46);
        if (lastIndexOf != -1) {
            str = D.substring(lastIndexOf + 1);
        } else {
            str = null;
        }
        if (str == null || str.length() == 0) {
            str = document.mime_type;
        }
        if (str == null) {
            str = "";
        }
        return str.toUpperCase();
    }

    public static String D(TLRPC.Document document) {
        String str = null;
        if (document == null) {
            return null;
        }
        String str2 = document.file_name_fixed;
        if (str2 != null) {
            return str2;
        }
        String str3 = document.file_name;
        if (str3 == null) {
            for (int i = 0; i < document.attributes.size(); i++) {
                u0c u0cVar = document.attributes.get(i);
                if (u0cVar instanceof x0c) {
                    str = u0cVar.file_name;
                }
            }
            str3 = str;
        }
        String s = s(str3);
        if (s != null) {
            return s;
        }
        return "";
    }

    public static String E(String str) {
        if (str != null) {
            char c = 65535;
            switch (str.hashCode()) {
                case 187091926:
                    if (str.equals("audio/ogg")) {
                        c = 0;
                        break;
                    }
                    break;
                case 1331848029:
                    if (str.equals("video/mp4")) {
                        c = 1;
                        break;
                    }
                    break;
                case 2039520277:
                    if (str.equals("video/x-matroska")) {
                        c = 2;
                        break;
                    }
                    break;
            }
            switch (c) {
                case 0:
                    return ".ogg";
                case 1:
                    return ".mp4";
                case 2:
                    return ".mkv";
                default:
                    return "";
            }
        }
        return "";
    }

    public static String F(File file) {
        String name = file.getName();
        try {
            return name.substring(name.lastIndexOf(46) + 1);
        } catch (Exception unused) {
            return "";
        }
    }

    public static bh4 G(Object obj) {
        if (obj instanceof String) {
            String str = (String) obj;
            if (str.startsWith("sent_")) {
                Pattern pattern = M;
                if (pattern == null) {
                    pattern = Pattern.compile("sent_.*_([0-9]+)_([0-9]+)_([0-9]+)_([0-9]+)");
                    M = pattern;
                }
                try {
                    Matcher matcher = pattern.matcher(str);
                    if (matcher.matches()) {
                        ?? obj2 = new Object();
                        obj2.b = Integer.parseInt(matcher.group(1));
                        obj2.a = Long.parseLong(matcher.group(2));
                        obj2.c = Integer.parseInt(matcher.group(3));
                        obj2.d = Long.parseLong(matcher.group(4));
                        return obj2;
                    }
                    return null;
                } catch (Exception e) {
                    ug4.g(e, true);
                    return null;
                }
            }
            return null;
        } else if (obj instanceof dc7) {
            dc7 dc7Var = (dc7) obj;
            ?? obj3 = new Object();
            obj3.b = dc7Var.j1();
            obj3.a = dc7.E0(dc7Var.k);
            obj3.c = dc7Var.D;
            obj3.d = dc7Var.a2();
            return obj3;
        } else if (obj instanceof TL_stories.StoryItem) {
            ?? obj4 = new Object();
            obj4.a = ((TL_stories.StoryItem) obj).dialogId;
            obj4.c = 23;
            return obj4;
        } else {
            return null;
        }
    }

    public static pg4 I(int i) {
        pg4 pg4Var;
        pg4[] pg4VarArr = P;
        pg4 pg4Var2 = pg4VarArr[i];
        if (pg4Var2 == null) {
            synchronized (pg4.class) {
                pg4Var = pg4VarArr[i];
                if (pg4Var == null) {
                    pg4Var = new pg4(i);
                    pg4VarArr[i] = pg4Var;
                }
            }
            return pg4Var;
        }
        return pg4Var2;
    }

    public static String J(String str) {
        int lastIndexOf = str.lastIndexOf(47);
        if (lastIndexOf != -1) {
            return str.substring(lastIndexOf + 1);
        }
        return "";
    }

    public static File K(String str, TLObject tLObject, boolean z) {
        return M(tLObject, str, false, z);
    }

    public static File L(TLObject tLObject) {
        return M(tLObject, null, false, true);
    }

    public static java.io.File M(org.telegram.tgnet.TLObject r11, java.lang.String r12, boolean r13, boolean r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pg4.M(org.telegram.tgnet.TLObject, java.lang.String, boolean, boolean):java.io.File");
    }

    public static File N(TLObject tLObject, boolean z) {
        return M(tLObject, null, z, true);
    }

    public static File O(TLRPC.Message message) {
        return P(message, false, true);
    }

    public static File P(TLRPC.Message message, boolean z, boolean z2) {
        TLRPC.PhotoSize y;
        TLRPC.PhotoSize y2;
        TLRPC.PhotoSize y3;
        if (message == null) {
            return new File("");
        }
        boolean z3 = false;
        if (message instanceof TLRPC.TL_messageService) {
            TLRPC.Photo photo = message.action.photo;
            if (photo != null) {
                ArrayList<TLRPC.PhotoSize> arrayList = photo.sizes;
                if (arrayList.size() > 0 && (y3 = y(arrayList, nm.b1(false), false, null, false)) != null) {
                    return M(y3, null, z, z2);
                }
            }
        } else if (dc7.s1(message) instanceof TLRPC.TL_messageMediaDocument) {
            TLRPC.Document document = dc7.s1(message).document;
            if (z || dc7.s1(message).ttl_seconds != 0) {
                z3 = true;
            }
            return M(document, null, z3, z2);
        } else if (dc7.s1(message) instanceof TLRPC.TL_messageMediaPhoto) {
            ArrayList<TLRPC.PhotoSize> arrayList2 = dc7.s1(message).photo.sizes;
            if (arrayList2.size() > 0 && (y2 = y(arrayList2, nm.b1(true), false, null, true)) != null) {
                if (z || dc7.s1(message).ttl_seconds != 0) {
                    z3 = true;
                }
                return M(y2, null, z3, z2);
            }
        } else if (dc7.s1(message) instanceof TLRPC.TL_messageMediaWebPage) {
            if (dc7.s1(message).webpage.document != null) {
                return M(dc7.s1(message).webpage.document, null, z, z2);
            }
            if (dc7.s1(message).webpage.photo != null) {
                ArrayList<TLRPC.PhotoSize> arrayList3 = dc7.s1(message).webpage.photo.sizes;
                if (arrayList3.size() > 0 && (y = y(arrayList3, nm.b1(false), false, null, false)) != null) {
                    return M(y, null, z, z2);
                }
            }
        } else if (dc7.s1(message) instanceof TLRPC.TL_messageMediaInvoice) {
            return M(((TLRPC.TL_messageMediaInvoice) dc7.s1(message)).photo, null, true, z2);
        }
        return new File("");
    }

    public static File Q(TLRPC.Message message) {
        return P(message, false, true);
    }

    public static TLRPC.TL_photoStrippedSize T(ArrayList arrayList) {
        if (arrayList == null) {
            return null;
        }
        for (int i = 0; i < arrayList.size(); i++) {
            TLRPC.PhotoSize photoSize = (TLRPC.PhotoSize) arrayList.get(i);
            if (photoSize instanceof TLRPC.TL_photoStrippedSize) {
                return (TLRPC.TL_photoStrippedSize) photoSize;
            }
        }
        return null;
    }

    public static TLRPC.VideoSize U(TLRPC.Photo photo) {
        if (photo != null && photo.video_sizes != null) {
            for (int i = 0; i < photo.video_sizes.size(); i++) {
                TLRPC.VideoSize videoSize = photo.video_sizes.get(i);
                if ((videoSize instanceof TLRPC.TL_videoSizeEmojiMarkup) || (videoSize instanceof TLRPC.TL_videoSizeStickerMarkup)) {
                    return videoSize;
                }
            }
        }
        return null;
    }

    public static boolean X(TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated, TLRPC.Photo photo) {
        if (tL_fileLocationToBeDeprecated != null && (photo instanceof TLRPC.TL_photo)) {
            int size = photo.sizes.size();
            for (int i = 0; i < size; i++) {
                TLRPC.FileLocation fileLocation = photo.sizes.get(i).location;
                if (fileLocation != null && fileLocation.local_id == tL_fileLocationToBeDeprecated.local_id && fileLocation.volume_id == tL_fileLocationToBeDeprecated.volume_id) {
                    return true;
                }
            }
            if ((-tL_fileLocationToBeDeprecated.volume_id) == photo.id) {
                return true;
            }
        }
        return false;
    }

    public static void a(CountDownLatch countDownLatch, boolean z) {
        try {
            countDownLatch.await();
        } catch (Exception e) {
            ug4.g(e, false);
            if (z) {
                a(countDownLatch, false);
            }
        }
    }

    public static File k(int i) {
        return (File) O.get(i);
    }

    public static boolean o(int i, long j) {
        boolean p = t9f.h(j5.a(i).a).p();
        if (j >= 2097152000) {
            if (j >= 4194304000L || !p) {
                return false;
            }
            return true;
        }
        return true;
    }

    public static void q(GZIPInputStream gZIPInputStream, File file) {
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        byte[] bArr = new byte[4096];
        int i = 0;
        do {
            int read = gZIPInputStream.read(bArr);
            if (read <= 0) {
                break;
            }
            Thread.yield();
            fileOutputStream.write(bArr, 0, read);
            i += read;
        } while (i < 2097152);
        fileOutputStream.getFD().sync();
        fileOutputStream.close();
    }

    public static void r(int i, ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            return;
        }
        N.b(new fg4(arrayList, i));
    }

    public static String s(String str) {
        if (str != null) {
            return str.replaceAll("[\u0001-\u001f<>\u202e:\"/\\\\|?*\u007f]+", "").trim();
        }
        return str;
    }

    public static String t(String str, TLObject tLObject) {
        String str2 = "";
        if (tLObject instanceof TLRPC.Document) {
            TLRPC.Document document = (TLRPC.Document) tLObject;
            String D = D(document);
            int lastIndexOf = D.lastIndexOf(46);
            if (lastIndexOf != -1) {
                str2 = D.substring(lastIndexOf);
            }
            if (str2.length() <= 1) {
                str2 = E(document.mime_type);
            }
            int length = str2.length();
            int i = document.dc_id;
            if (length > 1) {
                StringBuilder sb = new StringBuilder();
                sb.append(i);
                sb.append("_");
                return zt6.r(sb, document.id, str2);
            }
            return i + "_" + document.id;
        } else if (tLObject instanceof n8a) {
            jpc jpcVar = ((n8a) tLObject).b;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(jpcVar.dc_id);
            sb2.append("_");
            return zt6.r(sb2, jpcVar.id, ".jpg");
        } else if (tLObject instanceof jpc) {
            jpc jpcVar2 = (jpc) tLObject;
            StringBuilder sb3 = new StringBuilder();
            sb3.append(jpcVar2.dc_id);
            sb3.append("_");
            return zt6.r(sb3, jpcVar2.id, ".jpg");
        } else if (tLObject instanceof wyf) {
            wyf wyfVar = (wyf) tLObject;
            return Utilities.a(wyfVar.a) + "." + zt5.x(wyfVar.a, J(wyfVar.e));
        } else {
            if (tLObject instanceof TLRPC.PhotoSize) {
                TLRPC.PhotoSize photoSize = (TLRPC.PhotoSize) tLObject;
                TLRPC.FileLocation fileLocation = photoSize.location;
                if (fileLocation != null && !(fileLocation instanceof TLRPC.TL_fileLocationUnavailable)) {
                    StringBuilder sb4 = new StringBuilder();
                    sb4.append(photoSize.location.volume_id);
                    sb4.append("_");
                    sb4.append(photoSize.location.local_id);
                    sb4.append(".");
                    if (str == null) {
                        str = "jpg";
                    }
                    sb4.append(str);
                    return sb4.toString();
                }
            } else if (tLObject instanceof TLRPC.TL_videoSize) {
                TLRPC.TL_videoSize tL_videoSize = (TLRPC.TL_videoSize) tLObject;
                TLRPC.FileLocation fileLocation2 = tL_videoSize.location;
                if (fileLocation2 != null && !(fileLocation2 instanceof TLRPC.TL_fileLocationUnavailable)) {
                    StringBuilder sb5 = new StringBuilder();
                    sb5.append(tL_videoSize.location.volume_id);
                    sb5.append("_");
                    sb5.append(tL_videoSize.location.local_id);
                    sb5.append(".");
                    if (str == null) {
                        str = "mp4";
                    }
                    sb5.append(str);
                    return sb5.toString();
                }
            } else if (tLObject instanceof TLRPC.FileLocation) {
                if (!(tLObject instanceof TLRPC.TL_fileLocationUnavailable)) {
                    TLRPC.FileLocation fileLocation3 = (TLRPC.FileLocation) tLObject;
                    StringBuilder sb6 = new StringBuilder();
                    sb6.append(fileLocation3.volume_id);
                    sb6.append("_");
                    sb6.append(fileLocation3.local_id);
                    sb6.append(".");
                    if (str == null) {
                        str = "jpg";
                    }
                    sb6.append(str);
                    return sb6.toString();
                }
            } else if (tLObject instanceof TLRPC.UserProfilePhoto) {
                TLRPC.UserProfilePhoto userProfilePhoto = (TLRPC.UserProfilePhoto) tLObject;
                if (userProfilePhoto.photo_small != null) {
                    if ("s".equals("s")) {
                        return t(str, userProfilePhoto.photo_small);
                    }
                    return t(str, userProfilePhoto.photo_big);
                }
                StringBuilder sb7 = new StringBuilder();
                sb7.append(userProfilePhoto.photo_id);
                sb7.append("_s.");
                if (str == null) {
                    str = "jpg";
                }
                sb7.append(str);
                return sb7.toString();
            } else if (tLObject instanceof TLRPC.ChatPhoto) {
                TLRPC.ChatPhoto chatPhoto = (TLRPC.ChatPhoto) tLObject;
                if (chatPhoto.photo_small != null) {
                    if ("s".equals(null)) {
                        return t(str, chatPhoto.photo_small);
                    }
                    return t(str, chatPhoto.photo_big);
                }
                StringBuilder sb8 = new StringBuilder();
                sb8.append(chatPhoto.photo_id);
                sb8.append("_null.");
                if (str == null) {
                    str = "jpg";
                }
                sb8.append(str);
                return sb8.toString();
            }
            return "";
        }
    }

    public static String u(TLObject tLObject) {
        return t(null, tLObject);
    }

    public static TLRPC.PhotoSize w(int i, ArrayList arrayList) {
        return y(arrayList, i, false, null, false);
    }

    public static TLRPC.PhotoSize x(int i, ArrayList arrayList, boolean z) {
        return y(arrayList, i, z, null, false);
    }

    public static org.telegram.tgnet.TLRPC.PhotoSize y(java.util.ArrayList r8, int r9, boolean r10, org.telegram.tgnet.TLRPC.PhotoSize r11, boolean r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pg4.y(java.util.ArrayList, int, boolean, org.telegram.tgnet.TLRPC$PhotoSize, boolean):org.telegram.tgnet.TLRPC$PhotoSize");
    }

    public static TLRPC.VideoSize z(int i, ArrayList arrayList) {
        TLRPC.FileLocation fileLocation;
        TLRPC.VideoSize videoSize = null;
        if (arrayList != null && !arrayList.isEmpty()) {
            int i2 = 0;
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                TLRPC.VideoSize videoSize2 = (TLRPC.VideoSize) arrayList.get(i3);
                if (videoSize2 != null && !(videoSize2 instanceof TLRPC.TL_videoSizeEmojiMarkup) && !(videoSize2 instanceof TLRPC.TL_videoSizeStickerMarkup)) {
                    int max = Math.max(videoSize2.w, videoSize2.h);
                    if (videoSize == null || ((i > 100 && (fileLocation = videoSize.location) != null && fileLocation.dc_id == Integer.MIN_VALUE) || (max <= i && i2 < max))) {
                        videoSize = videoSize2;
                        i2 = max;
                    }
                }
            }
        }
        return videoSize;
    }

    public final void A(ArrayList arrayList) {
        arrayList.clear();
        arrayList.addAll(getDownloadController().K);
        for (int i = 0; i < arrayList.size(); i++) {
            ((dc7) arrayList.get(i)).Q = true;
        }
    }

    public final int H(Object obj) {
        int i = this.J;
        this.J = i + 1;
        this.K.put(Integer.valueOf(i), obj);
        return i;
    }

    public final int R(int i) {
        int i2;
        int i3;
        if (i == 4) {
            return Integer.MAX_VALUE;
        }
        if (i == 3) {
            i2 = this.a;
            this.a = i2 + 1;
            i3 = 1048577;
        } else if (i == 2) {
            i2 = this.a;
            this.a = i2 + 1;
            i3 = 65537;
        } else if (i == 1) {
            return 65536;
        } else {
            return 0;
        }
        return i2 + i3;
    }

    public final void S(ArrayList arrayList) {
        arrayList.clear();
        arrayList.addAll(getDownloadController().L);
        for (int i = 0; i < arrayList.size(); i++) {
            ((dc7) arrayList.get(i)).Q = true;
        }
    }

    public final boolean V(String str) {
        if (str != null && this.x.containsKey(str)) {
            return true;
        }
        return false;
    }

    public final boolean W(TLRPC.Document document, boolean z) {
        String str;
        if (document != null) {
            StringBuilder sb = new StringBuilder();
            sb.append(t(null, document));
            if (z) {
                str = "p";
            } else {
                str = "";
            }
            sb.append(str);
            if (this.H.containsKey(sb.toString())) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void Y(au5 au5Var, Object obj, String str, int i, int i2) {
        int i3;
        if (au5Var == null) {
            return;
        }
        if (i2 == 0 && (au5Var.c != null || (au5Var.k != null && au5Var.r() == 0))) {
            i3 = 1;
        } else {
            i3 = i2;
        }
        Z(au5Var.i, au5Var.h, au5Var.v, au5Var.f, au5Var, obj, str, au5Var.r(), i, i3);
    }

    public final void Z(final TLRPC.Document document, final n8a n8aVar, final wyf wyfVar, final TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated, final au5 au5Var, final Object obj, final String str, final long j, final int i, final int i2) {
        String str2;
        if (tL_fileLocationToBeDeprecated != null) {
            str2 = t(str, tL_fileLocationToBeDeprecated);
        } else {
            str2 = null;
            if (document != null) {
                str2 = t(null, document);
            } else if (wyfVar != null) {
                str2 = t(null, wyfVar);
            }
        }
        String str3 = str2;
        ?? r0 = new Runnable() {
            @Override
            public final void run() {
                pg4.this.b0(document, n8aVar, wyfVar, tL_fileLocationToBeDeprecated, au5Var, obj, str, j, i, null, 0L, false, i2);
            }
        };
        if (i2 != 10 && !TextUtils.isEmpty(str3) && !str3.contains("-2147483648")) {
            ?? obj2 = new Object();
            obj2.a = r0;
            this.x.put(str3, obj2);
        }
        N.b(r0);
    }

    public final void a0(TLRPC.Document document, Object obj, int i, int i2) {
        int i3;
        if (document == null) {
            return;
        }
        if (i2 == 0 && document.key != null) {
            i3 = 1;
        } else {
            i3 = i2;
        }
        Z(document, null, null, null, null, obj, null, 0L, i, i3);
    }

    public final void b(String str, boolean z) {
        if (str == null) {
            return;
        }
        N.b(new lh7(this, z, str, (byte) 19));
    }

    public final defpackage.ag4 b0(org.telegram.tgnet.TLRPC.Document r33, defpackage.n8a r34, defpackage.wyf r35, org.telegram.tgnet.TLRPC.TL_fileLocationToBeDeprecated r36, defpackage.au5 r37, java.lang.Object r38, java.lang.String r39, long r40, int r42, defpackage.bg4 r43, long r44, boolean r46, int r47) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pg4.b0(org.telegram.tgnet.TLRPC$Document, n8a, wyf, org.telegram.tgnet.TLRPC$TL_fileLocationToBeDeprecated, au5, java.lang.Object, java.lang.String, long, int, bg4, long, boolean, int):ag4");
    }

    public final void c() {
        hg4 hg4Var;
        for (String str : this.x.keySet()) {
            og4 og4Var = (og4) this.x.get(str);
            if (og4Var != null) {
                hg4Var = og4Var.a;
            } else {
                hg4Var = null;
            }
            if (hg4Var != null) {
                N.a(hg4Var);
            }
            N.b(new gg4(this, str, (byte) 0));
        }
    }

    public final void c0(TLRPC.Document document, boolean z, boolean z2) {
        if (document == null) {
            return;
        }
        if (z2) {
            nm.h3(new kg4(this, document, z, (byte) 1));
        } else {
            d0(document, z);
        }
    }

    public final void d(TLRPC.Document document) {
        g(document);
    }

    public final void d0(TLRPC.Document document, boolean z) {
        String str;
        String t = t(null, document);
        StringBuilder s = sh4.s(t);
        if (z) {
            str = "p";
        } else {
            str = "";
        }
        s.append(str);
        if (this.H.remove(s.toString()) != null) {
            getNotificationCenter().k(ex7.j1, t);
        }
    }

    public final void e(TLRPC.Document document, n8a n8aVar, wyf wyfVar, TLRPC.FileLocation fileLocation, String str, String str2) {
        boolean z;
        if (fileLocation != null || document != null || wyfVar != null || n8aVar != null || !TextUtils.isEmpty(str2)) {
            hg4 hg4Var = null;
            if (fileLocation != null) {
                str2 = t(str, fileLocation);
            } else if (document != null) {
                str2 = t(null, document);
            } else if (n8aVar != null) {
                str2 = t(null, n8aVar);
            } else if (wyfVar != null) {
                str2 = t(null, wyfVar);
            }
            og4 og4Var = (og4) this.x.remove(str2);
            if (og4Var != null) {
                hg4Var = og4Var.a;
                z = true;
            } else {
                z = false;
            }
            if (hg4Var != null) {
                N.a(hg4Var);
            }
            N.b(new gg4(this, str2, (byte) 1));
            if (z && document != null) {
                nm.h3(new jg4(this, (byte) 1));
            }
        }
    }

    public final void e0(TLRPC.Document document, boolean z, boolean z2) {
        if (document == null) {
            return;
        }
        if (z2) {
            nm.h3(new kg4(this, document, z, (byte) 0));
        } else {
            g0(document, z);
        }
    }

    public final void f(TLRPC.PhotoSize photoSize) {
        e(null, null, null, photoSize.location, null, null);
    }

    public final void f0(TLRPC.Document document, boolean z) {
        String str;
        if (document != null) {
            String t = t(null, document);
            StringBuilder s = sh4.s(t);
            String str2 = "p";
            if (!z) {
                str = "p";
            } else {
                str = "";
            }
            s.append(str);
            String sb = s.toString();
            HashMap hashMap = this.H;
            if (hashMap.containsKey(sb)) {
                StringBuilder s2 = sh4.s(t);
                if (!z) {
                    str2 = "";
                }
                s2.append(str2);
                hashMap.put(s2.toString(), Boolean.TRUE);
                getNotificationCenter().k(ex7.j1, t);
            }
        }
    }

    public final void g(TLRPC.Document document) {
        e(document, null, null, null, null, null);
    }

    public final void g0(TLRPC.Document document, boolean z) {
        String str;
        String t = t(null, document);
        StringBuilder s = sh4.s(t);
        if (z) {
            str = "p";
        } else {
            str = "";
        }
        s.append(str);
        this.H.put(s.toString(), Boolean.TRUE);
        getNotificationCenter().k(ex7.j1, t);
    }

    public final void h(ArrayList arrayList) {
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            e(null, null, null, null, null, (String) arrayList.get(i));
        }
    }

    public final void h0(String str, TLObject tLObject) {
        boolean z = tLObject instanceof TLRPC.Document;
        ch4 ch4Var = this.d;
        int i = 4;
        if (z) {
            TLRPC.Document document = (TLRPC.Document) tLObject;
            if (document.key == null) {
                if (dc7.e5(document)) {
                    i = 1;
                } else if (dc7.Y4(document)) {
                    i = 2;
                } else {
                    i = 3;
                }
            }
            int i2 = i;
            long j = document.id;
            int i3 = document.dc_id;
            ch4Var.getClass();
            ch4Var.i(new zg4(ch4Var, j, i3, i2, str, 1));
        } else if (tLObject instanceof TLRPC.PhotoSize) {
            TLRPC.PhotoSize photoSize = (TLRPC.PhotoSize) tLObject;
            if (!(photoSize instanceof TLRPC.TL_photoStrippedSize) && !(photoSize instanceof TLRPC.TL_photoPathSize)) {
                TLRPC.FileLocation fileLocation = photoSize.location;
                if (fileLocation != null && fileLocation.key == null && ((fileLocation.volume_id != -2147483648L || fileLocation.local_id >= 0) && photoSize.size >= 0)) {
                    i = 0;
                }
                ch4Var.getClass();
                ch4Var.i(new zg4(ch4Var, fileLocation.volume_id, fileLocation.dc_id + (fileLocation.local_id << 16), i, str, 1));
            }
        }
    }

    public final void i(int i, TLRPC.Document document, n8a n8aVar, wyf wyfVar, TLRPC.FileLocation fileLocation, String str) {
        String str2;
        if (fileLocation == null && document == null && wyfVar == null && n8aVar == null) {
            return;
        }
        if (fileLocation != null) {
            str2 = t(str, fileLocation);
        } else if (document != null) {
            str2 = t(null, document);
        } else if (n8aVar != null) {
            str2 = t(null, n8aVar);
        } else if (wyfVar != null) {
            str2 = t(null, wyfVar);
        } else {
            str2 = null;
        }
        N.b(new lg4(this, str2, i, (byte) 0));
    }

    public final void i0(final ubf ubfVar, final String str) {
        final c04 c04Var = new c04(this, r0, (byte) 21);
        ax7[] ax7VarArr = {new ax7() {
            @Override
            public final void didReceivedNotification(int i, int i2, Object[] objArr) {
                int i3 = ex7.W1;
                String str2 = str;
                ubf ubfVar2 = ubfVar;
                c04 c04Var2 = c04Var;
                if (i == i3) {
                    if (objArr[0] == str2) {
                        ubfVar2.a((g6c) objArr[1]);
                        c04Var2.run();
                    }
                } else if (i == ex7.X1 && objArr[0] == str2) {
                    ubfVar2.a(null);
                    c04Var2.run();
                }
            }
        }};
        getNotificationCenter().a(ax7VarArr[0], ex7.W1);
        getNotificationCenter().a(ax7VarArr[0], ex7.X1);
        k0(false, 67108864, str, false);
    }

    public final void j() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList(getDownloadController().L);
        for (int i = 0; i < arrayList2.size(); i++) {
            ((dc7) arrayList2.get(i)).L(true);
            if (((dc7) arrayList2.get(i)).z0) {
                arrayList.add((dc7) arrayList2.get(i));
            }
        }
        if (!arrayList.isEmpty()) {
            nm.h3(new c04(this, arrayList, (byte) 23));
        }
    }

    public final void j0(final String str, final boolean z, final boolean z2, final long j, final int i, final boolean z3) {
        if (str == null) {
            return;
        }
        N.b(new Runnable() {
            @Override
            public final void run() {
                long j2;
                pg4 pg4Var = pg4.this;
                HashMap hashMap = pg4Var.y;
                ConcurrentHashMap concurrentHashMap = pg4Var.h;
                ConcurrentHashMap concurrentHashMap2 = pg4Var.n;
                boolean z4 = z;
                String str2 = str;
                if (z4) {
                    if (concurrentHashMap2.containsKey(str2)) {
                        return;
                    }
                } else if (concurrentHashMap.containsKey(str2)) {
                    return;
                }
                long j3 = j;
                int i2 = (j3 > 0L ? 1 : (j3 == 0L ? 0 : -1));
                if (i2 != 0 && ((Long) hashMap.get(str2)) != null) {
                    hashMap.remove(str2);
                    j2 = 0;
                } else {
                    j2 = j3;
                }
                String str3 = str2;
                ii4 ii4Var = new ii4(pg4Var.currentAccount, i, j2, str3, z4);
                ne neVar = pg4Var.I;
                if (neVar != null && i2 != 0) {
                    neVar.z(ii4Var, str3, 0L, j3, z4);
                    ii4Var = ii4Var;
                    str3 = str3;
                    z4 = z4;
                }
                if (z4) {
                    concurrentHashMap2.put(str3, ii4Var);
                } else {
                    concurrentHashMap.put(str3, ii4Var);
                }
                if (z3) {
                    ii4Var.E = true;
                }
                boolean z5 = z2;
                ii4Var.o = new i64(pg4Var, z4, str3, z5);
                if (z5) {
                    int i3 = pg4Var.s;
                    if (i3 < 1) {
                        pg4Var.s = i3 + 1;
                        ii4Var.c();
                        return;
                    }
                    pg4Var.f.add(ii4Var);
                    return;
                }
                int i4 = pg4Var.r;
                if (i4 < 1) {
                    pg4Var.r = i4 + 1;
                    ii4Var.c();
                    return;
                }
                pg4Var.e.add(ii4Var);
            }
        });
    }

    public final void k0(boolean z, int i, String str, boolean z2) {
        j0(str, z, z2, 0L, i, false);
    }

    public final int l(String str) {
        ag4 ag4Var;
        int i = 0;
        if (str != null && (ag4Var = (ag4) this.w.get(str)) != null && ag4Var.l) {
            ag4Var.l = false;
            i = 1;
            if (!ag4Var.m && ag4Var.a0 >= 10485760) {
                ag4Var.m = true;
                return 2;
            }
        }
        return i;
    }

    public final void m(ArrayList arrayList) {
        ch4 ch4Var = this.d;
        ch4Var.getClass();
        if (!arrayList.isEmpty()) {
            ArrayList arrayList2 = new ArrayList(arrayList);
            CountDownLatch countDownLatch = new CountDownLatch(1);
            long currentTimeMillis = System.currentTimeMillis();
            long[] jArr = new long[1];
            qp1 qp1Var = new qp1(ch4Var, arrayList2, jArr, countDownLatch, (byte) 15);
            ch4Var.d();
            js3 js3Var = ch4Var.a;
            Handler handler = js3Var.a;
            if (handler != null) {
                handler.postAtFrontOfQueue(qp1Var);
            } else {
                synchronized (js3Var.b) {
                    ArrayList arrayList3 = js3Var.c;
                    if (arrayList3 != null) {
                        arrayList3.add(new is3(1, 0L, qp1Var));
                    } else {
                        js3Var.a.postAtFrontOfQueue(qp1Var);
                    }
                }
            }
            try {
                countDownLatch.await();
            } catch (InterruptedException e) {
                ug4.g(e, true);
            }
            StringBuilder sb = new StringBuilder("checkMediaExistance size=");
            sb.append(arrayList.size());
            sb.append(" time=");
            sb.append(System.currentTimeMillis() - currentTimeMillis);
            sb.append(" thread_time=");
            nu8.r(jArr[0], sb);
            boolean z = z21.a;
            if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
                ug4.g(new Exception("warning, not allowed in main thread"), true);
            }
        }
    }

    public final int n(String str) {
        ii4 ii4Var;
        int i = 0;
        if (str != null && (ii4Var = (ii4) this.h.get(str)) != null && ii4Var.T) {
            ii4Var.T = false;
            i = 1;
            if (!ii4Var.U && Math.max(ii4Var.t, ii4Var.G) >= 10485760) {
                ii4Var.U = true;
                return 2;
            }
        }
        return i;
    }

    public final void p(String str, boolean z, long j, long j2, Float f) {
        N.b(new dg4(this, z, str, j, j2, f));
    }

    public final float v(String str, float f) {
        ag4 ag4Var;
        if (!TextUtils.isEmpty(str) && (ag4Var = (ag4) this.w.get(str)) != null) {
            ArrayList arrayList = ag4Var.N;
            long j = ag4Var.a0;
            if (j != 0 && arrayList != null) {
                return (((float) ag4Var.h((int) (((float) j) * f), j, arrayList)) / ((float) ag4Var.a0)) + f;
            }
        }
        return 0.0f;
    }
}
