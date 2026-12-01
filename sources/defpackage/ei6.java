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
public final class ei6 implements Runnable {
    public final byte a = 0;
    public final li6 b;
    public final TLRPC.TL_error c;
    public final TLObject d;
    public final String e;

    public ei6(li6 li6Var, TLRPC.TL_error tL_error, String str, TLObject tLObject) {
        this.b = li6Var;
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
                final li6 li6Var = this.b;
                ji6 ji6Var = li6Var.a;
                yk6 yk6Var = li6Var.a0;
                yk6Var.x1(false, true);
                if (tL_error == null) {
                    li6Var.F = false;
                    yk6Var.J1(false, true);
                    final Bundle bundle = new Bundle();
                    bundle.putString("phone", li6Var.J);
                    bundle.putString("ephone", li6Var.K);
                    bundle.putString("phoneFormated", li6Var.M);
                    bundle.putString("phoneHash", li6Var.N);
                    bundle.putString("code", str);
                    TLObject tLObject = this.d;
                    if (tLObject instanceof TLRPC.TL_auth_authorizationSignUpRequired) {
                        TLRPC.TL_help_termsOfService tL_help_termsOfService = ((TLRPC.TL_auth_authorizationSignUpRequired) tLObject).terms_of_service;
                        if (tL_help_termsOfService != null) {
                            yk6Var.s0 = tL_help_termsOfService;
                        }
                        li6Var.n(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r3;
                                Bundle bundle2 = bundle;
                                li6 li6Var2 = li6Var;
                                switch (b2) {
                                    case 0:
                                        li6Var2.a0.I1(5, true, bundle2, false);
                                        return;
                                    default:
                                        li6Var2.a0.I1(6, true, bundle2, false);
                                        return;
                                }
                            }
                        });
                    } else {
                        li6Var.n(new vv5(li6Var, tLObject, bundle, false, (byte) 23));
                    }
                } else if (tL_error.text.contains("SESSION_PASSWORD_NEEDED")) {
                    TL_account.getPassword getpassword = new TL_account.getPassword();
                    i = ((e) yk6Var).currentAccount;
                    ConnectionsManager.getInstance(i).sendRequest(getpassword, new ci6(li6Var, str, (byte) 1), 10);
                } else {
                    li6Var.F = false;
                    yk6Var.J1(false, true);
                    if (tL_error.text.contains("EMAIL_ADDRESS_INVALID")) {
                        yk6Var.y1(ve6.M0(2131745790, null), ve6.M0(2131751161, null));
                    } else if (tL_error.text.contains("PHONE_NUMBER_INVALID")) {
                        yk6Var.y1(ve6.M0(2131745790, null), ve6.M0(2131748925, "InvalidPhoneNumber"));
                    } else if (!tL_error.text.contains("CODE_EMPTY") && !tL_error.text.contains("CODE_INVALID") && !tL_error.text.contains("EMAIL_CODE_INVALID") && !tL_error.text.contains("PHONE_CODE_INVALID")) {
                        if (tL_error.text.contains("EMAIL_NOT_ALLOWED")) {
                            yk6Var.y1(ve6.M0(2131745790, null), ve6.M0(2131751157, null));
                        } else if (tL_error.text.contains("EMAIL_TOKEN_INVALID")) {
                            yk6Var.y1(ve6.M0(2131745790, null), ve6.M0(2131751154, null));
                        } else if (tL_error.text.contains("EMAIL_VERIFY_EXPIRED")) {
                            yk6Var.I1(0, true, null, true);
                            yk6Var.y1(ve6.M0(2131745790, null), ve6.M0(2131751978, "CodeExpired"));
                        } else if (tL_error.text.startsWith("FLOOD_WAIT")) {
                            yk6Var.y1(ve6.M0(2131745790, null), ve6.M0(2131750639, "FloodWait"));
                        } else {
                            yk6Var.y1(ve6.M0(2131745790, null), ve6.M0(2131751062, "ErrorOccurred") + "\n" + tL_error.text);
                        }
                    } else {
                        fi6 fi6Var = li6Var.T;
                        ki6 ki6Var = li6Var.R;
                        try {
                            ji6Var.performHapticFeedback(3, 2);
                        } catch (Exception unused) {
                        }
                        int i2 = 0;
                        while (true) {
                            rl2[] rl2VarArr = ji6Var.f;
                            if (i2 < rl2VarArr.length) {
                                rl2VarArr[i2].setText("");
                                ji6Var.f[i2].A(1.0f);
                                i2++;
                            } else {
                                if (ki6Var.getCurrentView() == li6Var.e) {
                                    ki6Var.showNext();
                                    gl.U3(li6Var.h, false, 1.0f, true, true);
                                }
                                ji6Var.f[0].requestFocus();
                                gl.B3(10.0f, ji6Var, new fi6(li6Var, (byte) 3));
                                li6Var.removeCallbacks(fi6Var);
                                li6Var.postDelayed(fi6Var, 5000L);
                                li6Var.S = true;
                            }
                        }
                    }
                    if (ji6Var.f != null) {
                        int i3 = 0;
                        while (true) {
                            rl2[] rl2VarArr2 = ji6Var.f;
                            if (i3 < rl2VarArr2.length) {
                                rl2VarArr2[i3].setText("");
                                i3++;
                            } else {
                                rl2VarArr2[0].requestFocus();
                            }
                        }
                    }
                    ji6Var.e = false;
                }
                li6Var.G = null;
                return;
            default:
                final li6 li6Var2 = this.b;
                li6Var2.F = false;
                yk6 yk6Var2 = li6Var2.a0;
                yk6Var2.J1(false, true);
                if (tL_error == null) {
                    TL_account.Password password = (TL_account.Password) this.d;
                    if (!TwoStepVerificationActivity.a0(password, true)) {
                        ij.u0(yk6Var2.getParentActivity(), ve6.M0(2131743467, "UpdateAppAlert"), true);
                        return;
                    }
                    final Bundle bundle2 = new Bundle();
                    SerializedData serializedData = new SerializedData(password.getObjectSize());
                    password.serializeToStream(serializedData);
                    bundle2.putString("password", Utilities.f(serializedData.toByteArray()));
                    bundle2.putString("phoneFormated", li6Var2.M);
                    bundle2.putString("phoneHash", li6Var2.N);
                    bundle2.putString("code", str);
                    li6Var2.n(new Runnable() {
                        @Override
                        public final void run() {
                            byte b2 = r3;
                            Bundle bundle22 = bundle2;
                            li6 li6Var22 = li6Var2;
                            switch (b2) {
                                case 0:
                                    li6Var22.a0.I1(5, true, bundle22, false);
                                    return;
                                default:
                                    li6Var22.a0.I1(6, true, bundle22, false);
                                    return;
                            }
                        }
                    });
                    return;
                }
                yk6Var2.y1(ve6.M0(2131745790, null), tL_error.text);
                return;
        }
    }

    public ei6(li6 li6Var, TLRPC.TL_error tL_error, TLObject tLObject, String str) {
        this.b = li6Var;
        this.c = tL_error;
        this.d = tLObject;
        this.e = str;
    }
}
