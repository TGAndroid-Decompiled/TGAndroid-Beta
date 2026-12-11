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
public final class t65 implements RequestDelegate {
    public final byte a = 3;
    public final long b;
    public final Object c;
    public final int d;
    public final Object e;
    public final Object f;
    public final Object g;
    public final Object h;
    public final Object i;

    public t65(ce ceVar, k5 k5Var, n16 n16Var, long j, Context context, e eVar, int i, TLRPC.Peer peer) {
        this.e = ceVar;
        this.f = k5Var;
        this.g = n16Var;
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
                final zt0 zt0Var = (zt0) obj3;
                final f00 f00Var = (f00) obj2;
                final TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP = (TLRPC.TL_inputCheckPasswordSRP) obj;
                final long j = this.b;
                final int i = this.d;
                am.f3(new Runnable() {
                    @Override
                    public final void run() {
                        TLRPC.TL_error tL_error2 = TLRPC.TL_error.this;
                        ConnectionsManager connectionsManager2 = connectionsManager;
                        TwoStepVerificationActivity twoStepVerificationActivity2 = twoStepVerificationActivity;
                        e eVar2 = eVar;
                        long j2 = j;
                        zt0 zt0Var2 = zt0Var;
                        f00 f00Var2 = f00Var;
                        int i2 = i;
                        if (tL_error2 != null) {
                            if ("SRP_ID_INVALID".equals(tL_error2.text)) {
                                connectionsManager2.sendRequest(new TL_account.getPassword(), new v65(twoStepVerificationActivity2, eVar2, j2, zt0Var2, f00Var2, i2), 8);
                                return;
                            }
                            c75.a[i2] = false;
                            twoStepVerificationActivity2.u0();
                            if (c75.h(tL_error2, twoStepVerificationActivity2)) {
                                return;
                            }
                            if ("PASSWORD_MISSING".equals(tL_error2.text)) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, twoStepVerificationActivity2.getResourceProvider(), twoStepVerificationActivity2.getParentActivity());
                                String M0 = jh6.M0(2131751256, null);
                                ce ceVar = alertDialog$Builder.a;
                                ceVar.S = M0;
                                ceVar.U = jh6.M0(2131749250, null);
                                alertDialog$Builder.g(jh6.M0(2131752564, null), null);
                                alertDialog$Builder.j(jh6.M0(2131751250, null), new w65(twoStepVerificationActivity2, (byte) 0));
                                twoStepVerificationActivity2.showDialog(ceVar);
                                return;
                            }
                            if (!"PASSWORD_HASH_INVALID".equals(tL_error2.text)) {
                                twoStepVerificationActivity2.finishFragment();
                            }
                            m41.e0(tL_error2);
                            return;
                        }
                        TLRPC.TL_payments_withdrawStarsRevenueToWallet tL_payments_withdrawStarsRevenueToWallet = new TLRPC.TL_payments_withdrawStarsRevenueToWallet();
                        tL_payments_withdrawStarsRevenueToWallet.ton = true;
                        tL_payments_withdrawStarsRevenueToWallet.peer = li7.s1(i2).j1(djc.h(i2).e());
                        tL_payments_withdrawStarsRevenueToWallet.tmp_password = ((TL_account.tmpPassword) tLObject).tmp_password;
                        connectionsManager2.sendRequest(tL_payments_withdrawStarsRevenueToWallet, new gt0(i2, zt0Var2, tL_inputCheckPasswordSRP, twoStepVerificationActivity2, f00Var2, eVar2, j2));
                    }
                });
                return;
            case 1:
                am.f3(new mt0((ce) obj6, tLObject, (k5) obj5, (n16) obj3, this.b, (Context) obj2, (e) obj4, this.d, (TLRPC.Peer) obj));
                return;
            case 2:
                am.f3(new mt0((zza) obj6, tLObject, this.d, (Context) obj5, (ewb) obj4, (m41) obj3, (Boolean) obj2, this.b, (e08) obj));
                return;
            default:
                Context context = (Context) obj6;
                ewb ewbVar = (ewb) obj5;
                byte[] bArr = (byte[]) obj4;
                Runnable runnable = (Runnable) obj3;
                m41 m41Var = (m41) obj2;
                Runnable runnable2 = (Runnable) obj;
                if (tLObject != null) {
                    if (tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultChooseOption) {
                        am.f3(new mj3((TLRPC.TL_channels_sponsoredMessageReportResultChooseOption) tLObject, context, ewbVar, this.b, bArr, runnable, m41Var, runnable2, (byte) 1));
                        return;
                    } else if (tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultReported) {
                        am.g3(new bj9(runnable, m41Var, context, ewbVar, (byte) 0), 200L);
                        return;
                    } else if (tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultAdsHidden) {
                        am.g3(new hz8(runnable, m41Var, this.d, (byte) 5), 200L);
                        return;
                    } else {
                        return;
                    }
                } else if (tL_error != null && "AD_EXPIRED".equalsIgnoreCase(tL_error.text)) {
                    am.g3(new bj9(runnable, m41Var, context, ewbVar, (byte) 1), 200L);
                    return;
                } else {
                    return;
                }
        }
    }

    public t65(zza zzaVar, int i, Context context, ewb ewbVar, m41 m41Var, Boolean bool, long j, e08 e08Var) {
        this.e = zzaVar;
        this.d = i;
        this.f = context;
        this.c = ewbVar;
        this.g = m41Var;
        this.h = bool;
        this.b = j;
        this.i = e08Var;
    }

    public t65(Context context, ewb ewbVar, long j, byte[] bArr, Runnable runnable, m41 m41Var, Runnable runnable2, int i) {
        this.e = context;
        this.f = ewbVar;
        this.b = j;
        this.c = bArr;
        this.g = runnable;
        this.h = m41Var;
        this.i = runnable2;
        this.d = i;
    }

    public t65(ConnectionsManager connectionsManager, TwoStepVerificationActivity twoStepVerificationActivity, e eVar, long j, zt0 zt0Var, f00 f00Var, int i, TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP) {
        this.e = connectionsManager;
        this.f = twoStepVerificationActivity;
        this.c = eVar;
        this.b = j;
        this.g = zt0Var;
        this.h = f00Var;
        this.d = i;
        this.i = tL_inputCheckPasswordSRP;
    }
}
