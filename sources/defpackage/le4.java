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
public final class le4 extends jh0 {
    public static Pattern M;
    public static volatile tq3 N = new tq3("fileUploadQueue");
    public static SparseArray O = null;
    public static final le4[] P = new le4[4];
    public static final ee4 Q = new Object();
    public final HashMap H;
    public pe I;
    public int J;
    public final ConcurrentHashMap K;
    public final fe4 L;
    public int a;
    public final ne4[] b;
    public final ne4[] c;
    public final ye4 d;
    public final LinkedList e;
    public final LinkedList f;
    public final ConcurrentHashMap h;
    public final ConcurrentHashMap n;
    public int r;
    public int s;
    public final ConcurrentHashMap w;
    public final ConcurrentHashMap x;
    public final HashMap y;

    public le4(int i) {
        super(i);
        this.b = new ne4[5];
        this.c = new ne4[5];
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
        this.L = new fe4(this, (byte) 0);
        this.d = new ye4(i);
        int i2 = 0;
        while (true) {
            ne4[] ne4VarArr = this.b;
            if (i2 >= ne4VarArr.length) {
                break;
            }
            ne4VarArr[i2] = new ne4(i, 0, N);
            this.c[i2] = new ne4(i, 1, N);
            i2++;
        }
        if (!n21.a) {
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
        if (n21.b && file != null) {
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
                jvb jvbVar = document.attributes.get(i);
                if (jvbVar instanceof mvb) {
                    str = jvbVar.file_name;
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

    public static xe4 G(Object obj) {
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
                    qe4.g(e, true);
                    return null;
                }
            }
            return null;
        } else if (obj instanceof z77) {
            z77 z77Var = (z77) obj;
            ?? obj3 = new Object();
            obj3.b = z77Var.j1();
            obj3.a = z77.E0(z77Var.k);
            obj3.c = z77Var.D;
            obj3.d = z77Var.a2();
            return obj3;
        } else if (obj instanceof e0d) {
            ?? obj4 = new Object();
            obj4.a = ((e0d) obj).dialogId;
            obj4.c = 23;
            return obj4;
        } else {
            return null;
        }
    }

    public static le4 I(int i) {
        le4 le4Var;
        le4[] le4VarArr = P;
        le4 le4Var2 = le4VarArr[i];
        if (le4Var2 == null) {
            synchronized (le4.class) {
                le4Var = le4VarArr[i];
                if (le4Var == null) {
                    le4Var = new le4(i);
                    le4VarArr[i] = le4Var;
                }
            }
            return le4Var;
        }
        return le4Var2;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.le4.M(org.telegram.tgnet.TLObject, java.lang.String, boolean, boolean):java.io.File");
    }

    public static File N(TLObject tLObject, boolean z) {
        return M(tLObject, null, z, true);
    }

    public static File O(fac facVar) {
        return P(facVar, false, true);
    }

    public static File P(fac facVar, boolean z, boolean z2) {
        TLRPC.PhotoSize y;
        TLRPC.PhotoSize y2;
        TLRPC.PhotoSize y3;
        if (facVar == null) {
            return new File("");
        }
        boolean z3 = false;
        if (facVar instanceof whc) {
            TLRPC.Photo photo = facVar.action.photo;
            if (photo != null) {
                ArrayList<TLRPC.PhotoSize> arrayList = photo.sizes;
                if (arrayList.size() > 0 && (y3 = y(arrayList, pm.b1(false), false, null, false)) != null) {
                    return M(y3, null, z, z2);
                }
            }
        } else if (z77.s1(facVar) instanceof rfc) {
            TLRPC.Document document = z77.s1(facVar).document;
            if (z || z77.s1(facVar).ttl_seconds != 0) {
                z3 = true;
            }
            return M(document, null, z3, z2);
        } else if (z77.s1(facVar) instanceof fgc) {
            ArrayList<TLRPC.PhotoSize> arrayList2 = z77.s1(facVar).photo.sizes;
            if (arrayList2.size() > 0 && (y2 = y(arrayList2, pm.b1(true), false, null, true)) != null) {
                if (z || z77.s1(facVar).ttl_seconds != 0) {
                    z3 = true;
                }
                return M(y2, null, z3, z2);
            }
        } else if (z77.s1(facVar) instanceof ogc) {
            if (z77.s1(facVar).webpage.document != null) {
                return M(z77.s1(facVar).webpage.document, null, z, z2);
            }
            if (z77.s1(facVar).webpage.photo != null) {
                ArrayList<TLRPC.PhotoSize> arrayList3 = z77.s1(facVar).webpage.photo.sizes;
                if (arrayList3.size() > 0 && (y = y(arrayList3, pm.b1(false), false, null, false)) != null) {
                    return M(y, null, z, z2);
                }
            }
        } else if (z77.s1(facVar) instanceof TLRPC.TL_messageMediaInvoice) {
            return M(((TLRPC.TL_messageMediaInvoice) z77.s1(facVar)).photo, null, true, z2);
        }
        return new File("");
    }

    public static File Q(fac facVar) {
        return P(facVar, false, true);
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

    public static dbd U(TLRPC.Photo photo) {
        if (photo != null && photo.video_sizes != null) {
            for (int i = 0; i < photo.video_sizes.size(); i++) {
                dbd dbdVar = photo.video_sizes.get(i);
                if ((dbdVar instanceof fbd) || (dbdVar instanceof gbd)) {
                    return dbdVar;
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
            qe4.g(e, false);
            if (z) {
                a(countDownLatch, false);
            }
        }
    }

    public static File k(int i) {
        return (File) O.get(i);
    }

    public static boolean o(int i, long j) {
        boolean p = zhf.h(l5.a(i).a).p();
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
        N.b(new be4(arrayList, i));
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
                return zo6.r(sb, document.id, str2);
            }
            return i + "_" + document.id;
        } else if (tLObject instanceof m2a) {
            stc stcVar = ((m2a) tLObject).b;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(stcVar.dc_id);
            sb2.append("_");
            return zo6.r(sb2, stcVar.id, ".jpg");
        } else if (tLObject instanceof stc) {
            stc stcVar2 = (stc) tLObject;
            StringBuilder sb3 = new StringBuilder();
            sb3.append(stcVar2.dc_id);
            sb3.append("_");
            return zo6.r(sb3, stcVar2.id, ".jpg");
        } else if (tLObject instanceof o6g) {
            o6g o6gVar = (o6g) tLObject;
            return Utilities.a(o6gVar.a) + "." + sq5.x(o6gVar.a, J(o6gVar.e));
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
            } else if (tLObject instanceof ebd) {
                ebd ebdVar = (ebd) tLObject;
                TLRPC.FileLocation fileLocation2 = ebdVar.location;
                if (fileLocation2 != null && !(fileLocation2 instanceof TLRPC.TL_fileLocationUnavailable)) {
                    StringBuilder sb5 = new StringBuilder();
                    sb5.append(ebdVar.location.volume_id);
                    sb5.append("_");
                    sb5.append(ebdVar.location.local_id);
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
            } else if (tLObject instanceof q9d) {
                q9d q9dVar = (q9d) tLObject;
                if (q9dVar.photo_small != null) {
                    if ("s".equals("s")) {
                        return t(str, q9dVar.photo_small);
                    }
                    return t(str, q9dVar.photo_big);
                }
                StringBuilder sb7 = new StringBuilder();
                sb7.append(q9dVar.photo_id);
                sb7.append("_s.");
                if (str == null) {
                    str = "jpg";
                }
                sb7.append(str);
                return sb7.toString();
            } else if (tLObject instanceof wsb) {
                wsb wsbVar = (wsb) tLObject;
                if (wsbVar.photo_small != null) {
                    if ("s".equals(null)) {
                        return t(str, wsbVar.photo_small);
                    }
                    return t(str, wsbVar.photo_big);
                }
                StringBuilder sb8 = new StringBuilder();
                sb8.append(wsbVar.photo_id);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.le4.y(java.util.ArrayList, int, boolean, org.telegram.tgnet.TLRPC$PhotoSize, boolean):org.telegram.tgnet.TLRPC$PhotoSize");
    }

    public static dbd z(int i, ArrayList arrayList) {
        TLRPC.FileLocation fileLocation;
        dbd dbdVar = null;
        if (arrayList != null && !arrayList.isEmpty()) {
            int i2 = 0;
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                dbd dbdVar2 = (dbd) arrayList.get(i3);
                if (dbdVar2 != null && !(dbdVar2 instanceof fbd) && !(dbdVar2 instanceof gbd)) {
                    int max = Math.max(dbdVar2.w, dbdVar2.h);
                    if (dbdVar == null || ((i > 100 && (fileLocation = dbdVar.location) != null && fileLocation.dc_id == Integer.MIN_VALUE) || (max <= i && i2 < max))) {
                        dbdVar = dbdVar2;
                        i2 = max;
                    }
                }
            }
        }
        return dbdVar;
    }

    public final void A(ArrayList arrayList) {
        arrayList.clear();
        arrayList.addAll(getDownloadController().K);
        for (int i = 0; i < arrayList.size(); i++) {
            ((z77) arrayList.get(i)).Q = true;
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
            ((z77) arrayList.get(i)).Q = true;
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

    public final void Y(tq5 tq5Var, Object obj, String str, int i, int i2) {
        int i3;
        if (tq5Var == null) {
            return;
        }
        if (i2 == 0 && (tq5Var.c != null || (tq5Var.k != null && tq5Var.r() == 0))) {
            i3 = 1;
        } else {
            i3 = i2;
        }
        Z(tq5Var.i, tq5Var.h, tq5Var.v, tq5Var.f, tq5Var, obj, str, tq5Var.r(), i, i3);
    }

    public final void Z(final TLRPC.Document document, final m2a m2aVar, final o6g o6gVar, final TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated, final tq5 tq5Var, final Object obj, final String str, final long j, final int i, final int i2) {
        String str2;
        if (tL_fileLocationToBeDeprecated != null) {
            str2 = t(str, tL_fileLocationToBeDeprecated);
        } else {
            str2 = null;
            if (document != null) {
                str2 = t(null, document);
            } else if (o6gVar != null) {
                str2 = t(null, o6gVar);
            }
        }
        String str3 = str2;
        ?? r0 = new Runnable() {
            @Override
            public final void run() {
                le4.this.b0(document, m2aVar, o6gVar, tL_fileLocationToBeDeprecated, tq5Var, obj, str, j, i, null, 0L, false, i2);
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
        N.b(new kd7(this, z, str, (byte) 19));
    }

    public final defpackage.wd4 b0(org.telegram.tgnet.TLRPC.Document r33, defpackage.m2a r34, defpackage.o6g r35, org.telegram.tgnet.TLRPC.TL_fileLocationToBeDeprecated r36, defpackage.tq5 r37, java.lang.Object r38, java.lang.String r39, long r40, int r42, defpackage.xd4 r43, long r44, boolean r46, int r47) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.le4.b0(org.telegram.tgnet.TLRPC$Document, m2a, o6g, org.telegram.tgnet.TLRPC$TL_fileLocationToBeDeprecated, tq5, java.lang.Object, java.lang.String, long, int, xd4, long, boolean, int):wd4");
    }

    public final void c() {
        de4 de4Var;
        for (String str : this.x.keySet()) {
            ke4 ke4Var = (ke4) this.x.get(str);
            if (ke4Var != null) {
                de4Var = ke4Var.a;
            } else {
                de4Var = null;
            }
            if (de4Var != null) {
                N.a(de4Var);
            }
            N.b(new ce4(this, str, (byte) 0));
        }
    }

    public final void c0(TLRPC.Document document, boolean z, boolean z2) {
        if (document == null) {
            return;
        }
        if (z2) {
            pm.h3(new ge4(this, document, z, (byte) 1));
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
        StringBuilder t2 = of4.t(t);
        if (z) {
            str = "p";
        } else {
            str = "";
        }
        t2.append(str);
        if (this.H.remove(t2.toString()) != null) {
            getNotificationCenter().k(ws7.j1, t);
        }
    }

    public final void e(TLRPC.Document document, m2a m2aVar, o6g o6gVar, TLRPC.FileLocation fileLocation, String str, String str2) {
        boolean z;
        if (fileLocation != null || document != null || o6gVar != null || m2aVar != null || !TextUtils.isEmpty(str2)) {
            de4 de4Var = null;
            if (fileLocation != null) {
                str2 = t(str, fileLocation);
            } else if (document != null) {
                str2 = t(null, document);
            } else if (m2aVar != null) {
                str2 = t(null, m2aVar);
            } else if (o6gVar != null) {
                str2 = t(null, o6gVar);
            }
            ke4 ke4Var = (ke4) this.x.remove(str2);
            if (ke4Var != null) {
                de4Var = ke4Var.a;
                z = true;
            } else {
                z = false;
            }
            if (de4Var != null) {
                N.a(de4Var);
            }
            N.b(new ce4(this, str2, (byte) 1));
            if (z && document != null) {
                pm.h3(new fe4(this, (byte) 1));
            }
        }
    }

    public final void e0(TLRPC.Document document, boolean z, boolean z2) {
        if (document == null) {
            return;
        }
        if (z2) {
            pm.h3(new ge4(this, document, z, (byte) 0));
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
            StringBuilder t2 = of4.t(t);
            String str2 = "p";
            if (!z) {
                str = "p";
            } else {
                str = "";
            }
            t2.append(str);
            String sb = t2.toString();
            HashMap hashMap = this.H;
            if (hashMap.containsKey(sb)) {
                StringBuilder t3 = of4.t(t);
                if (!z) {
                    str2 = "";
                }
                t3.append(str2);
                hashMap.put(t3.toString(), Boolean.TRUE);
                getNotificationCenter().k(ws7.j1, t);
            }
        }
    }

    public final void g(TLRPC.Document document) {
        e(document, null, null, null, null, null);
    }

    public final void g0(TLRPC.Document document, boolean z) {
        String str;
        String t = t(null, document);
        StringBuilder t2 = of4.t(t);
        if (z) {
            str = "p";
        } else {
            str = "";
        }
        t2.append(str);
        this.H.put(t2.toString(), Boolean.TRUE);
        getNotificationCenter().k(ws7.j1, t);
    }

    public final void h(ArrayList arrayList) {
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            e(null, null, null, null, null, (String) arrayList.get(i));
        }
    }

    public final void h0(String str, TLObject tLObject) {
        boolean z = tLObject instanceof TLRPC.Document;
        ye4 ye4Var = this.d;
        int i = 4;
        if (z) {
            TLRPC.Document document = (TLRPC.Document) tLObject;
            if (document.key == null) {
                if (z77.e5(document)) {
                    i = 1;
                } else if (z77.Y4(document)) {
                    i = 2;
                } else {
                    i = 3;
                }
            }
            int i2 = i;
            long j = document.id;
            int i3 = document.dc_id;
            ye4Var.getClass();
            ye4Var.i(new ve4(ye4Var, j, i3, i2, str, 1));
        } else if (tLObject instanceof TLRPC.PhotoSize) {
            TLRPC.PhotoSize photoSize = (TLRPC.PhotoSize) tLObject;
            if (!(photoSize instanceof TLRPC.TL_photoStrippedSize) && !(photoSize instanceof TLRPC.TL_photoPathSize)) {
                TLRPC.FileLocation fileLocation = photoSize.location;
                if (fileLocation != null && fileLocation.key == null && ((fileLocation.volume_id != -2147483648L || fileLocation.local_id >= 0) && photoSize.size >= 0)) {
                    i = 0;
                }
                ye4Var.getClass();
                ye4Var.i(new ve4(ye4Var, fileLocation.volume_id, fileLocation.dc_id + (fileLocation.local_id << 16), i, str, 1));
            }
        }
    }

    public final void i(int i, TLRPC.Document document, m2a m2aVar, o6g o6gVar, TLRPC.FileLocation fileLocation, String str) {
        String str2;
        if (fileLocation == null && document == null && o6gVar == null && m2aVar == null) {
            return;
        }
        if (fileLocation != null) {
            str2 = t(str, fileLocation);
        } else if (document != null) {
            str2 = t(null, document);
        } else if (m2aVar != null) {
            str2 = t(null, m2aVar);
        } else if (o6gVar != null) {
            str2 = t(null, o6gVar);
        } else {
            str2 = null;
        }
        N.b(new he4(this, str2, i, (byte) 0));
    }

    public final void i0(final yjf yjfVar, final String str) {
        final ly3 ly3Var = new ly3(this, r0, (byte) 21);
        ss7[] ss7VarArr = {new ss7() {
            @Override
            public final void didReceivedNotification(int i, int i2, Object[] objArr) {
                int i3 = ws7.W1;
                String str2 = str;
                yjf yjfVar2 = yjfVar;
                ly3 ly3Var2 = ly3Var;
                if (i == i3) {
                    if (objArr[0] == str2) {
                        yjfVar2.a((k1c) objArr[1]);
                        ly3Var2.run();
                    }
                } else if (i == ws7.X1 && objArr[0] == str2) {
                    yjfVar2.a(null);
                    ly3Var2.run();
                }
            }
        }};
        getNotificationCenter().a(ss7VarArr[0], ws7.W1);
        getNotificationCenter().a(ss7VarArr[0], ws7.X1);
        k0(false, 67108864, str, false);
    }

    public final void j() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList(getDownloadController().L);
        for (int i = 0; i < arrayList2.size(); i++) {
            ((z77) arrayList2.get(i)).L(true);
            if (((z77) arrayList2.get(i)).z0) {
                arrayList.add((z77) arrayList2.get(i));
            }
        }
        if (!arrayList.isEmpty()) {
            pm.h3(new ly3(this, arrayList, (byte) 23));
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
                le4 le4Var = le4.this;
                HashMap hashMap = le4Var.y;
                ConcurrentHashMap concurrentHashMap = le4Var.h;
                ConcurrentHashMap concurrentHashMap2 = le4Var.n;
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
                eg4 eg4Var = new eg4(le4Var.currentAccount, i, j2, str3, z4);
                pe peVar = le4Var.I;
                if (peVar != null && i2 != 0) {
                    peVar.x(eg4Var, str3, 0L, j3, z4);
                    eg4Var = eg4Var;
                    str3 = str3;
                    z4 = z4;
                }
                if (z4) {
                    concurrentHashMap2.put(str3, eg4Var);
                } else {
                    concurrentHashMap.put(str3, eg4Var);
                }
                if (z3) {
                    eg4Var.E = true;
                }
                boolean z5 = z2;
                eg4Var.o = new k44(le4Var, z4, str3, z5);
                if (z5) {
                    int i3 = le4Var.s;
                    if (i3 < 1) {
                        le4Var.s = i3 + 1;
                        eg4Var.c();
                        return;
                    }
                    le4Var.f.add(eg4Var);
                    return;
                }
                int i4 = le4Var.r;
                if (i4 < 1) {
                    le4Var.r = i4 + 1;
                    eg4Var.c();
                    return;
                }
                le4Var.e.add(eg4Var);
            }
        });
    }

    public final void k0(boolean z, int i, String str, boolean z2) {
        j0(str, z, z2, 0L, i, false);
    }

    public final int l(String str) {
        wd4 wd4Var;
        int i = 0;
        if (str != null && (wd4Var = (wd4) this.w.get(str)) != null && wd4Var.l) {
            wd4Var.l = false;
            i = 1;
            if (!wd4Var.m && wd4Var.a0 >= 10485760) {
                wd4Var.m = true;
                return 2;
            }
        }
        return i;
    }

    public final void m(ArrayList arrayList) {
        ye4 ye4Var = this.d;
        ye4Var.getClass();
        if (!arrayList.isEmpty()) {
            ArrayList arrayList2 = new ArrayList(arrayList);
            CountDownLatch countDownLatch = new CountDownLatch(1);
            long currentTimeMillis = System.currentTimeMillis();
            long[] jArr = new long[1];
            wo1 wo1Var = new wo1(ye4Var, arrayList2, jArr, countDownLatch, (byte) 15);
            ye4Var.d();
            tq3 tq3Var = ye4Var.a;
            Handler handler = tq3Var.a;
            if (handler != null) {
                handler.postAtFrontOfQueue(wo1Var);
            } else {
                synchronized (tq3Var.b) {
                    ArrayList arrayList3 = tq3Var.c;
                    if (arrayList3 != null) {
                        arrayList3.add(new sq3(1, 0L, wo1Var));
                    } else {
                        tq3Var.a.postAtFrontOfQueue(wo1Var);
                    }
                }
            }
            try {
                countDownLatch.await();
            } catch (InterruptedException e) {
                qe4.g(e, true);
            }
            StringBuilder sb = new StringBuilder("checkMediaExistance size=");
            sb.append(arrayList.size());
            sb.append(" time=");
            sb.append(System.currentTimeMillis() - currentTimeMillis);
            sb.append(" thread_time=");
            qp8.r(jArr[0], sb);
            boolean z = n21.a;
            if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
                qe4.g(new Exception("warning, not allowed in main thread"), true);
            }
        }
    }

    public final int n(String str) {
        eg4 eg4Var;
        int i = 0;
        if (str != null && (eg4Var = (eg4) this.h.get(str)) != null && eg4Var.T) {
            eg4Var.T = false;
            i = 1;
            if (!eg4Var.U && Math.max(eg4Var.t, eg4Var.G) >= 10485760) {
                eg4Var.U = true;
                return 2;
            }
        }
        return i;
    }

    public final void p(String str, boolean z, long j, long j2, Float f) {
        N.b(new zd4(this, z, str, j, j2, f));
    }

    public final float v(String str, float f) {
        wd4 wd4Var;
        if (!TextUtils.isEmpty(str) && (wd4Var = (wd4) this.w.get(str)) != null) {
            ArrayList arrayList = wd4Var.N;
            long j = wd4Var.a0;
            if (j != 0 && arrayList != null) {
                return (((float) wd4Var.h((int) (((float) j) * f), j, arrayList)) / ((float) wd4Var.a0)) + f;
            }
        }
        return 0.0f;
    }
}
