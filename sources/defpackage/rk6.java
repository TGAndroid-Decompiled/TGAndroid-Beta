package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class rk6 implements RequestDelegate {
    public final byte a;
    public final zk6 b;
    public final Bundle c;
    public final TLRPC.TL_auth_resetLoginEmail d;

    public rk6(zk6 zk6Var, Bundle bundle, TLRPC.TL_auth_resetLoginEmail tL_auth_resetLoginEmail, byte b) {
        this.a = b;
        this.b = zk6Var;
        this.c = bundle;
        this.d = tL_auth_resetLoginEmail;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                final zk6 zk6Var = this.b;
                final Bundle bundle = this.c;
                final TLRPC.TL_auth_resetLoginEmail tL_auth_resetLoginEmail = this.d;
                am.f3(new Runnable() {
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
                        zk6 zk6Var2 = zk6Var;
                        switch (b) {
                            case 0:
                                nn6 nn6Var = zk6Var2.a0;
                                if (nn6Var.getParentActivity() != null) {
                                    zk6Var2.W = false;
                                    if (tLObject2 instanceof TLRPC.TL_auth_sentCode) {
                                        nn6Var.r1(bundle2, (TLRPC.TL_auth_sentCode) tLObject2, true);
                                        return;
                                    } else if (tL_error2 != null && (str = tL_error2.text) != null) {
                                        if (str.contains("TASK_ALREADY_EXISTS")) {
                                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(zk6Var2.getContext());
                                            String M0 = jh6.M0(2131748456, null);
                                            ce ceVar = alertDialog$Builder.a;
                                            ceVar.S = M0;
                                            qe8 g = qe8.g();
                                            ceVar.U = am.V2(jh6.a0(null, null, 2131748457, jh6.a(g.f("+" + zk6Var2.M))));
                                            j10.u(null, 2131747489, alertDialog$Builder, null);
                                            return;
                                        } else if (!tL_error2.text.contains("PHONE_CODE_EXPIRED")) {
                                            i = ((e) nn6Var).currentAccount;
                                            ck.c0(i, tL_error2, nn6Var, tL_auth_resetLoginEmail2, new Object[0]);
                                            return;
                                        } else {
                                            nn6Var.L1(0, true, null, true);
                                            nn6Var.A1(jh6.M0(2131745726, null), jh6.M0(2131751980, "CodeExpired"));
                                            return;
                                        }
                                    } else {
                                        return;
                                    }
                                }
                                return;
                            default:
                                nn6 nn6Var2 = zk6Var2.a0;
                                if (tLObject2 instanceof TLRPC.TL_auth_sentCode) {
                                    TLRPC.TL_auth_sentCode tL_auth_sentCode = (TLRPC.TL_auth_sentCode) tLObject2;
                                    TLRPC.auth_SentCodeType auth_sentcodetype = tL_auth_sentCode.type;
                                    if (auth_sentcodetype instanceof TLRPC.TL_auth_sentCodeTypeEmailCode) {
                                        auth_sentcodetype.email_pattern = zk6Var2.E.getString("emailPattern");
                                        zk6Var2.y = true;
                                    }
                                    nn6Var2.r1(bundle2, tL_auth_sentCode, true);
                                    return;
                                } else if (tL_error2 != null && (str2 = tL_error2.text) != null) {
                                    if (!str2.contains("PHONE_CODE_EXPIRED")) {
                                        i2 = ((e) nn6Var2).currentAccount;
                                        ck.c0(i2, tL_error2, nn6Var2, tL_auth_resetLoginEmail2, new Object[0]);
                                        return;
                                    }
                                    nn6Var2.L1(0, true, null, true);
                                    nn6Var2.A1(jh6.M0(2131745726, null), jh6.M0(2131751980, "CodeExpired"));
                                    return;
                                } else {
                                    return;
                                }
                        }
                    }
                });
                return;
            default:
                final zk6 zk6Var2 = this.b;
                final Bundle bundle2 = this.c;
                final TLRPC.TL_auth_resetLoginEmail tL_auth_resetLoginEmail2 = this.d;
                am.f3(new Runnable() {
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
                        zk6 zk6Var22 = zk6Var2;
                        switch (b) {
                            case 0:
                                nn6 nn6Var = zk6Var22.a0;
                                if (nn6Var.getParentActivity() != null) {
                                    zk6Var22.W = false;
                                    if (tLObject2 instanceof TLRPC.TL_auth_sentCode) {
                                        nn6Var.r1(bundle22, (TLRPC.TL_auth_sentCode) tLObject2, true);
                                        return;
                                    } else if (tL_error2 != null && (str = tL_error2.text) != null) {
                                        if (str.contains("TASK_ALREADY_EXISTS")) {
                                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(zk6Var22.getContext());
                                            String M0 = jh6.M0(2131748456, null);
                                            ce ceVar = alertDialog$Builder.a;
                                            ceVar.S = M0;
                                            qe8 g = qe8.g();
                                            ceVar.U = am.V2(jh6.a0(null, null, 2131748457, jh6.a(g.f("+" + zk6Var22.M))));
                                            j10.u(null, 2131747489, alertDialog$Builder, null);
                                            return;
                                        } else if (!tL_error2.text.contains("PHONE_CODE_EXPIRED")) {
                                            i = ((e) nn6Var).currentAccount;
                                            ck.c0(i, tL_error2, nn6Var, tL_auth_resetLoginEmail22, new Object[0]);
                                            return;
                                        } else {
                                            nn6Var.L1(0, true, null, true);
                                            nn6Var.A1(jh6.M0(2131745726, null), jh6.M0(2131751980, "CodeExpired"));
                                            return;
                                        }
                                    } else {
                                        return;
                                    }
                                }
                                return;
                            default:
                                nn6 nn6Var2 = zk6Var22.a0;
                                if (tLObject2 instanceof TLRPC.TL_auth_sentCode) {
                                    TLRPC.TL_auth_sentCode tL_auth_sentCode = (TLRPC.TL_auth_sentCode) tLObject2;
                                    TLRPC.auth_SentCodeType auth_sentcodetype = tL_auth_sentCode.type;
                                    if (auth_sentcodetype instanceof TLRPC.TL_auth_sentCodeTypeEmailCode) {
                                        auth_sentcodetype.email_pattern = zk6Var22.E.getString("emailPattern");
                                        zk6Var22.y = true;
                                    }
                                    nn6Var2.r1(bundle22, tL_auth_sentCode, true);
                                    return;
                                } else if (tL_error2 != null && (str2 = tL_error2.text) != null) {
                                    if (!str2.contains("PHONE_CODE_EXPIRED")) {
                                        i2 = ((e) nn6Var2).currentAccount;
                                        ck.c0(i2, tL_error2, nn6Var2, tL_auth_resetLoginEmail22, new Object[0]);
                                        return;
                                    }
                                    nn6Var2.L1(0, true, null, true);
                                    nn6Var2.A1(jh6.M0(2131745726, null), jh6.M0(2131751980, "CodeExpired"));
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
