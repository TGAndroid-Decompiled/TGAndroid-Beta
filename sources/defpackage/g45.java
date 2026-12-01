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
public final class g45 implements RequestDelegate {
    public final byte a = 2;
    public final long b;
    public final Object c;
    public final int d;
    public final Object e;
    public final Object f;
    public final Object g;
    public final Object h;
    public final Object i;

    public g45(hd hdVar, k5 k5Var, cz5 cz5Var, long j, Context context, e eVar, int i, TLRPC.Peer peer) {
        this.e = hdVar;
        this.f = k5Var;
        this.g = cz5Var;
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
                final ct0 ct0Var = (ct0) obj3;
                final hz hzVar = (hz) obj2;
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
                        ct0 ct0Var2 = ct0Var;
                        hz hzVar2 = hzVar;
                        int i2 = i;
                        if (tL_error2 != null) {
                            if ("SRP_ID_INVALID".equals(tL_error2.text)) {
                                connectionsManager2.sendRequest(new TL_account.getPassword(), new i45(twoStepVerificationActivity2, eVar2, j2, ct0Var2, hzVar2, i2), 8);
                                return;
                            }
                            p45.a[i2] = false;
                            twoStepVerificationActivity2.s0();
                            if (p45.h(tL_error2, twoStepVerificationActivity2)) {
                                return;
                            }
                            if ("PASSWORD_MISSING".equals(tL_error2.text)) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, twoStepVerificationActivity2.getResourceProvider(), twoStepVerificationActivity2.getParentActivity());
                                String M0 = ve6.M0(2131751254, null);
                                hd hdVar = alertDialog$Builder.a;
                                hdVar.S = M0;
                                hdVar.U = ve6.M0(2131749266, null);
                                alertDialog$Builder.g(ve6.M0(2131752562, null), null);
                                alertDialog$Builder.j(ve6.M0(2131751248, null), new j45(twoStepVerificationActivity2, (byte) 0));
                                twoStepVerificationActivity2.showDialog(hdVar);
                                return;
                            }
                            if (!"PASSWORD_HASH_INVALID".equals(tL_error2.text)) {
                                twoStepVerificationActivity2.finishFragment();
                            }
                            p31.e0(tL_error2);
                            return;
                        }
                        TLRPC.TL_payments_withdrawStarsRevenueToWallet tL_payments_withdrawStarsRevenueToWallet = new TLRPC.TL_payments_withdrawStarsRevenueToWallet();
                        tL_payments_withdrawStarsRevenueToWallet.ton = true;
                        tL_payments_withdrawStarsRevenueToWallet.peer = fg7.s1(i2).j1(bgc.h(i2).e());
                        tL_payments_withdrawStarsRevenueToWallet.tmp_password = ((TL_account.tmpPassword) tLObject).tmp_password;
                        connectionsManager2.sendRequest(tL_payments_withdrawStarsRevenueToWallet, new js0(i2, ct0Var2, tL_inputCheckPasswordSRP, twoStepVerificationActivity2, hzVar2, eVar2, j2));
                    }
                });
                return;
            case 1:
                gl.d3(new ps0((hd) obj6, tLObject, (k5) obj5, (cz5) obj3, this.b, (Context) obj2, (e) obj4, this.d, (TLRPC.Peer) obj));
                return;
            default:
                Context context = (Context) obj6;
                ysb ysbVar = (ysb) obj5;
                byte[] bArr = (byte[]) obj4;
                Runnable runnable = (Runnable) obj3;
                p31 p31Var = (p31) obj2;
                Runnable runnable2 = (Runnable) obj;
                if (tLObject != null) {
                    if (tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultChooseOption) {
                        gl.d3(new ji3((TLRPC.TL_channels_sponsoredMessageReportResultChooseOption) tLObject, context, ysbVar, this.b, bArr, runnable, p31Var, runnable2, (byte) 1));
                        return;
                    } else if (tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultReported) {
                        gl.e3(new zf9(runnable, p31Var, context, ysbVar, (byte) 0), 200L);
                        return;
                    } else if (tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultAdsHidden) {
                        gl.e3(new q79(runnable, p31Var, this.d, (byte) 2), 200L);
                        return;
                    } else {
                        return;
                    }
                } else if (tL_error != null && "AD_EXPIRED".equalsIgnoreCase(tL_error.text)) {
                    gl.e3(new zf9(runnable, p31Var, context, ysbVar, (byte) 1), 200L);
                    return;
                } else {
                    return;
                }
        }
    }

    public g45(Context context, ysb ysbVar, long j, byte[] bArr, Runnable runnable, p31 p31Var, Runnable runnable2, int i) {
        this.e = context;
        this.f = ysbVar;
        this.b = j;
        this.c = bArr;
        this.g = runnable;
        this.h = p31Var;
        this.i = runnable2;
        this.d = i;
    }

    public g45(ConnectionsManager connectionsManager, TwoStepVerificationActivity twoStepVerificationActivity, e eVar, long j, ct0 ct0Var, hz hzVar, int i, TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP) {
        this.e = connectionsManager;
        this.f = twoStepVerificationActivity;
        this.c = eVar;
        this.b = j;
        this.g = ct0Var;
        this.h = hzVar;
        this.d = i;
        this.i = tL_inputCheckPasswordSRP;
    }
}
