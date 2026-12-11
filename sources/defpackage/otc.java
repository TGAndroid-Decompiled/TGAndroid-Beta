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
public final class otc implements Runnable {
    public final byte a = 0;
    public final int b;
    public final long c;
    public final boolean d;
    public final Object e;
    public final Object f;
    public final Object h;

    public otc(Intent intent, TL_phone.PhoneCall phoneCall, Context context, int i, long j, boolean z) {
        this.e = intent;
        this.f = phoneCall;
        this.h = context;
        this.b = i;
        this.c = j;
        this.d = z;
    }

    @Override
    public final void run() {
        q9d q9dVar;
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
                if (!zVar.A && (q9dVar = zVar.R) != null) {
                    if (i == 19) {
                        if (q9dVar.d != null) {
                            g9d g = j9d.g(q9dVar);
                            if (g != null) {
                                long j2 = g.n;
                                if (j2 != 0) {
                                    user = li7.s1(g.b).X1(Long.valueOf(j2));
                                    e S = LaunchActivity.S();
                                    if (g == null && j9d.G(g) && user != null && user.bot) {
                                        if (S != null && S.getContext() != null) {
                                            byte[] bytes = jSONObject.optString("data").getBytes(StandardCharsets.UTF_8);
                                            Context context = S.getContext();
                                            int i2 = g.b;
                                            ewb resourceProvider = S.getResourceProvider();
                                            f9d f9dVar = new f9d(g, q9dVar, j, bytes);
                                            ArrayList arrayList = za5.a;
                                            wa5 wa5Var = new wa5(new boolean[]{false}, f9dVar);
                                            c D = c.D(i2);
                                            boolean[] zArr = {false};
                                            ou ouVar = new ou(zArr, context, i2, user, jSONObject, resourceProvider, wa5Var, (byte) 7);
                                            if (D.P()) {
                                                ouVar.run();
                                                return;
                                            }
                                            za5.a.add(ouVar);
                                            D.D0(ouVar);
                                            am.g3(new qi4(ouVar, zArr, wa5Var, (byte) 17), 10000L);
                                            return;
                                        }
                                        q9dVar.b(3, null, j);
                                        return;
                                    }
                                    q9dVar.b(5, null, j);
                                    return;
                                }
                            }
                            user = null;
                            e S2 = LaunchActivity.S();
                            if (g == null) {
                            }
                            q9dVar.b(5, null, j);
                            return;
                        }
                        q9dVar.b(3, null, j);
                        return;
                    }
                    wcf wcfVar = q9dVar.d;
                    if (wcfVar != null) {
                        wcfVar.getClass();
                        g9d g2 = j9d.g(q9dVar);
                        if (g2 != null && g2.i && (!z || j9d.G(g2))) {
                            TLRPC.TL_widgetQueryTypeData tL_widgetQueryTypeData = new TLRPC.TL_widgetQueryTypeData();
                            tL_widgetQueryTypeData.with_wallet = z;
                            j9d.x(g2, q9dVar, j, tL_widgetQueryTypeData, str.getBytes(StandardCharsets.UTF_8));
                            return;
                        }
                        q9dVar.b(3, null, j);
                        return;
                    }
                    q9dVar.b(3, null, j);
                    return;
                }
                return;
        }
    }

    public otc(z zVar, int i, long j, JSONObject jSONObject, String str, boolean z) {
        this.e = zVar;
        this.b = i;
        this.c = j;
        this.f = jSONObject;
        this.h = str;
        this.d = z;
    }
}
