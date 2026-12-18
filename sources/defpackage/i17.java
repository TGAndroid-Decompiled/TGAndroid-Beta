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
public final class i17 implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;

    public i17(int i, ArrayList arrayList, HashMap hashMap, yvc yvcVar) {
        this.a = (byte) 7;
        this.b = i;
        this.c = arrayList;
        this.d = hashMap;
        this.e = yvcVar;
    }

    private final void a() {
        vh4 vh4Var = (vh4) this.c;
        lh4 lh4Var = (lh4) this.d;
        ArrayList arrayList = (ArrayList) this.e;
        int i = vh4Var.k;
        int i2 = this.b;
        if (i2 == i && vh4Var.f && lh4Var != null) {
            lh4Var.run();
        }
        vh4Var.a(i2, -5, arrayList);
    }

    private final void b() {
        jv4 jv4Var;
        e eVar = (e) this.c;
        TLObject tLObject = (TLObject) this.e;
        yvc yvcVar = (yvc) this.d;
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
                    arrayList.add(Long.valueOf(gl3.n((TLRPC.Peer) vector.objects.get(i2))));
                } catch (Exception unused) {
                }
            }
            jv4Var = new jv4(eVar, i, arrayList);
        } else {
            jv4Var = new jv4(eVar, i, null);
        }
        jv4Var.v2 = yvcVar;
        eVar.showDialog(jv4Var);
    }

    private final void c() {
        pe5 pe5Var = (pe5) this.c;
        String str = (String) this.e;
        int i = this.b;
        if (pe5Var.c((ekd) this.d, i)) {
            pe5Var.f(str);
            return;
        }
        pe5Var.d("ignoring stale socket callback; attempt=" + i + ", " + str);
    }

    private final void d() {
        String str;
        JSONArray optJSONArray;
        JSONObject jSONObject = (JSONObject) this.e;
        pe5 pe5Var = ((oe5) this.c).c;
        if (pe5Var.c((ekd) this.d, this.b)) {
            c cVar = pe5Var.c;
            String str2 = pe5Var.b;
            rz3 rz3Var = pe5Var.p;
            String optString = jSONObject.optString("status");
            if ((jSONObject.has("error") && !jSONObject.isNull("error")) || "error".equals(optString)) {
                StringBuilder sb = new StringBuilder("subscription error; id=");
                sb.append(jSONObject.optString("id"));
                sb.append(", code=");
                sb.append(jSONObject.optString("code"));
                wz8.A(", status=", optString, ", error=", sb);
                sb.append(jSONObject.opt("error"));
                sb.append(", message=");
                sb.append(jSONObject.optString("message"));
                pe5Var.d(sb.toString());
                pe5Var.f("subscription rejected");
                return;
            }
            if ("subscribed".equals(optString)) {
                pe5Var.d("subscription acknowledgement: " + jSONObject);
                if (TextUtils.equals(pe5Var.f, jSONObject.optString("id"))) {
                    pe5Var.e = true;
                    pe5Var.j = 0;
                    pe5Var.l = SystemClock.elapsedRealtime();
                    cm.r(pe5Var.o);
                    cm.r(rz3Var);
                    cm.g3(rz3Var, 15000L);
                    pe5Var.d("subscription acknowledged; requested transactions and account state");
                }
            } else if ("pong".equals(optString) && "heartbeat".equals(jSONObject.optString("id"))) {
                pe5Var.d("received pong");
                pe5Var.l = SystemClock.elapsedRealtime();
            } else if (!pe5Var.e) {
                pe5Var.d("ignoring message before subscription; type=" + jSONObject.optString("type") + ", status=" + optString);
            } else {
                String optString2 = jSONObject.optString("type");
                if (!"account_state_change".equals(optString2) || c.b(str2, jSONObject.optString("account"))) {
                    if (!"transactions".equals(optString2) && !"account_state_change".equals(optString2) && !"trace_invalidated".equals(optString2)) {
                        pe5Var.d("ignoring message; type=" + optString2 + ", status=" + optString);
                        return;
                    }
                    JSONArray optJSONArray2 = jSONObject.optJSONArray("transactions");
                    JSONObject optJSONObject = jSONObject.optJSONObject("state");
                    StringBuilder p = wz8.p("event type=", optString2, ", finality=");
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
                    pe5Var.d(p.toString());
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
                                    pe5Var.d("could not filter streaming transactions");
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
        vo5 vo5Var = (vo5) this.c;
        ArrayList arrayList = (ArrayList) this.e;
        vo5Var.getClass();
        String lowerCase = ((String) this.d).trim().toLowerCase();
        int length = lowerCase.length();
        int i2 = this.b;
        if (length == 0) {
            cm.f3(new rh5(vo5Var, i2, new ArrayList(), (byte) 1));
            return;
        }
        boolean z = 0;
        String S0 = on6.D0().S0(lowerCase, true, false);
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
                C1 = ug7.C1(((TLRPC.ChannelParticipant) tLObject).peer);
            } else {
                i4++;
                z = 0;
            }
            TLRPC.User X1 = ep7.s1(vo5Var.x.a).X1(Long.valueOf(C1));
            if (!muc.D(X1)) {
                String lowerCase2 = muc.r(X1).toLowerCase();
                String S02 = on6.D0().S0(lowerCase2, true, z);
                if (lowerCase2.equals(S02)) {
                    S02 = null;
                }
                int i5 = z;
                int i6 = i5;
                while (true) {
                    if (i5 < i3) {
                        String str = strArr[i5];
                        if (!lowerCase2.startsWith(str) && !le9.t(" ", str, lowerCase2) && (S02 == null || (!S02.startsWith(str) && !le9.t(" ", str, S02)))) {
                            String p = muc.p(X1);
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
        cm.f3(new rh5(vo5Var, i2, arrayList2, (byte) 1));
    }

    private final void f() {
        boolean z;
        iq5 iq5Var = (iq5) this.c;
        TLObject tLObject = (TLObject) this.e;
        String str = (String) this.d;
        int i = iq5Var.T;
        ArrayList arrayList = iq5Var.U;
        if (this.b == iq5Var.Z) {
            boolean isEmpty = arrayList.isEmpty();
            iq5Var.Y = false;
            if (tLObject instanceof TLRPC.messages_Messages) {
                TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                if (messages_messages instanceof TLRPC.TL_messages_messages) {
                    iq5Var.c0 = ((TLRPC.TL_messages_messages) messages_messages).messages.size();
                } else if (messages_messages instanceof TLRPC.TL_messages_messagesSlice) {
                    iq5Var.c0 = ((TLRPC.TL_messages_messagesSlice) messages_messages).count;
                }
                iq5Var.f0 = messages_messages.next_rate;
                ep7.s1(i).k4(messages_messages.users, false);
                ep7.s1(i).d4(messages_messages.chats, false);
                for (int i2 = 0; i2 < messages_messages.messages.size(); i2++) {
                    ug7 ug7Var = new ug7(i, messages_messages.messages.get(i2), false, true);
                    ug7Var.R5(str, true);
                    arrayList.add(ug7Var);
                }
                if (arrayList.size() >= iq5Var.c0) {
                    z = true;
                } else {
                    z = false;
                }
                iq5Var.b0 = z;
                iq5Var.X();
            } else {
                iq5Var.b0 = true;
                iq5Var.c0 = arrayList.size();
            }
            iq5Var.O(true);
            if (isEmpty) {
                ((uda) iq5Var).i0.z0.g1(0, 0);
            }
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i17.run():void");
    }

    public i17(an9 an9Var, int i, TLObject tLObject, String str, byte b) {
        this.a = b;
        this.c = an9Var;
        this.b = i;
        this.e = tLObject;
        this.d = str;
    }

    public i17(Object obj, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
    }

    public i17(Object obj, Object obj2, int i, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
        this.e = obj3;
    }

    public i17(Object obj, Object obj2, Object obj3, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = i;
    }

    public i17(e eVar, TLObject tLObject, int i, Object obj, byte b) {
        this.a = b;
        this.c = eVar;
        this.e = tLObject;
        this.b = i;
        this.d = obj;
    }
}
