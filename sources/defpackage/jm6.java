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
public final class jm6 implements RequestDelegate {
    public final byte a;
    public final pm6 b;
    public final TLRPC.TL_auth_signIn c;

    public jm6(pm6 pm6Var, TLRPC.TL_auth_signIn tL_auth_signIn, byte b) {
        this.a = b;
        this.b = pm6Var;
        this.c = tL_auth_signIn;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                final pm6 pm6Var = this.b;
                final TLRPC.TL_auth_signIn tL_auth_signIn = this.c;
                bm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        int i;
                        byte b = r5;
                        TLRPC.TL_auth_signIn tL_auth_signIn2 = tL_auth_signIn;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        pm6 pm6Var2 = pm6Var;
                        switch (b) {
                            case 0:
                                byte b2 = pm6Var2.a;
                                n7 n7Var = pm6Var2.c;
                                no6 no6Var = pm6Var2.b0;
                                no6Var.z1(false, true);
                                if (tL_error2 == null) {
                                    pm6Var2.S = false;
                                    no6Var.M1(false, true);
                                    pm6Var2.q();
                                    if (tLObject2 instanceof TLRPC.TL_auth_authorizationSignUpRequired) {
                                        TLRPC.TL_help_termsOfService tL_help_termsOfService = ((TLRPC.TL_auth_authorizationSignUpRequired) tLObject2).terms_of_service;
                                        if (tL_help_termsOfService != null) {
                                            no6Var.u0 = tL_help_termsOfService;
                                        }
                                        Bundle bundle = new Bundle();
                                        bundle.putString("phoneFormated", pm6Var2.H);
                                        bundle.putString("phoneHash", pm6Var2.I);
                                        bundle.putString("code", tL_auth_signIn2.phone_code);
                                        no6Var.L1(5, true, bundle, false);
                                    } else {
                                        no6Var.D1((TLRPC.TL_auth_authorization) tLObject2, false);
                                    }
                                } else if (tL_error2.text.contains("SESSION_PASSWORD_NEEDED")) {
                                    TL_account.getPassword getpassword = new TL_account.getPassword();
                                    i = ((e) no6Var).currentAccount;
                                    ConnectionsManager.getInstance(i).sendRequest(getpassword, new jm6(pm6Var2, tL_auth_signIn2, (byte) 1), 10);
                                    pm6Var2.q();
                                } else {
                                    pm6Var2.S = false;
                                    if (b2 != 3) {
                                        if (tL_error2.text.contains("PHONE_NUMBER_INVALID")) {
                                            no6Var.A1(ki6.M0(2131745710, null), ki6.M0(2131748900, "InvalidPhoneNumber"));
                                        } else if (!tL_error2.text.contains("PHONE_CODE_EMPTY") && !tL_error2.text.contains("PHONE_CODE_INVALID")) {
                                            if (tL_error2.text.contains("PHONE_CODE_EXPIRED")) {
                                                pm6Var2.c(true);
                                                no6Var.L1(0, true, null, true);
                                                no6Var.A1(ki6.M0(2131745710, null), ki6.M0(2131751980, "CodeExpired"));
                                            } else if (tL_error2.text.startsWith("FLOOD_WAIT")) {
                                                no6Var.A1(ki6.M0(2131745710, null), ki6.M0(2131750641, "FloodWait"));
                                            } else {
                                                String M0 = ki6.M0(2131745710, null);
                                                no6Var.A1(M0, ki6.M0(2131751064, "ErrorOccurred") + "\n" + tL_error2.text);
                                            }
                                        } else {
                                            pm6Var2.r(false);
                                            n7Var.post(new nm6(pm6Var2, (byte) 0));
                                            return;
                                        }
                                        n7Var.setText("");
                                        n7Var.requestFocus();
                                        return;
                                    }
                                    return;
                                }
                                if (b2 == 3) {
                                    bm.U();
                                    bm.A3(false);
                                    return;
                                }
                                return;
                            default:
                                pm6Var2.S = false;
                                no6 no6Var2 = pm6Var2.b0;
                                no6Var2.M1(false, true);
                                if (tL_error2 == null) {
                                    TL_account.Password password = (TL_account.Password) tLObject2;
                                    if (!TwoStepVerificationActivity.c0(password, true)) {
                                        dk.u0(no6Var2.getParentActivity(), ki6.M0(2131743378, "UpdateAppAlert"), true);
                                        return;
                                    }
                                    Bundle bundle2 = new Bundle();
                                    SerializedData serializedData = new SerializedData(password.getObjectSize());
                                    password.serializeToStream(serializedData);
                                    bundle2.putString("password", Utilities.f(serializedData.toByteArray()));
                                    bundle2.putString("phoneFormated", pm6Var2.H);
                                    bundle2.putString("phoneHash", pm6Var2.I);
                                    bundle2.putString("code", tL_auth_signIn2.phone_code);
                                    no6Var2.L1(6, true, bundle2, false);
                                    return;
                                }
                                no6Var2.A1(ki6.M0(2131745710, null), tL_error2.text);
                                return;
                        }
                    }
                });
                return;
            default:
                final pm6 pm6Var2 = this.b;
                final TLRPC.TL_auth_signIn tL_auth_signIn2 = this.c;
                bm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        int i;
                        byte b = r5;
                        TLRPC.TL_auth_signIn tL_auth_signIn22 = tL_auth_signIn2;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        pm6 pm6Var22 = pm6Var2;
                        switch (b) {
                            case 0:
                                byte b2 = pm6Var22.a;
                                n7 n7Var = pm6Var22.c;
                                no6 no6Var = pm6Var22.b0;
                                no6Var.z1(false, true);
                                if (tL_error2 == null) {
                                    pm6Var22.S = false;
                                    no6Var.M1(false, true);
                                    pm6Var22.q();
                                    if (tLObject2 instanceof TLRPC.TL_auth_authorizationSignUpRequired) {
                                        TLRPC.TL_help_termsOfService tL_help_termsOfService = ((TLRPC.TL_auth_authorizationSignUpRequired) tLObject2).terms_of_service;
                                        if (tL_help_termsOfService != null) {
                                            no6Var.u0 = tL_help_termsOfService;
                                        }
                                        Bundle bundle = new Bundle();
                                        bundle.putString("phoneFormated", pm6Var22.H);
                                        bundle.putString("phoneHash", pm6Var22.I);
                                        bundle.putString("code", tL_auth_signIn22.phone_code);
                                        no6Var.L1(5, true, bundle, false);
                                    } else {
                                        no6Var.D1((TLRPC.TL_auth_authorization) tLObject2, false);
                                    }
                                } else if (tL_error2.text.contains("SESSION_PASSWORD_NEEDED")) {
                                    TL_account.getPassword getpassword = new TL_account.getPassword();
                                    i = ((e) no6Var).currentAccount;
                                    ConnectionsManager.getInstance(i).sendRequest(getpassword, new jm6(pm6Var22, tL_auth_signIn22, (byte) 1), 10);
                                    pm6Var22.q();
                                } else {
                                    pm6Var22.S = false;
                                    if (b2 != 3) {
                                        if (tL_error2.text.contains("PHONE_NUMBER_INVALID")) {
                                            no6Var.A1(ki6.M0(2131745710, null), ki6.M0(2131748900, "InvalidPhoneNumber"));
                                        } else if (!tL_error2.text.contains("PHONE_CODE_EMPTY") && !tL_error2.text.contains("PHONE_CODE_INVALID")) {
                                            if (tL_error2.text.contains("PHONE_CODE_EXPIRED")) {
                                                pm6Var22.c(true);
                                                no6Var.L1(0, true, null, true);
                                                no6Var.A1(ki6.M0(2131745710, null), ki6.M0(2131751980, "CodeExpired"));
                                            } else if (tL_error2.text.startsWith("FLOOD_WAIT")) {
                                                no6Var.A1(ki6.M0(2131745710, null), ki6.M0(2131750641, "FloodWait"));
                                            } else {
                                                String M0 = ki6.M0(2131745710, null);
                                                no6Var.A1(M0, ki6.M0(2131751064, "ErrorOccurred") + "\n" + tL_error2.text);
                                            }
                                        } else {
                                            pm6Var22.r(false);
                                            n7Var.post(new nm6(pm6Var22, (byte) 0));
                                            return;
                                        }
                                        n7Var.setText("");
                                        n7Var.requestFocus();
                                        return;
                                    }
                                    return;
                                }
                                if (b2 == 3) {
                                    bm.U();
                                    bm.A3(false);
                                    return;
                                }
                                return;
                            default:
                                pm6Var22.S = false;
                                no6 no6Var2 = pm6Var22.b0;
                                no6Var2.M1(false, true);
                                if (tL_error2 == null) {
                                    TL_account.Password password = (TL_account.Password) tLObject2;
                                    if (!TwoStepVerificationActivity.c0(password, true)) {
                                        dk.u0(no6Var2.getParentActivity(), ki6.M0(2131743378, "UpdateAppAlert"), true);
                                        return;
                                    }
                                    Bundle bundle2 = new Bundle();
                                    SerializedData serializedData = new SerializedData(password.getObjectSize());
                                    password.serializeToStream(serializedData);
                                    bundle2.putString("password", Utilities.f(serializedData.toByteArray()));
                                    bundle2.putString("phoneFormated", pm6Var22.H);
                                    bundle2.putString("phoneHash", pm6Var22.I);
                                    bundle2.putString("code", tL_auth_signIn22.phone_code);
                                    no6Var2.L1(6, true, bundle2, false);
                                    return;
                                }
                                no6Var2.A1(ki6.M0(2131745710, null), tL_error2.text);
                                return;
                        }
                    }
                });
                return;
        }
    }
}
