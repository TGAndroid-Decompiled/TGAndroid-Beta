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
public final class rvc implements Runnable {
    public final byte a = 0;
    public final int b;
    public final long c;
    public final boolean d;
    public final Object e;
    public final Object f;
    public final Object h;

    public rvc(Intent intent, TL_phone.PhoneCall phoneCall, Context context, int i, long j, boolean z) {
        this.e = intent;
        this.f = phoneCall;
        this.h = context;
        this.b = i;
        this.c = j;
        this.d = z;
    }

    @Override
    public final void run() {
        vbd vbdVar;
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
                if (!zVar.A && (vbdVar = zVar.R) != null) {
                    if (i == 19) {
                        if (vbdVar.d != null) {
                            mbd g = pbd.g(vbdVar);
                            if (g != null) {
                                long j2 = g.n;
                                if (j2 != 0) {
                                    user = mj7.s1(g.b).X1(Long.valueOf(j2));
                                    e S = LaunchActivity.S();
                                    if (g == null && pbd.G(g) && user != null && user.bot) {
                                        if (S != null && S.getContext() != null) {
                                            byte[] bytes = jSONObject.optString("data").getBytes(StandardCharsets.UTF_8);
                                            Context context = S.getContext();
                                            int i2 = g.b;
                                            ayb resourceProvider = S.getResourceProvider();
                                            lbd lbdVar = new lbd(g, vbdVar, j, bytes);
                                            ArrayList arrayList = ub5.a;
                                            rb5 rb5Var = new rb5(new boolean[]{false}, lbdVar);
                                            c D = c.D(i2);
                                            boolean[] zArr = {false};
                                            pu puVar = new pu(zArr, context, i2, user, jSONObject, resourceProvider, rb5Var, (byte) 7);
                                            if (D.P()) {
                                                puVar.run();
                                                return;
                                            }
                                            ub5.a.add(puVar);
                                            D.E0(puVar);
                                            bm.g3(new pj4(puVar, zArr, rb5Var, (byte) 17), 10000L);
                                            return;
                                        }
                                        vbdVar.b(3, null, j);
                                        return;
                                    }
                                    vbdVar.b(5, null, j);
                                    return;
                                }
                            }
                            user = null;
                            e S2 = LaunchActivity.S();
                            if (g == null) {
                            }
                            vbdVar.b(5, null, j);
                            return;
                        }
                        vbdVar.b(3, null, j);
                        return;
                    }
                    aff affVar = vbdVar.d;
                    if (affVar != null) {
                        affVar.getClass();
                        mbd g2 = pbd.g(vbdVar);
                        if (g2 != null && g2.i && (!z || pbd.G(g2))) {
                            TLRPC.TL_widgetQueryTypeData tL_widgetQueryTypeData = new TLRPC.TL_widgetQueryTypeData();
                            tL_widgetQueryTypeData.with_wallet = z;
                            pbd.x(g2, vbdVar, j, tL_widgetQueryTypeData, str.getBytes(StandardCharsets.UTF_8));
                            return;
                        }
                        vbdVar.b(3, null, j);
                        return;
                    }
                    vbdVar.b(3, null, j);
                    return;
                }
                return;
        }
    }

    public rvc(z zVar, int i, long j, JSONObject jSONObject, String str, boolean z) {
        this.e = zVar;
        this.b = i;
        this.c = j;
        this.f = jSONObject;
        this.h = str;
        this.d = z;
    }
}
