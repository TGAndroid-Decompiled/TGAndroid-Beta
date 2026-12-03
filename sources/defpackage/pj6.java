package defpackage;

import android.os.Bundle;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.TwoStepVerificationActivity;
public final class pj6 implements RequestDelegate {
    public final byte a;
    public final vj6 b;
    public final TLRPC.TL_auth_signIn c;

    public pj6(vj6 vj6Var, TLRPC.TL_auth_signIn tL_auth_signIn, byte b) {
        this.a = b;
        this.b = vj6Var;
        this.c = tL_auth_signIn;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                final vj6 vj6Var = this.b;
                final TLRPC.TL_auth_signIn tL_auth_signIn = this.c;
                pl.e3(new Runnable() {
                    @Override
                    public final void run() {
                        int i;
                        byte b = r5;
                        TLRPC.TL_auth_signIn tL_auth_signIn2 = tL_auth_signIn;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        vj6 vj6Var2 = vj6Var;
                        switch (b) {
                            case 0:
                                byte b2 = vj6Var2.a;
                                l7 l7Var = vj6Var2.c;
                                tl6 tl6Var = vj6Var2.b0;
                                tl6Var.y1(false, true);
                                if (tL_error2 == null) {
                                    vj6Var2.S = false;
                                    tl6Var.K1(false, true);
                                    vj6Var2.q();
                                    if (tLObject2 instanceof TLRPC.TL_auth_authorizationSignUpRequired) {
                                        TLRPC.TL_help_termsOfService tL_help_termsOfService = ((TLRPC.TL_auth_authorizationSignUpRequired) tLObject2).terms_of_service;
                                        if (tL_help_termsOfService != null) {
                                            tl6Var.s0 = tL_help_termsOfService;
                                        }
                                        Bundle bundle = new Bundle();
                                        bundle.putString("phoneFormated", vj6Var2.H);
                                        bundle.putString("phoneHash", vj6Var2.I);
                                        bundle.putString("code", tL_auth_signIn2.phone_code);
                                        tl6Var.J1(5, true, bundle, false);
                                    } else {
                                        tl6Var.C1((TLRPC.TL_auth_authorization) tLObject2, false);
                                    }
                                } else if (tL_error2.text.contains("SESSION_PASSWORD_NEEDED")) {
                                    TL_account.getPassword getpassword = new TL_account.getPassword();
                                    i = ((e) tl6Var).currentAccount;
                                    ConnectionsManager.getInstance(i).sendRequest(getpassword, new pj6(vj6Var2, tL_auth_signIn2, (byte) 1), 10);
                                    vj6Var2.q();
                                } else {
                                    vj6Var2.S = false;
                                    if (b2 != 3) {
                                        if (tL_error2.text.contains("PHONE_NUMBER_INVALID")) {
                                            tl6Var.z1(qf6.M0(2131745783, null), qf6.M0(2131748925, "InvalidPhoneNumber"));
                                        } else if (!tL_error2.text.contains("PHONE_CODE_EMPTY") && !tL_error2.text.contains("PHONE_CODE_INVALID")) {
                                            if (tL_error2.text.contains("PHONE_CODE_EXPIRED")) {
                                                vj6Var2.c(true);
                                                tl6Var.J1(0, true, null, true);
                                                tl6Var.z1(qf6.M0(2131745783, null), qf6.M0(2131751978, "CodeExpired"));
                                            } else if (tL_error2.text.startsWith("FLOOD_WAIT")) {
                                                tl6Var.z1(qf6.M0(2131745783, null), qf6.M0(2131750639, "FloodWait"));
                                            } else {
                                                String M0 = qf6.M0(2131745783, null);
                                                tl6Var.z1(M0, qf6.M0(2131751062, "ErrorOccurred") + "\n" + tL_error2.text);
                                            }
                                        } else {
                                            vj6Var2.r(false);
                                            l7Var.post(new tj6(vj6Var2, (byte) 0));
                                            return;
                                        }
                                        l7Var.setText("");
                                        l7Var.requestFocus();
                                        return;
                                    }
                                    return;
                                }
                                if (b2 == 3) {
                                    pl.U();
                                    pl.z3(false);
                                    return;
                                }
                                return;
                            default:
                                vj6Var2.S = false;
                                tl6 tl6Var2 = vj6Var2.b0;
                                tl6Var2.K1(false, true);
                                if (tL_error2 == null) {
                                    TL_account.Password password = (TL_account.Password) tLObject2;
                                    if (!TwoStepVerificationActivity.b0(password, true)) {
                                        rj.u0(tl6Var2.getParentActivity(), qf6.M0(2131743459, "UpdateAppAlert"), true);
                                        return;
                                    }
                                    Bundle bundle2 = new Bundle();
                                    SerializedData serializedData = new SerializedData(password.getObjectSize());
                                    password.serializeToStream(serializedData);
                                    bundle2.putString("password", Utilities.f(serializedData.toByteArray()));
                                    bundle2.putString("phoneFormated", vj6Var2.H);
                                    bundle2.putString("phoneHash", vj6Var2.I);
                                    bundle2.putString("code", tL_auth_signIn2.phone_code);
                                    tl6Var2.J1(6, true, bundle2, false);
                                    return;
                                }
                                tl6Var2.z1(qf6.M0(2131745783, null), tL_error2.text);
                                return;
                        }
                    }
                });
                return;
            default:
                final vj6 vj6Var2 = this.b;
                final TLRPC.TL_auth_signIn tL_auth_signIn2 = this.c;
                pl.e3(new Runnable() {
                    @Override
                    public final void run() {
                        int i;
                        byte b = r5;
                        TLRPC.TL_auth_signIn tL_auth_signIn22 = tL_auth_signIn2;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        vj6 vj6Var22 = vj6Var2;
                        switch (b) {
                            case 0:
                                byte b2 = vj6Var22.a;
                                l7 l7Var = vj6Var22.c;
                                tl6 tl6Var = vj6Var22.b0;
                                tl6Var.y1(false, true);
                                if (tL_error2 == null) {
                                    vj6Var22.S = false;
                                    tl6Var.K1(false, true);
                                    vj6Var22.q();
                                    if (tLObject2 instanceof TLRPC.TL_auth_authorizationSignUpRequired) {
                                        TLRPC.TL_help_termsOfService tL_help_termsOfService = ((TLRPC.TL_auth_authorizationSignUpRequired) tLObject2).terms_of_service;
                                        if (tL_help_termsOfService != null) {
                                            tl6Var.s0 = tL_help_termsOfService;
                                        }
                                        Bundle bundle = new Bundle();
                                        bundle.putString("phoneFormated", vj6Var22.H);
                                        bundle.putString("phoneHash", vj6Var22.I);
                                        bundle.putString("code", tL_auth_signIn22.phone_code);
                                        tl6Var.J1(5, true, bundle, false);
                                    } else {
                                        tl6Var.C1((TLRPC.TL_auth_authorization) tLObject2, false);
                                    }
                                } else if (tL_error2.text.contains("SESSION_PASSWORD_NEEDED")) {
                                    TL_account.getPassword getpassword = new TL_account.getPassword();
                                    i = ((e) tl6Var).currentAccount;
                                    ConnectionsManager.getInstance(i).sendRequest(getpassword, new pj6(vj6Var22, tL_auth_signIn22, (byte) 1), 10);
                                    vj6Var22.q();
                                } else {
                                    vj6Var22.S = false;
                                    if (b2 != 3) {
                                        if (tL_error2.text.contains("PHONE_NUMBER_INVALID")) {
                                            tl6Var.z1(qf6.M0(2131745783, null), qf6.M0(2131748925, "InvalidPhoneNumber"));
                                        } else if (!tL_error2.text.contains("PHONE_CODE_EMPTY") && !tL_error2.text.contains("PHONE_CODE_INVALID")) {
                                            if (tL_error2.text.contains("PHONE_CODE_EXPIRED")) {
                                                vj6Var22.c(true);
                                                tl6Var.J1(0, true, null, true);
                                                tl6Var.z1(qf6.M0(2131745783, null), qf6.M0(2131751978, "CodeExpired"));
                                            } else if (tL_error2.text.startsWith("FLOOD_WAIT")) {
                                                tl6Var.z1(qf6.M0(2131745783, null), qf6.M0(2131750639, "FloodWait"));
                                            } else {
                                                String M0 = qf6.M0(2131745783, null);
                                                tl6Var.z1(M0, qf6.M0(2131751062, "ErrorOccurred") + "\n" + tL_error2.text);
                                            }
                                        } else {
                                            vj6Var22.r(false);
                                            l7Var.post(new tj6(vj6Var22, (byte) 0));
                                            return;
                                        }
                                        l7Var.setText("");
                                        l7Var.requestFocus();
                                        return;
                                    }
                                    return;
                                }
                                if (b2 == 3) {
                                    pl.U();
                                    pl.z3(false);
                                    return;
                                }
                                return;
                            default:
                                vj6Var22.S = false;
                                tl6 tl6Var2 = vj6Var22.b0;
                                tl6Var2.K1(false, true);
                                if (tL_error2 == null) {
                                    TL_account.Password password = (TL_account.Password) tLObject2;
                                    if (!TwoStepVerificationActivity.b0(password, true)) {
                                        rj.u0(tl6Var2.getParentActivity(), qf6.M0(2131743459, "UpdateAppAlert"), true);
                                        return;
                                    }
                                    Bundle bundle2 = new Bundle();
                                    SerializedData serializedData = new SerializedData(password.getObjectSize());
                                    password.serializeToStream(serializedData);
                                    bundle2.putString("password", Utilities.f(serializedData.toByteArray()));
                                    bundle2.putString("phoneFormated", vj6Var22.H);
                                    bundle2.putString("phoneHash", vj6Var22.I);
                                    bundle2.putString("code", tL_auth_signIn22.phone_code);
                                    tl6Var2.J1(6, true, bundle2, false);
                                    return;
                                }
                                tl6Var2.z1(qf6.M0(2131745783, null), tL_error2.text);
                                return;
                        }
                    }
                });
                return;
        }
    }
}
