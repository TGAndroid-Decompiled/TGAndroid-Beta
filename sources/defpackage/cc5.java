package defpackage;

import android.content.Context;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.TwoStepVerificationActivity;
public final class cc5 implements RequestDelegate {
    public final byte a = 3;
    public final long b;
    public final Object c;
    public final int d;
    public final Object e;
    public final Object f;
    public final Object g;
    public final Object h;
    public final Object i;

    public cc5(ee eeVar, k5 k5Var, t76 t76Var, long j, Context context, e eVar, int i, TLRPC.Peer peer) {
        this.e = eeVar;
        this.f = k5Var;
        this.g = t76Var;
        this.b = j;
        this.h = context;
        this.c = eVar;
        this.d = i;
        this.i = peer;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.i;
        Object obj2 = this.h;
        Object obj3 = this.g;
        Object obj4 = this.c;
        Object obj5 = this.f;
        Object obj6 = this.e;
        switch (b) {
            case 0:
                final ConnectionsManager connectionsManager = (ConnectionsManager) obj6;
                final TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) obj5;
                final e eVar = (e) obj4;
                final nu0 nu0Var = (nu0) obj3;
                final m00 m00Var = (m00) obj2;
                final TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP = (TLRPC.TL_inputCheckPasswordSRP) obj;
                final long j = this.b;
                final int i = this.d;
                cm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        TLRPC.TL_error tL_error2 = TLRPC.TL_error.this;
                        ConnectionsManager connectionsManager2 = connectionsManager;
                        TwoStepVerificationActivity twoStepVerificationActivity2 = twoStepVerificationActivity;
                        e eVar2 = eVar;
                        long j2 = j;
                        nu0 nu0Var2 = nu0Var;
                        m00 m00Var2 = m00Var;
                        int i2 = i;
                        if (tL_error2 != null) {
                            if ("SRP_ID_INVALID".equals(tL_error2.text)) {
                                connectionsManager2.sendRequest(new TL_account.getPassword(), new ec5(twoStepVerificationActivity2, eVar2, j2, nu0Var2, m00Var2, i2), 8);
                                return;
                            }
                            lc5.a[i2] = false;
                            twoStepVerificationActivity2.B0();
                            if (lc5.h(tL_error2, twoStepVerificationActivity2)) {
                                return;
                            }
                            if ("PASSWORD_MISSING".equals(tL_error2.text)) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, twoStepVerificationActivity2.getResourceProvider(), twoStepVerificationActivity2.getParentActivity());
                                String M0 = on6.M0(2131751256, null);
                                ee eeVar = alertDialog$Builder.a;
                                eeVar.V = M0;
                                eeVar.X = on6.M0(2131749205, null);
                                alertDialog$Builder.g(on6.M0(2131752564, null), null);
                                alertDialog$Builder.j(on6.M0(2131751250, null), new fc5(twoStepVerificationActivity2, (byte) 0));
                                twoStepVerificationActivity2.showDialog(eeVar);
                                return;
                            }
                            if (!"PASSWORD_HASH_INVALID".equals(tL_error2.text)) {
                                twoStepVerificationActivity2.finishFragment();
                            }
                            d51.e0(tL_error2);
                            return;
                        }
                        TLRPC.TL_payments_withdrawStarsRevenueToWallet tL_payments_withdrawStarsRevenueToWallet = new TLRPC.TL_payments_withdrawStarsRevenueToWallet();
                        tL_payments_withdrawStarsRevenueToWallet.ton = true;
                        tL_payments_withdrawStarsRevenueToWallet.peer = ep7.s1(i2).j1(ztc.h(i2).e());
                        tL_payments_withdrawStarsRevenueToWallet.tmp_password = ((TL_account.tmpPassword) tLObject).tmp_password;
                        connectionsManager2.sendRequest(tL_payments_withdrawStarsRevenueToWallet, new ut0(i2, nu0Var2, tL_inputCheckPasswordSRP, twoStepVerificationActivity2, m00Var2, eVar2, j2));
                    }
                });
                return;
            case 1:
                cm.f3(new au0((ee) obj6, tLObject, (k5) obj5, (t76) obj3, this.b, (Context) obj2, (e) obj4, this.d, (TLRPC.Peer) obj));
                return;
            case 2:
                cm.f3(new au0((yvc) obj6, tLObject, this.d, (Context) obj5, (f6c) obj4, (d51) obj3, (Boolean) obj2, this.b, (a88) obj));
                return;
            default:
                Context context = (Context) obj6;
                f6c f6cVar = (f6c) obj5;
                byte[] bArr = (byte[]) obj4;
                Runnable runnable = (Runnable) obj3;
                d51 d51Var = (d51) obj2;
                Runnable runnable2 = (Runnable) obj;
                if (tLObject != null) {
                    if (tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultChooseOption) {
                        cm.f3(new nm3((TLRPC.TL_channels_sponsoredMessageReportResultChooseOption) tLObject, context, f6cVar, this.b, bArr, runnable, d51Var, runnable2, (byte) 1));
                        return;
                    } else if (tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultReported) {
                        cm.g3(new gr9(runnable, d51Var, context, f6cVar, (byte) 0), 200L);
                        return;
                    } else if (tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultAdsHidden) {
                        cm.g3(new e59(runnable, d51Var, this.d, (byte) 6), 200L);
                        return;
                    } else {
                        return;
                    }
                } else if (tL_error != null && "AD_EXPIRED".equalsIgnoreCase(tL_error.text)) {
                    cm.g3(new gr9(runnable, d51Var, context, f6cVar, (byte) 1), 200L);
                    return;
                } else {
                    return;
                }
        }
    }

    public cc5(yvc yvcVar, int i, Context context, f6c f6cVar, d51 d51Var, Boolean bool, long j, a88 a88Var) {
        this.e = yvcVar;
        this.d = i;
        this.f = context;
        this.c = f6cVar;
        this.g = d51Var;
        this.h = bool;
        this.b = j;
        this.i = a88Var;
    }

    public cc5(Context context, f6c f6cVar, long j, byte[] bArr, Runnable runnable, d51 d51Var, Runnable runnable2, int i) {
        this.e = context;
        this.f = f6cVar;
        this.b = j;
        this.c = bArr;
        this.g = runnable;
        this.h = d51Var;
        this.i = runnable2;
        this.d = i;
    }

    public cc5(ConnectionsManager connectionsManager, TwoStepVerificationActivity twoStepVerificationActivity, e eVar, long j, nu0 nu0Var, m00 m00Var, int i, TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP) {
        this.e = connectionsManager;
        this.f = twoStepVerificationActivity;
        this.c = eVar;
        this.b = j;
        this.g = nu0Var;
        this.h = m00Var;
        this.d = i;
        this.i = tL_inputCheckPasswordSRP;
    }
}
