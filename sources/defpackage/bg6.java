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
public final class bg6 implements Runnable {
    public final byte a = 0;
    public final ig6 b;
    public final TLRPC.TL_error c;
    public final TLObject d;
    public final String e;

    public bg6(ig6 ig6Var, TLRPC.TL_error tL_error, String str, TLObject tLObject) {
        this.b = ig6Var;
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
        final ig6 ig6Var = this.b;
        switch (b) {
            case 0:
                gg6 gg6Var = ig6Var.a;
                vi6 vi6Var = ig6Var.a0;
                vi6Var.x1(false, true);
                if (tL_error == null) {
                    ig6Var.F = false;
                    vi6Var.J1(false, true);
                    final Bundle bundle = new Bundle();
                    bundle.putString("phone", ig6Var.J);
                    bundle.putString("ephone", ig6Var.K);
                    bundle.putString("phoneFormated", ig6Var.M);
                    bundle.putString("phoneHash", ig6Var.N);
                    bundle.putString("code", str);
                    if (tLObject instanceof TLRPC.TL_auth_authorizationSignUpRequired) {
                        TLRPC.TL_help_termsOfService tL_help_termsOfService = ((TLRPC.TL_auth_authorizationSignUpRequired) tLObject).terms_of_service;
                        if (tL_help_termsOfService != null) {
                            vi6Var.s0 = tL_help_termsOfService;
                        }
                        ig6Var.n(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r3;
                                Bundle bundle2 = bundle;
                                ig6 ig6Var2 = ig6Var;
                                switch (b2) {
                                    case 0:
                                        ig6Var2.a0.I1(5, true, bundle2, false);
                                        return;
                                    default:
                                        ig6Var2.a0.I1(6, true, bundle2, false);
                                        return;
                                }
                            }
                        });
                    } else {
                        ig6Var.n(new lt5(ig6Var, tLObject, bundle, (byte) 24));
                    }
                } else if (tL_error.text.contains("SESSION_PASSWORD_NEEDED")) {
                    TL_account.getPassword getpassword = new TL_account.getPassword();
                    i = ((e) vi6Var).currentAccount;
                    ConnectionsManager.getInstance(i).sendRequest(getpassword, new zf6(ig6Var, str, (byte) 1), 10);
                } else {
                    ig6Var.F = false;
                    vi6Var.J1(false, true);
                    if (tL_error.text.contains("EMAIL_ADDRESS_INVALID")) {
                        vi6Var.y1(sc6.M0(2131745790, null), sc6.M0(2131751161, null));
                    } else if (tL_error.text.contains("PHONE_NUMBER_INVALID")) {
                        vi6Var.y1(sc6.M0(2131745790, null), sc6.M0(2131748925, "InvalidPhoneNumber"));
                    } else if (!tL_error.text.contains("CODE_EMPTY") && !tL_error.text.contains("CODE_INVALID") && !tL_error.text.contains("EMAIL_CODE_INVALID") && !tL_error.text.contains("PHONE_CODE_INVALID")) {
                        if (tL_error.text.contains("EMAIL_NOT_ALLOWED")) {
                            vi6Var.y1(sc6.M0(2131745790, null), sc6.M0(2131751157, null));
                        } else if (tL_error.text.contains("EMAIL_TOKEN_INVALID")) {
                            vi6Var.y1(sc6.M0(2131745790, null), sc6.M0(2131751154, null));
                        } else if (tL_error.text.contains("EMAIL_VERIFY_EXPIRED")) {
                            vi6Var.I1(0, true, null, true);
                            vi6Var.y1(sc6.M0(2131745790, null), sc6.M0(2131751978, "CodeExpired"));
                        } else if (tL_error.text.startsWith("FLOOD_WAIT")) {
                            vi6Var.y1(sc6.M0(2131745790, null), sc6.M0(2131750639, "FloodWait"));
                        } else {
                            vi6Var.y1(sc6.M0(2131745790, null), sc6.M0(2131751062, "ErrorOccurred") + "\n" + tL_error.text);
                        }
                    } else {
                        cg6 cg6Var = ig6Var.T;
                        hg6 hg6Var = ig6Var.R;
                        try {
                            gg6Var.performHapticFeedback(3, 2);
                        } catch (Exception unused) {
                        }
                        int i2 = 0;
                        while (true) {
                            xk2[] xk2VarArr = gg6Var.f;
                            if (i2 < xk2VarArr.length) {
                                xk2VarArr[i2].setText("");
                                gg6Var.f[i2].A(1.0f);
                                i2++;
                            } else {
                                if (hg6Var.getCurrentView() == ig6Var.e) {
                                    hg6Var.showNext();
                                    gl.U3(ig6Var.h, false, 1.0f, true, true);
                                }
                                gg6Var.f[0].requestFocus();
                                gl.B3(10.0f, gg6Var, new cg6(ig6Var, (byte) 3));
                                ig6Var.removeCallbacks(cg6Var);
                                ig6Var.postDelayed(cg6Var, 5000L);
                                ig6Var.S = true;
                            }
                        }
                    }
                    if (gg6Var.f != null) {
                        int i3 = 0;
                        while (true) {
                            xk2[] xk2VarArr2 = gg6Var.f;
                            if (i3 < xk2VarArr2.length) {
                                xk2VarArr2[i3].setText("");
                                i3++;
                            } else {
                                xk2VarArr2[0].requestFocus();
                            }
                        }
                    }
                    gg6Var.e = false;
                }
                ig6Var.G = null;
                return;
            default:
                ig6Var.F = false;
                vi6 vi6Var2 = ig6Var.a0;
                vi6Var2.J1(false, true);
                if (tL_error == null) {
                    TL_account.Password password = (TL_account.Password) tLObject;
                    if (!TwoStepVerificationActivity.Z(password, true)) {
                        ij.u0(vi6Var2.getParentActivity(), sc6.M0(2131743467, "UpdateAppAlert"), true);
                        return;
                    }
                    final Bundle bundle2 = new Bundle();
                    SerializedData serializedData = new SerializedData(password.getObjectSize());
                    password.serializeToStream(serializedData);
                    bundle2.putString("password", Utilities.f(serializedData.toByteArray()));
                    bundle2.putString("phoneFormated", ig6Var.M);
                    bundle2.putString("phoneHash", ig6Var.N);
                    bundle2.putString("code", str);
                    ig6Var.n(new Runnable() {
                        @Override
                        public final void run() {
                            byte b2 = r3;
                            Bundle bundle22 = bundle2;
                            ig6 ig6Var2 = ig6Var;
                            switch (b2) {
                                case 0:
                                    ig6Var2.a0.I1(5, true, bundle22, false);
                                    return;
                                default:
                                    ig6Var2.a0.I1(6, true, bundle22, false);
                                    return;
                            }
                        }
                    });
                    return;
                }
                vi6Var2.y1(sc6.M0(2131745790, null), tL_error.text);
                return;
        }
    }

    public bg6(ig6 ig6Var, TLRPC.TL_error tL_error, TLObject tLObject, String str) {
        this.b = ig6Var;
        this.c = tL_error;
        this.d = tLObject;
        this.e = str;
    }
}
