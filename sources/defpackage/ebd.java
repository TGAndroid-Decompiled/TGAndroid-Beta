package defpackage;

import android.text.TextUtils;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.zip.GZIPInputStream;
import java.util.zip.InflaterInputStream;
import org.json.JSONObject;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.utils.twidget.z;
public abstract class ebd {
    public static boolean i;
    public static boolean j;
    public static final ConcurrentHashMap a = new ConcurrentHashMap();
    public static final ConcurrentHashMap b = new ConcurrentHashMap();
    public static final HashMap c = new HashMap();
    public static final HashMap d = new HashMap();
    public static final dxa e = new dxa((byte) 25);
    public static final ArrayList f = new ArrayList();
    public static final ArrayList g = new ArrayList();
    public static final ArrayList h = new ArrayList();
    public static final boolean[] k = new boolean[4];
    public static final HashMap l = new HashMap();
    public static final oef m = new oef((byte) 29);

    public static boolean A() {
        for (bbd bbdVar : a.values()) {
            kbd kbdVar = bbdVar.v;
            gv9 gv9Var = bbdVar.y;
            if (bbdVar.z != 0 && kbdVar != null && gv9Var != null && !bbdVar.L && !kbdVar.e()) {
                String j2 = j(bbdVar.a, kbdVar, gv9Var.v0());
                if (j2.equals("placeholder") || j2.startsWith("cache of width")) {
                    return false;
                }
            }
        }
        return true;
    }

    public static void B(bbd bbdVar) {
        kbd kbdVar = bbdVar.v;
        if (bbdVar.L) {
            if (bbdVar.D >= 2) {
                return;
            }
            bbdVar.L = false;
            kbdVar.n();
        }
        kbdVar.a();
    }

    public static String C(int i2, int i3, long j2) {
        return i2 + "/" + j2 + "/" + i3;
    }

    public static String D(String str) {
        if (str != null && !str.isEmpty()) {
            return str;
        }
        return null;
    }

