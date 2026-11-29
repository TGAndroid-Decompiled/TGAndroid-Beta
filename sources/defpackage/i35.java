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
public final class i35 implements RequestDelegate {
    public final byte a = 2;
    public final long b;
    public final Object c;
    public final int d;
    public final Object e;
    public final Object f;
    public final Object g;
    public final Object h;
    public final Object i;

    public i35(ie ieVar, k5 k5Var, vx5 vx5Var, long j, Context context, e eVar, int i, TLRPC.Peer peer) {
        this.e = ieVar;
        this.f = k5Var;
        this.g = vx5Var;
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
                final rt0 rt0Var = (rt0) obj3;
                final vz vzVar = (vz) obj2;
                final TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP = (TLRPC.TL_inputCheckPasswordSRP) obj;
                final long j = this.b;
                final int i = this.d;
                hm.c3(new Runnable() {
                    @Override
                    public final void run() {
                        TLRPC.TL_error tL_error2 = TLRPC.TL_error.this;
                        ConnectionsManager connectionsManager2 = connectionsManager;
                        TwoStepVerificationActivity twoStepVerificationActivity2 = twoStepVerificationActivity;
                        e eVar2 = eVar;
                        long j2 = j;
                        rt0 rt0Var2 = rt0Var;
                        vz vzVar2 = vzVar;
                        int i2 = i;
                        if (tL_error2 != null) {
                            if ("SRP_ID_INVALID".equals(tL_error2.text)) {
                                connectionsManager2.sendRequest(new TL_account.getPassword(), new k35(twoStepVerificationActivity2, eVar2, j2, rt0Var2, vzVar2, i2), 8);
                                return;
                            }
                            r35.a[i2] = false;
                            twoStepVerificationActivity2.t0();
                            if (r35.h(tL_error2, twoStepVerificationActivity2)) {
                                return;
                            }
                            if ("PASSWORD_MISSING".equals(tL_error2.text)) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, twoStepVerificationActivity2.getResourceProvider(), twoStepVerificationActivity2.getParentActivity());
                                String M0 = nd6.M0(2131751230, null);
                                ie ieVar = alertDialog$Builder.a;
                                ieVar.S = M0;
                                ieVar.U = nd6.M0(2131749242, null);
                                alertDialog$Builder.g(nd6.M0(2131752538, null), null);
                                alertDialog$Builder.j(nd6.M0(2131751224, null), new l35(twoStepVerificationActivity2, (byte) 0));
                                twoStepVerificationActivity2.showDialog(ieVar);
                                return;
                            }
                            if (!"PASSWORD_HASH_INVALID".equals(tL_error2.text)) {
                                twoStepVerificationActivity2.finishFragment();
                            }
                            d41.e0(tL_error2);
                            return;
                        }
                        TLRPC.TL_payments_withdrawStarsRevenueToWallet tL_payments_withdrawStarsRevenueToWallet = new TLRPC.TL_payments_withdrawStarsRevenueToWallet();
                        tL_payments_withdrawStarsRevenueToWallet.ton = true;
                        tL_payments_withdrawStarsRevenueToWallet.peer = ye7.t1(i2).k1(aec.h(i2).e());
                        tL_payments_withdrawStarsRevenueToWallet.tmp_password = ((TL_account.tmpPassword) tLObject).tmp_password;
                        connectionsManager2.sendRequest(tL_payments_withdrawStarsRevenueToWallet, new ys0(i2, rt0Var2, tL_inputCheckPasswordSRP, twoStepVerificationActivity2, vzVar2, eVar2, j2));
                    }
                });
                return;
            case 1:
                hm.c3(new et0((ie) obj6, tLObject, (k5) obj5, (vx5) obj3, this.b, (Context) obj2, (e) obj4, this.d, (TLRPC.Peer) obj));
                return;
            default:
                Context context = (Context) obj6;
                e73 e73Var = (e73) obj5;
                byte[] bArr = (byte[]) obj4;
                vo1 vo1Var = (vo1) obj3;
                d41 d41Var = (d41) obj2;
                fhc fhcVar = (fhc) obj;
                if (tLObject != null) {
                    if (tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultChooseOption) {
                        hm.c3(new mi3((TLRPC.TL_channels_sponsoredMessageReportResultChooseOption) tLObject, context, e73Var, this.b, bArr, vo1Var, d41Var, fhcVar, (byte) 1));
                        return;
                    } else if (tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultReported) {
                        hm.d3(new zd9(vo1Var, d41Var, context, e73Var, (byte) 0), 200L);
                        return;
                    } else if (tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultAdsHidden) {
                        hm.d3(new p59(vo1Var, d41Var, this.d, (byte) 2), 200L);
                        return;
                    } else {
                        return;
                    }
                } else if (tL_error != null && "AD_EXPIRED".equalsIgnoreCase(tL_error.text)) {
                    hm.d3(new zd9(vo1Var, d41Var, context, e73Var, (byte) 1), 200L);
                    return;
                } else {
                    return;
                }
        }
    }

    public i35(Context context, e73 e73Var, long j, byte[] bArr, vo1 vo1Var, d41 d41Var, fhc fhcVar, int i) {
        this.e = context;
        this.f = e73Var;
        this.b = j;
        this.c = bArr;
        this.g = vo1Var;
        this.h = d41Var;
        this.i = fhcVar;
        this.d = i;
    }

    public i35(ConnectionsManager connectionsManager, TwoStepVerificationActivity twoStepVerificationActivity, e eVar, long j, rt0 rt0Var, vz vzVar, int i, TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP) {
        this.e = connectionsManager;
        this.f = twoStepVerificationActivity;
        this.c = eVar;
        this.b = j;
        this.g = rt0Var;
        this.h = vzVar;
        this.d = i;
        this.i = tL_inputCheckPasswordSRP;
    }
}
