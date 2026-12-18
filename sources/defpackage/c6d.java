package defpackage;

import android.content.Context;
import android.content.Intent;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import org.json.JSONObject;
import org.telegram.messenger.voip.VoIPPreNotificationService;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.c;
import org.telegram.utils.twidget.z;
public final class c6d implements Runnable {
    public final byte a = 0;
    public final int b;
    public final long c;
    public final boolean d;
    public final Object e;
    public final Object f;
    public final Object h;

    public c6d(Intent intent, TL_phone.PhoneCall phoneCall, Context context, int i, long j, boolean z) {
        this.e = intent;
        this.f = phoneCall;
        this.h = context;
        this.b = i;
        this.c = j;
        this.d = z;
    }

    @Override
    public final void run() {
        hmd hmdVar;
        TLRPC.User user;
        switch (this.a) {
            case 0:
                VoIPPreNotificationService.lambda$show$1((Intent) this.e, (TL_phone.PhoneCall) this.f, (Context) this.h, this.b, this.c, this.d);
                return;
            default:
                z zVar = (z) this.e;
                int i = this.b;
                long j = this.c;
                JSONObject jSONObject = (JSONObject) this.f;
                String str = (String) this.h;
                boolean z = this.d;
                if (!zVar.A && (hmdVar = zVar.R) != null) {
                    if (i == 19) {
                        if (hmdVar.d != null) {
                            xld g = amd.g(hmdVar);
                            if (g != null) {
                                long j2 = g.n;
                                if (j2 != 0) {
                                    user = ep7.s1(g.b).X1(Long.valueOf(j2));
                                    e S = LaunchActivity.S();
                                    if (g == null && amd.G(g) && user != null && user.bot) {
                                        if (S != null && S.getContext() != null) {
                                            byte[] bytes = jSONObject.optString("data").getBytes(StandardCharsets.UTF_8);
                                            Context context = S.getContext();
                                            int i2 = g.b;
                                            f6c resourceProvider = S.getResourceProvider();
                                            vld vldVar = new vld(g, hmdVar, j, bytes);
                                            ArrayList arrayList = mg5.a;
                                            jg5 jg5Var = new jg5(new boolean[]{false}, vldVar);
                                            c D = c.D(i2);
                                            boolean[] zArr = {false};
                                            ru ruVar = new ru(zArr, context, i2, user, jSONObject, resourceProvider, jg5Var, (byte) 7);
                                            if (D.P()) {
                                                ruVar.run();
                                                return;
                                            }
                                            mg5.a.add(ruVar);
                                            D.E0(ruVar);
                                            cm.g3(new dn4(ruVar, zArr, jg5Var, (byte) 17), 10000L);
                                            return;
                                        }
                                        hmdVar.b(3, null, j);
                                        return;
                                    }
                                    hmdVar.b(5, null, j);
                                    return;
                                }
                            }
                            user = null;
                            e S2 = LaunchActivity.S();
                            if (g == null) {
                            }
                            hmdVar.b(5, null, j);
                            return;
                        }
                        hmdVar.b(3, null, j);
                        return;
                    }
                    wld wldVar = hmdVar.d;
                    if (wldVar != null) {
                        wldVar.getClass();
                        xld g2 = amd.g(hmdVar);
                        if (g2 != null && g2.i && (!z || amd.G(g2))) {
                            TLRPC.TL_widgetQueryTypeData tL_widgetQueryTypeData = new TLRPC.TL_widgetQueryTypeData();
                            tL_widgetQueryTypeData.with_wallet = z;
                            amd.x(g2, hmdVar, j, tL_widgetQueryTypeData, str.getBytes(StandardCharsets.UTF_8));
                            return;
                        }
                        hmdVar.b(3, null, j);
                        return;
                    }
                    hmdVar.b(3, null, j);
                    return;
                }
                return;
        }
    }

    public c6d(z zVar, int i, long j, JSONObject jSONObject, String str, boolean z) {
        this.e = zVar;
        this.b = i;
        this.c = j;
        this.f = jSONObject;
        this.h = str;
        this.d = z;
    }
}
