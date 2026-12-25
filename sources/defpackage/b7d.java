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
public final class b7d implements Runnable {
    public final byte a = 0;
    public final int b;
    public final long c;
    public final boolean d;
    public final Object e;
    public final Object f;
    public final Object h;

    public b7d(Intent intent, TL_phone.PhoneCall phoneCall, Context context, int i, long j, boolean z) {
        this.e = intent;
        this.f = phoneCall;
        this.h = context;
        this.b = i;
        this.c = j;
        this.d = z;
    }

    @Override
    public final void run() {
        mnd mndVar;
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
                if (!zVar.A && (mndVar = zVar.R) != null) {
                    if (i == 19) {
                        if (mndVar.d != null) {
                            dnd g = gnd.g(mndVar);
                            if (g != null) {
                                long j2 = g.n;
                                if (j2 != 0) {
                                    user = cq7.w1(g.b).b2(Long.valueOf(j2));
                                    e T = LaunchActivity.T();
                                    if (g == null && gnd.F(g) && user != null && user.bot) {
                                        if (T != null && T.getContext() != null) {
                                            byte[] bytes = jSONObject.optString("data").getBytes(StandardCharsets.UTF_8);
                                            Context context = T.getContext();
                                            int i2 = g.b;
                                            z6c resourceProvider = T.getResourceProvider();
                                            bnd bndVar = new bnd(g, mndVar, j, bytes);
                                            ArrayList arrayList = ph5.a;
                                            mh5 mh5Var = new mh5(new boolean[]{false}, bndVar);
                                            c F = c.F(i2);
                                            boolean[] zArr = {false};
                                            rv rvVar = new rv(zArr, context, i2, user, jSONObject, resourceProvider, mh5Var, (byte) 7);
                                            if (F.R()) {
                                                rvVar.run();
                                                return;
                                            }
                                            ph5.a.add(rvVar);
                                            F.H0(rvVar);
                                            cn.h3(new on4(rvVar, zArr, mh5Var, (byte) 19), 10000L);
                                            return;
                                        }
                                        mndVar.b(3, null, j);
                                        return;
                                    }
                                    mndVar.b(5, null, j);
                                    return;
                                }
                            }
                            user = null;
                            e T2 = LaunchActivity.T();
                            if (g == null) {
                            }
                            mndVar.b(5, null, j);
                            return;
                        }
                        mndVar.b(3, null, j);
                        return;
                    }
                    cnd cndVar = mndVar.d;
                    if (cndVar != null) {
                        cndVar.getClass();
                        dnd g2 = gnd.g(mndVar);
                        if (g2 != null && g2.i && (!z || gnd.F(g2))) {
                            TLRPC.TL_widgetQueryTypeData tL_widgetQueryTypeData = new TLRPC.TL_widgetQueryTypeData();
                            tL_widgetQueryTypeData.with_wallet = z;
                            gnd.x(g2, mndVar, j, tL_widgetQueryTypeData, str.getBytes(StandardCharsets.UTF_8));
                            return;
                        }
                        mndVar.b(3, null, j);
                        return;
                    }
                    mndVar.b(3, null, j);
                    return;
                }
                return;
        }
    }

    public b7d(z zVar, int i, long j, JSONObject jSONObject, String str, boolean z) {
        this.e = zVar;
        this.b = i;
        this.c = j;
        this.f = jSONObject;
        this.h = str;
        this.d = z;
    }
}