    public static void E() {
        ArrayList arrayList = new ArrayList();
        for (bbd bbdVar : a.values()) {
            if (bbdVar.v != null && bbdVar.z == 0 && !g.contains(bbdVar)) {
                arrayList.add(bbdVar);
            }
        }
        Collections.sort(arrayList, new kna((byte) 21));
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            kbd kbdVar = ((bbd) arrayList.get(i2)).v;
            if (i2 >= 4) {
                kbdVar.n();
            }
            if (i2 >= 12 && kbdVar.e == null) {
                kbdVar.f = null;
            }
        }
    }

    public static void F() {
        long j2;
        kbd kbdVar;
        StringBuilder sb;
        long j3;
        HashMap hashMap = new HashMap();
        for (bbd bbdVar : a.values()) {
            long j4 = bbdVar.l;
            boolean z = bbdVar.o;
            if (j4 != 0 || z) {
                if (!bbdVar.k && bbdVar.z != 0 && !j && (kbdVar = bbdVar.v) != null && kbdVar.e != null && kbdVar.z) {
                    int i2 = bbdVar.b;
                    if (z) {
                        sb = new StringBuilder();
                        sb.append(i2);
                        sb.append("/bot");
                        j3 = bbdVar.n;
                    } else {
                        sb = new StringBuilder();
                        sb.append(i2);
                        sb.append("/");
                        j3 = bbdVar.l;
                    }
                    sb.append(j3);
                    hashMap.put(sb.toString(), bbdVar);
                }
            }
        }
        HashMap hashMap2 = l;
        Iterator it = hashMap2.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            if (!hashMap.containsKey(entry.getKey())) {
                dbd dbdVar = (dbd) entry.getValue();
                bm.r(dbdVar.g);
                if (dbdVar.f != 0) {
                    ConnectionsManager.getInstance(dbdVar.a).cancelRequest(dbdVar.f, true);
                }
                it.remove();
            }
        }
        for (Map.Entry entry2 : hashMap.entrySet()) {
            if (!hashMap2.containsKey(entry2.getKey())) {
                bbd bbdVar2 = (bbd) entry2.getValue();
                int i3 = bbdVar2.b;
                long j5 = bbdVar2.l;
                if (bbdVar2.o) {
                    j2 = bbdVar2.n;
                } else {
                    j2 = 0;
                }
                dbd dbdVar2 = new dbd(j5, i3, j2);
                dbdVar2.d = bbdVar2.s;
                hashMap2.put((String) entry2.getKey(), dbdVar2);
                bm.g3(dbdVar2.g, dbdVar2.e * 1000);
            }
        }
    }

    public static boolean G(bbd bbdVar) {
        if (bbdVar.i && !bbdVar.k && ij7.s1(bbdVar.b).n4.w0.f) {
            return true;
        }
        return false;
    }

    public static void a(bbd bbdVar, String str, String str2) {
        if (!TextUtils.equals(bbdVar.q, str) || !TextUtils.equals(bbdVar.r, str2)) {
            bbdVar.q = str;
            bbdVar.r = str2;
            TLRPC.TL_messageMediaWidget tL_messageMediaWidget = bbdVar.t;
            if (tL_messageMediaWidget != null) {
                tL_messageMediaWidget.chat_data = str;
                tL_messageMediaWidget.public_data = str2;
                tL_messageMediaWidget.public_data_hash = bbdVar.s;
            }
            kbd kbdVar = bbdVar.v;
            if (kbdVar != null) {
                kbdVar.i(f(str, str2));
            }
        }
    }

    public static void b() {
        ArrayList arrayList = h;
        if (!arrayList.isEmpty() && A()) {
            ArrayList arrayList2 = new ArrayList(arrayList);
            int size = arrayList2.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList2.get(i2);
                i2++;
                bm.f3((Runnable) obj);
            }
        }
    }

    public static int c(String str, kbd kbdVar, int i2) {
        bbd bbdVar;
        int i3;
        int i4;
        int i5;
        if (m(str)) {
            bbdVar = (bbd) a.get(str);
        } else {
            bbdVar = null;
        }
        int i6 = 0;
        if (bbdVar == null) {
            return 0;
        }
        if (bbdVar.f > 0) {
            return bm.M(Math.max(50, Math.min(600, i3)));
        }
        if (kbdVar != null && Math.abs(kbdVar.j - i2) <= 1) {
            i4 = kbdVar.h;
        } else {
            i4 = 0;
        }
        if (i4 > 0) {
            return Math.min(bm.M(600.0f), Math.max(bm.M(50.0f), i4));
        }
        cbd cbdVar = (cbd) b.get(bbdVar.a());
        if (cbdVar != null) {
            int e2 = e(i2);
            synchronized (cbdVar) {
                ArrayList arrayList = cbdVar.a;
                int size = arrayList.size();
                int i7 = Integer.MAX_VALUE;
                i5 = 0;
                int i8 = 0;
                while (i8 < size) {
                    Object obj = arrayList.get(i8);
                    i8++;
                    int[] iArr = (int[]) obj;
                    int abs = Math.abs(iArr[0] - e2);
                    if (abs < i7) {
                        i5 = iArr[1];
                        i7 = abs;
                    }
                }
            }
            i6 = i5;
        }
        if (i6 <= 0) {
            i6 = 160;
        }
        return bm.M(Math.max(50, Math.min(600, i6)));
    }

    public static String d(bbd bbdVar) {
        TLRPC.User user;
        try {
            JSONObject jSONObject = new JSONObject();
            boolean z = bbdVar.h;
            boolean z2 = bbdVar.i;
            jSONObject.put("isCopy", z);
            jSONObject.put("canQuery", z2);
            jSONObject.put("backgroundQuery", bbdVar.j);
            jSONObject.put("preview", bbdVar.k);
            jSONObject.put("wallet", G(bbdVar));
            Object obj = bbdVar.m;
            if (obj != null) {
                jSONObject.put("chatType", obj);
            }
            if (bbdVar.o) {
                jSONObject.put("surface", "profile");
            }
            if (z2) {
                user = wkc.h(bbdVar.b).f();
            } else {
                user = null;
            }
            if (user != null) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("id", user.id);
                if (!TextUtils.isEmpty(user.first_name)) {
                    jSONObject2.put("firstName", user.first_name);
                }
                if (!TextUtils.isEmpty(user.last_name)) {
                    jSONObject2.put("lastName", user.last_name);
                }
                String p = klc.p(user);
                if (!TextUtils.isEmpty(p)) {
                    jSONObject2.put("username", p);
                }
                jSONObject2.put("isPremium", user.premium);
                jSONObject.put("viewer", jSONObject2);
            }
            return jSONObject.toString();
        } catch (Exception unused) {
            return "{}";
        }
    }

    public static int e(int i2) {
        return Math.round(i2 / bm.p);
    }

    public static String f(String str, String str2) {
        try {
            JSONObject jSONObject = new JSONObject();
            Object obj = str;
            if (str == null) {
                obj = JSONObject.NULL;
            }
            jSONObject.put("chatData", obj);
            Object obj2 = str2;
            if (str2 == null) {
                obj2 = JSONObject.NULL;
            }
            jSONObject.put("publicData", obj2);
            return jSONObject.toString();
        } catch (Exception unused) {
            return "{}";
        }
    }

    public static bbd g(kbd kbdVar) {
        if (kbdVar == null) {
            return null;
        }
        return (bbd) a.get(kbdVar.a);
    }

    public static kbd h(String str) {
        bbd bbdVar;
        String str2;
        if (m(str)) {
            bbdVar = (bbd) a.get(str);
        } else {
            bbdVar = null;
        }
        if (bbdVar == null || z.a()) {
            return null;
        }
        synchronized (bbdVar) {
            kbd kbdVar = bbdVar.v;
            if (kbdVar == null) {
                String str3 = bbdVar.u;
                if (str3 == null) {
                    str3 = l(bbdVar.g);
                    bbdVar.u = str3;
                }
                if (str3 == null) {
                    return null;
                }
                kbd kbdVar2 = new kbd(a.b, bbdVar.a, bbdVar.u);
                try {
                    str2 = fi6.D0().y.toLanguageTag();
                } catch (Exception unused) {
                    str2 = null;
                }
                kbdVar2.s = str2;
                kbdVar2.t = null;
                int i2 = bbdVar.b;
                long j2 = bbdVar.n;
                long j3 = 0;
                if (j2 != 0) {
                    j3 = j2 ^ ((i2 + 1) << 56);
                }
                kbdVar2.A = j3;
                String d2 = d(bbdVar);
                if (d2 != null) {
                    kbdVar2.v = d2;
                }
                kbdVar2.i(f(bbdVar.q, bbdVar.r));
                kbdVar2.d = m;
                bbdVar.v = kbdVar2;
                kbdVar = kbdVar2;
            }
            return kbdVar;
        }
    }

    public static void i() {
        JSONObject jSONObject;
        String str;
        bm.r(e);
        HashMap hashMap = d;
        if (hashMap.isEmpty()) {
            return;
        }
        for (bbd bbdVar : hashMap.values()) {
            JSONObject jSONObject2 = (JSONObject) c.get(bbdVar.a());
            if (jSONObject2 != null) {
                jSONObject = jSONObject2.optJSONObject("local");
            } else {
                jSONObject = null;
            }
            if (jSONObject != null && jSONObject.length() != 0) {
                str = jSONObject.toString();
            } else {
                str = "";
            }
            String str2 = str;
            wl7 a0 = wl7.a0(bbdVar.b);
            a0.a.b(new de7(a0, str2, bbdVar.c, bbdVar.d, (byte) 10));
        }
        hashMap.clear();
    }

    public static String j(String str, kbd kbdVar, int i2) {
        bbd bbdVar;
        int[] iArr = null;
        if (m(str)) {
            bbdVar = (bbd) a.get(str);
        } else {
            bbdVar = null;
        }
        if (bbdVar == null) {
            return "none";
        }
        if (bbdVar.f > 0) {
            return "anchor " + bbdVar.f;
        } else if (kbdVar != null && Math.abs(kbdVar.j - i2) <= 1 && kbdVar.h > 0) {
            return "frame";
        } else {
            cbd cbdVar = (cbd) b.get(bbdVar.a());
            if (cbdVar != null) {
                int e2 = e(i2);
                synchronized (cbdVar) {
                    ArrayList arrayList = cbdVar.a;
                    int size = arrayList.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj = arrayList.get(i3);
                        i3++;
                        int[] iArr2 = (int[]) obj;
                        if (iArr == null || Math.abs(iArr2[0] - e2) < Math.abs(iArr[0] - e2)) {
                            iArr = iArr2;
                        }
                    }
                }
            }
            if (iArr != null && iArr[1] > 0) {
                if (iArr[0] == e(i2)) {
                    return "cache";
                }
                return "cache of width " + iArr[0];
            }
            return "placeholder";
        }
    }

    public static cbd k(String str) {
        ConcurrentHashMap concurrentHashMap = b;
        cbd cbdVar = (cbd) concurrentHashMap.get(str);
        if (cbdVar == null) {
            cbd cbdVar2 = new cbd();
            cbd cbdVar3 = (cbd) concurrentHashMap.putIfAbsent(str, cbdVar2);
            if (cbdVar3 == null) {
                return cbdVar2;
            }
            return cbdVar3;
        }
        return cbdVar;
    }

    public static String l(byte[] bArr) {
        boolean z;
        InputStream inflaterInputStream;
        String str;
        if (bArr == null) {
            return null;
        }
        if (bArr.length >= 2 && (bArr[0] & 255) == 31 && (bArr[1] & 255) == 139) {
            z = true;
        } else {
            z = false;
        }
        try {
            if (z) {
                inflaterInputStream = new GZIPInputStream(new ByteArrayInputStream(bArr));
            } else {
                inflaterInputStream = new InflaterInputStream(new ByteArrayInputStream(bArr));
            }
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(bArr.length << 2);
            try {
                byte[] bArr2 = new byte[8192];
                while (true) {
                    int read = inflaterInputStream.read(bArr2);
                    if (read == -1) {
                        break;
                    }
                    byteArrayOutputStream.write(bArr2, 0, read);
                }
                if (o21.a) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("widget payload: ");
                    if (z) {
                        str = "gzip";
                    } else {
                        str = "zlib";
                    }
                    sb.append(str);
                    sb.append(", ");
                    sb.append(bArr.length);
                    sb.append(" -> ");
                    sb.append(byteArrayOutputStream.size());
                    sb.append(" bytes");
                    zf4.b(sb.toString());
                }
                String str2 = new String(byteArrayOutputStream.toByteArray(), StandardCharsets.UTF_8);
                byteArrayOutputStream.close();
                inflaterInputStream.close();
                return str2;
            } catch (Throwable th) {
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (Exception e2) {
            zf4.g(e2, true);
            return null;
        }
    }

    public static boolean m(String str) {
        if (str != null && str.startsWith("tg-widget:")) {
            return true;
        }
        return false;
    }

    public static TL_iv.RichMessage n(String str) {
        TL_iv.pageBlockEmbed pageblockembed = new TL_iv.pageBlockEmbed();
        pageblockembed.url = str;
        pageblockembed.html = "";
        TL_iv.PageCaption pageCaption = new TL_iv.PageCaption();
        pageblockembed.caption = pageCaption;
        pageCaption.text = new TL_iv.textEmpty();
        pageblockembed.caption.credit = new TL_iv.textEmpty();
        TL_iv.RichMessage richMessage = new TL_iv.RichMessage();
        richMessage.blocks.add(pageblockembed);
        return richMessage;
    }

    public static void o() {
        while (true) {
            ArrayList arrayList = g;
            if (arrayList.size() < 3 && !j) {
                ArrayList arrayList2 = f;
                long j2 = Long.MAX_VALUE;
                bbd bbdVar = null;
                for (int size = arrayList2.size() - 1; size >= 0; size--) {
                    bbd bbdVar2 = (bbd) arrayList2.get(size);
                    if (bbdVar2.B) {
                        long j3 = 9223372036854775806L;
                        for (bbd bbdVar3 : a.values()) {
                            if (bbdVar3.z != 0 && bbdVar3.b == bbdVar2.b && bbdVar3.c == bbdVar2.c) {
                                j3 = Math.min(j3, Math.abs(bbdVar3.d - bbdVar2.d));
                            }
                        }
                        if (j3 < j2) {
                            bbdVar = bbdVar2;
                            j2 = j3;
                        }
                    }
                }
                if (bbdVar != null) {
                    arrayList2.remove(bbdVar);
                    kbd kbdVar = bbdVar.v;
                    if (kbdVar != null && !bbdVar.L && bbdVar.z <= 0) {
                        String j4 = j(bbdVar.a, kbdVar, bbdVar.M);
                        if (j4.equals("placeholder") || j4.startsWith("cache of width")) {
                            kbdVar.m(bbdVar.M);
                            if (kbdVar.r == null) {
                                kbdVar.k(vbd.a(null, bbdVar.N));
                            }
                            if (!kbdVar.n) {
                                arrayList.add(bbdVar);
                                B(bbdVar);
                                bm.g3(bbdVar.O, 4000L);
                            }
                        }
                    }
                } else {
                    return;
                }
            } else {
                return;
            }
        }
    }

    public static gv9 p(ArrayList arrayList) {
        int size = arrayList.size();
        gv9 gv9Var = null;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            gv9 gv9Var2 = (gv9) obj;
            if (gv9Var == null || gv9Var2.f0 > gv9Var.f0) {
                gv9Var = gv9Var2;
            }
        }
        return gv9Var;
    }

    public static void q(boolean z) {
        boolean z2;
        if (j == z) {
            return;
        }
        j = z;
        for (bbd bbdVar : a.values()) {
            kbd kbdVar = bbdVar.v;
            if (kbdVar != null && kbdVar.o != z) {
                kbdVar.o = z;
                z zVar = kbdVar.e;
                if (zVar != null) {
                    if (kbdVar.m && !z) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    zVar.g(z2);
                }
            }
        }
        if (z) {
            i();
        } else {
            o();
        }
        F();
    }

    public static void r(kbd kbdVar) {
        bbd g2 = g(kbdVar);
        if (g2 == null) {
            return;
        }
        g2.z = Math.max(0, g2.z - 1);
        g2.A = System.currentTimeMillis();
        E();
        i();
        F();
    }

    public static void s(bbd bbdVar) {
        bm.r(bbdVar.O);
        if (!g.remove(bbdVar)) {
            return;
        }
        E();
        o();
    }

    public static void t(int i2, String str, long j2) {
        for (bbd bbdVar : a.values()) {
            if (bbdVar.o && bbdVar.b == i2 && bbdVar.n == j2) {
                a(bbdVar, D(str), bbdVar.r);
            }
        }
    }

    public static void u(kbd kbdVar) {
        boolean z;
        bbd g2 = g(kbdVar);
        if (g2 == null) {
            return;
        }
        g2.z++;
        g2.A = System.currentTimeMillis();
        boolean z2 = j;
        if (kbdVar.o != z2) {
            kbdVar.o = z2;
            z zVar = kbdVar.e;
            if (zVar != null) {
                if (kbdVar.m && !z2) {
                    z = true;
                } else {
                    z = false;
                }
                zVar.g(z);
            }
        }
        if (g2.B) {
            B(g2);
        } else {
            g2.C = true;
        }
        E();
        F();
    }

    public static void v(int i2) {
        bm.f3(new ox0(i2, (byte) 17));
    }

    public static String w(int i2, TLRPC.BotInlineResult botInlineResult) {
        TLRPC.TL_botInlineMessageWidget tL_botInlineMessageWidget = (TLRPC.TL_botInlineMessageWidget) botInlineResult.send_message;
        StringBuilder l2 = ms9.l(i2, "tg-widget:preview/", "/");
        l2.append(botInlineResult.query_id);
        l2.append("/");
        l2.append(botInlineResult.id);
        l2.append("/");
        l2.append(Arrays.hashCode(tL_botInlineMessageWidget.payload));
        String sb = l2.toString();
        ConcurrentHashMap concurrentHashMap = a;
        if (!concurrentHashMap.containsKey(sb)) {
            TLRPC.TL_messageMediaWidget tL_messageMediaWidget = new TLRPC.TL_messageMediaWidget();
            tL_messageMediaWidget.width = tL_botInlineMessageWidget.width;
            tL_messageMediaWidget.height = tL_botInlineMessageWidget.height;
            tL_messageMediaWidget.payload = tL_botInlineMessageWidget.payload;
            tL_messageMediaWidget.public_data = tL_botInlineMessageWidget.public_data;
            tL_messageMediaWidget.public_data_hash = tL_botInlineMessageWidget.public_data_hash;
            tL_messageMediaWidget.chat_data = tL_botInlineMessageWidget.chat_data;
            tL_messageMediaWidget.widget_id = tL_botInlineMessageWidget.widget_id;
            bbd bbdVar = new bbd(sb, i2, 0L, 0, 0L, tL_messageMediaWidget, true);
            bbdVar.B = true;
            concurrentHashMap.putIfAbsent(sb, bbdVar);
        }
        return sb;
    }

    public static void x(bbd bbdVar, kbd kbdVar, long j2, TLRPC.WidgetQueryType widgetQueryType, byte[] bArr) {
        boolean[] zArr = new boolean[1];
        int[] iArr = new int[1];
        qg7 qg7Var = new qg7(zArr, ConnectionsManager.getInstance(bbdVar.b), iArr, kbdVar, j2, (byte) 24);
        z(bbdVar, widgetQueryType, bArr, iArr, new so3(zArr, qg7Var, kbdVar, j2));
        bm.g3(qg7Var, 30000L);
    }

    public static void y(String str, Set set) {
        Iterator it = set.iterator();
        while (it.hasNext()) {
            if (((String) it.next()).startsWith(str)) {
                it.remove();
            }
        }
    }

    public static void z(bbd bbdVar, TLRPC.WidgetQueryType widgetQueryType, byte[] bArr, int[] iArr, so3 so3Var) {
        boolean z;
        TLRPC.TL_messages_getBotWidgetQueryAnswer tL_messages_getBotWidgetQueryAnswer;
        if ((widgetQueryType instanceof TLRPC.TL_widgetQueryTypeData) && !((TLRPC.TL_widgetQueryTypeData) widgetQueryType).with_wallet) {
            z = true;
        } else {
            z = false;
        }
        int i2 = bbdVar.b;
        boolean z2 = k[i2];
        if (z2 && !z) {
            TLRPC.TL_error tL_error = new TLRPC.TL_error();
            tL_error.code = 400;
            tL_error.text = "WIDGET_QUERY_TYPE_UNSUPPORTED";
            bm.f3(new i8d(so3Var, tL_error, (byte) 8));
        } else if (bbdVar.o) {
            TL_bots.getProfileWidgetQueryAnswer getprofilewidgetqueryanswer = new TL_bots.getProfileWidgetQueryAnswer();
            getprofilewidgetqueryanswer.bot = ij7.s1(i2).o1(bbdVar.n);
            getprofilewidgetqueryanswer.query_type = widgetQueryType;
            getprofilewidgetqueryanswer.data = bArr;
            iArr[0] = ConnectionsManager.getInstance(i2).sendRequestTyped(getprofilewidgetqueryanswer, new tc((byte) 0), new c9b(so3Var, (byte) 16));
        } else {
            if (z2) {
                tL_messages_getBotWidgetQueryAnswer = new TLRPC.TL_messages_getBotWidgetQueryAnswer_layer233();
            } else {
                tL_messages_getBotWidgetQueryAnswer = new TLRPC.TL_messages_getBotWidgetQueryAnswer();
            }
            tL_messages_getBotWidgetQueryAnswer.peer = ij7.s1(i2).j1(bbdVar.c);
            tL_messages_getBotWidgetQueryAnswer.msg_id = bbdVar.d;
            tL_messages_getBotWidgetQueryAnswer.query_type = widgetQueryType;
            tL_messages_getBotWidgetQueryAnswer.data = bArr;
            iArr[0] = ConnectionsManager.getInstance(i2).sendRequestTyped(tL_messages_getBotWidgetQueryAnswer, new tc((byte) 0), new ta5(z2, bbdVar, widgetQueryType, bArr, iArr, so3Var));
        }
    }
}
