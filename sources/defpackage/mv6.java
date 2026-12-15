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
public final class mv6 implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;

    public mv6(int i, ArrayList arrayList, HashMap hashMap, xmc xmcVar) {
        this.a = (byte) 7;
        this.b = i;
        this.c = arrayList;
        this.d = hashMap;
        this.e = xmcVar;
    }

    private final void a() {
        ie4 ie4Var = (ie4) this.c;
        yd4 yd4Var = (yd4) this.d;
        ArrayList arrayList = (ArrayList) this.e;
        int i = ie4Var.k;
        int i2 = this.b;
        if (i2 == i && ie4Var.f && yd4Var != null) {
            yd4Var.run();
        }
        ie4Var.a(i2, -5, arrayList);
    }

    private final void b() {
        mr4 mr4Var;
        e eVar = (e) this.c;
        TLObject tLObject = (TLObject) this.e;
        xmc xmcVar = (xmc) this.d;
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
                    arrayList.add(Long.valueOf(si3.n((TLRPC.Peer) vector.objects.get(i2))));
                } catch (Exception unused) {
                }
            }
            mr4Var = new mr4(eVar, i, arrayList);
        } else {
            mr4Var = new mr4(eVar, i, null);
        }
        mr4Var.s2 = xmcVar;
        eVar.showDialog(mr4Var);
    }

    private final void c() {
        y95 y95Var = (y95) this.c;
        String str = (String) this.e;
        int i = this.b;
        if (y95Var.c((t9d) this.d, i)) {
            y95Var.f(str);
            return;
        }
        y95Var.d("ignoring stale socket callback; attempt=" + i + ", " + str);
    }

    private final void d() {
        String str;
        JSONArray optJSONArray;
        JSONObject jSONObject = (JSONObject) this.e;
        y95 y95Var = ((x95) this.c).c;
        if (y95Var.c((t9d) this.d, this.b)) {
            c cVar = y95Var.c;
            String str2 = y95Var.b;
            dx3 dx3Var = y95Var.p;
            String optString = jSONObject.optString("status");
            if ((jSONObject.has("error") && !jSONObject.isNull("error")) || "error".equals(optString)) {
                StringBuilder sb = new StringBuilder("subscription error; id=");
                sb.append(jSONObject.optString("id"));
                sb.append(", code=");
                sb.append(jSONObject.optString("code"));
                ct8.A(", status=", optString, ", error=", sb);
                sb.append(jSONObject.opt("error"));
                sb.append(", message=");
                sb.append(jSONObject.optString("message"));
                y95Var.d(sb.toString());
                y95Var.f("subscription rejected");
                return;
            }
            if ("subscribed".equals(optString)) {
                y95Var.d("subscription acknowledgement: " + jSONObject);
                if (TextUtils.equals(y95Var.f, jSONObject.optString("id"))) {
                    y95Var.e = true;
                    y95Var.j = 0;
                    y95Var.l = SystemClock.elapsedRealtime();
                    bm.r(y95Var.o);
                    bm.r(dx3Var);
                    bm.g3(dx3Var, 15000L);
                    y95Var.d("subscription acknowledged; requested transactions and account state");
                }
            } else if ("pong".equals(optString) && "heartbeat".equals(jSONObject.optString("id"))) {
                y95Var.d("received pong");
                y95Var.l = SystemClock.elapsedRealtime();
            } else if (!y95Var.e) {
                y95Var.d("ignoring message before subscription; type=" + jSONObject.optString("type") + ", status=" + optString);
            } else {
                String optString2 = jSONObject.optString("type");
                if (!"account_state_change".equals(optString2) || c.b(str2, jSONObject.optString("account"))) {
                    if (!"transactions".equals(optString2) && !"account_state_change".equals(optString2) && !"trace_invalidated".equals(optString2)) {
                        y95Var.d("ignoring message; type=" + optString2 + ", status=" + optString);
                        return;
                    }
                    JSONArray optJSONArray2 = jSONObject.optJSONArray("transactions");
                    JSONObject optJSONObject = jSONObject.optJSONObject("state");
                    StringBuilder p = ct8.p("event type=", optString2, ", finality=");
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
                    y95Var.d(p.toString());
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
                                    y95Var.d("could not filter streaming transactions");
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
        ak5 ak5Var = (ak5) this.c;
        ArrayList arrayList = (ArrayList) this.e;
        ak5Var.getClass();
        String lowerCase = ((String) this.d).trim().toLowerCase();
        int length = lowerCase.length();
        int i2 = this.b;
        if (length == 0) {
            bm.f3(new vc5(ak5Var, i2, new ArrayList(), (byte) 1));
            return;
        }
        boolean z = 0;
        String S0 = hi6.D0().S0(lowerCase, true, false);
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
                C1 = ab7.C1(((TLRPC.ChannelParticipant) tLObject).peer);
            } else {
                i4++;
                z = 0;
            }
            TLRPC.User X1 = lj7.s1(ak5Var.x.a).X1(Long.valueOf(C1));
            if (!rlc.D(X1)) {
                String lowerCase2 = rlc.r(X1).toLowerCase();
                String S02 = hi6.D0().S0(lowerCase2, true, z);
                if (lowerCase2.equals(S02)) {
                    S02 = null;
                }
                int i5 = z;
                int i6 = i5;
                while (true) {
                    if (i5 < i3) {
                        String str = strArr[i5];
                        if (!lowerCase2.startsWith(str) && !ps9.s(" ", str, lowerCase2) && (S02 == null || (!S02.startsWith(str) && !ps9.s(" ", str, S02)))) {
                            String p = rlc.p(X1);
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
        bm.f3(new vc5(ak5Var, i2, arrayList2, (byte) 1));
    }

    private final void f() {
        boolean z;
        nl5 nl5Var = (nl5) this.c;
        TLObject tLObject = (TLObject) this.e;
        String str = (String) this.d;
        int i = nl5Var.Q;
        ArrayList arrayList = nl5Var.R;
        if (this.b == nl5Var.W) {
            boolean isEmpty = arrayList.isEmpty();
            nl5Var.V = false;
            if (tLObject instanceof TLRPC.messages_Messages) {
                TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                if (messages_messages instanceof TLRPC.TL_messages_messages) {
                    nl5Var.Z = ((TLRPC.TL_messages_messages) messages_messages).messages.size();
                } else if (messages_messages instanceof TLRPC.TL_messages_messagesSlice) {
                    nl5Var.Z = ((TLRPC.TL_messages_messagesSlice) messages_messages).count;
                }
                nl5Var.c0 = messages_messages.next_rate;
                lj7.s1(i).k4(messages_messages.users, false);
                lj7.s1(i).d4(messages_messages.chats, false);
                for (int i2 = 0; i2 < messages_messages.messages.size(); i2++) {
                    ab7 ab7Var = new ab7(i, messages_messages.messages.get(i2), false, true);
                    ab7Var.O5(str, true);
                    arrayList.add(ab7Var);
                }
                if (arrayList.size() >= nl5Var.Z) {
                    z = true;
                } else {
                    z = false;
                }
                nl5Var.Y = z;
                nl5Var.X();
            } else {
                nl5Var.Y = true;
                nl5Var.Z = arrayList.size();
            }
            nl5Var.O(true);
            if (isEmpty) {
                ((a6a) nl5Var).f0.w0.g1(0, 0);
            }
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mv6.run():void");
    }

    public mv6(cg9 cg9Var, int i, TLObject tLObject, String str, byte b) {
        this.a = b;
        this.c = cg9Var;
        this.b = i;
        this.e = tLObject;
        this.d = str;
    }

    public mv6(Object obj, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
    }

    public mv6(Object obj, Object obj2, int i, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
        this.e = obj3;
    }

    public mv6(Object obj, Object obj2, Object obj3, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = i;
    }

    public mv6(e eVar, TLObject tLObject, int i, Object obj, byte b) {
        this.a = b;
        this.c = eVar;
        this.e = tLObject;
        this.b = i;
        this.d = obj;
    }
}
