package defpackage;

import android.os.Bundle;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.TwoStepVerificationActivity;
public final class ss6 implements RequestDelegate {
    public final byte a;
    public final ys6 b;
    public final xwc c;

    public ss6(ys6 ys6Var, xwc xwcVar, byte b) {
        this.a = b;
        this.b = ys6Var;
        this.c = xwcVar;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                final ys6 ys6Var = this.b;
                final xwc xwcVar = this.c;
                an.h3(new Runnable() {
                    @Override
                    public final void run() {
                        int i;
                        byte b = r5;
                        xwc xwcVar2 = xwcVar;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        ys6 ys6Var2 = ys6Var;
                        switch (b) {
                            case 0:
                                byte b2 = ys6Var2.a;
                                n7 n7Var = ys6Var2.c;
                                xu6 xu6Var = ys6Var2.e0;
                                xu6Var.O1(false, true);
                                if (tL_error2 == null) {
                                    ys6Var2.V = false;
                                    xu6Var.b2(false, true);
                                    ys6Var2.q();
                                    if (tLObject2 instanceof TLRPC.TL_auth_authorizationSignUpRequired) {
                                        TLRPC.TL_auth_authorizationSignUpRequired tL_auth_authorizationSignUpRequired = (TLRPC.TL_auth_authorizationSignUpRequired) tLObject2;
                                        xu6Var.v0 = tL_auth_authorizationSignUpRequired.sim_check_required;
                                        TLRPC.TL_help_termsOfService tL_help_termsOfService = tL_auth_authorizationSignUpRequired.terms_of_service;
                                        if (tL_help_termsOfService != null) {
                                            xu6Var.y0 = tL_help_termsOfService;
                                        }
                                        Bundle bundle = new Bundle();
                                        bundle.putString("phoneFormated", ys6Var2.K);
                                        bundle.putString("phoneHash", ys6Var2.L);
                                        bundle.putString("code", xwcVar2.phone_code);
                                        xu6Var.a2(5, true, bundle, false);
                                    } else {
                                        xu6Var.S1((TLRPC.TL_auth_authorization) tLObject2, false);
                                    }
                                } else if (tL_error2.text.contains("SESSION_PASSWORD_NEEDED")) {
                                    TLMethod<?> tLMethod = new TLMethod<>();
                                    i = ((e) xu6Var).currentAccount;
                                    ConnectionsManager.getInstance(i).sendRequest(tLMethod, new ss6(ys6Var2, xwcVar2, (byte) 1), 10);
                                    ys6Var2.q();
                                } else {
                                    ys6Var2.V = false;
                                    if (b2 != 3) {
                                        if (tL_error2.text.contains("PHONE_NUMBER_INVALID")) {
                                            xu6Var.P1(qo6.M0(2131745632, null), qo6.M0(2131748821, "InvalidPhoneNumber"));
                                        } else if (!tL_error2.text.contains("PHONE_CODE_EMPTY") && !tL_error2.text.contains("PHONE_CODE_INVALID")) {
                                            if (tL_error2.text.contains("PHONE_CODE_EXPIRED")) {
                                                ys6Var2.c(true);
                                                xu6Var.a2(0, true, null, true);
                                                xu6Var.P1(qo6.M0(2131745632, null), qo6.M0(2131751944, "CodeExpired"));
                                            } else if (tL_error2.text.startsWith("FLOOD_WAIT")) {
                                                xu6Var.P1(qo6.M0(2131745632, null), qo6.M0(2131750605, "FloodWait"));
                                            } else {
                                                String M0 = qo6.M0(2131745632, null);
                                                xu6Var.P1(M0, qo6.M0(2131751028, "ErrorOccurred") + "\n" + tL_error2.text);
                                            }
                                        } else {
                                            ys6Var2.r(false);
                                            n7Var.post(new vs6(ys6Var2, (byte) 0));
                                            return;
                                        }
                                        n7Var.setText("");
                                        n7Var.requestFocus();
                                        return;
                                    }
                                    return;
                                }
                                if (b2 == 3) {
                                    an.U();
                                    an.C3(false);
                                    return;
                                }
                                return;
                            default:
                                ys6Var2.V = false;
                                xu6 xu6Var2 = ys6Var2.e0;
                                xu6Var2.b2(false, true);
                                if (tL_error2 == null) {
                                    TL_account.Password password = (TL_account.Password) tLObject2;
                                    if (!TwoStepVerificationActivity.j0(password, true)) {
                                        dl.u0(xu6Var2.getParentActivity(), qo6.M0(2131743269, "UpdateAppAlert"), true);
                                        return;
                                    }
                                    Bundle bundle2 = new Bundle();
                                    SerializedData serializedData = new SerializedData(password.getObjectSize());
                                    password.serializeToStream(serializedData);
                                    bundle2.putString("password", Utilities.f(serializedData.toByteArray()));
                                    bundle2.putString("phoneFormated", ys6Var2.K);
                                    bundle2.putString("phoneHash", ys6Var2.L);
                                    bundle2.putString("code", xwcVar2.phone_code);
                                    xu6Var2.a2(6, true, bundle2, false);
                                    return;
                                }
                                xu6Var2.P1(qo6.M0(2131745632, null), tL_error2.text);
                                return;
                        }
                    }
                });
                return;
            default:
                final ys6 ys6Var2 = this.b;
                final xwc xwcVar2 = this.c;
                an.h3(new Runnable() {
                    @Override
                    public final void run() {
                        int i;
                        byte b = r5;
                        xwc xwcVar22 = xwcVar2;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        ys6 ys6Var22 = ys6Var2;
                        switch (b) {
                            case 0:
                                byte b2 = ys6Var22.a;
                                n7 n7Var = ys6Var22.c;
                                xu6 xu6Var = ys6Var22.e0;
                                xu6Var.O1(false, true);
                                if (tL_error2 == null) {
                                    ys6Var22.V = false;
                                    xu6Var.b2(false, true);
                                    ys6Var22.q();
                                    if (tLObject2 instanceof TLRPC.TL_auth_authorizationSignUpRequired) {
                                        TLRPC.TL_auth_authorizationSignUpRequired tL_auth_authorizationSignUpRequired = (TLRPC.TL_auth_authorizationSignUpRequired) tLObject2;
                                        xu6Var.v0 = tL_auth_authorizationSignUpRequired.sim_check_required;
                                        TLRPC.TL_help_termsOfService tL_help_termsOfService = tL_auth_authorizationSignUpRequired.terms_of_service;
                                        if (tL_help_termsOfService != null) {
                                            xu6Var.y0 = tL_help_termsOfService;
                                        }
                                        Bundle bundle = new Bundle();
                                        bundle.putString("phoneFormated", ys6Var22.K);
                                        bundle.putString("phoneHash", ys6Var22.L);
                                        bundle.putString("code", xwcVar22.phone_code);
                                        xu6Var.a2(5, true, bundle, false);
                                    } else {
                                        xu6Var.S1((TLRPC.TL_auth_authorization) tLObject2, false);
                                    }
                                } else if (tL_error2.text.contains("SESSION_PASSWORD_NEEDED")) {
                                    TLMethod<?> tLMethod = new TLMethod<>();
                                    i = ((e) xu6Var).currentAccount;
                                    ConnectionsManager.getInstance(i).sendRequest(tLMethod, new ss6(ys6Var22, xwcVar22, (byte) 1), 10);
                                    ys6Var22.q();
                                } else {
                                    ys6Var22.V = false;
                                    if (b2 != 3) {
                                        if (tL_error2.text.contains("PHONE_NUMBER_INVALID")) {
                                            xu6Var.P1(qo6.M0(2131745632, null), qo6.M0(2131748821, "InvalidPhoneNumber"));
                                        } else if (!tL_error2.text.contains("PHONE_CODE_EMPTY") && !tL_error2.text.contains("PHONE_CODE_INVALID")) {
                                            if (tL_error2.text.contains("PHONE_CODE_EXPIRED")) {
                                                ys6Var22.c(true);
                                                xu6Var.a2(0, true, null, true);
                                                xu6Var.P1(qo6.M0(2131745632, null), qo6.M0(2131751944, "CodeExpired"));
                                            } else if (tL_error2.text.startsWith("FLOOD_WAIT")) {
                                                xu6Var.P1(qo6.M0(2131745632, null), qo6.M0(2131750605, "FloodWait"));
                                            } else {
                                                String M0 = qo6.M0(2131745632, null);
                                                xu6Var.P1(M0, qo6.M0(2131751028, "ErrorOccurred") + "\n" + tL_error2.text);
                                            }
                                        } else {
                                            ys6Var22.r(false);
                                            n7Var.post(new vs6(ys6Var22, (byte) 0));
                                            return;
                                        }
                                        n7Var.setText("");
                                        n7Var.requestFocus();
                                        return;
                                    }
                                    return;
                                }
                                if (b2 == 3) {
                                    an.U();
                                    an.C3(false);
                                    return;
                                }
                                return;
                            default:
                                ys6Var22.V = false;
                                xu6 xu6Var2 = ys6Var22.e0;
                                xu6Var2.b2(false, true);
                                if (tL_error2 == null) {
                                    TL_account.Password password = (TL_account.Password) tLObject2;
                                    if (!TwoStepVerificationActivity.j0(password, true)) {
                                        dl.u0(xu6Var2.getParentActivity(), qo6.M0(2131743269, "UpdateAppAlert"), true);
                                        return;
                                    }
                                    Bundle bundle2 = new Bundle();
                                    SerializedData serializedData = new SerializedData(password.getObjectSize());
                                    password.serializeToStream(serializedData);
                                    bundle2.putString("password", Utilities.f(serializedData.toByteArray()));
                                    bundle2.putString("phoneFormated", ys6Var22.K);
                                    bundle2.putString("phoneHash", ys6Var22.L);
                                    bundle2.putString("code", xwcVar22.phone_code);
                                    xu6Var2.a2(6, true, bundle2, false);
                                    return;
                                }
                                xu6Var2.P1(qo6.M0(2131745632, null), tL_error2.text);
                                return;
                        }
                    }
                });
                return;
        }
    }
}
