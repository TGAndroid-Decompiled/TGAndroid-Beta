package defpackage;

import android.os.Bundle;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.TwoStepVerificationActivity;
public final class fm6 implements RequestDelegate {
    public final byte a;
    public final rm6 b;
    public final TLRPC.TL_auth_signIn c;

    public fm6(rm6 rm6Var, TLRPC.TL_auth_signIn tL_auth_signIn, byte b) {
        this.a = b;
        this.b = rm6Var;
        this.c = tL_auth_signIn;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                final rm6 rm6Var = this.b;
                final TLRPC.TL_auth_signIn tL_auth_signIn = this.c;
                bm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        int i;
                        int i2;
                        int i3;
                        int i4;
                        byte b = r5;
                        TLRPC.TL_auth_signIn tL_auth_signIn2 = tL_auth_signIn;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        final rm6 rm6Var2 = rm6Var;
                        switch (b) {
                            case 0:
                                byte b2 = rm6Var2.i0;
                                nn6 nn6Var = rm6Var2.v0;
                                rm6Var2.x(false);
                                if (tL_error2 == null) {
                                    rm6Var2.g0 = false;
                                    nn6Var.L1(false, true);
                                    rm6Var2.t();
                                    rm6Var2.s();
                                    if (tLObject2 instanceof TLRPC.TL_auth_authorizationSignUpRequired) {
                                        TLRPC.TL_help_termsOfService tL_help_termsOfService = ((TLRPC.TL_auth_authorizationSignUpRequired) tLObject2).terms_of_service;
                                        if (tL_help_termsOfService != null) {
                                            nn6Var.u0 = tL_help_termsOfService;
                                        }
                                        final Bundle bundle = new Bundle();
                                        bundle.putString("phoneFormated", rm6Var2.d);
                                        bundle.putString("phoneHash", rm6Var2.c);
                                        bundle.putString("code", tL_auth_signIn2.phone_code);
                                        rm6Var2.o(new Runnable() {
                                            @Override
                                            public final void run() {
                                                byte b3 = r3;
                                                Bundle bundle2 = bundle;
                                                rm6 rm6Var3 = rm6Var2;
                                                switch (b3) {
                                                    case 0:
                                                        rm6Var3.v0.K1(5, true, bundle2, false);
                                                        return;
                                                    default:
                                                        rm6Var3.v0.K1(6, true, bundle2, false);
                                                        return;
                                                }
                                            }
                                        });
                                    } else {
                                        rm6Var2.o(new g76(rm6Var2, tLObject2, (byte) 25));
                                    }
                                } else {
                                    String str = tL_error2.text;
                                    rm6Var2.h0 = str;
                                    if (str.contains("SESSION_PASSWORD_NEEDED")) {
                                        TL_account.getPassword getpassword = new TL_account.getPassword();
                                        i4 = ((e) nn6Var).currentAccount;
                                        ConnectionsManager.getInstance(i4).sendRequest(getpassword, new fm6(rm6Var2, tL_auth_signIn2, (byte) 1), 10);
                                        rm6Var2.t();
                                        rm6Var2.s();
                                    } else {
                                        rm6Var2.g0 = false;
                                        nn6Var.L1(false, true);
                                        if ((b2 == 3 && ((i3 = rm6Var2.j0) == 4 || i3 == 2 || i3 == 17 || i3 == 16)) || ((b2 == 2 && ((i2 = rm6Var2.j0) == 4 || i2 == 3)) || (b2 == 4 && ((i = rm6Var2.j0) == 2 || i == 17 || i == 16)))) {
                                            rm6Var2.r();
                                        }
                                        if (b2 == 15) {
                                            dv7.e().a(rm6Var2, 263);
                                        } else if (b2 == 2) {
                                            bm.B3(true);
                                            dv7.e().a(rm6Var2, 263);
                                        } else if (b2 == 3) {
                                            bm.A3(true);
                                            dv7.e().a(rm6Var2, 264);
                                            bm.f3(new lm6((byte) 0));
                                        }
                                        rm6Var2.f0 = true;
                                        if (b2 != 3) {
                                            if (tL_error2.text.contains("PHONE_NUMBER_INVALID")) {
                                                nn6Var.z1(kh6.M0(2131745734, null), kh6.M0(2131748917, "InvalidPhoneNumber"));
                                            } else if (!tL_error2.text.contains("PHONE_CODE_EMPTY") && !tL_error2.text.contains("PHONE_CODE_INVALID")) {
                                                if (tL_error2.text.contains("PHONE_CODE_EXPIRED")) {
                                                    rm6Var2.c(true);
                                                    nn6Var.K1(0, true, null, true);
                                                    nn6Var.z1(kh6.M0(2131745734, null), kh6.M0(2131751979, "CodeExpired"));
                                                } else if (tL_error2.text.startsWith("FLOOD_WAIT")) {
                                                    nn6Var.z1(kh6.M0(2131745734, null), kh6.M0(2131750640, "FloodWait"));
                                                } else {
                                                    nn6Var.z1(kh6.M0(2131745734, null), kh6.M0(2131751063, "ErrorOccurred") + "\n" + tL_error2.text);
                                                }
                                            } else {
                                                rm6Var2.w();
                                                return;
                                            }
                                            int i5 = 0;
                                            while (true) {
                                                zl2 zl2Var = rm6Var2.f;
                                                nm2[] nm2VarArr = zl2Var.f;
                                                if (i5 < nm2VarArr.length) {
                                                    nm2VarArr[i5].setText("");
                                                    i5++;
                                                } else {
                                                    zl2Var.e = false;
                                                    nm2VarArr[0].requestFocus();
                                                    return;
                                                }
                                            }
                                        } else {
                                            return;
                                        }
                                    }
                                }
                                if (b2 == 3) {
                                    bm.U();
                                    bm.A3(false);
                                    return;
                                }
                                return;
                            default:
                                rm6Var2.g0 = false;
                                nn6 nn6Var2 = rm6Var2.v0;
                                nn6Var2.L1(false, true);
                                if (tL_error2 == null) {
                                    TL_account.Password password = (TL_account.Password) tLObject2;
                                    if (!TwoStepVerificationActivity.b0(password, true)) {
                                        dk.u0(nn6Var2.getParentActivity(), kh6.M0(2131743408, "UpdateAppAlert"), true);
                                        return;
                                    }
                                    final Bundle bundle2 = new Bundle();
                                    SerializedData serializedData = new SerializedData(password.getObjectSize());
                                    password.serializeToStream(serializedData);
                                    bundle2.putString("password", Utilities.f(serializedData.toByteArray()));
                                    bundle2.putString("phoneFormated", rm6Var2.d);
                                    bundle2.putString("phoneHash", rm6Var2.c);
                                    bundle2.putString("code", tL_auth_signIn2.phone_code);
                                    rm6Var2.o(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b3 = r3;
                                            Bundle bundle22 = bundle2;
                                            rm6 rm6Var3 = rm6Var2;
                                            switch (b3) {
                                                case 0:
                                                    rm6Var3.v0.K1(5, true, bundle22, false);
                                                    return;
                                                default:
                                                    rm6Var3.v0.K1(6, true, bundle22, false);
                                                    return;
                                            }
                                        }
                                    });
                                    return;
                                }
                                nn6Var2.z1(kh6.M0(2131745734, null), tL_error2.text);
                                return;
                        }
                    }
                });
                return;
            default:
                final rm6 rm6Var2 = this.b;
                final TLRPC.TL_auth_signIn tL_auth_signIn2 = this.c;
                bm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        int i;
                        int i2;
                        int i3;
                        int i4;
                        byte b = r5;
                        TLRPC.TL_auth_signIn tL_auth_signIn22 = tL_auth_signIn2;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        final rm6 rm6Var22 = rm6Var2;
                        switch (b) {
                            case 0:
                                byte b2 = rm6Var22.i0;
                                nn6 nn6Var = rm6Var22.v0;
                                rm6Var22.x(false);
                                if (tL_error2 == null) {
                                    rm6Var22.g0 = false;
                                    nn6Var.L1(false, true);
                                    rm6Var22.t();
                                    rm6Var22.s();
                                    if (tLObject2 instanceof TLRPC.TL_auth_authorizationSignUpRequired) {
                                        TLRPC.TL_help_termsOfService tL_help_termsOfService = ((TLRPC.TL_auth_authorizationSignUpRequired) tLObject2).terms_of_service;
                                        if (tL_help_termsOfService != null) {
                                            nn6Var.u0 = tL_help_termsOfService;
                                        }
                                        final Bundle bundle = new Bundle();
                                        bundle.putString("phoneFormated", rm6Var22.d);
                                        bundle.putString("phoneHash", rm6Var22.c);
                                        bundle.putString("code", tL_auth_signIn22.phone_code);
                                        rm6Var22.o(new Runnable() {
                                            @Override
                                            public final void run() {
                                                byte b3 = r3;
                                                Bundle bundle22 = bundle;
                                                rm6 rm6Var3 = rm6Var22;
                                                switch (b3) {
                                                    case 0:
                                                        rm6Var3.v0.K1(5, true, bundle22, false);
                                                        return;
                                                    default:
                                                        rm6Var3.v0.K1(6, true, bundle22, false);
                                                        return;
                                                }
                                            }
                                        });
                                    } else {
                                        rm6Var22.o(new g76(rm6Var22, tLObject2, (byte) 25));
                                    }
                                } else {
                                    String str = tL_error2.text;
                                    rm6Var22.h0 = str;
                                    if (str.contains("SESSION_PASSWORD_NEEDED")) {
                                        TL_account.getPassword getpassword = new TL_account.getPassword();
                                        i4 = ((e) nn6Var).currentAccount;
                                        ConnectionsManager.getInstance(i4).sendRequest(getpassword, new fm6(rm6Var22, tL_auth_signIn22, (byte) 1), 10);
                                        rm6Var22.t();
                                        rm6Var22.s();
                                    } else {
                                        rm6Var22.g0 = false;
                                        nn6Var.L1(false, true);
                                        if ((b2 == 3 && ((i3 = rm6Var22.j0) == 4 || i3 == 2 || i3 == 17 || i3 == 16)) || ((b2 == 2 && ((i2 = rm6Var22.j0) == 4 || i2 == 3)) || (b2 == 4 && ((i = rm6Var22.j0) == 2 || i == 17 || i == 16)))) {
                                            rm6Var22.r();
                                        }
                                        if (b2 == 15) {
                                            dv7.e().a(rm6Var22, 263);
                                        } else if (b2 == 2) {
                                            bm.B3(true);
                                            dv7.e().a(rm6Var22, 263);
                                        } else if (b2 == 3) {
                                            bm.A3(true);
                                            dv7.e().a(rm6Var22, 264);
                                            bm.f3(new lm6((byte) 0));
                                        }
                                        rm6Var22.f0 = true;
                                        if (b2 != 3) {
                                            if (tL_error2.text.contains("PHONE_NUMBER_INVALID")) {
                                                nn6Var.z1(kh6.M0(2131745734, null), kh6.M0(2131748917, "InvalidPhoneNumber"));
                                            } else if (!tL_error2.text.contains("PHONE_CODE_EMPTY") && !tL_error2.text.contains("PHONE_CODE_INVALID")) {
                                                if (tL_error2.text.contains("PHONE_CODE_EXPIRED")) {
                                                    rm6Var22.c(true);
                                                    nn6Var.K1(0, true, null, true);
                                                    nn6Var.z1(kh6.M0(2131745734, null), kh6.M0(2131751979, "CodeExpired"));
                                                } else if (tL_error2.text.startsWith("FLOOD_WAIT")) {
                                                    nn6Var.z1(kh6.M0(2131745734, null), kh6.M0(2131750640, "FloodWait"));
                                                } else {
                                                    nn6Var.z1(kh6.M0(2131745734, null), kh6.M0(2131751063, "ErrorOccurred") + "\n" + tL_error2.text);
                                                }
                                            } else {
                                                rm6Var22.w();
                                                return;
                                            }
                                            int i5 = 0;
                                            while (true) {
                                                zl2 zl2Var = rm6Var22.f;
                                                nm2[] nm2VarArr = zl2Var.f;
                                                if (i5 < nm2VarArr.length) {
                                                    nm2VarArr[i5].setText("");
                                                    i5++;
                                                } else {
                                                    zl2Var.e = false;
                                                    nm2VarArr[0].requestFocus();
                                                    return;
                                                }
                                            }
                                        } else {
                                            return;
                                        }
                                    }
                                }
                                if (b2 == 3) {
                                    bm.U();
                                    bm.A3(false);
                                    return;
                                }
                                return;
                            default:
                                rm6Var22.g0 = false;
                                nn6 nn6Var2 = rm6Var22.v0;
                                nn6Var2.L1(false, true);
                                if (tL_error2 == null) {
                                    TL_account.Password password = (TL_account.Password) tLObject2;
                                    if (!TwoStepVerificationActivity.b0(password, true)) {
                                        dk.u0(nn6Var2.getParentActivity(), kh6.M0(2131743408, "UpdateAppAlert"), true);
                                        return;
                                    }
                                    final Bundle bundle2 = new Bundle();
                                    SerializedData serializedData = new SerializedData(password.getObjectSize());
                                    password.serializeToStream(serializedData);
                                    bundle2.putString("password", Utilities.f(serializedData.toByteArray()));
                                    bundle2.putString("phoneFormated", rm6Var22.d);
                                    bundle2.putString("phoneHash", rm6Var22.c);
                                    bundle2.putString("code", tL_auth_signIn22.phone_code);
                                    rm6Var22.o(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b3 = r3;
                                            Bundle bundle22 = bundle2;
                                            rm6 rm6Var3 = rm6Var22;
                                            switch (b3) {
                                                case 0:
                                                    rm6Var3.v0.K1(5, true, bundle22, false);
                                                    return;
                                                default:
                                                    rm6Var3.v0.K1(6, true, bundle22, false);
                                                    return;
                                            }
                                        }
                                    });
                                    return;
                                }
                                nn6Var2.z1(kh6.M0(2131745734, null), tL_error2.text);
                                return;
                        }
                    }
                });
                return;
        }
    }
}
