package defpackage;

import android.os.Bundle;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tlgen.TLMethod_account_getPassword;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.TwoStepVerificationActivity;
public final class es6 implements Runnable {
    public final byte a = 0;
    public final ns6 b;
    public final TLRPC.TL_error c;
    public final TLObject d;
    public final String e;

    public es6(ns6 ns6Var, TLRPC.TL_error tL_error, String str, TLObject tLObject) {
        this.b = ns6Var;
        this.c = tL_error;
        this.e = str;
        this.d = tLObject;
    }

    @Override
    public final void run() {
        int i;
        byte b = this.a;
        String str = this.e;
        TLObject tLObject = this.d;
        TLRPC.TL_error tL_error = this.c;
        final ns6 ns6Var = this.b;
        switch (b) {
            case 0:
                ks6 ks6Var = ns6Var.a;
                bv6 bv6Var = ns6Var.d0;
                bv6Var.O1(false, true);
                if (tL_error == null) {
                    ns6Var.I = false;
                    bv6Var.b2(false, true);
                    final Bundle bundle = new Bundle();
                    bundle.putString("phone", ns6Var.M);
                    bundle.putString("ephone", ns6Var.N);
                    bundle.putString("phoneFormated", ns6Var.P);
                    bundle.putString("phoneHash", ns6Var.Q);
                    bundle.putString("code", str);
                    if (tLObject instanceof TLRPC.TL_auth_authorizationSignUpRequired) {
                        TLRPC.TL_auth_authorizationSignUpRequired tL_auth_authorizationSignUpRequired = (TLRPC.TL_auth_authorizationSignUpRequired) tLObject;
                        bv6Var.v0 = tL_auth_authorizationSignUpRequired.sim_check_required;
                        TLRPC.TL_help_termsOfService tL_help_termsOfService = tL_auth_authorizationSignUpRequired.terms_of_service;
                        if (tL_help_termsOfService != null) {
                            bv6Var.y0 = tL_help_termsOfService;
                        }
                        ns6Var.n(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r3;
                                Bundle bundle2 = bundle;
                                ns6 ns6Var2 = ns6Var;
                                switch (b2) {
                                    case 0:
                                        ns6Var2.d0.a2(5, true, bundle2, false);
                                        return;
                                    default:
                                        ns6Var2.d0.a2(6, true, bundle2, false);
                                        return;
                                }
                            }
                        });
                    } else {
                        ns6Var.n(new h56(ns6Var, tLObject, bundle, (byte) 28));
                    }
                } else if (tL_error.text.contains("SESSION_PASSWORD_NEEDED")) {
                    TLMethod_account_getPassword tLMethod_account_getPassword = new TLMethod_account_getPassword();
                    i = ((e) bv6Var).currentAccount;
                    ConnectionsManager.getInstance(i).sendRequest(tLMethod_account_getPassword, new cs6(ns6Var, str, (byte) 1), 10);
                } else {
                    ns6Var.I = false;
                    bv6Var.b2(false, true);
                    if (tL_error.text.contains("EMAIL_ADDRESS_INVALID")) {
                        bv6Var.P1(uo6.M0(2131745632, null), uo6.M0(2131751127, null));
                    } else if (tL_error.text.contains("PHONE_NUMBER_INVALID")) {
                        bv6Var.P1(uo6.M0(2131745632, null), uo6.M0(2131748821, "InvalidPhoneNumber"));
                    } else if (!tL_error.text.contains("CODE_EMPTY") && !tL_error.text.contains("CODE_INVALID") && !tL_error.text.contains("EMAIL_CODE_INVALID") && !tL_error.text.contains("PHONE_CODE_INVALID")) {
                        if (tL_error.text.contains("EMAIL_NOT_ALLOWED")) {
                            bv6Var.P1(uo6.M0(2131745632, null), uo6.M0(2131751123, null));
                        } else if (tL_error.text.contains("EMAIL_TOKEN_INVALID")) {
                            bv6Var.P1(uo6.M0(2131745632, null), uo6.M0(2131751120, null));
                        } else if (tL_error.text.contains("EMAIL_VERIFY_EXPIRED")) {
                            bv6Var.a2(0, true, null, true);
                            bv6Var.P1(uo6.M0(2131745632, null), uo6.M0(2131751944, "CodeExpired"));
                        } else if (tL_error.text.startsWith("FLOOD_WAIT")) {
                            bv6Var.P1(uo6.M0(2131745632, null), uo6.M0(2131750605, "FloodWait"));
                        } else {
                            bv6Var.P1(uo6.M0(2131745632, null), uo6.M0(2131751028, "ErrorOccurred") + "\n" + tL_error.text);
                        }
                    } else {
                        fs6 fs6Var = ns6Var.W;
                        ls6 ls6Var = ns6Var.U;
                        try {
                            ks6Var.performHapticFeedback(3, 2);
                        } catch (Exception unused) {
                        }
                        int i2 = 0;
                        while (true) {
                            cp2[] cp2VarArr = ks6Var.f;
                            if (i2 < cp2VarArr.length) {
                                cp2VarArr[i2].setText("");
                                ks6Var.f[i2].B(1.0f);
                                i2++;
                            } else {
                                if (ls6Var.getCurrentView() == ns6Var.e) {
                                    ls6Var.showNext();
                                    cn.X3(ns6Var.h, false, 1.0f, true, true);
                                }
                                ks6Var.f[0].requestFocus();
                                cn.E3(10.0f, ks6Var, new fs6(ns6Var, (byte) 3));
                                ns6Var.removeCallbacks(fs6Var);
                                ns6Var.postDelayed(fs6Var, 5000L);
                                ns6Var.V = true;
                            }
                        }
                    }
                    if (ks6Var.f != null) {
                        int i3 = 0;
                        while (true) {
                            cp2[] cp2VarArr2 = ks6Var.f;
                            if (i3 < cp2VarArr2.length) {
                                cp2VarArr2[i3].setText("");
                                i3++;
                            } else {
                                cp2VarArr2[0].requestFocus();
                            }
                        }
                    }
                    ks6Var.e = false;
                }
                ns6Var.J = null;
                return;
            default:
                ns6Var.I = false;
                bv6 bv6Var2 = ns6Var.d0;
                bv6Var2.b2(false, true);
                if (tL_error == null) {
                    TL_account.Password password = (TL_account.Password) tLObject;
                    if (!TwoStepVerificationActivity.i0(password, true)) {
                        el.u0(bv6Var2.getParentActivity(), uo6.M0(2131743269, "UpdateAppAlert"), true);
                        return;
                    }
                    final Bundle bundle2 = new Bundle();
                    SerializedData serializedData = new SerializedData(password.getObjectSize());
                    password.serializeToStream(serializedData);
                    bundle2.putString("password", Utilities.f(serializedData.toByteArray()));
                    bundle2.putString("phoneFormated", ns6Var.P);
                    bundle2.putString("phoneHash", ns6Var.Q);
                    bundle2.putString("code", str);
                    ns6Var.n(new Runnable() {
                        @Override
                        public final void run() {
                            byte b2 = r3;
                            Bundle bundle22 = bundle2;
                            ns6 ns6Var2 = ns6Var;
                            switch (b2) {
                                case 0:
                                    ns6Var2.d0.a2(5, true, bundle22, false);
                                    return;
                                default:
                                    ns6Var2.d0.a2(6, true, bundle22, false);
                                    return;
                            }
                        }
                    });
                    return;
                }
                bv6Var2.P1(uo6.M0(2131745632, null), tL_error.text);
                return;
        }
    }

    public es6(ns6 ns6Var, TLRPC.TL_error tL_error, TLObject tLObject, String str) {
        this.b = ns6Var;
        this.c = tL_error;
        this.d = tLObject;
        this.e = str;
    }
}
