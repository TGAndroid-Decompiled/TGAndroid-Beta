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
public final class di6 implements Runnable {
    public final byte a = 0;
    public final ki6 b;
    public final TLRPC.TL_error c;
    public final TLObject d;
    public final String e;

    public di6(ki6 ki6Var, TLRPC.TL_error tL_error, String str, TLObject tLObject) {
        this.b = ki6Var;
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
                final ki6 ki6Var = this.b;
                ii6 ii6Var = ki6Var.a;
                xk6 xk6Var = ki6Var.a0;
                xk6Var.y1(false, true);
                if (tL_error == null) {
                    ki6Var.F = false;
                    xk6Var.K1(false, true);
                    final Bundle bundle = new Bundle();
                    bundle.putString("phone", ki6Var.J);
                    bundle.putString("ephone", ki6Var.K);
                    bundle.putString("phoneFormated", ki6Var.M);
                    bundle.putString("phoneHash", ki6Var.N);
                    bundle.putString("code", str);
                    TLObject tLObject = this.d;
                    if (tLObject instanceof TLRPC.TL_auth_authorizationSignUpRequired) {
                        TLRPC.TL_help_termsOfService tL_help_termsOfService = ((TLRPC.TL_auth_authorizationSignUpRequired) tLObject).terms_of_service;
                        if (tL_help_termsOfService != null) {
                            xk6Var.s0 = tL_help_termsOfService;
                        }
                        ki6Var.n(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r3;
                                Bundle bundle2 = bundle;
                                ki6 ki6Var2 = ki6Var;
                                switch (b2) {
                                    case 0:
                                        ki6Var2.a0.J1(5, true, bundle2, false);
                                        return;
                                    default:
                                        ki6Var2.a0.J1(6, true, bundle2, false);
                                        return;
                                }
                            }
                        });
                    } else {
                        ki6Var.n(new uv5(ki6Var, tLObject, bundle, false, (byte) 23));
                    }
                } else if (tL_error.text.contains("SESSION_PASSWORD_NEEDED")) {
                    TL_account.getPassword getpassword = new TL_account.getPassword();
                    i = ((e) xk6Var).currentAccount;
                    ConnectionsManager.getInstance(i).sendRequest(getpassword, new bi6(ki6Var, str, (byte) 1), 10);
                } else {
                    ki6Var.F = false;
                    xk6Var.K1(false, true);
                    if (tL_error.text.contains("EMAIL_ADDRESS_INVALID")) {
                        xk6Var.z1(ue6.M0(2131745788, null), ue6.M0(2131751161, null));
                    } else if (tL_error.text.contains("PHONE_NUMBER_INVALID")) {
                        xk6Var.z1(ue6.M0(2131745788, null), ue6.M0(2131748925, "InvalidPhoneNumber"));
                    } else if (!tL_error.text.contains("CODE_EMPTY") && !tL_error.text.contains("CODE_INVALID") && !tL_error.text.contains("EMAIL_CODE_INVALID") && !tL_error.text.contains("PHONE_CODE_INVALID")) {
                        if (tL_error.text.contains("EMAIL_NOT_ALLOWED")) {
                            xk6Var.z1(ue6.M0(2131745788, null), ue6.M0(2131751157, null));
                        } else if (tL_error.text.contains("EMAIL_TOKEN_INVALID")) {
                            xk6Var.z1(ue6.M0(2131745788, null), ue6.M0(2131751154, null));
                        } else if (tL_error.text.contains("EMAIL_VERIFY_EXPIRED")) {
                            xk6Var.J1(0, true, null, true);
                            xk6Var.z1(ue6.M0(2131745788, null), ue6.M0(2131751978, "CodeExpired"));
                        } else if (tL_error.text.startsWith("FLOOD_WAIT")) {
                            xk6Var.z1(ue6.M0(2131745788, null), ue6.M0(2131750639, "FloodWait"));
                        } else {
                            xk6Var.z1(ue6.M0(2131745788, null), ue6.M0(2131751062, "ErrorOccurred") + "\n" + tL_error.text);
                        }
                    } else {
                        ei6 ei6Var = ki6Var.T;
                        ji6 ji6Var = ki6Var.R;
                        try {
                            ii6Var.performHapticFeedback(3, 2);
                        } catch (Exception unused) {
                        }
                        int i2 = 0;
                        while (true) {
                            rl2[] rl2VarArr = ii6Var.f;
                            if (i2 < rl2VarArr.length) {
                                rl2VarArr[i2].setText("");
                                ii6Var.f[i2].A(1.0f);
                                i2++;
                            } else {
                                if (ji6Var.getCurrentView() == ki6Var.e) {
                                    ji6Var.showNext();
                                    gl.U3(ki6Var.h, false, 1.0f, true, true);
                                }
                                ii6Var.f[0].requestFocus();
                                gl.B3(10.0f, ii6Var, new ei6(ki6Var, (byte) 3));
                                ki6Var.removeCallbacks(ei6Var);
                                ki6Var.postDelayed(ei6Var, 5000L);
                                ki6Var.S = true;
                            }
                        }
                    }
                    if (ii6Var.f != null) {
                        int i3 = 0;
                        while (true) {
                            rl2[] rl2VarArr2 = ii6Var.f;
                            if (i3 < rl2VarArr2.length) {
                                rl2VarArr2[i3].setText("");
                                i3++;
                            } else {
                                rl2VarArr2[0].requestFocus();
                            }
                        }
                    }
                    ii6Var.e = false;
                }
                ki6Var.G = null;
                return;
            default:
                final ki6 ki6Var2 = this.b;
                ki6Var2.F = false;
                xk6 xk6Var2 = ki6Var2.a0;
                xk6Var2.K1(false, true);
                if (tL_error == null) {
                    TL_account.Password password = (TL_account.Password) this.d;
                    if (!TwoStepVerificationActivity.b0(password, true)) {
                        ij.u0(xk6Var2.getParentActivity(), ue6.M0(2131743465, "UpdateAppAlert"), true);
                        return;
                    }
                    final Bundle bundle2 = new Bundle();
                    SerializedData serializedData = new SerializedData(password.getObjectSize());
                    password.serializeToStream(serializedData);
                    bundle2.putString("password", Utilities.f(serializedData.toByteArray()));
                    bundle2.putString("phoneFormated", ki6Var2.M);
                    bundle2.putString("phoneHash", ki6Var2.N);
                    bundle2.putString("code", str);
                    ki6Var2.n(new Runnable() {
                        @Override
                        public final void run() {
                            byte b2 = r3;
                            Bundle bundle22 = bundle2;
                            ki6 ki6Var22 = ki6Var2;
                            switch (b2) {
                                case 0:
                                    ki6Var22.a0.J1(5, true, bundle22, false);
                                    return;
                                default:
                                    ki6Var22.a0.J1(6, true, bundle22, false);
                                    return;
                            }
                        }
                    });
                    return;
                }
                xk6Var2.z1(ue6.M0(2131745788, null), tL_error.text);
                return;
        }
    }

    public di6(ki6 ki6Var, TLRPC.TL_error tL_error, TLObject tLObject, String str) {
        this.b = ki6Var;
        this.c = tL_error;
        this.d = tLObject;
        this.e = str;
    }
}
