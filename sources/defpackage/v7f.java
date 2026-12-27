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
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.utils.twidget.z;
public abstract class v7f {
    public static boolean i;
    public static boolean j;
    public static final ConcurrentHashMap a = new ConcurrentHashMap();
    public static final ConcurrentHashMap b = new ConcurrentHashMap();
    public static final HashMap c = new HashMap();
    public static final HashMap d = new HashMap();
    public static final wbb e = new wbb((byte) 23);
    public static final ArrayList f = new ArrayList();
    public static final ArrayList g = new ArrayList();
    public static final ArrayList h = new ArrayList();
    public static final HashMap k = new HashMap();
    public static final q7f l = new q7f((byte) 0);

    public static void A(r7f r7fVar) {
        b8f b8fVar = r7fVar.v;
        if (r7fVar.L) {
            if (r7fVar.D >= 2) {
                return;
            }
            r7fVar.L = false;
            b8fVar.n();
        }
        b8fVar.a();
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
        for (r7f r7fVar : a.values()) {
            if (r7fVar.v != null && r7fVar.z == 0 && !g.contains(r7fVar)) {
                arrayList.add(r7fVar);
            }
        }
        Collections.sort(arrayList, new rfa((byte) 29));
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            b8f b8fVar = ((r7f) arrayList.get(i2)).v;
            if (i2 >= 4) {
                b8fVar.n();
            }
            if (i2 >= 12 && b8fVar.e == null) {
                b8fVar.f = null;
            }
        }
    }

    public static void E() {
        long j2;
        b8f b8fVar;
        StringBuilder sb;
        long j3;
        HashMap hashMap = new HashMap();
        for (r7f r7fVar : a.values()) {
            long j4 = r7fVar.l;
            boolean z = r7fVar.o;
            if (j4 != 0 || z) {
                if (!r7fVar.k && r7fVar.z != 0 && !j && (b8fVar = r7fVar.v) != null && b8fVar.e != null && b8fVar.z) {
                    int i2 = r7fVar.b;
                    if (z) {
                        sb = new StringBuilder();
                        sb.append(i2);
                        sb.append("/bot");
                        j3 = r7fVar.n;
                    } else {
                        sb = new StringBuilder();
                        sb.append(i2);
                        sb.append("/");
                        j3 = r7fVar.l;
                    }
                    sb.append(j3);
                    hashMap.put(sb.toString(), r7fVar);
                }
            }
        }
        HashMap hashMap2 = k;
        Iterator it = hashMap2.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            if (!hashMap.containsKey(entry.getKey())) {
                u7f u7fVar = (u7f) entry.getValue();
                an.r(u7fVar.g);
                if (u7fVar.f != 0) {
                    ConnectionsManager.getInstance(u7fVar.a).cancelRequest(u7fVar.f, true);
                }
                it.remove();
            }
        }
        for (Map.Entry entry2 : hashMap.entrySet()) {
            if (!hashMap2.containsKey(entry2.getKey())) {
                r7f r7fVar2 = (r7f) entry2.getValue();
                int i3 = r7fVar2.b;
                long j5 = r7fVar2.l;
                if (r7fVar2.o) {
                    j2 = r7fVar2.n;
                } else {
                    j2 = 0;
                }
                u7f u7fVar2 = new u7f(j5, i3, j2);
                u7fVar2.d = r7fVar2.s;
                hashMap2.put((String) entry2.getKey(), u7fVar2);
                an.i3(u7fVar2.g, u7fVar2.e * 1000);
            }
        }
    }

    public static boolean F(r7f r7fVar) {
        if (r7fVar.i && !r7fVar.k && kq7.w1(r7fVar.b).r4.D0.f) {
            return true;
        }
        return false;
    }

    public static void a(r7f r7fVar, String str, String str2) {
        if (!TextUtils.equals(r7fVar.q, str) || !TextUtils.equals(r7fVar.r, str2)) {
            r7fVar.q = str;
            r7fVar.r = str2;
            TLRPC.TL_messageMediaWidget tL_messageMediaWidget = r7fVar.t;
            if (tL_messageMediaWidget != null) {
                tL_messageMediaWidget.chat_data = str;
                tL_messageMediaWidget.public_data = str2;
                tL_messageMediaWidget.public_data_hash = r7fVar.s;
            }
            b8f b8fVar = r7fVar.v;
            if (b8fVar != null) {
                b8fVar.i(f(str, str2));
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
                an.h3((Runnable) obj);
            }
        }
    }

    public static int c(String str, b8f b8fVar, int i2) {
        r7f r7fVar;
        int i3;
        int i4;
        int i5;
        if (m(str)) {
            r7fVar = (r7f) a.get(str);
        } else {
            r7fVar = null;
        }
        int i6 = 0;
        if (r7fVar == null) {
            return 0;
        }
        if (r7fVar.f > 0) {
            return an.M(Math.max(50, Math.min(600, i3)));
        }
        if (b8fVar != null && Math.abs(b8fVar.j - i2) <= 1) {
            i4 = b8fVar.h;
        } else {
            i4 = 0;
        }
        if (i4 > 0) {
            return Math.min(an.M(600.0f), Math.max(an.M(50.0f), i4));
        }
        s7f s7fVar = (s7f) b.get(r7fVar.a());
        if (s7fVar != null) {
            int e2 = e(i2);
            synchronized (s7fVar) {
                ArrayList arrayList = s7fVar.a;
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
        return an.M(Math.max(50, Math.min(600, i6)));
    }

    public static String d(r7f r7fVar) {
        TLRPC.User user;
        try {
            JSONObject jSONObject = new JSONObject();
            boolean z = r7fVar.h;
            boolean z2 = r7fVar.i;
            jSONObject.put("isCopy", z);
            jSONObject.put("canQuery", z2);
            jSONObject.put("backgroundQuery", r7fVar.j);
            jSONObject.put("preview", r7fVar.k);
            jSONObject.put("wallet", F(r7fVar));
            Object obj = r7fVar.m;
            if (obj != null) {
                jSONObject.put("chatType", obj);
            }
            if (r7fVar.o) {
                jSONObject.put("surface", "profile");
            }
            if (z2) {
                user = mfe.h(r7fVar.b).f();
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
                String p = zfe.p(user);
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
        return Math.round(i2 / an.p);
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

    public static r7f g(b8f b8fVar) {
        if (b8fVar == null) {
            return null;
        }
        return (r7f) a.get(b8fVar.a);
    }

    public static b8f h(String str) {
        r7f r7fVar;
        String str2;
        if (m(str)) {
            r7fVar = (r7f) a.get(str);
        } else {
            r7fVar = null;
        }
        if (r7fVar == null || z.a()) {
            return null;
        }
        synchronized (r7fVar) {
            b8f b8fVar = r7fVar.v;
            if (b8fVar == null) {
                String str3 = r7fVar.u;
                if (str3 == null) {
                    str3 = l(r7fVar.g);
                    r7fVar.u = str3;
                }
                if (str3 == null) {
                    return null;
                }
                b8f b8fVar2 = new b8f(a.b, r7fVar.a, r7fVar.u);
                try {
                    str2 = qo6.D0().y.toLanguageTag();
                } catch (Exception unused) {
                    str2 = null;
                }
                b8fVar2.s = str2;
                b8fVar2.t = null;
                int i2 = r7fVar.b;
                long j2 = r7fVar.n;
                long j3 = 0;
                if (j2 != 0) {
                    j3 = j2 ^ ((i2 + 1) << 56);
                }
                b8fVar2.A = j3;
                String d2 = d(r7fVar);
                if (d2 != null) {
                    b8fVar2.v = d2;
                }
                b8fVar2.i(f(r7fVar.q, r7fVar.r));
                b8fVar2.d = l;
                r7fVar.v = b8fVar2;
                b8fVar = b8fVar2;
            }
            return b8fVar;
        }
    }

    public static void i() {
        JSONObject jSONObject;
        String str;
        an.r(e);
        HashMap hashMap = d;
        if (hashMap.isEmpty()) {
            return;
        }
        for (r7f r7fVar : hashMap.values()) {
            JSONObject jSONObject2 = (JSONObject) c.get(r7fVar.a());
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
            at7 b0 = at7.b0(r7fVar.b);
            b0.a.b(new zk7(b0, str2, r7fVar.c, r7fVar.d, (byte) 10));
        }
        hashMap.clear();
    }

    public static String j(String str, b8f b8fVar, int i2) {
        r7f r7fVar;
        int[] iArr = null;
        if (m(str)) {
            r7fVar = (r7f) a.get(str);
        } else {
            r7fVar = null;
        }
        if (r7fVar == null) {
            return "none";
        }
        if (r7fVar.f > 0) {
            return "anchor " + r7fVar.f;
        } else if (b8fVar != null && Math.abs(b8fVar.j - i2) <= 1 && b8fVar.h > 0) {
            return "frame";
        } else {
            s7f s7fVar = (s7f) b.get(r7fVar.a());
            if (s7fVar != null) {
                int e2 = e(i2);
                synchronized (s7fVar) {
                    ArrayList arrayList = s7fVar.a;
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

    public static s7f k(String str) {
        ConcurrentHashMap concurrentHashMap = b;
        s7f s7fVar = (s7f) concurrentHashMap.get(str);
        if (s7fVar == null) {
            s7f s7fVar2 = new s7f();
            s7f s7fVar3 = (s7f) concurrentHashMap.putIfAbsent(str, s7fVar2);
            if (s7fVar3 == null) {
                return s7fVar2;
            }
            return s7fVar3;
        }
        return s7fVar;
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
                if (a41.a) {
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
                    mk4.b(sb.toString());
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
            mk4.g(e2, true);
            return null;
        }
    }

    public static boolean m(String str) {
        if (str != null && str.startsWith("tg-widget:")) {
            return true;
        }
        return false;
    }

    public static r7c n(String str) {
        TL_iv.pageBlockEmbed pageblockembed = new TL_iv.pageBlockEmbed();
        pageblockembed.url = str;
        pageblockembed.html = "";
        ?? tLObject = new TLObject();
        pageblockembed.caption = tLObject;
        tLObject.text = new TL_iv.textEmpty();
        pageblockembed.caption.credit = new TL_iv.textEmpty();
        r7c r7cVar = new r7c();
        r7cVar.blocks.add(pageblockembed);
        return r7cVar;
    }

    public static void o() {
        while (true) {
            ArrayList arrayList = g;
            if (arrayList.size() < 3 && !j) {
                ArrayList arrayList2 = f;
                long j2 = Long.MAX_VALUE;
                r7f r7fVar = null;
                for (int size = arrayList2.size() - 1; size >= 0; size--) {
                    r7f r7fVar2 = (r7f) arrayList2.get(size);
                    if (r7fVar2.B) {
                        long j3 = 9223372036854775806L;
                        for (r7f r7fVar3 : a.values()) {
                            if (r7fVar3.z != 0 && r7fVar3.b == r7fVar2.b && r7fVar3.c == r7fVar2.c) {
                                j3 = Math.min(j3, Math.abs(r7fVar3.d - r7fVar2.d));
                            }
                        }
                        if (j3 < j2) {
                            r7fVar = r7fVar2;
                            j2 = j3;
                        }
                    }
                }
                if (r7fVar != null) {
                    arrayList2.remove(r7fVar);
                    b8f b8fVar = r7fVar.v;
                    if (b8fVar != null && !r7fVar.L && r7fVar.z <= 0) {
                        String j4 = j(r7fVar.a, b8fVar, r7fVar.M);
                        if (j4.equals("placeholder") || j4.startsWith("cache of width")) {
                            b8fVar.m(r7fVar.M);
                            if (b8fVar.r == null) {
                                b8fVar.k(m8f.a(null, r7fVar.N));
                            }
                            if (!b8fVar.n) {
                                arrayList.add(r7fVar);
                                A(r7fVar);
                                an.i3(r7fVar.O, 4000L);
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

    public static s3a p(ArrayList arrayList) {
        int size = arrayList.size();
        s3a s3aVar = null;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            s3a s3aVar2 = (s3a) obj;
            if (s3aVar == null || s3aVar2.i0 > s3aVar.i0) {
                s3aVar = s3aVar2;
            }
        }
        return s3aVar;
    }

    public static void q(boolean z) {
        boolean z2;
        if (j == z) {
            return;
        }
        j = z;
        for (r7f r7fVar : a.values()) {
            b8f b8fVar = r7fVar.v;
            if (b8fVar != null && b8fVar.o != z) {
                b8fVar.o = z;
                z zVar = b8fVar.e;
                if (zVar != null) {
                    if (b8fVar.m && !z) {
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

    public static void r(b8f b8fVar) {
        r7f g2 = g(b8fVar);
        if (g2 == null) {
            return;
        }
        g2.z = Math.max(0, g2.z - 1);
        g2.A = System.currentTimeMillis();
        D();
        i();
        E();
    }

    public static void s(r7f r7fVar) {
        an.r(r7fVar.O);
        if (!g.remove(r7fVar)) {
            return;
        }
        D();
        o();
    }

    public static void t(int i2, String str, long j2) {
        for (r7f r7fVar : a.values()) {
            if (r7fVar.o && r7fVar.b == i2 && r7fVar.n == j2) {
                a(r7fVar, C(str), r7fVar.r);
            }
        }
    }

    public static void u(b8f b8fVar) {
        boolean z;
        r7f g2 = g(b8fVar);
        if (g2 == null) {
            return;
        }
        g2.z++;
        g2.A = System.currentTimeMillis();
        boolean z2 = j;
        if (b8fVar.o != z2) {
            b8fVar.o = z2;
            z zVar = b8fVar.e;
            if (zVar != null) {
                if (b8fVar.m && !z2) {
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
        an.h3(new wy0(i2, (byte) 17));
    }

    public static String w(int i2, TLRPC.BotInlineResult botInlineResult) {
        TLRPC.TL_botInlineMessageWidget tL_botInlineMessageWidget = (TLRPC.TL_botInlineMessageWidget) botInlineResult.send_message;
        StringBuilder l2 = ayb.l(i2, "tg-widget:preview/", "/");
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
            r7f r7fVar = new r7f(sb, i2, 0L, 0, 0L, tL_messageMediaWidget, true);
            r7fVar.B = true;
            concurrentHashMap.putIfAbsent(sb, r7fVar);
        }
        return sb;
    }

    public static void x(r7f r7fVar, b8f b8fVar, long j2, qgc qgcVar, byte[] bArr) {
        boolean[] zArr = new boolean[1];
        int i2 = r7fVar.b;
        int[] iArr = new int[1];
        un7 un7Var = new un7(zArr, ConnectionsManager.getInstance(i2), iArr, b8fVar, j2, (byte) 24);
        final fs3 fs3Var = new fs3(zArr, un7Var, b8fVar, j2);
        if (r7fVar.o) {
            ?? tLMethod = new TLMethod();
            tLMethod.bot = kq7.w1(i2).s1(r7fVar.n);
            tLMethod.query_type = qgcVar;
            tLMethod.data = bArr;
            iArr[0] = ConnectionsManager.getInstance(i2).sendRequestTyped(tLMethod, new oc((byte) 0), new jhe() {
                @Override
                public final void a(Object obj, Object obj2) {
                    byte b2 = r2;
                    fs3 fs3Var2 = fs3Var;
                    zkc zkcVar = (zkc) obj;
                    TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                    switch (b2) {
                        case 0:
                            fs3Var2.a(zkcVar, tL_error);
                            return;
                        default:
                            fs3Var2.a(zkcVar, tL_error);
                            return;
                    }
                }
            });
        } else {
            ?? tLMethod2 = new TLMethod();
            tLMethod2.peer = kq7.w1(i2).n1(r7fVar.c);
            tLMethod2.msg_id = r7fVar.d;
            tLMethod2.query_type = qgcVar;
            tLMethod2.data = bArr;
            iArr[0] = ConnectionsManager.getInstance(i2).sendRequestTyped(tLMethod2, new oc((byte) 0), new jhe() {
                @Override
                public final void a(Object obj, Object obj2) {
                    byte b2 = r2;
                    fs3 fs3Var2 = fs3Var;
                    zkc zkcVar = (zkc) obj;
                    TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                    switch (b2) {
                        case 0:
                            fs3Var2.a(zkcVar, tL_error);
                            return;
                        default:
                            fs3Var2.a(zkcVar, tL_error);
                            return;
                    }
                }
            });
        }
        an.i3(un7Var, 30000L);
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
        for (r7f r7fVar : a.values()) {
            b8f b8fVar = r7fVar.v;
            s3a s3aVar = r7fVar.y;
            if (r7fVar.z != 0 && b8fVar != null && s3aVar != null && !r7fVar.L && !b8fVar.e()) {
                String j2 = j(r7fVar.a, b8fVar, s3aVar.v0());
                if (j2.equals("placeholder") || j2.startsWith("cache of width")) {
                    return false;
                }
            }
        }
        return true;
    }
}
