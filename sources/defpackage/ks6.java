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
public final class ks6 implements RequestDelegate {
    public final byte a;
    public final ys6 b;
    public final TLRPC.TL_auth_signIn c;

    public ks6(ys6 ys6Var, TLRPC.TL_auth_signIn tL_auth_signIn, byte b) {
        this.a = b;
        this.b = ys6Var;
        this.c = tL_auth_signIn;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                final ys6 ys6Var = this.b;
                final TLRPC.TL_auth_signIn tL_auth_signIn = this.c;
                cm.f3(new Runnable() {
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
                        final ys6 ys6Var2 = ys6Var;
                        switch (b) {
                            case 0:
                                byte b2 = ys6Var2.l0;
                                ut6 ut6Var = ys6Var2.y0;
                                ys6Var2.x(false);
                                if (tL_error2 == null) {
                                    ys6Var2.j0 = false;
                                    ut6Var.T1(false, true);
                                    ys6Var2.t();
                                    ys6Var2.s();
                                    if (tLObject2 instanceof TLRPC.TL_auth_authorizationSignUpRequired) {
                                        TLRPC.TL_help_termsOfService tL_help_termsOfService = ((TLRPC.TL_auth_authorizationSignUpRequired) tLObject2).terms_of_service;
                                        if (tL_help_termsOfService != null) {
                                            ut6Var.x0 = tL_help_termsOfService;
                                        }
                                        final Bundle bundle = new Bundle();
                                        bundle.putString("phoneFormated", ys6Var2.d);
                                        bundle.putString("phoneHash", ys6Var2.c);
                                        bundle.putString("code", tL_auth_signIn2.phone_code);
                                        ys6Var2.o(new Runnable() {
                                            @Override
                                            public final void run() {
                                                byte b3 = r3;
                                                Bundle bundle2 = bundle;
                                                ys6 ys6Var3 = ys6Var2;
                                                switch (b3) {
                                                    case 0:
                                                        ys6Var3.y0.S1(5, true, bundle2, false);
                                                        return;
                                                    default:
                                                        ys6Var3.y0.S1(6, true, bundle2, false);
                                                        return;
                                                }
                                            }
                                        });
                                    } else {
                                        ys6Var2.o(new ps6(ys6Var2, tLObject2, (byte) 2));
                                    }
                                } else {
                                    String str = tL_error2.text;
                                    ys6Var2.k0 = str;
                                    if (str.contains("SESSION_PASSWORD_NEEDED")) {
                                        TL_account.getPassword getpassword = new TL_account.getPassword();
                                        i4 = ((e) ut6Var).currentAccount;
                                        ConnectionsManager.getInstance(i4).sendRequest(getpassword, new ks6(ys6Var2, tL_auth_signIn2, (byte) 1), 10);
                                        ys6Var2.t();
                                        ys6Var2.s();
                                    } else {
                                        ys6Var2.j0 = false;
                                        ut6Var.T1(false, true);
                                        if ((b2 == 3 && ((i3 = ys6Var2.m0) == 4 || i3 == 2 || i3 == 17 || i3 == 16)) || ((b2 == 2 && ((i2 = ys6Var2.m0) == 4 || i2 == 3)) || (b2 == 4 && ((i = ys6Var2.m0) == 2 || i == 17 || i == 16)))) {
                                            ys6Var2.r();
                                        }
                                        if (b2 == 15) {
                                            v18.e().a(ys6Var2, 263);
                                        } else if (b2 == 2) {
                                            cm.B3(true);
                                            v18.e().a(ys6Var2, 263);
                                        } else if (b2 == 3) {
                                            cm.A3(true);
                                            v18.e().a(ys6Var2, 264);
                                            cm.f3(new ur3((byte) 29));
                                        }
                                        ys6Var2.i0 = true;
                                        if (b2 != 3) {
                                            if (tL_error2.text.contains("PHONE_NUMBER_INVALID")) {
                                                ut6Var.H1(on6.M0(2131745674, null), on6.M0(2131748864, "InvalidPhoneNumber"));
                                            } else if (!tL_error2.text.contains("PHONE_CODE_EMPTY") && !tL_error2.text.contains("PHONE_CODE_INVALID")) {
                                                if (tL_error2.text.contains("PHONE_CODE_EXPIRED")) {
                                                    ys6Var2.c(true);
                                                    ut6Var.S1(0, true, null, true);
                                                    ut6Var.H1(on6.M0(2131745674, null), on6.M0(2131751980, "CodeExpired"));
                                                } else if (tL_error2.text.startsWith("FLOOD_WAIT")) {
                                                    ut6Var.H1(on6.M0(2131745674, null), on6.M0(2131750641, "FloodWait"));
                                                } else {
                                                    ut6Var.H1(on6.M0(2131745674, null), on6.M0(2131751064, "ErrorOccurred") + "\n" + tL_error2.text);
                                                }
                                            } else {
                                                ys6Var2.w();
                                                return;
                                            }
                                            int i5 = 0;
                                            while (true) {
                                                on2 on2Var = ys6Var2.f;
                                                co2[] co2VarArr = on2Var.f;
                                                if (i5 < co2VarArr.length) {
                                                    co2VarArr[i5].setText("");
                                                    i5++;
                                                } else {
                                                    on2Var.e = false;
                                                    co2VarArr[0].requestFocus();
                                                    return;
                                                }
                                            }
                                        } else {
                                            return;
                                        }
                                    }
                                }
                                if (b2 == 3) {
                                    cm.U();
                                    cm.A3(false);
                                    return;
                                }
                                return;
                            default:
                                ys6Var2.j0 = false;
                                ut6 ut6Var2 = ys6Var2.y0;
                                ut6Var2.T1(false, true);
                                if (tL_error2 == null) {
                                    TL_account.Password password = (TL_account.Password) tLObject2;
                                    if (!TwoStepVerificationActivity.i0(password, true)) {
                                        ek.u0(ut6Var2.getParentActivity(), on6.M0(2131743342, "UpdateAppAlert"), true);
                                        return;
                                    }
                                    final Bundle bundle2 = new Bundle();
                                    SerializedData serializedData = new SerializedData(password.getObjectSize());
                                    password.serializeToStream(serializedData);
                                    bundle2.putString("password", Utilities.f(serializedData.toByteArray()));
                                    bundle2.putString("phoneFormated", ys6Var2.d);
                                    bundle2.putString("phoneHash", ys6Var2.c);
                                    bundle2.putString("code", tL_auth_signIn2.phone_code);
                                    ys6Var2.o(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b3 = r3;
                                            Bundle bundle22 = bundle2;
                                            ys6 ys6Var3 = ys6Var2;
                                            switch (b3) {
                                                case 0:
                                                    ys6Var3.y0.S1(5, true, bundle22, false);
                                                    return;
                                                default:
                                                    ys6Var3.y0.S1(6, true, bundle22, false);
                                                    return;
                                            }
                                        }
                                    });
                                    return;
                                }
                                ut6Var2.H1(on6.M0(2131745674, null), tL_error2.text);
                                return;
                        }
                    }
                });
                return;
            default:
                final ys6 ys6Var2 = this.b;
                final TLRPC.TL_auth_signIn tL_auth_signIn2 = this.c;
                cm.f3(new Runnable() {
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
                        final ys6 ys6Var22 = ys6Var2;
                        switch (b) {
                            case 0:
                                byte b2 = ys6Var22.l0;
                                ut6 ut6Var = ys6Var22.y0;
                                ys6Var22.x(false);
                                if (tL_error2 == null) {
                                    ys6Var22.j0 = false;
                                    ut6Var.T1(false, true);
                                    ys6Var22.t();
                                    ys6Var22.s();
                                    if (tLObject2 instanceof TLRPC.TL_auth_authorizationSignUpRequired) {
                                        TLRPC.TL_help_termsOfService tL_help_termsOfService = ((TLRPC.TL_auth_authorizationSignUpRequired) tLObject2).terms_of_service;
                                        if (tL_help_termsOfService != null) {
                                            ut6Var.x0 = tL_help_termsOfService;
                                        }
                                        final Bundle bundle = new Bundle();
                                        bundle.putString("phoneFormated", ys6Var22.d);
                                        bundle.putString("phoneHash", ys6Var22.c);
                                        bundle.putString("code", tL_auth_signIn22.phone_code);
                                        ys6Var22.o(new Runnable() {
                                            @Override
                                            public final void run() {
                                                byte b3 = r3;
                                                Bundle bundle22 = bundle;
                                                ys6 ys6Var3 = ys6Var22;
                                                switch (b3) {
                                                    case 0:
                                                        ys6Var3.y0.S1(5, true, bundle22, false);
                                                        return;
                                                    default:
                                                        ys6Var3.y0.S1(6, true, bundle22, false);
                                                        return;
                                                }
                                            }
                                        });
                                    } else {
                                        ys6Var22.o(new ps6(ys6Var22, tLObject2, (byte) 2));
                                    }
                                } else {
                                    String str = tL_error2.text;
                                    ys6Var22.k0 = str;
                                    if (str.contains("SESSION_PASSWORD_NEEDED")) {
                                        TL_account.getPassword getpassword = new TL_account.getPassword();
                                        i4 = ((e) ut6Var).currentAccount;
                                        ConnectionsManager.getInstance(i4).sendRequest(getpassword, new ks6(ys6Var22, tL_auth_signIn22, (byte) 1), 10);
                                        ys6Var22.t();
                                        ys6Var22.s();
                                    } else {
                                        ys6Var22.j0 = false;
                                        ut6Var.T1(false, true);
                                        if ((b2 == 3 && ((i3 = ys6Var22.m0) == 4 || i3 == 2 || i3 == 17 || i3 == 16)) || ((b2 == 2 && ((i2 = ys6Var22.m0) == 4 || i2 == 3)) || (b2 == 4 && ((i = ys6Var22.m0) == 2 || i == 17 || i == 16)))) {
                                            ys6Var22.r();
                                        }
                                        if (b2 == 15) {
                                            v18.e().a(ys6Var22, 263);
                                        } else if (b2 == 2) {
                                            cm.B3(true);
                                            v18.e().a(ys6Var22, 263);
                                        } else if (b2 == 3) {
                                            cm.A3(true);
                                            v18.e().a(ys6Var22, 264);
                                            cm.f3(new ur3((byte) 29));
                                        }
                                        ys6Var22.i0 = true;
                                        if (b2 != 3) {
                                            if (tL_error2.text.contains("PHONE_NUMBER_INVALID")) {
                                                ut6Var.H1(on6.M0(2131745674, null), on6.M0(2131748864, "InvalidPhoneNumber"));
                                            } else if (!tL_error2.text.contains("PHONE_CODE_EMPTY") && !tL_error2.text.contains("PHONE_CODE_INVALID")) {
                                                if (tL_error2.text.contains("PHONE_CODE_EXPIRED")) {
                                                    ys6Var22.c(true);
                                                    ut6Var.S1(0, true, null, true);
                                                    ut6Var.H1(on6.M0(2131745674, null), on6.M0(2131751980, "CodeExpired"));
                                                } else if (tL_error2.text.startsWith("FLOOD_WAIT")) {
                                                    ut6Var.H1(on6.M0(2131745674, null), on6.M0(2131750641, "FloodWait"));
                                                } else {
                                                    ut6Var.H1(on6.M0(2131745674, null), on6.M0(2131751064, "ErrorOccurred") + "\n" + tL_error2.text);
                                                }
                                            } else {
                                                ys6Var22.w();
                                                return;
                                            }
                                            int i5 = 0;
                                            while (true) {
                                                on2 on2Var = ys6Var22.f;
                                                co2[] co2VarArr = on2Var.f;
                                                if (i5 < co2VarArr.length) {
                                                    co2VarArr[i5].setText("");
                                                    i5++;
                                                } else {
                                                    on2Var.e = false;
                                                    co2VarArr[0].requestFocus();
                                                    return;
                                                }
                                            }
                                        } else {
                                            return;
                                        }
                                    }
                                }
                                if (b2 == 3) {
                                    cm.U();
                                    cm.A3(false);
                                    return;
                                }
                                return;
                            default:
                                ys6Var22.j0 = false;
                                ut6 ut6Var2 = ys6Var22.y0;
                                ut6Var2.T1(false, true);
                                if (tL_error2 == null) {
                                    TL_account.Password password = (TL_account.Password) tLObject2;
                                    if (!TwoStepVerificationActivity.i0(password, true)) {
                                        ek.u0(ut6Var2.getParentActivity(), on6.M0(2131743342, "UpdateAppAlert"), true);
                                        return;
                                    }
                                    final Bundle bundle2 = new Bundle();
                                    SerializedData serializedData = new SerializedData(password.getObjectSize());
                                    password.serializeToStream(serializedData);
                                    bundle2.putString("password", Utilities.f(serializedData.toByteArray()));
                                    bundle2.putString("phoneFormated", ys6Var22.d);
                                    bundle2.putString("phoneHash", ys6Var22.c);
                                    bundle2.putString("code", tL_auth_signIn22.phone_code);
                                    ys6Var22.o(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b3 = r3;
                                            Bundle bundle22 = bundle2;
                                            ys6 ys6Var3 = ys6Var22;
                                            switch (b3) {
                                                case 0:
                                                    ys6Var3.y0.S1(5, true, bundle22, false);
                                                    return;
                                                default:
                                                    ys6Var3.y0.S1(6, true, bundle22, false);
                                                    return;
                                            }
                                        }
                                    });
                                    return;
                                }
                                ut6Var2.H1(on6.M0(2131745674, null), tL_error2.text);
                                return;
                        }
                    }
                });
                return;
        }
    }
}
