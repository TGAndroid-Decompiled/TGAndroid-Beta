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
public final class hpc implements Runnable {
    public final byte a = 0;
    public final int b;
    public final long c;
    public final boolean d;
    public final Object e;
    public final Object f;
    public final Object h;

    public hpc(Intent intent, TL_phone.PhoneCall phoneCall, Context context, int i, long j, boolean z) {
        this.e = intent;
        this.f = phoneCall;
        this.h = context;
        this.b = i;
        this.c = j;
        this.d = z;
    }

    @Override
    public final void run() {
        f5d f5dVar;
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
                if (!zVar.A && (f5dVar = zVar.R) != null) {
                    if (i == 19) {
                        if (f5dVar.d != null) {
                            w4d g = z4d.g(f5dVar);
                            if (g != null) {
                                long j2 = g.n;
                                if (j2 != 0) {
                                    user = ef7.s1(g.b).X1(Long.valueOf(j2));
                                    e S = LaunchActivity.S();
                                    if (g == null && z4d.G(g) && user != null && user.bot) {
                                        if (S != null && S.getContext() != null) {
                                            byte[] bytes = jSONObject.optString("data").getBytes(StandardCharsets.UTF_8);
                                            Context context = S.getContext();
                                            int i2 = g.b;
                                            trb resourceProvider = S.getResourceProvider();
                                            v4d v4dVar = new v4d(g, f5dVar, j, bytes);
                                            ArrayList arrayList = o75.a;
                                            l75 l75Var = new l75(new boolean[]{false}, v4dVar);
                                            c D = c.D(i2);
                                            boolean[] zArr = {false};
                                            rt rtVar = new rt(zArr, context, i2, user, jSONObject, resourceProvider, l75Var, (byte) 7);
                                            if (D.P()) {
                                                rtVar.run();
                                                return;
                                            }
                                            o75.a.add(rtVar);
                                            D.D0(rtVar);
                                            hl.e3(new uf4(rtVar, zArr, l75Var, (byte) 20), 10000L);
                                            return;
                                        }
                                        f5dVar.b(3, null, j);
                                        return;
                                    }
                                    f5dVar.b(5, null, j);
                                    return;
                                }
                            }
                            user = null;
                            e S2 = LaunchActivity.S();
                            if (g == null) {
                            }
                            f5dVar.b(5, null, j);
                            return;
                        }
                        f5dVar.b(3, null, j);
                        return;
                    }
                    o8f o8fVar = f5dVar.d;
                    if (o8fVar != null) {
                        o8fVar.getClass();
                        w4d g2 = z4d.g(f5dVar);
                        if (g2 != null && g2.i && (!z || z4d.G(g2))) {
                            TLRPC.TL_widgetQueryTypeData tL_widgetQueryTypeData = new TLRPC.TL_widgetQueryTypeData();
                            tL_widgetQueryTypeData.with_wallet = z;
                            z4d.x(g2, f5dVar, j, tL_widgetQueryTypeData, str.getBytes(StandardCharsets.UTF_8));
                            return;
                        }
                        f5dVar.b(3, null, j);
                        return;
                    }
                    f5dVar.b(3, null, j);
                    return;
                }
                return;
        }
    }

    public hpc(z zVar, int i, long j, JSONObject jSONObject, String str, boolean z) {
        this.e = zVar;
        this.b = i;
        this.c = j;
        this.f = jSONObject;
        this.h = str;
        this.d = z;
    }
}
