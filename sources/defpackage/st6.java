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
public final class st6 implements RequestDelegate {
    public final byte a;
    public final fu6 b;
    public final TLMethod_auth_signIn c;

    public st6(fu6 fu6Var, TLMethod_auth_signIn tLMethod_auth_signIn, byte b) {
        this.a = b;
        this.b = fu6Var;
        this.c = tLMethod_auth_signIn;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                final fu6 fu6Var = this.b;
                final TLMethod_auth_signIn tLMethod_auth_signIn = this.c;
                cn.g3(new Runnable() {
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
                        final fu6 fu6Var2 = fu6Var;
                        switch (b) {
                            case 0:
                                byte b2 = fu6Var2.l0;
                                bv6 bv6Var = fu6Var2.y0;
                                fu6Var2.y(false);
                                if (tL_error2 == null) {
                                    fu6Var2.j0 = false;
                                    bv6Var.b2(false, true);
                                    fu6Var2.t();
                                    fu6Var2.s();
                                    if (tLObject2 instanceof TLRPC.TL_auth_authorizationSignUpRequired) {
                                        TLRPC.TL_auth_authorizationSignUpRequired tL_auth_authorizationSignUpRequired = (TLRPC.TL_auth_authorizationSignUpRequired) tLObject2;
                                        bv6Var.v0 = tL_auth_authorizationSignUpRequired.sim_check_required;
                                        TLRPC.TL_help_termsOfService tL_help_termsOfService = tL_auth_authorizationSignUpRequired.terms_of_service;
                                        if (tL_help_termsOfService != null) {
                                            bv6Var.y0 = tL_help_termsOfService;
                                        }
                                        final Bundle bundle = new Bundle();
                                        bundle.putString("phoneFormated", fu6Var2.d);
                                        bundle.putString("phoneHash", fu6Var2.c);
                                        bundle.putString("code", tLMethod_auth_signIn2.phone_code);
                                        bundle.putBoolean("autoCodeEntry", tLMethod_auth_signIn2.auto_code_entry);
                                        fu6Var2.o(new Runnable() {
                                            @Override
                                            public final void run() {
                                                byte b3 = r3;
                                                Bundle bundle2 = bundle;
                                                fu6 fu6Var3 = fu6Var2;
                                                switch (b3) {
                                                    case 0:
                                                        fu6Var3.y0.a2(5, true, bundle2, false);
                                                        return;
                                                    default:
                                                        fu6Var3.y0.a2(6, true, bundle2, false);
                                                        return;
                                                }
                                            }
                                        });
                                    } else {
                                        fu6Var2.o(new ht6(fu6Var2, tLObject2, (byte) 2));
                                    }
                                } else {
                                    String str = tL_error2.text;
                                    fu6Var2.k0 = str;
                                    if (str.contains("SESSION_PASSWORD_NEEDED")) {
                                        TLMethod_account_getPassword tLMethod_account_getPassword = new TLMethod_account_getPassword();
                                        i4 = ((e) bv6Var).currentAccount;
                                        ConnectionsManager.getInstance(i4).sendRequest(tLMethod_account_getPassword, new st6(fu6Var2, tLMethod_auth_signIn2, (byte) 1), 10);
                                        fu6Var2.t();
                                        fu6Var2.s();
                                    } else {
                                        fu6Var2.j0 = false;
                                        bv6Var.b2(false, true);
                                        if ((b2 == 3 && ((i3 = fu6Var2.m0) == 4 || i3 == 2 || i3 == 17 || i3 == 16)) || ((b2 == 2 && ((i2 = fu6Var2.m0) == 4 || i2 == 3)) || (b2 == 4 && ((i = fu6Var2.m0) == 2 || i == 17 || i == 16)))) {
                                            fu6Var2.r();
                                        }
                                        if (b2 == 15) {
                                            v28.e().a(fu6Var2, 267);
                                        } else if (b2 == 2) {
                                            cn.C3(true);
                                            v28.e().a(fu6Var2, 267);
                                        } else if (b2 == 3) {
                                            cn.B3(true);
                                            v28.e().a(fu6Var2, 268);
                                            cn.g3(new vs3((byte) 28));
                                        }
                                        fu6Var2.i0 = true;
                                        if (b2 != 3) {
                                            if (tL_error2.text.contains("PHONE_NUMBER_INVALID")) {
                                                bv6Var.P1(uo6.M0(2131745632, null), uo6.M0(2131748821, "InvalidPhoneNumber"));
                                            } else if (!tL_error2.text.contains("PHONE_CODE_EMPTY") && !tL_error2.text.contains("PHONE_CODE_INVALID")) {
                                                if (tL_error2.text.contains("PHONE_CODE_EXPIRED")) {
                                                    fu6Var2.c(true);
                                                    bv6Var.a2(0, true, null, true);
                                                    bv6Var.P1(uo6.M0(2131745632, null), uo6.M0(2131751944, "CodeExpired"));
                                                } else if (tL_error2.text.startsWith("FLOOD_WAIT")) {
                                                    bv6Var.P1(uo6.M0(2131745632, null), uo6.M0(2131750605, "FloodWait"));
                                                } else {
                                                    bv6Var.P1(uo6.M0(2131745632, null), uo6.M0(2131751028, "ErrorOccurred") + "\n" + tL_error2.text);
                                                }
                                            } else {
                                                fu6Var2.x();
                                                return;
                                            }
                                            int i5 = 0;
                                            while (true) {
                                                po2 po2Var = fu6Var2.f;
                                                cp2[] cp2VarArr = po2Var.f;
                                                if (i5 < cp2VarArr.length) {
                                                    cp2VarArr[i5].setText("");
                                                    i5++;
                                                } else {
                                                    po2Var.e = false;
                                                    cp2VarArr[0].requestFocus();
                                                    return;
                                                }
                                            }
                                        } else {
                                            return;
                                        }
                                    }
                                }
                                if (b2 == 3) {
                                    cn.U();
                                    cn.B3(false);
                                    return;
                                }
                                return;
                            default:
                                fu6Var2.j0 = false;
                                bv6 bv6Var2 = fu6Var2.y0;
                                bv6Var2.b2(false, true);
                                if (tL_error2 == null) {
                                    TL_account.Password password = (TL_account.Password) tLObject2;
                                    if (!TwoStepVerificationActivity.i0(password, true)) {
                                        el.u0(bv6Var2.getParentActivity(), uo6.M0(2131743269, "UpdateAppAlert"), true);
                                        return;
                                    }
                                    final Bundle bundle2 = new Bundle();
                                    SerializedData serializedData = new SerializedData(password.getObjectSize());
                                    password.serializeToStream(serializedData);
                                    bundle2.putString("password", Utilities.f(serializedData.toByteArray()));
                                    bundle2.putString("phoneFormated", fu6Var2.d);
                                    bundle2.putString("phoneHash", fu6Var2.c);
                                    bundle2.putString("code", tLMethod_auth_signIn2.phone_code);
                                    fu6Var2.o(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b3 = r3;
                                            Bundle bundle22 = bundle2;
                                            fu6 fu6Var3 = fu6Var2;
                                            switch (b3) {
                                                case 0:
                                                    fu6Var3.y0.a2(5, true, bundle22, false);
                                                    return;
                                                default:
                                                    fu6Var3.y0.a2(6, true, bundle22, false);
                                                    return;
                                            }
                                        }
                                    });
                                    return;
                                }
                                bv6Var2.P1(uo6.M0(2131745632, null), tL_error2.text);
                                return;
                        }
                    }
                });
                return;
            default:
                final fu6 fu6Var2 = this.b;
                final TLMethod_auth_signIn tLMethod_auth_signIn2 = this.c;
                cn.g3(new Runnable() {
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
                        final fu6 fu6Var22 = fu6Var2;
                        switch (b) {
                            case 0:
                                byte b2 = fu6Var22.l0;
                                bv6 bv6Var = fu6Var22.y0;
                                fu6Var22.y(false);
                                if (tL_error2 == null) {
                                    fu6Var22.j0 = false;
                                    bv6Var.b2(false, true);
                                    fu6Var22.t();
                                    fu6Var22.s();
                                    if (tLObject2 instanceof TLRPC.TL_auth_authorizationSignUpRequired) {
                                        TLRPC.TL_auth_authorizationSignUpRequired tL_auth_authorizationSignUpRequired = (TLRPC.TL_auth_authorizationSignUpRequired) tLObject2;
                                        bv6Var.v0 = tL_auth_authorizationSignUpRequired.sim_check_required;
                                        TLRPC.TL_help_termsOfService tL_help_termsOfService = tL_auth_authorizationSignUpRequired.terms_of_service;
                                        if (tL_help_termsOfService != null) {
                                            bv6Var.y0 = tL_help_termsOfService;
                                        }
                                        final Bundle bundle = new Bundle();
                                        bundle.putString("phoneFormated", fu6Var22.d);
                                        bundle.putString("phoneHash", fu6Var22.c);
                                        bundle.putString("code", tLMethod_auth_signIn22.phone_code);
                                        bundle.putBoolean("autoCodeEntry", tLMethod_auth_signIn22.auto_code_entry);
                                        fu6Var22.o(new Runnable() {
                                            @Override
                                            public final void run() {
                                                byte b3 = r3;
                                                Bundle bundle22 = bundle;
                                                fu6 fu6Var3 = fu6Var22;
                                                switch (b3) {
                                                    case 0:
                                                        fu6Var3.y0.a2(5, true, bundle22, false);
                                                        return;
                                                    default:
                                                        fu6Var3.y0.a2(6, true, bundle22, false);
                                                        return;
                                                }
                                            }
                                        });
                                    } else {
                                        fu6Var22.o(new ht6(fu6Var22, tLObject2, (byte) 2));
                                    }
                                } else {
                                    String str = tL_error2.text;
                                    fu6Var22.k0 = str;
                                    if (str.contains("SESSION_PASSWORD_NEEDED")) {
                                        TLMethod_account_getPassword tLMethod_account_getPassword = new TLMethod_account_getPassword();
                                        i4 = ((e) bv6Var).currentAccount;
                                        ConnectionsManager.getInstance(i4).sendRequest(tLMethod_account_getPassword, new st6(fu6Var22, tLMethod_auth_signIn22, (byte) 1), 10);
                                        fu6Var22.t();
                                        fu6Var22.s();
                                    } else {
                                        fu6Var22.j0 = false;
                                        bv6Var.b2(false, true);
                                        if ((b2 == 3 && ((i3 = fu6Var22.m0) == 4 || i3 == 2 || i3 == 17 || i3 == 16)) || ((b2 == 2 && ((i2 = fu6Var22.m0) == 4 || i2 == 3)) || (b2 == 4 && ((i = fu6Var22.m0) == 2 || i == 17 || i == 16)))) {
                                            fu6Var22.r();
                                        }
                                        if (b2 == 15) {
                                            v28.e().a(fu6Var22, 267);
                                        } else if (b2 == 2) {
                                            cn.C3(true);
                                            v28.e().a(fu6Var22, 267);
                                        } else if (b2 == 3) {
                                            cn.B3(true);
                                            v28.e().a(fu6Var22, 268);
                                            cn.g3(new vs3((byte) 28));
                                        }
                                        fu6Var22.i0 = true;
                                        if (b2 != 3) {
                                            if (tL_error2.text.contains("PHONE_NUMBER_INVALID")) {
                                                bv6Var.P1(uo6.M0(2131745632, null), uo6.M0(2131748821, "InvalidPhoneNumber"));
                                            } else if (!tL_error2.text.contains("PHONE_CODE_EMPTY") && !tL_error2.text.contains("PHONE_CODE_INVALID")) {
                                                if (tL_error2.text.contains("PHONE_CODE_EXPIRED")) {
                                                    fu6Var22.c(true);
                                                    bv6Var.a2(0, true, null, true);
                                                    bv6Var.P1(uo6.M0(2131745632, null), uo6.M0(2131751944, "CodeExpired"));
                                                } else if (tL_error2.text.startsWith("FLOOD_WAIT")) {
                                                    bv6Var.P1(uo6.M0(2131745632, null), uo6.M0(2131750605, "FloodWait"));
                                                } else {
                                                    bv6Var.P1(uo6.M0(2131745632, null), uo6.M0(2131751028, "ErrorOccurred") + "\n" + tL_error2.text);
                                                }
                                            } else {
                                                fu6Var22.x();
                                                return;
                                            }
                                            int i5 = 0;
                                            while (true) {
                                                po2 po2Var = fu6Var22.f;
                                                cp2[] cp2VarArr = po2Var.f;
                                                if (i5 < cp2VarArr.length) {
                                                    cp2VarArr[i5].setText("");
                                                    i5++;
                                                } else {
                                                    po2Var.e = false;
                                                    cp2VarArr[0].requestFocus();
                                                    return;
                                                }
                                            }
                                        } else {
                                            return;
                                        }
                                    }
                                }
                                if (b2 == 3) {
                                    cn.U();
                                    cn.B3(false);
                                    return;
                                }
                                return;
                            default:
                                fu6Var22.j0 = false;
                                bv6 bv6Var2 = fu6Var22.y0;
                                bv6Var2.b2(false, true);
                                if (tL_error2 == null) {
                                    TL_account.Password password = (TL_account.Password) tLObject2;
                                    if (!TwoStepVerificationActivity.i0(password, true)) {
                                        el.u0(bv6Var2.getParentActivity(), uo6.M0(2131743269, "UpdateAppAlert"), true);
                                        return;
                                    }
                                    final Bundle bundle2 = new Bundle();
                                    SerializedData serializedData = new SerializedData(password.getObjectSize());
                                    password.serializeToStream(serializedData);
                                    bundle2.putString("password", Utilities.f(serializedData.toByteArray()));
                                    bundle2.putString("phoneFormated", fu6Var22.d);
                                    bundle2.putString("phoneHash", fu6Var22.c);
                                    bundle2.putString("code", tLMethod_auth_signIn22.phone_code);
                                    fu6Var22.o(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b3 = r3;
                                            Bundle bundle22 = bundle2;
                                            fu6 fu6Var3 = fu6Var22;
                                            switch (b3) {
                                                case 0:
                                                    fu6Var3.y0.a2(5, true, bundle22, false);
                                                    return;
                                                default:
                                                    fu6Var3.y0.a2(6, true, bundle22, false);
                                                    return;
                                            }
                                        }
                                    });
                                    return;
                                }
                                bv6Var2.P1(uo6.M0(2131745632, null), tL_error2.text);
                                return;
                        }
                    }
                });
                return;
        }
    }
}
