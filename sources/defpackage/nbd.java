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
public abstract class nbd {
    public static boolean i;
    public static boolean j;
    public static final ConcurrentHashMap a = new ConcurrentHashMap();
    public static final ConcurrentHashMap b = new ConcurrentHashMap();
    public static final HashMap c = new HashMap();
    public static final HashMap d = new HashMap();
    public static final gxa e = new gxa((byte) 25);
    public static final ArrayList f = new ArrayList();
    public static final ArrayList g = new ArrayList();
    public static final ArrayList h = new ArrayList();
    public static final boolean[] k = new boolean[4];
    public static final HashMap l = new HashMap();
    public static final yef m = new yef((byte) 29);

    public static boolean A() {
        for (kbd kbdVar : a.values()) {
            tbd tbdVar = kbdVar.v;
            jv9 jv9Var = kbdVar.y;
            if (kbdVar.z != 0 && tbdVar != null && jv9Var != null && !kbdVar.L && !tbdVar.e()) {
                String j2 = j(kbdVar.a, tbdVar, jv9Var.v0());
                if (j2.equals("placeholder") || j2.startsWith("cache of width")) {
                    return false;
                }
            }
        }
        return true;
    }

    public static void B(kbd kbdVar) {
        tbd tbdVar = kbdVar.v;
        if (kbdVar.L) {
            if (kbdVar.D >= 2) {
                return;
            }
            kbdVar.L = false;
            tbdVar.n();
        }
        tbdVar.a();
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
        for (kbd kbdVar : a.values()) {
            if (kbdVar.v != null && kbdVar.z == 0 && !g.contains(kbdVar)) {
                arrayList.add(kbdVar);
            }
        }
        Collections.sort(arrayList, new nna((byte) 21));
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            tbd tbdVar = ((kbd) arrayList.get(i2)).v;
            if (i2 >= 4) {
                tbdVar.n();
            }
            if (i2 >= 12 && tbdVar.e == null) {
                tbdVar.f = null;
            }
        }
    }

    public static void F() {
        long j2;
        tbd tbdVar;
        StringBuilder sb;
        long j3;
        HashMap hashMap = new HashMap();
        for (kbd kbdVar : a.values()) {
            long j4 = kbdVar.l;
            boolean z = kbdVar.o;
            if (j4 != 0 || z) {
                if (!kbdVar.k && kbdVar.z != 0 && !j && (tbdVar = kbdVar.v) != null && tbdVar.e != null && tbdVar.z) {
                    int i2 = kbdVar.b;
                    if (z) {
                        sb = new StringBuilder();
                        sb.append(i2);
                        sb.append("/bot");
                        j3 = kbdVar.n;
                    } else {
                        sb = new StringBuilder();
                        sb.append(i2);
                        sb.append("/");
                        j3 = kbdVar.l;
                    }
                    sb.append(j3);
                    hashMap.put(sb.toString(), kbdVar);
                }
            }
        }
        HashMap hashMap2 = l;
        Iterator it = hashMap2.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            if (!hashMap.containsKey(entry.getKey())) {
                mbd mbdVar = (mbd) entry.getValue();
                bm.r(mbdVar.g);
                if (mbdVar.f != 0) {
                    ConnectionsManager.getInstance(mbdVar.a).cancelRequest(mbdVar.f, true);
                }
                it.remove();
            }
        }
        for (Map.Entry entry2 : hashMap.entrySet()) {
            if (!hashMap2.containsKey(entry2.getKey())) {
                kbd kbdVar2 = (kbd) entry2.getValue();
                int i3 = kbdVar2.b;
                long j5 = kbdVar2.l;
                if (kbdVar2.o) {
                    j2 = kbdVar2.n;
                } else {
                    j2 = 0;
                }
                mbd mbdVar2 = new mbd(j5, i3, j2);
                mbdVar2.d = kbdVar2.s;
                hashMap2.put((String) entry2.getKey(), mbdVar2);
                bm.g3(mbdVar2.g, mbdVar2.e * 1000);
            }
        }
    }

    public static boolean G(kbd kbdVar) {
        if (kbdVar.i && !kbdVar.k && lj7.s1(kbdVar.b).n4.w0.f) {
            return true;
        }
        return false;
    }

    public static void a(kbd kbdVar, String str, String str2) {
        if (!TextUtils.equals(kbdVar.q, str) || !TextUtils.equals(kbdVar.r, str2)) {
            kbdVar.q = str;
            kbdVar.r = str2;
            TLRPC.TL_messageMediaWidget tL_messageMediaWidget = kbdVar.t;
            if (tL_messageMediaWidget != null) {
                tL_messageMediaWidget.chat_data = str;
                tL_messageMediaWidget.public_data = str2;
                tL_messageMediaWidget.public_data_hash = kbdVar.s;
            }
            tbd tbdVar = kbdVar.v;
            if (tbdVar != null) {
                tbdVar.i(f(str, str2));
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

    public static int c(String str, tbd tbdVar, int i2) {
        kbd kbdVar;
        int i3;
        int i4;
        int i5;
        if (m(str)) {
            kbdVar = (kbd) a.get(str);
        } else {
            kbdVar = null;
        }
        int i6 = 0;
        if (kbdVar == null) {
            return 0;
        }
        if (kbdVar.f > 0) {
            return bm.M(Math.max(50, Math.min(600, i3)));
        }
        if (tbdVar != null && Math.abs(tbdVar.j - i2) <= 1) {
            i4 = tbdVar.h;
        } else {
            i4 = 0;
        }
        if (i4 > 0) {
            return Math.min(bm.M(600.0f), Math.max(bm.M(50.0f), i4));
        }
        lbd lbdVar = (lbd) b.get(kbdVar.a());
        if (lbdVar != null) {
            int e2 = e(i2);
            synchronized (lbdVar) {
                ArrayList arrayList = lbdVar.a;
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

    public static String d(kbd kbdVar) {
        TLRPC.User user;
        try {
            JSONObject jSONObject = new JSONObject();
            boolean z = kbdVar.h;
            boolean z2 = kbdVar.i;
            jSONObject.put("isCopy", z);
            jSONObject.put("canQuery", z2);
            jSONObject.put("backgroundQuery", kbdVar.j);
            jSONObject.put("preview", kbdVar.k);
            jSONObject.put("wallet", G(kbdVar));
            Object obj = kbdVar.m;
            if (obj != null) {
                jSONObject.put("chatType", obj);
            }
            if (kbdVar.o) {
                jSONObject.put("surface", "profile");
            }
            if (z2) {
                user = dlc.h(kbdVar.b).f();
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
                String p = rlc.p(user);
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

    public static kbd g(tbd tbdVar) {
        if (tbdVar == null) {
            return null;
        }
        return (kbd) a.get(tbdVar.a);
    }

    public static tbd h(String str) {
        kbd kbdVar;
        String str2;
        if (m(str)) {
            kbdVar = (kbd) a.get(str);
        } else {
            kbdVar = null;
        }
        if (kbdVar == null || z.a()) {
            return null;
        }
        synchronized (kbdVar) {
            tbd tbdVar = kbdVar.v;
            if (tbdVar == null) {
                String str3 = kbdVar.u;
                if (str3 == null) {
                    str3 = l(kbdVar.g);
                    kbdVar.u = str3;
                }
                if (str3 == null) {
                    return null;
                }
                tbd tbdVar2 = new tbd(a.b, kbdVar.a, kbdVar.u);
                try {
                    str2 = hi6.D0().y.toLanguageTag();
                } catch (Exception unused) {
                    str2 = null;
                }
                tbdVar2.s = str2;
                tbdVar2.t = null;
                int i2 = kbdVar.b;
                long j2 = kbdVar.n;
                long j3 = 0;
                if (j2 != 0) {
                    j3 = j2 ^ ((i2 + 1) << 56);
                }
                tbdVar2.A = j3;
                String d2 = d(kbdVar);
                if (d2 != null) {
                    tbdVar2.v = d2;
                }
                tbdVar2.i(f(kbdVar.q, kbdVar.r));
                tbdVar2.d = m;
                kbdVar.v = tbdVar2;
                tbdVar = tbdVar2;
            }
            return tbdVar;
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
        for (kbd kbdVar : hashMap.values()) {
            JSONObject jSONObject2 = (JSONObject) c.get(kbdVar.a());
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
            zl7 a0 = zl7.a0(kbdVar.b);
            a0.a.b(new ge7(a0, str2, kbdVar.c, kbdVar.d, (byte) 10));
        }
        hashMap.clear();
    }

    public static String j(String str, tbd tbdVar, int i2) {
        kbd kbdVar;
        int[] iArr = null;
        if (m(str)) {
            kbdVar = (kbd) a.get(str);
        } else {
            kbdVar = null;
        }
        if (kbdVar == null) {
            return "none";
        }
        if (kbdVar.f > 0) {
            return "anchor " + kbdVar.f;
        } else if (tbdVar != null && Math.abs(tbdVar.j - i2) <= 1 && tbdVar.h > 0) {
            return "frame";
        } else {
            lbd lbdVar = (lbd) b.get(kbdVar.a());
            if (lbdVar != null) {
                int e2 = e(i2);
                synchronized (lbdVar) {
                    ArrayList arrayList = lbdVar.a;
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

    public static lbd k(String str) {
        ConcurrentHashMap concurrentHashMap = b;
        lbd lbdVar = (lbd) concurrentHashMap.get(str);
        if (lbdVar == null) {
            lbd lbdVar2 = new lbd();
            lbd lbdVar3 = (lbd) concurrentHashMap.putIfAbsent(str, lbdVar2);
            if (lbdVar3 == null) {
                return lbdVar2;
            }
            return lbdVar3;
        }
        return lbdVar;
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
                    bg4.b(sb.toString());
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
            bg4.g(e2, true);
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
                kbd kbdVar = null;
                for (int size = arrayList2.size() - 1; size >= 0; size--) {
                    kbd kbdVar2 = (kbd) arrayList2.get(size);
                    if (kbdVar2.B) {
                        long j3 = 9223372036854775806L;
                        for (kbd kbdVar3 : a.values()) {
                            if (kbdVar3.z != 0 && kbdVar3.b == kbdVar2.b && kbdVar3.c == kbdVar2.c) {
                                j3 = Math.min(j3, Math.abs(kbdVar3.d - kbdVar2.d));
                            }
                        }
                        if (j3 < j2) {
                            kbdVar = kbdVar2;
                            j2 = j3;
                        }
                    }
                }
                if (kbdVar != null) {
                    arrayList2.remove(kbdVar);
                    tbd tbdVar = kbdVar.v;
                    if (tbdVar != null && !kbdVar.L && kbdVar.z <= 0) {
                        String j4 = j(kbdVar.a, tbdVar, kbdVar.M);
                        if (j4.equals("placeholder") || j4.startsWith("cache of width")) {
                            tbdVar.m(kbdVar.M);
                            if (tbdVar.r == null) {
                                tbdVar.k(ecd.a(null, kbdVar.N));
                            }
                            if (!tbdVar.n) {
                                arrayList.add(kbdVar);
                                B(kbdVar);
                                bm.g3(kbdVar.O, 4000L);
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

    public static jv9 p(ArrayList arrayList) {
        int size = arrayList.size();
        jv9 jv9Var = null;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            jv9 jv9Var2 = (jv9) obj;
            if (jv9Var == null || jv9Var2.f0 > jv9Var.f0) {
                jv9Var = jv9Var2;
            }
        }
        return jv9Var;
    }

    public static void q(boolean z) {
        boolean z2;
        if (j == z) {
            return;
        }
        j = z;
        for (kbd kbdVar : a.values()) {
            tbd tbdVar = kbdVar.v;
            if (tbdVar != null && tbdVar.o != z) {
                tbdVar.o = z;
                z zVar = tbdVar.e;
                if (zVar != null) {
                    if (tbdVar.m && !z) {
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

    public static void r(tbd tbdVar) {
        kbd g2 = g(tbdVar);
        if (g2 == null) {
            return;
        }
        g2.z = Math.max(0, g2.z - 1);
        g2.A = System.currentTimeMillis();
        E();
        i();
        F();
    }

    public static void s(kbd kbdVar) {
        bm.r(kbdVar.O);
        if (!g.remove(kbdVar)) {
            return;
        }
        E();
        o();
    }

    public static void t(int i2, String str, long j2) {
        for (kbd kbdVar : a.values()) {
            if (kbdVar.o && kbdVar.b == i2 && kbdVar.n == j2) {
                a(kbdVar, D(str), kbdVar.r);
            }
        }
    }

    public static void u(tbd tbdVar) {
        boolean z;
        kbd g2 = g(tbdVar);
        if (g2 == null) {
            return;
        }
        g2.z++;
        g2.A = System.currentTimeMillis();
        boolean z2 = j;
        if (tbdVar.o != z2) {
            tbdVar.o = z2;
            z zVar = tbdVar.e;
            if (zVar != null) {
                if (tbdVar.m && !z2) {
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
        StringBuilder l2 = ps9.l(i2, "tg-widget:preview/", "/");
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
            kbd kbdVar = new kbd(sb, i2, 0L, 0, 0L, tL_messageMediaWidget, true);
            kbdVar.B = true;
            concurrentHashMap.putIfAbsent(sb, kbdVar);
        }
        return sb;
    }

    public static void x(kbd kbdVar, tbd tbdVar, long j2, TLRPC.WidgetQueryType widgetQueryType, byte[] bArr) {
        boolean[] zArr = new boolean[1];
        int[] iArr = new int[1];
        tg7 tg7Var = new tg7(zArr, ConnectionsManager.getInstance(kbdVar.b), iArr, tbdVar, j2, (byte) 24);
        z(kbdVar, widgetQueryType, bArr, iArr, new so3(zArr, tg7Var, tbdVar, j2));
        bm.g3(tg7Var, 30000L);
    }

    public static void y(String str, Set set) {
        Iterator it = set.iterator();
        while (it.hasNext()) {
            if (((String) it.next()).startsWith(str)) {
                it.remove();
            }
        }
    }

    public static void z(kbd kbdVar, TLRPC.WidgetQueryType widgetQueryType, byte[] bArr, int[] iArr, so3 so3Var) {
        boolean z;
        TLRPC.TL_messages_getBotWidgetQueryAnswer tL_messages_getBotWidgetQueryAnswer;
        if ((widgetQueryType instanceof TLRPC.TL_widgetQueryTypeData) && !((TLRPC.TL_widgetQueryTypeData) widgetQueryType).with_wallet) {
            z = true;
        } else {
            z = false;
        }
        int i2 = kbdVar.b;
        boolean z2 = k[i2];
        if (z2 && !z) {
            TLRPC.TL_error tL_error = new TLRPC.TL_error();
            tL_error.code = 400;
            tL_error.text = "WIDGET_QUERY_TYPE_UNSUPPORTED";
            bm.f3(new r8d(so3Var, tL_error, (byte) 8));
        } else if (kbdVar.o) {
            TL_bots.getProfileWidgetQueryAnswer getprofilewidgetqueryanswer = new TL_bots.getProfileWidgetQueryAnswer();
            getprofilewidgetqueryanswer.bot = lj7.s1(i2).o1(kbdVar.n);
            getprofilewidgetqueryanswer.query_type = widgetQueryType;
            getprofilewidgetqueryanswer.data = bArr;
            iArr[0] = ConnectionsManager.getInstance(i2).sendRequestTyped(getprofilewidgetqueryanswer, new tc((byte) 0), new f9b(so3Var, (byte) 16));
        } else {
            if (z2) {
                tL_messages_getBotWidgetQueryAnswer = new TLRPC.TL_messages_getBotWidgetQueryAnswer_layer233();
            } else {
                tL_messages_getBotWidgetQueryAnswer = new TLRPC.TL_messages_getBotWidgetQueryAnswer();
            }
            tL_messages_getBotWidgetQueryAnswer.peer = lj7.s1(i2).j1(kbdVar.c);
            tL_messages_getBotWidgetQueryAnswer.msg_id = kbdVar.d;
            tL_messages_getBotWidgetQueryAnswer.query_type = widgetQueryType;
            tL_messages_getBotWidgetQueryAnswer.data = bArr;
            iArr[0] = ConnectionsManager.getInstance(i2).sendRequestTyped(tL_messages_getBotWidgetQueryAnswer, new tc((byte) 0), new va5(z2, kbdVar, widgetQueryType, bArr, iArr, so3Var));
        }
    }
}
