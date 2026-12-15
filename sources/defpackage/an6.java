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
public final class an6 implements RequestDelegate {
    public final byte a;
    public final mn6 b;
    public final TLRPC.TL_auth_signIn c;

    public an6(mn6 mn6Var, TLRPC.TL_auth_signIn tL_auth_signIn, byte b) {
        this.a = b;
        this.b = mn6Var;
        this.c = tL_auth_signIn;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                final mn6 mn6Var = this.b;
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
                        final mn6 mn6Var2 = mn6Var;
                        switch (b) {
                            case 0:
                                byte b2 = mn6Var2.i0;
                                io6 io6Var = mn6Var2.v0;
                                mn6Var2.x(false);
                                if (tL_error2 == null) {
                                    mn6Var2.g0 = false;
                                    io6Var.M1(false, true);
                                    mn6Var2.t();
                                    mn6Var2.s();
                                    if (tLObject2 instanceof TLRPC.TL_auth_authorizationSignUpRequired) {
                                        TLRPC.TL_help_termsOfService tL_help_termsOfService = ((TLRPC.TL_auth_authorizationSignUpRequired) tLObject2).terms_of_service;
                                        if (tL_help_termsOfService != null) {
                                            io6Var.u0 = tL_help_termsOfService;
                                        }
                                        final Bundle bundle = new Bundle();
                                        bundle.putString("phoneFormated", mn6Var2.d);
                                        bundle.putString("phoneHash", mn6Var2.c);
                                        bundle.putString("code", tL_auth_signIn2.phone_code);
                                        mn6Var2.o(new Runnable() {
                                            @Override
                                            public final void run() {
                                                byte b3 = r3;
                                                Bundle bundle2 = bundle;
                                                mn6 mn6Var3 = mn6Var2;
                                                switch (b3) {
                                                    case 0:
                                                        mn6Var3.v0.L1(5, true, bundle2, false);
                                                        return;
                                                    default:
                                                        mn6Var3.v0.L1(6, true, bundle2, false);
                                                        return;
                                                }
                                            }
                                        });
                                    } else {
                                        mn6Var2.o(new x76(mn6Var2, tLObject2, (byte) 25));
                                    }
                                } else {
                                    String str = tL_error2.text;
                                    mn6Var2.h0 = str;
                                    if (str.contains("SESSION_PASSWORD_NEEDED")) {
                                        TL_account.getPassword getpassword = new TL_account.getPassword();
                                        i4 = ((e) io6Var).currentAccount;
                                        ConnectionsManager.getInstance(i4).sendRequest(getpassword, new an6(mn6Var2, tL_auth_signIn2, (byte) 1), 10);
                                        mn6Var2.t();
                                        mn6Var2.s();
                                    } else {
                                        mn6Var2.g0 = false;
                                        io6Var.M1(false, true);
                                        if ((b2 == 3 && ((i3 = mn6Var2.j0) == 4 || i3 == 2 || i3 == 17 || i3 == 16)) || ((b2 == 2 && ((i2 = mn6Var2.j0) == 4 || i2 == 3)) || (b2 == 4 && ((i = mn6Var2.j0) == 2 || i == 17 || i == 16)))) {
                                            mn6Var2.r();
                                        }
                                        if (b2 == 15) {
                                            ov7.e().a(mn6Var2, 263);
                                        } else if (b2 == 2) {
                                            bm.B3(true);
                                            ov7.e().a(mn6Var2, 263);
                                        } else if (b2 == 3) {
                                            bm.A3(true);
                                            ov7.e().a(mn6Var2, 264);
                                            bm.f3(new cp3((byte) 29));
                                        }
                                        mn6Var2.f0 = true;
                                        if (b2 != 3) {
                                            if (tL_error2.text.contains("PHONE_NUMBER_INVALID")) {
                                                io6Var.A1(fi6.M0(2131745710, null), fi6.M0(2131748900, "InvalidPhoneNumber"));
                                            } else if (!tL_error2.text.contains("PHONE_CODE_EMPTY") && !tL_error2.text.contains("PHONE_CODE_INVALID")) {
                                                if (tL_error2.text.contains("PHONE_CODE_EXPIRED")) {
                                                    mn6Var2.c(true);
                                                    io6Var.L1(0, true, null, true);
                                                    io6Var.A1(fi6.M0(2131745710, null), fi6.M0(2131751980, "CodeExpired"));
                                                } else if (tL_error2.text.startsWith("FLOOD_WAIT")) {
                                                    io6Var.A1(fi6.M0(2131745710, null), fi6.M0(2131750641, "FloodWait"));
                                                } else {
                                                    io6Var.A1(fi6.M0(2131745710, null), fi6.M0(2131751064, "ErrorOccurred") + "\n" + tL_error2.text);
                                                }
                                            } else {
                                                mn6Var2.w();
                                                return;
                                            }
                                            int i5 = 0;
                                            while (true) {
                                                lm2 lm2Var = mn6Var2.f;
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
                                mn6Var2.g0 = false;
                                io6 io6Var2 = mn6Var2.v0;
                                io6Var2.M1(false, true);
                                if (tL_error2 == null) {
                                    TL_account.Password password = (TL_account.Password) tLObject2;
                                    if (!TwoStepVerificationActivity.c0(password, true)) {
                                        dk.u0(io6Var2.getParentActivity(), fi6.M0(2131743378, "UpdateAppAlert"), true);
                                        return;
                                    }
                                    final Bundle bundle2 = new Bundle();
                                    SerializedData serializedData = new SerializedData(password.getObjectSize());
                                    password.serializeToStream(serializedData);
                                    bundle2.putString("password", Utilities.f(serializedData.toByteArray()));
                                    bundle2.putString("phoneFormated", mn6Var2.d);
                                    bundle2.putString("phoneHash", mn6Var2.c);
                                    bundle2.putString("code", tL_auth_signIn2.phone_code);
                                    mn6Var2.o(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b3 = r3;
                                            Bundle bundle22 = bundle2;
                                            mn6 mn6Var3 = mn6Var2;
                                            switch (b3) {
                                                case 0:
                                                    mn6Var3.v0.L1(5, true, bundle22, false);
                                                    return;
                                                default:
                                                    mn6Var3.v0.L1(6, true, bundle22, false);
                                                    return;
                                            }
                                        }
                                    });
                                    return;
                                }
                                io6Var2.A1(fi6.M0(2131745710, null), tL_error2.text);
                                return;
                        }
                    }
                });
                return;
            default:
                final mn6 mn6Var2 = this.b;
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
                        final mn6 mn6Var22 = mn6Var2;
                        switch (b) {
                            case 0:
                                byte b2 = mn6Var22.i0;
                                io6 io6Var = mn6Var22.v0;
                                mn6Var22.x(false);
                                if (tL_error2 == null) {
                                    mn6Var22.g0 = false;
                                    io6Var.M1(false, true);
                                    mn6Var22.t();
                                    mn6Var22.s();
                                    if (tLObject2 instanceof TLRPC.TL_auth_authorizationSignUpRequired) {
                                        TLRPC.TL_help_termsOfService tL_help_termsOfService = ((TLRPC.TL_auth_authorizationSignUpRequired) tLObject2).terms_of_service;
                                        if (tL_help_termsOfService != null) {
                                            io6Var.u0 = tL_help_termsOfService;
                                        }
                                        final Bundle bundle = new Bundle();
                                        bundle.putString("phoneFormated", mn6Var22.d);
                                        bundle.putString("phoneHash", mn6Var22.c);
                                        bundle.putString("code", tL_auth_signIn22.phone_code);
                                        mn6Var22.o(new Runnable() {
                                            @Override
                                            public final void run() {
                                                byte b3 = r3;
                                                Bundle bundle22 = bundle;
                                                mn6 mn6Var3 = mn6Var22;
                                                switch (b3) {
                                                    case 0:
                                                        mn6Var3.v0.L1(5, true, bundle22, false);
                                                        return;
                                                    default:
                                                        mn6Var3.v0.L1(6, true, bundle22, false);
                                                        return;
                                                }
                                            }
                                        });
                                    } else {
                                        mn6Var22.o(new x76(mn6Var22, tLObject2, (byte) 25));
                                    }
                                } else {
                                    String str = tL_error2.text;
                                    mn6Var22.h0 = str;
                                    if (str.contains("SESSION_PASSWORD_NEEDED")) {
                                        TL_account.getPassword getpassword = new TL_account.getPassword();
                                        i4 = ((e) io6Var).currentAccount;
                                        ConnectionsManager.getInstance(i4).sendRequest(getpassword, new an6(mn6Var22, tL_auth_signIn22, (byte) 1), 10);
                                        mn6Var22.t();
                                        mn6Var22.s();
                                    } else {
                                        mn6Var22.g0 = false;
                                        io6Var.M1(false, true);
                                        if ((b2 == 3 && ((i3 = mn6Var22.j0) == 4 || i3 == 2 || i3 == 17 || i3 == 16)) || ((b2 == 2 && ((i2 = mn6Var22.j0) == 4 || i2 == 3)) || (b2 == 4 && ((i = mn6Var22.j0) == 2 || i == 17 || i == 16)))) {
                                            mn6Var22.r();
                                        }
                                        if (b2 == 15) {
                                            ov7.e().a(mn6Var22, 263);
                                        } else if (b2 == 2) {
                                            bm.B3(true);
                                            ov7.e().a(mn6Var22, 263);
                                        } else if (b2 == 3) {
                                            bm.A3(true);
                                            ov7.e().a(mn6Var22, 264);
                                            bm.f3(new cp3((byte) 29));
                                        }
                                        mn6Var22.f0 = true;
                                        if (b2 != 3) {
                                            if (tL_error2.text.contains("PHONE_NUMBER_INVALID")) {
                                                io6Var.A1(fi6.M0(2131745710, null), fi6.M0(2131748900, "InvalidPhoneNumber"));
                                            } else if (!tL_error2.text.contains("PHONE_CODE_EMPTY") && !tL_error2.text.contains("PHONE_CODE_INVALID")) {
                                                if (tL_error2.text.contains("PHONE_CODE_EXPIRED")) {
                                                    mn6Var22.c(true);
                                                    io6Var.L1(0, true, null, true);
                                                    io6Var.A1(fi6.M0(2131745710, null), fi6.M0(2131751980, "CodeExpired"));
                                                } else if (tL_error2.text.startsWith("FLOOD_WAIT")) {
                                                    io6Var.A1(fi6.M0(2131745710, null), fi6.M0(2131750641, "FloodWait"));
                                                } else {
                                                    io6Var.A1(fi6.M0(2131745710, null), fi6.M0(2131751064, "ErrorOccurred") + "\n" + tL_error2.text);
                                                }
                                            } else {
                                                mn6Var22.w();
                                                return;
                                            }
                                            int i5 = 0;
                                            while (true) {
                                                lm2 lm2Var = mn6Var22.f;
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
                                mn6Var22.g0 = false;
                                io6 io6Var2 = mn6Var22.v0;
                                io6Var2.M1(false, true);
                                if (tL_error2 == null) {
                                    TL_account.Password password = (TL_account.Password) tLObject2;
                                    if (!TwoStepVerificationActivity.c0(password, true)) {
                                        dk.u0(io6Var2.getParentActivity(), fi6.M0(2131743378, "UpdateAppAlert"), true);
                                        return;
                                    }
                                    final Bundle bundle2 = new Bundle();
                                    SerializedData serializedData = new SerializedData(password.getObjectSize());
                                    password.serializeToStream(serializedData);
                                    bundle2.putString("password", Utilities.f(serializedData.toByteArray()));
                                    bundle2.putString("phoneFormated", mn6Var22.d);
                                    bundle2.putString("phoneHash", mn6Var22.c);
                                    bundle2.putString("code", tL_auth_signIn22.phone_code);
                                    mn6Var22.o(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b3 = r3;
                                            Bundle bundle22 = bundle2;
                                            mn6 mn6Var3 = mn6Var22;
                                            switch (b3) {
                                                case 0:
                                                    mn6Var3.v0.L1(5, true, bundle22, false);
                                                    return;
                                                default:
                                                    mn6Var3.v0.L1(6, true, bundle22, false);
                                                    return;
                                            }
                                        }
                                    });
                                    return;
                                }
                                io6Var2.A1(fi6.M0(2131745710, null), tL_error2.text);
                                return;
                        }
                    }
                });
                return;
        }
    }
}
