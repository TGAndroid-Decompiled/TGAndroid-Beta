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
public abstract class s9d {
    public static boolean i;
    public static boolean j;
    public static final ConcurrentHashMap a = new ConcurrentHashMap();
    public static final ConcurrentHashMap b = new ConcurrentHashMap();
    public static final HashMap c = new HashMap();
    public static final HashMap d = new HashMap();
    public static final mta e = new mta((byte) 26);
    public static final ArrayList f = new ArrayList();
    public static final ArrayList g = new ArrayList();
    public static final ArrayList h = new ArrayList();
    public static final boolean[] k = new boolean[4];
    public static final HashMap l = new HashMap();
    public static final edf m = new edf((byte) 29);

    public static boolean A() {
        for (p9d p9dVar : a.values()) {
            y9d y9dVar = p9dVar.v;
            iu9 iu9Var = p9dVar.y;
            if (p9dVar.z != 0 && y9dVar != null && iu9Var != null && !p9dVar.L && !y9dVar.e()) {
                String j2 = j(p9dVar.a, y9dVar, iu9Var.v0());
                if (j2.equals("placeholder") || j2.startsWith("cache of width")) {
                    return false;
                }
            }
        }
        return true;
    }

    public static void B(p9d p9dVar) {
        y9d y9dVar = p9dVar.v;
        if (p9dVar.L) {
            if (p9dVar.D >= 2) {
                return;
            }
            p9dVar.L = false;
            y9dVar.n();
        }
        y9dVar.a();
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
        for (p9d p9dVar : a.values()) {
            if (p9dVar.v != null && p9dVar.z == 0 && !g.contains(p9dVar)) {
                arrayList.add(p9dVar);
            }
        }
        Collections.sort(arrayList, new hma((byte) 21));
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            y9d y9dVar = ((p9d) arrayList.get(i2)).v;
            if (i2 >= 4) {
                y9dVar.n();
            }
            if (i2 >= 12 && y9dVar.e == null) {
                y9dVar.f = null;
            }
        }
    }

    public static void F() {
        long j2;
        y9d y9dVar;
        StringBuilder sb;
        long j3;
        HashMap hashMap = new HashMap();
        for (p9d p9dVar : a.values()) {
            long j4 = p9dVar.l;
            boolean z = p9dVar.o;
            if (j4 != 0 || z) {
                if (!p9dVar.k && p9dVar.z != 0 && !j && (y9dVar = p9dVar.v) != null && y9dVar.e != null && y9dVar.z) {
                    int i2 = p9dVar.b;
                    if (z) {
                        sb = new StringBuilder();
                        sb.append(i2);
                        sb.append("/bot");
                        j3 = p9dVar.n;
                    } else {
                        sb = new StringBuilder();
                        sb.append(i2);
                        sb.append("/");
                        j3 = p9dVar.l;
                    }
                    sb.append(j3);
                    hashMap.put(sb.toString(), p9dVar);
                }
            }
        }
        HashMap hashMap2 = l;
        Iterator it = hashMap2.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            if (!hashMap.containsKey(entry.getKey())) {
                r9d r9dVar = (r9d) entry.getValue();
                bm.r(r9dVar.g);
                if (r9dVar.f != 0) {
                    ConnectionsManager.getInstance(r9dVar.a).cancelRequest(r9dVar.f, true);
                }
                it.remove();
            }
        }
        for (Map.Entry entry2 : hashMap.entrySet()) {
            if (!hashMap2.containsKey(entry2.getKey())) {
                p9d p9dVar2 = (p9d) entry2.getValue();
                int i3 = p9dVar2.b;
                long j5 = p9dVar2.l;
                if (p9dVar2.o) {
                    j2 = p9dVar2.n;
                } else {
                    j2 = 0;
                }
                r9d r9dVar2 = new r9d(j5, i3, j2);
                r9dVar2.d = p9dVar2.s;
                hashMap2.put((String) entry2.getKey(), r9dVar2);
                bm.g3(r9dVar2.g, r9dVar2.e * 1000);
            }
        }
    }

    public static boolean G(p9d p9dVar) {
        if (p9dVar.i && !p9dVar.k && xi7.s1(p9dVar.b).n4.x0.f) {
            return true;
        }
        return false;
    }

    public static void a(p9d p9dVar, String str, String str2) {
        if (!TextUtils.equals(p9dVar.q, str) || !TextUtils.equals(p9dVar.r, str2)) {
            p9dVar.q = str;
            p9dVar.r = str2;
            TLRPC.TL_messageMediaWidget tL_messageMediaWidget = p9dVar.t;
            if (tL_messageMediaWidget != null) {
                tL_messageMediaWidget.chat_data = str;
                tL_messageMediaWidget.public_data = str2;
                tL_messageMediaWidget.public_data_hash = p9dVar.s;
            }
            y9d y9dVar = p9dVar.v;
            if (y9dVar != null) {
                y9dVar.i(f(str, str2));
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

    public static int c(String str, y9d y9dVar, int i2) {
        p9d p9dVar;
        int i3;
        int i4;
        int i5;
        if (m(str)) {
            p9dVar = (p9d) a.get(str);
        } else {
            p9dVar = null;
        }
        int i6 = 0;
        if (p9dVar == null) {
            return 0;
        }
        if (p9dVar.f > 0) {
            return bm.M(Math.max(50, Math.min(600, i3)));
        }
        if (y9dVar != null && Math.abs(y9dVar.j - i2) <= 1) {
            i4 = y9dVar.h;
        } else {
            i4 = 0;
        }
        if (i4 > 0) {
            return Math.min(bm.M(600.0f), Math.max(bm.M(50.0f), i4));
        }
        q9d q9dVar = (q9d) b.get(p9dVar.a());
        if (q9dVar != null) {
            int e2 = e(i2);
            synchronized (q9dVar) {
                ArrayList arrayList = q9dVar.a;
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

    public static String d(p9d p9dVar) {
        TLRPC.User user;
        try {
            JSONObject jSONObject = new JSONObject();
            boolean z = p9dVar.h;
            boolean z2 = p9dVar.i;
            jSONObject.put("isCopy", z);
            jSONObject.put("canQuery", z2);
            jSONObject.put("backgroundQuery", p9dVar.j);
            jSONObject.put("preview", p9dVar.k);
            jSONObject.put("wallet", G(p9dVar));
            Object obj = p9dVar.m;
            if (obj != null) {
                jSONObject.put("chatType", obj);
            }
            if (p9dVar.o) {
                jSONObject.put("surface", "profile");
            }
            if (z2) {
                user = njc.h(p9dVar.b).f();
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
                String p = bkc.p(user);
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

    public static p9d g(y9d y9dVar) {
        if (y9dVar == null) {
            return null;
        }
        return (p9d) a.get(y9dVar.a);
    }

    public static y9d h(String str) {
        p9d p9dVar;
        String str2;
        if (m(str)) {
            p9dVar = (p9d) a.get(str);
        } else {
            p9dVar = null;
        }
        if (p9dVar == null || z.a()) {
            return null;
        }
        synchronized (p9dVar) {
            y9d y9dVar = p9dVar.v;
            if (y9dVar == null) {
                String str3 = p9dVar.u;
                if (str3 == null) {
                    str3 = l(p9dVar.g);
                    p9dVar.u = str3;
                }
                if (str3 == null) {
                    return null;
                }
                y9d y9dVar2 = new y9d(a.b, p9dVar.a, p9dVar.u);
                try {
                    str2 = kh6.D0().y.toLanguageTag();
                } catch (Exception unused) {
                    str2 = null;
                }
                y9dVar2.s = str2;
                y9dVar2.t = null;
                int i2 = p9dVar.b;
                long j2 = p9dVar.n;
                long j3 = 0;
                if (j2 != 0) {
                    j3 = j2 ^ ((i2 + 1) << 56);
                }
                y9dVar2.A = j3;
                String d2 = d(p9dVar);
                if (d2 != null) {
                    y9dVar2.v = d2;
                }
                y9dVar2.i(f(p9dVar.q, p9dVar.r));
                y9dVar2.d = m;
                p9dVar.v = y9dVar2;
                y9dVar = y9dVar2;
            }
            return y9dVar;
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
        for (p9d p9dVar : hashMap.values()) {
            JSONObject jSONObject2 = (JSONObject) c.get(p9dVar.a());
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
            ml7 a0 = ml7.a0(p9dVar.b);
            a0.a.b(new sd7(a0, str2, p9dVar.c, p9dVar.d, (byte) 14));
        }
        hashMap.clear();
    }

    public static String j(String str, y9d y9dVar, int i2) {
        p9d p9dVar;
        int[] iArr = null;
        if (m(str)) {
            p9dVar = (p9d) a.get(str);
        } else {
            p9dVar = null;
        }
        if (p9dVar == null) {
            return "none";
        }
        if (p9dVar.f > 0) {
            return "anchor " + p9dVar.f;
        } else if (y9dVar != null && Math.abs(y9dVar.j - i2) <= 1 && y9dVar.h > 0) {
            return "frame";
        } else {
            q9d q9dVar = (q9d) b.get(p9dVar.a());
            if (q9dVar != null) {
                int e2 = e(i2);
                synchronized (q9dVar) {
                    ArrayList arrayList = q9dVar.a;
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

    public static q9d k(String str) {
        ConcurrentHashMap concurrentHashMap = b;
        q9d q9dVar = (q9d) concurrentHashMap.get(str);
        if (q9dVar == null) {
            q9d q9dVar2 = new q9d();
            q9d q9dVar3 = (q9d) concurrentHashMap.putIfAbsent(str, q9dVar2);
            if (q9dVar3 == null) {
                return q9dVar2;
            }
            return q9dVar3;
        }
        return q9dVar;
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
                    mf4.b(sb.toString());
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
            mf4.g(e2, true);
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
                p9d p9dVar = null;
                for (int size = arrayList2.size() - 1; size >= 0; size--) {
                    p9d p9dVar2 = (p9d) arrayList2.get(size);
                    if (p9dVar2.B) {
                        long j3 = 9223372036854775806L;
                        for (p9d p9dVar3 : a.values()) {
                            if (p9dVar3.z != 0 && p9dVar3.b == p9dVar2.b && p9dVar3.c == p9dVar2.c) {
                                j3 = Math.min(j3, Math.abs(p9dVar3.d - p9dVar2.d));
                            }
                        }
                        if (j3 < j2) {
                            p9dVar = p9dVar2;
                            j2 = j3;
                        }
                    }
                }
                if (p9dVar != null) {
                    arrayList2.remove(p9dVar);
                    y9d y9dVar = p9dVar.v;
                    if (y9dVar != null && !p9dVar.L && p9dVar.z <= 0) {
                        String j4 = j(p9dVar.a, y9dVar, p9dVar.M);
                        if (j4.equals("placeholder") || j4.startsWith("cache of width")) {
                            y9dVar.m(p9dVar.M);
                            if (y9dVar.r == null) {
                                y9dVar.k(jad.a(null, p9dVar.N));
                            }
                            if (!y9dVar.n) {
                                arrayList.add(p9dVar);
                                B(p9dVar);
                                bm.g3(p9dVar.O, 4000L);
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

    public static iu9 p(ArrayList arrayList) {
        int size = arrayList.size();
        iu9 iu9Var = null;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            iu9 iu9Var2 = (iu9) obj;
            if (iu9Var == null || iu9Var2.f0 > iu9Var.f0) {
                iu9Var = iu9Var2;
            }
        }
        return iu9Var;
    }

    public static void q(boolean z) {
        boolean z2;
        if (j == z) {
            return;
        }
        j = z;
        for (p9d p9dVar : a.values()) {
            y9d y9dVar = p9dVar.v;
            if (y9dVar != null && y9dVar.o != z) {
                y9dVar.o = z;
                z zVar = y9dVar.e;
                if (zVar != null) {
                    if (y9dVar.m && !z) {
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

    public static void r(y9d y9dVar) {
        p9d g2 = g(y9dVar);
        if (g2 == null) {
            return;
        }
        g2.z = Math.max(0, g2.z - 1);
        g2.A = System.currentTimeMillis();
        E();
        i();
        F();
    }

    public static void s(p9d p9dVar) {
        bm.r(p9dVar.O);
        if (!g.remove(p9dVar)) {
            return;
        }
        E();
        o();
    }

    public static void t(int i2, String str, long j2) {
        for (p9d p9dVar : a.values()) {
            if (p9dVar.o && p9dVar.b == i2 && p9dVar.n == j2) {
                a(p9dVar, D(str), p9dVar.r);
            }
        }
    }

    public static void u(y9d y9dVar) {
        boolean z;
        p9d g2 = g(y9dVar);
        if (g2 == null) {
            return;
        }
        g2.z++;
        g2.A = System.currentTimeMillis();
        boolean z2 = j;
        if (y9dVar.o != z2) {
            y9dVar.o = z2;
            z zVar = y9dVar.e;
            if (zVar != null) {
                if (y9dVar.m && !z2) {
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
        bm.f3(new ox0(i2, (byte) 16));
    }

    public static String w(int i2, TLRPC.BotInlineResult botInlineResult) {
        TLRPC.TL_botInlineMessageWidget tL_botInlineMessageWidget = (TLRPC.TL_botInlineMessageWidget) botInlineResult.send_message;
        StringBuilder m2 = op9.m(i2, "tg-widget:preview/", "/");
        m2.append(botInlineResult.query_id);
        m2.append("/");
        m2.append(botInlineResult.id);
        m2.append("/");
        m2.append(Arrays.hashCode(tL_botInlineMessageWidget.payload));
        String sb = m2.toString();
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
            p9d p9dVar = new p9d(sb, i2, 0L, 0, 0L, tL_messageMediaWidget, true);
            p9dVar.B = true;
            concurrentHashMap.putIfAbsent(sb, p9dVar);
        }
        return sb;
    }

    public static void x(p9d p9dVar, y9d y9dVar, long j2, TLRPC.WidgetQueryType widgetQueryType, byte[] bArr) {
        boolean[] zArr = new boolean[1];
        int[] iArr = new int[1];
        gg7 gg7Var = new gg7(zArr, ConnectionsManager.getInstance(p9dVar.b), iArr, y9dVar, j2, (byte) 24);
        z(p9dVar, widgetQueryType, bArr, iArr, new go3(zArr, gg7Var, y9dVar, j2));
        bm.g3(gg7Var, 30000L);
    }

    public static void y(String str, Set set) {
        Iterator it = set.iterator();
        while (it.hasNext()) {
            if (((String) it.next()).startsWith(str)) {
                it.remove();
            }
        }
    }

    public static void z(p9d p9dVar, TLRPC.WidgetQueryType widgetQueryType, byte[] bArr, int[] iArr, go3 go3Var) {
        boolean z;
        TLRPC.TL_messages_getBotWidgetQueryAnswer tL_messages_getBotWidgetQueryAnswer;
        if ((widgetQueryType instanceof TLRPC.TL_widgetQueryTypeData) && !((TLRPC.TL_widgetQueryTypeData) widgetQueryType).with_wallet) {
            z = true;
        } else {
            z = false;
        }
        int i2 = p9dVar.b;
        boolean z2 = k[i2];
        if (z2 && !z) {
            TLRPC.TL_error tL_error = new TLRPC.TL_error();
            tL_error.code = 400;
            tL_error.text = "WIDGET_QUERY_TYPE_UNSUPPORTED";
            bm.f3(new w6d(go3Var, tL_error, (byte) 8));
        } else if (p9dVar.o) {
            TL_bots.getProfileWidgetQueryAnswer getprofilewidgetqueryanswer = new TL_bots.getProfileWidgetQueryAnswer();
            getprofilewidgetqueryanswer.bot = xi7.s1(i2).o1(p9dVar.n);
            getprofilewidgetqueryanswer.query_type = widgetQueryType;
            getprofilewidgetqueryanswer.data = bArr;
            iArr[0] = ConnectionsManager.getInstance(i2).sendRequestTyped(getprofilewidgetqueryanswer, new tc((byte) 0), new u7b(go3Var, (byte) 16));
        } else {
            if (z2) {
                tL_messages_getBotWidgetQueryAnswer = new TLRPC.TL_messages_getBotWidgetQueryAnswer_layer233();
            } else {
                tL_messages_getBotWidgetQueryAnswer = new TLRPC.TL_messages_getBotWidgetQueryAnswer();
            }
            tL_messages_getBotWidgetQueryAnswer.peer = xi7.s1(i2).j1(p9dVar.c);
            tL_messages_getBotWidgetQueryAnswer.msg_id = p9dVar.d;
            tL_messages_getBotWidgetQueryAnswer.query_type = widgetQueryType;
            tL_messages_getBotWidgetQueryAnswer.data = bArr;
            iArr[0] = ConnectionsManager.getInstance(i2).sendRequestTyped(tL_messages_getBotWidgetQueryAnswer, new tc((byte) 0), new da5(z2, p9dVar, widgetQueryType, bArr, iArr, go3Var));
        }
    }
}
