package defpackage;

import android.os.Bundle;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.TwoStepVerificationActivity;
public final class ot6 implements RequestDelegate {
    public final byte a;
    public final cu6 b;
    public final xwc c;

    public ot6(cu6 cu6Var, xwc xwcVar, byte b) {
        this.a = b;
        this.b = cu6Var;
        this.c = xwcVar;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                final cu6 cu6Var = this.b;
                final xwc xwcVar = this.c;
                an.h3(new Runnable() {
                    @Override
                    public final void run() {
                        int i;
                        int i2;
                        int i3;
                        int i4;
                        byte b = r5;
                        xwc xwcVar2 = xwcVar;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        final cu6 cu6Var2 = cu6Var;
                        switch (b) {
                            case 0:
                                byte b2 = cu6Var2.l0;
                                xu6 xu6Var = cu6Var2.y0;
                                cu6Var2.y(false);
                                if (tL_error2 == null) {
                                    cu6Var2.j0 = false;
                                    xu6Var.b2(false, true);
                                    cu6Var2.t();
                                    cu6Var2.s();
                                    if (tLObject2 instanceof TLRPC.TL_auth_authorizationSignUpRequired) {
                                        TLRPC.TL_auth_authorizationSignUpRequired tL_auth_authorizationSignUpRequired = (TLRPC.TL_auth_authorizationSignUpRequired) tLObject2;
                                        xu6Var.v0 = tL_auth_authorizationSignUpRequired.sim_check_required;
                                        TLRPC.TL_help_termsOfService tL_help_termsOfService = tL_auth_authorizationSignUpRequired.terms_of_service;
                                        if (tL_help_termsOfService != null) {
                                            xu6Var.y0 = tL_help_termsOfService;
                                        }
                                        final Bundle bundle = new Bundle();
                                        bundle.putString("phoneFormated", cu6Var2.d);
                                        bundle.putString("phoneHash", cu6Var2.c);
                                        bundle.putString("code", xwcVar2.phone_code);
                                        bundle.putBoolean("autoCodeEntry", xwcVar2.auto_code_entry);
                                        cu6Var2.o(new Runnable() {
                                            @Override
                                            public final void run() {
                                                byte b3 = r3;
                                                Bundle bundle2 = bundle;
                                                cu6 cu6Var3 = cu6Var2;
                                                switch (b3) {
                                                    case 0:
                                                        cu6Var3.y0.a2(5, true, bundle2, false);
                                                        return;
                                                    default:
                                                        cu6Var3.y0.a2(6, true, bundle2, false);
                                                        return;
                                                }
                                            }
                                        });
                                    } else {
                                        cu6Var2.o(new dt6(cu6Var2, tLObject2, (byte) 2));
                                    }
                                } else {
                                    String str = tL_error2.text;
                                    cu6Var2.k0 = str;
                                    if (str.contains("SESSION_PASSWORD_NEEDED")) {
                                        TLMethod<?> tLMethod = new TLMethod<>();
                                        i4 = ((e) xu6Var).currentAccount;
                                        ConnectionsManager.getInstance(i4).sendRequest(tLMethod, new ot6(cu6Var2, xwcVar2, (byte) 1), 10);
                                        cu6Var2.t();
                                        cu6Var2.s();
                                    } else {
                                        cu6Var2.j0 = false;
                                        xu6Var.b2(false, true);
                                        if ((b2 == 3 && ((i3 = cu6Var2.m0) == 4 || i3 == 2 || i3 == 17 || i3 == 16)) || ((b2 == 2 && ((i2 = cu6Var2.m0) == 4 || i2 == 3)) || (b2 == 4 && ((i = cu6Var2.m0) == 2 || i == 17 || i == 16)))) {
                                            cu6Var2.r();
                                        }
                                        if (b2 == 15) {
                                            e38.e().a(cu6Var2, 267);
                                        } else if (b2 == 2) {
                                            an.D3(true);
                                            e38.e().a(cu6Var2, 267);
                                        } else if (b2 == 3) {
                                            an.C3(true);
                                            e38.e().a(cu6Var2, 268);
                                            an.h3(new xt3((byte) 27));
                                        }
                                        cu6Var2.i0 = true;
                                        if (b2 != 3) {
                                            if (tL_error2.text.contains("PHONE_NUMBER_INVALID")) {
                                                xu6Var.P1(qo6.M0(2131745632, null), qo6.M0(2131748821, "InvalidPhoneNumber"));
                                            } else if (!tL_error2.text.contains("PHONE_CODE_EMPTY") && !tL_error2.text.contains("PHONE_CODE_INVALID")) {
                                                if (tL_error2.text.contains("PHONE_CODE_EXPIRED")) {
                                                    cu6Var2.c(true);
                                                    xu6Var.a2(0, true, null, true);
                                                    xu6Var.P1(qo6.M0(2131745632, null), qo6.M0(2131751944, "CodeExpired"));
                                                } else if (tL_error2.text.startsWith("FLOOD_WAIT")) {
                                                    xu6Var.P1(qo6.M0(2131745632, null), qo6.M0(2131750605, "FloodWait"));
                                                } else {
                                                    xu6Var.P1(qo6.M0(2131745632, null), qo6.M0(2131751028, "ErrorOccurred") + "\n" + tL_error2.text);
                                                }
                                            } else {
                                                cu6Var2.x();
                                                return;
                                            }
                                            int i5 = 0;
                                            while (true) {
                                                jo2 jo2Var = cu6Var2.f;
                                                wo2[] wo2VarArr = jo2Var.f;
                                                if (i5 < wo2VarArr.length) {
                                                    wo2VarArr[i5].setText("");
                                                    i5++;
                                                } else {
                                                    jo2Var.e = false;
                                                    wo2VarArr[0].requestFocus();
                                                    return;
                                                }
                                            }
                                        } else {
                                            return;
                                        }
                                    }
                                }
                                if (b2 == 3) {
                                    an.U();
                                    an.C3(false);
                                    return;
                                }
                                return;
                            default:
                                cu6Var2.j0 = false;
                                xu6 xu6Var2 = cu6Var2.y0;
                                xu6Var2.b2(false, true);
                                if (tL_error2 == null) {
                                    TL_account.Password password = (TL_account.Password) tLObject2;
                                    if (!TwoStepVerificationActivity.j0(password, true)) {
                                        dl.u0(xu6Var2.getParentActivity(), qo6.M0(2131743269, "UpdateAppAlert"), true);
                                        return;
                                    }
                                    final Bundle bundle2 = new Bundle();
                                    SerializedData serializedData = new SerializedData(password.getObjectSize());
                                    password.serializeToStream(serializedData);
                                    bundle2.putString("password", Utilities.f(serializedData.toByteArray()));
                                    bundle2.putString("phoneFormated", cu6Var2.d);
                                    bundle2.putString("phoneHash", cu6Var2.c);
                                    bundle2.putString("code", xwcVar2.phone_code);
                                    cu6Var2.o(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b3 = r3;
                                            Bundle bundle22 = bundle2;
                                            cu6 cu6Var3 = cu6Var2;
                                            switch (b3) {
                                                case 0:
                                                    cu6Var3.y0.a2(5, true, bundle22, false);
                                                    return;
                                                default:
                                                    cu6Var3.y0.a2(6, true, bundle22, false);
                                                    return;
                                            }
                                        }
                                    });
                                    return;
                                }
                                xu6Var2.P1(qo6.M0(2131745632, null), tL_error2.text);
                                return;
                        }
                    }
                });
                return;
            default:
                final cu6 cu6Var2 = this.b;
                final xwc xwcVar2 = this.c;
                an.h3(new Runnable() {
                    @Override
                    public final void run() {
                        int i;
                        int i2;
                        int i3;
                        int i4;
                        byte b = r5;
                        xwc xwcVar22 = xwcVar2;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        final cu6 cu6Var22 = cu6Var2;
                        switch (b) {
                            case 0:
                                byte b2 = cu6Var22.l0;
                                xu6 xu6Var = cu6Var22.y0;
                                cu6Var22.y(false);
                                if (tL_error2 == null) {
                                    cu6Var22.j0 = false;
                                    xu6Var.b2(false, true);
                                    cu6Var22.t();
                                    cu6Var22.s();
                                    if (tLObject2 instanceof TLRPC.TL_auth_authorizationSignUpRequired) {
                                        TLRPC.TL_auth_authorizationSignUpRequired tL_auth_authorizationSignUpRequired = (TLRPC.TL_auth_authorizationSignUpRequired) tLObject2;
                                        xu6Var.v0 = tL_auth_authorizationSignUpRequired.sim_check_required;
                                        TLRPC.TL_help_termsOfService tL_help_termsOfService = tL_auth_authorizationSignUpRequired.terms_of_service;
                                        if (tL_help_termsOfService != null) {
                                            xu6Var.y0 = tL_help_termsOfService;
                                        }
                                        final Bundle bundle = new Bundle();
                                        bundle.putString("phoneFormated", cu6Var22.d);
                                        bundle.putString("phoneHash", cu6Var22.c);
                                        bundle.putString("code", xwcVar22.phone_code);
                                        bundle.putBoolean("autoCodeEntry", xwcVar22.auto_code_entry);
                                        cu6Var22.o(new Runnable() {
                                            @Override
                                            public final void run() {
                                                byte b3 = r3;
                                                Bundle bundle22 = bundle;
                                                cu6 cu6Var3 = cu6Var22;
                                                switch (b3) {
                                                    case 0:
                                                        cu6Var3.y0.a2(5, true, bundle22, false);
                                                        return;
                                                    default:
                                                        cu6Var3.y0.a2(6, true, bundle22, false);
                                                        return;
                                                }
                                            }
                                        });
                                    } else {
                                        cu6Var22.o(new dt6(cu6Var22, tLObject2, (byte) 2));
                                    }
                                } else {
                                    String str = tL_error2.text;
                                    cu6Var22.k0 = str;
                                    if (str.contains("SESSION_PASSWORD_NEEDED")) {
                                        TLMethod<?> tLMethod = new TLMethod<>();
                                        i4 = ((e) xu6Var).currentAccount;
                                        ConnectionsManager.getInstance(i4).sendRequest(tLMethod, new ot6(cu6Var22, xwcVar22, (byte) 1), 10);
                                        cu6Var22.t();
                                        cu6Var22.s();
                                    } else {
                                        cu6Var22.j0 = false;
                                        xu6Var.b2(false, true);
                                        if ((b2 == 3 && ((i3 = cu6Var22.m0) == 4 || i3 == 2 || i3 == 17 || i3 == 16)) || ((b2 == 2 && ((i2 = cu6Var22.m0) == 4 || i2 == 3)) || (b2 == 4 && ((i = cu6Var22.m0) == 2 || i == 17 || i == 16)))) {
                                            cu6Var22.r();
                                        }
                                        if (b2 == 15) {
                                            e38.e().a(cu6Var22, 267);
                                        } else if (b2 == 2) {
                                            an.D3(true);
                                            e38.e().a(cu6Var22, 267);
                                        } else if (b2 == 3) {
                                            an.C3(true);
                                            e38.e().a(cu6Var22, 268);
                                            an.h3(new xt3((byte) 27));
                                        }
                                        cu6Var22.i0 = true;
                                        if (b2 != 3) {
                                            if (tL_error2.text.contains("PHONE_NUMBER_INVALID")) {
                                                xu6Var.P1(qo6.M0(2131745632, null), qo6.M0(2131748821, "InvalidPhoneNumber"));
                                            } else if (!tL_error2.text.contains("PHONE_CODE_EMPTY") && !tL_error2.text.contains("PHONE_CODE_INVALID")) {
                                                if (tL_error2.text.contains("PHONE_CODE_EXPIRED")) {
                                                    cu6Var22.c(true);
                                                    xu6Var.a2(0, true, null, true);
                                                    xu6Var.P1(qo6.M0(2131745632, null), qo6.M0(2131751944, "CodeExpired"));
                                                } else if (tL_error2.text.startsWith("FLOOD_WAIT")) {
                                                    xu6Var.P1(qo6.M0(2131745632, null), qo6.M0(2131750605, "FloodWait"));
                                                } else {
                                                    xu6Var.P1(qo6.M0(2131745632, null), qo6.M0(2131751028, "ErrorOccurred") + "\n" + tL_error2.text);
                                                }
                                            } else {
                                                cu6Var22.x();
                                                return;
                                            }
                                            int i5 = 0;
                                            while (true) {
                                                jo2 jo2Var = cu6Var22.f;
                                                wo2[] wo2VarArr = jo2Var.f;
                                                if (i5 < wo2VarArr.length) {
                                                    wo2VarArr[i5].setText("");
                                                    i5++;
                                                } else {
                                                    jo2Var.e = false;
                                                    wo2VarArr[0].requestFocus();
                                                    return;
                                                }
                                            }
                                        } else {
                                            return;
                                        }
                                    }
                                }
                                if (b2 == 3) {
                                    an.U();
                                    an.C3(false);
                                    return;
                                }
                                return;
                            default:
                                cu6Var22.j0 = false;
                                xu6 xu6Var2 = cu6Var22.y0;
                                xu6Var2.b2(false, true);
                                if (tL_error2 == null) {
                                    TL_account.Password password = (TL_account.Password) tLObject2;
                                    if (!TwoStepVerificationActivity.j0(password, true)) {
                                        dl.u0(xu6Var2.getParentActivity(), qo6.M0(2131743269, "UpdateAppAlert"), true);
                                        return;
                                    }
                                    final Bundle bundle2 = new Bundle();
                                    SerializedData serializedData = new SerializedData(password.getObjectSize());
                                    password.serializeToStream(serializedData);
                                    bundle2.putString("password", Utilities.f(serializedData.toByteArray()));
                                    bundle2.putString("phoneFormated", cu6Var22.d);
                                    bundle2.putString("phoneHash", cu6Var22.c);
                                    bundle2.putString("code", xwcVar22.phone_code);
                                    cu6Var22.o(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b3 = r3;
                                            Bundle bundle22 = bundle2;
                                            cu6 cu6Var3 = cu6Var22;
                                            switch (b3) {
                                                case 0:
                                                    cu6Var3.y0.a2(5, true, bundle22, false);
                                                    return;
                                                default:
                                                    cu6Var3.y0.a2(6, true, bundle22, false);
                                                    return;
                                            }
                                        }
                                    });
                                    return;
                                }
                                xu6Var2.P1(qo6.M0(2131745632, null), tL_error2.text);
                                return;
                        }
                    }
                });
                return;
        }
    }
}
