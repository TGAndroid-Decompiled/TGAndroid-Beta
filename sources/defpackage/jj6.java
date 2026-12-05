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
public final class jj6 implements Runnable {
    public final byte a = 0;
    public final qj6 b;
    public final TLRPC.TL_error c;
    public final TLObject d;
    public final String e;

    public jj6(qj6 qj6Var, TLRPC.TL_error tL_error, String str, TLObject tLObject) {
        this.b = qj6Var;
        this.c = tL_error;
        this.e = str;
        this.d = tLObject;
    }

    @Override
    public final void run() {
        int i;
        byte b = this.a;
        String str = this.e;
        TLRPC.TL_error tL_error = this.c;
        switch (b) {
            case 0:
                final qj6 qj6Var = this.b;
                oj6 oj6Var = qj6Var.a;
                dm6 dm6Var = qj6Var.a0;
                dm6Var.y1(false, true);
                if (tL_error == null) {
                    qj6Var.F = false;
                    dm6Var.K1(false, true);
                    final Bundle bundle = new Bundle();
                    bundle.putString("phone", qj6Var.J);
                    bundle.putString("ephone", qj6Var.K);
                    bundle.putString("phoneFormated", qj6Var.M);
                    bundle.putString("phoneHash", qj6Var.N);
                    bundle.putString("code", str);
                    TLObject tLObject = this.d;
                    if (tLObject instanceof TLRPC.TL_auth_authorizationSignUpRequired) {
                        TLRPC.TL_help_termsOfService tL_help_termsOfService = ((TLRPC.TL_auth_authorizationSignUpRequired) tLObject).terms_of_service;
                        if (tL_help_termsOfService != null) {
                            dm6Var.s0 = tL_help_termsOfService;
                        }
                        qj6Var.n(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r3;
                                Bundle bundle2 = bundle;
                                qj6 qj6Var2 = qj6Var;
                                switch (b2) {
                                    case 0:
                                        qj6Var2.a0.J1(5, true, bundle2, false);
                                        return;
                                    default:
                                        qj6Var2.a0.J1(6, true, bundle2, false);
                                        return;
                                }
                            }
                        });
                    } else {
                        qj6Var.n(new yw5(qj6Var, tLObject, bundle, false, (byte) 24));
                    }
                } else if (tL_error.text.contains("SESSION_PASSWORD_NEEDED")) {
                    TL_account.getPassword getpassword = new TL_account.getPassword();
                    i = ((e) dm6Var).currentAccount;
                    ConnectionsManager.getInstance(i).sendRequest(getpassword, new hj6(qj6Var, str, (byte) 1), 10);
                } else {
                    qj6Var.F = false;
                    dm6Var.K1(false, true);
                    if (tL_error.text.contains("EMAIL_ADDRESS_INVALID")) {
                        dm6Var.z1(ag6.M0(2131745742, null), ag6.M0(2131751161, null));
                    } else if (tL_error.text.contains("PHONE_NUMBER_INVALID")) {
                        dm6Var.z1(ag6.M0(2131745742, null), ag6.M0(2131748925, "InvalidPhoneNumber"));
                    } else if (!tL_error.text.contains("CODE_EMPTY") && !tL_error.text.contains("CODE_INVALID") && !tL_error.text.contains("EMAIL_CODE_INVALID") && !tL_error.text.contains("PHONE_CODE_INVALID")) {
                        if (tL_error.text.contains("EMAIL_NOT_ALLOWED")) {
                            dm6Var.z1(ag6.M0(2131745742, null), ag6.M0(2131751157, null));
                        } else if (tL_error.text.contains("EMAIL_TOKEN_INVALID")) {
                            dm6Var.z1(ag6.M0(2131745742, null), ag6.M0(2131751154, null));
                        } else if (tL_error.text.contains("EMAIL_VERIFY_EXPIRED")) {
                            dm6Var.J1(0, true, null, true);
                            dm6Var.z1(ag6.M0(2131745742, null), ag6.M0(2131751978, "CodeExpired"));
                        } else if (tL_error.text.startsWith("FLOOD_WAIT")) {
                            dm6Var.z1(ag6.M0(2131745742, null), ag6.M0(2131750639, "FloodWait"));
                        } else {
                            dm6Var.z1(ag6.M0(2131745742, null), ag6.M0(2131751062, "ErrorOccurred") + "\n" + tL_error.text);
                        }
                    } else {
                        kj6 kj6Var = qj6Var.T;
                        pj6 pj6Var = qj6Var.R;
                        try {
                            oj6Var.performHapticFeedback(3, 2);
                        } catch (Exception unused) {
                        }
                        int i2 = 0;
                        while (true) {
                            em2[] em2VarArr = oj6Var.f;
                            if (i2 < em2VarArr.length) {
                                em2VarArr[i2].setText("");
                                oj6Var.f[i2].B(1.0f);
                                i2++;
                            } else {
                                if (pj6Var.getCurrentView() == qj6Var.e) {
                                    pj6Var.showNext();
                                    pl.V3(qj6Var.h, false, 1.0f, true, true);
                                }
                                oj6Var.f[0].requestFocus();
                                pl.C3(10.0f, oj6Var, new kj6(qj6Var, (byte) 3));
                                qj6Var.removeCallbacks(kj6Var);
                                qj6Var.postDelayed(kj6Var, 5000L);
                                qj6Var.S = true;
                            }
                        }
                    }
                    if (oj6Var.f != null) {
                        int i3 = 0;
                        while (true) {
                            em2[] em2VarArr2 = oj6Var.f;
                            if (i3 < em2VarArr2.length) {
                                em2VarArr2[i3].setText("");
                                i3++;
                            } else {
                                em2VarArr2[0].requestFocus();
                            }
                        }
                    }
                    oj6Var.e = false;
                }
                qj6Var.G = null;
                return;
            default:
                final qj6 qj6Var2 = this.b;
                qj6Var2.F = false;
                dm6 dm6Var2 = qj6Var2.a0;
                dm6Var2.K1(false, true);
                if (tL_error == null) {
                    TL_account.Password password = (TL_account.Password) this.d;
                    if (!TwoStepVerificationActivity.b0(password, true)) {
                        rj.u0(dm6Var2.getParentActivity(), ag6.M0(2131743416, "UpdateAppAlert"), true);
                        return;
                    }
                    final Bundle bundle2 = new Bundle();
                    SerializedData serializedData = new SerializedData(password.getObjectSize());
                    password.serializeToStream(serializedData);
                    bundle2.putString("password", Utilities.f(serializedData.toByteArray()));
                    bundle2.putString("phoneFormated", qj6Var2.M);
                    bundle2.putString("phoneHash", qj6Var2.N);
                    bundle2.putString("code", str);
                    qj6Var2.n(new Runnable() {
                        @Override
                        public final void run() {
                            byte b2 = r3;
                            Bundle bundle22 = bundle2;
                            qj6 qj6Var22 = qj6Var2;
                            switch (b2) {
                                case 0:
                                    qj6Var22.a0.J1(5, true, bundle22, false);
                                    return;
                                default:
                                    qj6Var22.a0.J1(6, true, bundle22, false);
                                    return;
                            }
                        }
                    });
                    return;
                }
                dm6Var2.z1(ag6.M0(2131745742, null), tL_error.text);
                return;
        }
    }

    public jj6(qj6 qj6Var, TLRPC.TL_error tL_error, TLObject tLObject, String str) {
        this.b = qj6Var;
        this.c = tL_error;
        this.d = tLObject;
        this.e = str;
    }
}
