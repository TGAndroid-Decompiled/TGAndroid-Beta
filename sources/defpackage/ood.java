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
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tlgen.TLMethod_bots_getProfileWidgetQueryAnswer;
import org.telegram.tlgen.TLMethod_messages_getBotWidgetQueryAnswer;
import org.telegram.utils.twidget.z;
public abstract class ood {
    public static boolean i;
    public static boolean j;
    public static final ConcurrentHashMap a = new ConcurrentHashMap();
    public static final ConcurrentHashMap b = new ConcurrentHashMap();
    public static final HashMap c = new HashMap();
    public static final HashMap d = new HashMap();
    public static final ccb e = new ccb((byte) 24);
    public static final ArrayList f = new ArrayList();
    public static final ArrayList g = new ArrayList();
    public static final ArrayList h = new ArrayList();
    public static final HashMap k = new HashMap();
    public static final kod l = new kod((byte) 0);

    public static void A(lod lodVar) {
        wod wodVar = lodVar.v;
        if (lodVar.L) {
            if (lodVar.D >= 2) {
                return;
            }
            lodVar.L = false;
            wodVar.n();
        }
        wodVar.a();
    }

    public static String B(int i2, int i3, long j2) {
        return i2 + "/" + j2 + "/" + i3;
    }

    public static String C(String str) {
        if (str != null && !str.isEmpty()) {
            return str;
        }
        return null;
    }

