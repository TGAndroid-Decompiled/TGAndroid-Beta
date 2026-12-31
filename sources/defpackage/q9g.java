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
import org.telegram.utils.twidget.z;
public abstract class q9g {
    public static boolean i;
    public static boolean j;
    public static final ConcurrentHashMap a = new ConcurrentHashMap();
    public static final ConcurrentHashMap b = new ConcurrentHashMap();
    public static final HashMap c = new HashMap();
    public static final HashMap d = new HashMap();
    public static final doa e = new doa((byte) 27);
    public static final ArrayList f = new ArrayList();
    public static final ArrayList g = new ArrayList();
    public static final ArrayList h = new ArrayList();
    public static final HashMap k = new HashMap();
    public static final rhf l = new rhf((byte) 1);

    public static void A(n9g n9gVar) {
        w9g w9gVar = n9gVar.v;
        if (n9gVar.L) {
            if (n9gVar.D >= 2) {
                return;
            }
            n9gVar.L = false;
            w9gVar.n();
        }
        w9gVar.a();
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
        for (n9g n9gVar : a.values()) {
            if (n9gVar.v != null && n9gVar.z == 0 && !g.contains(n9gVar)) {
                arrayList.add(n9gVar);
            }
        }
        Collections.sort(arrayList, new p5g((byte) 3));
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            w9g w9gVar = ((n9g) arrayList.get(i2)).v;
            if (i2 >= 4) {
                w9gVar.n();
            }
            if (i2 >= 12 && w9gVar.e == null) {
                w9gVar.f = null;
            }
        }
    }

    public static void E() {
        long j2;
        w9g w9gVar;
        StringBuilder sb;
        long j3;
        HashMap hashMap = new HashMap();
        for (n9g n9gVar : a.values()) {
            long j4 = n9gVar.l;
            boolean z = n9gVar.o;
            if (j4 != 0 || z) {
                if (!n9gVar.k && n9gVar.z != 0 && !j && (w9gVar = n9gVar.v) != null && w9gVar.e != null && w9gVar.z) {
                    int i2 = n9gVar.b;
                    if (z) {
                        sb = new StringBuilder();
                        sb.append(i2);
                        sb.append("/bot");
                        j3 = n9gVar.n;
                    } else {
                        sb = new StringBuilder();
                        sb.append(i2);
                        sb.append("/");
                        j3 = n9gVar.l;
                    }
                    sb.append(j3);
                    hashMap.put(sb.toString(), n9gVar);
                }
            }
        }
        HashMap hashMap2 = k;
        Iterator it = hashMap2.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            if (!hashMap.containsKey(entry.getKey())) {
                p9g p9gVar = (p9g) entry.getValue();
                pm.r(p9gVar.g);
                if (p9gVar.f != 0) {
                    ConnectionsManager.getInstance(p9gVar.a).cancelRequest(p9gVar.f, true);
                }
                it.remove();
            }
        }
        for (Map.Entry entry2 : hashMap.entrySet()) {
            if (!hashMap2.containsKey(entry2.getKey())) {
                n9g n9gVar2 = (n9g) entry2.getValue();
                int i3 = n9gVar2.b;
                long j5 = n9gVar2.l;
                if (n9gVar2.o) {
                    j2 = n9gVar2.n;
                } else {
                    j2 = 0;
                }
                p9g p9gVar2 = new p9g(j5, i3, j2);
                p9gVar2.d = n9gVar2.s;
                hashMap2.put((String) entry2.getKey(), p9gVar2);
                pm.i3(p9gVar2.g, p9gVar2.e * 1000);
            }
        }
    }

    public static boolean F(n9g n9gVar) {
        if (n9gVar.i && !n9gVar.k && gg7.w1(n9gVar.b).r4.D0.f) {
            return true;
        }
        return false;
    }

    public static void a(n9g n9gVar, String str, String str2) {
        if (!TextUtils.equals(n9gVar.q, str) || !TextUtils.equals(n9gVar.r, str2)) {
            n9gVar.q = str;
            n9gVar.r = str2;
            qgc qgcVar = n9gVar.t;
            if (qgcVar != null) {
                qgcVar.chat_data = str;
                qgcVar.public_data = str2;
                qgcVar.public_data_hash = n9gVar.s;
            }
            w9g w9gVar = n9gVar.v;
            if (w9gVar != null) {
                w9gVar.i(f(str, str2));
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
                pm.h3((Runnable) obj);
            }
        }
    }

    public static int c(String str, w9g w9gVar, int i2) {
        n9g n9gVar;
        int i3;
        int i4;
        int i5;
        if (m(str)) {
            n9gVar = (n9g) a.get(str);
        } else {
            n9gVar = null;
        }
        int i6 = 0;
        if (n9gVar == null) {
            return 0;
        }
        if (n9gVar.f > 0) {
            return pm.M(Math.max(50, Math.min(600, i3)));
        }
        if (w9gVar != null && Math.abs(w9gVar.j - i2) <= 1) {
            i4 = w9gVar.h;
        } else {
            i4 = 0;
        }
        if (i4 > 0) {
            return Math.min(pm.M(600.0f), Math.max(pm.M(50.0f), i4));
        }
        o9g o9gVar = (o9g) b.get(n9gVar.a());
        if (o9gVar != null) {
            int e2 = e(i2);
            synchronized (o9gVar) {
                ArrayList arrayList = o9gVar.a;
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
        return pm.M(Math.max(50, Math.min(600, i6)));
    }

    public static String d(n9g n9gVar) {
        s8d s8dVar;
        try {
            JSONObject jSONObject = new JSONObject();
            boolean z = n9gVar.h;
            boolean z2 = n9gVar.i;
            jSONObject.put("isCopy", z);
            jSONObject.put("canQuery", z2);
            jSONObject.put("backgroundQuery", n9gVar.j);
            jSONObject.put("preview", n9gVar.k);
            jSONObject.put("wallet", F(n9gVar));
            Object obj = n9gVar.m;
            if (obj != null) {
                jSONObject.put("chatType", obj);
            }
            if (n9gVar.o) {
                jSONObject.put("surface", "profile");
            }
            if (z2) {
                s8dVar = zhf.h(n9gVar.b).f();
            } else {
                s8dVar = null;
            }
            if (s8dVar != null) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("id", s8dVar.id);
                if (!TextUtils.isEmpty(s8dVar.first_name)) {
                    jSONObject2.put("firstName", s8dVar.first_name);
                }
                if (!TextUtils.isEmpty(s8dVar.last_name)) {
                    jSONObject2.put("lastName", s8dVar.last_name);
                }
                String p = iif.p(s8dVar);
                if (!TextUtils.isEmpty(p)) {
                    jSONObject2.put("username", p);
                }
                jSONObject2.put("isPremium", s8dVar.premium);
                jSONObject.put("viewer", jSONObject2);
            }
            return jSONObject.toString();
        } catch (Exception unused) {
            return "{}";
        }
    }

    public static int e(int i2) {
        return Math.round(i2 / pm.p);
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

    public static n9g g(w9g w9gVar) {
        if (w9gVar == null) {
            return null;
        }
        return (n9g) a.get(w9gVar.a);
    }

    public static w9g h(String str) {
        n9g n9gVar;
        String str2;
        if (m(str)) {
            n9gVar = (n9g) a.get(str);
        } else {
            n9gVar = null;
        }
        if (n9gVar == null || z.a()) {
            return null;
        }
        synchronized (n9gVar) {
            w9g w9gVar = n9gVar.v;
            if (w9gVar == null) {
                String str3 = n9gVar.u;
                if (str3 == null) {
                    str3 = l(n9gVar.g);
                    n9gVar.u = str3;
                }
                if (str3 == null) {
                    return null;
                }
                w9g w9gVar2 = new w9g(a.b, n9gVar.a, n9gVar.u);
                try {
                    str2 = rf6.D0().y.toLanguageTag();
                } catch (Exception unused) {
                    str2 = null;
                }
                w9gVar2.s = str2;
                w9gVar2.t = null;
                int i2 = n9gVar.b;
                long j2 = n9gVar.n;
                long j3 = 0;
                if (j2 != 0) {
                    j3 = j2 ^ ((i2 + 1) << 56);
                }
                w9gVar2.A = j3;
                String d2 = d(n9gVar);
                if (d2 != null) {
                    w9gVar2.v = d2;
                }
                w9gVar2.i(f(n9gVar.q, n9gVar.r));
                w9gVar2.d = l;
                n9gVar.v = w9gVar2;
                w9gVar = w9gVar2;
            }
            return w9gVar;
        }
    }

    public static void i() {
        JSONObject jSONObject;
        String str;
        pm.r(e);
        HashMap hashMap = d;
        if (hashMap.isEmpty()) {
            return;
        }
        for (n9g n9gVar : hashMap.values()) {
            JSONObject jSONObject2 = (JSONObject) c.get(n9gVar.a());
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
            wi7 c0 = wi7.c0(n9gVar.b);
            c0.a.b(new bb7(c0, str2, n9gVar.c, n9gVar.d, (byte) 11));
        }
        hashMap.clear();
    }

    public static String j(String str, w9g w9gVar, int i2) {
        n9g n9gVar;
        int[] iArr = null;
        if (m(str)) {
            n9gVar = (n9g) a.get(str);
        } else {
            n9gVar = null;
        }
        if (n9gVar == null) {
            return "none";
        }
        if (n9gVar.f > 0) {
            return "anchor " + n9gVar.f;
        } else if (w9gVar != null && Math.abs(w9gVar.j - i2) <= 1 && w9gVar.h > 0) {
            return "frame";
        } else {
            o9g o9gVar = (o9g) b.get(n9gVar.a());
            if (o9gVar != null) {
                int e2 = e(i2);
                synchronized (o9gVar) {
                    ArrayList arrayList = o9gVar.a;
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

    public static o9g k(String str) {
        ConcurrentHashMap concurrentHashMap = b;
        o9g o9gVar = (o9g) concurrentHashMap.get(str);
        if (o9gVar == null) {
            o9g o9gVar2 = new o9g();
            o9g o9gVar3 = (o9g) concurrentHashMap.putIfAbsent(str, o9gVar2);
            if (o9gVar3 == null) {
                return o9gVar2;
            }
            return o9gVar3;
        }
        return o9gVar;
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
                if (n21.a) {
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
                    qe4.b(sb.toString());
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
            qe4.g(e2, true);
            return null;
        }
    }

    public static boolean m(String str) {
        if (str != null && str.startsWith("tg-widget:")) {
            return true;
        }
        return false;
    }

    public static trc n(String str) {
        ?? tLObject = new TLObject();
        tLObject.url = str;
        tLObject.html = "";
        ?? tLObject2 = new TLObject();
        tLObject.caption = tLObject2;
        tLObject2.text = new urc();
        tLObject.caption.credit = new urc();
        trc trcVar = new trc();
        trcVar.blocks.add(tLObject);
        return trcVar;
    }

    public static void o() {
        while (true) {
            ArrayList arrayList = g;
            if (arrayList.size() < 3 && !j) {
                ArrayList arrayList2 = f;
                long j2 = Long.MAX_VALUE;
                n9g n9gVar = null;
                for (int size = arrayList2.size() - 1; size >= 0; size--) {
                    n9g n9gVar2 = (n9g) arrayList2.get(size);
                    if (n9gVar2.B) {
                        long j3 = 9223372036854775806L;
                        for (n9g n9gVar3 : a.values()) {
                            if (n9gVar3.z != 0 && n9gVar3.b == n9gVar2.b && n9gVar3.c == n9gVar2.c) {
                                j3 = Math.min(j3, Math.abs(n9gVar3.d - n9gVar2.d));
                            }
                        }
                        if (j3 < j2) {
                            n9gVar = n9gVar2;
                            j2 = j3;
                        }
                    }
                }
                if (n9gVar != null) {
                    arrayList2.remove(n9gVar);
                    w9g w9gVar = n9gVar.v;
                    if (w9gVar != null && !n9gVar.L && n9gVar.z <= 0) {
                        String j4 = j(n9gVar.a, w9gVar, n9gVar.M);
                        if (j4.equals("placeholder") || j4.startsWith("cache of width")) {
                            w9gVar.m(n9gVar.M);
                            if (w9gVar.r == null) {
                                w9gVar.k(hag.a(null, n9gVar.N));
                            }
                            if (!w9gVar.n) {
                                arrayList.add(n9gVar);
                                A(n9gVar);
                                pm.i3(n9gVar.O, 4000L);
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

    public static fq9 p(ArrayList arrayList) {
        int size = arrayList.size();
        fq9 fq9Var = null;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            fq9 fq9Var2 = (fq9) obj;
            if (fq9Var == null || fq9Var2.i0 > fq9Var.i0) {
                fq9Var = fq9Var2;
            }
        }
        return fq9Var;
    }

    public static void q(boolean z) {
        boolean z2;
        if (j == z) {
            return;
        }
        j = z;
        for (n9g n9gVar : a.values()) {
            w9g w9gVar = n9gVar.v;
            if (w9gVar != null && w9gVar.o != z) {
                w9gVar.o = z;
                z zVar = w9gVar.e;
                if (zVar != null) {
                    if (w9gVar.m && !z) {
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

    public static void r(w9g w9gVar) {
        n9g g2 = g(w9gVar);
        if (g2 == null) {
            return;
        }
        g2.z = Math.max(0, g2.z - 1);
        g2.A = System.currentTimeMillis();
        D();
        i();
        E();
    }

    public static void s(n9g n9gVar) {
        pm.r(n9gVar.O);
        if (!g.remove(n9gVar)) {
            return;
        }
        D();
        o();
    }

    public static void t(int i2, String str, long j2) {
        for (n9g n9gVar : a.values()) {
            if (n9gVar.o && n9gVar.b == i2 && n9gVar.n == j2) {
                a(n9gVar, C(str), n9gVar.r);
            }
        }
    }

    public static void u(w9g w9gVar) {
        boolean z;
        n9g g2 = g(w9gVar);
        if (g2 == null) {
            return;
        }
        g2.z++;
        g2.A = System.currentTimeMillis();
        boolean z2 = j;
        if (w9gVar.o != z2) {
            w9gVar.o = z2;
            z zVar = w9gVar.e;
            if (zVar != null) {
                if (w9gVar.m && !z2) {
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
        pm.h3(new lx0(i2, (byte) 17));
    }

    public static String w(int i2, pmb pmbVar) {
        omb ombVar = (omb) pmbVar.send_message;
        StringBuilder n = loa.n(i2, "tg-widget:preview/", "/");
        n.append(pmbVar.query_id);
        n.append("/");
        n.append(pmbVar.id);
        n.append("/");
        n.append(Arrays.hashCode(ombVar.payload));
        String sb = n.toString();
        ConcurrentHashMap concurrentHashMap = a;
        if (!concurrentHashMap.containsKey(sb)) {
            ?? mfcVar = new mfc();
            mfcVar.width = ombVar.width;
            mfcVar.height = ombVar.height;
            mfcVar.payload = ombVar.payload;
            mfcVar.public_data = ombVar.public_data;
            mfcVar.public_data_hash = ombVar.public_data_hash;
            mfcVar.chat_data = ombVar.chat_data;
            mfcVar.widget_id = ombVar.widget_id;
            n9g n9gVar = new n9g(sb, i2, 0L, 0, 0L, mfcVar, true);
            n9gVar.B = true;
            concurrentHashMap.putIfAbsent(sb, n9gVar);
        }
        return sb;
    }

    public static void x(n9g n9gVar, w9g w9gVar, long j2, pdd pddVar, byte[] bArr) {
        boolean[] zArr = new boolean[1];
        int i2 = n9gVar.b;
        int[] iArr = new int[1];
        fd7 fd7Var = new fd7(zArr, ConnectionsManager.getInstance(i2), iArr, w9gVar, j2, (byte) 25);
        final pn3 pn3Var = new pn3(zArr, fd7Var, w9gVar, j2);
        if (n9gVar.o) {
            ?? tLMethod = new TLMethod();
            tLMethod.bot = gg7.w1(i2).s1(n9gVar.n);
            tLMethod.query_type = pddVar;
            tLMethod.data = bArr;
            iArr[0] = ConnectionsManager.getInstance(i2).sendRequestTyped(tLMethod, new mc((byte) 0), new rjf() {
                @Override
                public final void a(Object obj, Object obj2) {
                    byte b2 = r2;
                    pn3 pn3Var2 = pn3Var;
                    old oldVar = (old) obj;
                    jxb jxbVar = (jxb) obj2;
                    switch (b2) {
                        case 0:
                            pn3Var2.a(oldVar, jxbVar);
                            return;
                        default:
                            pn3Var2.a(oldVar, jxbVar);
                            return;
                    }
                }
            });
        } else {
            ?? tLMethod2 = new TLMethod();
            tLMethod2.peer = gg7.w1(i2).n1(n9gVar.c);
            tLMethod2.msg_id = n9gVar.d;
            tLMethod2.query_type = pddVar;
            tLMethod2.data = bArr;
            iArr[0] = ConnectionsManager.getInstance(i2).sendRequestTyped(tLMethod2, new mc((byte) 0), new rjf() {
                @Override
                public final void a(Object obj, Object obj2) {
                    byte b2 = r2;
                    pn3 pn3Var2 = pn3Var;
                    old oldVar = (old) obj;
                    jxb jxbVar = (jxb) obj2;
                    switch (b2) {
                        case 0:
                            pn3Var2.a(oldVar, jxbVar);
                            return;
                        default:
                            pn3Var2.a(oldVar, jxbVar);
                            return;
                    }
                }
            });
        }
        pm.i3(fd7Var, 30000L);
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
        for (n9g n9gVar : a.values()) {
            w9g w9gVar = n9gVar.v;
            fq9 fq9Var = n9gVar.y;
            if (n9gVar.z != 0 && w9gVar != null && fq9Var != null && !n9gVar.L && !w9gVar.e()) {
                String j2 = j(n9gVar.a, w9gVar, fq9Var.v0());
                if (j2.equals("placeholder") || j2.startsWith("cache of width")) {
                    return false;
                }
            }
        }
        return true;
    }
}
