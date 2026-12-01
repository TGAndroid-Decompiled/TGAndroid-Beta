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
public abstract class d6d {
    public static boolean i;
    public static boolean j;
    public static final ConcurrentHashMap a = new ConcurrentHashMap();
    public static final ConcurrentHashMap b = new ConcurrentHashMap();
    public static final HashMap c = new HashMap();
    public static final HashMap d = new HashMap();
    public static final nxa e = new nxa((byte) 23);
    public static final ArrayList f = new ArrayList();
    public static final ArrayList g = new ArrayList();
    public static final ArrayList h = new ArrayList();
    public static final boolean[] k = new boolean[4];
    public static final HashMap l = new HashMap();
    public static final q9f m = new q9f((byte) 29);

    public static boolean A() {
        for (z5d z5dVar : a.values()) {
            j6d j6dVar = z5dVar.v;
            gr9 gr9Var = z5dVar.y;
            if (z5dVar.z != 0 && j6dVar != null && gr9Var != null && !z5dVar.L && !j6dVar.e()) {
                String j2 = j(z5dVar.a, j6dVar, gr9Var.v0());
                if (j2.equals("placeholder") || j2.startsWith("cache of width")) {
                    return false;
                }
            }
        }
        return true;
    }

    public static void B(z5d z5dVar) {
        j6d j6dVar = z5dVar.v;
        if (z5dVar.L) {
            if (z5dVar.D >= 2) {
                return;
            }
            z5dVar.L = false;
            j6dVar.n();
        }
        j6dVar.a();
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
        for (z5d z5dVar : a.values()) {
            if (z5dVar.v != null && z5dVar.z == 0 && !g.contains(z5dVar)) {
                arrayList.add(z5dVar);
            }
        }
        Collections.sort(arrayList, new esa((byte) 18));
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            j6d j6dVar = ((z5d) arrayList.get(i2)).v;
            if (i2 >= 4) {
                j6dVar.n();
            }
            if (i2 >= 12 && j6dVar.e == null) {
                j6dVar.f = null;
            }
        }
    }

    public static void F() {
        long j2;
        j6d j6dVar;
        StringBuilder sb;
        long j3;
        HashMap hashMap = new HashMap();
        for (z5d z5dVar : a.values()) {
            long j4 = z5dVar.l;
            boolean z = z5dVar.o;
            if (j4 != 0 || z) {
                if (!z5dVar.k && z5dVar.z != 0 && !j && (j6dVar = z5dVar.v) != null && j6dVar.e != null && j6dVar.z) {
                    int i2 = z5dVar.b;
                    if (z) {
                        sb = new StringBuilder();
                        sb.append(i2);
                        sb.append("/bot");
                        j3 = z5dVar.n;
                    } else {
                        sb = new StringBuilder();
                        sb.append(i2);
                        sb.append("/");
                        j3 = z5dVar.l;
                    }
                    sb.append(j3);
                    hashMap.put(sb.toString(), z5dVar);
                }
            }
        }
        HashMap hashMap2 = l;
        Iterator it = hashMap2.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            if (!hashMap.containsKey(entry.getKey())) {
                c6d c6dVar = (c6d) entry.getValue();
                gl.r(c6dVar.g);
                if (c6dVar.f != 0) {
                    ConnectionsManager.getInstance(c6dVar.a).cancelRequest(c6dVar.f, true);
                }
                it.remove();
            }
        }
        for (Map.Entry entry2 : hashMap.entrySet()) {
            if (!hashMap2.containsKey(entry2.getKey())) {
                z5d z5dVar2 = (z5d) entry2.getValue();
                int i3 = z5dVar2.b;
                long j5 = z5dVar2.l;
                if (z5dVar2.o) {
                    j2 = z5dVar2.n;
                } else {
                    j2 = 0;
                }
                c6d c6dVar2 = new c6d(j5, i3, j2);
                c6dVar2.d = z5dVar2.s;
                hashMap2.put((String) entry2.getKey(), c6dVar2);
                gl.e3(c6dVar2.g, c6dVar2.e * 1000);
            }
        }
    }

    public static boolean G(z5d z5dVar) {
        if (z5dVar.i && !z5dVar.k && fg7.s1(z5dVar.b).l4.v0.f) {
            return true;
        }
        return false;
    }

    public static void a(z5d z5dVar, String str, String str2) {
        if (!TextUtils.equals(z5dVar.q, str) || !TextUtils.equals(z5dVar.r, str2)) {
            z5dVar.q = str;
            z5dVar.r = str2;
            TLRPC.TL_messageMediaWidget tL_messageMediaWidget = z5dVar.t;
            if (tL_messageMediaWidget != null) {
                tL_messageMediaWidget.chat_data = str;
                tL_messageMediaWidget.public_data = str2;
                tL_messageMediaWidget.public_data_hash = z5dVar.s;
            }
            j6d j6dVar = z5dVar.v;
            if (j6dVar != null) {
                j6dVar.i(f(str, str2));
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

    public static int c(String str, j6d j6dVar, int i2) {
        z5d z5dVar;
        int i3;
        int i4;
        int i5;
        if (m(str)) {
            z5dVar = (z5d) a.get(str);
        } else {
            z5dVar = null;
        }
        int i6 = 0;
        if (z5dVar == null) {
            return 0;
        }
        if (z5dVar.f > 0) {
            return gl.M(Math.max(50, Math.min(600, i3)));
        }
        if (j6dVar != null && Math.abs(j6dVar.j - i2) <= 1) {
            i4 = j6dVar.h;
        } else {
            i4 = 0;
        }
        if (i4 > 0) {
            return Math.min(gl.M(600.0f), Math.max(gl.M(50.0f), i4));
        }
        a6d a6dVar = (a6d) b.get(z5dVar.a());
        if (a6dVar != null) {
            int e2 = e(i2);
            synchronized (a6dVar) {
                ArrayList arrayList = a6dVar.a;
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

    public static String d(z5d z5dVar) {
        TLRPC.User user;
        try {
            JSONObject jSONObject = new JSONObject();
            boolean z = z5dVar.h;
            boolean z2 = z5dVar.i;
            jSONObject.put("isCopy", z);
            jSONObject.put("canQuery", z2);
            jSONObject.put("backgroundQuery", z5dVar.j);
            jSONObject.put("preview", z5dVar.k);
            jSONObject.put("wallet", G(z5dVar));
            Object obj = z5dVar.m;
            if (obj != null) {
                jSONObject.put("chatType", obj);
            }
            if (z5dVar.o) {
                jSONObject.put("surface", "profile");
            }
            if (z2) {
                user = bgc.h(z5dVar.b).f();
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
                String p = ogc.p(user);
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

    public static z5d g(j6d j6dVar) {
        if (j6dVar == null) {
            return null;
        }
        return (z5d) a.get(j6dVar.a);
    }

    public static j6d h(String str) {
        z5d z5dVar;
        String str2;
        if (m(str)) {
            z5dVar = (z5d) a.get(str);
        } else {
            z5dVar = null;
        }
        if (z5dVar == null || z.a()) {
            return null;
        }
        synchronized (z5dVar) {
            j6d j6dVar = z5dVar.v;
            if (j6dVar == null) {
                String str3 = z5dVar.u;
                if (str3 == null) {
                    str3 = l(z5dVar.g);
                    z5dVar.u = str3;
                }
                if (str3 == null) {
                    return null;
                }
                j6d j6dVar2 = new j6d(a.b, z5dVar.a, z5dVar.u);
                try {
                    str2 = ve6.D0().y.toLanguageTag();
                } catch (Exception unused) {
                    str2 = null;
                }
                j6dVar2.s = str2;
                j6dVar2.t = null;
                int i2 = z5dVar.b;
                long j2 = z5dVar.n;
                long j3 = 0;
                if (j2 != 0) {
                    j3 = j2 ^ ((i2 + 1) << 56);
                }
                j6dVar2.A = j3;
                String d2 = d(z5dVar);
                if (d2 != null) {
                    j6dVar2.v = d2;
                }
                j6dVar2.i(f(z5dVar.q, z5dVar.r));
                j6dVar2.d = m;
                z5dVar.v = j6dVar2;
                j6dVar = j6dVar2;
            }
            return j6dVar;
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
        for (z5d z5dVar : hashMap.values()) {
            JSONObject jSONObject2 = (JSONObject) c.get(z5dVar.a());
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
            vi7 a0 = vi7.a0(z5dVar.b);
            a0.a.c(new bb7(a0, str2, z5dVar.c, z5dVar.d, (byte) 14));
        }
        hashMap.clear();
    }

    public static String j(String str, j6d j6dVar, int i2) {
        z5d z5dVar;
        int[] iArr = null;
        if (m(str)) {
            z5dVar = (z5d) a.get(str);
        } else {
            z5dVar = null;
        }
        if (z5dVar == null) {
            return "none";
        }
        if (z5dVar.f > 0) {
            return "anchor " + z5dVar.f;
        } else if (j6dVar != null && Math.abs(j6dVar.j - i2) <= 1 && j6dVar.h > 0) {
            return "frame";
        } else {
            a6d a6dVar = (a6d) b.get(z5dVar.a());
            if (a6dVar != null) {
                int e2 = e(i2);
                synchronized (a6dVar) {
                    ArrayList arrayList = a6dVar.a;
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

    public static a6d k(String str) {
        ConcurrentHashMap concurrentHashMap = b;
        a6d a6dVar = (a6d) concurrentHashMap.get(str);
        if (a6dVar == null) {
            a6d a6dVar2 = new a6d();
            a6d a6dVar3 = (a6d) concurrentHashMap.putIfAbsent(str, a6dVar2);
            if (a6dVar3 == null) {
                return a6dVar2;
            }
            return a6dVar3;
        }
        return a6dVar;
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
                if (r11.a) {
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
                    ae4.b(sb.toString());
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
            ae4.g(e2, true);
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
                z5d z5dVar = null;
                for (int size = arrayList2.size() - 1; size >= 0; size--) {
                    z5d z5dVar2 = (z5d) arrayList2.get(size);
                    if (z5dVar2.B) {
                        long j3 = 9223372036854775806L;
                        for (z5d z5dVar3 : a.values()) {
                            if (z5dVar3.z != 0 && z5dVar3.b == z5dVar2.b && z5dVar3.c == z5dVar2.c) {
                                j3 = Math.min(j3, Math.abs(z5dVar3.d - z5dVar2.d));
                            }
                        }
                        if (j3 < j2) {
                            z5dVar = z5dVar2;
                            j2 = j3;
                        }
                    }
                }
                if (z5dVar != null) {
                    arrayList2.remove(z5dVar);
                    j6d j6dVar = z5dVar.v;
                    if (j6dVar != null && !z5dVar.L && z5dVar.z <= 0) {
                        String j4 = j(z5dVar.a, j6dVar, z5dVar.M);
                        if (j4.equals("placeholder") || j4.startsWith("cache of width")) {
                            j6dVar.m(z5dVar.M);
                            if (j6dVar.r == null) {
                                j6dVar.k(v6d.a(null, z5dVar.N));
                            }
                            if (!j6dVar.n) {
                                arrayList.add(z5dVar);
                                B(z5dVar);
                                gl.e3(z5dVar.O, 4000L);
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

    public static gr9 p(ArrayList arrayList) {
        int size = arrayList.size();
        gr9 gr9Var = null;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            gr9 gr9Var2 = (gr9) obj;
            if (gr9Var == null || gr9Var2.f0 > gr9Var.f0) {
                gr9Var = gr9Var2;
            }
        }
        return gr9Var;
    }

    public static void q(boolean z) {
        boolean z2;
        if (j == z) {
            return;
        }
        j = z;
        for (z5d z5dVar : a.values()) {
            j6d j6dVar = z5dVar.v;
            if (j6dVar != null && j6dVar.o != z) {
                j6dVar.o = z;
                z zVar = j6dVar.e;
                if (zVar != null) {
                    if (j6dVar.m && !z) {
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

    public static void r(j6d j6dVar) {
        z5d g2 = g(j6dVar);
        if (g2 == null) {
            return;
        }
        g2.z = Math.max(0, g2.z - 1);
        g2.A = System.currentTimeMillis();
        E();
        i();
        F();
    }

    public static void s(z5d z5dVar) {
        gl.r(z5dVar.O);
        if (!g.remove(z5dVar)) {
            return;
        }
        E();
        o();
    }

    public static void t(int i2, String str, long j2) {
        for (z5d z5dVar : a.values()) {
            if (z5dVar.o && z5dVar.b == i2 && z5dVar.n == j2) {
                a(z5dVar, D(str), z5dVar.r);
            }
        }
    }

    public static void u(j6d j6dVar) {
        boolean z;
        z5d g2 = g(j6dVar);
        if (g2 == null) {
            return;
        }
        g2.z++;
        g2.A = System.currentTimeMillis();
        boolean z2 = j;
        if (j6dVar.o != z2) {
            j6dVar.o = z2;
            z zVar = j6dVar.e;
            if (zVar != null) {
                if (j6dVar.m && !z2) {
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
        gl.d3(new rw0(i2, (byte) 15));
    }

    public static String w(int i2, TLRPC.BotInlineResult botInlineResult) {
        TLRPC.TL_botInlineMessageWidget tL_botInlineMessageWidget = (TLRPC.TL_botInlineMessageWidget) botInlineResult.send_message;
        StringBuilder l2 = mm9.l(i2, "tg-widget:preview/", "/");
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
            z5d z5dVar = new z5d(sb, i2, 0L, 0, 0L, tL_messageMediaWidget, true);
            z5dVar.B = true;
            concurrentHashMap.putIfAbsent(sb, z5dVar);
        }
        return sb;
    }

    public static void x(z5d z5dVar, j6d j6dVar, long j2, TLRPC.WidgetQueryType widgetQueryType, byte[] bArr) {
        boolean[] zArr = new boolean[1];
        int[] iArr = new int[1];
        od7 od7Var = new od7(zArr, ConnectionsManager.getInstance(z5dVar.b), iArr, j6dVar, j2, (byte) 24);
        z(z5dVar, widgetQueryType, bArr, iArr, new fn3(zArr, od7Var, j6dVar, j2));
        gl.e3(od7Var, 30000L);
    }

    public static void y(String str, Set set) {
        Iterator it = set.iterator();
        while (it.hasNext()) {
            if (((String) it.next()).startsWith(str)) {
                it.remove();
            }
        }
    }

    public static void z(z5d z5dVar, TLRPC.WidgetQueryType widgetQueryType, byte[] bArr, int[] iArr, fn3 fn3Var) {
        boolean z;
        TLRPC.TL_messages_getBotWidgetQueryAnswer tL_messages_getBotWidgetQueryAnswer;
        if ((widgetQueryType instanceof TLRPC.TL_widgetQueryTypeData) && !((TLRPC.TL_widgetQueryTypeData) widgetQueryType).with_wallet) {
            z = true;
        } else {
            z = false;
        }
        int i2 = z5dVar.b;
        boolean z2 = k[i2];
        if (z2 && !z) {
            TLRPC.TL_error tL_error = new TLRPC.TL_error();
            tL_error.code = 400;
            tL_error.text = "WIDGET_QUERY_TYPE_UNSUPPORTED";
            gl.d3(new xzc(fn3Var, tL_error, (byte) 16));
        } else if (z5dVar.o) {
            TL_bots.getProfileWidgetQueryAnswer getprofilewidgetqueryanswer = new TL_bots.getProfileWidgetQueryAnswer();
            getprofilewidgetqueryanswer.bot = fg7.s1(i2).o1(z5dVar.n);
            getprofilewidgetqueryanswer.query_type = widgetQueryType;
            getprofilewidgetqueryanswer.data = bArr;
            iArr[0] = ConnectionsManager.getInstance(i2).sendRequestTyped(getprofilewidgetqueryanswer, new hc((byte) 0), new g9b(fn3Var, (byte) 15));
        } else {
            if (z2) {
                tL_messages_getBotWidgetQueryAnswer = new TLRPC.TL_messages_getBotWidgetQueryAnswer_layer233();
            } else {
                tL_messages_getBotWidgetQueryAnswer = new TLRPC.TL_messages_getBotWidgetQueryAnswer();
            }
            tL_messages_getBotWidgetQueryAnswer.peer = fg7.s1(i2).j1(z5dVar.c);
            tL_messages_getBotWidgetQueryAnswer.msg_id = z5dVar.d;
            tL_messages_getBotWidgetQueryAnswer.query_type = widgetQueryType;
            tL_messages_getBotWidgetQueryAnswer.data = bArr;
            iArr[0] = ConnectionsManager.getInstance(i2).sendRequestTyped(tL_messages_getBotWidgetQueryAnswer, new hc((byte) 0), new p75(z2, z5dVar, widgetQueryType, bArr, iArr, fn3Var));
        }
    }
}
