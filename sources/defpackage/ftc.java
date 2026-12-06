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
public final class ftc implements Runnable {
    public final byte a = 0;
    public final int b;
    public final long c;
    public final boolean d;
    public final Object e;
    public final Object f;
    public final Object h;

    public ftc(Intent intent, TL_phone.PhoneCall phoneCall, Context context, int i, long j, boolean z) {
        this.e = intent;
        this.f = phoneCall;
        this.h = context;
        this.b = i;
        this.c = j;
        this.d = z;
    }

    @Override
    public final void run() {
        f9d f9dVar;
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
                if (!zVar.A && (f9dVar = zVar.R) != null) {
                    if (i == 19) {
                        if (f9dVar.d != null) {
                            w8d g = z8d.g(f9dVar);
                            if (g != null) {
                                long j2 = g.n;
                                if (j2 != 0) {
                                    user = qh7.s1(g.b).X1(Long.valueOf(j2));
                                    e S = LaunchActivity.S();
                                    if (g == null && z8d.G(g) && user != null && user.bot) {
                                        if (S != null && S.getContext() != null) {
                                            byte[] bytes = jSONObject.optString("data").getBytes(StandardCharsets.UTF_8);
                                            Context context = S.getContext();
                                            int i2 = g.b;
                                            nvb resourceProvider = S.getResourceProvider();
                                            v8d v8dVar = new v8d(g, f9dVar, j, bytes);
                                            ArrayList arrayList = v95.a;
                                            s95 s95Var = new s95(new boolean[]{false}, v8dVar);
                                            c D = c.D(i2);
                                            boolean[] zArr = {false};
                                            ju juVar = new ju(zArr, context, i2, user, jSONObject, resourceProvider, s95Var, (byte) 7);
                                            if (D.P()) {
                                                juVar.run();
                                                return;
                                            }
                                            v95.a.add(juVar);
                                            D.D0(juVar);
                                            ul.f3(new ei4(juVar, zArr, s95Var, (byte) 19), 10000L);
                                            return;
                                        }
                                        f9dVar.b(3, null, j);
                                        return;
                                    }
                                    f9dVar.b(5, null, j);
                                    return;
                                }
                            }
                            user = null;
                            e S2 = LaunchActivity.S();
                            if (g == null) {
                            }
                            f9dVar.b(5, null, j);
                            return;
                        }
                        f9dVar.b(3, null, j);
                        return;
                    }
                    lcf lcfVar = f9dVar.d;
                    if (lcfVar != null) {
                        lcfVar.getClass();
                        w8d g2 = z8d.g(f9dVar);
                        if (g2 != null && g2.i && (!z || z8d.G(g2))) {
                            TLRPC.TL_widgetQueryTypeData tL_widgetQueryTypeData = new TLRPC.TL_widgetQueryTypeData();
                            tL_widgetQueryTypeData.with_wallet = z;
                            z8d.x(g2, f9dVar, j, tL_widgetQueryTypeData, str.getBytes(StandardCharsets.UTF_8));
                            return;
                        }
                        f9dVar.b(3, null, j);
                        return;
                    }
                    f9dVar.b(3, null, j);
                    return;
                }
                return;
        }
    }

    public ftc(z zVar, int i, long j, JSONObject jSONObject, String str, boolean z) {
        this.e = zVar;
        this.b = i;
        this.c = j;
        this.f = jSONObject;
        this.h = str;
        this.d = z;
    }
}
