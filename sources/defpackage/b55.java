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
public final class b55 implements RequestDelegate {
    public final byte a = 2;
    public final long b;
    public final Object c;
    public final int d;
    public final Object e;
    public final Object f;
    public final Object g;
    public final Object h;
    public final Object i;

    public b55(qd qdVar, k5 k5Var, xz5 xz5Var, long j, Context context, e eVar, int i, TLRPC.Peer peer) {
        this.e = qdVar;
        this.f = k5Var;
        this.g = xz5Var;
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
                final pt0 pt0Var = (pt0) obj3;
                final vz vzVar = (vz) obj2;
                final TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP = (TLRPC.TL_inputCheckPasswordSRP) obj;
                final long j = this.b;
                final int i = this.d;
                pl.e3(new Runnable() {
                    @Override
                    public final void run() {
                        TLRPC.TL_error tL_error2 = TLRPC.TL_error.this;
                        ConnectionsManager connectionsManager2 = connectionsManager;
                        TwoStepVerificationActivity twoStepVerificationActivity2 = twoStepVerificationActivity;
                        e eVar2 = eVar;
                        long j2 = j;
                        pt0 pt0Var2 = pt0Var;
                        vz vzVar2 = vzVar;
                        int i2 = i;
                        if (tL_error2 != null) {
                            if ("SRP_ID_INVALID".equals(tL_error2.text)) {
                                connectionsManager2.sendRequest(new TL_account.getPassword(), new d55(twoStepVerificationActivity2, eVar2, j2, pt0Var2, vzVar2, i2), 8);
                                return;
                            }
                            k55.a[i2] = false;
                            twoStepVerificationActivity2.t0();
                            if (k55.h(tL_error2, twoStepVerificationActivity2)) {
                                return;
                            }
                            if ("PASSWORD_MISSING".equals(tL_error2.text)) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, twoStepVerificationActivity2.getResourceProvider(), twoStepVerificationActivity2.getParentActivity());
                                String M0 = qf6.M0(2131751254, null);
                                qd qdVar = alertDialog$Builder.a;
                                qdVar.S = M0;
                                qdVar.U = qf6.M0(2131749266, null);
                                alertDialog$Builder.g(qf6.M0(2131752562, null), null);
                                alertDialog$Builder.j(qf6.M0(2131751248, null), new e55(twoStepVerificationActivity2, (byte) 0));
                                twoStepVerificationActivity2.showDialog(qdVar);
                                return;
                            }
                            if (!"PASSWORD_HASH_INVALID".equals(tL_error2.text)) {
                                twoStepVerificationActivity2.finishFragment();
                            }
                            c41.e0(tL_error2);
                            return;
                        }
                        TLRPC.TL_payments_withdrawStarsRevenueToWallet tL_payments_withdrawStarsRevenueToWallet = new TLRPC.TL_payments_withdrawStarsRevenueToWallet();
                        tL_payments_withdrawStarsRevenueToWallet.ton = true;
                        tL_payments_withdrawStarsRevenueToWallet.peer = ah7.s1(i2).j1(ygc.h(i2).e());
                        tL_payments_withdrawStarsRevenueToWallet.tmp_password = ((TL_account.tmpPassword) tLObject).tmp_password;
                        connectionsManager2.sendRequest(tL_payments_withdrawStarsRevenueToWallet, new ws0(i2, pt0Var2, tL_inputCheckPasswordSRP, twoStepVerificationActivity2, vzVar2, eVar2, j2));
                    }
                });
                return;
            case 1:
                pl.e3(new ct0((qd) obj6, tLObject, (k5) obj5, (xz5) obj3, this.b, (Context) obj2, (e) obj4, this.d, (TLRPC.Peer) obj));
                return;
            default:
                Context context = (Context) obj6;
                stb stbVar = (stb) obj5;
                byte[] bArr = (byte[]) obj4;
                Runnable runnable = (Runnable) obj3;
                c41 c41Var = (c41) obj2;
                Runnable runnable2 = (Runnable) obj;
                if (tLObject != null) {
                    if (tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultChooseOption) {
                        pl.e3(new dj3((TLRPC.TL_channels_sponsoredMessageReportResultChooseOption) tLObject, context, stbVar, this.b, bArr, runnable, c41Var, runnable2, (byte) 1));
                        return;
                    } else if (tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultReported) {
                        pl.f3(new qg9(runnable, c41Var, context, stbVar, (byte) 0), 200L);
                        return;
                    } else if (tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultAdsHidden) {
                        pl.f3(new q49(runnable, c41Var, this.d, (byte) 3), 200L);
                        return;
                    } else {
                        return;
                    }
                } else if (tL_error != null && "AD_EXPIRED".equalsIgnoreCase(tL_error.text)) {
                    pl.f3(new qg9(runnable, c41Var, context, stbVar, (byte) 1), 200L);
                    return;
                } else {
                    return;
                }
        }
    }

    public b55(Context context, stb stbVar, long j, byte[] bArr, Runnable runnable, c41 c41Var, Runnable runnable2, int i) {
        this.e = context;
        this.f = stbVar;
        this.b = j;
        this.c = bArr;
        this.g = runnable;
        this.h = c41Var;
        this.i = runnable2;
        this.d = i;
    }

    public b55(ConnectionsManager connectionsManager, TwoStepVerificationActivity twoStepVerificationActivity, e eVar, long j, pt0 pt0Var, vz vzVar, int i, TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP) {
        this.e = connectionsManager;
        this.f = twoStepVerificationActivity;
        this.c = eVar;
        this.b = j;
        this.g = pt0Var;
        this.h = vzVar;
        this.d = i;
        this.i = tL_inputCheckPasswordSRP;
    }
}
