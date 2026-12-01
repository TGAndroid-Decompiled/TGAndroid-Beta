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
public abstract class e6d {
    public static boolean i;
    public static boolean j;
    public static final ConcurrentHashMap a = new ConcurrentHashMap();
    public static final ConcurrentHashMap b = new ConcurrentHashMap();
    public static final HashMap c = new HashMap();
    public static final HashMap d = new HashMap();
    public static final oxa e = new oxa((byte) 23);
    public static final ArrayList f = new ArrayList();
    public static final ArrayList g = new ArrayList();
    public static final ArrayList h = new ArrayList();
    public static final boolean[] k = new boolean[4];
    public static final HashMap l = new HashMap();
    public static final r9f m = new r9f((byte) 29);

    public static boolean A() {
        for (b6d b6dVar : a.values()) {
            k6d k6dVar = b6dVar.v;
            hr9 hr9Var = b6dVar.y;
            if (b6dVar.z != 0 && k6dVar != null && hr9Var != null && !b6dVar.L && !k6dVar.e()) {
                String j2 = j(b6dVar.a, k6dVar, hr9Var.v0());
                if (j2.equals("placeholder") || j2.startsWith("cache of width")) {
                    return false;
                }
            }
        }
        return true;
    }

    public static void B(b6d b6dVar) {
        k6d k6dVar = b6dVar.v;
        if (b6dVar.L) {
            if (b6dVar.D >= 2) {
                return;
            }
            b6dVar.L = false;
            k6dVar.n();
        }
        k6dVar.a();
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
        for (b6d b6dVar : a.values()) {
            if (b6dVar.v != null && b6dVar.z == 0 && !g.contains(b6dVar)) {
                arrayList.add(b6dVar);
            }
        }
        Collections.sort(arrayList, new fsa((byte) 18));
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            k6d k6dVar = ((b6d) arrayList.get(i2)).v;
            if (i2 >= 4) {
                k6dVar.n();
            }
            if (i2 >= 12 && k6dVar.e == null) {
                k6dVar.f = null;
            }
        }
    }

    public static void F() {
        long j2;
        k6d k6dVar;
        StringBuilder sb;
        long j3;
        HashMap hashMap = new HashMap();
        for (b6d b6dVar : a.values()) {
            long j4 = b6dVar.l;
            boolean z = b6dVar.o;
            if (j4 != 0 || z) {
                if (!b6dVar.k && b6dVar.z != 0 && !j && (k6dVar = b6dVar.v) != null && k6dVar.e != null && k6dVar.z) {
                    int i2 = b6dVar.b;
                    if (z) {
                        sb = new StringBuilder();
                        sb.append(i2);
                        sb.append("/bot");
                        j3 = b6dVar.n;
                    } else {
                        sb = new StringBuilder();
                        sb.append(i2);
                        sb.append("/");
                        j3 = b6dVar.l;
                    }
                    sb.append(j3);
                    hashMap.put(sb.toString(), b6dVar);
                }
            }
        }
        HashMap hashMap2 = l;
        Iterator it = hashMap2.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            if (!hashMap.containsKey(entry.getKey())) {
                d6d d6dVar = (d6d) entry.getValue();
                gl.r(d6dVar.g);
                if (d6dVar.f != 0) {
                    ConnectionsManager.getInstance(d6dVar.a).cancelRequest(d6dVar.f, true);
                }
                it.remove();
            }
        }
        for (Map.Entry entry2 : hashMap.entrySet()) {
            if (!hashMap2.containsKey(entry2.getKey())) {
                b6d b6dVar2 = (b6d) entry2.getValue();
                int i3 = b6dVar2.b;
                long j5 = b6dVar2.l;
                if (b6dVar2.o) {
                    j2 = b6dVar2.n;
                } else {
                    j2 = 0;
                }
                d6d d6dVar2 = new d6d(j5, i3, j2);
                d6dVar2.d = b6dVar2.s;
                hashMap2.put((String) entry2.getKey(), d6dVar2);
                gl.e3(d6dVar2.g, d6dVar2.e * 1000);
            }
        }
    }

    public static boolean G(b6d b6dVar) {
        if (b6dVar.i && !b6dVar.k && fg7.s1(b6dVar.b).l4.v0.f) {
            return true;
        }
        return false;
    }

    public static void a(b6d b6dVar, String str, String str2) {
        if (!TextUtils.equals(b6dVar.q, str) || !TextUtils.equals(b6dVar.r, str2)) {
            b6dVar.q = str;
            b6dVar.r = str2;
            TLRPC.TL_messageMediaWidget tL_messageMediaWidget = b6dVar.t;
            if (tL_messageMediaWidget != null) {
                tL_messageMediaWidget.chat_data = str;
                tL_messageMediaWidget.public_data = str2;
                tL_messageMediaWidget.public_data_hash = b6dVar.s;
            }
            k6d k6dVar = b6dVar.v;
            if (k6dVar != null) {
                k6dVar.i(f(str, str2));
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

    public static int c(String str, k6d k6dVar, int i2) {
        b6d b6dVar;
        int i3;
        int i4;
        int i5;
        if (m(str)) {
            b6dVar = (b6d) a.get(str);
        } else {
            b6dVar = null;
        }
        int i6 = 0;
        if (b6dVar == null) {
            return 0;
        }
        if (b6dVar.f > 0) {
            return gl.M(Math.max(50, Math.min(600, i3)));
        }
        if (k6dVar != null && Math.abs(k6dVar.j - i2) <= 1) {
            i4 = k6dVar.h;
        } else {
            i4 = 0;
        }
        if (i4 > 0) {
            return Math.min(gl.M(600.0f), Math.max(gl.M(50.0f), i4));
        }
        c6d c6dVar = (c6d) b.get(b6dVar.a());
        if (c6dVar != null) {
            int e2 = e(i2);
            synchronized (c6dVar) {
                ArrayList arrayList = c6dVar.a;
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

    public static String d(b6d b6dVar) {
        TLRPC.User user;
        try {
            JSONObject jSONObject = new JSONObject();
            boolean z = b6dVar.h;
            boolean z2 = b6dVar.i;
            jSONObject.put("isCopy", z);
            jSONObject.put("canQuery", z2);
            jSONObject.put("backgroundQuery", b6dVar.j);
            jSONObject.put("preview", b6dVar.k);
            jSONObject.put("wallet", G(b6dVar));
            Object obj = b6dVar.m;
            if (obj != null) {
                jSONObject.put("chatType", obj);
            }
            if (b6dVar.o) {
                jSONObject.put("surface", "profile");
            }
            if (z2) {
                user = dgc.h(b6dVar.b).f();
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
                String p = rgc.p(user);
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

    public static b6d g(k6d k6dVar) {
        if (k6dVar == null) {
            return null;
        }
        return (b6d) a.get(k6dVar.a);
    }

    public static k6d h(String str) {
        b6d b6dVar;
        String str2;
        if (m(str)) {
            b6dVar = (b6d) a.get(str);
        } else {
            b6dVar = null;
        }
        if (b6dVar == null || z.a()) {
            return null;
        }
        synchronized (b6dVar) {
            k6d k6dVar = b6dVar.v;
            if (k6dVar == null) {
                String str3 = b6dVar.u;
                if (str3 == null) {
                    str3 = l(b6dVar.g);
                    b6dVar.u = str3;
                }
                if (str3 == null) {
                    return null;
                }
                k6d k6dVar2 = new k6d(a.b, b6dVar.a, b6dVar.u);
                try {
                    str2 = ue6.D0().y.toLanguageTag();
                } catch (Exception unused) {
                    str2 = null;
                }
                k6dVar2.s = str2;
                k6dVar2.t = null;
                int i2 = b6dVar.b;
                long j2 = b6dVar.n;
                long j3 = 0;
                if (j2 != 0) {
                    j3 = j2 ^ ((i2 + 1) << 56);
                }
                k6dVar2.A = j3;
                String d2 = d(b6dVar);
                if (d2 != null) {
                    k6dVar2.v = d2;
                }
                k6dVar2.i(f(b6dVar.q, b6dVar.r));
                k6dVar2.d = m;
                b6dVar.v = k6dVar2;
                k6dVar = k6dVar2;
            }
            return k6dVar;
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
        for (b6d b6dVar : hashMap.values()) {
            JSONObject jSONObject2 = (JSONObject) c.get(b6dVar.a());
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
            vi7 a0 = vi7.a0(b6dVar.b);
            a0.a.c(new bb7(a0, str2, b6dVar.c, b6dVar.d, (byte) 14));
        }
        hashMap.clear();
    }

    public static String j(String str, k6d k6dVar, int i2) {
        b6d b6dVar;
        int[] iArr = null;
        if (m(str)) {
            b6dVar = (b6d) a.get(str);
        } else {
            b6dVar = null;
        }
        if (b6dVar == null) {
            return "none";
        }
        if (b6dVar.f > 0) {
            return "anchor " + b6dVar.f;
        } else if (k6dVar != null && Math.abs(k6dVar.j - i2) <= 1 && k6dVar.h > 0) {
            return "frame";
        } else {
            c6d c6dVar = (c6d) b.get(b6dVar.a());
            if (c6dVar != null) {
                int e2 = e(i2);
                synchronized (c6dVar) {
                    ArrayList arrayList = c6dVar.a;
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

    public static c6d k(String str) {
        ConcurrentHashMap concurrentHashMap = b;
        c6d c6dVar = (c6d) concurrentHashMap.get(str);
        if (c6dVar == null) {
            c6d c6dVar2 = new c6d();
            c6d c6dVar3 = (c6d) concurrentHashMap.putIfAbsent(str, c6dVar2);
            if (c6dVar3 == null) {
                return c6dVar2;
            }
            return c6dVar3;
        }
        return c6dVar;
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
                b6d b6dVar = null;
                for (int size = arrayList2.size() - 1; size >= 0; size--) {
                    b6d b6dVar2 = (b6d) arrayList2.get(size);
                    if (b6dVar2.B) {
                        long j3 = 9223372036854775806L;
                        for (b6d b6dVar3 : a.values()) {
                            if (b6dVar3.z != 0 && b6dVar3.b == b6dVar2.b && b6dVar3.c == b6dVar2.c) {
                                j3 = Math.min(j3, Math.abs(b6dVar3.d - b6dVar2.d));
                            }
                        }
                        if (j3 < j2) {
                            b6dVar = b6dVar2;
                            j2 = j3;
                        }
                    }
                }
                if (b6dVar != null) {
                    arrayList2.remove(b6dVar);
                    k6d k6dVar = b6dVar.v;
                    if (k6dVar != null && !b6dVar.L && b6dVar.z <= 0) {
                        String j4 = j(b6dVar.a, k6dVar, b6dVar.M);
                        if (j4.equals("placeholder") || j4.startsWith("cache of width")) {
                            k6dVar.m(b6dVar.M);
                            if (k6dVar.r == null) {
                                k6dVar.k(w6d.a(null, b6dVar.N));
                            }
                            if (!k6dVar.n) {
                                arrayList.add(b6dVar);
                                B(b6dVar);
                                gl.e3(b6dVar.O, 4000L);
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

    public static hr9 p(ArrayList arrayList) {
        int size = arrayList.size();
        hr9 hr9Var = null;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            hr9 hr9Var2 = (hr9) obj;
            if (hr9Var == null || hr9Var2.f0 > hr9Var.f0) {
                hr9Var = hr9Var2;
            }
        }
        return hr9Var;
    }

    public static void q(boolean z) {
        boolean z2;
        if (j == z) {
            return;
        }
        j = z;
        for (b6d b6dVar : a.values()) {
            k6d k6dVar = b6dVar.v;
            if (k6dVar != null && k6dVar.o != z) {
                k6dVar.o = z;
                z zVar = k6dVar.e;
                if (zVar != null) {
                    if (k6dVar.m && !z) {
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

    public static void r(k6d k6dVar) {
        b6d g2 = g(k6dVar);
        if (g2 == null) {
            return;
        }
        g2.z = Math.max(0, g2.z - 1);
        g2.A = System.currentTimeMillis();
        E();
        i();
        F();
    }

    public static void s(b6d b6dVar) {
        gl.r(b6dVar.O);
        if (!g.remove(b6dVar)) {
            return;
        }
        E();
        o();
    }

    public static void t(int i2, String str, long j2) {
        for (b6d b6dVar : a.values()) {
            if (b6dVar.o && b6dVar.b == i2 && b6dVar.n == j2) {
                a(b6dVar, D(str), b6dVar.r);
            }
        }
    }

    public static void u(k6d k6dVar) {
        boolean z;
        b6d g2 = g(k6dVar);
        if (g2 == null) {
            return;
        }
        g2.z++;
        g2.A = System.currentTimeMillis();
        boolean z2 = j;
        if (k6dVar.o != z2) {
            k6dVar.o = z2;
            z zVar = k6dVar.e;
            if (zVar != null) {
                if (k6dVar.m && !z2) {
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
        StringBuilder l2 = nm9.l(i2, "tg-widget:preview/", "/");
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
            b6d b6dVar = new b6d(sb, i2, 0L, 0, 0L, tL_messageMediaWidget, true);
            b6dVar.B = true;
            concurrentHashMap.putIfAbsent(sb, b6dVar);
        }
        return sb;
    }

    public static void x(b6d b6dVar, k6d k6dVar, long j2, TLRPC.WidgetQueryType widgetQueryType, byte[] bArr) {
        boolean[] zArr = new boolean[1];
        int[] iArr = new int[1];
        od7 od7Var = new od7(zArr, ConnectionsManager.getInstance(b6dVar.b), iArr, k6dVar, j2, (byte) 24);
        z(b6dVar, widgetQueryType, bArr, iArr, new en3(zArr, od7Var, k6dVar, j2));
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

    public static void z(b6d b6dVar, TLRPC.WidgetQueryType widgetQueryType, byte[] bArr, int[] iArr, en3 en3Var) {
        boolean z;
        TLRPC.TL_messages_getBotWidgetQueryAnswer tL_messages_getBotWidgetQueryAnswer;
        if ((widgetQueryType instanceof TLRPC.TL_widgetQueryTypeData) && !((TLRPC.TL_widgetQueryTypeData) widgetQueryType).with_wallet) {
            z = true;
        } else {
            z = false;
        }
        int i2 = b6dVar.b;
        boolean z2 = k[i2];
        if (z2 && !z) {
            TLRPC.TL_error tL_error = new TLRPC.TL_error();
            tL_error.code = 400;
            tL_error.text = "WIDGET_QUERY_TYPE_UNSUPPORTED";
            gl.d3(new vyc(en3Var, tL_error, (byte) 17));
        } else if (b6dVar.o) {
            TL_bots.getProfileWidgetQueryAnswer getprofilewidgetqueryanswer = new TL_bots.getProfileWidgetQueryAnswer();
            getprofilewidgetqueryanswer.bot = fg7.s1(i2).o1(b6dVar.n);
            getprofilewidgetqueryanswer.query_type = widgetQueryType;
            getprofilewidgetqueryanswer.data = bArr;
            iArr[0] = ConnectionsManager.getInstance(i2).sendRequestTyped(getprofilewidgetqueryanswer, new hc((byte) 0), new h9b(en3Var, (byte) 15));
        } else {
            if (z2) {
                tL_messages_getBotWidgetQueryAnswer = new TLRPC.TL_messages_getBotWidgetQueryAnswer_layer233();
            } else {
                tL_messages_getBotWidgetQueryAnswer = new TLRPC.TL_messages_getBotWidgetQueryAnswer();
            }
            tL_messages_getBotWidgetQueryAnswer.peer = fg7.s1(i2).j1(b6dVar.c);
            tL_messages_getBotWidgetQueryAnswer.msg_id = b6dVar.d;
            tL_messages_getBotWidgetQueryAnswer.query_type = widgetQueryType;
            tL_messages_getBotWidgetQueryAnswer.data = bArr;
            iArr[0] = ConnectionsManager.getInstance(i2).sendRequestTyped(tL_messages_getBotWidgetQueryAnswer, new hc((byte) 0), new o75(z2, b6dVar, widgetQueryType, bArr, iArr, en3Var));
        }
    }
}
