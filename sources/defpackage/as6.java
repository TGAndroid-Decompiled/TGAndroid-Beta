package defpackage;

import android.os.Bundle;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.TwoStepVerificationActivity;
public final class as6 implements Runnable {
    public final byte a = 0;
    public final js6 b;
    public final TLRPC.TL_error c;
    public final TLObject d;
    public final String e;

    public as6(js6 js6Var, TLRPC.TL_error tL_error, String str, TLObject tLObject) {
        this.b = js6Var;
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
        final js6 js6Var = this.b;
        switch (b) {
            case 0:
                gs6 gs6Var = js6Var.a;
                xu6 xu6Var = js6Var.d0;
                xu6Var.O1(false, true);
                if (tL_error == null) {
                    js6Var.I = false;
                    xu6Var.b2(false, true);
                    final Bundle bundle = new Bundle();
                    bundle.putString("phone", js6Var.M);
                    bundle.putString("ephone", js6Var.N);
                    bundle.putString("phoneFormated", js6Var.P);
                    bundle.putString("phoneHash", js6Var.Q);
                    bundle.putString("code", str);
                    if (tLObject instanceof TLRPC.TL_auth_authorizationSignUpRequired) {
                        TLRPC.TL_auth_authorizationSignUpRequired tL_auth_authorizationSignUpRequired = (TLRPC.TL_auth_authorizationSignUpRequired) tLObject;
                        xu6Var.v0 = tL_auth_authorizationSignUpRequired.sim_check_required;
                        TLRPC.TL_help_termsOfService tL_help_termsOfService = tL_auth_authorizationSignUpRequired.terms_of_service;
                        if (tL_help_termsOfService != null) {
                            xu6Var.y0 = tL_help_termsOfService;
                        }
                        js6Var.n(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r3;
                                Bundle bundle2 = bundle;
                                js6 js6Var2 = js6Var;
                                switch (b2) {
                                    case 0:
                                        js6Var2.d0.a2(5, true, bundle2, false);
                                        return;
                                    default:
                                        js6Var2.d0.a2(6, true, bundle2, false);
                                        return;
                                }
                            }
                        });
                    } else {
                        js6Var.n(new c56(js6Var, tLObject, bundle, (byte) 28));
                    }
                } else if (tL_error.text.contains("SESSION_PASSWORD_NEEDED")) {
                    TLMethod<?> tLMethod = new TLMethod<>();
                    i = ((e) xu6Var).currentAccount;
                    ConnectionsManager.getInstance(i).sendRequest(tLMethod, new yr6(js6Var, str, (byte) 1), 10);
                } else {
                    js6Var.I = false;
                    xu6Var.b2(false, true);
                    if (tL_error.text.contains("EMAIL_ADDRESS_INVALID")) {
                        xu6Var.P1(qo6.M0(2131745632, null), qo6.M0(2131751127, null));
                    } else if (tL_error.text.contains("PHONE_NUMBER_INVALID")) {
                        xu6Var.P1(qo6.M0(2131745632, null), qo6.M0(2131748821, "InvalidPhoneNumber"));
                    } else if (!tL_error.text.contains("CODE_EMPTY") && !tL_error.text.contains("CODE_INVALID") && !tL_error.text.contains("EMAIL_CODE_INVALID") && !tL_error.text.contains("PHONE_CODE_INVALID")) {
                        if (tL_error.text.contains("EMAIL_NOT_ALLOWED")) {
                            xu6Var.P1(qo6.M0(2131745632, null), qo6.M0(2131751123, null));
                        } else if (tL_error.text.contains("EMAIL_TOKEN_INVALID")) {
                            xu6Var.P1(qo6.M0(2131745632, null), qo6.M0(2131751120, null));
                        } else if (tL_error.text.contains("EMAIL_VERIFY_EXPIRED")) {
                            xu6Var.a2(0, true, null, true);
                            xu6Var.P1(qo6.M0(2131745632, null), qo6.M0(2131751944, "CodeExpired"));
                        } else if (tL_error.text.startsWith("FLOOD_WAIT")) {
                            xu6Var.P1(qo6.M0(2131745632, null), qo6.M0(2131750605, "FloodWait"));
                        } else {
                            xu6Var.P1(qo6.M0(2131745632, null), qo6.M0(2131751028, "ErrorOccurred") + "\n" + tL_error.text);
                        }
                    } else {
                        bs6 bs6Var = js6Var.W;
                        hs6 hs6Var = js6Var.U;
                        try {
                            gs6Var.performHapticFeedback(3, 2);
                        } catch (Exception unused) {
                        }
                        int i2 = 0;
                        while (true) {
                            wo2[] wo2VarArr = gs6Var.f;
                            if (i2 < wo2VarArr.length) {
                                wo2VarArr[i2].setText("");
                                gs6Var.f[i2].B(1.0f);
                                i2++;
                            } else {
                                if (hs6Var.getCurrentView() == js6Var.e) {
                                    hs6Var.showNext();
                                    an.Y3(js6Var.h, false, 1.0f, true, true);
                                }
                                gs6Var.f[0].requestFocus();
                                an.F3(10.0f, gs6Var, new bs6(js6Var, (byte) 3));
                                js6Var.removeCallbacks(bs6Var);
                                js6Var.postDelayed(bs6Var, 5000L);
                                js6Var.V = true;
                            }
                        }
                    }
                    if (gs6Var.f != null) {
                        int i3 = 0;
                        while (true) {
                            wo2[] wo2VarArr2 = gs6Var.f;
                            if (i3 < wo2VarArr2.length) {
                                wo2VarArr2[i3].setText("");
                                i3++;
                            } else {
                                wo2VarArr2[0].requestFocus();
                            }
                        }
                    }
                    gs6Var.e = false;
                }
                js6Var.J = null;
                return;
            default:
                js6Var.I = false;
                xu6 xu6Var2 = js6Var.d0;
                xu6Var2.b2(false, true);
                if (tL_error == null) {
                    TL_account.Password password = (TL_account.Password) tLObject;
                    if (!TwoStepVerificationActivity.j0(password, true)) {
                        dl.u0(xu6Var2.getParentActivity(), qo6.M0(2131743269, "UpdateAppAlert"), true);
                        return;
                    }
                    final Bundle bundle2 = new Bundle();
                    SerializedData serializedData = new SerializedData(password.getObjectSize());
                    password.serializeToStream(serializedData);
                    bundle2.putString("password", Utilities.f(serializedData.toByteArray()));
                    bundle2.putString("phoneFormated", js6Var.P);
                    bundle2.putString("phoneHash", js6Var.Q);
                    bundle2.putString("code", str);
                    js6Var.n(new Runnable() {
                        @Override
                        public final void run() {
                            byte b2 = r3;
                            Bundle bundle22 = bundle2;
                            js6 js6Var2 = js6Var;
                            switch (b2) {
                                case 0:
                                    js6Var2.d0.a2(5, true, bundle22, false);
                                    return;
                                default:
                                    js6Var2.d0.a2(6, true, bundle22, false);
                                    return;
                            }
                        }
                    });
                    return;
                }
                xu6Var2.P1(qo6.M0(2131745632, null), tL_error.text);
                return;
        }
    }

    public as6(js6 js6Var, TLRPC.TL_error tL_error, TLObject tLObject, String str) {
        this.b = js6Var;
        this.c = tL_error;
        this.d = tLObject;
        this.e = str;
    }
}
