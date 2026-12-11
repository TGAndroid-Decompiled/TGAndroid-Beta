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
public abstract class j9d {
    public static boolean i;
    public static boolean j;
    public static final ConcurrentHashMap a = new ConcurrentHashMap();
    public static final ConcurrentHashMap b = new ConcurrentHashMap();
    public static final HashMap c = new HashMap();
    public static final HashMap d = new HashMap();
    public static final fta e = new fta((byte) 26);
    public static final ArrayList f = new ArrayList();
    public static final ArrayList g = new ArrayList();
    public static final ArrayList h = new ArrayList();
    public static final boolean[] k = new boolean[4];
    public static final HashMap l = new HashMap();
    public static final wcf m = new wcf((byte) 29);

    public static boolean A() {
        for (g9d g9dVar : a.values()) {
            q9d q9dVar = g9dVar.v;
            au9 au9Var = g9dVar.y;
            if (g9dVar.z != 0 && q9dVar != null && au9Var != null && !g9dVar.L && !q9dVar.e()) {
                String j2 = j(g9dVar.a, q9dVar, au9Var.v0());
                if (j2.equals("placeholder") || j2.startsWith("cache of width")) {
                    return false;
                }
            }
        }
        return true;
    }

    public static void B(g9d g9dVar) {
        q9d q9dVar = g9dVar.v;
        if (g9dVar.L) {
            if (g9dVar.D >= 2) {
                return;
            }
            g9dVar.L = false;
            q9dVar.n();
        }
        q9dVar.a();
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
        for (g9d g9dVar : a.values()) {
            if (g9dVar.v != null && g9dVar.z == 0 && !g.contains(g9dVar)) {
                arrayList.add(g9dVar);
            }
        }
        Collections.sort(arrayList, new ama((byte) 21));
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            q9d q9dVar = ((g9d) arrayList.get(i2)).v;
            if (i2 >= 4) {
                q9dVar.n();
            }
            if (i2 >= 12 && q9dVar.e == null) {
                q9dVar.f = null;
            }
        }
    }

    public static void F() {
        long j2;
        q9d q9dVar;
        StringBuilder sb;
        long j3;
        HashMap hashMap = new HashMap();
        for (g9d g9dVar : a.values()) {
            long j4 = g9dVar.l;
            boolean z = g9dVar.o;
            if (j4 != 0 || z) {
                if (!g9dVar.k && g9dVar.z != 0 && !j && (q9dVar = g9dVar.v) != null && q9dVar.e != null && q9dVar.z) {
                    int i2 = g9dVar.b;
                    if (z) {
                        sb = new StringBuilder();
                        sb.append(i2);
                        sb.append("/bot");
                        j3 = g9dVar.n;
                    } else {
                        sb = new StringBuilder();
                        sb.append(i2);
                        sb.append("/");
                        j3 = g9dVar.l;
                    }
                    sb.append(j3);
                    hashMap.put(sb.toString(), g9dVar);
                }
            }
        }
        HashMap hashMap2 = l;
        Iterator it = hashMap2.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            if (!hashMap.containsKey(entry.getKey())) {
                i9d i9dVar = (i9d) entry.getValue();
                am.r(i9dVar.g);
                if (i9dVar.f != 0) {
                    ConnectionsManager.getInstance(i9dVar.a).cancelRequest(i9dVar.f, true);
                }
                it.remove();
            }
        }
        for (Map.Entry entry2 : hashMap.entrySet()) {
            if (!hashMap2.containsKey(entry2.getKey())) {
                g9d g9dVar2 = (g9d) entry2.getValue();
                int i3 = g9dVar2.b;
                long j5 = g9dVar2.l;
                if (g9dVar2.o) {
                    j2 = g9dVar2.n;
                } else {
                    j2 = 0;
                }
                i9d i9dVar2 = new i9d(j5, i3, j2);
                i9dVar2.d = g9dVar2.s;
                hashMap2.put((String) entry2.getKey(), i9dVar2);
                am.g3(i9dVar2.g, i9dVar2.e * 1000);
            }
        }
    }

    public static boolean G(g9d g9dVar) {
        if (g9dVar.i && !g9dVar.k && li7.s1(g9dVar.b).n4.w0.f) {
            return true;
        }
        return false;
    }

    public static void a(g9d g9dVar, String str, String str2) {
        if (!TextUtils.equals(g9dVar.q, str) || !TextUtils.equals(g9dVar.r, str2)) {
            g9dVar.q = str;
            g9dVar.r = str2;
            TLRPC.TL_messageMediaWidget tL_messageMediaWidget = g9dVar.t;
            if (tL_messageMediaWidget != null) {
                tL_messageMediaWidget.chat_data = str;
                tL_messageMediaWidget.public_data = str2;
                tL_messageMediaWidget.public_data_hash = g9dVar.s;
            }
            q9d q9dVar = g9dVar.v;
            if (q9dVar != null) {
                q9dVar.i(f(str, str2));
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
                am.f3((Runnable) obj);
            }
        }
    }

    public static int c(String str, q9d q9dVar, int i2) {
        g9d g9dVar;
        int i3;
        int i4;
        int i5;
        if (m(str)) {
            g9dVar = (g9d) a.get(str);
        } else {
            g9dVar = null;
        }
        int i6 = 0;
        if (g9dVar == null) {
            return 0;
        }
        if (g9dVar.f > 0) {
            return am.M(Math.max(50, Math.min(600, i3)));
        }
        if (q9dVar != null && Math.abs(q9dVar.j - i2) <= 1) {
            i4 = q9dVar.h;
        } else {
            i4 = 0;
        }
        if (i4 > 0) {
            return Math.min(am.M(600.0f), Math.max(am.M(50.0f), i4));
        }
        h9d h9dVar = (h9d) b.get(g9dVar.a());
        if (h9dVar != null) {
            int e2 = e(i2);
            synchronized (h9dVar) {
                ArrayList arrayList = h9dVar.a;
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
        return am.M(Math.max(50, Math.min(600, i6)));
    }

    public static String d(g9d g9dVar) {
        TLRPC.User user;
        try {
            JSONObject jSONObject = new JSONObject();
            boolean z = g9dVar.h;
            boolean z2 = g9dVar.i;
            jSONObject.put("isCopy", z);
            jSONObject.put("canQuery", z2);
            jSONObject.put("backgroundQuery", g9dVar.j);
            jSONObject.put("preview", g9dVar.k);
            jSONObject.put("wallet", G(g9dVar));
            Object obj = g9dVar.m;
            if (obj != null) {
                jSONObject.put("chatType", obj);
            }
            if (g9dVar.o) {
                jSONObject.put("surface", "profile");
            }
            if (z2) {
                user = djc.h(g9dVar.b).f();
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
                String p = rjc.p(user);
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
        return Math.round(i2 / am.p);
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

    public static g9d g(q9d q9dVar) {
        if (q9dVar == null) {
            return null;
        }
        return (g9d) a.get(q9dVar.a);
    }

    public static q9d h(String str) {
        g9d g9dVar;
        String str2;
        if (m(str)) {
            g9dVar = (g9d) a.get(str);
        } else {
            g9dVar = null;
        }
        if (g9dVar == null || z.a()) {
            return null;
        }
        synchronized (g9dVar) {
            q9d q9dVar = g9dVar.v;
            if (q9dVar == null) {
                String str3 = g9dVar.u;
                if (str3 == null) {
                    str3 = l(g9dVar.g);
                    g9dVar.u = str3;
                }
                if (str3 == null) {
                    return null;
                }
                q9d q9dVar2 = new q9d(a.b, g9dVar.a, g9dVar.u);
                try {
                    str2 = jh6.D0().y.toLanguageTag();
                } catch (Exception unused) {
                    str2 = null;
                }
                q9dVar2.s = str2;
                q9dVar2.t = null;
                int i2 = g9dVar.b;
                long j2 = g9dVar.n;
                long j3 = 0;
                if (j2 != 0) {
                    j3 = j2 ^ ((i2 + 1) << 56);
                }
                q9dVar2.A = j3;
                String d2 = d(g9dVar);
                if (d2 != null) {
                    q9dVar2.v = d2;
                }
                q9dVar2.i(f(g9dVar.q, g9dVar.r));
                q9dVar2.d = m;
                g9dVar.v = q9dVar2;
                q9dVar = q9dVar2;
            }
            return q9dVar;
        }
    }

    public static void i() {
        JSONObject jSONObject;
        String str;
        am.r(e);
        HashMap hashMap = d;
        if (hashMap.isEmpty()) {
            return;
        }
        for (g9d g9dVar : hashMap.values()) {
            JSONObject jSONObject2 = (JSONObject) c.get(g9dVar.a());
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
            zk7 a0 = zk7.a0(g9dVar.b);
            a0.a.b(new gd7(a0, str2, g9dVar.c, g9dVar.d, (byte) 14));
        }
        hashMap.clear();
    }

    public static String j(String str, q9d q9dVar, int i2) {
        g9d g9dVar;
        int[] iArr = null;
        if (m(str)) {
            g9dVar = (g9d) a.get(str);
        } else {
            g9dVar = null;
        }
        if (g9dVar == null) {
            return "none";
        }
        if (g9dVar.f > 0) {
            return "anchor " + g9dVar.f;
        } else if (q9dVar != null && Math.abs(q9dVar.j - i2) <= 1 && q9dVar.h > 0) {
            return "frame";
        } else {
            h9d h9dVar = (h9d) b.get(g9dVar.a());
            if (h9dVar != null) {
                int e2 = e(i2);
                synchronized (h9dVar) {
                    ArrayList arrayList = h9dVar.a;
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

    public static h9d k(String str) {
        ConcurrentHashMap concurrentHashMap = b;
        h9d h9dVar = (h9d) concurrentHashMap.get(str);
        if (h9dVar == null) {
            h9d h9dVar2 = new h9d();
            h9d h9dVar3 = (h9d) concurrentHashMap.putIfAbsent(str, h9dVar2);
            if (h9dVar3 == null) {
                return h9dVar2;
            }
            return h9dVar3;
        }
        return h9dVar;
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
                    lf4.b(sb.toString());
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
            lf4.g(e2, true);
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
                g9d g9dVar = null;
                for (int size = arrayList2.size() - 1; size >= 0; size--) {
                    g9d g9dVar2 = (g9d) arrayList2.get(size);
                    if (g9dVar2.B) {
                        long j3 = 9223372036854775806L;
                        for (g9d g9dVar3 : a.values()) {
                            if (g9dVar3.z != 0 && g9dVar3.b == g9dVar2.b && g9dVar3.c == g9dVar2.c) {
                                j3 = Math.min(j3, Math.abs(g9dVar3.d - g9dVar2.d));
                            }
                        }
                        if (j3 < j2) {
                            g9dVar = g9dVar2;
                            j2 = j3;
                        }
                    }
                }
                if (g9dVar != null) {
                    arrayList2.remove(g9dVar);
                    q9d q9dVar = g9dVar.v;
                    if (q9dVar != null && !g9dVar.L && g9dVar.z <= 0) {
                        String j4 = j(g9dVar.a, q9dVar, g9dVar.M);
                        if (j4.equals("placeholder") || j4.startsWith("cache of width")) {
                            q9dVar.m(g9dVar.M);
                            if (q9dVar.r == null) {
                                q9dVar.k(bad.a(null, g9dVar.N));
                            }
                            if (!q9dVar.n) {
                                arrayList.add(g9dVar);
                                B(g9dVar);
                                am.g3(g9dVar.O, 4000L);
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

    public static au9 p(ArrayList arrayList) {
        int size = arrayList.size();
        au9 au9Var = null;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            au9 au9Var2 = (au9) obj;
            if (au9Var == null || au9Var2.f0 > au9Var.f0) {
                au9Var = au9Var2;
            }
        }
        return au9Var;
    }

    public static void q(boolean z) {
        boolean z2;
        if (j == z) {
            return;
        }
        j = z;
        for (g9d g9dVar : a.values()) {
            q9d q9dVar = g9dVar.v;
            if (q9dVar != null && q9dVar.o != z) {
                q9dVar.o = z;
                z zVar = q9dVar.e;
                if (zVar != null) {
                    if (q9dVar.m && !z) {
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

    public static void r(q9d q9dVar) {
        g9d g2 = g(q9dVar);
        if (g2 == null) {
            return;
        }
        g2.z = Math.max(0, g2.z - 1);
        g2.A = System.currentTimeMillis();
        E();
        i();
        F();
    }

    public static void s(g9d g9dVar) {
        am.r(g9dVar.O);
        if (!g.remove(g9dVar)) {
            return;
        }
        E();
        o();
    }

    public static void t(int i2, String str, long j2) {
        for (g9d g9dVar : a.values()) {
            if (g9dVar.o && g9dVar.b == i2 && g9dVar.n == j2) {
                a(g9dVar, D(str), g9dVar.r);
            }
        }
    }

    public static void u(q9d q9dVar) {
        boolean z;
        g9d g2 = g(q9dVar);
        if (g2 == null) {
            return;
        }
        g2.z++;
        g2.A = System.currentTimeMillis();
        boolean z2 = j;
        if (q9dVar.o != z2) {
            q9dVar.o = z2;
            z zVar = q9dVar.e;
            if (zVar != null) {
                if (q9dVar.m && !z2) {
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
        am.f3(new ox0(i2, (byte) 16));
    }

    public static String w(int i2, TLRPC.BotInlineResult botInlineResult) {
        TLRPC.TL_botInlineMessageWidget tL_botInlineMessageWidget = (TLRPC.TL_botInlineMessageWidget) botInlineResult.send_message;
        StringBuilder m2 = gp9.m(i2, "tg-widget:preview/", "/");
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
            g9d g9dVar = new g9d(sb, i2, 0L, 0, 0L, tL_messageMediaWidget, true);
            g9dVar.B = true;
            concurrentHashMap.putIfAbsent(sb, g9dVar);
        }
        return sb;
    }

    public static void x(g9d g9dVar, q9d q9dVar, long j2, TLRPC.WidgetQueryType widgetQueryType, byte[] bArr) {
        boolean[] zArr = new boolean[1];
        int[] iArr = new int[1];
        tf7 tf7Var = new tf7(zArr, ConnectionsManager.getInstance(g9dVar.b), iArr, q9dVar, j2, (byte) 24);
        z(g9dVar, widgetQueryType, bArr, iArr, new fo3(zArr, tf7Var, q9dVar, j2));
        am.g3(tf7Var, 30000L);
    }

    public static void y(String str, Set set) {
        Iterator it = set.iterator();
        while (it.hasNext()) {
            if (((String) it.next()).startsWith(str)) {
                it.remove();
            }
        }
    }

    public static void z(g9d g9dVar, TLRPC.WidgetQueryType widgetQueryType, byte[] bArr, int[] iArr, fo3 fo3Var) {
        boolean z;
        TLRPC.TL_messages_getBotWidgetQueryAnswer tL_messages_getBotWidgetQueryAnswer;
        if ((widgetQueryType instanceof TLRPC.TL_widgetQueryTypeData) && !((TLRPC.TL_widgetQueryTypeData) widgetQueryType).with_wallet) {
            z = true;
        } else {
            z = false;
        }
        int i2 = g9dVar.b;
        boolean z2 = k[i2];
        if (z2 && !z) {
            TLRPC.TL_error tL_error = new TLRPC.TL_error();
            tL_error.code = 400;
            tL_error.text = "WIDGET_QUERY_TYPE_UNSUPPORTED";
            am.f3(new m6d(fo3Var, tL_error, (byte) 8));
        } else if (g9dVar.o) {
            TL_bots.getProfileWidgetQueryAnswer getprofilewidgetqueryanswer = new TL_bots.getProfileWidgetQueryAnswer();
            getprofilewidgetqueryanswer.bot = li7.s1(i2).o1(g9dVar.n);
            getprofilewidgetqueryanswer.query_type = widgetQueryType;
            getprofilewidgetqueryanswer.data = bArr;
            iArr[0] = ConnectionsManager.getInstance(i2).sendRequestTyped(getprofilewidgetqueryanswer, new sc((byte) 0), new p7b(fo3Var, (byte) 16));
        } else {
            if (z2) {
                tL_messages_getBotWidgetQueryAnswer = new TLRPC.TL_messages_getBotWidgetQueryAnswer_layer233();
            } else {
                tL_messages_getBotWidgetQueryAnswer = new TLRPC.TL_messages_getBotWidgetQueryAnswer();
            }
            tL_messages_getBotWidgetQueryAnswer.peer = li7.s1(i2).j1(g9dVar.c);
            tL_messages_getBotWidgetQueryAnswer.msg_id = g9dVar.d;
            tL_messages_getBotWidgetQueryAnswer.query_type = widgetQueryType;
            tL_messages_getBotWidgetQueryAnswer.data = bArr;
            iArr[0] = ConnectionsManager.getInstance(i2).sendRequestTyped(tL_messages_getBotWidgetQueryAnswer, new sc((byte) 0), new ca5(z2, g9dVar, widgetQueryType, bArr, iArr, fo3Var));
        }
    }
}
