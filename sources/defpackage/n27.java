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
public final class n27 implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;

    public n27(int i, ArrayList arrayList, HashMap hashMap, qhe qheVar) {
        this.a = (byte) 7;
        this.b = i;
        this.c = arrayList;
        this.d = hashMap;
        this.e = qheVar;
    }

    private final void a() {
        si4 si4Var = (si4) this.c;
        ii4 ii4Var = (ii4) this.d;
        ArrayList arrayList = (ArrayList) this.e;
        int i = si4Var.k;
        int i2 = this.b;
        if (i2 == i && si4Var.f && ii4Var != null) {
            ii4Var.run();
        }
        si4Var.a(i2, -5, arrayList);
    }

    private final void b() {
        hw4 hw4Var;
        e eVar = (e) this.c;
        TLObject tLObject = (TLObject) this.e;
        qhe qheVar = (qhe) this.d;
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
                    arrayList.add(Long.valueOf(dm3.n((TLRPC.Peer) vector.objects.get(i2))));
                } catch (Exception unused) {
                }
            }
            hw4Var = new hw4(eVar, i, arrayList);
        } else {
            hw4Var = new hw4(eVar, i, null);
        }
        hw4Var.v2 = qheVar;
        eVar.showDialog(hw4Var);
    }

    private final void c() {
        rf5 rf5Var = (rf5) this.c;
        String str = (String) this.e;
        int i = this.b;
        if (rf5Var.c((z5f) this.d, i)) {
            rf5Var.f(str);
            return;
        }
        rf5Var.d("ignoring stale socket callback; attempt=" + i + ", " + str);
    }

    private final void d() {
        String str;
        JSONArray optJSONArray;
        JSONObject jSONObject = (JSONObject) this.e;
        rf5 rf5Var = ((qf5) this.c).c;
        if (rf5Var.c((z5f) this.d, this.b)) {
            c cVar = rf5Var.c;
            String str2 = rf5Var.b;
            u04 u04Var = rf5Var.p;
            String optString = jSONObject.optString("status");
            if ((jSONObject.has("error") && !jSONObject.isNull("error")) || "error".equals(optString)) {
                StringBuilder sb = new StringBuilder("subscription error; id=");
                sb.append(jSONObject.optString("id"));
                sb.append(", code=");
                sb.append(jSONObject.optString("code"));
                g19.A(", status=", optString, ", error=", sb);
                sb.append(jSONObject.opt("error"));
                sb.append(", message=");
                sb.append(jSONObject.optString("message"));
                rf5Var.d(sb.toString());
                rf5Var.f("subscription rejected");
                return;
            }
            if ("subscribed".equals(optString)) {
                rf5Var.d("subscription acknowledgement: " + jSONObject);
                if (TextUtils.equals(rf5Var.f, jSONObject.optString("id"))) {
                    rf5Var.e = true;
                    rf5Var.j = 0;
                    rf5Var.l = SystemClock.elapsedRealtime();
                    an.r(rf5Var.o);
                    an.r(u04Var);
                    an.i3(u04Var, 15000L);
                    rf5Var.d("subscription acknowledged; requested transactions and account state");
                }
            } else if ("pong".equals(optString) && "heartbeat".equals(jSONObject.optString("id"))) {
                rf5Var.d("received pong");
                rf5Var.l = SystemClock.elapsedRealtime();
            } else if (!rf5Var.e) {
                rf5Var.d("ignoring message before subscription; type=" + jSONObject.optString("type") + ", status=" + optString);
            } else {
                String optString2 = jSONObject.optString("type");
                if (!"account_state_change".equals(optString2) || c.b(str2, jSONObject.optString("account"))) {
                    if (!"transactions".equals(optString2) && !"account_state_change".equals(optString2) && !"trace_invalidated".equals(optString2)) {
                        rf5Var.d("ignoring message; type=" + optString2 + ", status=" + optString);
                        return;
                    }
                    JSONArray optJSONArray2 = jSONObject.optJSONArray("transactions");
                    JSONObject optJSONObject = jSONObject.optJSONObject("state");
                    StringBuilder p = g19.p("event type=", optString2, ", finality=");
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
                    rf5Var.d(p.toString());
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
                                    rf5Var.d("could not filter streaming transactions");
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
        long F1;
        tp5 tp5Var = (tp5) this.c;
        ArrayList arrayList = (ArrayList) this.e;
        tp5Var.getClass();
        String lowerCase = ((String) this.d).trim().toLowerCase();
        int length = lowerCase.length();
        int i2 = this.b;
        if (length == 0) {
            an.h3(new pf5(tp5Var, i2, new ArrayList(), (byte) 2));
            return;
        }
        boolean z = true;
        boolean z2 = 0;
        String S0 = qo6.D0().S0(lowerCase, true, false);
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
                F1 = ((TLRPC.ChatParticipant) tLObject).user_id;
            } else if (tLObject instanceof TLRPC.ChannelParticipant) {
                F1 = vh7.F1(((TLRPC.ChannelParticipant) tLObject).peer);
            } else {
                i4++;
                z = true;
                z2 = 0;
            }
            TLRPC.User b2 = kq7.w1(tp5Var.x.a).b2(Long.valueOf(F1));
            if (!zfe.D(b2)) {
                String lowerCase2 = zfe.r(b2).toLowerCase();
                String S02 = qo6.D0().S0(lowerCase2, z, z2);
                if (lowerCase2.equals(S02)) {
                    S02 = null;
                }
                int i5 = z2;
                int i6 = i5;
                while (true) {
                    if (i5 < i3) {
                        String str = strArr[i5];
                        if (!lowerCase2.startsWith(str) && !de9.s(" ", str, lowerCase2) && (S02 == null || (!S02.startsWith(str) && !de9.s(" ", str, S02)))) {
                            String p = zfe.p(b2);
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
        an.h3(new pf5(tp5Var, i2, arrayList2, (byte) 2));
    }

    private final void f() {
        boolean z;
        gr5 gr5Var = (gr5) this.c;
        TLObject tLObject = (TLObject) this.e;
        String str = (String) this.d;
        int i = gr5Var.T;
        ArrayList arrayList = gr5Var.U;
        if (this.b == gr5Var.Z) {
            boolean isEmpty = arrayList.isEmpty();
            gr5Var.Y = false;
            if (tLObject instanceof TLRPC.messages_Messages) {
                TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                if (messages_messages instanceof TLRPC.TL_messages_messages) {
                    gr5Var.c0 = ((TLRPC.TL_messages_messages) messages_messages).messages.size();
                } else if (messages_messages instanceof TLRPC.TL_messages_messagesSlice) {
                    gr5Var.c0 = ((TLRPC.TL_messages_messagesSlice) messages_messages).count;
                }
                gr5Var.f0 = messages_messages.next_rate;
                kq7.w1(i).q4(messages_messages.users, false);
                kq7.w1(i).j4(messages_messages.chats, false);
                for (int i2 = 0; i2 < messages_messages.messages.size(); i2++) {
                    vh7 vh7Var = new vh7(i, messages_messages.messages.get(i2), false, true);
                    vh7Var.Y5(str, true);
                    arrayList.add(vh7Var);
                }
                if (arrayList.size() >= gr5Var.c0) {
                    z = true;
                } else {
                    z = false;
                }
                gr5Var.b0 = z;
                gr5Var.X();
            } else {
                gr5Var.b0 = true;
                gr5Var.c0 = arrayList.size();
            }
            gr5Var.O(true);
            if (isEmpty) {
                ((bfa) gr5Var).i0.z0.g1(0, 0);
            }
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n27.run():void");
    }

    public n27(no9 no9Var, int i, TLObject tLObject, String str, byte b) {
        this.a = b;
        this.c = no9Var;
        this.b = i;
        this.e = tLObject;
        this.d = str;
    }

    public n27(Object obj, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
    }

    public n27(Object obj, Object obj2, int i, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
        this.e = obj3;
    }

    public n27(Object obj, Object obj2, Object obj3, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = i;
    }

    public n27(e eVar, TLObject tLObject, int i, Object obj, byte b) {
        this.a = b;
        this.c = eVar;
        this.e = tLObject;
        this.b = i;
        this.d = obj;
    }
}
