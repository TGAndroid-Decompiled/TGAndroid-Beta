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
public abstract class r3d {
    public static boolean i;
    public static boolean j;
    public static final ConcurrentHashMap a = new ConcurrentHashMap();
    public static final ConcurrentHashMap b = new ConcurrentHashMap();
    public static final HashMap c = new HashMap();
    public static final HashMap d = new HashMap();
    public static final jva e = new jva((byte) 22);
    public static final ArrayList f = new ArrayList();
    public static final ArrayList g = new ArrayList();
    public static final ArrayList h = new ArrayList();
    public static final boolean[] k = new boolean[4];
    public static final HashMap l = new HashMap();
    public static final i7f m = new i7f((byte) 29);

    public static boolean A() {
        for (o3d o3dVar : a.values()) {
            y3d y3dVar = o3dVar.v;
            fp9 fp9Var = o3dVar.y;
            if (o3dVar.z != 0 && y3dVar != null && fp9Var != null && !o3dVar.L && !y3dVar.e()) {
                String j2 = j(o3dVar.a, y3dVar, fp9Var.t0());
                if (j2.equals("placeholder") || j2.startsWith("cache of width")) {
                    return false;
                }
            }
        }
        return true;
    }

    public static void B(o3d o3dVar) {
        y3d y3dVar = o3dVar.v;
        if (o3dVar.L) {
            if (o3dVar.D >= 2) {
                return;
            }
            o3dVar.L = false;
            y3dVar.n();
        }
        y3dVar.a();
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
        for (o3d o3dVar : a.values()) {
            if (o3dVar.v != null && o3dVar.z == 0 && !g.contains(o3dVar)) {
                arrayList.add(o3dVar);
            }
        }
        Collections.sort(arrayList, new bqa((byte) 18));
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            y3d y3dVar = ((o3d) arrayList.get(i2)).v;
            if (i2 >= 4) {
                y3dVar.n();
            }
            if (i2 >= 12 && y3dVar.e == null) {
                y3dVar.f = null;
            }
        }
    }

    public static void F() {
        long j2;
        y3d y3dVar;
        StringBuilder sb;
        long j3;
        HashMap hashMap = new HashMap();
        for (o3d o3dVar : a.values()) {
            long j4 = o3dVar.l;
            boolean z = o3dVar.o;
            if (j4 != 0 || z) {
                if (!o3dVar.k && o3dVar.z != 0 && !j && (y3dVar = o3dVar.v) != null && y3dVar.e != null && y3dVar.z) {
                    int i2 = o3dVar.b;
                    if (z) {
                        sb = new StringBuilder();
                        sb.append(i2);
                        sb.append("/bot");
                        j3 = o3dVar.n;
                    } else {
                        sb = new StringBuilder();
                        sb.append(i2);
                        sb.append("/");
                        j3 = o3dVar.l;
                    }
                    sb.append(j3);
                    hashMap.put(sb.toString(), o3dVar);
                }
            }
        }
        HashMap hashMap2 = l;
        Iterator it = hashMap2.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            if (!hashMap.containsKey(entry.getKey())) {
                q3d q3dVar = (q3d) entry.getValue();
                hm.r(q3dVar.g);
                if (q3dVar.f != 0) {
                    ConnectionsManager.getInstance(q3dVar.a).cancelRequest(q3dVar.f, true);
                }
                it.remove();
            }
        }
        for (Map.Entry entry2 : hashMap.entrySet()) {
            if (!hashMap2.containsKey(entry2.getKey())) {
                o3d o3dVar2 = (o3d) entry2.getValue();
                int i3 = o3dVar2.b;
                long j5 = o3dVar2.l;
                if (o3dVar2.o) {
                    j2 = o3dVar2.n;
                } else {
                    j2 = 0;
                }
                q3d q3dVar2 = new q3d(j5, i3, j2);
                q3dVar2.d = o3dVar2.s;
                hashMap2.put((String) entry2.getKey(), q3dVar2);
                hm.d3(q3dVar2.g, q3dVar2.e * 1000);
            }
        }
    }

    public static boolean G(o3d o3dVar) {
        if (o3dVar.i && !o3dVar.k && ye7.t1(o3dVar.b).m4.v0.f) {
            return true;
        }
        return false;
    }

    public static void a(o3d o3dVar, String str, String str2) {
        if (!TextUtils.equals(o3dVar.q, str) || !TextUtils.equals(o3dVar.r, str2)) {
            o3dVar.q = str;
            o3dVar.r = str2;
            TLRPC.TL_messageMediaWidget tL_messageMediaWidget = o3dVar.t;
            if (tL_messageMediaWidget != null) {
                tL_messageMediaWidget.chat_data = str;
                tL_messageMediaWidget.public_data = str2;
                tL_messageMediaWidget.public_data_hash = o3dVar.s;
            }
            y3d y3dVar = o3dVar.v;
            if (y3dVar != null) {
                y3dVar.i(f(str, str2));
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
                hm.c3((Runnable) obj);
            }
        }
    }

    public static int c(String str, y3d y3dVar, int i2) {
        o3d o3dVar;
        int i3;
        int i4;
        int i5;
        if (m(str)) {
            o3dVar = (o3d) a.get(str);
        } else {
            o3dVar = null;
        }
        int i6 = 0;
        if (o3dVar == null) {
            return 0;
        }
        if (o3dVar.f > 0) {
            return hm.L(Math.max(50, Math.min(600, i3)));
        }
        if (y3dVar != null && Math.abs(y3dVar.j - i2) <= 1) {
            i4 = y3dVar.h;
        } else {
            i4 = 0;
        }
        if (i4 > 0) {
            return Math.min(hm.L(600.0f), Math.max(hm.L(50.0f), i4));
        }
        p3d p3dVar = (p3d) b.get(o3dVar.a());
        if (p3dVar != null) {
            int e2 = e(i2);
            synchronized (p3dVar) {
                ArrayList arrayList = p3dVar.a;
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
        return hm.L(Math.max(50, Math.min(600, i6)));
    }

    public static String d(o3d o3dVar) {
        TLRPC.User user;
        try {
            JSONObject jSONObject = new JSONObject();
            boolean z = o3dVar.h;
            boolean z2 = o3dVar.i;
            jSONObject.put("isCopy", z);
            jSONObject.put("canQuery", z2);
            jSONObject.put("backgroundQuery", o3dVar.j);
            jSONObject.put("preview", o3dVar.k);
            jSONObject.put("wallet", G(o3dVar));
            Object obj = o3dVar.m;
            if (obj != null) {
                jSONObject.put("chatType", obj);
            }
            if (o3dVar.o) {
                jSONObject.put("surface", "profile");
            }
            if (z2) {
                user = aec.h(o3dVar.b).f();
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
                String p = nec.p(user);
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
        return Math.round(i2 / hm.p);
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

    public static o3d g(y3d y3dVar) {
        if (y3dVar == null) {
            return null;
        }
        return (o3d) a.get(y3dVar.a);
    }

    public static y3d h(String str) {
        o3d o3dVar;
        String str2;
        if (m(str)) {
            o3dVar = (o3d) a.get(str);
        } else {
            o3dVar = null;
        }
        if (o3dVar == null || z.a()) {
            return null;
        }
        synchronized (o3dVar) {
            y3d y3dVar = o3dVar.v;
            if (y3dVar == null) {
                String str3 = o3dVar.u;
                if (str3 == null) {
                    str3 = l(o3dVar.g);
                    o3dVar.u = str3;
                }
                if (str3 == null) {
                    return null;
                }
                y3d y3dVar2 = new y3d(a.b, o3dVar.a, o3dVar.u);
                try {
                    str2 = nd6.D0().y.toLanguageTag();
                } catch (Exception unused) {
                    str2 = null;
                }
                y3dVar2.s = str2;
                y3dVar2.t = null;
                int i2 = o3dVar.b;
                long j2 = o3dVar.n;
                long j3 = 0;
                if (j2 != 0) {
                    j3 = j2 ^ ((i2 + 1) << 56);
                }
                y3dVar2.A = j3;
                String d2 = d(o3dVar);
                if (d2 != null) {
                    y3dVar2.v = d2;
                }
                y3dVar2.i(f(o3dVar.q, o3dVar.r));
                y3dVar2.d = m;
                o3dVar.v = y3dVar2;
                y3dVar = y3dVar2;
            }
            return y3dVar;
        }
    }

    public static void i() {
        JSONObject jSONObject;
        String str;
        hm.r(e);
        HashMap hashMap = d;
        if (hashMap.isEmpty()) {
            return;
        }
        for (o3d o3dVar : hashMap.values()) {
            JSONObject jSONObject2 = (JSONObject) c.get(o3dVar.a());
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
            nh7 a0 = nh7.a0(o3dVar.b);
            a0.a.c(new u97(a0, str2, o3dVar.c, o3dVar.d, (byte) 14));
        }
        hashMap.clear();
    }

    public static String j(String str, y3d y3dVar, int i2) {
        o3d o3dVar;
        int[] iArr = null;
        if (m(str)) {
            o3dVar = (o3d) a.get(str);
        } else {
            o3dVar = null;
        }
        if (o3dVar == null) {
            return "none";
        }
        if (o3dVar.f > 0) {
            return "anchor " + o3dVar.f;
        } else if (y3dVar != null && Math.abs(y3dVar.j - i2) <= 1 && y3dVar.h > 0) {
            return "frame";
        } else {
            p3d p3dVar = (p3d) b.get(o3dVar.a());
            if (p3dVar != null) {
                int e2 = e(i2);
                synchronized (p3dVar) {
                    ArrayList arrayList = p3dVar.a;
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

    public static p3d k(String str) {
        ConcurrentHashMap concurrentHashMap = b;
        p3d p3dVar = (p3d) concurrentHashMap.get(str);
        if (p3dVar == null) {
            p3d p3dVar2 = new p3d();
            p3d p3dVar3 = (p3d) concurrentHashMap.putIfAbsent(str, p3dVar2);
            if (p3dVar3 == null) {
                return p3dVar2;
            }
            return p3dVar3;
        }
        return p3dVar;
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
                if (f21.a) {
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
                    fd4.b(sb.toString());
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
            fd4.g(e2, true);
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
                o3d o3dVar = null;
                for (int size = arrayList2.size() - 1; size >= 0; size--) {
                    o3d o3dVar2 = (o3d) arrayList2.get(size);
                    if (o3dVar2.B) {
                        long j3 = 9223372036854775806L;
                        for (o3d o3dVar3 : a.values()) {
                            if (o3dVar3.z != 0 && o3dVar3.b == o3dVar2.b && o3dVar3.c == o3dVar2.c) {
                                j3 = Math.min(j3, Math.abs(o3dVar3.d - o3dVar2.d));
                            }
                        }
                        if (j3 < j2) {
                            o3dVar = o3dVar2;
                            j2 = j3;
                        }
                    }
                }
                if (o3dVar != null) {
                    arrayList2.remove(o3dVar);
                    y3d y3dVar = o3dVar.v;
                    if (y3dVar != null && !o3dVar.L && o3dVar.z <= 0) {
                        String j4 = j(o3dVar.a, y3dVar, o3dVar.M);
                        if (j4.equals("placeholder") || j4.startsWith("cache of width")) {
                            y3dVar.m(o3dVar.M);
                            if (y3dVar.r == null) {
                                y3dVar.k(k4d.a(null, o3dVar.N));
                            }
                            if (!y3dVar.n) {
                                arrayList.add(o3dVar);
                                B(o3dVar);
                                hm.d3(o3dVar.O, 4000L);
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

    public static fp9 p(ArrayList arrayList) {
        int size = arrayList.size();
        fp9 fp9Var = null;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            fp9 fp9Var2 = (fp9) obj;
            if (fp9Var == null || fp9Var2.d0 > fp9Var.d0) {
                fp9Var = fp9Var2;
            }
        }
        return fp9Var;
    }

    public static void q(boolean z) {
        boolean z2;
        if (j == z) {
            return;
        }
        j = z;
        for (o3d o3dVar : a.values()) {
            y3d y3dVar = o3dVar.v;
            if (y3dVar != null && y3dVar.o != z) {
                y3dVar.o = z;
                z zVar = y3dVar.e;
                if (zVar != null) {
                    if (y3dVar.m && !z) {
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

    public static void r(y3d y3dVar) {
        o3d g2 = g(y3dVar);
        if (g2 == null) {
            return;
        }
        g2.z = Math.max(0, g2.z - 1);
        g2.A = System.currentTimeMillis();
        E();
        i();
        F();
    }

    public static void s(o3d o3dVar) {
        hm.r(o3dVar.O);
        if (!g.remove(o3dVar)) {
            return;
        }
        E();
        o();
    }

    public static void t(int i2, String str, long j2) {
        for (o3d o3dVar : a.values()) {
            if (o3dVar.o && o3dVar.b == i2 && o3dVar.n == j2) {
                a(o3dVar, D(str), o3dVar.r);
            }
        }
    }

    public static void u(y3d y3dVar) {
        boolean z;
        o3d g2 = g(y3dVar);
        if (g2 == null) {
            return;
        }
        g2.z++;
        g2.A = System.currentTimeMillis();
        boolean z2 = j;
        if (y3dVar.o != z2) {
            y3dVar.o = z2;
            z zVar = y3dVar.e;
            if (zVar != null) {
                if (y3dVar.m && !z2) {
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
        hm.c3(new fx0(i2, (byte) 15));
    }

    public static String w(int i2, TLRPC.BotInlineResult botInlineResult) {
        TLRPC.TL_botInlineMessageWidget tL_botInlineMessageWidget = (TLRPC.TL_botInlineMessageWidget) botInlineResult.send_message;
        StringBuilder m2 = mk9.m(i2, "tg-widget:preview/", "/");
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
            o3d o3dVar = new o3d(sb, i2, 0L, 0, 0L, tL_messageMediaWidget, true);
            o3dVar.B = true;
            concurrentHashMap.putIfAbsent(sb, o3dVar);
        }
        return sb;
    }

    public static void x(o3d o3dVar, y3d y3dVar, long j2, TLRPC.WidgetQueryType widgetQueryType, byte[] bArr) {
        boolean[] zArr = new boolean[1];
        int[] iArr = new int[1];
        ic7 ic7Var = new ic7(zArr, ConnectionsManager.getInstance(o3dVar.b), iArr, y3dVar, j2, (byte) 24);
        z(o3dVar, widgetQueryType, bArr, iArr, new hn3(zArr, ic7Var, y3dVar, j2));
        hm.d3(ic7Var, 30000L);
    }

    public static void y(String str, Set set) {
        Iterator it = set.iterator();
        while (it.hasNext()) {
            if (((String) it.next()).startsWith(str)) {
                it.remove();
            }
        }
    }

    public static void z(o3d o3dVar, TLRPC.WidgetQueryType widgetQueryType, byte[] bArr, int[] iArr, hn3 hn3Var) {
        boolean z;
        TLRPC.TL_messages_getBotWidgetQueryAnswer tL_messages_getBotWidgetQueryAnswer;
        if ((widgetQueryType instanceof TLRPC.TL_widgetQueryTypeData) && !((TLRPC.TL_widgetQueryTypeData) widgetQueryType).with_wallet) {
            z = true;
        } else {
            z = false;
        }
        int i2 = o3dVar.b;
        boolean z2 = k[i2];
        if (z2 && !z) {
            TLRPC.TL_error tL_error = new TLRPC.TL_error();
            tL_error.code = 400;
            tL_error.text = "WIDGET_QUERY_TYPE_UNSUPPORTED";
            hm.c3(new hzc(hn3Var, tL_error, (byte) 13));
        } else if (o3dVar.o) {
            TL_bots.getProfileWidgetQueryAnswer getprofilewidgetqueryanswer = new TL_bots.getProfileWidgetQueryAnswer();
            getprofilewidgetqueryanswer.bot = ye7.t1(i2).p1(o3dVar.n);
            getprofilewidgetqueryanswer.query_type = widgetQueryType;
            getprofilewidgetqueryanswer.data = bArr;
            iArr[0] = ConnectionsManager.getInstance(i2).sendRequestTyped(getprofilewidgetqueryanswer, new lc((byte) 0), new jbb(hn3Var, (byte) 14));
        } else {
            if (z2) {
                tL_messages_getBotWidgetQueryAnswer = new TLRPC.TL_messages_getBotWidgetQueryAnswer_layer233();
            } else {
                tL_messages_getBotWidgetQueryAnswer = new TLRPC.TL_messages_getBotWidgetQueryAnswer();
            }
            tL_messages_getBotWidgetQueryAnswer.peer = ye7.t1(i2).k1(o3dVar.c);
            tL_messages_getBotWidgetQueryAnswer.msg_id = o3dVar.d;
            tL_messages_getBotWidgetQueryAnswer.query_type = widgetQueryType;
            tL_messages_getBotWidgetQueryAnswer.data = bArr;
            iArr[0] = ConnectionsManager.getInstance(i2).sendRequestTyped(tL_messages_getBotWidgetQueryAnswer, new lc((byte) 0), new j65(z2, o3dVar, widgetQueryType, bArr, iArr, hn3Var));
        }
    }
}
