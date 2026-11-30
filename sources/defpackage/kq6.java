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
public final class kq6 implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;

    public kq6(int i, ArrayList arrayList, HashMap hashMap, gfc gfcVar) {
        this.a = (byte) 7;
        this.b = i;
        this.c = arrayList;
        this.d = hashMap;
        this.e = gfcVar;
    }

    private final void a() {
        no4 no4Var;
        e eVar = (e) this.c;
        TLObject tLObject = (TLObject) this.e;
        gfc gfcVar = (gfc) this.d;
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
                    arrayList.add(Long.valueOf(fg3.n((TLRPC.Peer) vector.objects.get(i2))));
                } catch (Exception unused) {
                }
            }
            no4Var = new no4(eVar, i, arrayList);
        } else {
            no4Var = new no4(eVar, i, null);
        }
        no4Var.w2 = gfcVar;
        eVar.showDialog(no4Var);
    }

    private final void b() {
        q45 q45Var = (q45) this.c;
        String str = (String) this.e;
        int i = this.b;
        if (q45Var.c((o1d) this.d, i)) {
            q45Var.f(str);
            return;
        }
        q45Var.d("ignoring stale socket callback; attempt=" + i + ", " + str);
    }

    private final void c() {
        String str;
        JSONArray optJSONArray;
        JSONObject jSONObject = (JSONObject) this.e;
        q45 q45Var = ((p45) this.c).c;
        if (q45Var.c((o1d) this.d, this.b)) {
            c cVar = q45Var.c;
            String str2 = q45Var.b;
            i04 i04Var = q45Var.p;
            String optString = jSONObject.optString("status");
            if ((jSONObject.has("error") && !jSONObject.isNull("error")) || "error".equals(optString)) {
                StringBuilder sb = new StringBuilder("subscription error; id=");
                sb.append(jSONObject.optString("id"));
                sb.append(", code=");
                sb.append(jSONObject.optString("code"));
                km8.z(", status=", optString, ", error=", sb);
                sb.append(jSONObject.opt("error"));
                sb.append(", message=");
                sb.append(jSONObject.optString("message"));
                q45Var.d(sb.toString());
                q45Var.f("subscription rejected");
                return;
            }
            if ("subscribed".equals(optString)) {
                q45Var.d("subscription acknowledgement: " + jSONObject);
                if (TextUtils.equals(q45Var.f, jSONObject.optString("id"))) {
                    q45Var.e = true;
                    q45Var.j = 0;
                    q45Var.l = SystemClock.elapsedRealtime();
                    gl.r(q45Var.o);
                    gl.r(i04Var);
                    gl.e3(i04Var, 15000L);
                    q45Var.d("subscription acknowledged; requested transactions and account state");
                }
            } else if ("pong".equals(optString) && "heartbeat".equals(jSONObject.optString("id"))) {
                q45Var.d("received pong");
                q45Var.l = SystemClock.elapsedRealtime();
            } else if (!q45Var.e) {
                q45Var.d("ignoring message before subscription; type=" + jSONObject.optString("type") + ", status=" + optString);
            } else {
                String optString2 = jSONObject.optString("type");
                if (!"account_state_change".equals(optString2) || c.b(str2, jSONObject.optString("account"))) {
                    if (!"transactions".equals(optString2) && !"account_state_change".equals(optString2) && !"trace_invalidated".equals(optString2)) {
                        q45Var.d("ignoring message; type=" + optString2 + ", status=" + optString);
                        return;
                    }
                    JSONArray optJSONArray2 = jSONObject.optJSONArray("transactions");
                    JSONObject optJSONObject = jSONObject.optJSONObject("state");
                    StringBuilder p = km8.p("event type=", optString2, ", finality=");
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
                    q45Var.d(p.toString());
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
                                    cVar.U(jSONObject2);
                                    return;
                                } catch (JSONException unused) {
                                    q45Var.d("could not filter streaming transactions");
                                    return;
                                }
                            }
                            return;
                        }
                        return;
                    }
                    cVar.U(jSONObject);
                }
            }
        }
    }

    private final void d() {
        int i;
        long B1;
        pe5 pe5Var = (pe5) this.c;
        ArrayList arrayList = (ArrayList) this.e;
        pe5Var.getClass();
        String lowerCase = ((String) this.d).trim().toLowerCase();
        int length = lowerCase.length();
        int i2 = this.b;
        if (length == 0) {
            gl.d3(new i75(pe5Var, i2, new ArrayList(), (byte) 1));
            return;
        }
        boolean z = 0;
        String S0 = sc6.D0().S0(lowerCase, true, false);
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
                B1 = y57.B1(((TLRPC.ChannelParticipant) tLObject).peer);
            } else {
                i4++;
                z = 0;
            }
            TLRPC.User X1 = ce7.s1(pe5Var.x.a).X1(Long.valueOf(B1));
            if (!cec.D(X1)) {
                String lowerCase2 = cec.r(X1).toLowerCase();
                String S02 = sc6.D0().S0(lowerCase2, true, z);
                if (lowerCase2.equals(S02)) {
                    S02 = null;
                }
                int i5 = z;
                int i6 = i5;
                while (true) {
                    if (i5 < i3) {
                        String str = strArr[i5];
                        if (!lowerCase2.startsWith(str) && !ck9.t(" ", str, lowerCase2) && (S02 == null || (!S02.startsWith(str) && !ck9.t(" ", str, S02)))) {
                            String p = cec.p(X1);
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
        gl.d3(new i75(pe5Var, i2, arrayList2, (byte) 1));
    }

    private final void e() {
        boolean z;
        cg5 cg5Var = (cg5) this.c;
        TLObject tLObject = (TLObject) this.e;
        String str = (String) this.d;
        int i = cg5Var.Q;
        ArrayList arrayList = cg5Var.R;
        if (this.b == cg5Var.W) {
            boolean isEmpty = arrayList.isEmpty();
            cg5Var.V = false;
            if (tLObject instanceof TLRPC.messages_Messages) {
                TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                if (messages_messages instanceof TLRPC.TL_messages_messages) {
                    cg5Var.Z = ((TLRPC.TL_messages_messages) messages_messages).messages.size();
                } else if (messages_messages instanceof TLRPC.TL_messages_messagesSlice) {
                    cg5Var.Z = ((TLRPC.TL_messages_messagesSlice) messages_messages).count;
                }
                cg5Var.c0 = messages_messages.next_rate;
                ce7.s1(i).j4(messages_messages.users, false);
                ce7.s1(i).c4(messages_messages.chats, false);
                for (int i2 = 0; i2 < messages_messages.messages.size(); i2++) {
                    y57 y57Var = new y57(i, messages_messages.messages.get(i2), false, true);
                    y57Var.J5(str, true);
                    arrayList.add(y57Var);
                }
                if (arrayList.size() >= cg5Var.Z) {
                    z = true;
                } else {
                    z = false;
                }
                cg5Var.Y = z;
                cg5Var.X();
            } else {
                cg5Var.Y = true;
                cg5Var.Z = arrayList.size();
            }
            cg5Var.O(true);
            if (isEmpty) {
                ((qz9) cg5Var).f0.w0.g1(0, 0);
            }
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kq6.run():void");
    }

    public kq6(k99 k99Var, int i, TLObject tLObject, String str, byte b) {
        this.a = b;
        this.c = k99Var;
        this.b = i;
        this.e = tLObject;
        this.d = str;
    }

    public kq6(Object obj, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
    }

    public kq6(Object obj, Object obj2, int i, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
        this.e = obj3;
    }

    public kq6(Object obj, Object obj2, Object obj3, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = i;
    }

    public kq6(e eVar, TLObject tLObject, int i, Object obj, byte b) {
        this.a = b;
        this.c = eVar;
        this.e = tLObject;
        this.b = i;
        this.d = obj;
    }
}
