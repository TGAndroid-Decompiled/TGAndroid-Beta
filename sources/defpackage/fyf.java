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
public abstract class fyf {
    public static boolean i;
    public static boolean j;
    public static final ConcurrentHashMap a = new ConcurrentHashMap();
    public static final ConcurrentHashMap b = new ConcurrentHashMap();
    public static final HashMap c = new HashMap();
    public static final HashMap d = new HashMap();
    public static final u0b e = new u0b((byte) 23);
    public static final ArrayList f = new ArrayList();
    public static final ArrayList g = new ArrayList();
    public static final ArrayList h = new ArrayList();
    public static final HashMap k = new HashMap();
    public static final byf l = new byf((byte) 0);

    public static void A(cyf cyfVar) {
        lyf lyfVar = cyfVar.v;
        if (cyfVar.L) {
            if (cyfVar.D >= 2) {
                return;
            }
            cyfVar.L = false;
            lyfVar.n();
        }
        lyfVar.a();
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
        for (cyf cyfVar : a.values()) {
            if (cyfVar.v != null && cyfVar.z == 0 && !g.contains(cyfVar)) {
                arrayList.add(cyfVar);
            }
        }
        Collections.sort(arrayList, new v5a((byte) 28));
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            lyf lyfVar = ((cyf) arrayList.get(i2)).v;
            if (i2 >= 4) {
                lyfVar.n();
            }
            if (i2 >= 12 && lyfVar.e == null) {
                lyfVar.f = null;
            }
        }
    }

    public static void E() {
        long j2;
        lyf lyfVar;
        StringBuilder sb;
        long j3;
        HashMap hashMap = new HashMap();
        for (cyf cyfVar : a.values()) {
            long j4 = cyfVar.l;
            boolean z = cyfVar.o;
            if (j4 != 0 || z) {
                if (!cyfVar.k && cyfVar.z != 0 && !j && (lyfVar = cyfVar.v) != null && lyfVar.e != null && lyfVar.z) {
                    int i2 = cyfVar.b;
                    if (z) {
                        sb = new StringBuilder();
                        sb.append(i2);
                        sb.append("/bot");
                        j3 = cyfVar.n;
                    } else {
                        sb = new StringBuilder();
                        sb.append(i2);
                        sb.append("/");
                        j3 = cyfVar.l;
                    }
                    sb.append(j3);
                    hashMap.put(sb.toString(), cyfVar);
                }
            }
        }
        HashMap hashMap2 = k;
        Iterator it = hashMap2.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            if (!hashMap.containsKey(entry.getKey())) {
                eyf eyfVar = (eyf) entry.getValue();
                nm.r(eyfVar.g);
                if (eyfVar.f != 0) {
                    ConnectionsManager.getInstance(eyfVar.a).cancelRequest(eyfVar.f, true);
                }
                it.remove();
            }
        }
        for (Map.Entry entry2 : hashMap.entrySet()) {
            if (!hashMap2.containsKey(entry2.getKey())) {
                cyf cyfVar2 = (cyf) entry2.getValue();
                int i3 = cyfVar2.b;
                long j5 = cyfVar2.l;
                if (cyfVar2.o) {
                    j2 = cyfVar2.n;
                } else {
                    j2 = 0;
                }
                eyf eyfVar2 = new eyf(j5, i3, j2);
                eyfVar2.d = cyfVar2.s;
                hashMap2.put((String) entry2.getKey(), eyfVar2);
                nm.i3(eyfVar2.g, eyfVar2.e * 1000);
            }
        }
    }

    public static boolean F(cyf cyfVar) {
        if (cyfVar.i && !cyfVar.k && gj7.w1(cyfVar.b).r4.C0.f) {
            return true;
        }
        return false;
    }

    public static void a(cyf cyfVar, String str, String str2) {
        if (!TextUtils.equals(cyfVar.q, str) || !TextUtils.equals(cyfVar.r, str2)) {
            cyfVar.q = str;
            cyfVar.r = str2;
            TLRPC.TL_messageMediaWidget tL_messageMediaWidget = cyfVar.t;
            if (tL_messageMediaWidget != null) {
                tL_messageMediaWidget.chat_data = str;
                tL_messageMediaWidget.public_data = str2;
                tL_messageMediaWidget.public_data_hash = cyfVar.s;
            }
            lyf lyfVar = cyfVar.v;
            if (lyfVar != null) {
                lyfVar.i(f(str, str2));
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
                nm.h3((Runnable) obj);
            }
        }
    }

    public static int c(String str, lyf lyfVar, int i2) {
        cyf cyfVar;
        int i3;
        int i4;
        int i5;
        if (m(str)) {
            cyfVar = (cyf) a.get(str);
        } else {
            cyfVar = null;
        }
        int i6 = 0;
        if (cyfVar == null) {
            return 0;
        }
        if (cyfVar.f > 0) {
            return nm.M(Math.max(50, Math.min(600, i3)));
        }
        if (lyfVar != null && Math.abs(lyfVar.j - i2) <= 1) {
            i4 = lyfVar.h;
        } else {
            i4 = 0;
        }
        if (i4 > 0) {
            return Math.min(nm.M(600.0f), Math.max(nm.M(50.0f), i4));
        }
        dyf dyfVar = (dyf) b.get(cyfVar.a());
        if (dyfVar != null) {
            int e2 = e(i2);
            synchronized (dyfVar) {
                ArrayList arrayList = dyfVar.a;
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
        return nm.M(Math.max(50, Math.min(600, i6)));
    }

    public static String d(cyf cyfVar) {
        qzc qzcVar;
        try {
            JSONObject jSONObject = new JSONObject();
            boolean z = cyfVar.h;
            boolean z2 = cyfVar.i;
            jSONObject.put("isCopy", z);
            jSONObject.put("canQuery", z2);
            jSONObject.put("backgroundQuery", cyfVar.j);
            jSONObject.put("preview", cyfVar.k);
            jSONObject.put("wallet", F(cyfVar));
            Object obj = cyfVar.m;
            if (obj != null) {
                jSONObject.put("chatType", obj);
            }
            if (cyfVar.o) {
                jSONObject.put("surface", "profile");
            }
            if (z2) {
                qzcVar = b6f.h(cyfVar.b).f();
            } else {
                qzcVar = null;
            }
            if (qzcVar != null) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("id", qzcVar.id);
                if (!TextUtils.isEmpty(qzcVar.first_name)) {
                    jSONObject2.put("firstName", qzcVar.first_name);
                }
                if (!TextUtils.isEmpty(qzcVar.last_name)) {
                    jSONObject2.put("lastName", qzcVar.last_name);
                }
                String p = n6f.p(qzcVar);
                if (!TextUtils.isEmpty(p)) {
                    jSONObject2.put("username", p);
                }
                jSONObject2.put("isPremium", qzcVar.premium);
                jSONObject.put("viewer", jSONObject2);
            }
            return jSONObject.toString();
        } catch (Exception unused) {
            return "{}";
        }
    }

    public static int e(int i2) {
        return Math.round(i2 / nm.p);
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

    public static cyf g(lyf lyfVar) {
        if (lyfVar == null) {
            return null;
        }
        return (cyf) a.get(lyfVar.a);
    }

    public static lyf h(String str) {
        cyf cyfVar;
        String str2;
        if (m(str)) {
            cyfVar = (cyf) a.get(str);
        } else {
            cyfVar = null;
        }
        if (cyfVar == null || z.a()) {
            return null;
        }
        synchronized (cyfVar) {
            lyf lyfVar = cyfVar.v;
            if (lyfVar == null) {
                String str3 = cyfVar.u;
                if (str3 == null) {
                    str3 = l(cyfVar.g);
                    cyfVar.u = str3;
                }
                if (str3 == null) {
                    return null;
                }
                lyf lyfVar2 = new lyf(a.b, cyfVar.a, cyfVar.u);
                try {
                    str2 = ki6.D0().y.toLanguageTag();
                } catch (Exception unused) {
                    str2 = null;
                }
                lyfVar2.s = str2;
                lyfVar2.t = null;
                int i2 = cyfVar.b;
                long j2 = cyfVar.n;
                long j3 = 0;
                if (j2 != 0) {
                    j3 = j2 ^ ((i2 + 1) << 56);
                }
                lyfVar2.A = j3;
                String d2 = d(cyfVar);
                if (d2 != null) {
                    lyfVar2.v = d2;
                }
                lyfVar2.i(f(cyfVar.q, cyfVar.r));
                lyfVar2.d = l;
                cyfVar.v = lyfVar2;
                lyfVar = lyfVar2;
            }
            return lyfVar;
        }
    }

    public static void i() {
        JSONObject jSONObject;
        String str;
        nm.r(e);
        HashMap hashMap = d;
        if (hashMap.isEmpty()) {
            return;
        }
        for (cyf cyfVar : hashMap.values()) {
            JSONObject jSONObject2 = (JSONObject) c.get(cyfVar.a());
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
            xl7 b0 = xl7.b0(cyfVar.b);
            b0.a.b(new xd7(b0, str2, cyfVar.c, cyfVar.d, (byte) 10));
        }
        hashMap.clear();
    }

    public static String j(String str, lyf lyfVar, int i2) {
        cyf cyfVar;
        int[] iArr = null;
        if (m(str)) {
            cyfVar = (cyf) a.get(str);
        } else {
            cyfVar = null;
        }
        if (cyfVar == null) {
            return "none";
        }
        if (cyfVar.f > 0) {
            return "anchor " + cyfVar.f;
        } else if (lyfVar != null && Math.abs(lyfVar.j - i2) <= 1 && lyfVar.h > 0) {
            return "frame";
        } else {
            dyf dyfVar = (dyf) b.get(cyfVar.a());
            if (dyfVar != null) {
                int e2 = e(i2);
                synchronized (dyfVar) {
                    ArrayList arrayList = dyfVar.a;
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

    public static dyf k(String str) {
        ConcurrentHashMap concurrentHashMap = b;
        dyf dyfVar = (dyf) concurrentHashMap.get(str);
        if (dyfVar == null) {
            dyf dyfVar2 = new dyf();
            dyf dyfVar3 = (dyf) concurrentHashMap.putIfAbsent(str, dyfVar2);
            if (dyfVar3 == null) {
                return dyfVar2;
            }
            return dyfVar3;
        }
        return dyfVar;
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
                if (y21.a) {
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
                    tg4.b(sb.toString());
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
            tg4.g(e2, true);
            return null;
        }
    }

    public static boolean m(String str) {
        if (str != null && str.startsWith("tg-widget:")) {
            return true;
        }
        return false;
    }

    public static ylc n(String str) {
        TL_iv.pageBlockEmbed pageblockembed = new TL_iv.pageBlockEmbed();
        pageblockembed.url = str;
        pageblockembed.html = "";
        ?? tLObject = new TLObject();
        pageblockembed.caption = tLObject;
        tLObject.text = new TL_iv.textEmpty();
        pageblockembed.caption.credit = new TL_iv.textEmpty();
        ylc ylcVar = new ylc();
        ylcVar.blocks.add(pageblockembed);
        return ylcVar;
    }

    public static void o() {
        while (true) {
            ArrayList arrayList = g;
            if (arrayList.size() < 3 && !j) {
                ArrayList arrayList2 = f;
                long j2 = Long.MAX_VALUE;
                cyf cyfVar = null;
                for (int size = arrayList2.size() - 1; size >= 0; size--) {
                    cyf cyfVar2 = (cyf) arrayList2.get(size);
                    if (cyfVar2.B) {
                        long j3 = 9223372036854775806L;
                        for (cyf cyfVar3 : a.values()) {
                            if (cyfVar3.z != 0 && cyfVar3.b == cyfVar2.b && cyfVar3.c == cyfVar2.c) {
                                j3 = Math.min(j3, Math.abs(cyfVar3.d - cyfVar2.d));
                            }
                        }
                        if (j3 < j2) {
                            cyfVar = cyfVar2;
                            j2 = j3;
                        }
                    }
                }
                if (cyfVar != null) {
                    arrayList2.remove(cyfVar);
                    lyf lyfVar = cyfVar.v;
                    if (lyfVar != null && !cyfVar.L && cyfVar.z <= 0) {
                        String j4 = j(cyfVar.a, lyfVar, cyfVar.M);
                        if (j4.equals("placeholder") || j4.startsWith("cache of width")) {
                            lyfVar.m(cyfVar.M);
                            if (lyfVar.r == null) {
                                lyfVar.k(wyf.a(null, cyfVar.N));
                            }
                            if (!lyfVar.n) {
                                arrayList.add(cyfVar);
                                A(cyfVar);
                                nm.i3(cyfVar.O, 4000L);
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

    public static ku9 p(ArrayList arrayList) {
        int size = arrayList.size();
        ku9 ku9Var = null;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            ku9 ku9Var2 = (ku9) obj;
            if (ku9Var == null || ku9Var2.i0 > ku9Var.i0) {
                ku9Var = ku9Var2;
            }
        }
        return ku9Var;
    }

    public static void q(boolean z) {
        boolean z2;
        if (j == z) {
            return;
        }
        j = z;
        for (cyf cyfVar : a.values()) {
            lyf lyfVar = cyfVar.v;
            if (lyfVar != null && lyfVar.o != z) {
                lyfVar.o = z;
                z zVar = lyfVar.e;
                if (zVar != null) {
                    if (lyfVar.m && !z) {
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

    public static void r(lyf lyfVar) {
        cyf g2 = g(lyfVar);
        if (g2 == null) {
            return;
        }
        g2.z = Math.max(0, g2.z - 1);
        g2.A = System.currentTimeMillis();
        D();
        i();
        E();
    }

    public static void s(cyf cyfVar) {
        nm.r(cyfVar.O);
        if (!g.remove(cyfVar)) {
            return;
        }
        D();
        o();
    }

    public static void t(int i2, String str, long j2) {
        for (cyf cyfVar : a.values()) {
            if (cyfVar.o && cyfVar.b == i2 && cyfVar.n == j2) {
                a(cyfVar, C(str), cyfVar.r);
            }
        }
    }

    public static void u(lyf lyfVar) {
        boolean z;
        cyf g2 = g(lyfVar);
        if (g2 == null) {
            return;
        }
        g2.z++;
        g2.A = System.currentTimeMillis();
        boolean z2 = j;
        if (lyfVar.o != z2) {
            lyfVar.o = z2;
            z zVar = lyfVar.e;
            if (zVar != null) {
                if (lyfVar.m && !z2) {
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
        nm.h3(new wx0(i2, (byte) 17));
    }

    public static String w(int i2, frb frbVar) {
        erb erbVar = (erb) frbVar.send_message;
        StringBuilder m = emb.m(i2, "tg-widget:preview/", "/");
        m.append(frbVar.query_id);
        m.append("/");
        m.append(frbVar.id);
        m.append("/");
        m.append(Arrays.hashCode(erbVar.payload));
        String sb = m.toString();
        ConcurrentHashMap concurrentHashMap = a;
        if (!concurrentHashMap.containsKey(sb)) {
            TLRPC.TL_messageMediaWidget tL_messageMediaWidget = new TLRPC.TL_messageMediaWidget();
            tL_messageMediaWidget.width = erbVar.width;
            tL_messageMediaWidget.height = erbVar.height;
            tL_messageMediaWidget.payload = erbVar.payload;
            tL_messageMediaWidget.public_data = erbVar.public_data;
            tL_messageMediaWidget.public_data_hash = erbVar.public_data_hash;
            tL_messageMediaWidget.chat_data = erbVar.chat_data;
            tL_messageMediaWidget.widget_id = erbVar.widget_id;
            cyf cyfVar = new cyf(sb, i2, 0L, 0, 0L, tL_messageMediaWidget, true);
            cyfVar.B = true;
            concurrentHashMap.putIfAbsent(sb, cyfVar);
        }
        return sb;
    }

    public static void x(cyf cyfVar, lyf lyfVar, long j2, t2d t2dVar, byte[] bArr) {
        boolean[] zArr = new boolean[1];
        int i2 = cyfVar.b;
        int[] iArr = new int[1];
        mg7 mg7Var = new mg7(zArr, ConnectionsManager.getInstance(i2), iArr, lyfVar, j2, (byte) 24);
        final ep3 ep3Var = new ep3(zArr, mg7Var, lyfVar, j2);
        if (cyfVar.o) {
            ?? tLMethod = new TLMethod();
            tLMethod.bot = gj7.w1(i2).s1(cyfVar.n);
            tLMethod.query_type = t2dVar;
            tLMethod.data = bArr;
            iArr[0] = ConnectionsManager.getInstance(i2).sendRequestTyped(tLMethod, new lc((byte) 0), new w7f() {
                @Override
                public final void a(Object obj, Object obj2) {
                    byte b2 = r2;
                    ep3 ep3Var2 = ep3Var;
                    nad nadVar = (nad) obj;
                    TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                    switch (b2) {
                        case 0:
                            ep3Var2.a(nadVar, tL_error);
                            return;
                        default:
                            ep3Var2.a(nadVar, tL_error);
                            return;
                    }
                }
            });
        } else {
            ?? tLMethod2 = new TLMethod();
            tLMethod2.peer = gj7.w1(i2).n1(cyfVar.c);
            tLMethod2.msg_id = cyfVar.d;
            tLMethod2.query_type = t2dVar;
            tLMethod2.data = bArr;
            iArr[0] = ConnectionsManager.getInstance(i2).sendRequestTyped(tLMethod2, new lc((byte) 0), new w7f() {
                @Override
                public final void a(Object obj, Object obj2) {
                    byte b2 = r2;
                    ep3 ep3Var2 = ep3Var;
                    nad nadVar = (nad) obj;
                    TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                    switch (b2) {
                        case 0:
                            ep3Var2.a(nadVar, tL_error);
                            return;
                        default:
                            ep3Var2.a(nadVar, tL_error);
                            return;
                    }
                }
            });
        }
        nm.i3(mg7Var, 30000L);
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
        for (cyf cyfVar : a.values()) {
            lyf lyfVar = cyfVar.v;
            ku9 ku9Var = cyfVar.y;
            if (cyfVar.z != 0 && lyfVar != null && ku9Var != null && !cyfVar.L && !lyfVar.e()) {
                String j2 = j(cyfVar.a, lyfVar, ku9Var.v0());
                if (j2.equals("placeholder") || j2.startsWith("cache of width")) {
                    return false;
                }
            }
        }
        return true;
    }
}
