package defpackage;

import android.content.Context;
import android.content.Intent;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import org.json.JSONObject;
import org.telegram.messenger.voip.VoIPPreNotificationService;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.c;
import org.telegram.utils.twidget.z;
public final class ure implements Runnable {
    public final byte a = 0;
    public final int b;
    public final long c;
    public final boolean d;
    public final Object e;
    public final Object f;
    public final Object h;

    public ure(Intent intent, TL_phone.PhoneCall phoneCall, Context context, int i, long j, boolean z) {
        this.e = intent;
        this.f = phoneCall;
        this.h = context;
        this.b = i;
        this.c = j;
        this.d = z;
    }

    @Override
    public final void run() {
        b8f b8fVar;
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
                if (!zVar.A && (b8fVar = zVar.R) != null) {
                    if (i == 19) {
                        if (b8fVar.d != null) {
                            r7f g = v7f.g(b8fVar);
                            if (g != null) {
                                long j2 = g.n;
                                if (j2 != 0) {
                                    user = kq7.w1(g.b).b2(Long.valueOf(j2));
                                    e T = LaunchActivity.T();
                                    if (g == null && v7f.F(g) && user != null && user.bot) {
                                        if (T != null && T.getContext() != null) {
                                            byte[] bytes = jSONObject.optString("data").getBytes(StandardCharsets.UTF_8);
                                            Context context = T.getContext();
                                            int i2 = g.b;
                                            krd resourceProvider = T.getResourceProvider();
                                            p7f p7fVar = new p7f(g, b8fVar, j, bytes);
                                            ArrayList arrayList = kh5.a;
                                            hh5 hh5Var = new hh5(new boolean[]{false}, p7fVar);
                                            c F = c.F(i2);
                                            boolean[] zArr = {false};
                                            pv pvVar = new pv(zArr, context, i2, user, jSONObject, resourceProvider, hh5Var, (byte) 7);
                                            if (F.R()) {
                                                pvVar.run();
                                                return;
                                            }
                                            kh5.a.add(pvVar);
                                            F.H0(pvVar);
                                            an.i3(new jn4(pvVar, zArr, hh5Var, (byte) 19), 10000L);
                                            return;
                                        }
                                        b8fVar.b(3, null, j);
                                        return;
                                    }
                                    b8fVar.b(5, null, j);
                                    return;
                                }
                            }
                            user = null;
                            e T2 = LaunchActivity.T();
                            if (g == null) {
                            }
                            b8fVar.b(5, null, j);
                            return;
                        }
                        b8fVar.b(3, null, j);
                        return;
                    }
                    q7f q7fVar = b8fVar.d;
                    if (q7fVar != null) {
                        q7fVar.getClass();
                        r7f g2 = v7f.g(b8fVar);
                        if (g2 != null && g2.i && (!z || v7f.F(g2))) {
                            ?? tLObject = new TLObject();
                            tLObject.with_wallet = z;
                            v7f.x(g2, b8fVar, j, tLObject, str.getBytes(StandardCharsets.UTF_8));
                            return;
                        }
                        b8fVar.b(3, null, j);
                        return;
                    }
                    b8fVar.b(3, null, j);
                    return;
                }
                return;
        }
    }

    public ure(z zVar, int i, long j, JSONObject jSONObject, String str, boolean z) {
        this.e = zVar;
        this.b = i;
        this.c = j;
        this.f = jSONObject;
        this.h = str;
        this.d = z;
    }
}
