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
public final class kk6 implements RequestDelegate {
    public final byte a;
    public final wk6 b;
    public final TLRPC.TL_auth_signIn c;

    public kk6(wk6 wk6Var, TLRPC.TL_auth_signIn tL_auth_signIn, byte b) {
        this.a = b;
        this.b = wk6Var;
        this.c = tL_auth_signIn;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                final wk6 wk6Var = this.b;
                final TLRPC.TL_auth_signIn tL_auth_signIn = this.c;
                pl.e3(new Runnable() {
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
                        final wk6 wk6Var2 = wk6Var;
                        switch (b) {
                            case 0:
                                byte b2 = wk6Var2.i0;
                                tl6 tl6Var = wk6Var2.v0;
                                wk6Var2.y(false);
                                if (tL_error2 == null) {
                                    wk6Var2.g0 = false;
                                    tl6Var.K1(false, true);
                                    wk6Var2.t();
                                    wk6Var2.s();
                                    if (tLObject2 instanceof TLRPC.TL_auth_authorizationSignUpRequired) {
                                        TLRPC.TL_help_termsOfService tL_help_termsOfService = ((TLRPC.TL_auth_authorizationSignUpRequired) tLObject2).terms_of_service;
                                        if (tL_help_termsOfService != null) {
                                            tl6Var.s0 = tL_help_termsOfService;
                                        }
                                        final Bundle bundle = new Bundle();
                                        bundle.putString("phoneFormated", wk6Var2.d);
                                        bundle.putString("phoneHash", wk6Var2.c);
                                        bundle.putString("code", tL_auth_signIn2.phone_code);
                                        wk6Var2.o(new Runnable() {
                                            @Override
                                            public final void run() {
                                                byte b3 = r3;
                                                Bundle bundle2 = bundle;
                                                wk6 wk6Var3 = wk6Var2;
                                                switch (b3) {
                                                    case 0:
                                                        wk6Var3.v0.J1(5, true, bundle2, false);
                                                        return;
                                                    default:
                                                        wk6Var3.v0.J1(6, true, bundle2, false);
                                                        return;
                                                }
                                            }
                                        });
                                    } else {
                                        wk6Var2.o(new y96(wk6Var2, tLObject2, (byte) 20));
                                    }
                                } else {
                                    String str = tL_error2.text;
                                    wk6Var2.h0 = str;
                                    if (str.contains("SESSION_PASSWORD_NEEDED")) {
                                        TL_account.getPassword getpassword = new TL_account.getPassword();
                                        i4 = ((e) tl6Var).currentAccount;
                                        ConnectionsManager.getInstance(i4).sendRequest(getpassword, new kk6(wk6Var2, tL_auth_signIn2, (byte) 1), 10);
                                        wk6Var2.t();
                                        wk6Var2.s();
                                    } else {
                                        wk6Var2.g0 = false;
                                        tl6Var.K1(false, true);
                                        if ((b2 == 3 && ((i3 = wk6Var2.j0) == 4 || i3 == 2 || i3 == 17 || i3 == 16)) || ((b2 == 2 && ((i2 = wk6Var2.j0) == 4 || i2 == 3)) || (b2 == 4 && ((i = wk6Var2.j0) == 2 || i == 17 || i == 16)))) {
                                            wk6Var2.r();
                                        }
                                        if (b2 == 15) {
                                            es7.e().a(wk6Var2, 261);
                                        } else if (b2 == 2) {
                                            pl.A3(true);
                                            es7.e().a(wk6Var2, 261);
                                        } else if (b2 == 3) {
                                            pl.z3(true);
                                            es7.e().a(wk6Var2, 262);
                                            pl.e3(new ho3((byte) 29));
                                        }
                                        wk6Var2.f0 = true;
                                        if (b2 != 3) {
                                            if (tL_error2.text.contains("PHONE_NUMBER_INVALID")) {
                                                tl6Var.z1(qf6.M0(2131745783, null), qf6.M0(2131748925, "InvalidPhoneNumber"));
                                            } else if (!tL_error2.text.contains("PHONE_CODE_EMPTY") && !tL_error2.text.contains("PHONE_CODE_INVALID")) {
                                                if (tL_error2.text.contains("PHONE_CODE_EXPIRED")) {
                                                    wk6Var2.c(true);
                                                    tl6Var.J1(0, true, null, true);
                                                    tl6Var.z1(qf6.M0(2131745783, null), qf6.M0(2131751978, "CodeExpired"));
                                                } else if (tL_error2.text.startsWith("FLOOD_WAIT")) {
                                                    tl6Var.z1(qf6.M0(2131745783, null), qf6.M0(2131750639, "FloodWait"));
                                                } else {
                                                    tl6Var.z1(qf6.M0(2131745783, null), qf6.M0(2131751062, "ErrorOccurred") + "\n" + tL_error2.text);
                                                }
                                            } else {
                                                wk6Var2.w();
                                                return;
                                            }
                                            int i5 = 0;
                                            while (true) {
                                                rl2 rl2Var = wk6Var2.f;
                                                fm2[] fm2VarArr = rl2Var.f;
                                                if (i5 < fm2VarArr.length) {
                                                    fm2VarArr[i5].setText("");
                                                    i5++;
                                                } else {
                                                    rl2Var.e = false;
                                                    fm2VarArr[0].requestFocus();
                                                    return;
                                                }
                                            }
                                        } else {
                                            return;
                                        }
                                    }
                                }
                                if (b2 == 3) {
                                    pl.U();
                                    pl.z3(false);
                                    return;
                                }
                                return;
                            default:
                                wk6Var2.g0 = false;
                                tl6 tl6Var2 = wk6Var2.v0;
                                tl6Var2.K1(false, true);
                                if (tL_error2 == null) {
                                    TL_account.Password password = (TL_account.Password) tLObject2;
                                    if (!TwoStepVerificationActivity.b0(password, true)) {
                                        rj.u0(tl6Var2.getParentActivity(), qf6.M0(2131743459, "UpdateAppAlert"), true);
                                        return;
                                    }
                                    final Bundle bundle2 = new Bundle();
                                    SerializedData serializedData = new SerializedData(password.getObjectSize());
                                    password.serializeToStream(serializedData);
                                    bundle2.putString("password", Utilities.f(serializedData.toByteArray()));
                                    bundle2.putString("phoneFormated", wk6Var2.d);
                                    bundle2.putString("phoneHash", wk6Var2.c);
                                    bundle2.putString("code", tL_auth_signIn2.phone_code);
                                    wk6Var2.o(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b3 = r3;
                                            Bundle bundle22 = bundle2;
                                            wk6 wk6Var3 = wk6Var2;
                                            switch (b3) {
                                                case 0:
                                                    wk6Var3.v0.J1(5, true, bundle22, false);
                                                    return;
                                                default:
                                                    wk6Var3.v0.J1(6, true, bundle22, false);
                                                    return;
                                            }
                                        }
                                    });
                                    return;
                                }
                                tl6Var2.z1(qf6.M0(2131745783, null), tL_error2.text);
                                return;
                        }
                    }
                });
                return;
            default:
                final wk6 wk6Var2 = this.b;
                final TLRPC.TL_auth_signIn tL_auth_signIn2 = this.c;
                pl.e3(new Runnable() {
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
                        final wk6 wk6Var22 = wk6Var2;
                        switch (b) {
                            case 0:
                                byte b2 = wk6Var22.i0;
                                tl6 tl6Var = wk6Var22.v0;
                                wk6Var22.y(false);
                                if (tL_error2 == null) {
                                    wk6Var22.g0 = false;
                                    tl6Var.K1(false, true);
                                    wk6Var22.t();
                                    wk6Var22.s();
                                    if (tLObject2 instanceof TLRPC.TL_auth_authorizationSignUpRequired) {
                                        TLRPC.TL_help_termsOfService tL_help_termsOfService = ((TLRPC.TL_auth_authorizationSignUpRequired) tLObject2).terms_of_service;
                                        if (tL_help_termsOfService != null) {
                                            tl6Var.s0 = tL_help_termsOfService;
                                        }
                                        final Bundle bundle = new Bundle();
                                        bundle.putString("phoneFormated", wk6Var22.d);
                                        bundle.putString("phoneHash", wk6Var22.c);
                                        bundle.putString("code", tL_auth_signIn22.phone_code);
                                        wk6Var22.o(new Runnable() {
                                            @Override
                                            public final void run() {
                                                byte b3 = r3;
                                                Bundle bundle22 = bundle;
                                                wk6 wk6Var3 = wk6Var22;
                                                switch (b3) {
                                                    case 0:
                                                        wk6Var3.v0.J1(5, true, bundle22, false);
                                                        return;
                                                    default:
                                                        wk6Var3.v0.J1(6, true, bundle22, false);
                                                        return;
                                                }
                                            }
                                        });
                                    } else {
                                        wk6Var22.o(new y96(wk6Var22, tLObject2, (byte) 20));
                                    }
                                } else {
                                    String str = tL_error2.text;
                                    wk6Var22.h0 = str;
                                    if (str.contains("SESSION_PASSWORD_NEEDED")) {
                                        TL_account.getPassword getpassword = new TL_account.getPassword();
                                        i4 = ((e) tl6Var).currentAccount;
                                        ConnectionsManager.getInstance(i4).sendRequest(getpassword, new kk6(wk6Var22, tL_auth_signIn22, (byte) 1), 10);
                                        wk6Var22.t();
                                        wk6Var22.s();
                                    } else {
                                        wk6Var22.g0 = false;
                                        tl6Var.K1(false, true);
                                        if ((b2 == 3 && ((i3 = wk6Var22.j0) == 4 || i3 == 2 || i3 == 17 || i3 == 16)) || ((b2 == 2 && ((i2 = wk6Var22.j0) == 4 || i2 == 3)) || (b2 == 4 && ((i = wk6Var22.j0) == 2 || i == 17 || i == 16)))) {
                                            wk6Var22.r();
                                        }
                                        if (b2 == 15) {
                                            es7.e().a(wk6Var22, 261);
                                        } else if (b2 == 2) {
                                            pl.A3(true);
                                            es7.e().a(wk6Var22, 261);
                                        } else if (b2 == 3) {
                                            pl.z3(true);
                                            es7.e().a(wk6Var22, 262);
                                            pl.e3(new ho3((byte) 29));
                                        }
                                        wk6Var22.f0 = true;
                                        if (b2 != 3) {
                                            if (tL_error2.text.contains("PHONE_NUMBER_INVALID")) {
                                                tl6Var.z1(qf6.M0(2131745783, null), qf6.M0(2131748925, "InvalidPhoneNumber"));
                                            } else if (!tL_error2.text.contains("PHONE_CODE_EMPTY") && !tL_error2.text.contains("PHONE_CODE_INVALID")) {
                                                if (tL_error2.text.contains("PHONE_CODE_EXPIRED")) {
                                                    wk6Var22.c(true);
                                                    tl6Var.J1(0, true, null, true);
                                                    tl6Var.z1(qf6.M0(2131745783, null), qf6.M0(2131751978, "CodeExpired"));
                                                } else if (tL_error2.text.startsWith("FLOOD_WAIT")) {
                                                    tl6Var.z1(qf6.M0(2131745783, null), qf6.M0(2131750639, "FloodWait"));
                                                } else {
                                                    tl6Var.z1(qf6.M0(2131745783, null), qf6.M0(2131751062, "ErrorOccurred") + "\n" + tL_error2.text);
                                                }
                                            } else {
                                                wk6Var22.w();
                                                return;
                                            }
                                            int i5 = 0;
                                            while (true) {
                                                rl2 rl2Var = wk6Var22.f;
                                                fm2[] fm2VarArr = rl2Var.f;
                                                if (i5 < fm2VarArr.length) {
                                                    fm2VarArr[i5].setText("");
                                                    i5++;
                                                } else {
                                                    rl2Var.e = false;
                                                    fm2VarArr[0].requestFocus();
                                                    return;
                                                }
                                            }
                                        } else {
                                            return;
                                        }
                                    }
                                }
                                if (b2 == 3) {
                                    pl.U();
                                    pl.z3(false);
                                    return;
                                }
                                return;
                            default:
                                wk6Var22.g0 = false;
                                tl6 tl6Var2 = wk6Var22.v0;
                                tl6Var2.K1(false, true);
                                if (tL_error2 == null) {
                                    TL_account.Password password = (TL_account.Password) tLObject2;
                                    if (!TwoStepVerificationActivity.b0(password, true)) {
                                        rj.u0(tl6Var2.getParentActivity(), qf6.M0(2131743459, "UpdateAppAlert"), true);
                                        return;
                                    }
                                    final Bundle bundle2 = new Bundle();
                                    SerializedData serializedData = new SerializedData(password.getObjectSize());
                                    password.serializeToStream(serializedData);
                                    bundle2.putString("password", Utilities.f(serializedData.toByteArray()));
                                    bundle2.putString("phoneFormated", wk6Var22.d);
                                    bundle2.putString("phoneHash", wk6Var22.c);
                                    bundle2.putString("code", tL_auth_signIn22.phone_code);
                                    wk6Var22.o(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b3 = r3;
                                            Bundle bundle22 = bundle2;
                                            wk6 wk6Var3 = wk6Var22;
                                            switch (b3) {
                                                case 0:
                                                    wk6Var3.v0.J1(5, true, bundle22, false);
                                                    return;
                                                default:
                                                    wk6Var3.v0.J1(6, true, bundle22, false);
                                                    return;
                                            }
                                        }
                                    });
                                    return;
                                }
                                tl6Var2.z1(qf6.M0(2131745783, null), tL_error2.text);
                                return;
                        }
                    }
                });
                return;
        }
    }
}
