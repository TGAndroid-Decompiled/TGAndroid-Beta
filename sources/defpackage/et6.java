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
public final class et6 implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;

    public et6(int i, ArrayList arrayList, HashMap hashMap, qic qicVar) {
        this.a = (byte) 7;
        this.b = i;
        this.c = arrayList;
        this.d = hashMap;
        this.e = qicVar;
    }

    private final void a() {
        bd4 bd4Var = (bd4) this.c;
        rc4 rc4Var = (rc4) this.d;
        ArrayList arrayList = (ArrayList) this.e;
        int i = bd4Var.k;
        int i2 = this.b;
        if (i2 == i && bd4Var.f && rc4Var != null) {
            rc4Var.run();
        }
        bd4Var.a(i2, -5, arrayList);
    }

    private final void b() {
        iq4 iq4Var;
        e eVar = (e) this.c;
        TLObject tLObject = (TLObject) this.e;
        qic qicVar = (qic) this.d;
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
                    arrayList.add(Long.valueOf(uh3.n((TLRPC.Peer) vector.objects.get(i2))));
                } catch (Exception unused) {
                }
            }
            iq4Var = new iq4(eVar, i, arrayList);
        } else {
            iq4Var = new iq4(eVar, i, null);
        }
        iq4Var.s2 = qicVar;
        eVar.showDialog(iq4Var);
    }

    private final void c() {
        m75 m75Var = (m75) this.c;
        String str = (String) this.e;
        int i = this.b;
        if (m75Var.c((i5d) this.d, i)) {
            m75Var.f(str);
            return;
        }
        m75Var.d("ignoring stale socket callback; attempt=" + i + ", " + str);
    }

    private final void d() {
        String str;
        JSONArray optJSONArray;
        JSONObject jSONObject = (JSONObject) this.e;
        m75 m75Var = ((l75) this.c).c;
        if (m75Var.c((i5d) this.d, this.b)) {
            c cVar = m75Var.c;
            String str2 = m75Var.b;
            fw3 fw3Var = m75Var.p;
            String optString = jSONObject.optString("status");
            if ((jSONObject.has("error") && !jSONObject.isNull("error")) || "error".equals(optString)) {
                StringBuilder sb = new StringBuilder("subscription error; id=");
                sb.append(jSONObject.optString("id"));
                sb.append(", code=");
                sb.append(jSONObject.optString("code"));
                op8.z(", status=", optString, ", error=", sb);
                sb.append(jSONObject.opt("error"));
                sb.append(", message=");
                sb.append(jSONObject.optString("message"));
                m75Var.d(sb.toString());
                m75Var.f("subscription rejected");
                return;
            }
            if ("subscribed".equals(optString)) {
                m75Var.d("subscription acknowledgement: " + jSONObject);
                if (TextUtils.equals(m75Var.f, jSONObject.optString("id"))) {
                    m75Var.e = true;
                    m75Var.j = 0;
                    m75Var.l = SystemClock.elapsedRealtime();
                    ol.r(m75Var.o);
                    ol.r(fw3Var);
                    ol.e3(fw3Var, 15000L);
                    m75Var.d("subscription acknowledged; requested transactions and account state");
                }
            } else if ("pong".equals(optString) && "heartbeat".equals(jSONObject.optString("id"))) {
                m75Var.d("received pong");
                m75Var.l = SystemClock.elapsedRealtime();
            } else if (!m75Var.e) {
                m75Var.d("ignoring message before subscription; type=" + jSONObject.optString("type") + ", status=" + optString);
            } else {
                String optString2 = jSONObject.optString("type");
                if (!"account_state_change".equals(optString2) || c.b(str2, jSONObject.optString("account"))) {
                    if (!"transactions".equals(optString2) && !"account_state_change".equals(optString2) && !"trace_invalidated".equals(optString2)) {
                        m75Var.d("ignoring message; type=" + optString2 + ", status=" + optString);
                        return;
                    }
                    JSONArray optJSONArray2 = jSONObject.optJSONArray("transactions");
                    JSONObject optJSONObject = jSONObject.optJSONObject("state");
                    StringBuilder p = op8.p("event type=", optString2, ", finality=");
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
                    m75Var.d(p.toString());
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
                                    cVar.X(jSONObject2);
                                    return;
                                } catch (JSONException unused) {
                                    m75Var.d("could not filter streaming transactions");
                                    return;
                                }
                            }
                            return;
                        }
                        return;
                    }
                    cVar.X(jSONObject);
                }
            }
        }
    }

    private final void e() {
        int i;
        long B1;
        lh5 lh5Var = (lh5) this.c;
        ArrayList arrayList = (ArrayList) this.e;
        lh5Var.getClass();
        String lowerCase = ((String) this.d).trim().toLowerCase();
        int length = lowerCase.length();
        int i2 = this.b;
        if (length == 0) {
            ol.d3(new ea5(lh5Var, i2, new ArrayList(), (byte) 1));
            return;
        }
        boolean z = 0;
        String S0 = pf6.D0().S0(lowerCase, true, false);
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
                B1 = ((TLRPC.ChatParticipant) tLObject).user_id;
            } else if (tLObject instanceof TLRPC.ChannelParticipant) {
                B1 = t87.B1(((TLRPC.ChannelParticipant) tLObject).peer);
            } else {
                i4++;
                z = 0;
            }
            TLRPC.User X1 = zg7.s1(lh5Var.x.a).X1(Long.valueOf(B1));
            if (!mhc.D(X1)) {
                String lowerCase2 = mhc.r(X1).toLowerCase();
                String S02 = pf6.D0().S0(lowerCase2, true, z);
                if (lowerCase2.equals(S02)) {
                    S02 = null;
                }
                int i5 = z;
                int i6 = i5;
                while (true) {
                    if (i5 < i3) {
                        String str = strArr[i5];
                        if (!lowerCase2.startsWith(str) && !dn9.t(" ", str, lowerCase2) && (S02 == null || (!S02.startsWith(str) && !dn9.t(" ", str, S02)))) {
                            String p = mhc.p(X1);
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
            z = 0;
        }
        ol.d3(new ea5(lh5Var, i2, arrayList2, (byte) 1));
    }

    private final void f() {
        boolean z;
        yi5 yi5Var = (yi5) this.c;
        TLObject tLObject = (TLObject) this.e;
        String str = (String) this.d;
        int i = yi5Var.Q;
        ArrayList arrayList = yi5Var.R;
        if (this.b == yi5Var.W) {
            boolean isEmpty = arrayList.isEmpty();
            yi5Var.V = false;
            if (tLObject instanceof TLRPC.messages_Messages) {
                TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                if (messages_messages instanceof TLRPC.TL_messages_messages) {
                    yi5Var.Z = ((TLRPC.TL_messages_messages) messages_messages).messages.size();
                } else if (messages_messages instanceof TLRPC.TL_messages_messagesSlice) {
                    yi5Var.Z = ((TLRPC.TL_messages_messagesSlice) messages_messages).count;
                }
                yi5Var.c0 = messages_messages.next_rate;
                zg7.s1(i).i4(messages_messages.users, false);
                zg7.s1(i).b4(messages_messages.chats, false);
                for (int i2 = 0; i2 < messages_messages.messages.size(); i2++) {
                    t87 t87Var = new t87(i, messages_messages.messages.get(i2), false, true);
                    t87Var.K5(str, true);
                    arrayList.add(t87Var);
                }
                if (arrayList.size() >= yi5Var.Z) {
                    z = true;
                } else {
                    z = false;
                }
                yi5Var.Y = z;
                yi5Var.X();
            } else {
                yi5Var.Y = true;
                yi5Var.Z = arrayList.size();
            }
            yi5Var.O(true);
            if (isEmpty) {
                ((q2a) yi5Var).f0.w0.g1(0, 0);
            }
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.et6.run():void");
    }

    public et6(lc9 lc9Var, int i, TLObject tLObject, String str, byte b) {
        this.a = b;
        this.c = lc9Var;
        this.b = i;
        this.e = tLObject;
        this.d = str;
    }

    public et6(Object obj, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
    }

    public et6(Object obj, Object obj2, int i, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
        this.e = obj3;
    }

    public et6(Object obj, Object obj2, Object obj3, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = i;
    }

    public et6(e eVar, TLObject tLObject, int i, Object obj, byte b) {
        this.a = b;
        this.c = eVar;
        this.e = tLObject;
        this.b = i;
        this.d = obj;
    }
}
