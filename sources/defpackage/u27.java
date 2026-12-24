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
public final class u27 implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;

    public u27(int i, ArrayList arrayList, HashMap hashMap, kyc kycVar) {
        this.a = (byte) 7;
        this.b = i;
        this.c = arrayList;
        this.d = hashMap;
        this.e = kycVar;
    }

    private final void a() {
        zi4 zi4Var = (zi4) this.c;
        pi4 pi4Var = (pi4) this.d;
        ArrayList arrayList = (ArrayList) this.e;
        int i = zi4Var.k;
        int i2 = this.b;
        if (i2 == i && zi4Var.f && pi4Var != null) {
            pi4Var.run();
        }
        zi4Var.a(i2, -5, arrayList);
    }

    private final void b() {
        nw4 nw4Var;
        e eVar = (e) this.c;
        TLObject tLObject = (TLObject) this.e;
        kyc kycVar = (kyc) this.d;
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
                    arrayList.add(Long.valueOf(km3.n((TLRPC.Peer) vector.objects.get(i2))));
                } catch (Exception unused) {
                }
            }
            nw4Var = new nw4(eVar, i, arrayList);
        } else {
            nw4Var = new nw4(eVar, i, null);
        }
        nw4Var.v2 = kycVar;
        eVar.showDialog(nw4Var);
    }

    private final void c() {
        zf5 zf5Var = (zf5) this.c;
        String str = (String) this.e;
        int i = this.b;
        if (zf5Var.c((tmd) this.d, i)) {
            zf5Var.f(str);
            return;
        }
        zf5Var.d("ignoring stale socket callback; attempt=" + i + ", " + str);
    }

    private final void d() {
        String str;
        JSONArray optJSONArray;
        JSONObject jSONObject = (JSONObject) this.e;
        zf5 zf5Var = ((yf5) this.c).c;
        if (zf5Var.c((tmd) this.d, this.b)) {
            c cVar = zf5Var.c;
            String str2 = zf5Var.b;
            z04 z04Var = zf5Var.p;
            String optString = jSONObject.optString("status");
            if ((jSONObject.has("error") && !jSONObject.isNull("error")) || "error".equals(optString)) {
                StringBuilder sb = new StringBuilder("subscription error; id=");
                sb.append(jSONObject.optString("id"));
                sb.append(", code=");
                sb.append(jSONObject.optString("code"));
                j19.A(", status=", optString, ", error=", sb);
                sb.append(jSONObject.opt("error"));
                sb.append(", message=");
                sb.append(jSONObject.optString("message"));
                zf5Var.d(sb.toString());
                zf5Var.f("subscription rejected");
                return;
            }
            if ("subscribed".equals(optString)) {
                zf5Var.d("subscription acknowledgement: " + jSONObject);
                if (TextUtils.equals(zf5Var.f, jSONObject.optString("id"))) {
                    zf5Var.e = true;
                    zf5Var.j = 0;
                    zf5Var.l = SystemClock.elapsedRealtime();
                    cn.r(zf5Var.o);
                    cn.r(z04Var);
                    cn.h3(z04Var, 15000L);
                    zf5Var.d("subscription acknowledged; requested transactions and account state");
                }
            } else if ("pong".equals(optString) && "heartbeat".equals(jSONObject.optString("id"))) {
                zf5Var.d("received pong");
                zf5Var.l = SystemClock.elapsedRealtime();
            } else if (!zf5Var.e) {
                zf5Var.d("ignoring message before subscription; type=" + jSONObject.optString("type") + ", status=" + optString);
            } else {
                String optString2 = jSONObject.optString("type");
                if (!"account_state_change".equals(optString2) || c.b(str2, jSONObject.optString("account"))) {
                    if (!"transactions".equals(optString2) && !"account_state_change".equals(optString2) && !"trace_invalidated".equals(optString2)) {
                        zf5Var.d("ignoring message; type=" + optString2 + ", status=" + optString);
                        return;
                    }
                    JSONArray optJSONArray2 = jSONObject.optJSONArray("transactions");
                    JSONObject optJSONObject = jSONObject.optJSONObject("state");
                    StringBuilder p = j19.p("event type=", optString2, ", finality=");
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
                    zf5Var.d(p.toString());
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
                                    zf5Var.d("could not filter streaming transactions");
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
        cq5 cq5Var = (cq5) this.c;
        ArrayList arrayList = (ArrayList) this.e;
        cq5Var.getClass();
        String lowerCase = ((String) this.d).trim().toLowerCase();
        int length = lowerCase.length();
        int i2 = this.b;
        if (length == 0) {
            cn.g3(new xf5(cq5Var, i2, new ArrayList(), (byte) 2));
            return;
        }
        boolean z = true;
        boolean z2 = 0;
        String S0 = xo6.D0().S0(lowerCase, true, false);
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
                F1 = fi7.F1(((TLRPC.ChannelParticipant) tLObject).peer);
            } else {
                i4++;
                z = true;
                z2 = 0;
            }
            TLRPC.User a2 = pq7.v1(cq5Var.x.a).a2(Long.valueOf(F1));
            if (!uwc.D(a2)) {
                String lowerCase2 = uwc.r(a2).toLowerCase();
                String S02 = xo6.D0().S0(lowerCase2, z, z2);
                if (lowerCase2.equals(S02)) {
                    S02 = null;
                }
                int i5 = z2;
                int i6 = i5;
                while (true) {
                    if (i5 < i3) {
                        String str = strArr[i5];
                        if (!lowerCase2.startsWith(str) && !dg9.t(" ", str, lowerCase2) && (S02 == null || (!S02.startsWith(str) && !dg9.t(" ", str, S02)))) {
                            String p = uwc.p(a2);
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
        cn.g3(new xf5(cq5Var, i2, arrayList2, (byte) 2));
    }

    private final void f() {
        boolean z;
        pr5 pr5Var = (pr5) this.c;
        TLObject tLObject = (TLObject) this.e;
        String str = (String) this.d;
        int i = pr5Var.T;
        ArrayList arrayList = pr5Var.U;
        if (this.b == pr5Var.Z) {
            boolean isEmpty = arrayList.isEmpty();
            pr5Var.Y = false;
            if (tLObject instanceof TLRPC.messages_Messages) {
                TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                if (messages_messages instanceof TLRPC.TL_messages_messages) {
                    pr5Var.c0 = ((TLRPC.TL_messages_messages) messages_messages).messages.size();
                } else if (messages_messages instanceof TLRPC.TL_messages_messagesSlice) {
                    pr5Var.c0 = ((TLRPC.TL_messages_messagesSlice) messages_messages).count;
                }
                pr5Var.f0 = messages_messages.next_rate;
                pq7.v1(i).o4(messages_messages.users, false);
                pq7.v1(i).h4(messages_messages.chats, false);
                for (int i2 = 0; i2 < messages_messages.messages.size(); i2++) {
                    fi7 fi7Var = new fi7(i, messages_messages.messages.get(i2), false, true);
                    fi7Var.Y5(str, true);
                    arrayList.add(fi7Var);
                }
                if (arrayList.size() >= pr5Var.c0) {
                    z = true;
                } else {
                    z = false;
                }
                pr5Var.b0 = z;
                pr5Var.X();
            } else {
                pr5Var.b0 = true;
                pr5Var.c0 = arrayList.size();
            }
            pr5Var.O(true);
            if (isEmpty) {
                ((jfa) pr5Var).i0.z0.g1(0, 0);
            }
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u27.run():void");
    }

    public u27(to9 to9Var, int i, TLObject tLObject, String str, byte b) {
        this.a = b;
        this.c = to9Var;
        this.b = i;
        this.e = tLObject;
        this.d = str;
    }

    public u27(Object obj, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
    }

    public u27(Object obj, Object obj2, int i, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
        this.e = obj3;
    }

    public u27(Object obj, Object obj2, Object obj3, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = i;
    }

    public u27(e eVar, TLObject tLObject, int i, Object obj, byte b) {
        this.a = b;
        this.c = eVar;
        this.e = tLObject;
        this.b = i;
        this.d = obj;
    }
}
