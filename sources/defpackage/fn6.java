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
public final class fn6 implements RequestDelegate {
    public final byte a;
    public final rn6 b;
    public final TLRPC.TL_auth_signIn c;

    public fn6(rn6 rn6Var, TLRPC.TL_auth_signIn tL_auth_signIn, byte b) {
        this.a = b;
        this.b = rn6Var;
        this.c = tL_auth_signIn;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                final rn6 rn6Var = this.b;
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
                        final rn6 rn6Var2 = rn6Var;
                        switch (b) {
                            case 0:
                                byte b2 = rn6Var2.i0;
                                no6 no6Var = rn6Var2.v0;
                                rn6Var2.x(false);
                                if (tL_error2 == null) {
                                    rn6Var2.g0 = false;
                                    no6Var.M1(false, true);
                                    rn6Var2.t();
                                    rn6Var2.s();
                                    if (tLObject2 instanceof TLRPC.TL_auth_authorizationSignUpRequired) {
                                        TLRPC.TL_help_termsOfService tL_help_termsOfService = ((TLRPC.TL_auth_authorizationSignUpRequired) tLObject2).terms_of_service;
                                        if (tL_help_termsOfService != null) {
                                            no6Var.u0 = tL_help_termsOfService;
                                        }
                                        final Bundle bundle = new Bundle();
                                        bundle.putString("phoneFormated", rn6Var2.d);
                                        bundle.putString("phoneHash", rn6Var2.c);
                                        bundle.putString("code", tL_auth_signIn2.phone_code);
                                        rn6Var2.o(new Runnable() {
                                            @Override
                                            public final void run() {
                                                byte b3 = r3;
                                                Bundle bundle2 = bundle;
                                                rn6 rn6Var3 = rn6Var2;
                                                switch (b3) {
                                                    case 0:
                                                        rn6Var3.v0.L1(5, true, bundle2, false);
                                                        return;
                                                    default:
                                                        rn6Var3.v0.L1(6, true, bundle2, false);
                                                        return;
                                                }
                                            }
                                        });
                                    } else {
                                        rn6Var2.o(new d86(rn6Var2, tLObject2, (byte) 25));
                                    }
                                } else {
                                    String str = tL_error2.text;
                                    rn6Var2.h0 = str;
                                    if (str.contains("SESSION_PASSWORD_NEEDED")) {
                                        TL_account.getPassword getpassword = new TL_account.getPassword();
                                        i4 = ((e) no6Var).currentAccount;
                                        ConnectionsManager.getInstance(i4).sendRequest(getpassword, new fn6(rn6Var2, tL_auth_signIn2, (byte) 1), 10);
                                        rn6Var2.t();
                                        rn6Var2.s();
                                    } else {
                                        rn6Var2.g0 = false;
                                        no6Var.M1(false, true);
                                        if ((b2 == 3 && ((i3 = rn6Var2.j0) == 4 || i3 == 2 || i3 == 17 || i3 == 16)) || ((b2 == 2 && ((i2 = rn6Var2.j0) == 4 || i2 == 3)) || (b2 == 4 && ((i = rn6Var2.j0) == 2 || i == 17 || i == 16)))) {
                                            rn6Var2.r();
                                        }
                                        if (b2 == 15) {
                                            uv7.e().a(rn6Var2, 263);
                                        } else if (b2 == 2) {
                                            bm.B3(true);
                                            uv7.e().a(rn6Var2, 263);
                                        } else if (b2 == 3) {
                                            bm.A3(true);
                                            uv7.e().a(rn6Var2, 264);
                                            bm.f3(new fp3((byte) 29));
                                        }
                                        rn6Var2.f0 = true;
                                        if (b2 != 3) {
                                            if (tL_error2.text.contains("PHONE_NUMBER_INVALID")) {
                                                no6Var.A1(ki6.M0(2131745710, null), ki6.M0(2131748900, "InvalidPhoneNumber"));
                                            } else if (!tL_error2.text.contains("PHONE_CODE_EMPTY") && !tL_error2.text.contains("PHONE_CODE_INVALID")) {
                                                if (tL_error2.text.contains("PHONE_CODE_EXPIRED")) {
                                                    rn6Var2.c(true);
                                                    no6Var.L1(0, true, null, true);
                                                    no6Var.A1(ki6.M0(2131745710, null), ki6.M0(2131751980, "CodeExpired"));
                                                } else if (tL_error2.text.startsWith("FLOOD_WAIT")) {
                                                    no6Var.A1(ki6.M0(2131745710, null), ki6.M0(2131750641, "FloodWait"));
                                                } else {
                                                    no6Var.A1(ki6.M0(2131745710, null), ki6.M0(2131751064, "ErrorOccurred") + "\n" + tL_error2.text);
                                                }
                                            } else {
                                                rn6Var2.w();
                                                return;
                                            }
                                            int i5 = 0;
                                            while (true) {
                                                lm2 lm2Var = rn6Var2.f;
                                                zm2[] zm2VarArr = lm2Var.f;
                                                if (i5 < zm2VarArr.length) {
                                                    zm2VarArr[i5].setText("");
                                                    i5++;
                                                } else {
                                                    lm2Var.e = false;
                                                    zm2VarArr[0].requestFocus();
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
                                rn6Var2.g0 = false;
                                no6 no6Var2 = rn6Var2.v0;
                                no6Var2.M1(false, true);
                                if (tL_error2 == null) {
                                    TL_account.Password password = (TL_account.Password) tLObject2;
                                    if (!TwoStepVerificationActivity.c0(password, true)) {
                                        dk.u0(no6Var2.getParentActivity(), ki6.M0(2131743378, "UpdateAppAlert"), true);
                                        return;
                                    }
                                    final Bundle bundle2 = new Bundle();
                                    SerializedData serializedData = new SerializedData(password.getObjectSize());
                                    password.serializeToStream(serializedData);
                                    bundle2.putString("password", Utilities.f(serializedData.toByteArray()));
                                    bundle2.putString("phoneFormated", rn6Var2.d);
                                    bundle2.putString("phoneHash", rn6Var2.c);
                                    bundle2.putString("code", tL_auth_signIn2.phone_code);
                                    rn6Var2.o(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b3 = r3;
                                            Bundle bundle22 = bundle2;
                                            rn6 rn6Var3 = rn6Var2;
                                            switch (b3) {
                                                case 0:
                                                    rn6Var3.v0.L1(5, true, bundle22, false);
                                                    return;
                                                default:
                                                    rn6Var3.v0.L1(6, true, bundle22, false);
                                                    return;
                                            }
                                        }
                                    });
                                    return;
                                }
                                no6Var2.A1(ki6.M0(2131745710, null), tL_error2.text);
                                return;
                        }
                    }
                });
                return;
            default:
                final rn6 rn6Var2 = this.b;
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
                        final rn6 rn6Var22 = rn6Var2;
                        switch (b) {
                            case 0:
                                byte b2 = rn6Var22.i0;
                                no6 no6Var = rn6Var22.v0;
                                rn6Var22.x(false);
                                if (tL_error2 == null) {
                                    rn6Var22.g0 = false;
                                    no6Var.M1(false, true);
                                    rn6Var22.t();
                                    rn6Var22.s();
                                    if (tLObject2 instanceof TLRPC.TL_auth_authorizationSignUpRequired) {
                                        TLRPC.TL_help_termsOfService tL_help_termsOfService = ((TLRPC.TL_auth_authorizationSignUpRequired) tLObject2).terms_of_service;
                                        if (tL_help_termsOfService != null) {
                                            no6Var.u0 = tL_help_termsOfService;
                                        }
                                        final Bundle bundle = new Bundle();
                                        bundle.putString("phoneFormated", rn6Var22.d);
                                        bundle.putString("phoneHash", rn6Var22.c);
                                        bundle.putString("code", tL_auth_signIn22.phone_code);
                                        rn6Var22.o(new Runnable() {
                                            @Override
                                            public final void run() {
                                                byte b3 = r3;
                                                Bundle bundle22 = bundle;
                                                rn6 rn6Var3 = rn6Var22;
                                                switch (b3) {
                                                    case 0:
                                                        rn6Var3.v0.L1(5, true, bundle22, false);
                                                        return;
                                                    default:
                                                        rn6Var3.v0.L1(6, true, bundle22, false);
                                                        return;
                                                }
                                            }
                                        });
                                    } else {
                                        rn6Var22.o(new d86(rn6Var22, tLObject2, (byte) 25));
                                    }
                                } else {
                                    String str = tL_error2.text;
                                    rn6Var22.h0 = str;
                                    if (str.contains("SESSION_PASSWORD_NEEDED")) {
                                        TL_account.getPassword getpassword = new TL_account.getPassword();
                                        i4 = ((e) no6Var).currentAccount;
                                        ConnectionsManager.getInstance(i4).sendRequest(getpassword, new fn6(rn6Var22, tL_auth_signIn22, (byte) 1), 10);
                                        rn6Var22.t();
                                        rn6Var22.s();
                                    } else {
                                        rn6Var22.g0 = false;
                                        no6Var.M1(false, true);
                                        if ((b2 == 3 && ((i3 = rn6Var22.j0) == 4 || i3 == 2 || i3 == 17 || i3 == 16)) || ((b2 == 2 && ((i2 = rn6Var22.j0) == 4 || i2 == 3)) || (b2 == 4 && ((i = rn6Var22.j0) == 2 || i == 17 || i == 16)))) {
                                            rn6Var22.r();
                                        }
                                        if (b2 == 15) {
                                            uv7.e().a(rn6Var22, 263);
                                        } else if (b2 == 2) {
                                            bm.B3(true);
                                            uv7.e().a(rn6Var22, 263);
                                        } else if (b2 == 3) {
                                            bm.A3(true);
                                            uv7.e().a(rn6Var22, 264);
                                            bm.f3(new fp3((byte) 29));
                                        }
                                        rn6Var22.f0 = true;
                                        if (b2 != 3) {
                                            if (tL_error2.text.contains("PHONE_NUMBER_INVALID")) {
                                                no6Var.A1(ki6.M0(2131745710, null), ki6.M0(2131748900, "InvalidPhoneNumber"));
                                            } else if (!tL_error2.text.contains("PHONE_CODE_EMPTY") && !tL_error2.text.contains("PHONE_CODE_INVALID")) {
                                                if (tL_error2.text.contains("PHONE_CODE_EXPIRED")) {
                                                    rn6Var22.c(true);
                                                    no6Var.L1(0, true, null, true);
                                                    no6Var.A1(ki6.M0(2131745710, null), ki6.M0(2131751980, "CodeExpired"));
                                                } else if (tL_error2.text.startsWith("FLOOD_WAIT")) {
                                                    no6Var.A1(ki6.M0(2131745710, null), ki6.M0(2131750641, "FloodWait"));
                                                } else {
                                                    no6Var.A1(ki6.M0(2131745710, null), ki6.M0(2131751064, "ErrorOccurred") + "\n" + tL_error2.text);
                                                }
                                            } else {
                                                rn6Var22.w();
                                                return;
                                            }
                                            int i5 = 0;
                                            while (true) {
                                                lm2 lm2Var = rn6Var22.f;
                                                zm2[] zm2VarArr = lm2Var.f;
                                                if (i5 < zm2VarArr.length) {
                                                    zm2VarArr[i5].setText("");
                                                    i5++;
                                                } else {
                                                    lm2Var.e = false;
                                                    zm2VarArr[0].requestFocus();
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
                                rn6Var22.g0 = false;
                                no6 no6Var2 = rn6Var22.v0;
                                no6Var2.M1(false, true);
                                if (tL_error2 == null) {
                                    TL_account.Password password = (TL_account.Password) tLObject2;
                                    if (!TwoStepVerificationActivity.c0(password, true)) {
                                        dk.u0(no6Var2.getParentActivity(), ki6.M0(2131743378, "UpdateAppAlert"), true);
                                        return;
                                    }
                                    final Bundle bundle2 = new Bundle();
                                    SerializedData serializedData = new SerializedData(password.getObjectSize());
                                    password.serializeToStream(serializedData);
                                    bundle2.putString("password", Utilities.f(serializedData.toByteArray()));
                                    bundle2.putString("phoneFormated", rn6Var22.d);
                                    bundle2.putString("phoneHash", rn6Var22.c);
                                    bundle2.putString("code", tL_auth_signIn22.phone_code);
                                    rn6Var22.o(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b3 = r3;
                                            Bundle bundle22 = bundle2;
                                            rn6 rn6Var3 = rn6Var22;
                                            switch (b3) {
                                                case 0:
                                                    rn6Var3.v0.L1(5, true, bundle22, false);
                                                    return;
                                                default:
                                                    rn6Var3.v0.L1(6, true, bundle22, false);
                                                    return;
                                            }
                                        }
                                    });
                                    return;
                                }
                                no6Var2.A1(ki6.M0(2131745710, null), tL_error2.text);
                                return;
                        }
                    }
                });
                return;
        }
    }
}
