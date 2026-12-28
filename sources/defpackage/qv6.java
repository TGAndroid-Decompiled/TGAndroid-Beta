package defpackage;

import android.os.SystemClock;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Wallet.c;
public final class qv6 implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;

    public qv6(int i, ArrayList arrayList, HashMap hashMap, d8f d8fVar) {
        this.a = (byte) 7;
        this.b = i;
        this.c = arrayList;
        this.d = hashMap;
        this.e = d8fVar;
    }

    private final void a() {
        af4 af4Var = (af4) this.c;
        pe4 pe4Var = (pe4) this.d;
        ArrayList arrayList = (ArrayList) this.e;
        int i = af4Var.k;
        int i2 = this.b;
        if (i2 == i && af4Var.f && pe4Var != null) {
            pe4Var.run();
        }
        af4Var.a(i2, -5, arrayList);
    }

    private final void b() {
        is4 is4Var;
        e eVar = (e) this.c;
        TLObject tLObject = (TLObject) this.e;
        d8f d8fVar = (d8f) this.d;
        if (eVar.getParentActivity() == null) {
            return;
        }
        boolean z = tLObject instanceof Vector;
        int i = this.b;
        if (z) {
            Vector vector = (Vector) tLObject;
            ArrayList arrayList = new ArrayList();
            for (int i2 = 0; i2 < vector.objects.size(); i2++) {
                try {
                    arrayList.add(Long.valueOf(fj3.n((cic) vector.objects.get(i2))));
                } catch (Exception unused) {
                }
            }
            is4Var = new is4(eVar, i, arrayList);
        } else {
            is4Var = new is4(eVar, i, null);
        }
        is4Var.v2 = d8fVar;
        eVar.showDialog(is4Var);
    }

    private final void c() {
        nb5 nb5Var = (nb5) this.c;
        String str = (String) this.e;
        int i = this.b;
        if (nb5Var.c((jwf) this.d, i)) {
            nb5Var.f(str);
            return;
        }
        nb5Var.d("ignoring stale socket callback; attempt=" + i + ", " + str);
    }

    private final void d() {
        String str;
        JSONArray optJSONArray;
        JSONObject jSONObject = (JSONObject) this.e;
        nb5 nb5Var = ((mb5) this.c).c;
        if (nb5Var.c((jwf) this.d, this.b)) {
            c cVar = nb5Var.c;
            String str2 = nb5Var.b;
            qu3 qu3Var = nb5Var.p;
            String optString = jSONObject.optString("status");
            if ((jSONObject.has("error") && !jSONObject.isNull("error")) || "error".equals(optString)) {
                StringBuilder sb = new StringBuilder("subscription error; id=");
                sb.append(jSONObject.optString("id"));
                sb.append(", code=");
                sb.append(jSONObject.optString("code"));
                vs8.A(", status=", optString, ", error=", sb);
                sb.append(jSONObject.opt("error"));
                sb.append(", message=");
                sb.append(jSONObject.optString("message"));
                nb5Var.d(sb.toString());
                nb5Var.f("subscription rejected");
                return;
            }
            if ("subscribed".equals(optString)) {
                nb5Var.d("subscription acknowledgement: " + jSONObject);
                if (TextUtils.equals(nb5Var.f, jSONObject.optString("id"))) {
                    nb5Var.e = true;
                    nb5Var.j = 0;
                    nb5Var.l = SystemClock.elapsedRealtime();
                    nm.r(nb5Var.o);
                    nm.r(qu3Var);
                    nm.i3(qu3Var, 15000L);
                    nb5Var.d("subscription acknowledged; requested transactions and account state");
                }
            } else if ("pong".equals(optString) && "heartbeat".equals(jSONObject.optString("id"))) {
                nb5Var.d("received pong");
                nb5Var.l = SystemClock.elapsedRealtime();
            } else if (!nb5Var.e) {
                nb5Var.d("ignoring message before subscription; type=" + jSONObject.optString("type") + ", status=" + optString);
            } else {
                String optString2 = jSONObject.optString("type");
                if (!"account_state_change".equals(optString2) || c.b(str2, jSONObject.optString("account"))) {
                    if (!"transactions".equals(optString2) && !"account_state_change".equals(optString2) && !"trace_invalidated".equals(optString2)) {
                        nb5Var.d("ignoring message; type=" + optString2 + ", status=" + optString);
                        return;
                    }
                    JSONArray optJSONArray2 = jSONObject.optJSONArray("transactions");
                    JSONObject optJSONObject = jSONObject.optJSONObject("state");
                    StringBuilder p = vs8.p("event type=", optString2, ", finality=");
                    p.append(jSONObject.optString("finality"));
                    p.append(", trace=");
                    p.append(jSONObject.optString("trace_external_hash_norm"));
                    String str3 = "";
                    if (optJSONArray2 == null) {
                        str = "";
                    } else {
                        str = ", transactions=" + optJSONArray2.length();
                    }
                    p.append(str);
                    if (optJSONObject != null) {
                        str3 = ", balance=" + optJSONObject.optString("balance");
                    }
                    p.append(str3);
                    nb5Var.d(p.toString());
                    if ("transactions".equals(optString2)) {
                        if (str2 != null && (optJSONArray = jSONObject.optJSONArray("transactions")) != null) {
                            JSONArray jSONArray = new JSONArray();
                            for (int i = 0; i < optJSONArray.length(); i++) {
                                JSONObject optJSONObject2 = optJSONArray.optJSONObject(i);
                                if (optJSONObject2 != null && c.b(str2, optJSONObject2.optString("account"))) {
                                    jSONArray.put(optJSONObject2);
                                }
                            }
                            if (jSONArray.length() != 0) {
                                try {
                                    JSONObject jSONObject2 = new JSONObject(jSONObject.toString());
                                    jSONObject2.put("transactions", jSONArray);
                                    cVar.a0(jSONObject2);
                                    return;
                                } catch (JSONException unused) {
                                    nb5Var.d("could not filter streaming transactions");
                                    return;
                                }
                            }
                            return;
                        }
                        return;
                    }
                    cVar.a0(jSONObject);
                }
            }
        }
    }

    private final void e() {
        int i;
        long G1;
        fk5 fk5Var = (fk5) this.c;
        ArrayList arrayList = (ArrayList) this.e;
        fk5Var.getClass();
        String lowerCase = ((String) this.d).trim().toLowerCase();
        int length = lowerCase.length();
        int i2 = this.b;
        if (length == 0) {
            nm.h3(new lb5(fk5Var, i2, new ArrayList(), (byte) 2));
            return;
        }
        boolean z = true;
        boolean z2 = 0;
        String S0 = ki6.D0().S0(lowerCase, true, false);
        S0 = (lowerCase.equals(S0) || S0.length() == 0) ? null : null;
        if (S0 != null) {
            i = 1;
        } else {
            i = 0;
        }
        int i3 = i + 1;
        String[] strArr = new String[i3];
        strArr[0] = lowerCase;
        if (S0 != null) {
            strArr[1] = S0;
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i4 = 0;
        while (i4 < size) {
            TLObject tLObject = (TLObject) arrayList.get(i4);
            if (tLObject instanceof TLRPC.ChatParticipant) {
                G1 = ((TLRPC.ChatParticipant) tLObject).user_id;
            } else if (tLObject instanceof TLRPC.ChannelParticipant) {
                G1 = xa7.G1(((TLRPC.ChannelParticipant) tLObject).peer);
            } else {
                i4++;
                z = true;
                z2 = 0;
            }
            qzc b2 = gj7.w1(fk5Var.x.a).b2(Long.valueOf(G1));
            if (!n6f.D(b2)) {
                String lowerCase2 = n6f.r(b2).toLowerCase();
                String S02 = ki6.D0().S0(lowerCase2, z, z2);
                if (lowerCase2.equals(S02)) {
                    S02 = null;
                }
                int i5 = z2;
                int i6 = i5;
                while (true) {
                    if (i5 < i3) {
                        String str = strArr[i5];
                        if (!lowerCase2.startsWith(str) && !g59.s(" ", str, lowerCase2) && (S02 == null || (!S02.startsWith(str) && !g59.s(" ", str, S02)))) {
                            String p = n6f.p(b2);
                            if (p != null && p.startsWith(str)) {
                                i6 = 2;
                            }
                        } else {
                            i6 = 1;
                        }
                        if (i6 != 0) {
                            arrayList2.add(tLObject);
                            break;
                        }
                        i5++;
                    }
                }
            }
            i4++;
            z = true;
            z2 = 0;
        }
        nm.h3(new lb5(fk5Var, i2, arrayList2, (byte) 2));
    }

    private final void f() {
        boolean z;
        sl5 sl5Var = (sl5) this.c;
        TLObject tLObject = (TLObject) this.e;
        String str = (String) this.d;
        int i = sl5Var.T;
        ArrayList arrayList = sl5Var.U;
        if (this.b == sl5Var.Z) {
            boolean isEmpty = arrayList.isEmpty();
            sl5Var.Y = false;
            if (tLObject instanceof pcd) {
                pcd pcdVar = (pcd) tLObject;
                if (pcdVar instanceof rcd) {
                    sl5Var.c0 = ((rcd) pcdVar).messages.size();
                } else if (pcdVar instanceof tcd) {
                    sl5Var.c0 = ((tcd) pcdVar).count;
                }
                sl5Var.f0 = pcdVar.next_rate;
                gj7.w1(i).q4(pcdVar.users, false);
                gj7.w1(i).j4(pcdVar.chats, false);
                for (int i2 = 0; i2 < pcdVar.messages.size(); i2++) {
                    xa7 xa7Var = new xa7(i, pcdVar.messages.get(i2), false, true);
                    xa7Var.Z5(str, true);
                    arrayList.add(xa7Var);
                }
                if (arrayList.size() >= sl5Var.c0) {
                    z = true;
                } else {
                    z = false;
                }
                sl5Var.b0 = z;
                sl5Var.X();
            } else {
                sl5Var.b0 = true;
                sl5Var.c0 = arrayList.size();
            }
            sl5Var.O(true);
            if (isEmpty) {
                ((g5a) sl5Var).i0.z0.g1(0, 0);
            }
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qv6.run():void");
    }

    public qv6(jf9 jf9Var, int i, TLObject tLObject, String str, byte b) {
        this.a = b;
        this.c = jf9Var;
        this.b = i;
        this.e = tLObject;
        this.d = str;
    }

    public qv6(Object obj, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
    }

    public qv6(Object obj, Object obj2, int i, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
        this.e = obj3;
    }

    public qv6(Object obj, Object obj2, Object obj3, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = i;
    }

    public qv6(e eVar, TLObject tLObject, int i, Object obj, byte b) {
        this.a = b;
        this.c = eVar;
        this.e = tLObject;
        this.b = i;
        this.d = obj;
    }
}
