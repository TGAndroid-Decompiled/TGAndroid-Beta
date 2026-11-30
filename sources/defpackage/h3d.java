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
public abstract class h3d {
    public static boolean i;
    public static boolean j;
    public static final ConcurrentHashMap a = new ConcurrentHashMap();
    public static final ConcurrentHashMap b = new ConcurrentHashMap();
    public static final HashMap c = new HashMap();
    public static final HashMap d = new HashMap();
    public static final bva e = new bva((byte) 22);
    public static final ArrayList f = new ArrayList();
    public static final ArrayList g = new ArrayList();
    public static final ArrayList h = new ArrayList();
    public static final boolean[] k = new boolean[4];
    public static final HashMap l = new HashMap();
    public static final w6f m = new w6f((byte) 29);

    public static boolean A() {
        for (e3d e3dVar : a.values()) {
            n3d n3dVar = e3dVar.v;
            vo9 vo9Var = e3dVar.y;
            if (e3dVar.z != 0 && n3dVar != null && vo9Var != null && !e3dVar.L && !n3dVar.e()) {
                String j2 = j(e3dVar.a, n3dVar, vo9Var.t0());
                if (j2.equals("placeholder") || j2.startsWith("cache of width")) {
                    return false;
                }
            }
        }
        return true;
    }

