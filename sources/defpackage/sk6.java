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
public final class sk6 implements Runnable {
    public final byte a = 0;
    public final zk6 b;
    public final TLRPC.TL_error c;
    public final TLObject d;
    public final String e;

    public sk6(zk6 zk6Var, TLRPC.TL_error tL_error, String str, TLObject tLObject) {
        this.b = zk6Var;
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
        final zk6 zk6Var = this.b;
        switch (b) {
            case 0:
                xk6 xk6Var = zk6Var.a;
                nn6 nn6Var = zk6Var.a0;
                nn6Var.z1(false, true);
                if (tL_error == null) {
                    zk6Var.F = false;
                    nn6Var.M1(false, true);
                    final Bundle bundle = new Bundle();
                    bundle.putString("phone", zk6Var.J);
                    bundle.putString("ephone", zk6Var.K);
                    bundle.putString("phoneFormated", zk6Var.M);
                    bundle.putString("phoneHash", zk6Var.N);
                    bundle.putString("code", str);
                    if (tLObject instanceof TLRPC.TL_auth_authorizationSignUpRequired) {
                        TLRPC.TL_help_termsOfService tL_help_termsOfService = ((TLRPC.TL_auth_authorizationSignUpRequired) tLObject).terms_of_service;
                        if (tL_help_termsOfService != null) {
                            nn6Var.u0 = tL_help_termsOfService;
                        }
                        zk6Var.n(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r3;
                                Bundle bundle2 = bundle;
                                zk6 zk6Var2 = zk6Var;
                                switch (b2) {
                                    case 0:
                                        zk6Var2.a0.L1(5, true, bundle2, false);
                                        return;
                                    default:
                                        zk6Var2.a0.L1(6, true, bundle2, false);
                                        return;
                                }
                            }
                        });
                    } else {
                        zk6Var.n(new ty5(zk6Var, tLObject, bundle, (byte) 25));
                    }
                } else if (tL_error.text.contains("SESSION_PASSWORD_NEEDED")) {
                    TL_account.getPassword getpassword = new TL_account.getPassword();
                    i = ((e) nn6Var).currentAccount;
                    ConnectionsManager.getInstance(i).sendRequest(getpassword, new qk6(zk6Var, str, (byte) 1), 10);
                } else {
                    zk6Var.F = false;
                    nn6Var.M1(false, true);
                    if (tL_error.text.contains("EMAIL_ADDRESS_INVALID")) {
                        nn6Var.A1(jh6.M0(2131745726, null), jh6.M0(2131751163, null));
                    } else if (tL_error.text.contains("PHONE_NUMBER_INVALID")) {
                        nn6Var.A1(jh6.M0(2131745726, null), jh6.M0(2131748909, "InvalidPhoneNumber"));
                    } else if (!tL_error.text.contains("CODE_EMPTY") && !tL_error.text.contains("CODE_INVALID") && !tL_error.text.contains("EMAIL_CODE_INVALID") && !tL_error.text.contains("PHONE_CODE_INVALID")) {
                        if (tL_error.text.contains("EMAIL_NOT_ALLOWED")) {
                            nn6Var.A1(jh6.M0(2131745726, null), jh6.M0(2131751159, null));
                        } else if (tL_error.text.contains("EMAIL_TOKEN_INVALID")) {
                            nn6Var.A1(jh6.M0(2131745726, null), jh6.M0(2131751156, null));
                        } else if (tL_error.text.contains("EMAIL_VERIFY_EXPIRED")) {
                            nn6Var.L1(0, true, null, true);
                            nn6Var.A1(jh6.M0(2131745726, null), jh6.M0(2131751980, "CodeExpired"));
                        } else if (tL_error.text.startsWith("FLOOD_WAIT")) {
                            nn6Var.A1(jh6.M0(2131745726, null), jh6.M0(2131750641, "FloodWait"));
                        } else {
                            nn6Var.A1(jh6.M0(2131745726, null), jh6.M0(2131751064, "ErrorOccurred") + "\n" + tL_error.text);
                        }
                    } else {
                        tk6 tk6Var = zk6Var.T;
                        yk6 yk6Var = zk6Var.R;
                        try {
                            xk6Var.performHapticFeedback(3, 2);
                        } catch (Exception unused) {
                        }
                        int i2 = 0;
                        while (true) {
                            nm2[] nm2VarArr = xk6Var.f;
                            if (i2 < nm2VarArr.length) {
                                nm2VarArr[i2].setText("");
                                xk6Var.f[i2].B(1.0f);
                                i2++;
                            } else {
                                if (yk6Var.getCurrentView() == zk6Var.e) {
                                    yk6Var.showNext();
                                    am.W3(zk6Var.h, false, 1.0f, true, true);
                                }
                                xk6Var.f[0].requestFocus();
                                am.D3(10.0f, xk6Var, new tk6(zk6Var, (byte) 3));
                                zk6Var.removeCallbacks(tk6Var);
                                zk6Var.postDelayed(tk6Var, 5000L);
                                zk6Var.S = true;
                            }
                        }
                    }
                    if (xk6Var.f != null) {
                        int i3 = 0;
                        while (true) {
                            nm2[] nm2VarArr2 = xk6Var.f;
                            if (i3 < nm2VarArr2.length) {
                                nm2VarArr2[i3].setText("");
                                i3++;
                            } else {
                                nm2VarArr2[0].requestFocus();
                            }
                        }
                    }
                    xk6Var.e = false;
                }
                zk6Var.G = null;
                return;
            default:
                zk6Var.F = false;
                nn6 nn6Var2 = zk6Var.a0;
                nn6Var2.M1(false, true);
                if (tL_error == null) {
                    TL_account.Password password = (TL_account.Password) tLObject;
                    if (!TwoStepVerificationActivity.c0(password, true)) {
                        ck.u0(nn6Var2.getParentActivity(), jh6.M0(2131743394, "UpdateAppAlert"), true);
                        return;
                    }
                    final Bundle bundle2 = new Bundle();
                    SerializedData serializedData = new SerializedData(password.getObjectSize());
                    password.serializeToStream(serializedData);
                    bundle2.putString("password", Utilities.f(serializedData.toByteArray()));
                    bundle2.putString("phoneFormated", zk6Var.M);
                    bundle2.putString("phoneHash", zk6Var.N);
                    bundle2.putString("code", str);
                    zk6Var.n(new Runnable() {
                        @Override
                        public final void run() {
                            byte b2 = r3;
                            Bundle bundle22 = bundle2;
                            zk6 zk6Var2 = zk6Var;
                            switch (b2) {
                                case 0:
                                    zk6Var2.a0.L1(5, true, bundle22, false);
                                    return;
                                default:
                                    zk6Var2.a0.L1(6, true, bundle22, false);
                                    return;
                            }
                        }
                    });
                    return;
                }
                nn6Var2.A1(jh6.M0(2131745726, null), tL_error.text);
                return;
        }
    }

    public sk6(zk6 zk6Var, TLRPC.TL_error tL_error, TLObject tLObject, String str) {
        this.b = zk6Var;
        this.c = tL_error;
        this.d = tLObject;
        this.e = str;
    }
}
