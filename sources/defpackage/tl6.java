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
public final class tl6 implements Runnable {
    public final byte a = 0;
    public final am6 b;
    public final TLRPC.TL_error c;
    public final TLObject d;
    public final String e;

    public tl6(am6 am6Var, TLRPC.TL_error tL_error, String str, TLObject tLObject) {
        this.b = am6Var;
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
        final am6 am6Var = this.b;
        switch (b) {
            case 0:
                yl6 yl6Var = am6Var.a;
                no6 no6Var = am6Var.a0;
                no6Var.z1(false, true);
                if (tL_error == null) {
                    am6Var.F = false;
                    no6Var.M1(false, true);
                    final Bundle bundle = new Bundle();
                    bundle.putString("phone", am6Var.J);
                    bundle.putString("ephone", am6Var.K);
                    bundle.putString("phoneFormated", am6Var.M);
                    bundle.putString("phoneHash", am6Var.N);
                    bundle.putString("code", str);
                    if (tLObject instanceof TLRPC.TL_auth_authorizationSignUpRequired) {
                        TLRPC.TL_help_termsOfService tL_help_termsOfService = ((TLRPC.TL_auth_authorizationSignUpRequired) tLObject).terms_of_service;
                        if (tL_help_termsOfService != null) {
                            no6Var.u0 = tL_help_termsOfService;
                        }
                        am6Var.n(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r3;
                                Bundle bundle2 = bundle;
                                am6 am6Var2 = am6Var;
                                switch (b2) {
                                    case 0:
                                        am6Var2.a0.L1(5, true, bundle2, false);
                                        return;
                                    default:
                                        am6Var2.a0.L1(6, true, bundle2, false);
                                        return;
                                }
                            }
                        });
                    } else {
                        am6Var.n(new uz5(am6Var, tLObject, bundle, (byte) 25));
                    }
                } else if (tL_error.text.contains("SESSION_PASSWORD_NEEDED")) {
                    TL_account.getPassword getpassword = new TL_account.getPassword();
                    i = ((e) no6Var).currentAccount;
                    ConnectionsManager.getInstance(i).sendRequest(getpassword, new rl6(am6Var, str, (byte) 1), 10);
                } else {
                    am6Var.F = false;
                    no6Var.M1(false, true);
                    if (tL_error.text.contains("EMAIL_ADDRESS_INVALID")) {
                        no6Var.A1(ki6.M0(2131745710, null), ki6.M0(2131751163, null));
                    } else if (tL_error.text.contains("PHONE_NUMBER_INVALID")) {
                        no6Var.A1(ki6.M0(2131745710, null), ki6.M0(2131748900, "InvalidPhoneNumber"));
                    } else if (!tL_error.text.contains("CODE_EMPTY") && !tL_error.text.contains("CODE_INVALID") && !tL_error.text.contains("EMAIL_CODE_INVALID") && !tL_error.text.contains("PHONE_CODE_INVALID")) {
                        if (tL_error.text.contains("EMAIL_NOT_ALLOWED")) {
                            no6Var.A1(ki6.M0(2131745710, null), ki6.M0(2131751159, null));
                        } else if (tL_error.text.contains("EMAIL_TOKEN_INVALID")) {
                            no6Var.A1(ki6.M0(2131745710, null), ki6.M0(2131751156, null));
                        } else if (tL_error.text.contains("EMAIL_VERIFY_EXPIRED")) {
                            no6Var.L1(0, true, null, true);
                            no6Var.A1(ki6.M0(2131745710, null), ki6.M0(2131751980, "CodeExpired"));
                        } else if (tL_error.text.startsWith("FLOOD_WAIT")) {
                            no6Var.A1(ki6.M0(2131745710, null), ki6.M0(2131750641, "FloodWait"));
                        } else {
                            no6Var.A1(ki6.M0(2131745710, null), ki6.M0(2131751064, "ErrorOccurred") + "\n" + tL_error.text);
                        }
                    } else {
                        ul6 ul6Var = am6Var.T;
                        zl6 zl6Var = am6Var.R;
                        try {
                            yl6Var.performHapticFeedback(3, 2);
                        } catch (Exception unused) {
                        }
                        int i2 = 0;
                        while (true) {
                            zm2[] zm2VarArr = yl6Var.f;
                            if (i2 < zm2VarArr.length) {
                                zm2VarArr[i2].setText("");
                                yl6Var.f[i2].B(1.0f);
                                i2++;
                            } else {
                                if (zl6Var.getCurrentView() == am6Var.e) {
                                    zl6Var.showNext();
                                    bm.W3(am6Var.h, false, 1.0f, true, true);
                                }
                                yl6Var.f[0].requestFocus();
                                bm.D3(10.0f, yl6Var, new ul6(am6Var, (byte) 3));
                                am6Var.removeCallbacks(ul6Var);
                                am6Var.postDelayed(ul6Var, 5000L);
                                am6Var.S = true;
                            }
                        }
                    }
                    if (yl6Var.f != null) {
                        int i3 = 0;
                        while (true) {
                            zm2[] zm2VarArr2 = yl6Var.f;
                            if (i3 < zm2VarArr2.length) {
                                zm2VarArr2[i3].setText("");
                                i3++;
                            } else {
                                zm2VarArr2[0].requestFocus();
                            }
                        }
                    }
                    yl6Var.e = false;
                }
                am6Var.G = null;
                return;
            default:
                am6Var.F = false;
                no6 no6Var2 = am6Var.a0;
                no6Var2.M1(false, true);
                if (tL_error == null) {
                    TL_account.Password password = (TL_account.Password) tLObject;
                    if (!TwoStepVerificationActivity.c0(password, true)) {
                        dk.u0(no6Var2.getParentActivity(), ki6.M0(2131743378, "UpdateAppAlert"), true);
                        return;
                    }
                    final Bundle bundle2 = new Bundle();
                    SerializedData serializedData = new SerializedData(password.getObjectSize());
                    password.serializeToStream(serializedData);
                    bundle2.putString("password", Utilities.f(serializedData.toByteArray()));
                    bundle2.putString("phoneFormated", am6Var.M);
                    bundle2.putString("phoneHash", am6Var.N);
                    bundle2.putString("code", str);
                    am6Var.n(new Runnable() {
                        @Override
                        public final void run() {
                            byte b2 = r3;
                            Bundle bundle22 = bundle2;
                            am6 am6Var2 = am6Var;
                            switch (b2) {
                                case 0:
                                    am6Var2.a0.L1(5, true, bundle22, false);
                                    return;
                                default:
                                    am6Var2.a0.L1(6, true, bundle22, false);
                                    return;
                            }
                        }
                    });
                    return;
                }
                no6Var2.A1(ki6.M0(2131745710, null), tL_error.text);
                return;
        }
    }

    public tl6(am6 am6Var, TLRPC.TL_error tL_error, TLObject tLObject, String str) {
        this.b = am6Var;
        this.c = tL_error;
        this.d = tLObject;
        this.e = str;
    }
}
