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
public final class p55 implements RequestDelegate {
    public final byte a = 2;
    public final long b;
    public final Object c;
    public final int d;
    public final Object e;
    public final Object f;
    public final Object g;
    public final Object h;
    public final Object i;

    public p55(wd wdVar, k5 k5Var, l06 l06Var, long j, Context context, e eVar, int i, TLRPC.Peer peer) {
        this.e = wdVar;
        this.f = k5Var;
        this.g = l06Var;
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
                final ut0 ut0Var = (ut0) obj3;
                final a00 a00Var = (a00) obj2;
                final TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP = (TLRPC.TL_inputCheckPasswordSRP) obj;
                final long j = this.b;
                final int i = this.d;
                ul.e3(new Runnable() {
                    @Override
                    public final void run() {
                        TLRPC.TL_error tL_error2 = TLRPC.TL_error.this;
                        ConnectionsManager connectionsManager2 = connectionsManager;
                        TwoStepVerificationActivity twoStepVerificationActivity2 = twoStepVerificationActivity;
                        e eVar2 = eVar;
                        long j2 = j;
                        ut0 ut0Var2 = ut0Var;
                        a00 a00Var2 = a00Var;
                        int i2 = i;
                        if (tL_error2 != null) {
                            if ("SRP_ID_INVALID".equals(tL_error2.text)) {
                                connectionsManager2.sendRequest(new TL_account.getPassword(), new r55(twoStepVerificationActivity2, eVar2, j2, ut0Var2, a00Var2, i2), 8);
                                return;
                            }
                            y55.a[i2] = false;
                            twoStepVerificationActivity2.t0();
                            if (y55.h(tL_error2, twoStepVerificationActivity2)) {
                                return;
                            }
                            if ("PASSWORD_MISSING".equals(tL_error2.text)) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, twoStepVerificationActivity2.getResourceProvider(), twoStepVerificationActivity2.getParentActivity());
                                String M0 = fg6.M0(2131751255, null);
                                wd wdVar = alertDialog$Builder.a;
                                wdVar.S = M0;
                                wdVar.U = fg6.M0(2131749267, null);
                                alertDialog$Builder.g(fg6.M0(2131752563, null), null);
                                alertDialog$Builder.j(fg6.M0(2131751249, null), new s55(twoStepVerificationActivity2, (byte) 0));
                                twoStepVerificationActivity2.showDialog(wdVar);
                                return;
                            }
                            if (!"PASSWORD_HASH_INVALID".equals(tL_error2.text)) {
                                twoStepVerificationActivity2.finishFragment();
                            }
                            h41.e0(tL_error2);
                            return;
                        }
                        TLRPC.TL_payments_withdrawStarsRevenueToWallet tL_payments_withdrawStarsRevenueToWallet = new TLRPC.TL_payments_withdrawStarsRevenueToWallet();
                        tL_payments_withdrawStarsRevenueToWallet.ton = true;
                        tL_payments_withdrawStarsRevenueToWallet.peer = qh7.s1(i2).j1(uic.h(i2).e());
                        tL_payments_withdrawStarsRevenueToWallet.tmp_password = ((TL_account.tmpPassword) tLObject).tmp_password;
                        connectionsManager2.sendRequest(tL_payments_withdrawStarsRevenueToWallet, new bt0(i2, ut0Var2, tL_inputCheckPasswordSRP, twoStepVerificationActivity2, a00Var2, eVar2, j2));
                    }
                });
                return;
            case 1:
                ul.e3(new ht0((wd) obj6, tLObject, (k5) obj5, (l06) obj3, this.b, (Context) obj2, (e) obj4, this.d, (TLRPC.Peer) obj));
                return;
            default:
                Context context = (Context) obj6;
                nvb nvbVar = (nvb) obj5;
                byte[] bArr = (byte[]) obj4;
                Runnable runnable = (Runnable) obj3;
                h41 h41Var = (h41) obj2;
                Runnable runnable2 = (Runnable) obj;
                if (tLObject != null) {
                    if (tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultChooseOption) {
                        ul.e3(new ij3((TLRPC.TL_channels_sponsoredMessageReportResultChooseOption) tLObject, context, nvbVar, this.b, bArr, runnable, h41Var, runnable2, (byte) 1));
                        return;
                    } else if (tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultReported) {
                        ul.f3(new gi9(runnable, h41Var, context, nvbVar, (byte) 0), 200L);
                        return;
                    } else if (tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultAdsHidden) {
                        ul.f3(new j69(runnable, h41Var, this.d, (byte) 3), 200L);
                        return;
                    } else {
                        return;
                    }
                } else if (tL_error != null && "AD_EXPIRED".equalsIgnoreCase(tL_error.text)) {
                    ul.f3(new gi9(runnable, h41Var, context, nvbVar, (byte) 1), 200L);
                    return;
                } else {
                    return;
                }
        }
    }

    public p55(Context context, nvb nvbVar, long j, byte[] bArr, Runnable runnable, h41 h41Var, Runnable runnable2, int i) {
        this.e = context;
        this.f = nvbVar;
        this.b = j;
        this.c = bArr;
        this.g = runnable;
        this.h = h41Var;
        this.i = runnable2;
        this.d = i;
    }

    public p55(ConnectionsManager connectionsManager, TwoStepVerificationActivity twoStepVerificationActivity, e eVar, long j, ut0 ut0Var, a00 a00Var, int i, TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP) {
        this.e = connectionsManager;
        this.f = twoStepVerificationActivity;
        this.c = eVar;
        this.b = j;
        this.g = ut0Var;
        this.h = a00Var;
        this.d = i;
        this.i = tL_inputCheckPasswordSRP;
    }
}
