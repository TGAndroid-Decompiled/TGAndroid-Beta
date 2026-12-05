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
public final class uk6 implements RequestDelegate {
    public final byte a;
    public final gl6 b;
    public final TLRPC.TL_auth_signIn c;

    public uk6(gl6 gl6Var, TLRPC.TL_auth_signIn tL_auth_signIn, byte b) {
        this.a = b;
        this.b = gl6Var;
        this.c = tL_auth_signIn;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                final gl6 gl6Var = this.b;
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
                        final gl6 gl6Var2 = gl6Var;
                        switch (b) {
                            case 0:
                                byte b2 = gl6Var2.i0;
                                dm6 dm6Var = gl6Var2.v0;
                                gl6Var2.y(false);
                                if (tL_error2 == null) {
                                    gl6Var2.g0 = false;
                                    dm6Var.K1(false, true);
                                    gl6Var2.t();
                                    gl6Var2.s();
                                    if (tLObject2 instanceof TLRPC.TL_auth_authorizationSignUpRequired) {
                                        TLRPC.TL_help_termsOfService tL_help_termsOfService = ((TLRPC.TL_auth_authorizationSignUpRequired) tLObject2).terms_of_service;
                                        if (tL_help_termsOfService != null) {
                                            dm6Var.s0 = tL_help_termsOfService;
                                        }
                                        final Bundle bundle = new Bundle();
                                        bundle.putString("phoneFormated", gl6Var2.d);
                                        bundle.putString("phoneHash", gl6Var2.c);
                                        bundle.putString("code", tL_auth_signIn2.phone_code);
                                        gl6Var2.o(new Runnable() {
                                            @Override
                                            public final void run() {
                                                byte b3 = r3;
                                                Bundle bundle2 = bundle;
                                                gl6 gl6Var3 = gl6Var2;
                                                switch (b3) {
                                                    case 0:
                                                        gl6Var3.v0.J1(5, true, bundle2, false);
                                                        return;
                                                    default:
                                                        gl6Var3.v0.J1(6, true, bundle2, false);
                                                        return;
                                                }
                                            }
                                        });
                                    } else {
                                        gl6Var2.o(new e86(gl6Var2, tLObject2, (byte) 22));
                                    }
                                } else {
                                    String str = tL_error2.text;
                                    gl6Var2.h0 = str;
                                    if (str.contains("SESSION_PASSWORD_NEEDED")) {
                                        TL_account.getPassword getpassword = new TL_account.getPassword();
                                        i4 = ((e) dm6Var).currentAccount;
                                        ConnectionsManager.getInstance(i4).sendRequest(getpassword, new uk6(gl6Var2, tL_auth_signIn2, (byte) 1), 10);
                                        gl6Var2.t();
                                        gl6Var2.s();
                                    } else {
                                        gl6Var2.g0 = false;
                                        dm6Var.K1(false, true);
                                        if ((b2 == 3 && ((i3 = gl6Var2.j0) == 4 || i3 == 2 || i3 == 17 || i3 == 16)) || ((b2 == 2 && ((i2 = gl6Var2.j0) == 4 || i2 == 3)) || (b2 == 4 && ((i = gl6Var2.j0) == 2 || i == 17 || i == 16)))) {
                                            gl6Var2.r();
                                        }
                                        if (b2 == 15) {
                                            rt7.e().a(gl6Var2, 263);
                                        } else if (b2 == 2) {
                                            pl.A3(true);
                                            rt7.e().a(gl6Var2, 263);
                                        } else if (b2 == 3) {
                                            pl.z3(true);
                                            rt7.e().a(gl6Var2, 264);
                                            pl.e3(new ho3((byte) 29));
                                        }
                                        gl6Var2.f0 = true;
                                        if (b2 != 3) {
                                            if (tL_error2.text.contains("PHONE_NUMBER_INVALID")) {
                                                dm6Var.z1(ag6.M0(2131745742, null), ag6.M0(2131748925, "InvalidPhoneNumber"));
                                            } else if (!tL_error2.text.contains("PHONE_CODE_EMPTY") && !tL_error2.text.contains("PHONE_CODE_INVALID")) {
                                                if (tL_error2.text.contains("PHONE_CODE_EXPIRED")) {
                                                    gl6Var2.c(true);
                                                    dm6Var.J1(0, true, null, true);
                                                    dm6Var.z1(ag6.M0(2131745742, null), ag6.M0(2131751978, "CodeExpired"));
                                                } else if (tL_error2.text.startsWith("FLOOD_WAIT")) {
                                                    dm6Var.z1(ag6.M0(2131745742, null), ag6.M0(2131750639, "FloodWait"));
                                                } else {
                                                    dm6Var.z1(ag6.M0(2131745742, null), ag6.M0(2131751062, "ErrorOccurred") + "\n" + tL_error2.text);
                                                }
                                            } else {
                                                gl6Var2.w();
                                                return;
                                            }
                                            int i5 = 0;
                                            while (true) {
                                                ql2 ql2Var = gl6Var2.f;
                                                em2[] em2VarArr = ql2Var.f;
                                                if (i5 < em2VarArr.length) {
                                                    em2VarArr[i5].setText("");
                                                    i5++;
                                                } else {
                                                    ql2Var.e = false;
                                                    em2VarArr[0].requestFocus();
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
                                gl6Var2.g0 = false;
                                dm6 dm6Var2 = gl6Var2.v0;
                                dm6Var2.K1(false, true);
                                if (tL_error2 == null) {
                                    TL_account.Password password = (TL_account.Password) tLObject2;
                                    if (!TwoStepVerificationActivity.b0(password, true)) {
                                        rj.u0(dm6Var2.getParentActivity(), ag6.M0(2131743416, "UpdateAppAlert"), true);
                                        return;
                                    }
                                    final Bundle bundle2 = new Bundle();
                                    SerializedData serializedData = new SerializedData(password.getObjectSize());
                                    password.serializeToStream(serializedData);
                                    bundle2.putString("password", Utilities.f(serializedData.toByteArray()));
                                    bundle2.putString("phoneFormated", gl6Var2.d);
                                    bundle2.putString("phoneHash", gl6Var2.c);
                                    bundle2.putString("code", tL_auth_signIn2.phone_code);
                                    gl6Var2.o(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b3 = r3;
                                            Bundle bundle22 = bundle2;
                                            gl6 gl6Var3 = gl6Var2;
                                            switch (b3) {
                                                case 0:
                                                    gl6Var3.v0.J1(5, true, bundle22, false);
                                                    return;
                                                default:
                                                    gl6Var3.v0.J1(6, true, bundle22, false);
                                                    return;
                                            }
                                        }
                                    });
                                    return;
                                }
                                dm6Var2.z1(ag6.M0(2131745742, null), tL_error2.text);
                                return;
                        }
                    }
                });
                return;
            default:
                final gl6 gl6Var2 = this.b;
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
                        final gl6 gl6Var22 = gl6Var2;
                        switch (b) {
                            case 0:
                                byte b2 = gl6Var22.i0;
                                dm6 dm6Var = gl6Var22.v0;
                                gl6Var22.y(false);
                                if (tL_error2 == null) {
                                    gl6Var22.g0 = false;
                                    dm6Var.K1(false, true);
                                    gl6Var22.t();
                                    gl6Var22.s();
                                    if (tLObject2 instanceof TLRPC.TL_auth_authorizationSignUpRequired) {
                                        TLRPC.TL_help_termsOfService tL_help_termsOfService = ((TLRPC.TL_auth_authorizationSignUpRequired) tLObject2).terms_of_service;
                                        if (tL_help_termsOfService != null) {
                                            dm6Var.s0 = tL_help_termsOfService;
                                        }
                                        final Bundle bundle = new Bundle();
                                        bundle.putString("phoneFormated", gl6Var22.d);
                                        bundle.putString("phoneHash", gl6Var22.c);
                                        bundle.putString("code", tL_auth_signIn22.phone_code);
                                        gl6Var22.o(new Runnable() {
                                            @Override
                                            public final void run() {
                                                byte b3 = r3;
                                                Bundle bundle22 = bundle;
                                                gl6 gl6Var3 = gl6Var22;
                                                switch (b3) {
                                                    case 0:
                                                        gl6Var3.v0.J1(5, true, bundle22, false);
                                                        return;
                                                    default:
                                                        gl6Var3.v0.J1(6, true, bundle22, false);
                                                        return;
                                                }
                                            }
                                        });
                                    } else {
                                        gl6Var22.o(new e86(gl6Var22, tLObject2, (byte) 22));
                                    }
                                } else {
                                    String str = tL_error2.text;
                                    gl6Var22.h0 = str;
                                    if (str.contains("SESSION_PASSWORD_NEEDED")) {
                                        TL_account.getPassword getpassword = new TL_account.getPassword();
                                        i4 = ((e) dm6Var).currentAccount;
                                        ConnectionsManager.getInstance(i4).sendRequest(getpassword, new uk6(gl6Var22, tL_auth_signIn22, (byte) 1), 10);
                                        gl6Var22.t();
                                        gl6Var22.s();
                                    } else {
                                        gl6Var22.g0 = false;
                                        dm6Var.K1(false, true);
                                        if ((b2 == 3 && ((i3 = gl6Var22.j0) == 4 || i3 == 2 || i3 == 17 || i3 == 16)) || ((b2 == 2 && ((i2 = gl6Var22.j0) == 4 || i2 == 3)) || (b2 == 4 && ((i = gl6Var22.j0) == 2 || i == 17 || i == 16)))) {
                                            gl6Var22.r();
                                        }
                                        if (b2 == 15) {
                                            rt7.e().a(gl6Var22, 263);
                                        } else if (b2 == 2) {
                                            pl.A3(true);
                                            rt7.e().a(gl6Var22, 263);
                                        } else if (b2 == 3) {
                                            pl.z3(true);
                                            rt7.e().a(gl6Var22, 264);
                                            pl.e3(new ho3((byte) 29));
                                        }
                                        gl6Var22.f0 = true;
                                        if (b2 != 3) {
                                            if (tL_error2.text.contains("PHONE_NUMBER_INVALID")) {
                                                dm6Var.z1(ag6.M0(2131745742, null), ag6.M0(2131748925, "InvalidPhoneNumber"));
                                            } else if (!tL_error2.text.contains("PHONE_CODE_EMPTY") && !tL_error2.text.contains("PHONE_CODE_INVALID")) {
                                                if (tL_error2.text.contains("PHONE_CODE_EXPIRED")) {
                                                    gl6Var22.c(true);
                                                    dm6Var.J1(0, true, null, true);
                                                    dm6Var.z1(ag6.M0(2131745742, null), ag6.M0(2131751978, "CodeExpired"));
                                                } else if (tL_error2.text.startsWith("FLOOD_WAIT")) {
                                                    dm6Var.z1(ag6.M0(2131745742, null), ag6.M0(2131750639, "FloodWait"));
                                                } else {
                                                    dm6Var.z1(ag6.M0(2131745742, null), ag6.M0(2131751062, "ErrorOccurred") + "\n" + tL_error2.text);
                                                }
                                            } else {
                                                gl6Var22.w();
                                                return;
                                            }
                                            int i5 = 0;
                                            while (true) {
                                                ql2 ql2Var = gl6Var22.f;
                                                em2[] em2VarArr = ql2Var.f;
                                                if (i5 < em2VarArr.length) {
                                                    em2VarArr[i5].setText("");
                                                    i5++;
                                                } else {
                                                    ql2Var.e = false;
                                                    em2VarArr[0].requestFocus();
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
                                gl6Var22.g0 = false;
                                dm6 dm6Var2 = gl6Var22.v0;
                                dm6Var2.K1(false, true);
                                if (tL_error2 == null) {
                                    TL_account.Password password = (TL_account.Password) tLObject2;
                                    if (!TwoStepVerificationActivity.b0(password, true)) {
                                        rj.u0(dm6Var2.getParentActivity(), ag6.M0(2131743416, "UpdateAppAlert"), true);
                                        return;
                                    }
                                    final Bundle bundle2 = new Bundle();
                                    SerializedData serializedData = new SerializedData(password.getObjectSize());
                                    password.serializeToStream(serializedData);
                                    bundle2.putString("password", Utilities.f(serializedData.toByteArray()));
                                    bundle2.putString("phoneFormated", gl6Var22.d);
                                    bundle2.putString("phoneHash", gl6Var22.c);
                                    bundle2.putString("code", tL_auth_signIn22.phone_code);
                                    gl6Var22.o(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b3 = r3;
                                            Bundle bundle22 = bundle2;
                                            gl6 gl6Var3 = gl6Var22;
                                            switch (b3) {
                                                case 0:
                                                    gl6Var3.v0.J1(5, true, bundle22, false);
                                                    return;
                                                default:
                                                    gl6Var3.v0.J1(6, true, bundle22, false);
                                                    return;
                                            }
                                        }
                                    });
                                    return;
                                }
                                dm6Var2.z1(ag6.M0(2131745742, null), tL_error2.text);
                                return;
                        }
                    }
                });
                return;
        }
    }
}
