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
public final class jt6 implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;

    public jt6(int i, ArrayList arrayList, HashMap hashMap, yjf yjfVar) {
        this.a = (byte) 7;
        this.b = i;
        this.c = arrayList;
        this.d = hashMap;
        this.e = yjfVar;
    }

    private final void a() {
        yc4 yc4Var = (yc4) this.c;
        pc4 pc4Var = (pc4) this.d;
        ArrayList arrayList = (ArrayList) this.e;
        int i = yc4Var.k;
        int i2 = this.b;
        if (i2 == i && yc4Var.f && pc4Var != null) {
            pc4Var.run();
        }
        yc4Var.a(i2, -5, arrayList);
    }

    private final void b() {
        vp4 vp4Var;
        e eVar = (e) this.c;
        TLObject tLObject = (TLObject) this.e;
        yjf yjfVar = (yjf) this.d;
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
                    arrayList.add(Long.valueOf(nth.n((bnc) vector.objects.get(i2))));
                } catch (Exception unused) {
                }
            }
            vp4Var = new vp4(eVar, i, arrayList);
        } else {
            vp4Var = new vp4(eVar, i, null);
        }
        vp4Var.v2 = yjfVar;
        eVar.showDialog(vp4Var);
    }

    private final void c() {
        v85 v85Var = (v85) this.c;
        String str = (String) this.e;
        int i = this.b;
        if (v85Var.c((x7g) this.d, i)) {
            v85Var.f(str);
            return;
        }
        v85Var.d("ignoring stale socket callback; attempt=" + i + ", " + str);
    }

    private final void d() {
        String str;
        JSONArray optJSONArray;
        JSONObject jSONObject = (JSONObject) this.e;
        v85 v85Var = ((u85) this.c).c;
        if (v85Var.c((x7g) this.d, this.b)) {
            c cVar = v85Var.c;
            String str2 = v85Var.b;
            bt3 bt3Var = v85Var.p;
            String optString = jSONObject.optString("status");
            if ((jSONObject.has("error") && !jSONObject.isNull("error")) || "error".equals(optString)) {
                StringBuilder sb = new StringBuilder("subscription error; id=");
                sb.append(jSONObject.optString("id"));
                sb.append(", code=");
                sb.append(jSONObject.optString("code"));
                qp8.A(", status=", optString, ", error=", sb);
                sb.append(jSONObject.opt("error"));
                sb.append(", message=");
                sb.append(jSONObject.optString("message"));
                v85Var.d(sb.toString());
                v85Var.f("subscription rejected");
                return;
            }
            if ("subscribed".equals(optString)) {
                v85Var.d("subscription acknowledgement: " + jSONObject);
                if (TextUtils.equals(v85Var.f, jSONObject.optString("id"))) {
                    v85Var.e = true;
                    v85Var.j = 0;
                    v85Var.l = SystemClock.elapsedRealtime();
                    pm.r(v85Var.o);
                    pm.r(bt3Var);
                    pm.i3(bt3Var, 15000L);
                    v85Var.d("subscription acknowledged; requested transactions and account state");
                }
            } else if ("pong".equals(optString) && "heartbeat".equals(jSONObject.optString("id"))) {
                v85Var.d("received pong");
                v85Var.l = SystemClock.elapsedRealtime();
            } else if (!v85Var.e) {
                v85Var.d("ignoring message before subscription; type=" + jSONObject.optString("type") + ", status=" + optString);
            } else {
                String optString2 = jSONObject.optString("type");
                if (!"account_state_change".equals(optString2) || c.b(str2, jSONObject.optString("account"))) {
                    if (!"transactions".equals(optString2) && !"account_state_change".equals(optString2) && !"trace_invalidated".equals(optString2)) {
                        v85Var.d("ignoring message; type=" + optString2 + ", status=" + optString);
                        return;
                    }
                    JSONArray optJSONArray2 = jSONObject.optJSONArray("transactions");
                    JSONObject optJSONObject = jSONObject.optJSONObject("state");
                    StringBuilder p = qp8.p("event type=", optString2, ", finality=");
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
                    v85Var.d(p.toString());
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
                                    v85Var.d("could not filter streaming transactions");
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
        fh5 fh5Var = (fh5) this.c;
        ArrayList arrayList = (ArrayList) this.e;
        fh5Var.getClass();
        String lowerCase = ((String) this.d).trim().toLowerCase();
        int length = lowerCase.length();
        int i2 = this.b;
        if (length == 0) {
            pm.h3(new t85(fh5Var, i2, new ArrayList(), (byte) 2));
            return;
        }
        boolean z = true;
        boolean z2 = 0;
        String S0 = rf6.D0().S0(lowerCase, true, false);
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
            if (tLObject instanceof ksb) {
                G1 = ((ksb) tLObject).user_id;
            } else if (tLObject instanceof TLRPC.ChannelParticipant) {
                G1 = z77.G1(((TLRPC.ChannelParticipant) tLObject).peer);
            } else {
                i4++;
                z = true;
                z2 = 0;
            }
            s8d b2 = gg7.w1(fh5Var.x.a).b2(Long.valueOf(G1));
            if (!iif.D(b2)) {
                String lowerCase2 = iif.r(b2).toLowerCase();
                String S02 = rf6.D0().S0(lowerCase2, z, z2);
                if (lowerCase2.equals(S02)) {
                    S02 = null;
                }
                int i5 = z2;
                int i6 = i5;
                while (true) {
                    if (i5 < i3) {
                        String str = strArr[i5];
                        if (!lowerCase2.startsWith(str) && !dd8.t(" ", str, lowerCase2) && (S02 == null || (!S02.startsWith(str) && !dd8.t(" ", str, S02)))) {
                            String p = iif.p(b2);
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
        pm.h3(new t85(fh5Var, i2, arrayList2, (byte) 2));
    }

    private final void f() {
        boolean z;
        c1a c1aVar = (c1a) this.c;
        TLObject tLObject = (TLObject) this.e;
        String str = (String) this.d;
        int i = c1aVar.T;
        ArrayList arrayList = c1aVar.U;
        if (this.b == c1aVar.Z) {
            boolean isEmpty = arrayList.isEmpty();
            c1aVar.Y = false;
            if (tLObject instanceof pnd) {
                pnd pndVar = (pnd) tLObject;
                if (pndVar instanceof rnd) {
                    c1aVar.c0 = ((rnd) pndVar).messages.size();
                } else if (pndVar instanceof tnd) {
                    c1aVar.c0 = ((tnd) pndVar).count;
                }
                c1aVar.f0 = pndVar.next_rate;
                gg7.w1(i).o4(pndVar.users, false);
                gg7.w1(i).h4(pndVar.chats, false);
                for (int i2 = 0; i2 < pndVar.messages.size(); i2++) {
                    z77 z77Var = new z77(i, pndVar.messages.get(i2), false, true);
                    z77Var.a6(str, true);
                    arrayList.add(z77Var);
                }
                if (arrayList.size() >= c1aVar.c0) {
                    z = true;
                } else {
                    z = false;
                }
                c1aVar.b0 = z;
                c1aVar.X();
            } else {
                c1aVar.b0 = true;
                c1aVar.c0 = arrayList.size();
            }
            c1aVar.O(true);
            if (isEmpty) {
                c1aVar.i0.z0.g1(0, 0);
            }
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jt6.run():void");
    }

    public jt6(qb9 qb9Var, int i, TLObject tLObject, String str, byte b) {
        this.a = b;
        this.c = qb9Var;
        this.b = i;
        this.e = tLObject;
        this.d = str;
    }

    public jt6(Object obj, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
    }

    public jt6(Object obj, Object obj2, int i, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
        this.e = obj3;
    }

    public jt6(Object obj, Object obj2, Object obj3, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = i;
    }

    public jt6(e eVar, TLObject tLObject, int i, Object obj, byte b) {
        this.a = b;
        this.c = eVar;
        this.e = tLObject;
        this.b = i;
        this.d = obj;
    }
}
