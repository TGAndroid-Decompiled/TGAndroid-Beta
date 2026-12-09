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
public final class tk6 implements Runnable {
    public final byte a = 0;
    public final al6 b;
    public final TLRPC.TL_error c;
    public final TLObject d;
    public final String e;

    public tk6(al6 al6Var, TLRPC.TL_error tL_error, String str, TLObject tLObject) {
        this.b = al6Var;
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
                final al6 al6Var = this.b;
                yk6 yk6Var = al6Var.a;
                nn6 nn6Var = al6Var.a0;
                nn6Var.y1(false, true);
                if (tL_error == null) {
                    al6Var.F = false;
                    nn6Var.L1(false, true);
                    final Bundle bundle = new Bundle();
                    bundle.putString("phone", al6Var.J);
                    bundle.putString("ephone", al6Var.K);
                    bundle.putString("phoneFormated", al6Var.M);
                    bundle.putString("phoneHash", al6Var.N);
                    bundle.putString("code", str);
                    TLObject tLObject = this.d;
                    if (tLObject instanceof TLRPC.TL_auth_authorizationSignUpRequired) {
                        TLRPC.TL_help_termsOfService tL_help_termsOfService = ((TLRPC.TL_auth_authorizationSignUpRequired) tLObject).terms_of_service;
                        if (tL_help_termsOfService != null) {
                            nn6Var.u0 = tL_help_termsOfService;
                        }
                        al6Var.n(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r3;
                                Bundle bundle2 = bundle;
                                al6 al6Var2 = al6Var;
                                switch (b2) {
                                    case 0:
                                        al6Var2.a0.K1(5, true, bundle2, false);
                                        return;
                                    default:
                                        al6Var2.a0.K1(6, true, bundle2, false);
                                        return;
                                }
                            }
                        });
                    } else {
                        al6Var.n(new ry5(al6Var, tLObject, bundle, false, (byte) 23));
                    }
                } else if (tL_error.text.contains("SESSION_PASSWORD_NEEDED")) {
                    TL_account.getPassword getpassword = new TL_account.getPassword();
                    i = ((e) nn6Var).currentAccount;
                    ConnectionsManager.getInstance(i).sendRequest(getpassword, new rk6(al6Var, str, (byte) 1), 10);
                } else {
                    al6Var.F = false;
                    nn6Var.L1(false, true);
                    if (tL_error.text.contains("EMAIL_ADDRESS_INVALID")) {
                        nn6Var.z1(kh6.M0(2131745734, null), kh6.M0(2131751162, null));
                    } else if (tL_error.text.contains("PHONE_NUMBER_INVALID")) {
                        nn6Var.z1(kh6.M0(2131745734, null), kh6.M0(2131748917, "InvalidPhoneNumber"));
                    } else if (!tL_error.text.contains("CODE_EMPTY") && !tL_error.text.contains("CODE_INVALID") && !tL_error.text.contains("EMAIL_CODE_INVALID") && !tL_error.text.contains("PHONE_CODE_INVALID")) {
                        if (tL_error.text.contains("EMAIL_NOT_ALLOWED")) {
                            nn6Var.z1(kh6.M0(2131745734, null), kh6.M0(2131751158, null));
                        } else if (tL_error.text.contains("EMAIL_TOKEN_INVALID")) {
                            nn6Var.z1(kh6.M0(2131745734, null), kh6.M0(2131751155, null));
                        } else if (tL_error.text.contains("EMAIL_VERIFY_EXPIRED")) {
                            nn6Var.K1(0, true, null, true);
                            nn6Var.z1(kh6.M0(2131745734, null), kh6.M0(2131751979, "CodeExpired"));
                        } else if (tL_error.text.startsWith("FLOOD_WAIT")) {
                            nn6Var.z1(kh6.M0(2131745734, null), kh6.M0(2131750640, "FloodWait"));
                        } else {
                            nn6Var.z1(kh6.M0(2131745734, null), kh6.M0(2131751063, "ErrorOccurred") + "\n" + tL_error.text);
                        }
                    } else {
                        uk6 uk6Var = al6Var.T;
                        zk6 zk6Var = al6Var.R;
                        try {
                            yk6Var.performHapticFeedback(3, 2);
                        } catch (Exception unused) {
                        }
                        int i2 = 0;
                        while (true) {
                            nm2[] nm2VarArr = yk6Var.f;
                            if (i2 < nm2VarArr.length) {
                                nm2VarArr[i2].setText("");
                                yk6Var.f[i2].B(1.0f);
                                i2++;
                            } else {
                                if (zk6Var.getCurrentView() == al6Var.e) {
                                    zk6Var.showNext();
                                    bm.W3(al6Var.h, false, 1.0f, true, true);
                                }
                                yk6Var.f[0].requestFocus();
                                bm.D3(10.0f, yk6Var, new uk6(al6Var, (byte) 3));
                                al6Var.removeCallbacks(uk6Var);
                                al6Var.postDelayed(uk6Var, 5000L);
                                al6Var.S = true;
                            }
                        }
                    }
                    if (yk6Var.f != null) {
                        int i3 = 0;
                        while (true) {
                            nm2[] nm2VarArr2 = yk6Var.f;
                            if (i3 < nm2VarArr2.length) {
                                nm2VarArr2[i3].setText("");
                                i3++;
                            } else {
                                nm2VarArr2[0].requestFocus();
                            }
                        }
                    }
                    yk6Var.e = false;
                }
                al6Var.G = null;
                return;
            default:
                final al6 al6Var2 = this.b;
                al6Var2.F = false;
                nn6 nn6Var2 = al6Var2.a0;
                nn6Var2.L1(false, true);
                if (tL_error == null) {
                    TL_account.Password password = (TL_account.Password) this.d;
                    if (!TwoStepVerificationActivity.b0(password, true)) {
                        dk.u0(nn6Var2.getParentActivity(), kh6.M0(2131743408, "UpdateAppAlert"), true);
                        return;
                    }
                    final Bundle bundle2 = new Bundle();
                    SerializedData serializedData = new SerializedData(password.getObjectSize());
                    password.serializeToStream(serializedData);
                    bundle2.putString("password", Utilities.f(serializedData.toByteArray()));
                    bundle2.putString("phoneFormated", al6Var2.M);
                    bundle2.putString("phoneHash", al6Var2.N);
                    bundle2.putString("code", str);
                    al6Var2.n(new Runnable() {
                        @Override
                        public final void run() {
                            byte b2 = r3;
                            Bundle bundle22 = bundle2;
                            al6 al6Var22 = al6Var2;
                            switch (b2) {
                                case 0:
                                    al6Var22.a0.K1(5, true, bundle22, false);
                                    return;
                                default:
                                    al6Var22.a0.K1(6, true, bundle22, false);
                                    return;
                            }
                        }
                    });
                    return;
                }
                nn6Var2.z1(kh6.M0(2131745734, null), tL_error.text);
                return;
        }
    }

    public tk6(al6 al6Var, TLRPC.TL_error tL_error, TLObject tLObject, String str) {
        this.b = al6Var;
        this.c = tL_error;
        this.d = tLObject;
        this.e = str;
    }
}
