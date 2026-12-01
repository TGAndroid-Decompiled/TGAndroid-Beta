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
public abstract class a6d {
    public static boolean i;
    public static boolean j;
    public static final ConcurrentHashMap a = new ConcurrentHashMap();
    public static final ConcurrentHashMap b = new ConcurrentHashMap();
    public static final HashMap c = new HashMap();
    public static final HashMap d = new HashMap();
    public static final kxa e = new kxa((byte) 23);
    public static final ArrayList f = new ArrayList();
    public static final ArrayList g = new ArrayList();
    public static final ArrayList h = new ArrayList();
    public static final boolean[] k = new boolean[4];
    public static final HashMap l = new HashMap();
    public static final n9f m = new n9f((byte) 29);

    public static boolean A() {
        for (x5d x5dVar : a.values()) {
            g6d g6dVar = x5dVar.v;
            dr9 dr9Var = x5dVar.y;
            if (x5dVar.z != 0 && g6dVar != null && dr9Var != null && !x5dVar.L && !g6dVar.e()) {
                String j2 = j(x5dVar.a, g6dVar, dr9Var.v0());
                if (j2.equals("placeholder") || j2.startsWith("cache of width")) {
                    return false;
                }
            }
        }
        return true;
    }

    public static void B(x5d x5dVar) {
        g6d g6dVar = x5dVar.v;
        if (x5dVar.L) {
            if (x5dVar.D >= 2) {
                return;
            }
            x5dVar.L = false;
            g6dVar.n();
        }
        g6dVar.a();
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
        for (x5d x5dVar : a.values()) {
            if (x5dVar.v != null && x5dVar.z == 0 && !g.contains(x5dVar)) {
                arrayList.add(x5dVar);
            }
        }
        Collections.sort(arrayList, new bsa((byte) 18));
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            g6d g6dVar = ((x5d) arrayList.get(i2)).v;
            if (i2 >= 4) {
                g6dVar.n();
            }
            if (i2 >= 12 && g6dVar.e == null) {
                g6dVar.f = null;
            }
        }
    }

    public static void F() {
        long j2;
        g6d g6dVar;
        StringBuilder sb;
        long j3;
        HashMap hashMap = new HashMap();
        for (x5d x5dVar : a.values()) {
            long j4 = x5dVar.l;
            boolean z = x5dVar.o;
            if (j4 != 0 || z) {
                if (!x5dVar.k && x5dVar.z != 0 && !j && (g6dVar = x5dVar.v) != null && g6dVar.e != null && g6dVar.z) {
                    int i2 = x5dVar.b;
                    if (z) {
                        sb = new StringBuilder();
                        sb.append(i2);
                        sb.append("/bot");
                        j3 = x5dVar.n;
                    } else {
                        sb = new StringBuilder();
                        sb.append(i2);
                        sb.append("/");
                        j3 = x5dVar.l;
                    }
                    sb.append(j3);
                    hashMap.put(sb.toString(), x5dVar);
                }
            }
        }
        HashMap hashMap2 = l;
        Iterator it = hashMap2.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            if (!hashMap.containsKey(entry.getKey())) {
                z5d z5dVar = (z5d) entry.getValue();
                gl.r(z5dVar.g);
                if (z5dVar.f != 0) {
                    ConnectionsManager.getInstance(z5dVar.a).cancelRequest(z5dVar.f, true);
                }
                it.remove();
            }
        }
        for (Map.Entry entry2 : hashMap.entrySet()) {
            if (!hashMap2.containsKey(entry2.getKey())) {
                x5d x5dVar2 = (x5d) entry2.getValue();
                int i3 = x5dVar2.b;
                long j5 = x5dVar2.l;
                if (x5dVar2.o) {
                    j2 = x5dVar2.n;
                } else {
                    j2 = 0;
                }
                z5d z5dVar2 = new z5d(j5, i3, j2);
                z5dVar2.d = x5dVar2.s;
                hashMap2.put((String) entry2.getKey(), z5dVar2);
                gl.e3(z5dVar2.g, z5dVar2.e * 1000);
            }
        }
    }

    public static boolean G(x5d x5dVar) {
        if (x5dVar.i && !x5dVar.k && fg7.s1(x5dVar.b).l4.v0.f) {
            return true;
        }
        return false;
    }

    public static void a(x5d x5dVar, String str, String str2) {
        if (!TextUtils.equals(x5dVar.q, str) || !TextUtils.equals(x5dVar.r, str2)) {
            x5dVar.q = str;
            x5dVar.r = str2;
            TLRPC.TL_messageMediaWidget tL_messageMediaWidget = x5dVar.t;
            if (tL_messageMediaWidget != null) {
                tL_messageMediaWidget.chat_data = str;
                tL_messageMediaWidget.public_data = str2;
                tL_messageMediaWidget.public_data_hash = x5dVar.s;
            }
            g6d g6dVar = x5dVar.v;
            if (g6dVar != null) {
                g6dVar.i(f(str, str2));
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

    public static int c(String str, g6d g6dVar, int i2) {
        x5d x5dVar;
        int i3;
        int i4;
        int i5;
        if (m(str)) {
            x5dVar = (x5d) a.get(str);
        } else {
            x5dVar = null;
        }
        int i6 = 0;
        if (x5dVar == null) {
            return 0;
        }
        if (x5dVar.f > 0) {
            return gl.M(Math.max(50, Math.min(600, i3)));
        }
        if (g6dVar != null && Math.abs(g6dVar.j - i2) <= 1) {
            i4 = g6dVar.h;
        } else {
            i4 = 0;
        }
        if (i4 > 0) {
            return Math.min(gl.M(600.0f), Math.max(gl.M(50.0f), i4));
        }
        y5d y5dVar = (y5d) b.get(x5dVar.a());
        if (y5dVar != null) {
            int e2 = e(i2);
            synchronized (y5dVar) {
                ArrayList arrayList = y5dVar.a;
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

    public static String d(x5d x5dVar) {
        TLRPC.User user;
        try {
            JSONObject jSONObject = new JSONObject();
            boolean z = x5dVar.h;
            boolean z2 = x5dVar.i;
            jSONObject.put("isCopy", z);
            jSONObject.put("canQuery", z2);
            jSONObject.put("backgroundQuery", x5dVar.j);
            jSONObject.put("preview", x5dVar.k);
            jSONObject.put("wallet", G(x5dVar));
            Object obj = x5dVar.m;
            if (obj != null) {
                jSONObject.put("chatType", obj);
            }
            if (x5dVar.o) {
                jSONObject.put("surface", "profile");
            }
            if (z2) {
                user = yfc.h(x5dVar.b).f();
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
                String p = lgc.p(user);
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

    public static x5d g(g6d g6dVar) {
        if (g6dVar == null) {
            return null;
        }
        return (x5d) a.get(g6dVar.a);
    }

    public static g6d h(String str) {
        x5d x5dVar;
        String str2;
        if (m(str)) {
            x5dVar = (x5d) a.get(str);
        } else {
            x5dVar = null;
        }
        if (x5dVar == null || z.a()) {
            return null;
        }
        synchronized (x5dVar) {
            g6d g6dVar = x5dVar.v;
            if (g6dVar == null) {
                String str3 = x5dVar.u;
                if (str3 == null) {
                    str3 = l(x5dVar.g);
                    x5dVar.u = str3;
                }
                if (str3 == null) {
                    return null;
                }
                g6d g6dVar2 = new g6d(a.b, x5dVar.a, x5dVar.u);
                try {
                    str2 = ue6.D0().y.toLanguageTag();
                } catch (Exception unused) {
                    str2 = null;
                }
                g6dVar2.s = str2;
                g6dVar2.t = null;
                int i2 = x5dVar.b;
                long j2 = x5dVar.n;
                long j3 = 0;
                if (j2 != 0) {
                    j3 = j2 ^ ((i2 + 1) << 56);
                }
                g6dVar2.A = j3;
                String d2 = d(x5dVar);
                if (d2 != null) {
                    g6dVar2.v = d2;
                }
                g6dVar2.i(f(x5dVar.q, x5dVar.r));
                g6dVar2.d = m;
                x5dVar.v = g6dVar2;
                g6dVar = g6dVar2;
            }
            return g6dVar;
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
        for (x5d x5dVar : hashMap.values()) {
            JSONObject jSONObject2 = (JSONObject) c.get(x5dVar.a());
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
            ui7 a0 = ui7.a0(x5dVar.b);
            a0.a.c(new bb7(a0, str2, x5dVar.c, x5dVar.d, (byte) 14));
        }
        hashMap.clear();
    }

    public static String j(String str, g6d g6dVar, int i2) {
        x5d x5dVar;
        int[] iArr = null;
        if (m(str)) {
            x5dVar = (x5d) a.get(str);
        } else {
            x5dVar = null;
        }
        if (x5dVar == null) {
            return "none";
        }
        if (x5dVar.f > 0) {
            return "anchor " + x5dVar.f;
        } else if (g6dVar != null && Math.abs(g6dVar.j - i2) <= 1 && g6dVar.h > 0) {
            return "frame";
        } else {
            y5d y5dVar = (y5d) b.get(x5dVar.a());
            if (y5dVar != null) {
                int e2 = e(i2);
                synchronized (y5dVar) {
                    ArrayList arrayList = y5dVar.a;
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

    public static y5d k(String str) {
        ConcurrentHashMap concurrentHashMap = b;
        y5d y5dVar = (y5d) concurrentHashMap.get(str);
        if (y5dVar == null) {
            y5d y5dVar2 = new y5d();
            y5d y5dVar3 = (y5d) concurrentHashMap.putIfAbsent(str, y5dVar2);
            if (y5dVar3 == null) {
                return y5dVar2;
            }
            return y5dVar3;
        }
        return y5dVar;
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
                    zd4.b(sb.toString());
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
            zd4.g(e2, true);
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
                x5d x5dVar = null;
                for (int size = arrayList2.size() - 1; size >= 0; size--) {
                    x5d x5dVar2 = (x5d) arrayList2.get(size);
                    if (x5dVar2.B) {
                        long j3 = 9223372036854775806L;
                        for (x5d x5dVar3 : a.values()) {
                            if (x5dVar3.z != 0 && x5dVar3.b == x5dVar2.b && x5dVar3.c == x5dVar2.c) {
                                j3 = Math.min(j3, Math.abs(x5dVar3.d - x5dVar2.d));
                            }
                        }
                        if (j3 < j2) {
                            x5dVar = x5dVar2;
                            j2 = j3;
                        }
                    }
                }
                if (x5dVar != null) {
                    arrayList2.remove(x5dVar);
                    g6d g6dVar = x5dVar.v;
                    if (g6dVar != null && !x5dVar.L && x5dVar.z <= 0) {
                        String j4 = j(x5dVar.a, g6dVar, x5dVar.M);
                        if (j4.equals("placeholder") || j4.startsWith("cache of width")) {
                            g6dVar.m(x5dVar.M);
                            if (g6dVar.r == null) {
                                g6dVar.k(s6d.a(null, x5dVar.N));
                            }
                            if (!g6dVar.n) {
                                arrayList.add(x5dVar);
                                B(x5dVar);
                                gl.e3(x5dVar.O, 4000L);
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

    public static dr9 p(ArrayList arrayList) {
        int size = arrayList.size();
        dr9 dr9Var = null;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            dr9 dr9Var2 = (dr9) obj;
            if (dr9Var == null || dr9Var2.f0 > dr9Var.f0) {
                dr9Var = dr9Var2;
            }
        }
        return dr9Var;
    }

    public static void q(boolean z) {
        boolean z2;
        if (j == z) {
            return;
        }
        j = z;
        for (x5d x5dVar : a.values()) {
            g6d g6dVar = x5dVar.v;
            if (g6dVar != null && g6dVar.o != z) {
                g6dVar.o = z;
                z zVar = g6dVar.e;
                if (zVar != null) {
                    if (g6dVar.m && !z) {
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

    public static void r(g6d g6dVar) {
        x5d g2 = g(g6dVar);
        if (g2 == null) {
            return;
        }
        g2.z = Math.max(0, g2.z - 1);
        g2.A = System.currentTimeMillis();
        E();
        i();
        F();
    }

    public static void s(x5d x5dVar) {
        gl.r(x5dVar.O);
        if (!g.remove(x5dVar)) {
            return;
        }
        E();
        o();
    }

    public static void t(int i2, String str, long j2) {
        for (x5d x5dVar : a.values()) {
            if (x5dVar.o && x5dVar.b == i2 && x5dVar.n == j2) {
                a(x5dVar, D(str), x5dVar.r);
            }
        }
    }

    public static void u(g6d g6dVar) {
        boolean z;
        x5d g2 = g(g6dVar);
        if (g2 == null) {
            return;
        }
        g2.z++;
        g2.A = System.currentTimeMillis();
        boolean z2 = j;
        if (g6dVar.o != z2) {
            g6dVar.o = z2;
            z zVar = g6dVar.e;
            if (zVar != null) {
                if (g6dVar.m && !z2) {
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
        StringBuilder l2 = jm9.l(i2, "tg-widget:preview/", "/");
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
            x5d x5dVar = new x5d(sb, i2, 0L, 0, 0L, tL_messageMediaWidget, true);
            x5dVar.B = true;
            concurrentHashMap.putIfAbsent(sb, x5dVar);
        }
        return sb;
    }

    public static void x(x5d x5dVar, g6d g6dVar, long j2, TLRPC.WidgetQueryType widgetQueryType, byte[] bArr) {
        boolean[] zArr = new boolean[1];
        int[] iArr = new int[1];
        od7 od7Var = new od7(zArr, ConnectionsManager.getInstance(x5dVar.b), iArr, g6dVar, j2, (byte) 24);
        z(x5dVar, widgetQueryType, bArr, iArr, new en3(zArr, od7Var, g6dVar, j2));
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

    public static void z(x5d x5dVar, TLRPC.WidgetQueryType widgetQueryType, byte[] bArr, int[] iArr, en3 en3Var) {
        boolean z;
        TLRPC.TL_messages_getBotWidgetQueryAnswer tL_messages_getBotWidgetQueryAnswer;
        if ((widgetQueryType instanceof TLRPC.TL_widgetQueryTypeData) && !((TLRPC.TL_widgetQueryTypeData) widgetQueryType).with_wallet) {
            z = true;
        } else {
            z = false;
        }
        int i2 = x5dVar.b;
        boolean z2 = k[i2];
        if (z2 && !z) {
            TLRPC.TL_error tL_error = new TLRPC.TL_error();
            tL_error.code = 400;
            tL_error.text = "WIDGET_QUERY_TYPE_UNSUPPORTED";
            gl.d3(new uzc(en3Var, tL_error, (byte) 16));
        } else if (x5dVar.o) {
            TL_bots.getProfileWidgetQueryAnswer getprofilewidgetqueryanswer = new TL_bots.getProfileWidgetQueryAnswer();
            getprofilewidgetqueryanswer.bot = fg7.s1(i2).o1(x5dVar.n);
            getprofilewidgetqueryanswer.query_type = widgetQueryType;
            getprofilewidgetqueryanswer.data = bArr;
            iArr[0] = ConnectionsManager.getInstance(i2).sendRequestTyped(getprofilewidgetqueryanswer, new hc((byte) 0), new d9b(en3Var, (byte) 15));
        } else {
            if (z2) {
                tL_messages_getBotWidgetQueryAnswer = new TLRPC.TL_messages_getBotWidgetQueryAnswer_layer233();
            } else {
                tL_messages_getBotWidgetQueryAnswer = new TLRPC.TL_messages_getBotWidgetQueryAnswer();
            }
            tL_messages_getBotWidgetQueryAnswer.peer = fg7.s1(i2).j1(x5dVar.c);
            tL_messages_getBotWidgetQueryAnswer.msg_id = x5dVar.d;
            tL_messages_getBotWidgetQueryAnswer.query_type = widgetQueryType;
            tL_messages_getBotWidgetQueryAnswer.data = bArr;
            iArr[0] = ConnectionsManager.getInstance(i2).sendRequestTyped(tL_messages_getBotWidgetQueryAnswer, new hc((byte) 0), new o75(z2, x5dVar, widgetQueryType, bArr, iArr, en3Var));
        }
    }
}
