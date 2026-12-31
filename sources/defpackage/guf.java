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
public final class guf implements Runnable {
    public final byte a = 0;
    public final int b;
    public final long c;
    public final boolean d;
    public final Object e;
    public final Object f;
    public final Object h;

    public guf(Intent intent, znc zncVar, Context context, int i, long j, boolean z) {
        this.e = intent;
        this.f = zncVar;
        this.h = context;
        this.b = i;
        this.c = j;
        this.d = z;
    }

    @Override
    public final void run() {
        w9g w9gVar;
        s8d s8dVar;
        switch (this.a) {
            case 0:
                VoIPPreNotificationService.lambda$show$1((Intent) this.e, (znc) this.f, (Context) this.h, this.b, this.c, this.d);
                return;
            default:
                z zVar = (z) this.e;
                int i = this.b;
                long j = this.c;
                JSONObject jSONObject = (JSONObject) this.f;
                String str = (String) this.h;
                boolean z = this.d;
                if (!zVar.A && (w9gVar = zVar.R) != null) {
                    if (i == 19) {
                        if (w9gVar.d != null) {
                            n9g g = q9g.g(w9gVar);
                            if (g != null) {
                                long j2 = g.n;
                                if (j2 != 0) {
                                    s8dVar = gg7.w1(g.b).b2(Long.valueOf(j2));
                                    e T = LaunchActivity.T();
                                    if (g == null && q9g.F(g) && s8dVar != null && s8dVar.bot) {
                                        if (T != null && T.getContext() != null) {
                                            byte[] bytes = jSONObject.optString("data").getBytes(StandardCharsets.UTF_8);
                                            Context context = T.getContext();
                                            int i2 = g.b;
                                            wue resourceProvider = T.getResourceProvider();
                                            m9g m9gVar = new m9g(g, w9gVar, j, bytes);
                                            ArrayList arrayList = oa5.a;
                                            la5 la5Var = new la5(new boolean[]{false}, m9gVar);
                                            c F = c.F(i2);
                                            boolean[] zArr = {false};
                                            cv cvVar = new cv(zArr, context, i2, s8dVar, jSONObject, resourceProvider, la5Var, (byte) 7);
                                            if (F.R()) {
                                                cvVar.run();
                                                return;
                                            }
                                            oa5.a.add(cvVar);
                                            F.H0(cvVar);
                                            pm.i3(new ih4(cvVar, zArr, la5Var, (byte) 20), 10000L);
                                            return;
                                        }
                                        w9gVar.b(3, null, j);
                                        return;
                                    }
                                    w9gVar.b(5, null, j);
                                    return;
                                }
                            }
                            s8dVar = null;
                            e T2 = LaunchActivity.T();
                            if (g == null) {
                            }
                            w9gVar.b(5, null, j);
                            return;
                        }
                        w9gVar.b(3, null, j);
                        return;
                    }
                    rhf rhfVar = w9gVar.d;
                    if (rhfVar != null) {
                        rhfVar.getClass();
                        n9g g2 = q9g.g(w9gVar);
                        if (g2 != null && g2.i && (!z || q9g.F(g2))) {
                            ?? tLObject = new TLObject();
                            tLObject.with_wallet = z;
                            q9g.x(g2, w9gVar, j, tLObject, str.getBytes(StandardCharsets.UTF_8));
                            return;
                        }
                        w9gVar.b(3, null, j);
                        return;
                    }
                    w9gVar.b(3, null, j);
                    return;
                }
                return;
        }
    }

    public guf(z zVar, int i, long j, JSONObject jSONObject, String str, boolean z) {
        this.e = zVar;
        this.b = i;
        this.c = j;
        this.f = jSONObject;
        this.h = str;
        this.d = z;
    }
}
