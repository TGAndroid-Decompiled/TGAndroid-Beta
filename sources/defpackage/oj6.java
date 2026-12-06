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
public final class oj6 implements Runnable {
    public final byte a = 0;
    public final vj6 b;
    public final TLRPC.TL_error c;
    public final TLObject d;
    public final String e;

    public oj6(vj6 vj6Var, TLRPC.TL_error tL_error, String str, TLObject tLObject) {
        this.b = vj6Var;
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
                final vj6 vj6Var = this.b;
                tj6 tj6Var = vj6Var.a;
                im6 im6Var = vj6Var.a0;
                im6Var.y1(false, true);
                if (tL_error == null) {
                    vj6Var.F = false;
                    im6Var.K1(false, true);
                    final Bundle bundle = new Bundle();
                    bundle.putString("phone", vj6Var.J);
                    bundle.putString("ephone", vj6Var.K);
                    bundle.putString("phoneFormated", vj6Var.M);
                    bundle.putString("phoneHash", vj6Var.N);
                    bundle.putString("code", str);
                    TLObject tLObject = this.d;
                    if (tLObject instanceof TLRPC.TL_auth_authorizationSignUpRequired) {
                        TLRPC.TL_help_termsOfService tL_help_termsOfService = ((TLRPC.TL_auth_authorizationSignUpRequired) tLObject).terms_of_service;
                        if (tL_help_termsOfService != null) {
                            im6Var.s0 = tL_help_termsOfService;
                        }
                        vj6Var.n(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r3;
                                Bundle bundle2 = bundle;
                                vj6 vj6Var2 = vj6Var;
                                switch (b2) {
                                    case 0:
                                        vj6Var2.a0.J1(5, true, bundle2, false);
                                        return;
                                    default:
                                        vj6Var2.a0.J1(6, true, bundle2, false);
                                        return;
                                }
                            }
                        });
                    } else {
                        vj6Var.n(new dx5(vj6Var, tLObject, bundle, false, (byte) 24));
                    }
                } else if (tL_error.text.contains("SESSION_PASSWORD_NEEDED")) {
                    TL_account.getPassword getpassword = new TL_account.getPassword();
                    i = ((e) im6Var).currentAccount;
                    ConnectionsManager.getInstance(i).sendRequest(getpassword, new mj6(vj6Var, str, (byte) 1), 10);
                } else {
                    vj6Var.F = false;
                    im6Var.K1(false, true);
                    if (tL_error.text.contains("EMAIL_ADDRESS_INVALID")) {
                        im6Var.z1(fg6.M0(2131745743, null), fg6.M0(2131751162, null));
                    } else if (tL_error.text.contains("PHONE_NUMBER_INVALID")) {
                        im6Var.z1(fg6.M0(2131745743, null), fg6.M0(2131748926, "InvalidPhoneNumber"));
                    } else if (!tL_error.text.contains("CODE_EMPTY") && !tL_error.text.contains("CODE_INVALID") && !tL_error.text.contains("EMAIL_CODE_INVALID") && !tL_error.text.contains("PHONE_CODE_INVALID")) {
                        if (tL_error.text.contains("EMAIL_NOT_ALLOWED")) {
                            im6Var.z1(fg6.M0(2131745743, null), fg6.M0(2131751158, null));
                        } else if (tL_error.text.contains("EMAIL_TOKEN_INVALID")) {
                            im6Var.z1(fg6.M0(2131745743, null), fg6.M0(2131751155, null));
                        } else if (tL_error.text.contains("EMAIL_VERIFY_EXPIRED")) {
                            im6Var.J1(0, true, null, true);
                            im6Var.z1(fg6.M0(2131745743, null), fg6.M0(2131751979, "CodeExpired"));
                        } else if (tL_error.text.startsWith("FLOOD_WAIT")) {
                            im6Var.z1(fg6.M0(2131745743, null), fg6.M0(2131750640, "FloodWait"));
                        } else {
                            im6Var.z1(fg6.M0(2131745743, null), fg6.M0(2131751063, "ErrorOccurred") + "\n" + tL_error.text);
                        }
                    } else {
                        pj6 pj6Var = vj6Var.T;
                        uj6 uj6Var = vj6Var.R;
                        try {
                            tj6Var.performHapticFeedback(3, 2);
                        } catch (Exception unused) {
                        }
                        int i2 = 0;
                        while (true) {
                            jm2[] jm2VarArr = tj6Var.f;
                            if (i2 < jm2VarArr.length) {
                                jm2VarArr[i2].setText("");
                                tj6Var.f[i2].B(1.0f);
                                i2++;
                            } else {
                                if (uj6Var.getCurrentView() == vj6Var.e) {
                                    uj6Var.showNext();
                                    ul.V3(vj6Var.h, false, 1.0f, true, true);
                                }
                                tj6Var.f[0].requestFocus();
                                ul.C3(10.0f, tj6Var, new pj6(vj6Var, (byte) 3));
                                vj6Var.removeCallbacks(pj6Var);
                                vj6Var.postDelayed(pj6Var, 5000L);
                                vj6Var.S = true;
                            }
                        }
                    }
                    if (tj6Var.f != null) {
                        int i3 = 0;
                        while (true) {
                            jm2[] jm2VarArr2 = tj6Var.f;
                            if (i3 < jm2VarArr2.length) {
                                jm2VarArr2[i3].setText("");
                                i3++;
                            } else {
                                jm2VarArr2[0].requestFocus();
                            }
                        }
                    }
                    tj6Var.e = false;
                }
                vj6Var.G = null;
                return;
            default:
                final vj6 vj6Var2 = this.b;
                vj6Var2.F = false;
                im6 im6Var2 = vj6Var2.a0;
                im6Var2.K1(false, true);
                if (tL_error == null) {
                    TL_account.Password password = (TL_account.Password) this.d;
                    if (!TwoStepVerificationActivity.b0(password, true)) {
                        xj.u0(im6Var2.getParentActivity(), fg6.M0(2131743417, "UpdateAppAlert"), true);
                        return;
                    }
                    final Bundle bundle2 = new Bundle();
                    SerializedData serializedData = new SerializedData(password.getObjectSize());
                    password.serializeToStream(serializedData);
                    bundle2.putString("password", Utilities.f(serializedData.toByteArray()));
                    bundle2.putString("phoneFormated", vj6Var2.M);
                    bundle2.putString("phoneHash", vj6Var2.N);
                    bundle2.putString("code", str);
                    vj6Var2.n(new Runnable() {
                        @Override
                        public final void run() {
                            byte b2 = r3;
                            Bundle bundle22 = bundle2;
                            vj6 vj6Var22 = vj6Var2;
                            switch (b2) {
                                case 0:
                                    vj6Var22.a0.J1(5, true, bundle22, false);
                                    return;
                                default:
                                    vj6Var22.a0.J1(6, true, bundle22, false);
                                    return;
                            }
                        }
                    });
                    return;
                }
                im6Var2.z1(fg6.M0(2131745743, null), tL_error.text);
                return;
        }
    }

    public oj6(vj6 vj6Var, TLRPC.TL_error tL_error, TLObject tLObject, String str) {
        this.b = vj6Var;
        this.c = tL_error;
        this.d = tLObject;
        this.e = str;
    }
}
