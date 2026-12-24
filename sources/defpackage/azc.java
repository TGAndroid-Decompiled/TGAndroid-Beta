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
public final class azc implements Runnable {
    public final byte a = 0;
    public final int b;
    public final long c;
    public final boolean d;
    public final Object e;
    public final Object f;
    public final Object h;

    public azc(Intent intent, TL_phone.PhoneCall phoneCall, Context context, int i, long j, boolean z) {
        this.e = intent;
        this.f = phoneCall;
        this.h = context;
        this.b = i;
        this.c = j;
        this.d = z;
    }

    @Override
    public final void run() {
        ffd ffdVar;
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
                if (!zVar.A && (ffdVar = zVar.R) != null) {
                    if (i == 19) {
                        if (ffdVar.d != null) {
                            wed g = zed.g(ffdVar);
                            if (g != null) {
                                long j2 = g.n;
                                if (j2 != 0) {
                                    user = pk7.u1(g.b).Z1(Long.valueOf(j2));
                                    e T = LaunchActivity.T();
                                    if (g == null && zed.F(g) && user != null && user.bot) {
                                        if (T != null && T.getContext() != null) {
                                            byte[] bytes = jSONObject.optString("data").getBytes(StandardCharsets.UTF_8);
                                            Context context = T.getContext();
                                            int i2 = g.b;
                                            k0c resourceProvider = T.getResourceProvider();
                                            ved vedVar = new ved(g, ffdVar, j, bytes);
                                            ArrayList arrayList = dc5.a;
                                            ac5 ac5Var = new ac5(new boolean[]{false}, vedVar);
                                            c F = c.F(i2);
                                            boolean[] zArr = {false};
                                            pu puVar = new pu(zArr, context, i2, user, jSONObject, resourceProvider, ac5Var, (byte) 7);
                                            if (F.R()) {
                                                puVar.run();
                                                return;
                                            }
                                            dc5.a.add(puVar);
                                            F.H0(puVar);
                                            bm.h3(new ui4(puVar, zArr, ac5Var, (byte) 19), 10000L);
                                            return;
                                        }
                                        ffdVar.b(3, null, j);
                                        return;
                                    }
                                    ffdVar.b(5, null, j);
                                    return;
                                }
                            }
                            user = null;
                            e T2 = LaunchActivity.T();
                            if (g == null) {
                            }
                            ffdVar.b(5, null, j);
                            return;
                        }
                        ffdVar.b(3, null, j);
                        return;
                    }
                    kif kifVar = ffdVar.d;
                    if (kifVar != null) {
                        kifVar.getClass();
                        wed g2 = zed.g(ffdVar);
                        if (g2 != null && g2.i && (!z || zed.F(g2))) {
                            TLRPC.TL_widgetQueryTypeData tL_widgetQueryTypeData = new TLRPC.TL_widgetQueryTypeData();
                            tL_widgetQueryTypeData.with_wallet = z;
                            zed.x(g2, ffdVar, j, tL_widgetQueryTypeData, str.getBytes(StandardCharsets.UTF_8));
                            return;
                        }
                        ffdVar.b(3, null, j);
                        return;
                    }
                    ffdVar.b(3, null, j);
                    return;
                }
                return;
        }
    }

    public azc(z zVar, int i, long j, JSONObject jSONObject, String str, boolean z) {
        this.e = zVar;
        this.b = i;
        this.c = j;
        this.f = jSONObject;
        this.h = str;
        this.d = z;
    }
}
