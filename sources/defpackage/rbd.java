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
public abstract class rbd {
    public static boolean i;
    public static boolean j;
    public static final ConcurrentHashMap a = new ConcurrentHashMap();
    public static final ConcurrentHashMap b = new ConcurrentHashMap();
    public static final HashMap c = new HashMap();
    public static final HashMap d = new HashMap();
    public static final jxa e = new jxa((byte) 25);
    public static final ArrayList f = new ArrayList();
    public static final ArrayList g = new ArrayList();
    public static final ArrayList h = new ArrayList();
    public static final boolean[] k = new boolean[4];
    public static final HashMap l = new HashMap();
    public static final cff m = new cff((byte) 29);

    public static boolean A() {
        for (obd obdVar : a.values()) {
            xbd xbdVar = obdVar.v;
            mv9 mv9Var = obdVar.y;
            if (obdVar.z != 0 && xbdVar != null && mv9Var != null && !obdVar.L && !xbdVar.e()) {
                String j2 = j(obdVar.a, xbdVar, mv9Var.v0());
                if (j2.equals("placeholder") || j2.startsWith("cache of width")) {
                    return false;
                }
            }
        }
        return true;
    }

    public static void B(obd obdVar) {
        xbd xbdVar = obdVar.v;
        if (obdVar.L) {
            if (obdVar.D >= 2) {
                return;
            }
            obdVar.L = false;
            xbdVar.n();
        }
        xbdVar.a();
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
        for (obd obdVar : a.values()) {
            if (obdVar.v != null && obdVar.z == 0 && !g.contains(obdVar)) {
                arrayList.add(obdVar);
            }
        }
        Collections.sort(arrayList, new qna((byte) 21));
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            xbd xbdVar = ((obd) arrayList.get(i2)).v;
            if (i2 >= 4) {
                xbdVar.n();
            }
            if (i2 >= 12 && xbdVar.e == null) {
                xbdVar.f = null;
            }
        }
    }

    public static void F() {
        long j2;
        xbd xbdVar;
        StringBuilder sb;
        long j3;
        HashMap hashMap = new HashMap();
        for (obd obdVar : a.values()) {
            long j4 = obdVar.l;
            boolean z = obdVar.o;
            if (j4 != 0 || z) {
                if (!obdVar.k && obdVar.z != 0 && !j && (xbdVar = obdVar.v) != null && xbdVar.e != null && xbdVar.z) {
                    int i2 = obdVar.b;
                    if (z) {
                        sb = new StringBuilder();
                        sb.append(i2);
                        sb.append("/bot");
                        j3 = obdVar.n;
                    } else {
                        sb = new StringBuilder();
                        sb.append(i2);
                        sb.append("/");
                        j3 = obdVar.l;
                    }
                    sb.append(j3);
                    hashMap.put(sb.toString(), obdVar);
                }
            }
        }
        HashMap hashMap2 = l;
        Iterator it = hashMap2.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            if (!hashMap.containsKey(entry.getKey())) {
                qbd qbdVar = (qbd) entry.getValue();
                bm.r(qbdVar.g);
                if (qbdVar.f != 0) {
                    ConnectionsManager.getInstance(qbdVar.a).cancelRequest(qbdVar.f, true);
                }
                it.remove();
            }
        }
        for (Map.Entry entry2 : hashMap.entrySet()) {
            if (!hashMap2.containsKey(entry2.getKey())) {
                obd obdVar2 = (obd) entry2.getValue();
                int i3 = obdVar2.b;
                long j5 = obdVar2.l;
                if (obdVar2.o) {
                    j2 = obdVar2.n;
                } else {
                    j2 = 0;
                }
                qbd qbdVar2 = new qbd(j5, i3, j2);
                qbdVar2.d = obdVar2.s;
                hashMap2.put((String) entry2.getKey(), qbdVar2);
                bm.g3(qbdVar2.g, qbdVar2.e * 1000);
            }
        }
    }

    public static boolean G(obd obdVar) {
        if (obdVar.i && !obdVar.k && oj7.s1(obdVar.b).n4.w0.f) {
            return true;
        }
        return false;
    }

    public static void a(obd obdVar, String str, String str2) {
        if (!TextUtils.equals(obdVar.q, str) || !TextUtils.equals(obdVar.r, str2)) {
            obdVar.q = str;
            obdVar.r = str2;
            TLRPC.TL_messageMediaWidget tL_messageMediaWidget = obdVar.t;
            if (tL_messageMediaWidget != null) {
                tL_messageMediaWidget.chat_data = str;
                tL_messageMediaWidget.public_data = str2;
                tL_messageMediaWidget.public_data_hash = obdVar.s;
            }
            xbd xbdVar = obdVar.v;
            if (xbdVar != null) {
                xbdVar.i(f(str, str2));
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

    public static int c(String str, xbd xbdVar, int i2) {
        obd obdVar;
        int i3;
        int i4;
        int i5;
        if (m(str)) {
            obdVar = (obd) a.get(str);
        } else {
            obdVar = null;
        }
        int i6 = 0;
        if (obdVar == null) {
            return 0;
        }
        if (obdVar.f > 0) {
            return bm.M(Math.max(50, Math.min(600, i3)));
        }
        if (xbdVar != null && Math.abs(xbdVar.j - i2) <= 1) {
            i4 = xbdVar.h;
        } else {
            i4 = 0;
        }
        if (i4 > 0) {
            return Math.min(bm.M(600.0f), Math.max(bm.M(50.0f), i4));
        }
        pbd pbdVar = (pbd) b.get(obdVar.a());
        if (pbdVar != null) {
            int e2 = e(i2);
            synchronized (pbdVar) {
                ArrayList arrayList = pbdVar.a;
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

    public static String d(obd obdVar) {
        TLRPC.User user;
        try {
            JSONObject jSONObject = new JSONObject();
            boolean z = obdVar.h;
            boolean z2 = obdVar.i;
            jSONObject.put("isCopy", z);
            jSONObject.put("canQuery", z2);
            jSONObject.put("backgroundQuery", obdVar.j);
            jSONObject.put("preview", obdVar.k);
            jSONObject.put("wallet", G(obdVar));
            Object obj = obdVar.m;
            if (obj != null) {
                jSONObject.put("chatType", obj);
            }
            if (obdVar.o) {
                jSONObject.put("surface", "profile");
            }
            if (z2) {
                user = ilc.h(obdVar.b).f();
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
                String p = wlc.p(user);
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

    public static obd g(xbd xbdVar) {
        if (xbdVar == null) {
            return null;
        }
        return (obd) a.get(xbdVar.a);
    }

    public static xbd h(String str) {
        obd obdVar;
        String str2;
        if (m(str)) {
            obdVar = (obd) a.get(str);
        } else {
            obdVar = null;
        }
        if (obdVar == null || z.a()) {
            return null;
        }
        synchronized (obdVar) {
            xbd xbdVar = obdVar.v;
            if (xbdVar == null) {
                String str3 = obdVar.u;
                if (str3 == null) {
                    str3 = l(obdVar.g);
                    obdVar.u = str3;
                }
                if (str3 == null) {
                    return null;
                }
                xbd xbdVar2 = new xbd(a.b, obdVar.a, obdVar.u);
                try {
                    str2 = ki6.D0().y.toLanguageTag();
                } catch (Exception unused) {
                    str2 = null;
                }
                xbdVar2.s = str2;
                xbdVar2.t = null;
                int i2 = obdVar.b;
                long j2 = obdVar.n;
                long j3 = 0;
                if (j2 != 0) {
                    j3 = j2 ^ ((i2 + 1) << 56);
                }
                xbdVar2.A = j3;
                String d2 = d(obdVar);
                if (d2 != null) {
                    xbdVar2.v = d2;
                }
                xbdVar2.i(f(obdVar.q, obdVar.r));
                xbdVar2.d = m;
                obdVar.v = xbdVar2;
                xbdVar = xbdVar2;
            }
            return xbdVar;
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
        for (obd obdVar : hashMap.values()) {
            JSONObject jSONObject2 = (JSONObject) c.get(obdVar.a());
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
            cm7 a0 = cm7.a0(obdVar.b);
            a0.a.b(new je7(a0, str2, obdVar.c, obdVar.d, (byte) 10));
        }
        hashMap.clear();
    }

    public static String j(String str, xbd xbdVar, int i2) {
        obd obdVar;
        int[] iArr = null;
        if (m(str)) {
            obdVar = (obd) a.get(str);
        } else {
            obdVar = null;
        }
        if (obdVar == null) {
            return "none";
        }
        if (obdVar.f > 0) {
            return "anchor " + obdVar.f;
        } else if (xbdVar != null && Math.abs(xbdVar.j - i2) <= 1 && xbdVar.h > 0) {
            return "frame";
        } else {
            pbd pbdVar = (pbd) b.get(obdVar.a());
            if (pbdVar != null) {
                int e2 = e(i2);
                synchronized (pbdVar) {
                    ArrayList arrayList = pbdVar.a;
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

    public static pbd k(String str) {
        ConcurrentHashMap concurrentHashMap = b;
        pbd pbdVar = (pbd) concurrentHashMap.get(str);
        if (pbdVar == null) {
            pbd pbdVar2 = new pbd();
            pbd pbdVar3 = (pbd) concurrentHashMap.putIfAbsent(str, pbdVar2);
            if (pbdVar3 == null) {
                return pbdVar2;
            }
            return pbdVar3;
        }
        return pbdVar;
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
                    cg4.b(sb.toString());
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
            cg4.g(e2, true);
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
                obd obdVar = null;
                for (int size = arrayList2.size() - 1; size >= 0; size--) {
                    obd obdVar2 = (obd) arrayList2.get(size);
                    if (obdVar2.B) {
                        long j3 = 9223372036854775806L;
                        for (obd obdVar3 : a.values()) {
                            if (obdVar3.z != 0 && obdVar3.b == obdVar2.b && obdVar3.c == obdVar2.c) {
                                j3 = Math.min(j3, Math.abs(obdVar3.d - obdVar2.d));
                            }
                        }
                        if (j3 < j2) {
                            obdVar = obdVar2;
                            j2 = j3;
                        }
                    }
                }
                if (obdVar != null) {
                    arrayList2.remove(obdVar);
                    xbd xbdVar = obdVar.v;
                    if (xbdVar != null && !obdVar.L && obdVar.z <= 0) {
                        String j4 = j(obdVar.a, xbdVar, obdVar.M);
                        if (j4.equals("placeholder") || j4.startsWith("cache of width")) {
                            xbdVar.m(obdVar.M);
                            if (xbdVar.r == null) {
                                xbdVar.k(icd.a(null, obdVar.N));
                            }
                            if (!xbdVar.n) {
                                arrayList.add(obdVar);
                                B(obdVar);
                                bm.g3(obdVar.O, 4000L);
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

    public static mv9 p(ArrayList arrayList) {
        int size = arrayList.size();
        mv9 mv9Var = null;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            mv9 mv9Var2 = (mv9) obj;
            if (mv9Var == null || mv9Var2.f0 > mv9Var.f0) {
                mv9Var = mv9Var2;
            }
        }
        return mv9Var;
    }

    public static void q(boolean z) {
        boolean z2;
        if (j == z) {
            return;
        }
        j = z;
        for (obd obdVar : a.values()) {
            xbd xbdVar = obdVar.v;
            if (xbdVar != null && xbdVar.o != z) {
                xbdVar.o = z;
                z zVar = xbdVar.e;
                if (zVar != null) {
                    if (xbdVar.m && !z) {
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

    public static void r(xbd xbdVar) {
        obd g2 = g(xbdVar);
        if (g2 == null) {
            return;
        }
        g2.z = Math.max(0, g2.z - 1);
        g2.A = System.currentTimeMillis();
        E();
        i();
        F();
    }

    public static void s(obd obdVar) {
        bm.r(obdVar.O);
        if (!g.remove(obdVar)) {
            return;
        }
        E();
        o();
    }

    public static void t(int i2, String str, long j2) {
        for (obd obdVar : a.values()) {
            if (obdVar.o && obdVar.b == i2 && obdVar.n == j2) {
                a(obdVar, D(str), obdVar.r);
            }
        }
    }

    public static void u(xbd xbdVar) {
        boolean z;
        obd g2 = g(xbdVar);
        if (g2 == null) {
            return;
        }
        g2.z++;
        g2.A = System.currentTimeMillis();
        boolean z2 = j;
        if (xbdVar.o != z2) {
            xbdVar.o = z2;
            z zVar = xbdVar.e;
            if (zVar != null) {
                if (xbdVar.m && !z2) {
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
        StringBuilder l2 = ss9.l(i2, "tg-widget:preview/", "/");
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
            obd obdVar = new obd(sb, i2, 0L, 0, 0L, tL_messageMediaWidget, true);
            obdVar.B = true;
            concurrentHashMap.putIfAbsent(sb, obdVar);
        }
        return sb;
    }

    public static void x(obd obdVar, xbd xbdVar, long j2, TLRPC.WidgetQueryType widgetQueryType, byte[] bArr) {
        boolean[] zArr = new boolean[1];
        int[] iArr = new int[1];
        wg7 wg7Var = new wg7(zArr, ConnectionsManager.getInstance(obdVar.b), iArr, xbdVar, j2, (byte) 24);
        z(obdVar, widgetQueryType, bArr, iArr, new so3(zArr, wg7Var, xbdVar, j2));
        bm.g3(wg7Var, 30000L);
    }

    public static void y(String str, Set set) {
        Iterator it = set.iterator();
        while (it.hasNext()) {
            if (((String) it.next()).startsWith(str)) {
                it.remove();
            }
        }
    }

    public static void z(obd obdVar, TLRPC.WidgetQueryType widgetQueryType, byte[] bArr, int[] iArr, so3 so3Var) {
        boolean z;
        TLRPC.TL_messages_getBotWidgetQueryAnswer tL_messages_getBotWidgetQueryAnswer;
        if ((widgetQueryType instanceof TLRPC.TL_widgetQueryTypeData) && !((TLRPC.TL_widgetQueryTypeData) widgetQueryType).with_wallet) {
            z = true;
        } else {
            z = false;
        }
        int i2 = obdVar.b;
        boolean z2 = k[i2];
        if (z2 && !z) {
            TLRPC.TL_error tL_error = new TLRPC.TL_error();
            tL_error.code = 400;
            tL_error.text = "WIDGET_QUERY_TYPE_UNSUPPORTED";
            bm.f3(new l8d(so3Var, tL_error, (byte) 9));
        } else if (obdVar.o) {
            TL_bots.getProfileWidgetQueryAnswer getprofilewidgetqueryanswer = new TL_bots.getProfileWidgetQueryAnswer();
            getprofilewidgetqueryanswer.bot = oj7.s1(i2).o1(obdVar.n);
            getprofilewidgetqueryanswer.query_type = widgetQueryType;
            getprofilewidgetqueryanswer.data = bArr;
            iArr[0] = ConnectionsManager.getInstance(i2).sendRequestTyped(getprofilewidgetqueryanswer, new tc((byte) 0), new i9b(so3Var, (byte) 16));
        } else {
            if (z2) {
                tL_messages_getBotWidgetQueryAnswer = new TLRPC.TL_messages_getBotWidgetQueryAnswer_layer233();
            } else {
                tL_messages_getBotWidgetQueryAnswer = new TLRPC.TL_messages_getBotWidgetQueryAnswer();
            }
            tL_messages_getBotWidgetQueryAnswer.peer = oj7.s1(i2).j1(obdVar.c);
            tL_messages_getBotWidgetQueryAnswer.msg_id = obdVar.d;
            tL_messages_getBotWidgetQueryAnswer.query_type = widgetQueryType;
            tL_messages_getBotWidgetQueryAnswer.data = bArr;
            iArr[0] = ConnectionsManager.getInstance(i2).sendRequestTyped(tL_messages_getBotWidgetQueryAnswer, new tc((byte) 0), new za5(z2, obdVar, widgetQueryType, bArr, iArr, so3Var));
        }
    }
}
