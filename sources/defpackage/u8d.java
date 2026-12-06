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
public final class u8d implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public u8d(Object obj, Object obj2, byte b) {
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
        f9d f9dVar;
        k9d k9dVar;
        f9d f9dVar2;
        e S;
        int i;
        f9d f9dVar3;
        String str3 = null;
        r3 = null;
        r3 = null;
        View view = null;
        TLRPC.messages_WidgetPublicData messages_widgetpublicdata = null;
        switch (this.a) {
            case 0:
                w8d w8dVar = (w8d) this.b;
                String str4 = (String) ((Object[]) this.c)[0];
                HashMap hashMap = z8d.c;
                w8dVar.B = true;
                String a = w8dVar.a();
                if (str4 != null && !hashMap.containsKey(a)) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("local", new JSONObject(str4));
                        hashMap.put(a, jSONObject);
                    } catch (Exception e) {
                        if4.g(e, true);
                    }
                }
                f9d f9dVar4 = w8dVar.v;
                if (f9dVar4 != null) {
                    JSONObject jSONObject2 = (JSONObject) hashMap.get(a);
                    try {
                        str = fg6.D0().y.toLanguageTag();
                    } catch (Exception unused) {
                        str = null;
                    }
                    if (jSONObject2 != null) {
                        str3 = jSONObject2.toString();
                    }
                    f9dVar4.s = str;
                    f9dVar4.t = str3;
                }
                nt9 nt9Var = w8dVar.w;
                if (nt9Var != null && (f9dVar4 == null || f9dVar4.h <= 0)) {
                    nt9Var.q0("cached heights read");
                }
                if (w8dVar.C) {
                    w8dVar.C = false;
                    if (w8dVar.z > 0 && f9dVar4 != null) {
                        z8d.B(w8dVar);
                    }
                }
                z8d.o();
                return;
            case 1:
                TLObject tLObject = (TLObject) this.b;
                y8d y8dVar = (y8d) this.c;
                ConcurrentHashMap concurrentHashMap = z8d.a;
                if (tLObject instanceof TLRPC.messages_WidgetPublicData) {
                    messages_widgetpublicdata = (TLRPC.messages_WidgetPublicData) tLObject;
                }
                y8dVar.f = 0;
                long j = y8dVar.b;
                int i2 = y8dVar.a;
                long j2 = y8dVar.c;
                HashMap hashMap2 = z8d.l;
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
                if (hashMap2.get(sb.toString()) == y8dVar) {
                    if (messages_widgetpublicdata != null) {
                        int i4 = messages_widgetpublicdata.period;
                        if (i4 <= 0) {
                            max = 30;
                        } else {
                            max = Math.max(5, Math.min(3600, i4));
                        }
                        y8dVar.e = max;
                        if (messages_widgetpublicdata instanceof TLRPC.TL_messages_widgetPublicData) {
                            TLRPC.TL_messages_widgetPublicData tL_messages_widgetPublicData = (TLRPC.TL_messages_widgetPublicData) messages_widgetpublicdata;
                            long j3 = tL_messages_widgetPublicData.hash;
                            y8dVar.d = j3;
                            String str5 = tL_messages_widgetPublicData.data;
                            if (i3 != 0) {
                                String D = z8d.D(str5);
                                for (w8d w8dVar2 : concurrentHashMap.values()) {
                                    if (w8dVar2.o && w8dVar2.b == i2 && w8dVar2.n == j2) {
                                        w8dVar2.s = j3;
                                        z8d.a(w8dVar2, w8dVar2.q, D);
                                    }
                                }
                                TLRPC.UserFull Y1 = qh7.s1(i2).Y1(j2);
                                if (Y1 != null && (tL_botProfileWidget = Y1.bot_profile_widget) != null) {
                                    tL_botProfileWidget.public_data = str5;
                                    tL_botProfileWidget.public_data_hash = j3;
                                }
                            } else {
                                String D2 = z8d.D(str5);
                                for (w8d w8dVar3 : concurrentHashMap.values()) {
                                    if (w8dVar3.b == i2 && w8dVar3.l == j && !w8dVar3.k && (!TextUtils.equals(w8dVar3.r, D2) || w8dVar3.s != j3)) {
                                        w8dVar3.s = j3;
                                        z8d.a(w8dVar3, w8dVar3.q, D2);
                                        TLRPC.TL_messageMediaWidget tL_messageMediaWidget = w8dVar3.t;
                                        if (tL_messageMediaWidget != null) {
                                            tL_messageMediaWidget.public_data_hash = j3;
                                        }
                                        long j4 = j3;
                                        gk7 a0 = gk7.a0(i2);
                                        long j5 = w8dVar3.c;
                                        int i5 = w8dVar3.d;
                                        if (str5 == null) {
                                            str2 = "";
                                        } else {
                                            str2 = str5;
                                        }
                                        a0.a.b(new ce2(a0, i5, j5, str2, j4, (String) null));
                                        j3 = j4;
                                    }
                                }
                            }
                        }
                    }
                    ul.f3(y8dVar.g, y8dVar.e * 1000);
                    return;
                }
                return;
            case 2:
                ((x) this.b).r((c9d) this.c, "did not make a session in 15000 ms");
                return;
            case 3:
                z zVar = (z) this.b;
                String str6 = (String) this.c;
                if (!zVar.A && (f9dVar = zVar.R) != null && (k9dVar = f9dVar.g) != null) {
                    if (k9dVar.F || (k9dVar.w && k9dVar.E)) {
                        k9dVar.a.setCursor(str6);
                        return;
                    }
                    return;
                }
                return;
            case 4:
                z zVar2 = (z) this.b;
                JSONObject jSONObject3 = (JSONObject) this.c;
                if (!zVar2.A && (f9dVar2 = zVar2.R) != null && f9dVar2.d != null) {
                    w8d g = z8d.g(f9dVar2);
                    String optString = jSONObject3.optString("kind");
                    if (!"openLink".equals(optString) && !"openTelegramLink".equals(optString)) {
                        if ("haptic".equals(optString)) {
                            if (g != null && g.z != 0) {
                                nt9 nt9Var2 = g.y;
                                if (nt9Var2 != null) {
                                    view = nt9Var2.Y;
                                } else {
                                    vs0 vs0Var = g.p;
                                    if (vs0Var != null) {
                                        view = vs0Var.h;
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
                    if (!TextUtils.isEmpty(optString3) && !z8d.i && (S = LaunchActivity.S()) != null && S.getParentActivity() != null) {
                        Activity parentActivity = S.getParentActivity();
                        if (equals) {
                            q11.u(parentActivity, optString3);
                            return;
                        }
                        z8d.i = true;
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, S.getResourceProvider(), parentActivity);
                        alertDialog$Builder.a.S = fg6.M0(2131742372, null);
                        alertDialog$Builder.a.U = fg6.a0(null, null, 2131742373, optString3);
                        alertDialog$Builder.j(fg6.M0(2131747492, null), new b7a(parentActivity, optString3, (byte) 28));
                        alertDialog$Builder.g(fg6.M0(2131752563, null), null);
                        wd wdVar = alertDialog$Builder.a;
                        wdVar.setOnDismissListener(new h5((byte) 7));
                        if (S.showDialog(wdVar) == null) {
                            z8d.i = false;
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
                if (!zVar3.A && (f9dVar3 = zVar3.R) != null) {
                    f9dVar3.g(zVar3.U);
                    return;
                }
                return;
        }
    }
}
