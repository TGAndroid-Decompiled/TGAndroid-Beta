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
public final class nr6 implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;

    public nr6(int i, ArrayList arrayList, HashMap hashMap, ngc ngcVar) {
        this.a = (byte) 7;
        this.b = i;
        this.c = arrayList;
        this.d = hashMap;
        this.e = ngcVar;
    }

    private final void a() {
        so4 so4Var;
        e eVar = (e) this.c;
        TLObject tLObject = (TLObject) this.e;
        ngc ngcVar = (ngc) this.d;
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
                    arrayList.add(Long.valueOf(ig3.n((TLRPC.Peer) vector.objects.get(i2))));
                } catch (Exception unused) {
                }
            }
            so4Var = new so4(eVar, i, arrayList);
        } else {
            so4Var = new so4(eVar, i, null);
        }
        so4Var.w2 = ngcVar;
        eVar.showDialog(so4Var);
    }

    private final void b() {
        u55 u55Var = (u55) this.c;
        String str = (String) this.e;
        int i = this.b;
        if (u55Var.c((f3d) this.d, i)) {
            u55Var.f(str);
            return;
        }
        u55Var.d("ignoring stale socket callback; attempt=" + i + ", " + str);
    }

    private final void c() {
        String str;
        JSONArray optJSONArray;
        JSONObject jSONObject = (JSONObject) this.e;
        u55 u55Var = ((t55) this.c).c;
        if (u55Var.c((f3d) this.d, this.b)) {
            c cVar = u55Var.c;
            String str2 = u55Var.b;
            l04 l04Var = u55Var.p;
            String optString = jSONObject.optString("status");
            if ((jSONObject.has("error") && !jSONObject.isNull("error")) || "error".equals(optString)) {
                StringBuilder sb = new StringBuilder("subscription error; id=");
                sb.append(jSONObject.optString("id"));
                sb.append(", code=");
                sb.append(jSONObject.optString("code"));
                tn8.z(", status=", optString, ", error=", sb);
                sb.append(jSONObject.opt("error"));
                sb.append(", message=");
                sb.append(jSONObject.optString("message"));
                u55Var.d(sb.toString());
                u55Var.f("subscription rejected");
                return;
            }
            if ("subscribed".equals(optString)) {
                u55Var.d("subscription acknowledgement: " + jSONObject);
                if (TextUtils.equals(u55Var.f, jSONObject.optString("id"))) {
                    u55Var.e = true;
                    u55Var.j = 0;
                    u55Var.l = SystemClock.elapsedRealtime();
                    hl.r(u55Var.o);
                    hl.r(l04Var);
                    hl.e3(l04Var, 15000L);
                    u55Var.d("subscription acknowledged; requested transactions and account state");
                }
            } else if ("pong".equals(optString) && "heartbeat".equals(jSONObject.optString("id"))) {
                u55Var.d("received pong");
                u55Var.l = SystemClock.elapsedRealtime();
            } else if (!u55Var.e) {
                u55Var.d("ignoring message before subscription; type=" + jSONObject.optString("type") + ", status=" + optString);
            } else {
                String optString2 = jSONObject.optString("type");
                if (!"account_state_change".equals(optString2) || c.b(str2, jSONObject.optString("account"))) {
                    if (!"transactions".equals(optString2) && !"account_state_change".equals(optString2) && !"trace_invalidated".equals(optString2)) {
                        u55Var.d("ignoring message; type=" + optString2 + ", status=" + optString);
                        return;
                    }
                    JSONArray optJSONArray2 = jSONObject.optJSONArray("transactions");
                    JSONObject optJSONObject = jSONObject.optJSONObject("state");
                    StringBuilder p = tn8.p("event type=", optString2, ", finality=");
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
                    u55Var.d(p.toString());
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
                                    u55Var.d("could not filter streaming transactions");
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

    private final void d() {
        int i;
        long B1;
        tf5 tf5Var = (tf5) this.c;
        ArrayList arrayList = (ArrayList) this.e;
        tf5Var.getClass();
        String lowerCase = ((String) this.d).trim().toLowerCase();
        int length = lowerCase.length();
        int i2 = this.b;
        if (length == 0) {
            hl.d3(new m85(tf5Var, i2, new ArrayList(), (byte) 1));
            return;
        }
        boolean z = 0;
        String S0 = xd6.D0().S0(lowerCase, true, false);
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
                B1 = a77.B1(((TLRPC.ChannelParticipant) tLObject).peer);
            } else {
                i4++;
                z = 0;
            }
            TLRPC.User X1 = ef7.s1(tf5Var.x.a).X1(Long.valueOf(B1));
            if (!jfc.D(X1)) {
                String lowerCase2 = jfc.r(X1).toLowerCase();
                String S02 = xd6.D0().S0(lowerCase2, true, z);
                if (lowerCase2.equals(S02)) {
                    S02 = null;
                }
                int i5 = z;
                int i6 = i5;
                while (true) {
                    if (i5 < i3) {
                        String str = strArr[i5];
                        if (!lowerCase2.startsWith(str) && !jl9.s(" ", str, lowerCase2) && (S02 == null || (!S02.startsWith(str) && !jl9.s(" ", str, S02)))) {
                            String p = jfc.p(X1);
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
        hl.d3(new m85(tf5Var, i2, arrayList2, (byte) 1));
    }

    private final void e() {
        boolean z;
        gh5 gh5Var = (gh5) this.c;
        TLObject tLObject = (TLObject) this.e;
        String str = (String) this.d;
        int i = gh5Var.Q;
        ArrayList arrayList = gh5Var.R;
        if (this.b == gh5Var.W) {
            boolean isEmpty = arrayList.isEmpty();
            gh5Var.V = false;
            if (tLObject instanceof TLRPC.messages_Messages) {
                TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                if (messages_messages instanceof TLRPC.TL_messages_messages) {
                    gh5Var.Z = ((TLRPC.TL_messages_messages) messages_messages).messages.size();
                } else if (messages_messages instanceof TLRPC.TL_messages_messagesSlice) {
                    gh5Var.Z = ((TLRPC.TL_messages_messagesSlice) messages_messages).count;
                }
                gh5Var.c0 = messages_messages.next_rate;
                ef7.s1(i).j4(messages_messages.users, false);
                ef7.s1(i).c4(messages_messages.chats, false);
                for (int i2 = 0; i2 < messages_messages.messages.size(); i2++) {
                    a77 a77Var = new a77(i, messages_messages.messages.get(i2), false, true);
                    a77Var.J5(str, true);
                    arrayList.add(a77Var);
                }
                if (arrayList.size() >= gh5Var.Z) {
                    z = true;
                } else {
                    z = false;
                }
                gh5Var.Y = z;
                gh5Var.X();
            } else {
                gh5Var.Y = true;
                gh5Var.Z = arrayList.size();
            }
            gh5Var.O(true);
            if (isEmpty) {
                ((x0a) gh5Var).f0.w0.g1(0, 0);
            }
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nr6.run():void");
    }

    public nr6(qa9 qa9Var, int i, TLObject tLObject, String str, byte b) {
        this.a = b;
        this.c = qa9Var;
        this.b = i;
        this.e = tLObject;
        this.d = str;
    }

    public nr6(Object obj, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
    }

    public nr6(Object obj, Object obj2, int i, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
        this.e = obj3;
    }

    public nr6(Object obj, Object obj2, Object obj3, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = i;
    }

    public nr6(e eVar, TLObject tLObject, int i, Object obj, byte b) {
        this.a = b;
        this.c = eVar;
        this.e = tLObject;
        this.b = i;
        this.d = obj;
    }
}
