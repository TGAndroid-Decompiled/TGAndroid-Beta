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
public final class n25 implements RequestDelegate {
    public final byte a = 2;
    public final long b;
    public final Object c;
    public final int d;
    public final Object e;
    public final Object f;
    public final Object g;
    public final Object h;
    public final Object i;

    public n25(hd hdVar, k5 k5Var, ax5 ax5Var, long j, Context context, e eVar, int i, TLRPC.Peer peer) {
        this.e = hdVar;
        this.f = k5Var;
        this.g = ax5Var;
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
                final qs0 qs0Var = (qs0) obj3;
                final vy vyVar = (vy) obj2;
                final TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP = (TLRPC.TL_inputCheckPasswordSRP) obj;
                final long j = this.b;
                final int i = this.d;
                gl.d3(new Runnable() {
                    @Override
                    public final void run() {
                        TLRPC.TL_error tL_error2 = TLRPC.TL_error.this;
                        ConnectionsManager connectionsManager2 = connectionsManager;
                        TwoStepVerificationActivity twoStepVerificationActivity2 = twoStepVerificationActivity;
                        e eVar2 = eVar;
                        long j2 = j;
                        qs0 qs0Var2 = qs0Var;
                        vy vyVar2 = vyVar;
                        int i2 = i;
                        if (tL_error2 != null) {
                            if ("SRP_ID_INVALID".equals(tL_error2.text)) {
                                connectionsManager2.sendRequest(new TL_account.getPassword(), new p25(twoStepVerificationActivity2, eVar2, j2, qs0Var2, vyVar2, i2), 8);
                                return;
                            }
                            w25.a[i2] = false;
                            twoStepVerificationActivity2.r0();
                            if (w25.h(tL_error2, twoStepVerificationActivity2)) {
                                return;
                            }
                            if ("PASSWORD_MISSING".equals(tL_error2.text)) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, twoStepVerificationActivity2.getResourceProvider(), twoStepVerificationActivity2.getParentActivity());
                                String M0 = sc6.M0(2131751254, null);
                                hd hdVar = alertDialog$Builder.a;
                                hdVar.S = M0;
                                hdVar.U = sc6.M0(2131749266, null);
                                alertDialog$Builder.g(sc6.M0(2131752562, null), null);
                                alertDialog$Builder.j(sc6.M0(2131751248, null), new q25(twoStepVerificationActivity2, (byte) 0));
                                twoStepVerificationActivity2.showDialog(hdVar);
                                return;
                            }
                            if (!"PASSWORD_HASH_INVALID".equals(tL_error2.text)) {
                                twoStepVerificationActivity2.finishFragment();
                            }
                            e31.e0(tL_error2);
                            return;
                        }
                        TLRPC.TL_payments_withdrawStarsRevenueToWallet tL_payments_withdrawStarsRevenueToWallet = new TLRPC.TL_payments_withdrawStarsRevenueToWallet();
                        tL_payments_withdrawStarsRevenueToWallet.ton = true;
                        tL_payments_withdrawStarsRevenueToWallet.peer = ce7.s1(i2).j1(pdc.h(i2).e());
                        tL_payments_withdrawStarsRevenueToWallet.tmp_password = ((TL_account.tmpPassword) tLObject).tmp_password;
                        connectionsManager2.sendRequest(tL_payments_withdrawStarsRevenueToWallet, new xr0(i2, qs0Var2, tL_inputCheckPasswordSRP, twoStepVerificationActivity2, vyVar2, eVar2, j2));
                    }
                });
                return;
            case 1:
                gl.d3(new ds0((hd) obj6, tLObject, (k5) obj5, (ax5) obj3, this.b, (Context) obj2, (e) obj4, this.d, (TLRPC.Peer) obj));
                return;
            default:
                Context context = (Context) obj6;
                f63 f63Var = (f63) obj5;
                byte[] bArr = (byte[]) obj4;
                xn1 xn1Var = (xn1) obj3;
                e31 e31Var = (e31) obj2;
                ugc ugcVar = (ugc) obj;
                if (tLObject != null) {
                    if (tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultChooseOption) {
                        gl.d3(new nh3((TLRPC.TL_channels_sponsoredMessageReportResultChooseOption) tLObject, context, f63Var, this.b, bArr, xn1Var, e31Var, ugcVar, (byte) 1));
                        return;
                    } else if (tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultReported) {
                        gl.e3(new od9(xn1Var, e31Var, context, f63Var, (byte) 0), 200L);
                        return;
                    } else if (tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultAdsHidden) {
                        gl.e3(new i59(xn1Var, e31Var, this.d, (byte) 2), 200L);
                        return;
                    } else {
                        return;
                    }
                } else if (tL_error != null && "AD_EXPIRED".equalsIgnoreCase(tL_error.text)) {
                    gl.e3(new od9(xn1Var, e31Var, context, f63Var, (byte) 1), 200L);
                    return;
                } else {
                    return;
                }
        }
    }

    public n25(Context context, f63 f63Var, long j, byte[] bArr, xn1 xn1Var, e31 e31Var, ugc ugcVar, int i) {
        this.e = context;
        this.f = f63Var;
        this.b = j;
        this.c = bArr;
        this.g = xn1Var;
        this.h = e31Var;
        this.i = ugcVar;
        this.d = i;
    }

    public n25(ConnectionsManager connectionsManager, TwoStepVerificationActivity twoStepVerificationActivity, e eVar, long j, qs0 qs0Var, vy vyVar, int i, TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP) {
        this.e = connectionsManager;
        this.f = twoStepVerificationActivity;
        this.c = eVar;
        this.b = j;
        this.g = qs0Var;
        this.h = vyVar;
        this.d = i;
        this.i = tL_inputCheckPasswordSRP;
    }
}
