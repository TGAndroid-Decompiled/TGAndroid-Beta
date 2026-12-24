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
public final class hs6 implements Runnable {
    public final byte a = 0;
    public final ps6 b;
    public final TLRPC.TL_error c;
    public final TLObject d;
    public final String e;

    public hs6(ps6 ps6Var, TLRPC.TL_error tL_error, String str, TLObject tLObject) {
        this.b = ps6Var;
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
        final ps6 ps6Var = this.b;
        switch (b) {
            case 0:
                ms6 ms6Var = ps6Var.a;
                ev6 ev6Var = ps6Var.d0;
                ev6Var.O1(false, true);
                if (tL_error == null) {
                    ps6Var.I = false;
                    ev6Var.b2(false, true);
                    final Bundle bundle = new Bundle();
                    bundle.putString("phone", ps6Var.M);
                    bundle.putString("ephone", ps6Var.N);
                    bundle.putString("phoneFormated", ps6Var.P);
                    bundle.putString("phoneHash", ps6Var.Q);
                    bundle.putString("code", str);
                    if (tLObject instanceof TLRPC.TL_auth_authorizationSignUpRequired) {
                        TLRPC.TL_auth_authorizationSignUpRequired tL_auth_authorizationSignUpRequired = (TLRPC.TL_auth_authorizationSignUpRequired) tLObject;
                        ev6Var.v0 = tL_auth_authorizationSignUpRequired.sim_check_required;
                        TLRPC.TL_help_termsOfService tL_help_termsOfService = tL_auth_authorizationSignUpRequired.terms_of_service;
                        if (tL_help_termsOfService != null) {
                            ev6Var.y0 = tL_help_termsOfService;
                        }
                        ps6Var.n(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r3;
                                Bundle bundle2 = bundle;
                                ps6 ps6Var2 = ps6Var;
                                switch (b2) {
                                    case 0:
                                        ps6Var2.d0.a2(5, true, bundle2, false);
                                        return;
                                    default:
                                        ps6Var2.d0.a2(6, true, bundle2, false);
                                        return;
                                }
                            }
                        });
                    } else {
                        ps6Var.n(new k56(ps6Var, tLObject, bundle, (byte) 28));
                    }
                } else if (tL_error.text.contains("SESSION_PASSWORD_NEEDED")) {
                    TLMethod_account_getPassword tLMethod_account_getPassword = new TLMethod_account_getPassword();
                    i = ((e) ev6Var).currentAccount;
                    ConnectionsManager.getInstance(i).sendRequest(tLMethod_account_getPassword, new fs6(ps6Var, str, (byte) 1), 10);
                } else {
                    ps6Var.I = false;
                    ev6Var.b2(false, true);
                    if (tL_error.text.contains("EMAIL_ADDRESS_INVALID")) {
                        ev6Var.P1(xo6.M0(2131745629, null), xo6.M0(2131751127, null));
                    } else if (tL_error.text.contains("PHONE_NUMBER_INVALID")) {
                        ev6Var.P1(xo6.M0(2131745629, null), xo6.M0(2131748818, "InvalidPhoneNumber"));
                    } else if (!tL_error.text.contains("CODE_EMPTY") && !tL_error.text.contains("CODE_INVALID") && !tL_error.text.contains("EMAIL_CODE_INVALID") && !tL_error.text.contains("PHONE_CODE_INVALID")) {
                        if (tL_error.text.contains("EMAIL_NOT_ALLOWED")) {
                            ev6Var.P1(xo6.M0(2131745629, null), xo6.M0(2131751123, null));
                        } else if (tL_error.text.contains("EMAIL_TOKEN_INVALID")) {
                            ev6Var.P1(xo6.M0(2131745629, null), xo6.M0(2131751120, null));
                        } else if (tL_error.text.contains("EMAIL_VERIFY_EXPIRED")) {
                            ev6Var.a2(0, true, null, true);
                            ev6Var.P1(xo6.M0(2131745629, null), xo6.M0(2131751944, "CodeExpired"));
                        } else if (tL_error.text.startsWith("FLOOD_WAIT")) {
                            ev6Var.P1(xo6.M0(2131745629, null), xo6.M0(2131750605, "FloodWait"));
                        } else {
                            ev6Var.P1(xo6.M0(2131745629, null), xo6.M0(2131751028, "ErrorOccurred") + "\n" + tL_error.text);
                        }
                    } else {
                        is6 is6Var = ps6Var.W;
                        ns6 ns6Var = ps6Var.U;
                        try {
                            ms6Var.performHapticFeedback(3, 2);
                        } catch (Exception unused) {
                        }
                        int i2 = 0;
                        while (true) {
                            ep2[] ep2VarArr = ms6Var.f;
                            if (i2 < ep2VarArr.length) {
                                ep2VarArr[i2].setText("");
                                ms6Var.f[i2].B(1.0f);
                                i2++;
                            } else {
                                if (ns6Var.getCurrentView() == ps6Var.e) {
                                    ns6Var.showNext();
                                    cn.X3(ps6Var.h, false, 1.0f, true, true);
                                }
                                ms6Var.f[0].requestFocus();
                                cn.E3(10.0f, ms6Var, new is6(ps6Var, (byte) 3));
                                ps6Var.removeCallbacks(is6Var);
                                ps6Var.postDelayed(is6Var, 5000L);
                                ps6Var.V = true;
                            }
                        }
                    }
                    if (ms6Var.f != null) {
                        int i3 = 0;
                        while (true) {
                            ep2[] ep2VarArr2 = ms6Var.f;
                            if (i3 < ep2VarArr2.length) {
                                ep2VarArr2[i3].setText("");
                                i3++;
                            } else {
                                ep2VarArr2[0].requestFocus();
                            }
                        }
                    }
                    ms6Var.e = false;
                }
                ps6Var.J = null;
                return;
            default:
                ps6Var.I = false;
                ev6 ev6Var2 = ps6Var.d0;
                ev6Var2.b2(false, true);
                if (tL_error == null) {
                    TL_account.Password password = (TL_account.Password) tLObject;
                    if (!TwoStepVerificationActivity.i0(password, true)) {
                        el.u0(ev6Var2.getParentActivity(), xo6.M0(2131743266, "UpdateAppAlert"), true);
                        return;
                    }
                    final Bundle bundle2 = new Bundle();
                    SerializedData serializedData = new SerializedData(password.getObjectSize());
                    password.serializeToStream(serializedData);
                    bundle2.putString("password", Utilities.f(serializedData.toByteArray()));
                    bundle2.putString("phoneFormated", ps6Var.P);
                    bundle2.putString("phoneHash", ps6Var.Q);
                    bundle2.putString("code", str);
                    ps6Var.n(new Runnable() {
                        @Override
                        public final void run() {
                            byte b2 = r3;
                            Bundle bundle22 = bundle2;
                            ps6 ps6Var2 = ps6Var;
                            switch (b2) {
                                case 0:
                                    ps6Var2.d0.a2(5, true, bundle22, false);
                                    return;
                                default:
                                    ps6Var2.d0.a2(6, true, bundle22, false);
                                    return;
                            }
                        }
                    });
                    return;
                }
                ev6Var2.P1(xo6.M0(2131745629, null), tL_error.text);
                return;
        }
    }

    public hs6(ps6 ps6Var, TLRPC.TL_error tL_error, TLObject tLObject, String str) {
        this.b = ps6Var;
        this.c = tL_error;
        this.d = tLObject;
        this.e = str;
    }
}
