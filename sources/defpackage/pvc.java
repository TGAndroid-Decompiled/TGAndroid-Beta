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
public final class pvc implements Runnable {
    public final byte a = 0;
    public final int b;
    public final long c;
    public final boolean d;
    public final Object e;
    public final Object f;
    public final Object h;

    public pvc(Intent intent, TL_phone.PhoneCall phoneCall, Context context, int i, long j, boolean z) {
        this.e = intent;
        this.f = phoneCall;
        this.h = context;
        this.b = i;
        this.c = j;
        this.d = z;
    }

    @Override
    public final void run() {
        tbd tbdVar;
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
                if (!zVar.A && (tbdVar = zVar.R) != null) {
                    if (i == 19) {
                        if (tbdVar.d != null) {
                            kbd g = nbd.g(tbdVar);
                            if (g != null) {
                                long j2 = g.n;
                                if (j2 != 0) {
                                    user = lj7.s1(g.b).X1(Long.valueOf(j2));
                                    e S = LaunchActivity.S();
                                    if (g == null && nbd.G(g) && user != null && user.bot) {
                                        if (S != null && S.getContext() != null) {
                                            byte[] bytes = jSONObject.optString("data").getBytes(StandardCharsets.UTF_8);
                                            Context context = S.getContext();
                                            int i2 = g.b;
                                            yxb resourceProvider = S.getResourceProvider();
                                            jbd jbdVar = new jbd(g, tbdVar, j, bytes);
                                            ArrayList arrayList = tb5.a;
                                            qb5 qb5Var = new qb5(new boolean[]{false}, jbdVar);
                                            c D = c.D(i2);
                                            boolean[] zArr = {false};
                                            pu puVar = new pu(zArr, context, i2, user, jSONObject, resourceProvider, qb5Var, (byte) 7);
                                            if (D.P()) {
                                                puVar.run();
                                                return;
                                            }
                                            tb5.a.add(puVar);
                                            D.E0(puVar);
                                            bm.g3(new oj4(puVar, zArr, qb5Var, (byte) 17), 10000L);
                                            return;
                                        }
                                        tbdVar.b(3, null, j);
                                        return;
                                    }
                                    tbdVar.b(5, null, j);
                                    return;
                                }
                            }
                            user = null;
                            e S2 = LaunchActivity.S();
                            if (g == null) {
                            }
                            tbdVar.b(5, null, j);
                            return;
                        }
                        tbdVar.b(3, null, j);
                        return;
                    }
                    yef yefVar = tbdVar.d;
                    if (yefVar != null) {
                        yefVar.getClass();
                        kbd g2 = nbd.g(tbdVar);
                        if (g2 != null && g2.i && (!z || nbd.G(g2))) {
                            TLRPC.TL_widgetQueryTypeData tL_widgetQueryTypeData = new TLRPC.TL_widgetQueryTypeData();
                            tL_widgetQueryTypeData.with_wallet = z;
                            nbd.x(g2, tbdVar, j, tL_widgetQueryTypeData, str.getBytes(StandardCharsets.UTF_8));
                            return;
                        }
                        tbdVar.b(3, null, j);
                        return;
                    }
                    tbdVar.b(3, null, j);
                    return;
                }
                return;
        }
    }

    public pvc(z zVar, int i, long j, JSONObject jSONObject, String str, boolean z) {
        this.e = zVar;
        this.b = i;
        this.c = j;
        this.f = jSONObject;
        this.h = str;
        this.d = z;
    }
}
