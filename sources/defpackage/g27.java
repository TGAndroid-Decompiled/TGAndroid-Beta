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
public final class g27 implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;

    public g27(int i, ArrayList arrayList, HashMap hashMap, cxc cxcVar) {
        this.a = (byte) 7;
        this.b = i;
        this.c = arrayList;
        this.d = hashMap;
        this.e = cxcVar;
    }

    private final void a() {
        xi4 xi4Var = (xi4) this.c;
        ni4 ni4Var = (ni4) this.d;
        ArrayList arrayList = (ArrayList) this.e;
        int i = xi4Var.k;
        int i2 = this.b;
        if (i2 == i && xi4Var.f && ni4Var != null) {
            ni4Var.run();
        }
        xi4Var.a(i2, -5, arrayList);
    }

    private final void b() {
        lw4 lw4Var;
        e eVar = (e) this.c;
        TLObject tLObject = (TLObject) this.e;
        cxc cxcVar = (cxc) this.d;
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
                    arrayList.add(Long.valueOf(im3.n((TLRPC.Peer) vector.objects.get(i2))));
                } catch (Exception unused) {
                }
            }
            lw4Var = new lw4(eVar, i, arrayList);
        } else {
            lw4Var = new lw4(eVar, i, null);
        }
        lw4Var.v2 = cxcVar;
        eVar.showDialog(lw4Var);
    }

    private final void c() {
        vf5 vf5Var = (vf5) this.c;
        String str = (String) this.e;
        int i = this.b;
        if (vf5Var.c((lld) this.d, i)) {
            vf5Var.f(str);
            return;
        }
        vf5Var.d("ignoring stale socket callback; attempt=" + i + ", " + str);
    }

    private final void d() {
        String str;
        JSONArray optJSONArray;
        JSONObject jSONObject = (JSONObject) this.e;
        vf5 vf5Var = ((uf5) this.c).c;
        if (vf5Var.c((lld) this.d, this.b)) {
            c cVar = vf5Var.c;
            String str2 = vf5Var.b;
            x04 x04Var = vf5Var.p;
            String optString = jSONObject.optString("status");
            if ((jSONObject.has("error") && !jSONObject.isNull("error")) || "error".equals(optString)) {
                StringBuilder sb = new StringBuilder("subscription error; id=");
                sb.append(jSONObject.optString("id"));
                sb.append(", code=");
                sb.append(jSONObject.optString("code"));
                k09.A(", status=", optString, ", error=", sb);
                sb.append(jSONObject.opt("error"));
                sb.append(", message=");
                sb.append(jSONObject.optString("message"));
                vf5Var.d(sb.toString());
                vf5Var.f("subscription rejected");
                return;
            }
            if ("subscribed".equals(optString)) {
                vf5Var.d("subscription acknowledgement: " + jSONObject);
                if (TextUtils.equals(vf5Var.f, jSONObject.optString("id"))) {
                    vf5Var.e = true;
                    vf5Var.j = 0;
                    vf5Var.l = SystemClock.elapsedRealtime();
                    cn.r(vf5Var.o);
                    cn.r(x04Var);
                    cn.h3(x04Var, 15000L);
                    vf5Var.d("subscription acknowledged; requested transactions and account state");
                }
            } else if ("pong".equals(optString) && "heartbeat".equals(jSONObject.optString("id"))) {
                vf5Var.d("received pong");
                vf5Var.l = SystemClock.elapsedRealtime();
            } else if (!vf5Var.e) {
                vf5Var.d("ignoring message before subscription; type=" + jSONObject.optString("type") + ", status=" + optString);
            } else {
                String optString2 = jSONObject.optString("type");
                if (!"account_state_change".equals(optString2) || c.b(str2, jSONObject.optString("account"))) {
                    if (!"transactions".equals(optString2) && !"account_state_change".equals(optString2) && !"trace_invalidated".equals(optString2)) {
                        vf5Var.d("ignoring message; type=" + optString2 + ", status=" + optString);
                        return;
                    }
                    JSONArray optJSONArray2 = jSONObject.optJSONArray("transactions");
                    JSONObject optJSONObject = jSONObject.optJSONObject("state");
                    StringBuilder p = k09.p("event type=", optString2, ", finality=");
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
                    vf5Var.d(p.toString());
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
                                    vf5Var.d("could not filter streaming transactions");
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
        yp5 yp5Var = (yp5) this.c;
        ArrayList arrayList = (ArrayList) this.e;
        yp5Var.getClass();
        String lowerCase = ((String) this.d).trim().toLowerCase();
        int length = lowerCase.length();
        int i2 = this.b;
        if (length == 0) {
            cn.g3(new tf5(yp5Var, i2, new ArrayList(), (byte) 2));
            return;
        }
        boolean z = true;
        boolean z2 = 0;
        String S0 = uo6.D0().S0(lowerCase, true, false);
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
                F1 = qh7.F1(((TLRPC.ChannelParticipant) tLObject).peer);
            } else {
                i4++;
                z = true;
                z2 = 0;
            }
            TLRPC.User b2 = cq7.w1(yp5Var.x.a).b2(Long.valueOf(F1));
            if (!lvc.D(b2)) {
                String lowerCase2 = lvc.r(b2).toLowerCase();
                String S02 = uo6.D0().S0(lowerCase2, z, z2);
                if (lowerCase2.equals(S02)) {
                    S02 = null;
                }
                int i5 = z2;
                int i6 = i5;
                while (true) {
                    if (i5 < i3) {
                        String str = strArr[i5];
                        if (!lowerCase2.startsWith(str) && !hd9.s(" ", str, lowerCase2) && (S02 == null || (!S02.startsWith(str) && !hd9.s(" ", str, S02)))) {
                            String p = lvc.p(b2);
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
        cn.g3(new tf5(yp5Var, i2, arrayList2, (byte) 2));
    }

    private final void f() {
        boolean z;
        lr5 lr5Var = (lr5) this.c;
        TLObject tLObject = (TLObject) this.e;
        String str = (String) this.d;
        int i = lr5Var.T;
        ArrayList arrayList = lr5Var.U;
        if (this.b == lr5Var.Z) {
            boolean isEmpty = arrayList.isEmpty();
            lr5Var.Y = false;
            if (tLObject instanceof TLRPC.messages_Messages) {
                TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                if (messages_messages instanceof TLRPC.TL_messages_messages) {
                    lr5Var.c0 = ((TLRPC.TL_messages_messages) messages_messages).messages.size();
                } else if (messages_messages instanceof TLRPC.TL_messages_messagesSlice) {
                    lr5Var.c0 = ((TLRPC.TL_messages_messagesSlice) messages_messages).count;
                }
                lr5Var.f0 = messages_messages.next_rate;
                cq7.w1(i).p4(messages_messages.users, false);
                cq7.w1(i).i4(messages_messages.chats, false);
                for (int i2 = 0; i2 < messages_messages.messages.size(); i2++) {
                    qh7 qh7Var = new qh7(i, messages_messages.messages.get(i2), false, true);
                    qh7Var.Y5(str, true);
                    arrayList.add(qh7Var);
                }
                if (arrayList.size() >= lr5Var.c0) {
                    z = true;
                } else {
                    z = false;
                }
                lr5Var.b0 = z;
                lr5Var.X();
            } else {
                lr5Var.b0 = true;
                lr5Var.c0 = arrayList.size();
            }
            lr5Var.O(true);
            if (isEmpty) {
                ((jea) lr5Var).i0.z0.g1(0, 0);
            }
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g27.run():void");
    }

    public g27(tn9 tn9Var, int i, TLObject tLObject, String str, byte b) {
        this.a = b;
        this.c = tn9Var;
        this.b = i;
        this.e = tLObject;
        this.d = str;
    }

    public g27(Object obj, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
    }

    public g27(Object obj, Object obj2, int i, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
        this.e = obj3;
    }

    public g27(Object obj, Object obj2, Object obj3, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = i;
    }

    public g27(e eVar, TLObject tLObject, int i, Object obj, byte b) {
        this.a = b;
        this.c = eVar;
        this.e = tLObject;
        this.b = i;
        this.d = obj;
    }
}
