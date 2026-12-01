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
public final class iqc implements Runnable {
    public final byte a = 0;
    public final int b;
    public final long c;
    public final boolean d;
    public final Object e;
    public final Object f;
    public final Object h;

    public iqc(Intent intent, TL_phone.PhoneCall phoneCall, Context context, int i, long j, boolean z) {
        this.e = intent;
        this.f = phoneCall;
        this.h = context;
        this.b = i;
        this.c = j;
        this.d = z;
    }

    @Override
    public final void run() {
        g6d g6dVar;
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
                if (!zVar.A && (g6dVar = zVar.R) != null) {
                    if (i == 19) {
                        if (g6dVar.d != null) {
                            x5d g = a6d.g(g6dVar);
                            if (g != null) {
                                long j2 = g.n;
                                if (j2 != 0) {
                                    user = fg7.s1(g.b).X1(Long.valueOf(j2));
                                    e S = LaunchActivity.S();
                                    if (g == null && a6d.G(g) && user != null && user.bot) {
                                        if (S != null && S.getContext() != null) {
                                            byte[] bytes = jSONObject.optString("data").getBytes(StandardCharsets.UTF_8);
                                            Context context = S.getContext();
                                            int i2 = g.b;
                                            vsb resourceProvider = S.getResourceProvider();
                                            v5d v5dVar = new v5d(g, g6dVar, j, bytes);
                                            ArrayList arrayList = l85.a;
                                            i85 i85Var = new i85(new boolean[]{false}, v5dVar);
                                            c D = c.D(i2);
                                            boolean[] zArr = {false};
                                            qt qtVar = new qt(zArr, context, i2, user, jSONObject, resourceProvider, i85Var, (byte) 7);
                                            if (D.P()) {
                                                qtVar.run();
                                                return;
                                            }
                                            l85.a.add(qtVar);
                                            D.D0(qtVar);
                                            gl.e3(new tg4(qtVar, zArr, i85Var, (byte) 19), 10000L);
                                            return;
                                        }
                                        g6dVar.b(3, null, j);
                                        return;
                                    }
                                    g6dVar.b(5, null, j);
                                    return;
                                }
                            }
                            user = null;
                            e S2 = LaunchActivity.S();
                            if (g == null) {
                            }
                            g6dVar.b(5, null, j);
                            return;
                        }
                        g6dVar.b(3, null, j);
                        return;
                    }
                    n9f n9fVar = g6dVar.d;
                    if (n9fVar != null) {
                        n9fVar.getClass();
                        x5d g2 = a6d.g(g6dVar);
                        if (g2 != null && g2.i && (!z || a6d.G(g2))) {
                            TLRPC.TL_widgetQueryTypeData tL_widgetQueryTypeData = new TLRPC.TL_widgetQueryTypeData();
                            tL_widgetQueryTypeData.with_wallet = z;
                            a6d.x(g2, g6dVar, j, tL_widgetQueryTypeData, str.getBytes(StandardCharsets.UTF_8));
                            return;
                        }
                        g6dVar.b(3, null, j);
                        return;
                    }
                    g6dVar.b(3, null, j);
                    return;
                }
                return;
        }
    }

    public iqc(z zVar, int i, long j, JSONObject jSONObject, String str, boolean z) {
        this.e = zVar;
        this.b = i;
        this.c = j;
        this.f = jSONObject;
        this.h = str;
        this.d = z;
    }
}
