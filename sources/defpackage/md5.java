package defpackage;

import android.content.Context;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tlgen.TLMethod_account_getPassword;
import org.telegram.tlgen.TLMethod_payments_withdrawStarsRevenueToWallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.TwoStepVerificationActivity;
public final class md5 implements RequestDelegate {
    public final byte a = 3;
    public final long b;
    public final Object c;
    public final int d;
    public final Object e;
    public final Object f;
    public final Object g;
    public final Object h;
    public final Object i;

    public md5(ef efVar, k5 k5Var, b96 b96Var, long j, Context context, e eVar, int i, TLRPC.Peer peer) {
        this.e = efVar;
        this.f = k5Var;
        this.g = b96Var;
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
                final nv0 nv0Var = (nv0) obj3;
                final m10 m10Var = (m10) obj2;
                final TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP = (TLRPC.TL_inputCheckPasswordSRP) obj;
                final long j = this.b;
                final int i = this.d;
                cn.g3(new Runnable() {
                    @Override
                    public final void run() {
                        TLRPC.TL_error tL_error2 = TLRPC.TL_error.this;
                        ConnectionsManager connectionsManager2 = connectionsManager;
                        TwoStepVerificationActivity twoStepVerificationActivity2 = twoStepVerificationActivity;
                        e eVar2 = eVar;
                        long j2 = j;
                        nv0 nv0Var2 = nv0Var;
                        m10 m10Var2 = m10Var;
                        int i2 = i;
                        if (tL_error2 != null) {
                            if ("SRP_ID_INVALID".equals(tL_error2.text)) {
                                connectionsManager2.sendRequest(new TLMethod_account_getPassword(), new od5(twoStepVerificationActivity2, eVar2, j2, nv0Var2, m10Var2, i2), 8);
                                return;
                            }
                            ud5.a[i2] = false;
                            twoStepVerificationActivity2.B0();
                            if (ud5.h(tL_error2, twoStepVerificationActivity2)) {
                                return;
                            }
                            if ("PASSWORD_MISSING".equals(tL_error2.text)) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, twoStepVerificationActivity2.getResourceProvider(), twoStepVerificationActivity2.getParentActivity());
                                String M0 = xo6.M0(2131751220, null);
                                ef efVar = alertDialog$Builder.a;
                                efVar.V = M0;
                                efVar.X = xo6.M0(2131749159, null);
                                alertDialog$Builder.g(xo6.M0(2131752532, null), null);
                                alertDialog$Builder.j(xo6.M0(2131751214, null), new pd5(twoStepVerificationActivity2, (byte) 0));
                                twoStepVerificationActivity2.showDialog(efVar);
                                return;
                            }
                            if (!"PASSWORD_HASH_INVALID".equals(tL_error2.text)) {
                                twoStepVerificationActivity2.finishFragment();
                            }
                            d61.e0(tL_error2);
                            return;
                        }
                        TLMethod_payments_withdrawStarsRevenueToWallet tLMethod_payments_withdrawStarsRevenueToWallet = new TLMethod_payments_withdrawStarsRevenueToWallet();
                        tLMethod_payments_withdrawStarsRevenueToWallet.ton = true;
                        tLMethod_payments_withdrawStarsRevenueToWallet.peer = pq7.v1(i2).m1(hwc.h(i2).e());
                        tLMethod_payments_withdrawStarsRevenueToWallet.tmp_password = ((TL_account.tmpPassword) tLObject).tmp_password;
                        connectionsManager2.sendRequest(tLMethod_payments_withdrawStarsRevenueToWallet, new uu0(i2, nv0Var2, tL_inputCheckPasswordSRP, twoStepVerificationActivity2, m10Var2, eVar2, j2));
                    }
                });
                return;
            case 1:
                cn.g3(new av0((ef) obj6, tLObject, (k5) obj5, (b96) obj3, this.b, (Context) obj2, (e) obj4, this.d, (TLRPC.Peer) obj));
                return;
            case 2:
                cn.g3(new av0((kyc) obj6, tLObject, this.d, (Context) obj5, (h8c) obj4, (d61) obj3, (Boolean) obj2, this.b, (q98) obj));
                return;
            default:
                Context context = (Context) obj6;
                h8c h8cVar = (h8c) obj5;
                byte[] bArr = (byte[]) obj4;
                Runnable runnable = (Runnable) obj3;
                d61 d61Var = (d61) obj2;
                Runnable runnable2 = (Runnable) obj;
                if (tLObject != null) {
                    if (tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultChooseOption) {
                        cn.g3(new pn3((TLRPC.TL_channels_sponsoredMessageReportResultChooseOption) tLObject, context, h8cVar, this.b, bArr, runnable, d61Var, runnable2, (byte) 1));
                        return;
                    } else if (tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultReported) {
                        cn.h3(new ys9(runnable, d61Var, context, h8cVar, (byte) 0), 200L);
                        return;
                    } else if (tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultAdsHidden) {
                        cn.h3(new s89(runnable, d61Var, this.d, (byte) 5), 200L);
                        return;
                    } else {
                        return;
                    }
                } else if (tL_error != null && "AD_EXPIRED".equalsIgnoreCase(tL_error.text)) {
                    cn.h3(new ys9(runnable, d61Var, context, h8cVar, (byte) 1), 200L);
                    return;
                } else {
                    return;
                }
        }
    }

    public md5(kyc kycVar, int i, Context context, h8c h8cVar, d61 d61Var, Boolean bool, long j, q98 q98Var) {
        this.e = kycVar;
        this.d = i;
        this.f = context;
        this.c = h8cVar;
        this.g = d61Var;
        this.h = bool;
        this.b = j;
        this.i = q98Var;
    }

    public md5(Context context, h8c h8cVar, long j, byte[] bArr, Runnable runnable, d61 d61Var, Runnable runnable2, int i) {
        this.e = context;
        this.f = h8cVar;
        this.b = j;
        this.c = bArr;
        this.g = runnable;
        this.h = d61Var;
        this.i = runnable2;
        this.d = i;
    }

    public md5(ConnectionsManager connectionsManager, TwoStepVerificationActivity twoStepVerificationActivity, e eVar, long j, nv0 nv0Var, m10 m10Var, int i, TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP) {
        this.e = connectionsManager;
        this.f = twoStepVerificationActivity;
        this.c = eVar;
        this.b = j;
        this.g = nv0Var;
        this.h = m10Var;
        this.d = i;
        this.i = tL_inputCheckPasswordSRP;
    }
}