    public static void B(e3d e3dVar) {
        n3d n3dVar = e3dVar.v;
        if (e3dVar.L) {
            if (e3dVar.D >= 2) {
                return;
            }
            e3dVar.L = false;
            n3dVar.n();
        }
        n3dVar.a();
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
        for (e3d e3dVar : a.values()) {
            if (e3dVar.v != null && e3dVar.z == 0 && !g.contains(e3dVar)) {
                arrayList.add(e3dVar);
            }
        }
        Collections.sort(arrayList, new spa((byte) 18));
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            n3d n3dVar = ((e3d) arrayList.get(i2)).v;
            if (i2 >= 4) {
                n3dVar.n();
            }
            if (i2 >= 12 && n3dVar.e == null) {
                n3dVar.f = null;
            }
        }
    }

    public static void F() {
        long j2;
        n3d n3dVar;
        StringBuilder sb;
        long j3;
        HashMap hashMap = new HashMap();
        for (e3d e3dVar : a.values()) {
            long j4 = e3dVar.l;
            boolean z = e3dVar.o;
            if (j4 != 0 || z) {
                if (!e3dVar.k && e3dVar.z != 0 && !j && (n3dVar = e3dVar.v) != null && n3dVar.e != null && n3dVar.z) {
                    int i2 = e3dVar.b;
                    if (z) {
                        sb = new StringBuilder();
                        sb.append(i2);
                        sb.append("/bot");
                        j3 = e3dVar.n;
                    } else {
                        sb = new StringBuilder();
                        sb.append(i2);
                        sb.append("/");
                        j3 = e3dVar.l;
                    }
                    sb.append(j3);
                    hashMap.put(sb.toString(), e3dVar);
                }
            }
        }
        HashMap hashMap2 = l;
        Iterator it = hashMap2.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            if (!hashMap.containsKey(entry.getKey())) {
                g3d g3dVar = (g3d) entry.getValue();
                gl.r(g3dVar.g);
                if (g3dVar.f != 0) {
                    ConnectionsManager.getInstance(g3dVar.a).cancelRequest(g3dVar.f, true);
                }
                it.remove();
            }
        }
        for (Map.Entry entry2 : hashMap.entrySet()) {
            if (!hashMap2.containsKey(entry2.getKey())) {
                e3d e3dVar2 = (e3d) entry2.getValue();
                int i3 = e3dVar2.b;
                long j5 = e3dVar2.l;
                if (e3dVar2.o) {
                    j2 = e3dVar2.n;
                } else {
                    j2 = 0;
                }
                g3d g3dVar2 = new g3d(j5, i3, j2);
                g3dVar2.d = e3dVar2.s;
                hashMap2.put((String) entry2.getKey(), g3dVar2);
                gl.e3(g3dVar2.g, g3dVar2.e * 1000);
            }
        }
    }

    public static boolean G(e3d e3dVar) {
        if (e3dVar.i && !e3dVar.k && ce7.s1(e3dVar.b).l4.v0.f) {
            return true;
        }
        return false;
    }

    public static void a(e3d e3dVar, String str, String str2) {
        if (!TextUtils.equals(e3dVar.q, str) || !TextUtils.equals(e3dVar.r, str2)) {
            e3dVar.q = str;
            e3dVar.r = str2;
            TLRPC.TL_messageMediaWidget tL_messageMediaWidget = e3dVar.t;
            if (tL_messageMediaWidget != null) {
                tL_messageMediaWidget.chat_data = str;
                tL_messageMediaWidget.public_data = str2;
                tL_messageMediaWidget.public_data_hash = e3dVar.s;
            }
            n3d n3dVar = e3dVar.v;
            if (n3dVar != null) {
                n3dVar.i(f(str, str2));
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
                gl.d3((Runnable) obj);
            }
        }
    }

    public static int c(String str, n3d n3dVar, int i2) {
        e3d e3dVar;
        int i3;
        int i4;
        int i5;
        if (m(str)) {
            e3dVar = (e3d) a.get(str);
        } else {
            e3dVar = null;
        }
        int i6 = 0;
        if (e3dVar == null) {
            return 0;
        }
        if (e3dVar.f > 0) {
            return gl.M(Math.max(50, Math.min(600, i3)));
        }
        if (n3dVar != null && Math.abs(n3dVar.j - i2) <= 1) {
            i4 = n3dVar.h;
        } else {
            i4 = 0;
        }
        if (i4 > 0) {
            return Math.min(gl.M(600.0f), Math.max(gl.M(50.0f), i4));
        }
        f3d f3dVar = (f3d) b.get(e3dVar.a());
        if (f3dVar != null) {
            int e2 = e(i2);
            synchronized (f3dVar) {
                ArrayList arrayList = f3dVar.a;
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
        return gl.M(Math.max(50, Math.min(600, i6)));
    }

    public static String d(e3d e3dVar) {
        TLRPC.User user;
        try {
            JSONObject jSONObject = new JSONObject();
            boolean z = e3dVar.h;
            boolean z2 = e3dVar.i;
            jSONObject.put("isCopy", z);
            jSONObject.put("canQuery", z2);
            jSONObject.put("backgroundQuery", e3dVar.j);
            jSONObject.put("preview", e3dVar.k);
            jSONObject.put("wallet", G(e3dVar));
            Object obj = e3dVar.m;
            if (obj != null) {
                jSONObject.put("chatType", obj);
            }
            if (e3dVar.o) {
                jSONObject.put("surface", "profile");
            }
            if (z2) {
                user = pdc.h(e3dVar.b).f();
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
                String p = cec.p(user);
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
        return Math.round(i2 / gl.p);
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

    public static e3d g(n3d n3dVar) {
        if (n3dVar == null) {
            return null;
        }
        return (e3d) a.get(n3dVar.a);
    }

    public static n3d h(String str) {
        e3d e3dVar;
        String str2;
        if (m(str)) {
            e3dVar = (e3d) a.get(str);
        } else {
            e3dVar = null;
        }
        if (e3dVar == null || z.a()) {
            return null;
        }
        synchronized (e3dVar) {
            n3d n3dVar = e3dVar.v;
            if (n3dVar == null) {
                String str3 = e3dVar.u;
                if (str3 == null) {
                    str3 = l(e3dVar.g);
                    e3dVar.u = str3;
                }
                if (str3 == null) {
                    return null;
                }
                n3d n3dVar2 = new n3d(a.b, e3dVar.a, e3dVar.u);
                try {
                    str2 = sc6.D0().y.toLanguageTag();
                } catch (Exception unused) {
                    str2 = null;
                }
                n3dVar2.s = str2;
                n3dVar2.t = null;
                int i2 = e3dVar.b;
                long j2 = e3dVar.n;
                long j3 = 0;
                if (j2 != 0) {
                    j3 = j2 ^ ((i2 + 1) << 56);
                }
                n3dVar2.A = j3;
                String d2 = d(e3dVar);
                if (d2 != null) {
                    n3dVar2.v = d2;
                }
                n3dVar2.i(f(e3dVar.q, e3dVar.r));
                n3dVar2.d = m;
                e3dVar.v = n3dVar2;
                n3dVar = n3dVar2;
            }
            return n3dVar;
        }
    }

    public static void i() {
        JSONObject jSONObject;
        String str;
        gl.r(e);
        HashMap hashMap = d;
        if (hashMap.isEmpty()) {
            return;
        }
        for (e3d e3dVar : hashMap.values()) {
            JSONObject jSONObject2 = (JSONObject) c.get(e3dVar.a());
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
            rg7 a0 = rg7.a0(e3dVar.b);
            a0.a.c(new y87(a0, str2, e3dVar.c, e3dVar.d, (byte) 14));
        }
        hashMap.clear();
    }

    public static String j(String str, n3d n3dVar, int i2) {
        e3d e3dVar;
        int[] iArr = null;
        if (m(str)) {
            e3dVar = (e3d) a.get(str);
        } else {
            e3dVar = null;
        }
        if (e3dVar == null) {
            return "none";
        }
        if (e3dVar.f > 0) {
            return "anchor " + e3dVar.f;
        } else if (n3dVar != null && Math.abs(n3dVar.j - i2) <= 1 && n3dVar.h > 0) {
            return "frame";
        } else {
            f3d f3dVar = (f3d) b.get(e3dVar.a());
            if (f3dVar != null) {
                int e2 = e(i2);
                synchronized (f3dVar) {
                    ArrayList arrayList = f3dVar.a;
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

    public static f3d k(String str) {
        ConcurrentHashMap concurrentHashMap = b;
        f3d f3dVar = (f3d) concurrentHashMap.get(str);
        if (f3dVar == null) {
            f3d f3dVar2 = new f3d();
            f3d f3dVar3 = (f3d) concurrentHashMap.putIfAbsent(str, f3dVar2);
            if (f3dVar3 == null) {
                return f3dVar2;
            }
            return f3dVar3;
        }
        return f3dVar;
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
                if (g11.a) {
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
                    yc4.b(sb.toString());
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
            yc4.g(e2, true);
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
                e3d e3dVar = null;
                for (int size = arrayList2.size() - 1; size >= 0; size--) {
                    e3d e3dVar2 = (e3d) arrayList2.get(size);
                    if (e3dVar2.B) {
                        long j3 = 9223372036854775806L;
                        for (e3d e3dVar3 : a.values()) {
                            if (e3dVar3.z != 0 && e3dVar3.b == e3dVar2.b && e3dVar3.c == e3dVar2.c) {
                                j3 = Math.min(j3, Math.abs(e3dVar3.d - e3dVar2.d));
                            }
                        }
                        if (j3 < j2) {
                            e3dVar = e3dVar2;
                            j2 = j3;
                        }
                    }
                }
                if (e3dVar != null) {
                    arrayList2.remove(e3dVar);
                    n3d n3dVar = e3dVar.v;
                    if (n3dVar != null && !e3dVar.L && e3dVar.z <= 0) {
                        String j4 = j(e3dVar.a, n3dVar, e3dVar.M);
                        if (j4.equals("placeholder") || j4.startsWith("cache of width")) {
                            n3dVar.m(e3dVar.M);
                            if (n3dVar.r == null) {
                                n3dVar.k(z3d.a(null, e3dVar.N));
                            }
                            if (!n3dVar.n) {
                                arrayList.add(e3dVar);
                                B(e3dVar);
                                gl.e3(e3dVar.O, 4000L);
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

    public static vo9 p(ArrayList arrayList) {
        int size = arrayList.size();
        vo9 vo9Var = null;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            vo9 vo9Var2 = (vo9) obj;
            if (vo9Var == null || vo9Var2.d0 > vo9Var.d0) {
                vo9Var = vo9Var2;
            }
        }
        return vo9Var;
    }

    public static void q(boolean z) {
        boolean z2;
        if (j == z) {
            return;
        }
        j = z;
        for (e3d e3dVar : a.values()) {
            n3d n3dVar = e3dVar.v;
            if (n3dVar != null && n3dVar.o != z) {
                n3dVar.o = z;
                z zVar = n3dVar.e;
                if (zVar != null) {
                    if (n3dVar.m && !z) {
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

    public static void r(n3d n3dVar) {
        e3d g2 = g(n3dVar);
        if (g2 == null) {
            return;
        }
        g2.z = Math.max(0, g2.z - 1);
        g2.A = System.currentTimeMillis();
        E();
        i();
        F();
    }

    public static void s(e3d e3dVar) {
        gl.r(e3dVar.O);
        if (!g.remove(e3dVar)) {
            return;
        }
        E();
        o();
    }

    public static void t(int i2, String str, long j2) {
        for (e3d e3dVar : a.values()) {
            if (e3dVar.o && e3dVar.b == i2 && e3dVar.n == j2) {
                a(e3dVar, D(str), e3dVar.r);
            }
        }
    }

    public static void u(n3d n3dVar) {
        boolean z;
        e3d g2 = g(n3dVar);
        if (g2 == null) {
            return;
        }
        g2.z++;
        g2.A = System.currentTimeMillis();
        boolean z2 = j;
        if (n3dVar.o != z2) {
            n3dVar.o = z2;
            z zVar = n3dVar.e;
            if (zVar != null) {
                if (n3dVar.m && !z2) {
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
        gl.d3(new gw0(i2, (byte) 18));
    }

    public static String w(int i2, TLRPC.BotInlineResult botInlineResult) {
        TLRPC.TL_botInlineMessageWidget tL_botInlineMessageWidget = (TLRPC.TL_botInlineMessageWidget) botInlineResult.send_message;
        StringBuilder m2 = ck9.m(i2, "tg-widget:preview/", "/");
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
            e3d e3dVar = new e3d(sb, i2, 0L, 0, 0L, tL_messageMediaWidget, true);
            e3dVar.B = true;
            concurrentHashMap.putIfAbsent(sb, e3dVar);
        }
        return sb;
    }

    public static void x(e3d e3dVar, n3d n3dVar, long j2, TLRPC.WidgetQueryType widgetQueryType, byte[] bArr) {
        boolean[] zArr = new boolean[1];
        int[] iArr = new int[1];
        lb7 lb7Var = new lb7(zArr, ConnectionsManager.getInstance(e3dVar.b), iArr, n3dVar, j2, (byte) 24);
        z(e3dVar, widgetQueryType, bArr, iArr, new km3(zArr, lb7Var, n3dVar, j2));
        gl.e3(lb7Var, 30000L);
    }

    public static void y(String str, Set set) {
        Iterator it = set.iterator();
        while (it.hasNext()) {
            if (((String) it.next()).startsWith(str)) {
                it.remove();
            }
        }
    }

    public static void z(e3d e3dVar, TLRPC.WidgetQueryType widgetQueryType, byte[] bArr, int[] iArr, km3 km3Var) {
        boolean z;
        TLRPC.TL_messages_getBotWidgetQueryAnswer tL_messages_getBotWidgetQueryAnswer;
        if ((widgetQueryType instanceof TLRPC.TL_widgetQueryTypeData) && !((TLRPC.TL_widgetQueryTypeData) widgetQueryType).with_wallet) {
            z = true;
        } else {
            z = false;
        }
        int i2 = e3dVar.b;
        boolean z2 = k[i2];
        if (z2 && !z) {
            TLRPC.TL_error tL_error = new TLRPC.TL_error();
            tL_error.code = 400;
            tL_error.text = "WIDGET_QUERY_TYPE_UNSUPPORTED";
            gl.d3(new ryc(km3Var, tL_error, (byte) 15));
        } else if (e3dVar.o) {
            TL_bots.getProfileWidgetQueryAnswer getprofilewidgetqueryanswer = new TL_bots.getProfileWidgetQueryAnswer();
            getprofilewidgetqueryanswer.bot = ce7.s1(i2).o1(e3dVar.n);
            getprofilewidgetqueryanswer.query_type = widgetQueryType;
            getprofilewidgetqueryanswer.data = bArr;
            iArr[0] = ConnectionsManager.getInstance(i2).sendRequestTyped(getprofilewidgetqueryanswer, new hc((byte) 0), new bbb(km3Var, (byte) 14));
        } else {
            if (z2) {
                tL_messages_getBotWidgetQueryAnswer = new TLRPC.TL_messages_getBotWidgetQueryAnswer_layer233();
            } else {
                tL_messages_getBotWidgetQueryAnswer = new TLRPC.TL_messages_getBotWidgetQueryAnswer();
            }
            tL_messages_getBotWidgetQueryAnswer.peer = ce7.s1(i2).j1(e3dVar.c);
            tL_messages_getBotWidgetQueryAnswer.msg_id = e3dVar.d;
            tL_messages_getBotWidgetQueryAnswer.query_type = widgetQueryType;
            tL_messages_getBotWidgetQueryAnswer.data = bArr;
            iArr[0] = ConnectionsManager.getInstance(i2).sendRequestTyped(tL_messages_getBotWidgetQueryAnswer, new hc((byte) 0), new o55(z2, e3dVar, widgetQueryType, bArr, iArr, km3Var));
        }
    }
}
