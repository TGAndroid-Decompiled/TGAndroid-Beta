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
public abstract class c7d {
    public static boolean i;
    public static boolean j;
    public static final ConcurrentHashMap a = new ConcurrentHashMap();
    public static final ConcurrentHashMap b = new ConcurrentHashMap();
    public static final HashMap c = new HashMap();
    public static final HashMap d = new HashMap();
    public static final hya e = new hya((byte) 23);
    public static final ArrayList f = new ArrayList();
    public static final ArrayList g = new ArrayList();
    public static final ArrayList h = new ArrayList();
    public static final boolean[] k = new boolean[4];
    public static final HashMap l = new HashMap();
    public static final raf m = new raf((byte) 29);

    public static boolean A() {
        for (y6d y6dVar : a.values()) {
            j7d j7dVar = y6dVar.v;
            xr9 xr9Var = y6dVar.y;
            if (y6dVar.z != 0 && j7dVar != null && xr9Var != null && !y6dVar.L && !j7dVar.e()) {
                String j2 = j(y6dVar.a, j7dVar, xr9Var.v0());
                if (j2.equals("placeholder") || j2.startsWith("cache of width")) {
                    return false;
                }
            }
        }
        return true;
    }

    public static void B(y6d y6dVar) {
        j7d j7dVar = y6dVar.v;
        if (y6dVar.L) {
            if (y6dVar.D >= 2) {
                return;
            }
            y6dVar.L = false;
            j7dVar.n();
        }
        j7dVar.a();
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
        for (y6d y6dVar : a.values()) {
            if (y6dVar.v != null && y6dVar.z == 0 && !g.contains(y6dVar)) {
                arrayList.add(y6dVar);
            }
        }
        Collections.sort(arrayList, new ysa((byte) 18));
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            j7d j7dVar = ((y6d) arrayList.get(i2)).v;
            if (i2 >= 4) {
                j7dVar.n();
            }
            if (i2 >= 12 && j7dVar.e == null) {
                j7dVar.f = null;
            }
        }
    }

    public static void F() {
        long j2;
        j7d j7dVar;
        StringBuilder sb;
        long j3;
        HashMap hashMap = new HashMap();
        for (y6d y6dVar : a.values()) {
            long j4 = y6dVar.l;
            boolean z = y6dVar.o;
            if (j4 != 0 || z) {
                if (!y6dVar.k && y6dVar.z != 0 && !j && (j7dVar = y6dVar.v) != null && j7dVar.e != null && j7dVar.z) {
                    int i2 = y6dVar.b;
                    if (z) {
                        sb = new StringBuilder();
                        sb.append(i2);
                        sb.append("/bot");
                        j3 = y6dVar.n;
                    } else {
                        sb = new StringBuilder();
                        sb.append(i2);
                        sb.append("/");
                        j3 = y6dVar.l;
                    }
                    sb.append(j3);
                    hashMap.put(sb.toString(), y6dVar);
                }
            }
        }
        HashMap hashMap2 = l;
        Iterator it = hashMap2.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            if (!hashMap.containsKey(entry.getKey())) {
                b7d b7dVar = (b7d) entry.getValue();
                ol.r(b7dVar.g);
                if (b7dVar.f != 0) {
                    ConnectionsManager.getInstance(b7dVar.a).cancelRequest(b7dVar.f, true);
                }
                it.remove();
            }
        }
        for (Map.Entry entry2 : hashMap.entrySet()) {
            if (!hashMap2.containsKey(entry2.getKey())) {
                y6d y6dVar2 = (y6d) entry2.getValue();
                int i3 = y6dVar2.b;
                long j5 = y6dVar2.l;
                if (y6dVar2.o) {
                    j2 = y6dVar2.n;
                } else {
                    j2 = 0;
                }
                b7d b7dVar2 = new b7d(j5, i3, j2);
                b7dVar2.d = y6dVar2.s;
                hashMap2.put((String) entry2.getKey(), b7dVar2);
                ol.e3(b7dVar2.g, b7dVar2.e * 1000);
            }
        }
    }

    public static boolean G(y6d y6dVar) {
        if (y6dVar.i && !y6dVar.k && zg7.s1(y6dVar.b).l4.v0.f) {
            return true;
        }
        return false;
    }

    public static void a(y6d y6dVar, String str, String str2) {
        if (!TextUtils.equals(y6dVar.q, str) || !TextUtils.equals(y6dVar.r, str2)) {
            y6dVar.q = str;
            y6dVar.r = str2;
            TLRPC.TL_messageMediaWidget tL_messageMediaWidget = y6dVar.t;
            if (tL_messageMediaWidget != null) {
                tL_messageMediaWidget.chat_data = str;
                tL_messageMediaWidget.public_data = str2;
                tL_messageMediaWidget.public_data_hash = y6dVar.s;
            }
            j7d j7dVar = y6dVar.v;
            if (j7dVar != null) {
                j7dVar.i(f(str, str2));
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
                ol.d3((Runnable) obj);
            }
        }
    }

    public static int c(String str, j7d j7dVar, int i2) {
        y6d y6dVar;
        int i3;
        int i4;
        int i5;
        if (m(str)) {
            y6dVar = (y6d) a.get(str);
        } else {
            y6dVar = null;
        }
        int i6 = 0;
        if (y6dVar == null) {
            return 0;
        }
        if (y6dVar.f > 0) {
            return ol.M(Math.max(50, Math.min(600, i3)));
        }
        if (j7dVar != null && Math.abs(j7dVar.j - i2) <= 1) {
            i4 = j7dVar.h;
        } else {
            i4 = 0;
        }
        if (i4 > 0) {
            return Math.min(ol.M(600.0f), Math.max(ol.M(50.0f), i4));
        }
        z6d z6dVar = (z6d) b.get(y6dVar.a());
        if (z6dVar != null) {
            int e2 = e(i2);
            synchronized (z6dVar) {
                ArrayList arrayList = z6dVar.a;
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
        return ol.M(Math.max(50, Math.min(600, i6)));
    }

    public static String d(y6d y6dVar) {
        TLRPC.User user;
        try {
            JSONObject jSONObject = new JSONObject();
            boolean z = y6dVar.h;
            boolean z2 = y6dVar.i;
            jSONObject.put("isCopy", z);
            jSONObject.put("canQuery", z2);
            jSONObject.put("backgroundQuery", y6dVar.j);
            jSONObject.put("preview", y6dVar.k);
            jSONObject.put("wallet", G(y6dVar));
            Object obj = y6dVar.m;
            if (obj != null) {
                jSONObject.put("chatType", obj);
            }
            if (y6dVar.o) {
                jSONObject.put("surface", "profile");
            }
            if (z2) {
                user = ygc.h(y6dVar.b).f();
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
                String p = mhc.p(user);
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
        return Math.round(i2 / ol.p);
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

    public static y6d g(j7d j7dVar) {
        if (j7dVar == null) {
            return null;
        }
        return (y6d) a.get(j7dVar.a);
    }

    public static j7d h(String str) {
        y6d y6dVar;
        String str2;
        if (m(str)) {
            y6dVar = (y6d) a.get(str);
        } else {
            y6dVar = null;
        }
        if (y6dVar == null || z.a()) {
            return null;
        }
        synchronized (y6dVar) {
            j7d j7dVar = y6dVar.v;
            if (j7dVar == null) {
                String str3 = y6dVar.u;
                if (str3 == null) {
                    str3 = l(y6dVar.g);
                    y6dVar.u = str3;
                }
                if (str3 == null) {
                    return null;
                }
                j7d j7dVar2 = new j7d(a.b, y6dVar.a, y6dVar.u);
                try {
                    str2 = pf6.D0().y.toLanguageTag();
                } catch (Exception unused) {
                    str2 = null;
                }
                j7dVar2.s = str2;
                j7dVar2.t = null;
                int i2 = y6dVar.b;
                long j2 = y6dVar.n;
                long j3 = 0;
                if (j2 != 0) {
                    j3 = j2 ^ ((i2 + 1) << 56);
                }
                j7dVar2.A = j3;
                String d2 = d(y6dVar);
                if (d2 != null) {
                    j7dVar2.v = d2;
                }
                j7dVar2.i(f(y6dVar.q, y6dVar.r));
                j7dVar2.d = m;
                y6dVar.v = j7dVar2;
                j7dVar = j7dVar2;
            }
            return j7dVar;
        }
    }

    public static void i() {
        JSONObject jSONObject;
        String str;
        ol.r(e);
        HashMap hashMap = d;
        if (hashMap.isEmpty()) {
            return;
        }
        for (y6d y6dVar : hashMap.values()) {
            JSONObject jSONObject2 = (JSONObject) c.get(y6dVar.a());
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
            pj7 a0 = pj7.a0(y6dVar.b);
            a0.a.c(new ub7(a0, str2, y6dVar.c, y6dVar.d, (byte) 14));
        }
        hashMap.clear();
    }

    public static String j(String str, j7d j7dVar, int i2) {
        y6d y6dVar;
        int[] iArr = null;
        if (m(str)) {
            y6dVar = (y6d) a.get(str);
        } else {
            y6dVar = null;
        }
        if (y6dVar == null) {
            return "none";
        }
        if (y6dVar.f > 0) {
            return "anchor " + y6dVar.f;
        } else if (j7dVar != null && Math.abs(j7dVar.j - i2) <= 1 && j7dVar.h > 0) {
            return "frame";
        } else {
            z6d z6dVar = (z6d) b.get(y6dVar.a());
            if (z6dVar != null) {
                int e2 = e(i2);
                synchronized (z6dVar) {
                    ArrayList arrayList = z6dVar.a;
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

    public static z6d k(String str) {
        ConcurrentHashMap concurrentHashMap = b;
        z6d z6dVar = (z6d) concurrentHashMap.get(str);
        if (z6dVar == null) {
            z6d z6dVar2 = new z6d();
            z6d z6dVar3 = (z6d) concurrentHashMap.putIfAbsent(str, z6dVar2);
            if (z6dVar3 == null) {
                return z6dVar2;
            }
            return z6dVar3;
        }
        return z6dVar;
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
                if (d21.a) {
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
                    ve4.b(sb.toString());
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
            ve4.g(e2, true);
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
                y6d y6dVar = null;
                for (int size = arrayList2.size() - 1; size >= 0; size--) {
                    y6d y6dVar2 = (y6d) arrayList2.get(size);
                    if (y6dVar2.B) {
                        long j3 = 9223372036854775806L;
                        for (y6d y6dVar3 : a.values()) {
                            if (y6dVar3.z != 0 && y6dVar3.b == y6dVar2.b && y6dVar3.c == y6dVar2.c) {
                                j3 = Math.min(j3, Math.abs(y6dVar3.d - y6dVar2.d));
                            }
                        }
                        if (j3 < j2) {
                            y6dVar = y6dVar2;
                            j2 = j3;
                        }
                    }
                }
                if (y6dVar != null) {
                    arrayList2.remove(y6dVar);
                    j7d j7dVar = y6dVar.v;
                    if (j7dVar != null && !y6dVar.L && y6dVar.z <= 0) {
                        String j4 = j(y6dVar.a, j7dVar, y6dVar.M);
                        if (j4.equals("placeholder") || j4.startsWith("cache of width")) {
                            j7dVar.m(y6dVar.M);
                            if (j7dVar.r == null) {
                                j7dVar.k(v7d.a(null, y6dVar.N));
                            }
                            if (!j7dVar.n) {
                                arrayList.add(y6dVar);
                                B(y6dVar);
                                ol.e3(y6dVar.O, 4000L);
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

    public static xr9 p(ArrayList arrayList) {
        int size = arrayList.size();
        xr9 xr9Var = null;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            xr9 xr9Var2 = (xr9) obj;
            if (xr9Var == null || xr9Var2.f0 > xr9Var.f0) {
                xr9Var = xr9Var2;
            }
        }
        return xr9Var;
    }

    public static void q(boolean z) {
        boolean z2;
        if (j == z) {
            return;
        }
        j = z;
        for (y6d y6dVar : a.values()) {
            j7d j7dVar = y6dVar.v;
            if (j7dVar != null && j7dVar.o != z) {
                j7dVar.o = z;
                z zVar = j7dVar.e;
                if (zVar != null) {
                    if (j7dVar.m && !z) {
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

    public static void r(j7d j7dVar) {
        y6d g2 = g(j7dVar);
        if (g2 == null) {
            return;
        }
        g2.z = Math.max(0, g2.z - 1);
        g2.A = System.currentTimeMillis();
        E();
        i();
        F();
    }

    public static void s(y6d y6dVar) {
        ol.r(y6dVar.O);
        if (!g.remove(y6dVar)) {
            return;
        }
        E();
        o();
    }

    public static void t(int i2, String str, long j2) {
        for (y6d y6dVar : a.values()) {
            if (y6dVar.o && y6dVar.b == i2 && y6dVar.n == j2) {
                a(y6dVar, D(str), y6dVar.r);
            }
        }
    }

    public static void u(j7d j7dVar) {
        boolean z;
        y6d g2 = g(j7dVar);
        if (g2 == null) {
            return;
        }
        g2.z++;
        g2.A = System.currentTimeMillis();
        boolean z2 = j;
        if (j7dVar.o != z2) {
            j7dVar.o = z2;
            z zVar = j7dVar.e;
            if (zVar != null) {
                if (j7dVar.m && !z2) {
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
        ol.d3(new dx0(i2, (byte) 15));
    }

    public static String w(int i2, TLRPC.BotInlineResult botInlineResult) {
        TLRPC.TL_botInlineMessageWidget tL_botInlineMessageWidget = (TLRPC.TL_botInlineMessageWidget) botInlineResult.send_message;
        StringBuilder m2 = dn9.m(i2, "tg-widget:preview/", "/");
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
            y6d y6dVar = new y6d(sb, i2, 0L, 0, 0L, tL_messageMediaWidget, true);
            y6dVar.B = true;
            concurrentHashMap.putIfAbsent(sb, y6dVar);
        }
        return sb;
    }

    public static void x(y6d y6dVar, j7d j7dVar, long j2, TLRPC.WidgetQueryType widgetQueryType, byte[] bArr) {
        boolean[] zArr = new boolean[1];
        int[] iArr = new int[1];
        he7 he7Var = new he7(zArr, ConnectionsManager.getInstance(y6dVar.b), iArr, j7dVar, j2, (byte) 24);
        z(y6dVar, widgetQueryType, bArr, iArr, new xn3(zArr, he7Var, j7dVar, j2));
        ol.e3(he7Var, 30000L);
    }

    public static void y(String str, Set set) {
        Iterator it = set.iterator();
        while (it.hasNext()) {
            if (((String) it.next()).startsWith(str)) {
                it.remove();
            }
        }
    }

    public static void z(y6d y6dVar, TLRPC.WidgetQueryType widgetQueryType, byte[] bArr, int[] iArr, xn3 xn3Var) {
        boolean z;
        TLRPC.TL_messages_getBotWidgetQueryAnswer tL_messages_getBotWidgetQueryAnswer;
        if ((widgetQueryType instanceof TLRPC.TL_widgetQueryTypeData) && !((TLRPC.TL_widgetQueryTypeData) widgetQueryType).with_wallet) {
            z = true;
        } else {
            z = false;
        }
        int i2 = y6dVar.b;
        boolean z2 = k[i2];
        if (z2 && !z) {
            TLRPC.TL_error tL_error = new TLRPC.TL_error();
            tL_error.code = 400;
            tL_error.text = "WIDGET_QUERY_TYPE_UNSUPPORTED";
            ol.d3(new qzc(xn3Var, tL_error, (byte) 17));
        } else if (y6dVar.o) {
            TL_bots.getProfileWidgetQueryAnswer getprofilewidgetqueryanswer = new TL_bots.getProfileWidgetQueryAnswer();
            getprofilewidgetqueryanswer.bot = zg7.s1(i2).o1(y6dVar.n);
            getprofilewidgetqueryanswer.query_type = widgetQueryType;
            getprofilewidgetqueryanswer.data = bArr;
            iArr[0] = ConnectionsManager.getInstance(i2).sendRequestTyped(getprofilewidgetqueryanswer, new pc((byte) 0), new aab(xn3Var, (byte) 15));
        } else {
            if (z2) {
                tL_messages_getBotWidgetQueryAnswer = new TLRPC.TL_messages_getBotWidgetQueryAnswer_layer233();
            } else {
                tL_messages_getBotWidgetQueryAnswer = new TLRPC.TL_messages_getBotWidgetQueryAnswer();
            }
            tL_messages_getBotWidgetQueryAnswer.peer = zg7.s1(i2).j1(y6dVar.c);
            tL_messages_getBotWidgetQueryAnswer.msg_id = y6dVar.d;
            tL_messages_getBotWidgetQueryAnswer.query_type = widgetQueryType;
            tL_messages_getBotWidgetQueryAnswer.data = bArr;
            iArr[0] = ConnectionsManager.getInstance(i2).sendRequestTyped(tL_messages_getBotWidgetQueryAnswer, new pc((byte) 0), new j85(z2, y6dVar, widgetQueryType, bArr, iArr, xn3Var));
        }
    }
}
