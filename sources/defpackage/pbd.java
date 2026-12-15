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
public abstract class pbd {
    public static boolean i;
    public static boolean j;
    public static final ConcurrentHashMap a = new ConcurrentHashMap();
    public static final ConcurrentHashMap b = new ConcurrentHashMap();
    public static final HashMap c = new HashMap();
    public static final HashMap d = new HashMap();
    public static final hxa e = new hxa((byte) 25);
    public static final ArrayList f = new ArrayList();
    public static final ArrayList g = new ArrayList();
    public static final ArrayList h = new ArrayList();
    public static final boolean[] k = new boolean[4];
    public static final HashMap l = new HashMap();
    public static final aff m = new aff((byte) 29);

    public static boolean A() {
        for (mbd mbdVar : a.values()) {
            vbd vbdVar = mbdVar.v;
            kv9 kv9Var = mbdVar.y;
            if (mbdVar.z != 0 && vbdVar != null && kv9Var != null && !mbdVar.L && !vbdVar.e()) {
                String j2 = j(mbdVar.a, vbdVar, kv9Var.v0());
                if (j2.equals("placeholder") || j2.startsWith("cache of width")) {
                    return false;
                }
            }
        }
        return true;
    }

    public static void B(mbd mbdVar) {
        vbd vbdVar = mbdVar.v;
        if (mbdVar.L) {
            if (mbdVar.D >= 2) {
                return;
            }
            mbdVar.L = false;
            vbdVar.n();
        }
        vbdVar.a();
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
        for (mbd mbdVar : a.values()) {
            if (mbdVar.v != null && mbdVar.z == 0 && !g.contains(mbdVar)) {
                arrayList.add(mbdVar);
            }
        }
        Collections.sort(arrayList, new ona((byte) 21));
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            vbd vbdVar = ((mbd) arrayList.get(i2)).v;
            if (i2 >= 4) {
                vbdVar.n();
            }
            if (i2 >= 12 && vbdVar.e == null) {
                vbdVar.f = null;
            }
        }
    }

    public static void F() {
        long j2;
        vbd vbdVar;
        StringBuilder sb;
        long j3;
        HashMap hashMap = new HashMap();
        for (mbd mbdVar : a.values()) {
            long j4 = mbdVar.l;
            boolean z = mbdVar.o;
            if (j4 != 0 || z) {
                if (!mbdVar.k && mbdVar.z != 0 && !j && (vbdVar = mbdVar.v) != null && vbdVar.e != null && vbdVar.z) {
                    int i2 = mbdVar.b;
                    if (z) {
                        sb = new StringBuilder();
                        sb.append(i2);
                        sb.append("/bot");
                        j3 = mbdVar.n;
                    } else {
                        sb = new StringBuilder();
                        sb.append(i2);
                        sb.append("/");
                        j3 = mbdVar.l;
                    }
                    sb.append(j3);
                    hashMap.put(sb.toString(), mbdVar);
                }
            }
        }
        HashMap hashMap2 = l;
        Iterator it = hashMap2.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            if (!hashMap.containsKey(entry.getKey())) {
                obd obdVar = (obd) entry.getValue();
                bm.r(obdVar.g);
                if (obdVar.f != 0) {
                    ConnectionsManager.getInstance(obdVar.a).cancelRequest(obdVar.f, true);
                }
                it.remove();
            }
        }
        for (Map.Entry entry2 : hashMap.entrySet()) {
            if (!hashMap2.containsKey(entry2.getKey())) {
                mbd mbdVar2 = (mbd) entry2.getValue();
                int i3 = mbdVar2.b;
                long j5 = mbdVar2.l;
                if (mbdVar2.o) {
                    j2 = mbdVar2.n;
                } else {
                    j2 = 0;
                }
                obd obdVar2 = new obd(j5, i3, j2);
                obdVar2.d = mbdVar2.s;
                hashMap2.put((String) entry2.getKey(), obdVar2);
                bm.g3(obdVar2.g, obdVar2.e * 1000);
            }
        }
    }

    public static boolean G(mbd mbdVar) {
        if (mbdVar.i && !mbdVar.k && mj7.s1(mbdVar.b).n4.w0.f) {
            return true;
        }
        return false;
    }

    public static void a(mbd mbdVar, String str, String str2) {
        if (!TextUtils.equals(mbdVar.q, str) || !TextUtils.equals(mbdVar.r, str2)) {
            mbdVar.q = str;
            mbdVar.r = str2;
            TLRPC.TL_messageMediaWidget tL_messageMediaWidget = mbdVar.t;
            if (tL_messageMediaWidget != null) {
                tL_messageMediaWidget.chat_data = str;
                tL_messageMediaWidget.public_data = str2;
                tL_messageMediaWidget.public_data_hash = mbdVar.s;
            }
            vbd vbdVar = mbdVar.v;
            if (vbdVar != null) {
                vbdVar.i(f(str, str2));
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

    public static int c(String str, vbd vbdVar, int i2) {
        mbd mbdVar;
        int i3;
        int i4;
        int i5;
        if (m(str)) {
            mbdVar = (mbd) a.get(str);
        } else {
            mbdVar = null;
        }
        int i6 = 0;
        if (mbdVar == null) {
            return 0;
        }
        if (mbdVar.f > 0) {
            return bm.M(Math.max(50, Math.min(600, i3)));
        }
        if (vbdVar != null && Math.abs(vbdVar.j - i2) <= 1) {
            i4 = vbdVar.h;
        } else {
            i4 = 0;
        }
        if (i4 > 0) {
            return Math.min(bm.M(600.0f), Math.max(bm.M(50.0f), i4));
        }
        nbd nbdVar = (nbd) b.get(mbdVar.a());
        if (nbdVar != null) {
            int e2 = e(i2);
            synchronized (nbdVar) {
                ArrayList arrayList = nbdVar.a;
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

    public static String d(mbd mbdVar) {
        TLRPC.User user;
        try {
            JSONObject jSONObject = new JSONObject();
            boolean z = mbdVar.h;
            boolean z2 = mbdVar.i;
            jSONObject.put("isCopy", z);
            jSONObject.put("canQuery", z2);
            jSONObject.put("backgroundQuery", mbdVar.j);
            jSONObject.put("preview", mbdVar.k);
            jSONObject.put("wallet", G(mbdVar));
            Object obj = mbdVar.m;
            if (obj != null) {
                jSONObject.put("chatType", obj);
            }
            if (mbdVar.o) {
                jSONObject.put("surface", "profile");
            }
            if (z2) {
                user = glc.h(mbdVar.b).f();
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
                String p = tlc.p(user);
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

    public static mbd g(vbd vbdVar) {
        if (vbdVar == null) {
            return null;
        }
        return (mbd) a.get(vbdVar.a);
    }

    public static vbd h(String str) {
        mbd mbdVar;
        String str2;
        if (m(str)) {
            mbdVar = (mbd) a.get(str);
        } else {
            mbdVar = null;
        }
        if (mbdVar == null || z.a()) {
            return null;
        }
        synchronized (mbdVar) {
            vbd vbdVar = mbdVar.v;
            if (vbdVar == null) {
                String str3 = mbdVar.u;
                if (str3 == null) {
                    str3 = l(mbdVar.g);
                    mbdVar.u = str3;
                }
                if (str3 == null) {
                    return null;
                }
                vbd vbdVar2 = new vbd(a.b, mbdVar.a, mbdVar.u);
                try {
                    str2 = ii6.D0().y.toLanguageTag();
                } catch (Exception unused) {
                    str2 = null;
                }
                vbdVar2.s = str2;
                vbdVar2.t = null;
                int i2 = mbdVar.b;
                long j2 = mbdVar.n;
                long j3 = 0;
                if (j2 != 0) {
                    j3 = j2 ^ ((i2 + 1) << 56);
                }
                vbdVar2.A = j3;
                String d2 = d(mbdVar);
                if (d2 != null) {
                    vbdVar2.v = d2;
                }
                vbdVar2.i(f(mbdVar.q, mbdVar.r));
                vbdVar2.d = m;
                mbdVar.v = vbdVar2;
                vbdVar = vbdVar2;
            }
            return vbdVar;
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
        for (mbd mbdVar : hashMap.values()) {
            JSONObject jSONObject2 = (JSONObject) c.get(mbdVar.a());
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
            am7 a0 = am7.a0(mbdVar.b);
            a0.a.b(new he7(a0, str2, mbdVar.c, mbdVar.d, (byte) 10));
        }
        hashMap.clear();
    }

    public static String j(String str, vbd vbdVar, int i2) {
        mbd mbdVar;
        int[] iArr = null;
        if (m(str)) {
            mbdVar = (mbd) a.get(str);
        } else {
            mbdVar = null;
        }
        if (mbdVar == null) {
            return "none";
        }
        if (mbdVar.f > 0) {
            return "anchor " + mbdVar.f;
        } else if (vbdVar != null && Math.abs(vbdVar.j - i2) <= 1 && vbdVar.h > 0) {
            return "frame";
        } else {
            nbd nbdVar = (nbd) b.get(mbdVar.a());
            if (nbdVar != null) {
                int e2 = e(i2);
                synchronized (nbdVar) {
                    ArrayList arrayList = nbdVar.a;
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

    public static nbd k(String str) {
        ConcurrentHashMap concurrentHashMap = b;
        nbd nbdVar = (nbd) concurrentHashMap.get(str);
        if (nbdVar == null) {
            nbd nbdVar2 = new nbd();
            nbd nbdVar3 = (nbd) concurrentHashMap.putIfAbsent(str, nbdVar2);
            if (nbdVar3 == null) {
                return nbdVar2;
            }
            return nbdVar3;
        }
        return nbdVar;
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
                mbd mbdVar = null;
                for (int size = arrayList2.size() - 1; size >= 0; size--) {
                    mbd mbdVar2 = (mbd) arrayList2.get(size);
                    if (mbdVar2.B) {
                        long j3 = 9223372036854775806L;
                        for (mbd mbdVar3 : a.values()) {
                            if (mbdVar3.z != 0 && mbdVar3.b == mbdVar2.b && mbdVar3.c == mbdVar2.c) {
                                j3 = Math.min(j3, Math.abs(mbdVar3.d - mbdVar2.d));
                            }
                        }
                        if (j3 < j2) {
                            mbdVar = mbdVar2;
                            j2 = j3;
                        }
                    }
                }
                if (mbdVar != null) {
                    arrayList2.remove(mbdVar);
                    vbd vbdVar = mbdVar.v;
                    if (vbdVar != null && !mbdVar.L && mbdVar.z <= 0) {
                        String j4 = j(mbdVar.a, vbdVar, mbdVar.M);
                        if (j4.equals("placeholder") || j4.startsWith("cache of width")) {
                            vbdVar.m(mbdVar.M);
                            if (vbdVar.r == null) {
                                vbdVar.k(gcd.a(null, mbdVar.N));
                            }
                            if (!vbdVar.n) {
                                arrayList.add(mbdVar);
                                B(mbdVar);
                                bm.g3(mbdVar.O, 4000L);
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

    public static kv9 p(ArrayList arrayList) {
        int size = arrayList.size();
        kv9 kv9Var = null;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            kv9 kv9Var2 = (kv9) obj;
            if (kv9Var == null || kv9Var2.f0 > kv9Var.f0) {
                kv9Var = kv9Var2;
            }
        }
        return kv9Var;
    }

    public static void q(boolean z) {
        boolean z2;
        if (j == z) {
            return;
        }
        j = z;
        for (mbd mbdVar : a.values()) {
            vbd vbdVar = mbdVar.v;
            if (vbdVar != null && vbdVar.o != z) {
                vbdVar.o = z;
                z zVar = vbdVar.e;
                if (zVar != null) {
                    if (vbdVar.m && !z) {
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

    public static void r(vbd vbdVar) {
        mbd g2 = g(vbdVar);
        if (g2 == null) {
            return;
        }
        g2.z = Math.max(0, g2.z - 1);
        g2.A = System.currentTimeMillis();
        E();
        i();
        F();
    }

    public static void s(mbd mbdVar) {
        bm.r(mbdVar.O);
        if (!g.remove(mbdVar)) {
            return;
        }
        E();
        o();
    }

    public static void t(int i2, String str, long j2) {
        for (mbd mbdVar : a.values()) {
            if (mbdVar.o && mbdVar.b == i2 && mbdVar.n == j2) {
                a(mbdVar, D(str), mbdVar.r);
            }
        }
    }

    public static void u(vbd vbdVar) {
        boolean z;
        mbd g2 = g(vbdVar);
        if (g2 == null) {
            return;
        }
        g2.z++;
        g2.A = System.currentTimeMillis();
        boolean z2 = j;
        if (vbdVar.o != z2) {
            vbdVar.o = z2;
            z zVar = vbdVar.e;
            if (zVar != null) {
                if (vbdVar.m && !z2) {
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
        StringBuilder l2 = qs9.l(i2, "tg-widget:preview/", "/");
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
            mbd mbdVar = new mbd(sb, i2, 0L, 0, 0L, tL_messageMediaWidget, true);
            mbdVar.B = true;
            concurrentHashMap.putIfAbsent(sb, mbdVar);
        }
        return sb;
    }

    public static void x(mbd mbdVar, vbd vbdVar, long j2, TLRPC.WidgetQueryType widgetQueryType, byte[] bArr) {
        boolean[] zArr = new boolean[1];
        int[] iArr = new int[1];
        ug7 ug7Var = new ug7(zArr, ConnectionsManager.getInstance(mbdVar.b), iArr, vbdVar, j2, (byte) 24);
        z(mbdVar, widgetQueryType, bArr, iArr, new so3(zArr, ug7Var, vbdVar, j2));
        bm.g3(ug7Var, 30000L);
    }

    public static void y(String str, Set set) {
        Iterator it = set.iterator();
        while (it.hasNext()) {
            if (((String) it.next()).startsWith(str)) {
                it.remove();
            }
        }
    }

    public static void z(mbd mbdVar, TLRPC.WidgetQueryType widgetQueryType, byte[] bArr, int[] iArr, so3 so3Var) {
        boolean z;
        TLRPC.TL_messages_getBotWidgetQueryAnswer tL_messages_getBotWidgetQueryAnswer;
        if ((widgetQueryType instanceof TLRPC.TL_widgetQueryTypeData) && !((TLRPC.TL_widgetQueryTypeData) widgetQueryType).with_wallet) {
            z = true;
        } else {
            z = false;
        }
        int i2 = mbdVar.b;
        boolean z2 = k[i2];
        if (z2 && !z) {
            TLRPC.TL_error tL_error = new TLRPC.TL_error();
            tL_error.code = 400;
            tL_error.text = "WIDGET_QUERY_TYPE_UNSUPPORTED";
            bm.f3(new j8d(so3Var, tL_error, (byte) 9));
        } else if (mbdVar.o) {
            TL_bots.getProfileWidgetQueryAnswer getprofilewidgetqueryanswer = new TL_bots.getProfileWidgetQueryAnswer();
            getprofilewidgetqueryanswer.bot = mj7.s1(i2).o1(mbdVar.n);
            getprofilewidgetqueryanswer.query_type = widgetQueryType;
            getprofilewidgetqueryanswer.data = bArr;
            iArr[0] = ConnectionsManager.getInstance(i2).sendRequestTyped(getprofilewidgetqueryanswer, new tc((byte) 0), new g9b(so3Var, (byte) 16));
        } else {
            if (z2) {
                tL_messages_getBotWidgetQueryAnswer = new TLRPC.TL_messages_getBotWidgetQueryAnswer_layer233();
            } else {
                tL_messages_getBotWidgetQueryAnswer = new TLRPC.TL_messages_getBotWidgetQueryAnswer();
            }
            tL_messages_getBotWidgetQueryAnswer.peer = mj7.s1(i2).j1(mbdVar.c);
            tL_messages_getBotWidgetQueryAnswer.msg_id = mbdVar.d;
            tL_messages_getBotWidgetQueryAnswer.query_type = widgetQueryType;
            tL_messages_getBotWidgetQueryAnswer.data = bArr;
            iArr[0] = ConnectionsManager.getInstance(i2).sendRequestTyped(tL_messages_getBotWidgetQueryAnswer, new tc((byte) 0), new wa5(z2, mbdVar, widgetQueryType, bArr, iArr, so3Var));
        }
    }
}
