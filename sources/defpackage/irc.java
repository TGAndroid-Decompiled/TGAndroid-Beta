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
public final class irc implements Runnable {
    public final byte a = 0;
    public final int b;
    public final long c;
    public final boolean d;
    public final Object e;
    public final Object f;
    public final Object h;

    public irc(Intent intent, TL_phone.PhoneCall phoneCall, Context context, int i, long j, boolean z) {
        this.e = intent;
        this.f = phoneCall;
        this.h = context;
        this.b = i;
        this.c = j;
        this.d = z;
    }

    @Override
    public final void run() {
        i7d i7dVar;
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
                if (!zVar.A && (i7dVar = zVar.R) != null) {
                    if (i == 19) {
                        if (i7dVar.d != null) {
                            x6d g = b7d.g(i7dVar);
                            if (g != null) {
                                long j2 = g.n;
                                if (j2 != 0) {
                                    user = yg7.s1(g.b).X1(Long.valueOf(j2));
                                    e S = LaunchActivity.S();
                                    if (g == null && b7d.G(g) && user != null && user.bot) {
                                        if (S != null && S.getContext() != null) {
                                            byte[] bytes = jSONObject.optString("data").getBytes(StandardCharsets.UTF_8);
                                            Context context = S.getContext();
                                            int i2 = g.b;
                                            rtb resourceProvider = S.getResourceProvider();
                                            w6d w6dVar = new w6d(g, i7dVar, j, bytes);
                                            ArrayList arrayList = f95.a;
                                            c95 c95Var = new c95(new boolean[]{false}, w6dVar);
                                            c D = c.D(i2);
                                            boolean[] zArr = {false};
                                            du duVar = new du(zArr, context, i2, user, jSONObject, resourceProvider, c95Var, (byte) 7);
                                            if (D.P()) {
                                                duVar.run();
                                                return;
                                            }
                                            f95.a.add(duVar);
                                            D.D0(duVar);
                                            ol.e3(new oh4(duVar, zArr, c95Var, (byte) 19), 10000L);
                                            return;
                                        }
                                        i7dVar.b(3, null, j);
                                        return;
                                    }
                                    i7dVar.b(5, null, j);
                                    return;
                                }
                            }
                            user = null;
                            e S2 = LaunchActivity.S();
                            if (g == null) {
                            }
                            i7dVar.b(5, null, j);
                            return;
                        }
                        i7dVar.b(3, null, j);
                        return;
                    }
                    qaf qafVar = i7dVar.d;
                    if (qafVar != null) {
                        qafVar.getClass();
                        x6d g2 = b7d.g(i7dVar);
                        if (g2 != null && g2.i && (!z || b7d.G(g2))) {
                            TLRPC.TL_widgetQueryTypeData tL_widgetQueryTypeData = new TLRPC.TL_widgetQueryTypeData();
                            tL_widgetQueryTypeData.with_wallet = z;
                            b7d.x(g2, i7dVar, j, tL_widgetQueryTypeData, str.getBytes(StandardCharsets.UTF_8));
                            return;
                        }
                        i7dVar.b(3, null, j);
                        return;
                    }
                    i7dVar.b(3, null, j);
                    return;
                }
                return;
        }
    }

    public irc(z zVar, int i, long j, JSONObject jSONObject, String str, boolean z) {
        this.e = zVar;
        this.b = i;
        this.c = j;
        this.f = jSONObject;
        this.h = str;
        this.d = z;
    }
}
