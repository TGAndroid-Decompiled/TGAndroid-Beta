package defpackage;

import android.content.Context;
import android.content.Intent;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import org.json.JSONObject;
import org.telegram.messenger.voip.VoIPPreNotificationService;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.c;
import org.telegram.utils.twidget.z;
public final class hif implements Runnable {
    public final byte a = 0;
    public final int b;
    public final long c;
    public final boolean d;
    public final Object e;
    public final Object f;
    public final Object h;

    public hif(Intent intent, wic wicVar, Context context, int i, long j, boolean z) {
        this.e = intent;
        this.f = wicVar;
        this.h = context;
        this.b = i;
        this.c = j;
        this.d = z;
    }

    @Override
    public final void run() {
        lyf lyfVar;
        qzc qzcVar;
        switch (this.a) {
            case 0:
                VoIPPreNotificationService.lambda$show$1((Intent) this.e, (wic) this.f, (Context) this.h, this.b, this.c, this.d);
                return;
            default:
                z zVar = (z) this.e;
                int i = this.b;
                long j = this.c;
                JSONObject jSONObject = (JSONObject) this.f;
                String str = (String) this.h;
                boolean z = this.d;
                if (!zVar.A && (lyfVar = zVar.R) != null) {
                    if (i == 19) {
                        if (lyfVar.d != null) {
                            cyf g = fyf.g(lyfVar);
                            if (g != null) {
                                long j2 = g.n;
                                if (j2 != 0) {
                                    qzcVar = gj7.w1(g.b).b2(Long.valueOf(j2));
                                    e T = LaunchActivity.T();
                                    if (g == null && fyf.F(g) && qzcVar != null && qzcVar.bot) {
                                        if (T != null && T.getContext() != null) {
                                            byte[] bytes = jSONObject.optString("data").getBytes(StandardCharsets.UTF_8);
                                            Context context = T.getContext();
                                            int i2 = g.b;
                                            wie resourceProvider = T.getResourceProvider();
                                            ayf ayfVar = new ayf(g, lyfVar, j, bytes);
                                            ArrayList arrayList = gd5.a;
                                            dd5 dd5Var = new dd5(new boolean[]{false}, ayfVar);
                                            c F = c.F(i2);
                                            boolean[] zArr = {false};
                                            bv bvVar = new bv(zArr, context, i2, qzcVar, jSONObject, resourceProvider, dd5Var, (byte) 7);
                                            if (F.R()) {
                                                bvVar.run();
                                                return;
                                            }
                                            gd5.a.add(bvVar);
                                            F.H0(bvVar);
                                            nm.i3(new rj4(bvVar, zArr, dd5Var, (byte) 19), 10000L);
                                            return;
                                        }
                                        lyfVar.b(3, null, j);
                                        return;
                                    }
                                    lyfVar.b(5, null, j);
                                    return;
                                }
                            }
                            qzcVar = null;
                            e T2 = LaunchActivity.T();
                            if (g == null) {
                            }
                            lyfVar.b(5, null, j);
                            return;
                        }
                        lyfVar.b(3, null, j);
                        return;
                    }
                    byf byfVar = lyfVar.d;
                    if (byfVar != null) {
                        byfVar.getClass();
                        cyf g2 = fyf.g(lyfVar);
                        if (g2 != null && g2.i && (!z || fyf.F(g2))) {
                            ?? tLObject = new TLObject();
                            tLObject.with_wallet = z;
                            fyf.x(g2, lyfVar, j, tLObject, str.getBytes(StandardCharsets.UTF_8));
                            return;
                        }
                        lyfVar.b(3, null, j);
                        return;
                    }
                    lyfVar.b(3, null, j);
                    return;
                }
                return;
        }
    }

    public hif(z zVar, int i, long j, JSONObject jSONObject, String str, boolean z) {
        this.e = zVar;
        this.b = i;
        this.c = j;
        this.f = jSONObject;
        this.h = str;
        this.d = z;
    }
}
