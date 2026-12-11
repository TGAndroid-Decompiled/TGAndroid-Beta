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
public final class ou6 implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;

    public ou6(int i, ArrayList arrayList, HashMap hashMap, xkc xkcVar) {
        this.a = (byte) 7;
        this.b = i;
        this.c = arrayList;
        this.d = hashMap;
        this.e = xkcVar;
    }

    private final void a() {
        sd4 sd4Var = (sd4) this.c;
        id4 id4Var = (id4) this.d;
        ArrayList arrayList = (ArrayList) this.e;
        int i = sd4Var.k;
        int i2 = this.b;
        if (i2 == i && sd4Var.f && id4Var != null) {
            id4Var.run();
        }
        sd4Var.a(i2, -5, arrayList);
    }

    private final void b() {
        xq4 xq4Var;
        e eVar = (e) this.c;
        TLObject tLObject = (TLObject) this.e;
        xkc xkcVar = (xkc) this.d;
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
                    arrayList.add(Long.valueOf(fi3.n((TLRPC.Peer) vector.objects.get(i2))));
                } catch (Exception unused) {
                }
            }
            xq4Var = new xq4(eVar, i, arrayList);
        } else {
            xq4Var = new xq4(eVar, i, null);
        }
        xq4Var.s2 = xkcVar;
        eVar.showDialog(xq4Var);
    }

    private final void c() {
        f95 f95Var = (f95) this.c;
        String str = (String) this.e;
        int i = this.b;
        if (f95Var.c((p7d) this.d, i)) {
            f95Var.f(str);
            return;
        }
        f95Var.d("ignoring stale socket callback; attempt=" + i + ", " + str);
    }

    private final void d() {
        String str;
        JSONArray optJSONArray;
        JSONObject jSONObject = (JSONObject) this.e;
        f95 f95Var = ((e95) this.c).c;
        if (f95Var.c((p7d) this.d, this.b)) {
            c cVar = f95Var.c;
            String str2 = f95Var.b;
            ow3 ow3Var = f95Var.p;
            String optString = jSONObject.optString("status");
            if ((jSONObject.has("error") && !jSONObject.isNull("error")) || "error".equals(optString)) {
                StringBuilder sb = new StringBuilder("subscription error; id=");
                sb.append(jSONObject.optString("id"));
                sb.append(", code=");
                sb.append(jSONObject.optString("code"));
                zr8.z(", status=", optString, ", error=", sb);
                sb.append(jSONObject.opt("error"));
                sb.append(", message=");
                sb.append(jSONObject.optString("message"));
                f95Var.d(sb.toString());
                f95Var.f("subscription rejected");
                return;
            }
            if ("subscribed".equals(optString)) {
                f95Var.d("subscription acknowledgement: " + jSONObject);
                if (TextUtils.equals(f95Var.f, jSONObject.optString("id"))) {
                    f95Var.e = true;
                    f95Var.j = 0;
                    f95Var.l = SystemClock.elapsedRealtime();
                    am.r(f95Var.o);
                    am.r(ow3Var);
                    am.g3(ow3Var, 15000L);
                    f95Var.d("subscription acknowledged; requested transactions and account state");
                }
            } else if ("pong".equals(optString) && "heartbeat".equals(jSONObject.optString("id"))) {
                f95Var.d("received pong");
                f95Var.l = SystemClock.elapsedRealtime();
            } else if (!f95Var.e) {
                f95Var.d("ignoring message before subscription; type=" + jSONObject.optString("type") + ", status=" + optString);
            } else {
                String optString2 = jSONObject.optString("type");
                if (!"account_state_change".equals(optString2) || c.b(str2, jSONObject.optString("account"))) {
                    if (!"transactions".equals(optString2) && !"account_state_change".equals(optString2) && !"trace_invalidated".equals(optString2)) {
                        f95Var.d("ignoring message; type=" + optString2 + ", status=" + optString);
                        return;
                    }
                    JSONArray optJSONArray2 = jSONObject.optJSONArray("transactions");
                    JSONObject optJSONObject = jSONObject.optJSONObject("state");
                    StringBuilder p = zr8.p("event type=", optString2, ", finality=");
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
                    f95Var.d(p.toString());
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
                                    f95Var.d("could not filter streaming transactions");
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
        dj5 dj5Var = (dj5) this.c;
        ArrayList arrayList = (ArrayList) this.e;
        dj5Var.getClass();
        String lowerCase = ((String) this.d).trim().toLowerCase();
        int length = lowerCase.length();
        int i2 = this.b;
        if (length == 0) {
            am.f3(new yb5(dj5Var, i2, new ArrayList(), (byte) 1));
            return;
        }
        boolean z = 0;
        String S0 = jh6.D0().S0(lowerCase, true, false);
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
                C1 = ca7.C1(((TLRPC.ChannelParticipant) tLObject).peer);
            } else {
                i4++;
                z = 0;
            }
            TLRPC.User X1 = li7.s1(dj5Var.x.a).X1(Long.valueOf(C1));
            if (!rjc.D(X1)) {
                String lowerCase2 = rjc.r(X1).toLowerCase();
                String S02 = jh6.D0().S0(lowerCase2, true, z);
                if (lowerCase2.equals(S02)) {
                    S02 = null;
                }
                int i5 = z;
                int i6 = i5;
                while (true) {
                    if (i5 < i3) {
                        String str = strArr[i5];
                        if (!lowerCase2.startsWith(str) && !gp9.t(" ", str, lowerCase2) && (S02 == null || (!S02.startsWith(str) && !gp9.t(" ", str, S02)))) {
                            String p = rjc.p(X1);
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
        am.f3(new yb5(dj5Var, i2, arrayList2, (byte) 1));
    }

    private final void f() {
        boolean z;
        qk5 qk5Var = (qk5) this.c;
        TLObject tLObject = (TLObject) this.e;
        String str = (String) this.d;
        int i = qk5Var.Q;
        ArrayList arrayList = qk5Var.R;
        if (this.b == qk5Var.W) {
            boolean isEmpty = arrayList.isEmpty();
            qk5Var.V = false;
            if (tLObject instanceof TLRPC.messages_Messages) {
                TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                if (messages_messages instanceof TLRPC.TL_messages_messages) {
                    qk5Var.Z = ((TLRPC.TL_messages_messages) messages_messages).messages.size();
                } else if (messages_messages instanceof TLRPC.TL_messages_messagesSlice) {
                    qk5Var.Z = ((TLRPC.TL_messages_messagesSlice) messages_messages).count;
                }
                qk5Var.c0 = messages_messages.next_rate;
                li7.s1(i).k4(messages_messages.users, false);
                li7.s1(i).d4(messages_messages.chats, false);
                for (int i2 = 0; i2 < messages_messages.messages.size(); i2++) {
                    ca7 ca7Var = new ca7(i, messages_messages.messages.get(i2), false, true);
                    ca7Var.M5(str, true);
                    arrayList.add(ca7Var);
                }
                if (arrayList.size() >= qk5Var.Z) {
                    z = true;
                } else {
                    z = false;
                }
                qk5Var.Y = z;
                qk5Var.X();
            } else {
                qk5Var.Y = true;
                qk5Var.Z = arrayList.size();
            }
            qk5Var.O(true);
            if (isEmpty) {
                ((t4a) qk5Var).f0.w0.g1(0, 0);
            }
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ou6.run():void");
    }

    public ou6(xe9 xe9Var, int i, TLObject tLObject, String str, byte b) {
        this.a = b;
        this.c = xe9Var;
        this.b = i;
        this.e = tLObject;
        this.d = str;
    }

    public ou6(Object obj, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
    }

    public ou6(Object obj, Object obj2, int i, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
        this.e = obj3;
    }

    public ou6(Object obj, Object obj2, Object obj3, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = i;
    }

    public ou6(e eVar, TLObject tLObject, int i, Object obj, byte b) {
        this.a = b;
        this.c = eVar;
        this.e = tLObject;
        this.b = i;
        this.d = obj;
    }
}
