package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class ij6 implements RequestDelegate {
    public final byte a;
    public final qj6 b;
    public final Bundle c;
    public final TLRPC.TL_auth_resetLoginEmail d;

    public ij6(qj6 qj6Var, Bundle bundle, TLRPC.TL_auth_resetLoginEmail tL_auth_resetLoginEmail, byte b) {
        this.a = b;
        this.b = qj6Var;
        this.c = bundle;
        this.d = tL_auth_resetLoginEmail;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                final qj6 qj6Var = this.b;
                final Bundle bundle = this.c;
                final TLRPC.TL_auth_resetLoginEmail tL_auth_resetLoginEmail = this.d;
                pl.e3(new Runnable() {
                    @Override
                    public final void run() {
                        String str;
                        int i;
                        String str2;
                        int i2;
                        byte b = r6;
                        TLRPC.TL_auth_resetLoginEmail tL_auth_resetLoginEmail2 = tL_auth_resetLoginEmail;
                        TLRPC.TL_error tL_error2 = tL_error;
                        Bundle bundle2 = bundle;
                        TLObject tLObject2 = tLObject;
                        qj6 qj6Var2 = qj6Var;
                        switch (b) {
                            case 0:
                                dm6 dm6Var = qj6Var2.a0;
                                if (dm6Var.getParentActivity() != null) {
                                    qj6Var2.W = false;
                                    if (tLObject2 instanceof TLRPC.TL_auth_sentCode) {
                                        dm6Var.q1(bundle2, (TLRPC.TL_auth_sentCode) tLObject2, true);
                                        return;
                                    } else if (tL_error2 != null && (str = tL_error2.text) != null) {
                                        if (str.contains("TASK_ALREADY_EXISTS")) {
                                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(qj6Var2.getContext());
                                            String M0 = ag6.M0(2131748472, null);
                                            qd qdVar = alertDialog$Builder.a;
                                            qdVar.S = M0;
                                            nd8 g = nd8.g();
                                            qdVar.U = pl.U2(ag6.a0(null, null, 2131748473, ag6.a(g.f("+" + qj6Var2.M))));
                                            a10.u(null, 2131747505, alertDialog$Builder, null);
                                            return;
                                        } else if (!tL_error2.text.contains("PHONE_CODE_EXPIRED")) {
                                            i = ((e) dm6Var).currentAccount;
                                            rj.c0(i, tL_error2, dm6Var, tL_auth_resetLoginEmail2, new Object[0]);
                                            return;
                                        } else {
                                            dm6Var.J1(0, true, null, true);
                                            dm6Var.z1(ag6.M0(2131745742, null), ag6.M0(2131751978, "CodeExpired"));
                                            return;
                                        }
                                    } else {
                                        return;
                                    }
                                }
                                return;
                            default:
                                dm6 dm6Var2 = qj6Var2.a0;
                                if (tLObject2 instanceof TLRPC.TL_auth_sentCode) {
                                    TLRPC.TL_auth_sentCode tL_auth_sentCode = (TLRPC.TL_auth_sentCode) tLObject2;
                                    TLRPC.auth_SentCodeType auth_sentcodetype = tL_auth_sentCode.type;
                                    if (auth_sentcodetype instanceof TLRPC.TL_auth_sentCodeTypeEmailCode) {
                                        auth_sentcodetype.email_pattern = qj6Var2.E.getString("emailPattern");
                                        qj6Var2.y = true;
                                    }
                                    dm6Var2.q1(bundle2, tL_auth_sentCode, true);
                                    return;
                                } else if (tL_error2 != null && (str2 = tL_error2.text) != null) {
                                    if (!str2.contains("PHONE_CODE_EXPIRED")) {
                                        i2 = ((e) dm6Var2).currentAccount;
                                        rj.c0(i2, tL_error2, dm6Var2, tL_auth_resetLoginEmail2, new Object[0]);
                                        return;
                                    }
                                    dm6Var2.J1(0, true, null, true);
                                    dm6Var2.z1(ag6.M0(2131745742, null), ag6.M0(2131751978, "CodeExpired"));
                                    return;
                                } else {
                                    return;
                                }
                        }
                    }
                });
                return;
            default:
                final qj6 qj6Var2 = this.b;
                final Bundle bundle2 = this.c;
                final TLRPC.TL_auth_resetLoginEmail tL_auth_resetLoginEmail2 = this.d;
                pl.e3(new Runnable() {
                    @Override
                    public final void run() {
                        String str;
                        int i;
                        String str2;
                        int i2;
                        byte b = r6;
                        TLRPC.TL_auth_resetLoginEmail tL_auth_resetLoginEmail22 = tL_auth_resetLoginEmail2;
                        TLRPC.TL_error tL_error2 = tL_error;
                        Bundle bundle22 = bundle2;
                        TLObject tLObject2 = tLObject;
                        qj6 qj6Var22 = qj6Var2;
                        switch (b) {
                            case 0:
                                dm6 dm6Var = qj6Var22.a0;
                                if (dm6Var.getParentActivity() != null) {
                                    qj6Var22.W = false;
                                    if (tLObject2 instanceof TLRPC.TL_auth_sentCode) {
                                        dm6Var.q1(bundle22, (TLRPC.TL_auth_sentCode) tLObject2, true);
                                        return;
                                    } else if (tL_error2 != null && (str = tL_error2.text) != null) {
                                        if (str.contains("TASK_ALREADY_EXISTS")) {
                                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(qj6Var22.getContext());
                                            String M0 = ag6.M0(2131748472, null);
                                            qd qdVar = alertDialog$Builder.a;
                                            qdVar.S = M0;
                                            nd8 g = nd8.g();
                                            qdVar.U = pl.U2(ag6.a0(null, null, 2131748473, ag6.a(g.f("+" + qj6Var22.M))));
                                            a10.u(null, 2131747505, alertDialog$Builder, null);
                                            return;
                                        } else if (!tL_error2.text.contains("PHONE_CODE_EXPIRED")) {
                                            i = ((e) dm6Var).currentAccount;
                                            rj.c0(i, tL_error2, dm6Var, tL_auth_resetLoginEmail22, new Object[0]);
                                            return;
                                        } else {
                                            dm6Var.J1(0, true, null, true);
                                            dm6Var.z1(ag6.M0(2131745742, null), ag6.M0(2131751978, "CodeExpired"));
                                            return;
                                        }
                                    } else {
                                        return;
                                    }
                                }
                                return;
                            default:
                                dm6 dm6Var2 = qj6Var22.a0;
                                if (tLObject2 instanceof TLRPC.TL_auth_sentCode) {
                                    TLRPC.TL_auth_sentCode tL_auth_sentCode = (TLRPC.TL_auth_sentCode) tLObject2;
                                    TLRPC.auth_SentCodeType auth_sentcodetype = tL_auth_sentCode.type;
                                    if (auth_sentcodetype instanceof TLRPC.TL_auth_sentCodeTypeEmailCode) {
                                        auth_sentcodetype.email_pattern = qj6Var22.E.getString("emailPattern");
                                        qj6Var22.y = true;
                                    }
                                    dm6Var2.q1(bundle22, tL_auth_sentCode, true);
                                    return;
                                } else if (tL_error2 != null && (str2 = tL_error2.text) != null) {
                                    if (!str2.contains("PHONE_CODE_EXPIRED")) {
                                        i2 = ((e) dm6Var2).currentAccount;
                                        rj.c0(i2, tL_error2, dm6Var2, tL_auth_resetLoginEmail22, new Object[0]);
                                        return;
                                    }
                                    dm6Var2.J1(0, true, null, true);
                                    dm6Var2.z1(ag6.M0(2131745742, null), ag6.M0(2131751978, "CodeExpired"));
                                    return;
                                } else {
                                    return;
                                }
                        }
                    }
                });
                return;
        }
    }
}
