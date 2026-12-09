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
public final class jl6 implements RequestDelegate {
    public final byte a;
    public final pl6 b;
    public final TLRPC.TL_auth_signIn c;

    public jl6(pl6 pl6Var, TLRPC.TL_auth_signIn tL_auth_signIn, byte b) {
        this.a = b;
        this.b = pl6Var;
        this.c = tL_auth_signIn;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                final pl6 pl6Var = this.b;
                final TLRPC.TL_auth_signIn tL_auth_signIn = this.c;
                bm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        int i;
                        byte b = r5;
                        TLRPC.TL_auth_signIn tL_auth_signIn2 = tL_auth_signIn;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        pl6 pl6Var2 = pl6Var;
                        switch (b) {
                            case 0:
                                byte b2 = pl6Var2.a;
                                n7 n7Var = pl6Var2.c;
                                nn6 nn6Var = pl6Var2.b0;
                                nn6Var.y1(false, true);
                                if (tL_error2 == null) {
                                    pl6Var2.S = false;
                                    nn6Var.L1(false, true);
                                    pl6Var2.q();
                                    if (tLObject2 instanceof TLRPC.TL_auth_authorizationSignUpRequired) {
                                        TLRPC.TL_help_termsOfService tL_help_termsOfService = ((TLRPC.TL_auth_authorizationSignUpRequired) tLObject2).terms_of_service;
                                        if (tL_help_termsOfService != null) {
                                            nn6Var.u0 = tL_help_termsOfService;
                                        }
                                        Bundle bundle = new Bundle();
                                        bundle.putString("phoneFormated", pl6Var2.H);
                                        bundle.putString("phoneHash", pl6Var2.I);
                                        bundle.putString("code", tL_auth_signIn2.phone_code);
                                        nn6Var.K1(5, true, bundle, false);
                                    } else {
                                        nn6Var.C1((TLRPC.TL_auth_authorization) tLObject2, false);
                                    }
                                } else if (tL_error2.text.contains("SESSION_PASSWORD_NEEDED")) {
                                    TL_account.getPassword getpassword = new TL_account.getPassword();
                                    i = ((e) nn6Var).currentAccount;
                                    ConnectionsManager.getInstance(i).sendRequest(getpassword, new jl6(pl6Var2, tL_auth_signIn2, (byte) 1), 10);
                                    pl6Var2.q();
                                } else {
                                    pl6Var2.S = false;
                                    if (b2 != 3) {
                                        if (tL_error2.text.contains("PHONE_NUMBER_INVALID")) {
                                            nn6Var.z1(kh6.M0(2131745734, null), kh6.M0(2131748917, "InvalidPhoneNumber"));
                                        } else if (!tL_error2.text.contains("PHONE_CODE_EMPTY") && !tL_error2.text.contains("PHONE_CODE_INVALID")) {
                                            if (tL_error2.text.contains("PHONE_CODE_EXPIRED")) {
                                                pl6Var2.c(true);
                                                nn6Var.K1(0, true, null, true);
                                                nn6Var.z1(kh6.M0(2131745734, null), kh6.M0(2131751979, "CodeExpired"));
                                            } else if (tL_error2.text.startsWith("FLOOD_WAIT")) {
                                                nn6Var.z1(kh6.M0(2131745734, null), kh6.M0(2131750640, "FloodWait"));
                                            } else {
                                                String M0 = kh6.M0(2131745734, null);
                                                nn6Var.z1(M0, kh6.M0(2131751063, "ErrorOccurred") + "\n" + tL_error2.text);
                                            }
                                        } else {
                                            pl6Var2.r(false);
                                            n7Var.post(new nl6(pl6Var2, (byte) 0));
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
                                pl6Var2.S = false;
                                nn6 nn6Var2 = pl6Var2.b0;
                                nn6Var2.L1(false, true);
                                if (tL_error2 == null) {
                                    TL_account.Password password = (TL_account.Password) tLObject2;
                                    if (!TwoStepVerificationActivity.b0(password, true)) {
                                        dk.u0(nn6Var2.getParentActivity(), kh6.M0(2131743408, "UpdateAppAlert"), true);
                                        return;
                                    }
                                    Bundle bundle2 = new Bundle();
                                    SerializedData serializedData = new SerializedData(password.getObjectSize());
                                    password.serializeToStream(serializedData);
                                    bundle2.putString("password", Utilities.f(serializedData.toByteArray()));
                                    bundle2.putString("phoneFormated", pl6Var2.H);
                                    bundle2.putString("phoneHash", pl6Var2.I);
                                    bundle2.putString("code", tL_auth_signIn2.phone_code);
                                    nn6Var2.K1(6, true, bundle2, false);
                                    return;
                                }
                                nn6Var2.z1(kh6.M0(2131745734, null), tL_error2.text);
                                return;
                        }
                    }
                });
                return;
            default:
                final pl6 pl6Var2 = this.b;
                final TLRPC.TL_auth_signIn tL_auth_signIn2 = this.c;
                bm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        int i;
                        byte b = r5;
                        TLRPC.TL_auth_signIn tL_auth_signIn22 = tL_auth_signIn2;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        pl6 pl6Var22 = pl6Var2;
                        switch (b) {
                            case 0:
                                byte b2 = pl6Var22.a;
                                n7 n7Var = pl6Var22.c;
                                nn6 nn6Var = pl6Var22.b0;
                                nn6Var.y1(false, true);
                                if (tL_error2 == null) {
                                    pl6Var22.S = false;
                                    nn6Var.L1(false, true);
                                    pl6Var22.q();
                                    if (tLObject2 instanceof TLRPC.TL_auth_authorizationSignUpRequired) {
                                        TLRPC.TL_help_termsOfService tL_help_termsOfService = ((TLRPC.TL_auth_authorizationSignUpRequired) tLObject2).terms_of_service;
                                        if (tL_help_termsOfService != null) {
                                            nn6Var.u0 = tL_help_termsOfService;
                                        }
                                        Bundle bundle = new Bundle();
                                        bundle.putString("phoneFormated", pl6Var22.H);
                                        bundle.putString("phoneHash", pl6Var22.I);
                                        bundle.putString("code", tL_auth_signIn22.phone_code);
                                        nn6Var.K1(5, true, bundle, false);
                                    } else {
                                        nn6Var.C1((TLRPC.TL_auth_authorization) tLObject2, false);
                                    }
                                } else if (tL_error2.text.contains("SESSION_PASSWORD_NEEDED")) {
                                    TL_account.getPassword getpassword = new TL_account.getPassword();
                                    i = ((e) nn6Var).currentAccount;
                                    ConnectionsManager.getInstance(i).sendRequest(getpassword, new jl6(pl6Var22, tL_auth_signIn22, (byte) 1), 10);
                                    pl6Var22.q();
                                } else {
                                    pl6Var22.S = false;
                                    if (b2 != 3) {
                                        if (tL_error2.text.contains("PHONE_NUMBER_INVALID")) {
                                            nn6Var.z1(kh6.M0(2131745734, null), kh6.M0(2131748917, "InvalidPhoneNumber"));
                                        } else if (!tL_error2.text.contains("PHONE_CODE_EMPTY") && !tL_error2.text.contains("PHONE_CODE_INVALID")) {
                                            if (tL_error2.text.contains("PHONE_CODE_EXPIRED")) {
                                                pl6Var22.c(true);
                                                nn6Var.K1(0, true, null, true);
                                                nn6Var.z1(kh6.M0(2131745734, null), kh6.M0(2131751979, "CodeExpired"));
                                            } else if (tL_error2.text.startsWith("FLOOD_WAIT")) {
                                                nn6Var.z1(kh6.M0(2131745734, null), kh6.M0(2131750640, "FloodWait"));
                                            } else {
                                                String M0 = kh6.M0(2131745734, null);
                                                nn6Var.z1(M0, kh6.M0(2131751063, "ErrorOccurred") + "\n" + tL_error2.text);
                                            }
                                        } else {
                                            pl6Var22.r(false);
                                            n7Var.post(new nl6(pl6Var22, (byte) 0));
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
                                pl6Var22.S = false;
                                nn6 nn6Var2 = pl6Var22.b0;
                                nn6Var2.L1(false, true);
                                if (tL_error2 == null) {
                                    TL_account.Password password = (TL_account.Password) tLObject2;
                                    if (!TwoStepVerificationActivity.b0(password, true)) {
                                        dk.u0(nn6Var2.getParentActivity(), kh6.M0(2131743408, "UpdateAppAlert"), true);
                                        return;
                                    }
                                    Bundle bundle2 = new Bundle();
                                    SerializedData serializedData = new SerializedData(password.getObjectSize());
                                    password.serializeToStream(serializedData);
                                    bundle2.putString("password", Utilities.f(serializedData.toByteArray()));
                                    bundle2.putString("phoneFormated", pl6Var22.H);
                                    bundle2.putString("phoneHash", pl6Var22.I);
                                    bundle2.putString("code", tL_auth_signIn22.phone_code);
                                    nn6Var2.K1(6, true, bundle2, false);
                                    return;
                                }
                                nn6Var2.z1(kh6.M0(2131745734, null), tL_error2.text);
                                return;
                        }
                    }
                });
                return;
        }
    }
}
