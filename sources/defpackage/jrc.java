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
public final class jrc implements Runnable {
    public final byte a = 0;
    public final int b;
    public final long c;
    public final boolean d;
    public final Object e;
    public final Object f;
    public final Object h;

    public jrc(Intent intent, TL_phone.PhoneCall phoneCall, Context context, int i, long j, boolean z) {
        this.e = intent;
        this.f = phoneCall;
        this.h = context;
        this.b = i;
        this.c = j;
        this.d = z;
    }

    @Override
    public final void run() {
        j7d j7dVar;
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
                if (!zVar.A && (j7dVar = zVar.R) != null) {
                    if (i == 19) {
                        if (j7dVar.d != null) {
                            y6d g = c7d.g(j7dVar);
                            if (g != null) {
                                long j2 = g.n;
                                if (j2 != 0) {
                                    user = zg7.s1(g.b).X1(Long.valueOf(j2));
                                    e S = LaunchActivity.S();
                                    if (g == null && c7d.G(g) && user != null && user.bot) {
                                        if (S != null && S.getContext() != null) {
                                            byte[] bytes = jSONObject.optString("data").getBytes(StandardCharsets.UTF_8);
                                            Context context = S.getContext();
                                            int i2 = g.b;
                                            stb resourceProvider = S.getResourceProvider();
                                            x6d x6dVar = new x6d(g, j7dVar, j, bytes);
                                            ArrayList arrayList = g95.a;
                                            d95 d95Var = new d95(new boolean[]{false}, x6dVar);
                                            c D = c.D(i2);
                                            boolean[] zArr = {false};
                                            du duVar = new du(zArr, context, i2, user, jSONObject, resourceProvider, d95Var, (byte) 7);
                                            if (D.P()) {
                                                duVar.run();
                                                return;
                                            }
                                            g95.a.add(duVar);
                                            D.D0(duVar);
                                            ol.e3(new ph4(duVar, zArr, d95Var, (byte) 19), 10000L);
                                            return;
                                        }
                                        j7dVar.b(3, null, j);
                                        return;
                                    }
                                    j7dVar.b(5, null, j);
                                    return;
                                }
                            }
                            user = null;
                            e S2 = LaunchActivity.S();
                            if (g == null) {
                            }
                            j7dVar.b(5, null, j);
                            return;
                        }
                        j7dVar.b(3, null, j);
                        return;
                    }
                    raf rafVar = j7dVar.d;
                    if (rafVar != null) {
                        rafVar.getClass();
                        y6d g2 = c7d.g(j7dVar);
                        if (g2 != null && g2.i && (!z || c7d.G(g2))) {
                            TLRPC.TL_widgetQueryTypeData tL_widgetQueryTypeData = new TLRPC.TL_widgetQueryTypeData();
                            tL_widgetQueryTypeData.with_wallet = z;
                            c7d.x(g2, j7dVar, j, tL_widgetQueryTypeData, str.getBytes(StandardCharsets.UTF_8));
                            return;
                        }
                        j7dVar.b(3, null, j);
                        return;
                    }
                    j7dVar.b(3, null, j);
                    return;
                }
                return;
        }
    }

    public jrc(z zVar, int i, long j, JSONObject jSONObject, String str, boolean z) {
        this.e = zVar;
        this.b = i;
        this.c = j;
        this.f = jSONObject;
        this.h = str;
        this.d = z;
    }
}
