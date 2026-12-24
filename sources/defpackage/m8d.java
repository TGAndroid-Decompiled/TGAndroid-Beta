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
public final class m8d implements Runnable {
    public final byte a = 0;
    public final int b;
    public final long c;
    public final boolean d;
    public final Object e;
    public final Object f;
    public final Object h;

    public m8d(Intent intent, TL_phone.PhoneCall phoneCall, Context context, int i, long j, boolean z) {
        this.e = intent;
        this.f = phoneCall;
        this.h = context;
        this.b = i;
        this.c = j;
        this.d = z;
    }

    @Override
    public final void run() {
        wod wodVar;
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
                if (!zVar.A && (wodVar = zVar.R) != null) {
                    if (i == 19) {
                        if (wodVar.d != null) {
                            lod g = ood.g(wodVar);
                            if (g != null) {
                                long j2 = g.n;
                                if (j2 != 0) {
                                    user = pq7.v1(g.b).a2(Long.valueOf(j2));
                                    e T = LaunchActivity.T();
                                    if (g == null && ood.F(g) && user != null && user.bot) {
                                        if (T != null && T.getContext() != null) {
                                            byte[] bytes = jSONObject.optString("data").getBytes(StandardCharsets.UTF_8);
                                            Context context = T.getContext();
                                            int i2 = g.b;
                                            h8c resourceProvider = T.getResourceProvider();
                                            jod jodVar = new jod(g, wodVar, j, bytes);
                                            ArrayList arrayList = th5.a;
                                            qh5 qh5Var = new qh5(new boolean[]{false}, jodVar);
                                            c F = c.F(i2);
                                            boolean[] zArr = {false};
                                            rv rvVar = new rv(zArr, context, i2, user, jSONObject, resourceProvider, qh5Var, (byte) 7);
                                            if (F.R()) {
                                                rvVar.run();
                                                return;
                                            }
                                            th5.a.add(rvVar);
                                            F.H0(rvVar);
                                            cn.h3(new qn4(rvVar, zArr, qh5Var, (byte) 19), 10000L);
                                            return;
                                        }
                                        wodVar.b(3, null, j);
                                        return;
                                    }
                                    wodVar.b(5, null, j);
                                    return;
                                }
                            }
                            user = null;
                            e T2 = LaunchActivity.T();
                            if (g == null) {
                            }
                            wodVar.b(5, null, j);
                            return;
                        }
                        wodVar.b(3, null, j);
                        return;
                    }
                    kod kodVar = wodVar.d;
                    if (kodVar != null) {
                        kodVar.getClass();
                        lod g2 = ood.g(wodVar);
                        if (g2 != null && g2.i && (!z || ood.F(g2))) {
                            TLRPC.TL_widgetQueryTypeData tL_widgetQueryTypeData = new TLRPC.TL_widgetQueryTypeData();
                            tL_widgetQueryTypeData.with_wallet = z;
                            ood.x(g2, wodVar, j, tL_widgetQueryTypeData, str.getBytes(StandardCharsets.UTF_8));
                            return;
                        }
                        wodVar.b(3, null, j);
                        return;
                    }
                    wodVar.b(3, null, j);
                    return;
                }
                return;
        }
    }

    public m8d(z zVar, int i, long j, JSONObject jSONObject, String str, boolean z) {
        this.e = zVar;
        this.b = i;
        this.c = j;
        this.f = jSONObject;
        this.h = str;
        this.d = z;
    }
}
