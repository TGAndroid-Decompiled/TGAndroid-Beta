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
public final class rw6 implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;

    public rw6(int i, ArrayList arrayList, HashMap hashMap, cqc cqcVar) {
        this.a = (byte) 7;
        this.b = i;
        this.c = arrayList;
        this.d = hashMap;
        this.e = cqcVar;
    }

    private final void a() {
        ge4 ge4Var = (ge4) this.c;
        wd4 wd4Var = (wd4) this.d;
        ArrayList arrayList = (ArrayList) this.e;
        int i = ge4Var.k;
        int i2 = this.b;
        if (i2 == i && ge4Var.f && wd4Var != null) {
            wd4Var.run();
        }
        ge4Var.a(i2, -5, arrayList);
    }

    private final void b() {
        mr4 mr4Var;
        e eVar = (e) this.c;
        TLObject tLObject = (TLObject) this.e;
        cqc cqcVar = (cqc) this.d;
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
                    arrayList.add(Long.valueOf(qi3.n((TLRPC.Peer) vector.objects.get(i2))));
                } catch (Exception unused) {
                }
            }
            mr4Var = new mr4(eVar, i, arrayList);
        } else {
            mr4Var = new mr4(eVar, i, null);
        }
        mr4Var.s2 = cqcVar;
        eVar.showDialog(mr4Var);
    }

    private final void c() {
        ia5 ia5Var = (ia5) this.c;
        String str = (String) this.e;
        int i = this.b;
        if (ia5Var.c((cdd) this.d, i)) {
            ia5Var.f(str);
            return;
        }
        ia5Var.d("ignoring stale socket callback; attempt=" + i + ", " + str);
    }

    private final void d() {
        String str;
        JSONArray optJSONArray;
        JSONObject jSONObject = (JSONObject) this.e;
        ia5 ia5Var = ((ha5) this.c).c;
        if (ia5Var.c((cdd) this.d, this.b)) {
            c cVar = ia5Var.c;
            String str2 = ia5Var.b;
            gx3 gx3Var = ia5Var.p;
            String optString = jSONObject.optString("status");
            if ((jSONObject.has("error") && !jSONObject.isNull("error")) || "error".equals(optString)) {
                StringBuilder sb = new StringBuilder("subscription error; id=");
                sb.append(jSONObject.optString("id"));
                sb.append(", code=");
                sb.append(jSONObject.optString("code"));
                vu8.A(", status=", optString, ", error=", sb);
                sb.append(jSONObject.opt("error"));
                sb.append(", message=");
                sb.append(jSONObject.optString("message"));
                ia5Var.d(sb.toString());
                ia5Var.f("subscription rejected");
                return;
            }
            if ("subscribed".equals(optString)) {
                ia5Var.d("subscription acknowledgement: " + jSONObject);
                if (TextUtils.equals(ia5Var.f, jSONObject.optString("id"))) {
                    ia5Var.e = true;
                    ia5Var.j = 0;
                    ia5Var.l = SystemClock.elapsedRealtime();
                    bm.r(ia5Var.o);
                    bm.r(gx3Var);
                    bm.h3(gx3Var, 15000L);
                    ia5Var.d("subscription acknowledged; requested transactions and account state");
                }
            } else if ("pong".equals(optString) && "heartbeat".equals(jSONObject.optString("id"))) {
                ia5Var.d("received pong");
                ia5Var.l = SystemClock.elapsedRealtime();
            } else if (!ia5Var.e) {
                ia5Var.d("ignoring message before subscription; type=" + jSONObject.optString("type") + ", status=" + optString);
            } else {
                String optString2 = jSONObject.optString("type");
                if (!"account_state_change".equals(optString2) || c.b(str2, jSONObject.optString("account"))) {
                    if (!"transactions".equals(optString2) && !"account_state_change".equals(optString2) && !"trace_invalidated".equals(optString2)) {
                        ia5Var.d("ignoring message; type=" + optString2 + ", status=" + optString);
                        return;
                    }
                    JSONArray optJSONArray2 = jSONObject.optJSONArray("transactions");
                    JSONObject optJSONObject = jSONObject.optJSONObject("state");
                    StringBuilder p = vu8.p("event type=", optString2, ", finality=");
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
                    ia5Var.d(p.toString());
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
                                    ia5Var.d("could not filter streaming transactions");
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
        ok5 ok5Var = (ok5) this.c;
        ArrayList arrayList = (ArrayList) this.e;
        ok5Var.getClass();
        String lowerCase = ((String) this.d).trim().toLowerCase();
        int length = lowerCase.length();
        int i2 = this.b;
        if (length == 0) {
            bm.g3(new ga5(ok5Var, i2, new ArrayList(), (byte) 2));
            return;
        }
        boolean z = true;
        boolean z2 = 0;
        String S0 = wi6.D0().S0(lowerCase, true, false);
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
                F1 = fc7.F1(((TLRPC.ChannelParticipant) tLObject).peer);
            } else {
                i4++;
                z = true;
                z2 = 0;
            }
            TLRPC.User Z1 = pk7.u1(ok5Var.x.a).Z1(Long.valueOf(F1));
            if (!moc.D(Z1)) {
                String lowerCase2 = moc.r(Z1).toLowerCase();
                String S02 = wi6.D0().S0(lowerCase2, z, z2);
                if (lowerCase2.equals(S02)) {
                    S02 = null;
                }
                int i5 = z2;
                int i6 = i5;
                while (true) {
                    if (i5 < i3) {
                        String str = strArr[i5];
                        if (!lowerCase2.startsWith(str) && !nu9.t(" ", str, lowerCase2) && (S02 == null || (!S02.startsWith(str) && !nu9.t(" ", str, S02)))) {
                            String p = moc.p(Z1);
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
        bm.g3(new ga5(ok5Var, i2, arrayList2, (byte) 2));
    }

    private final void f() {
        boolean z;
        bm5 bm5Var = (bm5) this.c;
        TLObject tLObject = (TLObject) this.e;
        String str = (String) this.d;
        int i = bm5Var.Q;
        ArrayList arrayList = bm5Var.R;
        if (this.b == bm5Var.W) {
            boolean isEmpty = arrayList.isEmpty();
            bm5Var.V = false;
            if (tLObject instanceof TLRPC.messages_Messages) {
                TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                if (messages_messages instanceof TLRPC.TL_messages_messages) {
                    bm5Var.Z = ((TLRPC.TL_messages_messages) messages_messages).messages.size();
                } else if (messages_messages instanceof TLRPC.TL_messages_messagesSlice) {
                    bm5Var.Z = ((TLRPC.TL_messages_messagesSlice) messages_messages).count;
                }
                bm5Var.c0 = messages_messages.next_rate;
                pk7.u1(i).m4(messages_messages.users, false);
                pk7.u1(i).f4(messages_messages.chats, false);
                for (int i2 = 0; i2 < messages_messages.messages.size(); i2++) {
                    fc7 fc7Var = new fc7(i, messages_messages.messages.get(i2), false, true);
                    fc7Var.W5(str, true);
                    arrayList.add(fc7Var);
                }
                if (arrayList.size() >= bm5Var.Z) {
                    z = true;
                } else {
                    z = false;
                }
                bm5Var.Y = z;
                bm5Var.X();
            } else {
                bm5Var.Y = true;
                bm5Var.Z = arrayList.size();
            }
            bm5Var.O(true);
            if (isEmpty) {
                ((z7a) bm5Var).f0.w0.g1(0, 0);
            }
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rw6.run():void");
    }

    public rw6(ai9 ai9Var, int i, TLObject tLObject, String str, byte b) {
        this.a = b;
        this.c = ai9Var;
        this.b = i;
        this.e = tLObject;
        this.d = str;
    }

    public rw6(Object obj, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
    }

    public rw6(Object obj, Object obj2, int i, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
        this.e = obj3;
    }

    public rw6(Object obj, Object obj2, Object obj3, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = i;
    }

    public rw6(e eVar, TLObject tLObject, int i, Object obj, byte b) {
        this.a = b;
        this.c = eVar;
        this.e = tLObject;
        this.b = i;
        this.d = obj;
    }
}
