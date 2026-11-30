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
public final class gh6 implements Runnable {
    public final byte a = 0;
    public final nh6 b;
    public final TLRPC.TL_error c;
    public final TLObject d;
    public final String e;

    public gh6(nh6 nh6Var, TLRPC.TL_error tL_error, String str, TLObject tLObject) {
        this.b = nh6Var;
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
        final nh6 nh6Var = this.b;
        switch (b) {
            case 0:
                lh6 lh6Var = nh6Var.a;
                ak6 ak6Var = nh6Var.a0;
                ak6Var.x1(false, true);
                if (tL_error == null) {
                    nh6Var.F = false;
                    ak6Var.J1(false, true);
                    final Bundle bundle = new Bundle();
                    bundle.putString("phone", nh6Var.J);
                    bundle.putString("ephone", nh6Var.K);
                    bundle.putString("phoneFormated", nh6Var.M);
                    bundle.putString("phoneHash", nh6Var.N);
                    bundle.putString("code", str);
                    if (tLObject instanceof TLRPC.TL_auth_authorizationSignUpRequired) {
                        TLRPC.TL_help_termsOfService tL_help_termsOfService = ((TLRPC.TL_auth_authorizationSignUpRequired) tLObject).terms_of_service;
                        if (tL_help_termsOfService != null) {
                            ak6Var.s0 = tL_help_termsOfService;
                        }
                        nh6Var.n(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r3;
                                Bundle bundle2 = bundle;
                                nh6 nh6Var2 = nh6Var;
                                switch (b2) {
                                    case 0:
                                        nh6Var2.a0.I1(5, true, bundle2, false);
                                        return;
                                    default:
                                        nh6Var2.a0.I1(6, true, bundle2, false);
                                        return;
                                }
                            }
                        });
                    } else {
                        nh6Var.n(new ou5(nh6Var, tLObject, bundle, (byte) 24));
                    }
                } else if (tL_error.text.contains("SESSION_PASSWORD_NEEDED")) {
                    TL_account.getPassword getpassword = new TL_account.getPassword();
                    i = ((e) ak6Var).currentAccount;
                    ConnectionsManager.getInstance(i).sendRequest(getpassword, new eh6(nh6Var, str, (byte) 1), 10);
                } else {
                    nh6Var.F = false;
                    ak6Var.J1(false, true);
                    if (tL_error.text.contains("EMAIL_ADDRESS_INVALID")) {
                        ak6Var.y1(xd6.M0(2131745790, null), xd6.M0(2131751161, null));
                    } else if (tL_error.text.contains("PHONE_NUMBER_INVALID")) {
                        ak6Var.y1(xd6.M0(2131745790, null), xd6.M0(2131748925, "InvalidPhoneNumber"));
                    } else if (!tL_error.text.contains("CODE_EMPTY") && !tL_error.text.contains("CODE_INVALID") && !tL_error.text.contains("EMAIL_CODE_INVALID") && !tL_error.text.contains("PHONE_CODE_INVALID")) {
                        if (tL_error.text.contains("EMAIL_NOT_ALLOWED")) {
                            ak6Var.y1(xd6.M0(2131745790, null), xd6.M0(2131751157, null));
                        } else if (tL_error.text.contains("EMAIL_TOKEN_INVALID")) {
                            ak6Var.y1(xd6.M0(2131745790, null), xd6.M0(2131751154, null));
                        } else if (tL_error.text.contains("EMAIL_VERIFY_EXPIRED")) {
                            ak6Var.I1(0, true, null, true);
                            ak6Var.y1(xd6.M0(2131745790, null), xd6.M0(2131751978, "CodeExpired"));
                        } else if (tL_error.text.startsWith("FLOOD_WAIT")) {
                            ak6Var.y1(xd6.M0(2131745790, null), xd6.M0(2131750639, "FloodWait"));
                        } else {
                            ak6Var.y1(xd6.M0(2131745790, null), xd6.M0(2131751062, "ErrorOccurred") + "\n" + tL_error.text);
                        }
                    } else {
                        hh6 hh6Var = nh6Var.T;
                        mh6 mh6Var = nh6Var.R;
                        try {
                            lh6Var.performHapticFeedback(3, 2);
                        } catch (Exception unused) {
                        }
                        int i2 = 0;
                        while (true) {
                            yk2[] yk2VarArr = lh6Var.f;
                            if (i2 < yk2VarArr.length) {
                                yk2VarArr[i2].setText("");
                                lh6Var.f[i2].A(1.0f);
                                i2++;
                            } else {
                                if (mh6Var.getCurrentView() == nh6Var.e) {
                                    mh6Var.showNext();
                                    hl.U3(nh6Var.h, false, 1.0f, true, true);
                                }
                                lh6Var.f[0].requestFocus();
                                hl.B3(10.0f, lh6Var, new hh6(nh6Var, (byte) 3));
                                nh6Var.removeCallbacks(hh6Var);
                                nh6Var.postDelayed(hh6Var, 5000L);
                                nh6Var.S = true;
                            }
                        }
                    }
                    if (lh6Var.f != null) {
                        int i3 = 0;
                        while (true) {
                            yk2[] yk2VarArr2 = lh6Var.f;
                            if (i3 < yk2VarArr2.length) {
                                yk2VarArr2[i3].setText("");
                                i3++;
                            } else {
                                yk2VarArr2[0].requestFocus();
                            }
                        }
                    }
                    lh6Var.e = false;
                }
                nh6Var.G = null;
                return;
            default:
                nh6Var.F = false;
                ak6 ak6Var2 = nh6Var.a0;
                ak6Var2.J1(false, true);
                if (tL_error == null) {
                    TL_account.Password password = (TL_account.Password) tLObject;
                    if (!TwoStepVerificationActivity.a0(password, true)) {
                        jj.u0(ak6Var2.getParentActivity(), xd6.M0(2131743467, "UpdateAppAlert"), true);
                        return;
                    }
                    final Bundle bundle2 = new Bundle();
                    SerializedData serializedData = new SerializedData(password.getObjectSize());
                    password.serializeToStream(serializedData);
                    bundle2.putString("password", Utilities.f(serializedData.toByteArray()));
                    bundle2.putString("phoneFormated", nh6Var.M);
                    bundle2.putString("phoneHash", nh6Var.N);
                    bundle2.putString("code", str);
                    nh6Var.n(new Runnable() {
                        @Override
                        public final void run() {
                            byte b2 = r3;
                            Bundle bundle22 = bundle2;
                            nh6 nh6Var2 = nh6Var;
                            switch (b2) {
                                case 0:
                                    nh6Var2.a0.I1(5, true, bundle22, false);
                                    return;
                                default:
                                    nh6Var2.a0.I1(6, true, bundle22, false);
                                    return;
                            }
                        }
                    });
                    return;
                }
                ak6Var2.y1(xd6.M0(2131745790, null), tL_error.text);
                return;
        }
    }

    public gh6(nh6 nh6Var, TLRPC.TL_error tL_error, TLObject tLObject, String str) {
        this.b = nh6Var;
        this.c = tL_error;
        this.d = tLObject;
        this.e = str;
    }
}
