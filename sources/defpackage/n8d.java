package defpackage;

import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.HashMap;
import org.json.JSONObject;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.utils.twidget.x;
import org.telegram.utils.twidget.z;
public final class n8d implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public n8d(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void run() {
        String str;
        StringBuilder sb;
        int max;
        String str2;
        TL_bots.TL_botProfileWidget tL_botProfileWidget;
        z8d z8dVar;
        e9d e9dVar;
        z8d z8dVar2;
        e S;
        int i;
        z8d z8dVar3;
        String str3 = null;
        r3 = null;
        r3 = null;
        View view = null;
        TLRPC.messages_WidgetPublicData messages_widgetpublicdata = null;
        switch (this.a) {
            case 0:
                q8d q8dVar = (q8d) this.b;
                String str4 = (String) ((Object[]) this.c)[0];
                HashMap hashMap = t8d.c;
                q8dVar.B = true;
                String a = q8dVar.a();
                if (str4 != null && !hashMap.containsKey(a)) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("local", new JSONObject(str4));
                        hashMap.put(a, jSONObject);
                    } catch (Exception e) {
                        ef4.g(e, true);
                    }
                }
                z8d z8dVar4 = q8dVar.v;
                if (z8dVar4 != null) {
                    JSONObject jSONObject2 = (JSONObject) hashMap.get(a);
                    try {
                        str = ag6.D0().y.toLanguageTag();
                    } catch (Exception unused) {
                        str = null;
                    }
                    if (jSONObject2 != null) {
                        str3 = jSONObject2.toString();
                    }
                    z8dVar4.s = str;
                    z8dVar4.t = str3;
                }
                ct9 ct9Var = q8dVar.w;
                if (ct9Var != null && (z8dVar4 == null || z8dVar4.h <= 0)) {
                    ct9Var.q0("cached heights read");
                }
                if (q8dVar.C) {
                    q8dVar.C = false;
                    if (q8dVar.z > 0 && z8dVar4 != null) {
                        t8d.B(q8dVar);
                    }
                }
                t8d.o();
                return;
            case 1:
                TLObject tLObject = (TLObject) this.b;
                s8d s8dVar = (s8d) this.c;
                ConcurrentHashMap concurrentHashMap = t8d.a;
                if (tLObject instanceof TLRPC.messages_WidgetPublicData) {
                    messages_widgetpublicdata = (TLRPC.messages_WidgetPublicData) tLObject;
                }
                s8dVar.f = 0;
                long j = s8dVar.b;
                int i2 = s8dVar.a;
                long j2 = s8dVar.c;
                HashMap hashMap2 = t8d.l;
                int i3 = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
                if (i3 != 0) {
                    sb = new StringBuilder();
                    sb.append(i2);
                    sb.append("/bot");
                    sb.append(j2);
                } else {
                    sb = new StringBuilder();
                    sb.append(i2);
                    sb.append("/");
                    sb.append(j);
                }
                if (hashMap2.get(sb.toString()) == s8dVar) {
                    if (messages_widgetpublicdata != null) {
                        int i4 = messages_widgetpublicdata.period;
                        if (i4 <= 0) {
                            max = 30;
                        } else {
                            max = Math.max(5, Math.min(3600, i4));
                        }
                        s8dVar.e = max;
                        if (messages_widgetpublicdata instanceof TLRPC.TL_messages_widgetPublicData) {
                            TLRPC.TL_messages_widgetPublicData tL_messages_widgetPublicData = (TLRPC.TL_messages_widgetPublicData) messages_widgetpublicdata;
                            long j3 = tL_messages_widgetPublicData.hash;
                            s8dVar.d = j3;
                            String str5 = tL_messages_widgetPublicData.data;
                            if (i3 != 0) {
                                String D = t8d.D(str5);
                                for (q8d q8dVar2 : concurrentHashMap.values()) {
                                    if (q8dVar2.o && q8dVar2.b == i2 && q8dVar2.n == j2) {
                                        q8dVar2.s = j3;
                                        t8d.a(q8dVar2, q8dVar2.q, D);
                                    }
                                }
                                TLRPC.UserFull Y1 = kh7.s1(i2).Y1(j2);
                                if (Y1 != null && (tL_botProfileWidget = Y1.bot_profile_widget) != null) {
                                    tL_botProfileWidget.public_data = str5;
                                    tL_botProfileWidget.public_data_hash = j3;
                                }
                            } else {
                                String D2 = t8d.D(str5);
                                for (q8d q8dVar3 : concurrentHashMap.values()) {
                                    if (q8dVar3.b == i2 && q8dVar3.l == j && !q8dVar3.k && (!TextUtils.equals(q8dVar3.r, D2) || q8dVar3.s != j3)) {
                                        q8dVar3.s = j3;
                                        t8d.a(q8dVar3, q8dVar3.q, D2);
                                        TLRPC.TL_messageMediaWidget tL_messageMediaWidget = q8dVar3.t;
                                        if (tL_messageMediaWidget != null) {
                                            tL_messageMediaWidget.public_data_hash = j3;
                                        }
                                        long j4 = j3;
                                        ak7 a0 = ak7.a0(i2);
                                        long j5 = q8dVar3.c;
                                        int i5 = q8dVar3.d;
                                        if (str5 == null) {
                                            str2 = "";
                                        } else {
                                            str2 = str5;
                                        }
                                        a0.a.b(new xd2(a0, i5, j5, str2, j4, (String) null));
                                        j3 = j4;
                                    }
                                }
                            }
                        }
                    }
                    pl.f3(s8dVar.g, s8dVar.e * 1000);
                    return;
                }
                return;
            case 2:
                ((x) this.b).r((w8d) this.c, "did not make a session in 15000 ms");
                return;
            case 3:
                z zVar = (z) this.b;
                String str6 = (String) this.c;
                if (!zVar.A && (z8dVar = zVar.R) != null && (e9dVar = z8dVar.g) != null) {
                    if (e9dVar.F || (e9dVar.w && e9dVar.E)) {
                        e9dVar.a.setCursor(str6);
                        return;
                    }
                    return;
                }
                return;
            case 4:
                z zVar2 = (z) this.b;
                JSONObject jSONObject3 = (JSONObject) this.c;
                if (!zVar2.A && (z8dVar2 = zVar2.R) != null && z8dVar2.d != null) {
                    q8d g = t8d.g(z8dVar2);
                    String optString = jSONObject3.optString("kind");
                    if (!"openLink".equals(optString) && !"openTelegramLink".equals(optString)) {
                        if ("haptic".equals(optString)) {
                            if (g != null && g.z != 0) {
                                ct9 ct9Var2 = g.y;
                                if (ct9Var2 != null) {
                                    view = ct9Var2.Y;
                                } else {
                                    qs0 qs0Var = g.p;
                                    if (qs0Var != null) {
                                        view = qs0Var.h;
                                    }
                                }
                            }
                            if (view != null) {
                                String optString2 = jSONObject3.optString("haptic");
                                if ("selection".equals(optString2)) {
                                    i = 4;
                                } else if ("notification".equals(optString2)) {
                                    i = 16;
                                } else {
                                    i = 3;
                                }
                                view.performHapticFeedback(i);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    String optString3 = jSONObject3.optString("url");
                    boolean equals = "openTelegramLink".equals(optString);
                    if (!TextUtils.isEmpty(optString3) && !t8d.i && (S = LaunchActivity.S()) != null && S.getParentActivity() != null) {
                        Activity parentActivity = S.getParentActivity();
                        if (equals) {
                            l11.u(parentActivity, optString3);
                            return;
                        }
                        t8d.i = true;
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, S.getResourceProvider(), parentActivity);
                        alertDialog$Builder.a.S = ag6.M0(2131742371, null);
                        alertDialog$Builder.a.U = ag6.a0(null, null, 2131742372, optString3);
                        alertDialog$Builder.j(ag6.M0(2131747491, null), new q3a(parentActivity, optString3, (byte) 28));
                        alertDialog$Builder.g(ag6.M0(2131752562, null), null);
                        qd qdVar = alertDialog$Builder.a;
                        qdVar.setOnDismissListener(new h5((byte) 7));
                        if (S.showDialog(qdVar) == null) {
                            t8d.i = false;
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                z zVar3 = (z) this.b;
                zVar3.U = ((Exception) this.c).toString();
                if (!zVar3.A && (z8dVar3 = zVar3.R) != null) {
                    z8dVar3.g(zVar3.U);
                    return;
                }
                return;
        }
    }
}
