package defpackage;

import android.os.Bundle;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tlgen.TLMethod_account_getPassword;
import org.telegram.tlgen.TLMethod_auth_signIn;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.TwoStepVerificationActivity;
public final class sn6 implements RequestDelegate {
    public final byte a;
    public final fo6 b;
    public final TLMethod_auth_signIn c;

    public sn6(fo6 fo6Var, TLMethod_auth_signIn tLMethod_auth_signIn, byte b) {
        this.a = b;
        this.b = fo6Var;
        this.c = tLMethod_auth_signIn;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                final fo6 fo6Var = this.b;
                final TLMethod_auth_signIn tLMethod_auth_signIn = this.c;
                bm.g3(new Runnable() {
                    @Override
                    public final void run() {
                        int i;
                        int i2;
                        int i3;
                        int i4;
                        byte b = r5;
                        TLMethod_auth_signIn tLMethod_auth_signIn2 = tLMethod_auth_signIn;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        final fo6 fo6Var2 = fo6Var;
                        switch (b) {
                            case 0:
                                byte b2 = fo6Var2.i0;
                                cp6 cp6Var = fo6Var2.v0;
                                fo6Var2.z(false);
                                if (tL_error2 == null) {
                                    fo6Var2.g0 = false;
                                    cp6Var.U1(false, true);
                                    fo6Var2.t();
                                    fo6Var2.s();
                                    if (tLObject2 instanceof TLRPC.TL_auth_authorizationSignUpRequired) {
                                        TLRPC.TL_auth_authorizationSignUpRequired tL_auth_authorizationSignUpRequired = (TLRPC.TL_auth_authorizationSignUpRequired) tLObject2;
                                        cp6Var.s0 = tL_auth_authorizationSignUpRequired.sim_check_required;
                                        TLRPC.TL_help_termsOfService tL_help_termsOfService = tL_auth_authorizationSignUpRequired.terms_of_service;
                                        if (tL_help_termsOfService != null) {
                                            cp6Var.v0 = tL_help_termsOfService;
                                        }
                                        final Bundle bundle = new Bundle();
                                        bundle.putString("phoneFormated", fo6Var2.d);
                                        bundle.putString("phoneHash", fo6Var2.c);
                                        bundle.putString("code", tLMethod_auth_signIn2.phone_code);
                                        bundle.putBoolean("autoCodeEntry", tLMethod_auth_signIn2.auto_code_entry);
                                        fo6Var2.o(new Runnable() {
                                            @Override
                                            public final void run() {
                                                byte b3 = r3;
                                                Bundle bundle2 = bundle;
                                                fo6 fo6Var3 = fo6Var2;
                                                switch (b3) {
                                                    case 0:
                                                        fo6Var3.v0.T1(5, true, bundle2, false);
                                                        return;
                                                    default:
                                                        fo6Var3.v0.T1(6, true, bundle2, false);
                                                        return;
                                                }
                                            }
                                        });
                                    } else {
                                        fo6Var2.o(new n86(fo6Var2, tLObject2, (byte) 24));
                                    }
                                } else {
                                    String str = tL_error2.text;
                                    fo6Var2.h0 = str;
                                    if (str.contains("SESSION_PASSWORD_NEEDED")) {
                                        TLMethod_account_getPassword tLMethod_account_getPassword = new TLMethod_account_getPassword();
                                        i4 = ((e) cp6Var).currentAccount;
                                        ConnectionsManager.getInstance(i4).sendRequest(tLMethod_account_getPassword, new sn6(fo6Var2, tLMethod_auth_signIn2, (byte) 1), 10);
                                        fo6Var2.t();
                                        fo6Var2.s();
                                    } else {
                                        fo6Var2.g0 = false;
                                        cp6Var.U1(false, true);
                                        if ((b2 == 3 && ((i3 = fo6Var2.j0) == 4 || i3 == 2 || i3 == 17 || i3 == 16)) || ((b2 == 2 && ((i2 = fo6Var2.j0) == 4 || i2 == 3)) || (b2 == 4 && ((i = fo6Var2.j0) == 2 || i == 17 || i == 16)))) {
                                            fo6Var2.r();
                                        }
                                        if (b2 == 15) {
                                            xw7.e().a(fo6Var2, 266);
                                        } else if (b2 == 2) {
                                            bm.C3(true);
                                            xw7.e().a(fo6Var2, 266);
                                        } else if (b2 == 3) {
                                            bm.B3(true);
                                            xw7.e().a(fo6Var2, 267);
                                            bm.g3(new fp3((byte) 28));
                                        }
                                        fo6Var2.f0 = true;
                                        if (b2 != 3) {
                                            if (tL_error2.text.contains("PHONE_NUMBER_INVALID")) {
                                                cp6Var.I1(wi6.M0(2131745660, null), wi6.M0(2131748851, "InvalidPhoneNumber"));
                                            } else if (!tL_error2.text.contains("PHONE_CODE_EMPTY") && !tL_error2.text.contains("PHONE_CODE_INVALID")) {
                                                if (tL_error2.text.contains("PHONE_CODE_EXPIRED")) {
                                                    fo6Var2.c(true);
                                                    cp6Var.T1(0, true, null, true);
                                                    cp6Var.I1(wi6.M0(2131745660, null), wi6.M0(2131751977, "CodeExpired"));
                                                } else if (tL_error2.text.startsWith("FLOOD_WAIT")) {
                                                    cp6Var.I1(wi6.M0(2131745660, null), wi6.M0(2131750638, "FloodWait"));
                                                } else {
                                                    cp6Var.I1(wi6.M0(2131745660, null), wi6.M0(2131751061, "ErrorOccurred") + "\n" + tL_error2.text);
                                                }
                                            } else {
                                                fo6Var2.y();
                                                return;
                                            }
                                            int i5 = 0;
                                            while (true) {
                                                lm2 lm2Var = fo6Var2.f;
                                                ym2[] ym2VarArr = lm2Var.f;
                                                if (i5 < ym2VarArr.length) {
                                                    ym2VarArr[i5].setText("");
                                                    i5++;
                                                } else {
                                                    lm2Var.e = false;
                                                    ym2VarArr[0].requestFocus();
                                                    return;
                                                }
                                            }
                                        } else {
                                            return;
                                        }
                                    }
                                }
                                if (b2 == 3) {
                                    bm.U();
                                    bm.B3(false);
                                    return;
                                }
                                return;
                            default:
                                fo6Var2.g0 = false;
                                cp6 cp6Var2 = fo6Var2.v0;
                                cp6Var2.U1(false, true);
                                if (tL_error2 == null) {
                                    TL_account.Password password = (TL_account.Password) tLObject2;
                                    if (!TwoStepVerificationActivity.b0(password, true)) {
                                        dk.u0(cp6Var2.getParentActivity(), wi6.M0(2131743297, "UpdateAppAlert"), true);
                                        return;
                                    }
                                    final Bundle bundle2 = new Bundle();
                                    SerializedData serializedData = new SerializedData(password.getObjectSize());
                                    password.serializeToStream(serializedData);
                                    bundle2.putString("password", Utilities.f(serializedData.toByteArray()));
                                    bundle2.putString("phoneFormated", fo6Var2.d);
                                    bundle2.putString("phoneHash", fo6Var2.c);
                                    bundle2.putString("code", tLMethod_auth_signIn2.phone_code);
                                    fo6Var2.o(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b3 = r3;
                                            Bundle bundle22 = bundle2;
                                            fo6 fo6Var3 = fo6Var2;
                                            switch (b3) {
                                                case 0:
                                                    fo6Var3.v0.T1(5, true, bundle22, false);
                                                    return;
                                                default:
                                                    fo6Var3.v0.T1(6, true, bundle22, false);
                                                    return;
                                            }
                                        }
                                    });
                                    return;
                                }
                                cp6Var2.I1(wi6.M0(2131745660, null), tL_error2.text);
                                return;
                        }
                    }
                });
                return;
            default:
                final fo6 fo6Var2 = this.b;
                final TLMethod_auth_signIn tLMethod_auth_signIn2 = this.c;
                bm.g3(new Runnable() {
                    @Override
                    public final void run() {
                        int i;
                        int i2;
                        int i3;
                        int i4;
                        byte b = r5;
                        TLMethod_auth_signIn tLMethod_auth_signIn22 = tLMethod_auth_signIn2;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        final fo6 fo6Var22 = fo6Var2;
                        switch (b) {
                            case 0:
                                byte b2 = fo6Var22.i0;
                                cp6 cp6Var = fo6Var22.v0;
                                fo6Var22.z(false);
                                if (tL_error2 == null) {
                                    fo6Var22.g0 = false;
                                    cp6Var.U1(false, true);
                                    fo6Var22.t();
                                    fo6Var22.s();
                                    if (tLObject2 instanceof TLRPC.TL_auth_authorizationSignUpRequired) {
                                        TLRPC.TL_auth_authorizationSignUpRequired tL_auth_authorizationSignUpRequired = (TLRPC.TL_auth_authorizationSignUpRequired) tLObject2;
                                        cp6Var.s0 = tL_auth_authorizationSignUpRequired.sim_check_required;
                                        TLRPC.TL_help_termsOfService tL_help_termsOfService = tL_auth_authorizationSignUpRequired.terms_of_service;
                                        if (tL_help_termsOfService != null) {
                                            cp6Var.v0 = tL_help_termsOfService;
                                        }
                                        final Bundle bundle = new Bundle();
                                        bundle.putString("phoneFormated", fo6Var22.d);
                                        bundle.putString("phoneHash", fo6Var22.c);
                                        bundle.putString("code", tLMethod_auth_signIn22.phone_code);
                                        bundle.putBoolean("autoCodeEntry", tLMethod_auth_signIn22.auto_code_entry);
                                        fo6Var22.o(new Runnable() {
                                            @Override
                                            public final void run() {
                                                byte b3 = r3;
                                                Bundle bundle22 = bundle;
                                                fo6 fo6Var3 = fo6Var22;
                                                switch (b3) {
                                                    case 0:
                                                        fo6Var3.v0.T1(5, true, bundle22, false);
                                                        return;
                                                    default:
                                                        fo6Var3.v0.T1(6, true, bundle22, false);
                                                        return;
                                                }
                                            }
                                        });
                                    } else {
                                        fo6Var22.o(new n86(fo6Var22, tLObject2, (byte) 24));
                                    }
                                } else {
                                    String str = tL_error2.text;
                                    fo6Var22.h0 = str;
                                    if (str.contains("SESSION_PASSWORD_NEEDED")) {
                                        TLMethod_account_getPassword tLMethod_account_getPassword = new TLMethod_account_getPassword();
                                        i4 = ((e) cp6Var).currentAccount;
                                        ConnectionsManager.getInstance(i4).sendRequest(tLMethod_account_getPassword, new sn6(fo6Var22, tLMethod_auth_signIn22, (byte) 1), 10);
                                        fo6Var22.t();
                                        fo6Var22.s();
                                    } else {
                                        fo6Var22.g0 = false;
                                        cp6Var.U1(false, true);
                                        if ((b2 == 3 && ((i3 = fo6Var22.j0) == 4 || i3 == 2 || i3 == 17 || i3 == 16)) || ((b2 == 2 && ((i2 = fo6Var22.j0) == 4 || i2 == 3)) || (b2 == 4 && ((i = fo6Var22.j0) == 2 || i == 17 || i == 16)))) {
                                            fo6Var22.r();
                                        }
                                        if (b2 == 15) {
                                            xw7.e().a(fo6Var22, 266);
                                        } else if (b2 == 2) {
                                            bm.C3(true);
                                            xw7.e().a(fo6Var22, 266);
                                        } else if (b2 == 3) {
                                            bm.B3(true);
                                            xw7.e().a(fo6Var22, 267);
                                            bm.g3(new fp3((byte) 28));
                                        }
                                        fo6Var22.f0 = true;
                                        if (b2 != 3) {
                                            if (tL_error2.text.contains("PHONE_NUMBER_INVALID")) {
                                                cp6Var.I1(wi6.M0(2131745660, null), wi6.M0(2131748851, "InvalidPhoneNumber"));
                                            } else if (!tL_error2.text.contains("PHONE_CODE_EMPTY") && !tL_error2.text.contains("PHONE_CODE_INVALID")) {
                                                if (tL_error2.text.contains("PHONE_CODE_EXPIRED")) {
                                                    fo6Var22.c(true);
                                                    cp6Var.T1(0, true, null, true);
                                                    cp6Var.I1(wi6.M0(2131745660, null), wi6.M0(2131751977, "CodeExpired"));
                                                } else if (tL_error2.text.startsWith("FLOOD_WAIT")) {
                                                    cp6Var.I1(wi6.M0(2131745660, null), wi6.M0(2131750638, "FloodWait"));
                                                } else {
                                                    cp6Var.I1(wi6.M0(2131745660, null), wi6.M0(2131751061, "ErrorOccurred") + "\n" + tL_error2.text);
                                                }
                                            } else {
                                                fo6Var22.y();
                                                return;
                                            }
                                            int i5 = 0;
                                            while (true) {
                                                lm2 lm2Var = fo6Var22.f;
                                                ym2[] ym2VarArr = lm2Var.f;
                                                if (i5 < ym2VarArr.length) {
                                                    ym2VarArr[i5].setText("");
                                                    i5++;
                                                } else {
                                                    lm2Var.e = false;
                                                    ym2VarArr[0].requestFocus();
                                                    return;
                                                }
                                            }
                                        } else {
                                            return;
                                        }
                                    }
                                }
                                if (b2 == 3) {
                                    bm.U();
                                    bm.B3(false);
                                    return;
                                }
                                return;
                            default:
                                fo6Var22.g0 = false;
                                cp6 cp6Var2 = fo6Var22.v0;
                                cp6Var2.U1(false, true);
                                if (tL_error2 == null) {
                                    TL_account.Password password = (TL_account.Password) tLObject2;
                                    if (!TwoStepVerificationActivity.b0(password, true)) {
                                        dk.u0(cp6Var2.getParentActivity(), wi6.M0(2131743297, "UpdateAppAlert"), true);
                                        return;
                                    }
                                    final Bundle bundle2 = new Bundle();
                                    SerializedData serializedData = new SerializedData(password.getObjectSize());
                                    password.serializeToStream(serializedData);
                                    bundle2.putString("password", Utilities.f(serializedData.toByteArray()));
                                    bundle2.putString("phoneFormated", fo6Var22.d);
                                    bundle2.putString("phoneHash", fo6Var22.c);
                                    bundle2.putString("code", tLMethod_auth_signIn22.phone_code);
                                    fo6Var22.o(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b3 = r3;
                                            Bundle bundle22 = bundle2;
                                            fo6 fo6Var3 = fo6Var22;
                                            switch (b3) {
                                                case 0:
                                                    fo6Var3.v0.T1(5, true, bundle22, false);
                                                    return;
                                                default:
                                                    fo6Var3.v0.T1(6, true, bundle22, false);
                                                    return;
                                            }
                                        }
                                    });
                                    return;
                                }
                                cp6Var2.I1(wi6.M0(2131745660, null), tL_error2.text);
                                return;
                        }
                    }
                });
                return;
        }
    }
}
