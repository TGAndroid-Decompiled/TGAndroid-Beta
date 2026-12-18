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
public abstract class amd {
    public static boolean i;
    public static boolean j;
    public static final ConcurrentHashMap a = new ConcurrentHashMap();
    public static final ConcurrentHashMap b = new ConcurrentHashMap();
    public static final HashMap c = new HashMap();
    public static final HashMap d = new HashMap();
    public static final f5b e = new f5b((byte) 25);
    public static final ArrayList f = new ArrayList();
    public static final ArrayList g = new ArrayList();
    public static final ArrayList h = new ArrayList();
    public static final boolean[] k = new boolean[4];
    public static final HashMap l = new HashMap();
    public static final wld m = new wld((byte) 0);

    public static boolean A() {
        for (xld xldVar : a.values()) {
            hmd hmdVar = xldVar.v;
            j2a j2aVar = xldVar.y;
            if (xldVar.z != 0 && hmdVar != null && j2aVar != null && !xldVar.L && !hmdVar.e()) {
                String j2 = j(xldVar.a, hmdVar, j2aVar.v0());
                if (j2.equals("placeholder") || j2.startsWith("cache of width")) {
                    return false;
                }
            }
        }
        return true;
    }

    public static void B(xld xldVar) {
        hmd hmdVar = xldVar.v;
        if (xldVar.L) {
            if (xldVar.D >= 2) {
                return;
            }
            xldVar.L = false;
            hmdVar.n();
        }
        hmdVar.a();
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
        for (xld xldVar : a.values()) {
            if (xldVar.v != null && xldVar.z == 0 && !g.contains(xldVar)) {
                arrayList.add(xldVar);
            }
        }
        Collections.sort(arrayList, new lfa((byte) 27));
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            hmd hmdVar = ((xld) arrayList.get(i2)).v;
            if (i2 >= 4) {
                hmdVar.n();
            }
            if (i2 >= 12 && hmdVar.e == null) {
                hmdVar.f = null;
            }
        }
    }

    public static void F() {
        long j2;
        hmd hmdVar;
        StringBuilder sb;
        long j3;
        HashMap hashMap = new HashMap();
        for (xld xldVar : a.values()) {
            long j4 = xldVar.l;
            boolean z = xldVar.o;
            if (j4 != 0 || z) {
                if (!xldVar.k && xldVar.z != 0 && !j && (hmdVar = xldVar.v) != null && hmdVar.e != null && hmdVar.z) {
                    int i2 = xldVar.b;
                    if (z) {
                        sb = new StringBuilder();
                        sb.append(i2);
                        sb.append("/bot");
                        j3 = xldVar.n;
                    } else {
                        sb = new StringBuilder();
                        sb.append(i2);
                        sb.append("/");
                        j3 = xldVar.l;
                    }
                    sb.append(j3);
                    hashMap.put(sb.toString(), xldVar);
                }
            }
        }
        HashMap hashMap2 = l;
        Iterator it = hashMap2.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            if (!hashMap.containsKey(entry.getKey())) {
                zld zldVar = (zld) entry.getValue();
                cm.r(zldVar.g);
                if (zldVar.f != 0) {
                    ConnectionsManager.getInstance(zldVar.a).cancelRequest(zldVar.f, true);
                }
                it.remove();
            }
        }
        for (Map.Entry entry2 : hashMap.entrySet()) {
            if (!hashMap2.containsKey(entry2.getKey())) {
                xld xldVar2 = (xld) entry2.getValue();
                int i3 = xldVar2.b;
                long j5 = xldVar2.l;
                if (xldVar2.o) {
                    j2 = xldVar2.n;
                } else {
                    j2 = 0;
                }
                zld zldVar2 = new zld(j5, i3, j2);
                zldVar2.d = xldVar2.s;
                hashMap2.put((String) entry2.getKey(), zldVar2);
                cm.g3(zldVar2.g, zldVar2.e * 1000);
            }
        }
    }

    public static boolean G(xld xldVar) {
        if (xldVar.i && !xldVar.k && ep7.s1(xldVar.b).q4.x0.f) {
            return true;
        }
        return false;
    }

    public static void a(xld xldVar, String str, String str2) {
        if (!TextUtils.equals(xldVar.q, str) || !TextUtils.equals(xldVar.r, str2)) {
            xldVar.q = str;
            xldVar.r = str2;
            TLRPC.TL_messageMediaWidget tL_messageMediaWidget = xldVar.t;
            if (tL_messageMediaWidget != null) {
                tL_messageMediaWidget.chat_data = str;
                tL_messageMediaWidget.public_data = str2;
                tL_messageMediaWidget.public_data_hash = xldVar.s;
            }
            hmd hmdVar = xldVar.v;
            if (hmdVar != null) {
                hmdVar.i(f(str, str2));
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
                cm.f3((Runnable) obj);
            }
        }
    }

    public static int c(String str, hmd hmdVar, int i2) {
        xld xldVar;
        int i3;
        int i4;
        int i5;
        if (m(str)) {
            xldVar = (xld) a.get(str);
        } else {
            xldVar = null;
        }
        int i6 = 0;
        if (xldVar == null) {
            return 0;
        }
        if (xldVar.f > 0) {
            return cm.M(Math.max(50, Math.min(600, i3)));
        }
        if (hmdVar != null && Math.abs(hmdVar.j - i2) <= 1) {
            i4 = hmdVar.h;
        } else {
            i4 = 0;
        }
        if (i4 > 0) {
            return Math.min(cm.M(600.0f), Math.max(cm.M(50.0f), i4));
        }
        yld yldVar = (yld) b.get(xldVar.a());
        if (yldVar != null) {
            int e2 = e(i2);
            synchronized (yldVar) {
                ArrayList arrayList = yldVar.a;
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
        return cm.M(Math.max(50, Math.min(600, i6)));
    }

    public static String d(xld xldVar) {
        TLRPC.User user;
        try {
            JSONObject jSONObject = new JSONObject();
            boolean z = xldVar.h;
            boolean z2 = xldVar.i;
            jSONObject.put("isCopy", z);
            jSONObject.put("canQuery", z2);
            jSONObject.put("backgroundQuery", xldVar.j);
            jSONObject.put("preview", xldVar.k);
            jSONObject.put("wallet", G(xldVar));
            Object obj = xldVar.m;
            if (obj != null) {
                jSONObject.put("chatType", obj);
            }
            if (xldVar.o) {
                jSONObject.put("surface", "profile");
            }
            if (z2) {
                user = ztc.h(xldVar.b).f();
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
                String p = muc.p(user);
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
        return Math.round(i2 / cm.p);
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

    public static xld g(hmd hmdVar) {
        if (hmdVar == null) {
            return null;
        }
        return (xld) a.get(hmdVar.a);
    }

    public static hmd h(String str) {
        xld xldVar;
        String str2;
        if (m(str)) {
            xldVar = (xld) a.get(str);
        } else {
            xldVar = null;
        }
        if (xldVar == null || z.a()) {
            return null;
        }
        synchronized (xldVar) {
            hmd hmdVar = xldVar.v;
            if (hmdVar == null) {
                String str3 = xldVar.u;
                if (str3 == null) {
                    str3 = l(xldVar.g);
                    xldVar.u = str3;
                }
                if (str3 == null) {
                    return null;
                }
                hmd hmdVar2 = new hmd(a.b, xldVar.a, xldVar.u);
                try {
                    str2 = on6.D0().y.toLanguageTag();
                } catch (Exception unused) {
                    str2 = null;
                }
                hmdVar2.s = str2;
                hmdVar2.t = null;
                int i2 = xldVar.b;
                long j2 = xldVar.n;
                long j3 = 0;
                if (j2 != 0) {
                    j3 = j2 ^ ((i2 + 1) << 56);
                }
                hmdVar2.A = j3;
                String d2 = d(xldVar);
                if (d2 != null) {
                    hmdVar2.v = d2;
                }
                hmdVar2.i(f(xldVar.q, xldVar.r));
                hmdVar2.d = m;
                xldVar.v = hmdVar2;
                hmdVar = hmdVar2;
            }
            return hmdVar;
        }
    }

    public static void i() {
        JSONObject jSONObject;
        String str;
        cm.r(e);
        HashMap hashMap = d;
        if (hashMap.isEmpty()) {
            return;
        }
        for (xld xldVar : hashMap.values()) {
            JSONObject jSONObject2 = (JSONObject) c.get(xldVar.a());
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
            sr7 a0 = sr7.a0(xldVar.b);
            a0.a.b(new zj7(a0, str2, xldVar.c, xldVar.d, (byte) 10));
        }
        hashMap.clear();
    }

    public static String j(String str, hmd hmdVar, int i2) {
        xld xldVar;
        int[] iArr = null;
        if (m(str)) {
            xldVar = (xld) a.get(str);
        } else {
            xldVar = null;
        }
        if (xldVar == null) {
            return "none";
        }
        if (xldVar.f > 0) {
            return "anchor " + xldVar.f;
        } else if (hmdVar != null && Math.abs(hmdVar.j - i2) <= 1 && hmdVar.h > 0) {
            return "frame";
        } else {
            yld yldVar = (yld) b.get(xldVar.a());
            if (yldVar != null) {
                int e2 = e(i2);
                synchronized (yldVar) {
                    ArrayList arrayList = yldVar.a;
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

    public static yld k(String str) {
        ConcurrentHashMap concurrentHashMap = b;
        yld yldVar = (yld) concurrentHashMap.get(str);
        if (yldVar == null) {
            yld yldVar2 = new yld();
            yld yldVar3 = (yld) concurrentHashMap.putIfAbsent(str, yldVar2);
            if (yldVar3 == null) {
                return yldVar2;
            }
            return yldVar3;
        }
        return yldVar;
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
                if (g31.a) {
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
                    pj4.b(sb.toString());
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
            pj4.g(e2, true);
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
                xld xldVar = null;
                for (int size = arrayList2.size() - 1; size >= 0; size--) {
                    xld xldVar2 = (xld) arrayList2.get(size);
                    if (xldVar2.B) {
                        long j3 = 9223372036854775806L;
                        for (xld xldVar3 : a.values()) {
                            if (xldVar3.z != 0 && xldVar3.b == xldVar2.b && xldVar3.c == xldVar2.c) {
                                j3 = Math.min(j3, Math.abs(xldVar3.d - xldVar2.d));
                            }
                        }
                        if (j3 < j2) {
                            xldVar = xldVar2;
                            j2 = j3;
                        }
                    }
                }
                if (xldVar != null) {
                    arrayList2.remove(xldVar);
                    hmd hmdVar = xldVar.v;
                    if (hmdVar != null && !xldVar.L && xldVar.z <= 0) {
                        String j4 = j(xldVar.a, hmdVar, xldVar.M);
                        if (j4.equals("placeholder") || j4.startsWith("cache of width")) {
                            hmdVar.m(xldVar.M);
                            if (hmdVar.r == null) {
                                hmdVar.k(smd.a(null, xldVar.N));
                            }
                            if (!hmdVar.n) {
                                arrayList.add(xldVar);
                                B(xldVar);
                                cm.g3(xldVar.O, 4000L);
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

    public static j2a p(ArrayList arrayList) {
        int size = arrayList.size();
        j2a j2aVar = null;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            j2a j2aVar2 = (j2a) obj;
            if (j2aVar == null || j2aVar2.i0 > j2aVar.i0) {
                j2aVar = j2aVar2;
            }
        }
        return j2aVar;
    }

    public static void q(boolean z) {
        boolean z2;
        if (j == z) {
            return;
        }
        j = z;
        for (xld xldVar : a.values()) {
            hmd hmdVar = xldVar.v;
            if (hmdVar != null && hmdVar.o != z) {
                hmdVar.o = z;
                z zVar = hmdVar.e;
                if (zVar != null) {
                    if (hmdVar.m && !z) {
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

    public static void r(hmd hmdVar) {
        xld g2 = g(hmdVar);
        if (g2 == null) {
            return;
        }
        g2.z = Math.max(0, g2.z - 1);
        g2.A = System.currentTimeMillis();
        E();
        i();
        F();
    }

    public static void s(xld xldVar) {
        cm.r(xldVar.O);
        if (!g.remove(xldVar)) {
            return;
        }
        E();
        o();
    }

    public static void t(int i2, String str, long j2) {
        for (xld xldVar : a.values()) {
            if (xldVar.o && xldVar.b == i2 && xldVar.n == j2) {
                a(xldVar, D(str), xldVar.r);
            }
        }
    }

    public static void u(hmd hmdVar) {
        boolean z;
        xld g2 = g(hmdVar);
        if (g2 == null) {
            return;
        }
        g2.z++;
        g2.A = System.currentTimeMillis();
        boolean z2 = j;
        if (hmdVar.o != z2) {
            hmdVar.o = z2;
            z zVar = hmdVar.e;
            if (zVar != null) {
                if (hmdVar.m && !z2) {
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
        cm.f3(new cy0(i2, (byte) 17));
    }

    public static String w(int i2, TLRPC.BotInlineResult botInlineResult) {
        TLRPC.TL_botInlineMessageWidget tL_botInlineMessageWidget = (TLRPC.TL_botInlineMessageWidget) botInlineResult.send_message;
        StringBuilder m2 = le9.m(i2, "tg-widget:preview/", "/");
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
            xld xldVar = new xld(sb, i2, 0L, 0, 0L, tL_messageMediaWidget, true);
            xldVar.B = true;
            concurrentHashMap.putIfAbsent(sb, xldVar);
        }
        return sb;
    }

    public static void x(xld xldVar, hmd hmdVar, long j2, TLRPC.WidgetQueryType widgetQueryType, byte[] bArr) {
        boolean[] zArr = new boolean[1];
        int[] iArr = new int[1];
        lm7 lm7Var = new lm7(zArr, ConnectionsManager.getInstance(xldVar.b), iArr, hmdVar, j2, (byte) 24);
        z(xldVar, widgetQueryType, bArr, iArr, new hr3(zArr, lm7Var, hmdVar, j2));
        cm.g3(lm7Var, 30000L);
    }

    public static void y(String str, Set set) {
        Iterator it = set.iterator();
        while (it.hasNext()) {
            if (((String) it.next()).startsWith(str)) {
                it.remove();
            }
        }
    }

    public static void z(xld xldVar, TLRPC.WidgetQueryType widgetQueryType, byte[] bArr, int[] iArr, hr3 hr3Var) {
        boolean z;
        TLRPC.TL_messages_getBotWidgetQueryAnswer tL_messages_getBotWidgetQueryAnswer;
        if ((widgetQueryType instanceof TLRPC.TL_widgetQueryTypeData) && !((TLRPC.TL_widgetQueryTypeData) widgetQueryType).with_wallet) {
            z = true;
        } else {
            z = false;
        }
        int i2 = xldVar.b;
        boolean z2 = k[i2];
        if (z2 && !z) {
            TLRPC.TL_error tL_error = new TLRPC.TL_error();
            tL_error.code = 400;
            tL_error.text = "WIDGET_QUERY_TYPE_UNSUPPORTED";
            cm.f3(new uld(hr3Var, tL_error, (byte) 0));
        } else if (xldVar.o) {
            TL_bots.getProfileWidgetQueryAnswer getprofilewidgetqueryanswer = new TL_bots.getProfileWidgetQueryAnswer();
            getprofilewidgetqueryanswer.bot = ep7.s1(i2).o1(xldVar.n);
            getprofilewidgetqueryanswer.query_type = widgetQueryType;
            getprofilewidgetqueryanswer.data = bArr;
            iArr[0] = ConnectionsManager.getInstance(i2).sendRequestTyped(getprofilewidgetqueryanswer, new tc((byte) 0), new bhb(hr3Var, (byte) 18));
        } else {
            if (z2) {
                tL_messages_getBotWidgetQueryAnswer = new TLRPC.TL_messages_getBotWidgetQueryAnswer_layer233();
            } else {
                tL_messages_getBotWidgetQueryAnswer = new TLRPC.TL_messages_getBotWidgetQueryAnswer();
            }
            tL_messages_getBotWidgetQueryAnswer.peer = ep7.s1(i2).j1(xldVar.c);
            tL_messages_getBotWidgetQueryAnswer.msg_id = xldVar.d;
            tL_messages_getBotWidgetQueryAnswer.query_type = widgetQueryType;
            tL_messages_getBotWidgetQueryAnswer.data = bArr;
            iArr[0] = ConnectionsManager.getInstance(i2).sendRequestTyped(tL_messages_getBotWidgetQueryAnswer, new tc((byte) 0), new nf5(z2, xldVar, widgetQueryType, bArr, iArr, hr3Var));
        }
    }
}
