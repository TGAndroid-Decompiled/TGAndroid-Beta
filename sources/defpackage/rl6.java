package defpackage;

import android.os.Bundle;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.TwoStepVerificationActivity;
public final class rl6 implements Runnable {
    public final byte a = 0;
    public final yl6 b;
    public final TLRPC.TL_error c;
    public final TLObject d;
    public final String e;

    public rl6(yl6 yl6Var, TLRPC.TL_error tL_error, String str, TLObject tLObject) {
        this.b = yl6Var;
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
        final yl6 yl6Var = this.b;
        switch (b) {
            case 0:
                wl6 wl6Var = yl6Var.a;
                lo6 lo6Var = yl6Var.a0;
                lo6Var.z1(false, true);
                if (tL_error == null) {
                    yl6Var.F = false;
                    lo6Var.M1(false, true);
                    final Bundle bundle = new Bundle();
                    bundle.putString("phone", yl6Var.J);
                    bundle.putString("ephone", yl6Var.K);
                    bundle.putString("phoneFormated", yl6Var.M);
                    bundle.putString("phoneHash", yl6Var.N);
                    bundle.putString("code", str);
                    if (tLObject instanceof TLRPC.TL_auth_authorizationSignUpRequired) {
                        TLRPC.TL_help_termsOfService tL_help_termsOfService = ((TLRPC.TL_auth_authorizationSignUpRequired) tLObject).terms_of_service;
                        if (tL_help_termsOfService != null) {
                            lo6Var.u0 = tL_help_termsOfService;
                        }
                        yl6Var.n(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r3;
                                Bundle bundle2 = bundle;
                                yl6 yl6Var2 = yl6Var;
                                switch (b2) {
                                    case 0:
                                        yl6Var2.a0.L1(5, true, bundle2, false);
                                        return;
                                    default:
                                        yl6Var2.a0.L1(6, true, bundle2, false);
                                        return;
                                }
                            }
                        });
                    } else {
                        yl6Var.n(new sz5(yl6Var, tLObject, bundle, (byte) 25));
                    }
                } else if (tL_error.text.contains("SESSION_PASSWORD_NEEDED")) {
                    TL_account.getPassword getpassword = new TL_account.getPassword();
                    i = ((e) lo6Var).currentAccount;
                    ConnectionsManager.getInstance(i).sendRequest(getpassword, new pl6(yl6Var, str, (byte) 1), 10);
                } else {
                    yl6Var.F = false;
                    lo6Var.M1(false, true);
                    if (tL_error.text.contains("EMAIL_ADDRESS_INVALID")) {
                        lo6Var.A1(ii6.M0(2131745710, null), ii6.M0(2131751163, null));
                    } else if (tL_error.text.contains("PHONE_NUMBER_INVALID")) {
                        lo6Var.A1(ii6.M0(2131745710, null), ii6.M0(2131748900, "InvalidPhoneNumber"));
                    } else if (!tL_error.text.contains("CODE_EMPTY") && !tL_error.text.contains("CODE_INVALID") && !tL_error.text.contains("EMAIL_CODE_INVALID") && !tL_error.text.contains("PHONE_CODE_INVALID")) {
                        if (tL_error.text.contains("EMAIL_NOT_ALLOWED")) {
                            lo6Var.A1(ii6.M0(2131745710, null), ii6.M0(2131751159, null));
                        } else if (tL_error.text.contains("EMAIL_TOKEN_INVALID")) {
                            lo6Var.A1(ii6.M0(2131745710, null), ii6.M0(2131751156, null));
                        } else if (tL_error.text.contains("EMAIL_VERIFY_EXPIRED")) {
                            lo6Var.L1(0, true, null, true);
                            lo6Var.A1(ii6.M0(2131745710, null), ii6.M0(2131751980, "CodeExpired"));
                        } else if (tL_error.text.startsWith("FLOOD_WAIT")) {
                            lo6Var.A1(ii6.M0(2131745710, null), ii6.M0(2131750641, "FloodWait"));
                        } else {
                            lo6Var.A1(ii6.M0(2131745710, null), ii6.M0(2131751064, "ErrorOccurred") + "\n" + tL_error.text);
                        }
                    } else {
                        sl6 sl6Var = yl6Var.T;
                        xl6 xl6Var = yl6Var.R;
                        try {
                            wl6Var.performHapticFeedback(3, 2);
                        } catch (Exception unused) {
                        }
                        int i2 = 0;
                        while (true) {
                            zm2[] zm2VarArr = wl6Var.f;
                            if (i2 < zm2VarArr.length) {
                                zm2VarArr[i2].setText("");
                                wl6Var.f[i2].B(1.0f);
                                i2++;
                            } else {
                                if (xl6Var.getCurrentView() == yl6Var.e) {
                                    xl6Var.showNext();
                                    bm.W3(yl6Var.h, false, 1.0f, true, true);
                                }
                                wl6Var.f[0].requestFocus();
                                bm.D3(10.0f, wl6Var, new sl6(yl6Var, (byte) 3));
                                yl6Var.removeCallbacks(sl6Var);
                                yl6Var.postDelayed(sl6Var, 5000L);
                                yl6Var.S = true;
                            }
                        }
                    }
                    if (wl6Var.f != null) {
                        int i3 = 0;
                        while (true) {
                            zm2[] zm2VarArr2 = wl6Var.f;
                            if (i3 < zm2VarArr2.length) {
                                zm2VarArr2[i3].setText("");
                                i3++;
                            } else {
                                zm2VarArr2[0].requestFocus();
                            }
                        }
                    }
                    wl6Var.e = false;
                }
                yl6Var.G = null;
                return;
            default:
                yl6Var.F = false;
                lo6 lo6Var2 = yl6Var.a0;
                lo6Var2.M1(false, true);
                if (tL_error == null) {
                    TL_account.Password password = (TL_account.Password) tLObject;
                    if (!TwoStepVerificationActivity.c0(password, true)) {
                        dk.u0(lo6Var2.getParentActivity(), ii6.M0(2131743378, "UpdateAppAlert"), true);
                        return;
                    }
                    final Bundle bundle2 = new Bundle();
                    SerializedData serializedData = new SerializedData(password.getObjectSize());
                    password.serializeToStream(serializedData);
                    bundle2.putString("password", Utilities.f(serializedData.toByteArray()));
                    bundle2.putString("phoneFormated", yl6Var.M);
                    bundle2.putString("phoneHash", yl6Var.N);
                    bundle2.putString("code", str);
                    yl6Var.n(new Runnable() {
                        @Override
                        public final void run() {
                            byte b2 = r3;
                            Bundle bundle22 = bundle2;
                            yl6 yl6Var2 = yl6Var;
                            switch (b2) {
                                case 0:
                                    yl6Var2.a0.L1(5, true, bundle22, false);
                                    return;
                                default:
                                    yl6Var2.a0.L1(6, true, bundle22, false);
                                    return;
                            }
                        }
                    });
                    return;
                }
                lo6Var2.A1(ii6.M0(2131745710, null), tL_error.text);
                return;
        }
    }

    public rl6(yl6 yl6Var, TLRPC.TL_error tL_error, TLObject tLObject, String str) {
        this.b = yl6Var;
        this.c = tL_error;
        this.d = tLObject;
        this.e = str;
    }
}