    public static void D() {
        ArrayList arrayList = new ArrayList();
        for (lod lodVar : a.values()) {
            if (lodVar.v != null && lodVar.z == 0 && !g.contains(lodVar)) {
                arrayList.add(lodVar);
            }
        }
        Collections.sort(arrayList, new zfa((byte) 29));
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            wod wodVar = ((lod) arrayList.get(i2)).v;
            if (i2 >= 4) {
                wodVar.n();
            }
            if (i2 >= 12 && wodVar.e == null) {
                wodVar.f = null;
            }
        }
    }

    public static void E() {
        long j2;
        wod wodVar;
        StringBuilder sb;
        long j3;
        HashMap hashMap = new HashMap();
        for (lod lodVar : a.values()) {
            long j4 = lodVar.l;
            boolean z = lodVar.o;
            if (j4 != 0 || z) {
                if (!lodVar.k && lodVar.z != 0 && !j && (wodVar = lodVar.v) != null && wodVar.e != null && wodVar.z) {
                    int i2 = lodVar.b;
                    if (z) {
                        sb = new StringBuilder();
                        sb.append(i2);
                        sb.append("/bot");
                        j3 = lodVar.n;
                    } else {
                        sb = new StringBuilder();
                        sb.append(i2);
                        sb.append("/");
                        j3 = lodVar.l;
                    }
                    sb.append(j3);
                    hashMap.put(sb.toString(), lodVar);
                }
            }
        }
        HashMap hashMap2 = k;
        Iterator it = hashMap2.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            if (!hashMap.containsKey(entry.getKey())) {
                nod nodVar = (nod) entry.getValue();
                cn.r(nodVar.g);
                if (nodVar.f != 0) {
                    ConnectionsManager.getInstance(nodVar.a).cancelRequest(nodVar.f, true);
                }
                it.remove();
            }
        }
        for (Map.Entry entry2 : hashMap.entrySet()) {
            if (!hashMap2.containsKey(entry2.getKey())) {
                lod lodVar2 = (lod) entry2.getValue();
                int i3 = lodVar2.b;
                long j5 = lodVar2.l;
                if (lodVar2.o) {
                    j2 = lodVar2.n;
                } else {
                    j2 = 0;
                }
                nod nodVar2 = new nod(j5, i3, j2);
                nodVar2.d = lodVar2.s;
                hashMap2.put((String) entry2.getKey(), nodVar2);
                cn.h3(nodVar2.g, nodVar2.e * 1000);
            }
        }
    }

    public static boolean F(lod lodVar) {
        if (lodVar.i && !lodVar.k && pq7.v1(lodVar.b).r4.B0.f) {
            return true;
        }
        return false;
    }

    public static void a(lod lodVar, String str, String str2) {
        if (!TextUtils.equals(lodVar.q, str) || !TextUtils.equals(lodVar.r, str2)) {
            lodVar.q = str;
            lodVar.r = str2;
            TLRPC.TL_messageMediaWidget tL_messageMediaWidget = lodVar.t;
            if (tL_messageMediaWidget != null) {
                tL_messageMediaWidget.chat_data = str;
                tL_messageMediaWidget.public_data = str2;
                tL_messageMediaWidget.public_data_hash = lodVar.s;
            }
            wod wodVar = lodVar.v;
            if (wodVar != null) {
                wodVar.i(f(str, str2));
            }
        }
    }

    public static void b() {
        ArrayList arrayList = h;
        if (!arrayList.isEmpty() && z()) {
            ArrayList arrayList2 = new ArrayList(arrayList);
            int size = arrayList2.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList2.get(i2);
                i2++;
                cn.g3((Runnable) obj);
            }
        }
    }

    public static int c(String str, wod wodVar, int i2) {
        lod lodVar;
        int i3;
        int i4;
        int i5;
        if (m(str)) {
            lodVar = (lod) a.get(str);
        } else {
            lodVar = null;
        }
        int i6 = 0;
        if (lodVar == null) {
            return 0;
        }
        if (lodVar.f > 0) {
            return cn.M(Math.max(50, Math.min(600, i3)));
        }
        if (wodVar != null && Math.abs(wodVar.j - i2) <= 1) {
            i4 = wodVar.h;
        } else {
            i4 = 0;
        }
        if (i4 > 0) {
            return Math.min(cn.M(600.0f), Math.max(cn.M(50.0f), i4));
        }
        mod modVar = (mod) b.get(lodVar.a());
        if (modVar != null) {
            int e2 = e(i2);
            synchronized (modVar) {
                ArrayList arrayList = modVar.a;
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
        return cn.M(Math.max(50, Math.min(600, i6)));
    }

    public static String d(lod lodVar) {
        TLRPC.User user;
        try {
            JSONObject jSONObject = new JSONObject();
            boolean z = lodVar.h;
            boolean z2 = lodVar.i;
            jSONObject.put("isCopy", z);
            jSONObject.put("canQuery", z2);
            jSONObject.put("backgroundQuery", lodVar.j);
            jSONObject.put("preview", lodVar.k);
            jSONObject.put("wallet", F(lodVar));
            Object obj = lodVar.m;
            if (obj != null) {
                jSONObject.put("chatType", obj);
            }
            if (lodVar.o) {
                jSONObject.put("surface", "profile");
            }
            if (z2) {
                user = hwc.h(lodVar.b).f();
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
                String p = uwc.p(user);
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
        return Math.round(i2 / cn.p);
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

    public static lod g(wod wodVar) {
        if (wodVar == null) {
            return null;
        }
        return (lod) a.get(wodVar.a);
    }

    public static wod h(String str) {
        lod lodVar;
        String str2;
        if (m(str)) {
            lodVar = (lod) a.get(str);
        } else {
            lodVar = null;
        }
        if (lodVar == null || z.a()) {
            return null;
        }
        synchronized (lodVar) {
            wod wodVar = lodVar.v;
            if (wodVar == null) {
                String str3 = lodVar.u;
                if (str3 == null) {
                    str3 = l(lodVar.g);
                    lodVar.u = str3;
                }
                if (str3 == null) {
                    return null;
                }
                wod wodVar2 = new wod(a.b, lodVar.a, lodVar.u);
                try {
                    str2 = xo6.D0().y.toLanguageTag();
                } catch (Exception unused) {
                    str2 = null;
                }
                wodVar2.s = str2;
                wodVar2.t = null;
                int i2 = lodVar.b;
                long j2 = lodVar.n;
                long j3 = 0;
                if (j2 != 0) {
                    j3 = j2 ^ ((i2 + 1) << 56);
                }
                wodVar2.A = j3;
                String d2 = d(lodVar);
                if (d2 != null) {
                    wodVar2.v = d2;
                }
                wodVar2.i(f(lodVar.q, lodVar.r));
                wodVar2.d = l;
                lodVar.v = wodVar2;
                wodVar = wodVar2;
            }
            return wodVar;
        }
    }

    public static void i() {
        JSONObject jSONObject;
        String str;
        cn.r(e);
        HashMap hashMap = d;
        if (hashMap.isEmpty()) {
            return;
        }
        for (lod lodVar : hashMap.values()) {
            JSONObject jSONObject2 = (JSONObject) c.get(lodVar.a());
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
            et7 a0 = et7.a0(lodVar.b);
            a0.a.b(new ll7(a0, str2, lodVar.c, lodVar.d, (byte) 10));
        }
        hashMap.clear();
    }

    public static String j(String str, wod wodVar, int i2) {
        lod lodVar;
        int[] iArr = null;
        if (m(str)) {
            lodVar = (lod) a.get(str);
        } else {
            lodVar = null;
        }
        if (lodVar == null) {
            return "none";
        }
        if (lodVar.f > 0) {
            return "anchor " + lodVar.f;
        } else if (wodVar != null && Math.abs(wodVar.j - i2) <= 1 && wodVar.h > 0) {
            return "frame";
        } else {
            mod modVar = (mod) b.get(lodVar.a());
            if (modVar != null) {
                int e2 = e(i2);
                synchronized (modVar) {
                    ArrayList arrayList = modVar.a;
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

    public static mod k(String str) {
        ConcurrentHashMap concurrentHashMap = b;
        mod modVar = (mod) concurrentHashMap.get(str);
        if (modVar == null) {
            mod modVar2 = new mod();
            mod modVar3 = (mod) concurrentHashMap.putIfAbsent(str, modVar2);
            if (modVar3 == null) {
                return modVar2;
            }
            return modVar3;
        }
        return modVar;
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
                if (g41.a) {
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
                    tk4.b(sb.toString());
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
            tk4.g(e2, true);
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
                lod lodVar = null;
                for (int size = arrayList2.size() - 1; size >= 0; size--) {
                    lod lodVar2 = (lod) arrayList2.get(size);
                    if (lodVar2.B) {
                        long j3 = 9223372036854775806L;
                        for (lod lodVar3 : a.values()) {
                            if (lodVar3.z != 0 && lodVar3.b == lodVar2.b && lodVar3.c == lodVar2.c) {
                                j3 = Math.min(j3, Math.abs(lodVar3.d - lodVar2.d));
                            }
                        }
                        if (j3 < j2) {
                            lodVar = lodVar2;
                            j2 = j3;
                        }
                    }
                }
                if (lodVar != null) {
                    arrayList2.remove(lodVar);
                    wod wodVar = lodVar.v;
                    if (wodVar != null && !lodVar.L && lodVar.z <= 0) {
                        String j4 = j(lodVar.a, wodVar, lodVar.M);
                        if (j4.equals("placeholder") || j4.startsWith("cache of width")) {
                            wodVar.m(lodVar.M);
                            if (wodVar.r == null) {
                                wodVar.k(hpd.a(null, lodVar.N));
                            }
                            if (!wodVar.n) {
                                arrayList.add(lodVar);
                                A(lodVar);
                                cn.h3(lodVar.O, 4000L);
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

    public static z3a p(ArrayList arrayList) {
        int size = arrayList.size();
        z3a z3aVar = null;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            z3a z3aVar2 = (z3a) obj;
            if (z3aVar == null || z3aVar2.i0 > z3aVar.i0) {
                z3aVar = z3aVar2;
            }
        }
        return z3aVar;
    }

    public static void q(boolean z) {
        boolean z2;
        if (j == z) {
            return;
        }
        j = z;
        for (lod lodVar : a.values()) {
            wod wodVar = lodVar.v;
            if (wodVar != null && wodVar.o != z) {
                wodVar.o = z;
                z zVar = wodVar.e;
                if (zVar != null) {
                    if (wodVar.m && !z) {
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
        E();
    }

    public static void r(wod wodVar) {
        lod g2 = g(wodVar);
        if (g2 == null) {
            return;
        }
        g2.z = Math.max(0, g2.z - 1);
        g2.A = System.currentTimeMillis();
        D();
        i();
        E();
    }

    public static void s(lod lodVar) {
        cn.r(lodVar.O);
        if (!g.remove(lodVar)) {
            return;
        }
        D();
        o();
    }

    public static void t(int i2, String str, long j2) {
        for (lod lodVar : a.values()) {
            if (lodVar.o && lodVar.b == i2 && lodVar.n == j2) {
                a(lodVar, C(str), lodVar.r);
            }
        }
    }

    public static void u(wod wodVar) {
        boolean z;
        lod g2 = g(wodVar);
        if (g2 == null) {
            return;
        }
        g2.z++;
        g2.A = System.currentTimeMillis();
        boolean z2 = j;
        if (wodVar.o != z2) {
            wodVar.o = z2;
            z zVar = wodVar.e;
            if (zVar != null) {
                if (wodVar.m && !z2) {
                    z = true;
                } else {
                    z = false;
                }
                zVar.g(z);
            }
        }
        if (g2.B) {
            A(g2);
        } else {
            g2.C = true;
        }
        D();
        E();
    }

    public static void v(int i2) {
        cn.g3(new bz0(i2, (byte) 17));
    }

    public static String w(int i2, TLRPC.BotInlineResult botInlineResult) {
        TLRPC.TL_botInlineMessageWidget tL_botInlineMessageWidget = (TLRPC.TL_botInlineMessageWidget) botInlineResult.send_message;
        StringBuilder k2 = xyb.k(i2, "tg-widget:preview/", "/");
        k2.append(botInlineResult.query_id);
        k2.append("/");
        k2.append(botInlineResult.id);
        k2.append("/");
        k2.append(Arrays.hashCode(tL_botInlineMessageWidget.payload));
        String sb = k2.toString();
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
            lod lodVar = new lod(sb, i2, 0L, 0, 0L, tL_messageMediaWidget, true);
            lodVar.B = true;
            concurrentHashMap.putIfAbsent(sb, lodVar);
        }
        return sb;
    }

    public static void x(lod lodVar, wod wodVar, long j2, TLRPC.WidgetQueryType widgetQueryType, byte[] bArr) {
        boolean[] zArr = new boolean[1];
        int i2 = lodVar.b;
        int[] iArr = new int[1];
        sn7 sn7Var = new sn7(zArr, ConnectionsManager.getInstance(i2), iArr, wodVar, j2, (byte) 24);
        final ls3 ls3Var = new ls3(zArr, sn7Var, wodVar, j2);
        if (lodVar.o) {
            TLMethod_bots_getProfileWidgetQueryAnswer tLMethod_bots_getProfileWidgetQueryAnswer = new TLMethod_bots_getProfileWidgetQueryAnswer();
            tLMethod_bots_getProfileWidgetQueryAnswer.bot = pq7.v1(i2).r1(lodVar.n);
            tLMethod_bots_getProfileWidgetQueryAnswer.query_type = widgetQueryType;
            tLMethod_bots_getProfileWidgetQueryAnswer.data = bArr;
            iArr[0] = ConnectionsManager.getInstance(i2).sendRequestTyped(tLMethod_bots_getProfileWidgetQueryAnswer, new oc((byte) 0), new dyc() {
                @Override
                public final void a(Object obj, Object obj2) {
                    byte b2 = r2;
                    ls3 ls3Var2 = ls3Var;
                    TLRPC.TL_messages_botWidgetQueryAnswer tL_messages_botWidgetQueryAnswer = (TLRPC.TL_messages_botWidgetQueryAnswer) obj;
                    TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                    switch (b2) {
                        case 0:
                            ls3Var2.a(tL_messages_botWidgetQueryAnswer, tL_error);
                            return;
                        default:
                            ls3Var2.a(tL_messages_botWidgetQueryAnswer, tL_error);
                            return;
                    }
                }
            });
        } else {
            TLMethod_messages_getBotWidgetQueryAnswer tLMethod_messages_getBotWidgetQueryAnswer = new TLMethod_messages_getBotWidgetQueryAnswer();
            tLMethod_messages_getBotWidgetQueryAnswer.peer = pq7.v1(i2).m1(lodVar.c);
            tLMethod_messages_getBotWidgetQueryAnswer.msg_id = lodVar.d;
            tLMethod_messages_getBotWidgetQueryAnswer.query_type = widgetQueryType;
            tLMethod_messages_getBotWidgetQueryAnswer.data = bArr;
            iArr[0] = ConnectionsManager.getInstance(i2).sendRequestTyped(tLMethod_messages_getBotWidgetQueryAnswer, new oc((byte) 0), new dyc() {
                @Override
                public final void a(Object obj, Object obj2) {
                    byte b2 = r2;
                    ls3 ls3Var2 = ls3Var;
                    TLRPC.TL_messages_botWidgetQueryAnswer tL_messages_botWidgetQueryAnswer = (TLRPC.TL_messages_botWidgetQueryAnswer) obj;
                    TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                    switch (b2) {
                        case 0:
                            ls3Var2.a(tL_messages_botWidgetQueryAnswer, tL_error);
                            return;
                        default:
                            ls3Var2.a(tL_messages_botWidgetQueryAnswer, tL_error);
                            return;
                    }
                }
            });
        }
        cn.h3(sn7Var, 30000L);
    }

    public static void y(String str, Set set) {
        Iterator it = set.iterator();
        while (it.hasNext()) {
            if (((String) it.next()).startsWith(str)) {
                it.remove();
            }
        }
    }

    public static boolean z() {
        for (lod lodVar : a.values()) {
            wod wodVar = lodVar.v;
            z3a z3aVar = lodVar.y;
            if (lodVar.z != 0 && wodVar != null && z3aVar != null && !lodVar.L && !wodVar.e()) {
                String j2 = j(lodVar.a, wodVar, z3aVar.v0());
                if (j2.equals("placeholder") || j2.startsWith("cache of width")) {
                    return false;
                }
            }
        }
        return true;
    }
}
