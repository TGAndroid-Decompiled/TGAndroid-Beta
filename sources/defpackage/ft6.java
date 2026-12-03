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
public final class ft6 implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;

    public ft6(int i, ArrayList arrayList, HashMap hashMap, qic qicVar) {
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
        jq4 jq4Var;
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
                    arrayList.add(Long.valueOf(vh3.n((TLRPC.Peer) vector.objects.get(i2))));
                } catch (Exception unused) {
                }
            }
            jq4Var = new jq4(eVar, i, arrayList);
        } else {
            jq4Var = new jq4(eVar, i, null);
        }
        jq4Var.s2 = qicVar;
        eVar.showDialog(jq4Var);
    }

    private final void c() {
        n75 n75Var = (n75) this.c;
        String str = (String) this.e;
        int i = this.b;
        if (n75Var.c((i5d) this.d, i)) {
            n75Var.f(str);
            return;
        }
        n75Var.d("ignoring stale socket callback; attempt=" + i + ", " + str);
    }

    private final void d() {
        String str;
        JSONArray optJSONArray;
        JSONObject jSONObject = (JSONObject) this.e;
        n75 n75Var = ((m75) this.c).c;
        if (n75Var.c((i5d) this.d, this.b)) {
            c cVar = n75Var.c;
            String str2 = n75Var.b;
            gw3 gw3Var = n75Var.p;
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
                n75Var.d(sb.toString());
                n75Var.f("subscription rejected");
                return;
            }
            if ("subscribed".equals(optString)) {
                n75Var.d("subscription acknowledgement: " + jSONObject);
                if (TextUtils.equals(n75Var.f, jSONObject.optString("id"))) {
                    n75Var.e = true;
                    n75Var.j = 0;
                    n75Var.l = SystemClock.elapsedRealtime();
                    pl.r(n75Var.o);
                    pl.r(gw3Var);
                    pl.f3(gw3Var, 15000L);
                    n75Var.d("subscription acknowledged; requested transactions and account state");
                }
            } else if ("pong".equals(optString) && "heartbeat".equals(jSONObject.optString("id"))) {
                n75Var.d("received pong");
                n75Var.l = SystemClock.elapsedRealtime();
            } else if (!n75Var.e) {
                n75Var.d("ignoring message before subscription; type=" + jSONObject.optString("type") + ", status=" + optString);
            } else {
                String optString2 = jSONObject.optString("type");
                if (!"account_state_change".equals(optString2) || c.b(str2, jSONObject.optString("account"))) {
                    if (!"transactions".equals(optString2) && !"account_state_change".equals(optString2) && !"trace_invalidated".equals(optString2)) {
                        n75Var.d("ignoring message; type=" + optString2 + ", status=" + optString);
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
                    n75Var.d(p.toString());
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
                                    n75Var.d("could not filter streaming transactions");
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
        long C1;
        mh5 mh5Var = (mh5) this.c;
        ArrayList arrayList = (ArrayList) this.e;
        mh5Var.getClass();
        String lowerCase = ((String) this.d).trim().toLowerCase();
        int length = lowerCase.length();
        int i2 = this.b;
        if (length == 0) {
            pl.e3(new fa5(mh5Var, i2, new ArrayList(), (byte) 1));
            return;
        }
        boolean z = 0;
        String S0 = qf6.D0().S0(lowerCase, true, false);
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
                C1 = ((TLRPC.ChatParticipant) tLObject).user_id;
            } else if (tLObject instanceof TLRPC.ChannelParticipant) {
                C1 = u87.C1(((TLRPC.ChannelParticipant) tLObject).peer);
            } else {
                i4++;
                z = 0;
            }
            TLRPC.User X1 = ah7.s1(mh5Var.x.a).X1(Long.valueOf(C1));
            if (!mhc.D(X1)) {
                String lowerCase2 = mhc.r(X1).toLowerCase();
                String S02 = qf6.D0().S0(lowerCase2, true, z);
                if (lowerCase2.equals(S02)) {
                    S02 = null;
                }
                int i5 = z;
                int i6 = i5;
                while (true) {
                    if (i5 < i3) {
                        String str = strArr[i5];
                        if (!lowerCase2.startsWith(str) && !ep9.s(" ", str, lowerCase2) && (S02 == null || (!S02.startsWith(str) && !ep9.s(" ", str, S02)))) {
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
        pl.e3(new fa5(mh5Var, i2, arrayList2, (byte) 1));
    }

    private final void f() {
        boolean z;
        zi5 zi5Var = (zi5) this.c;
        TLObject tLObject = (TLObject) this.e;
        String str = (String) this.d;
        int i = zi5Var.Q;
        ArrayList arrayList = zi5Var.R;
        if (this.b == zi5Var.W) {
            boolean isEmpty = arrayList.isEmpty();
            zi5Var.V = false;
            if (tLObject instanceof TLRPC.messages_Messages) {
                TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                if (messages_messages instanceof TLRPC.TL_messages_messages) {
                    zi5Var.Z = ((TLRPC.TL_messages_messages) messages_messages).messages.size();
                } else if (messages_messages instanceof TLRPC.TL_messages_messagesSlice) {
                    zi5Var.Z = ((TLRPC.TL_messages_messagesSlice) messages_messages).count;
                }
                zi5Var.c0 = messages_messages.next_rate;
                ah7.s1(i).k4(messages_messages.users, false);
                ah7.s1(i).d4(messages_messages.chats, false);
                for (int i2 = 0; i2 < messages_messages.messages.size(); i2++) {
                    u87 u87Var = new u87(i, messages_messages.messages.get(i2), false, true);
                    u87Var.L5(str, true);
                    arrayList.add(u87Var);
                }
                if (arrayList.size() >= zi5Var.Z) {
                    z = true;
                } else {
                    z = false;
                }
                zi5Var.Y = z;
                zi5Var.X();
            } else {
                zi5Var.Y = true;
                zi5Var.Z = arrayList.size();
            }
            zi5Var.O(true);
            if (isEmpty) {
                ((q2a) zi5Var).f0.w0.g1(0, 0);
            }
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ft6.run():void");
    }

    public ft6(lc9 lc9Var, int i, TLObject tLObject, String str, byte b) {
        this.a = b;
        this.c = lc9Var;
        this.b = i;
        this.e = tLObject;
        this.d = str;
    }

    public ft6(Object obj, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
    }

    public ft6(Object obj, Object obj2, int i, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
        this.e = obj3;
    }

    public ft6(Object obj, Object obj2, Object obj3, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = i;
    }

    public ft6(e eVar, TLObject tLObject, int i, Object obj, byte b) {
        this.a = b;
        this.c = eVar;
        this.e = tLObject;
        this.b = i;
        this.d = obj;
    }
}
