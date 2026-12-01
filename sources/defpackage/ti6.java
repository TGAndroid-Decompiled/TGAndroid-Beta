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
public final class ti6 implements RequestDelegate {
    public final byte a;
    public final zi6 b;
    public final TLRPC.TL_auth_signIn c;

    public ti6(zi6 zi6Var, TLRPC.TL_auth_signIn tL_auth_signIn, byte b) {
        this.a = b;
        this.b = zi6Var;
        this.c = tL_auth_signIn;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                final zi6 zi6Var = this.b;
                final TLRPC.TL_auth_signIn tL_auth_signIn = this.c;
                gl.d3(new Runnable() {
                    @Override
                    public final void run() {
                        int i;
                        byte b = r5;
                        TLRPC.TL_auth_signIn tL_auth_signIn2 = tL_auth_signIn;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        zi6 zi6Var2 = zi6Var;
                        switch (b) {
                            case 0:
                                byte b2 = zi6Var2.a;
                                l7 l7Var = zi6Var2.c;
                                xk6 xk6Var = zi6Var2.b0;
                                xk6Var.x1(false, true);
                                if (tL_error2 == null) {
                                    zi6Var2.S = false;
                                    xk6Var.J1(false, true);
                                    zi6Var2.q();
                                    if (tLObject2 instanceof TLRPC.TL_auth_authorizationSignUpRequired) {
                                        TLRPC.TL_help_termsOfService tL_help_termsOfService = ((TLRPC.TL_auth_authorizationSignUpRequired) tLObject2).terms_of_service;
                                        if (tL_help_termsOfService != null) {
                                            xk6Var.s0 = tL_help_termsOfService;
                                        }
                                        Bundle bundle = new Bundle();
                                        bundle.putString("phoneFormated", zi6Var2.H);
                                        bundle.putString("phoneHash", zi6Var2.I);
                                        bundle.putString("code", tL_auth_signIn2.phone_code);
                                        xk6Var.I1(5, true, bundle, false);
                                    } else {
                                        xk6Var.B1((TLRPC.TL_auth_authorization) tLObject2, false);
                                    }
                                } else if (tL_error2.text.contains("SESSION_PASSWORD_NEEDED")) {
                                    TL_account.getPassword getpassword = new TL_account.getPassword();
                                    i = ((e) xk6Var).currentAccount;
                                    ConnectionsManager.getInstance(i).sendRequest(getpassword, new ti6(zi6Var2, tL_auth_signIn2, (byte) 1), 10);
                                    zi6Var2.q();
                                } else {
                                    zi6Var2.S = false;
                                    if (b2 != 3) {
                                        if (tL_error2.text.contains("PHONE_NUMBER_INVALID")) {
                                            xk6Var.y1(ue6.M0(2131745790, null), ue6.M0(2131748925, "InvalidPhoneNumber"));
                                        } else if (!tL_error2.text.contains("PHONE_CODE_EMPTY") && !tL_error2.text.contains("PHONE_CODE_INVALID")) {
                                            if (tL_error2.text.contains("PHONE_CODE_EXPIRED")) {
                                                zi6Var2.c(true);
                                                xk6Var.I1(0, true, null, true);
                                                xk6Var.y1(ue6.M0(2131745790, null), ue6.M0(2131751978, "CodeExpired"));
                                            } else if (tL_error2.text.startsWith("FLOOD_WAIT")) {
                                                xk6Var.y1(ue6.M0(2131745790, null), ue6.M0(2131750639, "FloodWait"));
                                            } else {
                                                String M0 = ue6.M0(2131745790, null);
                                                xk6Var.y1(M0, ue6.M0(2131751062, "ErrorOccurred") + "\n" + tL_error2.text);
                                            }
                                        } else {
                                            zi6Var2.r(false);
                                            l7Var.post(new xi6(zi6Var2, (byte) 0));
                                            return;
                                        }
                                        l7Var.setText("");
                                        l7Var.requestFocus();
                                        return;
                                    }
                                    return;
                                }
                                if (b2 == 3) {
                                    gl.U();
                                    gl.y3(false);
                                    return;
                                }
                                return;
                            default:
                                zi6Var2.S = false;
                                xk6 xk6Var2 = zi6Var2.b0;
                                xk6Var2.J1(false, true);
                                if (tL_error2 == null) {
                                    TL_account.Password password = (TL_account.Password) tLObject2;
                                    if (!TwoStepVerificationActivity.a0(password, true)) {
                                        ij.u0(xk6Var2.getParentActivity(), ue6.M0(2131743467, "UpdateAppAlert"), true);
                                        return;
                                    }
                                    Bundle bundle2 = new Bundle();
                                    SerializedData serializedData = new SerializedData(password.getObjectSize());
                                    password.serializeToStream(serializedData);
                                    bundle2.putString("password", Utilities.f(serializedData.toByteArray()));
                                    bundle2.putString("phoneFormated", zi6Var2.H);
                                    bundle2.putString("phoneHash", zi6Var2.I);
                                    bundle2.putString("code", tL_auth_signIn2.phone_code);
                                    xk6Var2.I1(6, true, bundle2, false);
                                    return;
                                }
                                xk6Var2.y1(ue6.M0(2131745790, null), tL_error2.text);
                                return;
                        }
                    }
                });
                return;
            default:
                final zi6 zi6Var2 = this.b;
                final TLRPC.TL_auth_signIn tL_auth_signIn2 = this.c;
                gl.d3(new Runnable() {
                    @Override
                    public final void run() {
                        int i;
                        byte b = r5;
                        TLRPC.TL_auth_signIn tL_auth_signIn22 = tL_auth_signIn2;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        zi6 zi6Var22 = zi6Var2;
                        switch (b) {
                            case 0:
                                byte b2 = zi6Var22.a;
                                l7 l7Var = zi6Var22.c;
                                xk6 xk6Var = zi6Var22.b0;
                                xk6Var.x1(false, true);
                                if (tL_error2 == null) {
                                    zi6Var22.S = false;
                                    xk6Var.J1(false, true);
                                    zi6Var22.q();
                                    if (tLObject2 instanceof TLRPC.TL_auth_authorizationSignUpRequired) {
                                        TLRPC.TL_help_termsOfService tL_help_termsOfService = ((TLRPC.TL_auth_authorizationSignUpRequired) tLObject2).terms_of_service;
                                        if (tL_help_termsOfService != null) {
                                            xk6Var.s0 = tL_help_termsOfService;
                                        }
                                        Bundle bundle = new Bundle();
                                        bundle.putString("phoneFormated", zi6Var22.H);
                                        bundle.putString("phoneHash", zi6Var22.I);
                                        bundle.putString("code", tL_auth_signIn22.phone_code);
                                        xk6Var.I1(5, true, bundle, false);
                                    } else {
                                        xk6Var.B1((TLRPC.TL_auth_authorization) tLObject2, false);
                                    }
                                } else if (tL_error2.text.contains("SESSION_PASSWORD_NEEDED")) {
                                    TL_account.getPassword getpassword = new TL_account.getPassword();
                                    i = ((e) xk6Var).currentAccount;
                                    ConnectionsManager.getInstance(i).sendRequest(getpassword, new ti6(zi6Var22, tL_auth_signIn22, (byte) 1), 10);
                                    zi6Var22.q();
                                } else {
                                    zi6Var22.S = false;
                                    if (b2 != 3) {
                                        if (tL_error2.text.contains("PHONE_NUMBER_INVALID")) {
                                            xk6Var.y1(ue6.M0(2131745790, null), ue6.M0(2131748925, "InvalidPhoneNumber"));
                                        } else if (!tL_error2.text.contains("PHONE_CODE_EMPTY") && !tL_error2.text.contains("PHONE_CODE_INVALID")) {
                                            if (tL_error2.text.contains("PHONE_CODE_EXPIRED")) {
                                                zi6Var22.c(true);
                                                xk6Var.I1(0, true, null, true);
                                                xk6Var.y1(ue6.M0(2131745790, null), ue6.M0(2131751978, "CodeExpired"));
                                            } else if (tL_error2.text.startsWith("FLOOD_WAIT")) {
                                                xk6Var.y1(ue6.M0(2131745790, null), ue6.M0(2131750639, "FloodWait"));
                                            } else {
                                                String M0 = ue6.M0(2131745790, null);
                                                xk6Var.y1(M0, ue6.M0(2131751062, "ErrorOccurred") + "\n" + tL_error2.text);
                                            }
                                        } else {
                                            zi6Var22.r(false);
                                            l7Var.post(new xi6(zi6Var22, (byte) 0));
                                            return;
                                        }
                                        l7Var.setText("");
                                        l7Var.requestFocus();
                                        return;
                                    }
                                    return;
                                }
                                if (b2 == 3) {
                                    gl.U();
                                    gl.y3(false);
                                    return;
                                }
                                return;
                            default:
                                zi6Var22.S = false;
                                xk6 xk6Var2 = zi6Var22.b0;
                                xk6Var2.J1(false, true);
                                if (tL_error2 == null) {
                                    TL_account.Password password = (TL_account.Password) tLObject2;
                                    if (!TwoStepVerificationActivity.a0(password, true)) {
                                        ij.u0(xk6Var2.getParentActivity(), ue6.M0(2131743467, "UpdateAppAlert"), true);
                                        return;
                                    }
                                    Bundle bundle2 = new Bundle();
                                    SerializedData serializedData = new SerializedData(password.getObjectSize());
                                    password.serializeToStream(serializedData);
                                    bundle2.putString("password", Utilities.f(serializedData.toByteArray()));
                                    bundle2.putString("phoneFormated", zi6Var22.H);
                                    bundle2.putString("phoneHash", zi6Var22.I);
                                    bundle2.putString("code", tL_auth_signIn22.phone_code);
                                    xk6Var2.I1(6, true, bundle2, false);
                                    return;
                                }
                                xk6Var2.y1(ue6.M0(2131745790, null), tL_error2.text);
                                return;
                        }
                    }
                });
                return;
        }
    }
}
