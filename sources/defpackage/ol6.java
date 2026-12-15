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
public final class ol6 implements Runnable {
    public final byte a = 0;
    public final vl6 b;
    public final TLRPC.TL_error c;
    public final TLObject d;
    public final String e;

    public ol6(vl6 vl6Var, TLRPC.TL_error tL_error, String str, TLObject tLObject) {
        this.b = vl6Var;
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
        final vl6 vl6Var = this.b;
        switch (b) {
            case 0:
                tl6 tl6Var = vl6Var.a;
                io6 io6Var = vl6Var.a0;
                io6Var.z1(false, true);
                if (tL_error == null) {
                    vl6Var.F = false;
                    io6Var.M1(false, true);
                    final Bundle bundle = new Bundle();
                    bundle.putString("phone", vl6Var.J);
                    bundle.putString("ephone", vl6Var.K);
                    bundle.putString("phoneFormated", vl6Var.M);
                    bundle.putString("phoneHash", vl6Var.N);
                    bundle.putString("code", str);
                    if (tLObject instanceof TLRPC.TL_auth_authorizationSignUpRequired) {
                        TLRPC.TL_help_termsOfService tL_help_termsOfService = ((TLRPC.TL_auth_authorizationSignUpRequired) tLObject).terms_of_service;
                        if (tL_help_termsOfService != null) {
                            io6Var.u0 = tL_help_termsOfService;
                        }
                        vl6Var.n(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r3;
                                Bundle bundle2 = bundle;
                                vl6 vl6Var2 = vl6Var;
                                switch (b2) {
                                    case 0:
                                        vl6Var2.a0.L1(5, true, bundle2, false);
                                        return;
                                    default:
                                        vl6Var2.a0.L1(6, true, bundle2, false);
                                        return;
                                }
                            }
                        });
                    } else {
                        vl6Var.n(new pz5(vl6Var, tLObject, bundle, (byte) 25));
                    }
                } else if (tL_error.text.contains("SESSION_PASSWORD_NEEDED")) {
                    TL_account.getPassword getpassword = new TL_account.getPassword();
                    i = ((e) io6Var).currentAccount;
                    ConnectionsManager.getInstance(i).sendRequest(getpassword, new ml6(vl6Var, str, (byte) 1), 10);
                } else {
                    vl6Var.F = false;
                    io6Var.M1(false, true);
                    if (tL_error.text.contains("EMAIL_ADDRESS_INVALID")) {
                        io6Var.A1(fi6.M0(2131745710, null), fi6.M0(2131751163, null));
                    } else if (tL_error.text.contains("PHONE_NUMBER_INVALID")) {
                        io6Var.A1(fi6.M0(2131745710, null), fi6.M0(2131748900, "InvalidPhoneNumber"));
                    } else if (!tL_error.text.contains("CODE_EMPTY") && !tL_error.text.contains("CODE_INVALID") && !tL_error.text.contains("EMAIL_CODE_INVALID") && !tL_error.text.contains("PHONE_CODE_INVALID")) {
                        if (tL_error.text.contains("EMAIL_NOT_ALLOWED")) {
                            io6Var.A1(fi6.M0(2131745710, null), fi6.M0(2131751159, null));
                        } else if (tL_error.text.contains("EMAIL_TOKEN_INVALID")) {
                            io6Var.A1(fi6.M0(2131745710, null), fi6.M0(2131751156, null));
                        } else if (tL_error.text.contains("EMAIL_VERIFY_EXPIRED")) {
                            io6Var.L1(0, true, null, true);
                            io6Var.A1(fi6.M0(2131745710, null), fi6.M0(2131751980, "CodeExpired"));
                        } else if (tL_error.text.startsWith("FLOOD_WAIT")) {
                            io6Var.A1(fi6.M0(2131745710, null), fi6.M0(2131750641, "FloodWait"));
                        } else {
                            io6Var.A1(fi6.M0(2131745710, null), fi6.M0(2131751064, "ErrorOccurred") + "\n" + tL_error.text);
                        }
                    } else {
                        pl6 pl6Var = vl6Var.T;
                        ul6 ul6Var = vl6Var.R;
                        try {
                            tl6Var.performHapticFeedback(3, 2);
                        } catch (Exception unused) {
                        }
                        int i2 = 0;
                        while (true) {
                            zm2[] zm2VarArr = tl6Var.f;
                            if (i2 < zm2VarArr.length) {
                                zm2VarArr[i2].setText("");
                                tl6Var.f[i2].B(1.0f);
                                i2++;
                            } else {
                                if (ul6Var.getCurrentView() == vl6Var.e) {
                                    ul6Var.showNext();
                                    bm.W3(vl6Var.h, false, 1.0f, true, true);
                                }
                                tl6Var.f[0].requestFocus();
                                bm.D3(10.0f, tl6Var, new pl6(vl6Var, (byte) 3));
                                vl6Var.removeCallbacks(pl6Var);
                                vl6Var.postDelayed(pl6Var, 5000L);
                                vl6Var.S = true;
                            }
                        }
                    }
                    if (tl6Var.f != null) {
                        int i3 = 0;
                        while (true) {
                            zm2[] zm2VarArr2 = tl6Var.f;
                            if (i3 < zm2VarArr2.length) {
                                zm2VarArr2[i3].setText("");
                                i3++;
                            } else {
                                zm2VarArr2[0].requestFocus();
                            }
                        }
                    }
                    tl6Var.e = false;
                }
                vl6Var.G = null;
                return;
            default:
                vl6Var.F = false;
                io6 io6Var2 = vl6Var.a0;
                io6Var2.M1(false, true);
                if (tL_error == null) {
                    TL_account.Password password = (TL_account.Password) tLObject;
                    if (!TwoStepVerificationActivity.c0(password, true)) {
                        dk.u0(io6Var2.getParentActivity(), fi6.M0(2131743378, "UpdateAppAlert"), true);
                        return;
                    }
                    final Bundle bundle2 = new Bundle();
                    SerializedData serializedData = new SerializedData(password.getObjectSize());
                    password.serializeToStream(serializedData);
                    bundle2.putString("password", Utilities.f(serializedData.toByteArray()));
                    bundle2.putString("phoneFormated", vl6Var.M);
                    bundle2.putString("phoneHash", vl6Var.N);
                    bundle2.putString("code", str);
                    vl6Var.n(new Runnable() {
                        @Override
                        public final void run() {
                            byte b2 = r3;
                            Bundle bundle22 = bundle2;
                            vl6 vl6Var2 = vl6Var;
                            switch (b2) {
                                case 0:
                                    vl6Var2.a0.L1(5, true, bundle22, false);
                                    return;
                                default:
                                    vl6Var2.a0.L1(6, true, bundle22, false);
                                    return;
                            }
                        }
                    });
                    return;
                }
                io6Var2.A1(fi6.M0(2131745710, null), tL_error.text);
                return;
        }
    }

    public ol6(vl6 vl6Var, TLRPC.TL_error tL_error, TLObject tLObject, String str) {
        this.b = vl6Var;
        this.c = tL_error;
        this.d = tLObject;
        this.e = str;
    }
}
