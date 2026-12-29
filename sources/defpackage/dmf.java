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
public final class dmf implements Runnable {
    public final byte a = 0;
    public final int b;
    public final long c;
    public final boolean d;
    public final Object e;
    public final Object f;
    public final Object h;

    public dmf(Intent intent, olc olcVar, Context context, int i, long j, boolean z) {
        this.e = intent;
        this.f = olcVar;
        this.h = context;
        this.b = i;
        this.c = j;
        this.d = z;
    }

    @Override
    public final void run() {
        f2g f2gVar;
        k2d k2dVar;
        switch (this.a) {
            case 0:
                VoIPPreNotificationService.lambda$show$1((Intent) this.e, (olc) this.f, (Context) this.h, this.b, this.c, this.d);
                return;
            default:
                z zVar = (z) this.e;
                int i = this.b;
                long j = this.c;
                JSONObject jSONObject = (JSONObject) this.f;
                String str = (String) this.h;
                boolean z = this.d;
                if (!zVar.A && (f2gVar = zVar.R) != null) {
                    if (i == 19) {
                        if (f2gVar.d != null) {
                            w1g g = z1g.g(f2gVar);
                            if (g != null) {
                                long j2 = g.n;
                                if (j2 != 0) {
                                    k2dVar = mk7.w1(g.b).b2(Long.valueOf(j2));
                                    e T = LaunchActivity.T();
                                    if (g == null && z1g.F(g) && k2dVar != null && k2dVar.bot) {
                                        if (T != null && T.getContext() != null) {
                                            byte[] bytes = jSONObject.optString("data").getBytes(StandardCharsets.UTF_8);
                                            Context context = T.getContext();
                                            int i2 = g.b;
                                            ule resourceProvider = T.getResourceProvider();
                                            u1g u1gVar = new u1g(g, f2gVar, j, bytes);
                                            ArrayList arrayList = id5.a;
                                            fd5 fd5Var = new fd5(new boolean[]{false}, u1gVar);
                                            c F = c.F(i2);
                                            boolean[] zArr = {false};
                                            bv bvVar = new bv(zArr, context, i2, k2dVar, jSONObject, resourceProvider, fd5Var, (byte) 7);
                                            if (F.R()) {
                                                bvVar.run();
                                                return;
                                            }
                                            id5.a.add(bvVar);
                                            F.H0(bvVar);
                                            nm.i3(new oj4(bvVar, zArr, fd5Var, (byte) 20), 10000L);
                                            return;
                                        }
                                        f2gVar.b(3, null, j);
                                        return;
                                    }
                                    f2gVar.b(5, null, j);
                                    return;
                                }
                            }
                            k2dVar = null;
                            e T2 = LaunchActivity.T();
                            if (g == null) {
                            }
                            f2gVar.b(5, null, j);
                            return;
                        }
                        f2gVar.b(3, null, j);
                        return;
                    }
                    v1g v1gVar = f2gVar.d;
                    if (v1gVar != null) {
                        v1gVar.getClass();
                        w1g g2 = z1g.g(f2gVar);
                        if (g2 != null && g2.i && (!z || z1g.F(g2))) {
                            ?? tLObject = new TLObject();
                            tLObject.with_wallet = z;
                            z1g.x(g2, f2gVar, j, tLObject, str.getBytes(StandardCharsets.UTF_8));
                            return;
                        }
                        f2gVar.b(3, null, j);
                        return;
                    }
                    f2gVar.b(3, null, j);
                    return;
                }
                return;
        }
    }

    public dmf(z zVar, int i, long j, JSONObject jSONObject, String str, boolean z) {
        this.e = zVar;
        this.b = i;
        this.c = j;
        this.f = jSONObject;
        this.h = str;
        this.d = z;
    }
}
